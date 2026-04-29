package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.dd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25656dd {

    /* renamed from: a */
    private long[] f98144a;

    /* renamed from: b */
    private int f98145b;

    /* renamed from: c */
    private int f98146c;

    /* renamed from: d */
    private int f98147d;

    /* renamed from: e */
    private boolean f98148e;

    /* renamed from: f */
    private final double f98149f;

    public C25656dd() {
        this(0, 1);
    }

    /* renamed from: a */
    public final boolean m104937a(long j11) {
        if (j11 == 0) {
            boolean z11 = !this.f98148e;
            this.f98148e = true;
            return z11;
        }
        long[] jArr = this.f98144a;
        int i11 = this.f98146c;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j12 = jArr[iM104902a];
        while (j12 != 0) {
            if (j12 == j11) {
                return false;
            }
            iM104902a = (iM104902a + 1) & i11;
            j12 = jArr[iM104902a];
        }
        if (this.f98145b == this.f98147d) {
            m104931a(iM104902a, j11);
        } else {
            jArr[iM104902a] = j11;
        }
        this.f98145b++;
        return true;
    }

    /* renamed from: b */
    public final boolean m104938b(long j11) {
        if (j11 == 0) {
            return this.f98148e;
        }
        long[] jArr = this.f98144a;
        int i11 = this.f98146c;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j12 = jArr[iM104902a];
        while (j12 != 0) {
            if (j12 == j11) {
                return true;
            }
            iM104902a = (iM104902a + 1) & i11;
            j12 = jArr[iM104902a];
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m104939c(long j11) {
        if (j11 == 0) {
            boolean z11 = this.f98148e;
            this.f98148e = false;
            return z11;
        }
        long[] jArr = this.f98144a;
        int i11 = this.f98146c;
        int iM104902a = C25649cx.f98113a.m104902a(j11) & i11;
        long j12 = jArr[iM104902a];
        while (j12 != 0) {
            if (j12 == j11) {
                m104933b(iM104902a);
                return true;
            }
            iM104902a = (iM104902a + 1) & i11;
            j12 = jArr[iM104902a];
        }
        return false;
    }

    public C25656dd(int i11) {
        this.f98144a = new long[0];
        this.f98149f = 0.75d;
        m104936a(i11);
    }

    public /* synthetic */ C25656dd(int i11, int i12) {
        this((i12 & 1) != 0 ? 4 : i11);
    }

    /* renamed from: b */
    private final void m104933b(int i11) {
        int i12;
        long j11;
        long[] jArr = this.f98144a;
        int i13 = this.f98146c;
        while (true) {
            int i14 = 0;
            do {
                i14++;
                i12 = (i11 + i14) & i13;
                j11 = jArr[i12];
                if (j11 == 0) {
                    jArr[i11] = 0;
                    this.f98145b--;
                    return;
                }
            } while (((i12 - C25649cx.f98113a.m104902a(j11)) & i13) < i14);
            jArr[i11] = j11;
            i11 = i12;
        }
    }

    /* renamed from: c */
    private final void m104934c(int i11) {
        long[] jArr = this.f98144a;
        try {
            this.f98144a = new long[i11 + 1];
            this.f98147d = C25649cx.f98113a.m104903b(i11, this.f98149f);
            this.f98146c = i11 - 1;
        } catch (OutOfMemoryError e11) {
            this.f98144a = jArr;
            C35677v0 c35677v0 = C35677v0.f133720a;
            String str = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(m104935a()), Integer.valueOf(i11)}, 2));
            C35645f0.m144275o(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e11);
        }
    }

    /* renamed from: a */
    public final void m104936a(int i11) {
        if (i11 > this.f98147d) {
            long[] jArr = this.f98144a;
            m104934c(C25649cx.f98113a.m104900a(i11, this.f98149f));
            if (m104935a() != 0) {
                m104932a(jArr);
            }
        }
    }

    /* renamed from: a */
    public final int m104935a() {
        return this.f98145b + (this.f98148e ? 1 : 0);
    }

    /* renamed from: a */
    private final void m104932a(long[] jArr) {
        int i11;
        long[] jArr2 = this.f98144a;
        int i12 = this.f98146c;
        int length = jArr.length - 1;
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
            }
        }
    }

    /* renamed from: a */
    private final void m104931a(int i11, long j11) {
        long[] jArr = this.f98144a;
        m104934c(C25649cx.f98113a.m104901a(this.f98146c + 1, m104935a(), this.f98149f));
        jArr[i11] = j11;
        m104932a(jArr);
    }
}
