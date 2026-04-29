package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32071hn implements InterfaceC32074hq<C32071hn, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C32051gu f123704a;

    /* renamed from: a */
    public String f123705a;

    /* renamed from: a */
    public List<String> f123706a;

    /* renamed from: b */
    public String f123707b;

    /* renamed from: c */
    public String f123708c;

    /* renamed from: d */
    public String f123709d;

    /* renamed from: e */
    public String f123710e;

    /* renamed from: f */
    public String f123711f;

    /* renamed from: a */
    private static final C32090if f123696a = new C32090if("XmPushActionUnSubscription");

    /* renamed from: a */
    private static final C32081hx f123695a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123697b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123698c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123699d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123700e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123701f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123702g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123703h = new C32081hx("", (byte) 15, 8);

    /* renamed from: a */
    public boolean m130414a() {
        return this.f123705a != null;
    }

    /* renamed from: b */
    public boolean m130417b() {
        return this.f123704a != null;
    }

    /* renamed from: c */
    public boolean m130419c() {
        return this.f123707b != null;
    }

    /* renamed from: d */
    public boolean m130421d() {
        return this.f123708c != null;
    }

    /* renamed from: e */
    public boolean m130423e() {
        return this.f123709d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32071hn)) {
            return m130415a((C32071hn) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32071hn m130412a(String str) {
        this.f123707b = str;
        return this;
    }

    /* renamed from: b */
    public C32071hn m130416b(String str) {
        this.f123708c = str;
        return this;
    }

    /* renamed from: c */
    public C32071hn m130418c(String str) {
        this.f123709d = str;
        return this;
    }

    /* renamed from: d */
    public C32071hn m130420d(String str) {
        this.f123710e = str;
        return this;
    }

    /* renamed from: e */
    public C32071hn m130422e(String str) {
        this.f123711f = str;
        return this;
    }

    /* renamed from: f */
    public boolean m130424f() {
        return this.f123710e != null;
    }

    /* renamed from: g */
    public boolean m130425g() {
        return this.f123711f != null;
    }

    /* renamed from: h */
    public boolean m130426h() {
        return this.f123706a != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionUnSubscription(");
        boolean z12 = false;
        if (m130414a()) {
            sb2.append("debug:");
            String str = this.f123705a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130417b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123704a;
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
        String str2 = this.f123707b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123708c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("topic:");
        String str4 = this.f123709d;
        if (str4 == null) {
            sb2.append("null");
        } else {
            sb2.append(str4);
        }
        if (m130424f()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str5 = this.f123710e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130425g()) {
            sb2.append(", ");
            sb2.append("category:");
            String str6 = this.f123711f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130426h()) {
            sb2.append(", ");
            sb2.append("aliases:");
            List<String> list = this.f123706a;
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
    public boolean m130415a(C32071hn c32071hn) {
        if (c32071hn == null) {
            return false;
        }
        boolean zM130414a = m130414a();
        boolean zM130414a2 = c32071hn.m130414a();
        if ((zM130414a || zM130414a2) && !(zM130414a && zM130414a2 && this.f123705a.equals(c32071hn.f123705a))) {
            return false;
        }
        boolean zM130417b = m130417b();
        boolean zM130417b2 = c32071hn.m130417b();
        if ((zM130417b || zM130417b2) && !(zM130417b && zM130417b2 && this.f123704a.m130019a(c32071hn.f123704a))) {
            return false;
        }
        boolean zM130419c = m130419c();
        boolean zM130419c2 = c32071hn.m130419c();
        if ((zM130419c || zM130419c2) && !(zM130419c && zM130419c2 && this.f123707b.equals(c32071hn.f123707b))) {
            return false;
        }
        boolean zM130421d = m130421d();
        boolean zM130421d2 = c32071hn.m130421d();
        if ((zM130421d || zM130421d2) && !(zM130421d && zM130421d2 && this.f123708c.equals(c32071hn.f123708c))) {
            return false;
        }
        boolean zM130423e = m130423e();
        boolean zM130423e2 = c32071hn.m130423e();
        if ((zM130423e || zM130423e2) && !(zM130423e && zM130423e2 && this.f123709d.equals(c32071hn.f123709d))) {
            return false;
        }
        boolean zM130424f = m130424f();
        boolean zM130424f2 = c32071hn.m130424f();
        if ((zM130424f || zM130424f2) && !(zM130424f && zM130424f2 && this.f123710e.equals(c32071hn.f123710e))) {
            return false;
        }
        boolean zM130425g = m130425g();
        boolean zM130425g2 = c32071hn.m130425g();
        if ((zM130425g || zM130425g2) && !(zM130425g && zM130425g2 && this.f123711f.equals(c32071hn.f123711f))) {
            return false;
        }
        boolean zM130426h = m130426h();
        boolean zM130426h2 = c32071hn.m130426h();
        if (zM130426h || zM130426h2) {
            return zM130426h && zM130426h2 && this.f123706a.equals(c32071hn.f123706a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130413a();
        abstractC32085ia.mo130491a(f123696a);
        if (this.f123705a != null && m130414a()) {
            abstractC32085ia.mo130488a(f123695a);
            abstractC32085ia.mo130492a(this.f123705a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123704a != null && m130417b()) {
            abstractC32085ia.mo130488a(f123697b);
            this.f123704a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123707b != null) {
            abstractC32085ia.mo130488a(f123698c);
            abstractC32085ia.mo130492a(this.f123707b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123708c != null) {
            abstractC32085ia.mo130488a(f123699d);
            abstractC32085ia.mo130492a(this.f123708c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123709d != null) {
            abstractC32085ia.mo130488a(f123700e);
            abstractC32085ia.mo130492a(this.f123709d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123710e != null && m130424f()) {
            abstractC32085ia.mo130488a(f123701f);
            abstractC32085ia.mo130492a(this.f123710e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123711f != null && m130425g()) {
            abstractC32085ia.mo130488a(f123702g);
            abstractC32085ia.mo130492a(this.f123711f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123706a != null && m130426h()) {
            abstractC32085ia.mo130488a(f123703h);
            abstractC32085ia.mo130489a(new C32082hy((byte) 11, this.f123706a.size()));
            Iterator<String> it = this.f123706a.iterator();
            while (it.hasNext()) {
                abstractC32085ia.mo130492a(it.next());
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32071hn c32071hn) {
        int iM130455a;
        int iM130453a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130453a5;
        int iM130452a;
        int iM130453a6;
        if (!getClass().equals(c32071hn.getClass())) {
            return getClass().getName().compareTo(c32071hn.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130414a()).compareTo(Boolean.valueOf(c32071hn.m130414a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130414a() && (iM130453a6 = C32075hr.m130453a(this.f123705a, c32071hn.f123705a)) != 0) {
            return iM130453a6;
        }
        int iCompareTo2 = Boolean.valueOf(m130417b()).compareTo(Boolean.valueOf(c32071hn.m130417b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130417b() && (iM130452a = C32075hr.m130452a(this.f123704a, c32071hn.f123704a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130419c()).compareTo(Boolean.valueOf(c32071hn.m130419c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130419c() && (iM130453a5 = C32075hr.m130453a(this.f123707b, c32071hn.f123707b)) != 0) {
            return iM130453a5;
        }
        int iCompareTo4 = Boolean.valueOf(m130421d()).compareTo(Boolean.valueOf(c32071hn.m130421d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130421d() && (iM130453a4 = C32075hr.m130453a(this.f123708c, c32071hn.f123708c)) != 0) {
            return iM130453a4;
        }
        int iCompareTo5 = Boolean.valueOf(m130423e()).compareTo(Boolean.valueOf(c32071hn.m130423e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130423e() && (iM130453a3 = C32075hr.m130453a(this.f123709d, c32071hn.f123709d)) != 0) {
            return iM130453a3;
        }
        int iCompareTo6 = Boolean.valueOf(m130424f()).compareTo(Boolean.valueOf(c32071hn.m130424f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130424f() && (iM130453a2 = C32075hr.m130453a(this.f123710e, c32071hn.f123710e)) != 0) {
            return iM130453a2;
        }
        int iCompareTo7 = Boolean.valueOf(m130425g()).compareTo(Boolean.valueOf(c32071hn.m130425g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130425g() && (iM130453a = C32075hr.m130453a(this.f123711f, c32071hn.f123711f)) != 0) {
            return iM130453a;
        }
        int iCompareTo8 = Boolean.valueOf(m130426h()).compareTo(Boolean.valueOf(c32071hn.m130426h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!m130426h() || (iM130455a = C32075hr.m130455a(this.f123706a, c32071hn.f123706a)) == 0) {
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
                m130413a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123705a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123704a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123707b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123708c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123709d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123710e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123711f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 15) {
                        C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                        this.f123706a = new ArrayList(c32082hyMo130476a.f123758a);
                        for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                            this.f123706a.add(abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130506i();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130413a() throws C32086ib {
        if (this.f123707b != null) {
            if (this.f123708c != null) {
                if (this.f123709d != null) {
                    return;
                }
                throw new C32086ib("Required field 'topic' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
