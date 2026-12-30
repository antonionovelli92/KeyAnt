// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;
import android.content.*;import android.graphics.*;import android.os.*;import android.view.*;import android.view.inputmethod.*;
import helium314.keyboard.keyboard.*;import helium314.keyboard.keyboard.Keyboard;import helium314.keyboard.latin.*;import helium314.keyboard.latin.settings.Settings;import helium314.keyboard.ShadowInputMethodManager2;
import org.junit.*;import org.junit.runner.RunWith;import org.robolectric.*;import org.robolectric.annotation.*;
import java.util.*;import java.time.Duration;import static org.junit.Assert.*;import static org.mockito.Mockito.*;
@RunWith(RobolectricTestRunner.class) @Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={ShadowInputMethodManager2.class}) @GraphicsMode(GraphicsMode.Mode.NATIVE)
public class Border720Test {
 Context c;LatinIME ime;EditorInfo editor;
 @Before public void setup(){ClipboardIsolation708.beforeService();c=RuntimeEnvironment.getApplication();KeyAntPrefs.get(c).edit().clear().putBoolean("ka_053_defaults",true).putBoolean(Settings.PREF_THEME_DAY_NIGHT,false).putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference("xbox_clear",true)).apply();ime=Robolectric.setupService(LatinIME.class);editor=new EditorInfo();editor.inputType=1;TypingMetrics.clear(c);TypingMetrics.start(editor);LiquidMaterial.init(c);}
 @After public void close(){TypingMetrics.finish();ime.onDestroy();}
 Keyboard keyboard(boolean split){return new KeyboardLayoutSet.Builder(ime,null).setKeyboardGeometry(split?760:400,230).setSplitLayoutEnabled(split).setSubtype(RichInputMethodManager.getInstance().getCurrentSubtype()).build().getKeyboard(KeyboardId.ELEMENT_ALPHABET);}

 @Test public void samePixelDifferentContinuations(){
  LatinIME host=spy(ime);doReturn(editor).when(host).getCurrentInputEditorInfo();
  AdaptiveTouch.init(host);KeyAntPrefs.get(c).edit().putBoolean("ka_adaptive_touch",true).apply();
  for(boolean split:new boolean[]{false,true}){
   Keyboard k=keyboard(split);Key w=k.getKey('w'),e=k.getKey('e');
   KeyDetector detector=new KeyDetector(0,0);detector.setKeyboard(k,0,0);
   int y=w.getY()+w.getHeight()/2,x=w.getX()+w.getWidth()/2;
   while(x<e.getX()&&detector.detectHitKey(x+1,y)==w)x++;
   assertSame(w,detector.detectHitKey(x,y));
   for(String[] pair:new String[][]{{"tim","time"},{"perch","perché"},{"anch","anche"}}){
    doReturn(pair[0]).when(host).keyAntComposingPrefix();
    AdaptiveTouch.publish(pair[0],KeyAntV56Test.candidates(pair[0],pair[1]));
    assertSame(pair[0],e,AdaptiveTouch.choose(k,w,x,y));
    assertSame(w,AdaptiveTouch.choose(k,w,w.getX()+w.getWidth()/2,y));
    doReturn(pair[1]).when(host).keyAntComposingPrefix();
    assertSame(w,AdaptiveTouch.choose(k,w,x,y));
   }
   doReturn("tim").when(host).keyAntComposingPrefix();
   AdaptiveTouch.publish("tim",KeyAntV56Test.candidates("tim","timbro"));
   assertSame(w,AdaptiveTouch.choose(k,w,x,y));
   AdaptiveTouch.publish("tim",KeyAntV56Test.candidates("tim","time"));
   editor.inputType=129;assertSame(w,AdaptiveTouch.choose(k,w,x,y));editor.inputType=1;
   AdaptiveTouch.reset();assertSame(w,AdaptiveTouch.choose(k,w,x,y));
   System.out.println("split="+split+" last W x="+x+" E x="+e.getX());
  }
 }
}
