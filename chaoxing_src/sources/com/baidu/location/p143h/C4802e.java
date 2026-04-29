package com.baidu.location.p143h;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.baidu.location.h.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4802e {

    /* renamed from: c */
    static C4802e f11742c;

    /* renamed from: a */
    String f11743a = "firll.dat";

    /* renamed from: b */
    int f11744b = 3164;

    /* renamed from: d */
    int f11745d = 0;

    /* renamed from: e */
    int f11746e = 20;

    /* renamed from: f */
    int f11747f = 40;

    /* renamed from: g */
    int f11748g = 60;

    /* renamed from: h */
    int f11749h = 80;

    /* renamed from: i */
    int f11750i = 100;

    /* renamed from: a */
    private long m13844a(int i11) throws Throwable {
        RandomAccessFile randomAccessFile;
        int i12;
        long j11;
        String strM13899g = C4806i.m13899g();
        if (strM13899g == null) {
            return -1L;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(strM13899g + File.separator + this.f11743a, "rw");
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.seek(i11);
                i12 = randomAccessFile.readInt();
                j11 = randomAccessFile.readLong();
            } catch (Exception unused2) {
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                return -1L;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (i12 == randomAccessFile.readInt()) {
            try {
                randomAccessFile.close();
            } catch (IOException unused5) {
            }
            return j11;
        }
        randomAccessFile.close();
        return -1L;
    }

    /* renamed from: b */
    public long m13848b() {
        return m13844a(this.f11746e);
    }

    /* renamed from: a */
    public static C4802e m13845a() {
        if (f11742c == null) {
            f11742c = new C4802e();
        }
        return f11742c;
    }

    /* renamed from: b */
    public void m13849b(long j11) throws IOException {
        m13846a(this.f11748g, j11);
    }

    /* renamed from: c */
    public long m13850c() {
        return m13844a(this.f11748g);
    }

    /* renamed from: a */
    private void m13846a(int i11, long j11) throws IOException {
        String strM13899g = C4806i.m13899g();
        if (strM13899g == null) {
            return;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(strM13899g + File.separator + this.f11743a, "rw");
            randomAccessFile.seek(i11);
            randomAccessFile.writeInt(this.f11744b);
            randomAccessFile.writeLong(j11);
            randomAccessFile.writeInt(this.f11744b);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m13847a(long j11) throws IOException {
        m13846a(this.f11746e, j11);
    }
}
