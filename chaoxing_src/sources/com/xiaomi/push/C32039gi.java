package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gi */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32039gi implements InterfaceC32074hq<C32039gi, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C32040gj> f122947a;

    /* renamed from: a */
    private static final C32090if f122946a = new C32090if("ClientUploadData");

    /* renamed from: a */
    private static final C32081hx f122945a = new C32081hx("", (byte) 15, 1);

    /* renamed from: a */
    public int m129853a() {
        List<C32040gj> list = this.f122947a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32039gi)) {
            return m129858a((C32039gi) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public void m129856a(C32040gj c32040gj) {
        if (this.f122947a == null) {
            this.f122947a = new ArrayList();
        }
        this.f122947a.add(c32040gj);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ClientUploadData(");
        sb2.append("uploadDataItems:");
        List<C32040gj> list = this.f122947a;
        if (list == null) {
            sb2.append("null");
        } else {
            sb2.append(list);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129855a();
        abstractC32085ia.mo130491a(f122946a);
        if (this.f122947a != null) {
            abstractC32085ia.mo130488a(f122945a);
            abstractC32085ia.mo130489a(new C32082hy((byte) 12, this.f122947a.size()));
            Iterator<C32040gj> it = this.f122947a.iterator();
            while (it.hasNext()) {
                it.next().mo129493b(abstractC32085ia);
            }
            abstractC32085ia.mo130502e();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public boolean m129857a() {
        return this.f122947a != null;
    }

    /* renamed from: a */
    public boolean m129858a(C32039gi c32039gi) {
        if (c32039gi == null) {
            return false;
        }
        boolean zM129857a = m129857a();
        boolean zM129857a2 = c32039gi.m129857a();
        if (zM129857a || zM129857a2) {
            return zM129857a && zM129857a2 && this.f122947a.equals(c32039gi.f122947a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32039gi c32039gi) {
        int iM130455a;
        if (!getClass().equals(c32039gi.getClass())) {
            return getClass().getName().compareTo(c32039gi.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129857a()).compareTo(Boolean.valueOf(c32039gi.m129857a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m129857a() || (iM130455a = C32075hr.m130455a(this.f122947a, c32039gi.f122947a)) == 0) {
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
                m129855a();
                return;
            }
            if (c32081hxMo130475a.f123756a != 1) {
                C32088id.m130541a(abstractC32085ia, b11);
            } else if (b11 == 15) {
                C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                this.f122947a = new ArrayList(c32082hyMo130476a.f123758a);
                for (int i11 = 0; i11 < c32082hyMo130476a.f123758a; i11++) {
                    C32040gj c32040gj = new C32040gj();
                    c32040gj.mo129487a(abstractC32085ia);
                    this.f122947a.add(c32040gj);
                }
                abstractC32085ia.mo130506i();
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m129855a() throws C32086ib {
        if (this.f122947a != null) {
            return;
        }
        throw new C32086ib("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }
}
