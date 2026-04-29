package p933rx.subscriptions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39947b implements InterfaceC39924m {

    /* renamed from: a */
    public Set<InterfaceC39924m> f145720a;

    /* renamed from: b */
    public volatile boolean f145721b;

    public C39947b() {
    }

    public C39947b(InterfaceC39924m... interfaceC39924mArr) {
        this.f145720a = new HashSet(Arrays.asList(interfaceC39924mArr));
    }

    /* renamed from: f */
    private static void m162400f(Collection<InterfaceC39924m> collection) {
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
    public void m162402b(InterfaceC39924m... interfaceC39924mArr) {
        int i11 = 0;
        if (!this.f145721b) {
            synchronized (this) {
                try {
                    if (!this.f145721b) {
                        if (this.f145720a == null) {
                            this.f145720a = new HashSet(interfaceC39924mArr.length);
                        }
                        int length = interfaceC39924mArr.length;
                        while (i11 < length) {
                            InterfaceC39924m interfaceC39924m = interfaceC39924mArr[i11];
                            if (!interfaceC39924m.isUnsubscribed()) {
                                this.f145720a.add(interfaceC39924m);
                            }
                            i11++;
                        }
                        return;
                    }
                } finally {
                }
            }
        }
        int length2 = interfaceC39924mArr.length;
        while (i11 < length2) {
            interfaceC39924mArr[i11].unsubscribe();
            i11++;
        }
    }

    /* renamed from: c */
    public void m162403c() {
        Set<InterfaceC39924m> set;
        if (this.f145721b) {
            return;
        }
        synchronized (this) {
            if (!this.f145721b && (set = this.f145720a) != null) {
                this.f145720a = null;
                m162400f(set);
            }
        }
    }

    /* renamed from: d */
    public boolean m162404d() {
        Set<InterfaceC39924m> set;
        boolean z11 = false;
        if (this.f145721b) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f145721b && (set = this.f145720a) != null && !set.isEmpty()) {
                    z11 = true;
                }
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: e */
    public void m162405e(InterfaceC39924m interfaceC39924m) {
        Set<InterfaceC39924m> set;
        if (this.f145721b) {
            return;
        }
        synchronized (this) {
            if (!this.f145721b && (set = this.f145720a) != null) {
                boolean zRemove = set.remove(interfaceC39924m);
                if (zRemove) {
                    interfaceC39924m.unsubscribe();
                }
            }
        }
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145721b;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        if (this.f145721b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f145721b) {
                    return;
                }
                this.f145721b = true;
                Set<InterfaceC39924m> set = this.f145720a;
                this.f145720a = null;
                m162400f(set);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m162401a(InterfaceC39924m interfaceC39924m) {
        if (interfaceC39924m.isUnsubscribed()) {
            return;
        }
        if (!this.f145721b) {
            synchronized (this) {
                try {
                    if (!this.f145721b) {
                        if (this.f145720a == null) {
                            this.f145720a = new HashSet(4);
                        }
                        this.f145720a.add(interfaceC39924m);
                        return;
                    }
                } finally {
                }
            }
        }
        interfaceC39924m.unsubscribe();
    }
}
