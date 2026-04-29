package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25629cd {

    /* renamed from: a */
    private final int f97927a;

    /* renamed from: b */
    private int f97928b;

    /* renamed from: c */
    private final byte[] f97929c;

    /* renamed from: d */
    private final int f97930d;

    /* renamed from: e */
    private final boolean f97931e;

    /* renamed from: a */
    public final byte m104762a() {
        int i11 = this.f97928b;
        this.f97928b = i11 + 1;
        int i12 = this.f97927a;
        if (i11 >= 0 && i12 >= i11) {
            return this.f97929c[this.f97930d + i11];
        }
        throw new IllegalArgumentException(("Index " + i11 + " should be between 0 and " + this.f97927a).toString());
    }

    public C25629cd(@NotNull byte[] array, int i11, int i12, boolean z11) {
        C35645f0.m144276p(array, "array");
        this.f97929c = array;
        this.f97930d = i11;
        this.f97931e = z11;
        this.f97927a = i12 - 1;
    }

    /* renamed from: b */
    public final long m104764b() {
        return this.f97931e ? m104766d() : m104765c();
    }

    /* renamed from: c */
    public final int m104765c() {
        int i11 = this.f97928b;
        this.f97928b = i11 + 4;
        if (i11 >= 0 && i11 <= this.f97927a - 3) {
            return C25630ce.m104768b(this.f97929c, this.f97930d + i11);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i11);
        sb2.append(" should be between 0 and ");
        sb2.append(this.f97927a - 3);
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    /* renamed from: d */
    public final long m104766d() {
        int i11 = this.f97928b;
        this.f97928b = i11 + 8;
        if (i11 >= 0 && i11 <= this.f97927a - 7) {
            return C25630ce.m104769c(this.f97929c, this.f97930d + i11);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i11);
        sb2.append(" should be between 0 and ");
        sb2.append(this.f97927a - 7);
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    /* renamed from: a */
    public final long m104763a(int i11) {
        int i12 = this.f97928b;
        this.f97928b = i12 + i11;
        if (i12 >= 0 && i12 <= this.f97927a - (i11 - 1)) {
            int i13 = this.f97930d + i12;
            byte[] bArr = this.f97929c;
            int i14 = (i11 - 1) * 8;
            long j11 = 0;
            while (i14 >= 8) {
                j11 |= (255 & bArr[i13]) << i14;
                i14 -= 8;
                i13++;
            }
            return (bArr[i13] & 255) | j11;
        }
        throw new IllegalArgumentException(("Index " + i12 + " should be between 0 and " + (this.f97927a - (i11 - 1))).toString());
    }
}
