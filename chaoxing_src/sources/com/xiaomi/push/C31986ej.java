package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ej */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31986ej implements InterfaceC32074hq<C31986ej, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public byte f122580a;

    /* renamed from: a */
    public int f122581a;

    /* renamed from: a */
    public String f122582a;

    /* renamed from: a */
    private BitSet f122583a = new BitSet(6);

    /* renamed from: b */
    public int f122584b;

    /* renamed from: b */
    public String f122585b;

    /* renamed from: c */
    public int f122586c;

    /* renamed from: c */
    public String f122587c;

    /* renamed from: d */
    public int f122588d;

    /* renamed from: d */
    public String f122589d;

    /* renamed from: e */
    public int f122590e;

    /* renamed from: a */
    private static final C32090if f122570a = new C32090if("StatsEvent");

    /* renamed from: a */
    private static final C32081hx f122569a = new C32081hx("", (byte) 3, 1);

    /* renamed from: b */
    private static final C32081hx f122571b = new C32081hx("", (byte) 8, 2);

    /* renamed from: c */
    private static final C32081hx f122572c = new C32081hx("", (byte) 8, 3);

    /* renamed from: d */
    private static final C32081hx f122573d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f122574e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f122575f = new C32081hx("", (byte) 8, 6);

    /* renamed from: g */
    private static final C32081hx f122576g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f122577h = new C32081hx("", (byte) 11, 8);

    /* renamed from: i */
    private static final C32081hx f122578i = new C32081hx("", (byte) 8, 9);

    /* renamed from: j */
    private static final C32081hx f122579j = new C32081hx("", (byte) 8, 10);

    /* renamed from: a */
    public C31986ej m129483a(byte b11) {
        this.f122580a = b11;
        m129488a(true);
        return this;
    }

    /* renamed from: b */
    public boolean m129495b() {
        return this.f122583a.get(1);
    }

    /* renamed from: c */
    public boolean m129499c() {
        return this.f122583a.get(2);
    }

    /* renamed from: d */
    public boolean m129503d() {
        return this.f122582a != null;
    }

    /* renamed from: e */
    public boolean m129505e() {
        return this.f122585b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C31986ej)) {
            return m129490a((C31986ej) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m129507f() {
        return this.f122583a.get(3);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: b */
    public void m129494b(boolean z11) {
        this.f122583a.set(1, z11);
    }

    /* renamed from: c */
    public void m129498c(boolean z11) {
        this.f122583a.set(2, z11);
    }

    /* renamed from: d */
    public void m129502d(boolean z11) {
        this.f122583a.set(3, z11);
    }

    /* renamed from: e */
    public void m129504e(boolean z11) {
        this.f122583a.set(4, z11);
    }

    /* renamed from: f */
    public void m129506f(boolean z11) {
        this.f122583a.set(5, z11);
    }

    /* renamed from: g */
    public boolean m129508g() {
        return this.f122587c != null;
    }

    /* renamed from: h */
    public boolean m129509h() {
        return this.f122589d != null;
    }

    /* renamed from: i */
    public boolean m129510i() {
        return this.f122583a.get(4);
    }

    /* renamed from: j */
    public boolean m129511j() {
        return this.f122583a.get(5);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StatsEvent(");
        sb2.append("chid:");
        sb2.append((int) this.f122580a);
        sb2.append(", ");
        sb2.append("type:");
        sb2.append(this.f122581a);
        sb2.append(", ");
        sb2.append("value:");
        sb2.append(this.f122584b);
        sb2.append(", ");
        sb2.append("connpt:");
        String str = this.f122582a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        if (m129505e()) {
            sb2.append(", ");
            sb2.append("host:");
            String str2 = this.f122585b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        if (m129507f()) {
            sb2.append(", ");
            sb2.append("subvalue:");
            sb2.append(this.f122586c);
        }
        if (m129508g()) {
            sb2.append(", ");
            sb2.append("annotation:");
            String str3 = this.f122587c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m129509h()) {
            sb2.append(", ");
            sb2.append("user:");
            String str4 = this.f122589d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m129510i()) {
            sb2.append(", ");
            sb2.append("time:");
            sb2.append(this.f122588d);
        }
        if (m129511j()) {
            sb2.append(", ");
            sb2.append("clientIp:");
            sb2.append(this.f122590e);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m129489a() {
        return this.f122583a.get(0);
    }

    /* renamed from: b */
    public C31986ej m129491b(int i11) {
        this.f122584b = i11;
        m129498c(true);
        return this;
    }

    /* renamed from: c */
    public C31986ej m129496c(int i11) {
        this.f122586c = i11;
        m129502d(true);
        return this;
    }

    /* renamed from: d */
    public C31986ej m129501d(String str) {
        this.f122589d = str;
        return this;
    }

    /* renamed from: a */
    public void m129488a(boolean z11) {
        this.f122583a.set(0, z11);
    }

    /* renamed from: d */
    public C31986ej m129500d(int i11) {
        this.f122588d = i11;
        m129504e(true);
        return this;
    }

    /* renamed from: a */
    public C31986ej m129484a(int i11) {
        this.f122581a = i11;
        m129494b(true);
        return this;
    }

    /* renamed from: b */
    public C31986ej m129492b(String str) {
        this.f122585b = str;
        return this;
    }

    /* renamed from: c */
    public C31986ej m129497c(String str) {
        this.f122587c = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129486a();
        abstractC32085ia.mo130491a(f122570a);
        abstractC32085ia.mo130488a(f122569a);
        abstractC32085ia.mo130485a(this.f122580a);
        abstractC32085ia.mo130497b();
        abstractC32085ia.mo130488a(f122571b);
        abstractC32085ia.mo130486a(this.f122581a);
        abstractC32085ia.mo130497b();
        abstractC32085ia.mo130488a(f122572c);
        abstractC32085ia.mo130486a(this.f122584b);
        abstractC32085ia.mo130497b();
        if (this.f122582a != null) {
            abstractC32085ia.mo130488a(f122573d);
            abstractC32085ia.mo130492a(this.f122582a);
            abstractC32085ia.mo130497b();
        }
        if (this.f122585b != null && m129505e()) {
            abstractC32085ia.mo130488a(f122574e);
            abstractC32085ia.mo130492a(this.f122585b);
            abstractC32085ia.mo130497b();
        }
        if (m129507f()) {
            abstractC32085ia.mo130488a(f122575f);
            abstractC32085ia.mo130486a(this.f122586c);
            abstractC32085ia.mo130497b();
        }
        if (this.f122587c != null && m129508g()) {
            abstractC32085ia.mo130488a(f122576g);
            abstractC32085ia.mo130492a(this.f122587c);
            abstractC32085ia.mo130497b();
        }
        if (this.f122589d != null && m129509h()) {
            abstractC32085ia.mo130488a(f122577h);
            abstractC32085ia.mo130492a(this.f122589d);
            abstractC32085ia.mo130497b();
        }
        if (m129510i()) {
            abstractC32085ia.mo130488a(f122578i);
            abstractC32085ia.mo130486a(this.f122588d);
            abstractC32085ia.mo130497b();
        }
        if (m129511j()) {
            abstractC32085ia.mo130488a(f122579j);
            abstractC32085ia.mo130486a(this.f122590e);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public C31986ej m129485a(String str) {
        this.f122582a = str;
        return this;
    }

    /* renamed from: a */
    public boolean m129490a(C31986ej c31986ej) {
        if (c31986ej == null || this.f122580a != c31986ej.f122580a || this.f122581a != c31986ej.f122581a || this.f122584b != c31986ej.f122584b) {
            return false;
        }
        boolean zM129503d = m129503d();
        boolean zM129503d2 = c31986ej.m129503d();
        if ((zM129503d || zM129503d2) && !(zM129503d && zM129503d2 && this.f122582a.equals(c31986ej.f122582a))) {
            return false;
        }
        boolean zM129505e = m129505e();
        boolean zM129505e2 = c31986ej.m129505e();
        if ((zM129505e || zM129505e2) && !(zM129505e && zM129505e2 && this.f122585b.equals(c31986ej.f122585b))) {
            return false;
        }
        boolean zM129507f = m129507f();
        boolean zM129507f2 = c31986ej.m129507f();
        if ((zM129507f || zM129507f2) && !(zM129507f && zM129507f2 && this.f122586c == c31986ej.f122586c)) {
            return false;
        }
        boolean zM129508g = m129508g();
        boolean zM129508g2 = c31986ej.m129508g();
        if ((zM129508g || zM129508g2) && !(zM129508g && zM129508g2 && this.f122587c.equals(c31986ej.f122587c))) {
            return false;
        }
        boolean zM129509h = m129509h();
        boolean zM129509h2 = c31986ej.m129509h();
        if ((zM129509h || zM129509h2) && !(zM129509h && zM129509h2 && this.f122589d.equals(c31986ej.f122589d))) {
            return false;
        }
        boolean zM129510i = m129510i();
        boolean zM129510i2 = c31986ej.m129510i();
        if ((zM129510i || zM129510i2) && !(zM129510i && zM129510i2 && this.f122588d == c31986ej.f122588d)) {
            return false;
        }
        boolean zM129511j = m129511j();
        boolean zM129511j2 = c31986ej.m129511j();
        if (zM129511j || zM129511j2) {
            return zM129511j && zM129511j2 && this.f122590e == c31986ej.f122590e;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C31986ej c31986ej) {
        int iM130450a;
        int iM130450a2;
        int iM130453a;
        int iM130453a2;
        int iM130450a3;
        int iM130453a3;
        int iM130453a4;
        int iM130450a4;
        int iM130450a5;
        int iM130449a;
        if (!getClass().equals(c31986ej.getClass())) {
            return getClass().getName().compareTo(c31986ej.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129489a()).compareTo(Boolean.valueOf(c31986ej.m129489a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129489a() && (iM130449a = C32075hr.m130449a(this.f122580a, c31986ej.f122580a)) != 0) {
            return iM130449a;
        }
        int iCompareTo2 = Boolean.valueOf(m129495b()).compareTo(Boolean.valueOf(c31986ej.m129495b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129495b() && (iM130450a5 = C32075hr.m130450a(this.f122581a, c31986ej.f122581a)) != 0) {
            return iM130450a5;
        }
        int iCompareTo3 = Boolean.valueOf(m129499c()).compareTo(Boolean.valueOf(c31986ej.m129499c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m129499c() && (iM130450a4 = C32075hr.m130450a(this.f122584b, c31986ej.f122584b)) != 0) {
            return iM130450a4;
        }
        int iCompareTo4 = Boolean.valueOf(m129503d()).compareTo(Boolean.valueOf(c31986ej.m129503d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m129503d() && (iM130453a4 = C32075hr.m130453a(this.f122582a, c31986ej.f122582a)) != 0) {
            return iM130453a4;
        }
        int iCompareTo5 = Boolean.valueOf(m129505e()).compareTo(Boolean.valueOf(c31986ej.m129505e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m129505e() && (iM130453a3 = C32075hr.m130453a(this.f122585b, c31986ej.f122585b)) != 0) {
            return iM130453a3;
        }
        int iCompareTo6 = Boolean.valueOf(m129507f()).compareTo(Boolean.valueOf(c31986ej.m129507f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m129507f() && (iM130450a3 = C32075hr.m130450a(this.f122586c, c31986ej.f122586c)) != 0) {
            return iM130450a3;
        }
        int iCompareTo7 = Boolean.valueOf(m129508g()).compareTo(Boolean.valueOf(c31986ej.m129508g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m129508g() && (iM130453a2 = C32075hr.m130453a(this.f122587c, c31986ej.f122587c)) != 0) {
            return iM130453a2;
        }
        int iCompareTo8 = Boolean.valueOf(m129509h()).compareTo(Boolean.valueOf(c31986ej.m129509h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m129509h() && (iM130453a = C32075hr.m130453a(this.f122589d, c31986ej.f122589d)) != 0) {
            return iM130453a;
        }
        int iCompareTo9 = Boolean.valueOf(m129510i()).compareTo(Boolean.valueOf(c31986ej.m129510i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m129510i() && (iM130450a2 = C32075hr.m130450a(this.f122588d, c31986ej.f122588d)) != 0) {
            return iM130450a2;
        }
        int iCompareTo10 = Boolean.valueOf(m129511j()).compareTo(Boolean.valueOf(c31986ej.m129511j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m129511j() || (iM130450a = C32075hr.m130450a(this.f122590e, c31986ej.f122590e)) == 0) {
            return 0;
        }
        return iM130450a;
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
                if (m129489a()) {
                    if (m129495b()) {
                        if (m129499c()) {
                            m129486a();
                            return;
                        }
                        throw new C32086ib("Required field 'value' was not found in serialized data! Struct: " + toString());
                    }
                    throw new C32086ib("Required field 'type' was not found in serialized data! Struct: " + toString());
                }
                throw new C32086ib("Required field 'chid' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 3) {
                        this.f122580a = abstractC32085ia.mo130471a();
                        m129488a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 8) {
                        this.f122581a = abstractC32085ia.mo130473a();
                        m129494b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 8) {
                        this.f122584b = abstractC32085ia.mo130473a();
                        m129498c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f122582a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f122585b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 8) {
                        this.f122586c = abstractC32085ia.mo130473a();
                        m129502d(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f122587c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f122589d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 8) {
                        this.f122588d = abstractC32085ia.mo130473a();
                        m129504e(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 8) {
                        this.f122590e = abstractC32085ia.mo130473a();
                        m129506f(true);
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
    public void m129486a() throws C32086ib {
        if (this.f122582a != null) {
            return;
        }
        throw new C32086ib("Required field 'connpt' was not present! Struct: " + toString());
    }
}
