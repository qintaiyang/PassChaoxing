package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32061hd implements InterfaceC32074hq<C32061hd, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C32045go> f123435a;

    /* renamed from: a */
    private static final C32090if f123434a = new C32090if("XmPushActionNormalConfig");

    /* renamed from: a */
    private static final C32081hx f123433a = new C32081hx("", (byte) 15, 1);

    /* renamed from: a */
    public List<C32045go> m130176a() {
        return this.f123435a;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32061hd)) {
            return m130179a((C32061hd) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public boolean m130178a() {
        return this.f123435a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmPushActionNormalConfig(");
        sb2.append("normalConfigs:");
        List<C32045go> list = this.f123435a;
        if (list == null) {
            sb2.append("null");
        } else {
            sb2.append(list);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m130179a(C32061hd c32061hd) {
        if (c32061hd == null) {
            return false;
        }
        boolean zM130178a = m130178a();
        boolean zM130178a2 = c32061hd.m130178a();
        if (zM130178a || zM130178a2) {
            return zM130178a && zM130178a2 && this.f123435a.equals(c32061hd.f123435a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130177a();
        abstractC32085ia.mo130491a(f123434a);
        if (this.f123435a != null) {
            abstractC32085ia.mo130488a(f123433a);
            abstractC32085ia.mo130489a(new C32082hy((byte) 12, this.f123435a.size()));
            Iterator<C32045go> it = this.f123435a.iterator();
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
    public int compareTo(C32061hd c32061hd) {
        int iM130455a;
        if (!getClass().equals(c32061hd.getClass())) {
            return getClass().getName().compareTo(c32061hd.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130178a()).compareTo(Boolean.valueOf(c32061hd.m130178a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m130178a() || (iM130455a = C32075hr.m130455a(this.f123435a, c32061hd.f123435a)) == 0) {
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
                m130177a();
                return;
            }
            if (c32081hxMo130475a.f123756a != 1) {
                C32088id.m130541a(abstractC32085ia, b11);
            } else if (b11 == 15) {
                C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                this.f123435a = new ArrayList(c32082hyMo130476a.f123758a);
                for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                    C32045go c32045go = new C32045go();
                    c32045go.mo129487a(abstractC32085ia);
                    this.f123435a.add(c32045go);
                }
                abstractC32085ia.mo130506i();
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130177a() throws C32086ib {
        if (this.f123435a != null) {
            return;
        }
        throw new C32086ib("Required field 'normalConfigs' was not present! Struct: " + toString());
    }
}
