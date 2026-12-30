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
@Config(sdk=35,qualifiers="w720dp-h910dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class Inner720Test {
    private final KeyAntV612Test f=new KeyAntV612Test();

 @Before public void setup(){f.setup();LiquidMaterial.init(f.c);}
 @After public void close(){f.close();}


 @Test public void actualJoinedAndSplitFoldLayouts()throws Exception{
  var prefs=KeyAntPrefs.get(f.c);
  prefs.edit().putBoolean("ka_theme_motion",false).putBoolean(Settings.PREF_THEME_DAY_NIGHT,false)
   .putBoolean("ka_rgb_enabled",false).apply();
  org.robolectric.Shadows.shadowOf(f.c.getPackageManager()).setSystemFeature("android.hardware.sensor.hinge_angle",true);
  assertTrue(DimensionProfiles697.foldable(f.c));
  assertEquals("wide_portrait",DimensionProfiles697.current(f.c));
  for(String id:new String[]{"iosglass718","synth720","orbit720"})for(boolean split:new boolean[]{false,true})
   for(boolean numbers:new boolean[]{false,true}){
    prefs.edit().putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference(id,true)).apply();
    Settings.getInstance().loadSettings(f.c,java.util.Locale.US,new InputAttributes(f.editor,false,f.c.getPackageName()));
    int w=720,h=KeyboardGeometry.bodyHeight(1,KeyboardGeometry.rowHeight(prefs,w),numbers);
    int baseline=0;
    for(boolean fold:new boolean[]{false,true}){
     org.robolectric.Shadows.shadowOf(f.c.getPackageManager()).setSystemFeature("android.hardware.sensor.hinge_angle",fold);
     KeyboardLayoutSet.onKeyboardThemeChanged();
     Keyboard keys=new KeyboardLayoutSet.Builder(f.service,f.editor).setKeyboardGeometry(w,h)
       .setNumberRowEnabled(numbers).setSplitLayoutEnabled(split)
       .setSubtype(RichInputMethodManager.getInstance().getCurrentSubtype()).build().getKeyboard(KeyboardId.ELEMENT_ALPHABET);
     KeyDetector detector=new KeyDetector(0,0);detector.setKeyboard(keys,0,0);
     for(char ch='a';ch<='z';ch++){
      Key key=keys.getKey(ch);assertNotNull(key);
      assertSame(key,detector.detectHitKey(key.getX()+key.getWidth()/2,key.getY()+key.getHeight()/2));
     }
     int width=keys.mBaseWidth;
     if(!fold)baseline=width;
     else{
      System.out.println(id+" split="+split+" num="+numbers+" "+baseline+" -> "+width);
      if(split)assertEquals(baseline,width);
      else assertTrue(width>baseline&&width<=baseline+36);
     }
    }
   }
 }
}
