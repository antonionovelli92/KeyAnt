// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.content.ClipData;
import helium314.keyboard.latin.R;
import android.graphics.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import android.os.*;
import helium314.keyboard.keyboard.*;
import helium314.keyboard.keyboard.Keyboard;
import helium314.keyboard.keyboard.internal.*;
import helium314.keyboard.latin.*;
import helium314.keyboard.latin.settings.Settings;
import helium314.keyboard.latin.settings.SettingsValuesForSuggestion;
import helium314.keyboard.event.Event;
import org.junit.*;
import java.util.List;
import java.time.Duration;
import org.robolectric.util.ReflectionHelpers;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class,helium314.keyboard.ShadowBinaryDictionaryUtils.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class PredictionStress724Test {
    private static void observe(String cue,String chosen,int count){
        for(int i=0;i<3;i++)PhraseMemory.learn("",cue);
        for(int i=0;i<count;i++)PhraseMemory.learn("ti mando un",chosen,false,java.util.Locale.ITALIAN,"Ciao "+cue+"!\nTi mando un ");
        PhraseMemory.awaitIdle();
    }
    @Test public void draftMatrixAcrossTopicsCaseLinesAndPrefixes(){
        KeyAntSuggestion705Test f=new KeyAntSuggestion705Test();f.setup();
        try{
            int checks=0,empty=0,wrong=0;
            String[][] pairs={{"cliente","riepilogo"},{"riunione","riepilogo"},{"ufficio","riepilogo"},{"fattura","riepilogo"},
                {"amore","saluto"},{"tesoro","saluto"},{"pizza","messaggio"},{"calcetto","messaggio"}};
            for(String[] pair:pairs)observe(pair[0],pair[1],4);
            for(int repeat=0;repeat<6;repeat++)for(String[] pair:pairs)
                for(String start:List.of("Ciao ","Allora ","Per oggi ","Ci sentiamo dopo. ","😀 ","","Ok ","Buongiorno "))
                    for(String join:List.of(". ",", ","\n","!\n","?  ","… ",".\n\n","   "))
                        for(String prompt:List.of("Ti mando un ","ti mando un ","ti  mando un ","TI MANDO UN "))
                            for(int length=0;length<4;length++){
                                String draft=start+pair[0]+join+prompt;
                                String prefix=pair[1].substring(0,length);
                                var predicted=PhraseMemory.keyboardSuggestions(prefix,"ti mando un",draft);
                                if(predicted.isEmpty()){empty++;continue;}
                                if(!pair[1].equals(predicted.get(0)))wrong++;
                                assertFalse(predicted.contains("bacio"));checks++;
                            }
            if(Boolean.getBoolean("updated")){assertEquals(49152,checks);assertEquals(0,wrong);}System.out.println("matrix hits="+checks+" empty="+empty+" wrong="+wrong);
        }finally{f.close();}
    }
    @Test public void blockedWorker() throws Exception {
      KeyAntSuggestion705Test f=new KeyAntSuggestion705Test();f.setup();
      var release=new java.util.concurrent.CountDownLatch(1);
      try{
        observe("riunione","file",5);observe("amore","saluto",4);observe("partita","invito",4);
        var worker=(java.util.concurrent.ExecutorService)ReflectionHelpers.getStaticField(PhraseMemory.class,"worker");
        var started=new java.util.concurrent.CountDownLatch(1);
        worker.submit(()->{started.countDown();return release.await(10,java.util.concurrent.TimeUnit.SECONDS);});
        started.await();
        int empty=0; long t=System.nanoTime();
        for(int i=0;i<12;i++){
          var result=PhraseMemory.keyboardSuggestions("sal".substring(0,i%4),"ti mando un","Ci sentiamo dopo. amore. Ti mando un ");
          if(result.isEmpty())empty++;else assertEquals("saluto",result.get(0));
        }
        System.out.println("blocked worker: empty="+empty+"/12 timeMs="+(System.nanoTime()-t)/1000000);
        if(Boolean.getBoolean("updated"))assertEquals(0,empty);
        release.countDown();PhraseMemory.awaitIdle();
        assertEquals("saluto",PhraseMemory.keyboardSuggestions("","ti mando un","Ci sentiamo dopo. amore. Ti mando un ").get(0));
      }finally{release.countDown();f.close();}
    }
    @Test public void burstWrites(){
        KeyAntSuggestion705Test f=new KeyAntSuggestion705Test();f.setup();
        try{
            observe("riunione","file",5);observe("amore","saluto",4);observe("partita","invito",4);
            long[] times=new long[8192];
            int empty=0,wrong=0;
            for(int i=0;i<times.length;i++){
                // Real observations, queued in eight deliberately large bursts.
                if(i%1024==0)for(int n=0;n<64;n++)PhraseMemory.learn("contesto diverso","domani");
                String target=switch(i%3){case 0->"file";case 1->"saluto";default->"invito";};
                String cue=switch(i%3){case 0->"riunione";case 1->"amore";default->"partita";};
                String prefix=target.substring(0,i%4);
                String draft="Ci sentiamo dopo. "+cue+". Ti mando un ";
                long start=System.nanoTime();
                var result=PhraseMemory.keyboardSuggestions(prefix,"ti mando un",draft);
                times[i]=System.nanoTime()-start;
                if(result.isEmpty())empty++;
                else if(!target.equals(result.get(0)))wrong++;
            }
            PhraseMemory.awaitIdle();
            java.util.Arrays.sort(times);
            System.out.printf(java.util.Locale.ROOT,"burst requests=%d empty=%d wrong=%d p95_ms=%.3f max_ms=%.3f%n",times.length,empty,wrong,times[7782]/1e6,times[times.length-1]/1e6);
            assertEquals(0,wrong);
            assertEquals("domani",PhraseMemory.keyboardSuggestions("","contesto diverso").get(0));
            if(Boolean.getBoolean("updated"))assertEquals(0,empty);
        }finally{f.close();}
    }
}
