package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32070hm implements InterfaceC32074hq<C32070hm, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123685a;

    /* renamed from: a */
    public C32051gu f123686a;

    /* renamed from: a */
    public String f123687a;

    /* renamed from: a */
    private BitSet f123688a = new BitSet(3);

    /* renamed from: b */
    public long f123689b;

    /* renamed from: b */
    public String f123690b;

    /* renamed from: c */
    public long f123691c;

    /* renamed from: c */
    public String f123692c;

    /* renamed from: d */
    public String f123693d;

    /* renamed from: e */
    public String f123694e;

    /* renamed from: a */
    private static final C32090if f123676a = new C32090if("XmPushActionUnRegistrationResult");

    /* renamed from: a */
    private static final C32081hx f123675a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123677b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123678c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123679d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123680e = new C32081hx("", (byte) 10, 6);

    /* renamed from: f */
    private static final C32081hx f123681f = new C32081hx("", (byte) 11, 7);

    /* renamed from: g */
    private static final C32081hx f123682g = new C32081hx("", (byte) 11, 8);

    /* renamed from: h */
    private static final C32081hx f123683h = new C32081hx("", (byte) 10, 9);

    /* renamed from: i */
    private static final C32081hx f123684i = new C32081hx("", (byte) 10, 10);

    /* renamed from: a */
    public boolean m130399a() {
        return this.f123687a != null;
    }

    /* renamed from: b */
    public boolean m130402b() {
        return this.f123686a != null;
    }

    /* renamed from: c */
    public boolean m130404c() {
        return this.f123690b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32070hm)) {
            return m130400a((C32070hm) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public void m130398a(boolean z11) {
        this.f123688a.set(0, z11);
    }

    /* renamed from: b */
    public void m130401b(boolean z11) {
        this.f123688a.set(1, z11);
    }

    /* renamed from: c */
    public void m130403c(boolean z11) {
        this.f123688a.set(2, z11);
    }

    /* renamed from: d */
    public boolean m130405d() {
        return this.f123692c != null;
    }

    /* renamed from: e */
    public boolean m130406e() {
        return this.f123688a.get(0);
    }

    /* renamed from: f */
    public boolean m130407f() {
        return this.f123693d != null;
    }

    /* renamed from: g */
    public boolean m130408g() {
        return this.f123694e != null;
    }

    /* renamed from: h */
    public boolean m130409h() {
        return this.f123688a.get(1);
    }

    /* renamed from: i */
    public boolean m130410i() {
        return this.f123688a.get(2);
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean z12 = false;
        if (m130399a()) {
            sb2.append("debug:");
            String str = this.f123687a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130402b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123686a;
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
        String str2 = this.f123690b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123692c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("errorCode:");
        sb2.append(this.f123685a);
        if (m130407f()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str4 = this.f123693d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130408g()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str5 = this.f123694e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130409h()) {
            sb2.append(", ");
            sb2.append("unRegisteredAt:");
            sb2.append(this.f123689b);
        }
        if (m130410i()) {
            sb2.append(", ");
            sb2.append("costTime:");
            sb2.append(this.f123691c);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public String m130396a() {
        return this.f123694e;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130397a();
        abstractC32085ia.mo130491a(f123676a);
        if (this.f123687a != null && m130399a()) {
            abstractC32085ia.mo130488a(f123675a);
            abstractC32085ia.mo130492a(this.f123687a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123686a != null && m130402b()) {
            abstractC32085ia.mo130488a(f123677b);
            this.f123686a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123690b != null) {
            abstractC32085ia.mo130488a(f123678c);
            abstractC32085ia.mo130492a(this.f123690b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123692c != null) {
            abstractC32085ia.mo130488a(f123679d);
            abstractC32085ia.mo130492a(this.f123692c);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123680e);
        abstractC32085ia.mo130487a(this.f123685a);
        abstractC32085ia.mo130497b();
        if (this.f123693d != null && m130407f()) {
            abstractC32085ia.mo130488a(f123681f);
            abstractC32085ia.mo130492a(this.f123693d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123694e != null && m130408g()) {
            abstractC32085ia.mo130488a(f123682g);
            abstractC32085ia.mo130492a(this.f123694e);
            abstractC32085ia.mo130497b();
        }
        if (m130409h()) {
            abstractC32085ia.mo130488a(f123683h);
            abstractC32085ia.mo130487a(this.f123689b);
            abstractC32085ia.mo130497b();
        }
        if (m130410i()) {
            abstractC32085ia.mo130488a(f123684i);
            abstractC32085ia.mo130487a(this.f123691c);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m130400a(C32070hm c32070hm) {
        if (c32070hm == null) {
            return false;
        }
        boolean zM130399a = m130399a();
        boolean zM130399a2 = c32070hm.m130399a();
        if ((zM130399a || zM130399a2) && !(zM130399a && zM130399a2 && this.f123687a.equals(c32070hm.f123687a))) {
            return false;
        }
        boolean zM130402b = m130402b();
        boolean zM130402b2 = c32070hm.m130402b();
        if ((zM130402b || zM130402b2) && !(zM130402b && zM130402b2 && this.f123686a.m130019a(c32070hm.f123686a))) {
            return false;
        }
        boolean zM130404c = m130404c();
        boolean zM130404c2 = c32070hm.m130404c();
        if ((zM130404c || zM130404c2) && !(zM130404c && zM130404c2 && this.f123690b.equals(c32070hm.f123690b))) {
            return false;
        }
        boolean zM130405d = m130405d();
        boolean zM130405d2 = c32070hm.m130405d();
        if (((zM130405d || zM130405d2) && !(zM130405d && zM130405d2 && this.f123692c.equals(c32070hm.f123692c))) || this.f123685a != c32070hm.f123685a) {
            return false;
        }
        boolean zM130407f = m130407f();
        boolean zM130407f2 = c32070hm.m130407f();
        if ((zM130407f || zM130407f2) && !(zM130407f && zM130407f2 && this.f123693d.equals(c32070hm.f123693d))) {
            return false;
        }
        boolean zM130408g = m130408g();
        boolean zM130408g2 = c32070hm.m130408g();
        if ((zM130408g || zM130408g2) && !(zM130408g && zM130408g2 && this.f123694e.equals(c32070hm.f123694e))) {
            return false;
        }
        boolean zM130409h = m130409h();
        boolean zM130409h2 = c32070hm.m130409h();
        if ((zM130409h || zM130409h2) && !(zM130409h && zM130409h2 && this.f123689b == c32070hm.f123689b)) {
            return false;
        }
        boolean zM130410i = m130410i();
        boolean zM130410i2 = c32070hm.m130410i();
        if (zM130410i || zM130410i2) {
            return zM130410i && zM130410i2 && this.f123691c == c32070hm.f123691c;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32070hm c32070hm) {
        int iM130451a;
        int iM130451a2;
        int iM130453a;
        int iM130453a2;
        int iM130451a3;
        int iM130453a3;
        int iM130453a4;
        int iM130452a;
        int iM130453a5;
        if (!getClass().equals(c32070hm.getClass())) {
            return getClass().getName().compareTo(c32070hm.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130399a()).compareTo(Boolean.valueOf(c32070hm.m130399a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130399a() && (iM130453a5 = C32075hr.m130453a(this.f123687a, c32070hm.f123687a)) != 0) {
            return iM130453a5;
        }
        int iCompareTo2 = Boolean.valueOf(m130402b()).compareTo(Boolean.valueOf(c32070hm.m130402b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130402b() && (iM130452a = C32075hr.m130452a(this.f123686a, c32070hm.f123686a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130404c()).compareTo(Boolean.valueOf(c32070hm.m130404c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130404c() && (iM130453a4 = C32075hr.m130453a(this.f123690b, c32070hm.f123690b)) != 0) {
            return iM130453a4;
        }
        int iCompareTo4 = Boolean.valueOf(m130405d()).compareTo(Boolean.valueOf(c32070hm.m130405d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130405d() && (iM130453a3 = C32075hr.m130453a(this.f123692c, c32070hm.f123692c)) != 0) {
            return iM130453a3;
        }
        int iCompareTo5 = Boolean.valueOf(m130406e()).compareTo(Boolean.valueOf(c32070hm.m130406e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130406e() && (iM130451a3 = C32075hr.m130451a(this.f123685a, c32070hm.f123685a)) != 0) {
            return iM130451a3;
        }
        int iCompareTo6 = Boolean.valueOf(m130407f()).compareTo(Boolean.valueOf(c32070hm.m130407f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130407f() && (iM130453a2 = C32075hr.m130453a(this.f123693d, c32070hm.f123693d)) != 0) {
            return iM130453a2;
        }
        int iCompareTo7 = Boolean.valueOf(m130408g()).compareTo(Boolean.valueOf(c32070hm.m130408g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130408g() && (iM130453a = C32075hr.m130453a(this.f123694e, c32070hm.f123694e)) != 0) {
            return iM130453a;
        }
        int iCompareTo8 = Boolean.valueOf(m130409h()).compareTo(Boolean.valueOf(c32070hm.m130409h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130409h() && (iM130451a2 = C32075hr.m130451a(this.f123689b, c32070hm.f123689b)) != 0) {
            return iM130451a2;
        }
        int iCompareTo9 = Boolean.valueOf(m130410i()).compareTo(Boolean.valueOf(c32070hm.m130410i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!m130410i() || (iM130451a = C32075hr.m130451a(this.f123691c, c32070hm.f123691c)) == 0) {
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
                if (m130406e()) {
                    m130397a();
                    return;
                }
                throw new C32086ib("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123687a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123686a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123690b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123692c = abstractC32085ia.mo130480a();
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
                        this.f123685a = abstractC32085ia.mo130474a();
                        m130398a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123693d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123694e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 10) {
                        this.f123689b = abstractC32085ia.mo130474a();
                        m130401b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 10) {
                        this.f123691c = abstractC32085ia.mo130474a();
                        m130403c(true);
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
    public void m130397a() throws C32086ib {
        if (this.f123690b != null) {
            if (this.f123692c != null) {
                return;
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
