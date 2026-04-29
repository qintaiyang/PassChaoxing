package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4900g extends FilterInputStream {

    /* renamed from: c */
    public static final int f14088c = 2;

    /* renamed from: d */
    public static final byte[] f14089d;

    /* renamed from: e */
    public static final int f14090e;

    /* renamed from: f */
    public static final int f14091f;

    /* renamed from: a */
    public final byte f14092a;

    /* renamed from: b */
    public int f14093b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i9;
        int i10 = this.f14093b;
        int i11 = (i10 < 2 || i10 > (i9 = f14091f)) ? super.read() : i10 == i9 ? this.f14092a : f14089d[i10 - 2] & 255;
        if (i11 != -1) {
            this.f14093b++;
        }
        return i11;
    }

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6129s0, 102, 0, 0, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6125q0, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f14089d = bArr;
        int length = bArr.length;
        f14090e = length;
        f14091f = length + 2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    public C4900g(InputStream inputStream, int i9) {
        super(inputStream);
        if (i9 >= -1 && i9 <= 8) {
            this.f14092a = (byte) i9;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i9);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j9) throws IOException {
        long jSkip = super.skip(j9);
        if (jSkip > 0) {
            this.f14093b = (int) (this.f14093b + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i9, int i10) throws IOException {
        int i11;
        int i12 = this.f14093b;
        int i13 = f14091f;
        if (i12 > i13) {
            i11 = super.read(bArr, i9, i10);
        } else if (i12 == i13) {
            bArr[i9] = this.f14092a;
            i11 = 1;
        } else if (i12 < 2) {
            i11 = super.read(bArr, i9, 2 - i12);
        } else {
            int iMin = Math.min(i13 - i12, i10);
            System.arraycopy(f14089d, this.f14093b - 2, bArr, i9, iMin);
            i11 = iMin;
        }
        if (i11 > 0) {
            this.f14093b += i11;
        }
        return i11;
    }
}
