package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.da */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25653da {

    /* renamed from: a */
    long[] f98122a;

    /* renamed from: b */
    public long[] f98123b;

    /* renamed from: c */
    boolean f98124c;

    /* renamed from: d */
    private int f98125d;

    /* renamed from: e */
    private int f98126e;

    /* renamed from: f */
    private int f98127f;

    /* renamed from: g */
    private double f98128g;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.da$a */
    public interface a {
        /* renamed from: a */
        void mo104786a(long j11, long j12);
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.da$b */
    public static final class b extends Lambda implements InterfaceC39199a<C25651cz> {

        /* renamed from: b */
        final /* synthetic */ Ref.IntRef f98130b;

        /* renamed from: c */
        final /* synthetic */ int f98131c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef, int i11) {
            super(0);
            this.f98130b = intRef;
            this.f98131c = i11;
        }

        @Override // q50.InterfaceC39199a
        @Nullable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C25651cz invoke() {
            Ref.IntRef intRef = this.f98130b;
            int i11 = intRef.element;
            if (i11 < this.f98131c) {
                intRef.element = i11 + 1;
                while (true) {
                    Ref.IntRef intRef2 = this.f98130b;
                    int i12 = intRef2.element;
                    if (i12 >= this.f98131c) {
                        break;
                    }
                    C25653da c25653da = C25653da.this;
                    long j11 = c25653da.f98122a[i12];
                    if (j11 != 0) {
                        return C25657de.m104941a(j11, c25653da.f98123b[i12]);
                    }
                    intRef2.element = i12 + 1;
                }
            }
            Ref.IntRef intRef3 = this.f98130b;
            int i13 = intRef3.element;
            int i14 = this.f98131c;
            if (i13 != i14) {
                return null;
            }
            C25653da c25653da2 = C25653da.this;
            if (!c25653da2.f98124c) {
                return null;
            }
            intRef3.element = i13 + 1;
            return C25657de.m104941a(0L, c25653da2.f98123b[i14]);
        }
    }

    public C25653da() {
        this(0, 1);
    }

    /* renamed from: a */
    public final boolean m104915a() {
        return m104919d() == 0;
    }

    /* renamed from: b */
    public final long m104916b(long j11) {
        int iM104911a = m104911a(j11);
        if (iM104911a != -1) {
            return this.f98123b[iM104911a];
        }
        throw new IllegalArgumentException(("Unknown key " + j11).toString());
    }

    /* renamed from: c */
    public final void m104918c() {
        this.f98125d = 0;
        this.f98124c = false;
        m104910b(C25649cx.f98113a.m104900a(4, this.f98128g));
    }

    public C25653da(int i11) {
        this.f98122a = new long[0];
        this.f98123b = new long[0];
        this.f98128g = 0.75d;
        m104913a(i11);
    }

    /* renamed from: a */
    public final long m104912a(long j11, long j12) {
        int i11 = this.f98126e;
        if (j11 == 0) {
            this.f98124c = true;
            long[] jArr = this.f98123b;
            int i12 = i11 + 1;
            long j13 = jArr[i12];
            jArr[i12] = j12;
            return j13;
        }
        long[] jArr2 = this.f98122a;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j14 = jArr2[iM104902a];
        while (j14 != 0) {
            if (j14 == j11) {
                long[] jArr3 = this.f98123b;
                long j15 = jArr3[iM104902a];
                jArr3[iM104902a] = j12;
                return j15;
            }
            iM104902a = (iM104902a + 1) & i11;
            j14 = jArr2[iM104902a];
        }
        if (this.f98125d == this.f98127f) {
            m104908a(iM104902a, j11, j12);
        } else {
            int i13 = iM104902a;
            jArr2[i13] = j11;
            this.f98123b[i13] = j12;
        }
        this.f98125d++;
        return 0L;
    }

    /* renamed from: d */
    public final int m104919d() {
        return this.f98125d + (this.f98124c ? 1 : 0);
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC36625m<C25651cz> m104917b() {
        int i11 = this.f98126e + 1;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        return SequencesKt__SequencesKt.m149294u(new b(intRef, i11));
    }

    public /* synthetic */ C25653da(int i11, int i12) {
        this((i12 & 1) != 0 ? 4 : i11);
    }

    /* renamed from: b */
    private final void m104910b(int i11) {
        long[] jArr = this.f98122a;
        long[] jArr2 = this.f98123b;
        int i12 = i11 + 1;
        try {
            this.f98122a = new long[i12];
            this.f98123b = new long[i12];
            this.f98127f = C25649cx.f98113a.m104903b(i11, this.f98128g);
            this.f98126e = i11 - 1;
        } catch (OutOfMemoryError e11) {
            this.f98122a = jArr;
            this.f98123b = jArr2;
            C35677v0 c35677v0 = C35677v0.f133720a;
            String str = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f98126e + 1), Integer.valueOf(i11)}, 2));
            C35645f0.m144275o(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e11);
        }
    }

    /* renamed from: a */
    public final int m104911a(long j11) {
        if (j11 == 0) {
            if (this.f98124c) {
                return this.f98126e + 1;
            }
            return -1;
        }
        long[] jArr = this.f98122a;
        int i11 = this.f98126e;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j12 = jArr[iM104902a];
        while (j12 != 0) {
            if (j12 == j11) {
                return iM104902a;
            }
            iM104902a = (iM104902a + 1) & i11;
            j12 = jArr[iM104902a];
        }
        return -1;
    }

    /* renamed from: a */
    public final void m104914a(@NotNull a forEachCallback) {
        long j11;
        C35645f0.m144276p(forEachCallback, "forEachCallback");
        int i11 = this.f98126e + 1;
        int i12 = -1;
        while (true) {
            if (i12 < i11) {
                do {
                    i12++;
                    if (i12 < i11) {
                        j11 = this.f98122a[i12];
                    }
                } while (j11 == 0);
                forEachCallback.mo104786a(j11, this.f98123b[i12]);
            }
            if (i12 != i11 || !this.f98124c) {
                return;
            }
            i12++;
            forEachCallback.mo104786a(0L, this.f98123b[i11]);
        }
    }

    /* renamed from: a */
    public final void m104913a(int i11) {
        if (i11 > this.f98127f) {
            long[] jArr = this.f98122a;
            long[] jArr2 = this.f98123b;
            m104910b(C25649cx.f98113a.m104900a(i11, this.f98128g));
            if (m104915a()) {
                return;
            }
            m104909a(jArr, jArr2);
        }
    }

    /* renamed from: a */
    private final void m104909a(long[] jArr, long[] jArr2) {
        int i11;
        long[] jArr3 = this.f98122a;
        long[] jArr4 = this.f98123b;
        int i12 = this.f98126e;
        int length = jArr.length - 1;
        jArr3[jArr3.length - 1] = jArr[length];
        jArr4[jArr4.length - 1] = jArr2[length];
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            long j11 = jArr[length];
            if (j11 != 0) {
                int iM104902a = C25649cx.f98113a.m104902a(j11);
                while (true) {
                    i11 = iM104902a & i12;
                    if (jArr3[i11] == 0) {
                        break;
                    } else {
                        iM104902a = i11 + 1;
                    }
                }
                jArr3[i11] = j11;
                jArr4[i11] = jArr2[length];
            }
        }
    }

    /* renamed from: a */
    private final void m104908a(int i11, long j11, long j12) {
        long[] jArr = this.f98122a;
        long[] jArr2 = this.f98123b;
        m104910b(C25649cx.f98113a.m104901a(this.f98126e + 1, m104919d(), this.f98128g));
        jArr[i11] = j11;
        jArr2[i11] = j12;
        m104909a(jArr, jArr2);
    }
}
