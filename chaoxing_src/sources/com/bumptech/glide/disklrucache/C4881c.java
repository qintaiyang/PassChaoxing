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
public class C4881c implements Closeable {

    /* renamed from: f */
    public static final byte f13987f = 13;

    /* renamed from: g */
    public static final byte f13988g = 10;

    /* renamed from: a */
    public final InputStream f13989a;

    /* renamed from: b */
    public final Charset f13990b;

    /* renamed from: c */
    public byte[] f13991c;

    /* renamed from: d */
    public int f13992d;

    /* renamed from: e */
    public int f13993e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.c$a */
    public class a extends ByteArrayOutputStream {
        public a(int i9) {
            super(i9);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i9 = ((ByteArrayOutputStream) this).count;
            if (i9 > 0 && ((ByteArrayOutputStream) this).buf[i9 - 1] == 13) {
                i9--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i9, C4881c.this.f13990b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public C4881c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public C4881c(InputStream inputStream, int i9, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C4882d.f13995a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f13989a = inputStream;
        this.f13990b = charset;
        this.f13991c = new byte[i9];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f13989a) {
            try {
                if (this.f13991c != null) {
                    this.f13991c = null;
                    this.f13989a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final void m14200g() throws IOException {
        InputStream inputStream = this.f13989a;
        byte[] bArr = this.f13991c;
        int i9 = inputStream.read(bArr, 0, bArr.length);
        if (i9 == -1) {
            throw new EOFException();
        }
        this.f13992d = 0;
        this.f13993e = i9;
    }

    /* renamed from: h */
    public boolean m14201h() {
        return this.f13993e == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m14202i() throws IOException {
        int i9;
        byte[] bArr;
        int i10;
        synchronized (this.f13989a) {
            try {
                if (this.f13991c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f13992d >= this.f13993e) {
                    m14200g();
                }
                for (int i11 = this.f13992d; i11 != this.f13993e; i11++) {
                    byte[] bArr2 = this.f13991c;
                    if (bArr2[i11] == 10) {
                        int i12 = this.f13992d;
                        if (i11 != i12) {
                            i10 = i11 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i11;
                            }
                        }
                        String str = new String(bArr2, i12, i10 - i12, this.f13990b.name());
                        this.f13992d = i11 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f13993e - this.f13992d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f13991c;
                    int i13 = this.f13992d;
                    aVar.write(bArr3, i13, this.f13993e - i13);
                    this.f13993e = -1;
                    m14200g();
                    i9 = this.f13992d;
                    while (i9 != this.f13993e) {
                        bArr = this.f13991c;
                        if (bArr[i9] == 10) {
                            break loop1;
                        }
                        i9++;
                    }
                }
                int i14 = this.f13992d;
                if (i9 != i14) {
                    aVar.write(bArr, i14, i9 - i14);
                }
                this.f13992d = i9 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
