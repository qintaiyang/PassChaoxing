package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gx */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32054gx implements InterfaceC32074hq<C32054gx, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123361a;

    /* renamed from: a */
    private BitSet f123362a = new BitSet(2);

    /* renamed from: b */
    public int f123363b;

    /* renamed from: a */
    private static final C32090if f123359a = new C32090if("XmPushActionCheckClientInfo");

    /* renamed from: a */
    private static final C32081hx f123358a = new C32081hx("", (byte) 8, 1);

    /* renamed from: b */
    private static final C32081hx f123360b = new C32081hx("", (byte) 8, 2);

    /* renamed from: a */
    public void m130086a() {
    }

    /* renamed from: b */
    public C32054gx m130090b(int i11) {
        this.f123363b = i11;
        m130091b(true);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32054gx)) {
            return m130089a((C32054gx) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32054gx m130085a(int i11) {
        this.f123361a = i11;
        m130087a(true);
        return this;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f123361a + ", pluginConfigVersion:" + this.f123363b + ")";
    }

    /* renamed from: b */
    public boolean m130092b() {
        return this.f123362a.get(1);
    }

    /* renamed from: a */
    public boolean m130088a() {
        return this.f123362a.get(0);
    }

    /* renamed from: b */
    public void m130091b(boolean z11) {
        this.f123362a.set(1, z11);
    }

    /* renamed from: a */
    public void m130087a(boolean z11) {
        this.f123362a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) {
        m130086a();
        abstractC32085ia.mo130491a(f123359a);
        abstractC32085ia.mo130488a(f123358a);
        abstractC32085ia.mo130486a(this.f123361a);
        abstractC32085ia.mo130497b();
        abstractC32085ia.mo130488a(f123360b);
        abstractC32085ia.mo130486a(this.f123363b);
        abstractC32085ia.mo130497b();
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m130089a(C32054gx c32054gx) {
        return c32054gx != null && this.f123361a == c32054gx.f123361a && this.f123363b == c32054gx.f123363b;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32054gx c32054gx) {
        int iM130450a;
        int iM130450a2;
        if (!getClass().equals(c32054gx.getClass())) {
            return getClass().getName().compareTo(c32054gx.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130088a()).compareTo(Boolean.valueOf(c32054gx.m130088a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130088a() && (iM130450a2 = C32075hr.m130450a(this.f123361a, c32054gx.f123361a)) != 0) {
            return iM130450a2;
        }
        int iCompareTo2 = Boolean.valueOf(m130092b()).compareTo(Boolean.valueOf(c32054gx.m130092b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (!m130092b() || (iM130450a = C32075hr.m130450a(this.f123363b, c32054gx.f123363b)) == 0) {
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
                break;
            }
            short s11 = c32081hxMo130475a.f123756a;
            if (s11 != 1) {
                if (s11 != 2) {
                    C32088id.m130541a(abstractC32085ia, b11);
                } else if (b11 == 8) {
                    this.f123363b = abstractC32085ia.mo130473a();
                    m130091b(true);
                } else {
                    C32088id.m130541a(abstractC32085ia, b11);
                }
            } else if (b11 == 8) {
                this.f123361a = abstractC32085ia.mo130473a();
                m130087a(true);
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
        abstractC32085ia.mo130503f();
        if (m130088a()) {
            if (m130092b()) {
                m130086a();
                return;
            }
            throw new C32086ib("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
        }
        throw new C32086ib("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
    }
}
