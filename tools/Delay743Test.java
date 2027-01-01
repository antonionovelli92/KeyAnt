// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.database.sqlite.SQLiteDatabase;
import android.text.InputType;
import android.view.inputmethod.EditorInfo;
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
public class Delay743Test {
    private static final String PAIR="ti mando un";
    private static final String WORK="riunione";
    private static final String CHAT="amore";
    private final KeyAntSuggestion705Test f=new KeyAntSuggestion705Test();
    private ExecutorService worker;
    @Before public void setup(){
        f.setup();worker=ReflectionHelpers.getStaticField(PhraseMemory.class,"worker");
        PhraseMemory.clock=()->1800000000000L;
        seed(WORK,"file",5);seed(CHAT,"saluto",4);seed("partita","invito",4);
        PhraseMemory.awaitIdle();assertEquals("",PhraseMemory.status());
    }
    @After public void close(){
        PhraseMemory.awaitIdle();PhraseMemory.clock=System::currentTimeMillis;f.close();
    }
    private static String draft(String cue){return "Ci sentiamo dopo. "+cue+". Ti mando un ";}
    private static void seed(String cue,String chosen,int n){
        for(int i=0;i<3;i++)PhraseMemory.learn("",cue);
        for(int i=0;i<n;i++)PhraseMemory.learn(PAIR,chosen,false,Locale.ITALIAN,draft(cue));
    }
    private static List<String> predict(String prefix,String cue){
        return PhraseMemory.keyboardSuggestions(prefix,PAIR,draft(cue));
    }
    private static void expect(String prefix,String cue,String word){
        List<String> result=predict(prefix,cue);
        assertFalse(prefix+"/"+cue,result.isEmpty());
        assertEquals(word,result.get(0));
        assertFalse(result.contains("bacio"));
    }
    private static Object state(){return ReflectionHelpers.getStaticField(PhraseMemory.class,"state");}
    private static SQLiteDatabase db(){return ReflectionHelpers.getField(state(),"db");}
    private static PredictionIndex724 index(){return ReflectionHelpers.getField(state(),"index");}

 @Test public void delayedWithoutIndex() throws Exception {
   var reader=(ExecutorService)ReflectionHelpers.getStaticField(PhraseMemory.class,"reader");
   for(String word:List.of("Milano","Michele","Mimosa","Miriam","Mira")){
    PhraseMemory.confirm(PAIR,word);PhraseMemory.confirm(PAIR,word);
   }
   PhraseMemory.awaitIdle();assertNotNull(index());
   var expected=new ArrayList<List<String>>();
   var queries=new ArrayList<String[]>();
   for(String cue:List.of(CHAT,WORK,"partita","ignoto"))
    for(String p:List.of("","f","fi","fil","s","sa","i","in","mi","mir","xyz")){
      expected.add(predict(p,cue));queries.add(new String[]{p,cue});
    }
   ReflectionHelpers.setField(state(),"index",null);
   var cache=(android.util.LruCache<?,?>)ReflectionHelpers.getField(state(),"predictions");
   int cold=0,late=0,empty=0;
   for(int rep=0;rep<12;rep++){
    cache.evictAll();
    for(int j=0;j<queries.size();j++){
     String[] q=queries.get(j);
     List<List<String>> refresh=new ArrayList<>();
     Runnable cb=()->refresh.add(predict(q[0],q[1]));
     PhraseMemory.onEditor(cb);
     var latch=new CountDownLatch(1);
     if(rep<2)reader.submit(()->latch.await(5,TimeUnit.SECONDS));
     var result=predict(q[0],q[1]);
     latch.countDown();
     reader.submit(()->true).get(10,TimeUnit.SECONDS);
     Shadows.shadowOf(android.os.Looper.getMainLooper()).idle();
     if(!result.isEmpty()){assertTrue(refresh.isEmpty());cold++;}
     else if(!expected.get(j).isEmpty()){
       assertEquals(1,refresh.size());result=refresh.get(0);late++;
     }else{assertTrue(refresh.isEmpty());empty++;}
     assertEquals(expected.get(j),result);
     java.lang.ref.Reference.reachabilityFence(cb);
    }
    System.out.println("rep="+rep+" immediate="+cold+" recovered="+late+" expected_empty="+empty);
   }
   PhraseMemory.onEditor(null);
 }
}
