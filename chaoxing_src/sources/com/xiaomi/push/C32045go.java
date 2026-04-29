package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.go */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32045go implements InterfaceC32074hq<C32045go, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123126a;

    /* renamed from: a */
    public EnumC32042gl f123127a;

    /* renamed from: a */
    private BitSet f123128a = new BitSet(1);

    /* renamed from: a */
    public List<C32047gq> f123129a;

    /* renamed from: a */
    private static final C32090if f123123a = new C32090if("NormalConfig");

    /* renamed from: a */
    private static final C32081hx f123122a = new C32081hx("", (byte) 8, 1);

    /* renamed from: b */
    private static final C32081hx f123124b = new C32081hx("", (byte) 15, 2);

    /* renamed from: c */
    private static final C32081hx f123125c = new C32081hx("", (byte) 8, 3);

    /* renamed from: a */
    public int m129910a() {
        return this.f123126a;
    }

    /* renamed from: b */
    public boolean m129917b() {
        return this.f123129a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32045go)) {
            return m129916a((C32045go) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public boolean m129915a() {
        return this.f123128a.get(0);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129913a();
        abstractC32085ia.mo130491a(f123123a);
        abstractC32085ia.mo130488a(f123122a);
        abstractC32085ia.mo130486a(this.f123126a);
        abstractC32085ia.mo130497b();
        if (this.f123129a != null) {
            abstractC32085ia.mo130488a(f123124b);
            abstractC32085ia.mo130489a(new C32082hy((byte) 12, this.f123129a.size()));
            Iterator<C32047gq> it = this.f123129a.iterator();
            while (it.hasNext()) {
                it.next().mo129493b(abstractC32085ia);
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        if (this.f123127a != null && m129918c()) {
            abstractC32085ia.mo130488a(f123125c);
            abstractC32085ia.mo130486a(this.f123127a.m129897a());
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: c */
    public boolean m129918c() {
        return this.f123127a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NormalConfig(");
        sb2.append("version:");
        sb2.append(this.f123126a);
        sb2.append(", ");
        sb2.append("configItems:");
        List<C32047gq> list = this.f123129a;
        if (list == null) {
            sb2.append("null");
        } else {
            sb2.append(list);
        }
        if (m129918c()) {
            sb2.append(", ");
            sb2.append("type:");
            EnumC32042gl enumC32042gl = this.f123127a;
            if (enumC32042gl == null) {
                sb2.append("null");
            } else {
                sb2.append(enumC32042gl);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public void m129914a(boolean z11) {
        this.f123128a.set(0, z11);
    }

    /* renamed from: a */
    public EnumC32042gl m129912a() {
        return this.f123127a;
    }

    /* renamed from: a */
    public boolean m129916a(C32045go c32045go) {
        if (c32045go == null || this.f123126a != c32045go.f123126a) {
            return false;
        }
        boolean zM129917b = m129917b();
        boolean zM129917b2 = c32045go.m129917b();
        if ((zM129917b || zM129917b2) && !(zM129917b && zM129917b2 && this.f123129a.equals(c32045go.f123129a))) {
            return false;
        }
        boolean zM129918c = m129918c();
        boolean zM129918c2 = c32045go.m129918c();
        if (zM129918c || zM129918c2) {
            return zM129918c && zM129918c2 && this.f123127a.equals(c32045go.f123127a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32045go c32045go) {
        int iM130452a;
        int iM130455a;
        int iM130450a;
        if (!getClass().equals(c32045go.getClass())) {
            return getClass().getName().compareTo(c32045go.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129915a()).compareTo(Boolean.valueOf(c32045go.m129915a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129915a() && (iM130450a = C32075hr.m130450a(this.f123126a, c32045go.f123126a)) != 0) {
            return iM130450a;
        }
        int iCompareTo2 = Boolean.valueOf(m129917b()).compareTo(Boolean.valueOf(c32045go.m129917b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129917b() && (iM130455a = C32075hr.m130455a(this.f123129a, c32045go.f123129a)) != 0) {
            return iM130455a;
        }
        int iCompareTo3 = Boolean.valueOf(m129918c()).compareTo(Boolean.valueOf(c32045go.m129918c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!m129918c() || (iM130452a = C32075hr.m130452a(this.f123127a, c32045go.f123127a)) == 0) {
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
                break;
            }
            short s11 = c32081hxMo130475a.f123756a;
            if (s11 != 1) {
                if (s11 != 2) {
                    if (s11 != 3) {
                        C32088id.m130541a(abstractC32085ia, b11);
                    } else if (b11 == 8) {
                        this.f123127a = EnumC32042gl.m129896a(abstractC32085ia.mo130473a());
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                    }
                } else if (b11 == 15) {
                    C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                    this.f123129a = new ArrayList(c32082hyMo130476a.f123758a);
                    for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                        C32047gq c32047gq = new C32047gq();
                        c32047gq.mo129487a(abstractC32085ia);
                        this.f123129a.add(c32047gq);
                    }
                    abstractC32085ia.mo130506i();
                } else {
                    C32088id.m130541a(abstractC32085ia, b11);
                }
            } else if (b11 == 8) {
                this.f123126a = abstractC32085ia.mo130473a();
                m129914a(true);
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
        abstractC32085ia.mo130503f();
        if (m129915a()) {
            m129913a();
            return;
        }
        throw new C32086ib("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    /* renamed from: a */
    public void m129913a() throws C32086ib {
        if (this.f123129a != null) {
            return;
        }
        throw new C32086ib("Required field 'configItems' was not present! Struct: " + toString());
    }
}
