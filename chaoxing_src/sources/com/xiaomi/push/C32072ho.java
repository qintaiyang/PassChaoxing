package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ho */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32072ho implements InterfaceC32074hq<C32072ho, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123722a;

    /* renamed from: a */
    public C32051gu f123723a;

    /* renamed from: a */
    public String f123724a;

    /* renamed from: a */
    private BitSet f123725a = new BitSet(1);

    /* renamed from: b */
    public String f123726b;

    /* renamed from: c */
    public String f123727c;

    /* renamed from: d */
    public String f123728d;

    /* renamed from: e */
    public String f123729e;

    /* renamed from: f */
    public String f123730f;

    /* renamed from: g */
    public String f123731g;

    /* renamed from: a */
    private static final C32090if f123713a = new C32090if("XmPushActionUnSubscriptionResult");

    /* renamed from: a */
    private static final C32081hx f123712a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123714b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123715c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123716d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123717e = new C32081hx("", (byte) 10, 6);

    /* renamed from: f */
    private static final C32081hx f123718f = new C32081hx("", (byte) 11, 7);

    /* renamed from: g */
    private static final C32081hx f123719g = new C32081hx("", (byte) 11, 8);

    /* renamed from: h */
    private static final C32081hx f123720h = new C32081hx("", (byte) 11, 9);

    /* renamed from: i */
    private static final C32081hx f123721i = new C32081hx("", (byte) 11, 10);

    /* renamed from: a */
    public boolean m130431a() {
        return this.f123724a != null;
    }

    /* renamed from: b */
    public boolean m130434b() {
        return this.f123723a != null;
    }

    /* renamed from: c */
    public boolean m130436c() {
        return this.f123726b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32072ho)) {
            return m130432a((C32072ho) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m130428a() {
        return this.f123726b;
    }

    /* renamed from: b */
    public String m130433b() {
        return this.f123729e;
    }

    /* renamed from: c */
    public String m130435c() {
        return this.f123731g;
    }

    /* renamed from: d */
    public boolean m130437d() {
        return this.f123727c != null;
    }

    /* renamed from: e */
    public boolean m130438e() {
        return this.f123725a.get(0);
    }

    /* renamed from: f */
    public boolean m130439f() {
        return this.f123728d != null;
    }

    /* renamed from: g */
    public boolean m130440g() {
        return this.f123729e != null;
    }

    /* renamed from: h */
    public boolean m130441h() {
        return this.f123730f != null;
    }

    /* renamed from: i */
    public boolean m130442i() {
        return this.f123731g != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionUnSubscriptionResult(");
        boolean z12 = false;
        if (m130431a()) {
            sb2.append("debug:");
            String str = this.f123724a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130434b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123723a;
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
        String str2 = this.f123726b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        if (m130437d()) {
            sb2.append(", ");
            sb2.append("appId:");
            String str3 = this.f123727c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m130438e()) {
            sb2.append(", ");
            sb2.append("errorCode:");
            sb2.append(this.f123722a);
        }
        if (m130439f()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str4 = this.f123728d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130440g()) {
            sb2.append(", ");
            sb2.append("topic:");
            String str5 = this.f123729e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130441h()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123730f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130442i()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123731g;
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
    public void m130430a(boolean z11) {
        this.f123725a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130429a();
        abstractC32085ia.mo130491a(f123713a);
        if (this.f123724a != null && m130431a()) {
            abstractC32085ia.mo130488a(f123712a);
            abstractC32085ia.mo130492a(this.f123724a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123723a != null && m130434b()) {
            abstractC32085ia.mo130488a(f123714b);
            this.f123723a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123726b != null) {
            abstractC32085ia.mo130488a(f123715c);
            abstractC32085ia.mo130492a(this.f123726b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123727c != null && m130437d()) {
            abstractC32085ia.mo130488a(f123716d);
            abstractC32085ia.mo130492a(this.f123727c);
            abstractC32085ia.mo130497b();
        }
        if (m130438e()) {
            abstractC32085ia.mo130488a(f123717e);
            abstractC32085ia.mo130487a(this.f123722a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123728d != null && m130439f()) {
            abstractC32085ia.mo130488a(f123718f);
            abstractC32085ia.mo130492a(this.f123728d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123729e != null && m130440g()) {
            abstractC32085ia.mo130488a(f123719g);
            abstractC32085ia.mo130492a(this.f123729e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123730f != null && m130441h()) {
            abstractC32085ia.mo130488a(f123720h);
            abstractC32085ia.mo130492a(this.f123730f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123731g != null && m130442i()) {
            abstractC32085ia.mo130488a(f123721i);
            abstractC32085ia.mo130492a(this.f123731g);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m130432a(C32072ho c32072ho) {
        if (c32072ho == null) {
            return false;
        }
        boolean zM130431a = m130431a();
        boolean zM130431a2 = c32072ho.m130431a();
        if ((zM130431a || zM130431a2) && !(zM130431a && zM130431a2 && this.f123724a.equals(c32072ho.f123724a))) {
            return false;
        }
        boolean zM130434b = m130434b();
        boolean zM130434b2 = c32072ho.m130434b();
        if ((zM130434b || zM130434b2) && !(zM130434b && zM130434b2 && this.f123723a.m130019a(c32072ho.f123723a))) {
            return false;
        }
        boolean zM130436c = m130436c();
        boolean zM130436c2 = c32072ho.m130436c();
        if ((zM130436c || zM130436c2) && !(zM130436c && zM130436c2 && this.f123726b.equals(c32072ho.f123726b))) {
            return false;
        }
        boolean zM130437d = m130437d();
        boolean zM130437d2 = c32072ho.m130437d();
        if ((zM130437d || zM130437d2) && !(zM130437d && zM130437d2 && this.f123727c.equals(c32072ho.f123727c))) {
            return false;
        }
        boolean zM130438e = m130438e();
        boolean zM130438e2 = c32072ho.m130438e();
        if ((zM130438e || zM130438e2) && !(zM130438e && zM130438e2 && this.f123722a == c32072ho.f123722a)) {
            return false;
        }
        boolean zM130439f = m130439f();
        boolean zM130439f2 = c32072ho.m130439f();
        if ((zM130439f || zM130439f2) && !(zM130439f && zM130439f2 && this.f123728d.equals(c32072ho.f123728d))) {
            return false;
        }
        boolean zM130440g = m130440g();
        boolean zM130440g2 = c32072ho.m130440g();
        if ((zM130440g || zM130440g2) && !(zM130440g && zM130440g2 && this.f123729e.equals(c32072ho.f123729e))) {
            return false;
        }
        boolean zM130441h = m130441h();
        boolean zM130441h2 = c32072ho.m130441h();
        if ((zM130441h || zM130441h2) && !(zM130441h && zM130441h2 && this.f123730f.equals(c32072ho.f123730f))) {
            return false;
        }
        boolean zM130442i = m130442i();
        boolean zM130442i2 = c32072ho.m130442i();
        if (zM130442i || zM130442i2) {
            return zM130442i && zM130442i2 && this.f123731g.equals(c32072ho.f123731g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32072ho c32072ho) {
        int iM130453a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130451a;
        int iM130453a5;
        int iM130453a6;
        int iM130452a;
        int iM130453a7;
        if (!getClass().equals(c32072ho.getClass())) {
            return getClass().getName().compareTo(c32072ho.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130431a()).compareTo(Boolean.valueOf(c32072ho.m130431a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130431a() && (iM130453a7 = C32075hr.m130453a(this.f123724a, c32072ho.f123724a)) != 0) {
            return iM130453a7;
        }
        int iCompareTo2 = Boolean.valueOf(m130434b()).compareTo(Boolean.valueOf(c32072ho.m130434b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130434b() && (iM130452a = C32075hr.m130452a(this.f123723a, c32072ho.f123723a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130436c()).compareTo(Boolean.valueOf(c32072ho.m130436c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130436c() && (iM130453a6 = C32075hr.m130453a(this.f123726b, c32072ho.f123726b)) != 0) {
            return iM130453a6;
        }
        int iCompareTo4 = Boolean.valueOf(m130437d()).compareTo(Boolean.valueOf(c32072ho.m130437d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130437d() && (iM130453a5 = C32075hr.m130453a(this.f123727c, c32072ho.f123727c)) != 0) {
            return iM130453a5;
        }
        int iCompareTo5 = Boolean.valueOf(m130438e()).compareTo(Boolean.valueOf(c32072ho.m130438e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130438e() && (iM130451a = C32075hr.m130451a(this.f123722a, c32072ho.f123722a)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m130439f()).compareTo(Boolean.valueOf(c32072ho.m130439f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130439f() && (iM130453a4 = C32075hr.m130453a(this.f123728d, c32072ho.f123728d)) != 0) {
            return iM130453a4;
        }
        int iCompareTo7 = Boolean.valueOf(m130440g()).compareTo(Boolean.valueOf(c32072ho.m130440g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130440g() && (iM130453a3 = C32075hr.m130453a(this.f123729e, c32072ho.f123729e)) != 0) {
            return iM130453a3;
        }
        int iCompareTo8 = Boolean.valueOf(m130441h()).compareTo(Boolean.valueOf(c32072ho.m130441h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130441h() && (iM130453a2 = C32075hr.m130453a(this.f123730f, c32072ho.f123730f)) != 0) {
            return iM130453a2;
        }
        int iCompareTo9 = Boolean.valueOf(m130442i()).compareTo(Boolean.valueOf(c32072ho.m130442i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!m130442i() || (iM130453a = C32075hr.m130453a(this.f123731g, c32072ho.f123731g)) == 0) {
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
                m130429a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123724a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123723a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123726b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123727c = abstractC32085ia.mo130480a();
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
                        this.f123722a = abstractC32085ia.mo130474a();
                        m130430a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123728d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123729e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123730f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123731g = abstractC32085ia.mo130480a();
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
    public void m130429a() throws C32086ib {
        if (this.f123726b != null) {
            return;
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
