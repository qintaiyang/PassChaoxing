package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ek */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31987ek implements InterfaceC32074hq<C31987ek, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public String f122595a;

    /* renamed from: a */
    public List<C31986ej> f122596a;

    /* renamed from: b */
    public String f122597b;

    /* renamed from: a */
    private static final C32090if f122592a = new C32090if("StatsEvents");

    /* renamed from: a */
    private static final C32081hx f122591a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f122593b = new C32081hx("", (byte) 11, 2);

    /* renamed from: c */
    private static final C32081hx f122594c = new C32081hx("", (byte) 15, 3);

    public C31987ek() {
    }

    /* renamed from: a */
    public boolean m129515a() {
        return this.f122595a != null;
    }

    /* renamed from: b */
    public boolean m129517b() {
        return this.f122597b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C31987ek)) {
            return m129516a((C31987ek) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public C31987ek(String str, List<C31986ej> list) {
        this();
        this.f122595a = str;
        this.f122596a = list;
    }

    /* renamed from: a */
    public C31987ek m129513a(String str) {
        this.f122597b = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129514a();
        abstractC32085ia.mo130491a(f122592a);
        if (this.f122595a != null) {
            abstractC32085ia.mo130488a(f122591a);
            abstractC32085ia.mo130492a(this.f122595a);
            abstractC32085ia.mo130497b();
        }
        if (this.f122597b != null && m129517b()) {
            abstractC32085ia.mo130488a(f122593b);
            abstractC32085ia.mo130492a(this.f122597b);
            abstractC32085ia.mo130497b();
        }
        if (this.f122596a != null) {
            abstractC32085ia.mo130488a(f122594c);
            abstractC32085ia.mo130489a(new C32082hy((byte) 12, this.f122596a.size()));
            Iterator<C31986ej> it = this.f122596a.iterator();
            while (it.hasNext()) {
                it.next().mo129493b(abstractC32085ia);
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: c */
    public boolean m129518c() {
        return this.f122596a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StatsEvents(");
        sb2.append("uuid:");
        String str = this.f122595a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        if (m129517b()) {
            sb2.append(", ");
            sb2.append("operator:");
            String str2 = this.f122597b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        sb2.append(", ");
        sb2.append("events:");
        List<C31986ej> list = this.f122596a;
        if (list == null) {
            sb2.append("null");
        } else {
            sb2.append(list);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m129516a(C31987ek c31987ek) {
        if (c31987ek == null) {
            return false;
        }
        boolean zM129515a = m129515a();
        boolean zM129515a2 = c31987ek.m129515a();
        if ((zM129515a || zM129515a2) && !(zM129515a && zM129515a2 && this.f122595a.equals(c31987ek.f122595a))) {
            return false;
        }
        boolean zM129517b = m129517b();
        boolean zM129517b2 = c31987ek.m129517b();
        if ((zM129517b || zM129517b2) && !(zM129517b && zM129517b2 && this.f122597b.equals(c31987ek.f122597b))) {
            return false;
        }
        boolean zM129518c = m129518c();
        boolean zM129518c2 = c31987ek.m129518c();
        if (zM129518c || zM129518c2) {
            return zM129518c && zM129518c2 && this.f122596a.equals(c31987ek.f122596a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C31987ek c31987ek) {
        int iM130455a;
        int iM130453a;
        int iM130453a2;
        if (!getClass().equals(c31987ek.getClass())) {
            return getClass().getName().compareTo(c31987ek.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129515a()).compareTo(Boolean.valueOf(c31987ek.m129515a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129515a() && (iM130453a2 = C32075hr.m130453a(this.f122595a, c31987ek.f122595a)) != 0) {
            return iM130453a2;
        }
        int iCompareTo2 = Boolean.valueOf(m129517b()).compareTo(Boolean.valueOf(c31987ek.m129517b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129517b() && (iM130453a = C32075hr.m130453a(this.f122597b, c31987ek.f122597b)) != 0) {
            return iM130453a;
        }
        int iCompareTo3 = Boolean.valueOf(m129518c()).compareTo(Boolean.valueOf(c31987ek.m129518c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!m129518c() || (iM130455a = C32075hr.m130455a(this.f122596a, c31987ek.f122596a)) == 0) {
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
                m129514a();
                return;
            }
            short s11 = c32081hxMo130475a.f123756a;
            if (s11 != 1) {
                if (s11 != 2) {
                    if (s11 != 3) {
                        C32088id.m130541a(abstractC32085ia, b11);
                    } else if (b11 == 15) {
                        C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                        this.f122596a = new ArrayList(c32082hyMo130476a.f123758a);
                        for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                            C31986ej c31986ej = new C31986ej();
                            c31986ej.mo129487a(abstractC32085ia);
                            this.f122596a.add(c31986ej);
                        }
                        abstractC32085ia.mo130506i();
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                    }
                } else if (b11 == 11) {
                    this.f122597b = abstractC32085ia.mo130480a();
                } else {
                    C32088id.m130541a(abstractC32085ia, b11);
                }
            } else if (b11 == 11) {
                this.f122595a = abstractC32085ia.mo130480a();
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m129514a() throws C32086ib {
        if (this.f122595a != null) {
            if (this.f122596a != null) {
                return;
            }
            throw new C32086ib("Required field 'events' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'uuid' was not present! Struct: " + toString());
    }
}
