package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gu */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32051gu implements InterfaceC32074hq<C32051gu, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public String f123288a;

    /* renamed from: d */
    public String f123293d;

    /* renamed from: a */
    private static final C32090if f123281a = new C32090if("Target");

    /* renamed from: a */
    private static final C32081hx f123280a = new C32081hx("", (byte) 10, 1);

    /* renamed from: b */
    private static final C32081hx f123282b = new C32081hx("", (byte) 11, 2);

    /* renamed from: c */
    private static final C32081hx f123283c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123284d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123285e = new C32081hx("", (byte) 2, 5);

    /* renamed from: f */
    private static final C32081hx f123286f = new C32081hx("", (byte) 11, 7);

    /* renamed from: a */
    private BitSet f123289a = new BitSet(2);

    /* renamed from: a */
    public long f123287a = 5;

    /* renamed from: b */
    public String f123291b = "xiaomi.com";

    /* renamed from: c */
    public String f123292c = "";

    /* renamed from: a */
    public boolean f123290a = false;

    /* renamed from: a */
    public boolean m130018a() {
        return this.f123289a.get(0);
    }

    /* renamed from: b */
    public boolean m130021b() {
        return this.f123288a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32051gu)) {
            return m130019a((C32051gu) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public void m130017a(boolean z11) {
        this.f123289a.set(0, z11);
    }

    /* renamed from: b */
    public void m130020b(boolean z11) {
        this.f123289a.set(1, z11);
    }

    /* renamed from: c */
    public boolean m130022c() {
        return this.f123291b != null;
    }

    /* renamed from: d */
    public boolean m130023d() {
        return this.f123292c != null;
    }

    /* renamed from: e */
    public boolean m130024e() {
        return this.f123289a.get(1);
    }

    /* renamed from: f */
    public boolean m130025f() {
        return this.f123293d != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Target(");
        sb2.append("channelId:");
        sb2.append(this.f123287a);
        sb2.append(", ");
        sb2.append("userId:");
        String str = this.f123288a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        if (m130022c()) {
            sb2.append(", ");
            sb2.append("server:");
            String str2 = this.f123291b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        if (m130023d()) {
            sb2.append(", ");
            sb2.append("resource:");
            String str3 = this.f123292c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m130024e()) {
            sb2.append(", ");
            sb2.append("isPreview:");
            sb2.append(this.f123290a);
        }
        if (m130025f()) {
            sb2.append(", ");
            sb2.append("token:");
            String str4 = this.f123293d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m130019a(C32051gu c32051gu) {
        if (c32051gu == null || this.f123287a != c32051gu.f123287a) {
            return false;
        }
        boolean zM130021b = m130021b();
        boolean zM130021b2 = c32051gu.m130021b();
        if ((zM130021b || zM130021b2) && !(zM130021b && zM130021b2 && this.f123288a.equals(c32051gu.f123288a))) {
            return false;
        }
        boolean zM130022c = m130022c();
        boolean zM130022c2 = c32051gu.m130022c();
        if ((zM130022c || zM130022c2) && !(zM130022c && zM130022c2 && this.f123291b.equals(c32051gu.f123291b))) {
            return false;
        }
        boolean zM130023d = m130023d();
        boolean zM130023d2 = c32051gu.m130023d();
        if ((zM130023d || zM130023d2) && !(zM130023d && zM130023d2 && this.f123292c.equals(c32051gu.f123292c))) {
            return false;
        }
        boolean zM130024e = m130024e();
        boolean zM130024e2 = c32051gu.m130024e();
        if ((zM130024e || zM130024e2) && !(zM130024e && zM130024e2 && this.f123290a == c32051gu.f123290a)) {
            return false;
        }
        boolean zM130025f = m130025f();
        boolean zM130025f2 = c32051gu.m130025f();
        if (zM130025f || zM130025f2) {
            return zM130025f && zM130025f2 && this.f123293d.equals(c32051gu.f123293d);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) {
        m130016a();
        abstractC32085ia.mo130491a(f123281a);
        abstractC32085ia.mo130488a(f123280a);
        abstractC32085ia.mo130487a(this.f123287a);
        abstractC32085ia.mo130497b();
        if (this.f123288a != null) {
            abstractC32085ia.mo130488a(f123282b);
            abstractC32085ia.mo130492a(this.f123288a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123291b != null && m130022c()) {
            abstractC32085ia.mo130488a(f123283c);
            abstractC32085ia.mo130492a(this.f123291b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123292c != null && m130023d()) {
            abstractC32085ia.mo130488a(f123284d);
            abstractC32085ia.mo130492a(this.f123292c);
            abstractC32085ia.mo130497b();
        }
        if (m130024e()) {
            abstractC32085ia.mo130488a(f123285e);
            abstractC32085ia.mo130495a(this.f123290a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123293d != null && m130025f()) {
            abstractC32085ia.mo130488a(f123286f);
            abstractC32085ia.mo130492a(this.f123293d);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32051gu c32051gu) {
        int iM130453a;
        int iM130459a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130451a;
        if (!getClass().equals(c32051gu.getClass())) {
            return getClass().getName().compareTo(c32051gu.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130018a()).compareTo(Boolean.valueOf(c32051gu.m130018a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130018a() && (iM130451a = C32075hr.m130451a(this.f123287a, c32051gu.f123287a)) != 0) {
            return iM130451a;
        }
        int iCompareTo2 = Boolean.valueOf(m130021b()).compareTo(Boolean.valueOf(c32051gu.m130021b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130021b() && (iM130453a4 = C32075hr.m130453a(this.f123288a, c32051gu.f123288a)) != 0) {
            return iM130453a4;
        }
        int iCompareTo3 = Boolean.valueOf(m130022c()).compareTo(Boolean.valueOf(c32051gu.m130022c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130022c() && (iM130453a3 = C32075hr.m130453a(this.f123291b, c32051gu.f123291b)) != 0) {
            return iM130453a3;
        }
        int iCompareTo4 = Boolean.valueOf(m130023d()).compareTo(Boolean.valueOf(c32051gu.m130023d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130023d() && (iM130453a2 = C32075hr.m130453a(this.f123292c, c32051gu.f123292c)) != 0) {
            return iM130453a2;
        }
        int iCompareTo5 = Boolean.valueOf(m130024e()).compareTo(Boolean.valueOf(c32051gu.m130024e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130024e() && (iM130459a = C32075hr.m130459a(this.f123290a, c32051gu.f123290a)) != 0) {
            return iM130459a;
        }
        int iCompareTo6 = Boolean.valueOf(m130025f()).compareTo(Boolean.valueOf(c32051gu.m130025f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (!m130025f() || (iM130453a = C32075hr.m130453a(this.f123293d, c32051gu.f123293d)) == 0) {
            return 0;
        }
        return iM130453a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: a */
    public void mo129487a(AbstractC32085ia abstractC32085ia) {
        abstractC32085ia.mo130479a();
        while (true) {
            C32081hx c32081hxMo130475a = abstractC32085ia.mo130475a();
            byte b11 = c32081hxMo130475a.f123754a;
            if (b11 == 0) {
                break;
            }
            short s11 = c32081hxMo130475a.f123756a;
            if (s11 != 1) {
                if (s11 != 2) {
                    if (s11 != 3) {
                        if (s11 != 4) {
                            if (s11 != 5) {
                                if (s11 != 7) {
                                    C32088id.m130541a(abstractC32085ia, b11);
                                } else if (b11 == 11) {
                                    this.f123293d = abstractC32085ia.mo130480a();
                                } else {
                                    C32088id.m130541a(abstractC32085ia, b11);
                                }
                            } else if (b11 == 2) {
                                this.f123290a = abstractC32085ia.mo130496a();
                                m130020b(true);
                            } else {
                                C32088id.m130541a(abstractC32085ia, b11);
                            }
                        } else if (b11 == 11) {
                            this.f123292c = abstractC32085ia.mo130480a();
                        } else {
                            C32088id.m130541a(abstractC32085ia, b11);
                        }
                    } else if (b11 == 11) {
                        this.f123291b = abstractC32085ia.mo130480a();
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                    }
                } else if (b11 == 11) {
                    this.f123288a = abstractC32085ia.mo130480a();
                } else {
                    C32088id.m130541a(abstractC32085ia, b11);
                }
            } else if (b11 == 10) {
                this.f123287a = abstractC32085ia.mo130474a();
                m130017a(true);
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
        abstractC32085ia.mo130503f();
        if (m130018a()) {
            m130016a();
            return;
        }
        throw new C32086ib("Required field 'channelId' was not found in serialized data! Struct: " + toString());
    }

    /* renamed from: a */
    public void m130016a() throws C32086ib {
        if (this.f123288a != null) {
            return;
        }
        throw new C32086ib("Required field 'userId' was not present! Struct: " + toString());
    }
}
