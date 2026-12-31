// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.app.Notification;
import android.content.ClipData;
import android.graphics.*;
import android.view.*;
import android.view.inputmethod.*;
import android.os.*;
import android.service.notification.StatusBarNotification;
import helium314.keyboard.latin.settings.Settings;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import org.robolectric.util.ReflectionHelpers;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-port-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class PillColor736Test {
    @Test public void pulseAndRgbAcrossAllStyles(){
        var f=new KeyAnt702Test();
        f.setup();
        int n=0;
        try{
            var p=KeyAntPrefs.get(f.getC());
            for(boolean dark:new boolean[]{false,true}){
                p.edit().putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference("iosglass718",dark))
                    .putBoolean("ka_pill_motion",true).putString("ka_rgb","wave").putString("ka_rgb_color_choice","custom").apply();
                Settings.getInstance().loadSettings(f.getC());
                for(String style:new String[]{"classic","bubble","drop"})
                for(boolean pulse:new boolean[]{false,true})
                for(boolean rgb:new boolean[]{false,true}){
                    Bitmap prior=null;
                    for(int color:new int[]{Color.RED,Color.GREEN,Color.BLUE}){
                        p.edit().putString("ka_paste_surface",style).putBoolean("ka_pill_pulse",pulse)
                            .putBoolean("ka_rgb_enabled",rgb).putInt("ka_rgb_color",color).apply();
                        var h=new PastePill.Halo(f.getC(),dark?Color.WHITE:Color.BLACK,true,null);
                        h.setCallback(f.getStrip());h.setBounds(0,0,208,40);
                        var b=Bitmap.createBitmap(208,40,Bitmap.Config.ARGB_8888);
                        h.draw(new Canvas(b));
                        assertTrue(Color.alpha(b.getPixel(104,20))>0);
                        assertEquals(0,Color.alpha(b.getPixel(0,0)));
                        if(rgb)assertEquals(color,ThemeAccent.color(f.getC()));
                        if(prior!=null&&!pulse)assertEquals(style,!rgb,prior.sameAs(b));
                        prior=b.copy(Bitmap.Config.ARGB_8888,false);
                        h.stop();h.setCallback(null);h.draw(new Canvas(b));
                        assertFalse((Boolean)ReflectionHelpers.getField(h,"scheduled"));
                        n++;
                    }
                }
            }
            assertEquals(72,n);
        }finally{f.close();}
    }
}
