package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC35377g;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39453b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.builders.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35363e<V> extends AbstractC35377g<V> implements Collection<V>, InterfaceC39453b {

    /* renamed from: a */
    @NotNull
    public final MapBuilder<?, V> f133411a;

    public C35363e(@NotNull MapBuilder<?, V> backing) {
        C35645f0.m144276p(backing, "backing");
        this.f133411a = backing;
    }

    @Override // kotlin.collections.AbstractC35377g
    /* renamed from: a */
    public int mo142461a() {
        return this.f133411a.size();
    }

    @Override // kotlin.collections.AbstractC35377g, java.util.AbstractCollection, java.util.Collection
    public boolean add(V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(@NotNull Collection<? extends V> elements) {
        C35645f0.m144276p(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @NotNull
    /* renamed from: c */
    public final MapBuilder<?, V> m142462c() {
        return this.f133411a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f133411a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f133411a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f133411a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<V> iterator() {
        return this.f133411a.valuesIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f133411a.removeValue$kotlin_stdlib(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        this.f133411a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        this.f133411a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(elements);
    }
}
