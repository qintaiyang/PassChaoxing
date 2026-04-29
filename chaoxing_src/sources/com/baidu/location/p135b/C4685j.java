package com.baidu.location.p135b;

import com.baidu.location.p143h.C4805h;
import com.baidu.location.p143h.C4806i;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.baidu.location.b.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4685j {

    /* renamed from: a */
    private static C4685j f10916a = null;

    /* renamed from: b */
    private static String f10917b = "Temp_in.dat";

    /* renamed from: c */
    private static File f10918c = new File(C4805h.f11797a, f10917b);

    /* renamed from: d */
    private static StringBuffer f10919d = null;

    /* renamed from: e */
    private static boolean f10920e = true;

    /* renamed from: f */
    private static int f10921f = 0;

    /* renamed from: g */
    private static int f10922g = 0;

    /* renamed from: h */
    private static long f10923h = 0;

    /* renamed from: i */
    private static long f10924i = 0;

    /* renamed from: j */
    private static long f10925j = 0;

    /* renamed from: k */
    private static double f10926k = 0.0d;

    /* renamed from: l */
    private static double f10927l = 0.0d;

    /* renamed from: m */
    private static int f10928m = 0;

    /* renamed from: n */
    private static int f10929n = 0;

    /* renamed from: o */
    private static int f10930o = 0;

    /* renamed from: a */
    public static String m13006a() throws IOException {
        RandomAccessFile randomAccessFile;
        int i11;
        int i12;
        int i13;
        int i14;
        File file = f10918c;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(f10918c, "rw");
            randomAccessFile.seek(0L);
            i11 = randomAccessFile.readInt();
            i12 = randomAccessFile.readInt();
            i13 = randomAccessFile.readInt();
        } catch (IOException unused) {
        }
        if (!m13007a(i11, i12, i13)) {
            randomAccessFile.close();
            m13009c();
            return null;
        }
        if (i12 != 0 && i12 != i13) {
            long j11 = ((i12 - 1) * 1024) + 12;
            randomAccessFile.seek(j11);
            int i15 = randomAccessFile.readInt();
            byte[] bArr = new byte[i15];
            randomAccessFile.seek(j11 + 4);
            for (int i16 = 0; i16 < i15; i16++) {
                bArr[i16] = randomAccessFile.readByte();
            }
            String str = new String(bArr);
            int i17 = C4806i.f11856ae;
            int i18 = 1;
            if (i11 < i17) {
                i14 = i12 + 1;
            } else {
                if (i12 != i17) {
                    i18 = 1 + i12;
                }
                i14 = i18;
            }
            randomAccessFile.seek(4L);
            randomAccessFile.writeInt(i14);
            randomAccessFile.close();
            return str;
        }
        randomAccessFile.close();
        return null;
    }

    /* renamed from: b */
    private static void m13008b() {
        f10920e = true;
        f10919d = null;
        f10921f = 0;
        f10922g = 0;
        f10923h = 0L;
        f10924i = 0L;
        f10925j = 0L;
        f10926k = 0.0d;
        f10927l = 0.0d;
        f10928m = 0;
        f10929n = 0;
        f10930o = 0;
    }

    /* renamed from: a */
    private static boolean m13007a(int i11, int i12, int i13) {
        int i14;
        int i15;
        return i11 >= 0 && i11 <= (i14 = C4806i.f11856ae) && i12 >= 0 && i12 <= (i15 = i11 + 1) && i13 >= 1 && i13 <= i15 && i13 <= i14;
    }

    /* renamed from: c */
    private static boolean m13009c() throws IOException {
        if (f10918c.exists()) {
            f10918c.delete();
        }
        if (!f10918c.getParentFile().exists()) {
            f10918c.getParentFile().mkdirs();
        }
        try {
            f10918c.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(f10918c, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(1);
            randomAccessFile.close();
            m13008b();
            return f10918c.exists();
        } catch (IOException unused) {
            return false;
        }
    }
}
