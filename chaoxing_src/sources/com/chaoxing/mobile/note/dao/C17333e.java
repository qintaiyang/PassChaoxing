package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import tg.C40297p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17333e extends C40297p {

    /* renamed from: b */
    public static C17333e f61865b;

    /* renamed from: c */
    public static final InterfaceC6764d<FileRelation> f61866c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.e$a */
    public class a extends AbstractC6762b<FileRelation> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public FileRelation mo4261a(Cursor cursor) throws SQLiteException {
            FileRelation fileRelation = new FileRelation();
            fileRelation.setUrl(m24593h(cursor, "url"));
            fileRelation.localPath = m24593h(cursor, "local_path");
            fileRelation.setLocalUri(m24593h(cursor, C17341m.f61911g));
            fileRelation.setCrc(m24593h(cursor, C17341m.f61912h));
            fileRelation.setObjectid(m24593h(cursor, C17341m.f61913i));
            fileRelation.setSuffix(m24593h(cursor, C17341m.f61914j));
            return fileRelation;
        }
    }

    /* renamed from: m */
    public static synchronized C17333e m67158m(Context context) {
        try {
            if (f61865b == null) {
                f61865b = new C17333e(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61865b;
    }

    /* renamed from: g */
    public final ContentValues m67159g(FileRelation fileRelation) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", fileRelation.getUrl());
        contentValues.put(C17341m.f61911g, fileRelation.getLocalUri());
        contentValues.put(C17341m.f61912h, fileRelation.getCrc());
        contentValues.put(C17341m.f61913i, fileRelation.getObjectid());
        contentValues.put(C17341m.f61914j, fileRelation.getSuffix());
        return contentValues;
    }

    /* renamed from: h */
    public void m67160h(List<FileRelation> relationList) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146794a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        try {
            try {
                for (FileRelation fileRelation : relationList) {
                    if (C33960f.m137137m(fileRelation.getObjectid())) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17341m.f61908d, m67159g(fileRelation), "object_id2=?", new String[]{fileRelation.getObjectid()});
                    } else if (C33960f.m137137m(fileRelation.getUrl())) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17341m.f61908d, m67159g(fileRelation), "object_id=?", new String[]{fileRelation.getCrc()});
                    } else if (C33960f.m137137m(fileRelation.getCrc())) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17341m.f61908d, m67159g(fileRelation), "url=?", new String[]{fileRelation.getUrl()});
                    }
                }
                sQLiteDatabaseM163641i.setTransactionSuccessful();
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Exception e11) {
                e11.printStackTrace();
                sQLiteDatabaseM163641i.endTransaction();
            }
        } catch (Throwable th2) {
            sQLiteDatabaseM163641i.endTransaction();
            throw th2;
        }
    }

    /* renamed from: i */
    public List<FileRelation> m67161i() throws SQLiteException {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146794a.m163640h();
        query(arrayList, !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17341m.f61908d, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17341m.f61908d, null, null, null, null, null, null), f61866c);
        return arrayList;
    }

    /* renamed from: j */
    public FileRelation m67162j(String objId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146794a.m163640h();
        String[] strArr = {objId};
        return (FileRelation) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17341m.f61908d, null, "object_id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17341m.f61908d, null, "object_id=?", strArr, null, null, null), f61866c);
    }

    /* renamed from: k */
    public FileRelation m67163k(String objId2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146794a.m163640h();
        String[] strArr = {objId2};
        return (FileRelation) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17341m.f61908d, null, "object_id2=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17341m.f61908d, null, "object_id2=?", strArr, null, null, null), f61866c);
    }

    /* renamed from: l */
    public FileRelation m67164l(String url) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146794a.m163640h();
        String[] strArr = {url};
        return (FileRelation) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17341m.f61908d, null, "url=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17341m.f61908d, null, "url=?", strArr, null, null, null), f61866c);
    }

    /* renamed from: n */
    public boolean m67165n(FileRelation fileRelation) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146794a.m163641i();
        ContentValues contentValuesM67159g = m67159g(fileRelation);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17341m.f61908d, null, contentValuesM67159g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17341m.f61908d, null, contentValuesM67159g)) > 0;
    }

    /* renamed from: o */
    public boolean m67166o(FileRelation fileRelation) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146794a.m163641i();
        ContentValues contentValuesM67159g = m67159g(fileRelation);
        String[] strArr = {fileRelation.getCrc()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17341m.f61908d, contentValuesM67159g, "object_id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17341m.f61908d, contentValuesM67159g, "object_id=?", strArr)) > 0;
    }

    /* renamed from: p */
    public boolean m67167p(FileRelation fileRelation) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146794a.m163641i();
        ContentValues contentValuesM67159g = m67159g(fileRelation);
        String[] strArr = {fileRelation.getObjectid()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17341m.f61908d, contentValuesM67159g, "object_id2=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17341m.f61908d, contentValuesM67159g, "object_id2=?", strArr)) > 0;
    }

    /* renamed from: q */
    public boolean m67168q(FileRelation fileRelation) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146794a.m163641i();
        ContentValues contentValuesM67159g = m67159g(fileRelation);
        String[] strArr = {fileRelation.getUrl()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17341m.f61908d, contentValuesM67159g, "url=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17341m.f61908d, contentValuesM67159g, "url=?", strArr)) > 0;
    }

    public C17333e(Context context) {
        super(context);
    }
}
