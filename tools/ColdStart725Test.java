// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.database.sqlite.SQLiteDatabase;
import android.content.*;
import java.util.*;
import java.util.concurrent.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import org.robolectric.util.ReflectionHelpers;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,shadows={helium314.keyboard.ShadowInputMethodManager2.class,helium314.keyboard.ShadowBinaryDictionaryUtils.class})
public class ColdStart725Test {
    private static Object state(){return ReflectionHelpers.getStaticField(PhraseMemory.class,"state");}
    private static SQLiteDatabase db(){return ReflectionHelpers.getField(state(),"db");}
    @Test public void coldStartAndLargeHistory() throws Exception {
        KeyAntSuggestion705Test f=new KeyAntSuggestion705Test();f.setup();
        try{
            ExecutorService worker=ReflectionHelpers.getStaticField(PhraseMemory.class,"worker");
            worker.submit(()->{
                db().execSQL("WITH RECURSIVE seq(i) AS (SELECT 1 UNION ALL SELECT i+1 FROM seq WHERE i<50000) "+
                    "INSERT INTO words(word,display,uses,confirmed,days,last_used,contexts) "+
                    "SELECT 'st'||i,'st'||i,240,2,30,1800000000000-(i%2922)*86400000,3 FROM seq");
                for(String label:List.of("x","y","z"))
                    db().execSQL("INSERT INTO links(context,word,uses) SELECT ?||word,word,80 FROM words",new String[]{label});
            }).get(60,TimeUnit.SECONDS);
            for(int i=0;i<5;i++)PhraseMemory.confirm("zona","uscita");
            PhraseMemory.awaitIdle();
            int first=0,warm=0,later=0;
            long[] times=new long[12];
            for(int n=0;n<times.length;n++){
                PhraseMemory.onProcessTermination();
                long start=System.nanoTime();
                PhraseMemory.init(f.f.ime);
                var a=PhraseMemory.keyboardSuggestions("","zona");
                PhraseMemory.awaitIdle();
                times[n]=System.nanoTime()-start;
                var b=PhraseMemory.keyboardSuggestions("u","zona");
                Thread.sleep(100);
                var c=PhraseMemory.keyboardSuggestions("","zona");
                for(var response:List.of(a,b,c))if(!response.isEmpty())assertEquals(List.of("uscita"),response);
                if(!a.isEmpty())first++;
                if(!b.isEmpty())warm++;
                if(!c.isEmpty())later++;
            }
            Arrays.sort(times);
            System.out.printf(Locale.ROOT,"reopens=12 immediate=%d after_idle=%d plus100=%d median_ready_ms=%.2f max_ready_ms=%.2f%n",
                first,warm,later,times[5]/1e6,times[11]/1e6);
            assertEquals(50000,PhraseMemory.page(f.f.ime,"st",0).total());
            assertEquals("",PhraseMemory.status());
        }finally{PhraseMemory.awaitIdle();f.close();}
    }
}
