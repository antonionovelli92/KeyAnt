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
@SQLiteMode(SQLiteMode.Mode.NATIVE)
public class Flow735Test {
    private static Object state(){return ReflectionHelpers.getStaticField(PhraseMemory.class,"state");}
    private static SQLiteDatabase db(){return ReflectionHelpers.getField(state(),"db");}
    @Test public void typingAndLearningWithLargeHistory() throws Exception {
        KeyAntSuggestion705Test f=new KeyAntSuggestion705Test();f.setup();
        try{
            ExecutorService worker=ReflectionHelpers.getStaticField(PhraseMemory.class,"worker");
            ExecutorService reader=ReflectionHelpers.getStaticField(PhraseMemory.class,"reader");
            worker.submit(()->{
                db().execSQL("WITH RECURSIVE seq(i) AS (SELECT 1 UNION ALL SELECT i+1 FROM seq WHERE i<50000) "+
                    "INSERT INTO words(word,display,uses,confirmed,days,contexts) "+
                    "SELECT substr('cadopistvi',1+2*(i%5),2)||i,'Test'||i,6+i%10,2,20,3 FROM seq");
                for(String label:List.of("x","y","z"))
                    db().execSQL("INSERT INTO links(context,word,uses) SELECT ?||word,word,5 FROM words",new String[]{label});
            }).get(60,TimeUnit.SECONDS);
            String[] contexts={"torno a","prendo il","invia il","sto in","prendo la"};
            String[] keys={"casa","caffè","documento","viaggio","pizza"};
            for(int j=0;j<keys.length;j++)for(int n=0;n<12;n++)PhraseMemory.confirm(contexts[j],keys[j]);
            PhraseMemory.awaitIdle();
            PhraseMemory.onProcessTermination();
            long start=System.nanoTime();
            PhraseMemory.init(f.f.ime);PhraseMemory.awaitIdle();
            System.out.printf(Locale.ROOT,"first_rebuild_ms=%.2f%n",(System.nanoTime()-start)/1e6);
            for(int round=0;round<3;round++){
                PhraseMemory.onProcessTermination();
                PhraseMemory.init(f.f.ime);PhraseMemory.awaitIdle();
                int immediate=0,refreshed=0,errors=0;
                long[] timings=new long[2048];
                long run=System.nanoTime();
                for(int i=0;i<timings.length;i++){
                    if(i%64==0)for(int j=0;j<8;j++)PhraseMemory.learn("altro testo","domani");
                    int which=(i/8)%keys.length;
                    String key=keys[which],prefix=key.substring(0,new int[]{0,1,2,3,2,1,2,3}[i%8]);
                    String context=contexts[which];
                    List<List<String>> updates=new ArrayList<>();
                    Runnable cb=()->updates.add(PhraseMemory.keyboardSuggestions(prefix,context));
                    PhraseMemory.onEditor(cb);
                    long t=System.nanoTime();
                    var got=PhraseMemory.keyboardSuggestions(prefix,context);
                    timings[i]=System.nanoTime()-t;
                    if(got.isEmpty()){
                        reader.submit(()->true).get(10,TimeUnit.SECONDS);
                        Shadows.shadowOf(android.os.Looper.getMainLooper()).idle();
                        if(updates.size()==1){got=updates.get(0);refreshed++;}
                    }else immediate++;
                    if(got.isEmpty()||!key.equals(got.get(0)))errors++;
                    java.lang.ref.Reference.reachabilityFence(cb);
                }
                PhraseMemory.awaitIdle();
                Arrays.sort(timings);
                System.out.printf(Locale.ROOT,"round=%d immediate=%d refreshed=%d errors=%d p50_ms=%.3f p95_ms=%.3f p99_ms=%.3f max_ms=%.3f total_ms=%.2f%n",
                 round,immediate,refreshed,errors,timings[1023]/1e6,timings[1945]/1e6,timings[2027]/1e6,timings[2047]/1e6,(System.nanoTime()-run)/1e6);
                if(!Boolean.getBoolean("baseline"))assertEquals(0,errors);
            }
            assertEquals(768L,(long)worker.submit(()->{
                try(var cursor=db().rawQuery("SELECT uses FROM words WHERE word='domani'",null)){
                    assertTrue(cursor.moveToFirst());return cursor.getLong(0);
                }
            }).get(10,TimeUnit.SECONDS));
            assertEquals("",PhraseMemory.status());
        }finally{PhraseMemory.onEditor(null);PhraseMemory.awaitIdle();f.close();}
    }
}
