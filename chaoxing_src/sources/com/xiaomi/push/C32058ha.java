package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ha */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32058ha implements InterfaceC32074hq<C32058ha, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123401a;

    /* renamed from: a */
    public C32051gu f123402a;

    /* renamed from: a */
    public String f123403a;

    /* renamed from: a */
    public List<String> f123405a;

    /* renamed from: b */
    public String f123407b;

    /* renamed from: c */
    public String f123408c;

    /* renamed from: d */
    public String f123409d;

    /* renamed from: e */
    public String f123410e;

    /* renamed from: f */
    public String f123411f;

    /* renamed from: a */
    private static final C32090if f123391a = new C32090if("XmPushActionCommandResult");

    /* renamed from: a */
    private static final C32081hx f123390a = new C32081hx("", (byte) 12, 2);

    /* renamed from: b */
    private static final C32081hx f123392b = new C32081hx("", (byte) 11, 3);

    /* renamed from: c */
    private static final C32081hx f123393c = new C32081hx("", (byte) 11, 4);

    /* renamed from: d */
    private static final C32081hx f123394d = new C32081hx("", (byte) 11, 5);

    /* renamed from: e */
    private static final C32081hx f123395e = new C32081hx("", (byte) 10, 7);

    /* renamed from: f */
    private static final C32081hx f123396f = new C32081hx("", (byte) 11, 8);

    /* renamed from: g */
    private static final C32081hx f123397g = new C32081hx("", (byte) 11, 9);

    /* renamed from: h */
    private static final C32081hx f123398h = new C32081hx("", (byte) 15, 10);

    /* renamed from: i */
    private static final C32081hx f123399i = new C32081hx("", (byte) 11, 12);

    /* renamed from: j */
    private static final C32081hx f123400j = new C32081hx("", (byte) 2, 13);

    /* renamed from: a */
    private BitSet f123404a = new BitSet(2);

    /* renamed from: a */
    public boolean f123406a = true;

    /* renamed from: a */
    public boolean m130129a() {
        return this.f123402a != null;
    }

    /* renamed from: b */
    public boolean m130133b() {
        return this.f123403a != null;
    }

    /* renamed from: c */
    public boolean m130135c() {
        return this.f123407b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32058ha)) {
            return m130130a((C32058ha) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m130125a() {
        return this.f123403a;
    }

    /* renamed from: b */
    public String m130131b() {
        return this.f123408c;
    }

    /* renamed from: c */
    public String m130134c() {
        return this.f123411f;
    }

    /* renamed from: d */
    public boolean m130136d() {
        return this.f123408c != null;
    }

    /* renamed from: e */
    public boolean m130137e() {
        return this.f123404a.get(0);
    }

    /* renamed from: f */
    public boolean m130138f() {
        return this.f123409d != null;
    }

    /* renamed from: g */
    public boolean m130139g() {
        return this.f123410e != null;
    }

    /* renamed from: h */
    public boolean m130140h() {
        return this.f123405a != null;
    }

    /* renamed from: i */
    public boolean m130141i() {
        return this.f123411f != null;
    }

    /* renamed from: j */
    public boolean m130142j() {
        return this.f123404a.get(1);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmPushActionCommandResult(");
        if (m130129a()) {
            sb2.append("target:");
            C32051gu c32051gu = this.f123402a;
            if (c32051gu == null) {
                sb2.append("null");
            } else {
                sb2.append(c32051gu);
            }
            sb2.append(", ");
        }
        sb2.append("id:");
        String str = this.f123403a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str2 = this.f123407b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("cmdName:");
        String str3 = this.f123408c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("errorCode:");
        sb2.append(this.f123401a);
        if (m130138f()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str4 = this.f123409d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130139g()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str5 = this.f123410e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130140h()) {
            sb2.append(", ");
            sb2.append("cmdArgs:");
            List<String> list = this.f123405a;
            if (list == null) {
                sb2.append("null");
            } else {
                sb2.append(list);
            }
        }
        if (m130141i()) {
            sb2.append(", ");
            sb2.append("category:");
            String str6 = this.f123411f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130142j()) {
            sb2.append(", ");
            sb2.append("response2Client:");
            sb2.append(this.f123406a);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public void m130128a(boolean z11) {
        this.f123404a.set(0, z11);
    }

    /* renamed from: b */
    public void m130132b(boolean z11) {
        this.f123404a.set(1, z11);
    }

    /* renamed from: a */
    public List<String> m130126a() {
        return this.f123405a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130127a();
        abstractC32085ia.mo130491a(f123391a);
        if (this.f123402a != null && m130129a()) {
            abstractC32085ia.mo130488a(f123390a);
            this.f123402a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123403a != null) {
            abstractC32085ia.mo130488a(f123392b);
            abstractC32085ia.mo130492a(this.f123403a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123407b != null) {
            abstractC32085ia.mo130488a(f123393c);
            abstractC32085ia.mo130492a(this.f123407b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123408c != null) {
            abstractC32085ia.mo130488a(f123394d);
            abstractC32085ia.mo130492a(this.f123408c);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123395e);
        abstractC32085ia.mo130487a(this.f123401a);
        abstractC32085ia.mo130497b();
        if (this.f123409d != null && m130138f()) {
            abstractC32085ia.mo130488a(f123396f);
            abstractC32085ia.mo130492a(this.f123409d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123410e != null && m130139g()) {
            abstractC32085ia.mo130488a(f123397g);
            abstractC32085ia.mo130492a(this.f123410e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123405a != null && m130140h()) {
            abstractC32085ia.mo130488a(f123398h);
            abstractC32085ia.mo130489a(new C32082hy((byte) 11, this.f123405a.size()));
            Iterator<String> it = this.f123405a.iterator();
            while (it.hasNext()) {
                abstractC32085ia.mo130492a(it.next());
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        if (this.f123411f != null && m130141i()) {
            abstractC32085ia.mo130488a(f123399i);
            abstractC32085ia.mo130492a(this.f123411f);
            abstractC32085ia.mo130497b();
        }
        if (m130142j()) {
            abstractC32085ia.mo130488a(f123400j);
            abstractC32085ia.mo130495a(this.f123406a);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m130130a(C32058ha c32058ha) {
        if (c32058ha == null) {
            return false;
        }
        boolean zM130129a = m130129a();
        boolean zM130129a2 = c32058ha.m130129a();
        if ((zM130129a || zM130129a2) && !(zM130129a && zM130129a2 && this.f123402a.m130019a(c32058ha.f123402a))) {
            return false;
        }
        boolean zM130133b = m130133b();
        boolean zM130133b2 = c32058ha.m130133b();
        if ((zM130133b || zM130133b2) && !(zM130133b && zM130133b2 && this.f123403a.equals(c32058ha.f123403a))) {
            return false;
        }
        boolean zM130135c = m130135c();
        boolean zM130135c2 = c32058ha.m130135c();
        if ((zM130135c || zM130135c2) && !(zM130135c && zM130135c2 && this.f123407b.equals(c32058ha.f123407b))) {
            return false;
        }
        boolean zM130136d = m130136d();
        boolean zM130136d2 = c32058ha.m130136d();
        if (((zM130136d || zM130136d2) && !(zM130136d && zM130136d2 && this.f123408c.equals(c32058ha.f123408c))) || this.f123401a != c32058ha.f123401a) {
            return false;
        }
        boolean zM130138f = m130138f();
        boolean zM130138f2 = c32058ha.m130138f();
        if ((zM130138f || zM130138f2) && !(zM130138f && zM130138f2 && this.f123409d.equals(c32058ha.f123409d))) {
            return false;
        }
        boolean zM130139g = m130139g();
        boolean zM130139g2 = c32058ha.m130139g();
        if ((zM130139g || zM130139g2) && !(zM130139g && zM130139g2 && this.f123410e.equals(c32058ha.f123410e))) {
            return false;
        }
        boolean zM130140h = m130140h();
        boolean zM130140h2 = c32058ha.m130140h();
        if ((zM130140h || zM130140h2) && !(zM130140h && zM130140h2 && this.f123405a.equals(c32058ha.f123405a))) {
            return false;
        }
        boolean zM130141i = m130141i();
        boolean zM130141i2 = c32058ha.m130141i();
        if ((zM130141i || zM130141i2) && !(zM130141i && zM130141i2 && this.f123411f.equals(c32058ha.f123411f))) {
            return false;
        }
        boolean zM130142j = m130142j();
        boolean zM130142j2 = c32058ha.m130142j();
        if (zM130142j || zM130142j2) {
            return zM130142j && zM130142j2 && this.f123406a == c32058ha.f123406a;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32058ha c32058ha) {
        int iM130459a;
        int iM130453a;
        int iM130455a;
        int iM130453a2;
        int iM130453a3;
        int iM130451a;
        int iM130453a4;
        int iM130453a5;
        int iM130453a6;
        int iM130452a;
        if (!getClass().equals(c32058ha.getClass())) {
            return getClass().getName().compareTo(c32058ha.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130129a()).compareTo(Boolean.valueOf(c32058ha.m130129a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130129a() && (iM130452a = C32075hr.m130452a(this.f123402a, c32058ha.f123402a)) != 0) {
            return iM130452a;
        }
        int iCompareTo2 = Boolean.valueOf(m130133b()).compareTo(Boolean.valueOf(c32058ha.m130133b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130133b() && (iM130453a6 = C32075hr.m130453a(this.f123403a, c32058ha.f123403a)) != 0) {
            return iM130453a6;
        }
        int iCompareTo3 = Boolean.valueOf(m130135c()).compareTo(Boolean.valueOf(c32058ha.m130135c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130135c() && (iM130453a5 = C32075hr.m130453a(this.f123407b, c32058ha.f123407b)) != 0) {
            return iM130453a5;
        }
        int iCompareTo4 = Boolean.valueOf(m130136d()).compareTo(Boolean.valueOf(c32058ha.m130136d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130136d() && (iM130453a4 = C32075hr.m130453a(this.f123408c, c32058ha.f123408c)) != 0) {
            return iM130453a4;
        }
        int iCompareTo5 = Boolean.valueOf(m130137e()).compareTo(Boolean.valueOf(c32058ha.m130137e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130137e() && (iM130451a = C32075hr.m130451a(this.f123401a, c32058ha.f123401a)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m130138f()).compareTo(Boolean.valueOf(c32058ha.m130138f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130138f() && (iM130453a3 = C32075hr.m130453a(this.f123409d, c32058ha.f123409d)) != 0) {
            return iM130453a3;
        }
        int iCompareTo7 = Boolean.valueOf(m130139g()).compareTo(Boolean.valueOf(c32058ha.m130139g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130139g() && (iM130453a2 = C32075hr.m130453a(this.f123410e, c32058ha.f123410e)) != 0) {
            return iM130453a2;
        }
        int iCompareTo8 = Boolean.valueOf(m130140h()).compareTo(Boolean.valueOf(c32058ha.m130140h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130140h() && (iM130455a = C32075hr.m130455a(this.f123405a, c32058ha.f123405a)) != 0) {
            return iM130455a;
        }
        int iCompareTo9 = Boolean.valueOf(m130141i()).compareTo(Boolean.valueOf(c32058ha.m130141i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130141i() && (iM130453a = C32075hr.m130453a(this.f123411f, c32058ha.f123411f)) != 0) {
            return iM130453a;
        }
        int iCompareTo10 = Boolean.valueOf(m130142j()).compareTo(Boolean.valueOf(c32058ha.m130142j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m130142j() || (iM130459a = C32075hr.m130459a(this.f123406a, c32058ha.f123406a)) == 0) {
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
                if (m130137e()) {
                    m130127a();
                    return;
                }
                throw new C32086ib("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c32081hxMo130475a.f123756a) {
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123402a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123403a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123407b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123408c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                case 11:
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
                case 7:
                    if (b11 == 10) {
                        this.f123401a = abstractC32085ia.mo130474a();
                        m130128a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123409d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f123410e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 15) {
                        C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                        this.f123405a = new ArrayList(c32082hyMo130476a.f123758a);
                        for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                            this.f123405a.add(abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130506i();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 11) {
                        this.f123411f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 13:
                    if (b11 == 2) {
                        this.f123406a = abstractC32085ia.mo130496a();
                        m130132b(true);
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
    public void m130127a() throws C32086ib {
        if (this.f123403a != null) {
            if (this.f123407b != null) {
                if (this.f123408c != null) {
                    return;
                }
                throw new C32086ib("Required field 'cmdName' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
