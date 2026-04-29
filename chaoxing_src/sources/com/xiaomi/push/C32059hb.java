package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32059hb implements InterfaceC32074hq<C32059hb, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public EnumC32036gf f123421a;

    /* renamed from: a */
    public C32049gs f123422a;

    /* renamed from: a */
    public C32051gu f123423a;

    /* renamed from: a */
    public String f123424a;

    /* renamed from: a */
    public ByteBuffer f123425a;

    /* renamed from: b */
    public String f123428b;

    /* renamed from: a */
    private static final C32090if f123413a = new C32090if("XmPushActionContainer");

    /* renamed from: a */
    private static final C32081hx f123412a = new C32081hx("", (byte) 8, 1);

    /* renamed from: b */
    private static final C32081hx f123414b = new C32081hx("", (byte) 2, 2);

    /* renamed from: c */
    private static final C32081hx f123415c = new C32081hx("", (byte) 2, 3);

    /* renamed from: d */
    private static final C32081hx f123416d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123417e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123418f = new C32081hx("", (byte) 11, 6);

    /* renamed from: g */
    private static final C32081hx f123419g = new C32081hx("", (byte) 12, 7);

    /* renamed from: h */
    private static final C32081hx f123420h = new C32081hx("", (byte) 12, 8);

    /* renamed from: a */
    private BitSet f123426a = new BitSet(2);

    /* renamed from: a */
    public boolean f123427a = true;

    /* renamed from: b */
    public boolean f123429b = true;

    /* renamed from: a */
    public EnumC32036gf m130144a() {
        return this.f123421a;
    }

    /* renamed from: b */
    public boolean m130162b() {
        return this.f123427a;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32059hb)) {
            return m130156a((C32059hb) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32059hb m130146a(EnumC32036gf enumC32036gf) {
        this.f123421a = enumC32036gf;
        return this;
    }

    /* renamed from: b */
    public C32059hb m130159b(boolean z11) {
        this.f123429b = z11;
        m130161b(true);
        return this;
    }

    /* renamed from: c */
    public boolean m130163c() {
        return this.f123426a.get(0);
    }

    /* renamed from: d */
    public boolean m130164d() {
        return this.f123426a.get(1);
    }

    /* renamed from: e */
    public boolean m130165e() {
        return this.f123425a != null;
    }

    /* renamed from: f */
    public boolean m130166f() {
        return this.f123424a != null;
    }

    /* renamed from: g */
    public boolean m130167g() {
        return this.f123428b != null;
    }

    /* renamed from: h */
    public boolean m130168h() {
        return this.f123423a != null;
    }

    /* renamed from: i */
    public boolean m130169i() {
        return this.f123422a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmPushActionContainer(");
        sb2.append("action:");
        EnumC32036gf enumC32036gf = this.f123421a;
        if (enumC32036gf == null) {
            sb2.append("null");
        } else {
            sb2.append(enumC32036gf);
        }
        sb2.append(", ");
        sb2.append("encryptAction:");
        sb2.append(this.f123427a);
        sb2.append(", ");
        sb2.append("isRequest:");
        sb2.append(this.f123429b);
        if (m130166f()) {
            sb2.append(", ");
            sb2.append("appid:");
            String str = this.f123424a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
        }
        if (m130167g()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str2 = this.f123428b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        sb2.append(", ");
        sb2.append("target:");
        C32051gu c32051gu = this.f123423a;
        if (c32051gu == null) {
            sb2.append("null");
        } else {
            sb2.append(c32051gu);
        }
        if (m130169i()) {
            sb2.append(", ");
            sb2.append("metaInfo:");
            C32049gs c32049gs = this.f123422a;
            if (c32049gs == null) {
                sb2.append("null");
            } else {
                sb2.append(c32049gs);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m130155a() {
        return this.f123421a != null;
    }

    /* renamed from: a */
    public C32059hb m130151a(boolean z11) {
        this.f123427a = z11;
        m130154a(true);
        return this;
    }

    /* renamed from: b */
    public void m130161b(boolean z11) {
        this.f123426a.set(1, z11);
    }

    /* renamed from: b */
    public String m130160b() {
        return this.f123428b;
    }

    /* renamed from: a */
    public void m130154a(boolean z11) {
        this.f123426a.set(0, z11);
    }

    /* renamed from: b */
    public C32059hb m130158b(String str) {
        this.f123428b = str;
        return this;
    }

    /* renamed from: a */
    public byte[] m130157a() {
        m130150a(C32075hr.m130462a(this.f123425a));
        return this.f123425a.array();
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130153a();
        abstractC32085ia.mo130491a(f123413a);
        if (this.f123421a != null) {
            abstractC32085ia.mo130488a(f123412a);
            abstractC32085ia.mo130486a(this.f123421a.m129849a());
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123414b);
        abstractC32085ia.mo130495a(this.f123427a);
        abstractC32085ia.mo130497b();
        abstractC32085ia.mo130488a(f123415c);
        abstractC32085ia.mo130495a(this.f123429b);
        abstractC32085ia.mo130497b();
        if (this.f123425a != null) {
            abstractC32085ia.mo130488a(f123416d);
            abstractC32085ia.mo130493a(this.f123425a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123424a != null && m130166f()) {
            abstractC32085ia.mo130488a(f123417e);
            abstractC32085ia.mo130492a(this.f123424a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123428b != null && m130167g()) {
            abstractC32085ia.mo130488a(f123418f);
            abstractC32085ia.mo130492a(this.f123428b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123423a != null) {
            abstractC32085ia.mo130488a(f123419g);
            this.f123423a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123422a != null && m130169i()) {
            abstractC32085ia.mo130488a(f123420h);
            this.f123422a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public C32059hb m130150a(ByteBuffer byteBuffer) {
        this.f123425a = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public String m130152a() {
        return this.f123424a;
    }

    /* renamed from: a */
    public C32059hb m130149a(String str) {
        this.f123424a = str;
        return this;
    }

    /* renamed from: a */
    public C32059hb m130148a(C32051gu c32051gu) {
        this.f123423a = c32051gu;
        return this;
    }

    /* renamed from: a */
    public C32049gs m130145a() {
        return this.f123422a;
    }

    /* renamed from: a */
    public C32059hb m130147a(C32049gs c32049gs) {
        this.f123422a = c32049gs;
        return this;
    }

    /* renamed from: a */
    public boolean m130156a(C32059hb c32059hb) {
        if (c32059hb == null) {
            return false;
        }
        boolean zM130155a = m130155a();
        boolean zM130155a2 = c32059hb.m130155a();
        if (((zM130155a || zM130155a2) && (!zM130155a || !zM130155a2 || !this.f123421a.equals(c32059hb.f123421a))) || this.f123427a != c32059hb.f123427a || this.f123429b != c32059hb.f123429b) {
            return false;
        }
        boolean zM130165e = m130165e();
        boolean zM130165e2 = c32059hb.m130165e();
        if ((zM130165e || zM130165e2) && !(zM130165e && zM130165e2 && this.f123425a.equals(c32059hb.f123425a))) {
            return false;
        }
        boolean zM130166f = m130166f();
        boolean zM130166f2 = c32059hb.m130166f();
        if ((zM130166f || zM130166f2) && !(zM130166f && zM130166f2 && this.f123424a.equals(c32059hb.f123424a))) {
            return false;
        }
        boolean zM130167g = m130167g();
        boolean zM130167g2 = c32059hb.m130167g();
        if ((zM130167g || zM130167g2) && !(zM130167g && zM130167g2 && this.f123428b.equals(c32059hb.f123428b))) {
            return false;
        }
        boolean zM130168h = m130168h();
        boolean zM130168h2 = c32059hb.m130168h();
        if ((zM130168h || zM130168h2) && !(zM130168h && zM130168h2 && this.f123423a.m130019a(c32059hb.f123423a))) {
            return false;
        }
        boolean zM130169i = m130169i();
        boolean zM130169i2 = c32059hb.m130169i();
        if (zM130169i || zM130169i2) {
            return zM130169i && zM130169i2 && this.f123422a.m129983a(c32059hb.f123422a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32059hb c32059hb) {
        int iM130452a;
        int iM130452a2;
        int iM130453a;
        int iM130453a2;
        int iM130452a3;
        int iM130459a;
        int iM130459a2;
        int iM130452a4;
        if (!getClass().equals(c32059hb.getClass())) {
            return getClass().getName().compareTo(c32059hb.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130155a()).compareTo(Boolean.valueOf(c32059hb.m130155a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130155a() && (iM130452a4 = C32075hr.m130452a(this.f123421a, c32059hb.f123421a)) != 0) {
            return iM130452a4;
        }
        int iCompareTo2 = Boolean.valueOf(m130163c()).compareTo(Boolean.valueOf(c32059hb.m130163c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130163c() && (iM130459a2 = C32075hr.m130459a(this.f123427a, c32059hb.f123427a)) != 0) {
            return iM130459a2;
        }
        int iCompareTo3 = Boolean.valueOf(m130164d()).compareTo(Boolean.valueOf(c32059hb.m130164d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130164d() && (iM130459a = C32075hr.m130459a(this.f123429b, c32059hb.f123429b)) != 0) {
            return iM130459a;
        }
        int iCompareTo4 = Boolean.valueOf(m130165e()).compareTo(Boolean.valueOf(c32059hb.m130165e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130165e() && (iM130452a3 = C32075hr.m130452a(this.f123425a, c32059hb.f123425a)) != 0) {
            return iM130452a3;
        }
        int iCompareTo5 = Boolean.valueOf(m130166f()).compareTo(Boolean.valueOf(c32059hb.m130166f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130166f() && (iM130453a2 = C32075hr.m130453a(this.f123424a, c32059hb.f123424a)) != 0) {
            return iM130453a2;
        }
        int iCompareTo6 = Boolean.valueOf(m130167g()).compareTo(Boolean.valueOf(c32059hb.m130167g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130167g() && (iM130453a = C32075hr.m130453a(this.f123428b, c32059hb.f123428b)) != 0) {
            return iM130453a;
        }
        int iCompareTo7 = Boolean.valueOf(m130168h()).compareTo(Boolean.valueOf(c32059hb.m130168h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130168h() && (iM130452a2 = C32075hr.m130452a(this.f123423a, c32059hb.f123423a)) != 0) {
            return iM130452a2;
        }
        int iCompareTo8 = Boolean.valueOf(m130169i()).compareTo(Boolean.valueOf(c32059hb.m130169i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!m130169i() || (iM130452a = C32075hr.m130452a(this.f123422a, c32059hb.f123422a)) == 0) {
            return 0;
        }
        return iM130452a;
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
                if (m130163c()) {
                    if (m130164d()) {
                        m130153a();
                        return;
                    }
                    throw new C32086ib("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                }
                throw new C32086ib("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 8) {
                        this.f123421a = EnumC32036gf.m129848a(abstractC32085ia.mo130473a());
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 2) {
                        this.f123427a = abstractC32085ia.mo130496a();
                        m130154a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 2) {
                        this.f123429b = abstractC32085ia.mo130496a();
                        m130161b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123425a = abstractC32085ia.mo130482a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123424a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 11) {
                        this.f123428b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123423a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 12) {
                        C32049gs c32049gs = new C32049gs();
                        this.f123422a = c32049gs;
                        c32049gs.mo129487a(abstractC32085ia);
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
    public void m130153a() throws C32086ib {
        if (this.f123421a != null) {
            if (this.f123425a != null) {
                if (this.f123423a != null) {
                    return;
                }
                throw new C32086ib("Required field 'target' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'pushAction' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'action' was not present! Struct: " + toString());
    }
}
