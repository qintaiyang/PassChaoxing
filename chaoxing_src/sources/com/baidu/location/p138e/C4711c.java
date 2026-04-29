package com.baidu.location.p138e;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import androidx.activity.C0264s;
import com.baidu.location.Jni;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p142g.ServiceC4792a;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.C37120q0;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4711c {

    /* renamed from: a */
    private final C4712d f11292a;

    /* renamed from: b */
    private final SQLiteDatabase f11293b;

    /* renamed from: u */
    private boolean f11312u = true;

    /* renamed from: v */
    private long f11313v = 8000;

    /* renamed from: w */
    private long f11314w = 5000;

    /* renamed from: x */
    private long f11315x = 5000;

    /* renamed from: y */
    private long f11316y = 5000;

    /* renamed from: z */
    private long f11317z = 5000;

    /* renamed from: d */
    private boolean f11295d = false;

    /* renamed from: e */
    private boolean f11296e = false;

    /* renamed from: f */
    private boolean f11297f = false;

    /* renamed from: g */
    private boolean f11298g = false;

    /* renamed from: h */
    private boolean f11299h = false;

    /* renamed from: j */
    private boolean f11301j = false;

    /* renamed from: k */
    private boolean f11302k = false;

    /* renamed from: l */
    private int f11303l = 6;

    /* renamed from: m */
    private int f11304m = 30;

    /* renamed from: n */
    private int f11305n = 30;

    /* renamed from: o */
    private double f11306o = 0.0d;

    /* renamed from: p */
    private double f11307p = 0.0d;

    /* renamed from: q */
    private double f11308q = 0.0d;

    /* renamed from: r */
    private double f11309r = 0.0d;

    /* renamed from: s */
    private double f11310s = 0.0d;

    /* renamed from: t */
    private int f11311t = 8;

    /* renamed from: i */
    private String[] f11300i = new String[0];

    /* renamed from: c */
    private final a f11294c = new a();

    /* renamed from: com.baidu.location.e.c$a */
    public final class a extends AbstractC4804g {

        /* renamed from: b */
        private int f11319b;

        /* renamed from: c */
        private long f11320c;

        /* renamed from: d */
        private long f11321d;

        /* renamed from: e */
        private boolean f11322e;

        /* renamed from: f */
        private final String f11323f;

        private a() {
            this.f11319b = 0;
            this.f11322e = false;
            this.f11320c = -1L;
            this.f11321d = -1L;
            this.f11769dR = new HashMap();
            this.f11323f = Jni.encodeOfflineLocationUpdateRequest(String.format(Locale.US, "&ver=%s&cuid=%s&prod=%s:%s&sdk=%.2f&mb=%s&os=A%s", "1", C4797b.m13822a().f11700c, C4797b.f11691f, C4797b.f11690e, Float.valueOf(9.571f), Build.MODEL, Build.VERSION.SDK));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01ed A[PHI: r16
  0x01ed: PHI (r16v2 long) = (r16v1 long), (r16v4 long), (r16v4 long) binds: [B:15:0x00ac, B:74:0x01d9, B:77:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0214  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m13411a() {
            long j11;
            boolean z11;
            File file;
            long j12;
            if (this.f11322e) {
                return;
            }
            try {
                j11 = -1;
                try {
                    File file2 = new File(C4711c.this.f11292a.m13427c(), "ofl.config");
                    if (this.f11321d == -1 && file2.exists()) {
                        Scanner scanner = new Scanner(file2);
                        String next = scanner.next();
                        scanner.close();
                        JSONObject jSONObject = new JSONObject(next);
                        C4711c.this.f11295d = jSONObject.getBoolean("ol");
                        C4711c.this.f11296e = jSONObject.getBoolean("fl");
                        C4711c.this.f11297f = jSONObject.getBoolean(C37120q0.f137321d);
                        C4711c.this.f11298g = jSONObject.getBoolean("wn");
                        C4711c.this.f11299h = jSONObject.getBoolean("oc");
                        file = file2;
                        this.f11321d = jSONObject.getLong("t");
                        if (jSONObject.has("ol")) {
                            C4711c.this.f11302k = jSONObject.getBoolean("olv2");
                        }
                        if (jSONObject.has("cplist")) {
                            C4711c.this.f11300i = jSONObject.getString("cplist").split(";");
                        }
                        if (jSONObject.has("rgcgp")) {
                            C4711c.this.f11303l = jSONObject.getInt("rgcgp");
                        }
                        if (jSONObject.has("rgcon")) {
                            C4711c.this.f11301j = jSONObject.getBoolean("rgcon");
                        }
                        if (jSONObject.has("addrup")) {
                            C4711c.this.f11305n = jSONObject.getInt("addrup");
                        }
                        if (jSONObject.has("poiup")) {
                            C4711c.this.f11304m = jSONObject.getInt("poiup");
                        }
                        if (jSONObject.has("oflp")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("oflp");
                            if (jSONObject2.has("0")) {
                                C4711c.this.f11306o = jSONObject2.getDouble("0");
                            }
                            if (jSONObject2.has("1")) {
                                C4711c.this.f11307p = jSONObject2.getDouble("1");
                            }
                            if (jSONObject2.has("2")) {
                                C4711c.this.f11308q = jSONObject2.getDouble("2");
                            }
                            if (jSONObject2.has("3")) {
                                C4711c.this.f11309r = jSONObject2.getDouble("3");
                            }
                            if (jSONObject2.has("4")) {
                                C4711c.this.f11310s = jSONObject2.getDouble("4");
                            }
                        }
                        if (jSONObject.has("onlt")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("onlt");
                            if (jSONObject3.has("0")) {
                                C4711c.this.f11317z = jSONObject3.getLong("0");
                            }
                            if (jSONObject3.has("1")) {
                                C4711c.this.f11316y = jSONObject3.getLong("1");
                            }
                            if (jSONObject3.has("2")) {
                                C4711c.this.f11313v = jSONObject3.getLong("2");
                            }
                            if (jSONObject3.has("3")) {
                                C4711c.this.f11314w = jSONObject3.getLong("3");
                            }
                            if (jSONObject3.has("4")) {
                                C4711c.this.f11315x = jSONObject3.getLong("4");
                            }
                        }
                        if (jSONObject.has("minapn")) {
                            C4711c.this.f11311t = jSONObject.getInt("minapn");
                        }
                    } else {
                        file = file2;
                    }
                    if (this.f11321d == -1) {
                        file.exists();
                    }
                    j12 = this.f11321d;
                } catch (Exception unused) {
                    if (this.f11321d != j11) {
                    }
                    this.f11322e = true;
                    if (C4806i.m13885b()) {
                    }
                }
            } catch (Exception unused2) {
                j11 = -1;
            }
            if (j12 != -1) {
                z11 = j12 + 86400000 <= System.currentTimeMillis();
            }
            if ((this.f11321d != j11 || z11) && m13413c() && C4806i.m13877a(C4711c.this.f11292a.m13426b())) {
                this.f11322e = true;
                if (C4806i.m13885b()) {
                    ServiceC4792a.m13804a().postDelayed(new Runnable() { // from class: com.baidu.location.e.c.a.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
                            if (executorServiceM13171c != null) {
                                a.this.m13859a(executorServiceM13171c, "https://ofloc.map.baidu.com/offline_loc");
                            } else {
                                a.this.m13863e("https://ofloc.map.baidu.com/offline_loc");
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, 1000L);
                }
            }
        }

        /* renamed from: c */
        private boolean m13413c() {
            if (this.f11319b < 2) {
                return true;
            }
            if (this.f11320c + 86400000 >= System.currentTimeMillis()) {
                return false;
            }
            this.f11319b = 0;
            this.f11320c = -1L;
            return true;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11769dR.clear();
            this.f11769dR.put("qt", "conf");
            this.f11769dR.put(HiAnalyticsConstant.Direction.REQUEST, this.f11323f);
            this.f11765dN = C4712d.f11325a;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) throws IOException {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            if (!z11 || (str = this.f11767dP) == null) {
                this.f11319b++;
                this.f11320c = System.currentTimeMillis();
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    long j11 = jSONObject.has("ofl") ? jSONObject.getLong("ofl") : 0L;
                    String string = jSONObject.has("ver") ? jSONObject.getString("ver") : "1";
                    if ((j11 & 1) == 1) {
                        C4711c.this.f11295d = true;
                    }
                    if ((j11 & 2) == 2) {
                        C4711c.this.f11296e = true;
                    }
                    if ((j11 & 4) == 4) {
                        C4711c.this.f11297f = true;
                    }
                    if ((j11 & 8) == 8) {
                        C4711c.this.f11298g = true;
                    }
                    if ((j11 & 16) == 16) {
                        C4711c.this.f11299h = true;
                    }
                    if ((j11 & 32) == 32) {
                        C4711c.this.f11301j = true;
                    }
                    if ((j11 & 64) == 64) {
                        C4711c.this.f11302k = true;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject.has("cplist")) {
                        C4711c.this.f11300i = jSONObject.getString("cplist").split(";");
                        jSONObject2.put("cplist", jSONObject.getString("cplist"));
                    }
                    if (jSONObject.has("bklist")) {
                        C4711c.this.m13394a(jSONObject.getString("bklist").split(";"));
                    }
                    if (jSONObject.has("para")) {
                        str2 = string;
                        try {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("para");
                            if (jSONObject3.has("rgcgp")) {
                                str3 = "ver";
                                C4711c.this.f11303l = jSONObject3.getInt("rgcgp");
                            } else {
                                str3 = "ver";
                            }
                            if (jSONObject3.has("addrup")) {
                                C4711c.this.f11305n = jSONObject3.getInt("addrup");
                            }
                            if (jSONObject3.has("poiup")) {
                                C4711c.this.f11304m = jSONObject3.getInt("poiup");
                            }
                            if (jSONObject3.has("oflp")) {
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("oflp");
                                if (jSONObject4.has("0")) {
                                    str4 = "poiup";
                                    str5 = "addrup";
                                    C4711c.this.f11306o = jSONObject4.getDouble("0");
                                } else {
                                    str4 = "poiup";
                                    str5 = "addrup";
                                }
                                if (jSONObject4.has("1")) {
                                    C4711c.this.f11307p = jSONObject4.getDouble("1");
                                }
                                if (jSONObject4.has("2")) {
                                    C4711c.this.f11308q = jSONObject4.getDouble("2");
                                }
                                if (jSONObject4.has("3")) {
                                    C4711c.this.f11309r = jSONObject4.getDouble("3");
                                }
                                if (jSONObject4.has("4")) {
                                    C4711c.this.f11310s = jSONObject4.getDouble("4");
                                }
                            } else {
                                str4 = "poiup";
                                str5 = "addrup";
                            }
                            if (jSONObject3.has("onlt")) {
                                JSONObject jSONObject5 = jSONObject3.getJSONObject("onlt");
                                if (jSONObject5.has("0")) {
                                    C4711c.this.f11317z = jSONObject5.getLong("0");
                                }
                                if (jSONObject5.has("1")) {
                                    C4711c.this.f11316y = jSONObject5.getLong("1");
                                }
                                if (jSONObject5.has("2")) {
                                    C4711c.this.f11313v = jSONObject5.getLong("2");
                                }
                                if (jSONObject5.has("3")) {
                                    C4711c.this.f11314w = jSONObject5.getLong("3");
                                }
                                if (jSONObject5.has("4")) {
                                    C4711c.this.f11315x = jSONObject5.getLong("4");
                                }
                            }
                            if (jSONObject3.has("minapn")) {
                                C4711c.this.f11311t = jSONObject3.getInt("minapn");
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        str2 = string;
                        str3 = "ver";
                        str4 = "poiup";
                        str5 = "addrup";
                    }
                    jSONObject2.put("ol", C4711c.this.f11295d);
                    jSONObject2.put("olv2", C4711c.this.f11302k);
                    jSONObject2.put("fl", C4711c.this.f11296e);
                    jSONObject2.put(C37120q0.f137321d, C4711c.this.f11297f);
                    jSONObject2.put("wn", C4711c.this.f11298g);
                    jSONObject2.put("oc", C4711c.this.f11299h);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f11321d = jCurrentTimeMillis;
                    jSONObject2.put("t", jCurrentTimeMillis);
                    jSONObject2.put(str3, str2);
                    jSONObject2.put("rgcon", C4711c.this.f11301j);
                    jSONObject2.put("rgcgp", C4711c.this.f11303l);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("0", C4711c.this.f11306o);
                    jSONObject6.put("1", C4711c.this.f11307p);
                    jSONObject6.put("2", C4711c.this.f11308q);
                    jSONObject6.put("3", C4711c.this.f11309r);
                    jSONObject6.put("4", C4711c.this.f11310s);
                    jSONObject2.put("oflp", jSONObject6);
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("0", C4711c.this.f11317z);
                    jSONObject7.put("1", C4711c.this.f11316y);
                    jSONObject7.put("2", C4711c.this.f11313v);
                    jSONObject7.put("3", C4711c.this.f11314w);
                    jSONObject7.put("4", C4711c.this.f11315x);
                    jSONObject2.put("onlt", jSONObject7);
                    jSONObject2.put(str5, C4711c.this.f11305n);
                    jSONObject2.put(str4, C4711c.this.f11304m);
                    jSONObject2.put("minapn", C4711c.this.f11311t);
                    File file = new File(C4711c.this.f11292a.m13427c(), "ofl.config");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write(jSONObject2.toString());
                    fileWriter.close();
                } catch (Exception unused2) {
                }
            }
            this.f11322e = false;
        }
    }

    /* renamed from: b */
    public double m13395b() {
        return this.f11306o;
    }

    /* renamed from: c */
    public double m13396c() {
        return this.f11307p;
    }

    /* renamed from: d */
    public double m13397d() {
        return this.f11308q;
    }

    /* renamed from: e */
    public double m13398e() {
        return this.f11309r;
    }

    /* renamed from: f */
    public double m13399f() {
        return this.f11310s;
    }

    /* renamed from: g */
    public void m13400g() {
        a aVar = this.f11294c;
        if (aVar != null) {
            aVar.m13411a();
        }
    }

    /* renamed from: n */
    public int m13407n() {
        return this.f11303l;
    }

    /* renamed from: p */
    public int m13409p() {
        return this.f11305n;
    }

    /* renamed from: q */
    public int m13410q() {
        return this.f11304m;
    }

    /* renamed from: a */
    public int m13392a() {
        return this.f11311t;
    }

    /* renamed from: h */
    public boolean m13401h() {
        return this.f11295d;
    }

    /* renamed from: i */
    public boolean m13402i() {
        return this.f11297f;
    }

    /* renamed from: j */
    public boolean m13403j() {
        return this.f11298g;
    }

    /* renamed from: k */
    public boolean m13404k() {
        return this.f11296e;
    }

    /* renamed from: l */
    public boolean m13405l() {
        return this.f11301j;
    }

    /* renamed from: m */
    public boolean m13406m() {
        return this.f11312u;
    }

    /* renamed from: o */
    public String[] m13408o() {
        return this.f11300i;
    }

    public C4711c(C4712d c4712d, SQLiteDatabase sQLiteDatabase) throws SQLException {
        this.f11292a = c4712d;
        this.f11293b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
                }
            } catch (Exception unused) {
            }
        }
        m13400g();
    }

    /* renamed from: a */
    public long m13393a(String str) {
        if (str.equals("2G")) {
            return this.f11313v;
        }
        if (str.equals("3G")) {
            return this.f11314w;
        }
        if (str.equals("4G")) {
            return this.f11315x;
        }
        if (str.equals("WIFI")) {
            return this.f11316y;
        }
        if (str.equals("unknown")) {
            return this.f11317z;
        }
        return 5000L;
    }

    /* renamed from: a */
    public void m13394a(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append("(\"");
            stringBuffer.append(strArr[i11]);
            stringBuffer.append("\")");
        }
        SQLiteDatabase sQLiteDatabase = this.f11293b;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || stringBuffer.length() <= 0) {
            return;
        }
        String str = String.format(Locale.US, "INSERT OR IGNORE INTO BLACK VALUES %s;", stringBuffer.toString());
        try {
            SQLiteDatabase sQLiteDatabase2 = this.f11293b;
            if (C0264s.m968a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str);
            } else {
                sQLiteDatabase2.execSQL(str);
            }
        } catch (Exception unused) {
        }
    }
}
