// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.content.SharedPreferences;
import android.graphics.*;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import helium314.keyboard.keyboard.*;
import helium314.keyboard.keyboard.Keyboard;
import helium314.keyboard.latin.*;
import helium314.keyboard.latin.settings.Settings;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class GlassSurface727Test {
 private final KeyAntV612Test f=new KeyAntV612Test();
 private SharedPreferences p;
 private static final String ID=BackgroundMaterial.CLEAR;
 @Before public void setup(){
  f.setup();p=KeyAntPrefs.get(f.c);
  p.edit().clear().putBoolean("ka_053_defaults",true).putString("ka_background_preset707",ID).apply();
  KeyAntPrefs.migrate(f.c);
 }
 @After public void close(){f.close();}
 private void light(boolean value){p.edit().putBoolean("ka_crystal_focus727",value).apply();}
 private void check(int base,int caps,int blur){
  assertEquals(base,UnifiedTransparency.surfaceOpacity(f.c));
  assertEquals(base,UnifiedTransparency.navigationOpacity(f.c));
  assertEquals(base,UnifiedTransparency.previewOpacity(f.c,ID,100));
  assertEquals(blur,BackgroundMaterial.effectiveBlur(f.c,ID));
  for(boolean dark:new boolean[]{false,true}){
   assertEquals(base*255/100,Color.alpha(BackgroundMaterial.lightGlass(f.c,ThemeCatalog.background(ID,dark))));
   assertEquals(Math.round(2.55f*caps),LiquidMaterial.crystalCap(dark));
  }
 }
 @Test public void actualBackdropAndSettings(){
  int count=0;
  for(boolean dark:new boolean[]{false,true}){
   p.edit().putBoolean(Settings.PREF_THEME_DAY_NIGHT,false)
    .putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference(ID,dark)).apply();
   Settings.getInstance().loadSettings(f.c,java.util.Locale.US,new InputAttributes(f.editor,false,f.c.getPackageName()));
   assertEquals(ID,StudioMaterials644.active());
   for(int width:new int[]{320,400,760}){
    var body=new android.widget.FrameLayout(f.c); KeyAntV42Test.layout(body,width,240);
    var layer=new KeyboardBackdrop(body);layer.setBounds(0,0,width,240);
    var image=Bitmap.createBitmap(width,240,Bitmap.Config.ARGB_8888);
    var canvas=new Canvas(image);
    var preview=new TransparencyPreview(f.c);
    KeyAntV42Test.layout(preview,width,126);
    int last=0;
    for(boolean focus:new boolean[]{false,true,false,true}){
     light(focus);
     preview.draw(canvas);
     int sample=image.getPixel(width/2,20);
     if(last!=0)assertNotEquals(last,sample);
     last=sample;
     for(boolean blurred:new boolean[]{true,false,true}){
      org.robolectric.util.ReflectionHelpers.setField(layer,"blurred",blurred);
      image.eraseColor(0);layer.draw(canvas);
      int target=!blurred?216:focus?96:158;
      for(int y=1;y<240;y+=17)for(int x=1;x<width;x+=21){
       assertEquals(target,Color.alpha(image.getPixel(x,y)));count++;
      }
     }
    }
    image.recycle();
   }
  }
  System.out.println("alpha checks="+count);
 }
}
