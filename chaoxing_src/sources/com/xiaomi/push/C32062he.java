package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.he */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32062he implements InterfaceC32074hq<C32062he, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123452a;

    /* renamed from: a */
    public C32051gu f123453a;

    /* renamed from: a */
    public String f123454a;

    /* renamed from: a */
    public ByteBuffer f123455a;

    /* renamed from: a */
    private BitSet f123456a;

    /* renamed from: a */
    public Map<String, String> f123457a;

    /* renamed from: a */
    public boolean f123458a;

    /* renamed from: b */
    public String f123459b;

    /* renamed from: b */
    public boolean f123460b;

    /* renamed from: c */
    public String f123461c;

    /* renamed from: d */
    public String f123462d;

    /* renamed from: e */
    public String f123463e;

    /* renamed from: f */
    public String f123464f;

    /* renamed from: g */
    public String f123465g;

    /* renamed from: h */
    public String f123466h;

    /* renamed from: i */
    public String f123467i;

    /* renamed from: a */
    private static final C32090if f123437a = new C32090if("XmPushActionNotification");

    /* renamed from: a */
    private static final C32081hx f123436a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123438b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123439c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123440d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123441e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123442f = new C32081hx("", (byte) 2, 6);

    /* renamed from: g */
    private static final C32081hx f123443g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123444h = new C32081hx("", (byte) 13, 8);

    /* renamed from: i */
    private static final C32081hx f123445i = new C32081hx("", (byte) 11, 9);

    /* renamed from: j */
    private static final C32081hx f123446j = new C32081hx("", (byte) 11, 10);

    /* renamed from: k */
    private static final C32081hx f123447k = new C32081hx("", (byte) 11, 12);

    /* renamed from: l */
    private static final C32081hx f123448l = new C32081hx("", (byte) 11, 13);

    /* renamed from: m */
    private static final C32081hx f123449m = new C32081hx("", (byte) 11, 14);

    /* renamed from: n */
    private static final C32081hx f123450n = new C32081hx("", (byte) 10, 15);

    /* renamed from: o */
    private static final C32081hx f123451o = new C32081hx("", (byte) 2, 20);

    public C32062he() {
        this.f123456a = new BitSet(3);
        this.f123458a = true;
        this.f123460b = false;
    }

    /* renamed from: a */
    public boolean m130192a() {
        return this.f123454a != null;
    }

    /* renamed from: b */
    public boolean m130198b() {
        return this.f123453a != null;
    }

    /* renamed from: c */
    public boolean m130202c() {
        return this.f123459b != null;
    }

    /* renamed from: d */
    public boolean m130205d() {
        return this.f123461c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32062he)) {
            return m130193a((C32062he) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32051gu m130181a() {
        return this.f123453a;
    }

    /* renamed from: b */
    public String m130196b() {
        return this.f123461c;
    }

    /* renamed from: c */
    public String m130200c() {
        return this.f123462d;
    }

    /* renamed from: d */
    public String m130204d() {
        return this.f123464f;
    }

    /* renamed from: e */
    public boolean m130206e() {
        return this.f123462d != null;
    }

    /* renamed from: f */
    public boolean m130207f() {
        return this.f123456a.get(0);
    }

    /* renamed from: g */
    public boolean m130208g() {
        return this.f123463e != null;
    }

    /* renamed from: h */
    public boolean m130209h() {
        return this.f123457a != null;
    }

    /* renamed from: i */
    public boolean m130210i() {
        return this.f123464f != null;
    }

    /* renamed from: j */
    public boolean m130211j() {
        return this.f123465g != null;
    }

    /* renamed from: k */
    public boolean m130212k() {
        return this.f123466h != null;
    }

    /* renamed from: l */
    public boolean m130213l() {
        return this.f123467i != null;
    }

    /* renamed from: m */
    public boolean m130214m() {
        return this.f123455a != null;
    }

    /* renamed from: n */
    public boolean m130215n() {
        return this.f123456a.get(1);
    }

    /* renamed from: o */
    public boolean m130216o() {
        return this.f123456a.get(2);
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionNotification(");
        boolean z12 = false;
        if (m130192a()) {
            sb2.append("debug:");
            String str = this.f123454a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130198b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123453a;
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
        String str2 = this.f123459b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        if (m130205d()) {
            sb2.append(", ");
            sb2.append("appId:");
            String str3 = this.f123461c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m130206e()) {
            sb2.append(", ");
            sb2.append("type:");
            String str4 = this.f123462d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        sb2.append(", ");
        sb2.append("requireAck:");
        sb2.append(this.f123458a);
        if (m130208g()) {
            sb2.append(", ");
            sb2.append("payload:");
            String str5 = this.f123463e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130209h()) {
            sb2.append(", ");
            sb2.append("extra:");
            Map<String, String> map = this.f123457a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        }
        if (m130210i()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123464f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130211j()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123465g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        if (m130212k()) {
            sb2.append(", ");
            sb2.append("regId:");
            String str8 = this.f123466h;
            if (str8 == null) {
                sb2.append("null");
            } else {
                sb2.append(str8);
            }
        }
        if (m130213l()) {
            sb2.append(", ");
            sb2.append("aliasName:");
            String str9 = this.f123467i;
            if (str9 == null) {
                sb2.append("null");
            } else {
                sb2.append(str9);
            }
        }
        if (m130214m()) {
            sb2.append(", ");
            sb2.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f123455a;
            if (byteBuffer == null) {
                sb2.append("null");
            } else {
                C32075hr.m130463a(byteBuffer, sb2);
            }
        }
        if (m130215n()) {
            sb2.append(", ");
            sb2.append("createdTs:");
            sb2.append(this.f123452a);
        }
        if (m130216o()) {
            sb2.append(", ");
            sb2.append("alreadyLogClickInXmq:");
            sb2.append(this.f123460b);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public String m130187a() {
        return this.f123459b;
    }

    /* renamed from: b */
    public C32062he m130195b(String str) {
        this.f123461c = str;
        return this;
    }

    /* renamed from: c */
    public C32062he m130199c(String str) {
        this.f123462d = str;
        return this;
    }

    /* renamed from: d */
    public C32062he m130203d(String str) {
        this.f123464f = str;
        return this;
    }

    /* renamed from: a */
    public C32062he m130182a(String str) {
        this.f123459b = str;
        return this;
    }

    /* renamed from: b */
    public void m130197b(boolean z11) {
        this.f123456a.set(1, z11);
    }

    /* renamed from: c */
    public void m130201c(boolean z11) {
        this.f123456a.set(2, z11);
    }

    public C32062he(String str, boolean z11) {
        this();
        this.f123459b = str;
        this.f123458a = z11;
        m130191a(true);
    }

    /* renamed from: a */
    public C32062he m130185a(boolean z11) {
        this.f123458a = z11;
        m130191a(true);
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130189a();
        abstractC32085ia.mo130491a(f123437a);
        if (this.f123454a != null && m130192a()) {
            abstractC32085ia.mo130488a(f123436a);
            abstractC32085ia.mo130492a(this.f123454a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123453a != null && m130198b()) {
            abstractC32085ia.mo130488a(f123438b);
            this.f123453a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123459b != null) {
            abstractC32085ia.mo130488a(f123439c);
            abstractC32085ia.mo130492a(this.f123459b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123461c != null && m130205d()) {
            abstractC32085ia.mo130488a(f123440d);
            abstractC32085ia.mo130492a(this.f123461c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123462d != null && m130206e()) {
            abstractC32085ia.mo130488a(f123441e);
            abstractC32085ia.mo130492a(this.f123462d);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123442f);
        abstractC32085ia.mo130495a(this.f123458a);
        abstractC32085ia.mo130497b();
        if (this.f123463e != null && m130208g()) {
            abstractC32085ia.mo130488a(f123443g);
            abstractC32085ia.mo130492a(this.f123463e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123457a != null && m130209h()) {
            abstractC32085ia.mo130488a(f123444h);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123457a.size()));
            for (Map.Entry<String, String> entry : this.f123457a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (this.f123464f != null && m130210i()) {
            abstractC32085ia.mo130488a(f123445i);
            abstractC32085ia.mo130492a(this.f123464f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123465g != null && m130211j()) {
            abstractC32085ia.mo130488a(f123446j);
            abstractC32085ia.mo130492a(this.f123465g);
            abstractC32085ia.mo130497b();
        }
        if (this.f123466h != null && m130212k()) {
            abstractC32085ia.mo130488a(f123447k);
            abstractC32085ia.mo130492a(this.f123466h);
            abstractC32085ia.mo130497b();
        }
        if (this.f123467i != null && m130213l()) {
            abstractC32085ia.mo130488a(f123448l);
            abstractC32085ia.mo130492a(this.f123467i);
            abstractC32085ia.mo130497b();
        }
        if (this.f123455a != null && m130214m()) {
            abstractC32085ia.mo130488a(f123449m);
            abstractC32085ia.mo130493a(this.f123455a);
            abstractC32085ia.mo130497b();
        }
        if (m130215n()) {
            abstractC32085ia.mo130488a(f123450n);
            abstractC32085ia.mo130487a(this.f123452a);
            abstractC32085ia.mo130497b();
        }
        if (m130216o()) {
            abstractC32085ia.mo130488a(f123451o);
            abstractC32085ia.mo130495a(this.f123460b);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public void m130191a(boolean z11) {
        this.f123456a.set(0, z11);
    }

    /* renamed from: a */
    public void m130190a(String str, String str2) {
        if (this.f123457a == null) {
            this.f123457a = new HashMap();
        }
        this.f123457a.put(str, str2);
    }

    /* renamed from: a */
    public Map<String, String> m130188a() {
        return this.f123457a;
    }

    /* renamed from: a */
    public C32062he m130184a(Map<String, String> map) {
        this.f123457a = map;
        return this;
    }

    /* renamed from: a */
    public byte[] m130194a() {
        m130183a(C32075hr.m130462a(this.f123455a));
        return this.f123455a.array();
    }

    /* renamed from: a */
    public C32062he m130186a(byte[] bArr) {
        m130183a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public C32062he m130183a(ByteBuffer byteBuffer) {
        this.f123455a = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public boolean m130193a(C32062he c32062he) {
        if (c32062he == null) {
            return false;
        }
        boolean zM130192a = m130192a();
        boolean zM130192a2 = c32062he.m130192a();
        if ((zM130192a || zM130192a2) && !(zM130192a && zM130192a2 && this.f123454a.equals(c32062he.f123454a))) {
            return false;
        }
        boolean zM130198b = m130198b();
        boolean zM130198b2 = c32062he.m130198b();
        if ((zM130198b || zM130198b2) && !(zM130198b && zM130198b2 && this.f123453a.m130019a(c32062he.f123453a))) {
            return false;
        }
        boolean zM130202c = m130202c();
        boolean zM130202c2 = c32062he.m130202c();
        if ((zM130202c || zM130202c2) && !(zM130202c && zM130202c2 && this.f123459b.equals(c32062he.f123459b))) {
            return false;
        }
        boolean zM130205d = m130205d();
        boolean zM130205d2 = c32062he.m130205d();
        if ((zM130205d || zM130205d2) && !(zM130205d && zM130205d2 && this.f123461c.equals(c32062he.f123461c))) {
            return false;
        }
        boolean zM130206e = m130206e();
        boolean zM130206e2 = c32062he.m130206e();
        if (((zM130206e || zM130206e2) && !(zM130206e && zM130206e2 && this.f123462d.equals(c32062he.f123462d))) || this.f123458a != c32062he.f123458a) {
            return false;
        }
        boolean zM130208g = m130208g();
        boolean zM130208g2 = c32062he.m130208g();
        if ((zM130208g || zM130208g2) && !(zM130208g && zM130208g2 && this.f123463e.equals(c32062he.f123463e))) {
            return false;
        }
        boolean zM130209h = m130209h();
        boolean zM130209h2 = c32062he.m130209h();
        if ((zM130209h || zM130209h2) && !(zM130209h && zM130209h2 && this.f123457a.equals(c32062he.f123457a))) {
            return false;
        }
        boolean zM130210i = m130210i();
        boolean zM130210i2 = c32062he.m130210i();
        if ((zM130210i || zM130210i2) && !(zM130210i && zM130210i2 && this.f123464f.equals(c32062he.f123464f))) {
            return false;
        }
        boolean zM130211j = m130211j();
        boolean zM130211j2 = c32062he.m130211j();
        if ((zM130211j || zM130211j2) && !(zM130211j && zM130211j2 && this.f123465g.equals(c32062he.f123465g))) {
            return false;
        }
        boolean zM130212k = m130212k();
        boolean zM130212k2 = c32062he.m130212k();
        if ((zM130212k || zM130212k2) && !(zM130212k && zM130212k2 && this.f123466h.equals(c32062he.f123466h))) {
            return false;
        }
        boolean zM130213l = m130213l();
        boolean zM130213l2 = c32062he.m130213l();
        if ((zM130213l || zM130213l2) && !(zM130213l && zM130213l2 && this.f123467i.equals(c32062he.f123467i))) {
            return false;
        }
        boolean zM130214m = m130214m();
        boolean zM130214m2 = c32062he.m130214m();
        if ((zM130214m || zM130214m2) && !(zM130214m && zM130214m2 && this.f123455a.equals(c32062he.f123455a))) {
            return false;
        }
        boolean zM130215n = m130215n();
        boolean zM130215n2 = c32062he.m130215n();
        if ((zM130215n || zM130215n2) && !(zM130215n && zM130215n2 && this.f123452a == c32062he.f123452a)) {
            return false;
        }
        boolean zM130216o = m130216o();
        boolean zM130216o2 = c32062he.m130216o();
        if (zM130216o || zM130216o2) {
            return zM130216o && zM130216o2 && this.f123460b == c32062he.f123460b;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32062he c32062he) {
        int iM130459a;
        int iM130451a;
        int iM130452a;
        int iM130453a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130456a;
        int iM130453a5;
        int iM130459a2;
        int iM130453a6;
        int iM130453a7;
        int iM130453a8;
        int iM130452a2;
        int iM130453a9;
        if (!getClass().equals(c32062he.getClass())) {
            return getClass().getName().compareTo(c32062he.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130192a()).compareTo(Boolean.valueOf(c32062he.m130192a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130192a() && (iM130453a9 = C32075hr.m130453a(this.f123454a, c32062he.f123454a)) != 0) {
            return iM130453a9;
        }
        int iCompareTo2 = Boolean.valueOf(m130198b()).compareTo(Boolean.valueOf(c32062he.m130198b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130198b() && (iM130452a2 = C32075hr.m130452a(this.f123453a, c32062he.f123453a)) != 0) {
            return iM130452a2;
        }
        int iCompareTo3 = Boolean.valueOf(m130202c()).compareTo(Boolean.valueOf(c32062he.m130202c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130202c() && (iM130453a8 = C32075hr.m130453a(this.f123459b, c32062he.f123459b)) != 0) {
            return iM130453a8;
        }
        int iCompareTo4 = Boolean.valueOf(m130205d()).compareTo(Boolean.valueOf(c32062he.m130205d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130205d() && (iM130453a7 = C32075hr.m130453a(this.f123461c, c32062he.f123461c)) != 0) {
            return iM130453a7;
        }
        int iCompareTo5 = Boolean.valueOf(m130206e()).compareTo(Boolean.valueOf(c32062he.m130206e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130206e() && (iM130453a6 = C32075hr.m130453a(this.f123462d, c32062he.f123462d)) != 0) {
            return iM130453a6;
        }
        int iCompareTo6 = Boolean.valueOf(m130207f()).compareTo(Boolean.valueOf(c32062he.m130207f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130207f() && (iM130459a2 = C32075hr.m130459a(this.f123458a, c32062he.f123458a)) != 0) {
            return iM130459a2;
        }
        int iCompareTo7 = Boolean.valueOf(m130208g()).compareTo(Boolean.valueOf(c32062he.m130208g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130208g() && (iM130453a5 = C32075hr.m130453a(this.f123463e, c32062he.f123463e)) != 0) {
            return iM130453a5;
        }
        int iCompareTo8 = Boolean.valueOf(m130209h()).compareTo(Boolean.valueOf(c32062he.m130209h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130209h() && (iM130456a = C32075hr.m130456a(this.f123457a, c32062he.f123457a)) != 0) {
            return iM130456a;
        }
        int iCompareTo9 = Boolean.valueOf(m130210i()).compareTo(Boolean.valueOf(c32062he.m130210i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130210i() && (iM130453a4 = C32075hr.m130453a(this.f123464f, c32062he.f123464f)) != 0) {
            return iM130453a4;
        }
        int iCompareTo10 = Boolean.valueOf(m130211j()).compareTo(Boolean.valueOf(c32062he.m130211j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130211j() && (iM130453a3 = C32075hr.m130453a(this.f123465g, c32062he.f123465g)) != 0) {
            return iM130453a3;
        }
        int iCompareTo11 = Boolean.valueOf(m130212k()).compareTo(Boolean.valueOf(c32062he.m130212k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130212k() && (iM130453a2 = C32075hr.m130453a(this.f123466h, c32062he.f123466h)) != 0) {
            return iM130453a2;
        }
        int iCompareTo12 = Boolean.valueOf(m130213l()).compareTo(Boolean.valueOf(c32062he.m130213l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m130213l() && (iM130453a = C32075hr.m130453a(this.f123467i, c32062he.f123467i)) != 0) {
            return iM130453a;
        }
        int iCompareTo13 = Boolean.valueOf(m130214m()).compareTo(Boolean.valueOf(c32062he.m130214m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m130214m() && (iM130452a = C32075hr.m130452a(this.f123455a, c32062he.f123455a)) != 0) {
            return iM130452a;
        }
        int iCompareTo14 = Boolean.valueOf(m130215n()).compareTo(Boolean.valueOf(c32062he.m130215n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m130215n() && (iM130451a = C32075hr.m130451a(this.f123452a, c32062he.f123452a)) != 0) {
            return iM130451a;
        }
        int iCompareTo15 = Boolean.valueOf(m130216o()).compareTo(Boolean.valueOf(c32062he.m130216o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!m130216o() || (iM130459a = C32075hr.m130459a(this.f123460b, c32062he.f123460b)) == 0) {
            return 0;
        }
        return iM130459a;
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
                if (m130207f()) {
                    m130189a();
                    return;
                }
                throw new C32086ib("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123454a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123453a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123459b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123461c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123462d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 2) {
                        this.f123458a = abstractC32085ia.mo130496a();
                        m130191a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123463e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                        this.f123457a = new HashMap(c32083hzMo130477a.f123760a * 2);
                        for (int i11 = 0; i11 < c32083hzMo130477a.f123760a; i11++) {
                            this.f123457a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123464f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123465g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                case 16:
                case 17:
                case 18:
                case 19:
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
                case 12:
                    if (b11 == 11) {
                        this.f123466h = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 13:
                    if (b11 == 11) {
                        this.f123467i = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 14:
                    if (b11 == 11) {
                        this.f123455a = abstractC32085ia.mo130482a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 15:
                    if (b11 == 10) {
                        this.f123452a = abstractC32085ia.mo130474a();
                        m130197b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 20:
                    if (b11 == 2) {
                        this.f123460b = abstractC32085ia.mo130496a();
                        m130201c(true);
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
    public void m130189a() throws C32086ib {
        if (this.f123459b != null) {
            return;
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
