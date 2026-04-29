package x743x;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x743x.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41326c {

    /* renamed from: a */
    public RandomAccessFile f150142a;

    /* renamed from: b */
    public short f150143b;

    /* renamed from: c */
    public int f150144c;

    /* renamed from: d */
    public short f150145d;

    /* renamed from: c */
    public void m167248c(String str) throws IOException {
        for (int i11 = 0; i11 < str.length(); i11++) {
            this.f150142a.write(str.charAt(i11));
        }
    }

    /* renamed from: a */
    public void m167246a() throws IOException {
        RandomAccessFile randomAccessFile = this.f150142a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
            this.f150142a = null;
        }
    }

    /* renamed from: b */
    public void m167247b(int i11) throws IOException {
        this.f150142a.write(i11);
        this.f150142a.write(i11 >> 8);
        this.f150142a.write(i11 >> 16);
        this.f150142a.write(i11 >> 24);
    }

    /* renamed from: d */
    public void m167249d(short s11) throws IOException {
        this.f150142a.write(s11);
        this.f150142a.write(s11 >> 8);
    }

    /* renamed from: e */
    public final boolean m167250e(File file, short s11, int i11, short s12) throws IOException {
        if (file == null) {
            return false;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f150142a = randomAccessFile;
        this.f150143b = s11;
        this.f150144c = i11;
        this.f150145d = s12;
        randomAccessFile.write(new byte[44]);
        return true;
    }

    /* renamed from: f */
    public int m167251f() throws IOException {
        return (int) (this.f150142a.length() - 44);
    }

    /* renamed from: g */
    public void m167252g() throws IOException {
        this.f150142a.seek(0L);
        m167248c("RIFF");
        m167247b(m167251f() + 36);
        m167248c("WAVE");
        m167248c("fmt ");
        m167247b(16);
        m167249d((short) 1);
        m167249d(this.f150143b);
        m167247b(this.f150144c);
        m167247b(((this.f150143b * this.f150144c) * this.f150145d) / 8);
        m167249d((short) ((this.f150143b * this.f150145d) / 8));
        m167249d(this.f150145d);
        m167248c("data");
        m167247b(m167251f());
    }

    public C41326c(File file, int i11) throws IOException {
        m167250e(file, (short) 1, i11, (short) 16);
    }
}
