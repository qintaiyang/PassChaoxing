package com.networkbench.agent.impl.p396e;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p397a.InterfaceC29312c;
import com.networkbench.agent.impl.p396e.p399c.InterfaceC29321b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29326e {

    /* renamed from: c */
    private static final InterfaceC29242e f110768c = C29243f.m117462a();

    /* renamed from: a */
    final Collection<InterfaceC29321b> f110769a = new ArrayList();

    /* renamed from: b */
    final Collection<InterfaceC29312c> f110770b = new ArrayList();

    /* renamed from: a */
    public void m118039a(InterfaceC29321b interfaceC29321b) {
        if (this.f110769a.contains(interfaceC29321b)) {
            return;
        }
        this.f110769a.add(interfaceC29321b);
    }

    /* renamed from: b */
    public void m118041b(InterfaceC29321b interfaceC29321b) {
        if (this.f110769a.contains(interfaceC29321b)) {
            this.f110769a.remove(interfaceC29321b);
        }
    }

    /* renamed from: a */
    public void m118038a(InterfaceC29312c interfaceC29312c) {
        synchronized (this.f110770b) {
            try {
                if (this.f110770b.contains(interfaceC29312c)) {
                    f110768c.mo117461e("Attempted to add the same MeasurementConsumer " + interfaceC29312c + " multiple times.");
                    return;
                }
                this.f110770b.add(interfaceC29312c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m118040b(InterfaceC29312c interfaceC29312c) {
        synchronized (this.f110770b) {
            try {
                if (!this.f110770b.contains(interfaceC29312c)) {
                    f110768c.mo117461e("Attempted to remove MeasurementConsumer " + interfaceC29312c + " which is not registered.");
                    return;
                }
                this.f110770b.remove(interfaceC29312c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private List<InterfaceC29309a> m118036b() {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC29321b> it = this.f110769a.iterator();
        while (it.hasNext()) {
            Collection<InterfaceC29309a> collectionMo118033b = it.next().mo118033b();
            if (collectionMo118033b.size() > 0) {
                arrayList.addAll(collectionMo118033b);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m118037a() {
        try {
            f110768c.mo117459c("broadcast measurement");
            m118035a(m118036b());
        } catch (Throwable th2) {
            f110768c.mo117455a("MeasurementPool broadcastMeasurements  error : ", th2);
        }
    }

    /* renamed from: a */
    private void m118035a(List<InterfaceC29309a> list) {
        if (list.size() <= 0) {
            return;
        }
        synchronized (this.f110770b) {
            try {
                for (InterfaceC29312c interfaceC29312c : this.f110770b) {
                    for (InterfaceC29309a interfaceC29309a : new ArrayList(list)) {
                        if (interfaceC29312c.mo117981b() == interfaceC29309a.mo117969a()) {
                            interfaceC29312c.mo117975a(interfaceC29309a);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
