package com.networkbench.agent.impl.instrumentation.p411io;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.instrumentation.io.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29459a {

    /* renamed from: a */
    private boolean f111244a = false;

    /* renamed from: b */
    private ArrayList<NBSStreamCompleteListener> f111245b = new ArrayList<>();

    /* renamed from: a */
    public boolean m118575a() {
        boolean z11;
        synchronized (this) {
            z11 = this.f111244a;
        }
        return z11;
    }

    /* renamed from: b */
    public void m118577b(NBSStreamCompleteListener nBSStreamCompleteListener) {
        ArrayList<NBSStreamCompleteListener> arrayList = this.f111245b;
        if (arrayList == null) {
            return;
        }
        synchronized (arrayList) {
            this.f111245b.remove(nBSStreamCompleteListener);
        }
    }

    /* renamed from: c */
    private List<NBSStreamCompleteListener> m118572c() {
        ArrayList arrayList;
        synchronized (this.f111245b) {
            arrayList = new ArrayList(this.f111245b);
            this.f111245b.clear();
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m118574a(NBSStreamCompleteListener nBSStreamCompleteListener) {
        ArrayList<NBSStreamCompleteListener> arrayList = this.f111245b;
        if (arrayList == null) {
            return;
        }
        synchronized (arrayList) {
            this.f111245b.add(nBSStreamCompleteListener);
        }
    }

    /* renamed from: b */
    public void m118576b(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
        if (m118571b()) {
            return;
        }
        List<NBSStreamCompleteListener> listM118572c = m118572c();
        if (listM118572c != null || listM118572c.size() > 0) {
            Iterator<NBSStreamCompleteListener> it = listM118572c.iterator();
            while (it.hasNext()) {
                it.next().streamError(nBSStreamCompleteEvent);
            }
        }
    }

    /* renamed from: a */
    public void m118573a(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
        if (m118571b()) {
            return;
        }
        List<NBSStreamCompleteListener> listM118572c = m118572c();
        if (listM118572c != null || listM118572c.size() > 0) {
            Iterator<NBSStreamCompleteListener> it = listM118572c.iterator();
            while (it.hasNext()) {
                it.next().streamComplete(nBSStreamCompleteEvent);
            }
        }
    }

    /* renamed from: b */
    private boolean m118571b() {
        boolean zM118575a;
        synchronized (this) {
            try {
                zM118575a = m118575a();
                if (!zM118575a) {
                    this.f111244a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM118575a;
    }
}
