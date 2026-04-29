package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.collections.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35389k<E> extends AbstractC35343b<E> implements Set<E>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public static final a f133435a = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: a */
        public final boolean m142593a(@NotNull Set<?> c11, @NotNull Set<?> other) {
            C35645f0.m144276p(c11, "c");
            C35645f0.m144276p(other, "other");
            if (c11.size() != other.size()) {
                return false;
            }
            return c11.containsAll(other);
        }

        /* renamed from: b */
        public final int m142594b(@NotNull Collection<?> c11) {
            C35645f0.m144276p(c11, "c");
            Iterator<?> it = c11.iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode += next != null ? next.hashCode() : 0;
            }
            return iHashCode;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            return f133435a.m142593a(this, (Set) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return f133435a.m142594b(this);
    }

    @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
