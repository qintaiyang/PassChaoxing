package b80;

import e80.C32750e0;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2911g extends RandomAccessFile {

    /* renamed from: a */
    public long f2917a;

    /* renamed from: b */
    public File[] f2918b;

    /* renamed from: c */
    public RandomAccessFile f2919c;

    /* renamed from: d */
    public byte[] f2920d;

    /* renamed from: e */
    public int f2921e;

    /* renamed from: f */
    public String f2922f;

    public C2911g(String str, String str2) throws IOException {
        this(new File(str), str2);
    }

    /* renamed from: a */
    public final void m4057a(File[] fileArr) throws IOException {
        int i11 = 1;
        for (File file : fileArr) {
            String strM133168l = C32750e0.m133168l(file);
            try {
                if (i11 != Integer.parseInt(strM133168l)) {
                    throw new IOException("Split file number " + i11 + " does not exist");
                }
                i11++;
            } catch (NumberFormatException unused) {
                throw new IOException("Split file extension not in expected format. Found: " + strM133168l + " expected of format: .001, .002, etc");
            }
        }
    }

    @Override // java.io.RandomAccessFile
    public int read() throws IOException {
        if (read(this.f2920d) == -1) {
            return -1;
        }
        return this.f2920d[0] & 255;
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(int i11) throws IOException {
        throw new UnsupportedOperationException();
    }

    public C2911g(File file, String str) throws IOException {
        this(file, str, C32750e0.m133164h(file));
    }

    @Override // java.io.RandomAccessFile, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f2919c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        super.close();
    }

    /* renamed from: g */
    public void m4058g() throws IOException {
        m4059h(this.f2918b.length - 1);
    }

    @Override // java.io.RandomAccessFile
    public long getFilePointer() throws IOException {
        return this.f2919c.getFilePointer();
    }

    /* renamed from: h */
    public final void m4059h(int i11) throws IOException {
        if (this.f2921e == i11) {
            return;
        }
        if (i11 > this.f2918b.length - 1) {
            throw new IOException("split counter greater than number of split files");
        }
        RandomAccessFile randomAccessFile = this.f2919c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.f2919c = new RandomAccessFile(this.f2918b[i11], this.f2922f);
        this.f2921e = i11;
    }

    /* renamed from: i */
    public void m4060i(long j11) throws IOException {
        this.f2919c.seek(j11);
    }

    @Override // java.io.RandomAccessFile
    public long length() throws IOException {
        return this.f2919c.length();
    }

    @Override // java.io.RandomAccessFile
    public void seek(long j11) throws IOException {
        int i11 = (int) (j11 / this.f2917a);
        if (i11 != this.f2921e) {
            m4059h(i11);
        }
        this.f2919c.seek(j11 - (i11 * this.f2917a));
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C2911g(File file, String str, File[] fileArr) throws IOException {
        super(file, str);
        this.f2920d = new byte[1];
        this.f2921e = 0;
        super.close();
        if (!RandomAccessFileMode.WRITE.getValue().equals(str)) {
            m4057a(fileArr);
            this.f2919c = new RandomAccessFile(file, str);
            this.f2918b = fileArr;
            this.f2917a = file.length();
            this.f2922f = str;
            return;
        }
        throw new IllegalArgumentException("write mode is not allowed for NumberedSplitRandomAccessFile");
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f2919c.read(bArr, i11, i12);
        if (i13 != -1) {
            return i13;
        }
        int i14 = this.f2921e;
        if (i14 == this.f2918b.length - 1) {
            return -1;
        }
        m4059h(i14 + 1);
        return read(bArr, i11, i12);
    }
}
