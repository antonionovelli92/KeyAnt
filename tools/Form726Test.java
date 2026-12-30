// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.view.*;
import android.view.inputmethod.*;
import static android.text.InputType.*;
import helium314.keyboard.latin.*;
import helium314.keyboard.latin.settings.Settings;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.*;
import org.robolectric.util.ReflectionHelpers;
import java.util.*;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35,qualifiers="w400dp-h900dp-port-mdpi",shadows={helium314.keyboard.ShadowInputMethodManager2.class})
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class Form726Test {
    private final KeyAntAccess706Test fixture=new KeyAntAccess706Test();
    private KeyAnt702Test f;
    private KeyAntBar bar;
    private TypingBarState intent;
    @Before public void setup(){
        fixture.setup(); f=fixture.getF(); f.getActivity().visible();
        var lock=Shadows.shadowOf(f.getC().getSystemService(android.app.KeyguardManager.class));
        lock.setKeyguardLocked(false);lock.setIsDeviceLocked(false);
        bar=f.getStrip().getRootView().findViewById(R.id.keyant_bar);
        intent=ReflectionHelpers.getField(f.getIme(),"mTypingBar");
        f.getEditor().packageName="test.browser";
        f.getEditor().hintText="Inserisci codice fiscale";
        KeyAntPrefs.get(f.getC()).edit().putBoolean(Settings.PREF_BIGRAM_PREDICTIONS,false).apply();
    }
    @After public void close(){fixture.close();}
    private void form(int flags,boolean full){
        f.getEditor().inputType=TYPE_CLASS_TEXT|flags;
        Settings.getInstance().loadSettings(f.getC(),Locale.ITALIAN,new InputAttributes(f.getEditor(),full,f.getC().getPackageName()));
        intent.typed(100);
        f.getIme().setNeutralSuggestionStrip();
    }
    private void tools(){
        KeyAntV56Test.assertTools(f.getStrip(),true);
        assertTrue(bar.toolsAlreadyIn(f.getStrip().findViewById(R.id.suggestions_strip)));
        assertTrue(fixture.labels(fixture.visible()).contains("Altri comandi"));
        assertTrue(intent.writing());
    }
    @Test public void formToMoreToInfo() throws Exception {
        View content=f.getActivity().get().findViewById(android.R.id.content);
        content.setPadding(0,420,0,0);
        KeyAntV42Test.layout(content,400,860);
        Shadows.shadowOf(android.os.Looper.getMainLooper()).idle();
        form(TYPE_TEXT_VARIATION_WEB_EDIT_TEXT|TYPE_TEXT_FLAG_NO_SUGGESTIONS,false);
        tools();
        ArrayList<View> buttons=new ArrayList<>();
        fixture.visible().findViewsWithText(buttons,"Altri comandi",View.FIND_VIEWS_WITH_CONTENT_DESCRIPTION);
        assertEquals(1,buttons.size());
        assertTrue(buttons.get(0).performClick());
        View tile=bar.getRootView().findViewWithTag("tool-tile:info");
        assertNotNull(tile);assertTrue(tile.performClick());
        InfoCard712 info=ReflectionHelpers.getField(bar,"info");
        assertNotNull(info);
        var io=(java.util.concurrent.ExecutorService)ReflectionHelpers.getStaticField(InfoStore712.class,"IO");
        io.submit(()->{}).get(5,java.util.concurrent.TimeUnit.SECONDS);
        Shadows.shadowOf(android.os.Looper.getMainLooper()).idle();
        android.widget.PopupWindow popup=ReflectionHelpers.getField(info,"popup");
        assertNotNull(popup);assertTrue(popup.isShowing());
        // Add a synthetic row through the production card factory, without a real vault.
        String fake="TEST-0000-DEMO";
        var body=info.create(List.of(new InfoStore712.Entry("Documento","info_id",fake)));
        assertFalse(fixture.labels(body).contains(fake));
        var rows=(ViewGroup)((ViewGroup)body.getChildAt(0)).getChildAt(0);
        rows.getChildAt(0).performClick();
        var clip=f.getClipboard().getPrimaryClip();
        assertNotNull(clip);
        assertEquals(fake,clip.getItemAt(0).getText().toString());
        assertTrue(clip.getDescription().getExtras().getBoolean(android.content.ClipDescription.EXTRA_IS_SENSITIVE));
        assertTrue(InfoStore712.owns(clip));
        org.mockito.Mockito.verify(f.getIme(),org.mockito.Mockito.never()).onTextInput(fake);
        ReflectionHelpers.setField(clip.getDescription(),"mTimeStamp",System.currentTimeMillis());
        f.getHistory().onPrimaryClipChanged();
        View offer=f.getHistory().getClipboardSuggestionView(f.getEditor(),new android.widget.FrameLayout(f.getC()));
        assertTrue(offer instanceof PastePill);
        assertFalse(fixture.labels(offer).contains(fake));
        fixture.capsule(offer).performClick();
        org.mockito.Mockito.verify(f.getIme()).onTextInput(fake);
    }
}
