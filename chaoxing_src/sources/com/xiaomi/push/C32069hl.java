package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32069hl implements InterfaceC32074hq<C32069hl, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123662a;

    /* renamed from: a */
    public C32051gu f123663a;

    /* renamed from: a */
    public String f123664a;

    /* renamed from: a */
    private BitSet f123665a = new BitSet(2);

    /* renamed from: a */
    public boolean f123666a = true;

    /* renamed from: b */
    public String f123667b;

    /* renamed from: c */
    public String f123668c;

    /* renamed from: d */
    public String f123669d;

    /* renamed from: e */
    public String f123670e;

    /* renamed from: f */
    public String f123671f;

    /* renamed from: g */
    public String f123672g;

    /* renamed from: h */
    public String f123673h;

    /* renamed from: i */
    public String f123674i;

    /* renamed from: a */
    private static final C32090if f123650a = new C32090if("XmPushActionUnRegistration");

    /* renamed from: a */
    private static final C32081hx f123649a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123651b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123652c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123653d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123654e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123655f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123656g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123657h = new C32081hx("", (byte) 11, 8);

    /* renamed from: i */
    private static final C32081hx f123658i = new C32081hx("", (byte) 11, 9);

    /* renamed from: j */
    private static final C32081hx f123659j = new C32081hx("", (byte) 11, 10);

    /* renamed from: k */
    private static final C32081hx f123660k = new C32081hx("", (byte) 2, 11);

    /* renamed from: l */
    private static final C32081hx f123661l = new C32081hx("", (byte) 10, 12);

    /* renamed from: a */
    public boolean m130377a() {
        return this.f123664a != null;
    }

    /* renamed from: b */
    public boolean m130381b() {
        return this.f123663a != null;
    }

    /* renamed from: c */
    public boolean m130383c() {
        return this.f123667b != null;
    }

    /* renamed from: d */
    public boolean m130385d() {
        return this.f123668c != null;
    }

    /* renamed from: e */
    public boolean m130387e() {
        return this.f123669d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32069hl)) {
            return m130378a((C32069hl) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32069hl m130374a(String str) {
        this.f123667b = str;
        return this;
    }

    /* renamed from: b */
    public C32069hl m130379b(String str) {
        this.f123668c = str;
        return this;
    }

    /* renamed from: c */
    public C32069hl m130382c(String str) {
        this.f123669d = str;
        return this;
    }

    /* renamed from: d */
    public C32069hl m130384d(String str) {
        this.f123671f = str;
        return this;
    }

    /* renamed from: e */
    public C32069hl m130386e(String str) {
        this.f123672g = str;
        return this;
    }

    /* renamed from: f */
    public boolean m130388f() {
        return this.f123670e != null;
    }

    /* renamed from: g */
    public boolean m130389g() {
        return this.f123671f != null;
    }

    /* renamed from: h */
    public boolean m130390h() {
        return this.f123672g != null;
    }

    /* renamed from: i */
    public boolean m130391i() {
        return this.f123673h != null;
    }

    /* renamed from: j */
    public boolean m130392j() {
        return this.f123674i != null;
    }

    /* renamed from: k */
    public boolean m130393k() {
        return this.f123665a.get(0);
    }

    /* renamed from: l */
    public boolean m130394l() {
        return this.f123665a.get(1);
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionUnRegistration(");
        boolean z12 = false;
        if (m130377a()) {
            sb2.append("debug:");
            String str = this.f123664a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130381b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123663a;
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
        String str2 = this.f123667b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123668c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        if (m130387e()) {
            sb2.append(", ");
            sb2.append("regId:");
            String str4 = this.f123669d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130388f()) {
            sb2.append(", ");
            sb2.append("appVersion:");
            String str5 = this.f123670e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130389g()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123671f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130390h()) {
            sb2.append(", ");
            sb2.append("token:");
            String str7 = this.f123672g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m130391i()) {
            sb2.append(", ");
            sb2.append("deviceId:");
            String str8 = this.f123673h;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        if (m130392j()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str9 = this.f123674i;
            if (str9 == null) {
                sb2.append("null");
            } else {
                sb2.append(str9);
            }
        }
        if (m130393k()) {
            sb2.append(", ");
            sb2.append("needAck:");
            sb2.append(this.f123666a);
        }
        if (m130394l()) {
            sb2.append(", ");
            sb2.append("createdTs:");
            sb2.append(this.f123662a);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public void m130376a(boolean z11) {
        this.f123665a.set(0, z11);
    }

    /* renamed from: b */
    public void m130380b(boolean z11) {
        this.f123665a.set(1, z11);
    }

    /* renamed from: a */
    public boolean m130378a(C32069hl c32069hl) {
        if (c32069hl == null) {
            return false;
        }
        boolean zM130377a = m130377a();
        boolean zM130377a2 = c32069hl.m130377a();
        if ((zM130377a || zM130377a2) && !(zM130377a && zM130377a2 && this.f123664a.equals(c32069hl.f123664a))) {
            return false;
        }
        boolean zM130381b = m130381b();
        boolean zM130381b2 = c32069hl.m130381b();
        if ((zM130381b || zM130381b2) && !(zM130381b && zM130381b2 && this.f123663a.m130019a(c32069hl.f123663a))) {
            return false;
        }
        boolean zM130383c = m130383c();
        boolean zM130383c2 = c32069hl.m130383c();
        if ((zM130383c || zM130383c2) && !(zM130383c && zM130383c2 && this.f123667b.equals(c32069hl.f123667b))) {
            return false;
        }
        boolean zM130385d = m130385d();
        boolean zM130385d2 = c32069hl.m130385d();
        if ((zM130385d || zM130385d2) && !(zM130385d && zM130385d2 && this.f123668c.equals(c32069hl.f123668c))) {
            return false;
        }
        boolean zM130387e = m130387e();
        boolean zM130387e2 = c32069hl.m130387e();
        if ((zM130387e || zM130387e2) && !(zM130387e && zM130387e2 && this.f123669d.equals(c32069hl.f123669d))) {
            return false;
        }
        boolean zM130388f = m130388f();
        boolean zM130388f2 = c32069hl.m130388f();
        if ((zM130388f || zM130388f2) && !(zM130388f && zM130388f2 && this.f123670e.equals(c32069hl.f123670e))) {
            return false;
        }
        boolean zM130389g = m130389g();
        boolean zM130389g2 = c32069hl.m130389g();
        if ((zM130389g || zM130389g2) && !(zM130389g && zM130389g2 && this.f123671f.equals(c32069hl.f123671f))) {
            return false;
        }
        boolean zM130390h = m130390h();
        boolean zM130390h2 = c32069hl.m130390h();
        if ((zM130390h || zM130390h2) && !(zM130390h && zM130390h2 && this.f123672g.equals(c32069hl.f123672g))) {
            return false;
        }
        boolean zM130391i = m130391i();
        boolean zM130391i2 = c32069hl.m130391i();
        if ((zM130391i || zM130391i2) && !(zM130391i && zM130391i2 && this.f123673h.equals(c32069hl.f123673h))) {
            return false;
        }
        boolean zM130392j = m130392j();
        boolean zM130392j2 = c32069hl.m130392j();
        if ((zM130392j || zM130392j2) && !(zM130392j && zM130392j2 && this.f123674i.equals(c32069hl.f123674i))) {
            return false;
        }
        boolean zM130393k = m130393k();
        boolean zM130393k2 = c32069hl.m130393k();
        if ((zM130393k || zM130393k2) && !(zM130393k && zM130393k2 && this.f123666a == c32069hl.f123666a)) {
            return false;
        }
        boolean zM130394l = m130394l();
        boolean zM130394l2 = c32069hl.m130394l();
        if (zM130394l || zM130394l2) {
            return zM130394l && zM130394l2 && this.f123662a == c32069hl.f123662a;
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130375a();
        abstractC32085ia.mo130491a(f123650a);
        if (this.f123664a != null && m130377a()) {
            abstractC32085ia.mo130488a(f123649a);
            abstractC32085ia.mo130492a(this.f123664a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123663a != null && m130381b()) {
            abstractC32085ia.mo130488a(f123651b);
            this.f123663a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123667b != null) {
            abstractC32085ia.mo130488a(f123652c);
            abstractC32085ia.mo130492a(this.f123667b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123668c != null) {
            abstractC32085ia.mo130488a(f123653d);
            abstractC32085ia.mo130492a(this.f123668c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123669d != null && m130387e()) {
            abstractC32085ia.mo130488a(f123654e);
            abstractC32085ia.mo130492a(this.f123669d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123670e != null && m130388f()) {
            abstractC32085ia.mo130488a(f123655f);
            abstractC32085ia.mo130492a(this.f123670e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123671f != null && m130389g()) {
            abstractC32085ia.mo130488a(f123656g);
            abstractC32085ia.mo130492a(this.f123671f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123672g != null && m130390h()) {
            abstractC32085ia.mo130488a(f123657h);
            abstractC32085ia.mo130492a(this.f123672g);
            abstractC32085ia.mo130497b();
        }
        if (this.f123673h != null && m130391i()) {
            abstractC32085ia.mo130488a(f123658i);
            abstractC32085ia.mo130492a(this.f123673h);
            abstractC32085ia.mo130497b();
        }
        if (this.f123674i != null && m130392j()) {
            abstractC32085ia.mo130488a(f123659j);
            abstractC32085ia.mo130492a(this.f123674i);
            abstractC32085ia.mo130497b();
        }
        if (m130393k()) {
            abstractC32085ia.mo130488a(f123660k);
            abstractC32085ia.mo130495a(this.f123666a);
            abstractC32085ia.mo130497b();
        }
        if (m130394l()) {
            abstractC32085ia.mo130488a(f123661l);
            abstractC32085ia.mo130487a(this.f123662a);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32069hl c32069hl) {
        int iM130451a;
        int iM130459a;
        int iM130453a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130453a5;
        int iM130453a6;
        int iM130453a7;
        int iM130453a8;
        int iM130452a;
        int iM130453a9;
        if (!getClass().equals(c32069hl.getClass())) {
            return getClass().getName().compareTo(c32069hl.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130377a()).compareTo(Boolean.valueOf(c32069hl.m130377a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130377a() && (iM130453a9 = C32075hr.m130453a(this.f123664a, c32069hl.f123664a)) != 0) {
            return iM130453a9;
        }
        int iCompareTo2 = Boolean.valueOf(m130381b()).compareTo(Boolean.valueOf(c32069hl.m130381b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130381b() && (iM130452a = C32075hr.m130452a(this.f123663a, c32069hl.f123663a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130383c()).compareTo(Boolean.valueOf(c32069hl.m130383c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130383c() && (iM130453a8 = C32075hr.m130453a(this.f123667b, c32069hl.f123667b)) != 0) {
            return iM130453a8;
        }
        int iCompareTo4 = Boolean.valueOf(m130385d()).compareTo(Boolean.valueOf(c32069hl.m130385d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130385d() && (iM130453a7 = C32075hr.m130453a(this.f123668c, c32069hl.f123668c)) != 0) {
            return iM130453a7;
        }
        int iCompareTo5 = Boolean.valueOf(m130387e()).compareTo(Boolean.valueOf(c32069hl.m130387e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130387e() && (iM130453a6 = C32075hr.m130453a(this.f123669d, c32069hl.f123669d)) != 0) {
            return iM130453a6;
        }
        int iCompareTo6 = Boolean.valueOf(m130388f()).compareTo(Boolean.valueOf(c32069hl.m130388f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130388f() && (iM130453a5 = C32075hr.m130453a(this.f123670e, c32069hl.f123670e)) != 0) {
            return iM130453a5;
        }
        int iCompareTo7 = Boolean.valueOf(m130389g()).compareTo(Boolean.valueOf(c32069hl.m130389g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130389g() && (iM130453a4 = C32075hr.m130453a(this.f123671f, c32069hl.f123671f)) != 0) {
            return iM130453a4;
        }
        int iCompareTo8 = Boolean.valueOf(m130390h()).compareTo(Boolean.valueOf(c32069hl.m130390h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130390h() && (iM130453a3 = C32075hr.m130453a(this.f123672g, c32069hl.f123672g)) != 0) {
            return iM130453a3;
        }
        int iCompareTo9 = Boolean.valueOf(m130391i()).compareTo(Boolean.valueOf(c32069hl.m130391i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130391i() && (iM130453a2 = C32075hr.m130453a(this.f123673h, c32069hl.f123673h)) != 0) {
            return iM130453a2;
        }
        int iCompareTo10 = Boolean.valueOf(m130392j()).compareTo(Boolean.valueOf(c32069hl.m130392j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130392j() && (iM130453a = C32075hr.m130453a(this.f123674i, c32069hl.f123674i)) != 0) {
            return iM130453a;
        }
        int iCompareTo11 = Boolean.valueOf(m130393k()).compareTo(Boolean.valueOf(c32069hl.m130393k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130393k() && (iM130459a = C32075hr.m130459a(this.f123666a, c32069hl.f123666a)) != 0) {
            return iM130459a;
        }
        int iCompareTo12 = Boolean.valueOf(m130394l()).compareTo(Boolean.valueOf(c32069hl.m130394l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!m130394l() || (iM130451a = C32075hr.m130451a(this.f123662a, c32069hl.f123662a)) == 0) {
            return 0;
        }
        return iM130451a;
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
                m130375a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123664a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123663a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123667b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123668c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123669d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123670e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123671f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123672g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123673h = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123674i = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 2) {
                        this.f123666a = abstractC32085ia.mo130496a();
                        m130376a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 10) {
                        this.f123662a = abstractC32085ia.mo130474a();
                        m130380b(true);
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
    public void m130375a() throws C32086ib {
        if (this.f123667b != null) {
            if (this.f123668c != null) {
                return;
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
