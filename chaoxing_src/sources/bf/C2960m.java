package bf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.chat.bean.LimiteLinkData;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40298q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2960m extends C40298q {

    /* renamed from: c */
    public static C2960m f3048c = null;

    /* renamed from: d */
    public static String f3049d = null;

    /* renamed from: e */
    public static String f3050e = "er$eRey5";

    /* renamed from: f */
    public static final InterfaceC6764d<LimiteLinkData> f3051f = new a();

    /* renamed from: b */
    public String f3052b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.m$a */
    public class a extends AbstractC6762b<LimiteLinkData> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public LimiteLinkData mo4261a(Cursor cursor) throws SQLiteException {
            LimiteLinkData limiteLinkData = new LimiteLinkData();
            limiteLinkData.setId(m24590e(cursor, "dataId"));
            limiteLinkData.setType(m24590e(cursor, "type"));
            String strM24593h = m24593h(cursor, "value");
            String strM24593h2 = m24593h(cursor, C2969v.f3118j);
            String strM24593h3 = m24593h(cursor, "fid");
            long jM24591f = m24591f(cursor, "updateTime");
            if (!TextUtils.isEmpty(strM24593h)) {
                String strM106934m = C26119y.m106934m(C2960m.f3050e, strM24593h);
                if (!TextUtils.isEmpty(strM106934m)) {
                    strM24593h = strM106934m;
                }
            }
            limiteLinkData.setFid(strM24593h3);
            limiteLinkData.setUpdateTime(jM24591f);
            limiteLinkData.setValue(strM24593h);
            limiteLinkData.setSenTypeUuid(strM24593h2);
            return limiteLinkData;
        }
    }

    /* renamed from: p */
    public boolean m4341p(LimiteLinkData limiteLinkData) {
        synchronized (this) {
            try {
                if (m4337j(limiteLinkData.getId())) {
                    return m4344s(limiteLinkData);
                }
                return m4340o(limiteLinkData);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    private String m4333i() {
        return "delete from " + this.f3052b + " where rowid not in(select max(rowid) from " + this.f3052b + " group by dataId)";
    }

    /* renamed from: m */
    public static synchronized C2960m m4334m(Context context, String mFid) {
        try {
            if (f3048c == null || !TextUtils.equals(f3049d, mFid)) {
                f3048c = new C2960m(context.getApplicationContext(), mFid);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3048c;
    }

    /* renamed from: n */
    private String m4335n() {
        return "dataId = ?";
    }

    /* renamed from: h */
    public final ContentValues m4336h(LimiteLinkData limiteLinkData) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dataId", Integer.valueOf(limiteLinkData.getId()));
        contentValues.put("type", Integer.valueOf(limiteLinkData.getType()));
        contentValues.put("value", limiteLinkData.getValue());
        contentValues.put(C2969v.f3118j, limiteLinkData.getSenTypeUuid());
        contentValues.put("fid", limiteLinkData.getFid());
        contentValues.put("updateTime", Long.valueOf(limiteLinkData.getUpdateTime()));
        return contentValues;
    }

    /* renamed from: j */
    public boolean m4337j(int dataId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146795a.m163640h();
        String str = this.f3052b;
        String strM4335n = m4335n();
        String[] strArr = {dataId + ""};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, strM4335n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, strM4335n, strArr, null, null, null));
    }

    /* renamed from: k */
    public List<LimiteLinkData> m4338k() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146795a.m163640h();
        String str = this.f3052b;
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, null, null, null, null, "updateTime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, null, null, null, null, "updateTime desc"), f3051f);
    }

    /* renamed from: l */
    public List<LimiteLinkData> m4339l(String fid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146795a.m163640h();
        String str = this.f3052b;
        String[] strArr = {fid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "fid = ?", strArr, null, null, "updateTime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "fid = ?", strArr, null, null, "updateTime desc"), f3051f);
    }

    /* renamed from: o */
    public boolean m4340o(LimiteLinkData limiteLinkData) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146795a.m163641i();
        ContentValues contentValuesM4336h = m4336h(limiteLinkData);
        String str = this.f3052b;
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str, null, contentValuesM4336h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str, null, contentValuesM4336h)) > 0;
    }

    /* renamed from: q */
    public boolean m4342q(LimiteLinkData limiteLinkData) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146795a.m163640h();
        ContentValues contentValues = new ContentValues();
        contentValues.put("dataId", Integer.valueOf(limiteLinkData.getId()));
        contentValues.put("type", Integer.valueOf(limiteLinkData.getType()));
        contentValues.put("value", limiteLinkData.getValue());
        contentValues.put(C2969v.f3118j, limiteLinkData.getSenTypeUuid());
        contentValues.put("fid", limiteLinkData.getFid());
        contentValues.put("updateTime", Long.valueOf(limiteLinkData.getUpdateTime()));
        String str = this.f3052b;
        return (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.replace(str, null, contentValues) : NBSSQLiteInstrumentation.replace(sQLiteDatabaseM163640h, str, null, contentValues)) > 0;
    }

    /* renamed from: r */
    public String m4343r() {
        return "create unique index if not exists INDEX_ID on " + this.f3052b + "(dataId)";
    }

    /* renamed from: s */
    public boolean m4344s(LimiteLinkData limiteLinkData) throws InterruptedException {
        long jUpdate;
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146795a.m163641i();
        ContentValues contentValuesM4336h = m4336h(limiteLinkData);
        try {
            String str = this.f3052b;
            String strM4335n = m4335n();
            String[] strArr = {limiteLinkData.getId() + ""};
            jUpdate = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValuesM4336h, strM4335n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM4336h, strM4335n, strArr);
        } catch (Exception unused) {
            jUpdate = -1;
        }
        return jUpdate > 0;
    }

    public C2960m(Context context, String fid) throws InterruptedException, SQLException {
        super(context);
        this.f3052b = "";
        f3049d = fid;
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146795a.m163641i();
        this.f3052b = "limitelinkNew_" + fid;
        String str = "limitelink_" + fid;
        if (C6761a.m24584m(sQLiteDatabaseM163641i, str)) {
            String str2 = "drop table " + str;
            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                sQLiteDatabaseM163641i.execSQL(str2);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, str2);
            }
        }
        if (C6761a.m24584m(sQLiteDatabaseM163641i, this.f3052b)) {
            C6761a.m24574c(sQLiteDatabaseM163641i, new C2969v(), this.f3052b);
        } else {
            C6761a.m24577f(sQLiteDatabaseM163641i, new C2969v(), this.f3052b);
        }
        try {
            String strM4333i = m4333i();
            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                sQLiteDatabaseM163641i.execSQL(strM4333i);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM4333i);
            }
            String strM4343r = m4343r();
            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                sQLiteDatabaseM163641i.execSQL(strM4343r);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM4343r);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z("Exception = ", e11);
        }
    }

    public boolean delete(String deletedIds) {
        int iDelete;
        if (TextUtils.isEmpty(deletedIds)) {
            return true;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146795a.m163640h();
        String str = this.f3052b;
        String str2 = "dataId in (" + deletedIds + ")";
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            iDelete = sQLiteDatabaseM163640h.delete(str, str2, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, str, str2, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }
}
