package ht;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.video.database.SSVideoCategoryBean;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.sql.SQLException;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33690e {

    /* renamed from: c */
    public static C33690e f128982c;

    /* renamed from: a */
    public SQLiteDatabase f128983a;

    /* renamed from: b */
    public C33687b f128984b;

    /* renamed from: a */
    public synchronized boolean m136348a() {
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = this.f128983a;
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.g.f128959a, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.g.f128959a, null, null)) > 0;
    }

    /* renamed from: b */
    public synchronized boolean m136349b(String categoryId) {
        SQLiteDatabase sQLiteDatabase;
        String[] strArr;
        try {
            sQLiteDatabase = this.f128983a;
            strArr = new String[]{categoryId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.g.f128959a, "category_id = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.g.f128959a, "category_id = ?", strArr)) > 0;
    }

    /* renamed from: i */
    public synchronized long m136355i(SSVideoCategoryBean cateBean) {
        SQLiteDatabase sQLiteDatabase;
        ContentValues contentValuesM136354h;
        try {
            sQLiteDatabase = this.f128983a;
            contentValuesM136354h = m136354h(cateBean);
        } catch (Throwable th2) {
            throw th2;
        }
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(C33688c.g.f128959a, "category_id", contentValuesM136354h) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, C33688c.g.f128959a, "category_id", contentValuesM136354h);
    }

    /* renamed from: g */
    public static C33690e m136347g(Context context) {
        if (f128982c == null) {
            f128982c = new C33690e(context.getApplicationContext());
        }
        return f128982c;
    }

    /* renamed from: c */
    public LinkedList<SSVideoCategoryBean> m136350c() {
        SQLiteDatabase sQLiteDatabase = this.f128983a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.g.f128959a, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.g.f128959a, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList<SSVideoCategoryBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.addFirst(m136353f(cursorQuery));
        }
        return linkedList;
    }

    /* renamed from: d */
    public SSVideoCategoryBean m136351d(String cateId) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128983a;
        String[] strArr = {cateId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.g.f128959a, null, "category_id = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.g.f128959a, null, "category_id = ?", strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoCategoryBeanM136353f = cursorQuery.moveToFirst() ? m136353f(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoCategoryBeanM136353f;
    }

    /* renamed from: e */
    public LinkedList<SSVideoCategoryBean> m136352e(String cateName) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128983a;
        String[] strArr = {cateName};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.g.f128959a, null, "category_name = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.g.f128959a, null, "category_name = ?", strArr, null, null, null);
        LinkedList<SSVideoCategoryBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.addFirst(m136353f(cursorQuery));
        }
        cursorQuery.close();
        return linkedList;
    }

    /* renamed from: f */
    public SSVideoCategoryBean m136353f(Cursor cursor) {
        SSVideoCategoryBean sSVideoCategoryBean = new SSVideoCategoryBean();
        sSVideoCategoryBean.setStrCateId(cursor.getString(cursor.getColumnIndex("category_id")));
        sSVideoCategoryBean.setStrCateName(cursor.getString(cursor.getColumnIndex(C33688c.g.f128961c)));
        return sSVideoCategoryBean;
    }

    /* renamed from: h */
    public ContentValues m136354h(SSVideoCategoryBean categoryBean) {
        ContentValues contentValues = new ContentValues();
        if (categoryBean.getStrCateId() != null) {
            contentValues.put("category_id", categoryBean.getStrCateId());
        }
        if (categoryBean.getStrCateName() != null) {
            contentValues.put(C33688c.g.f128961c, categoryBean.getStrCateName());
        }
        return contentValues;
    }

    public C33690e(Context context) {
        C33687b c33687b = new C33687b(context);
        this.f128984b = c33687b;
        try {
            this.f128983a = c33687b.m136340m();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
    }
}
