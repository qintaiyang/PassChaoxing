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
@InterfaceC35673t0({"SMAP\nUIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIntArray.kt\nkotlin/UIntArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1740#2,3:83\n*S KotlinDebug\n*F\n+ 1 UIntArray.kt\nkotlin/UIntArray\n*L\n58#1:83,3\n*E\n"})
@InterfaceC38923h
@InterfaceC35332b1(version = "1.3")
@InterfaceC36755w
/* renamed from: kotlin.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36744u1 implements Collection<C36649t1>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final int[] f136654a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.u1$a */
    public static final class a implements Iterator<C36649t1>, InterfaceC39452a {

        /* renamed from: a */
        @NotNull
        public final int[] f136655a;

        /* renamed from: b */
        public int f136656b;

        public a(@NotNull int[] array) {
            C35645f0.m144276p(array, "array");
            this.f136655a = array;
        }

        /* renamed from: a */
        public int m150859a() {
            int i11 = this.f136656b;
            int[] iArr = this.f136655a;
            if (i11 >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f136656b));
            }
            this.f136656b = i11 + 1;
            return C36649t1.m149667j(iArr[i11]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136656b < this.f136655a.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C36649t1 next() {
            return C36649t1.m149654b(m150859a());
        }
    }

    /* renamed from: s */
    public static int m150848s(int[] iArr) {
        return iArr.length;
    }

    /* renamed from: w */
    public static boolean m150851w(int[] iArr) {
        return iArr.length == 0;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C35674u.m144434a(this);
    }

    /* renamed from: c */
    public static final /* synthetic */ C36744u1 m150840c(int[] iArr) {
        return new C36744u1(iArr);
    }

    @NotNull
    /* renamed from: d */
    public static int[] m150841d(int i11) {
        return m150842h(new int[i11]);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static int[] m150842h(@NotNull int[] storage) {
        C35645f0.m144276p(storage, "storage");
        return storage;
    }

    /* renamed from: l */
    public static boolean m150844l(int[] iArr, @NotNull Collection<C36649t1> elements) {
        C35645f0.m144276p(elements, "elements");
        Collection<C36649t1> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C36649t1) || !C35340a0.m142381z8(iArr, ((C36649t1) obj).m149692q0())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m150845m(int[] iArr, Object obj) {
        return (obj instanceof C36744u1) && C35645f0.m144267g(iArr, ((C36744u1) obj).m150855A());
    }

    /* renamed from: o */
    public static final int m150847o(int[] iArr, int i11) {
        return C36649t1.m149667j(iArr[i11]);
    }

    @NotNull
    /* renamed from: x */
    public static Iterator<C36649t1> m150852x(int[] iArr) {
        return new a(iArr);
    }

    /* renamed from: y */
    public static final void m150853y(int[] iArr, int i11, int i12) {
        iArr[i11] = i12;
    }

    /* renamed from: z */
    public static String m150854z(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    /* renamed from: A */
    public final /* synthetic */ int[] m150855A() {
        return this.f136654a;
    }

    /* renamed from: a */
    public boolean m150856a(int i11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C36649t1 c36649t1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C36649t1> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C36649t1) {
            return m150857i(((C36649t1) obj).m149692q0());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        return m150844l(this.f136654a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m150845m(this.f136654a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m150850u(this.f136654a);
    }

    /* renamed from: i */
    public boolean m150857i(int i11) {
        return m150843k(this.f136654a, i11);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m150851w(this.f136654a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<C36649t1> iterator() {
        return m150852x(this.f136654a);
    }

    @Override // java.util.Collection
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m150848s(this.f136654a);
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
        return m150854z(this.f136654a);
    }

    @InterfaceC36762y0
    public /* synthetic */ C36744u1(int[] iArr) {
        this.f136654a = iArr;
    }

    /* renamed from: k */
    public static boolean m150843k(int[] iArr, int i11) {
        return C35340a0.m142381z8(iArr, i11);
    }

    /* renamed from: n */
    public static final boolean m150846n(int[] iArr, int[] iArr2) {
        return C35645f0.m144267g(iArr, iArr2);
    }

    /* renamed from: u */
    public static int m150850u(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    @InterfaceC36762y0
    /* renamed from: t */
    public static /* synthetic */ void m150849t() {
    }
}
