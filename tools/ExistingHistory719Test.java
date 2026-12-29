// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import android.database.sqlite.SQLiteDatabase;
import helium314.keyboard.latin.database.ClipboardDao;
import helium314.keyboard.latin.database.Database;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35, shadows={helium314.keyboard.ShadowInputMethodManager2.class})
public class ExistingHistory719Test {
    @Test public void existingSchemaSurvivesReopensAndNewCopies() {
        var app=RuntimeEnvironment.getApplication();
        var file=app.getDatabasePath("heliboard.db");
        assertFalse(file.exists());
        String prefix="Caff\u00e8 \u2014 c'\u00e8\n\ud83d\udcce ";
        long stamp=System.currentTimeMillis();
        // Prepopulate the schema used by 0.7.18 without invoking the new helper.
        try (var db=SQLiteDatabase.openOrCreateDatabase(file,null)) {
            db.execSQL("CREATE TABLE CLIPBOARD (ID INTEGER PRIMARY KEY, TIMESTAMP INTEGER NOT NULL, PINNED TINYINT NOT NULL, TEXT TEXT)");
            db.setVersion(1);
            for (int id=1;id<=100;id++) db.execSQL("INSERT INTO CLIPBOARD VALUES (?,?,?,?)",
                new Object[]{id,stamp-id,id%4==0?1:0,prefix+id});
        }
        for (int pass=0;pass<3;pass++) {
            var d=ClipboardDao.Companion.getInstance(app);
            assertNotNull(d);
            assertEquals(pass==0?100:101,d.count());
            for(int id=1;id<=100;id++){
                assertEquals(prefix+id,d.get(id).getText().toString());
                assertEquals(id%4==0,d.get(id).isPinned());
            }
            d.addClip(stamp+pass,false,"extra");
            assertEquals(101,d.count());
            app.onTerminate();
        }
        try(var db=SQLiteDatabase.openDatabase(file.getPath(),null,SQLiteDatabase.OPEN_READONLY);
            var cursor=db.rawQuery("PRAGMA integrity_check",null)) {
            assertEquals(1,db.getVersion());
            assertTrue(cursor.moveToFirst());
            assertEquals("ok",cursor.getString(0));
        }
    }
}
