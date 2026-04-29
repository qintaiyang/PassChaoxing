package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractC35386j;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39459h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.builders.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35362d<E> extends AbstractC35386j<E> implements Set<E>, InterfaceC39459h {

    /* renamed from: a */
    @NotNull
    public final MapBuilder<E, ?> f133410a;

    public C35362d(@NotNull MapBuilder<E, ?> backing) {
        C35645f0.m144276p(backing, "backing");
        this.f133410a = backing;
    }

    @Override // kotlin.collections.AbstractC35386j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f133410a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f133410a.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractC35386j
    public int getSize() {
        return this.f133410a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f133410a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<E> iterator() {
        return this.f133410a.keysIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f133410a.removeKey$kotlin_stdlib(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        this.f133410a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        this.f133410a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(elements);
    }
}
