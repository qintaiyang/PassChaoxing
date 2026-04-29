package com.baidu.location.p103c;

import android.content.SharedPreferences;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p109g.ServiceC4266a;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4276e;
import com.baidu.location.p110h.C4279h;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: com.baidu.location.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4179d {

    /* renamed from: i */
    private static C4179d f9454i;

    /* renamed from: l */
    private static final String f9455l = C4279h.f10070a + "/conlts.dat";

    /* renamed from: m */
    private static int f9456m = -1;

    /* renamed from: n */
    private static int f9457n = -1;

    /* renamed from: o */
    private static int f9458o = 0;

    /* renamed from: j */
    private a f9467j = null;

    /* renamed from: k */
    private long f9468k = 604800;

    /* renamed from: a */
    public boolean f9459a = true;

    /* renamed from: b */
    public boolean f9460b = true;

    /* renamed from: c */
    public boolean f9461c = false;

    /* renamed from: d */
    public boolean f9462d = true;

    /* renamed from: e */
    public boolean f9463e = true;

    /* renamed from: f */
    public boolean f9464f = true;

    /* renamed from: g */
    public boolean f9465g = true;

    /* renamed from: h */
    public boolean f9466h = false;

    /* renamed from: com.baidu.location.c.d$a */
    public class a extends AbstractC4278g {

        /* renamed from: a */
        String f9470a = null;

        /* renamed from: b */
        boolean f9471b = false;

        /* renamed from: c */
        boolean f9472c = false;

        /* renamed from: a */
        public void m9983a(String str, boolean z9) {
            if (this.f9472c) {
                return;
            }
            this.f9472c = true;
            this.f9470a = str;
            this.f9471b = z9;
            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
            if (z9) {
                m10579a(executorServiceM9890c, true, "loc.map.baidu.com");
            } else if (executorServiceM9890c != null) {
                m10578a(executorServiceM9890c, C4275d.f10007d);
            } else {
                m10582e(C4275d.f10007d);
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            Map<String, Object> map;
            String str;
            this.f10039dO = 2;
            String strEncode = Jni.encode(this.f9470a);
            this.f9470a = null;
            if (this.f9471b) {
                map = this.f10042dR;
                str = "grid";
            } else {
                map = this.f10042dR;
                str = "conf";
            }
            map.put("qt", str);
            this.f10042dR.put("req", strEncode);
        }

        public a() {
            this.f10042dR = new HashMap();
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) {
            String str;
            if (!z9 || (str = this.f10040dP) == null) {
                C4179d.this.m9973b((String) null);
            } else if (this.f9471b) {
                C4179d.this.m9970a(this.f10044dT);
            } else {
                C4179d.this.m9973b(str);
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            this.f9472c = false;
        }
    }

    /* renamed from: a */
    public static C4179d m9964a() {
        if (f9454i == null) {
            f9454i = new C4179d();
        }
        return f9454i;
    }

    /* renamed from: b */
    public void m9980b() {
        m9977h();
    }

    /* renamed from: a */
    private void m9965a(int i9) {
        this.f9459a = (i9 & 1) == 1;
        this.f9460b = (i9 & 2) == 2;
        this.f9461c = (i9 & 4) == 4;
        this.f9462d = (i9 & 8) == 8;
        this.f9464f = (i9 & 65536) == 65536;
        this.f9465g = (i9 & 131072) == 131072;
        if ((i9 & 16) == 16) {
            this.f9463e = false;
        }
    }

    /* renamed from: b */
    private void m9972b(int i9) throws IOException {
        File file = new File(f9455l);
        if (!file.exists()) {
            m9978i();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            int i10 = randomAccessFile.readInt();
            int i11 = randomAccessFile.readInt();
            randomAccessFile.seek((i10 * f9458o) + 128);
            byte[] bytes = (C4271b.f9963e + (char) 0).getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.writeInt(i9);
            if (i11 == f9458o) {
                randomAccessFile.seek(8L);
                randomAccessFile.writeInt(i11 + 1);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m9974e() {
        String str = "&ver=" + C4280i.f10177x + "&usr=" + C4271b.m10541a().m10549c() + "&app=" + C4271b.f9963e + "&prod=" + C4271b.f9964f;
        if (this.f9467j == null) {
            this.f9467j = new a();
        }
        if (C4280i.m10604b()) {
            return;
        }
        this.f9467j.m9983a(str, false);
    }

    /* renamed from: f */
    private void m9975f() throws IOException {
        String str = C4279h.f10070a + "/config.dat";
        byte[] bytes = String.format(Locale.CHINA, "{\"ver\":\"%d\",\"gps\":\"%.1f|%.1f|%.1f|%.1f|%d|%d|%d|%d|%d|%d|%d\",\"up\":\"%.1f|%.1f|%.1f|%.1f\",\"wf\":\"%d|%.1f|%d|%.1f\",\"ab\":\"%.2f|%.2f|%d|%d\",\"gpc\":\"%d|%d|%d|%d|%d|%d\",\"zxd\":\"%.1f|%.1f|%d|%d|%d\",\"shak\":\"%d|%d|%.1f\",\"dmx\":%d}", Integer.valueOf(C4280i.f10177x), Float.valueOf(C4280i.f10178y), Float.valueOf(C4280i.f10179z), Float.valueOf(C4280i.f10072A), Float.valueOf(C4280i.f10073B), Integer.valueOf(C4280i.f10074C), Integer.valueOf(C4280i.f10075D), Integer.valueOf(C4280i.f10076E), Integer.valueOf(C4280i.f10077F), Integer.valueOf(C4280i.f10078G), Integer.valueOf(C4280i.f10079H), Integer.valueOf(C4280i.f10080I), Float.valueOf(C4280i.f10081J), Float.valueOf(C4280i.f10082K), Float.valueOf(C4280i.f10083L), Float.valueOf(C4280i.f10084M), Integer.valueOf(C4280i.f10085N), Float.valueOf(C4280i.f10087P), Integer.valueOf(C4280i.f10088Q), Float.valueOf(C4280i.f10089R), Float.valueOf(C4280i.f10090S), Float.valueOf(C4280i.f10091T), Integer.valueOf(C4280i.f10092U), Integer.valueOf(C4280i.f10093V), Integer.valueOf(C4280i.f10125aa ? 1 : 0), Integer.valueOf(C4280i.f10126ab ? 1 : 0), Integer.valueOf(C4280i.f10127ac), Integer.valueOf(C4280i.f10129ae), Long.valueOf(C4280i.f10135ak), Integer.valueOf(C4280i.f10138an), Float.valueOf(C4280i.f10142ar), Float.valueOf(C4280i.f10143as), Integer.valueOf(C4280i.f10144at), Integer.valueOf(C4280i.f10145au), Integer.valueOf(C4280i.f10146av), Integer.valueOf(C4280i.f10139ao), Integer.valueOf(C4280i.f10140ap), Float.valueOf(C4280i.f10141aq), Integer.valueOf(C4280i.f10137am)).getBytes();
        try {
            File file = new File(str);
            if (!file.exists()) {
                File file2 = new File(C4279h.f10070a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(0L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(2L);
            randomAccessFile2.writeInt(bytes.length);
            randomAccessFile2.write(bytes);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private void m9976g() throws IOException {
        byte[] bArr;
        try {
            File file = new File(C4279h.f10070a + "/config.dat");
            if (!file.exists()) {
                File file2 = new File(C4279h.f10070a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(1L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(1024L);
            randomAccessFile2.writeDouble(C4280i.f10172s);
            randomAccessFile2.writeDouble(C4280i.f10173t);
            randomAccessFile2.writeBoolean(C4280i.f10176w);
            if (C4280i.f10176w && (bArr = C4280i.f10175v) != null) {
                randomAccessFile2.write(bArr);
            }
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private void m9977h() throws IOException {
        try {
            File file = new File(C4279h.f10070a + "/config.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(2L);
                    int i9 = randomAccessFile.readInt();
                    byte[] bArr = new byte[i9];
                    randomAccessFile.read(bArr, 0, i9);
                    m9971a(new String(bArr));
                }
                randomAccessFile.seek(1L);
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(1024L);
                    C4280i.f10172s = randomAccessFile.readDouble();
                    C4280i.f10173t = randomAccessFile.readDouble();
                    boolean z9 = randomAccessFile.readBoolean();
                    C4280i.f10176w = z9;
                    if (z9) {
                        byte[] bArr2 = new byte[625];
                        C4280i.f10175v = bArr2;
                        randomAccessFile.read(bArr2, 0, 625);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
        if (C4280i.f10168o) {
            boolean z10 = ServiceC4190f.isServing;
        }
    }

    /* renamed from: i */
    private void m9978i() throws IOException {
        try {
            File file = new File(f9455l);
            if (file.exists()) {
                return;
            }
            File file2 = new File(C4279h.f10070a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(128);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: j */
    private void m9979j() throws IOException {
        try {
            File file = new File(f9455l);
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                int i9 = randomAccessFile.readInt();
                if (i9 > 3000) {
                    randomAccessFile.close();
                    f9458o = 0;
                    m9978i();
                    return;
                }
                int i10 = randomAccessFile.readInt();
                randomAccessFile.seek(128L);
                byte[] bArr = new byte[i9];
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        break;
                    }
                    randomAccessFile.seek((i9 * i11) + 128);
                    int i12 = randomAccessFile.readInt();
                    if (i12 > 0 && i12 < i9) {
                        randomAccessFile.read(bArr, 0, i12);
                        int i13 = i12 - 1;
                        if (bArr[i13] == 0) {
                            String str = new String(bArr, 0, i13);
                            C4271b.m10541a();
                            if (str.equals(C4271b.f9963e)) {
                                f9456m = randomAccessFile.readInt();
                                f9458o = i11;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i11++;
                }
                if (i11 == i10) {
                    f9458o = i10;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    private C4179d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9973b(String str) {
        f9457n = -1;
        if (str != null) {
            try {
                if (m9971a(str)) {
                    m9975f();
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ctr")) {
                    f9457n = Integer.parseInt(jSONObject.getString("ctr"));
                }
            } catch (Exception unused2) {
            }
            try {
                m9979j();
                int i9 = f9457n;
                if (i9 != -1) {
                    m9972b(i9);
                } else {
                    i9 = f9456m;
                    if (i9 == -1) {
                        i9 = -1;
                    }
                }
                if (i9 != -1) {
                    m9965a(i9);
                }
            } catch (Exception unused3) {
            }
        }
    }

    /* renamed from: d */
    public void m9982d() {
        if (System.currentTimeMillis() - C4276e.m10564a().m10569c() > this.f9468k * 1000) {
            C4276e.m10564a().m10568b(System.currentTimeMillis());
            ServiceC4266a.m10523a().postDelayed(new Runnable() { // from class: com.baidu.location.c.d.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C4179d.this.m9974e();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 1000L);
        }
    }

    /* renamed from: a */
    private void m9969a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z9 = (jSONObject.has("ipen") && jSONObject.getInt("ipen") == 0) ? false : true;
            int i9 = jSONObject.has("ipvt") ? jSONObject.getInt("ipvt") : 14400000;
            int i10 = jSONObject.has("ipvn") ? jSONObject.getInt("ipvn") : 10;
            SharedPreferences.Editor editorEdit = ServiceC4190f.getServiceContext().getSharedPreferences("MapCoreServicePre", 0).edit();
            editorEdit.putBoolean("ipLocInfoUpload", z9);
            editorEdit.putInt("ipValidTime", i9);
            editorEdit.putInt("ipLocInfoUploadTimesPerDay", i10);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9970a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            if (bArr.length < 640) {
                C4280i.f10176w = false;
                C4280i.f10173t = C4280i.f10171r + 0.025d;
                C4280i.f10172s = C4280i.f10170q - 0.025d;
            } else {
                C4280i.f10176w = true;
                C4280i.f10172s = Double.longBitsToDouble(((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[0] & 255));
                C4280i.f10173t = Double.longBitsToDouble((bArr[8] & 255) | ((bArr[15] & 255) << 56) | ((bArr[14] & 255) << 48) | ((bArr[13] & 255) << 40) | ((bArr[12] & 255) << 32) | ((bArr[11] & 255) << 24) | ((bArr[10] & 255) << 16) | ((bArr[9] & 255) << 8));
                C4280i.f10175v = new byte[625];
                for (int i9 = 0; i9 < 625; i9++) {
                    C4280i.f10175v[i9] = bArr[i9 + 16];
                }
            }
            m9976g();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[Catch: Exception -> 0x03b5, TRY_LEAVE, TryCatch #4 {Exception -> 0x03b5, blocks: (B:11:0x0036, B:17:0x0045, B:19:0x0054), top: B:265:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m9971a(String str) throws NumberFormatException {
        int i9;
        char c10;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ipconf")) {
                    try {
                        try {
                            m9969a(jSONObject.getJSONObject("ipconf"));
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                        if (jSONObject.has("is_check_Per")) {
                            try {
                                if (jSONObject.getInt("is_check_Per") > 0) {
                                    C4280i.f10148ax = true;
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        i9 = Integer.parseInt(jSONObject.getString("ver"));
                        if (i9 <= C4280i.f10177x) {
                            C4280i.f10177x = i9;
                            if (jSONObject.has("gps")) {
                                try {
                                    String[] strArrSplit = jSONObject.getString("gps").split("\\|");
                                    c10 = 2;
                                    if (strArrSplit.length > 10) {
                                        String str2 = strArrSplit[0];
                                        if (str2 != null && !str2.equals("")) {
                                            C4280i.f10178y = Float.parseFloat(strArrSplit[0]);
                                        }
                                        String str3 = strArrSplit[1];
                                        if (str3 != null && !str3.equals("")) {
                                            C4280i.f10179z = Float.parseFloat(strArrSplit[1]);
                                        }
                                        String str4 = strArrSplit[2];
                                        if (str4 != null && !str4.equals("")) {
                                            C4280i.f10072A = Float.parseFloat(strArrSplit[2]);
                                        }
                                        String str5 = strArrSplit[3];
                                        if (str5 != null && !str5.equals("")) {
                                            C4280i.f10073B = Float.parseFloat(strArrSplit[3]);
                                        }
                                        String str6 = strArrSplit[4];
                                        if (str6 != null && !str6.equals("")) {
                                            C4280i.f10074C = Integer.parseInt(strArrSplit[4]);
                                        }
                                        String str7 = strArrSplit[5];
                                        if (str7 != null && !str7.equals("")) {
                                            C4280i.f10075D = Integer.parseInt(strArrSplit[5]);
                                        }
                                        String str8 = strArrSplit[6];
                                        if (str8 != null && !str8.equals("")) {
                                            C4280i.f10076E = Integer.parseInt(strArrSplit[6]);
                                        }
                                        String str9 = strArrSplit[7];
                                        if (str9 != null && !str9.equals("")) {
                                            C4280i.f10077F = Integer.parseInt(strArrSplit[7]);
                                        }
                                        String str10 = strArrSplit[8];
                                        if (str10 != null && !str10.equals("")) {
                                            C4280i.f10078G = Integer.parseInt(strArrSplit[8]);
                                        }
                                        String str11 = strArrSplit[9];
                                        if (str11 != null && !str11.equals("")) {
                                            C4280i.f10079H = Integer.parseInt(strArrSplit[9]);
                                        }
                                        String str12 = strArrSplit[10];
                                        if (str12 != null && !str12.equals("")) {
                                            C4280i.f10080I = Integer.parseInt(strArrSplit[10]);
                                        }
                                    }
                                } catch (Exception unused4) {
                                }
                            } else {
                                c10 = 2;
                            }
                            if (jSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE)) {
                                String[] strArrSplit2 = jSONObject.getString(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE).split("\\|");
                                if (strArrSplit2.length > 3) {
                                    String str13 = strArrSplit2[0];
                                    if (str13 != null && !str13.equals("")) {
                                        C4280i.f10081J = Float.parseFloat(strArrSplit2[0]);
                                    }
                                    String str14 = strArrSplit2[1];
                                    if (str14 != null && !str14.equals("")) {
                                        C4280i.f10082K = Float.parseFloat(strArrSplit2[1]);
                                    }
                                    String str15 = strArrSplit2[c10];
                                    if (str15 != null && !str15.equals("")) {
                                        C4280i.f10083L = Float.parseFloat(strArrSplit2[c10]);
                                    }
                                    String str16 = strArrSplit2[3];
                                    if (str16 != null && !str16.equals("")) {
                                        C4280i.f10084M = Float.parseFloat(strArrSplit2[3]);
                                    }
                                }
                            }
                            if (jSONObject.has("wf")) {
                                String[] strArrSplit3 = jSONObject.getString("wf").split("\\|");
                                if (strArrSplit3.length > 3) {
                                    String str17 = strArrSplit3[0];
                                    if (str17 != null && !str17.equals("")) {
                                        C4280i.f10085N = Integer.parseInt(strArrSplit3[0]);
                                    }
                                    String str18 = strArrSplit3[1];
                                    if (str18 != null && !str18.equals("")) {
                                        C4280i.f10087P = Float.parseFloat(strArrSplit3[1]);
                                    }
                                    String str19 = strArrSplit3[c10];
                                    if (str19 != null && !str19.equals("")) {
                                        C4280i.f10088Q = Integer.parseInt(strArrSplit3[c10]);
                                    }
                                    String str20 = strArrSplit3[3];
                                    if (str20 != null && !str20.equals("")) {
                                        C4280i.f10089R = Float.parseFloat(strArrSplit3[3]);
                                    }
                                }
                            }
                            if (jSONObject.has("ab")) {
                                String[] strArrSplit4 = jSONObject.getString("ab").split("\\|");
                                if (strArrSplit4.length > 3) {
                                    String str21 = strArrSplit4[0];
                                    if (str21 != null && !str21.equals("")) {
                                        C4280i.f10090S = Float.parseFloat(strArrSplit4[0]);
                                    }
                                    String str22 = strArrSplit4[1];
                                    if (str22 != null && !str22.equals("")) {
                                        C4280i.f10091T = Float.parseFloat(strArrSplit4[1]);
                                    }
                                    String str23 = strArrSplit4[c10];
                                    if (str23 != null && !str23.equals("")) {
                                        C4280i.f10092U = Integer.parseInt(strArrSplit4[c10]);
                                    }
                                    String str24 = strArrSplit4[3];
                                    if (str24 != null && !str24.equals("")) {
                                        C4280i.f10093V = Integer.parseInt(strArrSplit4[3]);
                                    }
                                }
                            }
                            if (jSONObject.has("zxd")) {
                                String[] strArrSplit5 = jSONObject.getString("zxd").split("\\|");
                                if (strArrSplit5.length > 4) {
                                    String str25 = strArrSplit5[0];
                                    if (str25 != null && !str25.equals("")) {
                                        C4280i.f10142ar = Float.parseFloat(strArrSplit5[0]);
                                    }
                                    String str26 = strArrSplit5[1];
                                    if (str26 != null && !str26.equals("")) {
                                        C4280i.f10143as = Float.parseFloat(strArrSplit5[1]);
                                    }
                                    String str27 = strArrSplit5[c10];
                                    if (str27 != null && !str27.equals("")) {
                                        C4280i.f10144at = Integer.parseInt(strArrSplit5[c10]);
                                    }
                                    String str28 = strArrSplit5[3];
                                    if (str28 != null && !str28.equals("")) {
                                        C4280i.f10145au = Integer.parseInt(strArrSplit5[3]);
                                    }
                                    String str29 = strArrSplit5[4];
                                    if (str29 != null && !str29.equals("")) {
                                        C4280i.f10146av = Integer.parseInt(strArrSplit5[4]);
                                    }
                                }
                            }
                            if (jSONObject.has("gpc")) {
                                String[] strArrSplit6 = jSONObject.getString("gpc").split("\\|");
                                if (strArrSplit6.length > 5) {
                                    String str30 = strArrSplit6[0];
                                    if (str30 != null && !str30.equals("")) {
                                        if (Integer.parseInt(strArrSplit6[0]) > 0) {
                                            C4280i.f10125aa = true;
                                        } else {
                                            C4280i.f10125aa = false;
                                        }
                                    }
                                    String str31 = strArrSplit6[1];
                                    if (str31 != null && !str31.equals("")) {
                                        if (Integer.parseInt(strArrSplit6[1]) > 0) {
                                            C4280i.f10126ab = true;
                                        } else {
                                            C4280i.f10126ab = false;
                                        }
                                    }
                                    String str32 = strArrSplit6[c10];
                                    if (str32 != null && !str32.equals("")) {
                                        C4280i.f10127ac = Integer.parseInt(strArrSplit6[c10]);
                                    }
                                    String str33 = strArrSplit6[3];
                                    if (str33 != null && !str33.equals("")) {
                                        C4280i.f10129ae = Integer.parseInt(strArrSplit6[3]);
                                    }
                                    String str34 = strArrSplit6[4];
                                    if (str34 != null && !str34.equals("")) {
                                        int i10 = Integer.parseInt(strArrSplit6[4]);
                                        if (i10 > 0) {
                                            long j9 = i10;
                                            C4280i.f10135ak = j9;
                                            long j10 = j9 * 60000;
                                            C4280i.f10131ag = j10;
                                            C4280i.f10136al = j10 >> c10;
                                        } else {
                                            C4280i.f10168o = false;
                                        }
                                    }
                                    String str35 = strArrSplit6[5];
                                    if (str35 != null && !str35.equals("")) {
                                        C4280i.f10138an = Integer.parseInt(strArrSplit6[5]);
                                    }
                                }
                            }
                            if (jSONObject.has("shak")) {
                                String[] strArrSplit7 = jSONObject.getString("shak").split("\\|");
                                if (strArrSplit7.length > 2) {
                                    String str36 = strArrSplit7[0];
                                    if (str36 != null && !str36.equals("")) {
                                        C4280i.f10139ao = Integer.parseInt(strArrSplit7[0]);
                                    }
                                    String str37 = strArrSplit7[1];
                                    if (str37 != null && !str37.equals("")) {
                                        C4280i.f10140ap = Integer.parseInt(strArrSplit7[1]);
                                    }
                                    String str38 = strArrSplit7[2];
                                    if (str38 != null && !str38.equals("")) {
                                        C4280i.f10141aq = Float.parseFloat(strArrSplit7[2]);
                                    }
                                }
                            }
                            if (jSONObject.has("dmx")) {
                                C4280i.f10137am = jSONObject.getInt("dmx");
                            }
                            return true;
                        }
                    } catch (Exception unused5) {
                    }
                } else {
                    if (jSONObject.has("is_check_Per")) {
                    }
                    i9 = Integer.parseInt(jSONObject.getString("ver"));
                    if (i9 <= C4280i.f10177x) {
                    }
                }
            } catch (Exception unused6) {
            }
            return false;
        }
        return false;
    }

    /* renamed from: c */
    public void m9981c() {
    }
}
