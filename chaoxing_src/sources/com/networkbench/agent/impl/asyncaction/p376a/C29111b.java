package com.networkbench.agent.impl.asyncaction.p376a;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29111b {

    /* renamed from: a */
    public static final C29111b f109797a = new C29111b();

    /* renamed from: c */
    private static final String f109798c = "NBSAgent.TraceDataStore";

    /* renamed from: b */
    protected List<InterfaceC29110a> f109799b = new CopyOnWriteArrayList();

    @VisibleForTesting
    /* renamed from: a */
    public List<InterfaceC29110a> m116824a() {
        return this.f109799b;
    }

    /* renamed from: a */
    public void m116826a(InterfaceC29110a interfaceC29110a) {
        if (this.f109799b.contains(interfaceC29110a)) {
            Logger.warning(f109798c, "datas contains object ,skip");
            return;
        }
        if (!interfaceC29110a.mo116823c()) {
            this.f109799b.add(interfaceC29110a);
            return;
        }
        Logger.warning(f109798c, "tracedata is over flow max duration, hasCode is:" + interfaceC29110a.hashCode());
    }

    /* renamed from: b */
    public void m116827b() {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC29110a interfaceC29110a : this.f109799b) {
            if (interfaceC29110a.mo116821a()) {
                arrayList.add(interfaceC29110a);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC29110a) it.next()).mo116822b();
        }
        this.f109799b.removeAll(arrayList);
    }

    @VisibleForTesting
    public C29111b() {
    }

    /* renamed from: a */
    public void m116825a(long j11, String str) {
        Iterator<InterfaceC29110a> it = this.f109799b.iterator();
        while (it.hasNext()) {
            it.next().mo116820a(j11, str);
        }
    }
}
