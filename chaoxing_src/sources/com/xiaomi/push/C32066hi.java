package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hi */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32066hi implements InterfaceC32074hq<C32066hi, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C32048gr f123599a;

    /* renamed from: a */
    public C32051gu f123600a;

    /* renamed from: a */
    public String f123601a;

    /* renamed from: a */
    public Map<String, String> f123603a;

    /* renamed from: b */
    public String f123605b;

    /* renamed from: c */
    public String f123606c;

    /* renamed from: d */
    public String f123607d;

    /* renamed from: e */
    public String f123608e;

    /* renamed from: f */
    public String f123609f;

    /* renamed from: g */
    public String f123610g;

    /* renamed from: h */
    public String f123611h;

    /* renamed from: a */
    private static final C32090if f123587a = new C32090if("XmPushActionSendMessage");

    /* renamed from: a */
    private static final C32081hx f123586a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123588b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123589c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123590d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123591e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123592f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123593g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123594h = new C32081hx("", (byte) 12, 8);

    /* renamed from: i */
    private static final C32081hx f123595i = new C32081hx("", (byte) 2, 9);

    /* renamed from: j */
    private static final C32081hx f123596j = new C32081hx("", (byte) 13, 10);

    /* renamed from: k */
    private static final C32081hx f123597k = new C32081hx("", (byte) 11, 11);

    /* renamed from: l */
    private static final C32081hx f123598l = new C32081hx("", (byte) 11, 12);

    /* renamed from: a */
    private BitSet f123602a = new BitSet(1);

    /* renamed from: a */
    public boolean f123604a = true;

    /* renamed from: a */
    public boolean m130323a() {
        return this.f123601a != null;
    }

    /* renamed from: b */
    public boolean m130326b() {
        return this.f123600a != null;
    }

    /* renamed from: c */
    public boolean m130328c() {
        return this.f123605b != null;
    }

    /* renamed from: d */
    public boolean m130330d() {
        return this.f123606c != null;
    }

    /* renamed from: e */
    public boolean m130332e() {
        return this.f123607d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32066hi)) {
            return m130324a((C32066hi) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m130334f() {
        return this.f123608e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m130320a() {
        return this.f123605b;
    }

    /* renamed from: b */
    public String m130325b() {
        return this.f123606c;
    }

    /* renamed from: c */
    public String m130327c() {
        return this.f123608e;
    }

    /* renamed from: d */
    public String m130329d() {
        return this.f123609f;
    }

    /* renamed from: e */
    public String m130331e() {
        return this.f123610g;
    }

    /* renamed from: f */
    public String m130333f() {
        return this.f123611h;
    }

    /* renamed from: g */
    public boolean m130335g() {
        return this.f123609f != null;
    }

    /* renamed from: h */
    public boolean m130336h() {
        return this.f123599a != null;
    }

    /* renamed from: i */
    public boolean m130337i() {
        return this.f123602a.get(0);
    }

    /* renamed from: j */
    public boolean m130338j() {
        return this.f123603a != null;
    }

    /* renamed from: k */
    public boolean m130339k() {
        return this.f123610g != null;
    }

    /* renamed from: l */
    public boolean m130340l() {
        return this.f123611h != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionSendMessage(");
        boolean z12 = false;
        if (m130323a()) {
            sb2.append("debug:");
            String str = this.f123601a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130326b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123600a;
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
        String str2 = this.f123605b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123606c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        if (m130332e()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str4 = this.f123607d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130334f()) {
            sb2.append(", ");
            sb2.append("topic:");
            String str5 = this.f123608e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130335g()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str6 = this.f123609f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130336h()) {
            sb2.append(", ");
            sb2.append("message:");
            C32048gr c32048gr = this.f123599a;
            if (c32048gr == null) {
                sb2.append("null");
            } else {
                sb2.append(c32048gr);
            }
        }
        if (m130337i()) {
            sb2.append(", ");
            sb2.append("needAck:");
            sb2.append(this.f123604a);
        }
        if (m130338j()) {
            sb2.append(", ");
            sb2.append("params:");
            Map<String, String> map = this.f123603a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        }
        if (m130339k()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123610g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m130340l()) {
            sb2.append(", ");
            sb2.append("userAccount:");
            String str8 = this.f123611h;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public C32048gr m130319a() {
        return this.f123599a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130321a();
        abstractC32085ia.mo130491a(f123587a);
        if (this.f123601a != null && m130323a()) {
            abstractC32085ia.mo130488a(f123586a);
            abstractC32085ia.mo130492a(this.f123601a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123600a != null && m130326b()) {
            abstractC32085ia.mo130488a(f123588b);
            this.f123600a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123605b != null) {
            abstractC32085ia.mo130488a(f123589c);
            abstractC32085ia.mo130492a(this.f123605b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123606c != null) {
            abstractC32085ia.mo130488a(f123590d);
            abstractC32085ia.mo130492a(this.f123606c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123607d != null && m130332e()) {
            abstractC32085ia.mo130488a(f123591e);
            abstractC32085ia.mo130492a(this.f123607d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123608e != null && m130334f()) {
            abstractC32085ia.mo130488a(f123592f);
            abstractC32085ia.mo130492a(this.f123608e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123609f != null && m130335g()) {
            abstractC32085ia.mo130488a(f123593g);
            abstractC32085ia.mo130492a(this.f123609f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123599a != null && m130336h()) {
            abstractC32085ia.mo130488a(f123594h);
            this.f123599a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (m130337i()) {
            abstractC32085ia.mo130488a(f123595i);
            abstractC32085ia.mo130495a(this.f123604a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123603a != null && m130338j()) {
            abstractC32085ia.mo130488a(f123596j);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123603a.size()));
            for (Map.Entry<String, String> entry : this.f123603a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (this.f123610g != null && m130339k()) {
            abstractC32085ia.mo130488a(f123597k);
            abstractC32085ia.mo130492a(this.f123610g);
            abstractC32085ia.mo130497b();
        }
        if (this.f123611h != null && m130340l()) {
            abstractC32085ia.mo130488a(f123598l);
            abstractC32085ia.mo130492a(this.f123611h);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public void m130322a(boolean z11) {
        this.f123602a.set(0, z11);
    }

    /* renamed from: a */
    public boolean m130324a(C32066hi c32066hi) {
        if (c32066hi == null) {
            return false;
        }
        boolean zM130323a = m130323a();
        boolean zM130323a2 = c32066hi.m130323a();
        if ((zM130323a || zM130323a2) && !(zM130323a && zM130323a2 && this.f123601a.equals(c32066hi.f123601a))) {
            return false;
        }
        boolean zM130326b = m130326b();
        boolean zM130326b2 = c32066hi.m130326b();
        if ((zM130326b || zM130326b2) && !(zM130326b && zM130326b2 && this.f123600a.m130019a(c32066hi.f123600a))) {
            return false;
        }
        boolean zM130328c = m130328c();
        boolean zM130328c2 = c32066hi.m130328c();
        if ((zM130328c || zM130328c2) && !(zM130328c && zM130328c2 && this.f123605b.equals(c32066hi.f123605b))) {
            return false;
        }
        boolean zM130330d = m130330d();
        boolean zM130330d2 = c32066hi.m130330d();
        if ((zM130330d || zM130330d2) && !(zM130330d && zM130330d2 && this.f123606c.equals(c32066hi.f123606c))) {
            return false;
        }
        boolean zM130332e = m130332e();
        boolean zM130332e2 = c32066hi.m130332e();
        if ((zM130332e || zM130332e2) && !(zM130332e && zM130332e2 && this.f123607d.equals(c32066hi.f123607d))) {
            return false;
        }
        boolean zM130334f = m130334f();
        boolean zM130334f2 = c32066hi.m130334f();
        if ((zM130334f || zM130334f2) && !(zM130334f && zM130334f2 && this.f123608e.equals(c32066hi.f123608e))) {
            return false;
        }
        boolean zM130335g = m130335g();
        boolean zM130335g2 = c32066hi.m130335g();
        if ((zM130335g || zM130335g2) && !(zM130335g && zM130335g2 && this.f123609f.equals(c32066hi.f123609f))) {
            return false;
        }
        boolean zM130336h = m130336h();
        boolean zM130336h2 = c32066hi.m130336h();
        if ((zM130336h || zM130336h2) && !(zM130336h && zM130336h2 && this.f123599a.m129947a(c32066hi.f123599a))) {
            return false;
        }
        boolean zM130337i = m130337i();
        boolean zM130337i2 = c32066hi.m130337i();
        if ((zM130337i || zM130337i2) && !(zM130337i && zM130337i2 && this.f123604a == c32066hi.f123604a)) {
            return false;
        }
        boolean zM130338j = m130338j();
        boolean zM130338j2 = c32066hi.m130338j();
        if ((zM130338j || zM130338j2) && !(zM130338j && zM130338j2 && this.f123603a.equals(c32066hi.f123603a))) {
            return false;
        }
        boolean zM130339k = m130339k();
        boolean zM130339k2 = c32066hi.m130339k();
        if ((zM130339k || zM130339k2) && !(zM130339k && zM130339k2 && this.f123610g.equals(c32066hi.f123610g))) {
            return false;
        }
        boolean zM130340l = m130340l();
        boolean zM130340l2 = c32066hi.m130340l();
        if (zM130340l || zM130340l2) {
            return zM130340l && zM130340l2 && this.f123611h.equals(c32066hi.f123611h);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32066hi c32066hi) {
        int iM130453a;
        int iM130453a2;
        int iM130456a;
        int iM130459a;
        int iM130452a;
        int iM130453a3;
        int iM130453a4;
        int iM130453a5;
        int iM130453a6;
        int iM130453a7;
        int iM130452a2;
        int iM130453a8;
        if (!getClass().equals(c32066hi.getClass())) {
            return getClass().getName().compareTo(c32066hi.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130323a()).compareTo(Boolean.valueOf(c32066hi.m130323a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130323a() && (iM130453a8 = C32075hr.m130453a(this.f123601a, c32066hi.f123601a)) != 0) {
            return iM130453a8;
        }
        int iCompareTo2 = Boolean.valueOf(m130326b()).compareTo(Boolean.valueOf(c32066hi.m130326b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130326b() && (iM130452a2 = C32075hr.m130452a(this.f123600a, c32066hi.f123600a)) != 0) {
            return iM130452a2;
        }
        int iCompareTo3 = Boolean.valueOf(m130328c()).compareTo(Boolean.valueOf(c32066hi.m130328c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130328c() && (iM130453a7 = C32075hr.m130453a(this.f123605b, c32066hi.f123605b)) != 0) {
            return iM130453a7;
        }
        int iCompareTo4 = Boolean.valueOf(m130330d()).compareTo(Boolean.valueOf(c32066hi.m130330d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130330d() && (iM130453a6 = C32075hr.m130453a(this.f123606c, c32066hi.f123606c)) != 0) {
            return iM130453a6;
        }
        int iCompareTo5 = Boolean.valueOf(m130332e()).compareTo(Boolean.valueOf(c32066hi.m130332e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130332e() && (iM130453a5 = C32075hr.m130453a(this.f123607d, c32066hi.f123607d)) != 0) {
            return iM130453a5;
        }
        int iCompareTo6 = Boolean.valueOf(m130334f()).compareTo(Boolean.valueOf(c32066hi.m130334f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130334f() && (iM130453a4 = C32075hr.m130453a(this.f123608e, c32066hi.f123608e)) != 0) {
            return iM130453a4;
        }
        int iCompareTo7 = Boolean.valueOf(m130335g()).compareTo(Boolean.valueOf(c32066hi.m130335g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130335g() && (iM130453a3 = C32075hr.m130453a(this.f123609f, c32066hi.f123609f)) != 0) {
            return iM130453a3;
        }
        int iCompareTo8 = Boolean.valueOf(m130336h()).compareTo(Boolean.valueOf(c32066hi.m130336h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130336h() && (iM130452a = C32075hr.m130452a(this.f123599a, c32066hi.f123599a)) != 0) {
            return iM130452a;
        }
        int iCompareTo9 = Boolean.valueOf(m130337i()).compareTo(Boolean.valueOf(c32066hi.m130337i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130337i() && (iM130459a = C32075hr.m130459a(this.f123604a, c32066hi.f123604a)) != 0) {
            return iM130459a;
        }
        int iCompareTo10 = Boolean.valueOf(m130338j()).compareTo(Boolean.valueOf(c32066hi.m130338j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130338j() && (iM130456a = C32075hr.m130456a(this.f123603a, c32066hi.f123603a)) != 0) {
            return iM130456a;
        }
        int iCompareTo11 = Boolean.valueOf(m130339k()).compareTo(Boolean.valueOf(c32066hi.m130339k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130339k() && (iM130453a2 = C32075hr.m130453a(this.f123610g, c32066hi.f123610g)) != 0) {
            return iM130453a2;
        }
        int iCompareTo12 = Boolean.valueOf(m130340l()).compareTo(Boolean.valueOf(c32066hi.m130340l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!m130340l() || (iM130453a = C32075hr.m130453a(this.f123611h, c32066hi.f123611h)) == 0) {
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
                m130321a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123601a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123600a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123605b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123606c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123607d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123608e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123609f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 12) {
                        C32048gr c32048gr = new C32048gr();
                        this.f123599a = c32048gr;
                        c32048gr.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 2) {
                        this.f123604a = abstractC32085ia.mo130496a();
                        m130322a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                        this.f123603a = new HashMap(c32083hzMo130477a.f123760a * 2);
                        for (int i11 = 0; i11 < c32083hzMo130477a.f123760a; i11++) {
                            this.f123603a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 11) {
                        this.f123610g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 11) {
                        this.f123611h = abstractC32085ia.mo130480a();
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
    public void m130321a() throws C32086ib {
        if (this.f123605b != null) {
            if (this.f123606c != null) {
                return;
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
