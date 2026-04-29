package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.alibaba.fastjson2.InterfaceC3877j;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5426g extends FilterInputStream {

    /* renamed from: c */
    public static final int f15815c = 2;

    /* renamed from: d */
    public static final byte[] f15816d;

    /* renamed from: e */
    public static final int f15817e;

    /* renamed from: f */
    public static final int f15818f;

    /* renamed from: a */
    public final byte f15819a;

    /* renamed from: b */
    public int f15820b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i11;
        int i12 = this.f15820b;
        int i13 = (i12 < 2 || i12 > (i11 = f15818f)) ? super.read() : i12 == i11 ? this.f15819a : f15816d[i12 - 2] & 255;
        if (i13 != -1) {
            this.f15820b++;
        }
        return i13;
    }

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7856s0, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f15816d = bArr;
        int length = bArr.length;
        f15817e = length;
        f15818f = length + 2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    public C5426g(InputStream inputStream, int i11) {
        super(inputStream);
        if (i11 >= -1 && i11 <= 8) {
            this.f15819a = (byte) i11;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long jSkip = super.skip(j11);
        if (jSkip > 0) {
            this.f15820b = (int) (this.f15820b + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14 = this.f15820b;
        int i15 = f15818f;
        if (i14 > i15) {
            i13 = super.read(bArr, i11, i12);
        } else if (i14 == i15) {
            bArr[i11] = this.f15819a;
            i13 = 1;
        } else if (i14 < 2) {
            i13 = super.read(bArr, i11, 2 - i14);
        } else {
            int iMin = Math.min(i15 - i14, i12);
            System.arraycopy(f15816d, this.f15820b - 2, bArr, i11, iMin);
            i13 = iMin;
        }
        if (i13 > 0) {
            this.f15820b += i13;
        }
        return i13;
    }
}
