package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32067hj implements InterfaceC32074hq<C32067hj, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C32051gu f123621a;

    /* renamed from: a */
    public String f123622a;

    /* renamed from: a */
    public List<String> f123623a;

    /* renamed from: b */
    public String f123624b;

    /* renamed from: c */
    public String f123625c;

    /* renamed from: d */
    public String f123626d;

    /* renamed from: e */
    public String f123627e;

    /* renamed from: f */
    public String f123628f;

    /* renamed from: a */
    private static final C32090if f123613a = new C32090if("XmPushActionSubscription");

    /* renamed from: a */
    private static final C32081hx f123612a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123614b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123615c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123616d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123617e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123618f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123619g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123620h = new C32081hx("", (byte) 15, 8);

    /* renamed from: a */
    public boolean m130344a() {
        return this.f123622a != null;
    }

    /* renamed from: b */
    public boolean m130347b() {
        return this.f123621a != null;
    }

    /* renamed from: c */
    public boolean m130349c() {
        return this.f123624b != null;
    }

    /* renamed from: d */
    public boolean m130351d() {
        return this.f123625c != null;
    }

    /* renamed from: e */
    public boolean m130353e() {
        return this.f123626d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32067hj)) {
            return m130345a((C32067hj) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32067hj m130342a(String str) {
        this.f123624b = str;
        return this;
    }

    /* renamed from: b */
    public C32067hj m130346b(String str) {
        this.f123625c = str;
        return this;
    }

    /* renamed from: c */
    public C32067hj m130348c(String str) {
        this.f123626d = str;
        return this;
    }

    /* renamed from: d */
    public C32067hj m130350d(String str) {
        this.f123627e = str;
        return this;
    }

    /* renamed from: e */
    public C32067hj m130352e(String str) {
        this.f123628f = str;
        return this;
    }

    /* renamed from: f */
    public boolean m130354f() {
        return this.f123627e != null;
    }

    /* renamed from: g */
    public boolean m130355g() {
        return this.f123628f != null;
    }

    /* renamed from: h */
    public boolean m130356h() {
        return this.f123623a != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionSubscription(");
        boolean z12 = false;
        if (m130344a()) {
            sb2.append("debug:");
            String str = this.f123622a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130347b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123621a;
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
        String str2 = this.f123624b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123625c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("topic:");
        String str4 = this.f123626d;
        if (str4 == null) {
            sb2.append("null");
        } else {
            sb2.append(str4);
        }
        if (m130354f()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str5 = this.f123627e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130355g()) {
            sb2.append(", ");
            sb2.append("category:");
            String str6 = this.f123628f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130356h()) {
            sb2.append(", ");
            sb2.append("aliases:");
            List<String> list = this.f123623a;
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
    public boolean m130345a(C32067hj c32067hj) {
        if (c32067hj == null) {
            return false;
        }
        boolean zM130344a = m130344a();
        boolean zM130344a2 = c32067hj.m130344a();
        if ((zM130344a || zM130344a2) && !(zM130344a && zM130344a2 && this.f123622a.equals(c32067hj.f123622a))) {
            return false;
        }
        boolean zM130347b = m130347b();
        boolean zM130347b2 = c32067hj.m130347b();
        if ((zM130347b || zM130347b2) && !(zM130347b && zM130347b2 && this.f123621a.m130019a(c32067hj.f123621a))) {
            return false;
        }
        boolean zM130349c = m130349c();
        boolean zM130349c2 = c32067hj.m130349c();
        if ((zM130349c || zM130349c2) && !(zM130349c && zM130349c2 && this.f123624b.equals(c32067hj.f123624b))) {
            return false;
        }
        boolean zM130351d = m130351d();
        boolean zM130351d2 = c32067hj.m130351d();
        if ((zM130351d || zM130351d2) && !(zM130351d && zM130351d2 && this.f123625c.equals(c32067hj.f123625c))) {
            return false;
        }
        boolean zM130353e = m130353e();
        boolean zM130353e2 = c32067hj.m130353e();
        if ((zM130353e || zM130353e2) && !(zM130353e && zM130353e2 && this.f123626d.equals(c32067hj.f123626d))) {
            return false;
        }
        boolean zM130354f = m130354f();
        boolean zM130354f2 = c32067hj.m130354f();
        if ((zM130354f || zM130354f2) && !(zM130354f && zM130354f2 && this.f123627e.equals(c32067hj.f123627e))) {
            return false;
        }
        boolean zM130355g = m130355g();
        boolean zM130355g2 = c32067hj.m130355g();
        if ((zM130355g || zM130355g2) && !(zM130355g && zM130355g2 && this.f123628f.equals(c32067hj.f123628f))) {
            return false;
        }
        boolean zM130356h = m130356h();
        boolean zM130356h2 = c32067hj.m130356h();
        if (zM130356h || zM130356h2) {
            return zM130356h && zM130356h2 && this.f123623a.equals(c32067hj.f123623a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130343a();
        abstractC32085ia.mo130491a(f123613a);
        if (this.f123622a != null && m130344a()) {
            abstractC32085ia.mo130488a(f123612a);
            abstractC32085ia.mo130492a(this.f123622a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123621a != null && m130347b()) {
            abstractC32085ia.mo130488a(f123614b);
            this.f123621a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123624b != null) {
            abstractC32085ia.mo130488a(f123615c);
            abstractC32085ia.mo130492a(this.f123624b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123625c != null) {
            abstractC32085ia.mo130488a(f123616d);
            abstractC32085ia.mo130492a(this.f123625c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123626d != null) {
            abstractC32085ia.mo130488a(f123617e);
            abstractC32085ia.mo130492a(this.f123626d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123627e != null && m130354f()) {
            abstractC32085ia.mo130488a(f123618f);
            abstractC32085ia.mo130492a(this.f123627e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123628f != null && m130355g()) {
            abstractC32085ia.mo130488a(f123619g);
            abstractC32085ia.mo130492a(this.f123628f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123623a != null && m130356h()) {
            abstractC32085ia.mo130488a(f123620h);
            abstractC32085ia.mo130489a(new C32082hy((byte) 11, this.f123623a.size()));
            Iterator<String> it = this.f123623a.iterator();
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
    public int compareTo(C32067hj c32067hj) {
        int iM130455a;
        int iM130453a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130453a5;
        int iM130452a;
        int iM130453a6;
        if (!getClass().equals(c32067hj.getClass())) {
            return getClass().getName().compareTo(c32067hj.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130344a()).compareTo(Boolean.valueOf(c32067hj.m130344a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130344a() && (iM130453a6 = C32075hr.m130453a(this.f123622a, c32067hj.f123622a)) != 0) {
            return iM130453a6;
        }
        int iCompareTo2 = Boolean.valueOf(m130347b()).compareTo(Boolean.valueOf(c32067hj.m130347b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130347b() && (iM130452a = C32075hr.m130452a(this.f123621a, c32067hj.f123621a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130349c()).compareTo(Boolean.valueOf(c32067hj.m130349c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130349c() && (iM130453a5 = C32075hr.m130453a(this.f123624b, c32067hj.f123624b)) != 0) {
            return iM130453a5;
        }
        int iCompareTo4 = Boolean.valueOf(m130351d()).compareTo(Boolean.valueOf(c32067hj.m130351d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130351d() && (iM130453a4 = C32075hr.m130453a(this.f123625c, c32067hj.f123625c)) != 0) {
            return iM130453a4;
        }
        int iCompareTo5 = Boolean.valueOf(m130353e()).compareTo(Boolean.valueOf(c32067hj.m130353e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130353e() && (iM130453a3 = C32075hr.m130453a(this.f123626d, c32067hj.f123626d)) != 0) {
            return iM130453a3;
        }
        int iCompareTo6 = Boolean.valueOf(m130354f()).compareTo(Boolean.valueOf(c32067hj.m130354f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130354f() && (iM130453a2 = C32075hr.m130453a(this.f123627e, c32067hj.f123627e)) != 0) {
            return iM130453a2;
        }
        int iCompareTo7 = Boolean.valueOf(m130355g()).compareTo(Boolean.valueOf(c32067hj.m130355g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130355g() && (iM130453a = C32075hr.m130453a(this.f123628f, c32067hj.f123628f)) != 0) {
            return iM130453a;
        }
        int iCompareTo8 = Boolean.valueOf(m130356h()).compareTo(Boolean.valueOf(c32067hj.m130356h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!m130356h() || (iM130455a = C32075hr.m130455a(this.f123623a, c32067hj.f123623a)) == 0) {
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
                m130343a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123622a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123621a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123624b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123625c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123626d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123627e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123628f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 15) {
                        C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                        this.f123623a = new ArrayList(c32082hyMo130476a.f123758a);
                        for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                            this.f123623a.add(abstractC32085ia.mo130480a());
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
    public void m130343a() throws C32086ib {
        if (this.f123624b != null) {
            if (this.f123625c != null) {
                if (this.f123626d != null) {
                    return;
                }
                throw new C32086ib("Required field 'topic' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
