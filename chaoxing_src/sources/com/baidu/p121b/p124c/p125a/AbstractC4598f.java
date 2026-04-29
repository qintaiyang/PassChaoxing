package com.baidu.p121b.p124c.p125a;

import java.security.InvalidKeyException;

/* renamed from: com.baidu.b.c.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
abstract class AbstractC4598f {

    /* renamed from: b */
    final C4594b f10102b;

    /* renamed from: c */
    final int f10103c;

    /* renamed from: d */
    byte[] f10104d;

    /* renamed from: a */
    public abstract void mo12481a();

    /* renamed from: a */
    public abstract void mo12482a(boolean z11, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException;

    /* renamed from: a */
    public abstract void mo12483a(byte[] bArr, int i11, int i12, byte[] bArr2, int i13);

    /* renamed from: b */
    public abstract void mo12484b();

    /* renamed from: b */
    public abstract void mo12485b(byte[] bArr, int i11, int i12, byte[] bArr2, int i13);

    /* renamed from: c */
    public abstract void mo12486c();

    /* renamed from: c */
    public void m12492c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        mo12483a(bArr, i11, i12, bArr2, i13);
    }

    public AbstractC4598f(C4594b c4594b) {
        this.f10102b = c4594b;
        this.f10103c = c4594b.m12474a();
    }

    /* renamed from: d */
    public void m12493d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        mo12485b(bArr, i11, i12, bArr2, i13);
    }
}
