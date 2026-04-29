package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25587ap;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25627cb;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25616br;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.C35467d2;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35402o0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25600bb {

    /* renamed from: c */
    @NotNull
    public static final a f97731c = new a(0);

    /* renamed from: f */
    private static final int f97732f;

    /* renamed from: g */
    private static final int f97733g;

    /* renamed from: h */
    private static final int f97734h;

    /* renamed from: i */
    private static final int f97735i;

    /* renamed from: j */
    private static final int f97736j;

    /* renamed from: k */
    private static final int f97737k;

    /* renamed from: l */
    private static final int f97738l;

    /* renamed from: m */
    private static final int f97739m;

    /* renamed from: n */
    private static final int f97740n;

    /* renamed from: o */
    private static final int f97741o;

    /* renamed from: p */
    private static final int f97742p;

    /* renamed from: q */
    private static final int f97743q;

    /* renamed from: r */
    private static final int f97744r;

    /* renamed from: s */
    private static final int f97745s;

    /* renamed from: a */
    public long f97746a;

    /* renamed from: b */
    final int[] f97747b;

    /* renamed from: d */
    private final int f97748d;

    /* renamed from: e */
    private final InterfaceC25668n f97749e;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bb$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC25587ap.n m104685a() {
        return new AbstractC25587ap.n(m104683N());
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC25587ap.e m104689b() {
        return new AbstractC25587ap.e(m104683N(), m104683N());
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC25587ap.f m104692c() {
        return new AbstractC25587ap.f(m104683N(), m104676G(), m104676G());
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC25587ap.d m104694d() {
        return new AbstractC25587ap.d(m104683N(), m104676G(), m104676G());
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC25587ap.i m104696e() {
        return new AbstractC25587ap.i(m104683N(), m104676G());
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC25587ap.k m104698f() {
        return new AbstractC25587ap.k(m104683N());
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC25587ap.l m104700g() {
        return new AbstractC25587ap.l(m104683N(), m104676G());
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC25587ap.h m104702h() {
        return new AbstractC25587ap.h(m104683N());
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC25587ap.m m104704i() {
        return new AbstractC25587ap.m(m104683N(), m104676G(), m104676G());
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC25587ap.c m104706j() {
        return new AbstractC25587ap.c(m104683N());
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC25587ap.b m104708k() {
        return new AbstractC25587ap.b(m104683N());
    }

    static {
        EnumC25616br enumC25616br = EnumC25616br.BOOLEAN;
        f97732f = enumC25616br.f97888j;
        EnumC25616br enumC25616br2 = EnumC25616br.CHAR;
        f97733g = enumC25616br2.f97888j;
        EnumC25616br enumC25616br3 = EnumC25616br.BYTE;
        f97734h = enumC25616br3.f97888j;
        EnumC25616br enumC25616br4 = EnumC25616br.SHORT;
        f97735i = enumC25616br4.f97888j;
        EnumC25616br enumC25616br5 = EnumC25616br.INT;
        f97736j = enumC25616br5.f97888j;
        EnumC25616br enumC25616br6 = EnumC25616br.LONG;
        f97737k = enumC25616br6.f97888j;
        f97738l = enumC25616br.f97887i;
        f97739m = enumC25616br2.f97887i;
        f97740n = EnumC25616br.FLOAT.f97887i;
        f97741o = EnumC25616br.DOUBLE.f97887i;
        f97742p = enumC25616br3.f97887i;
        f97743q = enumC25616br4.f97887i;
        f97744r = enumC25616br5.f97887i;
        f97745s = enumC25616br6.f97887i;
    }

    public C25600bb(@NotNull C25595ax header, @NotNull InterfaceC25668n source) {
        C35645f0.m144276p(header, "header");
        C35645f0.m144276p(source, "source");
        this.f97749e = source;
        int i11 = header.f97659c;
        this.f97748d = i11;
        EnumC25616br.a aVar = EnumC25616br.f97883k;
        Map mapM142649o0 = C35391k1.m142649o0(EnumC25616br.f97885m, C35632j1.m144207a(2, Integer.valueOf(i11)));
        Object objM142801j1 = C35402o0.m142801j1(mapM142649o0.keySet());
        C35645f0.m144273m(objM142801j1);
        int iIntValue = ((Number) objM142801j1).intValue() + 1;
        int[] iArr = new int[iIntValue];
        for (int i12 = 0; i12 < iIntValue; i12++) {
            Integer num = (Integer) mapM142649o0.get(Integer.valueOf(i12));
            iArr[i12] = num != null ? num.intValue() : 0;
        }
        this.f97747b = iArr;
    }

    /* renamed from: A */
    public final void m104670A() throws IOException {
        m104687a(this.f97748d + f97736j);
        int iM104676G = m104676G();
        int i11 = this.f97748d;
        m104687a(i11 + (iM104676G * i11));
    }

    /* renamed from: B */
    public final void m104671B() throws IOException {
        m104687a(this.f97748d + f97736j);
        m104687a(m104676G() * this.f97747b[m104674E()]);
    }

    /* renamed from: C */
    public final void m104672C() throws IOException {
        int i11 = this.f97748d;
        m104687a(i11 + i11);
    }

    /* renamed from: F */
    public final short m104675F() {
        this.f97746a += f97735i;
        return this.f97749e.mo105004d();
    }

    /* renamed from: G */
    public final int m104676G() {
        this.f97746a += f97736j;
        return this.f97749e.mo105005e();
    }

    /* renamed from: H */
    public final long m104677H() {
        this.f97746a += f97737k;
        return this.f97749e.mo105006f();
    }

    /* renamed from: I */
    public final byte m104678I() {
        this.f97746a += f97734h;
        return this.f97749e.mo105002c();
    }

    /* renamed from: J */
    public final boolean m104679J() {
        this.f97746a += f97732f;
        return this.f97749e.mo105002c() != 0;
    }

    /* renamed from: K */
    public final char m104680K() {
        return m104686a(f97733g, C36665e.f136437d).charAt(0);
    }

    /* renamed from: L */
    public final float m104681L() {
        C35682y c35682y = C35682y.f133730a;
        return Float.intBitsToFloat(m104676G());
    }

    /* renamed from: M */
    public final double m104682M() {
        C35676v c35676v = C35676v.f133712a;
        return Double.longBitsToDouble(m104677H());
    }

    /* renamed from: N */
    public final long m104683N() {
        int iM104678I;
        int i11 = this.f97748d;
        if (i11 == 1) {
            iM104678I = m104678I();
        } else if (i11 == 2) {
            iM104678I = m104675F();
        } else {
            if (i11 != 4) {
                if (i11 == 8) {
                    return m104677H();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            iM104678I = m104676G();
        }
        return iM104678I;
    }

    /* renamed from: a */
    public final void m104687a(int i11) throws IOException {
        long j11 = i11;
        this.f97746a += j11;
        this.f97749e.mo105003c(j11);
    }

    @NotNull
    /* renamed from: f */
    public final float[] m104699f(int i11) {
        float[] fArr = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[i12] = m104681L();
        }
        return fArr;
    }

    @NotNull
    /* renamed from: g */
    public final double[] m104701g(int i11) {
        double[] dArr = new double[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            dArr[i12] = m104682M();
        }
        return dArr;
    }

    @NotNull
    /* renamed from: h */
    public final short[] m104703h(int i11) {
        short[] sArr = new short[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            sArr[i12] = m104675F();
        }
        return sArr;
    }

    @NotNull
    /* renamed from: j */
    public final long[] m104707j(int i11) {
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = m104677H();
        }
        return jArr;
    }

    @NotNull
    /* renamed from: k */
    public final byte[] m104709k(int i11) throws IOException {
        long j11 = i11;
        this.f97746a += j11;
        byte[] bArrMo105001b = this.f97749e.mo105001b(j11);
        C35645f0.m144275o(bArrMo105001b, "source.readByteArray(byteCount.toLong())");
        return bArrMo105001b;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC25587ap.a m104710l() {
        return new AbstractC25587ap.a(m104683N());
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC25587ap.j m104711m() {
        return new AbstractC25587ap.j(m104683N());
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC25587ap.p m104712n() {
        return new AbstractC25587ap.p(m104683N());
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC25587ap.g m104713o() {
        return new AbstractC25587ap.g(m104683N(), m104676G(), m104676G());
    }

    @NotNull
    /* renamed from: p */
    public final AbstractC25587ap.o m104714p() {
        return new AbstractC25587ap.o(m104683N());
    }

    @NotNull
    /* renamed from: r */
    public final AbstractC25599ba.a.AbstractC42190a.C42191a m104716r() throws IOException {
        C25600bb c25600bb = this;
        long jM104683N = c25600bb.m104683N();
        int iM104676G = c25600bb.m104676G();
        long jM104683N2 = c25600bb.m104683N();
        long jM104683N3 = c25600bb.m104683N();
        long jM104683N4 = c25600bb.m104683N();
        long jM104683N5 = c25600bb.m104683N();
        c25600bb.m104683N();
        c25600bb.m104683N();
        int iM104676G2 = c25600bb.m104676G();
        int iM104684O = c25600bb.m104684O();
        for (int i11 = 0; i11 < iM104684O; i11++) {
            c25600bb.m104687a(f97735i);
            c25600bb.m104687a(c25600bb.f97747b[c25600bb.m104674E()]);
        }
        int iM104684O2 = c25600bb.m104684O();
        ArrayList arrayList = new ArrayList(iM104684O2);
        int i12 = 0;
        while (i12 < iM104684O2) {
            int i13 = iM104684O2;
            long jM104683N6 = c25600bb.m104683N();
            int iM104674E = c25600bb.m104674E();
            arrayList.add(new AbstractC25599ba.a.AbstractC42190a.C42191a.b(jM104683N6, iM104674E, c25600bb.m104690b(iM104674E)));
            i12++;
            c25600bb = this;
            jM104683N = jM104683N;
            iM104684O2 = i13;
            iM104676G = iM104676G;
        }
        long j11 = jM104683N;
        int i14 = iM104676G;
        int iM104684O3 = m104684O();
        ArrayList arrayList2 = new ArrayList(iM104684O3);
        int i15 = 0;
        while (i15 < iM104684O3) {
            arrayList2.add(new AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a(m104683N(), m104674E()));
            i15++;
            iM104684O3 = iM104684O3;
        }
        return new AbstractC25599ba.a.AbstractC42190a.C42191a(j11, i14, jM104683N2, jM104683N3, jM104683N4, jM104683N5, iM104676G2, arrayList, arrayList2);
    }

    /* renamed from: u */
    public final void m104719u() throws IOException {
        m104687a((f97736j * 2) + (this.f97748d * 7));
        m104720v();
    }

    /* renamed from: y */
    public final void m104723y() throws IOException {
        int i11 = this.f97748d;
        m104687a(f97736j + i11 + i11);
        m104687a(m104676G());
    }

    /* renamed from: z */
    public final void m104724z() throws IOException {
        int i11 = this.f97748d;
        int i12 = f97736j;
        m104687a(i11 + i12 + i11 + i11 + i11 + i11 + i11 + i11 + i12);
        int iM104684O = m104684O();
        for (int i13 = 0; i13 < iM104684O; i13++) {
            m104687a(f97735i);
            m104687a(this.f97747b[m104674E()]);
        }
        int iM104684O2 = m104684O();
        for (int i14 = 0; i14 < iM104684O2; i14++) {
            m104687a(this.f97748d);
            m104687a(this.f97747b[m104674E()]);
        }
        m104687a(m104684O() * (this.f97748d + f97734h));
    }

    /* renamed from: D */
    public final long m104673D() {
        return m104676G() & 4294967295L;
    }

    /* renamed from: E */
    public final int m104674E() {
        return m104678I() & 255;
    }

    /* renamed from: O */
    public final int m104684O() {
        return m104675F() & C35467d2.f133506d;
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC25599ba.a.AbstractC42190a.b m104715q() {
        return new AbstractC25599ba.a.AbstractC42190a.b(m104683N(), m104676G(), m104683N(), m104709k(m104676G()));
    }

    @NotNull
    /* renamed from: s */
    public final AbstractC25599ba.a.AbstractC42190a.d m104717s() {
        long jM104683N = m104683N();
        int iM104676G = m104676G();
        int iM104676G2 = m104676G();
        int iM104674E = m104674E();
        if (iM104674E == f97738l) {
            return new AbstractC25599ba.a.AbstractC42190a.d.C42193a(jM104683N, iM104676G, m104695d(iM104676G2));
        }
        if (iM104674E == f97739m) {
            return new AbstractC25599ba.a.AbstractC42190a.d.c(jM104683N, iM104676G, m104697e(iM104676G2));
        }
        if (iM104674E == f97740n) {
            return new AbstractC25599ba.a.AbstractC42190a.d.e(jM104683N, iM104676G, m104699f(iM104676G2));
        }
        if (iM104674E == f97741o) {
            return new AbstractC25599ba.a.AbstractC42190a.d.C42194d(jM104683N, iM104676G, m104701g(iM104676G2));
        }
        if (iM104674E == f97742p) {
            return new AbstractC25599ba.a.AbstractC42190a.d.b(jM104683N, iM104676G, m104709k(iM104676G2));
        }
        if (iM104674E == f97743q) {
            return new AbstractC25599ba.a.AbstractC42190a.d.h(jM104683N, iM104676G, m104703h(iM104676G2));
        }
        if (iM104674E == f97744r) {
            return new AbstractC25599ba.a.AbstractC42190a.d.f(jM104683N, iM104676G, m104705i(iM104676G2));
        }
        if (iM104674E == f97745s) {
            return new AbstractC25599ba.a.AbstractC42190a.d.g(jM104683N, iM104676G, m104707j(iM104676G2));
        }
        throw new IllegalStateException("Unexpected type " + iM104674E);
    }

    @NotNull
    /* renamed from: t */
    public final AbstractC25599ba.a.AbstractC42190a.c m104718t() {
        return new AbstractC25599ba.a.AbstractC42190a.c(m104683N(), m104676G(), m104683N(), m104693c(m104676G()));
    }

    /* renamed from: v */
    public final void m104720v() throws IOException {
        int iM104684O = m104684O();
        for (int i11 = 0; i11 < iM104684O; i11++) {
            m104687a(EnumC25616br.SHORT.f97888j);
            m104687a(this.f97747b[m104674E()]);
        }
    }

    /* renamed from: w */
    public final void m104721w() throws IOException {
        int iIntValue;
        int iM104684O = m104684O();
        for (int i11 = 0; i11 < iM104684O; i11++) {
            m104687a(this.f97748d);
            int iM104674E = m104674E();
            if (iM104674E == 2) {
                iIntValue = this.f97748d;
            } else {
                EnumC25616br.a aVar = EnumC25616br.f97883k;
                iIntValue = ((Number) C35391k1.m142618K(EnumC25616br.f97885m, Integer.valueOf(iM104674E))).intValue();
            }
            m104687a(iIntValue);
        }
    }

    /* renamed from: x */
    public final void m104722x() throws IOException {
        m104687a((this.f97748d + 1) * m104684O());
    }

    /* renamed from: a */
    public final void m104688a(long j11) throws IOException {
        this.f97746a += j11;
        this.f97749e.mo105003c(j11);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC25627cb m104690b(int i11) {
        if (i11 == 2) {
            return new AbstractC25627cb.i(m104683N());
        }
        if (i11 == f97738l) {
            return new AbstractC25627cb.a(m104679J());
        }
        if (i11 == f97739m) {
            return new AbstractC25627cb.c(m104680K());
        }
        if (i11 == f97740n) {
            return new AbstractC25627cb.f(m104681L());
        }
        if (i11 == f97741o) {
            return new AbstractC25627cb.e(m104682M());
        }
        if (i11 == f97742p) {
            return new AbstractC25627cb.b(m104678I());
        }
        if (i11 == f97743q) {
            return new AbstractC25627cb.j(m104675F());
        }
        if (i11 == f97744r) {
            return new AbstractC25627cb.g(m104676G());
        }
        if (i11 == f97745s) {
            return new AbstractC25627cb.h(m104677H());
        }
        throw new IllegalStateException("Unknown type " + i11);
    }

    @NotNull
    /* renamed from: e */
    public final char[] m104697e(int i11) {
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = m104680K();
        }
        return cArr;
    }

    @NotNull
    /* renamed from: a */
    public final String m104686a(int i11, @NotNull Charset charset) throws IOException {
        C35645f0.m144276p(charset, "charset");
        long j11 = i11;
        this.f97746a += j11;
        String strMo104995a = this.f97749e.mo104995a(j11, charset);
        C35645f0.m144275o(strMo104995a, "source.readString(byteCount.toLong(), charset)");
        return strMo104995a;
    }

    @NotNull
    /* renamed from: c */
    public final long[] m104693c(int i11) {
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = m104683N();
        }
        return jArr;
    }

    @NotNull
    /* renamed from: d */
    public final boolean[] m104695d(int i11) {
        boolean[] zArr = new boolean[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            zArr[i12] = m104678I() != 0;
        }
        return zArr;
    }

    @NotNull
    /* renamed from: i */
    public final int[] m104705i(int i11) {
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = m104676G();
        }
        return iArr;
    }

    @NotNull
    /* renamed from: b */
    public final String m104691b(long j11) throws IOException {
        this.f97746a += j11;
        String strMo104994a = this.f97749e.mo104994a(j11);
        C35645f0.m144275o(strMo104994a, "source.readUtf8(byteCount)");
        return strMo104994a;
    }
}
