package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32060hc implements InterfaceC32074hq<C32060hc, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C32047gq> f123432a;

    /* renamed from: a */
    private static final C32090if f123431a = new C32090if("XmPushActionCustomConfig");

    /* renamed from: a */
    private static final C32081hx f123430a = new C32081hx("", (byte) 15, 1);

    /* renamed from: a */
    public List<C32047gq> m130171a() {
        return this.f123432a;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32060hc)) {
            return m130174a((C32060hc) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public boolean m130173a() {
        return this.f123432a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmPushActionCustomConfig(");
        sb2.append("customConfigs:");
        List<C32047gq> list = this.f123432a;
        if (list == null) {
            sb2.append("null");
        } else {
            sb2.append(list);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m130174a(C32060hc c32060hc) {
        if (c32060hc == null) {
            return false;
        }
        boolean zM130173a = m130173a();
        boolean zM130173a2 = c32060hc.m130173a();
        if (zM130173a || zM130173a2) {
            return zM130173a && zM130173a2 && this.f123432a.equals(c32060hc.f123432a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130172a();
        abstractC32085ia.mo130491a(f123431a);
        if (this.f123432a != null) {
            abstractC32085ia.mo130488a(f123430a);
            abstractC32085ia.mo130489a(new C32082hy((byte) 12, this.f123432a.size()));
            Iterator<C32047gq> it = this.f123432a.iterator();
            while (it.hasNext()) {
                it.next().mo129493b(abstractC32085ia);
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32060hc c32060hc) {
        int iM130455a;
        if (!getClass().equals(c32060hc.getClass())) {
            return getClass().getName().compareTo(c32060hc.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130173a()).compareTo(Boolean.valueOf(c32060hc.m130173a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m130173a() || (iM130455a = C32075hr.m130455a(this.f123432a, c32060hc.f123432a)) == 0) {
            return 0;
        }
        return iM130455a;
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
                m130172a();
                return;
            }
            if (c32081hxMo130475a.f123756a != 1) {
                C32088id.m130541a(abstractC32085ia, b11);
            } else if (b11 == 15) {
                C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                this.f123432a = new ArrayList(c32082hyMo130476a.f123758a);
                for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                    C32047gq c32047gq = new C32047gq();
                    c32047gq.mo129487a(abstractC32085ia);
                    this.f123432a.add(c32047gq);
                }
                abstractC32085ia.mo130506i();
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130172a() throws C32086ib {
        if (this.f123432a != null) {
            return;
        }
        throw new C32086ib("Required field 'customConfigs' was not present! Struct: " + toString());
    }
}
