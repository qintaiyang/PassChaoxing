package cr;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.chaoxing.reader.pdz.bean.Book;
import gr.C33382b;
import java.util.HashMap;
import java.util.Map;
import p855p9.C38962a;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cr.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32292a {

    /* renamed from: a */
    public ContentResolver f124571a;

    /* renamed from: c */
    public boolean m131627c(String ssid) {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.f124571a.query(Uri.withAppendedPath(C33382b.m135257b(), ssid), null, null, null, null);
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

    /* renamed from: a */
    public Map<String, Object> m131625a(String str) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        HashMap map = null;
        try {
            cursorQuery = this.f124571a.query(Uri.withAppendedPath(C33382b.m135257b(), String.valueOf(str)), null, null, null, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
            try {
                if (cursorQuery.moveToNext()) {
                    HashMap map2 = new HashMap();
                    map2.put("ssid", cursorQuery.getString(C38962a.m158925a(cursorQuery, "_id")));
                    map2.put("title", cursorQuery.getString(C38962a.m158925a(cursorQuery, "title")));
                    map2.put("author", cursorQuery.getString(C38962a.m158925a(cursorQuery, "author")));
                    map2.put("booktype", Integer.valueOf(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "bookType"))));
                    map2.put("bookpath", cursorQuery.getString(C38962a.m158925a(cursorQuery, "bookPath")));
                    map2.put("md5", cursorQuery.getString(C38962a.m158925a(cursorQuery, "md5")));
                    map2.put("pageurl", cursorQuery.getString(C38962a.m158925a(cursorQuery, "pageUrl")));
                    map = map2;
                }
                cursorQuery.close();
                return map;
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public C32292a(Context context) {
        this.f124571a = context.getContentResolver();
    }

    /* renamed from: b */
    public boolean m131626b(C39599g bookStorage) {
        Book bookM160721c = bookStorage.m160721c();
        if (!m131627c(bookM160721c.getSsId())) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", bookM160721c.getTitle());
            contentValues.put("author", bookM160721c.getAuthor());
            contentValues.put("subject", bookM160721c.getSubject());
            contentValues.put("publisher", bookM160721c.getPublisher());
            contentValues.put("publishdate", bookM160721c.getPublishdate());
            contentValues.put("pageNum", Integer.valueOf(bookStorage.m160733o()));
            contentValues.put("_id", bookM160721c.getSsId());
            contentValues.put("startPage", Integer.valueOf(bookStorage.m160737s()));
            contentValues.put("bookType", Integer.valueOf(bookM160721c.getBookType()));
            contentValues.put("bookPath", bookM160721c.getBookPath());
            contentValues.put("bookSource", Integer.valueOf(bookM160721c.getBook_source()));
            if (bookM160721c.getCover() != null) {
                contentValues.put("cover", bookM160721c.getCover());
            }
            contentValues.put("md5", bookM160721c.getMd5());
            contentValues.put("pageUrl", bookM160721c.getPageUrl());
            try {
                this.f124571a.insert(C33382b.m135256a(), contentValues);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m131628d(C39599g bookStorage) {
        Book bookM160721c = bookStorage.m160721c();
        if (m131627c(bookM160721c.getSsId())) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", bookM160721c.getTitle());
            contentValues.put("author", bookM160721c.getAuthor());
            contentValues.put("subject", bookM160721c.getSubject());
            contentValues.put("publisher", bookM160721c.getPublisher());
            contentValues.put("publishdate", bookM160721c.getPublishdate());
            contentValues.put("_id", bookM160721c.getSsId());
            contentValues.put("pageNum", Integer.valueOf(bookStorage.m160733o()));
            contentValues.put("startPage", Integer.valueOf(bookStorage.m160726h().m160673f()));
            contentValues.put("bookType", Integer.valueOf(bookM160721c.getBookType()));
            contentValues.put("bookPath", bookM160721c.getBookPath());
            contentValues.put("bookSource", Integer.valueOf(bookM160721c.getBook_source()));
            if (bookM160721c.getCover() != null) {
                contentValues.put("cover", bookM160721c.getCover());
            }
            contentValues.put("md5", bookM160721c.getMd5());
            contentValues.put("pageUrl", bookM160721c.getPageUrl());
            try {
                this.f124571a.update(Uri.withAppendedPath(C33382b.m135257b(), String.valueOf(bookM160721c.getSsId())), contentValues, null, null);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }
}
