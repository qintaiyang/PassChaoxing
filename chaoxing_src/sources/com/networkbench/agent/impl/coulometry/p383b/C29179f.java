package com.networkbench.agent.impl.coulometry.p383b;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29179f {

    /* renamed from: a */
    private Map<String, InterfaceC29177d> f110087a = new HashMap();

    /* renamed from: a */
    public synchronized void m117177a(String str, InterfaceC29177d interfaceC29177d) {
        this.f110087a.put(str, interfaceC29177d);
    }

    /* renamed from: b */
    public void m117179b() {
        Iterator<Map.Entry<String, InterfaceC29177d>> it = this.f110087a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo117167h();
        }
    }

    /* renamed from: a */
    public synchronized InterfaceC29177d m117175a(String str) {
        return this.f110087a.get(str);
    }

    /* renamed from: a */
    public synchronized void m117176a() {
        Iterator<Map.Entry<String, InterfaceC29177d>> it = this.f110087a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo117166g();
        }
    }

    /* renamed from: a */
    public synchronized void m117178a(boolean z11) {
        Iterator<Map.Entry<String, InterfaceC29177d>> it = this.f110087a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo117160a(z11);
        }
    }
}
