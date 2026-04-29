package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hh */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32065hh implements InterfaceC32074hq<C32065hh, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123578a;

    /* renamed from: a */
    public C32051gu f123579a;

    /* renamed from: a */
    public String f123580a;

    /* renamed from: a */
    private BitSet f123581a = new BitSet(1);

    /* renamed from: b */
    public String f123582b;

    /* renamed from: c */
    public String f123583c;

    /* renamed from: d */
    public String f123584d;

    /* renamed from: e */
    public String f123585e;

    /* renamed from: a */
    private static final C32090if f123571a = new C32090if("XmPushActionSendFeedbackResult");

    /* renamed from: a */
    private static final C32081hx f123570a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123572b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123573c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123574d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123575e = new C32081hx("", (byte) 10, 6);

    /* renamed from: f */
    private static final C32081hx f123576f = new C32081hx("", (byte) 11, 7);

    /* renamed from: g */
    private static final C32081hx f123577g = new C32081hx("", (byte) 11, 8);

    /* renamed from: a */
    public boolean m130310a() {
        return this.f123580a != null;
    }

    /* renamed from: b */
    public boolean m130312b() {
        return this.f123579a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32065hh)) {
            return m130311a((C32065hh) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public void m130309a(boolean z11) {
        this.f123581a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130308a();
        abstractC32085ia.mo130491a(f123571a);
        if (this.f123580a != null && m130310a()) {
            abstractC32085ia.mo130488a(f123570a);
            abstractC32085ia.mo130492a(this.f123580a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123579a != null && m130312b()) {
            abstractC32085ia.mo130488a(f123572b);
            this.f123579a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123582b != null) {
            abstractC32085ia.mo130488a(f123573c);
            abstractC32085ia.mo130492a(this.f123582b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123583c != null) {
            abstractC32085ia.mo130488a(f123574d);
            abstractC32085ia.mo130492a(this.f123583c);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123575e);
        abstractC32085ia.mo130487a(this.f123578a);
        abstractC32085ia.mo130497b();
        if (this.f123584d != null && m130316f()) {
            abstractC32085ia.mo130488a(f123576f);
            abstractC32085ia.mo130492a(this.f123584d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123585e != null && m130317g()) {
            abstractC32085ia.mo130488a(f123577g);
            abstractC32085ia.mo130492a(this.f123585e);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: c */
    public boolean m130313c() {
        return this.f123582b != null;
    }

    /* renamed from: d */
    public boolean m130314d() {
        return this.f123583c != null;
    }

    /* renamed from: e */
    public boolean m130315e() {
        return this.f123581a.get(0);
    }

    /* renamed from: f */
    public boolean m130316f() {
        return this.f123584d != null;
    }

    /* renamed from: g */
    public boolean m130317g() {
        return this.f123585e != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean z12 = false;
        if (m130310a()) {
            sb2.append("debug:");
            String str = this.f123580a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130312b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123579a;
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
        String str2 = this.f123582b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123583c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("errorCode:");
        sb2.append(this.f123578a);
        if (m130316f()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str4 = this.f123584d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130317g()) {
            sb2.append(", ");
            sb2.append("category:");
            String str5 = this.f123585e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m130311a(C32065hh c32065hh) {
        if (c32065hh == null) {
            return false;
        }
        boolean zM130310a = m130310a();
        boolean zM130310a2 = c32065hh.m130310a();
        if ((zM130310a || zM130310a2) && !(zM130310a && zM130310a2 && this.f123580a.equals(c32065hh.f123580a))) {
            return false;
        }
        boolean zM130312b = m130312b();
        boolean zM130312b2 = c32065hh.m130312b();
        if ((zM130312b || zM130312b2) && !(zM130312b && zM130312b2 && this.f123579a.m130019a(c32065hh.f123579a))) {
            return false;
        }
        boolean zM130313c = m130313c();
        boolean zM130313c2 = c32065hh.m130313c();
        if ((zM130313c || zM130313c2) && !(zM130313c && zM130313c2 && this.f123582b.equals(c32065hh.f123582b))) {
            return false;
        }
        boolean zM130314d = m130314d();
        boolean zM130314d2 = c32065hh.m130314d();
        if (((zM130314d || zM130314d2) && !(zM130314d && zM130314d2 && this.f123583c.equals(c32065hh.f123583c))) || this.f123578a != c32065hh.f123578a) {
            return false;
        }
        boolean zM130316f = m130316f();
        boolean zM130316f2 = c32065hh.m130316f();
        if ((zM130316f || zM130316f2) && !(zM130316f && zM130316f2 && this.f123584d.equals(c32065hh.f123584d))) {
            return false;
        }
        boolean zM130317g = m130317g();
        boolean zM130317g2 = c32065hh.m130317g();
        if (zM130317g || zM130317g2) {
            return zM130317g && zM130317g2 && this.f123585e.equals(c32065hh.f123585e);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32065hh c32065hh) {
        int iM130453a;
        int iM130453a2;
        int iM130451a;
        int iM130453a3;
        int iM130453a4;
        int iM130452a;
        int iM130453a5;
        if (!getClass().equals(c32065hh.getClass())) {
            return getClass().getName().compareTo(c32065hh.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130310a()).compareTo(Boolean.valueOf(c32065hh.m130310a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130310a() && (iM130453a5 = C32075hr.m130453a(this.f123580a, c32065hh.f123580a)) != 0) {
            return iM130453a5;
        }
        int iCompareTo2 = Boolean.valueOf(m130312b()).compareTo(Boolean.valueOf(c32065hh.m130312b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130312b() && (iM130452a = C32075hr.m130452a(this.f123579a, c32065hh.f123579a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130313c()).compareTo(Boolean.valueOf(c32065hh.m130313c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130313c() && (iM130453a4 = C32075hr.m130453a(this.f123582b, c32065hh.f123582b)) != 0) {
            return iM130453a4;
        }
        int iCompareTo4 = Boolean.valueOf(m130314d()).compareTo(Boolean.valueOf(c32065hh.m130314d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130314d() && (iM130453a3 = C32075hr.m130453a(this.f123583c, c32065hh.f123583c)) != 0) {
            return iM130453a3;
        }
        int iCompareTo5 = Boolean.valueOf(m130315e()).compareTo(Boolean.valueOf(c32065hh.m130315e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130315e() && (iM130451a = C32075hr.m130451a(this.f123578a, c32065hh.f123578a)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m130316f()).compareTo(Boolean.valueOf(c32065hh.m130316f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130316f() && (iM130453a2 = C32075hr.m130453a(this.f123584d, c32065hh.f123584d)) != 0) {
            return iM130453a2;
        }
        int iCompareTo7 = Boolean.valueOf(m130317g()).compareTo(Boolean.valueOf(c32065hh.m130317g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!m130317g() || (iM130453a = C32075hr.m130453a(this.f123585e, c32065hh.f123585e)) == 0) {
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
                if (m130315e()) {
                    m130308a();
                    return;
                }
                throw new C32086ib("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123580a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123579a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123582b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123583c = abstractC32085ia.mo130480a();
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
                        this.f123578a = abstractC32085ia.mo130474a();
                        m130309a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123584d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123585e = abstractC32085ia.mo130480a();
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
    public void m130308a() throws C32086ib {
        if (this.f123582b != null) {
            if (this.f123583c != null) {
                return;
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
