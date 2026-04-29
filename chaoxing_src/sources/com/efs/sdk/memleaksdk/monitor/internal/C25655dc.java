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

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.dc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25655dc<T> {

    /* renamed from: c */
    boolean f98136c;

    /* renamed from: d */
    private int f98137d;

    /* renamed from: e */
    private int f98138e;

    /* renamed from: f */
    private int f98139f;

    /* renamed from: a */
    long[] f98134a = new long[0];

    /* renamed from: b */
    T[] f98135b = (T[]) new Object[0];

    /* renamed from: g */
    private double f98140g = 0.75d;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.dc$a */
    public static final class a extends Lambda implements InterfaceC39199a<C25654db<? extends T>> {

        /* renamed from: b */
        final /* synthetic */ Ref.IntRef f98142b;

        /* renamed from: c */
        final /* synthetic */ int f98143c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, int i11) {
            super(0);
            this.f98142b = intRef;
            this.f98143c = i11;
        }

        @Override // q50.InterfaceC39199a
        @Nullable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C25654db<T> invoke() {
            Ref.IntRef intRef = this.f98142b;
            int i11 = intRef.element;
            if (i11 < this.f98143c) {
                intRef.element = i11 + 1;
                while (true) {
                    Ref.IntRef intRef2 = this.f98142b;
                    int i12 = intRef2.element;
                    if (i12 >= this.f98143c) {
                        break;
                    }
                    C25655dc c25655dc = C25655dc.this;
                    long j11 = c25655dc.f98134a[i12];
                    if (j11 != 0) {
                        T t11 = c25655dc.f98135b[i12];
                        C35645f0.m144273m(t11);
                        return C25657de.m104942a(j11, t11);
                    }
                    intRef2.element = i12 + 1;
                }
            }
            Ref.IntRef intRef3 = this.f98142b;
            int i13 = intRef3.element;
            int i14 = this.f98143c;
            if (i13 != i14) {
                return null;
            }
            C25655dc c25655dc2 = C25655dc.this;
            if (!c25655dc2.f98136c) {
                return null;
            }
            intRef3.element = i13 + 1;
            T t12 = c25655dc2.f98135b[i14];
            C35645f0.m144273m(t12);
            return C25657de.m104942a(0L, t12);
        }
    }

    /* renamed from: a */
    public final boolean m104927a() {
        return m104929c() == 0;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC36625m<C25654db<T>> m104928b() {
        int i11 = this.f98138e + 1;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        return SequencesKt__SequencesKt.m149294u(new a(intRef, i11));
    }

    @Nullable
    /* renamed from: a */
    public final T m104925a(long j11, T t11) {
        int i11 = this.f98138e;
        if (j11 == 0) {
            this.f98136c = true;
            T[] tArr = this.f98135b;
            int i12 = i11 + 1;
            T t12 = tArr[i12];
            tArr[i12] = t11;
            return t12;
        }
        long[] jArr = this.f98134a;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j12 = jArr[iM104902a];
        while (j12 != 0) {
            if (j12 == j11) {
                T[] tArr2 = this.f98135b;
                T t13 = tArr2[iM104902a];
                tArr2[iM104902a] = t11;
                return t13;
            }
            iM104902a = (iM104902a + 1) & i11;
            j12 = jArr[iM104902a];
        }
        if (this.f98137d == this.f98139f) {
            m104921a(iM104902a, j11, t11);
        } else {
            jArr[iM104902a] = j11;
            this.f98135b[iM104902a] = t11;
        }
        this.f98137d++;
        return null;
    }

    /* renamed from: c */
    public final int m104929c() {
        return this.f98137d + (this.f98136c ? 1 : 0);
    }

    public C25655dc() {
        m104926a(4);
    }

    /* renamed from: b */
    private final void m104923b(int i11) {
        long[] jArr = this.f98134a;
        T[] tArr = this.f98135b;
        int i12 = i11 + 1;
        try {
            this.f98134a = new long[i12];
            this.f98135b = (T[]) new Object[i12];
            this.f98139f = C25649cx.f98113a.m104903b(i11, this.f98140g);
            this.f98138e = i11 - 1;
        } catch (OutOfMemoryError e11) {
            this.f98134a = jArr;
            this.f98135b = tArr;
            C35677v0 c35677v0 = C35677v0.f133720a;
            String str = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f98138e + 1), Integer.valueOf(i11)}, 2));
            C35645f0.m144275o(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e11);
        }
    }

    @Nullable
    /* renamed from: a */
    public final T m104924a(long j11) {
        if (j11 == 0) {
            if (this.f98136c) {
                return this.f98135b[this.f98138e + 1];
            }
            return null;
        }
        long[] jArr = this.f98134a;
        int i11 = this.f98138e;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j12 = jArr[iM104902a];
        while (j12 != 0) {
            if (j12 == j11) {
                return this.f98135b[iM104902a];
            }
            iM104902a = (iM104902a + 1) & i11;
            j12 = jArr[iM104902a];
        }
        return null;
    }

    /* renamed from: a */
    public final void m104926a(int i11) {
        if (i11 > this.f98139f) {
            long[] jArr = this.f98134a;
            T[] tArr = this.f98135b;
            m104923b(C25649cx.f98113a.m104900a(i11, this.f98140g));
            if (m104927a()) {
                return;
            }
            m104922a(jArr, tArr);
        }
    }

    /* renamed from: a */
    private final void m104922a(long[] jArr, T[] tArr) {
        int i11;
        long[] jArr2 = this.f98134a;
        T[] tArr2 = this.f98135b;
        int i12 = this.f98138e;
        int length = jArr.length - 1;
        jArr2[jArr2.length - 1] = jArr[length];
        tArr2[tArr2.length - 1] = tArr[length];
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
                    if (jArr2[i11] == 0) {
                        break;
                    } else {
                        iM104902a = i11 + 1;
                    }
                }
                jArr2[i11] = j11;
                tArr2[i11] = tArr[length];
            }
        }
    }

    /* renamed from: a */
    private final void m104921a(int i11, long j11, T t11) {
        long[] jArr = this.f98134a;
        T[] tArr = this.f98135b;
        m104923b(C25649cx.f98113a.m104901a(this.f98138e + 1, m104929c(), this.f98140g));
        jArr[i11] = j11;
        tArr[i11] = t11;
        m104922a(jArr, tArr);
    }
}
