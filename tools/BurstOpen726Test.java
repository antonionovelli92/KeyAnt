// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import android.text.InputType;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import org.robolectric.util.ReflectionHelpers;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,shadows={helium314.keyboard.ShadowInputMethodManager2.class,helium314.keyboard.ShadowBinaryDictionaryUtils.class})
public class BurstOpen726Test {
    private final KeyAntSuggestion705Test fixture=new KeyAntSuggestion705Test();
    @Before public void setup(){
        fixture.setup();
        for(int i=0;i<5;i++)PhraseMemory.confirm("zona","uscita");
        PhraseMemory.awaitIdle();
        assertEquals(List.of("uscita"),PhraseMemory.keyboardSuggestions("","zona"));
    }
    @After public void close(){fixture.close();}

    private void blocked(String change,int expected) throws Exception {
        PhraseMemory.onProcessTermination();
        var f=fixture.f;
        ExecutorService worker=ReflectionHelpers.getStaticField(PhraseMemory.class,"worker");
        CountDownLatch gate=new CountDownLatch(1),started=new CountDownLatch(1);
        worker.submit(()->{started.countDown();return gate.await(10,TimeUnit.SECONDS);});
        AtomicInteger hits=new AtomicInteger();
        Runnable callback=hits::incrementAndGet;
        try {
            assertTrue(started.await(5,TimeUnit.SECONDS));
            PhraseMemory.init(f.ime);
            PhraseMemory.onEditor(callback);
            for(int i=0;i<3;i++)assertTrue(PhraseMemory.keyboardSuggestions("","zona").isEmpty());
        } finally { gate.countDown(); }
        PhraseMemory.awaitIdle();
        switch(change){
            case "editor" -> PhraseMemory.onEditor(callback);
            case "finish" -> PhraseMemory.onEditor(null);
            case "app" -> f.settings("another.chat",1,0,false);
            case "password" -> f.settings("example.chat",1|InputType.TYPE_TEXT_VARIATION_PASSWORD,0,false);
            case "private" -> f.settings("example.chat",1,EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING,false);
            case "off" -> f.prefs.edit().putBoolean("ka_phrase_learning",false).apply();
            case "delete" -> PhraseMemory.clear(f.ime);
            case "query" -> PhraseMemory.keyboardSuggestions("","altro");
        }
        PhraseMemory.awaitIdle();
        Shadows.shadowOf(Looper.getMainLooper()).idle();
        assertEquals(change,expected,hits.get());
        if(expected==1)assertEquals(List.of("uscita"),PhraseMemory.keyboardSuggestions("","zona"));
        java.lang.ref.Reference.reachabilityFence(callback);
    }
    @Test public void repeatedDelayedOpen() throws Exception {
        for(int i=0;i<60;i++){
            switch(i%4){
                case 0 -> blocked("same",1);
                case 1 -> blocked("editor",0);
                case 2 -> blocked("same",1);
                case 3 -> blocked("query",0);
            }
        }
        System.out.println("60 reopens, 180 timed out, exactly 30 eligible refreshes");
    }
}
