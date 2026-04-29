package x743x;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p234i2.AbstractC6021e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x743x.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7764c {

    /* renamed from: a */
    public RandomAccessFile f23894a;

    /* renamed from: b */
    public short f23895b;

    /* renamed from: c */
    public int f23896c;

    /* renamed from: d */
    public short f23897d;

    /* renamed from: c */
    public void m25486c(String str) throws IOException {
        for (int i9 = 0; i9 < str.length(); i9++) {
            this.f23894a.write(str.charAt(i9));
        }
    }

    /* renamed from: a */
    public void m25484a() throws IOException {
        RandomAccessFile randomAccessFile = this.f23894a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
            this.f23894a = null;
        }
    }

    /* renamed from: b */
    public void m25485b(int i9) throws IOException {
        this.f23894a.write(i9);
        this.f23894a.write(i9 >> 8);
        this.f23894a.write(i9 >> 16);
        this.f23894a.write(i9 >> 24);
    }

    /* renamed from: d */
    public void m25487d(short s9) throws IOException {
        this.f23894a.write(s9);
        this.f23894a.write(s9 >> 8);
    }

    /* renamed from: e */
    public final boolean m25488e(File file, short s9, int i9, short s10) throws IOException {
        if (file == null) {
            return false;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f23894a = randomAccessFile;
        this.f23895b = s9;
        this.f23896c = i9;
        this.f23897d = s10;
        randomAccessFile.write(new byte[44]);
        return true;
    }

    /* renamed from: f */
    public int m25489f() throws IOException {
        return (int) (this.f23894a.length() - 44);
    }

    /* renamed from: g */
    public void m25490g() throws IOException {
        this.f23894a.seek(0L);
        m25486c("RIFF");
        m25485b(m25489f() + 36);
        m25486c("WAVE");
        m25486c("fmt ");
        m25485b(16);
        m25487d((short) 1);
        m25487d(this.f23895b);
        m25485b(this.f23896c);
        m25485b(((this.f23895b * this.f23896c) * this.f23897d) / 8);
        m25487d((short) ((this.f23895b * this.f23897d) / 8));
        m25487d(this.f23897d);
        m25486c(AbstractC6021e.f18737m);
        m25485b(m25489f());
    }

    public C7764c(File file, int i9) throws IOException {
        m25488e(file, (short) 1, i9, (short) 16);
    }
}
