package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25627cb;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25616br;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35467d2;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25631cf {

    /* renamed from: a */
    @NotNull
    public static final a f97932a = new a(0);

    /* renamed from: e */
    private static final int f97933e = EnumC25616br.BOOLEAN.f97887i;

    /* renamed from: f */
    private static final int f97934f = EnumC25616br.CHAR.f97887i;

    /* renamed from: g */
    private static final int f97935g = EnumC25616br.FLOAT.f97887i;

    /* renamed from: h */
    private static final int f97936h = EnumC25616br.DOUBLE.f97887i;

    /* renamed from: i */
    private static final int f97937i = EnumC25616br.BYTE.f97887i;

    /* renamed from: j */
    private static final int f97938j = EnumC25616br.SHORT.f97887i;

    /* renamed from: k */
    private static final int f97939k = EnumC25616br.INT.f97887i;

    /* renamed from: l */
    private static final int f97940l = EnumC25616br.LONG.f97887i;

    /* renamed from: b */
    private int f97941b;

    /* renamed from: c */
    private final int f97942c;

    /* renamed from: d */
    private final byte[] f97943d;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cf$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: a */
    private final AbstractC25627cb m104770a(int i11) {
        if (i11 == 2) {
            return new AbstractC25627cb.i(m104777g());
        }
        if (i11 == f97933e) {
            return new AbstractC25627cb.a(m104778h());
        }
        if (i11 == f97934f) {
            return new AbstractC25627cb.c((char) m104775e());
        }
        if (i11 == f97935g) {
            return new AbstractC25627cb.f(m104779i());
        }
        if (i11 == f97936h) {
            return new AbstractC25627cb.e(m104780j());
        }
        if (i11 == f97937i) {
            return new AbstractC25627cb.b(m104772b());
        }
        if (i11 == f97938j) {
            return new AbstractC25627cb.j(m104775e());
        }
        if (i11 == f97939k) {
            return new AbstractC25627cb.g(m104773c());
        }
        if (i11 == f97940l) {
            return new AbstractC25627cb.h(m104774d());
        }
        throw new IllegalStateException("Unknown type " + i11);
    }

    /* renamed from: b */
    private final byte m104772b() {
        byte[] bArr = this.f97943d;
        int i11 = this.f97941b;
        this.f97941b = i11 + 1;
        return bArr[i11];
    }

    /* renamed from: c */
    private final int m104773c() {
        byte[] bArr = this.f97943d;
        int i11 = this.f97941b;
        int i12 = i11 + 1;
        this.f97941b = i12;
        int i13 = (bArr[i11] & 255) << 24;
        int i14 = i11 + 2;
        this.f97941b = i14;
        int i15 = ((bArr[i12] & 255) << 16) | i13;
        int i16 = i11 + 3;
        this.f97941b = i16;
        int i17 = i15 | ((bArr[i14] & 255) << 8);
        this.f97941b = i11 + 4;
        return (bArr[i16] & 255) | i17;
    }

    public C25631cf(int i11, @NotNull byte[] classFieldBytes) {
        C35645f0.m144276p(classFieldBytes, "classFieldBytes");
        this.f97942c = i11;
        this.f97943d = classFieldBytes;
    }

    /* renamed from: d */
    private final long m104774d() {
        byte[] bArr = this.f97943d;
        int i11 = this.f97941b;
        this.f97941b = i11 + 1;
        this.f97941b = i11 + 2;
        long j11 = ((bArr[i11] & 255) << 56) | ((bArr[r2] & 255) << 48);
        this.f97941b = i11 + 3;
        long j12 = j11 | ((bArr[r7] & 255) << 40);
        this.f97941b = i11 + 4;
        long j13 = j12 | ((bArr[r2] & 255) << 32);
        this.f97941b = i11 + 5;
        long j14 = j13 | ((bArr[r7] & 255) << 24);
        this.f97941b = i11 + 6;
        long j15 = j14 | ((bArr[r2] & 255) << 16);
        this.f97941b = i11 + 7;
        long j16 = j15 | ((bArr[r7] & 255) << 8);
        this.f97941b = i11 + 8;
        return (bArr[r2] & 255) | j16;
    }

    /* renamed from: e */
    private final short m104775e() {
        byte[] bArr = this.f97943d;
        int i11 = this.f97941b;
        int i12 = i11 + 1;
        this.f97941b = i12;
        int i13 = (bArr[i11] & 255) << 8;
        this.f97941b = i11 + 2;
        return (short) ((bArr[i12] & 255) | i13);
    }

    /* renamed from: g */
    private final long m104777g() {
        int iM104772b;
        int i11 = this.f97942c;
        if (i11 == 1) {
            iM104772b = m104772b();
        } else if (i11 == 2) {
            iM104772b = m104775e();
        } else {
            if (i11 != 4) {
                if (i11 == 8) {
                    return m104774d();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            iM104772b = m104773c();
        }
        return iM104772b;
    }

    /* renamed from: i */
    private final float m104779i() {
        C35682y c35682y = C35682y.f133730a;
        return Float.intBitsToFloat(m104773c());
    }

    /* renamed from: j */
    private final double m104780j() {
        C35676v c35676v = C35676v.f133712a;
        return Double.longBitsToDouble(m104774d());
    }

    @NotNull
    /* renamed from: b */
    public final List<AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a> m104782b(@NotNull AbstractC25638cm.a indexedClass) {
        C35645f0.m144276p(indexedClass, "indexedClass");
        this.f97941b = indexedClass.f98011c;
        m104771a();
        int iM104775e = m104775e() & C35467d2.f133506d;
        ArrayList arrayList = new ArrayList(iM104775e);
        for (int i11 = 0; i11 < iM104775e; i11++) {
            arrayList.add(new AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a(m104777g(), m104776f()));
        }
        return arrayList;
    }

    /* renamed from: f */
    private final int m104776f() {
        return m104772b() & 255;
    }

    /* renamed from: h */
    private final boolean m104778h() {
        if (m104772b() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m104783c(@NotNull AbstractC25638cm.a indexedClass) {
        C35645f0.m144276p(indexedClass, "indexedClass");
        this.f97941b = indexedClass.f98011c;
        m104771a();
        int iM104775e = m104775e() & C35467d2.f133506d;
        for (int i11 = 0; i11 < iM104775e; i11++) {
            this.f97941b += this.f97942c;
            if (m104776f() == 2) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC25599ba.a.AbstractC42190a.C42191a.b> m104781a(@NotNull AbstractC25638cm.a indexedClass) {
        C35645f0.m144276p(indexedClass, "indexedClass");
        this.f97941b = indexedClass.f98011c;
        int iM104775e = m104775e() & C35467d2.f133506d;
        ArrayList arrayList = new ArrayList(iM104775e);
        for (int i11 = 0; i11 < iM104775e; i11++) {
            long jM104777g = m104777g();
            int iM104776f = m104776f();
            arrayList.add(new AbstractC25599ba.a.AbstractC42190a.C42191a.b(jM104777g, iM104776f, m104770a(iM104776f)));
        }
        return arrayList;
    }

    /* renamed from: a */
    private final void m104771a() {
        int iIntValue;
        int iM104775e = m104775e() & C35467d2.f133506d;
        for (int i11 = 0; i11 < iM104775e; i11++) {
            this.f97941b += this.f97942c;
            int iM104776f = m104776f();
            int i12 = this.f97941b;
            if (iM104776f == 2) {
                iIntValue = this.f97942c;
            } else {
                EnumC25616br.a aVar = EnumC25616br.f97883k;
                iIntValue = ((Number) C35391k1.m142618K(EnumC25616br.f97885m, Integer.valueOf(iM104776f))).intValue();
            }
            this.f97941b = i12 + iIntValue;
        }
    }
}
