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
public class SynthAudio722Test {
    private final KeyAntV612Test f=new KeyAntV612Test();

 @Before public void setup(){f.setup();LiquidMaterial.init(f.c);}
 @After public void close(){f.close();}


 private static void tap(View panel,float x,float y){
  for(int action:new int[]{0,1}){
   var event=MotionEvent.obtain(0,10,action,x,y,0);
   try{assertTrue(panel.onTouchEvent(event));}finally{event.recycle();}
  }
 }

 @Test public void stereoEchoStopSilenceAndDnd(){
  var prefs=KeyAntPrefs.get(f.c);
  prefs.edit().putBoolean(Settings.PREF_SOUND_ON,true).putString("ka_sound","iphone")
   .putBoolean("ka_synth_play722",true).putInt("ka_sound_volume",50).apply();
  Settings.getInstance().loadSettings(f.c,java.util.Locale.US,new InputAttributes(f.editor,false,f.c.getPackageName()));
  AudioAndHapticFeedbackManager.init(f.c);
  var manager=AudioAndHapticFeedbackManager.getInstance();
  manager.onSettingsChanged(Settings.getValues());manager.onRingerModeChanged(false);
  var audio=f.c.getSystemService(android.media.AudioManager.class);
  audio.setRingerMode(android.media.AudioManager.RINGER_MODE_NORMAL);
  KeySounds sounds=org.robolectric.util.ReflectionHelpers.getField(manager,"mKeySounds");
  android.media.SoundPool pool=org.robolectric.util.ReflectionHelpers.getField(sounds,"pool");
  org.robolectric.shadows.ShadowSoundPool shadow=org.robolectric.shadow.api.Shadow.extract(pool);
  int sample=R.raw.keyant_synth_key_press;
  shadow.notifyResourceLoaded(sample,true);shadow.clearPlayed();
  try(var controller=Robolectric.buildActivity(android.app.Activity.class).setup()){
   var panel=new SynthPanel720(controller.get(),null);
   controller.get().setContentView(panel);KeyAntV42Test.layout(panel,400,100);
   tap(panel,60,80);
   assertTrue(shadow.wasResourcePlayed(sample));
   Shadows.shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(155));
   var strikes=shadow.getResourcePlaybacks(sample);
   assertEquals(2,strikes.size());assertTrue(strikes.get(0).leftVolume>strikes.get(0).rightVolume);
   assertTrue(strikes.get(1).leftVolume<strikes.get(1).rightVolume);
   assertTrue(strikes.get(1).rightVolume<strikes.get(0).leftVolume);
   KeyAntV42Test.layout(panel,400,100);tap(panel,100,80);
   shadow.clearPlayed();Shadows.shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(750));
   assertFalse(shadow.wasResourcePlayed(sample));
   manager.onRingerModeChanged(true);manager.synthPulse(1,1,0);assertFalse(shadow.wasResourcePlayed(sample));
   manager.onRingerModeChanged(false);
   audio.setRingerMode(android.media.AudioManager.RINGER_MODE_SILENT);manager.synthPulse(1,1,0);
   assertFalse(shadow.wasResourcePlayed(sample));
   audio.setRingerMode(android.media.AudioManager.RINGER_MODE_NORMAL);
   prefs.edit().putBoolean("ka_synth_play722",false).apply();
   KeyAntV42Test.layout(panel,400,100);tap(panel,60,80);assertFalse(shadow.wasResourcePlayed(sample));
   panel.resetSession();assertEquals("iphone",KeyAntPrefs.text(f.c,"sound",""));
  }
 }
}
