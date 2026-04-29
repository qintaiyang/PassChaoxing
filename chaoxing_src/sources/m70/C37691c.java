package m70;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import l70.AbstractC37394d;
import l70.C37395e;
import l70.InterfaceC37403m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m70.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37691c implements InterfaceC37403m {

    /* renamed from: e */
    public Collection<AbstractC37394d> f138816e;

    /* renamed from: f */
    public C37691c f138817f;

    /* renamed from: g */
    public AbstractC37394d f138818g;

    /* renamed from: h */
    public AbstractC37394d f138819h;

    /* renamed from: i */
    public AbstractC37394d f138820i;

    /* renamed from: j */
    public AbstractC37394d f138821j;

    /* renamed from: k */
    public volatile AtomicInteger f138822k;

    /* renamed from: l */
    public int f138823l;

    /* renamed from: m */
    public InterfaceC37403m.a f138824m;

    /* renamed from: n */
    public boolean f138825n;

    /* renamed from: o */
    public Object f138826o;

    public C37691c() {
        this(0, false);
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: a */
    public boolean mo153670a(AbstractC37394d abstractC37394d) {
        if (abstractC37394d == null) {
            return false;
        }
        if (abstractC37394d.m153649u()) {
            abstractC37394d.m153628J(false);
        }
        if (!this.f138816e.remove(abstractC37394d)) {
            return false;
        }
        this.f138822k.decrementAndGet();
        return true;
    }

    public C37691c(int i11) {
        this(i11, false);
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: b */
    public boolean mo153671b(AbstractC37394d abstractC37394d) {
        Collection<AbstractC37394d> collection = this.f138816e;
        if (collection == null) {
            return false;
        }
        try {
            if (!collection.add(abstractC37394d)) {
                return false;
            }
            this.f138822k.incrementAndGet();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: c */
    public void mo153672c(boolean z11) {
        this.f138825n = z11;
        this.f138819h = null;
        this.f138818g = null;
        if (this.f138817f == null) {
            C37691c c37691c = new C37691c(z11);
            this.f138817f = c37691c;
            c37691c.f138826o = this.f138826o;
        }
        this.f138817f.m154807l(z11);
    }

    @Override // l70.InterfaceC37403m
    public void clear() {
        Collection<AbstractC37394d> collection = this.f138816e;
        if (collection != null) {
            collection.clear();
            this.f138822k.set(0);
        }
        if (this.f138817f != null) {
            this.f138817f = null;
            this.f138818g = m154806k("start");
            this.f138819h = m154806k("end");
        }
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: d */
    public Object mo153673d() {
        return this.f138826o;
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: e */
    public InterfaceC37403m mo153674e(long j11, long j12) {
        Collection<AbstractC37394d> collection = this.f138816e;
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (this.f138817f == null) {
            if (this.f138823l == 4) {
                C37691c c37691c = new C37691c(4);
                this.f138817f = c37691c;
                c37691c.f138826o = this.f138826o;
                synchronized (this.f138826o) {
                    this.f138817f.m154808m(this.f138816e);
                }
            } else {
                C37691c c37691c2 = new C37691c(this.f138825n);
                this.f138817f = c37691c2;
                c37691c2.f138826o = this.f138826o;
            }
        }
        if (this.f138823l == 4) {
            return this.f138817f;
        }
        if (this.f138818g == null) {
            this.f138818g = m154806k("start");
        }
        if (this.f138819h == null) {
            this.f138819h = m154806k("end");
        }
        if (this.f138817f != null && j11 - this.f138818g.m153630b() >= 0 && j12 <= this.f138819h.m153630b()) {
            return this.f138817f;
        }
        this.f138818g.m153625G(j11);
        this.f138819h.m153625G(j12);
        synchronized (this.f138826o) {
            this.f138817f.m154808m(((SortedSet) this.f138816e).subSet(this.f138818g, this.f138819h));
        }
        return this.f138817f;
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: f */
    public void mo153675f(InterfaceC37403m.b<? super AbstractC37394d, ?> bVar) {
        synchronized (this.f138826o) {
            mo153679j(bVar);
        }
    }

    @Override // l70.InterfaceC37403m
    public AbstractC37394d first() {
        Collection<AbstractC37394d> collection = this.f138816e;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        return this.f138823l == 4 ? (AbstractC37394d) ((LinkedList) this.f138816e).peek() : (AbstractC37394d) ((SortedSet) this.f138816e).first();
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: g */
    public boolean mo153676g(AbstractC37394d abstractC37394d) {
        Collection<AbstractC37394d> collection = this.f138816e;
        return collection != null && collection.contains(abstractC37394d);
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: h */
    public Collection<AbstractC37394d> mo153677h() {
        return this.f138816e;
    }

    @Override // l70.InterfaceC37403m
    public boolean isEmpty() {
        Collection<AbstractC37394d> collection = this.f138816e;
        return collection == null || collection.isEmpty();
    }

    /* renamed from: k */
    public final AbstractC37394d m154806k(String str) {
        return new C37395e(str);
    }

    /* renamed from: l */
    public final void m154807l(boolean z11) {
        this.f138824m.m153681b(z11);
        this.f138825n = z11;
    }

    @Override // l70.InterfaceC37403m
    public AbstractC37394d last() {
        Collection<AbstractC37394d> collection = this.f138816e;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        return this.f138823l == 4 ? (AbstractC37394d) ((LinkedList) this.f138816e).peekLast() : (AbstractC37394d) ((SortedSet) this.f138816e).last();
    }

    /* renamed from: m */
    public void m154808m(Collection<AbstractC37394d> collection) {
        if (!this.f138825n || this.f138823l == 4) {
            this.f138816e = collection;
        } else {
            this.f138816e.clear();
            this.f138816e.addAll(collection);
            collection = this.f138816e;
        }
        if (collection instanceof List) {
            this.f138823l = 4;
        }
        this.f138822k.set(collection == null ? 0 : collection.size());
    }

    /* renamed from: n */
    public final Collection<AbstractC37394d> m154809n(long j11, long j12) {
        Collection<AbstractC37394d> collection;
        if (this.f138823l == 4 || (collection = this.f138816e) == null || collection.size() == 0) {
            return null;
        }
        if (this.f138817f == null) {
            C37691c c37691c = new C37691c(this.f138825n);
            this.f138817f = c37691c;
            c37691c.f138826o = this.f138826o;
        }
        if (this.f138821j == null) {
            this.f138821j = m154806k("start");
        }
        if (this.f138820i == null) {
            this.f138820i = m154806k("end");
        }
        this.f138821j.m153625G(j11);
        this.f138820i.m153625G(j12);
        return ((SortedSet) this.f138816e).subSet(this.f138821j, this.f138820i);
    }

    @Override // l70.InterfaceC37403m
    public int size() {
        return this.f138822k.get();
    }

    public C37691c(int i11, boolean z11) {
        this(i11, z11, null);
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: i */
    public InterfaceC37403m mo153678i(long j11, long j12) {
        Collection<AbstractC37394d> collectionM154809n = m154809n(j11, j12);
        if (collectionM154809n != null && !collectionM154809n.isEmpty()) {
            return new C37691c(new LinkedList(collectionM154809n));
        }
        return null;
    }

    @Override // l70.InterfaceC37403m
    /* renamed from: j */
    public void mo153679j(InterfaceC37403m.b<? super AbstractC37394d, ?> bVar) {
        bVar.mo153683c();
        Iterator<AbstractC37394d> it = this.f138816e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC37394d next = it.next();
            if (next != null) {
                int iMo63776a = bVar.mo63776a(next);
                if (iMo63776a == 1) {
                    break;
                }
                if (iMo63776a == 2) {
                    it.remove();
                    this.f138822k.decrementAndGet();
                } else if (iMo63776a == 3) {
                    it.remove();
                    this.f138822k.decrementAndGet();
                    break;
                }
            }
        }
        bVar.mo153682b();
    }

    public C37691c(int i11, boolean z11, InterfaceC37403m.a aVar) {
        this.f138822k = new AtomicInteger(0);
        this.f138823l = 0;
        this.f138826o = new Object();
        if (i11 == 0) {
            if (aVar == null) {
                aVar = new InterfaceC37403m.d(z11);
            }
        } else if (i11 == 1) {
            aVar = new InterfaceC37403m.e(z11);
        } else {
            aVar = i11 == 2 ? new InterfaceC37403m.f(z11) : null;
        }
        if (i11 == 4) {
            this.f138816e = new LinkedList();
        } else {
            this.f138825n = z11;
            aVar.m153681b(z11);
            this.f138816e = new TreeSet(aVar);
            this.f138824m = aVar;
        }
        this.f138823l = i11;
        this.f138822k.set(0);
    }

    public C37691c(Collection<AbstractC37394d> collection) {
        this.f138822k = new AtomicInteger(0);
        this.f138823l = 0;
        this.f138826o = new Object();
        m154808m(collection);
    }

    public C37691c(boolean z11) {
        this(0, z11);
    }
}
