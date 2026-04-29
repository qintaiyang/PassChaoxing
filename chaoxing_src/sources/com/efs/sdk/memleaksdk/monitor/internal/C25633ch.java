package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ch */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25633ch {

    /* renamed from: a */
    private int f97948a;

    /* renamed from: b */
    private final AbstractC25599ba.a.AbstractC42190a.b f97949b;

    /* renamed from: c */
    private final int f97950c;

    /* renamed from: a */
    public final long m104790a() {
        long jM104787a;
        int i11 = this.f97950c;
        if (i11 == 1) {
            jM104787a = this.f97949b.f97699a[this.f97948a];
        } else if (i11 == 2) {
            jM104787a = m104787a(this.f97948a, this.f97949b.f97699a);
        } else if (i11 == 4) {
            jM104787a = m104788b(this.f97948a, this.f97949b.f97699a);
        } else {
            if (i11 != 8) {
                throw new IllegalStateException("ID Length must be 1, 2, 4, or 8");
            }
            jM104787a = m104789c(this.f97948a, this.f97949b.f97699a);
        }
        this.f97948a += this.f97950c;
        return jM104787a;
    }

    public C25633ch(@NotNull AbstractC25599ba.a.AbstractC42190a.b record, int i11) {
        C35645f0.m144276p(record, "record");
        this.f97949b = record;
        this.f97950c = i11;
    }

    /* renamed from: b */
    private final long m104788b(int i11, byte[] bArr) {
        int i12 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24);
        return (bArr[i11 + 3] & 255) | i12 | ((bArr[i11 + 2] & 255) << 8);
    }

    /* renamed from: c */
    private final long m104789c(int i11, byte[] bArr) {
        return (bArr[i11 + 7] & 255) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
    }

    /* renamed from: a */
    public final void m104791a(int i11) {
        this.f97948a += i11;
    }

    /* renamed from: a */
    private final long m104787a(int i11, byte[] bArr) {
        return ((bArr[i11] & 255) << 8) | (bArr[i11 + 1] & 255);
    }
}
