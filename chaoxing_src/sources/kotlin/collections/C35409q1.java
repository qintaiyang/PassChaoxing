package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39457f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35409q1<T> extends AbstractC35380h<T> {

    /* renamed from: a */
    @NotNull
    public final List<T> f133459a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q1$a */
    public static final class a implements ListIterator<T>, InterfaceC39457f {

        /* renamed from: a */
        public final ListIterator<T> f133460a;

        /* renamed from: b */
        public final /* synthetic */ C35409q1<T> f133461b;

        public a(C35409q1<T> c35409q1, int i11) {
            this.f133461b = c35409q1;
            this.f133460a = c35409q1.f133459a.listIterator(C35399n0.m142791g1(c35409q1, i11));
        }

        /* renamed from: a */
        public final ListIterator<T> m143153a() {
            return this.f133460a;
        }

        @Override // java.util.ListIterator
        public void add(T t11) {
            this.f133460a.add(t11);
            this.f133460a.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f133460a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f133460a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            return this.f133460a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C35399n0.m142790f1(this.f133461b, this.f133460a.previousIndex());
        }

        @Override // java.util.ListIterator
        public T previous() {
            return this.f133460a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C35399n0.m142790f1(this.f133461b, this.f133460a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f133460a.remove();
        }

        @Override // java.util.ListIterator
        public void set(T t11) {
            this.f133460a.set(t11);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    public C35409q1(@NotNull List<T> delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f133459a = delegate;
    }

    @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
    public void add(int i11, T t11) {
        this.f133459a.add(C35399n0.m142791g1(this, i11), t11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f133459a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i11) {
        return this.f133459a.get(C35399n0.m142789e1(this, i11));
    }

    @Override // kotlin.collections.AbstractC35380h
    public int getSize() {
        return this.f133459a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<T> listIterator(int i11) {
        return new a(this, i11);
    }

    @Override // kotlin.collections.AbstractC35380h
    public T removeAt(int i11) {
        return this.f133459a.remove(C35399n0.m142789e1(this, i11));
    }

    @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
    public T set(int i11, T t11) {
        return this.f133459a.set(C35399n0.m142789e1(this, i11), t11);
    }
}
