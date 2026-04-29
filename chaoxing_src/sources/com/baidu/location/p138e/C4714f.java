package com.baidu.location.p138e;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.baidu.location.Jni;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p143h.AbstractC4804g;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4714f {

    /* renamed from: d */
    private static final String f11359d;

    /* renamed from: e */
    private static final String f11360e;

    /* renamed from: b */
    private final SQLiteDatabase f11362b;

    /* renamed from: a */
    private String f11361a = null;

    /* renamed from: c */
    private final a f11363c = new a(this);

    /* renamed from: com.baidu.location.e.f$a */
    public class a extends AbstractC4804g {

        /* renamed from: b */
        private int f11365b;

        /* renamed from: c */
        private long f11366c;

        /* renamed from: d */
        private String f11367d = null;

        /* renamed from: e */
        private boolean f11368e = false;

        /* renamed from: f */
        private boolean f11369f = false;

        /* renamed from: g */
        private C4714f f11370g;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13452a() {
            if (this.f11368e) {
                return;
            }
            this.f11367d = this.f11370g.m13449b();
            long j11 = this.f11366c;
            if (j11 != -1 && j11 + 86400000 <= System.currentTimeMillis()) {
                this.f11365b = 0;
                this.f11366c = -1L;
            }
            if (this.f11367d == null || this.f11365b >= 2) {
                return;
            }
            this.f11368e = true;
            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
            if (executorServiceM13171c != null) {
                m13859a(executorServiceM13171c, "https://ofloc.map.baidu.com/offline_loc");
            } else {
                m13863e("https://ofloc.map.baidu.com/offline_loc");
            }
        }

        public a(C4714f c4714f) {
            this.f11370g = c4714f;
            this.f11769dR = new HashMap();
            this.f11365b = 0;
            this.f11366c = -1L;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11769dR.clear();
            this.f11769dR.put("qt", "ofbh");
            this.f11769dR.put(HiAnalyticsConstant.Direction.REQUEST, this.f11367d);
            this.f11765dN = C4712d.f11325a;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) throws SQLException {
            String str;
            this.f11369f = false;
            if (z11 && (str = this.f11767dP) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("error") && jSONObject.getInt("error") == 161) {
                        this.f11369f = true;
                    }
                } catch (Exception unused) {
                }
            }
            if (!this.f11369f) {
                this.f11365b++;
                this.f11366c = System.currentTimeMillis();
            }
            this.f11370g.m13448a(this.f11369f);
            this.f11368e = false;
        }
    }

    static {
        Locale locale = Locale.US;
        f11359d = String.format(locale, "DELETE FROM LOG WHERE timestamp NOT IN (SELECT timestamp FROM LOG ORDER BY timestamp DESC LIMIT %d);", 3000);
        f11360e = String.format(locale, "SELECT * FROM LOG ORDER BY timestamp DESC LIMIT %d;", 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m13449b() throws Throwable {
        String str;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f11362b;
            String str2 = f11360e;
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str2, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        StringBuffer stringBuffer = new StringBuffer();
                        cursorRawQuery.moveToFirst();
                        while (!cursorRawQuery.isAfterLast()) {
                            jSONArray.put(cursorRawQuery.getString(1));
                            if (stringBuffer.length() != 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(cursorRawQuery.getLong(0));
                            cursorRawQuery.moveToNext();
                        }
                        try {
                            jSONObject.put("ofloc", jSONArray);
                            string = jSONObject.toString();
                        } catch (JSONException unused) {
                        }
                        this.f11361a = stringBuffer.toString();
                    }
                } catch (Exception unused2) {
                    str = string;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            if (cursorRawQuery == null) {
                return string;
            }
            try {
                cursorRawQuery.close();
                return string;
            } catch (Exception unused5) {
                return string;
            }
        } catch (Exception unused6) {
            str = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public void m13450a() {
        this.f11363c.m13452a();
    }

    public C4714f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        this.f11362b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS LOG(timestamp LONG PRIMARY KEY, log VARCHAR(4000))");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS LOG(timestamp LONG PRIMARY KEY, log VARCHAR(4000))");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m13451a(String str) {
        String str2 = String.format(Locale.US, "INSERT OR IGNORE INTO LOG VALUES (%d,\"%s\");", Long.valueOf(System.currentTimeMillis()), Jni.encodeOfflineLocationUpdateRequest(str));
        try {
            SQLiteDatabase sQLiteDatabase = this.f11362b;
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
            } else {
                sQLiteDatabase.execSQL(str2);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f11362b;
            String str3 = f11359d;
            if (C0264s.m968a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
            } else {
                sQLiteDatabase2.execSQL(str3);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13448a(boolean z11) throws SQLException {
        String str;
        if (z11 && (str = this.f11361a) != null) {
            String str2 = String.format("DELETE FROM LOG WHERE timestamp in (%s);", str);
            try {
                if (this.f11361a.length() > 0) {
                    SQLiteDatabase sQLiteDatabase = this.f11362b;
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
                    } else {
                        sQLiteDatabase.execSQL(str2);
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f11361a = null;
    }
}
