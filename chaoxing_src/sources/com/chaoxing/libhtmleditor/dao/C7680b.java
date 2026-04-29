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
/* renamed from: com.chaoxing.libhtmleditor.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7680b extends C40300s {

    /* renamed from: b */
    public static C7680b f24880b;

    /* renamed from: c */
    public static final InterfaceC6764d<EditorData> f24881c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.dao.b$a */
    public class a extends AbstractC6762b<EditorData> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.dao.b$a$a, reason: collision with other inner class name */
        public class C42062a extends C2815a<ArrayList<String>> {
            public C42062a() {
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
            editorData.setImgList((ArrayList) C41243d.m166798a().m107936s(m24593h(cursor, C7682d.f24891i), new C42062a().m2969g()));
            editorData.setAttachmentListStr(m24593h(cursor, C7682d.f24892j));
            return editorData;
        }
    }

    /* renamed from: h */
    public boolean m29066h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C7682d.f24886d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C7682d.f24886d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: n */
    public boolean m29069n(EditorData editorData) {
        long jInsertOrThrow;
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM29065g = m29065g(editorData);
                long jCurrentTimeMillis = System.currentTimeMillis();
                contentValuesM29065g.put("create_time", Long.valueOf(jCurrentTimeMillis));
                contentValuesM29065g.put("update_time", Long.valueOf(jCurrentTimeMillis));
                jInsertOrThrow = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insertOrThrow(C7682d.f24886d, null, contentValuesM29065g) : NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM163641i, C7682d.f24886d, null, contentValuesM29065g);
            } catch (SQLiteException e11) {
                C6335d.m22917b().m22960c("----SqliteEditorDataDao-----insert===" + e11.getMessage());
                jInsertOrThrow = -1;
            } finally {
            }
            z11 = jInsertOrThrow > 0;
        }
        return z11;
    }

    /* renamed from: o */
    public boolean m29070o(EditorData editorData) {
        synchronized (this) {
            try {
                if (editorData == null) {
                    return false;
                }
                if (exist(editorData.getId())) {
                    return m29072q(editorData);
                }
                return m29069n(editorData);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public boolean m29072q(EditorData editorData) {
        long jUpdate;
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM29065g = m29065g(editorData);
                contentValuesM29065g.put("update_time", Long.valueOf(System.currentTimeMillis()));
                String strM29064m = m29064m();
                String[] strArr = {editorData.getId()};
                jUpdate = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C7682d.f24886d, contentValuesM29065g, strM29064m, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C7682d.f24886d, contentValuesM29065g, strM29064m, strArr);
            } catch (Exception e11) {
                C6335d.m22917b().m22960c("----SqliteEditorDataDao-----update===" + e11.getMessage());
                jUpdate = -1;
            } finally {
            }
            z11 = jUpdate > 0;
        }
        return z11;
    }

    /* renamed from: k */
    public static synchronized C7680b m29062k(Context context) {
        try {
            if (f24880b == null) {
                f24880b = new C7680b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f24880b;
    }

    /* renamed from: l */
    private String m29063l() {
        return C7682d.f24886d;
    }

    /* renamed from: m */
    private String m29064m() {
        return "id = ?";
    }

    /* renamed from: g */
    public final ContentValues m29065g(EditorData editorData) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", editorData.getId());
        contentValues.put("title", editorData.getTitle());
        contentValues.put("content", editorData.getContent());
        contentValues.put(C7682d.f24890h, editorData.getDescribe());
        contentValues.put(C7682d.f24891i, C41243d.m166798a().m107913D(editorData.getImgList()));
        contentValues.put(C7682d.f24892j, editorData.getAttachmentListStr());
        return contentValues;
    }

    /* renamed from: i */
    public List<EditorData> m29067i() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C7682d.f24886d, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C7682d.f24886d, null, null, null, null, null, null), f24881c);
    }

    /* renamed from: j */
    public EditorData m29068j(String str) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM29064m = m29064m();
        String[] strArr = {str};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C7682d.f24886d, null, strM29064m, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C7682d.f24886d, null, strM29064m, strArr, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return (EditorData) get(cursorQuery, f24881c);
    }

    /* renamed from: p */
    public boolean m29071p(String str) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        String strM29064m = m29064m();
        String[] strArr = {str};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C7682d.f24886d, strM29064m, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C7682d.f24886d, strM29064m, strArr)) > 0;
    }

    public C7680b(Context context) {
        super(context);
    }

    public boolean exist(String str) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM29063l = m29063l();
        String[] strArr = {"id"};
        String strM29064m = m29064m();
        String[] strArr2 = {str};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM29063l, strArr, strM29064m, strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM29063l, strArr, strM29064m, strArr2, null, null, null);
        }
        return exist(cursorQuery);
    }
}
