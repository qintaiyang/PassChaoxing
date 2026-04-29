package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35412r1<T> extends AbstractC35368d<T> {

    /* renamed from: a */
    @NotNull
    public final List<T> f133466a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.r1$a */
    public static final class a implements ListIterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final ListIterator<T> f133467a;

        /* renamed from: b */
        public final /* synthetic */ C35412r1<T> f133468b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C35412r1<? extends T> c35412r1, int i11) {
            this.f133468b = c35412r1;
            this.f133467a = c35412r1.f133466a.listIterator(C35399n0.m142791g1(c35412r1, i11));
        }

        /* renamed from: a */
        public final ListIterator<T> m143411a() {
            return this.f133467a;
        }

        @Override // java.util.ListIterator
        public void add(T t11) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f133467a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f133467a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            return this.f133467a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C35399n0.m142790f1(this.f133468b, this.f133467a.previousIndex());
        }

        @Override // java.util.ListIterator
        public T previous() {
            return this.f133467a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C35399n0.m142790f1(this.f133468b, this.f133467a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(T t11) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C35412r1(@NotNull List<? extends T> delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f133466a = delegate;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public T get(int i11) {
        return this.f133466a.get(C35399n0.m142789e1(this, i11));
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
    public int getSize() {
        return this.f133466a.size();
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    @NotNull
    public ListIterator<T> listIterator(int i11) {
        return new a(this, i11);
    }
}
