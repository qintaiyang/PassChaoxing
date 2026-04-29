package com.chaoxing.download;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6856c implements InterfaceC6842a {

    /* renamed from: a */
    public Set<InterfaceC6842a> f21465a = new HashSet();

    /* renamed from: a */
    public void m25081a(InterfaceC6842a listener) {
        if (listener != null) {
            this.f21465a.add(listener);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String id2) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        while (it.hasNext()) {
            it.next().mo23738b(id2);
        }
    }

    /* renamed from: c */
    public boolean m25082c(InterfaceC6842a listener) {
        boolean z11 = false;
        for (InterfaceC6842a interfaceC6842a : this.f21465a) {
            if (interfaceC6842a instanceof C6856c) {
                boolean zM25082c = ((C6856c) interfaceC6842a).m25082c(listener);
                if (!z11) {
                    z11 = zM25082c;
                }
            }
        }
        return z11 || this.f21465a.remove(listener);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        while (it.hasNext()) {
            it.next().mo23739d(id2);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(String id2) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        while (it.hasNext()) {
            it.next().mo23740e(id2);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String id2) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        while (it.hasNext()) {
            it.next().mo23741f(id2);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, long existLength, long totalLength, long speed) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        while (it.hasNext()) {
            it.next().mo23742g(id2, existLength, totalLength, speed);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    public boolean mo23744i(String id2, Context context, long existLength, long totalLength) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            boolean zMo23744i = it.next().mo23744i(id2, context, existLength, totalLength);
            if (!z11) {
                z11 = zMo23744i;
            }
        }
        return z11;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String id2, Throwable error) {
        Iterator<InterfaceC6842a> it = this.f21465a.iterator();
        while (it.hasNext()) {
            it.next().mo23745j(id2, error);
        }
    }

    /* renamed from: k */
    public void m25083k() {
        this.f21465a.clear();
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: h */
    public void mo23743h() {
    }
}
