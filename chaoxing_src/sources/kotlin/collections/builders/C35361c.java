package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.builders.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35361c<K, V> extends AbstractC35359a<Map.Entry<K, V>, K, V> {

    /* renamed from: a */
    @NotNull
    public final MapBuilder<K, V> f133409a;

    public C35361c(@NotNull MapBuilder<K, V> backing) {
        C35645f0.m144276p(backing, "backing");
        this.f133409a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends Map.Entry<K, V>> elements) {
        C35645f0.m144276p(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.collections.builders.AbstractC35359a
    /* renamed from: c */
    public boolean mo142447c(@NotNull Map.Entry<? extends K, ? extends V> element) {
        C35645f0.m144276p(element, "element");
        return this.f133409a.containsEntry$kotlin_stdlib(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f133409a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        return this.f133409a.containsAllEntries$kotlin_stdlib(elements);
    }

    @Override // kotlin.collections.builders.AbstractC35359a
    /* renamed from: d */
    public boolean mo142448d(@NotNull Map.Entry<K, V> element) {
        C35645f0.m144276p(element, "element");
        return this.f133409a.removeEntry$kotlin_stdlib(element);
    }

    @Override // kotlin.collections.AbstractC35386j
    public int getSize() {
        return this.f133409a.size();
    }

    @Override // kotlin.collections.AbstractC35386j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean add(@NotNull Map.Entry<K, V> element) {
        C35645f0.m144276p(element, "element");
        throw new UnsupportedOperationException();
    }

    @NotNull
    /* renamed from: i */
    public final MapBuilder<K, V> m142460i() {
        return this.f133409a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f133409a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.f133409a.entriesIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        this.f133409a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        this.f133409a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(elements);
    }
}
