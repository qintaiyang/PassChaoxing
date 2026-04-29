package c80;

import e80.C32750e0;
import e80.C32756h0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3161h extends OutputStream implements InterfaceC3160g {

    /* renamed from: a */
    public RandomAccessFile f3792a;

    /* renamed from: b */
    public long f3793b;

    /* renamed from: c */
    public File f3794c;

    /* renamed from: d */
    public int f3795d;

    /* renamed from: e */
    public long f3796e;

    /* renamed from: f */
    public C32756h0 f3797f;

    public C3161h(File file) throws ZipException, FileNotFoundException {
        this(file, -1L);
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    public C3161h(File file, long j11) throws ZipException, FileNotFoundException {
        this.f3797f = new C32756h0();
        if (j11 >= 0 && j11 < 65536) {
            throw new ZipException("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.f3792a = new RandomAccessFile(file, RandomAccessFileMode.WRITE.getValue());
        this.f3793b = j11;
        this.f3794c = file;
        this.f3795d = 0;
        this.f3796e = 0L;
    }

    /* renamed from: D */
    public int m5326D(int i11) throws IOException {
        return this.f3792a.skipBytes(i11);
    }

    /* renamed from: a */
    public boolean m5327a(int i11) throws ZipException {
        if (i11 < 0) {
            throw new ZipException("negative buffersize for checkBufferSizeAndStartNextSplitFile");
        }
        if (m5330j(i11)) {
            return false;
        }
        try {
            m5328c0();
            this.f3796e = 0L;
            return true;
        } catch (IOException e11) {
            throw new ZipException(e11);
        }
    }

    /* renamed from: c0 */
    public final void m5328c0() throws IOException {
        String str;
        String strM133177u = C32750e0.m133177u(this.f3794c.getName());
        String absolutePath = this.f3794c.getAbsolutePath();
        if (this.f3794c.getParent() == null) {
            str = "";
        } else {
            str = this.f3794c.getParent() + System.getProperty("file.separator");
        }
        String str2 = ".z0" + (this.f3795d + 1);
        if (this.f3795d >= 9) {
            str2 = ".z" + (this.f3795d + 1);
        }
        File file = new File(str + strM133177u + str2);
        this.f3792a.close();
        if (file.exists()) {
            throw new IOException("split file: " + file.getName() + " already exists in the current directory, cannot rename this file");
        }
        if (!this.f3794c.renameTo(file)) {
            throw new IOException("cannot rename newly created split file");
        }
        this.f3794c = new File(absolutePath);
        this.f3792a = new RandomAccessFile(this.f3794c, RandomAccessFileMode.WRITE.getValue());
        this.f3795d++;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3792a.close();
    }

    @Override // c80.InterfaceC3160g
    /* renamed from: g */
    public long mo5316g() throws IOException {
        return this.f3792a.getFilePointer();
    }

    @Override // c80.InterfaceC3160g
    /* renamed from: h */
    public int mo5317h() {
        return this.f3795d;
    }

    /* renamed from: i */
    public long m5329i() {
        return this.f3793b;
    }

    /* renamed from: j */
    public final boolean m5330j(int i11) {
        long j11 = this.f3793b;
        return j11 < 65536 || this.f3796e + ((long) i11) <= j11;
    }

    /* renamed from: p */
    public final boolean m5331p(byte[] bArr) {
        int iM133189d = this.f3797f.m133189d(bArr);
        for (HeaderSignature headerSignature : HeaderSignature.values()) {
            if (headerSignature != HeaderSignature.SPLIT_ZIP && headerSignature.getValue() == iM133189d) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public boolean m5332q() {
        return this.f3793b != -1;
    }

    /* renamed from: v */
    public void m5333v(long j11) throws IOException {
        this.f3792a.seek(j11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        if (i12 <= 0) {
            return;
        }
        long j11 = this.f3793b;
        if (j11 == -1) {
            this.f3792a.write(bArr, i11, i12);
            this.f3796e += i12;
            return;
        }
        long j12 = this.f3796e;
        if (j12 >= j11) {
            m5328c0();
            this.f3792a.write(bArr, i11, i12);
            this.f3796e = i12;
            return;
        }
        long j13 = i12;
        if (j12 + j13 > j11) {
            if (m5331p(bArr)) {
                m5328c0();
                this.f3792a.write(bArr, i11, i12);
                this.f3796e = j13;
                return;
            }
            this.f3792a.write(bArr, i11, (int) (this.f3793b - this.f3796e));
            m5328c0();
            RandomAccessFile randomAccessFile = this.f3792a;
            long j14 = this.f3793b;
            long j15 = this.f3796e;
            randomAccessFile.write(bArr, i11 + ((int) (j14 - j15)), (int) (j13 - (j14 - j15)));
            this.f3796e = j13 - (this.f3793b - this.f3796e);
            return;
        }
        this.f3792a.write(bArr, i11, i12);
        this.f3796e += j13;
    }
}
