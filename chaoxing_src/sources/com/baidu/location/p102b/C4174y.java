package com.baidu.location.p102b;

import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.Build;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p103c.C4179d;
import com.baidu.location.p105e.C4186d;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4267a;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4279h;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4174y {

    /* renamed from: B */
    private int f9404B;

    /* renamed from: a */
    long f9405a = 0;

    /* renamed from: z */
    private a f9406z;

    /* renamed from: b */
    private static ArrayList<String> f9380b = new ArrayList<>();

    /* renamed from: c */
    private static ArrayList<String> f9381c = new ArrayList<>();

    /* renamed from: d */
    private static ArrayList<String> f9382d = new ArrayList<>();

    /* renamed from: e */
    private static String f9383e = C4279h.f10070a + "/yo.dat";

    /* renamed from: f */
    private static String f9384f = C4279h.f10070a + "/yoh.dat";

    /* renamed from: g */
    private static String f9385g = C4279h.f10070a + "/yom.dat";

    /* renamed from: h */
    private static String f9386h = C4279h.f10070a + "/yol.dat";

    /* renamed from: i */
    private static String f9387i = C4279h.f10070a + "/yor.dat";

    /* renamed from: j */
    private static File f9388j = null;

    /* renamed from: k */
    private static int f9389k = 8;

    /* renamed from: l */
    private static int f9390l = 8;

    /* renamed from: m */
    private static int f9391m = 16;

    /* renamed from: n */
    private static int f9392n = 2048;

    /* renamed from: o */
    private static double f9393o = 0.0d;

    /* renamed from: p */
    private static double f9394p = 0.1d;

    /* renamed from: q */
    private static double f9395q = 30.0d;

    /* renamed from: r */
    private static double f9396r = 100.0d;

    /* renamed from: s */
    private static int f9397s = 0;

    /* renamed from: t */
    private static int f9398t = 64;

    /* renamed from: u */
    private static int f9399u = 128;

    /* renamed from: v */
    private static Location f9400v = null;

    /* renamed from: w */
    private static Location f9401w = null;

    /* renamed from: x */
    private static Location f9402x = null;

    /* renamed from: y */
    private static C4250k f9403y = null;

    /* renamed from: A */
    private static C4174y f9378A = null;

    /* renamed from: C */
    private static long f9379C = 0;

    /* renamed from: com.baidu.location.b.y$a */
    public class a extends AbstractC4278g {

        /* renamed from: a */
        boolean f9407a = false;

        /* renamed from: b */
        int f9408b = 0;

        /* renamed from: c */
        int f9409c = 0;

        /* renamed from: e */
        private ArrayList<String> f9411e = new ArrayList<>();

        /* renamed from: f */
        private boolean f9412f = true;

        /* renamed from: a */
        public synchronized void m9919a() {
            ExecutorService executorServiceM9890c;
            String strM10610d;
            String strM10610d2;
            int i9;
            if (this.f9407a) {
                return;
            }
            int i10 = AbstractC4278g.f10037dZ;
            if (i10 > 4 && (i9 = this.f9409c) < i10) {
                this.f9409c = i9 + 1;
                return;
            }
            this.f9409c = 0;
            this.f9407a = true;
            this.f9408b = 0;
            try {
                ArrayList<String> arrayList = this.f9411e;
                if (arrayList == null || arrayList.size() < 1) {
                    if (this.f9411e == null) {
                        this.f9411e = new ArrayList<>();
                    }
                    this.f9408b = 0;
                    int length = 0;
                    while (true) {
                        String strM9725a = null;
                        String strM9910b = this.f9408b < 2 ? C4174y.m9910b() : null;
                        if (strM9910b == null && this.f9408b != 1 && this.f9412f) {
                            this.f9408b = 2;
                            try {
                                strM9725a = C4159j.m9725a();
                            } catch (Exception unused) {
                            }
                        } else {
                            this.f9408b = 1;
                            strM9725a = strM9910b;
                        }
                        if (strM9725a == null) {
                            break;
                        }
                        if (!strM9725a.contains("err!")) {
                            this.f9411e.add(strM9725a);
                            length += strM9725a.length();
                            if (length >= C4267a.f9938h) {
                                break;
                            }
                        }
                    }
                }
                ArrayList<String> arrayList2 = this.f9411e;
                if (arrayList2 == null || arrayList2.size() < 1) {
                    ArrayList<String> arrayList3 = this.f9411e;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    this.f9407a = false;
                    return;
                }
                if (this.f9408b != 1) {
                    executorServiceM9890c = C4172w.m9888a().m9890c();
                    if (executorServiceM9890c != null) {
                        strM10610d2 = C4280i.m10610d();
                        m10578a(executorServiceM9890c, strM10610d2);
                    } else {
                        strM10610d = C4280i.m10610d();
                        m10582e(strM10610d);
                    }
                } else {
                    executorServiceM9890c = C4172w.m9888a().m9890c();
                    if (executorServiceM9890c != null) {
                        strM10610d2 = C4275d.f10006c;
                        m10578a(executorServiceM9890c, strM10610d2);
                    } else {
                        strM10610d = C4275d.f10006c;
                        m10582e(strM10610d);
                    }
                }
            } catch (Exception unused2) {
                ArrayList<String> arrayList4 = this.f9411e;
                if (arrayList4 != null) {
                    arrayList4.clear();
                }
            }
        }

        public a() {
            this.f10042dR = new HashMap();
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) {
            if (z9 && this.f10040dP != null) {
                ArrayList<String> arrayList = this.f9411e;
                if (arrayList != null) {
                    arrayList.clear();
                }
                try {
                    JSONObject jSONObject = new JSONObject(this.f10040dP);
                    if (jSONObject.has("ison") && jSONObject.getInt("ison") == 0) {
                        this.f9412f = false;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            this.f9407a = false;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            Map<String, Object> map;
            StringBuilder sb;
            String str;
            if (this.f9408b != 1) {
                this.f10038dN = C4280i.m10610d();
            }
            this.f10039dO = 2;
            if (this.f9411e != null) {
                for (int i9 = 0; i9 < this.f9411e.size(); i9++) {
                    if (this.f9408b == 1) {
                        map = this.f10042dR;
                        sb = new StringBuilder();
                        str = "cldc[";
                    } else {
                        map = this.f10042dR;
                        sb = new StringBuilder();
                        str = "cltr[";
                    }
                    sb.append(str);
                    sb.append(i9);
                    sb.append("]");
                    map.put(sb.toString(), this.f9411e.get(i9));
                }
                this.f10042dR.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
                if (this.f9408b != 1) {
                    this.f10042dR.put("qt", "cltrg");
                }
            }
        }
    }

    /* renamed from: a */
    private static synchronized int m9899a(List<String> list, int i9) {
        if (list != null && i9 <= 256) {
            if (i9 >= 0) {
                try {
                    if (f9388j == null) {
                        File file = new File(f9383e);
                        f9388j = file;
                        if (!file.exists()) {
                            f9388j = null;
                            return -2;
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(f9388j, "rw");
                    if (randomAccessFile.length() < 1) {
                        randomAccessFile.close();
                        return -3;
                    }
                    long j9 = i9;
                    randomAccessFile.seek(j9);
                    int i10 = randomAccessFile.readInt();
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    long j10 = randomAccessFile.readLong();
                    if (m9905a(i10, i11, i12, i13, j10)) {
                        int i14 = 1;
                        if (i11 >= 1) {
                            byte[] bArr = new byte[f9392n];
                            int i15 = f9389k;
                            while (i15 > 0 && i11 > 0) {
                                randomAccessFile.seek(((((i10 + i11) - i14) % i12) * i13) + j10);
                                int i16 = randomAccessFile.readInt();
                                if (i16 > 0 && i16 < i13) {
                                    randomAccessFile.read(bArr, 0, i16);
                                    int i17 = i16 - 1;
                                    if (bArr[i17] == 0) {
                                        list.add(new String(bArr, 0, i17));
                                    }
                                }
                                i15--;
                                i11--;
                                i14 = 1;
                            }
                            randomAccessFile.seek(j9);
                            randomAccessFile.writeInt(i10);
                            randomAccessFile.writeInt(i11);
                            randomAccessFile.writeInt(i12);
                            randomAccessFile.writeInt(i13);
                            randomAccessFile.writeLong(j10);
                            randomAccessFile.close();
                            return f9389k - i15;
                        }
                    }
                    randomAccessFile.close();
                    return -4;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return -5;
                }
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static String m9910b() {
        return m9917f();
    }

    /* renamed from: d */
    public static void m9913d() {
        f9390l = 0;
        m9902a(1, false);
        m9902a(2, false);
        m9902a(3, false);
        f9390l = 8;
    }

    /* renamed from: e */
    public static String m9915e() throws IOException {
        File file = new File(f9385g);
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(20L);
                int i9 = randomAccessFile.readInt();
                if (i9 > 128) {
                    String str = "&p1=" + i9;
                    randomAccessFile.seek(20L);
                    randomAccessFile.writeInt(0);
                    randomAccessFile.close();
                    return str;
                }
                randomAccessFile.close();
            } catch (Exception unused) {
            }
        }
        File file2 = new File(f9386h);
        if (file2.exists()) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                randomAccessFile2.seek(20L);
                int i10 = randomAccessFile2.readInt();
                if (i10 > 256) {
                    String str2 = "&p2=" + i10;
                    randomAccessFile2.seek(20L);
                    randomAccessFile2.writeInt(0);
                    randomAccessFile2.close();
                    return str2;
                }
                randomAccessFile2.close();
            } catch (Exception unused2) {
            }
        }
        File file3 = new File(f9387i);
        if (file3.exists()) {
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(file3, "rw");
                randomAccessFile3.seek(20L);
                int i11 = randomAccessFile3.readInt();
                if (i11 > 512) {
                    String str3 = "&p3=" + i11;
                    randomAccessFile3.seek(20L);
                    randomAccessFile3.writeInt(0);
                    randomAccessFile3.close();
                    return str3;
                }
                randomAccessFile3.close();
            } catch (Exception unused3) {
            }
        }
        return null;
    }

    /* renamed from: f */
    private static String m9917f() throws IOException {
        String strM9901a = null;
        for (int i9 = 1; i9 < 5; i9++) {
            strM9901a = m9901a(i9);
            if (strM9901a != null) {
                return strM9901a;
            }
        }
        m9899a(f9382d, f9398t);
        try {
            if (f9382d.size() > 0) {
                String str = f9382d.get(0);
                try {
                    f9382d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                strM9901a = str;
            }
        } catch (ArrayIndexOutOfBoundsException unused2) {
        }
        if (strM9901a != null) {
            return strM9901a;
        }
        m9899a(f9382d, f9397s);
        try {
            if (f9382d.size() > 0) {
                String str2 = f9382d.get(0);
                try {
                    f9382d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused3) {
                }
                strM9901a = str2;
            }
        } catch (ArrayIndexOutOfBoundsException unused4) {
        }
        if (strM9901a != null) {
            return strM9901a;
        }
        m9899a(f9382d, f9399u);
        try {
            if (f9382d.size() <= 0) {
                return strM9901a;
            }
            String str3 = f9382d.get(0);
            try {
                f9382d.remove(0);
            } catch (ArrayIndexOutOfBoundsException unused5) {
            }
            return str3;
        } catch (ArrayIndexOutOfBoundsException unused6) {
            return strM9901a;
        }
    }

    /* renamed from: c */
    public void m9918c() {
        if (C4242f.m10413a().m10460m() && !C4280i.m10604b()) {
            this.f9406z.m9919a();
        }
    }

    /* renamed from: a */
    public static synchronized C4174y m9900a() {
        try {
            if (f9378A == null) {
                f9378A = new C4174y();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9378A;
    }

    /* renamed from: b */
    private static void m9911b(String str) {
        m9916e(str);
    }

    /* renamed from: c */
    private static void m9912c(String str) {
        m9916e(str);
    }

    /* renamed from: d */
    private static void m9914d(String str) throws IOException {
        try {
            File file = new File(str);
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
            randomAccessFile.writeInt(32);
            randomAccessFile.writeInt(2048);
            randomAccessFile.writeInt(BmLocated.HALF_LEFT_TOP);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    private static synchronized void m9916e(String str) {
        ArrayList<String> arrayList;
        try {
            if (str.contains("err!")) {
                return;
            }
            int i9 = C4280i.f10169p;
            if (i9 == 1) {
                arrayList = f9380b;
            } else if (i9 == 2) {
                arrayList = f9381c;
            } else if (i9 != 3) {
                return;
            } else {
                arrayList = f9382d;
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() <= f9391m) {
                arrayList.add(str);
            }
            if (arrayList.size() >= f9391m) {
                m9902a(i9, false);
            }
            while (arrayList.size() > f9391m) {
                arrayList.remove(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private C4174y() {
        String strM10622i;
        this.f9406z = null;
        this.f9404B = 0;
        this.f9406z = new a();
        this.f9404B = 0;
        if (Build.VERSION.SDK_INT > 28 && (strM10622i = C4280i.m10622i()) != null) {
            f9383e = strM10622i + "/yo2.dat";
            f9384f = strM10622i + "/yoh2.dat";
            f9385g = strM10622i + "/yom2.dat";
            f9386h = strM10622i + "/yol2.dat";
            f9387i = strM10622i + "/yor2.dat";
        }
    }

    /* renamed from: a */
    private static String m9901a(int i9) throws IOException {
        String str;
        ArrayList<String> arrayList;
        String str2 = null;
        if (i9 == 1) {
            str = f9384f;
            arrayList = f9380b;
        } else if (i9 == 2) {
            str = f9385g;
            arrayList = f9381c;
        } else {
            if (i9 == 3) {
                str = f9386h;
            } else {
                if (i9 != 4) {
                    return null;
                }
                str = f9387i;
            }
            arrayList = f9382d;
        }
        if (arrayList == null) {
            return null;
        }
        if (arrayList.size() < 1) {
            m9909a(str, arrayList);
        }
        synchronized (C4174y.class) {
            int size = arrayList.size();
            if (size > 0) {
                int i10 = size - 1;
                try {
                    String str3 = arrayList.get(i10);
                    try {
                        arrayList.remove(i10);
                    } catch (Exception unused) {
                    }
                    str2 = str3;
                } catch (Exception unused2) {
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0 A[EDGE_INSN: B:51:0x00d0->B:42:0x00d0 BREAK  A[LOOP:0: B:28:0x005d->B:40:0x00cc], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m9902a(int i9, boolean z9) throws IOException {
        String str;
        ArrayList<String> arrayList;
        File file;
        int size;
        int i10;
        try {
            if (i9 == 1) {
                str = f9384f;
                if (z9) {
                    return;
                }
            } else {
                if (i9 == 2) {
                    str = f9385g;
                    if (z9) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        m9914d(str);
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    int i14 = randomAccessFile.readInt();
                    int i15 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        i10 = 0;
                        if (size <= f9390l) {
                            break;
                        }
                        if (z9) {
                            i15++;
                        }
                        if (i13 >= i11) {
                            if (!z9) {
                                i10 = 1;
                                break;
                            }
                            randomAccessFile.seek((i14 * i12) + 128);
                            byte[] bytes = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes.length);
                            randomAccessFile.write(bytes, 0, bytes.length);
                            arrayList.remove(0);
                            int i16 = i14 + 1;
                            if (i16 <= i13) {
                                i10 = i16;
                            }
                            i14 = i10;
                        } else {
                            randomAccessFile.seek((i12 * i13) + 128);
                            byte[] bytes2 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes2.length);
                            randomAccessFile.write(bytes2, 0, bytes2.length);
                            arrayList.remove(0);
                            i13++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i13);
                    randomAccessFile.writeInt(i14);
                    randomAccessFile.writeInt(i15);
                    randomAccessFile.close();
                    if (i10 == 0 || i9 >= 4) {
                        return;
                    }
                    m9902a(i9 + 1, true);
                    return;
                }
                if (i9 == 3) {
                    str = f9386h;
                    if (z9) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                    }
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    randomAccessFile2.seek(4L);
                    int i112 = randomAccessFile2.readInt();
                    int i122 = randomAccessFile2.readInt();
                    int i132 = randomAccessFile2.readInt();
                    int i142 = randomAccessFile2.readInt();
                    int i152 = randomAccessFile2.readInt();
                    size = arrayList.size();
                    while (true) {
                        i10 = 0;
                        if (size <= f9390l) {
                        }
                        size--;
                    }
                    randomAccessFile2.seek(12L);
                    randomAccessFile2.writeInt(i132);
                    randomAccessFile2.writeInt(i142);
                    randomAccessFile2.writeInt(i152);
                    randomAccessFile2.close();
                    if (i10 == 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (i9 != 4) {
                    return;
                }
                str = f9387i;
                if (!z9) {
                    return;
                }
                arrayList = f9382d;
                file = new File(str);
                if (!file.exists()) {
                }
                RandomAccessFile randomAccessFile22 = new RandomAccessFile(file, "rw");
                randomAccessFile22.seek(4L);
                int i1122 = randomAccessFile22.readInt();
                int i1222 = randomAccessFile22.readInt();
                int i1322 = randomAccessFile22.readInt();
                int i1422 = randomAccessFile22.readInt();
                int i1522 = randomAccessFile22.readInt();
                size = arrayList.size();
                while (true) {
                    i10 = 0;
                    if (size <= f9390l) {
                    }
                    size--;
                }
                randomAccessFile22.seek(12L);
                randomAccessFile22.writeInt(i1322);
                randomAccessFile22.writeInt(i1422);
                randomAccessFile22.writeInt(i1522);
                randomAccessFile22.close();
                if (i10 == 0) {
                }
                arrayList = f9381c;
                file = new File(str);
                if (!file.exists()) {
                }
                RandomAccessFile randomAccessFile222 = new RandomAccessFile(file, "rw");
                randomAccessFile222.seek(4L);
                int i11222 = randomAccessFile222.readInt();
                int i12222 = randomAccessFile222.readInt();
                int i13222 = randomAccessFile222.readInt();
                int i14222 = randomAccessFile222.readInt();
                int i15222 = randomAccessFile222.readInt();
                size = arrayList.size();
                while (true) {
                    i10 = 0;
                    if (size <= f9390l) {
                    }
                    size--;
                }
                randomAccessFile222.seek(12L);
                randomAccessFile222.writeInt(i13222);
                randomAccessFile222.writeInt(i14222);
                randomAccessFile222.writeInt(i15222);
                randomAccessFile222.close();
                if (i10 == 0) {
                }
            }
            RandomAccessFile randomAccessFile2222 = new RandomAccessFile(file, "rw");
            randomAccessFile2222.seek(4L);
            int i112222 = randomAccessFile2222.readInt();
            int i122222 = randomAccessFile2222.readInt();
            int i132222 = randomAccessFile2222.readInt();
            int i142222 = randomAccessFile2222.readInt();
            int i152222 = randomAccessFile2222.readInt();
            size = arrayList.size();
            while (true) {
                i10 = 0;
                if (size <= f9390l) {
                }
                size--;
            }
            randomAccessFile2222.seek(12L);
            randomAccessFile2222.writeInt(i132222);
            randomAccessFile2222.writeInt(i142222);
            randomAccessFile2222.writeInt(i152222);
            randomAccessFile2222.close();
            if (i10 == 0) {
            }
        } catch (Exception unused) {
            return;
        }
        arrayList = f9380b;
        file = new File(str);
        if (!file.exists()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c5  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9903a(C4191a c4191a, C4250k c4250k, Location location, String str, String str2) {
        C4191a c4191a2;
        C4250k c4250k2;
        BDLocation bDLocationM10144a;
        String string;
        StringBuilder sb;
        C4250k c4250k3;
        String str3;
        String strEncode;
        StringBuilder sb2;
        String str4;
        String strEncode2;
        String strEncode3;
        if (!C4179d.m9964a().f9459a) {
            return;
        }
        if ((C4280i.f10174u == 3 && !m9907a(location, c4250k) && !m9908a(location, false)) || c4191a == null || c4191a.m10204c()) {
            return;
        }
        if (C4280i.m10596a(ServiceC4190f.getServiceContext())) {
            c4191a2 = c4191a;
            bDLocationM10144a = C4186d.m10135a().m10144a(c4191a2, c4250k, null, C4186d.b.IS_MIX_MODE, C4186d.a.NO_NEED_TO_LOG);
            c4250k2 = c4250k;
        } else {
            c4191a2 = c4191a;
            c4250k2 = c4250k;
            bDLocationM10144a = C4186d.m10135a().m10144a(c4191a2, c4250k2, null, C4186d.b.IS_NOT_MIX_MODE, C4186d.a.NO_NEED_TO_LOG);
        }
        if (bDLocationM10144a == null || bDLocationM10144a.getLocType() == 67) {
            string = str + String.format(Locale.CHINA, "&ofl=%s|0", "1");
        } else {
            String networkLocationType = bDLocationM10144a.getNetworkLocationType() != null ? bDLocationM10144a.getNetworkLocationType() : null;
            string = str + String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf((networkLocationType == null || !networkLocationType.equals("cl")) ? (networkLocationType == null || !networkLocationType.equals("wf")) ? 0 : 2 : 1), Double.valueOf(bDLocationM10144a.getLongitude()), Double.valueOf(bDLocationM10144a.getLatitude()), Integer.valueOf((int) bDLocationM10144a.getRadius()));
        }
        if (c4191a2.m10201a()) {
            c4250k3 = m9907a(location, c4250k2) ? c4250k2 : null;
            String str5 = C4280i.m10589a(c4191a2, c4250k3, location, string, 1) + str2;
            if (str5 != null) {
                if (Build.VERSION.SDK_INT > 28) {
                    strEncode3 = Jni.encodeTp4(str5);
                } else {
                    String strEncodeTp4 = Jni.encodeTp4(str5);
                    strEncode3 = (strEncodeTp4 == null || strEncodeTp4.length() >= 1000) ? Jni.encode(str5) : strEncodeTp4;
                }
                m9904a(strEncode3);
                f9401w = location;
                f9400v = location;
                if (c4250k3 != null) {
                    f9403y = c4250k3;
                    return;
                }
                return;
            }
            return;
        }
        if (c4250k2 != null && c4250k2.m10506c() && m9907a(location, c4250k2)) {
            if (!m9906a(location) && !C4242f.m10413a().m10452e()) {
                sb2 = new StringBuilder();
                sb2.append("&cfr=1");
            } else {
                if (m9906a(location) || !C4242f.m10413a().m10452e()) {
                    if (C4242f.m10413a().m10452e()) {
                        string = "&cfr=2" + string;
                    }
                    str4 = C4280i.m10589a(c4191a2, c4250k2, location, string, 2) + str2;
                    if (str4 == null) {
                        if (Build.VERSION.SDK_INT > 28) {
                            strEncode2 = Jni.encodeTp4(str4);
                        } else {
                            String strEncodeTp42 = Jni.encodeTp4(str4);
                            strEncode2 = (strEncodeTp42 == null || strEncodeTp42.length() >= 1000) ? Jni.encode(str4) : strEncodeTp42;
                        }
                        m9911b(strEncode2);
                        f9402x = location;
                        f9400v = location;
                        f9403y = c4250k2;
                        return;
                    }
                    return;
                }
                sb2 = new StringBuilder();
                sb2.append("&cfr=3");
            }
            sb2.append(string);
            string = sb2.toString();
            str4 = C4280i.m10589a(c4191a2, c4250k2, location, string, 2) + str2;
            if (str4 == null) {
            }
        } else {
            if (!m9906a(location) && !C4242f.m10413a().m10452e()) {
                sb = new StringBuilder();
                sb.append("&cfr=1");
            } else {
                if (m9906a(location) || !C4242f.m10413a().m10452e()) {
                    if (C4242f.m10413a().m10452e()) {
                        string = "&cfr=2" + string;
                    }
                    c4250k3 = m9907a(location, c4250k2) ? c4250k2 : null;
                    str3 = C4280i.m10589a(c4191a2, c4250k3, location, string, 3) + str2;
                    if (str3 == null) {
                        if (Build.VERSION.SDK_INT > 28) {
                            strEncode = Jni.encodeTp4(str3);
                        } else {
                            String strEncodeTp43 = Jni.encodeTp4(str3);
                            strEncode = (strEncodeTp43 == null || strEncodeTp43.length() >= 1000) ? Jni.encode(str3) : strEncodeTp43;
                        }
                        m9912c(strEncode);
                        f9400v = location;
                        if (c4250k3 != null) {
                            f9403y = c4250k3;
                            return;
                        }
                        return;
                    }
                    return;
                }
                sb = new StringBuilder();
                sb.append("&cfr=3");
            }
            sb.append(string);
            string = sb.toString();
            if (m9907a(location, c4250k2)) {
            }
            str3 = C4280i.m10589a(c4191a2, c4250k3, location, string, 3) + str2;
            if (str3 == null) {
            }
        }
    }

    /* renamed from: a */
    private static void m9904a(String str) {
        m9916e(str);
    }

    /* renamed from: a */
    private static boolean m9905a(int i9, int i10, int i11, int i12, long j9) {
        return i9 >= 0 && i9 < i11 && i10 >= 0 && i10 <= i11 && i11 >= 0 && i11 <= 1024 && i12 >= 128 && i12 <= 1024;
    }

    /* renamed from: a */
    private static boolean m9906a(Location location) {
        if (location == null) {
            return false;
        }
        Location location2 = f9401w;
        if (location2 == null || f9400v == null) {
            f9401w = location;
            return true;
        }
        double dDistanceTo = location.distanceTo(location2);
        return ((double) location.distanceTo(f9400v)) > (((((double) C4280i.f10090S) * dDistanceTo) * dDistanceTo) + (((double) C4280i.f10091T) * dDistanceTo)) + ((double) C4280i.f10092U);
    }

    /* renamed from: a */
    private static boolean m9907a(Location location, C4250k c4250k) {
        List<ScanResult> list;
        boolean z9 = false;
        if (location != null && c4250k != null && (list = c4250k.f9912a) != null && !list.isEmpty()) {
            if (c4250k.m10503a(f9403y)) {
                return false;
            }
            z9 = true;
            if (f9402x == null) {
                f9402x = location;
            }
        }
        return z9;
    }

    /* renamed from: a */
    public static boolean m9908a(Location location, boolean z9) {
        return C4238d.m10348a(f9400v, location, z9);
    }

    /* renamed from: a */
    private static boolean m9909a(String str, List<String> list) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(8L);
            int i9 = randomAccessFile.readInt();
            int i10 = randomAccessFile.readInt();
            int i11 = randomAccessFile.readInt();
            byte[] bArr = new byte[f9392n];
            int i12 = f9390l + 1;
            boolean z9 = false;
            while (i12 > 0 && i10 > 0) {
                if (i10 < i11) {
                    i11 = 0;
                }
                try {
                    randomAccessFile.seek(((i10 - 1) * i9) + 128);
                    int i13 = randomAccessFile.readInt();
                    if (i13 > 0 && i13 < i9) {
                        randomAccessFile.read(bArr, 0, i13);
                        int i14 = i13 - 1;
                        if (bArr[i14] == 0) {
                            list.add(0, new String(bArr, 0, i14));
                            z9 = true;
                        }
                    }
                    i12--;
                    i10--;
                } catch (Exception unused) {
                    return z9;
                }
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i10);
            randomAccessFile.writeInt(i11);
            randomAccessFile.close();
            return z9;
        } catch (Exception unused2) {
            return false;
        }
    }
}
