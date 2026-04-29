package com.baidu.location.p105e;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0069s;
import com.baidu.location.Jni;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p110h.AbstractC4278g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@NBSInstrumented
/* renamed from: com.baidu.location.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4188f {

    /* renamed from: d */
    private static final String f9632d;

    /* renamed from: e */
    private static final String f9633e;

    /* renamed from: b */
    private final SQLiteDatabase f9635b;

    /* renamed from: a */
    private String f9634a = null;

    /* renamed from: c */
    private final a f9636c = new a(this);

    /* renamed from: com.baidu.location.e.f$a */
    public class a extends AbstractC4278g {

        /* renamed from: b */
        private int f9638b;

        /* renamed from: c */
        private long f9639c;

        /* renamed from: d */
        private String f9640d = null;

        /* renamed from: e */
        private boolean f9641e = false;

        /* renamed from: f */
        private boolean f9642f = false;

        /* renamed from: g */
        private C4188f f9643g;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m10171a() {
            if (this.f9641e) {
                return;
            }
            this.f9640d = this.f9643g.m10168b();
            long j9 = this.f9639c;
            if (j9 != -1 && j9 + 86400000 <= System.currentTimeMillis()) {
                this.f9638b = 0;
                this.f9639c = -1L;
            }
            if (this.f9640d == null || this.f9638b >= 2) {
                return;
            }
            this.f9641e = true;
            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
            if (executorServiceM9890c != null) {
                m10578a(executorServiceM9890c, "https://ofloc.map.baidu.com/offline_loc");
            } else {
                m10582e("https://ofloc.map.baidu.com/offline_loc");
            }
        }

        public a(C4188f c4188f) {
            this.f9643g = c4188f;
            this.f10042dR = new HashMap();
            this.f9638b = 0;
            this.f9639c = -1L;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f10042dR.clear();
            this.f10042dR.put("qt", "ofbh");
            this.f10042dR.put("req", this.f9640d);
            this.f10038dN = C4186d.f9598a;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) throws SQLException {
            String str;
            this.f9642f = false;
            if (z9 && (str = this.f10040dP) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR) && jSONObject.getInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR) == 161) {
                        this.f9642f = true;
                    }
                } catch (Exception unused) {
                }
            }
            if (!this.f9642f) {
                this.f9638b++;
                this.f9639c = System.currentTimeMillis();
            }
            this.f9643g.m10167a(this.f9642f);
            this.f9641e = false;
        }
    }

    static {
        Locale locale = Locale.US;
        f9632d = String.format(locale, "DELETE FROM LOG WHERE timestamp NOT IN (SELECT timestamp FROM LOG ORDER BY timestamp DESC LIMIT %d);", 3000);
        f9633e = String.format(locale, "SELECT * FROM LOG ORDER BY timestamp DESC LIMIT %d;", 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m10168b() throws Throwable {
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
            SQLiteDatabase sQLiteDatabase = this.f9635b;
            String str2 = f9633e;
            Cursor cursorRawQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str2, (String[]) null);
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
                        this.f9634a = stringBuffer.toString();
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
                } catch (Throwable th) {
                    th = th;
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
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public void m10169a() {
        this.f9636c.m10171a();
    }

    public C4188f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        this.f9635b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (!C0069s.m32a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS LOG(timestamp LONG PRIMARY KEY, log VARCHAR(4000))");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS LOG(timestamp LONG PRIMARY KEY, log VARCHAR(4000))");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m10170a(String str) {
        String str2 = String.format(Locale.US, "INSERT OR IGNORE INTO LOG VALUES (%d,\"%s\");", Long.valueOf(System.currentTimeMillis()), Jni.encodeOfflineLocationUpdateRequest(str));
        try {
            SQLiteDatabase sQLiteDatabase = this.f9635b;
            if (C0069s.m32a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
            } else {
                sQLiteDatabase.execSQL(str2);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f9635b;
            String str3 = f9632d;
            if (C0069s.m32a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
            } else {
                sQLiteDatabase2.execSQL(str3);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10167a(boolean z9) throws SQLException {
        String str;
        if (z9 && (str = this.f9634a) != null) {
            String str2 = String.format("DELETE FROM LOG WHERE timestamp in (%s);", str);
            try {
                if (this.f9634a.length() > 0) {
                    SQLiteDatabase sQLiteDatabase = this.f9635b;
                    if (C0069s.m32a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
                    } else {
                        sQLiteDatabase.execSQL(str2);
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f9634a = null;
    }
}
