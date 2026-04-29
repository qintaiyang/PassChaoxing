package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5422c extends OutputStream {

    /* renamed from: a */
    @NonNull
    public final OutputStream f15808a;

    /* renamed from: b */
    public byte[] f15809b;

    /* renamed from: c */
    public InterfaceC5444b f15810c;

    /* renamed from: d */
    public int f15811d;

    public C5422c(@NonNull OutputStream outputStream, @NonNull InterfaceC5444b interfaceC5444b) {
        this(outputStream, interfaceC5444b, 65536);
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f15809b;
        int i12 = this.f15811d;
        this.f15811d = i12 + 1;
        bArr[i12] = (byte) i11;
        m17638h();
    }

    @VisibleForTesting
    public C5422c(@NonNull OutputStream outputStream, InterfaceC5444b interfaceC5444b, int i11) {
        this.f15808a = outputStream;
        this.f15810c = interfaceC5444b;
        this.f15809b = (byte[]) interfaceC5444b.mo17695c(i11, byte[].class);
    }

    /* renamed from: g */
    public final void m17637g() throws IOException {
        int i11 = this.f15811d;
        if (i11 > 0) {
            this.f15808a.write(this.f15809b, 0, i11);
            this.f15811d = 0;
        }
    }

    /* renamed from: h */
    public final void m17638h() throws IOException {
        if (this.f15811d == this.f15809b.length) {
            m17637g();
        }
    }

    /* renamed from: i */
    public final void m17639i() {
        byte[] bArr = this.f15809b;
        if (bArr != null) {
            this.f15810c.put(bArr);
            this.f15809b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f15808a.close();
            m17639i();
        } catch (Throwable th2) {
            this.f15808a.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m17637g();
        this.f15808a.flush();
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        do {
            int i14 = i12 - i13;
            int i15 = i11 + i13;
            int i16 = this.f15811d;
            if (i16 == 0 && i14 >= this.f15809b.length) {
                this.f15808a.write(bArr, i15, i14);
                return;
            }
            int iMin = Math.min(i14, this.f15809b.length - i16);
            System.arraycopy(bArr, i15, this.f15809b, this.f15811d, iMin);
            this.f15811d += iMin;
            i13 += iMin;
            m17638h();
        } while (i13 < i12);
    }
}
