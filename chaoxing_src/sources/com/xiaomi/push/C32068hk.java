package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hk */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32068hk implements InterfaceC32074hq<C32068hk, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123639a;

    /* renamed from: a */
    public C32051gu f123640a;

    /* renamed from: a */
    public String f123641a;

    /* renamed from: a */
    private BitSet f123642a = new BitSet(1);

    /* renamed from: b */
    public String f123643b;

    /* renamed from: c */
    public String f123644c;

    /* renamed from: d */
    public String f123645d;

    /* renamed from: e */
    public String f123646e;

    /* renamed from: f */
    public String f123647f;

    /* renamed from: g */
    public String f123648g;

    /* renamed from: a */
    private static final C32090if f123630a = new C32090if("XmPushActionSubscriptionResult");

    /* renamed from: a */
    private static final C32081hx f123629a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123631b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123632c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123633d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123634e = new C32081hx("", (byte) 10, 6);

    /* renamed from: f */
    private static final C32081hx f123635f = new C32081hx("", (byte) 11, 7);

    /* renamed from: g */
    private static final C32081hx f123636g = new C32081hx("", (byte) 11, 8);

    /* renamed from: h */
    private static final C32081hx f123637h = new C32081hx("", (byte) 11, 9);

    /* renamed from: i */
    private static final C32081hx f123638i = new C32081hx("", (byte) 11, 10);

    /* renamed from: a */
    public boolean m130361a() {
        return this.f123641a != null;
    }

    /* renamed from: b */
    public boolean m130364b() {
        return this.f123640a != null;
    }

    /* renamed from: c */
    public boolean m130366c() {
        return this.f123643b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32068hk)) {
            return m130362a((C32068hk) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m130358a() {
        return this.f123643b;
    }

    /* renamed from: b */
    public String m130363b() {
        return this.f123646e;
    }

    /* renamed from: c */
    public String m130365c() {
        return this.f123648g;
    }

    /* renamed from: d */
    public boolean m130367d() {
        return this.f123644c != null;
    }

    /* renamed from: e */
    public boolean m130368e() {
        return this.f123642a.get(0);
    }

    /* renamed from: f */
    public boolean m130369f() {
        return this.f123645d != null;
    }

    /* renamed from: g */
    public boolean m130370g() {
        return this.f123646e != null;
    }

    /* renamed from: h */
    public boolean m130371h() {
        return this.f123647f != null;
    }

    /* renamed from: i */
    public boolean m130372i() {
        return this.f123648g != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean z12 = false;
        if (m130361a()) {
            sb2.append("debug:");
            String str = this.f123641a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130364b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123640a;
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
        String str2 = this.f123643b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        if (m130367d()) {
            sb2.append(", ");
            sb2.append("appId:");
            String str3 = this.f123644c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m130368e()) {
            sb2.append(", ");
            sb2.append("errorCode:");
            sb2.append(this.f123639a);
        }
        if (m130369f()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str4 = this.f123645d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130370g()) {
            sb2.append(", ");
            sb2.append("topic:");
            String str5 = this.f123646e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130371h()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123647f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130372i()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123648g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public void m130360a(boolean z11) {
        this.f123642a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130359a();
        abstractC32085ia.mo130491a(f123630a);
        if (this.f123641a != null && m130361a()) {
            abstractC32085ia.mo130488a(f123629a);
            abstractC32085ia.mo130492a(this.f123641a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123640a != null && m130364b()) {
            abstractC32085ia.mo130488a(f123631b);
            this.f123640a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123643b != null) {
            abstractC32085ia.mo130488a(f123632c);
            abstractC32085ia.mo130492a(this.f123643b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123644c != null && m130367d()) {
            abstractC32085ia.mo130488a(f123633d);
            abstractC32085ia.mo130492a(this.f123644c);
            abstractC32085ia.mo130497b();
        }
        if (m130368e()) {
            abstractC32085ia.mo130488a(f123634e);
            abstractC32085ia.mo130487a(this.f123639a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123645d != null && m130369f()) {
            abstractC32085ia.mo130488a(f123635f);
            abstractC32085ia.mo130492a(this.f123645d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123646e != null && m130370g()) {
            abstractC32085ia.mo130488a(f123636g);
            abstractC32085ia.mo130492a(this.f123646e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123647f != null && m130371h()) {
            abstractC32085ia.mo130488a(f123637h);
            abstractC32085ia.mo130492a(this.f123647f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123648g != null && m130372i()) {
            abstractC32085ia.mo130488a(f123638i);
            abstractC32085ia.mo130492a(this.f123648g);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m130362a(C32068hk c32068hk) {
        if (c32068hk == null) {
            return false;
        }
        boolean zM130361a = m130361a();
        boolean zM130361a2 = c32068hk.m130361a();
        if ((zM130361a || zM130361a2) && !(zM130361a && zM130361a2 && this.f123641a.equals(c32068hk.f123641a))) {
            return false;
        }
        boolean zM130364b = m130364b();
        boolean zM130364b2 = c32068hk.m130364b();
        if ((zM130364b || zM130364b2) && !(zM130364b && zM130364b2 && this.f123640a.m130019a(c32068hk.f123640a))) {
            return false;
        }
        boolean zM130366c = m130366c();
        boolean zM130366c2 = c32068hk.m130366c();
        if ((zM130366c || zM130366c2) && !(zM130366c && zM130366c2 && this.f123643b.equals(c32068hk.f123643b))) {
            return false;
        }
        boolean zM130367d = m130367d();
        boolean zM130367d2 = c32068hk.m130367d();
        if ((zM130367d || zM130367d2) && !(zM130367d && zM130367d2 && this.f123644c.equals(c32068hk.f123644c))) {
            return false;
        }
        boolean zM130368e = m130368e();
        boolean zM130368e2 = c32068hk.m130368e();
        if ((zM130368e || zM130368e2) && !(zM130368e && zM130368e2 && this.f123639a == c32068hk.f123639a)) {
            return false;
        }
        boolean zM130369f = m130369f();
        boolean zM130369f2 = c32068hk.m130369f();
        if ((zM130369f || zM130369f2) && !(zM130369f && zM130369f2 && this.f123645d.equals(c32068hk.f123645d))) {
            return false;
        }
        boolean zM130370g = m130370g();
        boolean zM130370g2 = c32068hk.m130370g();
        if ((zM130370g || zM130370g2) && !(zM130370g && zM130370g2 && this.f123646e.equals(c32068hk.f123646e))) {
            return false;
        }
        boolean zM130371h = m130371h();
        boolean zM130371h2 = c32068hk.m130371h();
        if ((zM130371h || zM130371h2) && !(zM130371h && zM130371h2 && this.f123647f.equals(c32068hk.f123647f))) {
            return false;
        }
        boolean zM130372i = m130372i();
        boolean zM130372i2 = c32068hk.m130372i();
        if (zM130372i || zM130372i2) {
            return zM130372i && zM130372i2 && this.f123648g.equals(c32068hk.f123648g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32068hk c32068hk) {
        int iM130453a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130451a;
        int iM130453a5;
        int iM130453a6;
        int iM130452a;
        int iM130453a7;
        if (!getClass().equals(c32068hk.getClass())) {
            return getClass().getName().compareTo(c32068hk.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130361a()).compareTo(Boolean.valueOf(c32068hk.m130361a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130361a() && (iM130453a7 = C32075hr.m130453a(this.f123641a, c32068hk.f123641a)) != 0) {
            return iM130453a7;
        }
        int iCompareTo2 = Boolean.valueOf(m130364b()).compareTo(Boolean.valueOf(c32068hk.m130364b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130364b() && (iM130452a = C32075hr.m130452a(this.f123640a, c32068hk.f123640a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130366c()).compareTo(Boolean.valueOf(c32068hk.m130366c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130366c() && (iM130453a6 = C32075hr.m130453a(this.f123643b, c32068hk.f123643b)) != 0) {
            return iM130453a6;
        }
        int iCompareTo4 = Boolean.valueOf(m130367d()).compareTo(Boolean.valueOf(c32068hk.m130367d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130367d() && (iM130453a5 = C32075hr.m130453a(this.f123644c, c32068hk.f123644c)) != 0) {
            return iM130453a5;
        }
        int iCompareTo5 = Boolean.valueOf(m130368e()).compareTo(Boolean.valueOf(c32068hk.m130368e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130368e() && (iM130451a = C32075hr.m130451a(this.f123639a, c32068hk.f123639a)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m130369f()).compareTo(Boolean.valueOf(c32068hk.m130369f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130369f() && (iM130453a4 = C32075hr.m130453a(this.f123645d, c32068hk.f123645d)) != 0) {
            return iM130453a4;
        }
        int iCompareTo7 = Boolean.valueOf(m130370g()).compareTo(Boolean.valueOf(c32068hk.m130370g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130370g() && (iM130453a3 = C32075hr.m130453a(this.f123646e, c32068hk.f123646e)) != 0) {
            return iM130453a3;
        }
        int iCompareTo8 = Boolean.valueOf(m130371h()).compareTo(Boolean.valueOf(c32068hk.m130371h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130371h() && (iM130453a2 = C32075hr.m130453a(this.f123647f, c32068hk.f123647f)) != 0) {
            return iM130453a2;
        }
        int iCompareTo9 = Boolean.valueOf(m130372i()).compareTo(Boolean.valueOf(c32068hk.m130372i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!m130372i() || (iM130453a = C32075hr.m130453a(this.f123648g, c32068hk.f123648g)) == 0) {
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
                m130359a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123641a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123640a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123643b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123644c = abstractC32085ia.mo130480a();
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
                        this.f123639a = abstractC32085ia.mo130474a();
                        m130360a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123645d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123646e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123647f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123648g = abstractC32085ia.mo130480a();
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
    public void m130359a() throws C32086ib {
        if (this.f123643b != null) {
            return;
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
