package cr;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.chaoxing.library.app.C8104e;
import gr.C33382b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cr.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32296e {

    /* renamed from: a */
    public ContentResolver f124642a = C8104e.m30969l().m30979m().getContentResolver();

    /* renamed from: a */
    public boolean m131640a(String ssid) {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.f124642a.query(Uri.withAppendedPath(C33382b.m135258c(), String.valueOf(ssid)), null, null, null, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            boolean zMoveToNext = cursorQuery.moveToNext();
            cursorQuery.close();
            return zMoveToNext;
        } catch (Exception unused) {
            if (0 != 0) {
                cursor.close();
            }
            return false;
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }
}
