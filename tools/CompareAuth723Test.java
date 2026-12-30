// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.*;
import android.widget.inline.InlineContentView;
import android.content.Context;
import helium314.keyboard.latin.LatinIME;
import helium314.keyboard.latin.InputAttributes;
import helium314.keyboard.latin.settings.Settings;
import java.util.*;
import java.util.function.Consumer;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import org.robolectric.util.ReflectionHelpers;
import static android.text.InputType.*;
import static android.view.inputmethod.EditorInfo.*;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/** Synthetic editors and callbacks. No accounts, app data, provider secrets or real notifications. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class CompareAuth723Test {
    static final String PS="com.scee.psxandroid";
    static final int WEB=TYPE_CLASS_TEXT|TYPE_TEXT_VARIATION_WEB_EDIT_TEXT;
    static final int PASS=TYPE_CLASS_TEXT|TYPE_TEXT_VARIATION_WEB_PASSWORD;
    static final int NUM=TYPE_CLASS_NUMBER;
    static final int PIN=NUM|TYPE_NUMBER_VARIATION_PASSWORD;
    static final int EMAIL=TYPE_CLASS_TEXT|TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS;
    final KeyAntAccess704Test ui=new KeyAntAccess704Test();
    KeyAnt702Test f;LatinIME ime;
    @Before public void setup(){ui.setup();f=ui.getF();ime=f.getIme();}
    @After public void close(){ui.close();}
    EditorInfo field(String pkg,int type,String hint,String id,int opts){
        EditorInfo e=new EditorInfo();e.packageName=pkg;e.inputType=type;e.hintText=hint;e.fieldName=id;
        e.imeOptions=opts;e.initialSelStart=e.initialSelEnd=0;return e;
    }
    void focus(EditorInfo e){
        doReturn(e).when(ime).getCurrentInputEditorInfo();
        doReturn(mock(InputConnection.class)).when(ime).getCurrentInputConnection();
        ime.setNeutralSuggestionStrip();
    }
    View auth(){return f.getStrip().findViewWithTag("keyant-authenticator");}
    void idle(){Shadows.shadowOf(Looper.getMainLooper()).idle();}
    @Test public void sonyBeforeAndAfter(){
        boolean after=Boolean.getBoolean("updated");
        for(int variation:new int[]{WEB,TYPE_CLASS_TEXT}){
            for(int action:new int[]{IME_ACTION_GO,IME_ACTION_NEXT}){
                for(boolean anon:new boolean[]{false,true}){
                    int opts=action|(anon?IME_FLAG_NO_PERSONALIZED_LEARNING:0);
                    EditorInfo e=field(PS,variation,null,null,opts);
                    focus(e);
                    assertEquals(after,auth()!=null);
                    assertFalse(ime.keyAntVerificationField706());
                    assertEquals("001 234",CopiedCode.forEditor("001 234",e));
                    e.hintText="Codice di verifica";
                    ime.refreshKeyAntExternalSuggestions();
                    assertNotNull(auth());assertTrue(ime.keyAntVerificationField706());
                    e.hintText="Codice promozionale";
                    ime.refreshKeyAntExternalSuggestions();assertNull(auth());
                    e.hintText=null;e.fieldName="2sv";
                    ime.refreshKeyAntExternalSuggestions();assertEquals(after,auth()!=null);
                    e.fieldName=null;e.packageName="example.browser.webview";ime.refreshKeyAntExternalSuggestions();
                    assertNull(auth());
                }
            }
        }
        verify(ime,never()).onTextInput(anyString());
        System.out.println("40 checks, updated="+after);
    }
    @Test public void missingAppAndPreferenceChanges(){
        KeyAntPrefs.get(ime).edit().putString("ka_authenticator_app","example.missing").apply();
        focus(field(PS,WEB,"Codice di verifica",null,IME_ACTION_GO));
        assertNull(auth());
        String pkg=AuthenticatorBridge700.MICROSOFT;
        android.content.pm.ResolveInfo info=new android.content.pm.ResolveInfo();
        info.activityInfo=new android.content.pm.ActivityInfo();
        info.activityInfo.packageName=pkg;info.activityInfo.name=pkg+".Main";
        info.activityInfo.applicationInfo=new android.content.pm.ApplicationInfo();
        info.activityInfo.applicationInfo.packageName=pkg;
        Shadows.shadowOf(f.getC().getPackageManager()).addResolveInfoForIntent(
            new android.content.Intent(android.content.Intent.ACTION_MAIN).addCategory(android.content.Intent.CATEGORY_LAUNCHER).setPackage(pkg),info);
        KeyAntPrefs.get(ime).edit().putString("ka_authenticator_app",pkg).apply();
        ime.refreshKeyAntExternalSuggestions();
        assertTrue(ui.labels(auth()).contains("Microsoft Authenticator"));
        ime.chooseKeyAntAccess706("hidden");assertNull(auth());
        ime.chooseKeyAntAccess706("auto");assertNotNull(auth());
        KeyAntPrefs.get(ime).edit().putString("ka_authenticator_app",AuthenticatorBridge700.GOOGLE).apply();
        ime.refreshKeyAntExternalSuggestions();
        assertTrue(ui.labels(auth()).contains("Google Authenticator"));
        verify(ime,never()).onTextInput(anyString());
    }
    @Test public void sonyStripAcrossWidthsAndPalettes() throws Exception {
        for(boolean dark:new boolean[]{false,true}){
            KeyAntPrefs.get(ime).edit().putString(Settings.PREF_THEME_COLORS,ThemeCatalog.preference("ref91_nuphy",dark)).apply();
            Settings.getInstance().loadSettings(f.getC());
            Settings.getValues().mColors.setBackground(f.getStrip(),helium314.keyboard.latin.common.ColorType.STRIP_BACKGROUND);
            for(int width:new int[]{280,320,344,360,400,480,600,760,820,960}){
                focus(field(PS,WEB,"Codice di verifica",null,IME_ACTION_GO));
                android.graphics.Bitmap b=KeyAntV63Test.render(f.getStrip(),width,52);
                View chip=((ViewGroup)((ViewGroup)auth()).getChildAt(1)).getChildAt(0);
                android.graphics.Rect r=new android.graphics.Rect();
                chip.getDrawingRect(r); f.getStrip().offsetDescendantRectToMyCoords(chip,r);
                assertTrue(r.toString(),r.left>=44 && r.right<=width-44 && r.height()>=36);
                assertEquals(width/2f,r.exactCenterX(),1f);
                if(System.getProperty("inspect")!=null&&(width==320||width==760)){
                    try(var out=new java.io.FileOutputStream(new java.io.File(System.getProperty("inspect"),"strip-"+dark+"-"+width+".png"))){
                        b.compress(android.graphics.Bitmap.CompressFormat.PNG,100,out);
                    }
                }
            }
        }
    }
}
