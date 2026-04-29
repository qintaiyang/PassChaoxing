package n60;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35674u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37881c implements Collection<AbstractC37880b>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final Set<AbstractC37880b> f139910a;

    @Override // java.util.Collection
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C37881c) && C35645f0.m144267g(this.f139910a, ((C37881c) obj).f139910a);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C35674u.m144434a(this);
    }

    /* renamed from: a */
    public boolean m155872a(@NotNull AbstractC37880b element) {
        C35645f0.m144276p(element, "element");
        return this.f139910a.contains(element);
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(AbstractC37880b abstractC37880b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends AbstractC37880b> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    /* renamed from: c */
    public final Set<AbstractC37880b> m155873c() {
        return this.f139910a;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof AbstractC37880b) {
            return m155872a((AbstractC37880b) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        C35645f0.m144276p(elements, "elements");
        return this.f139910a.containsAll(elements);
    }

    /* renamed from: d */
    public int m155874d() {
        return this.f139910a.size();
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f139910a.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f139910a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<AbstractC37880b> iterator() {
        return this.f139910a.iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super AbstractC37880b> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        C35645f0.m144276p(array, "array");
        return (T[]) C35674u.m144435b(this, array);
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m155874d();
    }

    @NotNull
    public String toString() {
        return C37879a.m155869a(this);
    }
}
