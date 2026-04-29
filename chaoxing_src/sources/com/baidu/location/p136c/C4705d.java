package com.baidu.location.p136c;

import android.content.SharedPreferences;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p142g.ServiceC4792a;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4802e;
import com.baidu.location.p143h.C4805h;
import com.baidu.location.p143h.C4806i;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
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
public class C4705d {

    /* renamed from: i */
    private static C4705d f11181i;

    /* renamed from: l */
    private static final String f11182l = C4805h.f11797a + "/conlts.dat";

    /* renamed from: m */
    private static int f11183m = -1;

    /* renamed from: n */
    private static int f11184n = -1;

    /* renamed from: o */
    private static int f11185o = 0;

    /* renamed from: j */
    private a f11194j = null;

    /* renamed from: k */
    private long f11195k = 604800;

    /* renamed from: a */
    public boolean f11186a = true;

    /* renamed from: b */
    public boolean f11187b = true;

    /* renamed from: c */
    public boolean f11188c = false;

    /* renamed from: d */
    public boolean f11189d = true;

    /* renamed from: e */
    public boolean f11190e = true;

    /* renamed from: f */
    public boolean f11191f = true;

    /* renamed from: g */
    public boolean f11192g = true;

    /* renamed from: h */
    public boolean f11193h = false;

    /* renamed from: com.baidu.location.c.d$a */
    public class a extends AbstractC4804g {

        /* renamed from: a */
        String f11197a = null;

        /* renamed from: b */
        boolean f11198b = false;

        /* renamed from: c */
        boolean f11199c = false;

        /* renamed from: a */
        public void m13264a(String str, boolean z11) {
            if (this.f11199c) {
                return;
            }
            this.f11199c = true;
            this.f11197a = str;
            this.f11198b = z11;
            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
            if (z11) {
                m13860a(executorServiceM13171c, true, "loc.map.baidu.com");
            } else if (executorServiceM13171c != null) {
                m13859a(executorServiceM13171c, C4801d.f11734d);
            } else {
                m13863e(C4801d.f11734d);
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            Map<String, Object> map;
            String str;
            this.f11766dO = 2;
            String strEncode = Jni.encode(this.f11197a);
            this.f11197a = null;
            if (this.f11198b) {
                map = this.f11769dR;
                str = "grid";
            } else {
                map = this.f11769dR;
                str = "conf";
            }
            map.put("qt", str);
            this.f11769dR.put(HiAnalyticsConstant.Direction.REQUEST, strEncode);
        }

        public a() {
            this.f11769dR = new HashMap();
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            String str;
            if (!z11 || (str = this.f11767dP) == null) {
                C4705d.this.m13254b((String) null);
            } else if (this.f11198b) {
                C4705d.this.m13251a(this.f11771dT);
            } else {
                C4705d.this.m13254b(str);
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            this.f11199c = false;
        }
    }

    /* renamed from: a */
    public static C4705d m13245a() {
        if (f11181i == null) {
            f11181i = new C4705d();
        }
        return f11181i;
    }

    /* renamed from: b */
    public void m13261b() {
        m13258h();
    }

    /* renamed from: a */
    private void m13246a(int i11) {
        this.f11186a = (i11 & 1) == 1;
        this.f11187b = (i11 & 2) == 2;
        this.f11188c = (i11 & 4) == 4;
        this.f11189d = (i11 & 8) == 8;
        this.f11191f = (i11 & 65536) == 65536;
        this.f11192g = (i11 & 131072) == 131072;
        if ((i11 & 16) == 16) {
            this.f11190e = false;
        }
    }

    /* renamed from: b */
    private void m13253b(int i11) throws IOException {
        File file = new File(f11182l);
        if (!file.exists()) {
            m13259i();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            int i12 = randomAccessFile.readInt();
            int i13 = randomAccessFile.readInt();
            randomAccessFile.seek((i12 * f11185o) + 128);
            byte[] bytes = (C4797b.f11690e + (char) 0).getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.writeInt(i11);
            if (i13 == f11185o) {
                randomAccessFile.seek(8L);
                randomAccessFile.writeInt(i13 + 1);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13255e() {
        String str = "&ver=" + C4806i.f11904x + "&usr=" + C4797b.m13822a().m13830c() + "&app=" + C4797b.f11690e + "&prod=" + C4797b.f11691f;
        if (this.f11194j == null) {
            this.f11194j = new a();
        }
        if (C4806i.m13885b()) {
            return;
        }
        this.f11194j.m13264a(str, false);
    }

    /* renamed from: f */
    private void m13256f() throws IOException {
        String str = C4805h.f11797a + "/config.dat";
        byte[] bytes = String.format(Locale.CHINA, "{\"ver\":\"%d\",\"gps\":\"%.1f|%.1f|%.1f|%.1f|%d|%d|%d|%d|%d|%d|%d\",\"up\":\"%.1f|%.1f|%.1f|%.1f\",\"wf\":\"%d|%.1f|%d|%.1f\",\"ab\":\"%.2f|%.2f|%d|%d\",\"gpc\":\"%d|%d|%d|%d|%d|%d\",\"zxd\":\"%.1f|%.1f|%d|%d|%d\",\"shak\":\"%d|%d|%.1f\",\"dmx\":%d}", Integer.valueOf(C4806i.f11904x), Float.valueOf(C4806i.f11905y), Float.valueOf(C4806i.f11906z), Float.valueOf(C4806i.f11799A), Float.valueOf(C4806i.f11800B), Integer.valueOf(C4806i.f11801C), Integer.valueOf(C4806i.f11802D), Integer.valueOf(C4806i.f11803E), Integer.valueOf(C4806i.f11804F), Integer.valueOf(C4806i.f11805G), Integer.valueOf(C4806i.f11806H), Integer.valueOf(C4806i.f11807I), Float.valueOf(C4806i.f11808J), Float.valueOf(C4806i.f11809K), Float.valueOf(C4806i.f11810L), Float.valueOf(C4806i.f11811M), Integer.valueOf(C4806i.f11812N), Float.valueOf(C4806i.f11814P), Integer.valueOf(C4806i.f11815Q), Float.valueOf(C4806i.f11816R), Float.valueOf(C4806i.f11817S), Float.valueOf(C4806i.f11818T), Integer.valueOf(C4806i.f11819U), Integer.valueOf(C4806i.f11820V), Integer.valueOf(C4806i.f11852aa ? 1 : 0), Integer.valueOf(C4806i.f11853ab ? 1 : 0), Integer.valueOf(C4806i.f11854ac), Integer.valueOf(C4806i.f11856ae), Long.valueOf(C4806i.f11862ak), Integer.valueOf(C4806i.f11865an), Float.valueOf(C4806i.f11869ar), Float.valueOf(C4806i.f11870as), Integer.valueOf(C4806i.f11871at), Integer.valueOf(C4806i.f11872au), Integer.valueOf(C4806i.f11873av), Integer.valueOf(C4806i.f11866ao), Integer.valueOf(C4806i.f11867ap), Float.valueOf(C4806i.f11868aq), Integer.valueOf(C4806i.f11864am)).getBytes();
        try {
            File file = new File(str);
            if (!file.exists()) {
                File file2 = new File(C4805h.f11797a);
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
    private void m13257g() throws IOException {
        byte[] bArr;
        try {
            File file = new File(C4805h.f11797a + "/config.dat");
            if (!file.exists()) {
                File file2 = new File(C4805h.f11797a);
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
            randomAccessFile2.writeDouble(C4806i.f11899s);
            randomAccessFile2.writeDouble(C4806i.f11900t);
            randomAccessFile2.writeBoolean(C4806i.f11903w);
            if (C4806i.f11903w && (bArr = C4806i.f11902v) != null) {
                randomAccessFile2.write(bArr);
            }
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private void m13258h() throws IOException {
        try {
            File file = new File(C4805h.f11797a + "/config.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(2L);
                    int i11 = randomAccessFile.readInt();
                    byte[] bArr = new byte[i11];
                    randomAccessFile.read(bArr, 0, i11);
                    m13252a(new String(bArr));
                }
                randomAccessFile.seek(1L);
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(1024L);
                    C4806i.f11899s = randomAccessFile.readDouble();
                    C4806i.f11900t = randomAccessFile.readDouble();
                    boolean z11 = randomAccessFile.readBoolean();
                    C4806i.f11903w = z11;
                    if (z11) {
                        byte[] bArr2 = new byte[625];
                        C4806i.f11902v = bArr2;
                        randomAccessFile.read(bArr2, 0, 625);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
        if (C4806i.f11895o) {
            boolean z12 = ServiceC4716f.isServing;
        }
    }

    /* renamed from: i */
    private void m13259i() throws IOException {
        try {
            File file = new File(f11182l);
            if (file.exists()) {
                return;
            }
            File file2 = new File(C4805h.f11797a);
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
    private void m13260j() throws IOException {
        try {
            File file = new File(f11182l);
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                int i11 = randomAccessFile.readInt();
                if (i11 > 3000) {
                    randomAccessFile.close();
                    f11185o = 0;
                    m13259i();
                    return;
                }
                int i12 = randomAccessFile.readInt();
                randomAccessFile.seek(128L);
                byte[] bArr = new byte[i11];
                int i13 = 0;
                while (true) {
                    if (i13 >= i12) {
                        break;
                    }
                    randomAccessFile.seek((i11 * i13) + 128);
                    int i14 = randomAccessFile.readInt();
                    if (i14 > 0 && i14 < i11) {
                        randomAccessFile.read(bArr, 0, i14);
                        int i15 = i14 - 1;
                        if (bArr[i15] == 0) {
                            String str = new String(bArr, 0, i15);
                            C4797b.m13822a();
                            if (str.equals(C4797b.f11690e)) {
                                f11183m = randomAccessFile.readInt();
                                f11185o = i13;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i13++;
                }
                if (i13 == i12) {
                    f11185o = i12;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    private C4705d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13254b(String str) {
        f11184n = -1;
        if (str != null) {
            try {
                if (m13252a(str)) {
                    m13256f();
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ctr")) {
                    f11184n = Integer.parseInt(jSONObject.getString("ctr"));
                }
            } catch (Exception unused2) {
            }
            try {
                m13260j();
                int i11 = f11184n;
                if (i11 != -1) {
                    m13253b(i11);
                } else {
                    i11 = f11183m;
                    if (i11 == -1) {
                        i11 = -1;
                    }
                }
                if (i11 != -1) {
                    m13246a(i11);
                }
            } catch (Exception unused3) {
            }
        }
    }

    /* renamed from: d */
    public void m13263d() {
        if (System.currentTimeMillis() - C4802e.m13845a().m13850c() > this.f11195k * 1000) {
            C4802e.m13845a().m13849b(System.currentTimeMillis());
            ServiceC4792a.m13804a().postDelayed(new Runnable() { // from class: com.baidu.location.c.d.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C4705d.this.m13255e();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 1000L);
        }
    }

    /* renamed from: a */
    private void m13250a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z11 = (jSONObject.has("ipen") && jSONObject.getInt("ipen") == 0) ? false : true;
            int i11 = jSONObject.has("ipvt") ? jSONObject.getInt("ipvt") : 14400000;
            int i12 = jSONObject.has("ipvn") ? jSONObject.getInt("ipvn") : 10;
            SharedPreferences.Editor editorEdit = ServiceC4716f.getServiceContext().getSharedPreferences("MapCoreServicePre", 0).edit();
            editorEdit.putBoolean("ipLocInfoUpload", z11);
            editorEdit.putInt("ipValidTime", i11);
            editorEdit.putInt("ipLocInfoUploadTimesPerDay", i12);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13251a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            if (bArr.length < 640) {
                C4806i.f11903w = false;
                C4806i.f11900t = C4806i.f11898r + 0.025d;
                C4806i.f11899s = C4806i.f11897q - 0.025d;
            } else {
                C4806i.f11903w = true;
                C4806i.f11899s = Double.longBitsToDouble(((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[0] & 255));
                C4806i.f11900t = Double.longBitsToDouble((bArr[8] & 255) | ((bArr[15] & 255) << 56) | ((bArr[14] & 255) << 48) | ((bArr[13] & 255) << 40) | ((bArr[12] & 255) << 32) | ((bArr[11] & 255) << 24) | ((bArr[10] & 255) << 16) | ((bArr[9] & 255) << 8));
                C4806i.f11902v = new byte[625];
                for (int i11 = 0; i11 < 625; i11++) {
                    C4806i.f11902v[i11] = bArr[i11 + 16];
                }
            }
            m13257g();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[Catch: Exception -> 0x03b5, TRY_LEAVE, TryCatch #4 {Exception -> 0x03b5, blocks: (B:11:0x0036, B:17:0x0045, B:19:0x0054), top: B:265:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m13252a(String str) throws NumberFormatException {
        int i11;
        char c11;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ipconf")) {
                    try {
                        try {
                            m13250a(jSONObject.getJSONObject("ipconf"));
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                        if (jSONObject.has("is_check_Per")) {
                            try {
                                if (jSONObject.getInt("is_check_Per") > 0) {
                                    C4806i.f11875ax = true;
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        i11 = Integer.parseInt(jSONObject.getString("ver"));
                        if (i11 <= C4806i.f11904x) {
                            C4806i.f11904x = i11;
                            if (jSONObject.has("gps")) {
                                try {
                                    String[] strArrSplit = jSONObject.getString("gps").split("\\|");
                                    c11 = 2;
                                    if (strArrSplit.length > 10) {
                                        String str2 = strArrSplit[0];
                                        if (str2 != null && !str2.equals("")) {
                                            C4806i.f11905y = Float.parseFloat(strArrSplit[0]);
                                        }
                                        String str3 = strArrSplit[1];
                                        if (str3 != null && !str3.equals("")) {
                                            C4806i.f11906z = Float.parseFloat(strArrSplit[1]);
                                        }
                                        String str4 = strArrSplit[2];
                                        if (str4 != null && !str4.equals("")) {
                                            C4806i.f11799A = Float.parseFloat(strArrSplit[2]);
                                        }
                                        String str5 = strArrSplit[3];
                                        if (str5 != null && !str5.equals("")) {
                                            C4806i.f11800B = Float.parseFloat(strArrSplit[3]);
                                        }
                                        String str6 = strArrSplit[4];
                                        if (str6 != null && !str6.equals("")) {
                                            C4806i.f11801C = Integer.parseInt(strArrSplit[4]);
                                        }
                                        String str7 = strArrSplit[5];
                                        if (str7 != null && !str7.equals("")) {
                                            C4806i.f11802D = Integer.parseInt(strArrSplit[5]);
                                        }
                                        String str8 = strArrSplit[6];
                                        if (str8 != null && !str8.equals("")) {
                                            C4806i.f11803E = Integer.parseInt(strArrSplit[6]);
                                        }
                                        String str9 = strArrSplit[7];
                                        if (str9 != null && !str9.equals("")) {
                                            C4806i.f11804F = Integer.parseInt(strArrSplit[7]);
                                        }
                                        String str10 = strArrSplit[8];
                                        if (str10 != null && !str10.equals("")) {
                                            C4806i.f11805G = Integer.parseInt(strArrSplit[8]);
                                        }
                                        String str11 = strArrSplit[9];
                                        if (str11 != null && !str11.equals("")) {
                                            C4806i.f11806H = Integer.parseInt(strArrSplit[9]);
                                        }
                                        String str12 = strArrSplit[10];
                                        if (str12 != null && !str12.equals("")) {
                                            C4806i.f11807I = Integer.parseInt(strArrSplit[10]);
                                        }
                                    }
                                } catch (Exception unused4) {
                                }
                            } else {
                                c11 = 2;
                            }
                            if (jSONObject.has("up")) {
                                String[] strArrSplit2 = jSONObject.getString("up").split("\\|");
                                if (strArrSplit2.length > 3) {
                                    String str13 = strArrSplit2[0];
                                    if (str13 != null && !str13.equals("")) {
                                        C4806i.f11808J = Float.parseFloat(strArrSplit2[0]);
                                    }
                                    String str14 = strArrSplit2[1];
                                    if (str14 != null && !str14.equals("")) {
                                        C4806i.f11809K = Float.parseFloat(strArrSplit2[1]);
                                    }
                                    String str15 = strArrSplit2[c11];
                                    if (str15 != null && !str15.equals("")) {
                                        C4806i.f11810L = Float.parseFloat(strArrSplit2[c11]);
                                    }
                                    String str16 = strArrSplit2[3];
                                    if (str16 != null && !str16.equals("")) {
                                        C4806i.f11811M = Float.parseFloat(strArrSplit2[3]);
                                    }
                                }
                            }
                            if (jSONObject.has("wf")) {
                                String[] strArrSplit3 = jSONObject.getString("wf").split("\\|");
                                if (strArrSplit3.length > 3) {
                                    String str17 = strArrSplit3[0];
                                    if (str17 != null && !str17.equals("")) {
                                        C4806i.f11812N = Integer.parseInt(strArrSplit3[0]);
                                    }
                                    String str18 = strArrSplit3[1];
                                    if (str18 != null && !str18.equals("")) {
                                        C4806i.f11814P = Float.parseFloat(strArrSplit3[1]);
                                    }
                                    String str19 = strArrSplit3[c11];
                                    if (str19 != null && !str19.equals("")) {
                                        C4806i.f11815Q = Integer.parseInt(strArrSplit3[c11]);
                                    }
                                    String str20 = strArrSplit3[3];
                                    if (str20 != null && !str20.equals("")) {
                                        C4806i.f11816R = Float.parseFloat(strArrSplit3[3]);
                                    }
                                }
                            }
                            if (jSONObject.has("ab")) {
                                String[] strArrSplit4 = jSONObject.getString("ab").split("\\|");
                                if (strArrSplit4.length > 3) {
                                    String str21 = strArrSplit4[0];
                                    if (str21 != null && !str21.equals("")) {
                                        C4806i.f11817S = Float.parseFloat(strArrSplit4[0]);
                                    }
                                    String str22 = strArrSplit4[1];
                                    if (str22 != null && !str22.equals("")) {
                                        C4806i.f11818T = Float.parseFloat(strArrSplit4[1]);
                                    }
                                    String str23 = strArrSplit4[c11];
                                    if (str23 != null && !str23.equals("")) {
                                        C4806i.f11819U = Integer.parseInt(strArrSplit4[c11]);
                                    }
                                    String str24 = strArrSplit4[3];
                                    if (str24 != null && !str24.equals("")) {
                                        C4806i.f11820V = Integer.parseInt(strArrSplit4[3]);
                                    }
                                }
                            }
                            if (jSONObject.has("zxd")) {
                                String[] strArrSplit5 = jSONObject.getString("zxd").split("\\|");
                                if (strArrSplit5.length > 4) {
                                    String str25 = strArrSplit5[0];
                                    if (str25 != null && !str25.equals("")) {
                                        C4806i.f11869ar = Float.parseFloat(strArrSplit5[0]);
                                    }
                                    String str26 = strArrSplit5[1];
                                    if (str26 != null && !str26.equals("")) {
                                        C4806i.f11870as = Float.parseFloat(strArrSplit5[1]);
                                    }
                                    String str27 = strArrSplit5[c11];
                                    if (str27 != null && !str27.equals("")) {
                                        C4806i.f11871at = Integer.parseInt(strArrSplit5[c11]);
                                    }
                                    String str28 = strArrSplit5[3];
                                    if (str28 != null && !str28.equals("")) {
                                        C4806i.f11872au = Integer.parseInt(strArrSplit5[3]);
                                    }
                                    String str29 = strArrSplit5[4];
                                    if (str29 != null && !str29.equals("")) {
                                        C4806i.f11873av = Integer.parseInt(strArrSplit5[4]);
                                    }
                                }
                            }
                            if (jSONObject.has("gpc")) {
                                String[] strArrSplit6 = jSONObject.getString("gpc").split("\\|");
                                if (strArrSplit6.length > 5) {
                                    String str30 = strArrSplit6[0];
                                    if (str30 != null && !str30.equals("")) {
                                        if (Integer.parseInt(strArrSplit6[0]) > 0) {
                                            C4806i.f11852aa = true;
                                        } else {
                                            C4806i.f11852aa = false;
                                        }
                                    }
                                    String str31 = strArrSplit6[1];
                                    if (str31 != null && !str31.equals("")) {
                                        if (Integer.parseInt(strArrSplit6[1]) > 0) {
                                            C4806i.f11853ab = true;
                                        } else {
                                            C4806i.f11853ab = false;
                                        }
                                    }
                                    String str32 = strArrSplit6[c11];
                                    if (str32 != null && !str32.equals("")) {
                                        C4806i.f11854ac = Integer.parseInt(strArrSplit6[c11]);
                                    }
                                    String str33 = strArrSplit6[3];
                                    if (str33 != null && !str33.equals("")) {
                                        C4806i.f11856ae = Integer.parseInt(strArrSplit6[3]);
                                    }
                                    String str34 = strArrSplit6[4];
                                    if (str34 != null && !str34.equals("")) {
                                        int i12 = Integer.parseInt(strArrSplit6[4]);
                                        if (i12 > 0) {
                                            long j11 = i12;
                                            C4806i.f11862ak = j11;
                                            long j12 = j11 * 60000;
                                            C4806i.f11858ag = j12;
                                            C4806i.f11863al = j12 >> c11;
                                        } else {
                                            C4806i.f11895o = false;
                                        }
                                    }
                                    String str35 = strArrSplit6[5];
                                    if (str35 != null && !str35.equals("")) {
                                        C4806i.f11865an = Integer.parseInt(strArrSplit6[5]);
                                    }
                                }
                            }
                            if (jSONObject.has("shak")) {
                                String[] strArrSplit7 = jSONObject.getString("shak").split("\\|");
                                if (strArrSplit7.length > 2) {
                                    String str36 = strArrSplit7[0];
                                    if (str36 != null && !str36.equals("")) {
                                        C4806i.f11866ao = Integer.parseInt(strArrSplit7[0]);
                                    }
                                    String str37 = strArrSplit7[1];
                                    if (str37 != null && !str37.equals("")) {
                                        C4806i.f11867ap = Integer.parseInt(strArrSplit7[1]);
                                    }
                                    String str38 = strArrSplit7[2];
                                    if (str38 != null && !str38.equals("")) {
                                        C4806i.f11868aq = Float.parseFloat(strArrSplit7[2]);
                                    }
                                }
                            }
                            if (jSONObject.has("dmx")) {
                                C4806i.f11864am = jSONObject.getInt("dmx");
                            }
                            return true;
                        }
                    } catch (Exception unused5) {
                    }
                } else {
                    if (jSONObject.has("is_check_Per")) {
                    }
                    i11 = Integer.parseInt(jSONObject.getString("ver"));
                    if (i11 <= C4806i.f11904x) {
                    }
                }
            } catch (Exception unused6) {
            }
            return false;
        }
        return false;
    }

    /* renamed from: c */
    public void m13262c() {
    }
}
