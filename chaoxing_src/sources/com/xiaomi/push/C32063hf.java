package com.xiaomi.push;

import com.xiaomi.push.service.C32156aj;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32063hf implements InterfaceC32074hq<C32063hf, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123498a;

    /* renamed from: a */
    public long f123499a;

    /* renamed from: a */
    public EnumC32050gt f123500a;

    /* renamed from: a */
    public C32051gu f123501a;

    /* renamed from: a */
    public String f123502a;

    /* renamed from: a */
    public Map<String, String> f123504a;

    /* renamed from: b */
    public int f123506b;

    /* renamed from: b */
    public long f123507b;

    /* renamed from: b */
    public String f123508b;

    /* renamed from: c */
    public int f123510c;

    /* renamed from: c */
    public String f123511c;

    /* renamed from: d */
    public String f123513d;

    /* renamed from: e */
    public String f123514e;

    /* renamed from: f */
    public String f123515f;

    /* renamed from: g */
    public String f123516g;

    /* renamed from: h */
    public String f123517h;

    /* renamed from: i */
    public String f123518i;

    /* renamed from: j */
    public String f123519j;

    /* renamed from: k */
    public String f123520k;

    /* renamed from: l */
    public String f123521l;

    /* renamed from: m */
    public String f123522m;

    /* renamed from: n */
    public String f123523n;

    /* renamed from: o */
    public String f123524o;

    /* renamed from: p */
    public String f123525p;

    /* renamed from: q */
    public String f123526q;

    /* renamed from: r */
    public String f123527r;

    /* renamed from: a */
    private static final C32090if f123472a = new C32090if("XmPushActionRegistration");

    /* renamed from: a */
    private static final C32081hx f123471a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123473b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123474c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123475d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123476e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123477f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123478g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123479h = new C32081hx("", (byte) 11, 8);

    /* renamed from: i */
    private static final C32081hx f123480i = new C32081hx("", (byte) 11, 9);

    /* renamed from: j */
    private static final C32081hx f123481j = new C32081hx("", (byte) 11, 10);

    /* renamed from: k */
    private static final C32081hx f123482k = new C32081hx("", (byte) 11, 11);

    /* renamed from: l */
    private static final C32081hx f123483l = new C32081hx("", (byte) 11, 12);

    /* renamed from: m */
    private static final C32081hx f123484m = new C32081hx("", (byte) 8, 13);

    /* renamed from: n */
    private static final C32081hx f123485n = new C32081hx("", (byte) 8, 14);

    /* renamed from: o */
    private static final C32081hx f123486o = new C32081hx("", (byte) 11, 15);

    /* renamed from: p */
    private static final C32081hx f123487p = new C32081hx("", (byte) 11, 16);

    /* renamed from: q */
    private static final C32081hx f123488q = new C32081hx("", (byte) 11, 17);

    /* renamed from: r */
    private static final C32081hx f123489r = new C32081hx("", (byte) 11, 18);

    /* renamed from: s */
    private static final C32081hx f123490s = new C32081hx("", (byte) 8, 19);

    /* renamed from: t */
    private static final C32081hx f123491t = new C32081hx("", (byte) 8, 20);

    /* renamed from: u */
    private static final C32081hx f123492u = new C32081hx("", (byte) 2, 21);

    /* renamed from: v */
    private static final C32081hx f123493v = new C32081hx("", (byte) 10, 22);

    /* renamed from: w */
    private static final C32081hx f123494w = new C32081hx("", (byte) 10, 23);

    /* renamed from: x */
    private static final C32081hx f123495x = new C32081hx("", (byte) 11, 24);

    /* renamed from: y */
    private static final C32081hx f123496y = new C32081hx("", (byte) 11, 25);

    /* renamed from: z */
    private static final C32081hx f123497z = new C32081hx("", (byte) 2, 26);

    /* renamed from: A */
    private static final C32081hx f123468A = new C32081hx("", (byte) 13, 100);

    /* renamed from: B */
    private static final C32081hx f123469B = new C32081hx("", (byte) 2, 101);

    /* renamed from: C */
    private static final C32081hx f123470C = new C32081hx("", (byte) 11, 102);

    /* renamed from: a */
    private BitSet f123503a = new BitSet(8);

    /* renamed from: a */
    public boolean f123505a = true;

    /* renamed from: c */
    public boolean f123512c = false;

    /* renamed from: b */
    public boolean f123509b = false;

    /* renamed from: a */
    public boolean m130227a() {
        return this.f123502a != null;
    }

    /* renamed from: b */
    public boolean m130233b() {
        return this.f123501a != null;
    }

    /* renamed from: c */
    public boolean m130238c() {
        return this.f123508b != null;
    }

    /* renamed from: d */
    public boolean m130241d() {
        return this.f123511c != null;
    }

    /* renamed from: e */
    public boolean m130244e() {
        return this.f123513d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32063hf)) {
            return m130228a((C32063hf) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m130247f() {
        return this.f123514e != null;
    }

    /* renamed from: g */
    public boolean m130250g() {
        return this.f123515f != null;
    }

    /* renamed from: h */
    public boolean m130253h() {
        return this.f123516g != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m130255i() {
        return this.f123517h != null;
    }

    /* renamed from: A */
    public boolean m130217A() {
        return this.f123504a != null;
    }

    /* renamed from: B */
    public boolean m130218B() {
        return this.f123503a.get(7);
    }

    /* renamed from: C */
    public boolean m130219C() {
        return this.f123527r != null;
    }

    /* renamed from: a */
    public String m130224a() {
        return this.f123508b;
    }

    /* renamed from: b */
    public String m130231b() {
        return this.f123511c;
    }

    /* renamed from: c */
    public C32063hf m130235c(String str) {
        this.f123513d = str;
        return this;
    }

    /* renamed from: d */
    public C32063hf m130239d(String str) {
        this.f123514e = str;
        return this;
    }

    /* renamed from: e */
    public C32063hf m130242e(String str) {
        this.f123515f = str;
        return this;
    }

    /* renamed from: f */
    public C32063hf m130245f(String str) {
        this.f123516g = str;
        return this;
    }

    /* renamed from: g */
    public C32063hf m130248g(String str) {
        this.f123517h = str;
        return this;
    }

    /* renamed from: h */
    public C32063hf m130251h(String str) {
        this.f123520k = str;
        return this;
    }

    /* renamed from: i */
    public C32063hf m130254i(String str) {
        this.f123524o = str;
        return this;
    }

    /* renamed from: j */
    public boolean m130256j() {
        return this.f123518i != null;
    }

    /* renamed from: k */
    public boolean m130257k() {
        return this.f123519j != null;
    }

    /* renamed from: l */
    public boolean m130258l() {
        return this.f123520k != null;
    }

    /* renamed from: m */
    public boolean m130259m() {
        return this.f123503a.get(0);
    }

    /* renamed from: n */
    public boolean m130260n() {
        return this.f123503a.get(1);
    }

    /* renamed from: o */
    public boolean m130261o() {
        return this.f123521l != null;
    }

    /* renamed from: p */
    public boolean m130262p() {
        return this.f123522m != null;
    }

    /* renamed from: q */
    public boolean m130263q() {
        return this.f123523n != null;
    }

    /* renamed from: r */
    public boolean m130264r() {
        return this.f123524o != null;
    }

    /* renamed from: s */
    public boolean m130265s() {
        return this.f123503a.get(2);
    }

    /* renamed from: t */
    public boolean m130266t() {
        return this.f123500a != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionRegistration(");
        boolean z12 = false;
        if (m130227a()) {
            sb2.append("debug:");
            String str = this.f123502a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130233b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123501a;
            if (c32051gu == null) {
                sb2.append("null");
            } else {
                sb2.append(c32051gu);
            }
        } else {
            z12 = z11;
        }
        if (!z12) {
            sb2.append(", ");
        }
        sb2.append("id:");
        String str2 = this.f123508b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(C32156aj.m130824a(str2));
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123511c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        if (m130244e()) {
            sb2.append(", ");
            sb2.append("appVersion:");
            String str4 = this.f123513d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130247f()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str5 = this.f123514e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        sb2.append(", ");
        sb2.append("token:");
        String str6 = this.f123515f;
        if (str6 == null) {
            sb2.append("null");
        } else {
            sb2.append(str6);
        }
        if (m130253h()) {
            sb2.append(", ");
            sb2.append("deviceId:");
            String str7 = this.f123516g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m130255i()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str8 = this.f123517h;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        if (m130256j()) {
            sb2.append(", ");
            sb2.append("sdkVersion:");
            String str9 = this.f123518i;
            if (str9 == null) {
                sb2.append("null");
            } else {
                sb2.append(str9);
            }
        }
        if (m130257k()) {
            sb2.append(", ");
            sb2.append("regId:");
            String str10 = this.f123519j;
            if (str10 == null) {
                sb2.append("null");
            } else {
                sb2.append(str10);
            }
        }
        if (m130258l()) {
            sb2.append(", ");
            sb2.append("pushSdkVersionName:");
            String str11 = this.f123520k;
            if (str11 == null) {
                sb2.append("null");
            } else {
                sb2.append(str11);
            }
        }
        if (m130259m()) {
            sb2.append(", ");
            sb2.append("pushSdkVersionCode:");
            sb2.append(this.f123498a);
        }
        if (m130260n()) {
            sb2.append(", ");
            sb2.append("appVersionCode:");
            sb2.append(this.f123506b);
        }
        if (m130261o()) {
            sb2.append(", ");
            sb2.append("androidId:");
            String str12 = this.f123521l;
            if (str12 == null) {
                sb2.append("null");
            } else {
                sb2.append(str12);
            }
        }
        if (m130262p()) {
            sb2.append(", ");
            sb2.append("imei:");
            String str13 = this.f123522m;
            if (str13 == null) {
                sb2.append("null");
            } else {
                sb2.append(str13);
            }
        }
        if (m130263q()) {
            sb2.append(", ");
            sb2.append("serial:");
            String str14 = this.f123523n;
            if (str14 == null) {
                sb2.append("null");
            } else {
                sb2.append(str14);
            }
        }
        if (m130264r()) {
            sb2.append(", ");
            sb2.append("imeiMd5:");
            String str15 = this.f123524o;
            if (str15 == null) {
                sb2.append("null");
            } else {
                sb2.append(str15);
            }
        }
        if (m130265s()) {
            sb2.append(", ");
            sb2.append("spaceId:");
            sb2.append(this.f123510c);
        }
        if (m130266t()) {
            sb2.append(", ");
            sb2.append("reason:");
            EnumC32050gt enumC32050gt = this.f123500a;
            if (enumC32050gt == null) {
                sb2.append("null");
            } else {
                sb2.append(enumC32050gt);
            }
        }
        if (m130267u()) {
            sb2.append(", ");
            sb2.append("validateToken:");
            sb2.append(this.f123505a);
        }
        if (m130268v()) {
            sb2.append(", ");
            sb2.append("miid:");
            sb2.append(this.f123499a);
        }
        if (m130269w()) {
            sb2.append(", ");
            sb2.append("createdTs:");
            sb2.append(this.f123507b);
        }
        if (m130270x()) {
            sb2.append(", ");
            sb2.append("subImei:");
            String str16 = this.f123525p;
            if (str16 == null) {
                sb2.append("null");
            } else {
                sb2.append(str16);
            }
        }
        if (m130271y()) {
            sb2.append(", ");
            sb2.append("subImeiMd5:");
            String str17 = this.f123526q;
            if (str17 == null) {
                sb2.append("null");
            } else {
                sb2.append(str17);
            }
        }
        if (m130272z()) {
            sb2.append(", ");
            sb2.append("isHybridFrame:");
            sb2.append(this.f123509b);
        }
        if (m130217A()) {
            sb2.append(", ");
            sb2.append("connectionAttrs:");
            Map<String, String> map = this.f123504a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        }
        if (m130218B()) {
            sb2.append(", ");
            sb2.append("cleanOldRegInfo:");
            sb2.append(this.f123512c);
        }
        if (m130219C()) {
            sb2.append(", ");
            sb2.append("oldRegId:");
            String str18 = this.f123527r;
            if (str18 == null) {
                sb2.append("null");
            } else {
                sb2.append(str18);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: u */
    public boolean m130267u() {
        return this.f123503a.get(3);
    }

    /* renamed from: v */
    public boolean m130268v() {
        return this.f123503a.get(4);
    }

    /* renamed from: w */
    public boolean m130269w() {
        return this.f123503a.get(5);
    }

    /* renamed from: x */
    public boolean m130270x() {
        return this.f123525p != null;
    }

    /* renamed from: y */
    public boolean m130271y() {
        return this.f123526q != null;
    }

    /* renamed from: z */
    public boolean m130272z() {
        return this.f123503a.get(6);
    }

    /* renamed from: a */
    public C32063hf m130223a(String str) {
        this.f123508b = str;
        return this;
    }

    /* renamed from: b */
    public C32063hf m130230b(String str) {
        this.f123511c = str;
        return this;
    }

    /* renamed from: c */
    public String m130236c() {
        return this.f123515f;
    }

    /* renamed from: d */
    public void m130240d(boolean z11) {
        this.f123503a.set(3, z11);
    }

    /* renamed from: e */
    public void m130243e(boolean z11) {
        this.f123503a.set(4, z11);
    }

    /* renamed from: f */
    public void m130246f(boolean z11) {
        this.f123503a.set(5, z11);
    }

    /* renamed from: g */
    public void m130249g(boolean z11) {
        this.f123503a.set(6, z11);
    }

    /* renamed from: h */
    public void m130252h(boolean z11) {
        this.f123503a.set(7, z11);
    }

    /* renamed from: a */
    public C32063hf m130221a(int i11) {
        this.f123498a = i11;
        m130226a(true);
        return this;
    }

    /* renamed from: b */
    public C32063hf m130229b(int i11) {
        this.f123506b = i11;
        m130232b(true);
        return this;
    }

    /* renamed from: c */
    public C32063hf m130234c(int i11) {
        this.f123510c = i11;
        m130237c(true);
        return this;
    }

    /* renamed from: a */
    public void m130226a(boolean z11) {
        this.f123503a.set(0, z11);
    }

    /* renamed from: b */
    public void m130232b(boolean z11) {
        this.f123503a.set(1, z11);
    }

    /* renamed from: c */
    public void m130237c(boolean z11) {
        this.f123503a.set(2, z11);
    }

    /* renamed from: a */
    public C32063hf m130222a(EnumC32050gt enumC32050gt) {
        this.f123500a = enumC32050gt;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130225a();
        abstractC32085ia.mo130491a(f123472a);
        if (this.f123502a != null && m130227a()) {
            abstractC32085ia.mo130488a(f123471a);
            abstractC32085ia.mo130492a(this.f123502a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123501a != null && m130233b()) {
            abstractC32085ia.mo130488a(f123473b);
            this.f123501a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123508b != null) {
            abstractC32085ia.mo130488a(f123474c);
            abstractC32085ia.mo130492a(this.f123508b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123511c != null) {
            abstractC32085ia.mo130488a(f123475d);
            abstractC32085ia.mo130492a(this.f123511c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123513d != null && m130244e()) {
            abstractC32085ia.mo130488a(f123476e);
            abstractC32085ia.mo130492a(this.f123513d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123514e != null && m130247f()) {
            abstractC32085ia.mo130488a(f123477f);
            abstractC32085ia.mo130492a(this.f123514e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123515f != null) {
            abstractC32085ia.mo130488a(f123478g);
            abstractC32085ia.mo130492a(this.f123515f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123516g != null && m130253h()) {
            abstractC32085ia.mo130488a(f123479h);
            abstractC32085ia.mo130492a(this.f123516g);
            abstractC32085ia.mo130497b();
        }
        if (this.f123517h != null && m130255i()) {
            abstractC32085ia.mo130488a(f123480i);
            abstractC32085ia.mo130492a(this.f123517h);
            abstractC32085ia.mo130497b();
        }
        if (this.f123518i != null && m130256j()) {
            abstractC32085ia.mo130488a(f123481j);
            abstractC32085ia.mo130492a(this.f123518i);
            abstractC32085ia.mo130497b();
        }
        if (this.f123519j != null && m130257k()) {
            abstractC32085ia.mo130488a(f123482k);
            abstractC32085ia.mo130492a(this.f123519j);
            abstractC32085ia.mo130497b();
        }
        if (this.f123520k != null && m130258l()) {
            abstractC32085ia.mo130488a(f123483l);
            abstractC32085ia.mo130492a(this.f123520k);
            abstractC32085ia.mo130497b();
        }
        if (m130259m()) {
            abstractC32085ia.mo130488a(f123484m);
            abstractC32085ia.mo130486a(this.f123498a);
            abstractC32085ia.mo130497b();
        }
        if (m130260n()) {
            abstractC32085ia.mo130488a(f123485n);
            abstractC32085ia.mo130486a(this.f123506b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123521l != null && m130261o()) {
            abstractC32085ia.mo130488a(f123486o);
            abstractC32085ia.mo130492a(this.f123521l);
            abstractC32085ia.mo130497b();
        }
        if (this.f123522m != null && m130262p()) {
            abstractC32085ia.mo130488a(f123487p);
            abstractC32085ia.mo130492a(this.f123522m);
            abstractC32085ia.mo130497b();
        }
        if (this.f123523n != null && m130263q()) {
            abstractC32085ia.mo130488a(f123488q);
            abstractC32085ia.mo130492a(this.f123523n);
            abstractC32085ia.mo130497b();
        }
        if (this.f123524o != null && m130264r()) {
            abstractC32085ia.mo130488a(f123489r);
            abstractC32085ia.mo130492a(this.f123524o);
            abstractC32085ia.mo130497b();
        }
        if (m130265s()) {
            abstractC32085ia.mo130488a(f123490s);
            abstractC32085ia.mo130486a(this.f123510c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123500a != null && m130266t()) {
            abstractC32085ia.mo130488a(f123491t);
            abstractC32085ia.mo130486a(this.f123500a.m130014a());
            abstractC32085ia.mo130497b();
        }
        if (m130267u()) {
            abstractC32085ia.mo130488a(f123492u);
            abstractC32085ia.mo130495a(this.f123505a);
            abstractC32085ia.mo130497b();
        }
        if (m130268v()) {
            abstractC32085ia.mo130488a(f123493v);
            abstractC32085ia.mo130487a(this.f123499a);
            abstractC32085ia.mo130497b();
        }
        if (m130269w()) {
            abstractC32085ia.mo130488a(f123494w);
            abstractC32085ia.mo130487a(this.f123507b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123525p != null && m130270x()) {
            abstractC32085ia.mo130488a(f123495x);
            abstractC32085ia.mo130492a(this.f123525p);
            abstractC32085ia.mo130497b();
        }
        if (this.f123526q != null && m130271y()) {
            abstractC32085ia.mo130488a(f123496y);
            abstractC32085ia.mo130492a(this.f123526q);
            abstractC32085ia.mo130497b();
        }
        if (m130272z()) {
            abstractC32085ia.mo130488a(f123497z);
            abstractC32085ia.mo130495a(this.f123509b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123504a != null && m130217A()) {
            abstractC32085ia.mo130488a(f123468A);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123504a.size()));
            for (Map.Entry<String, String> entry : this.f123504a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (m130218B()) {
            abstractC32085ia.mo130488a(f123469B);
            abstractC32085ia.mo130495a(this.f123512c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123527r != null && m130219C()) {
            abstractC32085ia.mo130488a(f123470C);
            abstractC32085ia.mo130492a(this.f123527r);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m130228a(C32063hf c32063hf) {
        if (c32063hf == null) {
            return false;
        }
        boolean zM130227a = m130227a();
        boolean zM130227a2 = c32063hf.m130227a();
        if ((zM130227a || zM130227a2) && !(zM130227a && zM130227a2 && this.f123502a.equals(c32063hf.f123502a))) {
            return false;
        }
        boolean zM130233b = m130233b();
        boolean zM130233b2 = c32063hf.m130233b();
        if ((zM130233b || zM130233b2) && !(zM130233b && zM130233b2 && this.f123501a.m130019a(c32063hf.f123501a))) {
            return false;
        }
        boolean zM130238c = m130238c();
        boolean zM130238c2 = c32063hf.m130238c();
        if ((zM130238c || zM130238c2) && !(zM130238c && zM130238c2 && this.f123508b.equals(c32063hf.f123508b))) {
            return false;
        }
        boolean zM130241d = m130241d();
        boolean zM130241d2 = c32063hf.m130241d();
        if ((zM130241d || zM130241d2) && !(zM130241d && zM130241d2 && this.f123511c.equals(c32063hf.f123511c))) {
            return false;
        }
        boolean zM130244e = m130244e();
        boolean zM130244e2 = c32063hf.m130244e();
        if ((zM130244e || zM130244e2) && !(zM130244e && zM130244e2 && this.f123513d.equals(c32063hf.f123513d))) {
            return false;
        }
        boolean zM130247f = m130247f();
        boolean zM130247f2 = c32063hf.m130247f();
        if ((zM130247f || zM130247f2) && !(zM130247f && zM130247f2 && this.f123514e.equals(c32063hf.f123514e))) {
            return false;
        }
        boolean zM130250g = m130250g();
        boolean zM130250g2 = c32063hf.m130250g();
        if ((zM130250g || zM130250g2) && !(zM130250g && zM130250g2 && this.f123515f.equals(c32063hf.f123515f))) {
            return false;
        }
        boolean zM130253h = m130253h();
        boolean zM130253h2 = c32063hf.m130253h();
        if ((zM130253h || zM130253h2) && !(zM130253h && zM130253h2 && this.f123516g.equals(c32063hf.f123516g))) {
            return false;
        }
        boolean zM130255i = m130255i();
        boolean zM130255i2 = c32063hf.m130255i();
        if ((zM130255i || zM130255i2) && !(zM130255i && zM130255i2 && this.f123517h.equals(c32063hf.f123517h))) {
            return false;
        }
        boolean zM130256j = m130256j();
        boolean zM130256j2 = c32063hf.m130256j();
        if ((zM130256j || zM130256j2) && !(zM130256j && zM130256j2 && this.f123518i.equals(c32063hf.f123518i))) {
            return false;
        }
        boolean zM130257k = m130257k();
        boolean zM130257k2 = c32063hf.m130257k();
        if ((zM130257k || zM130257k2) && !(zM130257k && zM130257k2 && this.f123519j.equals(c32063hf.f123519j))) {
            return false;
        }
        boolean zM130258l = m130258l();
        boolean zM130258l2 = c32063hf.m130258l();
        if ((zM130258l || zM130258l2) && !(zM130258l && zM130258l2 && this.f123520k.equals(c32063hf.f123520k))) {
            return false;
        }
        boolean zM130259m = m130259m();
        boolean zM130259m2 = c32063hf.m130259m();
        if ((zM130259m || zM130259m2) && !(zM130259m && zM130259m2 && this.f123498a == c32063hf.f123498a)) {
            return false;
        }
        boolean zM130260n = m130260n();
        boolean zM130260n2 = c32063hf.m130260n();
        if ((zM130260n || zM130260n2) && !(zM130260n && zM130260n2 && this.f123506b == c32063hf.f123506b)) {
            return false;
        }
        boolean zM130261o = m130261o();
        boolean zM130261o2 = c32063hf.m130261o();
        if ((zM130261o || zM130261o2) && !(zM130261o && zM130261o2 && this.f123521l.equals(c32063hf.f123521l))) {
            return false;
        }
        boolean zM130262p = m130262p();
        boolean zM130262p2 = c32063hf.m130262p();
        if ((zM130262p || zM130262p2) && !(zM130262p && zM130262p2 && this.f123522m.equals(c32063hf.f123522m))) {
            return false;
        }
        boolean zM130263q = m130263q();
        boolean zM130263q2 = c32063hf.m130263q();
        if ((zM130263q || zM130263q2) && !(zM130263q && zM130263q2 && this.f123523n.equals(c32063hf.f123523n))) {
            return false;
        }
        boolean zM130264r = m130264r();
        boolean zM130264r2 = c32063hf.m130264r();
        if ((zM130264r || zM130264r2) && !(zM130264r && zM130264r2 && this.f123524o.equals(c32063hf.f123524o))) {
            return false;
        }
        boolean zM130265s = m130265s();
        boolean zM130265s2 = c32063hf.m130265s();
        if ((zM130265s || zM130265s2) && !(zM130265s && zM130265s2 && this.f123510c == c32063hf.f123510c)) {
            return false;
        }
        boolean zM130266t = m130266t();
        boolean zM130266t2 = c32063hf.m130266t();
        if ((zM130266t || zM130266t2) && !(zM130266t && zM130266t2 && this.f123500a.equals(c32063hf.f123500a))) {
            return false;
        }
        boolean zM130267u = m130267u();
        boolean zM130267u2 = c32063hf.m130267u();
        if ((zM130267u || zM130267u2) && !(zM130267u && zM130267u2 && this.f123505a == c32063hf.f123505a)) {
            return false;
        }
        boolean zM130268v = m130268v();
        boolean zM130268v2 = c32063hf.m130268v();
        if ((zM130268v || zM130268v2) && !(zM130268v && zM130268v2 && this.f123499a == c32063hf.f123499a)) {
            return false;
        }
        boolean zM130269w = m130269w();
        boolean zM130269w2 = c32063hf.m130269w();
        if ((zM130269w || zM130269w2) && !(zM130269w && zM130269w2 && this.f123507b == c32063hf.f123507b)) {
            return false;
        }
        boolean zM130270x = m130270x();
        boolean zM130270x2 = c32063hf.m130270x();
        if ((zM130270x || zM130270x2) && !(zM130270x && zM130270x2 && this.f123525p.equals(c32063hf.f123525p))) {
            return false;
        }
        boolean zM130271y = m130271y();
        boolean zM130271y2 = c32063hf.m130271y();
        if ((zM130271y || zM130271y2) && !(zM130271y && zM130271y2 && this.f123526q.equals(c32063hf.f123526q))) {
            return false;
        }
        boolean zM130272z = m130272z();
        boolean zM130272z2 = c32063hf.m130272z();
        if ((zM130272z || zM130272z2) && !(zM130272z && zM130272z2 && this.f123509b == c32063hf.f123509b)) {
            return false;
        }
        boolean zM130217A = m130217A();
        boolean zM130217A2 = c32063hf.m130217A();
        if ((zM130217A || zM130217A2) && !(zM130217A && zM130217A2 && this.f123504a.equals(c32063hf.f123504a))) {
            return false;
        }
        boolean zM130218B = m130218B();
        boolean zM130218B2 = c32063hf.m130218B();
        if ((zM130218B || zM130218B2) && !(zM130218B && zM130218B2 && this.f123512c == c32063hf.f123512c)) {
            return false;
        }
        boolean zM130219C = m130219C();
        boolean zM130219C2 = c32063hf.m130219C();
        if (zM130219C || zM130219C2) {
            return zM130219C && zM130219C2 && this.f123527r.equals(c32063hf.f123527r);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32063hf c32063hf) {
        int iM130453a;
        int iM130459a;
        int iM130456a;
        int iM130459a2;
        int iM130453a2;
        int iM130453a3;
        int iM130451a;
        int iM130451a2;
        int iM130459a3;
        int iM130452a;
        int iM130450a;
        int iM130453a4;
        int iM130453a5;
        int iM130453a6;
        int iM130453a7;
        int iM130450a2;
        int iM130450a3;
        int iM130453a8;
        int iM130453a9;
        int iM130453a10;
        int iM130453a11;
        int iM130453a12;
        int iM130453a13;
        int iM130453a14;
        int iM130453a15;
        int iM130453a16;
        int iM130453a17;
        int iM130452a2;
        int iM130453a18;
        if (!getClass().equals(c32063hf.getClass())) {
            return getClass().getName().compareTo(c32063hf.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130227a()).compareTo(Boolean.valueOf(c32063hf.m130227a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130227a() && (iM130453a18 = C32075hr.m130453a(this.f123502a, c32063hf.f123502a)) != 0) {
            return iM130453a18;
        }
        int iCompareTo2 = Boolean.valueOf(m130233b()).compareTo(Boolean.valueOf(c32063hf.m130233b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130233b() && (iM130452a2 = C32075hr.m130452a(this.f123501a, c32063hf.f123501a)) != 0) {
            return iM130452a2;
        }
        int iCompareTo3 = Boolean.valueOf(m130238c()).compareTo(Boolean.valueOf(c32063hf.m130238c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130238c() && (iM130453a17 = C32075hr.m130453a(this.f123508b, c32063hf.f123508b)) != 0) {
            return iM130453a17;
        }
        int iCompareTo4 = Boolean.valueOf(m130241d()).compareTo(Boolean.valueOf(c32063hf.m130241d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130241d() && (iM130453a16 = C32075hr.m130453a(this.f123511c, c32063hf.f123511c)) != 0) {
            return iM130453a16;
        }
        int iCompareTo5 = Boolean.valueOf(m130244e()).compareTo(Boolean.valueOf(c32063hf.m130244e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130244e() && (iM130453a15 = C32075hr.m130453a(this.f123513d, c32063hf.f123513d)) != 0) {
            return iM130453a15;
        }
        int iCompareTo6 = Boolean.valueOf(m130247f()).compareTo(Boolean.valueOf(c32063hf.m130247f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130247f() && (iM130453a14 = C32075hr.m130453a(this.f123514e, c32063hf.f123514e)) != 0) {
            return iM130453a14;
        }
        int iCompareTo7 = Boolean.valueOf(m130250g()).compareTo(Boolean.valueOf(c32063hf.m130250g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130250g() && (iM130453a13 = C32075hr.m130453a(this.f123515f, c32063hf.f123515f)) != 0) {
            return iM130453a13;
        }
        int iCompareTo8 = Boolean.valueOf(m130253h()).compareTo(Boolean.valueOf(c32063hf.m130253h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130253h() && (iM130453a12 = C32075hr.m130453a(this.f123516g, c32063hf.f123516g)) != 0) {
            return iM130453a12;
        }
        int iCompareTo9 = Boolean.valueOf(m130255i()).compareTo(Boolean.valueOf(c32063hf.m130255i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130255i() && (iM130453a11 = C32075hr.m130453a(this.f123517h, c32063hf.f123517h)) != 0) {
            return iM130453a11;
        }
        int iCompareTo10 = Boolean.valueOf(m130256j()).compareTo(Boolean.valueOf(c32063hf.m130256j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130256j() && (iM130453a10 = C32075hr.m130453a(this.f123518i, c32063hf.f123518i)) != 0) {
            return iM130453a10;
        }
        int iCompareTo11 = Boolean.valueOf(m130257k()).compareTo(Boolean.valueOf(c32063hf.m130257k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130257k() && (iM130453a9 = C32075hr.m130453a(this.f123519j, c32063hf.f123519j)) != 0) {
            return iM130453a9;
        }
        int iCompareTo12 = Boolean.valueOf(m130258l()).compareTo(Boolean.valueOf(c32063hf.m130258l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m130258l() && (iM130453a8 = C32075hr.m130453a(this.f123520k, c32063hf.f123520k)) != 0) {
            return iM130453a8;
        }
        int iCompareTo13 = Boolean.valueOf(m130259m()).compareTo(Boolean.valueOf(c32063hf.m130259m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m130259m() && (iM130450a3 = C32075hr.m130450a(this.f123498a, c32063hf.f123498a)) != 0) {
            return iM130450a3;
        }
        int iCompareTo14 = Boolean.valueOf(m130260n()).compareTo(Boolean.valueOf(c32063hf.m130260n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m130260n() && (iM130450a2 = C32075hr.m130450a(this.f123506b, c32063hf.f123506b)) != 0) {
            return iM130450a2;
        }
        int iCompareTo15 = Boolean.valueOf(m130261o()).compareTo(Boolean.valueOf(c32063hf.m130261o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (m130261o() && (iM130453a7 = C32075hr.m130453a(this.f123521l, c32063hf.f123521l)) != 0) {
            return iM130453a7;
        }
        int iCompareTo16 = Boolean.valueOf(m130262p()).compareTo(Boolean.valueOf(c32063hf.m130262p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (m130262p() && (iM130453a6 = C32075hr.m130453a(this.f123522m, c32063hf.f123522m)) != 0) {
            return iM130453a6;
        }
        int iCompareTo17 = Boolean.valueOf(m130263q()).compareTo(Boolean.valueOf(c32063hf.m130263q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (m130263q() && (iM130453a5 = C32075hr.m130453a(this.f123523n, c32063hf.f123523n)) != 0) {
            return iM130453a5;
        }
        int iCompareTo18 = Boolean.valueOf(m130264r()).compareTo(Boolean.valueOf(c32063hf.m130264r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (m130264r() && (iM130453a4 = C32075hr.m130453a(this.f123524o, c32063hf.f123524o)) != 0) {
            return iM130453a4;
        }
        int iCompareTo19 = Boolean.valueOf(m130265s()).compareTo(Boolean.valueOf(c32063hf.m130265s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (m130265s() && (iM130450a = C32075hr.m130450a(this.f123510c, c32063hf.f123510c)) != 0) {
            return iM130450a;
        }
        int iCompareTo20 = Boolean.valueOf(m130266t()).compareTo(Boolean.valueOf(c32063hf.m130266t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (m130266t() && (iM130452a = C32075hr.m130452a(this.f123500a, c32063hf.f123500a)) != 0) {
            return iM130452a;
        }
        int iCompareTo21 = Boolean.valueOf(m130267u()).compareTo(Boolean.valueOf(c32063hf.m130267u()));
        if (iCompareTo21 != 0) {
            return iCompareTo21;
        }
        if (m130267u() && (iM130459a3 = C32075hr.m130459a(this.f123505a, c32063hf.f123505a)) != 0) {
            return iM130459a3;
        }
        int iCompareTo22 = Boolean.valueOf(m130268v()).compareTo(Boolean.valueOf(c32063hf.m130268v()));
        if (iCompareTo22 != 0) {
            return iCompareTo22;
        }
        if (m130268v() && (iM130451a2 = C32075hr.m130451a(this.f123499a, c32063hf.f123499a)) != 0) {
            return iM130451a2;
        }
        int iCompareTo23 = Boolean.valueOf(m130269w()).compareTo(Boolean.valueOf(c32063hf.m130269w()));
        if (iCompareTo23 != 0) {
            return iCompareTo23;
        }
        if (m130269w() && (iM130451a = C32075hr.m130451a(this.f123507b, c32063hf.f123507b)) != 0) {
            return iM130451a;
        }
        int iCompareTo24 = Boolean.valueOf(m130270x()).compareTo(Boolean.valueOf(c32063hf.m130270x()));
        if (iCompareTo24 != 0) {
            return iCompareTo24;
        }
        if (m130270x() && (iM130453a3 = C32075hr.m130453a(this.f123525p, c32063hf.f123525p)) != 0) {
            return iM130453a3;
        }
        int iCompareTo25 = Boolean.valueOf(m130271y()).compareTo(Boolean.valueOf(c32063hf.m130271y()));
        if (iCompareTo25 != 0) {
            return iCompareTo25;
        }
        if (m130271y() && (iM130453a2 = C32075hr.m130453a(this.f123526q, c32063hf.f123526q)) != 0) {
            return iM130453a2;
        }
        int iCompareTo26 = Boolean.valueOf(m130272z()).compareTo(Boolean.valueOf(c32063hf.m130272z()));
        if (iCompareTo26 != 0) {
            return iCompareTo26;
        }
        if (m130272z() && (iM130459a2 = C32075hr.m130459a(this.f123509b, c32063hf.f123509b)) != 0) {
            return iM130459a2;
        }
        int iCompareTo27 = Boolean.valueOf(m130217A()).compareTo(Boolean.valueOf(c32063hf.m130217A()));
        if (iCompareTo27 != 0) {
            return iCompareTo27;
        }
        if (m130217A() && (iM130456a = C32075hr.m130456a(this.f123504a, c32063hf.f123504a)) != 0) {
            return iM130456a;
        }
        int iCompareTo28 = Boolean.valueOf(m130218B()).compareTo(Boolean.valueOf(c32063hf.m130218B()));
        if (iCompareTo28 != 0) {
            return iCompareTo28;
        }
        if (m130218B() && (iM130459a = C32075hr.m130459a(this.f123512c, c32063hf.f123512c)) != 0) {
            return iM130459a;
        }
        int iCompareTo29 = Boolean.valueOf(m130219C()).compareTo(Boolean.valueOf(c32063hf.m130219C()));
        if (iCompareTo29 != 0) {
            return iCompareTo29;
        }
        if (!m130219C() || (iM130453a = C32075hr.m130453a(this.f123527r, c32063hf.f123527r)) == 0) {
            return 0;
        }
        return iM130453a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: a */
    public void mo129487a(AbstractC32085ia abstractC32085ia) throws C32086ib {
        abstractC32085ia.mo130479a();
        while (true) {
            C32081hx c32081hxMo130475a = abstractC32085ia.mo130475a();
            byte b11 = c32081hxMo130475a.f123754a;
            if (b11 == 0) {
                abstractC32085ia.mo130503f();
                m130225a();
                return;
            }
            short s11 = c32081hxMo130475a.f123756a;
            switch (s11) {
                case 1:
                    if (b11 == 11) {
                        this.f123502a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123501a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123508b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123511c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123513d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123514e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123515f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123516g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123517h = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123518i = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 11) {
                        this.f123519j = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 11) {
                        this.f123520k = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 13:
                    if (b11 == 8) {
                        this.f123498a = abstractC32085ia.mo130473a();
                        m130226a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 14:
                    if (b11 == 8) {
                        this.f123506b = abstractC32085ia.mo130473a();
                        m130232b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 15:
                    if (b11 == 11) {
                        this.f123521l = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 16:
                    if (b11 == 11) {
                        this.f123522m = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 17:
                    if (b11 == 11) {
                        this.f123523n = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 18:
                    if (b11 == 11) {
                        this.f123524o = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 19:
                    if (b11 == 8) {
                        this.f123510c = abstractC32085ia.mo130473a();
                        m130237c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 20:
                    if (b11 == 8) {
                        this.f123500a = EnumC32050gt.m130013a(abstractC32085ia.mo130473a());
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 21:
                    if (b11 == 2) {
                        this.f123505a = abstractC32085ia.mo130496a();
                        m130240d(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 22:
                    if (b11 == 10) {
                        this.f123499a = abstractC32085ia.mo130474a();
                        m130243e(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 23:
                    if (b11 == 10) {
                        this.f123507b = abstractC32085ia.mo130474a();
                        m130246f(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 24:
                    if (b11 == 11) {
                        this.f123525p = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 25:
                    if (b11 == 11) {
                        this.f123526q = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 26:
                    if (b11 == 2) {
                        this.f123509b = abstractC32085ia.mo130496a();
                        m130249g(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                default:
                    switch (s11) {
                        case 100:
                            if (b11 == 13) {
                                C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                                this.f123504a = new HashMap(c32083hzMo130477a.f123760a * 2);
                                for (int i11 = 0; i11 < c32083hzMo130477a.f123760a; i11++) {
                                    this.f123504a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                                }
                                abstractC32085ia.mo130505h();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 101:
                            if (b11 == 2) {
                                this.f123512c = abstractC32085ia.mo130496a();
                                m130252h(true);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 102:
                            if (b11 == 11) {
                                this.f123527r = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        default:
                            C32088id.m130541a(abstractC32085ia, b11);
                            break;
                    }
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130225a() throws C32086ib {
        if (this.f123508b != null) {
            if (this.f123511c != null) {
                if (this.f123515f != null) {
                    return;
                }
                throw new C32086ib("Required field 'token' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
