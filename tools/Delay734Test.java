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
public class Delay734Test {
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

            ExecutorService reader=ReflectionHelpers.getStaticField(PhraseMemory.class,"reader");
            for(String phase:List.of("opening","ready","open75","gate","threshold","broad")){
                int n=switch(phase){case "opening","ready"->300; case "open75"->50; case "threshold"->150; default->100;};
                int immediate=0,refreshed=0,missed=0;
                long[] response=new long[n];
                for(int i=0;i<n;i++){
                    PhraseMemory.onProcessTermination();
                    if(phase.equals("open75"))worker.submit(()->{Thread.sleep(75);return true;});
                    PhraseMemory.init(f.f.ime);
                    if(!phase.startsWith("open")){
                        PhraseMemory.awaitIdle();
                        assertEquals(50000,PhraseMemory.page(f.f.ime,"st",0).total());
                    }
                    String prefix=switch(phase){
                        case "broad" -> "st";
                        case "threshold" -> "u";
                        case "gate" -> (i%2==0?"u":"");
                        default -> "";
                    };
                    List<List<String>> updates=new ArrayList<>();
                    Runnable cb=()->updates.add(PhraseMemory.keyboardSuggestions(prefix,"zona"));
                    PhraseMemory.onEditor(cb);
                    Future<Boolean> blocked=null;
                    CountDownLatch gate=new CountDownLatch(1),enter=new CountDownLatch(1);
                    if(phase.equals("gate")||phase.equals("threshold")){
                        int delay=phase.equals("gate")?0:new int[]{20,34,38,39,40,41,42,45,50,65}[i%10];
                        blocked=reader.submit(()->{
                            enter.countDown();
                            if(delay==0)assertTrue(gate.await(10,TimeUnit.SECONDS));
                            else Thread.sleep(delay);
                            return true;
                        });
                        assertTrue(enter.await(10,TimeUnit.SECONDS));
                    }
                    long start=System.nanoTime();
                    List<String> first;
                    try{first=PhraseMemory.keyboardSuggestions(prefix,"zona");}
                    finally{gate.countDown();}
                    response[i]=System.nanoTime()-start;
                    if(blocked!=null)assertTrue(blocked.get(15,TimeUnit.SECONDS));
                    PhraseMemory.awaitIdle();
                    reader.submit(()->true).get(15,TimeUnit.SECONDS);
                    Shadows.shadowOf(android.os.Looper.getMainLooper()).idle();
                    var after=PhraseMemory.keyboardSuggestions(prefix,"zona");
                    if(phase.equals("broad")){
                        assertEquals(2,after.size());
                        assertTrue(after.stream().allMatch(word->word.startsWith("st")));
                    }else assertEquals(List.of("uscita"),after);
                    if(!first.isEmpty()){
                        assertEquals(after,first);
                        assertTrue(updates.isEmpty());
                        immediate++;
                    }else if(!updates.isEmpty()){
                        assertEquals(List.of(after),updates);
                        refreshed++;
                    }else missed++;
                    java.lang.ref.Reference.reachabilityFence(cb);
                }
                Arrays.sort(response);
                System.out.printf(Locale.ROOT,"phase=%s n=%d immediate=%d refreshed=%d missed=%d p50_ms=%.2f p95_ms=%.2f max_ms=%.2f%n",
                    phase,n,immediate,refreshed,missed,response[n/2]/1e6,response[(n*95-1)/100]/1e6,response[n-1]/1e6);
                if(!Boolean.getBoolean("baseline"))assertEquals(phase,0,missed);
            }
            assertEquals("",PhraseMemory.status());
        }finally{PhraseMemory.onEditor(null);PhraseMemory.awaitIdle();f.close();}
    }
}
