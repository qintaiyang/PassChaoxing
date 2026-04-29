package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    public volatile byte[] f16180a;

    /* renamed from: b */
    public int f16181b;

    /* renamed from: c */
    public int f16182c;

    /* renamed from: d */
    public int f16183d;

    /* renamed from: e */
    public int f16184e;

    /* renamed from: f */
    public final InterfaceC5444b f16185f;

    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull InterfaceC5444b interfaceC5444b) {
        this(inputStream, interfaceC5444b, 65536);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f16180a == null || inputStream == null) {
            throw m17940i();
        }
        return (this.f16181b - this.f16184e) + inputStream.available();
    }

    /* renamed from: g */
    public synchronized void m17942g() {
        this.f16182c = this.f16180a.length;
    }

    /* renamed from: h */
    public synchronized void m17943h() {
        if (this.f16180a != null) {
            this.f16185f.put(this.f16180a);
            this.f16180a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        this.f16182c = Math.max(this.f16182c, i11);
        this.f16183d = this.f16184e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f16180a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m17940i();
        }
        if (this.f16184e >= this.f16181b && m17941a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f16180a && (bArr = this.f16180a) == null) {
            throw m17940i();
        }
        int i11 = this.f16181b;
        int i12 = this.f16184e;
        if (i11 - i12 <= 0) {
            return -1;
        }
        this.f16184e = i12 + 1;
        return bArr[i12] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f16180a == null) {
            throw new IOException("Stream is closed");
        }
        int i11 = this.f16183d;
        if (-1 == i11) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f16184e + " markLimit: " + this.f16182c);
        }
        this.f16184e = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j11) throws IOException {
        if (j11 < 1) {
            return 0L;
        }
        byte[] bArr = this.f16180a;
        if (bArr == null) {
            throw m17940i();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m17940i();
        }
        int i11 = this.f16181b;
        int i12 = this.f16184e;
        if (i11 - i12 >= j11) {
            this.f16184e = (int) (i12 + j11);
            return j11;
        }
        long j12 = i11 - i12;
        this.f16184e = i11;
        if (this.f16183d == -1 || j11 > this.f16182c) {
            long jSkip = inputStream.skip(j11 - j12);
            if (jSkip > 0) {
                this.f16183d = -1;
            }
            return j12 + jSkip;
        }
        if (m17941a(inputStream, bArr) == -1) {
            return j12;
        }
        int i13 = this.f16181b;
        int i14 = this.f16184e;
        if (i13 - i14 >= j11 - j12) {
            this.f16184e = (int) ((i14 + j11) - j12);
            return j11;
        }
        long j13 = (j12 + i13) - i14;
        this.f16184e = i13;
        return j13;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public InvalidMarkException(String str) {
            super(str);
        }
    }

    @VisibleForTesting
    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull InterfaceC5444b interfaceC5444b, int i11) {
        super(inputStream);
        this.f16183d = -1;
        this.f16185f = interfaceC5444b;
        this.f16180a = (byte[]) interfaceC5444b.mo17695c(i11, byte[].class);
    }

    /* renamed from: i */
    public static IOException m17940i() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public final int m17941a(InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = this.f16183d;
        if (i11 != -1) {
            int i12 = this.f16184e - i11;
            int i13 = this.f16182c;
            if (i12 < i13) {
                if (i11 == 0 && i13 > bArr.length && this.f16181b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i13) {
                        i13 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f16185f.mo17695c(i13, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f16180a = bArr2;
                    this.f16185f.put(bArr);
                    bArr = bArr2;
                } else if (i11 > 0) {
                    System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
                }
                int i14 = this.f16184e - this.f16183d;
                this.f16184e = i14;
                this.f16183d = 0;
                this.f16181b = 0;
                int i15 = inputStream.read(bArr, i14, bArr.length - i14);
                int i16 = this.f16184e;
                if (i15 > 0) {
                    i16 += i15;
                }
                this.f16181b = i16;
                return i15;
            }
        }
        int i17 = inputStream.read(bArr);
        if (i17 > 0) {
            this.f16183d = -1;
            this.f16184e = 0;
            this.f16181b = i17;
        }
        return i17;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f16180a != null) {
            this.f16185f.put(this.f16180a);
            this.f16180a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14;
        byte[] bArr2 = this.f16180a;
        if (bArr2 == null) {
            throw m17940i();
        }
        if (i12 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i15 = this.f16184e;
            int i16 = this.f16181b;
            if (i15 < i16) {
                int i17 = i16 - i15 >= i12 ? i12 : i16 - i15;
                System.arraycopy(bArr2, i15, bArr, i11, i17);
                this.f16184e += i17;
                if (i17 == i12 || inputStream.available() == 0) {
                    return i17;
                }
                i11 += i17;
                i13 = i12 - i17;
            } else {
                i13 = i12;
            }
            while (true) {
                if (this.f16183d == -1 && i13 >= bArr2.length) {
                    i14 = inputStream.read(bArr, i11, i13);
                    if (i14 == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                } else {
                    if (m17941a(inputStream, bArr2) == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                    if (bArr2 != this.f16180a && (bArr2 = this.f16180a) == null) {
                        throw m17940i();
                    }
                    int i18 = this.f16181b;
                    int i19 = this.f16184e;
                    i14 = i18 - i19 >= i13 ? i13 : i18 - i19;
                    System.arraycopy(bArr2, i19, bArr, i11, i14);
                    this.f16184e += i14;
                }
                i13 -= i14;
                if (i13 == 0) {
                    return i12;
                }
                if (inputStream.available() == 0) {
                    return i12 - i13;
                }
                i11 += i14;
            }
        } else {
            throw m17940i();
        }
    }
}
