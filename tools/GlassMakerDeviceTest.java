// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;
import android.content.*;
import android.view.inputmethod.EditorInfo;
import helium314.keyboard.latin.*;
import helium314.keyboard.latin.settings.Settings;
import helium314.keyboard.keyboard.*;
import helium314.keyboard.keyboard.Keyboard;
import android.graphics.*;
import android.view.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import org.json.JSONObject;
import static org.junit.Assert.*;
@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class GlassMakerDeviceTest {
 private final KeyAntV612Test f=new KeyAntV612Test();
 @Before public void setup(){f.setup();LiquidMaterial.init(f.c);}
 @After public void close(){f.close();}
 @Test public void chartLinesAndIcons()throws Exception{
   GlassTrial718.Chart chart=new GlassTrial718.Chart(f.c);
   KeyAntV42Test.layout(chart,400,700);
   Bitmap pixels=Bitmap.createBitmap(400,700,Bitmap.Config.ARGB_8888);
   chart.draw(new Canvas(pixels));
   assertNotEquals(pixels.getPixel(40,31),pixels.getPixel(40,34));
   assertNotEquals(pixels.getPixel(40,34),pixels.getPixel(130,34));
   assertEquals(pixels.getPixel(40,34),pixels.getPixel(40,34+9*54));
 }
 @Test public void glassAndSolidAtFoldWidths()throws Exception{
   var caps=new ThemeCatalog.Caps();var prefs=KeyAntPrefs.get(f.c);
   Bitmap tile=Bitmap.createBitmap(460,100,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(tile);
   for(String id:new String[]{"ios26","oneui716","iosglass718","classic"})for(int width:new int[]{32,48,90,420})for(boolean night:new boolean[]{true,false}){
     int original=-1;
     for(String mode:new String[]{"solid","iosglass718","solid"}){
       prefs.edit().putString("ka_background_preset707",mode).putInt("ka_crystal_caps718",36).apply();
       tile.eraseColor(0);caps.draw(c,width,82,id,night,width>100?4:0,0);
       int alpha=Color.alpha(tile.getPixel(width/2,41));
       assertTrue(id,alpha>0);
       if(original<0)original=alpha;
       else if(mode.equals("solid"))assertEquals(id,original,alpha);
       else if(!id.equals("iosglass718"))assertTrue(id+" alpha "+alpha+" normalized "+original,alpha<original);
     }
   }
 }
 @Test public void makerAllLightShapesAndReactivity()throws Exception{
  var options=new String[]{"line","frame","focus","aura","through","ambient"};
  for(String theme:new String[]{"iosglass718","oneui716","ios26"}){
   java.util.Set<Integer> images=new java.util.HashSet<>();
   for(String choice:options){
    JSONObject draft=new JSONObject().put("id","test"+theme+choice).put("base",theme).put("rgbMode","neighbors")
      .put("rgbContour",choice).put("rgbColor","08A8FF").put("toolbar_look","filo718");
    String id=MakeKeyAnt.preview(draft);MakerLights lights=new MakerLights();lights.configureTheme(f.c,id);
    assertTrue(lights.custom());assertTrue(lights.touch(36,40,500));
    Bitmap tile=Bitmap.createBitmap(72,80,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(tile);
    assertTrue(lights.light(c,0,0,72,80,1,0,0,520));assertTrue(lights.amount()>0);
    new ThemeCatalog.Caps().draw(c,72,80,id,true,0,0);lights.emitter(c,72,80,1,0,0);
    int[] buf=new int[72*80];tile.getPixels(buf,0,72,0,0,72,80);assertTrue(theme+choice,images.add(java.util.Arrays.hashCode(buf)));
    assertFalse(lights.light(c,0,0,72,80,1,0,0,3000));assertEquals(0,lights.amount(),0.001f);
   }
  }
 }
 @Test public void compareOnIdenticalChart()throws Exception{
   var prefs=KeyAntPrefs.get(f.c);
   prefs.edit().putBoolean("ka_theme_motion",false).putBoolean("ka_rgb_enabled",false)
       .putBoolean(Settings.PREF_THEME_DAY_NIGHT,false).apply();
   int width=400,height=220;
   Bitmap result=Bitmap.createBitmap(width*2+8,height*2+8,Bitmap.Config.ARGB_8888);
   result.eraseColor(0xff17191f);
   Canvas sheet=new Canvas(result);
   Bitmap backdrop=Bitmap.createBitmap(width,height,Bitmap.Config.ARGB_8888);
   GlassTrial718.Chart chart=new GlassTrial718.Chart(f.c);
   KeyAntV42Test.layout(chart,width,height);chart.draw(new Canvas(backdrop));
   GlassDiffusion710.soften(backdrop,7);
   for(int i=0;i<4;i++){
    String id=i%2==0?"ios26":BackgroundMaterial.CLEAR;
    boolean dark=i<2;
    prefs.edit().putString("ka_background_preset707","theme")
      .putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference(id,dark)).apply();
    f.editor.imeOptions=EditorInfo.IME_ACTION_SEARCH;
    Settings.getInstance().loadSettings(f.c,java.util.Locale.US,new InputAttributes(f.editor,false,f.c.getPackageName()));
    KeyboardLayoutSet.onKeyboardThemeChanged();
    View input=f.service.onCreateInputView();f.service.setInputView(input);
    MainKeyboardView host=input.findViewById(R.id.keyboard_view);
    Keyboard keys=new KeyboardLayoutSet.Builder(f.service,f.editor).setKeyboardGeometry(width,height)
     .setSubtype(RichInputMethodManager.getInstance().getCurrentSubtype()).build().getKeyboard(KeyboardId.ELEMENT_ALPHABET);
    host.setKeyboard(keys);host.finishLayoutMotion();KeyAntV42Test.layout(host,width,height);
    assertEquals(id,StudioMaterials644.active());assertEquals(i%2==0?60:36,UnifiedTransparency.surfaceOpacity(f.c));
    sheet.save();sheet.translate(i%2*(width+8),i/2*(height+8));sheet.clipRect(0,0,width,height);
    sheet.drawBitmap(backdrop,0,0,null);
    sheet.drawColor((ThemeCatalog.background(id,dark)&0x00ffffff)|(UnifiedTransparency.surfaceOpacity(f.c)*255/100<<24));
    host.draw(sheet);sheet.restore();
   }
   KeyAntV42Test.save(result,"glass718-chart.png");
 }
 @Test public void realTrialDialogOpensAndCloses(){
  var ctl=Robolectric.buildActivity(android.app.Activity.class).setup();
  try{
   GlassTrial718.show(ctl.get());
   var dialog=org.robolectric.shadows.ShadowDialog.getLatestDialog();
   assertTrue(dialog.isShowing());
   assertEquals(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING,
     dialog.getWindow().getAttributes().softInputMode&android.view.WindowManager.LayoutParams.SOFT_INPUT_MASK_ADJUST);
   dialog.dismiss();assertFalse(dialog.isShowing());
  }finally{ctl.pause().stop().destroy();}
 }
}
