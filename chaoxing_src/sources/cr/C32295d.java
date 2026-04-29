package cr;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import br.C3013a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.reader.pdz.bean.Book;
import gr.C33381a;
import gr.C33382b;
import p855p9.C38962a;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cr.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32295d {

    /* renamed from: b */
    public static final String f124640b = "d";

    /* renamed from: a */
    public ContentResolver f124641a = C8104e.m30969l().m30979m().getContentResolver();

    /* renamed from: b */
    public boolean m131639b(C39599g bookStorage) {
        try {
            if (!C3013a.m4574b().m4577d(bookStorage.m160736r())) {
                return false;
            }
            if (m131638a(bookStorage.m160736r()) == null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("ssid", bookStorage.m160736r());
                contentValues.put("pageType", Integer.valueOf(bookStorage.m160726h().m160674g()));
                contentValues.put("pageNo", Integer.valueOf(bookStorage.m160726h().m160673f()));
                contentValues.put("fromType", Integer.valueOf(C33381a.m135245a(bookStorage)));
                contentValues.put("extInfo", bookStorage.m160741w() ? bookStorage.m160722d() : bookStorage.m160721c().getBookPath());
                long jCurrentTimeMillis = System.currentTimeMillis();
                contentValues.put("insertTime", Long.valueOf(jCurrentTimeMillis));
                contentValues.put("updateTime", Long.valueOf(jCurrentTimeMillis));
                this.f124641a.insert(C33382b.m135262g(), contentValues);
                return true;
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("ssid", bookStorage.m160736r());
            contentValues2.put("pageType", Integer.valueOf(bookStorage.m160726h().m160674g()));
            contentValues2.put("pageNo", Integer.valueOf(bookStorage.m160726h().m160673f()));
            contentValues2.put("fromType", Integer.valueOf(C33381a.m135245a(bookStorage)));
            contentValues2.put("extInfo", bookStorage.m160741w() ? bookStorage.m160722d() : bookStorage.m160721c().getBookPath());
            contentValues2.put("updateTime", Long.valueOf(System.currentTimeMillis()));
            this.f124641a.update(C33382b.m135262g(), contentValues2, "ssid=?", new String[]{bookStorage.m160736r() + ""});
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public Book m131638a(String ssid) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.f124641a.query(Uri.withAppendedPath(C33382b.m135262g(), ssid + ""), null, "ssid=?", new String[]{ssid + ""}, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                Book book = new Book();
                book.setSsId(cursorQuery.getString(C38962a.m158925a(cursorQuery, "_id")));
                book.setBookType(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "bookType")));
                book.setBookPath(cursorQuery.getString(C38962a.m158925a(cursorQuery, "bookPath")));
                book.setTitle(cursorQuery.getString(C38962a.m158925a(cursorQuery, "title")));
                book.setAuthor(cursorQuery.getString(C38962a.m158925a(cursorQuery, "author")));
                cursorQuery.close();
                return book;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
