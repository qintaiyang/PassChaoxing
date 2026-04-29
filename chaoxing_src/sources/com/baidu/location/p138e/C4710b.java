package com.baidu.location.p138e;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.Poi;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p138e.C4713e;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.heytap.mcssdk.constant.C27107a;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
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
import kotlin.text.C36700v0;
import org.joda.time.DateTimeConstants;
import org.json.JSONArray;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4710b {

    /* renamed from: a */
    private final C4712d f11252a;

    /* renamed from: b */
    private int f11253b;

    /* renamed from: c */
    private double f11254c;

    /* renamed from: d */
    private double f11255d;

    /* renamed from: e */
    private Long f11256e;

    /* renamed from: h */
    private final SQLiteDatabase f11259h;

    /* renamed from: i */
    private final SQLiteDatabase f11260i;

    /* renamed from: p */
    private boolean f11267p = false;

    /* renamed from: f */
    private final c f11257f = new c(this, true);

    /* renamed from: g */
    private final c f11258g = new c(this, false);

    /* renamed from: o */
    private StringBuffer f11266o = new StringBuffer();

    /* renamed from: j */
    private StringBuffer f11261j = null;

    /* renamed from: k */
    private StringBuffer f11262k = null;

    /* renamed from: l */
    private HashSet<Long> f11263l = new HashSet<>();

    /* renamed from: m */
    private ConcurrentMap<Long, Integer> f11264m = new ConcurrentHashMap();

    /* renamed from: n */
    private ConcurrentMap<Long, String> f11265n = new ConcurrentHashMap();

    /* renamed from: com.baidu.location.e.b$a */
    public static final class a {

        /* renamed from: a */
        double f11269a;

        /* renamed from: b */
        double f11270b;

        /* renamed from: c */
        double f11271c;

        private a(double d11, double d12, double d13) {
            this.f11269a = d11;
            this.f11270b = d12;
            this.f11271c = d13;
        }
    }

    /* renamed from: com.baidu.location.e.b$b */
    public class b extends Thread {

        /* renamed from: a */
        private String f11272a;

        /* renamed from: c */
        private Long f11274c;

        /* renamed from: d */
        private BDLocation f11275d;

        /* renamed from: e */
        private BDLocation f11276e;

        /* renamed from: f */
        private BDLocation f11277f;

        /* renamed from: g */
        private String f11278g;

        /* renamed from: h */
        private LinkedHashMap<String, Integer> f11279h;

        private b(String str, Long l11, BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str2, LinkedHashMap<String, Integer> linkedHashMap) {
            this.f11272a = str;
            this.f11274c = l11;
            this.f11275d = bDLocation;
            this.f11276e = bDLocation2;
            this.f11277f = bDLocation3;
            this.f11278g = str2;
            this.f11279h = linkedHashMap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                C4710b.this.m13322a(this.f11272a, this.f11274c, this.f11275d);
                C4710b.this.f11261j = null;
                C4710b.this.f11262k = null;
                C4710b.this.m13324a(this.f11279h);
                C4710b.this.m13316a(this.f11277f, this.f11275d, this.f11276e, this.f11272a, this.f11274c);
                if (this.f11278g != null) {
                    C4710b.this.f11252a.m13434j().m13451a(this.f11278g);
                }
            } catch (Exception unused) {
            }
            this.f11279h = null;
            this.f11272a = null;
            this.f11278g = null;
            this.f11274c = null;
            this.f11275d = null;
            this.f11276e = null;
            this.f11277f = null;
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.e.b$c */
    public final class c extends AbstractC4804g {

        /* renamed from: b */
        private String f11281b;

        /* renamed from: c */
        private final String f11282c;

        /* renamed from: d */
        private String f11283d;

        /* renamed from: e */
        private C4710b f11284e;

        /* renamed from: f */
        private boolean f11285f = false;

        /* renamed from: g */
        private int f11286g = 0;

        /* renamed from: h */
        private long f11287h = -1;

        /* renamed from: i */
        private long f11288i = -1;

        /* renamed from: j */
        private long f11289j = -1;

        /* renamed from: k */
        private long f11290k = -1;

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m13341e() throws Throwable {
            String strM13343g;
            this.f11283d = null;
            if (m13346j()) {
                long j11 = this.f11288i;
                if (j11 == -1 || j11 + 86400000 <= System.currentTimeMillis()) {
                    strM13343g = m13342f();
                }
                if (this.f11283d == null) {
                    long j12 = this.f11289j;
                    if (j12 == -1 || j12 + 86400000 <= System.currentTimeMillis()) {
                        this.f11283d = C4710b.this.f11252a.m13435k().m13464a() ? m13344h() : m13345i();
                    }
                }
                if (this.f11283d == null) {
                    ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
                    if (executorServiceM13171c != null) {
                        m13859a(executorServiceM13171c, "https://ofloc.map.baidu.com/offline_loc");
                        return;
                    } else {
                        m13863e("https://ofloc.map.baidu.com/offline_loc");
                        return;
                    }
                }
                return;
            }
            strM13343g = m13343g();
            this.f11283d = strM13343g;
            if (this.f11283d == null) {
            }
            if (this.f11283d == null) {
            }
        }

        /* renamed from: f */
        private String m13342f() {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                jSONObject.put("type", "0");
                jSONObject.put("cuid", C4797b.m13822a().f11700c);
                jSONObject.put("ver", "1");
                jSONObject.put("prod", C4797b.f11691f + Constants.COLON_SEPARATOR + C4797b.f11690e);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* renamed from: h */
        private String m13344h() {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "2");
                    jSONObject.put("ver", "1");
                    jSONObject.put("cuid", C4797b.m13822a().f11700c);
                    jSONObject.put("prod", C4797b.f11691f + Constants.COLON_SEPARATOR + C4797b.f11690e);
                    this.f11289j = System.currentTimeMillis();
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
        private String m13345i() {
            JSONObject jSONObject;
            JSONObject jSONObjectM13466b;
            try {
                jSONObjectM13466b = C4710b.this.f11252a.m13435k().m13466b();
            } catch (Exception unused) {
            }
            if (jSONObjectM13466b != null) {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "3");
                    jSONObject.put("ver", "1");
                    jSONObject.put("cuid", C4797b.m13822a().f11700c);
                    jSONObject.put("prod", C4797b.f11691f + Constants.COLON_SEPARATOR + C4797b.f11690e);
                    jSONObject.put("rgc", jSONObjectM13466b);
                    this.f11289j = System.currentTimeMillis();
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
        private boolean m13346j() throws Throwable {
            Throwable th2;
            Cursor cursor;
            Cursor cursor2;
            Cursor cursorRawQuery;
            Cursor cursorRawQuery2 = null;
            boolean z11 = true;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = C4710b.this.f11259h;
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM AP;", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*) FROM AP;", null);
                } catch (Exception unused) {
                }
                try {
                    SQLiteDatabase sQLiteDatabase2 = C4710b.this.f11259h;
                    cursorRawQuery2 = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery("SELECT COUNT(*) FROM CL", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, "SELECT COUNT(*) FROM CL", null);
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
                    return z11;
                } catch (Throwable th3) {
                    cursor = cursorRawQuery2;
                    cursorRawQuery2 = cursorRawQuery;
                    th2 = th3;
                    if (cursorRawQuery2 != null) {
                        try {
                            cursorRawQuery2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (cursor == null) {
                        throw th2;
                    }
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception unused5) {
                        throw th2;
                    }
                }
            } catch (Exception unused6) {
                cursor2 = null;
            } catch (Throwable th4) {
                th2 = th4;
                cursor = null;
            }
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery2 != null && cursorRawQuery2.moveToFirst()) {
                if (cursorRawQuery.getInt(0) == 0) {
                    if (cursorRawQuery2.getInt(0) != 0) {
                        z11 = false;
                    }
                }
                return z11;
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
            return z11;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11285f = true;
            this.f11765dN = this.f11281b;
            this.f11769dR.clear();
            this.f11769dR.put("qt", this.f11282c);
            this.f11769dR.put(HiAnalyticsConstant.Direction.REQUEST, this.f11283d);
        }

        public c(C4710b c4710b, boolean z11) {
            this.f11284e = c4710b;
            this.f11282c = z11 ? TrackLoadSettingsAtom.TYPE : "update";
            this.f11769dR = new HashMap();
            this.f11281b = C4712d.f11325a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m13339c() {
            this.f11286g++;
            this.f11287h = System.currentTimeMillis();
        }

        /* renamed from: d */
        private boolean m13340d() {
            if (this.f11286g < 2) {
                return true;
            }
            if (this.f11287h + C27107a.f102059g >= System.currentTimeMillis()) {
                return false;
            }
            this.f11286g = 0;
            this.f11287h = -1L;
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
        private String m13343g() throws Throwable {
            Cursor cursorRawQuery;
            JSONObject jSONObject;
            Cursor cursorRawQuery2;
            long j11;
            JSONObject jSONObject2;
            int count;
            char c11;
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
                        SQLiteDatabase sQLiteDatabase = C4710b.this.f11260i;
                        String str = String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "CL", 5, 50);
                        cursorRawQuery2 = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, null);
                    } catch (Exception unused) {
                        cursorRawQuery = null;
                        cursorRawQuery2 = null;
                        jSONObject = jSONObject;
                    }
                } catch (Throwable th2) {
                    th = th2;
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
                        c11 = 0;
                        jSONObject2.put("cell", jSONArray);
                    } else {
                        c11 = 0;
                        count = 0;
                    }
                    SQLiteDatabase sQLiteDatabase2 = C4710b.this.f11260i;
                    Object[] objArr = new Object[3];
                    objArr[c11] = "AP";
                    objArr[1] = 5;
                    objArr[2] = 50;
                    String str2 = String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", objArr);
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery(str2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, str2, null);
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
                } catch (Throwable th3) {
                    th = th3;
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
                            jSONObject2.put(AdvertisementOption.AD_PACKAGE, jSONArray2);
                        } else {
                            count2 = 0;
                        }
                        jSONObject.put("type", "1");
                        jSONObject.put("cuid", C4797b.m13822a().f11700c);
                        jSONObject.put("ver", "1");
                        jSONObject.put("prod", C4797b.f11691f + Constants.COLON_SEPARATOR + C4797b.f11690e);
                        if (count != 0 || count2 != 0) {
                            jSONObject.put(com.taobao.accs.common.Constants.KEY_MODEL, jSONObject2);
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
                            j11 = this.f11290k;
                            if (j11 != -1) {
                                strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                                this.f11290k = System.currentTimeMillis();
                            }
                        }
                        return jSONObject != null ? strEncodeOfflineLocationUpdateRequest : strEncodeOfflineLocationUpdateRequest;
                    } catch (Throwable th4) {
                        th = th4;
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
            if (jSONObject != null && !jSONObject.has(com.taobao.accs.common.Constants.KEY_MODEL)) {
                j11 = this.f11290k;
                if (j11 != -1 || j11 + 86400000 < System.currentTimeMillis()) {
                    strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                    this.f11290k = System.currentTimeMillis();
                }
            }
            if (jSONObject != null && jSONObject.has(com.taobao.accs.common.Constants.KEY_MODEL)) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
        }

        /* renamed from: a */
        public void m13347a() throws Throwable {
            if (!m13340d() || this.f11285f) {
                return;
            }
            C4710b.this.f11258g.m13341e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13336a(String str, String str2, String str3) {
            this.f11283d = str3;
            this.f11281b = String.format("http://%s/%s", str, str2);
            m13861a(false, "ofloc.map.baidu.com");
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            if (z11 && this.f11767dP != null) {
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
                        char c11;
                        String str3;
                        SQLiteDatabase sQLiteDatabase2;
                        SQLiteDatabase sQLiteDatabase3;
                        SQLiteDatabase sQLiteDatabase4;
                        SQLiteDatabase sQLiteDatabase5;
                        int i11;
                        JSONObject jSONObject4;
                        boolean z12;
                        String str4;
                        String str5;
                        int i12;
                        int i13;
                        String str6;
                        String str7;
                        JSONObject jSONObject5;
                        JSONObject jSONObject6;
                        String str8;
                        String str9 = "CL";
                        String str10 = "AP";
                        super.run();
                        if (C4710b.this.f11259h == null || C4710b.this.f11260i == null || !C4710b.this.f11259h.isOpen() || !C4710b.this.f11260i.isOpen()) {
                            c.this.f11285f = false;
                            return;
                        }
                        try {
                            str8 = c.this.f11767dP;
                        } catch (Exception e11) {
                            e = e11;
                            jSONObject = null;
                            jSONObject2 = null;
                        }
                        if (str8 != null) {
                            jSONObject2 = new JSONObject(str8);
                            try {
                                jSONObject = jSONObject2.has(com.taobao.accs.common.Constants.KEY_MODEL) ? jSONObject2.getJSONObject(com.taobao.accs.common.Constants.KEY_MODEL) : null;
                            } catch (Exception e12) {
                                e = e12;
                                jSONObject = null;
                            }
                            try {
                            } catch (Exception e13) {
                                e = e13;
                                e.printStackTrace();
                                C4710b.this.f11259h.beginTransaction();
                                C4710b.this.f11260i.beginTransaction();
                                try {
                                    if (jSONObject3 != null) {
                                    }
                                    if (jSONObject2 != null) {
                                        c.this.f11288i = System.currentTimeMillis();
                                    }
                                    if (jSONObject2 != null) {
                                        c.this.f11284e.m13325a(jSONObject2.getString("bdlist").split(";"));
                                    }
                                    if (jSONObject2 != null) {
                                        c.this.f11284e.m13323a(jSONObject2.getJSONObject("loadurl").getString("host"), jSONObject2.getJSONObject("loadurl").getString("module"), jSONObject2.getJSONObject("loadurl").getString(HiAnalyticsConstant.Direction.REQUEST));
                                    }
                                    String str11 = "cell";
                                    String str12 = ",";
                                    if (jSONObject == null) {
                                        str = "CL";
                                        str2 = "AP";
                                        c11 = 3;
                                        if (jSONObject == null) {
                                            str3 = "cell";
                                            sQLiteDatabase2 = C4710b.this.f11259h;
                                            String str13 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str2, str2, 200000);
                                            if (C0264s.m968a(sQLiteDatabase2)) {
                                            }
                                            sQLiteDatabase3 = C4710b.this.f11259h;
                                            String str14 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str, str, 200000);
                                            if (C0264s.m968a(sQLiteDatabase3)) {
                                            }
                                            sQLiteDatabase4 = C4710b.this.f11260i;
                                            String str15 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str2, str2, 10000);
                                            if (C0264s.m968a(sQLiteDatabase4)) {
                                            }
                                            sQLiteDatabase5 = C4710b.this.f11260i;
                                            String str16 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str, str, 10000);
                                            if (C0264s.m968a(sQLiteDatabase5)) {
                                            }
                                            if (jSONObject != null) {
                                                c.this.m13339c();
                                            }
                                            C4710b.this.f11259h.setTransactionSuccessful();
                                            C4710b.this.f11260i.setTransactionSuccessful();
                                            if (C4710b.this.f11259h != null) {
                                                C4710b.this.f11259h.endTransaction();
                                            }
                                            if (C4710b.this.f11260i != null) {
                                                sQLiteDatabase = C4710b.this.f11260i;
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                    }
                                    c cVar = c.this;
                                    cVar.f11767dP = null;
                                    cVar.f11285f = false;
                                } catch (Throwable th2) {
                                    try {
                                        if (C4710b.this.f11259h != null && C4710b.this.f11259h.isOpen()) {
                                            C4710b.this.f11259h.endTransaction();
                                        }
                                        if (C4710b.this.f11260i != null && C4710b.this.f11260i.isOpen()) {
                                            C4710b.this.f11260i.endTransaction();
                                        }
                                    } catch (Exception unused) {
                                    }
                                    c cVar2 = c.this;
                                    cVar2.f11767dP = null;
                                    cVar2.f11285f = false;
                                    throw th2;
                                }
                            }
                            jSONObject3 = jSONObject2.has("rgc") ? jSONObject2.getJSONObject("rgc") : null;
                        } else {
                            jSONObject3 = null;
                            jSONObject = null;
                            jSONObject2 = null;
                        }
                        try {
                            C4710b.this.f11259h.beginTransaction();
                            C4710b.this.f11260i.beginTransaction();
                        } catch (Exception unused2) {
                        }
                        try {
                            if (jSONObject3 != null) {
                                try {
                                    C4710b.this.f11252a.m13435k().m13463a(jSONObject3);
                                } catch (Exception unused3) {
                                    c.this.m13339c();
                                    if (C4710b.this.f11259h != null && C4710b.this.f11259h.isOpen()) {
                                        C4710b.this.f11259h.endTransaction();
                                    }
                                    if (C4710b.this.f11260i != null && C4710b.this.f11260i.isOpen()) {
                                        sQLiteDatabase = C4710b.this.f11260i;
                                    }
                                }
                            }
                            if (jSONObject2 != null && jSONObject2.has("type") && jSONObject2.getString("type").equals("0")) {
                                c.this.f11288i = System.currentTimeMillis();
                            }
                            if (jSONObject2 != null && jSONObject2.has("bdlist")) {
                                c.this.f11284e.m13325a(jSONObject2.getString("bdlist").split(";"));
                            }
                            if (jSONObject2 != null && jSONObject2.has("loadurl")) {
                                c.this.f11284e.m13323a(jSONObject2.getJSONObject("loadurl").getString("host"), jSONObject2.getJSONObject("loadurl").getString("module"), jSONObject2.getJSONObject("loadurl").getString(HiAnalyticsConstant.Direction.REQUEST));
                            }
                            String str112 = "cell";
                            String str122 = ",";
                            if (jSONObject == null && jSONObject.has("cell")) {
                                JSONObject jSONObject7 = jSONObject.getJSONObject("cell");
                                Iterator itKeys = jSONObject7.keys();
                                c11 = 3;
                                StringBuffer stringBuffer = new StringBuffer();
                                char c12 = 0;
                                StringBuffer stringBuffer2 = new StringBuffer();
                                StringBuffer stringBuffer3 = new StringBuffer();
                                int i14 = 0;
                                boolean z13 = true;
                                boolean z14 = true;
                                boolean z15 = true;
                                int i15 = 0;
                                int i16 = 0;
                                while (itKeys.hasNext()) {
                                    String str17 = (String) itKeys.next();
                                    String string = jSONObject7.getString(str17);
                                    Double dValueOf = Double.valueOf(string.split(",")[3]);
                                    if (z13) {
                                        str6 = str9;
                                        z13 = false;
                                    } else {
                                        str6 = str9;
                                        stringBuffer2.append(',');
                                    }
                                    stringBuffer2.append(str17);
                                    int i17 = i14 + 1;
                                    if (dValueOf.doubleValue() > 0.0d) {
                                        if (z15) {
                                            str7 = str10;
                                            z15 = false;
                                        } else {
                                            str7 = str10;
                                            stringBuffer3.append(',');
                                        }
                                        stringBuffer3.append('(');
                                        stringBuffer3.append(str17);
                                        stringBuffer3.append(',');
                                        stringBuffer3.append(string);
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(",");
                                        jSONObject5 = jSONObject7;
                                        sb2.append(System.currentTimeMillis() / 1000);
                                        stringBuffer3.append(sb2.toString());
                                        stringBuffer3.append(')');
                                        i15++;
                                    } else {
                                        str7 = str10;
                                        jSONObject5 = jSONObject7;
                                        if (z14) {
                                            z14 = false;
                                        } else {
                                            stringBuffer.append(',');
                                        }
                                        stringBuffer.append(str17);
                                        i16++;
                                    }
                                    int i18 = i15;
                                    int i19 = i16;
                                    int i21 = 100;
                                    if (i17 >= 100) {
                                        SQLiteDatabase sQLiteDatabase6 = C4710b.this.f11260i;
                                        jSONObject6 = jSONObject5;
                                        Object[] objArr = new Object[1];
                                        objArr[c12] = stringBuffer2.toString();
                                        String str18 = String.format("DELETE FROM CL WHERE id IN (%s);", objArr);
                                        if (C0264s.m968a(sQLiteDatabase6)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase6, str18);
                                        } else {
                                            sQLiteDatabase6.execSQL(str18);
                                        }
                                        stringBuffer2.setLength(0);
                                        i14 -= 99;
                                        i21 = 100;
                                        z13 = true;
                                    } else {
                                        jSONObject6 = jSONObject5;
                                        i14 = i17;
                                    }
                                    if (i18 >= i21) {
                                        SQLiteDatabase sQLiteDatabase7 = C4710b.this.f11259h;
                                        String str19 = String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString());
                                        if (C0264s.m968a(sQLiteDatabase7)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase7, str19);
                                        } else {
                                            sQLiteDatabase7.execSQL(str19);
                                        }
                                        stringBuffer3.setLength(0);
                                        i18 -= 100;
                                        i21 = 100;
                                        z15 = true;
                                    }
                                    i15 = i18;
                                    if (i19 >= i21) {
                                        SQLiteDatabase sQLiteDatabase8 = C4710b.this.f11259h;
                                        String str20 = String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString());
                                        if (C0264s.m968a(sQLiteDatabase8)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase8, str20);
                                        } else {
                                            sQLiteDatabase8.execSQL(str20);
                                        }
                                        stringBuffer.setLength(0);
                                        i19 -= 100;
                                        z14 = true;
                                    }
                                    i16 = i19;
                                    str10 = str7;
                                    str9 = str6;
                                    jSONObject7 = jSONObject6;
                                    c12 = 0;
                                }
                                str = str9;
                                str2 = str10;
                                if (i14 > 0) {
                                    SQLiteDatabase sQLiteDatabase9 = C4710b.this.f11260i;
                                    String str21 = String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer2.toString());
                                    if (C0264s.m968a(sQLiteDatabase9)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase9, str21);
                                    } else {
                                        sQLiteDatabase9.execSQL(str21);
                                    }
                                }
                                if (i15 > 0) {
                                    SQLiteDatabase sQLiteDatabase10 = C4710b.this.f11259h;
                                    String str22 = String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString());
                                    if (C0264s.m968a(sQLiteDatabase10)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase10, str22);
                                    } else {
                                        sQLiteDatabase10.execSQL(str22);
                                    }
                                }
                                if (i16 > 0) {
                                    SQLiteDatabase sQLiteDatabase11 = C4710b.this.f11259h;
                                    String str23 = String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString());
                                    if (C0264s.m968a(sQLiteDatabase11)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase11, str23);
                                    } else {
                                        sQLiteDatabase11.execSQL(str23);
                                    }
                                }
                            } else {
                                str = "CL";
                                str2 = "AP";
                                c11 = 3;
                            }
                            if (jSONObject == null && jSONObject.has(AdvertisementOption.AD_PACKAGE)) {
                                JSONObject jSONObject8 = jSONObject.getJSONObject(AdvertisementOption.AD_PACKAGE);
                                Iterator itKeys2 = jSONObject8.keys();
                                StringBuffer stringBuffer4 = new StringBuffer();
                                StringBuffer stringBuffer5 = new StringBuffer();
                                StringBuffer stringBuffer6 = new StringBuffer();
                                int i22 = 0;
                                boolean z16 = true;
                                boolean z17 = true;
                                boolean z18 = true;
                                int i23 = 0;
                                int i24 = 0;
                                while (true) {
                                    Iterator it = itKeys2;
                                    i11 = i22;
                                    if (!itKeys2.hasNext()) {
                                        break;
                                    }
                                    boolean z19 = z16;
                                    String str24 = (String) it.next();
                                    boolean z21 = z17;
                                    String string2 = jSONObject8.getString(str24);
                                    Double dValueOf2 = Double.valueOf(string2.split(str122)[c11]);
                                    if (z19) {
                                        jSONObject4 = jSONObject8;
                                        z19 = false;
                                    } else {
                                        jSONObject4 = jSONObject8;
                                        stringBuffer5.append(',');
                                    }
                                    stringBuffer5.append(str24);
                                    int i25 = i11 + 1;
                                    if (dValueOf2.doubleValue() > 0.0d) {
                                        if (z18) {
                                            z12 = false;
                                        } else {
                                            z12 = z18;
                                            stringBuffer6.append(',');
                                        }
                                        stringBuffer6.append('(');
                                        stringBuffer6.append(str24);
                                        stringBuffer6.append(',');
                                        stringBuffer6.append(string2);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(str122);
                                        str4 = str112;
                                        sb3.append(System.currentTimeMillis() / 1000);
                                        stringBuffer6.append(sb3.toString());
                                        stringBuffer6.append(')');
                                        i23++;
                                    } else {
                                        z12 = z18;
                                        str4 = str112;
                                        if (z21) {
                                            z21 = false;
                                        } else {
                                            stringBuffer4.append(',');
                                        }
                                        stringBuffer4.append(str24);
                                        i24++;
                                    }
                                    int i26 = i23;
                                    int i27 = 100;
                                    if (i25 >= 100) {
                                        SQLiteDatabase sQLiteDatabase12 = C4710b.this.f11260i;
                                        str5 = str122;
                                        String str25 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString());
                                        if (C0264s.m968a(sQLiteDatabase12)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase12, str25);
                                        } else {
                                            sQLiteDatabase12.execSQL(str25);
                                        }
                                        stringBuffer5.setLength(0);
                                        i12 = i11 - 99;
                                        i27 = 100;
                                        z19 = true;
                                    } else {
                                        str5 = str122;
                                        i12 = i25;
                                    }
                                    if (i26 >= i27) {
                                        SQLiteDatabase sQLiteDatabase13 = C4710b.this.f11259h;
                                        i13 = i12;
                                        String str26 = String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString());
                                        if (C0264s.m968a(sQLiteDatabase13)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase13, str26);
                                        } else {
                                            sQLiteDatabase13.execSQL(str26);
                                        }
                                        stringBuffer6.setLength(0);
                                        i26 -= 100;
                                        z18 = true;
                                    } else {
                                        i13 = i12;
                                        z18 = z12;
                                    }
                                    if (i24 > 0) {
                                        SQLiteDatabase sQLiteDatabase14 = C4710b.this.f11259h;
                                        String str27 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString());
                                        if (C0264s.m968a(sQLiteDatabase14)) {
                                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase14, str27);
                                        } else {
                                            sQLiteDatabase14.execSQL(str27);
                                        }
                                    }
                                    str112 = str4;
                                    i22 = i13;
                                    z17 = z21;
                                    itKeys2 = it;
                                    jSONObject8 = jSONObject4;
                                    str122 = str5;
                                    i23 = i26;
                                    z16 = z19;
                                }
                                str3 = str112;
                                if (i11 > 0) {
                                    SQLiteDatabase sQLiteDatabase15 = C4710b.this.f11260i;
                                    String str28 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString());
                                    if (C0264s.m968a(sQLiteDatabase15)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase15, str28);
                                    } else {
                                        sQLiteDatabase15.execSQL(str28);
                                    }
                                }
                                if (i23 > 0) {
                                    SQLiteDatabase sQLiteDatabase16 = C4710b.this.f11259h;
                                    String str29 = String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString());
                                    if (C0264s.m968a(sQLiteDatabase16)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase16, str29);
                                    } else {
                                        sQLiteDatabase16.execSQL(str29);
                                    }
                                }
                                if (i24 > 0) {
                                    SQLiteDatabase sQLiteDatabase17 = C4710b.this.f11259h;
                                    String str30 = String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString());
                                    if (C0264s.m968a(sQLiteDatabase17)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase17, str30);
                                    } else {
                                        sQLiteDatabase17.execSQL(str30);
                                    }
                                }
                            } else {
                                str3 = "cell";
                            }
                            sQLiteDatabase2 = C4710b.this.f11259h;
                            String str132 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str2, str2, 200000);
                            if (C0264s.m968a(sQLiteDatabase2)) {
                                sQLiteDatabase2.execSQL(str132);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str132);
                            }
                            sQLiteDatabase3 = C4710b.this.f11259h;
                            String str142 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str, str, 200000);
                            if (C0264s.m968a(sQLiteDatabase3)) {
                                sQLiteDatabase3.execSQL(str142);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, str142);
                            }
                            sQLiteDatabase4 = C4710b.this.f11260i;
                            String str152 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str2, str2, 10000);
                            if (C0264s.m968a(sQLiteDatabase4)) {
                                sQLiteDatabase4.execSQL(str152);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase4, str152);
                            }
                            sQLiteDatabase5 = C4710b.this.f11260i;
                            String str162 = String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str, str, 10000);
                            if (C0264s.m968a(sQLiteDatabase5)) {
                                sQLiteDatabase5.execSQL(str162);
                            } else {
                                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase5, str162);
                            }
                            if (jSONObject != null && !jSONObject.has(AdvertisementOption.AD_PACKAGE) && !jSONObject.has(str3)) {
                                c.this.m13339c();
                            }
                            C4710b.this.f11259h.setTransactionSuccessful();
                            C4710b.this.f11260i.setTransactionSuccessful();
                            if (C4710b.this.f11259h != null && C4710b.this.f11259h.isOpen()) {
                                C4710b.this.f11259h.endTransaction();
                            }
                            if (C4710b.this.f11260i != null && C4710b.this.f11260i.isOpen()) {
                                sQLiteDatabase = C4710b.this.f11260i;
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Exception unused4) {
                        }
                        c cVar3 = c.this;
                        cVar3.f11767dP = null;
                        cVar3.f11285f = false;
                    }
                }.start();
            } else {
                this.f11285f = false;
                m13339c();
            }
        }
    }

    /* renamed from: a */
    private double m13310a(double d11, double d12, double d13, double d14) {
        double d15 = d14 - d12;
        double d16 = d13 - d11;
        double radians = Math.toRadians(d11);
        Math.toRadians(d12);
        double radians2 = Math.toRadians(d13);
        Math.toRadians(d14);
        double radians3 = Math.toRadians(d15);
        double radians4 = Math.toRadians(d16) / 2.0d;
        double d17 = radians3 / 2.0d;
        double dSin = (Math.sin(radians4) * Math.sin(radians4)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(d17) * Math.sin(d17));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6378137.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m13311a(ArrayList<a> arrayList, double d11) {
        boolean z11;
        if (arrayList.size() == 0) {
            return 0;
        }
        int i11 = 0;
        do {
            if (arrayList.size() >= 3) {
                double d12 = 0.0d;
                double d13 = 0.0d;
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    d12 += arrayList.get(i12).f11269a;
                    d13 += arrayList.get(i12).f11270b;
                }
                double size = d12 / arrayList.size();
                double size2 = d13 / arrayList.size();
                double d14 = -1.0d;
                int i13 = -1;
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    double d15 = d14;
                    double dM13310a = m13310a(size2, size, arrayList.get(i14).f11270b, arrayList.get(i14).f11269a);
                    if (dM13310a > d15) {
                        d14 = dM13310a;
                        i13 = i14;
                    } else {
                        d14 = d15;
                    }
                }
                if (d14 <= d11 || i13 < 0 || i13 >= arrayList.size()) {
                    z11 = false;
                } else {
                    i11++;
                    arrayList.remove(i13);
                    z11 = true;
                }
            }
        } while (z11);
        return i11;
    }

    public C4710b(C4712d c4712d) throws IOException, SQLException {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        this.f11252a = c4712d;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase2 = null;
        try {
            File file = new File(c4712d.m13427c(), "ofl_location.db");
            if (!file.exists()) {
                file.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        this.f11259h = sQLiteDatabaseOpenOrCreateDatabase;
        if (sQLiteDatabaseOpenOrCreateDatabase != null) {
            try {
                if (!C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                }
                if (!C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                }
            } catch (Exception unused2) {
            }
        }
        try {
            File file2 = new File(this.f11252a.m13427c(), "ofl_statistics.db");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase2 = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused3) {
        }
        this.f11260i = sQLiteDatabaseOpenOrCreateDatabase2;
        if (sQLiteDatabaseOpenOrCreateDatabase2 != null) {
            try {
                if (!C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase2)) {
                    sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY, originid VARCHAR(15), frequency INTEGER DEFAULT 0);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase2, "CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY, originid VARCHAR(15), frequency INTEGER DEFAULT 0);");
                }
                if (!C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase2)) {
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
    public Cursor m13330a(C4713e.a aVar) throws Throwable {
        BDLocation bDLocationM13313a;
        LinkedHashMap<String, Integer> linkedHashMap;
        char c11;
        char c12;
        Double dValueOf;
        Double dValueOf2;
        String str;
        BDLocation bDLocation;
        Double dValueOf3;
        Double dValueOf4;
        BDLocation bDLocation2;
        List<Poi> listM13465b;
        String str2;
        int i11;
        BDLocation bDLocation3;
        String string;
        BDLocation bDLocation4 = new BDLocation();
        bDLocation4.setLocType(67);
        if (aVar.f11352c) {
            String str3 = aVar.f11351b;
            LinkedHashMap<String, Integer> linkedHashMap2 = aVar.f11358i;
            int i12 = aVar.f11355f;
            BDLocation bDLocation5 = aVar.f11356g;
            long jEncode3 = Long.MIN_VALUE;
            BDLocation bDLocationM13312a = (str3 == null || this.f11259h == null || (jEncode3 = Jni.encode3(str3)) == null) ? null : m13312a(jEncode3);
            if (linkedHashMap2 == null || linkedHashMap2.size() <= 0 || this.f11259h == null) {
                bDLocationM13313a = null;
            } else {
                this.f11264m.clear();
                this.f11263l.clear();
                this.f11265n.clear();
                bDLocationM13313a = m13313a(linkedHashMap2, bDLocationM13312a, i12);
            }
            if (bDLocationM13312a != null) {
                dValueOf = Double.valueOf(bDLocationM13312a.getLongitude());
                dValueOf2 = Double.valueOf(bDLocationM13312a.getLatitude());
                linkedHashMap = linkedHashMap2;
                c11 = 1;
                c12 = 0;
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM13312a.getLongitude(), bDLocationM13312a.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationM13312a.setCoorType("gcj02");
                bDLocationM13312a.setLatitude(dArrCoorEncrypt[1]);
                bDLocationM13312a.setLongitude(dArrCoorEncrypt[0]);
                bDLocationM13312a.setNetworkLocationType("cl");
            } else {
                linkedHashMap = linkedHashMap2;
                c11 = 1;
                c12 = 0;
                dValueOf = null;
                dValueOf2 = null;
            }
            if (bDLocationM13313a != null) {
                dValueOf3 = Double.valueOf(bDLocationM13313a.getLongitude());
                dValueOf4 = Double.valueOf(bDLocationM13313a.getLatitude());
                str = str3;
                bDLocation = bDLocation4;
                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocationM13313a.getLongitude(), bDLocationM13313a.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationM13313a.setCoorType("gcj02");
                bDLocationM13313a.setLatitude(dArrCoorEncrypt2[c11]);
                bDLocationM13313a.setLongitude(dArrCoorEncrypt2[c12]);
                bDLocationM13313a.setNetworkLocationType("wf");
            } else {
                str = str3;
                bDLocation = bDLocation4;
                dValueOf3 = null;
                dValueOf4 = null;
            }
            int i13 = (bDLocationM13312a == null || bDLocationM13313a != null) ? (bDLocationM13312a != null || bDLocationM13313a == null) ? (bDLocationM13312a == null || bDLocationM13313a == null) ? 0 : 4 : 2 : 1;
            boolean z11 = aVar.f11355f > 0;
            boolean z12 = linkedHashMap == null || linkedHashMap.size() <= 0;
            if (z11) {
                if (bDLocationM13313a == null) {
                    if (!z12 || bDLocationM13312a == null) {
                        bDLocation2 = bDLocation;
                        dValueOf = null;
                        dValueOf2 = null;
                    } else {
                        bDLocation2 = bDLocationM13312a;
                    }
                }
                dValueOf = dValueOf3;
                dValueOf2 = dValueOf4;
                bDLocation2 = bDLocationM13313a;
            } else {
                if (bDLocationM13313a == null) {
                    if (bDLocationM13312a != null) {
                    }
                }
                dValueOf = dValueOf3;
                dValueOf2 = dValueOf4;
                bDLocation2 = bDLocationM13313a;
            }
            if (aVar.f11354e && this.f11252a.m13436l().m13405l() && dValueOf2 != null && dValueOf != null) {
                bDLocation2.setAddr(this.f11252a.m13435k().m13462a(dValueOf.doubleValue(), dValueOf2.doubleValue()));
            }
            if (z11 && aVar.f11354e && bDLocation2.getAddrStr() == null) {
                bDLocation2 = bDLocation;
                i13 = 0;
                dValueOf = null;
                dValueOf2 = null;
            }
            if ((!aVar.f11353d && !aVar.f11357h) || dValueOf2 == null || dValueOf == null) {
                listM13465b = null;
            } else {
                listM13465b = this.f11252a.m13435k().m13465b(dValueOf.doubleValue(), dValueOf2.doubleValue());
                if (aVar.f11353d) {
                    bDLocation2.setPoiList(listM13465b);
                }
            }
            if (z11 && aVar.f11353d && (listM13465b == null || listM13465b.size() <= 0)) {
                bDLocation2 = bDLocation;
                i13 = 0;
            }
            if (!aVar.f11357h || listM13465b == null || listM13465b.size() <= 0) {
                str2 = null;
            } else {
                str2 = String.format(Locale.CHINA, "在%s附近", listM13465b.get(0).getName());
                bDLocation2.setLocationDescribe(str2);
            }
            if (z11 && aVar.f11357h && str2 == null) {
                bDLocation3 = bDLocation;
                i11 = 0;
            } else {
                i11 = i13;
                bDLocation3 = bDLocation2;
            }
            StringBuffer stringBuffer = new StringBuffer();
            String str4 = aVar.f11350a;
            if (str4 != null) {
                stringBuffer.append(str4);
                stringBuffer.append(C4713e.m13444a(bDLocationM13313a, bDLocationM13312a, aVar));
                stringBuffer.append(C4713e.m13443a(bDLocation3, i11));
                string = stringBuffer.toString();
            } else {
                string = null;
            }
            new b(str, jEncode3, bDLocationM13312a, bDLocationM13313a, bDLocation5, string, linkedHashMap) { // from class: com.baidu.location.e.b.1
            }.start();
            bDLocation4 = bDLocation3;
        }
        return C4713e.m13441a(bDLocation4);
    }

    /* renamed from: b */
    public void m13332b() throws Throwable {
        this.f11258g.m13347a();
    }

    /* renamed from: a */
    public SQLiteDatabase m13331a() {
        return this.f11260i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BDLocation m13312a(Long l11) throws Throwable {
        double d11;
        Cursor cursorRawQuery;
        double d12;
        int i11;
        double d13;
        double d14;
        int i12 = 0;
        this.f11267p = false;
        Long l12 = this.f11256e;
        Cursor cursor = null;
        boolean z11 = true;
        if (l12 == null || !l12.equals(l11)) {
            String str = String.format(Locale.US, "SELECT * FROM CL WHERE id = %d AND timestamp + %d > %d;", l11, 15552000, Long.valueOf(System.currentTimeMillis() / 1000));
            d11 = 0.0d;
            try {
                SQLiteDatabase sQLiteDatabase = this.f11259h;
                cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                if (cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("cl")) > 0.0d) {
                                    try {
                                        d12 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("x"));
                                    } catch (Exception unused) {
                                        d12 = 0.0d;
                                    }
                                    try {
                                        d11 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("y"));
                                        i12 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("r"));
                                        if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("timestamp")) + DateTimeConstants.SECONDS_PER_WEEK < System.currentTimeMillis() / 1000) {
                                            this.f11267p = true;
                                        }
                                        if (i12 < 300) {
                                            i12 = 300;
                                        } else if (2000 < i12) {
                                            i12 = 2000;
                                        }
                                        this.f11254c = d12;
                                        this.f11255d = d11;
                                        this.f11253b = i12;
                                        this.f11256e = l11;
                                        d14 = d11;
                                        d11 = d12;
                                    } catch (Exception unused2) {
                                        if (cursorRawQuery != null) {
                                            try {
                                                cursorRawQuery.close();
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        i11 = i12;
                                        d13 = d12;
                                        if (!z11) {
                                        }
                                    }
                                } else {
                                    d14 = 0.0d;
                                    z11 = false;
                                }
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                i11 = i12;
                                d13 = d11;
                                d11 = d14;
                            }
                        } catch (Throwable th2) {
                            th = th2;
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
                        d12 = 0.0d;
                        z11 = false;
                        if (cursorRawQuery != null) {
                        }
                        i11 = i12;
                        d13 = d12;
                        if (!z11) {
                        }
                    }
                }
            } catch (Exception unused7) {
                cursorRawQuery = null;
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            d13 = this.f11254c;
            d11 = this.f11255d;
            i11 = this.f11253b;
        }
        if (!z11) {
            return null;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setRadius(i11);
        bDLocation.setLatitude(d11);
        bDLocation.setLongitude(d13);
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
    private BDLocation m13313a(LinkedHashMap<String, Integer> linkedHashMap, BDLocation bDLocation, int i11) throws Throwable {
        double latitude;
        double longitude;
        boolean z11;
        boolean z12;
        double d11;
        Cursor cursorRawQuery;
        double d12;
        Cursor cursor;
        double d13;
        boolean z13;
        int i12;
        double d14;
        double d15;
        int i13;
        double d16;
        double d17;
        ArrayList<a> arrayList;
        Long l11;
        double d18;
        double d19;
        int i14;
        int i15 = 0;
        this.f11266o.setLength(0);
        int i16 = 1;
        if (bDLocation != null) {
            latitude = bDLocation.getLatitude();
            longitude = bDLocation.getLongitude();
            z11 = true;
        } else {
            latitude = 0.0d;
            longitude = 0.0d;
            z11 = false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Map.Entry<String, Integer>> it = linkedHashMap.entrySet().iterator();
        boolean z14 = true;
        for (int i17 = 0; i17 < Math.min(linkedHashMap.size(), 30); i17++) {
            Map.Entry<String, Integer> next = it.next();
            String key = next.getKey();
            Integer value = next.getValue();
            if (value.intValue() < 0) {
                value = Integer.valueOf(-value.intValue());
            }
            Long lEncode3 = Jni.encode3(key);
            if (lEncode3 != null) {
                this.f11265n.put(lEncode3, key);
                if (z14) {
                    z14 = false;
                } else {
                    stringBuffer.append(',');
                }
                this.f11264m.put(lEncode3, value);
                stringBuffer.append(lEncode3);
            }
        }
        double d21 = 0.0d;
        int i18 = 3;
        int i19 = 2;
        String str = String.format(Locale.US, "SELECT * FROM AP WHERE id IN (%s) AND timestamp+%d>%d;", stringBuffer, 7776000, Long.valueOf(System.currentTimeMillis() / 1000));
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f11259h;
            if (C0264s.m968a(sQLiteDatabase)) {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, null);
            } else {
                try {
                    cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
                } catch (Exception unused) {
                    cursorRawQuery = null;
                    d11 = 0.0d;
                    z12 = false;
                    if (cursorRawQuery != null) {
                    }
                    d12 = d21;
                    if (!z12) {
                    }
                } catch (Throwable th2) {
                    th = th2;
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
                                Long lValueOf = Long.valueOf(cursorRawQuery.getLong(i15));
                                double d22 = cursorRawQuery.getDouble(i16);
                                double d23 = cursorRawQuery.getDouble(i19);
                                z12 = false;
                                try {
                                    int i21 = cursorRawQuery.getInt(i18);
                                    double d24 = cursorRawQuery.getDouble(4);
                                    int i22 = cursorRawQuery.getInt(5);
                                    this.f11263l.add(lValueOf);
                                    if (i22 + DateTimeConstants.SECONDS_PER_WEEK < System.currentTimeMillis() / 1000) {
                                        try {
                                            if (this.f11266o.length() > 0) {
                                                this.f11266o.append(",");
                                            }
                                            StringBuffer stringBuffer2 = this.f11266o;
                                            Locale locale = Locale.US;
                                            String str2 = this.f11265n.get(lValueOf);
                                            Object[] objArr = new Object[i18];
                                            objArr[0] = lValueOf;
                                            objArr[1] = str2;
                                            objArr[2] = 100000;
                                            stringBuffer2.append(String.format(locale, "(%d,\"%s\",%d)", objArr));
                                        } catch (Exception unused2) {
                                            d11 = 0.0d;
                                            i15 = 0;
                                            if (cursorRawQuery != null) {
                                            }
                                            d12 = d21;
                                            if (!z12) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursorRawQuery;
                                            if (cursor2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (d24 <= 0.0d) {
                                        cursorRawQuery.moveToNext();
                                    } else {
                                        if (d22 <= 0.0d || d23 <= 0.0d || i21 <= 0 || i21 >= 1000) {
                                            d16 = latitude;
                                            d17 = longitude;
                                            cursor = cursorRawQuery;
                                            arrayList = arrayList2;
                                        } else {
                                            if (z11) {
                                                cursor = cursorRawQuery;
                                                arrayList = arrayList2;
                                                l11 = lValueOf;
                                                d18 = d22;
                                                d19 = d23;
                                                i14 = 100;
                                                try {
                                                    try {
                                                        d16 = latitude;
                                                        d17 = longitude;
                                                        if (m13310a(latitude, longitude, d19, d18) > 10000.0d) {
                                                            cursor.moveToNext();
                                                            arrayList2 = arrayList;
                                                            cursorRawQuery = cursor;
                                                            longitude = d17;
                                                            latitude = d16;
                                                        }
                                                    } catch (Exception unused3) {
                                                        cursorRawQuery = cursor;
                                                        d11 = 0.0d;
                                                        i15 = 0;
                                                        if (cursorRawQuery != null) {
                                                        }
                                                        d12 = d21;
                                                        if (!z12) {
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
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
                                                d16 = latitude;
                                                d17 = longitude;
                                                cursor = cursorRawQuery;
                                                arrayList = arrayList2;
                                                l11 = lValueOf;
                                                d18 = d22;
                                                d19 = d23;
                                                i14 = 100;
                                            }
                                            arrayList.add(new a(d18, d19, Math.exp(Math.pow(Math.max(50.0d, i21), 0.6d) * (-0.065d) * ((Math.min(i14, Math.max(30, this.f11264m.get(l11).intValue())) > 70 ? (r2 - 70) / 30.0d : (r2 - 70) / 50.0d) + 1.0d))));
                                        }
                                        cursor.moveToNext();
                                        arrayList2 = arrayList;
                                        cursorRawQuery = cursor;
                                        longitude = d17;
                                        latitude = d16;
                                        i16 = 1;
                                        i15 = 0;
                                        i18 = 3;
                                        i19 = 2;
                                    }
                                    i16 = 1;
                                    i15 = 0;
                                    i19 = 2;
                                } catch (Exception unused5) {
                                }
                            }
                            double d25 = latitude;
                            double d26 = longitude;
                            cursor = cursorRawQuery;
                            ArrayList<a> arrayList3 = arrayList2;
                            z12 = false;
                            m13311a(arrayList3, 1000.0d);
                            double d27 = 0.0d;
                            double d28 = 0.0d;
                            double d29 = 0.0d;
                            int i23 = 0;
                            while (i23 < arrayList3.size()) {
                                a aVar = arrayList3.get(i23);
                                double d31 = aVar.f11271c;
                                if (d31 <= 0.0d) {
                                    i13 = i23;
                                } else {
                                    i13 = i23;
                                    d28 += aVar.f11269a * d31;
                                    d29 += aVar.f11270b * d31;
                                    d27 += d31;
                                }
                                i23 = i13 + 1;
                            }
                            if (d27 <= 0.0d || d28 <= 0.0d || d29 <= 0.0d) {
                                d12 = 0.0d;
                                d13 = 0.0d;
                                z13 = false;
                                i12 = 0;
                            } else {
                                double d32 = d28 / d27;
                                double d33 = d29 / d27;
                                float fM13310a = 0.0f;
                                int i24 = 0;
                                while (i24 < arrayList3.size()) {
                                    try {
                                        d14 = d32;
                                        d15 = d33;
                                        try {
                                            fM13310a = (float) (fM13310a + m13310a(d14, d15, arrayList3.get(i24).f11269a, arrayList3.get(i24).f11270b));
                                            i24++;
                                            d33 = d15;
                                            d32 = d14;
                                        } catch (Exception unused6) {
                                            d11 = d14;
                                            d21 = d15;
                                            cursorRawQuery = cursor;
                                            i15 = 0;
                                            z12 = true;
                                            if (cursorRawQuery != null) {
                                                try {
                                                    cursorRawQuery.close();
                                                } catch (Exception unused7) {
                                                }
                                            }
                                            d12 = d21;
                                            if (!z12) {
                                            }
                                        }
                                    } catch (Exception unused8) {
                                        d14 = d32;
                                        d15 = d33;
                                    }
                                }
                                d14 = d32;
                                d15 = d33;
                                int iRound = Math.round(fM13310a / arrayList3.size());
                                if (iRound < 30) {
                                    d13 = d14;
                                    d12 = d15;
                                    z13 = true;
                                    i12 = 30;
                                } else {
                                    i12 = 100 >= iRound ? iRound : 100;
                                    d13 = d14;
                                    d12 = d15;
                                    z13 = true;
                                }
                            }
                            if (!z11) {
                                try {
                                    if (arrayList3.size() <= 1) {
                                        z13 = false;
                                    }
                                } catch (Exception unused9) {
                                    z12 = z13;
                                    d21 = d12;
                                    d11 = d13;
                                    cursorRawQuery = cursor;
                                    i15 = i12;
                                    if (cursorRawQuery != null) {
                                    }
                                    d12 = d21;
                                    if (!z12) {
                                    }
                                }
                            }
                            if (arrayList3.size() < i11) {
                                boolean z15 = (((double) arrayList3.size()) * 1.0d) / ((double) linkedHashMap.size()) < 0.5d ? false : z13;
                                if (z11 && z15) {
                                    try {
                                        if (m13310a(d25, d26, d12, d13) <= 10000.0d) {
                                        }
                                        d11 = d13;
                                        i15 = i12;
                                    } catch (Exception unused10) {
                                        z12 = z15;
                                        d21 = d12;
                                        d11 = d13;
                                        cursorRawQuery = cursor;
                                        i15 = i12;
                                        if (cursorRawQuery != null) {
                                        }
                                        d12 = d21;
                                        if (!z12) {
                                        }
                                    }
                                } else {
                                    z12 = z15;
                                    d11 = d13;
                                    i15 = i12;
                                }
                            }
                        } else {
                            cursor = cursorRawQuery;
                            z12 = false;
                            d12 = 0.0d;
                            d11 = 0.0d;
                            i15 = 0;
                        }
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused11) {
                            }
                        }
                    } catch (Exception unused12) {
                        z12 = false;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor = cursorRawQuery;
                }
            }
        } catch (Exception unused13) {
            z12 = false;
            d11 = 0.0d;
            cursorRawQuery = null;
        } catch (Throwable th6) {
            th = th6;
            cursor2 = null;
        }
        if (!z12) {
            return null;
        }
        BDLocation bDLocation2 = new BDLocation();
        bDLocation2.setRadius(i15);
        bDLocation2.setLatitude(d12);
        bDLocation2.setLongitude(d11);
        bDLocation2.setNetworkLocationType("wf");
        bDLocation2.setLocType(66);
        return bDLocation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13316a(BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str, Long l11) throws SQLException {
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (bDLocation2 != null && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && m13310a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) > 300.0d) {
            Locale locale = Locale.US;
            String str2 = String.format(locale, "UPDATE CL SET cl = 0 WHERE id = %d;", l11);
            String str3 = String.format(locale, "INSERT OR REPLACE INTO CL VALUES (%d,\"%s\",%d);", l11, str, 100000);
            try {
                SQLiteDatabase sQLiteDatabase = this.f11259h;
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
                } else {
                    sQLiteDatabase.execSQL(str2);
                }
                SQLiteDatabase sQLiteDatabase2 = this.f11260i;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
                } else {
                    sQLiteDatabase2.execSQL(str3);
                }
            } catch (Exception unused) {
            }
        }
        if (bDLocation3 == null || bDLocation.getNetworkLocationType() == null || !bDLocation.getNetworkLocationType().equals("wf") || m13310a(bDLocation3.getLatitude(), bDLocation3.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) <= 100.0d) {
            return;
        }
        try {
            String str4 = String.format("UPDATE AP SET cl = 0 WHERE id In (%s);", this.f11261j.toString());
            String str5 = String.format("INSERT OR REPLACE INTO AP VALUES %s;", this.f11262k.toString());
            SQLiteDatabase sQLiteDatabase3 = this.f11259h;
            if (C0264s.m968a(sQLiteDatabase3)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, str4);
            } else {
                sQLiteDatabase3.execSQL(str4);
            }
            SQLiteDatabase sQLiteDatabase4 = this.f11260i;
            if (C0264s.m968a(sQLiteDatabase4)) {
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
    public void m13322a(String str, Long l11, BDLocation bDLocation) throws SQLException {
        String str2;
        SQLiteDatabase sQLiteDatabase;
        if (str != null) {
            try {
                if (bDLocation != null) {
                    str2 = String.format(Locale.US, "UPDATE CL SET frequency=frequency+1 WHERE id = %d;", l11);
                    sQLiteDatabase = this.f11259h;
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
                    } else {
                        sQLiteDatabase.execSQL(str2);
                    }
                } else {
                    Locale locale = Locale.US;
                    String str3 = String.format(locale, "INSERT OR IGNORE INTO CL VALUES (%d,\"%s\",0);", l11, str);
                    str2 = String.format(locale, "UPDATE CL SET frequency=frequency+1 WHERE id = %d;", l11);
                    SQLiteDatabase sQLiteDatabase2 = this.f11260i;
                    if (C0264s.m968a(sQLiteDatabase2)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
                    } else {
                        sQLiteDatabase2.execSQL(str3);
                    }
                    sQLiteDatabase = this.f11260i;
                    if (!C0264s.m968a(sQLiteDatabase)) {
                    }
                }
            } catch (Exception unused) {
            }
            if (this.f11267p) {
                String str4 = String.format(Locale.US, "INSERT OR IGNORE INTO CL VALUES (%d,\"%s\",%d);", l11, str, 100000);
                try {
                    SQLiteDatabase sQLiteDatabase3 = this.f11260i;
                    if (C0264s.m968a(sQLiteDatabase3)) {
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
    public void m13323a(String str, String str2, String str3) {
        this.f11257f.m13336a(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13324a(LinkedHashMap<String, Integer> linkedHashMap) throws SQLException {
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return;
        }
        this.f11261j = new StringBuffer();
        this.f11262k = new StringBuffer();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        ConcurrentMap<Long, Integer> concurrentMap = this.f11264m;
        if (concurrentMap != null && concurrentMap.keySet() != null) {
            boolean z11 = true;
            boolean z12 = true;
            for (Long l11 : this.f11264m.keySet()) {
                try {
                    if (this.f11263l.contains(l11)) {
                        if (z11) {
                            z11 = false;
                        } else {
                            this.f11261j.append(',');
                            this.f11262k.append(',');
                        }
                        this.f11261j.append(l11);
                        String str = this.f11265n.get(l11);
                        StringBuffer stringBuffer3 = this.f11262k;
                        stringBuffer3.append('(');
                        stringBuffer3.append(l11);
                        stringBuffer3.append(',');
                        stringBuffer3.append(C36700v0.f136558b);
                        stringBuffer3.append(str);
                        stringBuffer3.append(C36700v0.f136558b);
                        stringBuffer3.append(',');
                        stringBuffer3.append(100000);
                        stringBuffer3.append(')');
                    } else {
                        String str2 = this.f11265n.get(l11);
                        if (z12) {
                            z12 = false;
                        } else {
                            stringBuffer.append(',');
                            stringBuffer2.append(',');
                        }
                        stringBuffer.append(l11);
                        stringBuffer2.append('(');
                        stringBuffer2.append(l11);
                        stringBuffer2.append(',');
                        stringBuffer2.append(C36700v0.f136558b);
                        stringBuffer2.append(str2);
                        stringBuffer2.append(C36700v0.f136558b);
                        stringBuffer2.append(",0)");
                    }
                } catch (Exception unused) {
                }
            }
        }
        String str3 = String.format(Locale.US, "UPDATE AP SET frequency=frequency+1 WHERE id IN(%s)", this.f11261j.toString());
        try {
            SQLiteDatabase sQLiteDatabase = this.f11259h;
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str3);
            } else {
                sQLiteDatabase.execSQL(str3);
            }
        } catch (Exception unused2) {
        }
        StringBuffer stringBuffer4 = this.f11266o;
        if (stringBuffer4 != null && stringBuffer4.length() > 0) {
            if (stringBuffer2.length() > 0) {
                stringBuffer2.append(",");
            }
            stringBuffer2.append(this.f11266o);
        }
        try {
            String str4 = String.format("INSERT OR IGNORE INTO AP VALUES %s;", stringBuffer2.toString());
            String str5 = String.format("UPDATE AP SET frequency=frequency+1 WHERE id in (%s);", stringBuffer.toString());
            if (stringBuffer2.length() > 0) {
                SQLiteDatabase sQLiteDatabase2 = this.f11260i;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str4);
                } else {
                    sQLiteDatabase2.execSQL(str4);
                }
            }
            if (stringBuffer.length() > 0) {
                SQLiteDatabase sQLiteDatabase3 = this.f11260i;
                if (C0264s.m968a(sQLiteDatabase3)) {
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
    public void m13325a(String[] strArr) {
        this.f11252a.m13436l().m13394a(strArr);
    }
}
