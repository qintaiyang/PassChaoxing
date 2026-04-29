package com.xiaomi.push;

import com.xiaomi.push.service.C32156aj;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32064hg implements InterfaceC32074hq<C32064hg, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123549a;

    /* renamed from: a */
    public long f123550a;

    /* renamed from: a */
    public C32051gu f123551a;

    /* renamed from: a */
    public String f123552a;

    /* renamed from: a */
    public List<String> f123554a;

    /* renamed from: b */
    public int f123556b;

    /* renamed from: b */
    public long f123557b;

    /* renamed from: b */
    public String f123558b;

    /* renamed from: c */
    public long f123559c;

    /* renamed from: c */
    public String f123560c;

    /* renamed from: d */
    public String f123561d;

    /* renamed from: e */
    public String f123562e;

    /* renamed from: f */
    public String f123563f;

    /* renamed from: g */
    public String f123564g;

    /* renamed from: h */
    public String f123565h;

    /* renamed from: i */
    public String f123566i;

    /* renamed from: j */
    public String f123567j;

    /* renamed from: k */
    public String f123568k;

    /* renamed from: l */
    public String f123569l;

    /* renamed from: a */
    private static final C32090if f123529a = new C32090if("XmPushActionRegistrationResult");

    /* renamed from: a */
    private static final C32081hx f123528a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123530b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123531c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123532d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123533e = new C32081hx("", (byte) 10, 6);

    /* renamed from: f */
    private static final C32081hx f123534f = new C32081hx("", (byte) 11, 7);

    /* renamed from: g */
    private static final C32081hx f123535g = new C32081hx("", (byte) 11, 8);

    /* renamed from: h */
    private static final C32081hx f123536h = new C32081hx("", (byte) 11, 9);

    /* renamed from: i */
    private static final C32081hx f123537i = new C32081hx("", (byte) 11, 10);

    /* renamed from: j */
    private static final C32081hx f123538j = new C32081hx("", (byte) 10, 11);

    /* renamed from: k */
    private static final C32081hx f123539k = new C32081hx("", (byte) 11, 12);

    /* renamed from: l */
    private static final C32081hx f123540l = new C32081hx("", (byte) 11, 13);

    /* renamed from: m */
    private static final C32081hx f123541m = new C32081hx("", (byte) 10, 14);

    /* renamed from: n */
    private static final C32081hx f123542n = new C32081hx("", (byte) 11, 15);

    /* renamed from: o */
    private static final C32081hx f123543o = new C32081hx("", (byte) 8, 16);

    /* renamed from: p */
    private static final C32081hx f123544p = new C32081hx("", (byte) 11, 17);

    /* renamed from: q */
    private static final C32081hx f123545q = new C32081hx("", (byte) 8, 18);

    /* renamed from: r */
    private static final C32081hx f123546r = new C32081hx("", (byte) 11, 19);

    /* renamed from: s */
    private static final C32081hx f123547s = new C32081hx("", (byte) 2, 20);

    /* renamed from: t */
    private static final C32081hx f123548t = new C32081hx("", (byte) 15, 21);

    /* renamed from: a */
    private BitSet f123553a = new BitSet(6);

    /* renamed from: a */
    public boolean f123555a = false;

    /* renamed from: a */
    public boolean m130279a() {
        return this.f123552a != null;
    }

    /* renamed from: b */
    public boolean m130283b() {
        return this.f123551a != null;
    }

    /* renamed from: c */
    public boolean m130286c() {
        return this.f123558b != null;
    }

    /* renamed from: d */
    public boolean m130288d() {
        return this.f123560c != null;
    }

    /* renamed from: e */
    public boolean m130290e() {
        return this.f123553a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32064hg)) {
            return m130280a((C32064hg) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m130292f() {
        return this.f123561d != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m130275a() {
        return this.f123558b;
    }

    /* renamed from: b */
    public String m130281b() {
        return this.f123563f;
    }

    /* renamed from: c */
    public String m130284c() {
        return this.f123564g;
    }

    /* renamed from: d */
    public void m130287d(boolean z11) {
        this.f123553a.set(3, z11);
    }

    /* renamed from: e */
    public void m130289e(boolean z11) {
        this.f123553a.set(4, z11);
    }

    /* renamed from: f */
    public void m130291f(boolean z11) {
        this.f123553a.set(5, z11);
    }

    /* renamed from: g */
    public boolean m130293g() {
        return this.f123562e != null;
    }

    /* renamed from: h */
    public boolean m130294h() {
        return this.f123563f != null;
    }

    /* renamed from: i */
    public boolean m130295i() {
        return this.f123564g != null;
    }

    /* renamed from: j */
    public boolean m130296j() {
        return this.f123553a.get(1);
    }

    /* renamed from: k */
    public boolean m130297k() {
        return this.f123565h != null;
    }

    /* renamed from: l */
    public boolean m130298l() {
        return this.f123566i != null;
    }

    /* renamed from: m */
    public boolean m130299m() {
        return this.f123553a.get(2);
    }

    /* renamed from: n */
    public boolean m130300n() {
        return this.f123567j != null;
    }

    /* renamed from: o */
    public boolean m130301o() {
        return this.f123553a.get(3);
    }

    /* renamed from: p */
    public boolean m130302p() {
        return this.f123568k != null;
    }

    /* renamed from: q */
    public boolean m130303q() {
        return this.f123553a.get(4);
    }

    /* renamed from: r */
    public boolean m130304r() {
        return this.f123569l != null;
    }

    /* renamed from: s */
    public boolean m130305s() {
        return this.f123553a.get(5);
    }

    /* renamed from: t */
    public boolean m130306t() {
        return this.f123554a != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionRegistrationResult(");
        boolean z12 = false;
        if (m130279a()) {
            sb2.append("debug:");
            String str = this.f123552a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130283b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123551a;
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
        String str2 = this.f123558b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(C32156aj.m130824a(str2));
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123560c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("errorCode:");
        sb2.append(this.f123550a);
        if (m130292f()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str4 = this.f123561d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130293g()) {
            sb2.append(", ");
            sb2.append("regId:");
            String str5 = this.f123562e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130295i()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123564g;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130296j()) {
            sb2.append(", ");
            sb2.append("registeredAt:");
            sb2.append(this.f123557b);
        }
        if (m130297k()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str7 = this.f123565h;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m130298l()) {
            sb2.append(", ");
            sb2.append("clientId:");
            String str8 = this.f123566i;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        if (m130299m()) {
            sb2.append(", ");
            sb2.append("costTime:");
            sb2.append(this.f123559c);
        }
        if (m130300n()) {
            sb2.append(", ");
            sb2.append("appVersion:");
            String str9 = this.f123567j;
            if (str9 == null) {
                sb2.append("null");
            } else {
                sb2.append(str9);
            }
        }
        if (m130301o()) {
            sb2.append(", ");
            sb2.append("pushSdkVersionCode:");
            sb2.append(this.f123549a);
        }
        if (m130302p()) {
            sb2.append(", ");
            sb2.append("hybridPushEndpoint:");
            String str10 = this.f123568k;
            if (str10 == null) {
                sb2.append("null");
            } else {
                sb2.append(str10);
            }
        }
        if (m130303q()) {
            sb2.append(", ");
            sb2.append("appVersionCode:");
            sb2.append(this.f123556b);
        }
        if (m130304r()) {
            sb2.append(", ");
            sb2.append("region:");
            String str11 = this.f123569l;
            if (str11 == null) {
                sb2.append("null");
            } else {
                sb2.append(str11);
            }
        }
        if (m130305s()) {
            sb2.append(", ");
            sb2.append("isHybridFrame:");
            sb2.append(this.f123555a);
        }
        if (m130306t()) {
            sb2.append(", ");
            sb2.append("autoMarkPkgs:");
            List<String> list = this.f123554a;
            if (list == null) {
                sb2.append("null");
            } else {
                sb2.append(list);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public long m130274a() {
        return this.f123550a;
    }

    /* renamed from: b */
    public void m130282b(boolean z11) {
        this.f123553a.set(1, z11);
    }

    /* renamed from: c */
    public void m130285c(boolean z11) {
        this.f123553a.set(2, z11);
    }

    /* renamed from: a */
    public void m130278a(boolean z11) {
        this.f123553a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130277a();
        abstractC32085ia.mo130491a(f123529a);
        if (this.f123552a != null && m130279a()) {
            abstractC32085ia.mo130488a(f123528a);
            abstractC32085ia.mo130492a(this.f123552a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123551a != null && m130283b()) {
            abstractC32085ia.mo130488a(f123530b);
            this.f123551a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123558b != null) {
            abstractC32085ia.mo130488a(f123531c);
            abstractC32085ia.mo130492a(this.f123558b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123560c != null) {
            abstractC32085ia.mo130488a(f123532d);
            abstractC32085ia.mo130492a(this.f123560c);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123533e);
        abstractC32085ia.mo130487a(this.f123550a);
        abstractC32085ia.mo130497b();
        if (this.f123561d != null && m130292f()) {
            abstractC32085ia.mo130488a(f123534f);
            abstractC32085ia.mo130492a(this.f123561d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123562e != null && m130293g()) {
            abstractC32085ia.mo130488a(f123535g);
            abstractC32085ia.mo130492a(this.f123562e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123563f != null && m130294h()) {
            abstractC32085ia.mo130488a(f123536h);
            abstractC32085ia.mo130492a(this.f123563f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123564g != null && m130295i()) {
            abstractC32085ia.mo130488a(f123537i);
            abstractC32085ia.mo130492a(this.f123564g);
            abstractC32085ia.mo130497b();
        }
        if (m130296j()) {
            abstractC32085ia.mo130488a(f123538j);
            abstractC32085ia.mo130487a(this.f123557b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123565h != null && m130297k()) {
            abstractC32085ia.mo130488a(f123539k);
            abstractC32085ia.mo130492a(this.f123565h);
            abstractC32085ia.mo130497b();
        }
        if (this.f123566i != null && m130298l()) {
            abstractC32085ia.mo130488a(f123540l);
            abstractC32085ia.mo130492a(this.f123566i);
            abstractC32085ia.mo130497b();
        }
        if (m130299m()) {
            abstractC32085ia.mo130488a(f123541m);
            abstractC32085ia.mo130487a(this.f123559c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123567j != null && m130300n()) {
            abstractC32085ia.mo130488a(f123542n);
            abstractC32085ia.mo130492a(this.f123567j);
            abstractC32085ia.mo130497b();
        }
        if (m130301o()) {
            abstractC32085ia.mo130488a(f123543o);
            abstractC32085ia.mo130486a(this.f123549a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123568k != null && m130302p()) {
            abstractC32085ia.mo130488a(f123544p);
            abstractC32085ia.mo130492a(this.f123568k);
            abstractC32085ia.mo130497b();
        }
        if (m130303q()) {
            abstractC32085ia.mo130488a(f123545q);
            abstractC32085ia.mo130486a(this.f123556b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123569l != null && m130304r()) {
            abstractC32085ia.mo130488a(f123546r);
            abstractC32085ia.mo130492a(this.f123569l);
            abstractC32085ia.mo130497b();
        }
        if (m130305s()) {
            abstractC32085ia.mo130488a(f123547s);
            abstractC32085ia.mo130495a(this.f123555a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123554a != null && m130306t()) {
            abstractC32085ia.mo130488a(f123548t);
            abstractC32085ia.mo130489a(new C32082hy((byte) 11, this.f123554a.size()));
            Iterator<String> it = this.f123554a.iterator();
            while (it.hasNext()) {
                abstractC32085ia.mo130492a(it.next());
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public List<String> m130276a() {
        return this.f123554a;
    }

    /* renamed from: a */
    public boolean m130280a(C32064hg c32064hg) {
        if (c32064hg == null) {
            return false;
        }
        boolean zM130279a = m130279a();
        boolean zM130279a2 = c32064hg.m130279a();
        if ((zM130279a || zM130279a2) && !(zM130279a && zM130279a2 && this.f123552a.equals(c32064hg.f123552a))) {
            return false;
        }
        boolean zM130283b = m130283b();
        boolean zM130283b2 = c32064hg.m130283b();
        if ((zM130283b || zM130283b2) && !(zM130283b && zM130283b2 && this.f123551a.m130019a(c32064hg.f123551a))) {
            return false;
        }
        boolean zM130286c = m130286c();
        boolean zM130286c2 = c32064hg.m130286c();
        if ((zM130286c || zM130286c2) && !(zM130286c && zM130286c2 && this.f123558b.equals(c32064hg.f123558b))) {
            return false;
        }
        boolean zM130288d = m130288d();
        boolean zM130288d2 = c32064hg.m130288d();
        if (((zM130288d || zM130288d2) && !(zM130288d && zM130288d2 && this.f123560c.equals(c32064hg.f123560c))) || this.f123550a != c32064hg.f123550a) {
            return false;
        }
        boolean zM130292f = m130292f();
        boolean zM130292f2 = c32064hg.m130292f();
        if ((zM130292f || zM130292f2) && !(zM130292f && zM130292f2 && this.f123561d.equals(c32064hg.f123561d))) {
            return false;
        }
        boolean zM130293g = m130293g();
        boolean zM130293g2 = c32064hg.m130293g();
        if ((zM130293g || zM130293g2) && !(zM130293g && zM130293g2 && this.f123562e.equals(c32064hg.f123562e))) {
            return false;
        }
        boolean zM130294h = m130294h();
        boolean zM130294h2 = c32064hg.m130294h();
        if ((zM130294h || zM130294h2) && !(zM130294h && zM130294h2 && this.f123563f.equals(c32064hg.f123563f))) {
            return false;
        }
        boolean zM130295i = m130295i();
        boolean zM130295i2 = c32064hg.m130295i();
        if ((zM130295i || zM130295i2) && !(zM130295i && zM130295i2 && this.f123564g.equals(c32064hg.f123564g))) {
            return false;
        }
        boolean zM130296j = m130296j();
        boolean zM130296j2 = c32064hg.m130296j();
        if ((zM130296j || zM130296j2) && !(zM130296j && zM130296j2 && this.f123557b == c32064hg.f123557b)) {
            return false;
        }
        boolean zM130297k = m130297k();
        boolean zM130297k2 = c32064hg.m130297k();
        if ((zM130297k || zM130297k2) && !(zM130297k && zM130297k2 && this.f123565h.equals(c32064hg.f123565h))) {
            return false;
        }
        boolean zM130298l = m130298l();
        boolean zM130298l2 = c32064hg.m130298l();
        if ((zM130298l || zM130298l2) && !(zM130298l && zM130298l2 && this.f123566i.equals(c32064hg.f123566i))) {
            return false;
        }
        boolean zM130299m = m130299m();
        boolean zM130299m2 = c32064hg.m130299m();
        if ((zM130299m || zM130299m2) && !(zM130299m && zM130299m2 && this.f123559c == c32064hg.f123559c)) {
            return false;
        }
        boolean zM130300n = m130300n();
        boolean zM130300n2 = c32064hg.m130300n();
        if ((zM130300n || zM130300n2) && !(zM130300n && zM130300n2 && this.f123567j.equals(c32064hg.f123567j))) {
            return false;
        }
        boolean zM130301o = m130301o();
        boolean zM130301o2 = c32064hg.m130301o();
        if ((zM130301o || zM130301o2) && !(zM130301o && zM130301o2 && this.f123549a == c32064hg.f123549a)) {
            return false;
        }
        boolean zM130302p = m130302p();
        boolean zM130302p2 = c32064hg.m130302p();
        if ((zM130302p || zM130302p2) && !(zM130302p && zM130302p2 && this.f123568k.equals(c32064hg.f123568k))) {
            return false;
        }
        boolean zM130303q = m130303q();
        boolean zM130303q2 = c32064hg.m130303q();
        if ((zM130303q || zM130303q2) && !(zM130303q && zM130303q2 && this.f123556b == c32064hg.f123556b)) {
            return false;
        }
        boolean zM130304r = m130304r();
        boolean zM130304r2 = c32064hg.m130304r();
        if ((zM130304r || zM130304r2) && !(zM130304r && zM130304r2 && this.f123569l.equals(c32064hg.f123569l))) {
            return false;
        }
        boolean zM130305s = m130305s();
        boolean zM130305s2 = c32064hg.m130305s();
        if ((zM130305s || zM130305s2) && !(zM130305s && zM130305s2 && this.f123555a == c32064hg.f123555a)) {
            return false;
        }
        boolean zM130306t = m130306t();
        boolean zM130306t2 = c32064hg.m130306t();
        if (zM130306t || zM130306t2) {
            return zM130306t && zM130306t2 && this.f123554a.equals(c32064hg.f123554a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32064hg c32064hg) {
        int iM130455a;
        int iM130459a;
        int iM130453a;
        int iM130450a;
        int iM130453a2;
        int iM130450a2;
        int iM130453a3;
        int iM130451a;
        int iM130453a4;
        int iM130453a5;
        int iM130451a2;
        int iM130453a6;
        int iM130453a7;
        int iM130453a8;
        int iM130453a9;
        int iM130451a3;
        int iM130453a10;
        int iM130453a11;
        int iM130452a;
        int iM130453a12;
        if (!getClass().equals(c32064hg.getClass())) {
            return getClass().getName().compareTo(c32064hg.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130279a()).compareTo(Boolean.valueOf(c32064hg.m130279a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130279a() && (iM130453a12 = C32075hr.m130453a(this.f123552a, c32064hg.f123552a)) != 0) {
            return iM130453a12;
        }
        int iCompareTo2 = Boolean.valueOf(m130283b()).compareTo(Boolean.valueOf(c32064hg.m130283b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130283b() && (iM130452a = C32075hr.m130452a(this.f123551a, c32064hg.f123551a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130286c()).compareTo(Boolean.valueOf(c32064hg.m130286c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130286c() && (iM130453a11 = C32075hr.m130453a(this.f123558b, c32064hg.f123558b)) != 0) {
            return iM130453a11;
        }
        int iCompareTo4 = Boolean.valueOf(m130288d()).compareTo(Boolean.valueOf(c32064hg.m130288d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130288d() && (iM130453a10 = C32075hr.m130453a(this.f123560c, c32064hg.f123560c)) != 0) {
            return iM130453a10;
        }
        int iCompareTo5 = Boolean.valueOf(m130290e()).compareTo(Boolean.valueOf(c32064hg.m130290e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130290e() && (iM130451a3 = C32075hr.m130451a(this.f123550a, c32064hg.f123550a)) != 0) {
            return iM130451a3;
        }
        int iCompareTo6 = Boolean.valueOf(m130292f()).compareTo(Boolean.valueOf(c32064hg.m130292f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130292f() && (iM130453a9 = C32075hr.m130453a(this.f123561d, c32064hg.f123561d)) != 0) {
            return iM130453a9;
        }
        int iCompareTo7 = Boolean.valueOf(m130293g()).compareTo(Boolean.valueOf(c32064hg.m130293g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130293g() && (iM130453a8 = C32075hr.m130453a(this.f123562e, c32064hg.f123562e)) != 0) {
            return iM130453a8;
        }
        int iCompareTo8 = Boolean.valueOf(m130294h()).compareTo(Boolean.valueOf(c32064hg.m130294h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130294h() && (iM130453a7 = C32075hr.m130453a(this.f123563f, c32064hg.f123563f)) != 0) {
            return iM130453a7;
        }
        int iCompareTo9 = Boolean.valueOf(m130295i()).compareTo(Boolean.valueOf(c32064hg.m130295i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130295i() && (iM130453a6 = C32075hr.m130453a(this.f123564g, c32064hg.f123564g)) != 0) {
            return iM130453a6;
        }
        int iCompareTo10 = Boolean.valueOf(m130296j()).compareTo(Boolean.valueOf(c32064hg.m130296j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130296j() && (iM130451a2 = C32075hr.m130451a(this.f123557b, c32064hg.f123557b)) != 0) {
            return iM130451a2;
        }
        int iCompareTo11 = Boolean.valueOf(m130297k()).compareTo(Boolean.valueOf(c32064hg.m130297k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130297k() && (iM130453a5 = C32075hr.m130453a(this.f123565h, c32064hg.f123565h)) != 0) {
            return iM130453a5;
        }
        int iCompareTo12 = Boolean.valueOf(m130298l()).compareTo(Boolean.valueOf(c32064hg.m130298l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m130298l() && (iM130453a4 = C32075hr.m130453a(this.f123566i, c32064hg.f123566i)) != 0) {
            return iM130453a4;
        }
        int iCompareTo13 = Boolean.valueOf(m130299m()).compareTo(Boolean.valueOf(c32064hg.m130299m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m130299m() && (iM130451a = C32075hr.m130451a(this.f123559c, c32064hg.f123559c)) != 0) {
            return iM130451a;
        }
        int iCompareTo14 = Boolean.valueOf(m130300n()).compareTo(Boolean.valueOf(c32064hg.m130300n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m130300n() && (iM130453a3 = C32075hr.m130453a(this.f123567j, c32064hg.f123567j)) != 0) {
            return iM130453a3;
        }
        int iCompareTo15 = Boolean.valueOf(m130301o()).compareTo(Boolean.valueOf(c32064hg.m130301o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (m130301o() && (iM130450a2 = C32075hr.m130450a(this.f123549a, c32064hg.f123549a)) != 0) {
            return iM130450a2;
        }
        int iCompareTo16 = Boolean.valueOf(m130302p()).compareTo(Boolean.valueOf(c32064hg.m130302p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (m130302p() && (iM130453a2 = C32075hr.m130453a(this.f123568k, c32064hg.f123568k)) != 0) {
            return iM130453a2;
        }
        int iCompareTo17 = Boolean.valueOf(m130303q()).compareTo(Boolean.valueOf(c32064hg.m130303q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (m130303q() && (iM130450a = C32075hr.m130450a(this.f123556b, c32064hg.f123556b)) != 0) {
            return iM130450a;
        }
        int iCompareTo18 = Boolean.valueOf(m130304r()).compareTo(Boolean.valueOf(c32064hg.m130304r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (m130304r() && (iM130453a = C32075hr.m130453a(this.f123569l, c32064hg.f123569l)) != 0) {
            return iM130453a;
        }
        int iCompareTo19 = Boolean.valueOf(m130305s()).compareTo(Boolean.valueOf(c32064hg.m130305s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (m130305s() && (iM130459a = C32075hr.m130459a(this.f123555a, c32064hg.f123555a)) != 0) {
            return iM130459a;
        }
        int iCompareTo20 = Boolean.valueOf(m130306t()).compareTo(Boolean.valueOf(c32064hg.m130306t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!m130306t() || (iM130455a = C32075hr.m130455a(this.f123554a, c32064hg.f123554a)) == 0) {
            return 0;
        }
        return iM130455a;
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
                if (m130290e()) {
                    m130277a();
                    return;
                }
                throw new C32086ib("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123552a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123551a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123558b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123560c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
                case 6:
                    if (b11 == 10) {
                        this.f123550a = abstractC32085ia.mo130474a();
                        m130278a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123561d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123562e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123563f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123564g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 10) {
                        this.f123557b = abstractC32085ia.mo130474a();
                        m130282b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 11) {
                        this.f123565h = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 13:
                    if (b11 == 11) {
                        this.f123566i = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 14:
                    if (b11 == 10) {
                        this.f123559c = abstractC32085ia.mo130474a();
                        m130285c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 15:
                    if (b11 == 11) {
                        this.f123567j = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 16:
                    if (b11 == 8) {
                        this.f123549a = abstractC32085ia.mo130473a();
                        m130287d(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 17:
                    if (b11 == 11) {
                        this.f123568k = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 18:
                    if (b11 == 8) {
                        this.f123556b = abstractC32085ia.mo130473a();
                        m130289e(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 19:
                    if (b11 == 11) {
                        this.f123569l = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 20:
                    if (b11 == 2) {
                        this.f123555a = abstractC32085ia.mo130496a();
                        m130291f(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 21:
                    if (b11 == 15) {
                        C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                        this.f123554a = new ArrayList(c32082hyMo130476a.f123758a);
                        for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                            this.f123554a.add(abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130506i();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130277a() throws C32086ib {
        if (this.f123558b != null) {
            if (this.f123560c != null) {
                return;
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
