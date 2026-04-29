package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gr */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32048gr implements InterfaceC32074hq<C32048gr, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123228a;

    /* renamed from: a */
    public C32049gs f123229a;

    /* renamed from: a */
    public C32051gu f123230a;

    /* renamed from: a */
    public String f123231a;

    /* renamed from: a */
    private BitSet f123232a = new BitSet(4);

    /* renamed from: a */
    public boolean f123233a = false;

    /* renamed from: b */
    public long f123234b;

    /* renamed from: b */
    public String f123235b;

    /* renamed from: c */
    public long f123236c;

    /* renamed from: c */
    public String f123237c;

    /* renamed from: d */
    public String f123238d;

    /* renamed from: e */
    public String f123239e;

    /* renamed from: f */
    public String f123240f;

    /* renamed from: g */
    public String f123241g;

    /* renamed from: h */
    public String f123242h;

    /* renamed from: i */
    public String f123243i;

    /* renamed from: j */
    public String f123244j;

    /* renamed from: k */
    public String f123245k;

    /* renamed from: l */
    public String f123246l;

    /* renamed from: a */
    private static final C32090if f123210a = new C32090if("PushMessage");

    /* renamed from: a */
    private static final C32081hx f123209a = new C32081hx("", (byte) 12, 1);

    /* renamed from: b */
    private static final C32081hx f123211b = new C32081hx("", (byte) 11, 2);

    /* renamed from: c */
    private static final C32081hx f123212c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123213d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123214e = new C32081hx("", (byte) 10, 5);

    /* renamed from: f */
    private static final C32081hx f123215f = new C32081hx("", (byte) 10, 6);

    /* renamed from: g */
    private static final C32081hx f123216g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123217h = new C32081hx("", (byte) 11, 8);

    /* renamed from: i */
    private static final C32081hx f123218i = new C32081hx("", (byte) 11, 9);

    /* renamed from: j */
    private static final C32081hx f123219j = new C32081hx("", (byte) 11, 10);

    /* renamed from: k */
    private static final C32081hx f123220k = new C32081hx("", (byte) 11, 11);

    /* renamed from: l */
    private static final C32081hx f123221l = new C32081hx("", (byte) 12, 12);

    /* renamed from: m */
    private static final C32081hx f123222m = new C32081hx("", (byte) 11, 13);

    /* renamed from: n */
    private static final C32081hx f123223n = new C32081hx("", (byte) 2, 14);

    /* renamed from: o */
    private static final C32081hx f123224o = new C32081hx("", (byte) 11, 15);

    /* renamed from: p */
    private static final C32081hx f123225p = new C32081hx("", (byte) 10, 16);

    /* renamed from: q */
    private static final C32081hx f123226q = new C32081hx("", (byte) 11, 20);

    /* renamed from: r */
    private static final C32081hx f123227r = new C32081hx("", (byte) 11, 21);

    /* renamed from: a */
    public boolean m129946a() {
        return this.f123230a != null;
    }

    /* renamed from: b */
    public boolean m129950b() {
        return this.f123231a != null;
    }

    /* renamed from: c */
    public boolean m129953c() {
        return this.f123235b != null;
    }

    /* renamed from: d */
    public boolean m129955d() {
        return this.f123237c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32048gr)) {
            return m129947a((C32048gr) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m129943a() {
        return this.f123231a;
    }

    /* renamed from: b */
    public String m129948b() {
        return this.f123235b;
    }

    /* renamed from: c */
    public String m129951c() {
        return this.f123237c;
    }

    /* renamed from: d */
    public void m129954d(boolean z11) {
        this.f123232a.set(3, z11);
    }

    /* renamed from: e */
    public boolean m129956e() {
        return this.f123232a.get(0);
    }

    /* renamed from: f */
    public boolean m129957f() {
        return this.f123232a.get(1);
    }

    /* renamed from: g */
    public boolean m129958g() {
        return this.f123238d != null;
    }

    /* renamed from: h */
    public boolean m129959h() {
        return this.f123239e != null;
    }

    /* renamed from: i */
    public boolean m129960i() {
        return this.f123240f != null;
    }

    /* renamed from: j */
    public boolean m129961j() {
        return this.f123241g != null;
    }

    /* renamed from: k */
    public boolean m129962k() {
        return this.f123242h != null;
    }

    /* renamed from: l */
    public boolean m129963l() {
        return this.f123229a != null;
    }

    /* renamed from: m */
    public boolean m129964m() {
        return this.f123243i != null;
    }

    /* renamed from: n */
    public boolean m129965n() {
        return this.f123232a.get(2);
    }

    /* renamed from: o */
    public boolean m129966o() {
        return this.f123244j != null;
    }

    /* renamed from: p */
    public boolean m129967p() {
        return this.f123232a.get(3);
    }

    /* renamed from: q */
    public boolean m129968q() {
        return this.f123245k != null;
    }

    /* renamed from: r */
    public boolean m129969r() {
        return this.f123246l != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PushMessage(");
        if (m129946a()) {
            sb2.append("to:");
            C32051gu c32051gu = this.f123230a;
            if (c32051gu == null) {
                sb2.append("null");
            } else {
                sb2.append(c32051gu);
            }
            sb2.append(", ");
        }
        sb2.append("id:");
        String str = this.f123231a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str2 = this.f123235b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("payload:");
        String str3 = this.f123237c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        if (m129956e()) {
            sb2.append(", ");
            sb2.append("createAt:");
            sb2.append(this.f123228a);
        }
        if (m129957f()) {
            sb2.append(", ");
            sb2.append("ttl:");
            sb2.append(this.f123234b);
        }
        if (m129958g()) {
            sb2.append(", ");
            sb2.append("collapseKey:");
            String str4 = this.f123238d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m129959h()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str5 = this.f123239e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m129960i()) {
            sb2.append(", ");
            sb2.append("regId:");
            String str6 = this.f123240f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m129961j()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123241g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m129962k()) {
            sb2.append(", ");
            sb2.append("topic:");
            String str8 = this.f123242h;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        if (m129963l()) {
            sb2.append(", ");
            sb2.append("metaInfo:");
            C32049gs c32049gs = this.f123229a;
            if (c32049gs == null) {
                sb2.append("null");
            } else {
                sb2.append(c32049gs);
            }
        }
        if (m129964m()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str9 = this.f123243i;
            if (str9 == null) {
                sb2.append("null");
            } else {
                sb2.append(str9);
            }
        }
        if (m129965n()) {
            sb2.append(", ");
            sb2.append("isOnline:");
            sb2.append(this.f123233a);
        }
        if (m129966o()) {
            sb2.append(", ");
            sb2.append("userAccount:");
            String str10 = this.f123244j;
            if (str10 == null) {
                sb2.append("null");
            } else {
                sb2.append(str10);
            }
        }
        if (m129967p()) {
            sb2.append(", ");
            sb2.append("miid:");
            sb2.append(this.f123236c);
        }
        if (m129968q()) {
            sb2.append(", ");
            sb2.append("imeiMd5:");
            String str11 = this.f123245k;
            if (str11 == null) {
                sb2.append("null");
            } else {
                sb2.append(str11);
            }
        }
        if (m129969r()) {
            sb2.append(", ");
            sb2.append("deviceId:");
            String str12 = this.f123246l;
            if (str12 == null) {
                sb2.append("null");
            } else {
                sb2.append(str12);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public long m129942a() {
        return this.f123228a;
    }

    /* renamed from: b */
    public void m129949b(boolean z11) {
        this.f123232a.set(1, z11);
    }

    /* renamed from: c */
    public void m129952c(boolean z11) {
        this.f123232a.set(2, z11);
    }

    /* renamed from: a */
    public void m129945a(boolean z11) {
        this.f123232a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129944a();
        abstractC32085ia.mo130491a(f123210a);
        if (this.f123230a != null && m129946a()) {
            abstractC32085ia.mo130488a(f123209a);
            this.f123230a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123231a != null) {
            abstractC32085ia.mo130488a(f123211b);
            abstractC32085ia.mo130492a(this.f123231a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123235b != null) {
            abstractC32085ia.mo130488a(f123212c);
            abstractC32085ia.mo130492a(this.f123235b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123237c != null) {
            abstractC32085ia.mo130488a(f123213d);
            abstractC32085ia.mo130492a(this.f123237c);
            abstractC32085ia.mo130497b();
        }
        if (m129956e()) {
            abstractC32085ia.mo130488a(f123214e);
            abstractC32085ia.mo130487a(this.f123228a);
            abstractC32085ia.mo130497b();
        }
        if (m129957f()) {
            abstractC32085ia.mo130488a(f123215f);
            abstractC32085ia.mo130487a(this.f123234b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123238d != null && m129958g()) {
            abstractC32085ia.mo130488a(f123216g);
            abstractC32085ia.mo130492a(this.f123238d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123239e != null && m129959h()) {
            abstractC32085ia.mo130488a(f123217h);
            abstractC32085ia.mo130492a(this.f123239e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123240f != null && m129960i()) {
            abstractC32085ia.mo130488a(f123218i);
            abstractC32085ia.mo130492a(this.f123240f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123241g != null && m129961j()) {
            abstractC32085ia.mo130488a(f123219j);
            abstractC32085ia.mo130492a(this.f123241g);
            abstractC32085ia.mo130497b();
        }
        if (this.f123242h != null && m129962k()) {
            abstractC32085ia.mo130488a(f123220k);
            abstractC32085ia.mo130492a(this.f123242h);
            abstractC32085ia.mo130497b();
        }
        if (this.f123229a != null && m129963l()) {
            abstractC32085ia.mo130488a(f123221l);
            this.f123229a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123243i != null && m129964m()) {
            abstractC32085ia.mo130488a(f123222m);
            abstractC32085ia.mo130492a(this.f123243i);
            abstractC32085ia.mo130497b();
        }
        if (m129965n()) {
            abstractC32085ia.mo130488a(f123223n);
            abstractC32085ia.mo130495a(this.f123233a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123244j != null && m129966o()) {
            abstractC32085ia.mo130488a(f123224o);
            abstractC32085ia.mo130492a(this.f123244j);
            abstractC32085ia.mo130497b();
        }
        if (m129967p()) {
            abstractC32085ia.mo130488a(f123225p);
            abstractC32085ia.mo130487a(this.f123236c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123245k != null && m129968q()) {
            abstractC32085ia.mo130488a(f123226q);
            abstractC32085ia.mo130492a(this.f123245k);
            abstractC32085ia.mo130497b();
        }
        if (this.f123246l != null && m129969r()) {
            abstractC32085ia.mo130488a(f123227r);
            abstractC32085ia.mo130492a(this.f123246l);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m129947a(C32048gr c32048gr) {
        if (c32048gr == null) {
            return false;
        }
        boolean zM129946a = m129946a();
        boolean zM129946a2 = c32048gr.m129946a();
        if ((zM129946a || zM129946a2) && !(zM129946a && zM129946a2 && this.f123230a.m130019a(c32048gr.f123230a))) {
            return false;
        }
        boolean zM129950b = m129950b();
        boolean zM129950b2 = c32048gr.m129950b();
        if ((zM129950b || zM129950b2) && !(zM129950b && zM129950b2 && this.f123231a.equals(c32048gr.f123231a))) {
            return false;
        }
        boolean zM129953c = m129953c();
        boolean zM129953c2 = c32048gr.m129953c();
        if ((zM129953c || zM129953c2) && !(zM129953c && zM129953c2 && this.f123235b.equals(c32048gr.f123235b))) {
            return false;
        }
        boolean zM129955d = m129955d();
        boolean zM129955d2 = c32048gr.m129955d();
        if ((zM129955d || zM129955d2) && !(zM129955d && zM129955d2 && this.f123237c.equals(c32048gr.f123237c))) {
            return false;
        }
        boolean zM129956e = m129956e();
        boolean zM129956e2 = c32048gr.m129956e();
        if ((zM129956e || zM129956e2) && !(zM129956e && zM129956e2 && this.f123228a == c32048gr.f123228a)) {
            return false;
        }
        boolean zM129957f = m129957f();
        boolean zM129957f2 = c32048gr.m129957f();
        if ((zM129957f || zM129957f2) && !(zM129957f && zM129957f2 && this.f123234b == c32048gr.f123234b)) {
            return false;
        }
        boolean zM129958g = m129958g();
        boolean zM129958g2 = c32048gr.m129958g();
        if ((zM129958g || zM129958g2) && !(zM129958g && zM129958g2 && this.f123238d.equals(c32048gr.f123238d))) {
            return false;
        }
        boolean zM129959h = m129959h();
        boolean zM129959h2 = c32048gr.m129959h();
        if ((zM129959h || zM129959h2) && !(zM129959h && zM129959h2 && this.f123239e.equals(c32048gr.f123239e))) {
            return false;
        }
        boolean zM129960i = m129960i();
        boolean zM129960i2 = c32048gr.m129960i();
        if ((zM129960i || zM129960i2) && !(zM129960i && zM129960i2 && this.f123240f.equals(c32048gr.f123240f))) {
            return false;
        }
        boolean zM129961j = m129961j();
        boolean zM129961j2 = c32048gr.m129961j();
        if ((zM129961j || zM129961j2) && !(zM129961j && zM129961j2 && this.f123241g.equals(c32048gr.f123241g))) {
            return false;
        }
        boolean zM129962k = m129962k();
        boolean zM129962k2 = c32048gr.m129962k();
        if ((zM129962k || zM129962k2) && !(zM129962k && zM129962k2 && this.f123242h.equals(c32048gr.f123242h))) {
            return false;
        }
        boolean zM129963l = m129963l();
        boolean zM129963l2 = c32048gr.m129963l();
        if ((zM129963l || zM129963l2) && !(zM129963l && zM129963l2 && this.f123229a.m129983a(c32048gr.f123229a))) {
            return false;
        }
        boolean zM129964m = m129964m();
        boolean zM129964m2 = c32048gr.m129964m();
        if ((zM129964m || zM129964m2) && !(zM129964m && zM129964m2 && this.f123243i.equals(c32048gr.f123243i))) {
            return false;
        }
        boolean zM129965n = m129965n();
        boolean zM129965n2 = c32048gr.m129965n();
        if ((zM129965n || zM129965n2) && !(zM129965n && zM129965n2 && this.f123233a == c32048gr.f123233a)) {
            return false;
        }
        boolean zM129966o = m129966o();
        boolean zM129966o2 = c32048gr.m129966o();
        if ((zM129966o || zM129966o2) && !(zM129966o && zM129966o2 && this.f123244j.equals(c32048gr.f123244j))) {
            return false;
        }
        boolean zM129967p = m129967p();
        boolean zM129967p2 = c32048gr.m129967p();
        if ((zM129967p || zM129967p2) && !(zM129967p && zM129967p2 && this.f123236c == c32048gr.f123236c)) {
            return false;
        }
        boolean zM129968q = m129968q();
        boolean zM129968q2 = c32048gr.m129968q();
        if ((zM129968q || zM129968q2) && !(zM129968q && zM129968q2 && this.f123245k.equals(c32048gr.f123245k))) {
            return false;
        }
        boolean zM129969r = m129969r();
        boolean zM129969r2 = c32048gr.m129969r();
        if (zM129969r || zM129969r2) {
            return zM129969r && zM129969r2 && this.f123246l.equals(c32048gr.f123246l);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32048gr c32048gr) {
        int iM130453a;
        int iM130453a2;
        int iM130451a;
        int iM130453a3;
        int iM130459a;
        int iM130453a4;
        int iM130452a;
        int iM130453a5;
        int iM130453a6;
        int iM130453a7;
        int iM130453a8;
        int iM130453a9;
        int iM130451a2;
        int iM130451a3;
        int iM130453a10;
        int iM130453a11;
        int iM130453a12;
        int iM130452a2;
        if (!getClass().equals(c32048gr.getClass())) {
            return getClass().getName().compareTo(c32048gr.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129946a()).compareTo(Boolean.valueOf(c32048gr.m129946a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129946a() && (iM130452a2 = C32075hr.m130452a(this.f123230a, c32048gr.f123230a)) != 0) {
            return iM130452a2;
        }
        int iCompareTo2 = Boolean.valueOf(m129950b()).compareTo(Boolean.valueOf(c32048gr.m129950b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129950b() && (iM130453a12 = C32075hr.m130453a(this.f123231a, c32048gr.f123231a)) != 0) {
            return iM130453a12;
        }
        int iCompareTo3 = Boolean.valueOf(m129953c()).compareTo(Boolean.valueOf(c32048gr.m129953c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m129953c() && (iM130453a11 = C32075hr.m130453a(this.f123235b, c32048gr.f123235b)) != 0) {
            return iM130453a11;
        }
        int iCompareTo4 = Boolean.valueOf(m129955d()).compareTo(Boolean.valueOf(c32048gr.m129955d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m129955d() && (iM130453a10 = C32075hr.m130453a(this.f123237c, c32048gr.f123237c)) != 0) {
            return iM130453a10;
        }
        int iCompareTo5 = Boolean.valueOf(m129956e()).compareTo(Boolean.valueOf(c32048gr.m129956e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m129956e() && (iM130451a3 = C32075hr.m130451a(this.f123228a, c32048gr.f123228a)) != 0) {
            return iM130451a3;
        }
        int iCompareTo6 = Boolean.valueOf(m129957f()).compareTo(Boolean.valueOf(c32048gr.m129957f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m129957f() && (iM130451a2 = C32075hr.m130451a(this.f123234b, c32048gr.f123234b)) != 0) {
            return iM130451a2;
        }
        int iCompareTo7 = Boolean.valueOf(m129958g()).compareTo(Boolean.valueOf(c32048gr.m129958g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m129958g() && (iM130453a9 = C32075hr.m130453a(this.f123238d, c32048gr.f123238d)) != 0) {
            return iM130453a9;
        }
        int iCompareTo8 = Boolean.valueOf(m129959h()).compareTo(Boolean.valueOf(c32048gr.m129959h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m129959h() && (iM130453a8 = C32075hr.m130453a(this.f123239e, c32048gr.f123239e)) != 0) {
            return iM130453a8;
        }
        int iCompareTo9 = Boolean.valueOf(m129960i()).compareTo(Boolean.valueOf(c32048gr.m129960i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m129960i() && (iM130453a7 = C32075hr.m130453a(this.f123240f, c32048gr.f123240f)) != 0) {
            return iM130453a7;
        }
        int iCompareTo10 = Boolean.valueOf(m129961j()).compareTo(Boolean.valueOf(c32048gr.m129961j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m129961j() && (iM130453a6 = C32075hr.m130453a(this.f123241g, c32048gr.f123241g)) != 0) {
            return iM130453a6;
        }
        int iCompareTo11 = Boolean.valueOf(m129962k()).compareTo(Boolean.valueOf(c32048gr.m129962k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m129962k() && (iM130453a5 = C32075hr.m130453a(this.f123242h, c32048gr.f123242h)) != 0) {
            return iM130453a5;
        }
        int iCompareTo12 = Boolean.valueOf(m129963l()).compareTo(Boolean.valueOf(c32048gr.m129963l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m129963l() && (iM130452a = C32075hr.m130452a(this.f123229a, c32048gr.f123229a)) != 0) {
            return iM130452a;
        }
        int iCompareTo13 = Boolean.valueOf(m129964m()).compareTo(Boolean.valueOf(c32048gr.m129964m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m129964m() && (iM130453a4 = C32075hr.m130453a(this.f123243i, c32048gr.f123243i)) != 0) {
            return iM130453a4;
        }
        int iCompareTo14 = Boolean.valueOf(m129965n()).compareTo(Boolean.valueOf(c32048gr.m129965n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m129965n() && (iM130459a = C32075hr.m130459a(this.f123233a, c32048gr.f123233a)) != 0) {
            return iM130459a;
        }
        int iCompareTo15 = Boolean.valueOf(m129966o()).compareTo(Boolean.valueOf(c32048gr.m129966o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (m129966o() && (iM130453a3 = C32075hr.m130453a(this.f123244j, c32048gr.f123244j)) != 0) {
            return iM130453a3;
        }
        int iCompareTo16 = Boolean.valueOf(m129967p()).compareTo(Boolean.valueOf(c32048gr.m129967p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (m129967p() && (iM130451a = C32075hr.m130451a(this.f123236c, c32048gr.f123236c)) != 0) {
            return iM130451a;
        }
        int iCompareTo17 = Boolean.valueOf(m129968q()).compareTo(Boolean.valueOf(c32048gr.m129968q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (m129968q() && (iM130453a2 = C32075hr.m130453a(this.f123245k, c32048gr.f123245k)) != 0) {
            return iM130453a2;
        }
        int iCompareTo18 = Boolean.valueOf(m129969r()).compareTo(Boolean.valueOf(c32048gr.m129969r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!m129969r() || (iM130453a = C32075hr.m130453a(this.f123246l, c32048gr.f123246l)) == 0) {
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
                m129944a();
                return;
            }
            short s11 = c32081hxMo130475a.f123756a;
            if (s11 != 20) {
                if (s11 != 21) {
                    switch (s11) {
                        case 1:
                            if (b11 == 12) {
                                C32051gu c32051gu = new C32051gu();
                                this.f123230a = c32051gu;
                                c32051gu.mo129487a(abstractC32085ia);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 2:
                            if (b11 == 11) {
                                this.f123231a = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 3:
                            if (b11 == 11) {
                                this.f123235b = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 4:
                            if (b11 == 11) {
                                this.f123237c = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 5:
                            if (b11 == 10) {
                                this.f123228a = abstractC32085ia.mo130474a();
                                m129945a(true);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 6:
                            if (b11 == 10) {
                                this.f123234b = abstractC32085ia.mo130474a();
                                m129949b(true);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 7:
                            if (b11 == 11) {
                                this.f123238d = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 8:
                            if (b11 == 11) {
                                this.f123239e = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 9:
                            if (b11 == 11) {
                                this.f123240f = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 10:
                            if (b11 == 11) {
                                this.f123241g = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 11:
                            if (b11 == 11) {
                                this.f123242h = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 12:
                            if (b11 == 12) {
                                C32049gs c32049gs = new C32049gs();
                                this.f123229a = c32049gs;
                                c32049gs.mo129487a(abstractC32085ia);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 13:
                            if (b11 == 11) {
                                this.f123243i = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 14:
                            if (b11 == 2) {
                                this.f123233a = abstractC32085ia.mo130496a();
                                m129952c(true);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 15:
                            if (b11 == 11) {
                                this.f123244j = abstractC32085ia.mo130480a();
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        case 16:
                            if (b11 == 10) {
                                this.f123236c = abstractC32085ia.mo130474a();
                                m129954d(true);
                                break;
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                                break;
                            }
                        default:
                            C32088id.m130541a(abstractC32085ia, b11);
                            break;
                    }
                } else if (b11 == 11) {
                    this.f123246l = abstractC32085ia.mo130480a();
                } else {
                    C32088id.m130541a(abstractC32085ia, b11);
                }
            } else if (b11 == 11) {
                this.f123245k = abstractC32085ia.mo130480a();
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m129944a() throws C32086ib {
        if (this.f123231a != null) {
            if (this.f123235b != null) {
                if (this.f123237c != null) {
                    return;
                }
                throw new C32086ib("Required field 'payload' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
