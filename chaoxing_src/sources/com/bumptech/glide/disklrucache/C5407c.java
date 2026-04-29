package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.disklrucache.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5407c implements Closeable {

    /* renamed from: f */
    public static final byte f15714f = 13;

    /* renamed from: g */
    public static final byte f15715g = 10;

    /* renamed from: a */
    public final InputStream f15716a;

    /* renamed from: b */
    public final Charset f15717b;

    /* renamed from: c */
    public byte[] f15718c;

    /* renamed from: d */
    public int f15719d;

    /* renamed from: e */
    public int f15720e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.c$a */
    public class a extends ByteArrayOutputStream {
        public a(int i11) {
            super(i11);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i11 = ((ByteArrayOutputStream) this).count;
            if (i11 > 0 && ((ByteArrayOutputStream) this).buf[i11 - 1] == 13) {
                i11--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i11, C5407c.this.f15717b.name());
            } catch (UnsupportedEncodingException e11) {
                throw new AssertionError(e11);
            }
        }
    }

    public C5407c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public C5407c(InputStream inputStream, int i11, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C5408d.f15722a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f15716a = inputStream;
        this.f15717b = charset;
        this.f15718c = new byte[i11];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f15716a) {
            try {
                if (this.f15718c != null) {
                    this.f15718c = null;
                    this.f15716a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final void m17470g() throws IOException {
        InputStream inputStream = this.f15716a;
        byte[] bArr = this.f15718c;
        int i11 = inputStream.read(bArr, 0, bArr.length);
        if (i11 == -1) {
            throw new EOFException();
        }
        this.f15719d = 0;
        this.f15720e = i11;
    }

    /* renamed from: h */
    public boolean m17471h() {
        return this.f15720e == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m17472i() throws IOException {
        int i11;
        byte[] bArr;
        int i12;
        synchronized (this.f15716a) {
            try {
                if (this.f15718c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f15719d >= this.f15720e) {
                    m17470g();
                }
                for (int i13 = this.f15719d; i13 != this.f15720e; i13++) {
                    byte[] bArr2 = this.f15718c;
                    if (bArr2[i13] == 10) {
                        int i14 = this.f15719d;
                        if (i13 != i14) {
                            i12 = i13 - 1;
                            if (bArr2[i12] != 13) {
                                i12 = i13;
                            }
                        }
                        String str = new String(bArr2, i14, i12 - i14, this.f15717b.name());
                        this.f15719d = i13 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f15720e - this.f15719d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f15718c;
                    int i15 = this.f15719d;
                    aVar.write(bArr3, i15, this.f15720e - i15);
                    this.f15720e = -1;
                    m17470g();
                    i11 = this.f15719d;
                    while (i11 != this.f15720e) {
                        bArr = this.f15718c;
                        if (bArr[i11] == 10) {
                            break loop1;
                        }
                        i11++;
                    }
                }
                int i16 = this.f15719d;
                if (i11 != i16) {
                    aVar.write(bArr, i16, i11 - i16);
                }
                this.f15719d = i11 + 1;
                return aVar.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
