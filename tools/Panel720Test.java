// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.content.ClipData;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import android.os.*;
import helium314.keyboard.keyboard.*;
import helium314.keyboard.keyboard.Keyboard;
import helium314.keyboard.keyboard.internal.*;
import helium314.keyboard.latin.*;
import helium314.keyboard.latin.settings.Settings;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class Panel720Test {
    private final KeyAntV612Test f=new KeyAntV612Test();

 @Before public void setup(){f.setup();LiquidMaterial.init(f.c);}
 @After public void close(){f.close();}


 private static Bitmap draw(SynthPanel720 panel,boolean dark){
  Bitmap image=Bitmap.createBitmap(800,200,Bitmap.Config.ARGB_8888);
  panel.render(new Canvas(image),800,200,dark);return image;
 }
 @Test public void animationAndRest(){
  var panel=new SynthPanel720(f.c,null);
  KeyAntV42Test.layout(panel,400,100);
  for(boolean dark:new boolean[]{false,true}){
   var initial=draw(panel,dark);
   for(int a:new int[]{0,1}){
    var event=MotionEvent.obtain(0,10,a,60,80,0);assertTrue(panel.onTouchEvent(event));event.recycle();
   }
   org.robolectric.shadows.ShadowSystemClock.advanceBy(java.time.Duration.ofMillis(175));
   var jump=draw(panel,dark);
   assertFalse(initial.sameAs(jump));
   org.robolectric.shadows.ShadowSystemClock.advanceBy(java.time.Duration.ofMillis(400));
   var rest=draw(panel,dark);
   assertTrue(initial.sameAs(rest));initial.recycle();jump.recycle();rest.recycle();
  }
 }
 @Test public void stressSmallPressAndReleaseCycles(){
  for(String id:new String[]{"synth720","orbit720"}){
   PressMotion motion=new PressMotion();motion.material(id);
   for(int i=1;i<=5000;i++){
    long start=i*220L;motion.setPressed(true,start);
    motion.setPressed(false,start+i%35+1);
    assertTrue(motion.value(start+i%35+1)>.25f);
    assertEquals(0f,motion.value(start+210),0f);assertFalse(motion.isMoving(start+210));
   }
  }
 }
 @Test public void panelControlsDismissAndRestore(){
  var prefs=KeyAntPrefs.get(f.c);
  prefs.edit().putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference("synth720",false)).putBoolean(Settings.PREF_THEME_DAY_NIGHT,false).apply();
  Settings.getInstance().loadSettings(f.c,java.util.Locale.US,new InputAttributes(f.editor,false,f.c.getPackageName()));
  View input=f.service.onCreateInputView();f.service.setInputView(input);
  var deck=(SynthPanel720)input.findViewById(R.id.synth_panel720);
  for(boolean enabled:new boolean[]{true,false,true}){
   prefs.edit().putBoolean("ka_synth_panel720",enabled).apply();
   for(int state:new int[]{View.VISIBLE,View.GONE,View.VISIBLE}){
    org.robolectric.util.ReflectionHelpers.callInstanceMethod(KeyboardSwitcher.getInstance(),"updateSynth",org.robolectric.util.ReflectionHelpers.ClassParameter.from(int.class,state));
    assertEquals(enabled?state:View.GONE,deck.getVisibility());
    if(enabled&&state==View.VISIBLE)assertEquals(deck.getLayoutParams().width/4,deck.getLayoutParams().height);
   }
  }
 }
}
