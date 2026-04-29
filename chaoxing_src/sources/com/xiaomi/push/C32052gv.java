package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gv */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32052gv implements InterfaceC32074hq<C32052gv, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123315a;

    /* renamed from: a */
    public long f123316a;

    /* renamed from: a */
    public C32051gu f123317a;

    /* renamed from: a */
    public C32066hi f123318a;

    /* renamed from: a */
    public String f123319a;

    /* renamed from: a */
    public Map<String, String> f123321a;

    /* renamed from: a */
    public short f123322a;

    /* renamed from: b */
    public String f123324b;

    /* renamed from: b */
    public short f123325b;

    /* renamed from: c */
    public String f123326c;

    /* renamed from: d */
    public String f123327d;

    /* renamed from: e */
    public String f123328e;

    /* renamed from: f */
    public String f123329f;

    /* renamed from: g */
    public String f123330g;

    /* renamed from: h */
    public String f123331h;

    /* renamed from: i */
    public String f123332i;

    /* renamed from: j */
    public String f123333j;

    /* renamed from: k */
    public String f123334k;

    /* renamed from: l */
    public String f123335l;

    /* renamed from: a */
    private static final C32090if f123295a = new C32090if("XmPushActionAckMessage");

    /* renamed from: a */
    private static final C32081hx f123294a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123296b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123297c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123298d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123299e = new C32081hx("", (byte) 10, 5);

    /* renamed from: f */
    private static final C32081hx f123300f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123301g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123302h = new C32081hx("", (byte) 12, 8);

    /* renamed from: i */
    private static final C32081hx f123303i = new C32081hx("", (byte) 11, 9);

    /* renamed from: j */
    private static final C32081hx f123304j = new C32081hx("", (byte) 11, 10);

    /* renamed from: k */
    private static final C32081hx f123305k = new C32081hx("", (byte) 2, 11);

    /* renamed from: l */
    private static final C32081hx f123306l = new C32081hx("", (byte) 11, 12);

    /* renamed from: m */
    private static final C32081hx f123307m = new C32081hx("", (byte) 11, 13);

    /* renamed from: n */
    private static final C32081hx f123308n = new C32081hx("", (byte) 11, 14);

    /* renamed from: o */
    private static final C32081hx f123309o = new C32081hx("", (byte) 6, 15);

    /* renamed from: p */
    private static final C32081hx f123310p = new C32081hx("", (byte) 6, 16);

    /* renamed from: q */
    private static final C32081hx f123311q = new C32081hx("", (byte) 11, 20);

    /* renamed from: r */
    private static final C32081hx f123312r = new C32081hx("", (byte) 11, 21);

    /* renamed from: s */
    private static final C32081hx f123313s = new C32081hx("", (byte) 8, 22);

    /* renamed from: t */
    private static final C32081hx f123314t = new C32081hx("", (byte) 13, 23);

    /* renamed from: a */
    private BitSet f123320a = new BitSet(5);

    /* renamed from: a */
    public boolean f123323a = false;

    /* renamed from: a */
    public boolean m130032a() {
        return this.f123319a != null;
    }

    /* renamed from: b */
    public boolean m130036b() {
        return this.f123317a != null;
    }

    /* renamed from: c */
    public boolean m130039c() {
        return this.f123324b != null;
    }

    /* renamed from: d */
    public boolean m130042d() {
        return this.f123326c != null;
    }

    /* renamed from: e */
    public boolean m130044e() {
        return this.f123320a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32052gv)) {
            return m130033a((C32052gv) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32052gv m130028a(String str) {
        this.f123324b = str;
        return this;
    }

    /* renamed from: b */
    public C32052gv m130034b(String str) {
        this.f123326c = str;
        return this;
    }

    /* renamed from: c */
    public C32052gv m130037c(String str) {
        this.f123327d = str;
        return this;
    }

    /* renamed from: d */
    public C32052gv m130040d(String str) {
        this.f123328e = str;
        return this;
    }

    /* renamed from: e */
    public void m130043e(boolean z11) {
        this.f123320a.set(4, z11);
    }

    /* renamed from: f */
    public boolean m130045f() {
        return this.f123327d != null;
    }

    /* renamed from: g */
    public boolean m130046g() {
        return this.f123328e != null;
    }

    /* renamed from: h */
    public boolean m130047h() {
        return this.f123318a != null;
    }

    /* renamed from: i */
    public boolean m130048i() {
        return this.f123329f != null;
    }

    /* renamed from: j */
    public boolean m130049j() {
        return this.f123330g != null;
    }

    /* renamed from: k */
    public boolean m130050k() {
        return this.f123320a.get(1);
    }

    /* renamed from: l */
    public boolean m130051l() {
        return this.f123331h != null;
    }

    /* renamed from: m */
    public boolean m130052m() {
        return this.f123332i != null;
    }

    /* renamed from: n */
    public boolean m130053n() {
        return this.f123333j != null;
    }

    /* renamed from: o */
    public boolean m130054o() {
        return this.f123320a.get(2);
    }

    /* renamed from: p */
    public boolean m130055p() {
        return this.f123320a.get(3);
    }

    /* renamed from: q */
    public boolean m130056q() {
        return this.f123334k != null;
    }

    /* renamed from: r */
    public boolean m130057r() {
        return this.f123335l != null;
    }

    /* renamed from: s */
    public boolean m130058s() {
        return this.f123320a.get(4);
    }

    /* renamed from: t */
    public boolean m130059t() {
        return this.f123321a != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionAckMessage(");
        boolean z12 = false;
        if (m130032a()) {
            sb2.append("debug:");
            String str = this.f123319a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130036b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123317a;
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
        String str2 = this.f123324b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str3 = this.f123326c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("messageTs:");
        sb2.append(this.f123316a);
        if (m130045f()) {
            sb2.append(", ");
            sb2.append("topic:");
            String str4 = this.f123327d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130046g()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str5 = this.f123328e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130047h()) {
            sb2.append(", ");
            sb2.append("request:");
            C32066hi c32066hi = this.f123318a;
            if (c32066hi == null) {
                sb2.append("null");
            } else {
                sb2.append(c32066hi);
            }
        }
        if (m130048i()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123329f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130049j()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123330g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m130050k()) {
            sb2.append(", ");
            sb2.append("isOnline:");
            sb2.append(this.f123323a);
        }
        if (m130051l()) {
            sb2.append(", ");
            sb2.append("regId:");
            String str8 = this.f123331h;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        if (m130052m()) {
            sb2.append(", ");
            sb2.append("callbackUrl:");
            String str9 = this.f123332i;
            if (str9 == null) {
                sb2.append("null");
            } else {
                sb2.append(str9);
            }
        }
        if (m130053n()) {
            sb2.append(", ");
            sb2.append("userAccount:");
            String str10 = this.f123333j;
            if (str10 == null) {
                sb2.append("null");
            } else {
                sb2.append(str10);
            }
        }
        if (m130054o()) {
            sb2.append(", ");
            sb2.append("deviceStatus:");
            sb2.append((int) this.f123322a);
        }
        if (m130055p()) {
            sb2.append(", ");
            sb2.append("geoMsgStatus:");
            sb2.append((int) this.f123325b);
        }
        if (m130056q()) {
            sb2.append(", ");
            sb2.append("imeiMd5:");
            String str11 = this.f123334k;
            if (str11 == null) {
                sb2.append("null");
            } else {
                sb2.append(str11);
            }
        }
        if (m130057r()) {
            sb2.append(", ");
            sb2.append("deviceId:");
            String str12 = this.f123335l;
            if (str12 == null) {
                sb2.append("null");
            } else {
                sb2.append(str12);
            }
        }
        if (m130058s()) {
            sb2.append(", ");
            sb2.append("passThrough:");
            sb2.append(this.f123315a);
        }
        if (m130059t()) {
            sb2.append(", ");
            sb2.append("extra:");
            Map<String, String> map = this.f123321a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public C32052gv m130027a(long j11) {
        this.f123316a = j11;
        m130031a(true);
        return this;
    }

    /* renamed from: b */
    public void m130035b(boolean z11) {
        this.f123320a.set(1, z11);
    }

    /* renamed from: c */
    public void m130038c(boolean z11) {
        this.f123320a.set(2, z11);
    }

    /* renamed from: d */
    public void m130041d(boolean z11) {
        this.f123320a.set(3, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130030a();
        abstractC32085ia.mo130491a(f123295a);
        if (this.f123319a != null && m130032a()) {
            abstractC32085ia.mo130488a(f123294a);
            abstractC32085ia.mo130492a(this.f123319a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123317a != null && m130036b()) {
            abstractC32085ia.mo130488a(f123296b);
            this.f123317a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123324b != null) {
            abstractC32085ia.mo130488a(f123297c);
            abstractC32085ia.mo130492a(this.f123324b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123326c != null) {
            abstractC32085ia.mo130488a(f123298d);
            abstractC32085ia.mo130492a(this.f123326c);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123299e);
        abstractC32085ia.mo130487a(this.f123316a);
        abstractC32085ia.mo130497b();
        if (this.f123327d != null && m130045f()) {
            abstractC32085ia.mo130488a(f123300f);
            abstractC32085ia.mo130492a(this.f123327d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123328e != null && m130046g()) {
            abstractC32085ia.mo130488a(f123301g);
            abstractC32085ia.mo130492a(this.f123328e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123318a != null && m130047h()) {
            abstractC32085ia.mo130488a(f123302h);
            this.f123318a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123329f != null && m130048i()) {
            abstractC32085ia.mo130488a(f123303i);
            abstractC32085ia.mo130492a(this.f123329f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123330g != null && m130049j()) {
            abstractC32085ia.mo130488a(f123304j);
            abstractC32085ia.mo130492a(this.f123330g);
            abstractC32085ia.mo130497b();
        }
        if (m130050k()) {
            abstractC32085ia.mo130488a(f123305k);
            abstractC32085ia.mo130495a(this.f123323a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123331h != null && m130051l()) {
            abstractC32085ia.mo130488a(f123306l);
            abstractC32085ia.mo130492a(this.f123331h);
            abstractC32085ia.mo130497b();
        }
        if (this.f123332i != null && m130052m()) {
            abstractC32085ia.mo130488a(f123307m);
            abstractC32085ia.mo130492a(this.f123332i);
            abstractC32085ia.mo130497b();
        }
        if (this.f123333j != null && m130053n()) {
            abstractC32085ia.mo130488a(f123308n);
            abstractC32085ia.mo130492a(this.f123333j);
            abstractC32085ia.mo130497b();
        }
        if (m130054o()) {
            abstractC32085ia.mo130488a(f123309o);
            abstractC32085ia.mo130494a(this.f123322a);
            abstractC32085ia.mo130497b();
        }
        if (m130055p()) {
            abstractC32085ia.mo130488a(f123310p);
            abstractC32085ia.mo130494a(this.f123325b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123334k != null && m130056q()) {
            abstractC32085ia.mo130488a(f123311q);
            abstractC32085ia.mo130492a(this.f123334k);
            abstractC32085ia.mo130497b();
        }
        if (this.f123335l != null && m130057r()) {
            abstractC32085ia.mo130488a(f123312r);
            abstractC32085ia.mo130492a(this.f123335l);
            abstractC32085ia.mo130497b();
        }
        if (m130058s()) {
            abstractC32085ia.mo130488a(f123313s);
            abstractC32085ia.mo130486a(this.f123315a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123321a != null && m130059t()) {
            abstractC32085ia.mo130488a(f123314t);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123321a.size()));
            for (Map.Entry<String, String> entry : this.f123321a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public void m130031a(boolean z11) {
        this.f123320a.set(0, z11);
    }

    /* renamed from: a */
    public C32052gv m130029a(short s11) {
        this.f123322a = s11;
        m130038c(true);
        return this;
    }

    /* renamed from: a */
    public boolean m130033a(C32052gv c32052gv) {
        if (c32052gv == null) {
            return false;
        }
        boolean zM130032a = m130032a();
        boolean zM130032a2 = c32052gv.m130032a();
        if ((zM130032a || zM130032a2) && !(zM130032a && zM130032a2 && this.f123319a.equals(c32052gv.f123319a))) {
            return false;
        }
        boolean zM130036b = m130036b();
        boolean zM130036b2 = c32052gv.m130036b();
        if ((zM130036b || zM130036b2) && !(zM130036b && zM130036b2 && this.f123317a.m130019a(c32052gv.f123317a))) {
            return false;
        }
        boolean zM130039c = m130039c();
        boolean zM130039c2 = c32052gv.m130039c();
        if ((zM130039c || zM130039c2) && !(zM130039c && zM130039c2 && this.f123324b.equals(c32052gv.f123324b))) {
            return false;
        }
        boolean zM130042d = m130042d();
        boolean zM130042d2 = c32052gv.m130042d();
        if (((zM130042d || zM130042d2) && !(zM130042d && zM130042d2 && this.f123326c.equals(c32052gv.f123326c))) || this.f123316a != c32052gv.f123316a) {
            return false;
        }
        boolean zM130045f = m130045f();
        boolean zM130045f2 = c32052gv.m130045f();
        if ((zM130045f || zM130045f2) && !(zM130045f && zM130045f2 && this.f123327d.equals(c32052gv.f123327d))) {
            return false;
        }
        boolean zM130046g = m130046g();
        boolean zM130046g2 = c32052gv.m130046g();
        if ((zM130046g || zM130046g2) && !(zM130046g && zM130046g2 && this.f123328e.equals(c32052gv.f123328e))) {
            return false;
        }
        boolean zM130047h = m130047h();
        boolean zM130047h2 = c32052gv.m130047h();
        if ((zM130047h || zM130047h2) && !(zM130047h && zM130047h2 && this.f123318a.m130324a(c32052gv.f123318a))) {
            return false;
        }
        boolean zM130048i = m130048i();
        boolean zM130048i2 = c32052gv.m130048i();
        if ((zM130048i || zM130048i2) && !(zM130048i && zM130048i2 && this.f123329f.equals(c32052gv.f123329f))) {
            return false;
        }
        boolean zM130049j = m130049j();
        boolean zM130049j2 = c32052gv.m130049j();
        if ((zM130049j || zM130049j2) && !(zM130049j && zM130049j2 && this.f123330g.equals(c32052gv.f123330g))) {
            return false;
        }
        boolean zM130050k = m130050k();
        boolean zM130050k2 = c32052gv.m130050k();
        if ((zM130050k || zM130050k2) && !(zM130050k && zM130050k2 && this.f123323a == c32052gv.f123323a)) {
            return false;
        }
        boolean zM130051l = m130051l();
        boolean zM130051l2 = c32052gv.m130051l();
        if ((zM130051l || zM130051l2) && !(zM130051l && zM130051l2 && this.f123331h.equals(c32052gv.f123331h))) {
            return false;
        }
        boolean zM130052m = m130052m();
        boolean zM130052m2 = c32052gv.m130052m();
        if ((zM130052m || zM130052m2) && !(zM130052m && zM130052m2 && this.f123332i.equals(c32052gv.f123332i))) {
            return false;
        }
        boolean zM130053n = m130053n();
        boolean zM130053n2 = c32052gv.m130053n();
        if ((zM130053n || zM130053n2) && !(zM130053n && zM130053n2 && this.f123333j.equals(c32052gv.f123333j))) {
            return false;
        }
        boolean zM130054o = m130054o();
        boolean zM130054o2 = c32052gv.m130054o();
        if ((zM130054o || zM130054o2) && !(zM130054o && zM130054o2 && this.f123322a == c32052gv.f123322a)) {
            return false;
        }
        boolean zM130055p = m130055p();
        boolean zM130055p2 = c32052gv.m130055p();
        if ((zM130055p || zM130055p2) && !(zM130055p && zM130055p2 && this.f123325b == c32052gv.f123325b)) {
            return false;
        }
        boolean zM130056q = m130056q();
        boolean zM130056q2 = c32052gv.m130056q();
        if ((zM130056q || zM130056q2) && !(zM130056q && zM130056q2 && this.f123334k.equals(c32052gv.f123334k))) {
            return false;
        }
        boolean zM130057r = m130057r();
        boolean zM130057r2 = c32052gv.m130057r();
        if ((zM130057r || zM130057r2) && !(zM130057r && zM130057r2 && this.f123335l.equals(c32052gv.f123335l))) {
            return false;
        }
        boolean zM130058s = m130058s();
        boolean zM130058s2 = c32052gv.m130058s();
        if ((zM130058s || zM130058s2) && !(zM130058s && zM130058s2 && this.f123315a == c32052gv.f123315a)) {
            return false;
        }
        boolean zM130059t = m130059t();
        boolean zM130059t2 = c32052gv.m130059t();
        if (zM130059t || zM130059t2) {
            return zM130059t && zM130059t2 && this.f123321a.equals(c32052gv.f123321a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32052gv c32052gv) {
        int iM130456a;
        int iM130450a;
        int iM130453a;
        int iM130453a2;
        int iM130458a;
        int iM130458a2;
        int iM130453a3;
        int iM130453a4;
        int iM130453a5;
        int iM130459a;
        int iM130453a6;
        int iM130453a7;
        int iM130452a;
        int iM130453a8;
        int iM130453a9;
        int iM130451a;
        int iM130453a10;
        int iM130453a11;
        int iM130452a2;
        int iM130453a12;
        if (!getClass().equals(c32052gv.getClass())) {
            return getClass().getName().compareTo(c32052gv.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130032a()).compareTo(Boolean.valueOf(c32052gv.m130032a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130032a() && (iM130453a12 = C32075hr.m130453a(this.f123319a, c32052gv.f123319a)) != 0) {
            return iM130453a12;
        }
        int iCompareTo2 = Boolean.valueOf(m130036b()).compareTo(Boolean.valueOf(c32052gv.m130036b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130036b() && (iM130452a2 = C32075hr.m130452a(this.f123317a, c32052gv.f123317a)) != 0) {
            return iM130452a2;
        }
        int iCompareTo3 = Boolean.valueOf(m130039c()).compareTo(Boolean.valueOf(c32052gv.m130039c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130039c() && (iM130453a11 = C32075hr.m130453a(this.f123324b, c32052gv.f123324b)) != 0) {
            return iM130453a11;
        }
        int iCompareTo4 = Boolean.valueOf(m130042d()).compareTo(Boolean.valueOf(c32052gv.m130042d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130042d() && (iM130453a10 = C32075hr.m130453a(this.f123326c, c32052gv.f123326c)) != 0) {
            return iM130453a10;
        }
        int iCompareTo5 = Boolean.valueOf(m130044e()).compareTo(Boolean.valueOf(c32052gv.m130044e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130044e() && (iM130451a = C32075hr.m130451a(this.f123316a, c32052gv.f123316a)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m130045f()).compareTo(Boolean.valueOf(c32052gv.m130045f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130045f() && (iM130453a9 = C32075hr.m130453a(this.f123327d, c32052gv.f123327d)) != 0) {
            return iM130453a9;
        }
        int iCompareTo7 = Boolean.valueOf(m130046g()).compareTo(Boolean.valueOf(c32052gv.m130046g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130046g() && (iM130453a8 = C32075hr.m130453a(this.f123328e, c32052gv.f123328e)) != 0) {
            return iM130453a8;
        }
        int iCompareTo8 = Boolean.valueOf(m130047h()).compareTo(Boolean.valueOf(c32052gv.m130047h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130047h() && (iM130452a = C32075hr.m130452a(this.f123318a, c32052gv.f123318a)) != 0) {
            return iM130452a;
        }
        int iCompareTo9 = Boolean.valueOf(m130048i()).compareTo(Boolean.valueOf(c32052gv.m130048i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130048i() && (iM130453a7 = C32075hr.m130453a(this.f123329f, c32052gv.f123329f)) != 0) {
            return iM130453a7;
        }
        int iCompareTo10 = Boolean.valueOf(m130049j()).compareTo(Boolean.valueOf(c32052gv.m130049j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130049j() && (iM130453a6 = C32075hr.m130453a(this.f123330g, c32052gv.f123330g)) != 0) {
            return iM130453a6;
        }
        int iCompareTo11 = Boolean.valueOf(m130050k()).compareTo(Boolean.valueOf(c32052gv.m130050k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130050k() && (iM130459a = C32075hr.m130459a(this.f123323a, c32052gv.f123323a)) != 0) {
            return iM130459a;
        }
        int iCompareTo12 = Boolean.valueOf(m130051l()).compareTo(Boolean.valueOf(c32052gv.m130051l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m130051l() && (iM130453a5 = C32075hr.m130453a(this.f123331h, c32052gv.f123331h)) != 0) {
            return iM130453a5;
        }
        int iCompareTo13 = Boolean.valueOf(m130052m()).compareTo(Boolean.valueOf(c32052gv.m130052m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m130052m() && (iM130453a4 = C32075hr.m130453a(this.f123332i, c32052gv.f123332i)) != 0) {
            return iM130453a4;
        }
        int iCompareTo14 = Boolean.valueOf(m130053n()).compareTo(Boolean.valueOf(c32052gv.m130053n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m130053n() && (iM130453a3 = C32075hr.m130453a(this.f123333j, c32052gv.f123333j)) != 0) {
            return iM130453a3;
        }
        int iCompareTo15 = Boolean.valueOf(m130054o()).compareTo(Boolean.valueOf(c32052gv.m130054o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (m130054o() && (iM130458a2 = C32075hr.m130458a(this.f123322a, c32052gv.f123322a)) != 0) {
            return iM130458a2;
        }
        int iCompareTo16 = Boolean.valueOf(m130055p()).compareTo(Boolean.valueOf(c32052gv.m130055p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (m130055p() && (iM130458a = C32075hr.m130458a(this.f123325b, c32052gv.f123325b)) != 0) {
            return iM130458a;
        }
        int iCompareTo17 = Boolean.valueOf(m130056q()).compareTo(Boolean.valueOf(c32052gv.m130056q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (m130056q() && (iM130453a2 = C32075hr.m130453a(this.f123334k, c32052gv.f123334k)) != 0) {
            return iM130453a2;
        }
        int iCompareTo18 = Boolean.valueOf(m130057r()).compareTo(Boolean.valueOf(c32052gv.m130057r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (m130057r() && (iM130453a = C32075hr.m130453a(this.f123335l, c32052gv.f123335l)) != 0) {
            return iM130453a;
        }
        int iCompareTo19 = Boolean.valueOf(m130058s()).compareTo(Boolean.valueOf(c32052gv.m130058s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (m130058s() && (iM130450a = C32075hr.m130450a(this.f123315a, c32052gv.f123315a)) != 0) {
            return iM130450a;
        }
        int iCompareTo20 = Boolean.valueOf(m130059t()).compareTo(Boolean.valueOf(c32052gv.m130059t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!m130059t() || (iM130456a = C32075hr.m130456a(this.f123321a, c32052gv.f123321a)) == 0) {
            return 0;
        }
        return iM130456a;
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
                if (m130044e()) {
                    m130030a();
                    return;
                }
                throw new C32086ib("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123319a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123317a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123324b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123326c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 10) {
                        this.f123316a = abstractC32085ia.mo130474a();
                        m130031a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123327d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123328e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 12) {
                        C32066hi c32066hi = new C32066hi();
                        this.f123318a = c32066hi;
                        c32066hi.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123329f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123330g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 2) {
                        this.f123323a = abstractC32085ia.mo130496a();
                        m130035b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 11) {
                        this.f123331h = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 13:
                    if (b11 == 11) {
                        this.f123332i = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 14:
                    if (b11 == 11) {
                        this.f123333j = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 15:
                    if (b11 == 6) {
                        this.f123322a = abstractC32085ia.mo130483a();
                        m130038c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 16:
                    if (b11 == 6) {
                        this.f123325b = abstractC32085ia.mo130483a();
                        m130041d(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 17:
                case 18:
                case 19:
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
                case 20:
                    if (b11 == 11) {
                        this.f123334k = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 21:
                    if (b11 == 11) {
                        this.f123335l = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 22:
                    if (b11 == 8) {
                        this.f123315a = abstractC32085ia.mo130473a();
                        m130043e(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 23:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                        this.f123321a = new HashMap(c32083hzMo130477a.f123760a * 2);
                        for (int i11 = 0; i11 < c32083hzMo130477a.f123760a; i11++) {
                            this.f123321a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130505h();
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
    public void m130030a() throws C32086ib {
        if (this.f123324b != null) {
            if (this.f123326c != null) {
                return;
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
