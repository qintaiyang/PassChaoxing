package com.chaoxing.mobile.note.dao;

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
/* renamed from: com.chaoxing.mobile.note.dao.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17348t extends AbstractC6770j {

    /* renamed from: d */
    public static final String f62023d = "note";

    /* renamed from: e */
    public static final String f62024e = "id";

    /* renamed from: f */
    public static final String f62025f = "local_id";

    /* renamed from: g */
    public static final String f62026g = "user_id";

    /* renamed from: h */
    public static final String f62027h = "notebook_local_id";

    /* renamed from: i */
    public static final String f62028i = "content";

    /* renamed from: j */
    public static final String f62029j = "create_time";

    /* renamed from: k */
    public static final String f62030k = "title";

    /* renamed from: l */
    public static final String f62031l = "version_code";

    /* renamed from: m */
    public static final String f62032m = "stick";

    /* renamed from: n */
    public static final String f62033n = "type";

    /* renamed from: o */
    public static final String f62034o = "edit_status";

    /* renamed from: p */
    public static final String f62035p = "update_time";

    /* renamed from: q */
    public static final String f62036q = "quoteInfo";

    /* renamed from: r */
    public static final String f62037r = "transInfo";

    /* renamed from: s */
    public static final String f62038s = "attachment";

    /* renamed from: t */
    public static final String f62039t = "sort";

    /* renamed from: u */
    public static final String[] f62040u = {"id", "title", "local_id", "notebook_local_id", "content", "version_code", "edit_status", "stick", "type", "user_id", "create_time", "update_time", "quoteInfo", "transInfo", "attachment", "sort"};

    /* renamed from: v */
    public static final String[] f62041v = {" integer", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " integer", " integer", " text", " text", " text", " text"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.dao.t$a */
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
                sQLiteDatabase.delete(C17346r.f61993d, null, null);
            } else {
                NBSSQLiteInstrumentation.delete(sQLiteDatabase, C17346r.f61993d, null, null);
            }
            C6761a.m24576e(this.val$db, C17346r.f61993d, C17348t.this.mo4381c(), C6761a.m24581j(this.val$db, "note"), C17346r.f61991M);
            SQLiteDatabase sQLiteDatabase2 = this.val$db;
            String strMo4381c = C17348t.this.mo4381c();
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
        return f62040u;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return "note";
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f62041v;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(final SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion < 25) {
            C6761a.m24578g(db2, mo4381c());
            C6761a.m24577f(db2, this, mo4381c());
            return true;
        }
        if (oldVersion >= 65) {
            return false;
        }
        new Thread(new a(db2)).start();
        return false;
    }
}
