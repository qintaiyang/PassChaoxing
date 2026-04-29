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
/* renamed from: com.chaoxing.mobile.rklive.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21710f extends C40293l {

    /* renamed from: b */
    public static C21710f f80139b;

    /* renamed from: c */
    public static final InterfaceC6764d<RkCourseInfoEntity> f80140c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.f$a */
    public class a extends AbstractC6762b<RkCourseInfoEntity> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public RkCourseInfoEntity mo4261a(Cursor cursor) throws SQLiteException {
            RkCourseInfoEntity rkCourseInfoEntity = new RkCourseInfoEntity();
            rkCourseInfoEntity.setId(m24590e(cursor, "id"));
            rkCourseInfoEntity.setClassify(m24593h(cursor, "classify"));
            rkCourseInfoEntity.setCourseName(m24593h(cursor, "course_name"));
            rkCourseInfoEntity.setCoverImg(m24593h(cursor, C21763w1.f80295h));
            rkCourseInfoEntity.setChapterCount(m24590e(cursor, "chapter_count"));
            rkCourseInfoEntity.setExpiryTime(m24593h(cursor, "expiry_time"));
            rkCourseInfoEntity.setTimeStamp(m24593h(cursor, "time_stamp"));
            rkCourseInfoEntity.setShare(m24593h(cursor, "share"));
            rkCourseInfoEntity.setPuid(m24593h(cursor, "puid"));
            return rkCourseInfoEntity;
        }
    }

    /* renamed from: m */
    public List<RkCourseInfoEntity> m85995m(String whereSql) {
        return m85996n(whereSql, null);
    }

    /* renamed from: l */
    public static C21710f m85989l(Context context) {
        if (f80139b == null) {
            f80139b = new C21710f(context.getApplicationContext());
        }
        return f80139b;
    }

    /* renamed from: h */
    public final ContentValues m85991h(RkCourseInfoEntity entity) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(entity.getId()));
        contentValues.put("classify", entity.getClassify());
        contentValues.put("course_name", entity.getCourseName());
        contentValues.put(C21763w1.f80295h, entity.getCoverImg());
        contentValues.put("chapter_count", Integer.valueOf(entity.getChapterCount()));
        contentValues.put("expiry_time", entity.getExpiryTime());
        contentValues.put("time_stamp", entity.getTimeStamp());
        contentValues.put("share", entity.getShare());
        contentValues.put("puid", entity.getPuid());
        return contentValues;
    }

    /* renamed from: j */
    public long m85993j(String puid, String courseId) throws InterruptedException {
        String[] strArr = {puid, courseId};
        return !C0264s.m968a(this.f146790a.m163641i()) ? r0.delete(C21763w1.f80291d, "puid=? and id=?", strArr) : NBSSQLiteInstrumentation.delete(r0, C21763w1.f80291d, "puid=? and id=?", strArr);
    }

    /* renamed from: k */
    public boolean m85994k(String puid, String courseId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {puid, courseId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C21763w1.f80291d, null, "puid=? and id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C21763w1.f80291d, null, "puid=? and id=?", strArr, null, null, null);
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RkCourseInfoEntity> m85996n(String whereSql, String orderSql) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        Cursor cursor2 = null;
        try {
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C21763w1.f80291d, null, whereSql, null, null, null, orderSql) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C21763w1.f80291d, null, whereSql, null, null, null, orderSql);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(f80140c.mo4261a(cursorQuery));
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, exc);
                        if (cursor != null) {
                            cursor.close();
                        }
                        sQLiteDatabaseM163640h.close();
                        return arrayList;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        sQLiteDatabaseM163640h.close();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    cursor2 = cursorQuery;
                    th2 = th4;
                    if (cursor2 != null) {
                    }
                    sQLiteDatabaseM163640h.close();
                    throw th2;
                }
            }
            cursorQuery.close();
            sQLiteDatabaseM163640h.close();
            return arrayList;
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* renamed from: o */
    public final long m85997o(RkCourseInfoEntity entity) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM85991h = m85991h(entity);
        String[] strArr = {entity.getPuid(), String.valueOf(entity.getId())};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C21763w1.f80291d, contentValuesM85991h, "puid=? and id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C21763w1.f80291d, contentValuesM85991h, "puid=? and id=?", strArr);
    }

    public C21710f(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C21763w1(), C21763w1.f80291d);
    }

    /* renamed from: g */
    public final long m85990g(RkCourseInfoEntity entity) throws InterruptedException {
        ContentValues contentValuesM85991h = m85991h(entity);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.insert(C21763w1.f80291d, null, contentValuesM85991h);
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C21763w1.f80291d, null, contentValuesM85991h);
    }

    /* renamed from: i */
    public long m85992i(RkCourseInfoEntity entity) {
        if (m85994k(entity.getPuid(), String.valueOf(entity.getId()))) {
            return m85997o(entity);
        }
        return m85990g(entity);
    }
}
