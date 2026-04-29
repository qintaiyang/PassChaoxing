package com.baidu.location.p105e;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import androidx.activity.C0069s;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.geofence.GeoFence;
import com.baidu.location.Jni;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p109g.ServiceC4266a;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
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
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6273f;

@NBSInstrumented
/* renamed from: com.baidu.location.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4185c {

    /* renamed from: a */
    private final C4186d f9565a;

    /* renamed from: b */
    private final SQLiteDatabase f9566b;

    /* renamed from: u */
    private boolean f9585u = true;

    /* renamed from: v */
    private long f9586v = 8000;

    /* renamed from: w */
    private long f9587w = 5000;

    /* renamed from: x */
    private long f9588x = 5000;

    /* renamed from: y */
    private long f9589y = 5000;

    /* renamed from: z */
    private long f9590z = 5000;

    /* renamed from: d */
    private boolean f9568d = false;

    /* renamed from: e */
    private boolean f9569e = false;

    /* renamed from: f */
    private boolean f9570f = false;

    /* renamed from: g */
    private boolean f9571g = false;

    /* renamed from: h */
    private boolean f9572h = false;

    /* renamed from: j */
    private boolean f9574j = false;

    /* renamed from: k */
    private boolean f9575k = false;

    /* renamed from: l */
    private int f9576l = 6;

    /* renamed from: m */
    private int f9577m = 30;

    /* renamed from: n */
    private int f9578n = 30;

    /* renamed from: o */
    private double f9579o = 0.0d;

    /* renamed from: p */
    private double f9580p = 0.0d;

    /* renamed from: q */
    private double f9581q = 0.0d;

    /* renamed from: r */
    private double f9582r = 0.0d;

    /* renamed from: s */
    private double f9583s = 0.0d;

    /* renamed from: t */
    private int f9584t = 8;

    /* renamed from: i */
    private String[] f9573i = new String[0];

    /* renamed from: c */
    private final a f9567c = new a();

    /* renamed from: com.baidu.location.e.c$a */
    public final class a extends AbstractC4278g {

        /* renamed from: b */
        private int f9592b;

        /* renamed from: c */
        private long f9593c;

        /* renamed from: d */
        private long f9594d;

        /* renamed from: e */
        private boolean f9595e;

        /* renamed from: f */
        private final String f9596f;

        private a() {
            this.f9592b = 0;
            this.f9595e = false;
            this.f9593c = -1L;
            this.f9594d = -1L;
            this.f10042dR = new HashMap();
            this.f9596f = Jni.encodeOfflineLocationUpdateRequest(String.format(Locale.US, "&ver=%s&cuid=%s&prod=%s:%s&sdk=%.2f&mb=%s&os=A%s", "1", C4271b.m10541a().f9973c, C4271b.f9964f, C4271b.f9963e, Float.valueOf(9.571f), Build.MODEL, Build.VERSION.SDK));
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
        public void m10130a() throws JSONException {
            long j9;
            boolean z9;
            File file;
            long j10;
            if (this.f9595e) {
                return;
            }
            try {
                j9 = -1;
                try {
                    File file2 = new File(C4185c.this.f9565a.m10146c(), "ofl.config");
                    if (this.f9594d == -1 && file2.exists()) {
                        Scanner scanner = new Scanner(file2);
                        String next = scanner.next();
                        scanner.close();
                        JSONObject jSONObject = new JSONObject(next);
                        C4185c.this.f9568d = jSONObject.getBoolean("ol");
                        C4185c.this.f9569e = jSONObject.getBoolean("fl");
                        C4185c.this.f9570f = jSONObject.getBoolean("on");
                        C4185c.this.f9571g = jSONObject.getBoolean("wn");
                        C4185c.this.f9572h = jSONObject.getBoolean("oc");
                        file = file2;
                        this.f9594d = jSONObject.getLong(DispatchConstants.TIMESTAMP);
                        if (jSONObject.has("ol")) {
                            C4185c.this.f9575k = jSONObject.getBoolean("olv2");
                        }
                        if (jSONObject.has("cplist")) {
                            C4185c.this.f9573i = jSONObject.getString("cplist").split(C6273f.f19308b);
                        }
                        if (jSONObject.has("rgcgp")) {
                            C4185c.this.f9576l = jSONObject.getInt("rgcgp");
                        }
                        if (jSONObject.has("rgcon")) {
                            C4185c.this.f9574j = jSONObject.getBoolean("rgcon");
                        }
                        if (jSONObject.has("addrup")) {
                            C4185c.this.f9578n = jSONObject.getInt("addrup");
                        }
                        if (jSONObject.has("poiup")) {
                            C4185c.this.f9577m = jSONObject.getInt("poiup");
                        }
                        if (jSONObject.has("oflp")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("oflp");
                            if (jSONObject2.has("0")) {
                                C4185c.this.f9579o = jSONObject2.getDouble("0");
                            }
                            if (jSONObject2.has("1")) {
                                C4185c.this.f9580p = jSONObject2.getDouble("1");
                            }
                            if (jSONObject2.has("2")) {
                                C4185c.this.f9581q = jSONObject2.getDouble("2");
                            }
                            if (jSONObject2.has("3")) {
                                C4185c.this.f9582r = jSONObject2.getDouble("3");
                            }
                            if (jSONObject2.has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
                                C4185c.this.f9583s = jSONObject2.getDouble(GeoFence.BUNDLE_KEY_LOCERRORCODE);
                            }
                        }
                        if (jSONObject.has("onlt")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("onlt");
                            if (jSONObject3.has("0")) {
                                C4185c.this.f9590z = jSONObject3.getLong("0");
                            }
                            if (jSONObject3.has("1")) {
                                C4185c.this.f9589y = jSONObject3.getLong("1");
                            }
                            if (jSONObject3.has("2")) {
                                C4185c.this.f9586v = jSONObject3.getLong("2");
                            }
                            if (jSONObject3.has("3")) {
                                C4185c.this.f9587w = jSONObject3.getLong("3");
                            }
                            if (jSONObject3.has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
                                C4185c.this.f9588x = jSONObject3.getLong(GeoFence.BUNDLE_KEY_LOCERRORCODE);
                            }
                        }
                        if (jSONObject.has("minapn")) {
                            C4185c.this.f9584t = jSONObject.getInt("minapn");
                        }
                    } else {
                        file = file2;
                    }
                    if (this.f9594d == -1) {
                        file.exists();
                    }
                    j10 = this.f9594d;
                } catch (Exception unused) {
                    if (this.f9594d != j9) {
                    }
                    this.f9595e = true;
                    if (C4280i.m10604b()) {
                    }
                }
            } catch (Exception unused2) {
                j9 = -1;
            }
            if (j10 != -1) {
                z9 = j10 + 86400000 <= System.currentTimeMillis();
            }
            if ((this.f9594d != j9 || z9) && m10132c() && C4280i.m10596a(C4185c.this.f9565a.m10145b())) {
                this.f9595e = true;
                if (C4280i.m10604b()) {
                    ServiceC4266a.m10523a().postDelayed(new Runnable() { // from class: com.baidu.location.e.c.a.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
                            if (executorServiceM9890c != null) {
                                a.this.m10578a(executorServiceM9890c, "https://ofloc.map.baidu.com/offline_loc");
                            } else {
                                a.this.m10582e("https://ofloc.map.baidu.com/offline_loc");
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, 1000L);
                }
            }
        }

        /* renamed from: c */
        private boolean m10132c() {
            if (this.f9592b < 2) {
                return true;
            }
            if (this.f9593c + 86400000 >= System.currentTimeMillis()) {
                return false;
            }
            this.f9592b = 0;
            this.f9593c = -1L;
            return true;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f10042dR.clear();
            this.f10042dR.put("qt", "conf");
            this.f10042dR.put("req", this.f9596f);
            this.f10038dN = C4186d.f9598a;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) throws JSONException, IOException {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            if (!z9 || (str = this.f10040dP) == null) {
                this.f9592b++;
                this.f9593c = System.currentTimeMillis();
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    long j9 = jSONObject.has("ofl") ? jSONObject.getLong("ofl") : 0L;
                    String string = jSONObject.has("ver") ? jSONObject.getString("ver") : "1";
                    if ((j9 & 1) == 1) {
                        C4185c.this.f9568d = true;
                    }
                    if ((j9 & 2) == 2) {
                        C4185c.this.f9569e = true;
                    }
                    if ((j9 & 4) == 4) {
                        C4185c.this.f9570f = true;
                    }
                    if ((j9 & 8) == 8) {
                        C4185c.this.f9571g = true;
                    }
                    if ((j9 & 16) == 16) {
                        C4185c.this.f9572h = true;
                    }
                    if ((j9 & 32) == 32) {
                        C4185c.this.f9574j = true;
                    }
                    if ((j9 & 64) == 64) {
                        C4185c.this.f9575k = true;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject.has("cplist")) {
                        C4185c.this.f9573i = jSONObject.getString("cplist").split(C6273f.f19308b);
                        jSONObject2.put("cplist", jSONObject.getString("cplist"));
                    }
                    if (jSONObject.has("bklist")) {
                        C4185c.this.m10113a(jSONObject.getString("bklist").split(C6273f.f19308b));
                    }
                    if (jSONObject.has("para")) {
                        str2 = string;
                        try {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("para");
                            if (jSONObject3.has("rgcgp")) {
                                str3 = "ver";
                                C4185c.this.f9576l = jSONObject3.getInt("rgcgp");
                            } else {
                                str3 = "ver";
                            }
                            if (jSONObject3.has("addrup")) {
                                C4185c.this.f9578n = jSONObject3.getInt("addrup");
                            }
                            if (jSONObject3.has("poiup")) {
                                C4185c.this.f9577m = jSONObject3.getInt("poiup");
                            }
                            if (jSONObject3.has("oflp")) {
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("oflp");
                                if (jSONObject4.has("0")) {
                                    str4 = "poiup";
                                    str5 = "addrup";
                                    C4185c.this.f9579o = jSONObject4.getDouble("0");
                                } else {
                                    str4 = "poiup";
                                    str5 = "addrup";
                                }
                                if (jSONObject4.has("1")) {
                                    C4185c.this.f9580p = jSONObject4.getDouble("1");
                                }
                                if (jSONObject4.has("2")) {
                                    C4185c.this.f9581q = jSONObject4.getDouble("2");
                                }
                                if (jSONObject4.has("3")) {
                                    C4185c.this.f9582r = jSONObject4.getDouble("3");
                                }
                                if (jSONObject4.has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
                                    C4185c.this.f9583s = jSONObject4.getDouble(GeoFence.BUNDLE_KEY_LOCERRORCODE);
                                }
                            } else {
                                str4 = "poiup";
                                str5 = "addrup";
                            }
                            if (jSONObject3.has("onlt")) {
                                JSONObject jSONObject5 = jSONObject3.getJSONObject("onlt");
                                if (jSONObject5.has("0")) {
                                    C4185c.this.f9590z = jSONObject5.getLong("0");
                                }
                                if (jSONObject5.has("1")) {
                                    C4185c.this.f9589y = jSONObject5.getLong("1");
                                }
                                if (jSONObject5.has("2")) {
                                    C4185c.this.f9586v = jSONObject5.getLong("2");
                                }
                                if (jSONObject5.has("3")) {
                                    C4185c.this.f9587w = jSONObject5.getLong("3");
                                }
                                if (jSONObject5.has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
                                    C4185c.this.f9588x = jSONObject5.getLong(GeoFence.BUNDLE_KEY_LOCERRORCODE);
                                }
                            }
                            if (jSONObject3.has("minapn")) {
                                C4185c.this.f9584t = jSONObject3.getInt("minapn");
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        str2 = string;
                        str3 = "ver";
                        str4 = "poiup";
                        str5 = "addrup";
                    }
                    jSONObject2.put("ol", C4185c.this.f9568d);
                    jSONObject2.put("olv2", C4185c.this.f9575k);
                    jSONObject2.put("fl", C4185c.this.f9569e);
                    jSONObject2.put("on", C4185c.this.f9570f);
                    jSONObject2.put("wn", C4185c.this.f9571g);
                    jSONObject2.put("oc", C4185c.this.f9572h);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f9594d = jCurrentTimeMillis;
                    jSONObject2.put(DispatchConstants.TIMESTAMP, jCurrentTimeMillis);
                    jSONObject2.put(str3, str2);
                    jSONObject2.put("rgcon", C4185c.this.f9574j);
                    jSONObject2.put("rgcgp", C4185c.this.f9576l);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("0", C4185c.this.f9579o);
                    jSONObject6.put("1", C4185c.this.f9580p);
                    jSONObject6.put("2", C4185c.this.f9581q);
                    jSONObject6.put("3", C4185c.this.f9582r);
                    jSONObject6.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4185c.this.f9583s);
                    jSONObject2.put("oflp", jSONObject6);
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("0", C4185c.this.f9590z);
                    jSONObject7.put("1", C4185c.this.f9589y);
                    jSONObject7.put("2", C4185c.this.f9586v);
                    jSONObject7.put("3", C4185c.this.f9587w);
                    jSONObject7.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4185c.this.f9588x);
                    jSONObject2.put("onlt", jSONObject7);
                    jSONObject2.put(str5, C4185c.this.f9578n);
                    jSONObject2.put(str4, C4185c.this.f9577m);
                    jSONObject2.put("minapn", C4185c.this.f9584t);
                    File file = new File(C4185c.this.f9565a.m10146c(), "ofl.config");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write(jSONObject2.toString());
                    fileWriter.close();
                } catch (Exception unused2) {
                }
            }
            this.f9595e = false;
        }
    }

    /* renamed from: b */
    public double m10114b() {
        return this.f9579o;
    }

    /* renamed from: c */
    public double m10115c() {
        return this.f9580p;
    }

    /* renamed from: d */
    public double m10116d() {
        return this.f9581q;
    }

    /* renamed from: e */
    public double m10117e() {
        return this.f9582r;
    }

    /* renamed from: f */
    public double m10118f() {
        return this.f9583s;
    }

    /* renamed from: g */
    public void m10119g() {
        a aVar = this.f9567c;
        if (aVar != null) {
            aVar.m10130a();
        }
    }

    /* renamed from: n */
    public int m10126n() {
        return this.f9576l;
    }

    /* renamed from: p */
    public int m10128p() {
        return this.f9578n;
    }

    /* renamed from: q */
    public int m10129q() {
        return this.f9577m;
    }

    /* renamed from: a */
    public int m10111a() {
        return this.f9584t;
    }

    /* renamed from: h */
    public boolean m10120h() {
        return this.f9568d;
    }

    /* renamed from: i */
    public boolean m10121i() {
        return this.f9570f;
    }

    /* renamed from: j */
    public boolean m10122j() {
        return this.f9571g;
    }

    /* renamed from: k */
    public boolean m10123k() {
        return this.f9569e;
    }

    /* renamed from: l */
    public boolean m10124l() {
        return this.f9574j;
    }

    /* renamed from: m */
    public boolean m10125m() {
        return this.f9585u;
    }

    /* renamed from: o */
    public String[] m10127o() {
        return this.f9573i;
    }

    public C4185c(C4186d c4186d, SQLiteDatabase sQLiteDatabase) throws SQLException {
        this.f9565a = c4186d;
        this.f9566b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (!C0069s.m32a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
                }
            } catch (Exception unused) {
            }
        }
        m10119g();
    }

    /* renamed from: a */
    public long m10112a(String str) {
        if (str.equals("2G")) {
            return this.f9586v;
        }
        if (str.equals("3G")) {
            return this.f9587w;
        }
        if (str.equals("4G")) {
            return this.f9588x;
        }
        if (str.equals("WIFI")) {
            return this.f9589y;
        }
        if (str.equals("unknown")) {
            return this.f9590z;
        }
        return 5000L;
    }

    /* renamed from: a */
    public void m10113a(String[] strArr) throws SQLException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if (i9 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append("(\"");
            stringBuffer.append(strArr[i9]);
            stringBuffer.append("\")");
        }
        SQLiteDatabase sQLiteDatabase = this.f9566b;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || stringBuffer.length() <= 0) {
            return;
        }
        String str = String.format(Locale.US, "INSERT OR IGNORE INTO BLACK VALUES %s;", stringBuffer.toString());
        try {
            SQLiteDatabase sQLiteDatabase2 = this.f9566b;
            if (C0069s.m32a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str);
            } else {
                sQLiteDatabase2.execSQL(str);
            }
        } catch (Exception unused) {
        }
    }
}
