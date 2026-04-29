package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32056gz implements InterfaceC32074hq<C32056gz, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123378a;

    /* renamed from: a */
    public C32051gu f123379a;

    /* renamed from: a */
    public String f123380a;

    /* renamed from: a */
    public List<String> f123382a;

    /* renamed from: b */
    public String f123384b;

    /* renamed from: c */
    public String f123386c;

    /* renamed from: d */
    public String f123387d;

    /* renamed from: e */
    public String f123388e;

    /* renamed from: a */
    private static final C32090if f123368a = new C32090if("XmPushActionCommand");

    /* renamed from: a */
    private static final C32081hx f123367a = new C32081hx("", (byte) 12, 2);

    /* renamed from: b */
    private static final C32081hx f123369b = new C32081hx("", (byte) 11, 3);

    /* renamed from: c */
    private static final C32081hx f123370c = new C32081hx("", (byte) 11, 4);

    /* renamed from: d */
    private static final C32081hx f123371d = new C32081hx("", (byte) 11, 5);

    /* renamed from: e */
    private static final C32081hx f123372e = new C32081hx("", (byte) 15, 6);

    /* renamed from: f */
    private static final C32081hx f123373f = new C32081hx("", (byte) 11, 7);

    /* renamed from: g */
    private static final C32081hx f123374g = new C32081hx("", (byte) 11, 9);

    /* renamed from: h */
    private static final C32081hx f123375h = new C32081hx("", (byte) 2, 10);

    /* renamed from: i */
    private static final C32081hx f123376i = new C32081hx("", (byte) 2, 11);

    /* renamed from: j */
    private static final C32081hx f123377j = new C32081hx("", (byte) 10, 12);

    /* renamed from: a */
    private BitSet f123381a = new BitSet(3);

    /* renamed from: a */
    public boolean f123383a = false;

    /* renamed from: b */
    public boolean f123385b = true;

    /* renamed from: a */
    public boolean m130104a() {
        return this.f123379a != null;
    }

    /* renamed from: b */
    public boolean m130108b() {
        return this.f123380a != null;
    }

    /* renamed from: c */
    public boolean m130111c() {
        return this.f123384b != null;
    }

    /* renamed from: d */
    public boolean m130113d() {
        return this.f123386c != null;
    }

    /* renamed from: e */
    public boolean m130115e() {
        return this.f123382a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32056gz)) {
            return m130105a((C32056gz) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32056gz m130099a(String str) {
        this.f123380a = str;
        return this;
    }

    /* renamed from: b */
    public C32056gz m130106b(String str) {
        this.f123384b = str;
        return this;
    }

    /* renamed from: c */
    public C32056gz m130109c(String str) {
        this.f123386c = str;
        return this;
    }

    /* renamed from: d */
    public C32056gz m130112d(String str) {
        this.f123387d = str;
        return this;
    }

    /* renamed from: e */
    public C32056gz m130114e(String str) {
        this.f123388e = str;
        return this;
    }

    /* renamed from: f */
    public boolean m130116f() {
        return this.f123387d != null;
    }

    /* renamed from: g */
    public boolean m130117g() {
        return this.f123388e != null;
    }

    /* renamed from: h */
    public boolean m130118h() {
        return this.f123381a.get(0);
    }

    /* renamed from: i */
    public boolean m130119i() {
        return this.f123381a.get(1);
    }

    /* renamed from: j */
    public boolean m130120j() {
        return this.f123381a.get(2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmPushActionCommand(");
        if (m130104a()) {
            sb2.append("target:");
            C32051gu c32051gu = this.f123379a;
            if (c32051gu == null) {
                sb2.append("null");
            } else {
                sb2.append(c32051gu);
            }
            sb2.append(", ");
        }
        sb2.append("id:");
        String str = this.f123380a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("appId:");
        String str2 = this.f123384b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("cmdName:");
        String str3 = this.f123386c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        if (m130115e()) {
            sb2.append(", ");
            sb2.append("cmdArgs:");
            List<String> list = this.f123382a;
            if (list == null) {
                sb2.append("null");
            } else {
                sb2.append(list);
            }
        }
        if (m130116f()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str4 = this.f123387d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130117g()) {
            sb2.append(", ");
            sb2.append("category:");
            String str5 = this.f123388e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130118h()) {
            sb2.append(", ");
            sb2.append("updateCache:");
            sb2.append(this.f123383a);
        }
        if (m130119i()) {
            sb2.append(", ");
            sb2.append("response2Client:");
            sb2.append(this.f123385b);
        }
        if (m130120j()) {
            sb2.append(", ");
            sb2.append("createdTs:");
            sb2.append(this.f123378a);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public String m130100a() {
        return this.f123386c;
    }

    /* renamed from: b */
    public void m130107b(boolean z11) {
        this.f123381a.set(1, z11);
    }

    /* renamed from: c */
    public void m130110c(boolean z11) {
        this.f123381a.set(2, z11);
    }

    /* renamed from: a */
    public void m130102a(String str) {
        if (this.f123382a == null) {
            this.f123382a = new ArrayList();
        }
        this.f123382a.add(str);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130101a();
        abstractC32085ia.mo130491a(f123368a);
        if (this.f123379a != null && m130104a()) {
            abstractC32085ia.mo130488a(f123367a);
            this.f123379a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123380a != null) {
            abstractC32085ia.mo130488a(f123369b);
            abstractC32085ia.mo130492a(this.f123380a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123384b != null) {
            abstractC32085ia.mo130488a(f123370c);
            abstractC32085ia.mo130492a(this.f123384b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123386c != null) {
            abstractC32085ia.mo130488a(f123371d);
            abstractC32085ia.mo130492a(this.f123386c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123382a != null && m130115e()) {
            abstractC32085ia.mo130488a(f123372e);
            abstractC32085ia.mo130489a(new C32082hy((byte) 11, this.f123382a.size()));
            Iterator<String> it = this.f123382a.iterator();
            while (it.hasNext()) {
                abstractC32085ia.mo130492a(it.next());
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        if (this.f123387d != null && m130116f()) {
            abstractC32085ia.mo130488a(f123373f);
            abstractC32085ia.mo130492a(this.f123387d);
            abstractC32085ia.mo130497b();
        }
        if (this.f123388e != null && m130117g()) {
            abstractC32085ia.mo130488a(f123374g);
            abstractC32085ia.mo130492a(this.f123388e);
            abstractC32085ia.mo130497b();
        }
        if (m130118h()) {
            abstractC32085ia.mo130488a(f123375h);
            abstractC32085ia.mo130495a(this.f123383a);
            abstractC32085ia.mo130497b();
        }
        if (m130119i()) {
            abstractC32085ia.mo130488a(f123376i);
            abstractC32085ia.mo130495a(this.f123385b);
            abstractC32085ia.mo130497b();
        }
        if (m130120j()) {
            abstractC32085ia.mo130488a(f123377j);
            abstractC32085ia.mo130487a(this.f123378a);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public void m130103a(boolean z11) {
        this.f123381a.set(0, z11);
    }

    /* renamed from: a */
    public boolean m130105a(C32056gz c32056gz) {
        if (c32056gz == null) {
            return false;
        }
        boolean zM130104a = m130104a();
        boolean zM130104a2 = c32056gz.m130104a();
        if ((zM130104a || zM130104a2) && !(zM130104a && zM130104a2 && this.f123379a.m130019a(c32056gz.f123379a))) {
            return false;
        }
        boolean zM130108b = m130108b();
        boolean zM130108b2 = c32056gz.m130108b();
        if ((zM130108b || zM130108b2) && !(zM130108b && zM130108b2 && this.f123380a.equals(c32056gz.f123380a))) {
            return false;
        }
        boolean zM130111c = m130111c();
        boolean zM130111c2 = c32056gz.m130111c();
        if ((zM130111c || zM130111c2) && !(zM130111c && zM130111c2 && this.f123384b.equals(c32056gz.f123384b))) {
            return false;
        }
        boolean zM130113d = m130113d();
        boolean zM130113d2 = c32056gz.m130113d();
        if ((zM130113d || zM130113d2) && !(zM130113d && zM130113d2 && this.f123386c.equals(c32056gz.f123386c))) {
            return false;
        }
        boolean zM130115e = m130115e();
        boolean zM130115e2 = c32056gz.m130115e();
        if ((zM130115e || zM130115e2) && !(zM130115e && zM130115e2 && this.f123382a.equals(c32056gz.f123382a))) {
            return false;
        }
        boolean zM130116f = m130116f();
        boolean zM130116f2 = c32056gz.m130116f();
        if ((zM130116f || zM130116f2) && !(zM130116f && zM130116f2 && this.f123387d.equals(c32056gz.f123387d))) {
            return false;
        }
        boolean zM130117g = m130117g();
        boolean zM130117g2 = c32056gz.m130117g();
        if ((zM130117g || zM130117g2) && !(zM130117g && zM130117g2 && this.f123388e.equals(c32056gz.f123388e))) {
            return false;
        }
        boolean zM130118h = m130118h();
        boolean zM130118h2 = c32056gz.m130118h();
        if ((zM130118h || zM130118h2) && !(zM130118h && zM130118h2 && this.f123383a == c32056gz.f123383a)) {
            return false;
        }
        boolean zM130119i = m130119i();
        boolean zM130119i2 = c32056gz.m130119i();
        if ((zM130119i || zM130119i2) && !(zM130119i && zM130119i2 && this.f123385b == c32056gz.f123385b)) {
            return false;
        }
        boolean zM130120j = m130120j();
        boolean zM130120j2 = c32056gz.m130120j();
        if (zM130120j || zM130120j2) {
            return zM130120j && zM130120j2 && this.f123378a == c32056gz.f123378a;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32056gz c32056gz) {
        int iM130451a;
        int iM130459a;
        int iM130459a2;
        int iM130453a;
        int iM130453a2;
        int iM130455a;
        int iM130453a3;
        int iM130453a4;
        int iM130453a5;
        int iM130452a;
        if (!getClass().equals(c32056gz.getClass())) {
            return getClass().getName().compareTo(c32056gz.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130104a()).compareTo(Boolean.valueOf(c32056gz.m130104a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130104a() && (iM130452a = C32075hr.m130452a(this.f123379a, c32056gz.f123379a)) != 0) {
            return iM130452a;
        }
        int iCompareTo2 = Boolean.valueOf(m130108b()).compareTo(Boolean.valueOf(c32056gz.m130108b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130108b() && (iM130453a5 = C32075hr.m130453a(this.f123380a, c32056gz.f123380a)) != 0) {
            return iM130453a5;
        }
        int iCompareTo3 = Boolean.valueOf(m130111c()).compareTo(Boolean.valueOf(c32056gz.m130111c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130111c() && (iM130453a4 = C32075hr.m130453a(this.f123384b, c32056gz.f123384b)) != 0) {
            return iM130453a4;
        }
        int iCompareTo4 = Boolean.valueOf(m130113d()).compareTo(Boolean.valueOf(c32056gz.m130113d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130113d() && (iM130453a3 = C32075hr.m130453a(this.f123386c, c32056gz.f123386c)) != 0) {
            return iM130453a3;
        }
        int iCompareTo5 = Boolean.valueOf(m130115e()).compareTo(Boolean.valueOf(c32056gz.m130115e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130115e() && (iM130455a = C32075hr.m130455a(this.f123382a, c32056gz.f123382a)) != 0) {
            return iM130455a;
        }
        int iCompareTo6 = Boolean.valueOf(m130116f()).compareTo(Boolean.valueOf(c32056gz.m130116f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130116f() && (iM130453a2 = C32075hr.m130453a(this.f123387d, c32056gz.f123387d)) != 0) {
            return iM130453a2;
        }
        int iCompareTo7 = Boolean.valueOf(m130117g()).compareTo(Boolean.valueOf(c32056gz.m130117g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130117g() && (iM130453a = C32075hr.m130453a(this.f123388e, c32056gz.f123388e)) != 0) {
            return iM130453a;
        }
        int iCompareTo8 = Boolean.valueOf(m130118h()).compareTo(Boolean.valueOf(c32056gz.m130118h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130118h() && (iM130459a2 = C32075hr.m130459a(this.f123383a, c32056gz.f123383a)) != 0) {
            return iM130459a2;
        }
        int iCompareTo9 = Boolean.valueOf(m130119i()).compareTo(Boolean.valueOf(c32056gz.m130119i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130119i() && (iM130459a = C32075hr.m130459a(this.f123385b, c32056gz.f123385b)) != 0) {
            return iM130459a;
        }
        int iCompareTo10 = Boolean.valueOf(m130120j()).compareTo(Boolean.valueOf(c32056gz.m130120j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m130120j() || (iM130451a = C32075hr.m130451a(this.f123378a, c32056gz.f123378a)) == 0) {
            return 0;
        }
        return iM130451a;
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
                m130101a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123379a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123380a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123384b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123386c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 15) {
                        C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                        this.f123382a = new ArrayList(c32082hyMo130476a.f123758a);
                        for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                            this.f123382a.add(abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130506i();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123387d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
                case 9:
                    if (b11 == 11) {
                        this.f123388e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 2) {
                        this.f123383a = abstractC32085ia.mo130496a();
                        m130103a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 2) {
                        this.f123385b = abstractC32085ia.mo130496a();
                        m130107b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 10) {
                        this.f123378a = abstractC32085ia.mo130474a();
                        m130110c(true);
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
    public void m130101a() throws C32086ib {
        if (this.f123380a != null) {
            if (this.f123384b != null) {
                if (this.f123386c != null) {
                    return;
                }
                throw new C32086ib("Required field 'cmdName' was not present! Struct: " + toString());
            }
            throw new C32086ib("Required field 'appId' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
