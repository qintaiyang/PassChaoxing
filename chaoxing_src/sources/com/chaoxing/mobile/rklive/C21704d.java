package com.chaoxing.mobile.rklive;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.rklive.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21704d extends C40293l {

    /* renamed from: b */
    public static C21704d f80132b;

    /* renamed from: c */
    public static final InterfaceC6764d<RkChapterEntity> f80133c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.d$a */
    public class a extends AbstractC6762b<RkChapterEntity> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public RkChapterEntity mo4261a(Cursor cursor) throws SQLiteException {
            RkChapterEntity rkChapterEntity = new RkChapterEntity();
            rkChapterEntity.setId(m24590e(cursor, "id"));
            rkChapterEntity.setCourseId(m24590e(cursor, C21760v1.f80264f));
            rkChapterEntity.setLiveId(m24593h(cursor, C21760v1.f80265g));
            rkChapterEntity.setRecordId(m24593h(cursor, C21760v1.f80266h));
            rkChapterEntity.setRoomId(m24593h(cursor, C21760v1.f80267i));
            rkChapterEntity.setTeacher(m24593h(cursor, "teacher"));
            rkChapterEntity.setClassify(m24593h(cursor, "classify"));
            rkChapterEntity.setTimeStamp(m24593h(cursor, "time_stamp"));
            rkChapterEntity.setChapterName(m24593h(cursor, C21760v1.f80268j));
            rkChapterEntity.setDownloadStatus(m24590e(cursor, C21760v1.f80272n));
            rkChapterEntity.setChapterIndex(m24590e(cursor, C21760v1.f80273o));
            rkChapterEntity.setCurrentSize(m24590e(cursor, C21760v1.f80274p));
            rkChapterEntity.setTotalSize(m24591f(cursor, C21760v1.f80275q));
            rkChapterEntity.setFilePath(m24593h(cursor, "file_path"));
            rkChapterEntity.setCourseName(m24593h(cursor, "course_name"));
            rkChapterEntity.setShare(m24593h(cursor, "share"));
            rkChapterEntity.setExpiryTime(m24593h(cursor, "expiry_time"));
            rkChapterEntity.setStartDownload(m24590e(cursor, C21760v1.f80280v));
            rkChapterEntity.setDownloadUrl(m24593h(cursor, C21760v1.f80281w));
            rkChapterEntity.setPuid(m24593h(cursor, "puid"));
            rkChapterEntity.setSubRoomId(m24593h(cursor, C21760v1.f80283y));
            rkChapterEntity.setUnzipStatus(m24590e(cursor, C21760v1.f80284z));
            return rkChapterEntity;
        }
    }

    /* renamed from: m */
    public List<RkChapterEntity> m85985m(String whereSql) {
        return m85986n(whereSql, null);
    }

    /* renamed from: l */
    public static C21704d m85979l(Context context) {
        if (f80132b == null) {
            f80132b = new C21704d(context.getApplicationContext());
        }
        return f80132b;
    }

    /* renamed from: h */
    public final ContentValues m85981h(RkChapterEntity entity) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(entity.getId()));
        contentValues.put(C21760v1.f80264f, Integer.valueOf(entity.getCourseId()));
        contentValues.put(C21760v1.f80265g, entity.getLiveId());
        contentValues.put(C21760v1.f80266h, entity.getRecordId());
        contentValues.put(C21760v1.f80267i, entity.getRoomId());
        contentValues.put("teacher", entity.getTeacher());
        contentValues.put("classify", entity.getClassify());
        contentValues.put("time_stamp", entity.getTimeStamp());
        contentValues.put(C21760v1.f80268j, entity.getChapterName());
        contentValues.put(C21760v1.f80272n, Integer.valueOf(entity.getDownloadStatus()));
        contentValues.put(C21760v1.f80273o, Integer.valueOf(entity.getChapterIndex()));
        contentValues.put(C21760v1.f80274p, Long.valueOf(entity.getCurrentSize()));
        contentValues.put(C21760v1.f80275q, Long.valueOf(entity.getTotalSize()));
        contentValues.put("file_path", entity.getFilePath());
        contentValues.put("course_name", entity.getCourseName());
        contentValues.put("share", entity.getShare());
        contentValues.put("expiry_time", entity.getExpiryTime());
        contentValues.put(C21760v1.f80280v, Integer.valueOf(entity.isStartDownload()));
        contentValues.put(C21760v1.f80281w, entity.getDownloadUrl());
        contentValues.put("puid", entity.getPuid());
        contentValues.put(C21760v1.f80283y, entity.getSubRoomId());
        contentValues.put(C21760v1.f80284z, Integer.valueOf(entity.getUnzipStatus()));
        return contentValues;
    }

    /* renamed from: j */
    public long m85983j(String puid, String courseId, String chapterId) throws InterruptedException {
        String[] strArr = {puid, chapterId, courseId};
        return !C0264s.m968a(this.f146790a.m163641i()) ? r0.delete(C21760v1.f80262d, "puid=? and id=? and course_id=?", strArr) : NBSSQLiteInstrumentation.delete(r0, C21760v1.f80262d, "puid=? and id=? and course_id=?", strArr);
    }

    /* renamed from: k */
    public boolean m85984k(String puid, String courseId, String chapterId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {puid, chapterId, courseId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C21760v1.f80262d, null, "puid=? and id=? and course_id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C21760v1.f80262d, null, "puid=? and id=? and course_id=?", strArr, null, null, null);
        boolean z11 = false;
        try {
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        z11 = true;
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
                    cursorQuery.close();
                    return false;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return z11;
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RkChapterEntity> m85986n(String whereSql, String orderSql) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return arrayList;
        }
        Cursor cursor = null;
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C21760v1.f80262d, null, whereSql, null, null, null, orderSql);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            while (cursorQuery.moveToNext()) {
                                arrayList.add(f80133c.mo4261a(cursorQuery));
                            }
                        }
                    } catch (Exception e11) {
                        exc = e11;
                        C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, exc);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        sQLiteDatabaseM163640h.close();
                        return arrayList;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    sQLiteDatabaseM163640h.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            sQLiteDatabaseM163640h.close();
            return arrayList;
        } catch (Exception e12) {
            exc = e12;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor != null) {
            }
            sQLiteDatabaseM163640h.close();
            throw th2;
        }
    }

    /* renamed from: o */
    public final long m85987o(RkChapterEntity entity) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM85981h = m85981h(entity);
        String[] strArr = {entity.getPuid(), entity.getId() + "", entity.getCourseId() + ""};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C21760v1.f80262d, contentValuesM85981h, "puid=? and id=? and course_id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C21760v1.f80262d, contentValuesM85981h, "puid=? and id=? and course_id=?", strArr);
    }

    public C21704d(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C21760v1(), C21760v1.f80262d);
    }

    /* renamed from: g */
    public long m85980g(RkChapterEntity entity) throws InterruptedException {
        ContentValues contentValuesM85981h = m85981h(entity);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.insert(C21760v1.f80262d, null, contentValuesM85981h);
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C21760v1.f80262d, null, contentValuesM85981h);
    }

    /* renamed from: i */
    public long m85982i(RkChapterEntity entity) {
        if (m85984k(entity.getPuid(), entity.getCourseId() + "", entity.getId() + "")) {
            return m85987o(entity);
        }
        return m85980g(entity);
    }
}
