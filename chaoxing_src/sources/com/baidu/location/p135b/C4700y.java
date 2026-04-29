package com.baidu.location.p135b;

import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.Build;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p136c.C4705d;
import com.baidu.location.p138e.C4712d;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4793a;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4805h;
import com.baidu.location.p143h.C4806i;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.android.material.timepicker.TimeModel;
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
public class C4700y {

    /* renamed from: B */
    private int f11131B;

    /* renamed from: a */
    long f11132a = 0;

    /* renamed from: z */
    private a f11133z;

    /* renamed from: b */
    private static ArrayList<String> f11107b = new ArrayList<>();

    /* renamed from: c */
    private static ArrayList<String> f11108c = new ArrayList<>();

    /* renamed from: d */
    private static ArrayList<String> f11109d = new ArrayList<>();

    /* renamed from: e */
    private static String f11110e = C4805h.f11797a + "/yo.dat";

    /* renamed from: f */
    private static String f11111f = C4805h.f11797a + "/yoh.dat";

    /* renamed from: g */
    private static String f11112g = C4805h.f11797a + "/yom.dat";

    /* renamed from: h */
    private static String f11113h = C4805h.f11797a + "/yol.dat";

    /* renamed from: i */
    private static String f11114i = C4805h.f11797a + "/yor.dat";

    /* renamed from: j */
    private static File f11115j = null;

    /* renamed from: k */
    private static int f11116k = 8;

    /* renamed from: l */
    private static int f11117l = 8;

    /* renamed from: m */
    private static int f11118m = 16;

    /* renamed from: n */
    private static int f11119n = 2048;

    /* renamed from: o */
    private static double f11120o = 0.0d;

    /* renamed from: p */
    private static double f11121p = 0.1d;

    /* renamed from: q */
    private static double f11122q = 30.0d;

    /* renamed from: r */
    private static double f11123r = 100.0d;

    /* renamed from: s */
    private static int f11124s = 0;

    /* renamed from: t */
    private static int f11125t = 64;

    /* renamed from: u */
    private static int f11126u = 128;

    /* renamed from: v */
    private static Location f11127v = null;

    /* renamed from: w */
    private static Location f11128w = null;

    /* renamed from: x */
    private static Location f11129x = null;

    /* renamed from: y */
    private static C4776k f11130y = null;

    /* renamed from: A */
    private static C4700y f11105A = null;

    /* renamed from: C */
    private static long f11106C = 0;

    /* renamed from: com.baidu.location.b.y$a */
    public class a extends AbstractC4804g {

        /* renamed from: a */
        boolean f11134a = false;

        /* renamed from: b */
        int f11135b = 0;

        /* renamed from: c */
        int f11136c = 0;

        /* renamed from: e */
        private ArrayList<String> f11138e = new ArrayList<>();

        /* renamed from: f */
        private boolean f11139f = true;

        /* renamed from: a */
        public synchronized void m13200a() {
            ExecutorService executorServiceM13171c;
            String strM13891d;
            String strM13891d2;
            int i11;
            if (this.f11134a) {
                return;
            }
            int i12 = AbstractC4804g.f11764dZ;
            if (i12 > 4 && (i11 = this.f11136c) < i12) {
                this.f11136c = i11 + 1;
                return;
            }
            this.f11136c = 0;
            this.f11134a = true;
            this.f11135b = 0;
            try {
                ArrayList<String> arrayList = this.f11138e;
                if (arrayList == null || arrayList.size() < 1) {
                    if (this.f11138e == null) {
                        this.f11138e = new ArrayList<>();
                    }
                    this.f11135b = 0;
                    int length = 0;
                    while (true) {
                        String strM13006a = null;
                        String strM13191b = this.f11135b < 2 ? C4700y.m13191b() : null;
                        if (strM13191b == null && this.f11135b != 1 && this.f11139f) {
                            this.f11135b = 2;
                            try {
                                strM13006a = C4685j.m13006a();
                            } catch (Exception unused) {
                            }
                        } else {
                            this.f11135b = 1;
                            strM13006a = strM13191b;
                        }
                        if (strM13006a == null) {
                            break;
                        }
                        if (!strM13006a.contains("err!")) {
                            this.f11138e.add(strM13006a);
                            length += strM13006a.length();
                            if (length >= C4793a.f11665h) {
                                break;
                            }
                        }
                    }
                }
                ArrayList<String> arrayList2 = this.f11138e;
                if (arrayList2 == null || arrayList2.size() < 1) {
                    ArrayList<String> arrayList3 = this.f11138e;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    this.f11134a = false;
                    return;
                }
                if (this.f11135b != 1) {
                    executorServiceM13171c = C4698w.m13169a().m13171c();
                    if (executorServiceM13171c != null) {
                        strM13891d2 = C4806i.m13891d();
                        m13859a(executorServiceM13171c, strM13891d2);
                    } else {
                        strM13891d = C4806i.m13891d();
                        m13863e(strM13891d);
                    }
                } else {
                    executorServiceM13171c = C4698w.m13169a().m13171c();
                    if (executorServiceM13171c != null) {
                        strM13891d2 = C4801d.f11733c;
                        m13859a(executorServiceM13171c, strM13891d2);
                    } else {
                        strM13891d = C4801d.f11733c;
                        m13863e(strM13891d);
                    }
                }
            } catch (Exception unused2) {
                ArrayList<String> arrayList4 = this.f11138e;
                if (arrayList4 != null) {
                    arrayList4.clear();
                }
            }
        }

        public a() {
            this.f11769dR = new HashMap();
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            if (z11 && this.f11767dP != null) {
                ArrayList<String> arrayList = this.f11138e;
                if (arrayList != null) {
                    arrayList.clear();
                }
                try {
                    JSONObject jSONObject = new JSONObject(this.f11767dP);
                    if (jSONObject.has("ison") && jSONObject.getInt("ison") == 0) {
                        this.f11139f = false;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            this.f11134a = false;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            Map<String, Object> map;
            StringBuilder sb2;
            String str;
            if (this.f11135b != 1) {
                this.f11765dN = C4806i.m13891d();
            }
            this.f11766dO = 2;
            if (this.f11138e != null) {
                for (int i11 = 0; i11 < this.f11138e.size(); i11++) {
                    if (this.f11135b == 1) {
                        map = this.f11769dR;
                        sb2 = new StringBuilder();
                        str = "cldc[";
                    } else {
                        map = this.f11769dR;
                        sb2 = new StringBuilder();
                        str = "cltr[";
                    }
                    sb2.append(str);
                    sb2.append(i11);
                    sb2.append("]");
                    map.put(sb2.toString(), this.f11138e.get(i11));
                }
                this.f11769dR.put("trtm", String.format(Locale.CHINA, TimeModel.NUMBER_FORMAT, Long.valueOf(System.currentTimeMillis())));
                if (this.f11135b != 1) {
                    this.f11769dR.put("qt", "cltrg");
                }
            }
        }
    }

    /* renamed from: a */
    private static synchronized int m13180a(List<String> list, int i11) {
        if (list != null && i11 <= 256) {
            if (i11 >= 0) {
                try {
                    if (f11115j == null) {
                        File file = new File(f11110e);
                        f11115j = file;
                        if (!file.exists()) {
                            f11115j = null;
                            return -2;
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(f11115j, "rw");
                    if (randomAccessFile.length() < 1) {
                        randomAccessFile.close();
                        return -3;
                    }
                    long j11 = i11;
                    randomAccessFile.seek(j11);
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    int i14 = randomAccessFile.readInt();
                    int i15 = randomAccessFile.readInt();
                    long j12 = randomAccessFile.readLong();
                    if (m13186a(i12, i13, i14, i15, j12)) {
                        int i16 = 1;
                        if (i13 >= 1) {
                            byte[] bArr = new byte[f11119n];
                            int i17 = f11116k;
                            while (i17 > 0 && i13 > 0) {
                                randomAccessFile.seek(((((i12 + i13) - i16) % i14) * i15) + j12);
                                int i18 = randomAccessFile.readInt();
                                if (i18 > 0 && i18 < i15) {
                                    randomAccessFile.read(bArr, 0, i18);
                                    int i19 = i18 - 1;
                                    if (bArr[i19] == 0) {
                                        list.add(new String(bArr, 0, i19));
                                    }
                                }
                                i17--;
                                i13--;
                                i16 = 1;
                            }
                            randomAccessFile.seek(j11);
                            randomAccessFile.writeInt(i12);
                            randomAccessFile.writeInt(i13);
                            randomAccessFile.writeInt(i14);
                            randomAccessFile.writeInt(i15);
                            randomAccessFile.writeLong(j12);
                            randomAccessFile.close();
                            return f11116k - i17;
                        }
                    }
                    randomAccessFile.close();
                    return -4;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return -5;
                }
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static String m13191b() {
        return m13198f();
    }

    /* renamed from: d */
    public static void m13194d() {
        f11117l = 0;
        m13183a(1, false);
        m13183a(2, false);
        m13183a(3, false);
        f11117l = 8;
    }

    /* renamed from: e */
    public static String m13196e() throws IOException {
        File file = new File(f11112g);
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(20L);
                int i11 = randomAccessFile.readInt();
                if (i11 > 128) {
                    String str = "&p1=" + i11;
                    randomAccessFile.seek(20L);
                    randomAccessFile.writeInt(0);
                    randomAccessFile.close();
                    return str;
                }
                randomAccessFile.close();
            } catch (Exception unused) {
            }
        }
        File file2 = new File(f11113h);
        if (file2.exists()) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                randomAccessFile2.seek(20L);
                int i12 = randomAccessFile2.readInt();
                if (i12 > 256) {
                    String str2 = "&p2=" + i12;
                    randomAccessFile2.seek(20L);
                    randomAccessFile2.writeInt(0);
                    randomAccessFile2.close();
                    return str2;
                }
                randomAccessFile2.close();
            } catch (Exception unused2) {
            }
        }
        File file3 = new File(f11114i);
        if (file3.exists()) {
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(file3, "rw");
                randomAccessFile3.seek(20L);
                int i13 = randomAccessFile3.readInt();
                if (i13 > 512) {
                    String str3 = "&p3=" + i13;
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
    private static String m13198f() throws IOException {
        String strM13182a = null;
        for (int i11 = 1; i11 < 5; i11++) {
            strM13182a = m13182a(i11);
            if (strM13182a != null) {
                return strM13182a;
            }
        }
        m13180a(f11109d, f11125t);
        try {
            if (f11109d.size() > 0) {
                String str = f11109d.get(0);
                try {
                    f11109d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                strM13182a = str;
            }
        } catch (ArrayIndexOutOfBoundsException unused2) {
        }
        if (strM13182a != null) {
            return strM13182a;
        }
        m13180a(f11109d, f11124s);
        try {
            if (f11109d.size() > 0) {
                String str2 = f11109d.get(0);
                try {
                    f11109d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused3) {
                }
                strM13182a = str2;
            }
        } catch (ArrayIndexOutOfBoundsException unused4) {
        }
        if (strM13182a != null) {
            return strM13182a;
        }
        m13180a(f11109d, f11126u);
        try {
            if (f11109d.size() <= 0) {
                return strM13182a;
            }
            String str3 = f11109d.get(0);
            try {
                f11109d.remove(0);
            } catch (ArrayIndexOutOfBoundsException unused5) {
            }
            return str3;
        } catch (ArrayIndexOutOfBoundsException unused6) {
            return strM13182a;
        }
    }

    /* renamed from: c */
    public void m13199c() {
        if (C4768f.m13694a().m13741m() && !C4806i.m13885b()) {
            this.f11133z.m13200a();
        }
    }

    /* renamed from: a */
    public static synchronized C4700y m13181a() {
        try {
            if (f11105A == null) {
                f11105A = new C4700y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11105A;
    }

    /* renamed from: b */
    private static void m13192b(String str) {
        m13197e(str);
    }

    /* renamed from: c */
    private static void m13193c(String str) {
        m13197e(str);
    }

    /* renamed from: d */
    private static void m13195d(String str) throws IOException {
        try {
            File file = new File(str);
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
    private static synchronized void m13197e(String str) {
        ArrayList<String> arrayList;
        try {
            if (str.contains("err!")) {
                return;
            }
            int i11 = C4806i.f11896p;
            if (i11 == 1) {
                arrayList = f11107b;
            } else if (i11 == 2) {
                arrayList = f11108c;
            } else if (i11 != 3) {
                return;
            } else {
                arrayList = f11109d;
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() <= f11118m) {
                arrayList.add(str);
            }
            if (arrayList.size() >= f11118m) {
                m13183a(i11, false);
            }
            while (arrayList.size() > f11118m) {
                arrayList.remove(0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private C4700y() {
        String strM13903i;
        this.f11133z = null;
        this.f11131B = 0;
        this.f11133z = new a();
        this.f11131B = 0;
        if (Build.VERSION.SDK_INT > 28 && (strM13903i = C4806i.m13903i()) != null) {
            f11110e = strM13903i + "/yo2.dat";
            f11111f = strM13903i + "/yoh2.dat";
            f11112g = strM13903i + "/yom2.dat";
            f11113h = strM13903i + "/yol2.dat";
            f11114i = strM13903i + "/yor2.dat";
        }
    }

    /* renamed from: a */
    private static String m13182a(int i11) throws IOException {
        String str;
        ArrayList<String> arrayList;
        String str2 = null;
        if (i11 == 1) {
            str = f11111f;
            arrayList = f11107b;
        } else if (i11 == 2) {
            str = f11112g;
            arrayList = f11108c;
        } else {
            if (i11 == 3) {
                str = f11113h;
            } else {
                if (i11 != 4) {
                    return null;
                }
                str = f11114i;
            }
            arrayList = f11109d;
        }
        if (arrayList == null) {
            return null;
        }
        if (arrayList.size() < 1) {
            m13190a(str, arrayList);
        }
        synchronized (C4700y.class) {
            int size = arrayList.size();
            if (size > 0) {
                int i12 = size - 1;
                try {
                    String str3 = arrayList.get(i12);
                    try {
                        arrayList.remove(i12);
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
    private static void m13183a(int i11, boolean z11) throws IOException {
        String str;
        ArrayList<String> arrayList;
        File file;
        int size;
        int i12;
        try {
            if (i11 == 1) {
                str = f11111f;
                if (z11) {
                    return;
                }
            } else {
                if (i11 == 2) {
                    str = f11112g;
                    if (z11) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        m13195d(str);
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    int i13 = randomAccessFile.readInt();
                    int i14 = randomAccessFile.readInt();
                    int i15 = randomAccessFile.readInt();
                    int i16 = randomAccessFile.readInt();
                    int i17 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        i12 = 0;
                        if (size <= f11117l) {
                            break;
                        }
                        if (z11) {
                            i17++;
                        }
                        if (i15 >= i13) {
                            if (!z11) {
                                i12 = 1;
                                break;
                            }
                            randomAccessFile.seek((i16 * i14) + 128);
                            byte[] bytes = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes.length);
                            randomAccessFile.write(bytes, 0, bytes.length);
                            arrayList.remove(0);
                            int i18 = i16 + 1;
                            if (i18 <= i15) {
                                i12 = i18;
                            }
                            i16 = i12;
                        } else {
                            randomAccessFile.seek((i14 * i15) + 128);
                            byte[] bytes2 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes2.length);
                            randomAccessFile.write(bytes2, 0, bytes2.length);
                            arrayList.remove(0);
                            i15++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i15);
                    randomAccessFile.writeInt(i16);
                    randomAccessFile.writeInt(i17);
                    randomAccessFile.close();
                    if (i12 == 0 || i11 >= 4) {
                        return;
                    }
                    m13183a(i11 + 1, true);
                    return;
                }
                if (i11 == 3) {
                    str = f11113h;
                    if (z11) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                    }
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    randomAccessFile2.seek(4L);
                    int i132 = randomAccessFile2.readInt();
                    int i142 = randomAccessFile2.readInt();
                    int i152 = randomAccessFile2.readInt();
                    int i162 = randomAccessFile2.readInt();
                    int i172 = randomAccessFile2.readInt();
                    size = arrayList.size();
                    while (true) {
                        i12 = 0;
                        if (size <= f11117l) {
                        }
                        size--;
                    }
                    randomAccessFile2.seek(12L);
                    randomAccessFile2.writeInt(i152);
                    randomAccessFile2.writeInt(i162);
                    randomAccessFile2.writeInt(i172);
                    randomAccessFile2.close();
                    if (i12 == 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (i11 != 4) {
                    return;
                }
                str = f11114i;
                if (!z11) {
                    return;
                }
                arrayList = f11109d;
                file = new File(str);
                if (!file.exists()) {
                }
                RandomAccessFile randomAccessFile22 = new RandomAccessFile(file, "rw");
                randomAccessFile22.seek(4L);
                int i1322 = randomAccessFile22.readInt();
                int i1422 = randomAccessFile22.readInt();
                int i1522 = randomAccessFile22.readInt();
                int i1622 = randomAccessFile22.readInt();
                int i1722 = randomAccessFile22.readInt();
                size = arrayList.size();
                while (true) {
                    i12 = 0;
                    if (size <= f11117l) {
                    }
                    size--;
                }
                randomAccessFile22.seek(12L);
                randomAccessFile22.writeInt(i1522);
                randomAccessFile22.writeInt(i1622);
                randomAccessFile22.writeInt(i1722);
                randomAccessFile22.close();
                if (i12 == 0) {
                }
                arrayList = f11108c;
                file = new File(str);
                if (!file.exists()) {
                }
                RandomAccessFile randomAccessFile222 = new RandomAccessFile(file, "rw");
                randomAccessFile222.seek(4L);
                int i13222 = randomAccessFile222.readInt();
                int i14222 = randomAccessFile222.readInt();
                int i15222 = randomAccessFile222.readInt();
                int i16222 = randomAccessFile222.readInt();
                int i17222 = randomAccessFile222.readInt();
                size = arrayList.size();
                while (true) {
                    i12 = 0;
                    if (size <= f11117l) {
                    }
                    size--;
                }
                randomAccessFile222.seek(12L);
                randomAccessFile222.writeInt(i15222);
                randomAccessFile222.writeInt(i16222);
                randomAccessFile222.writeInt(i17222);
                randomAccessFile222.close();
                if (i12 == 0) {
                }
            }
            RandomAccessFile randomAccessFile2222 = new RandomAccessFile(file, "rw");
            randomAccessFile2222.seek(4L);
            int i132222 = randomAccessFile2222.readInt();
            int i142222 = randomAccessFile2222.readInt();
            int i152222 = randomAccessFile2222.readInt();
            int i162222 = randomAccessFile2222.readInt();
            int i172222 = randomAccessFile2222.readInt();
            size = arrayList.size();
            while (true) {
                i12 = 0;
                if (size <= f11117l) {
                }
                size--;
            }
            randomAccessFile2222.seek(12L);
            randomAccessFile2222.writeInt(i152222);
            randomAccessFile2222.writeInt(i162222);
            randomAccessFile2222.writeInt(i172222);
            randomAccessFile2222.close();
            if (i12 == 0) {
            }
        } catch (Exception unused) {
            return;
        }
        arrayList = f11107b;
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
    public static void m13184a(C4717a c4717a, C4776k c4776k, Location location, String str, String str2) {
        C4717a c4717a2;
        C4776k c4776k2;
        BDLocation bDLocationM13425a;
        String string;
        StringBuilder sb2;
        C4776k c4776k3;
        String str3;
        String strEncode;
        StringBuilder sb3;
        String str4;
        String strEncode2;
        String strEncode3;
        if (!C4705d.m13245a().f11186a) {
            return;
        }
        if ((C4806i.f11901u == 3 && !m13188a(location, c4776k) && !m13189a(location, false)) || c4717a == null || c4717a.m13485c()) {
            return;
        }
        if (C4806i.m13877a(ServiceC4716f.getServiceContext())) {
            c4717a2 = c4717a;
            bDLocationM13425a = C4712d.m13416a().m13425a(c4717a2, c4776k, null, C4712d.b.IS_MIX_MODE, C4712d.a.NO_NEED_TO_LOG);
            c4776k2 = c4776k;
        } else {
            c4717a2 = c4717a;
            c4776k2 = c4776k;
            bDLocationM13425a = C4712d.m13416a().m13425a(c4717a2, c4776k2, null, C4712d.b.IS_NOT_MIX_MODE, C4712d.a.NO_NEED_TO_LOG);
        }
        if (bDLocationM13425a == null || bDLocationM13425a.getLocType() == 67) {
            string = str + String.format(Locale.CHINA, "&ofl=%s|0", "1");
        } else {
            String networkLocationType = bDLocationM13425a.getNetworkLocationType() != null ? bDLocationM13425a.getNetworkLocationType() : null;
            string = str + String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf((networkLocationType == null || !networkLocationType.equals("cl")) ? (networkLocationType == null || !networkLocationType.equals("wf")) ? 0 : 2 : 1), Double.valueOf(bDLocationM13425a.getLongitude()), Double.valueOf(bDLocationM13425a.getLatitude()), Integer.valueOf((int) bDLocationM13425a.getRadius()));
        }
        if (c4717a2.m13482a()) {
            c4776k3 = m13188a(location, c4776k2) ? c4776k2 : null;
            String str5 = C4806i.m13870a(c4717a2, c4776k3, location, string, 1) + str2;
            if (str5 != null) {
                if (Build.VERSION.SDK_INT > 28) {
                    strEncode3 = Jni.encodeTp4(str5);
                } else {
                    String strEncodeTp4 = Jni.encodeTp4(str5);
                    strEncode3 = (strEncodeTp4 == null || strEncodeTp4.length() >= 1000) ? Jni.encode(str5) : strEncodeTp4;
                }
                m13185a(strEncode3);
                f11128w = location;
                f11127v = location;
                if (c4776k3 != null) {
                    f11130y = c4776k3;
                    return;
                }
                return;
            }
            return;
        }
        if (c4776k2 != null && c4776k2.m13787c() && m13188a(location, c4776k2)) {
            if (!m13187a(location) && !C4768f.m13694a().m13733e()) {
                sb3 = new StringBuilder();
                sb3.append("&cfr=1");
            } else {
                if (m13187a(location) || !C4768f.m13694a().m13733e()) {
                    if (C4768f.m13694a().m13733e()) {
                        string = "&cfr=2" + string;
                    }
                    str4 = C4806i.m13870a(c4717a2, c4776k2, location, string, 2) + str2;
                    if (str4 == null) {
                        if (Build.VERSION.SDK_INT > 28) {
                            strEncode2 = Jni.encodeTp4(str4);
                        } else {
                            String strEncodeTp42 = Jni.encodeTp4(str4);
                            strEncode2 = (strEncodeTp42 == null || strEncodeTp42.length() >= 1000) ? Jni.encode(str4) : strEncodeTp42;
                        }
                        m13192b(strEncode2);
                        f11129x = location;
                        f11127v = location;
                        f11130y = c4776k2;
                        return;
                    }
                    return;
                }
                sb3 = new StringBuilder();
                sb3.append("&cfr=3");
            }
            sb3.append(string);
            string = sb3.toString();
            str4 = C4806i.m13870a(c4717a2, c4776k2, location, string, 2) + str2;
            if (str4 == null) {
            }
        } else {
            if (!m13187a(location) && !C4768f.m13694a().m13733e()) {
                sb2 = new StringBuilder();
                sb2.append("&cfr=1");
            } else {
                if (m13187a(location) || !C4768f.m13694a().m13733e()) {
                    if (C4768f.m13694a().m13733e()) {
                        string = "&cfr=2" + string;
                    }
                    c4776k3 = m13188a(location, c4776k2) ? c4776k2 : null;
                    str3 = C4806i.m13870a(c4717a2, c4776k3, location, string, 3) + str2;
                    if (str3 == null) {
                        if (Build.VERSION.SDK_INT > 28) {
                            strEncode = Jni.encodeTp4(str3);
                        } else {
                            String strEncodeTp43 = Jni.encodeTp4(str3);
                            strEncode = (strEncodeTp43 == null || strEncodeTp43.length() >= 1000) ? Jni.encode(str3) : strEncodeTp43;
                        }
                        m13193c(strEncode);
                        f11127v = location;
                        if (c4776k3 != null) {
                            f11130y = c4776k3;
                            return;
                        }
                        return;
                    }
                    return;
                }
                sb2 = new StringBuilder();
                sb2.append("&cfr=3");
            }
            sb2.append(string);
            string = sb2.toString();
            if (m13188a(location, c4776k2)) {
            }
            str3 = C4806i.m13870a(c4717a2, c4776k3, location, string, 3) + str2;
            if (str3 == null) {
            }
        }
    }

    /* renamed from: a */
    private static void m13185a(String str) {
        m13197e(str);
    }

    /* renamed from: a */
    private static boolean m13186a(int i11, int i12, int i13, int i14, long j11) {
        return i11 >= 0 && i11 < i13 && i12 >= 0 && i12 <= i13 && i13 >= 0 && i13 <= 1024 && i14 >= 128 && i14 <= 1024;
    }

    /* renamed from: a */
    private static boolean m13187a(Location location) {
        if (location == null) {
            return false;
        }
        Location location2 = f11128w;
        if (location2 == null || f11127v == null) {
            f11128w = location;
            return true;
        }
        double dDistanceTo = location.distanceTo(location2);
        return ((double) location.distanceTo(f11127v)) > (((((double) C4806i.f11817S) * dDistanceTo) * dDistanceTo) + (((double) C4806i.f11818T) * dDistanceTo)) + ((double) C4806i.f11819U);
    }

    /* renamed from: a */
    private static boolean m13188a(Location location, C4776k c4776k) {
        List<ScanResult> list;
        boolean z11 = false;
        if (location != null && c4776k != null && (list = c4776k.f11639a) != null && !list.isEmpty()) {
            if (c4776k.m13784a(f11130y)) {
                return false;
            }
            z11 = true;
            if (f11129x == null) {
                f11129x = location;
            }
        }
        return z11;
    }

    /* renamed from: a */
    public static boolean m13189a(Location location, boolean z11) {
        return C4764d.m13629a(f11127v, location, z11);
    }

    /* renamed from: a */
    private static boolean m13190a(String str, List<String> list) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(8L);
            int i11 = randomAccessFile.readInt();
            int i12 = randomAccessFile.readInt();
            int i13 = randomAccessFile.readInt();
            byte[] bArr = new byte[f11119n];
            int i14 = f11117l + 1;
            boolean z11 = false;
            while (i14 > 0 && i12 > 0) {
                if (i12 < i13) {
                    i13 = 0;
                }
                try {
                    randomAccessFile.seek(((i12 - 1) * i11) + 128);
                    int i15 = randomAccessFile.readInt();
                    if (i15 > 0 && i15 < i11) {
                        randomAccessFile.read(bArr, 0, i15);
                        int i16 = i15 - 1;
                        if (bArr[i16] == 0) {
                            list.add(0, new String(bArr, 0, i16));
                            z11 = true;
                        }
                    }
                    i14--;
                    i12--;
                } catch (Exception unused) {
                    return z11;
                }
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i12);
            randomAccessFile.writeInt(i13);
            randomAccessFile.close();
            return z11;
        } catch (Exception unused2) {
            return false;
        }
    }
}
