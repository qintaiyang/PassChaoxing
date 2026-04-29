package b80;

import com.alibaba.android.arouter.utils.C3734b;
import d80.C32456j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2917m extends AbstractC2912h {

    /* renamed from: a */
    public RandomAccessFile f2940a;

    /* renamed from: b */
    public File f2941b;

    /* renamed from: c */
    public int f2942c;

    /* renamed from: d */
    public boolean f2943d;

    /* renamed from: e */
    public int f2944e;

    /* renamed from: f */
    public byte[] f2945f = new byte[1];

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f2945f) == -1) {
            return -1;
        }
        return this.f2945f[0];
    }

    @Override // b80.AbstractC2912h
    /* renamed from: a */
    public void mo4056a(C32456j c32456j) throws IOException {
        if (this.f2943d && this.f2944e != c32456j.m132188O()) {
            m4086g(c32456j.m132188O());
            this.f2944e = c32456j.m132188O();
        }
        this.f2940a.seek(c32456j.m132193T());
    }

    /* renamed from: b */
    public File m4085b(int i11) throws IOException {
        if (i11 == this.f2942c) {
            return this.f2941b;
        }
        String canonicalPath = this.f2941b.getCanonicalPath();
        return new File(canonicalPath.substring(0, canonicalPath.lastIndexOf(C3734b.f7400h)) + (i11 >= 9 ? ".z" : ".z0") + (i11 + 1));
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f2940a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    public C2917m(File file, boolean z11, int i11) throws FileNotFoundException {
        this.f2944e = 0;
        this.f2940a = new RandomAccessFile(file, RandomAccessFileMode.READ.getValue());
        this.f2941b = file;
        this.f2943d = z11;
        this.f2942c = i11;
        if (z11) {
            this.f2944e = i11;
        }
    }

    /* renamed from: g */
    public void m4086g(int i11) throws IOException {
        File fileM4085b = m4085b(i11);
        if (fileM4085b.exists()) {
            this.f2940a.close();
            this.f2940a = new RandomAccessFile(fileM4085b, RandomAccessFileMode.READ.getValue());
        } else {
            throw new FileNotFoundException("zip split file does not exist: " + fileM4085b);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f2940a.read(bArr, i11, i12);
        if ((i13 == i12 && i13 != -1) || !this.f2943d) {
            return i13;
        }
        m4086g(this.f2944e + 1);
        this.f2944e++;
        if (i13 < 0) {
            i13 = 0;
        }
        int i14 = this.f2940a.read(bArr, i13, i12 - i13);
        return i14 > 0 ? i13 + i14 : i13;
    }
}
