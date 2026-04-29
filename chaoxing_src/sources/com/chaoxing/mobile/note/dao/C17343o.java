package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17343o extends AbstractC6770j {

    /* renamed from: d */
    public static final String f61946d = "note_book";

    /* renamed from: e */
    public static final String f61947e = "id";

    /* renamed from: f */
    public static final String f61948f = "local_id";

    /* renamed from: g */
    public static final String f61949g = "p_cid";

    /* renamed from: h */
    public static final String f61950h = "user_id";

    /* renamed from: i */
    public static final String f61951i = "name";

    /* renamed from: j */
    public static final String f61952j = "introduce";

    /* renamed from: k */
    public static final String f61953k = "version_code";

    /* renamed from: l */
    public static final String f61954l = "edit_status";

    /* renamed from: m */
    public static final String f61955m = "open";

    /* renamed from: n */
    public static final String f61956n = "friends_groupid";

    /* renamed from: o */
    public static final String f61957o = "stick";

    /* renamed from: p */
    public static final String f61958p = "sort";

    /* renamed from: q */
    public static final String f61959q = "circle_groupids";

    /* renamed from: r */
    public static final String f61960r = "group_infos";

    /* renamed from: s */
    public static final String f61961s = "level";

    /* renamed from: t */
    public static final String f61962t = "create_time";

    /* renamed from: u */
    public static final String f61963u = "update_time";

    /* renamed from: v */
    public static final String[] f61964v = {"id", "local_id", "p_cid", "name", "introduce", "friends_groupid", "circle_groupids", "group_infos", "version_code", "edit_status", "open", "stick", "user_id", "sort", "level", "create_time", "update_time"};

    /* renamed from: w */
    public static final String[] f61965w = {" integer", " text", " text", " text", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " integer", " integer", " integer"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.dao.o$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ SQLiteDatabase val$db;

        public a(final SQLiteDatabase val$db) {
            this.val$db = val$db;
        }

        @Override // java.lang.Runnable
        public void run() throws SQLException {
            NBSRunnableInstrumentation.preRunMethod(this);
            SystemClock.sleep(100L);
            SQLiteDatabase sQLiteDatabase = this.val$db;
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.delete(C17342n.f61923d, null, null);
            } else {
                NBSSQLiteInstrumentation.delete(sQLiteDatabase, C17342n.f61923d, null, null);
            }
            C6761a.m24576e(this.val$db, C17342n.f61923d, C17343o.this.mo4381c(), C6761a.m24581j(this.val$db, C17343o.f61946d), C17342n.f61921E);
            SQLiteDatabase sQLiteDatabase2 = this.val$db;
            String strMo4381c = C17343o.this.mo4381c();
            if (!C0264s.m968a(sQLiteDatabase2)) {
                sQLiteDatabase2.delete(strMo4381c, null, null);
            } else {
                NBSSQLiteInstrumentation.delete(sQLiteDatabase2, strMo4381c, null, null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f61964v;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f61946d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f61965w;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(final SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion < 25) {
            C6761a.m24578g(db2, mo4381c());
            C6761a.m24577f(db2, this, mo4381c());
            return true;
        }
        if (oldVersion > 38 && oldVersion < 42) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("open", (Integer) 0);
            contentValues.put("friends_groupid", "");
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.update(db2, f61946d, contentValues, "FRIENDS_GROUPID is not null", null);
            } else {
                db2.update(f61946d, contentValues, "FRIENDS_GROUPID is not null", null);
            }
        }
        if (oldVersion < 65) {
            new Thread(new a(db2)).start();
        }
        return false;
    }
}
