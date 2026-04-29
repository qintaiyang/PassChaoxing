package com.baidu.location.p110h;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.baidu.location.h.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4276e {

    /* renamed from: c */
    static C4276e f10015c;

    /* renamed from: a */
    String f10016a = "firll.dat";

    /* renamed from: b */
    int f10017b = 3164;

    /* renamed from: d */
    int f10018d = 0;

    /* renamed from: e */
    int f10019e = 20;

    /* renamed from: f */
    int f10020f = 40;

    /* renamed from: g */
    int f10021g = 60;

    /* renamed from: h */
    int f10022h = 80;

    /* renamed from: i */
    int f10023i = 100;

    /* renamed from: a */
    private long m10563a(int i9) throws Throwable {
        RandomAccessFile randomAccessFile;
        int i10;
        long j9;
        String strM10618g = C4280i.m10618g();
        if (strM10618g == null) {
            return -1L;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(strM10618g + File.separator + this.f10016a, "rw");
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.seek(i9);
                i10 = randomAccessFile.readInt();
                j9 = randomAccessFile.readLong();
            } catch (Exception unused2) {
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                return -1L;
            } catch (Throwable th) {
                th = th;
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
        } catch (Throwable th2) {
            th = th2;
        }
        if (i10 == randomAccessFile.readInt()) {
            try {
                randomAccessFile.close();
            } catch (IOException unused5) {
            }
            return j9;
        }
        randomAccessFile.close();
        return -1L;
    }

    /* renamed from: b */
    public long m10567b() {
        return m10563a(this.f10019e);
    }

    /* renamed from: a */
    public static C4276e m10564a() {
        if (f10015c == null) {
            f10015c = new C4276e();
        }
        return f10015c;
    }

    /* renamed from: b */
    public void m10568b(long j9) throws IOException {
        m10565a(this.f10021g, j9);
    }

    /* renamed from: c */
    public long m10569c() {
        return m10563a(this.f10021g);
    }

    /* renamed from: a */
    private void m10565a(int i9, long j9) throws IOException {
        String strM10618g = C4280i.m10618g();
        if (strM10618g == null) {
            return;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(strM10618g + File.separator + this.f10016a, "rw");
            randomAccessFile.seek(i9);
            randomAccessFile.writeInt(this.f10017b);
            randomAccessFile.writeLong(j9);
            randomAccessFile.writeInt(this.f10017b);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m10566a(long j9) throws IOException {
        m10565a(this.f10019e, j9);
    }
}
