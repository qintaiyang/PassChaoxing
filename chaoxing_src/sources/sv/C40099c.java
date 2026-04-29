package sv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: sv.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40099c {

    /* renamed from: a */
    public SQLiteDatabase f146159a;

    /* renamed from: b */
    public C40098b f146160b;

    /* renamed from: c */
    public final String f146161c = C40099c.class.getSimpleName();

    /* renamed from: a */
    public void m163012a() {
        if (this.f146159a.isOpen()) {
            this.f146160b.m163007e();
        }
    }

    /* renamed from: b */
    public boolean m163013b(String uuid) {
        if (!this.f146159a.isOpen()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        String[] strArr = {uuid};
        int iDelete = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C40097a.c.f146139a, "uuid = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C40097a.c.f146139a, "uuid = ?", strArr);
        C6335d.m22919d().mo22909i(this.f146161c, "sqlite library delete " + iDelete);
        return iDelete > 0;
    }

    /* renamed from: c */
    public boolean m163014c() {
        if (!this.f146159a.isOpen()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C40097a.c.f146139a, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C40097a.c.f146139a, null, null)) > 0;
    }

    /* renamed from: d */
    public boolean m163015d(String uuid) {
        if (!this.f146159a.isOpen()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        String[] strArr = {uuid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C40097a.c.f146139a, null, "uuid = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C40097a.c.f146139a, null, "uuid = ?", strArr, null, null, null);
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public OpdsLibraryInfo m163016e(String uuid) {
        if (!this.f146159a.isOpen()) {
            return null;
        }
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        String[] strArr = {String.valueOf(uuid)};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C40097a.c.f146139a, null, "uuid = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C40097a.c.f146139a, null, "uuid = ?", strArr, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        OpdsLibraryInfo opdsLibraryInfo = new OpdsLibraryInfo();
        if (cursorQuery.moveToFirst()) {
            opdsLibraryInfo.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
            opdsLibraryInfo.setTitle(cursorQuery.getString(cursorQuery.getColumnIndex("title")));
            opdsLibraryInfo.setSummary(cursorQuery.getString(cursorQuery.getColumnIndex("summary")));
            opdsLibraryInfo.setMainUrl(cursorQuery.getString(cursorQuery.getColumnIndex("main")));
            opdsLibraryInfo.setSearchUrl(cursorQuery.getString(cursorQuery.getColumnIndex(C40097a.c.f146145g)));
        }
        cursorQuery.close();
        return opdsLibraryInfo;
    }

    /* renamed from: f */
    public List<OpdsLibraryInfo> m163017f() {
        ArrayList arrayList = new ArrayList();
        if (this.f146159a.isOpen()) {
            SQLiteDatabase sQLiteDatabase = this.f146159a;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C40097a.c.f146139a, null, null, null, null, null, " morder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabase, C40097a.c.f146139a, null, null, null, null, null, " morder DESC");
            if (cursorQuery != null) {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (cursorQuery.moveToNext()) {
                    OpdsLibraryInfo opdsLibraryInfo = new OpdsLibraryInfo();
                    opdsLibraryInfo.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
                    opdsLibraryInfo.setTitle(cursorQuery.getString(cursorQuery.getColumnIndex("title")));
                    opdsLibraryInfo.setSummary(cursorQuery.getString(cursorQuery.getColumnIndex("summary")));
                    opdsLibraryInfo.setMainUrl(cursorQuery.getString(cursorQuery.getColumnIndex("main")));
                    opdsLibraryInfo.setSearchUrl(cursorQuery.getString(cursorQuery.getColumnIndex(C40097a.c.f146145g)));
                    arrayList.add(opdsLibraryInfo);
                }
                cursorQuery.close();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public int m163018g() {
        if (!this.f146159a.isOpen()) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C40097a.c.f146139a, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C40097a.c.f146139a, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return 0;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count;
    }

    /* renamed from: h */
    public boolean m163019h(OpdsLibraryInfo library) {
        if (!this.f146159a.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", library.getTitle());
        contentValues.put("summary", library.getSummary());
        contentValues.put("main", library.getMainUrl());
        contentValues.put("uuid", library.getUuid());
        contentValues.put(C40097a.c.f146145g, library.getSearchUrl());
        contentValues.put(C40097a.c.f146146h, Integer.valueOf(library.getOrder()));
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        int iInsert = (int) (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(C40097a.c.f146139a, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, C40097a.c.f146139a, null, contentValues));
        C6335d.m22919d().mo22909i(this.f146161c, "sqlite library insert " + iInsert);
        return iInsert > 0;
    }

    /* renamed from: j */
    public boolean m163021j(OpdsLibraryInfo library) {
        if (!this.f146159a.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", library.getTitle());
        contentValues.put("summary", library.getSummary());
        contentValues.put("main", library.getMainUrl());
        contentValues.put(C40097a.c.f146145g, library.getSearchUrl());
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        String[] strArr = {library.getUuid()};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(C40097a.c.f146139a, contentValues, "uuid = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, C40097a.c.f146139a, contentValues, "uuid = ?", strArr)) > 0;
    }

    /* renamed from: k */
    public boolean m163022k(OpdsLibraryInfo library) {
        if (!this.f146159a.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", library.getTitle());
        SQLiteDatabase sQLiteDatabase = this.f146159a;
        String[] strArr = {library.getUuid()};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(C40097a.c.f146139a, contentValues, "uuid = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, C40097a.c.f146139a, contentValues, "uuid = ?", strArr)) > 0;
    }

    public C40099c(Context context) {
        C40098b c40098b = new C40098b(context);
        this.f146160b = c40098b;
        try {
            this.f146159a = c40098b.m163011i();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public boolean m163020i(OpdsLibraryInfo libraryInfo) {
        if (m163015d(libraryInfo.getUuid())) {
            return m163021j(libraryInfo);
        }
        return m163019h(libraryInfo);
    }
}
