package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41577u;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cs */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25644cs {

    /* renamed from: a */
    final int f98080a;

    /* renamed from: b */
    final int f98081b;

    /* renamed from: c */
    public final int f98082c;

    /* renamed from: d */
    final boolean f98083d;

    /* renamed from: e */
    final int f98084e;

    /* renamed from: f */
    final byte[] f98085f;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cs$a */
    public static final class a extends Lambda implements InterfaceC39210l<Integer, C25654db<? extends C25629cd>> {
        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C25654db<C25629cd> m104861a(int i11) {
            C25644cs c25644cs = C25644cs.this;
            int i12 = (c25644cs.f98081b * i11) + c25644cs.f98080a;
            long jM104860b = c25644cs.m104860b(i11);
            C25644cs c25644cs2 = C25644cs.this;
            return C25657de.m104942a(jM104860b, new C25629cd(c25644cs2.f98085f, i12, c25644cs2.f98084e, c25644cs2.f98083d));
        }

        @Override // q50.InterfaceC39210l
        public /* synthetic */ C25654db<? extends C25629cd> invoke(Integer num) {
            return m104861a(num.intValue());
        }
    }

    @Nullable
    /* renamed from: a */
    public final C25629cd m104857a(long j11) {
        int iM104859b = m104859b(j11);
        if (iM104859b < 0) {
            return null;
        }
        return m104856a(iM104859b);
    }

    /* renamed from: b */
    public final int m104859b(long j11) {
        int i11 = this.f98082c - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            long jM104860b = m104860b(i13);
            if (jM104860b < j11) {
                i12 = i13 + 1;
            } else {
                if (jM104860b <= j11) {
                    return i13;
                }
                i11 = i13 - 1;
            }
        }
        return ~i12;
    }

    public C25644cs(boolean z11, int i11, @NotNull byte[] sortedEntries) {
        C35645f0.m144276p(sortedEntries, "sortedEntries");
        this.f98083d = z11;
        this.f98084e = i11;
        this.f98085f = sortedEntries;
        int i12 = z11 ? 8 : 4;
        this.f98080a = i12;
        int i13 = i12 + i11;
        this.f98081b = i13;
        this.f98082c = sortedEntries.length / i13;
    }

    @NotNull
    /* renamed from: a */
    public final C25629cd m104856a(int i11) {
        return new C25629cd(this.f98085f, (i11 * this.f98081b) + this.f98080a, this.f98084e, this.f98083d);
    }

    /* renamed from: b */
    public final long m104860b(int i11) {
        int i12 = i11 * this.f98081b;
        if (this.f98083d) {
            return C25630ce.m104769c(this.f98085f, i12);
        }
        return C25630ce.m104768b(this.f98085f, i12);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC36625m<C25654db<C25629cd>> m104858a() {
        return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(C41577u.m168316W1(0, this.f98082c)), new a());
    }
}
