package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35674u;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38923h;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nULongArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ULongArray.kt\nkotlin/ULongArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1740#2,3:83\n*S KotlinDebug\n*F\n+ 1 ULongArray.kt\nkotlin/ULongArray\n*L\n58#1:83,3\n*E\n"})
@InterfaceC38923h
@InterfaceC35332b1(version = "1.3")
@InterfaceC36755w
/* renamed from: kotlin.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36763y1 implements Collection<C36760x1>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final long[] f136665a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.y1$a */
    public static final class a implements Iterator<C36760x1>, InterfaceC39452a {

        /* renamed from: a */
        @NotNull
        public final long[] f136666a;

        /* renamed from: b */
        public int f136667b;

        public a(@NotNull long[] array) {
            C35645f0.m144276p(array, "array");
            this.f136666a = array;
        }

        /* renamed from: a */
        public long m151000a() {
            int i11 = this.f136667b;
            long[] jArr = this.f136666a;
            if (i11 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f136667b));
            }
            this.f136667b = i11 + 1;
            return C36760x1.m150955j(jArr[i11]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136667b < this.f136666a.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C36760x1 next() {
            return C36760x1.m150942b(m151000a());
        }
    }

    /* renamed from: s */
    public static int m150989s(long[] jArr) {
        return jArr.length;
    }

    /* renamed from: w */
    public static boolean m150992w(long[] jArr) {
        return jArr.length == 0;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C35674u.m144434a(this);
    }

    /* renamed from: c */
    public static final /* synthetic */ C36763y1 m150981c(long[] jArr) {
        return new C36763y1(jArr);
    }

    @NotNull
    /* renamed from: d */
    public static long[] m150982d(int i11) {
        return m150983h(new long[i11]);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static long[] m150983h(@NotNull long[] storage) {
        C35645f0.m144276p(storage, "storage");
        return storage;
    }

    /* renamed from: l */
    public static boolean m150985l(long[] jArr, @NotNull Collection<C36760x1> elements) {
        C35645f0.m144276p(elements, "elements");
        Collection<C36760x1> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C36760x1) || !C35340a0.m140746A8(jArr, ((C36760x1) obj).m150980q0())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m150986m(long[] jArr, Object obj) {
        return (obj instanceof C36763y1) && C35645f0.m144267g(jArr, ((C36763y1) obj).m150996A());
    }

    /* renamed from: o */
    public static final long m150988o(long[] jArr, int i11) {
        return C36760x1.m150955j(jArr[i11]);
    }

    @NotNull
    /* renamed from: x */
    public static Iterator<C36760x1> m150993x(long[] jArr) {
        return new a(jArr);
    }

    /* renamed from: y */
    public static final void m150994y(long[] jArr, int i11, long j11) {
        jArr[i11] = j11;
    }

    /* renamed from: z */
    public static String m150995z(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    /* renamed from: A */
    public final /* synthetic */ long[] m150996A() {
        return this.f136665a;
    }

    /* renamed from: a */
    public boolean m150997a(long j11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C36760x1 c36760x1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C36760x1> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C36760x1) {
            return m150998i(((C36760x1) obj).m150980q0());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        return m150985l(this.f136665a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m150986m(this.f136665a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m150991u(this.f136665a);
    }

    /* renamed from: i */
    public boolean m150998i(long j11) {
        return m150984k(this.f136665a, j11);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m150992w(this.f136665a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<C36760x1> iterator() {
        return m150993x(this.f136665a);
    }

    @Override // java.util.Collection
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m150989s(this.f136665a);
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
    public <T> T[] toArray(T[] array) {
        C35645f0.m144276p(array, "array");
        return (T[]) C35674u.m144435b(this, array);
    }

    public String toString() {
        return m150995z(this.f136665a);
    }

    @InterfaceC36762y0
    public /* synthetic */ C36763y1(long[] jArr) {
        this.f136665a = jArr;
    }

    /* renamed from: k */
    public static boolean m150984k(long[] jArr, long j11) {
        return C35340a0.m140746A8(jArr, j11);
    }

    /* renamed from: n */
    public static final boolean m150987n(long[] jArr, long[] jArr2) {
        return C35645f0.m144267g(jArr, jArr2);
    }

    /* renamed from: u */
    public static int m150991u(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    @InterfaceC36762y0
    /* renamed from: t */
    public static /* synthetic */ void m150990t() {
    }
}
