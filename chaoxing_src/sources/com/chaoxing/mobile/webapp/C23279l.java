package com.chaoxing.mobile.webapp;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23279l implements InterfaceC23282o {

    /* renamed from: a */
    public Set<InterfaceC23282o> f85849a = new HashSet();

    @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
    /* renamed from: a */
    public void mo92009a(String id2, long existLength, long totalLength) {
        Iterator<InterfaceC23282o> it = this.f85849a.iterator();
        while (it.hasNext()) {
            it.next().mo92009a(id2, existLength, totalLength);
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
    /* renamed from: b */
    public void mo92010b(String id2, int statu) {
        Iterator<InterfaceC23282o> it = this.f85849a.iterator();
        while (it.hasNext()) {
            it.next().mo92010b(id2, statu);
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
    /* renamed from: c */
    public void mo92011c(String id2, int statu, String result) {
        Iterator<InterfaceC23282o> it = this.f85849a.iterator();
        while (it.hasNext()) {
            it.next().mo92011c(id2, statu, result);
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
    /* renamed from: d */
    public void mo92012d(String id2, int statu) {
        Iterator<InterfaceC23282o> it = this.f85849a.iterator();
        while (it.hasNext()) {
            it.next().mo92012d(id2, statu);
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
    /* renamed from: e */
    public void mo92013e(String id2, Throwable error, int statu) {
        Iterator<InterfaceC23282o> it = this.f85849a.iterator();
        while (it.hasNext()) {
            it.next().mo92013e(id2, error, statu);
        }
    }

    /* renamed from: f */
    public void m93241f(InterfaceC23282o listener) {
        if (listener != null) {
            this.f85849a.add(listener);
        }
    }

    /* renamed from: g */
    public boolean m93242g(InterfaceC23282o listener) {
        boolean z11 = false;
        for (InterfaceC23282o interfaceC23282o : this.f85849a) {
            if (interfaceC23282o instanceof C23279l) {
                boolean zM93242g = ((C23279l) interfaceC23282o).m93242g(listener);
                if (!z11) {
                    z11 = zM93242g;
                }
            }
        }
        return z11 || this.f85849a.remove(listener);
    }

    /* renamed from: h */
    public void m93243h() {
        this.f85849a.clear();
    }
}
