package com.networkbench.agent.impl.fragmentadapt;

import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29377h<T> implements Set<T> {

    /* renamed from: a */
    private static final Object f110995a = new Object();

    /* renamed from: b */
    private transient WeakHashMap<T, Object> f110996b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.fragmentadapt.h$a */
    public static class a<E> implements Iterator<E> {

        /* renamed from: a */
        private static a f110997a = new a();

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            throw new UnsupportedOperationException("EmptyIterator should not call this method directly");
        }

        private a() {
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.fragmentadapt.h$b */
    public static class b<E> implements Iterator<E> {

        /* renamed from: a */
        private final Iterator<WeakReference<E>> f110998a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f110998a.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.f110998a.next().get();
        }

        private b(Iterator<WeakReference<E>> it) {
            this.f110998a = it;
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException("method toArray() not supported");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(T t11) {
        if (t11 == null) {
            throw new IllegalArgumentException("The argument t can't be null");
        }
        if (this.f110996b == null) {
            this.f110996b = new WeakHashMap<>();
        }
        return this.f110996b.put(t11, f110995a) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("method addAll not supported now");
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        WeakHashMap<T, Object> weakHashMap = this.f110996b;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        throw new UnsupportedOperationException("method containsAll not supported");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("method removeAll not supported now");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("method retainAll not supported now");
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        WeakHashMap<T, Object> weakHashMap = this.f110996b;
        if (weakHashMap == null) {
            return 0;
        }
        return weakHashMap.size();
    }

    @Override // java.util.Set, java.util.Collection
    public <T1> T1[] toArray(T1[] t1Arr) {
        throw new UnsupportedOperationException("method toArray(T[] a) not supported");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        if (!isEmpty() && obj != null) {
            return this.f110996b.containsKey(obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        if (isEmpty()) {
            return a.f110997a;
        }
        return this.f110996b.keySet().iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        if (!isEmpty() && obj != null && this.f110996b.remove(obj) == f110995a) {
            return true;
        }
        return false;
    }
}
