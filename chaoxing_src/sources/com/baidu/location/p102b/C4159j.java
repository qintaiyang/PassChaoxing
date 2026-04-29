package com.baidu.location.p102b;

import com.baidu.location.p110h.C4279h;
import com.baidu.location.p110h.C4280i;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.baidu.location.b.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4159j {

    /* renamed from: a */
    private static C4159j f9189a = null;

    /* renamed from: b */
    private static String f9190b = "Temp_in.dat";

    /* renamed from: c */
    private static File f9191c = new File(C4279h.f10070a, f9190b);

    /* renamed from: d */
    private static StringBuffer f9192d = null;

    /* renamed from: e */
    private static boolean f9193e = true;

    /* renamed from: f */
    private static int f9194f = 0;

    /* renamed from: g */
    private static int f9195g = 0;

    /* renamed from: h */
    private static long f9196h = 0;

    /* renamed from: i */
    private static long f9197i = 0;

    /* renamed from: j */
    private static long f9198j = 0;

    /* renamed from: k */
    private static double f9199k = 0.0d;

    /* renamed from: l */
    private static double f9200l = 0.0d;

    /* renamed from: m */
    private static int f9201m = 0;

    /* renamed from: n */
    private static int f9202n = 0;

    /* renamed from: o */
    private static int f9203o = 0;

    /* renamed from: a */
    public static String m9725a() throws IOException {
        RandomAccessFile randomAccessFile;
        int i9;
        int i10;
        int i11;
        int i12;
        File file = f9191c;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(f9191c, "rw");
            randomAccessFile.seek(0L);
            i9 = randomAccessFile.readInt();
            i10 = randomAccessFile.readInt();
            i11 = randomAccessFile.readInt();
        } catch (IOException unused) {
        }
        if (!m9726a(i9, i10, i11)) {
            randomAccessFile.close();
            m9728c();
            return null;
        }
        if (i10 != 0 && i10 != i11) {
            long j9 = ((i10 - 1) * 1024) + 12;
            randomAccessFile.seek(j9);
            int i13 = randomAccessFile.readInt();
            byte[] bArr = new byte[i13];
            randomAccessFile.seek(j9 + 4);
            for (int i14 = 0; i14 < i13; i14++) {
                bArr[i14] = randomAccessFile.readByte();
            }
            String str = new String(bArr);
            int i15 = C4280i.f10129ae;
            int i16 = 1;
            if (i9 < i15) {
                i12 = i10 + 1;
            } else {
                if (i10 != i15) {
                    i16 = 1 + i10;
                }
                i12 = i16;
            }
            randomAccessFile.seek(4L);
            randomAccessFile.writeInt(i12);
            randomAccessFile.close();
            return str;
        }
        randomAccessFile.close();
        return null;
    }

    /* renamed from: b */
    private static void m9727b() {
        f9193e = true;
        f9192d = null;
        f9194f = 0;
        f9195g = 0;
        f9196h = 0L;
        f9197i = 0L;
        f9198j = 0L;
        f9199k = 0.0d;
        f9200l = 0.0d;
        f9201m = 0;
        f9202n = 0;
        f9203o = 0;
    }

    /* renamed from: a */
    private static boolean m9726a(int i9, int i10, int i11) {
        int i12;
        int i13;
        return i9 >= 0 && i9 <= (i12 = C4280i.f10129ae) && i10 >= 0 && i10 <= (i13 = i9 + 1) && i11 >= 1 && i11 <= i13 && i11 <= i12;
    }

    /* renamed from: c */
    private static boolean m9728c() throws IOException {
        if (f9191c.exists()) {
            f9191c.delete();
        }
        if (!f9191c.getParentFile().exists()) {
            f9191c.getParentFile().mkdirs();
        }
        try {
            f9191c.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(f9191c, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(1);
            randomAccessFile.close();
            m9727b();
            return f9191c.exists();
        } catch (IOException unused) {
            return false;
        }
    }
}
