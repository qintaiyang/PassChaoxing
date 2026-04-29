package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gy */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32055gy implements InterfaceC32074hq<C32055gy, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C32044gn> f123366a;

    /* renamed from: a */
    private static final C32090if f123365a = new C32090if("XmPushActionCollectData");

    /* renamed from: a */
    private static final C32081hx f123364a = new C32081hx("", (byte) 15, 1);

    /* renamed from: a */
    public C32055gy m130094a(List<C32044gn> list) {
        this.f123366a = list;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32055gy)) {
            return m130097a((C32055gy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public boolean m130096a() {
        return this.f123366a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmPushActionCollectData(");
        sb2.append("dataCollectionItems:");
        List<C32044gn> list = this.f123366a;
        if (list == null) {
            sb2.append("null");
        } else {
            sb2.append(list);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m130097a(C32055gy c32055gy) {
        if (c32055gy == null) {
            return false;
        }
        boolean zM130096a = m130096a();
        boolean zM130096a2 = c32055gy.m130096a();
        if (zM130096a || zM130096a2) {
            return zM130096a && zM130096a2 && this.f123366a.equals(c32055gy.f123366a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130095a();
        abstractC32085ia.mo130491a(f123365a);
        if (this.f123366a != null) {
            abstractC32085ia.mo130488a(f123364a);
            abstractC32085ia.mo130489a(new C32082hy((byte) 12, this.f123366a.size()));
            Iterator<C32044gn> it = this.f123366a.iterator();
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
    public int compareTo(C32055gy c32055gy) {
        int iM130455a;
        if (!getClass().equals(c32055gy.getClass())) {
            return getClass().getName().compareTo(c32055gy.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130096a()).compareTo(Boolean.valueOf(c32055gy.m130096a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m130096a() || (iM130455a = C32075hr.m130455a(this.f123366a, c32055gy.f123366a)) == 0) {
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
                m130095a();
                return;
            }
            if (c32081hxMo130475a.f123756a != 1) {
                C32088id.m130541a(abstractC32085ia, b11);
            } else if (b11 == 15) {
                C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                this.f123366a = new ArrayList(c32082hyMo130476a.f123758a);
                for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                    C32044gn c32044gn = new C32044gn();
                    c32044gn.mo129487a(abstractC32085ia);
                    this.f123366a.add(c32044gn);
                }
                abstractC32085ia.mo130506i();
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130095a() throws C32086ib {
        if (this.f123366a != null) {
            return;
        }
        throw new C32086ib("Required field 'dataCollectionItems' was not present! Struct: " + toString());
    }
}
