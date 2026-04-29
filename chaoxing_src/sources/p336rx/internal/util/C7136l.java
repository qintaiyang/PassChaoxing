package p336rx.internal.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7136l implements InterfaceC7141m {

    /* renamed from: a */
    public List<InterfaceC7141m> f22353a;

    /* renamed from: b */
    public volatile boolean f22354b;

    public C7136l() {
    }

    public C7136l(InterfaceC7141m... interfaceC7141mArr) {
        this.f22353a = new LinkedList(Arrays.asList(interfaceC7141mArr));
    }

    /* renamed from: e */
    public static void m23791e(Collection<InterfaceC7141m> collection) {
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
    public void m23793b() {
        List<InterfaceC7141m> list;
        if (this.f22354b) {
            return;
        }
        synchronized (this) {
            list = this.f22353a;
            this.f22353a = null;
        }
        m23791e(list);
    }

    /* renamed from: c */
    public boolean m23794c() {
        List<InterfaceC7141m> list;
        boolean z9 = false;
        if (this.f22354b) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f22354b && (list = this.f22353a) != null && !list.isEmpty()) {
                    z9 = true;
                }
            } finally {
            }
        }
        return z9;
    }

    /* renamed from: d */
    public void m23795d(InterfaceC7141m interfaceC7141m) {
        if (this.f22354b) {
            return;
        }
        synchronized (this) {
            List<InterfaceC7141m> list = this.f22353a;
            if (!this.f22354b && list != null) {
                boolean zRemove = list.remove(interfaceC7141m);
                if (zRemove) {
                    interfaceC7141m.unsubscribe();
                }
            }
        }
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22354b;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        if (this.f22354b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f22354b) {
                    return;
                }
                this.f22354b = true;
                List<InterfaceC7141m> list = this.f22353a;
                this.f22353a = null;
                m23791e(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m23792a(InterfaceC7141m interfaceC7141m) {
        if (interfaceC7141m.isUnsubscribed()) {
            return;
        }
        if (!this.f22354b) {
            synchronized (this) {
                try {
                    if (!this.f22354b) {
                        List linkedList = this.f22353a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f22353a = linkedList;
                        }
                        linkedList.add(interfaceC7141m);
                        return;
                    }
                } finally {
                }
            }
        }
        interfaceC7141m.unsubscribe();
    }

    public C7136l(InterfaceC7141m interfaceC7141m) {
        LinkedList linkedList = new LinkedList();
        this.f22353a = linkedList;
        linkedList.add(interfaceC7141m);
    }
}
