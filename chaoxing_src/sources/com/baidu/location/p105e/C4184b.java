package com.baidu.location.p105e;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0069s;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.Poi;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p105e.C4187e;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p180d2.C5694c;
import p186d8.C5725b;
import p284n2.C6273f;

@NBSInstrumented
/* renamed from: com.baidu.location.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4184b {

    /* renamed from: a */
    private final C4186d f9525a;

    /* renamed from: b */
    private int f9526b;

    /* renamed from: c */
    private double f9527c;

    /* renamed from: d */
    private double f9528d;

    /* renamed from: e */
    private Long f9529e;

    /* renamed from: h */
    private final SQLiteDatabase f9532h;

    /* renamed from: i */
    private final SQLiteDatabase f9533i;

    /* renamed from: p */
    private boolean f9540p = false;

    /* renamed from: f */
    private final c f9530f = new c(this, true);

    /* renamed from: g */
    private final c f9531g = new c(this, false);

    /* renamed from: o */
    private StringBuffer f9539o = new StringBuffer();

    /* renamed from: j */
    private StringBuffer f9534j = null;

    /* renamed from: k */
    private StringBuffer f9535k = null;

    /* renamed from: l */
    private HashSet<Long> f9536l = new HashSet<>();

    /* renamed from: m */
    private ConcurrentMap<Long, Integer> f9537m = new ConcurrentHashMap();

    /* renamed from: n */
    private ConcurrentMap<Long, String> f9538n = new ConcurrentHashMap();

    /* renamed from: com.baidu.location.e.b$a */
    public static final class a {

        /* renamed from: a */
        double f9542a;

        /* renamed from: b */
        double f9543b;

        /* renamed from: c */
        double f9544c;

        private a(double d10, double d11, double d12) {
            this.f9542a = d10;
            this.f9543b = d11;
            this.f9544c = d12;
        }
    }

    /* renamed from: com.baidu.location.e.b$b */
    public class b extends Thread {

        /* renamed from: a */
        private String f9545a;

        /* renamed from: c */
        private Long f9547c;

        /* renamed from: d */
        private BDLocation f9548d;

        /* renamed from: e */
        private BDLocation f9549e;

        /* renamed from: f */
        private BDLocation f9550f;

        /* renamed from: g */
        private String f9551g;

        /* renamed from: h */
        private LinkedHashMap<String, Integer> f9552h;

        private b(String str, Long l9, BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str2, LinkedHashMap<String, Integer> linkedHashMap) {
            this.f9545a = str;
            this.f9547c = l9;
            this.f9548d = bDLocation;
            this.f9549e = bDLocation2;
            this.f9550f = bDLocation3;
            this.f9551g = str2;
            this.f9552h = linkedHashMap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                C4184b.this.m10041a(this.f9545a, this.f9547c, this.f9548d);
                C4184b.this.f9534j = null;
                C4184b.this.f9535k = null;
                C4184b.this.m10043a(this.f9552h);
                C4184b.this.m10035a(this.f9550f, this.f9548d, this.f9549e, this.f9545a, this.f9547c);
                if (this.f9551g != null) {
                    C4184b.this.f9525a.m10153j().m10170a(this.f9551g);
                }
            } catch (Exception unused) {
            }
            this.f9552h = null;
            this.f9545a = null;
            this.f9551g = null;
            this.f9547c = null;
            this.f9548d = null;
            this.f9549e = null;
            this.f9550f = null;
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.e.b$c */
    public final class c extends AbstractC4278g {

        /* renamed from: b */
        private String f9554b;

        /* renamed from: c */
        private final String f9555c;

        /* renamed from: d */
        private String f9556d;

        /* renamed from: e */
        private C4184b f9557e;

        /* renamed from: f */
        private boolean f9558f = false;

        /* renamed from: g */
        private int f9559g = 0;

        /* renamed from: h */
        private long f9560h = -1;

        /* renamed from: i */
        private long f9561i = -1;

        /* renamed from: j */
        private long f9562j = -1;

        /* renamed from: k */
        private long f9563k = -1;

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m10060e() throws Throwable {
            String strM10062g;
            this.f9556d = null;
            if (m10065j()) {
                long j9 = this.f9561i;
                if (j9 == -1 || j9 + 86400000 <= System.currentTimeMillis()) {
                    strM10062g = m10061f();
                }
                if (this.f9556d == null) {
                    long j10 = this.f9562j;
                    if (j10 == -1 || j10 + 86400000 <= System.currentTimeMillis()) {
                        this.f9556d = C4184b.this.f9525a.m10154k().m10183a() ? m10063h() : m10064i();
                    }
                }
                if (this.f9556d == null) {
                    ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
                    if (executorServiceM9890c != null) {
                        m10578a(executorServiceM9890c, "https://ofloc.map.baidu.com/offline_loc");
                        return;
                    } else {
                        m10582e("https://ofloc.map.baidu.com/offline_loc");
                        return;
                    }
                }
                return;
            }
            strM10062g = m10062g();
            this.f9556d = strM10062g;
            if (this.f9556d == null) {
            }
            if (this.f9556d == null) {
            }
        }

        /* renamed from: f */
        private String m10061f() throws JSONException {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                jSONObject.put("type", "0");
                jSONObject.put("cuid", C4271b.m10541a().f9973c);
                jSONObject.put("ver", "1");
                jSONObject.put("prod", C4271b.f9964f + ":" + C4271b.f9963e);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* renamed from: h */
        private String m10063h() throws JSONException {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "2");
                    jSONObject.put("ver", "1");
                    jSONObject.put("cuid", C4271b.m10541a().f9973c);
                    jSONObject.put("prod", C4271b.f9964f + ":" + C4271b.f9963e);
                    this.f9562j = System.currentTimeMillis();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* renamed from: i */
        private String m10064i() throws Throwable {
            JSONObject jSONObject;
            JSONObject jSONObjectM10185b;
            try {
                jSONObjectM10185b = C4184b.this.f9525a.m10154k().m10185b();
            } catch (Exception unused) {
            }
            if (jSONObjectM10185b != null) {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "3");
                    jSONObject.put("ver", "1");
                    jSONObject.put("cuid", C4271b.m10541a().f9973c);
                    jSONObject.put("prod", C4271b.f9964f + ":" + C4271b.f9963e);
                    jSONObject.put("rgc", jSONObjectM10185b);
                    this.f9562j = System.currentTimeMillis();
                } catch (Exception unused2) {
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean m10065j() throws Throwable {
            Throwable th;
            Cursor cursor;
            Cursor cursor2;
            Cursor cursorRawQuery;
            Cursor cursorRawQuery2 = null;
            boolean z9 = true;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = C4184b.this.f9532h;
                    cursorRawQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM AP;", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*) FROM AP;", (String[]) null);
                } catch (Exception unused) {
                }
                try {
                    SQLiteDatabase sQLiteDatabase2 = C4184b.this.f9532h;
                    cursorRawQuery2 = !C0069s.m32a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery("SELECT COUNT(*) FROM CL", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, "SELECT COUNT(*) FROM CL", (String[]) null);
                } catch (Exception unused2) {
                    Cursor cursor3 = cursorRawQuery;
                    cursor2 = cursorRawQuery2;
                    cursorRawQuery2 = cursor3;
                    if (cursorRawQuery2 != null) {
                        try {
                            cursorRawQuery2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return z9;
                } catch (Throwable th2) {
                    cursor = cursorRawQuery2;
                    cursorRawQuery2 = cursorRawQuery;
                    th = th2;
                    if (cursorRawQuery2 != null) {
                        try {
                            cursorRawQuery2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (cursor == null) {
                        throw th;
                    }
                    try {
                        cursor.close();
                        throw th;
                    } catch (Exception unused5) {
                        throw th;
                    }
                }
            } catch (Exception unused6) {
                cursor2 = null;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery2 != null && cursorRawQuery2.moveToFirst()) {
                if (cursorRawQuery.getInt(0) == 0) {
                    if (cursorRawQuery2.getInt(0) != 0) {
                        z9 = false;
                    }
                }
                return z9;
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused7) {
                }
            }
            if (cursorRawQuery2 != null) {
                cursorRawQuery2.close();
            }
            return z9;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f9558f = true;
            this.f10038dN = this.f9554b;
            this.f10042dR.clear();
            this.f10042dR.put("qt", this.f9555c);
            this.f10042dR.put("req", this.f9556d);
        }

        public c(C4184b c4184b, boolean z9) {
            this.f9557e = c4184b;
            this.f9555c = z9 ? "load" : "update";
            this.f10042dR = new HashMap();
            this.f9554b = C4186d.f9598a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m10058c() {
            this.f9559g++;
            this.f9560h = System.currentTimeMillis();
        }

        /* renamed from: d */
        private boolean m10059d() {
            if (this.f9559g < 2) {
                return true;
            }
            if (this.f9560h + 43200000 >= System.currentTimeMillis()) {
                return false;
            }
            this.f9559g = 0;
            this.f9560h = -1L;
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0172  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0124 A[EXC_TOP_SPLITTER, PHI: r8 r9
  0x0124: PHI (r8v2 org.json.JSONObject) = (r8v1 org.json.JSONObject), (r8v4 org.json.JSONObject) binds: [B:63:0x0143, B:47:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r9v4 android.database.Cursor) = (r9v3 android.database.Cursor), (r9v12 android.database.Cursor) binds: [B:63:0x0143, B:47:0x0122] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:97:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:99:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String m10062g() throws Throwable {
            Cursor cursorRawQuery;
            JSONObject jSONObject;
            Cursor cursorRawQuery2;
            long j9;
            JSONObject jSONObject2;
            int count;
            char c10;
            int count2;
            Cursor cursor = null;
            cursor = null;
            strEncodeOfflineLocationUpdateRequest = null;
            strEncodeOfflineLocationUpdateRequest = null;
            String strEncodeOfflineLocationUpdateRequest = null;
            try {
                try {
                    jSONObject2 = new JSONObject();
                    jSONObject = new JSONObject();
                    try {
                        SQLiteDatabase sQLiteDatabase = C4184b.this.f9533i;
                        String str = String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "CL", 5, 50);
                        cursorRawQuery2 = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, (String[]) null);
                    } catch (Exception unused) {
                        cursorRawQuery = null;
                        cursorRawQuery2 = null;
                        jSONObject = jSONObject;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursorRawQuery2 = null;
                }
            } catch (Exception unused2) {
                cursorRawQuery = null;
                jSONObject = null;
                cursorRawQuery2 = null;
            }
            if (cursorRawQuery2 != null) {
                try {
                    if (cursorRawQuery2.moveToFirst()) {
                        count = cursorRawQuery2.getCount();
                        JSONArray jSONArray = new JSONArray();
                        while (!cursorRawQuery2.isAfterLast()) {
                            jSONArray.put(cursorRawQuery2.getString(1));
                            cursorRawQuery2.moveToNext();
                        }
                        c10 = 0;
                        jSONObject2.put("cell", jSONArray);
                    } else {
                        c10 = 0;
                        count = 0;
                    }
                    SQLiteDatabase sQLiteDatabase2 = C4184b.this.f9533i;
                    Object[] objArr = new Object[3];
                    objArr[c10] = "AP";
                    objArr[1] = 5;
                    objArr[2] = 50;
                    String str2 = String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", objArr);
                    cursorRawQuery = !C0069s.m32a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery(str2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, str2, (String[]) null);
                } catch (Exception unused3) {
                    cursorRawQuery = null;
                    jSONObject = jSONObject;
                    if (cursorRawQuery != null) {
                    }
                    if (cursorRawQuery2 != null) {
                    }
                    if (jSONObject != null) {
                    }
                    if (jSONObject != null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                    }
                    if (cursorRawQuery2 != null) {
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            count2 = cursorRawQuery.getCount();
                            JSONArray jSONArray2 = new JSONArray();
                            while (!cursorRawQuery.isAfterLast()) {
                                jSONArray2.put(cursorRawQuery.getString(1));
                                cursorRawQuery.moveToNext();
                            }
                            jSONObject2.put("ap", jSONArray2);
                        } else {
                            count2 = 0;
                        }
                        jSONObject.put("type", "1");
                        jSONObject.put("cuid", C4271b.m10541a().f9973c);
                        jSONObject.put("ver", "1");
                        jSONObject.put("prod", C4271b.f9964f + ":" + C4271b.f9963e);
                        if (count != 0 || count2 != 0) {
                            jSONObject.put("model", jSONObject2);
                        }
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused4) {
                            }
                        }
                    } catch (Exception unused5) {
                        jSONObject = jSONObject;
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused6) {
                            }
                        }
                        if (cursorRawQuery2 != null) {
                        }
                        if (jSONObject != null) {
                            j9 = this.f9563k;
                            if (j9 != -1) {
                                strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                                this.f9563k = System.currentTimeMillis();
                            }
                        }
                        return jSONObject != null ? strEncodeOfflineLocationUpdateRequest : strEncodeOfflineLocationUpdateRequest;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused7) {
                            }
                        }
                        if (cursorRawQuery2 != null) {
                            throw th;
                        }
                        try {
                            cursorRawQuery2.close();
                            throw th;
                        } catch (Exception unused8) {
                            throw th;
                        }
                    }
                    if (cursorRawQuery2 != null) {
                        try {
                            cursorRawQuery2.close();
                        } catch (Exception unused9) {
                        }
                    }
                }
            }
            if (jSONObject != null && !jSONObject.has("model")) {
                j9 = this.f9563k;
                if (j9 != -1 || j9 + 86400000 < System.currentTimeMillis()) {
                    strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                    this.f9563k = System.currentTimeMillis();
                }
            }
            if (jSONObject != null && jSONObject.has("model")) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
        }

        /* renamed from: a */
        public void m10066a() throws Throwable {
            if (!m10059d() || this.f9558f) {
                return;
            }
            C4184b.this.f9531g.m10060e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m10055a(String str, String str2, String str3) {
            this.f9556d = str3;
            this.f9554b = String.format("http://%s/%s", str, str2);
            m10580a(false, "ofloc.map.baidu.com");
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) {
            if (z9 && this.f10040dP != null) {
                new Thread() { // from class: com.baidu.location.e.b.c.1
                    /* JADX WARN: Removed duplicated region for block: B:119:0x030d  */
                    /* JADX WARN: Removed duplicated region for block: B:183:0x04f4  */
                    /* JADX WARN: Removed duplicated region for block: B:186:0x051c A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:187:0x0520 A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:190:0x0546 A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:191:0x054a A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:194:0x0572 A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:195:0x0576 A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:198:0x059c A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:199:0x05a0 A[Catch: all -> 0x00b0, Exception -> 0x061c, TryCatch #3 {Exception -> 0x061c, blocks: (B:36:0x00a0, B:40:0x00b5, B:42:0x00bb, B:44:0x00c8, B:46:0x00d3, B:48:0x00d9, B:50:0x00ef, B:52:0x00f5, B:55:0x012b, B:57:0x0131, B:58:0x0158, B:61:0x0164, B:65:0x0188, B:71:0x01a6, B:79:0x01f0, B:81:0x020f, B:84:0x0218, B:87:0x0228, B:89:0x0247, B:92:0x0250, B:91:0x024c, B:95:0x025d, B:97:0x027a, B:100:0x0283, B:99:0x027f, B:83:0x0214, B:70:0x019e, B:77:0x01e8, B:76:0x01e3, B:64:0x0181, B:104:0x029c, B:106:0x02b9, B:107:0x02bd, B:109:0x02c2, B:111:0x02df, B:112:0x02e3, B:114:0x02e8, B:116:0x0305, B:117:0x0309, B:122:0x0318, B:124:0x031e, B:125:0x033d, B:128:0x034d, B:132:0x0375, B:138:0x0391, B:146:0x03df, B:148:0x03fe, B:151:0x0407, B:154:0x0416, B:156:0x0435, B:159:0x043e, B:162:0x044b, B:164:0x0468, B:165:0x046c, B:158:0x043a, B:150:0x0403, B:137:0x0389, B:144:0x03d7, B:143:0x03d2, B:131:0x036e, B:169:0x0483, B:171:0x04a0, B:172:0x04a4, B:174:0x04a9, B:176:0x04c6, B:177:0x04ca, B:179:0x04cf, B:181:0x04ec, B:182:0x04f0, B:184:0x04f5, B:186:0x051c, B:188:0x0523, B:190:0x0546, B:192:0x054d, B:194:0x0572, B:196:0x0579, B:198:0x059c, B:201:0x05a5, B:203:0x05ab, B:205:0x05b1, B:206:0x05b6, B:199:0x05a0, B:195:0x0576, B:191:0x054a, B:187:0x0520), top: B:253:0x00a0, outer: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:253:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Thread, java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        JSONObject jSONObject;
                        JSONObject jSONObject2;
                        JSONObject jSONObject3;
                        SQLiteDatabase sQLiteDatabase;
                        String str;
                        String str2;
                        char c10;
                        String str3;
                        SQLiteDatabase sQLiteDatabase2;
                        SQLiteDatabase sQLiteDatabase3;
                        SQLiteDatabase sQLiteDatabase4;
                        SQLiteDatabase sQLiteDatabase5;
                        int i9;
                        JSONObject jSONObject4;
                        boolean z10;
                        String str4;
                        String str5;
                        int i10;
                        int i11;
                        String str6;
                        String str7;
                        JSONObject jSONObject5;
                        JSONObject jSONObject6;
                        String str8;
                        String str9 = "CL";
                        String str10 = "AP";
                        super.run();
                        if (C4184b.this.f9532h == null || C4184b.this.f9533i == null || !C4184b.this.f9532h.isOpen() || !C4184b.this.f9533i.isOpen()) {
                            c.this.f9558f = false;
                            return;
                        }
                        try {
                            str8 = c.this.f10040dP;
                        } catch (Exception e10) {
                            e = e10;
                            jSONObject = null;
                            jSONObject2 = null;
                        }
                        if (str8 != null) {
                            jSONObject2 = new JSONObject(str8);
                            try {
                                jSONObject = jSONObject2.has("model") ? jSONObject2.getJSONObject("model") : null;
                            } catch (Exception e11) {
                                e = e11;
                                jSONObject = null;
                            }
                            try {
                            } catch (Exception e12) {
                                e = e12;
                                e.printStackTrace();
                                C4184b.this.f9532h.beginTransaction();
                                C4184b.this.f9533i.beginTransaction();
                                try {
                                    if (jSONObject3 != null) {
                                    }
                                    if (jSONObject2 != null) {
                                        c.this.f9561i = System.currentTimeMillis();
                                    }
                                    if (jSONObject2 != null) {
                                        c.this.f9557e.m10044a(jSONObject2.getString("bdlist").split(C6273f.f19308b));
                                    }
                                    if (jSONObject2 != null) {
                                        c.this.f9557e.m10042a(jSONObject2.getJSONObject("loadurl").getString(C5694c.f17705f), jSONObject2.getJSONObject("loadurl").getString("module"), jSONObject2.getJSONObject("loadurl").getString("req"));
                                    }
                                    String str11 = "cell";
                                    String str12 = ",";
                                    if (jSONObject == null) {
                                        str = "CL";
                                        str2 = "AP";
                                        c10 = 3;
                                        if (jSONObject == null) {
                                            str3 = "cell";
                                            sQLiteDatabase2 = C4184b.this.f9532h;
                                            String str13 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str2, str2, Integer.valueOf(C5725b.f17769f));
                                            if (C0069s.m32a(sQLiteDatabase2)) {
                                            }
                                            sQLiteDatabase3 = C4184b.this.f9532h;
                                            String str14 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str, str, Integer.valueOf(C5725b.f17769f));
                                            if (C0069s.m32a(sQLiteDatabase3)) {
                                            }
                                            sQLiteDatabase4 = C4184b.this.f9533i;
                                            String str15 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str2, str2, 10000);
                                            if (C0069s.m32a(sQLiteDatabase4)) {
                                            }
                                            sQLiteDatabase5 = C4184b.this.f9533i;
                                            String str16 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str, str, 10000);
                                            if (C0069s.m32a(sQLiteDatabase5)) {
                                            }
                                            if (jSONObject != null) {
                                                c.this.m10058c();
                                            }
                                            C4184b.this.f9532h.setTransactionSuccessful();
                                            C4184b.this.f9533i.setTransactionSuccessful();
                                            if (C4184b.this.f9532h != null) {
                                                C4184b.this.f9532h.endTransaction();
                                            }
                                            if (C4184b.this.f9533i != null) {
                                                sQLiteDatabase = C4184b.this.f9533i;
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                    }
                                    c cVar = c.this;
                                    cVar.f10040dP = null;
                                    cVar.f9558f = false;
                                } catch (Throwable th) {
                                    try {
                                        if (C4184b.this.f9532h != null && C4184b.this.f9532h.isOpen()) {
                                            C4184b.this.f9532h.endTransaction();
                                        }
                                        if (C4184b.this.f9533i != null && C4184b.this.f9533i.isOpen()) {
                                            C4184b.this.f9533i.endTransaction();
                                        }
                                    } catch (Exception unused) {
                                    }
                                    c cVar2 = c.this;
                                    cVar2.f10040dP = null;
                                    cVar2.f9558f = false;
                                    throw th;
                                }
                            }
                            jSONObject3 = jSONObject2.has("rgc") ? jSONObject2.getJSONObject("rgc") : null;
                        } else {
                            jSONObject3 = null;
                            jSONObject = null;
                            jSONObject2 = null;
                        }
                        try {
                            C4184b.this.f9532h.beginTransaction();
                            C4184b.this.f9533i.beginTransaction();
                        } catch (Exception unused2) {
                        }
                        try {
                            if (jSONObject3 != null) {
                                try {
                                    C4184b.this.f9525a.m10154k().m10182a(jSONObject3);
                                } catch (Exception unused3) {
                                    c.this.m10058c();
                                    if (C4184b.this.f9532h != null && C4184b.this.f9532h.isOpen()) {
                                        C4184b.this.f9532h.endTransaction();
                                    }
                                    if (C4184b.this.f9533i != null && C4184b.this.f9533i.isOpen()) {
                                        sQLiteDatabase = C4184b.this.f9533i;
                                    }
                                }
                            }
                            if (jSONObject2 != null && jSONObject2.has("type") && jSONObject2.getString("type").equals("0")) {
                                c.this.f9561i = System.currentTimeMillis();
                            }
                            if (jSONObject2 != null && jSONObject2.has("bdlist")) {
                                c.this.f9557e.m10044a(jSONObject2.getString("bdlist").split(C6273f.f19308b));
                            }
                            if (jSONObject2 != null && jSONObject2.has("loadurl")) {
                                c.this.f9557e.m10042a(jSONObject2.getJSONObject("loadurl").getString(C5694c.f17705f), jSONObject2.getJSONObject("loadurl").getString("module"), jSONObject2.getJSONObject("loadurl").getString("req"));
                            }
                            String str112 = "cell";
                            String str122 = ",";
                            if (jSONObject == null && jSONObject.has("cell")) {
                                JSONObject jSONObject7 = jSONObject.getJSONObject("cell");
                                Iterator<String> itKeys = jSONObject7.keys();
                                c10 = 3;
                                StringBuffer stringBuffer = new StringBuffer();
                                char c11 = 0;
                                StringBuffer stringBuffer2 = new StringBuffer();
                                StringBuffer stringBuffer3 = new StringBuffer();
                                int i12 = 0;
                                boolean z11 = true;
                                boolean z12 = true;
                                boolean z13 = true;
                                int i13 = 0;
                                int i14 = 0;
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    String string = jSONObject7.getString(next);
                                    Double dValueOf = Double.valueOf(string.split(",")[3]);
                                    if (z11) {
                                        str6 = str9;
                                        z11 = false;
                                    } else {
                                        str6 = str9;
                                        stringBuffer2.append(',');
                                    }
                                    stringBuffer2.append(next);
                                    int i15 = i12 + 1;
                                    if (dValueOf.doubleValue() > 0.0d) {
                                        if (z13) {
                                            str7 = str10;
                                            z13 = false;
                                        } else {
                                            str7 = str10;
                                            stringBuffer3.append(',');
                                        }
                                        stringBuffer3.append('(');
                                        stringBuffer3.append(next);
                                        stringBuffer3.append(',');
                                        stringBuffer3.append(string);
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(",");
                                        jSONObject5 = jSONObject7;
                                        sb.append(System.currentTimeMillis() / 1000);
                                        stringBuffer3.append(sb.toString());
                                        stringBuffer3.append(')');
                                        i13++;
                                    } else {
                                        str7 = str10;
                                        jSONObject5 = jSONObject7;
                                        if (z12) {
                                            z12 = false;
                                        } else {
                                            stringBuffer.append(',');
                                        }
                                        stringBuffer.append(next);
                                        i14++;
                                    }
                                    int i16 = i13;
                                    int i17 = i14;
                                    int i18 = 100;
                                    if (i15 >= 100) {
                                        SQLiteDatabase sQLiteDatabase6 = C4184b.this.f9533i;
                                        jSONObject6 = jSONObject5;
                                        Object[] objArr = new Object[1];
                                        objArr[c11] = stringBuffer2.toString();
                                        String str17 = String.format("DELETE FROM CL WHERE id IN (%s);", objArr);
                                        if (C0069s.m32a(sQLiteDatabase6)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase6, str17);
                                        } else {
                                            sQLiteDatabase6.execSQL(str17);
                                        }
                                        stringBuffer2.setLength(0);
                                        i12 -= 99;
                                        i18 = 100;
                                        z11 = true;
                                    } else {
                                        jSONObject6 = jSONObject5;
                                        i12 = i15;
                                    }
                                    if (i16 >= i18) {
                                        SQLiteDatabase sQLiteDatabase7 = C4184b.this.f9532h;
                                        String str18 = String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString());
                                        if (C0069s.m32a(sQLiteDatabase7)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase7, str18);
                                        } else {
                                            sQLiteDatabase7.execSQL(str18);
                                        }
                                        stringBuffer3.setLength(0);
                                        i16 -= 100;
                                        i18 = 100;
                                        z13 = true;
                                    }
                                    i13 = i16;
                                    if (i17 >= i18) {
                                        SQLiteDatabase sQLiteDatabase8 = C4184b.this.f9532h;
                                        String str19 = String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString());
                                        if (C0069s.m32a(sQLiteDatabase8)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase8, str19);
                                        } else {
                                            sQLiteDatabase8.execSQL(str19);
                                        }
                                        stringBuffer.setLength(0);
                                        i17 -= 100;
                                        z12 = true;
                                    }
                                    i14 = i17;
                                    str10 = str7;
                                    str9 = str6;
                                    jSONObject7 = jSONObject6;
                                    c11 = 0;
                                }
                                str = str9;
                                str2 = str10;
                                if (i12 > 0) {
                                    SQLiteDatabase sQLiteDatabase9 = C4184b.this.f9533i;
                                    String str20 = String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer2.toString());
                                    if (C0069s.m32a(sQLiteDatabase9)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase9, str20);
                                    } else {
                                        sQLiteDatabase9.execSQL(str20);
                                    }
                                }
                                if (i13 > 0) {
                                    SQLiteDatabase sQLiteDatabase10 = C4184b.this.f9532h;
                                    String str21 = String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString());
                                    if (C0069s.m32a(sQLiteDatabase10)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase10, str21);
                                    } else {
                                        sQLiteDatabase10.execSQL(str21);
                                    }
                                }
                                if (i14 > 0) {
                                    SQLiteDatabase sQLiteDatabase11 = C4184b.this.f9532h;
                                    String str22 = String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString());
                                    if (C0069s.m32a(sQLiteDatabase11)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase11, str22);
                                    } else {
                                        sQLiteDatabase11.execSQL(str22);
                                    }
                                }
                            } else {
                                str = "CL";
                                str2 = "AP";
                                c10 = 3;
                            }
                            if (jSONObject == null && jSONObject.has("ap")) {
                                JSONObject jSONObject8 = jSONObject.getJSONObject("ap");
                                Iterator<String> itKeys2 = jSONObject8.keys();
                                StringBuffer stringBuffer4 = new StringBuffer();
                                StringBuffer stringBuffer5 = new StringBuffer();
                                StringBuffer stringBuffer6 = new StringBuffer();
                                int i19 = 0;
                                boolean z14 = true;
                                boolean z15 = true;
                                boolean z16 = true;
                                int i20 = 0;
                                int i21 = 0;
                                while (true) {
                                    Iterator<String> it = itKeys2;
                                    i9 = i19;
                                    if (!itKeys2.hasNext()) {
                                        break;
                                    }
                                    boolean z17 = z14;
                                    String next2 = it.next();
                                    boolean z18 = z15;
                                    String string2 = jSONObject8.getString(next2);
                                    Double dValueOf2 = Double.valueOf(string2.split(str122)[c10]);
                                    if (z17) {
                                        jSONObject4 = jSONObject8;
                                        z17 = false;
                                    } else {
                                        jSONObject4 = jSONObject8;
                                        stringBuffer5.append(',');
                                    }
                                    stringBuffer5.append(next2);
                                    int i22 = i9 + 1;
                                    if (dValueOf2.doubleValue() > 0.0d) {
                                        if (z16) {
                                            z10 = false;
                                        } else {
                                            z10 = z16;
                                            stringBuffer6.append(',');
                                        }
                                        stringBuffer6.append('(');
                                        stringBuffer6.append(next2);
                                        stringBuffer6.append(',');
                                        stringBuffer6.append(string2);
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(str122);
                                        str4 = str112;
                                        sb2.append(System.currentTimeMillis() / 1000);
                                        stringBuffer6.append(sb2.toString());
                                        stringBuffer6.append(')');
                                        i20++;
                                    } else {
                                        z10 = z16;
                                        str4 = str112;
                                        if (z18) {
                                            z18 = false;
                                        } else {
                                            stringBuffer4.append(',');
                                        }
                                        stringBuffer4.append(next2);
                                        i21++;
                                    }
                                    int i23 = i20;
                                    int i24 = 100;
                                    if (i22 >= 100) {
                                        SQLiteDatabase sQLiteDatabase12 = C4184b.this.f9533i;
                                        str5 = str122;
                                        String str23 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString());
                                        if (C0069s.m32a(sQLiteDatabase12)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase12, str23);
                                        } else {
                                            sQLiteDatabase12.execSQL(str23);
                                        }
                                        stringBuffer5.setLength(0);
                                        i10 = i9 - 99;
                                        i24 = 100;
                                        z17 = true;
                                    } else {
                                        str5 = str122;
                                        i10 = i22;
                                    }
                                    if (i23 >= i24) {
                                        SQLiteDatabase sQLiteDatabase13 = C4184b.this.f9532h;
                                        i11 = i10;
                                        String str24 = String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString());
                                        if (C0069s.m32a(sQLiteDatabase13)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase13, str24);
                                        } else {
                                            sQLiteDatabase13.execSQL(str24);
                                        }
                                        stringBuffer6.setLength(0);
                                        i23 -= 100;
                                        z16 = true;
                                    } else {
                                        i11 = i10;
                                        z16 = z10;
                                    }
                                    if (i21 > 0) {
                                        SQLiteDatabase sQLiteDatabase14 = C4184b.this.f9532h;
                                        String str25 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString());
                                        if (C0069s.m32a(sQLiteDatabase14)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase14, str25);
                                        } else {
                                            sQLiteDatabase14.execSQL(str25);
                                        }
                                    }
                                    str112 = str4;
                                    i19 = i11;
                                    z15 = z18;
                                    itKeys2 = it;
                                    jSONObject8 = jSONObject4;
                                    str122 = str5;
                                    i20 = i23;
                                    z14 = z17;
                                }
                                str3 = str112;
                                if (i9 > 0) {
                                    SQLiteDatabase sQLiteDatabase15 = C4184b.this.f9533i;
                                    String str26 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString());
                                    if (C0069s.m32a(sQLiteDatabase15)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase15, str26);
                                    } else {
                                        sQLiteDatabase15.execSQL(str26);
                                    }
                                }
                                if (i20 > 0) {
                                    SQLiteDatabase sQLiteDatabase16 = C4184b.this.f9532h;
                                    String str27 = String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString());
                                    if (C0069s.m32a(sQLiteDatabase16)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase16, str27);
                                    } else {
                                        sQLiteDatabase16.execSQL(str27);
                                    }
                                }
                                if (i21 > 0) {
                                    SQLiteDatabase sQLiteDatabase17 = C4184b.this.f9532h;
                                    String str28 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString());
                                    if (C0069s.m32a(sQLiteDatabase17)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase17, str28);
                                    } else {
                                        sQLiteDatabase17.execSQL(str28);
                                    }
                                }
                            } else {
                                str3 = "cell";
                            }
                            sQLiteDatabase2 = C4184b.this.f9532h;
                            String str132 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str2, str2, Integer.valueOf(C5725b.f17769f));
                            if (C0069s.m32a(sQLiteDatabase2)) {
                                sQLiteDatabase2.execSQL(str132);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str132);
                            }
                            sQLiteDatabase3 = C4184b.this.f9532h;
                            String str142 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str, str, Integer.valueOf(C5725b.f17769f));
                            if (C0069s.m32a(sQLiteDatabase3)) {
                                sQLiteDatabase3.execSQL(str142);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, str142);
                            }
                            sQLiteDatabase4 = C4184b.this.f9533i;
                            String str152 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str2, str2, 10000);
                            if (C0069s.m32a(sQLiteDatabase4)) {
                                sQLiteDatabase4.execSQL(str152);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase4, str152);
                            }
                            sQLiteDatabase5 = C4184b.this.f9533i;
                            String str162 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str, str, 10000);
                            if (C0069s.m32a(sQLiteDatabase5)) {
                                sQLiteDatabase5.execSQL(str162);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase5, str162);
                            }
                            if (jSONObject != null && !jSONObject.has("ap") && !jSONObject.has(str3)) {
                                c.this.m10058c();
                            }
                            C4184b.this.f9532h.setTransactionSuccessful();
                            C4184b.this.f9533i.setTransactionSuccessful();
                            if (C4184b.this.f9532h != null && C4184b.this.f9532h.isOpen()) {
                                C4184b.this.f9532h.endTransaction();
                            }
                            if (C4184b.this.f9533i != null && C4184b.this.f9533i.isOpen()) {
                                sQLiteDatabase = C4184b.this.f9533i;
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Exception unused4) {
                        }
                        c cVar3 = c.this;
                        cVar3.f10040dP = null;
                        cVar3.f9558f = false;
                    }
                }.start();
            } else {
                this.f9558f = false;
                m10058c();
            }
        }
    }

    /* renamed from: a */
    private double m10029a(double d10, double d11, double d12, double d13) {
        double d14 = d13 - d11;
        double d15 = d12 - d10;
        double radians = Math.toRadians(d10);
        Math.toRadians(d11);
        double radians2 = Math.toRadians(d12);
        Math.toRadians(d13);
        double radians3 = Math.toRadians(d14);
        double radians4 = Math.toRadians(d15) / 2.0d;
        double d16 = radians3 / 2.0d;
        double dSin = (Math.sin(radians4) * Math.sin(radians4)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(d16) * Math.sin(d16));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6378137.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m10030a(ArrayList<a> arrayList, double d10) {
        boolean z9;
        if (arrayList.size() == 0) {
            return 0;
        }
        int i9 = 0;
        do {
            if (arrayList.size() >= 3) {
                double d11 = 0.0d;
                double d12 = 0.0d;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    d11 += arrayList.get(i10).f9542a;
                    d12 += arrayList.get(i10).f9543b;
                }
                double size = d11 / arrayList.size();
                double size2 = d12 / arrayList.size();
                double d13 = -1.0d;
                int i11 = -1;
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    double d14 = d13;
                    double dM10029a = m10029a(size2, size, arrayList.get(i12).f9543b, arrayList.get(i12).f9542a);
                    if (dM10029a > d14) {
                        d13 = dM10029a;
                        i11 = i12;
                    } else {
                        d13 = d14;
                    }
                }
                if (d13 <= d10 || i11 < 0 || i11 >= arrayList.size()) {
                    z9 = false;
                } else {
                    i9++;
                    arrayList.remove(i11);
                    z9 = true;
                }
            }
        } while (z9);
        return i9;
    }

    public C4184b(C4186d c4186d) throws IOException, SQLException {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        this.f9525a = c4186d;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase2 = null;
        try {
            File file = new File(c4186d.m10146c(), "ofl_location.db");
            if (!file.exists()) {
                file.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        this.f9532h = sQLiteDatabaseOpenOrCreateDatabase;
        if (sQLiteDatabaseOpenOrCreateDatabase != null) {
            try {
                if (!C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                }
                if (!C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                }
            } catch (Exception unused2) {
            }
        }
        try {
            File file2 = new File(this.f9525a.m10146c(), "ofl_statistics.db");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase2 = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused3) {
        }
        this.f9533i = sQLiteDatabaseOpenOrCreateDatabase2;
        if (sQLiteDatabaseOpenOrCreateDatabase2 != null) {
            try {
                if (!C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase2)) {
                    sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY, originid VARCHAR(15), frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase2, "CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY, originid VARCHAR(15), frequency INTEGER DEFAULT 0);");
                }
                if (!C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase2)) {
                    sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY, originid VARCHAR(40), frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase2, "CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY, originid VARCHAR(40), frequency INTEGER DEFAULT 0);");
                }
            } catch (Exception unused4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Cursor m10049a(C4187e.a aVar) throws Throwable {
        BDLocation bDLocationM10032a;
        LinkedHashMap<String, Integer> linkedHashMap;
        char c10;
        char c11;
        Double dValueOf;
        Double dValueOf2;
        String str;
        BDLocation bDLocation;
        Double dValueOf3;
        Double dValueOf4;
        BDLocation bDLocation2;
        List<Poi> listM10184b;
        String str2;
        int i9;
        BDLocation bDLocation3;
        String string;
        BDLocation bDLocation4 = new BDLocation();
        bDLocation4.setLocType(67);
        if (aVar.f9625c) {
            String str3 = aVar.f9624b;
            LinkedHashMap<String, Integer> linkedHashMap2 = aVar.f9631i;
            int i10 = aVar.f9628f;
            BDLocation bDLocation5 = aVar.f9629g;
            long jEncode3 = Long.MIN_VALUE;
            BDLocation bDLocationM10031a = (str3 == null || this.f9532h == null || (jEncode3 = Jni.encode3(str3)) == null) ? null : m10031a(jEncode3);
            if (linkedHashMap2 == null || linkedHashMap2.size() <= 0 || this.f9532h == null) {
                bDLocationM10032a = null;
            } else {
                this.f9537m.clear();
                this.f9536l.clear();
                this.f9538n.clear();
                bDLocationM10032a = m10032a(linkedHashMap2, bDLocationM10031a, i10);
            }
            if (bDLocationM10031a != null) {
                dValueOf = Double.valueOf(bDLocationM10031a.getLongitude());
                dValueOf2 = Double.valueOf(bDLocationM10031a.getLatitude());
                linkedHashMap = linkedHashMap2;
                c10 = 1;
                c11 = 0;
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM10031a.getLongitude(), bDLocationM10031a.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationM10031a.setCoorType("gcj02");
                bDLocationM10031a.setLatitude(dArrCoorEncrypt[1]);
                bDLocationM10031a.setLongitude(dArrCoorEncrypt[0]);
                bDLocationM10031a.setNetworkLocationType("cl");
            } else {
                linkedHashMap = linkedHashMap2;
                c10 = 1;
                c11 = 0;
                dValueOf = null;
                dValueOf2 = null;
            }
            if (bDLocationM10032a != null) {
                dValueOf3 = Double.valueOf(bDLocationM10032a.getLongitude());
                dValueOf4 = Double.valueOf(bDLocationM10032a.getLatitude());
                str = str3;
                bDLocation = bDLocation4;
                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocationM10032a.getLongitude(), bDLocationM10032a.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationM10032a.setCoorType("gcj02");
                bDLocationM10032a.setLatitude(dArrCoorEncrypt2[c10]);
                bDLocationM10032a.setLongitude(dArrCoorEncrypt2[c11]);
                bDLocationM10032a.setNetworkLocationType("wf");
            } else {
                str = str3;
                bDLocation = bDLocation4;
                dValueOf3 = null;
                dValueOf4 = null;
            }
            int i11 = (bDLocationM10031a == null || bDLocationM10032a != null) ? (bDLocationM10031a != null || bDLocationM10032a == null) ? (bDLocationM10031a == null || bDLocationM10032a == null) ? 0 : 4 : 2 : 1;
            boolean z9 = aVar.f9628f > 0;
            boolean z10 = linkedHashMap == null || linkedHashMap.size() <= 0;
            if (z9) {
                if (bDLocationM10032a == null) {
                    if (!z10 || bDLocationM10031a == null) {
                        bDLocation2 = bDLocation;
                        dValueOf = null;
                        dValueOf2 = null;
                    } else {
                        bDLocation2 = bDLocationM10031a;
                    }
                }
                dValueOf = dValueOf3;
                dValueOf2 = dValueOf4;
                bDLocation2 = bDLocationM10032a;
            } else {
                if (bDLocationM10032a == null) {
                    if (bDLocationM10031a != null) {
                    }
                }
                dValueOf = dValueOf3;
                dValueOf2 = dValueOf4;
                bDLocation2 = bDLocationM10032a;
            }
            if (aVar.f9627e && this.f9525a.m10155l().m10124l() && dValueOf2 != null && dValueOf != null) {
                bDLocation2.setAddr(this.f9525a.m10154k().m10181a(dValueOf.doubleValue(), dValueOf2.doubleValue()));
            }
            if (z9 && aVar.f9627e && bDLocation2.getAddrStr() == null) {
                bDLocation2 = bDLocation;
                i11 = 0;
                dValueOf = null;
                dValueOf2 = null;
            }
            if ((!aVar.f9626d && !aVar.f9630h) || dValueOf2 == null || dValueOf == null) {
                listM10184b = null;
            } else {
                listM10184b = this.f9525a.m10154k().m10184b(dValueOf.doubleValue(), dValueOf2.doubleValue());
                if (aVar.f9626d) {
                    bDLocation2.setPoiList(listM10184b);
                }
            }
            if (z9 && aVar.f9626d && (listM10184b == null || listM10184b.size() <= 0)) {
                bDLocation2 = bDLocation;
                i11 = 0;
            }
            if (!aVar.f9630h || listM10184b == null || listM10184b.size() <= 0) {
                str2 = null;
            } else {
                str2 = String.format(Locale.CHINA, "在%s附近", listM10184b.get(0).getName());
                bDLocation2.setLocationDescribe(str2);
            }
            if (z9 && aVar.f9630h && str2 == null) {
                bDLocation3 = bDLocation;
                i9 = 0;
            } else {
                i9 = i11;
                bDLocation3 = bDLocation2;
            }
            StringBuffer stringBuffer = new StringBuffer();
            String str4 = aVar.f9623a;
            if (str4 != null) {
                stringBuffer.append(str4);
                stringBuffer.append(C4187e.m10163a(bDLocationM10032a, bDLocationM10031a, aVar));
                stringBuffer.append(C4187e.m10162a(bDLocation3, i9));
                string = stringBuffer.toString();
            } else {
                string = null;
            }
            new b(str, jEncode3, bDLocationM10031a, bDLocationM10032a, bDLocation5, string, linkedHashMap) { // from class: com.baidu.location.e.b.1
            }.start();
            bDLocation4 = bDLocation3;
        }
        return C4187e.m10160a(bDLocation4);
    }

    /* renamed from: b */
    public void m10051b() throws Throwable {
        this.f9531g.m10066a();
    }

    /* renamed from: a */
    public SQLiteDatabase m10050a() {
        return this.f9533i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BDLocation m10031a(Long l9) throws Throwable {
        double d10;
        Cursor cursorRawQuery;
        double d11;
        int i9;
        double d12;
        double d13;
        int i10 = 0;
        this.f9540p = false;
        Long l10 = this.f9529e;
        Cursor cursor = null;
        boolean z9 = true;
        if (l10 == null || !l10.equals(l9)) {
            String str = String.format(Locale.US, "SELECT * FROM CL WHERE id = %d AND timestamp + %d > %d;", l9, 15552000, Long.valueOf(System.currentTimeMillis() / 1000));
            d10 = 0.0d;
            try {
                SQLiteDatabase sQLiteDatabase = this.f9532h;
                cursorRawQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, (String[]) null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                if (cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("cl")) > 0.0d) {
                                    try {
                                        d11 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("x"));
                                    } catch (Exception unused) {
                                        d11 = 0.0d;
                                    }
                                    try {
                                        d10 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("y"));
                                        i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("r"));
                                        if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("timestamp")) + 604800 < System.currentTimeMillis() / 1000) {
                                            this.f9540p = true;
                                        }
                                        if (i10 < 300) {
                                            i10 = 300;
                                        } else if (2000 < i10) {
                                            i10 = 2000;
                                        }
                                        this.f9527c = d11;
                                        this.f9528d = d10;
                                        this.f9526b = i10;
                                        this.f9529e = l9;
                                        d13 = d10;
                                        d10 = d11;
                                    } catch (Exception unused2) {
                                        if (cursorRawQuery != null) {
                                            try {
                                                cursorRawQuery.close();
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        i9 = i10;
                                        d12 = d11;
                                        if (!z9) {
                                        }
                                    }
                                } else {
                                    d13 = 0.0d;
                                    z9 = false;
                                }
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                i9 = i10;
                                d12 = d10;
                                d10 = d13;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception unused5) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused6) {
                        d11 = 0.0d;
                        z9 = false;
                        if (cursorRawQuery != null) {
                        }
                        i9 = i10;
                        d12 = d11;
                        if (!z9) {
                        }
                    }
                }
            } catch (Exception unused7) {
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            d12 = this.f9527c;
            d10 = this.f9528d;
            i9 = this.f9526b;
        }
        if (!z9) {
            return null;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setRadius(i9);
        bDLocation.setLatitude(d10);
        bDLocation.setLongitude(d12);
        bDLocation.setNetworkLocationType("cl");
        bDLocation.setLocType(66);
        return bDLocation;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0334 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x033a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BDLocation m10032a(LinkedHashMap<String, Integer> linkedHashMap, BDLocation bDLocation, int i9) throws Throwable {
        double latitude;
        double longitude;
        boolean z9;
        boolean z10;
        double d10;
        Cursor cursorRawQuery;
        double d11;
        Cursor cursor;
        double d12;
        boolean z11;
        int i10;
        double d13;
        double d14;
        int i11;
        double d15;
        double d16;
        ArrayList<a> arrayList;
        Long l9;
        double d17;
        double d18;
        int i12;
        int i13 = 0;
        this.f9539o.setLength(0);
        int i14 = 1;
        if (bDLocation != null) {
            latitude = bDLocation.getLatitude();
            longitude = bDLocation.getLongitude();
            z9 = true;
        } else {
            latitude = 0.0d;
            longitude = 0.0d;
            z9 = false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Map.Entry<String, Integer>> it = linkedHashMap.entrySet().iterator();
        boolean z12 = true;
        for (int i15 = 0; i15 < Math.min(linkedHashMap.size(), 30); i15++) {
            Map.Entry<String, Integer> next = it.next();
            String key = next.getKey();
            Integer value = next.getValue();
            if (value.intValue() < 0) {
                value = Integer.valueOf(-value.intValue());
            }
            Long lEncode3 = Jni.encode3(key);
            if (lEncode3 != null) {
                this.f9538n.put(lEncode3, key);
                if (z12) {
                    z12 = false;
                } else {
                    stringBuffer.append(',');
                }
                this.f9537m.put(lEncode3, value);
                stringBuffer.append(lEncode3);
            }
        }
        double d19 = 0.0d;
        int i16 = 3;
        int i17 = 2;
        String str = String.format(Locale.US, "SELECT * FROM AP WHERE id IN (%s) AND timestamp+%d>%d;", stringBuffer, 7776000, Long.valueOf(System.currentTimeMillis() / 1000));
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f9532h;
            if (C0069s.m32a(sQLiteDatabase)) {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, (String[]) null);
            } else {
                try {
                    cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
                } catch (Exception unused) {
                    cursorRawQuery = null;
                    d10 = 0.0d;
                    z10 = false;
                    if (cursorRawQuery != null) {
                    }
                    d11 = d19;
                    if (!z10) {
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursor2 != null) {
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            ArrayList<a> arrayList2 = new ArrayList<>();
                            while (!cursorRawQuery.isAfterLast()) {
                                Long lValueOf = Long.valueOf(cursorRawQuery.getLong(i13));
                                double d20 = cursorRawQuery.getDouble(i14);
                                double d21 = cursorRawQuery.getDouble(i17);
                                z10 = false;
                                try {
                                    int i18 = cursorRawQuery.getInt(i16);
                                    double d22 = cursorRawQuery.getDouble(4);
                                    int i19 = cursorRawQuery.getInt(5);
                                    this.f9536l.add(lValueOf);
                                    if (i19 + 604800 < System.currentTimeMillis() / 1000) {
                                        try {
                                            if (this.f9539o.length() > 0) {
                                                this.f9539o.append(",");
                                            }
                                            StringBuffer stringBuffer2 = this.f9539o;
                                            Locale locale = Locale.US;
                                            String str2 = this.f9538n.get(lValueOf);
                                            Object[] objArr = new Object[i16];
                                            objArr[0] = lValueOf;
                                            objArr[1] = str2;
                                            objArr[2] = 100000;
                                            stringBuffer2.append(String.format(locale, "(%d,\"%s\",%d)", objArr));
                                        } catch (Exception unused2) {
                                            d10 = 0.0d;
                                            i13 = 0;
                                            if (cursorRawQuery != null) {
                                            }
                                            d11 = d19;
                                            if (!z10) {
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursorRawQuery;
                                            if (cursor2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (d22 <= 0.0d) {
                                        cursorRawQuery.moveToNext();
                                    } else {
                                        if (d20 <= 0.0d || d21 <= 0.0d || i18 <= 0 || i18 >= 1000) {
                                            d15 = latitude;
                                            d16 = longitude;
                                            cursor = cursorRawQuery;
                                            arrayList = arrayList2;
                                        } else {
                                            if (z9) {
                                                cursor = cursorRawQuery;
                                                arrayList = arrayList2;
                                                l9 = lValueOf;
                                                d17 = d20;
                                                d18 = d21;
                                                i12 = 100;
                                                try {
                                                    try {
                                                        d15 = latitude;
                                                        d16 = longitude;
                                                        if (m10029a(latitude, longitude, d18, d17) > 10000.0d) {
                                                            cursor.moveToNext();
                                                            arrayList2 = arrayList;
                                                            cursorRawQuery = cursor;
                                                            longitude = d16;
                                                            latitude = d15;
                                                        }
                                                    } catch (Exception unused3) {
                                                        cursorRawQuery = cursor;
                                                        d10 = 0.0d;
                                                        i13 = 0;
                                                        if (cursorRawQuery != null) {
                                                        }
                                                        d11 = d19;
                                                        if (!z10) {
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    cursor2 = cursor;
                                                    if (cursor2 != null) {
                                                        try {
                                                            cursor2.close();
                                                        } catch (Exception unused4) {
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                d15 = latitude;
                                                d16 = longitude;
                                                cursor = cursorRawQuery;
                                                arrayList = arrayList2;
                                                l9 = lValueOf;
                                                d17 = d20;
                                                d18 = d21;
                                                i12 = 100;
                                            }
                                            arrayList.add(new a(d17, d18, Math.exp(Math.pow(Math.max(50.0d, i18), 0.6d) * (-0.065d) * ((Math.min(i12, Math.max(30, this.f9537m.get(l9).intValue())) > 70 ? (r2 - 70) / 30.0d : (r2 - 70) / 50.0d) + 1.0d))));
                                        }
                                        cursor.moveToNext();
                                        arrayList2 = arrayList;
                                        cursorRawQuery = cursor;
                                        longitude = d16;
                                        latitude = d15;
                                        i14 = 1;
                                        i13 = 0;
                                        i16 = 3;
                                        i17 = 2;
                                    }
                                    i14 = 1;
                                    i13 = 0;
                                    i17 = 2;
                                } catch (Exception unused5) {
                                }
                            }
                            double d23 = latitude;
                            double d24 = longitude;
                            cursor = cursorRawQuery;
                            ArrayList<a> arrayList3 = arrayList2;
                            z10 = false;
                            m10030a(arrayList3, 1000.0d);
                            double d25 = 0.0d;
                            double d26 = 0.0d;
                            double d27 = 0.0d;
                            int i20 = 0;
                            while (i20 < arrayList3.size()) {
                                a aVar = arrayList3.get(i20);
                                double d28 = aVar.f9544c;
                                if (d28 <= 0.0d) {
                                    i11 = i20;
                                } else {
                                    i11 = i20;
                                    d26 += aVar.f9542a * d28;
                                    d27 += aVar.f9543b * d28;
                                    d25 += d28;
                                }
                                i20 = i11 + 1;
                            }
                            if (d25 <= 0.0d || d26 <= 0.0d || d27 <= 0.0d) {
                                d11 = 0.0d;
                                d12 = 0.0d;
                                z11 = false;
                                i10 = 0;
                            } else {
                                double d29 = d26 / d25;
                                double d30 = d27 / d25;
                                float fM10029a = 0.0f;
                                int i21 = 0;
                                while (i21 < arrayList3.size()) {
                                    try {
                                        d13 = d29;
                                        d14 = d30;
                                        try {
                                            fM10029a = (float) (fM10029a + m10029a(d13, d14, arrayList3.get(i21).f9542a, arrayList3.get(i21).f9543b));
                                            i21++;
                                            d30 = d14;
                                            d29 = d13;
                                        } catch (Exception unused6) {
                                            d10 = d13;
                                            d19 = d14;
                                            cursorRawQuery = cursor;
                                            i13 = 0;
                                            z10 = true;
                                            if (cursorRawQuery != null) {
                                                try {
                                                    cursorRawQuery.close();
                                                } catch (Exception unused7) {
                                                }
                                            }
                                            d11 = d19;
                                            if (!z10) {
                                            }
                                        }
                                    } catch (Exception unused8) {
                                        d13 = d29;
                                        d14 = d30;
                                    }
                                }
                                d13 = d29;
                                d14 = d30;
                                int iRound = Math.round(fM10029a / arrayList3.size());
                                if (iRound < 30) {
                                    d12 = d13;
                                    d11 = d14;
                                    z11 = true;
                                    i10 = 30;
                                } else {
                                    i10 = 100 >= iRound ? iRound : 100;
                                    d12 = d13;
                                    d11 = d14;
                                    z11 = true;
                                }
                            }
                            if (!z9) {
                                try {
                                    if (arrayList3.size() <= 1) {
                                        z11 = false;
                                    }
                                } catch (Exception unused9) {
                                    z10 = z11;
                                    d19 = d11;
                                    d10 = d12;
                                    cursorRawQuery = cursor;
                                    i13 = i10;
                                    if (cursorRawQuery != null) {
                                    }
                                    d11 = d19;
                                    if (!z10) {
                                    }
                                }
                            }
                            if (arrayList3.size() < i9) {
                                boolean z13 = (((double) arrayList3.size()) * 1.0d) / ((double) linkedHashMap.size()) < 0.5d ? false : z11;
                                if (z9 && z13) {
                                    try {
                                        if (m10029a(d23, d24, d11, d12) <= 10000.0d) {
                                        }
                                        d10 = d12;
                                        i13 = i10;
                                    } catch (Exception unused10) {
                                        z10 = z13;
                                        d19 = d11;
                                        d10 = d12;
                                        cursorRawQuery = cursor;
                                        i13 = i10;
                                        if (cursorRawQuery != null) {
                                        }
                                        d11 = d19;
                                        if (!z10) {
                                        }
                                    }
                                } else {
                                    z10 = z13;
                                    d10 = d12;
                                    i13 = i10;
                                }
                            }
                        } else {
                            cursor = cursorRawQuery;
                            z10 = false;
                            d11 = 0.0d;
                            d10 = 0.0d;
                            i13 = 0;
                        }
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused11) {
                            }
                        }
                    } catch (Exception unused12) {
                        z10 = false;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor = cursorRawQuery;
                }
            }
        } catch (Exception unused13) {
            z10 = false;
            d10 = 0.0d;
            cursorRawQuery = null;
        } catch (Throwable th5) {
            th = th5;
            cursor2 = null;
        }
        if (!z10) {
            return null;
        }
        BDLocation bDLocation2 = new BDLocation();
        bDLocation2.setRadius(i13);
        bDLocation2.setLatitude(d11);
        bDLocation2.setLongitude(d10);
        bDLocation2.setNetworkLocationType("wf");
        bDLocation2.setLocType(66);
        return bDLocation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10035a(BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str, Long l9) throws SQLException {
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (bDLocation2 != null && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && m10029a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) > 300.0d) {
            Locale locale = Locale.US;
            String str2 = String.format(locale, "UPDATE CL SET cl = 0 WHERE id = %d;", l9);
            String str3 = String.format(locale, "INSERT OR REPLACE INTO CL VALUES (%d,\"%s\",%d);", l9, str, 100000);
            try {
                SQLiteDatabase sQLiteDatabase = this.f9532h;
                if (C0069s.m32a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
                } else {
                    sQLiteDatabase.execSQL(str2);
                }
                SQLiteDatabase sQLiteDatabase2 = this.f9533i;
                if (C0069s.m32a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
                } else {
                    sQLiteDatabase2.execSQL(str3);
                }
            } catch (Exception unused) {
            }
        }
        if (bDLocation3 == null || bDLocation.getNetworkLocationType() == null || !bDLocation.getNetworkLocationType().equals("wf") || m10029a(bDLocation3.getLatitude(), bDLocation3.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) <= 100.0d) {
            return;
        }
        try {
            String str4 = String.format("UPDATE AP SET cl = 0 WHERE id In (%s);", this.f9534j.toString());
            String str5 = String.format("INSERT OR REPLACE INTO AP VALUES %s;", this.f9535k.toString());
            SQLiteDatabase sQLiteDatabase3 = this.f9532h;
            if (C0069s.m32a(sQLiteDatabase3)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, str4);
            } else {
                sQLiteDatabase3.execSQL(str4);
            }
            SQLiteDatabase sQLiteDatabase4 = this.f9533i;
            if (C0069s.m32a(sQLiteDatabase4)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase4, str5);
            } else {
                sQLiteDatabase4.execSQL(str5);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[Catch: Exception -> 0x0020, PHI: r3 r9
  0x0022: PHI (r3v5 android.database.sqlite.SQLiteDatabase) = (r3v4 android.database.sqlite.SQLiteDatabase), (r3v7 android.database.sqlite.SQLiteDatabase) binds: [B:18:0x0052, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x0022: PHI (r9v6 java.lang.String) = (r9v5 java.lang.String), (r9v9 java.lang.String) binds: [B:18:0x0052, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x0014, B:8:0x001c, B:10:0x0022, B:13:0x003d, B:15:0x0045, B:17:0x004c, B:16:0x0049), top: B:29:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[Catch: Exception -> 0x0020, PHI: r3 r9
  0x001c: PHI (r3v6 android.database.sqlite.SQLiteDatabase) = (r3v4 android.database.sqlite.SQLiteDatabase), (r3v7 android.database.sqlite.SQLiteDatabase) binds: [B:18:0x0052, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x001c: PHI (r9v7 java.lang.String) = (r9v5 java.lang.String), (r9v9 java.lang.String) binds: [B:18:0x0052, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x0014, B:8:0x001c, B:10:0x0022, B:13:0x003d, B:15:0x0045, B:17:0x004c, B:16:0x0049), top: B:29:0x0008 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10041a(String str, Long l9, BDLocation bDLocation) throws SQLException {
        String str2;
        SQLiteDatabase sQLiteDatabase;
        if (str != null) {
            try {
                if (bDLocation != null) {
                    str2 = String.format(Locale.US, "UPDATE CL SET frequency=frequency+1 WHERE id = %d;", l9);
                    sQLiteDatabase = this.f9532h;
                    if (C0069s.m32a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
                    } else {
                        sQLiteDatabase.execSQL(str2);
                    }
                } else {
                    Locale locale = Locale.US;
                    String str3 = String.format(locale, "INSERT OR IGNORE INTO CL VALUES (%d,\"%s\",0);", l9, str);
                    str2 = String.format(locale, "UPDATE CL SET frequency=frequency+1 WHERE id = %d;", l9);
                    SQLiteDatabase sQLiteDatabase2 = this.f9533i;
                    if (C0069s.m32a(sQLiteDatabase2)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
                    } else {
                        sQLiteDatabase2.execSQL(str3);
                    }
                    sQLiteDatabase = this.f9533i;
                    if (!C0069s.m32a(sQLiteDatabase)) {
                    }
                }
            } catch (Exception unused) {
            }
            if (this.f9540p) {
                String str4 = String.format(Locale.US, "INSERT OR IGNORE INTO CL VALUES (%d,\"%s\",%d);", l9, str, 100000);
                try {
                    SQLiteDatabase sQLiteDatabase3 = this.f9533i;
                    if (C0069s.m32a(sQLiteDatabase3)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, str4);
                    } else {
                        sQLiteDatabase3.execSQL(str4);
                    }
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10042a(String str, String str2, String str3) {
        this.f9530f.m10055a(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10043a(LinkedHashMap<String, Integer> linkedHashMap) throws SQLException {
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return;
        }
        this.f9534j = new StringBuffer();
        this.f9535k = new StringBuffer();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        ConcurrentMap<Long, Integer> concurrentMap = this.f9537m;
        if (concurrentMap != null && concurrentMap.keySet() != null) {
            boolean z9 = true;
            boolean z10 = true;
            for (Long l9 : this.f9537m.keySet()) {
                try {
                    if (this.f9536l.contains(l9)) {
                        if (z9) {
                            z9 = false;
                        } else {
                            this.f9534j.append(',');
                            this.f9535k.append(',');
                        }
                        this.f9534j.append(l9);
                        String str = this.f9538n.get(l9);
                        StringBuffer stringBuffer3 = this.f9535k;
                        stringBuffer3.append('(');
                        stringBuffer3.append(l9);
                        stringBuffer3.append(',');
                        stringBuffer3.append('\"');
                        stringBuffer3.append(str);
                        stringBuffer3.append('\"');
                        stringBuffer3.append(',');
                        stringBuffer3.append(100000);
                        stringBuffer3.append(')');
                    } else {
                        String str2 = this.f9538n.get(l9);
                        if (z10) {
                            z10 = false;
                        } else {
                            stringBuffer.append(',');
                            stringBuffer2.append(',');
                        }
                        stringBuffer.append(l9);
                        stringBuffer2.append('(');
                        stringBuffer2.append(l9);
                        stringBuffer2.append(',');
                        stringBuffer2.append('\"');
                        stringBuffer2.append(str2);
                        stringBuffer2.append('\"');
                        stringBuffer2.append(",0)");
                    }
                } catch (Exception unused) {
                }
            }
        }
        String str3 = String.format(Locale.US, "UPDATE AP SET frequency=frequency+1 WHERE id IN(%s)", this.f9534j.toString());
        try {
            SQLiteDatabase sQLiteDatabase = this.f9532h;
            if (C0069s.m32a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str3);
            } else {
                sQLiteDatabase.execSQL(str3);
            }
        } catch (Exception unused2) {
        }
        StringBuffer stringBuffer4 = this.f9539o;
        if (stringBuffer4 != null && stringBuffer4.length() > 0) {
            if (stringBuffer2.length() > 0) {
                stringBuffer2.append(",");
            }
            stringBuffer2.append(this.f9539o);
        }
        try {
            String str4 = String.format("INSERT OR IGNORE INTO AP VALUES %s;", stringBuffer2.toString());
            String str5 = String.format("UPDATE AP SET frequency=frequency+1 WHERE id in (%s);", stringBuffer.toString());
            if (stringBuffer2.length() > 0) {
                SQLiteDatabase sQLiteDatabase2 = this.f9533i;
                if (C0069s.m32a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str4);
                } else {
                    sQLiteDatabase2.execSQL(str4);
                }
            }
            if (stringBuffer.length() > 0) {
                SQLiteDatabase sQLiteDatabase3 = this.f9533i;
                if (C0069s.m32a(sQLiteDatabase3)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, str5);
                } else {
                    sQLiteDatabase3.execSQL(str5);
                }
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10044a(String[] strArr) throws SQLException {
        this.f9525a.m10155l().m10113a(strArr);
    }
}
