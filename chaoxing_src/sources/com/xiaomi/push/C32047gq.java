package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32047gq implements InterfaceC32074hq<C32047gq, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123201a;

    /* renamed from: a */
    public long f123202a;

    /* renamed from: a */
    public String f123203a;

    /* renamed from: a */
    private BitSet f123204a = new BitSet(6);

    /* renamed from: a */
    public boolean f123205a;

    /* renamed from: b */
    public int f123206b;

    /* renamed from: b */
    public boolean f123207b;

    /* renamed from: c */
    public int f123208c;

    /* renamed from: a */
    private static final C32090if f123194a = new C32090if("OnlineConfigItem");

    /* renamed from: a */
    private static final C32081hx f123193a = new C32081hx("", (byte) 8, 1);

    /* renamed from: b */
    private static final C32081hx f123195b = new C32081hx("", (byte) 8, 2);

    /* renamed from: c */
    private static final C32081hx f123196c = new C32081hx("", (byte) 2, 3);

    /* renamed from: d */
    private static final C32081hx f123197d = new C32081hx("", (byte) 8, 4);

    /* renamed from: e */
    private static final C32081hx f123198e = new C32081hx("", (byte) 10, 5);

    /* renamed from: f */
    private static final C32081hx f123199f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123200g = new C32081hx("", (byte) 2, 7);

    /* renamed from: a */
    public void m129923a() {
    }

    /* renamed from: b */
    public int m129927b() {
        return this.f123206b;
    }

    /* renamed from: c */
    public boolean m129932c() {
        return this.f123204a.get(2);
    }

    /* renamed from: d */
    public boolean m129934d() {
        return this.f123204a.get(3);
    }

    /* renamed from: e */
    public boolean m129936e() {
        return this.f123204a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32047gq)) {
            return m129926a((C32047gq) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m129938f() {
        return this.f123203a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public int m129919a() {
        return this.f123201a;
    }

    /* renamed from: b */
    public boolean m129929b() {
        return this.f123204a.get(1);
    }

    /* renamed from: c */
    public void m129931c(boolean z11) {
        this.f123204a.set(2, z11);
    }

    /* renamed from: d */
    public void m129933d(boolean z11) {
        this.f123204a.set(3, z11);
    }

    /* renamed from: e */
    public void m129935e(boolean z11) {
        this.f123204a.set(4, z11);
    }

    /* renamed from: f */
    public void m129937f(boolean z11) {
        this.f123204a.set(5, z11);
    }

    /* renamed from: g */
    public boolean m129939g() {
        return this.f123207b;
    }

    /* renamed from: h */
    public boolean m129940h() {
        return this.f123204a.get(5);
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("OnlineConfigItem(");
        boolean z12 = false;
        if (m129925a()) {
            sb2.append("key:");
            sb2.append(this.f123201a);
            z11 = false;
        } else {
            z11 = true;
        }
        if (m129929b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("type:");
            sb2.append(this.f123206b);
            z11 = false;
        }
        if (m129932c()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("clear:");
            sb2.append(this.f123205a);
            z11 = false;
        }
        if (m129934d()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("intValue:");
            sb2.append(this.f123208c);
            z11 = false;
        }
        if (m129936e()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("longValue:");
            sb2.append(this.f123202a);
            z11 = false;
        }
        if (m129938f()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("stringValue:");
            String str = this.f123203a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
        } else {
            z12 = z11;
        }
        if (m129940h()) {
            if (!z12) {
                sb2.append(", ");
            }
            sb2.append("boolValue:");
            sb2.append(this.f123207b);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m129925a() {
        return this.f123204a.get(0);
    }

    /* renamed from: b */
    public void m129928b(boolean z11) {
        this.f123204a.set(1, z11);
    }

    /* renamed from: c */
    public int m129930c() {
        return this.f123208c;
    }

    /* renamed from: a */
    public void m129924a(boolean z11) {
        this.f123204a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) {
        m129923a();
        abstractC32085ia.mo130491a(f123194a);
        if (m129925a()) {
            abstractC32085ia.mo130488a(f123193a);
            abstractC32085ia.mo130486a(this.f123201a);
            abstractC32085ia.mo130497b();
        }
        if (m129929b()) {
            abstractC32085ia.mo130488a(f123195b);
            abstractC32085ia.mo130486a(this.f123206b);
            abstractC32085ia.mo130497b();
        }
        if (m129932c()) {
            abstractC32085ia.mo130488a(f123196c);
            abstractC32085ia.mo130495a(this.f123205a);
            abstractC32085ia.mo130497b();
        }
        if (m129934d()) {
            abstractC32085ia.mo130488a(f123197d);
            abstractC32085ia.mo130486a(this.f123208c);
            abstractC32085ia.mo130497b();
        }
        if (m129936e()) {
            abstractC32085ia.mo130488a(f123198e);
            abstractC32085ia.mo130487a(this.f123202a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123203a != null && m129938f()) {
            abstractC32085ia.mo130488a(f123199f);
            abstractC32085ia.mo130492a(this.f123203a);
            abstractC32085ia.mo130497b();
        }
        if (m129940h()) {
            abstractC32085ia.mo130488a(f123200g);
            abstractC32085ia.mo130495a(this.f123207b);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public long m129921a() {
        return this.f123202a;
    }

    /* renamed from: a */
    public String m129922a() {
        return this.f123203a;
    }

    /* renamed from: a */
    public boolean m129926a(C32047gq c32047gq) {
        if (c32047gq == null) {
            return false;
        }
        boolean zM129925a = m129925a();
        boolean zM129925a2 = c32047gq.m129925a();
        if ((zM129925a || zM129925a2) && !(zM129925a && zM129925a2 && this.f123201a == c32047gq.f123201a)) {
            return false;
        }
        boolean zM129929b = m129929b();
        boolean zM129929b2 = c32047gq.m129929b();
        if ((zM129929b || zM129929b2) && !(zM129929b && zM129929b2 && this.f123206b == c32047gq.f123206b)) {
            return false;
        }
        boolean zM129932c = m129932c();
        boolean zM129932c2 = c32047gq.m129932c();
        if ((zM129932c || zM129932c2) && !(zM129932c && zM129932c2 && this.f123205a == c32047gq.f123205a)) {
            return false;
        }
        boolean zM129934d = m129934d();
        boolean zM129934d2 = c32047gq.m129934d();
        if ((zM129934d || zM129934d2) && !(zM129934d && zM129934d2 && this.f123208c == c32047gq.f123208c)) {
            return false;
        }
        boolean zM129936e = m129936e();
        boolean zM129936e2 = c32047gq.m129936e();
        if ((zM129936e || zM129936e2) && !(zM129936e && zM129936e2 && this.f123202a == c32047gq.f123202a)) {
            return false;
        }
        boolean zM129938f = m129938f();
        boolean zM129938f2 = c32047gq.m129938f();
        if ((zM129938f || zM129938f2) && !(zM129938f && zM129938f2 && this.f123203a.equals(c32047gq.f123203a))) {
            return false;
        }
        boolean zM129940h = m129940h();
        boolean zM129940h2 = c32047gq.m129940h();
        if (zM129940h || zM129940h2) {
            return zM129940h && zM129940h2 && this.f123207b == c32047gq.f123207b;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32047gq c32047gq) {
        int iM130459a;
        int iM130453a;
        int iM130451a;
        int iM130450a;
        int iM130459a2;
        int iM130450a2;
        int iM130450a3;
        if (!getClass().equals(c32047gq.getClass())) {
            return getClass().getName().compareTo(c32047gq.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129925a()).compareTo(Boolean.valueOf(c32047gq.m129925a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129925a() && (iM130450a3 = C32075hr.m130450a(this.f123201a, c32047gq.f123201a)) != 0) {
            return iM130450a3;
        }
        int iCompareTo2 = Boolean.valueOf(m129929b()).compareTo(Boolean.valueOf(c32047gq.m129929b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129929b() && (iM130450a2 = C32075hr.m130450a(this.f123206b, c32047gq.f123206b)) != 0) {
            return iM130450a2;
        }
        int iCompareTo3 = Boolean.valueOf(m129932c()).compareTo(Boolean.valueOf(c32047gq.m129932c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m129932c() && (iM130459a2 = C32075hr.m130459a(this.f123205a, c32047gq.f123205a)) != 0) {
            return iM130459a2;
        }
        int iCompareTo4 = Boolean.valueOf(m129934d()).compareTo(Boolean.valueOf(c32047gq.m129934d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m129934d() && (iM130450a = C32075hr.m130450a(this.f123208c, c32047gq.f123208c)) != 0) {
            return iM130450a;
        }
        int iCompareTo5 = Boolean.valueOf(m129936e()).compareTo(Boolean.valueOf(c32047gq.m129936e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m129936e() && (iM130451a = C32075hr.m130451a(this.f123202a, c32047gq.f123202a)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m129938f()).compareTo(Boolean.valueOf(c32047gq.m129938f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m129938f() && (iM130453a = C32075hr.m130453a(this.f123203a, c32047gq.f123203a)) != 0) {
            return iM130453a;
        }
        int iCompareTo7 = Boolean.valueOf(m129940h()).compareTo(Boolean.valueOf(c32047gq.m129940h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!m129940h() || (iM130459a = C32075hr.m130459a(this.f123207b, c32047gq.f123207b)) == 0) {
            return 0;
        }
        return iM130459a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: a */
    public void mo129487a(AbstractC32085ia abstractC32085ia) {
        abstractC32085ia.mo130479a();
        while (true) {
            C32081hx c32081hxMo130475a = abstractC32085ia.mo130475a();
            byte b11 = c32081hxMo130475a.f123754a;
            if (b11 == 0) {
                abstractC32085ia.mo130503f();
                m129923a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 8) {
                        this.f123201a = abstractC32085ia.mo130473a();
                        m129924a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 8) {
                        this.f123206b = abstractC32085ia.mo130473a();
                        m129928b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 2) {
                        this.f123205a = abstractC32085ia.mo130496a();
                        m129931c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 8) {
                        this.f123208c = abstractC32085ia.mo130473a();
                        m129933d(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 10) {
                        this.f123202a = abstractC32085ia.mo130474a();
                        m129935e(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123203a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 2) {
                        this.f123207b = abstractC32085ia.mo130496a();
                        m129937f(true);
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
}
