package kotlin.reflect.jvm.internal.impl.utils;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.C35340a0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import r50.InterfaceC39455d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36556f<T> extends AbstractSet<T> {

    /* renamed from: c */
    @NotNull
    public static final b f136268c = new b(null);

    /* renamed from: a */
    @Nullable
    public Object f136269a;

    /* renamed from: b */
    public int f136270b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.f$a */
    public static final class a<T> implements Iterator<T>, InterfaceC39455d {

        /* renamed from: a */
        @NotNull
        public final Iterator<T> f136271a;

        public a(@NotNull T[] array) {
            C35645f0.m144276p(array, "array");
            this.f136271a = C35648h.m144289a(array);
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136271a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f136271a.next();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.f$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final <T> C36556f<T> m149144a() {
            return new C36556f<>(null);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final <T> C36556f<T> m149145b(@NotNull Collection<? extends T> set) {
            C35645f0.m144276p(set, "set");
            C36556f<T> c36556f = new C36556f<>(null);
            c36556f.addAll(set);
            return c36556f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.f$c */
    public static final class c<T> implements Iterator<T>, InterfaceC39455d {

        /* renamed from: a */
        public final T f136272a;

        /* renamed from: b */
        public boolean f136273b = true;

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136273b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f136273b) {
                throw new NoSuchElementException();
            }
            this.f136273b = false;
            return this.f136272a;
        }

        public c(T t11) {
            this.f136272a = t11;
        }
    }

    public /* synthetic */ C36556f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f136269a = null;
        m149142d(0);
    }

    public C36556f() {
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: a */
    public static final <T> C36556f<T> m149140a() {
        return f136268c.m149144a();
    }

    /* renamed from: c */
    public int m149141c() {
        return this.f136270b;
    }

    /* renamed from: d */
    public void m149142d(int i11) {
        this.f136270b = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.AbstractCollection, java.util.LinkedHashSet] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t11) {
        Object[] objArr;
        if (size() == 0) {
            this.f136269a = t11;
        } else if (size() == 1) {
            if (C35645f0.m144267g(this.f136269a, t11)) {
                return false;
            }
            this.f136269a = new Object[]{this.f136269a, t11};
        } else if (size() < 5) {
            Object obj = this.f136269a;
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr2 = (Object[]) obj;
            if (C35340a0.m140778B8(objArr2, t11)) {
                return false;
            }
            if (size() == 4) {
                ?? M143440o = C35424v1.m143440o(Arrays.copyOf(objArr2, objArr2.length));
                M143440o.add(t11);
                objArr = M143440o;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, size() + 1);
                C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                objArrCopyOf[objArrCopyOf.length - 1] = t11;
                objArr = objArrCopyOf;
            }
            this.f136269a = objArr;
        } else {
            Object obj2 = this.f136269a;
            C35645f0.m144274n(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!C35679w0.m144484o(obj2).add(t11)) {
                return false;
            }
        }
        m149142d(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return C35645f0.m144267g(this.f136269a, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f136269a;
            C35645f0.m144274n(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return C35340a0.m140778B8((Object[]) obj2, obj);
        }
        Object obj3 = this.f136269a;
        C35645f0.m144274n(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new c(this.f136269a);
        }
        if (size() < 5) {
            Object obj = this.f136269a;
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f136269a;
        C35645f0.m144274n(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return C35679w0.m144484o(obj2).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m149141c();
    }
}
