// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.graphics.*;
import android.text.InputType;
import android.view.inputmethod.*;
import helium314.keyboard.latin.*;
import helium314.keyboard.latin.settings.Settings;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import static org.junit.Assert.*;

/** Synthetic EditorInfo transitions. No apps, accounts or messages involved. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class GlassEditors729Test {
 @Test public void editorsAndBrightness(){
  KeyAntV612Test f=new KeyAntV612Test(); f.setup();
  try{
   var p=KeyAntPrefs.get(f.c);
   String[] hosts={"com.sec.android.app.launcher","com.android.launcher3","com.android.settings",
    "com.whatsapp","com.twitter.android","com.instagram.android","com.openai.chatgpt","org.telegram.messenger",
    "com.android.chrome","com.sec.android.app.sbrowser","com.google.android.gm","com.google.android.apps.messaging",
    "com.google.android.apps.photos","com.google.android.apps.maps","com.sony.playstation","com.example.webview"};
   int[] types={1,1,1,131073,131073,131073,131073,131073,17,17,33,1,1,1,2,129};
   var body=new android.widget.FrameLayout(f.c);
   KeyboardBackdrop bg=new KeyboardBackdrop(body);
   int n=0;
   for(int width:new int[]{320,400,760}){
    KeyAntV42Test.layout(body,width,240); bg.setBounds(0,0,width,240);
    Bitmap image=Bitmap.createBitmap(width,240,Bitmap.Config.ARGB_8888);
    Canvas out=new Canvas(image);
    for(boolean dark:new boolean[]{false,true}){
     String id=BackgroundMaterial.CLEAR;
     p.edit().putBoolean(Settings.PREF_THEME_DAY_NIGHT,false)
      .putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference(id,dark))
      .putBoolean("ka_crystal_focus727",true).putBoolean("ka_force_opaque",false).apply();
     for(int i=0;i<hosts.length;i++){
      f.editor.packageName=hosts[i]; f.editor.inputType=types[i];
      f.editor.imeOptions=i<3?EditorInfo.IME_ACTION_SEARCH:EditorInfo.IME_ACTION_DONE;
      Settings.getInstance().loadSettings(f.c,java.util.Locale.US,new InputAttributes(f.editor,false,f.c.getPackageName()));
      assertEquals(id,StudioMaterials644.active());
      for(String mode:new String[]{"theme","glass",id,BackgroundMaterial.PRISM,id}){
       p.edit().putString("ka_background_preset707",mode).apply();
       for(boolean blurred:new boolean[]{true,false,true}){
        org.robolectric.util.ReflectionHelpers.setField(bg,"blurred",blurred);
        image.eraseColor(0);bg.draw(out);
        int target=!blurred?216:mode.equals(BackgroundMaterial.PRISM)?158:96;
        assertEquals(hosts[i]+" "+mode,target,Color.alpha(image.getPixel(width/2,125)));
        n++;
       }
      }
     }
    }
    image.recycle();
   }
   assertEquals(1440,n);
   System.out.println("editor renders="+n);
  }finally{f.close();}
 }
}
