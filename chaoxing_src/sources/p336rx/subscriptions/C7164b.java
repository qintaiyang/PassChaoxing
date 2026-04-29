package p336rx.subscriptions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7164b implements InterfaceC7141m {

    /* renamed from: a */
    public Set<InterfaceC7141m> f22496a;

    /* renamed from: b */
    public volatile boolean f22497b;

    public C7164b() {
    }

    public C7164b(InterfaceC7141m... interfaceC7141mArr) {
        this.f22496a = new HashSet(Arrays.asList(interfaceC7141mArr));
    }

    /* renamed from: f */
    private static void m23954f(Collection<InterfaceC7141m> collection) {
        if (collection == null) {
            return;
        }
        Iterator<InterfaceC7141m> it = collection.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().unsubscribe();
            } catch (Throwable th) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        C6847a.m22955d(arrayList);
    }

    /* renamed from: b */
    public void m23956b(InterfaceC7141m... interfaceC7141mArr) {
        int i9 = 0;
        if (!this.f22497b) {
            synchronized (this) {
                try {
                    if (!this.f22497b) {
                        if (this.f22496a == null) {
                            this.f22496a = new HashSet(interfaceC7141mArr.length);
                        }
                        int length = interfaceC7141mArr.length;
                        while (i9 < length) {
                            InterfaceC7141m interfaceC7141m = interfaceC7141mArr[i9];
                            if (!interfaceC7141m.isUnsubscribed()) {
                                this.f22496a.add(interfaceC7141m);
                            }
                            i9++;
                        }
                        return;
                    }
                } finally {
                }
            }
        }
        int length2 = interfaceC7141mArr.length;
        while (i9 < length2) {
            interfaceC7141mArr[i9].unsubscribe();
            i9++;
        }
    }

    /* renamed from: c */
    public void m23957c() {
        Set<InterfaceC7141m> set;
        if (this.f22497b) {
            return;
        }
        synchronized (this) {
            if (!this.f22497b && (set = this.f22496a) != null) {
                this.f22496a = null;
                m23954f(set);
            }
        }
    }

    /* renamed from: d */
    public boolean m23958d() {
        Set<InterfaceC7141m> set;
        boolean z9 = false;
        if (this.f22497b) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f22497b && (set = this.f22496a) != null && !set.isEmpty()) {
                    z9 = true;
                }
            } finally {
            }
        }
        return z9;
    }

    /* renamed from: e */
    public void m23959e(InterfaceC7141m interfaceC7141m) {
        Set<InterfaceC7141m> set;
        if (this.f22497b) {
            return;
        }
        synchronized (this) {
            if (!this.f22497b && (set = this.f22496a) != null) {
                boolean zRemove = set.remove(interfaceC7141m);
                if (zRemove) {
                    interfaceC7141m.unsubscribe();
                }
            }
        }
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22497b;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        if (this.f22497b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f22497b) {
                    return;
                }
                this.f22497b = true;
                Set<InterfaceC7141m> set = this.f22496a;
                this.f22496a = null;
                m23954f(set);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m23955a(InterfaceC7141m interfaceC7141m) {
        if (interfaceC7141m.isUnsubscribed()) {
            return;
        }
        if (!this.f22497b) {
            synchronized (this) {
                try {
                    if (!this.f22497b) {
                        if (this.f22496a == null) {
                            this.f22496a = new HashSet(4);
                        }
                        this.f22496a.add(interfaceC7141m);
                        return;
                    }
                } finally {
                }
            }
        }
        interfaceC7141m.unsubscribe();
    }
}
