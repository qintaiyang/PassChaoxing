package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.C35674u;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/ArrayAsCollection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,527:1\n1740#2,3:528\n*S KotlinDebug\n*F\n+ 1 Collections.kt\nkotlin/collections/ArrayAsCollection\n*L\n65#1:528,3\n*E\n"})
/* renamed from: kotlin.collections.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35392l<T> implements Collection<T>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final T[] f133436a;

    /* renamed from: b */
    public final boolean f133437b;

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        C35645f0.m144276p(array, "array");
        return (T[]) C35674u.m144435b(this, array);
    }

    public C35392l(@NotNull T[] values, boolean z11) {
        C35645f0.m144276p(values, "values");
        this.f133436a = values;
        this.f133437b = z11;
    }

    /* renamed from: a */
    public int m142669a() {
        return this.f133436a.length;
    }

    @Override // java.util.Collection
    public boolean add(T t11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    /* renamed from: c */
    public final T[] m142670c() {
        return this.f133436a;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C35340a0.m140778B8(this.f133436a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        Collection<?> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m142671d() {
        return this.f133437b;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f133436a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return C35648h.m144289a(this.f133436a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    @NotNull
    public final Object[] toArray() {
        return C35378g0.m142514i(this.f133436a, this.f133437b);
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m142669a();
    }
}
