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
public class PillProbe718 {
    private static void send(OtpListener listener,String pkg,String body,long age){
        Notification n=new Notification();
        n.extras=new Bundle();
        n.extras.putCharSequence(Notification.EXTRA_TEXT,body);
        var sbn=mock(StatusBarNotification.class);
        when(sbn.getPackageName()).thenReturn(pkg);
        when(sbn.getPostTime()).thenReturn(System.currentTimeMillis()-age);
        when(sbn.getNotification()).thenReturn(n);
        listener.onNotificationPosted(sbn);
        Shadows.shadowOf(Looper.getMainLooper()).idle();
    }
    private static View visible(KeyAnt702Test f){
        return ReflectionHelpers.callInstanceMethod(f,"visible");
    }
    private static View capsule(KeyAnt702Test f,View v){
        return ReflectionHelpers.callInstanceMethod(f,"capsule",ReflectionHelpers.ClassParameter.from(View.class,v));
    }
    @Test public void burstAcrossFiveSourcesKeepsOnlyLatestAction(){
        var f=new KeyAnt702Test();
        f.setup();
        var listener=Robolectric.setupService(OtpListener.class);
        try{
            boolean initial=ReflectionHelpers.callInstanceMethod(f,"response",ReflectionHelpers.ClassParameter.from(boolean.class,false));
            assertTrue(initial);
            View original=visible(f);
            String[] sources={"com.google.android.apps.messaging","com.samsung.android.messaging","com.whatsapp","com.google.android.gm","com.microsoft.office.outlook"};
            String[] bodies={"PayPal: il tuo codice di sicurezza e' 007\u202f510","OTP 007-511","Codice di verifica 007 512","Security code: 007513","Your sign-in code is 007514"};
            View old=null;
            for(int i=0;i<sources.length;i++){
                send(listener,sources[i],bodies[i],0);
                assertTrue(sources[i],visible(f) instanceof PastePill);
                if(old!=null)old.performClick();
                verify(f.getIme(),never()).onTextInput(anyString());
                assertEquals("00751"+i,OtpStore.current(f.getC()).value);
                old=capsule(f,visible(f));
            }
            send(listener,sources[0],"OTP 123456",300001);
            send(listener,sources[1],"Codice promozionale 998877",0);
            send(listener,sources[2],"Totale EUR 123456",0);
            assertEquals("007514",OtpStore.current(f.getC()).value);
            old.performClick();
            verify(f.getIme(),times(1)).onTextInput("007514");
            assertSame(original,visible(f));
            assertNull(OtpStore.current(f.getC()));
        }finally{listener.onDestroy();f.close();}
    }
    @Test public void groupedMailIgnoresOldOtpAndHiddenMessage(){
        var n=new Notification();
        n.extras=new Bundle();
        n.extras.putCharSequenceArray(Notification.EXTRA_TEXT_LINES,new String[]{"OTP 765432","Preventivo 101101"});
        assertNull(OtpListener.extract(n));
        n.extras.clear();
        n.extras.putCharSequence(Notification.EXTRA_TITLE,"OTP 765432");
        n.extras.putCharSequence(Notification.EXTRA_TEXT,"Contenuto nascosto");
        assertNull(OtpListener.extract(n));
        n.extras.clear();
        n.extras.putCharSequence(Notification.EXTRA_BIG_TEXT,"Codice ordine 123456. Codice di verifica 031\u2011527");
        assertEquals("031527",OtpListener.extract(n));
    }
    @Test public void switchEditorsWithEffectsAndRedeemOnlyOnTap(){
        var f=new KeyAntV612Test();
        f.setup();
        try{
            doNothing().when(f.ime).onTextInput(anyString());
            KeyAntPrefs.get(f.c).edit().putBoolean("ka_pill_motion",true).putBoolean("ka_pill_pulse",true)
                .putBoolean("ka_pill_shadow711",true).putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference("iosglass718",false)).apply();
            Settings.getInstance().loadSettings(f.c);
            f.editor.packageName="com.whatsapp";
            String code="Ab12-CD34-EF56";
            f.primary(ClipData.newPlainText("test",code),System.currentTimeMillis());
            f.history.onPrimaryClipChanged();
            View current=f.offer();
            assertTrue(current instanceof PastePill);
            for(String pkg:new String[]{"com.instagram.android","com.twitter.android","com.openai.chatgpt","com.scee.psxandroid"}){
                f.editor=new EditorInfo();
                f.editor.inputType=1;
                f.editor.packageName=pkg;
                if(pkg.equals("com.scee.psxandroid"))f.editor.hintText="Inserisci il codice promozionale di 12 caratteri";
                doReturn(f.editor).when(f.ime).getCurrentInputEditorInfo();
                doReturn(mock(InputConnection.class)).when(f.ime).getCurrentInputConnection();
                View previous=current;
                current=f.offer();
                assertTrue(pkg,current instanceof PastePill);
                assertNotSame(current,previous);
                f.chip(previous).performClick();
                verify(f.ime,never()).onTextInput(anyString());
            }
            f.chip(current).performClick();
            verify(f.ime).onTextInput("Ab12CD34EF56");
            assertEquals(code,f.clipboard.getPrimaryClip().getItemAt(0).getText().toString());
            assertNull(f.offer());
        }finally{f.close();}
    }
    @Test public void haloRendersOnBothGlassVariantsAndStopsWhenDetached(){
        var f=new KeyAnt702Test();
        f.setup();
        try{
            for(boolean dark:new boolean[]{false,true}){
                KeyAntPrefs.get(f.getC()).edit().putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference("iosglass718",dark))
                    .putBoolean("ka_pill_motion",true).putBoolean("ka_pill_pulse",true).apply();
                Settings.getInstance().loadSettings(f.getC());
                var h=new PastePill.Halo(f.getC(),dark?Color.WHITE:Color.BLACK);
                h.setCallback(f.getStrip());
                h.setBounds(0,0,208,52);
                var b=Bitmap.createBitmap(208,52,Bitmap.Config.ARGB_8888);
                h.draw(new Canvas(b));
                assertTrue(Color.alpha(b.getPixel(104,26))>0);
                assertEquals(0,Color.alpha(b.getPixel(0,0)));
                h.stop();
                h.setCallback(null);
                h.draw(new Canvas(b));
                assertFalse((Boolean)ReflectionHelpers.getField(h,"scheduled"));
            }
        }finally{f.close();}
    }
}
