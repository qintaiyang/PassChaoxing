package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4896c extends OutputStream {

    /* renamed from: a */
    @NonNull
    public final OutputStream f14081a;

    /* renamed from: b */
    public byte[] f14082b;

    /* renamed from: c */
    public InterfaceC4918b f14083c;

    /* renamed from: d */
    public int f14084d;

    public C4896c(@NonNull OutputStream outputStream, @NonNull InterfaceC4918b interfaceC4918b) {
        this(outputStream, interfaceC4918b, 65536);
    }

    @Override // java.io.OutputStream
    public void write(int i9) throws IOException {
        byte[] bArr = this.f14082b;
        int i10 = this.f14084d;
        this.f14084d = i10 + 1;
        bArr[i10] = (byte) i9;
        m14368h();
    }

    @VisibleForTesting
    public C4896c(@NonNull OutputStream outputStream, InterfaceC4918b interfaceC4918b, int i9) {
        this.f14081a = outputStream;
        this.f14083c = interfaceC4918b;
        this.f14082b = (byte[]) interfaceC4918b.mo14425c(i9, byte[].class);
    }

    /* renamed from: g */
    public final void m14367g() throws IOException {
        int i9 = this.f14084d;
        if (i9 > 0) {
            this.f14081a.write(this.f14082b, 0, i9);
            this.f14084d = 0;
        }
    }

    /* renamed from: h */
    public final void m14368h() throws IOException {
        if (this.f14084d == this.f14082b.length) {
            m14367g();
        }
    }

    /* renamed from: i */
    public final void m14369i() {
        byte[] bArr = this.f14082b;
        if (bArr != null) {
            this.f14083c.put(bArr);
            this.f14082b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f14081a.close();
            m14369i();
        } catch (Throwable th) {
            this.f14081a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m14367g();
        this.f14081a.flush();
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i9, int i10) throws IOException {
        int i11 = 0;
        do {
            int i12 = i10 - i11;
            int i13 = i9 + i11;
            int i14 = this.f14084d;
            if (i14 == 0 && i12 >= this.f14082b.length) {
                this.f14081a.write(bArr, i13, i12);
                return;
            }
            int iMin = Math.min(i12, this.f14082b.length - i14);
            System.arraycopy(bArr, i13, this.f14082b, this.f14084d, iMin);
            this.f14084d += iMin;
            i11 += iMin;
            m14368h();
        } while (i11 < i10);
    }
}
