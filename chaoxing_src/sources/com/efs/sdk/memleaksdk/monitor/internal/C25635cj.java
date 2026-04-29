package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25587ap;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm;
import com.efs.sdk.memleaksdk.monitor.internal.C25623by;
import com.efs.sdk.memleaksdk.monitor.internal.C25646cu;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25601bc;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25616br;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25615bq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C35467d2;
import kotlin.C35487h2;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25635cj {

    /* renamed from: e */
    @NotNull
    public static final b f97963e = new b(0);

    /* renamed from: a */
    public final C25644cs f97964a;

    /* renamed from: b */
    public final C25644cs f97965b;

    /* renamed from: c */
    public final List<AbstractC25587ap> f97966c;

    /* renamed from: d */
    @NotNull
    public final C25631cf f97967d;

    /* renamed from: f */
    private final int f97968f;

    /* renamed from: g */
    private final C25655dc<String> f97969g;

    /* renamed from: h */
    private final C25653da f97970h;

    /* renamed from: i */
    private final C25644cs f97971i;

    /* renamed from: j */
    private final C25644cs f97972j;

    /* renamed from: k */
    private final C25617bs f97973k;

    /* renamed from: l */
    private final int f97974l;

    /* renamed from: m */
    private final int f97975m;

    /* renamed from: n */
    private final int f97976n;

    /* renamed from: o */
    private final int f97977o;

    /* renamed from: p */
    private final boolean f97978p;

    /* renamed from: q */
    private final int f97979q;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$a */
    public static final class a implements InterfaceC25615bq {

        /* renamed from: b */
        private final int f97980b;

        /* renamed from: c */
        private final int f97981c;

        /* renamed from: d */
        private final int f97982d;

        /* renamed from: e */
        private final C25655dc<String> f97983e;

        /* renamed from: f */
        private final C25653da f97984f;

        /* renamed from: g */
        private final byte[] f97985g;

        /* renamed from: h */
        private int f97986h;

        /* renamed from: i */
        private final C25646cu f97987i;

        /* renamed from: j */
        private final C25646cu f97988j;

        /* renamed from: k */
        private final C25646cu f97989k;

        /* renamed from: l */
        private final C25646cu f97990l;

        /* renamed from: m */
        private final List<AbstractC25587ap> f97991m;

        /* renamed from: n */
        private final int f97992n;

        /* renamed from: o */
        private final int f97993o;

        /* renamed from: p */
        private final int f97994p;

        /* renamed from: q */
        private final int f97995q;

        /* renamed from: r */
        private final int f97996r;

        public a(boolean z11, long j11, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
            this.f97992n = i15;
            this.f97993o = i16;
            this.f97994p = i17;
            this.f97995q = i18;
            this.f97996r = i19;
            int i21 = z11 ? 8 : 4;
            this.f97980b = i21;
            b bVar = C25635cj.f97963e;
            int iM104815a = bVar.m104815a(j11);
            this.f97981c = iM104815a;
            int iM104815a2 = bVar.m104815a(i19);
            this.f97982d = iM104815a2;
            this.f97983e = new C25655dc<>();
            this.f97984f = new C25653da(i11);
            this.f97985g = new byte[i19];
            this.f97987i = new C25646cu(iM104815a + i21 + 4 + i15 + iM104815a2, z11, i11, 0.0d, 8);
            this.f97988j = new C25646cu(iM104815a + i21 + i16, z11, i12, 0.0d, 8);
            this.f97989k = new C25646cu(i21 + iM104815a + i17, z11, i13, 0.0d, 8);
            this.f97990l = new C25646cu(iM104815a + 1 + i18, z11, i14, 0.0d, 8);
            this.f97991m = new ArrayList();
        }

        /* renamed from: a */
        private final void m104813a(C25600bb c25600bb, int i11) {
            int i12 = 1;
            if (1 > i11) {
                return;
            }
            while (true) {
                byte[] bArr = this.f97985g;
                int i13 = this.f97986h;
                this.f97986h = i13 + 1;
                bArr[i13] = c25600bb.m104678I();
                if (i12 == i11) {
                    return;
                } else {
                    i12++;
                }
            }
        }

        /* renamed from: a */
        private final short m104812a() {
            byte[] bArr = this.f97985g;
            int i11 = this.f97986h;
            return (short) ((bArr[i11 - 1] & 255) | ((bArr[i11 - 2] & 255) << 8));
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25615bq
        /* renamed from: a */
        public void mo104747a(@NotNull EnumC25601bc tag, long j11, @NotNull C25600bb reader) throws IOException {
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(reader, "reader");
            switch (C25636ck.f98007a[tag.ordinal()]) {
                case 1:
                    this.f97983e.m104925a(reader.m104683N(), (long) reader.m104691b(j11 - this.f97980b));
                    return;
                case 2:
                    EnumC25616br enumC25616br = EnumC25616br.INT;
                    reader.m104687a(enumC25616br.f97888j);
                    long jM104683N = reader.m104683N();
                    reader.m104687a(enumC25616br.f97888j);
                    this.f97984f.m104912a(jM104683N, reader.m104683N());
                    return;
                case 3:
                    AbstractC25587ap.n nVarM104685a = reader.m104685a();
                    if (nVarM104685a.mo104555a() != 0) {
                        this.f97991m.add(nVarM104685a);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    return;
                case 4:
                    AbstractC25587ap.e eVarM104689b = reader.m104689b();
                    if (eVarM104689b.mo104555a() != 0) {
                        this.f97991m.add(eVarM104689b);
                    }
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    return;
                case 5:
                    AbstractC25587ap.f fVarM104692c = reader.m104692c();
                    if (fVarM104692c.mo104555a() != 0) {
                        this.f97991m.add(fVarM104692c);
                    }
                    C35487h2 c35487h23 = C35487h2.f133515a;
                    return;
                case 6:
                    AbstractC25587ap.d dVarM104694d = reader.m104694d();
                    if (dVarM104694d.mo104555a() != 0) {
                        this.f97991m.add(dVarM104694d);
                    }
                    C35487h2 c35487h24 = C35487h2.f133515a;
                    return;
                case 7:
                    AbstractC25587ap.i iVarM104696e = reader.m104696e();
                    if (iVarM104696e.mo104555a() != 0) {
                        this.f97991m.add(iVarM104696e);
                    }
                    C35487h2 c35487h25 = C35487h2.f133515a;
                    return;
                case 8:
                    AbstractC25587ap.k kVarM104698f = reader.m104698f();
                    if (kVarM104698f.mo104555a() != 0) {
                        this.f97991m.add(kVarM104698f);
                    }
                    C35487h2 c35487h26 = C35487h2.f133515a;
                    return;
                case 9:
                    AbstractC25587ap.l lVarM104700g = reader.m104700g();
                    if (lVarM104700g.mo104555a() != 0) {
                        this.f97991m.add(lVarM104700g);
                    }
                    C35487h2 c35487h27 = C35487h2.f133515a;
                    return;
                case 10:
                    AbstractC25587ap.h hVarM104702h = reader.m104702h();
                    if (hVarM104702h.mo104555a() != 0) {
                        this.f97991m.add(hVarM104702h);
                    }
                    C35487h2 c35487h28 = C35487h2.f133515a;
                    return;
                case 11:
                    AbstractC25587ap.m mVarM104704i = reader.m104704i();
                    if (mVarM104704i.mo104555a() != 0) {
                        this.f97991m.add(mVarM104704i);
                    }
                    C35487h2 c35487h29 = C35487h2.f133515a;
                    return;
                case 12:
                    AbstractC25587ap.c cVarM104706j = reader.m104706j();
                    if (cVarM104706j.mo104555a() != 0) {
                        this.f97991m.add(cVarM104706j);
                    }
                    C35487h2 c35487h210 = C35487h2.f133515a;
                    return;
                case 13:
                    AbstractC25587ap.b bVarM104708k = reader.m104708k();
                    if (bVarM104708k.mo104555a() != 0) {
                        this.f97991m.add(bVarM104708k);
                    }
                    C35487h2 c35487h211 = C35487h2.f133515a;
                    return;
                case 14:
                    AbstractC25587ap.a aVarM104710l = reader.m104710l();
                    if (aVarM104710l.mo104555a() != 0) {
                        this.f97991m.add(aVarM104710l);
                    }
                    C35487h2 c35487h212 = C35487h2.f133515a;
                    return;
                case 15:
                    AbstractC25587ap.j jVarM104711m = reader.m104711m();
                    if (jVarM104711m.mo104555a() != 0) {
                        this.f97991m.add(jVarM104711m);
                    }
                    C35487h2 c35487h213 = C35487h2.f133515a;
                    return;
                case 16:
                    AbstractC25587ap.p pVarM104712n = reader.m104712n();
                    if (pVarM104712n.mo104555a() != 0) {
                        this.f97991m.add(pVarM104712n);
                    }
                    C35487h2 c35487h214 = C35487h2.f133515a;
                    return;
                case 17:
                    AbstractC25587ap.g gVarM104713o = reader.m104713o();
                    if (gVarM104713o.mo104555a() != 0) {
                        this.f97991m.add(gVarM104713o);
                    }
                    C35487h2 c35487h215 = C35487h2.f133515a;
                    return;
                case 18:
                    AbstractC25587ap.o oVarM104714p = reader.m104714p();
                    if (oVarM104714p.mo104555a() != 0) {
                        this.f97991m.add(oVarM104714p);
                    }
                    C35487h2 c35487h216 = C35487h2.f133515a;
                    return;
                case 19:
                    long j12 = reader.f97746a;
                    long jM104683N2 = reader.m104683N();
                    reader.m104687a(EnumC25616br.INT.f97888j);
                    long jM104683N3 = reader.m104683N();
                    reader.m104687a(this.f97980b * 5);
                    int iM104676G = reader.m104676G();
                    reader.m104720v();
                    int i11 = this.f97986h;
                    long j13 = reader.f97746a;
                    m104813a(reader, 2);
                    int iM104812a = m104812a() & C35467d2.f133506d;
                    for (int i12 = 0; i12 < iM104812a; i12++) {
                        m104813a(reader, this.f97980b);
                        m104813a(reader, 1);
                        int i13 = this.f97985g[this.f97986h - 1] & 255;
                        if (i13 == 2) {
                            m104813a(reader, this.f97980b);
                        } else {
                            EnumC25616br.a aVar = EnumC25616br.f97883k;
                            m104813a(reader, ((Number) C35391k1.m142618K(EnumC25616br.f97885m, Integer.valueOf(i13))).intValue());
                        }
                    }
                    m104813a(reader, 2);
                    int iM104812a2 = m104812a() & C35467d2.f133506d;
                    for (int i14 = 0; i14 < iM104812a2; i14++) {
                        m104813a(reader, this.f97980b);
                        m104813a(reader, 1);
                    }
                    long j14 = reader.f97746a;
                    int i15 = (int) (j14 - j13);
                    C25646cu.a aVarM104869a = this.f97987i.m104869a(jM104683N2);
                    aVarM104869a.m104874a(j12, this.f97981c);
                    aVarM104869a.m104873a(jM104683N3);
                    aVarM104869a.m104872a(iM104676G);
                    aVarM104869a.m104874a(j14 - j12, this.f97992n);
                    aVarM104869a.m104874a(i11, this.f97982d);
                    C35487h2 c35487h217 = C35487h2.f133515a;
                    int i16 = i11 + i15;
                    if (i16 == this.f97986h) {
                        return;
                    }
                    throw new IllegalArgumentException(("Expected " + this.f97986h + " to have moved by " + i15 + " and be equal to " + i16).toString());
                case 20:
                    long j15 = reader.f97746a;
                    long jM104683N4 = reader.m104683N();
                    reader.m104687a(EnumC25616br.INT.f97888j);
                    long jM104683N5 = reader.m104683N();
                    reader.m104687a(reader.m104676G());
                    long j16 = reader.f97746a - j15;
                    C25646cu.a aVarM104869a2 = this.f97988j.m104869a(jM104683N4);
                    aVarM104869a2.m104874a(j15, this.f97981c);
                    aVarM104869a2.m104873a(jM104683N5);
                    aVarM104869a2.m104874a(j16, this.f97993o);
                    C35487h2 c35487h218 = C35487h2.f133515a;
                    return;
                case 21:
                    long j17 = reader.f97746a;
                    long jM104683N6 = reader.m104683N();
                    reader.m104687a(EnumC25616br.INT.f97888j);
                    int iM104676G2 = reader.m104676G();
                    long jM104683N7 = reader.m104683N();
                    reader.m104687a(this.f97980b * iM104676G2);
                    long j18 = reader.f97746a - j17;
                    C25646cu.a aVarM104869a3 = this.f97989k.m104869a(jM104683N6);
                    aVarM104869a3.m104874a(j17, this.f97981c);
                    aVarM104869a3.m104873a(jM104683N7);
                    aVarM104869a3.m104874a(j18, this.f97994p);
                    C35487h2 c35487h219 = C35487h2.f133515a;
                    return;
                case 22:
                    long j19 = reader.f97746a;
                    long jM104683N8 = reader.m104683N();
                    reader.m104687a(EnumC25616br.INT.f97888j);
                    int iM104676G3 = reader.m104676G();
                    EnumC25616br.a aVar2 = EnumC25616br.f97883k;
                    EnumC25616br enumC25616br2 = (EnumC25616br) C35391k1.m142618K(EnumC25616br.f97886n, Integer.valueOf(reader.m104674E()));
                    reader.m104687a(iM104676G3 * enumC25616br2.f97888j);
                    long j21 = reader.f97746a - j19;
                    C25646cu.a aVarM104869a4 = this.f97990l.m104869a(jM104683N8);
                    aVarM104869a4.m104874a(j19, this.f97981c);
                    aVarM104869a4.m104871a((byte) enumC25616br2.ordinal());
                    aVarM104869a4.m104874a(j21, this.f97995q);
                    C35487h2 c35487h220 = C35487h2.f133515a;
                    return;
                default:
                    return;
            }
        }

        @NotNull
        /* renamed from: a */
        public final C25635cj m104814a(@Nullable C25617bs c25617bs, @NotNull C25595ax hprofHeader) {
            C35645f0.m144276p(hprofHeader, "hprofHeader");
            if (this.f97986h == this.f97985g.length) {
                return new C25635cj(this.f97981c, this.f97983e, this.f97984f, this.f97987i.m104868a(), this.f97988j.m104868a(), this.f97989k.m104868a(), this.f97990l.m104868a(), this.f97991m, c25617bs, this.f97992n, this.f97993o, this.f97994p, this.f97995q, hprofHeader.f97658b != EnumC25602bd.ANDROID, new C25631cf(this.f97980b, this.f97985g), this.f97982d, (byte) 0);
            }
            throw new IllegalArgumentException(("Read " + this.f97986h + " into fields bytes instead of expected " + this.f97985g.length).toString());
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$b */
    public static final class b {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$b$a */
        public static final class a implements InterfaceC25615bq {

            /* renamed from: b */
            final /* synthetic */ Ref.IntRef f97997b;

            /* renamed from: c */
            final /* synthetic */ Ref.LongRef f97998c;

            /* renamed from: d */
            final /* synthetic */ Ref.IntRef f97999d;

            /* renamed from: e */
            final /* synthetic */ Ref.IntRef f98000e;

            /* renamed from: f */
            final /* synthetic */ Ref.LongRef f98001f;

            /* renamed from: g */
            final /* synthetic */ Ref.IntRef f98002g;

            /* renamed from: h */
            final /* synthetic */ Ref.LongRef f98003h;

            /* renamed from: i */
            final /* synthetic */ Ref.IntRef f98004i;

            /* renamed from: j */
            final /* synthetic */ Ref.LongRef f98005j;

            public a(Ref.IntRef intRef, Ref.LongRef longRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.LongRef longRef2, Ref.IntRef intRef4, Ref.LongRef longRef3, Ref.IntRef intRef5, Ref.LongRef longRef4) {
                this.f97997b = intRef;
                this.f97998c = longRef;
                this.f97999d = intRef2;
                this.f98000e = intRef3;
                this.f98001f = longRef2;
                this.f98002g = intRef4;
                this.f98003h = longRef3;
                this.f98004i = intRef5;
                this.f98005j = longRef4;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25615bq
            /* renamed from: a */
            public void mo104747a(@NotNull EnumC25601bc tag, long j11, @NotNull C25600bb reader) throws IOException {
                C35645f0.m144276p(tag, "tag");
                C35645f0.m144276p(reader, "reader");
                long j12 = reader.f97746a;
                int i11 = C25637cl.f98008a[tag.ordinal()];
                if (i11 == 1) {
                    this.f97997b.element++;
                    reader.m104719u();
                    long j13 = reader.f97746a;
                    reader.m104721w();
                    reader.m104722x();
                    Ref.LongRef longRef = this.f97998c;
                    longRef.element = Math.max(longRef.element, reader.f97746a - j12);
                    this.f97999d.element += (int) (reader.f97746a - j13);
                    return;
                }
                if (i11 == 2) {
                    this.f98000e.element++;
                    reader.m104723y();
                    Ref.LongRef longRef2 = this.f98001f;
                    longRef2.element = Math.max(longRef2.element, reader.f97746a - j12);
                    return;
                }
                if (i11 == 3) {
                    this.f98002g.element++;
                    reader.m104670A();
                    Ref.LongRef longRef3 = this.f98003h;
                    longRef3.element = Math.max(longRef3.element, reader.f97746a - j12);
                    return;
                }
                if (i11 != 4) {
                    return;
                }
                this.f98004i.element++;
                reader.m104671B();
                Ref.LongRef longRef4 = this.f98005j;
                longRef4.element = Math.max(longRef4.element, reader.f97746a - j12);
            }
        }

        private b() {
        }

        /* renamed from: a */
        public final int m104815a(long j11) {
            int i11 = 0;
            while (j11 != 0) {
                j11 >>= 8;
                i11++;
            }
            return i11;
        }

        public /* synthetic */ b(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C25635cj m104816a(@NotNull C25624bz reader, @NotNull C25595ax hprofHeader, @Nullable C25617bs c25617bs, @NotNull Set<? extends EnumC25601bc> indexedGcRootTags) {
            C35645f0.m144276p(reader, "reader");
            C35645f0.m144276p(hprofHeader, "hprofHeader");
            C35645f0.m144276p(indexedGcRootTags, "indexedGcRootTags");
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = 0L;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = 0L;
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = 0L;
            Ref.LongRef longRef4 = new Ref.LongRef();
            longRef4.element = 0L;
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = 0;
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = 0;
            Ref.IntRef intRef4 = new Ref.IntRef();
            intRef4.element = 0;
            Ref.IntRef intRef5 = new Ref.IntRef();
            intRef5.element = 0;
            EnumC25601bc enumC25601bc = EnumC25601bc.CLASS_DUMP;
            EnumC25601bc enumC25601bc2 = EnumC25601bc.INSTANCE_DUMP;
            EnumC25601bc enumC25601bc3 = EnumC25601bc.OBJECT_ARRAY_DUMP;
            EnumC25601bc enumC25601bc4 = EnumC25601bc.PRIMITIVE_ARRAY_DUMP;
            Set<? extends EnumC25601bc> setOf = EnumSet.of(enumC25601bc, enumC25601bc2, enumC25601bc3, enumC25601bc4);
            C35645f0.m144275o(setOf, "EnumSet.of(CLASS_DUMP, I…MP, PRIMITIVE_ARRAY_DUMP)");
            InterfaceC25615bq.a aVar = InterfaceC25615bq.f97873a;
            a aVar2 = new a(hprofHeader.f97659c == 8, reader.m104754a(setOf, new a(intRef, longRef, intRef5, intRef2, longRef2, intRef3, longRef3, intRef4, longRef4)), intRef.element, intRef2.element, intRef3.element, intRef4.element, m104815a(longRef.element), m104815a(longRef2.element), m104815a(longRef3.element), m104815a(longRef4.element), intRef5.element);
            EnumSet enumSetOf = EnumSet.of(EnumC25601bc.STRING_IN_UTF8, EnumC25601bc.LOAD_CLASS, enumC25601bc, enumC25601bc2, enumC25601bc3, enumC25601bc4);
            C35645f0.m144275o(enumSetOf, "EnumSet.of(\n        STRI…MITIVE_ARRAY_DUMP\n      )");
            EnumC25601bc.a aVar3 = EnumC25601bc.f97760L;
            reader.m104754a(C35427w1.m143451C(enumSetOf, C35411r0.m143350n3(EnumC25601bc.f97762N, indexedGcRootTags)), aVar2);
            C25623by c25623by = C25623by.f97906b;
            C25623by.a aVar4 = C25623by.f97905a;
            return aVar2.m104814a(c25617bs, hprofHeader);
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$c */
    public static final class c extends Lambda implements InterfaceC39210l<C25654db<? extends C25629cd>, C25654db<? extends AbstractC25638cm.b>> {
        public c() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C25654db<AbstractC25638cm.b> invoke(@NotNull C25654db<C25629cd> it) {
            C35645f0.m144276p(it, "it");
            long j11 = it.f98132a;
            C25629cd c25629cd = it.f98133b;
            return C25657de.m104942a(j11, new AbstractC25638cm.b(c25629cd.m104763a(C25635cj.this.f97968f), c25629cd.m104764b(), c25629cd.m104763a(C25635cj.this.f97975m)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C25635cj(int i11, C25655dc<String> c25655dc, C25653da c25653da, C25644cs c25644cs, C25644cs c25644cs2, C25644cs c25644cs3, C25644cs c25644cs4, List<? extends AbstractC25587ap> list, C25617bs c25617bs, int i12, int i13, int i14, int i15, boolean z11, C25631cf c25631cf, int i16) {
        this.f97968f = i11;
        this.f97969g = c25655dc;
        this.f97970h = c25653da;
        this.f97964a = c25644cs;
        this.f97965b = c25644cs2;
        this.f97971i = c25644cs3;
        this.f97972j = c25644cs4;
        this.f97966c = list;
        this.f97973k = c25617bs;
        this.f97974l = i12;
        this.f97975m = i13;
        this.f97976n = i14;
        this.f97977o = i15;
        this.f97978p = z11;
        this.f97967d = c25631cf;
        this.f97979q = i16;
    }

    public /* synthetic */ C25635cj(int i11, C25655dc c25655dc, C25653da c25653da, C25644cs c25644cs, C25644cs c25644cs2, C25644cs c25644cs3, C25644cs c25644cs4, List list, C25617bs c25617bs, int i12, int i13, int i14, int i15, boolean z11, C25631cf c25631cf, int i16, byte b11) {
        this(i11, c25655dc, c25653da, c25644cs, c25644cs2, c25644cs3, c25644cs4, list, c25617bs, i12, i13, i14, i15, z11, c25631cf, i16);
    }

    /* renamed from: d */
    private final String m104805d(long j11) {
        String strM104924a = this.f97969g.m104924a(j11);
        if (strM104924a != null) {
            return strM104924a;
        }
        throw new IllegalArgumentException("Hprof string " + j11 + " not in cache");
    }

    @NotNull
    /* renamed from: a */
    public final String m104808a(long j11, long j12) {
        String strM104805d = m104805d(j12);
        if (this.f97973k != null) {
            String strM104751a = this.f97973k.m104751a(m104805d(this.f97970h.m104916b(j11)), strM104805d);
            if (strM104751a != null) {
                return strM104751a;
            }
        }
        return strM104805d;
    }

    @Nullable
    /* renamed from: b */
    public final C25650cy<AbstractC25638cm> m104810b(long j11) {
        int iM104859b = this.f97964a.m104859b(j11);
        if (iM104859b >= 0) {
            return C25657de.m104940a(iM104859b, m104803a(this.f97964a.m104856a(iM104859b)));
        }
        int iM104859b2 = this.f97965b.m104859b(j11);
        if (iM104859b2 >= 0) {
            C25629cd c25629cdM104856a = this.f97965b.m104856a(iM104859b2);
            return C25657de.m104940a(this.f97964a.f98082c + iM104859b2, new AbstractC25638cm.b(c25629cdM104856a.m104763a(this.f97968f), c25629cdM104856a.m104764b(), c25629cdM104856a.m104763a(this.f97975m)));
        }
        int iM104859b3 = this.f97971i.m104859b(j11);
        if (iM104859b3 >= 0) {
            C25629cd c25629cdM104856a2 = this.f97971i.m104856a(iM104859b3);
            return C25657de.m104940a(this.f97964a.f98082c + this.f97965b.f98082c + iM104859b3, new AbstractC25638cm.c(c25629cdM104856a2.m104763a(this.f97968f), c25629cdM104856a2.m104764b(), c25629cdM104856a2.m104763a(this.f97976n)));
        }
        int iM104859b4 = this.f97972j.m104859b(j11);
        if (iM104859b4 < 0) {
            return null;
        }
        C25629cd c25629cdM104856a3 = this.f97972j.m104856a(iM104859b4);
        return C25657de.m104940a(this.f97964a.f98082c + this.f97965b.f98082c + iM104859b4 + this.f97972j.f98082c, new AbstractC25638cm.d(c25629cdM104856a3.m104763a(this.f97968f), EnumC25616br.values()[c25629cdM104856a3.m104762a()], c25629cdM104856a3.m104763a(this.f97977o)));
    }

    /* renamed from: c */
    public final boolean m104811c(long j11) {
        return (this.f97964a.m104857a(j11) == null && this.f97965b.m104857a(j11) == null && this.f97971i.m104857a(j11) == null && this.f97972j.m104857a(j11) == null) ? false : true;
    }

    @NotNull
    /* renamed from: a */
    public final String m104807a(long j11) {
        String strM104750a;
        String strM104805d = m104805d(this.f97970h.m104916b(j11));
        C25617bs c25617bs = this.f97973k;
        String str = (c25617bs == null || (strM104750a = c25617bs.m104750a(strM104805d)) == null) ? strM104805d : strM104750a;
        return this.f97978p ? C36670g0.m149946y2(str, '/', '.', false, 4, null) : str;
    }

    @Nullable
    /* renamed from: a */
    public final Long m104806a(@NotNull String className) {
        C25654db<String> next;
        C25651cz next2;
        C35645f0.m144276p(className, "className");
        if (this.f97978p) {
            className = C36670g0.m149946y2(className, '.', '/', false, 4, null);
        }
        Iterator<C25654db<String>> it = this.f97969g.m104928b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C35645f0.m144267g(next.f98133b, className)) {
                break;
            }
        }
        C25654db<String> c25654db = next;
        Long lValueOf = c25654db != null ? Long.valueOf(c25654db.f98132a) : null;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            Iterator<C25651cz> it2 = this.f97970h.m104917b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (next2.f98117b == jLongValue) {
                    break;
                }
            }
            C25651cz c25651cz = next2;
            if (c25651cz != null) {
                return Long.valueOf(c25651cz.f98116a);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC36625m<C25654db<AbstractC25638cm.b>> m104809a() {
        return SequencesKt___SequencesKt.m149353N1(this.f97965b.m104858a(), new c());
    }

    /* renamed from: a */
    private final AbstractC25638cm.a m104803a(C25629cd c25629cd) {
        return new AbstractC25638cm.a(c25629cd.m104763a(this.f97968f), c25629cd.m104764b(), c25629cd.m104765c(), c25629cd.m104763a(this.f97974l), (int) c25629cd.m104763a(this.f97979q));
    }
}
