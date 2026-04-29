package p933rx.internal.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39919l implements InterfaceC39924m {

    /* renamed from: a */
    public List<InterfaceC39924m> f145577a;

    /* renamed from: b */
    public volatile boolean f145578b;

    public C39919l() {
    }

    public C39919l(InterfaceC39924m... interfaceC39924mArr) {
        this.f145577a = new LinkedList(Arrays.asList(interfaceC39924mArr));
    }

    /* renamed from: e */
    public static void m162237e(Collection<InterfaceC39924m> collection) {
        if (collection == null) {
            return;
        }
        Iterator<InterfaceC39924m> it = collection.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().unsubscribe();
            } catch (Throwable th2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th2);
            }
        }
        C39630a.m161401d(arrayList);
    }

    /* renamed from: b */
    public void m162239b() {
        List<InterfaceC39924m> list;
        if (this.f145578b) {
            return;
        }
        synchronized (this) {
            list = this.f145577a;
            this.f145577a = null;
        }
        m162237e(list);
    }

    /* renamed from: c */
    public boolean m162240c() {
        List<InterfaceC39924m> list;
        boolean z11 = false;
        if (this.f145578b) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f145578b && (list = this.f145577a) != null && !list.isEmpty()) {
                    z11 = true;
                }
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: d */
    public void m162241d(InterfaceC39924m interfaceC39924m) {
        if (this.f145578b) {
            return;
        }
        synchronized (this) {
            List<InterfaceC39924m> list = this.f145577a;
            if (!this.f145578b && list != null) {
                boolean zRemove = list.remove(interfaceC39924m);
                if (zRemove) {
                    interfaceC39924m.unsubscribe();
                }
            }
        }
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145578b;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        if (this.f145578b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f145578b) {
                    return;
                }
                this.f145578b = true;
                List<InterfaceC39924m> list = this.f145577a;
                this.f145577a = null;
                m162237e(list);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m162238a(InterfaceC39924m interfaceC39924m) {
        if (interfaceC39924m.isUnsubscribed()) {
            return;
        }
        if (!this.f145578b) {
            synchronized (this) {
                try {
                    if (!this.f145578b) {
                        List linkedList = this.f145577a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f145577a = linkedList;
                        }
                        linkedList.add(interfaceC39924m);
                        return;
                    }
                } finally {
                }
            }
        }
        interfaceC39924m.unsubscribe();
    }

    public C39919l(InterfaceC39924m interfaceC39924m) {
        LinkedList linkedList = new LinkedList();
        this.f145577a = linkedList;
        linkedList.add(interfaceC39924m);
    }
}
