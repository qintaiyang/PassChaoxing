package com.chaoxing.libhtmleditor.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.C0264s;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41243d;
import tg.C40300s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.libhtmleditor.dao.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7681c extends C40300s {

    /* renamed from: b */
    public static C7681c f24883b;

    /* renamed from: c */
    public static final InterfaceC6764d<EditorData> f24884c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.dao.c$a */
    public class a extends AbstractC6762b<EditorData> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.dao.c$a$a, reason: collision with other inner class name */
        public class C42063a extends C2815a<ArrayList<String>> {
            public C42063a() {
            }
        }

        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public EditorData mo4261a(Cursor cursor) throws SQLiteException {
            EditorData editorData = new EditorData();
            editorData.setId(m24593h(cursor, "id"));
            editorData.setTitle(m24593h(cursor, "title"));
            editorData.setContent(m24593h(cursor, "content"));
            editorData.setDescribe(m24593h(cursor, C7682d.f24890h));
            editorData.setImgList((ArrayList) C41243d.m166798a().m107936s(m24593h(cursor, C7682d.f24891i), new C42063a().m2969g()));
            editorData.setAttachmentListStr(m24593h(cursor, C7682d.f24892j));
            return editorData;
        }
    }

    /* renamed from: h */
    public boolean m29078h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C7683e.f24897o, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C7683e.f24897o, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: n */
    public boolean m29081n(EditorData editorData) {
        long jInsertOrThrow;
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM29074g = m29074g(editorData);
                long jCurrentTimeMillis = System.currentTimeMillis();
                contentValuesM29074g.put("create_time", Long.valueOf(jCurrentTimeMillis));
                contentValuesM29074g.put("update_time", Long.valueOf(jCurrentTimeMillis));
                jInsertOrThrow = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insertOrThrow(C7683e.f24897o, null, contentValuesM29074g) : NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM163641i, C7683e.f24897o, null, contentValuesM29074g);
            } catch (SQLiteException e11) {
                C6335d.m22917b().m22960c("----SqliteEditorDataDraftDao-----insert===" + e11.getMessage());
                jInsertOrThrow = -1;
            } finally {
            }
            z11 = jInsertOrThrow > 0;
        }
        return z11;
    }

    /* renamed from: o */
    public boolean m29082o(EditorData editorData) {
        synchronized (this) {
            try {
                if (editorData == null) {
                    return false;
                }
                if (exist(editorData.getId())) {
                    return m29084q(editorData);
                }
                return m29081n(editorData);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public boolean m29084q(EditorData editorData) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM29074g = m29074g(editorData);
                contentValuesM29074g.put("update_time", Long.valueOf(System.currentTimeMillis()));
                String strM29077m = m29077m();
                String[] strArr = {editorData.getId()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C7683e.f24897o, contentValuesM29074g, strM29077m, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C7683e.f24897o, contentValuesM29074g, strM29077m, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: g */
    private ContentValues m29074g(EditorData editorData) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", editorData.getId());
        contentValues.put("title", editorData.getTitle());
        contentValues.put("content", editorData.getContent());
        contentValues.put(C7682d.f24890h, editorData.getDescribe());
        contentValues.put(C7682d.f24891i, C41243d.m166798a().m107913D(editorData.getImgList()));
        contentValues.put(C7682d.f24892j, editorData.getAttachmentListStr());
        return contentValues;
    }

    /* renamed from: k */
    public static synchronized C7681c m29075k(Context context) {
        try {
            if (f24883b == null) {
                f24883b = new C7681c(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f24883b;
    }

    /* renamed from: l */
    private String m29076l() {
        return C7683e.f24897o;
    }

    /* renamed from: m */
    private String m29077m() {
        return "id = ?";
    }

    /* renamed from: i */
    public List<EditorData> m29079i() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C7683e.f24897o, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C7683e.f24897o, null, null, null, null, null, null), f24884c);
    }

    /* renamed from: j */
    public EditorData m29080j(String str) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM29077m = m29077m();
        String[] strArr = {str};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C7683e.f24897o, null, strM29077m, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C7683e.f24897o, null, strM29077m, strArr, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return (EditorData) get(cursorQuery, f24884c);
    }

    /* renamed from: p */
    public boolean m29083p(String str) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        String strM29077m = m29077m();
        String[] strArr = {str};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C7683e.f24897o, strM29077m, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C7683e.f24897o, strM29077m, strArr)) > 0;
    }

    public C7681c(Context context) {
        super(context);
    }

    public boolean exist(String str) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM29076l = m29076l();
        String[] strArr = {"id"};
        String strM29077m = m29077m();
        String[] strArr2 = {str};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM29076l, strArr, strM29077m, strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM29076l, strArr, strM29077m, strArr2, null, null, null);
        }
        return exist(cursorQuery);
    }
}
