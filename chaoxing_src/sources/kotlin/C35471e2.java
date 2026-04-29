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
@InterfaceC35673t0({"SMAP\nUShortArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1740#2,3:83\n*S KotlinDebug\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n*L\n58#1:83,3\n*E\n"})
@InterfaceC38923h
@InterfaceC35332b1(version = "1.3")
@InterfaceC36755w
/* renamed from: kotlin.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35471e2 implements Collection<C35467d2>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final short[] f133510a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.e2$a */
    public static final class a implements Iterator<C35467d2>, InterfaceC39452a {

        /* renamed from: a */
        @NotNull
        public final short[] f133511a;

        /* renamed from: b */
        public int f133512b;

        public a(@NotNull short[] array) {
            C35645f0.m144276p(array, "array");
            this.f133511a = array;
        }

        /* renamed from: a */
        public short m143648a() {
            int i11 = this.f133512b;
            short[] sArr = this.f133511a;
            if (i11 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f133512b));
            }
            this.f133512b = i11 + 1;
            return C35467d2.m143601j(sArr[i11]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f133512b < this.f133511a.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C35467d2 next() {
            return C35467d2.m143588b(m143648a());
        }
    }

    /* renamed from: s */
    public static int m143637s(short[] sArr) {
        return sArr.length;
    }

    /* renamed from: w */
    public static boolean m143640w(short[] sArr) {
        return sArr.length == 0;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C35674u.m144434a(this);
    }

    /* renamed from: c */
    public static final /* synthetic */ C35471e2 m143629c(short[] sArr) {
        return new C35471e2(sArr);
    }

    @NotNull
    /* renamed from: d */
    public static short[] m143630d(int i11) {
        return m143631h(new short[i11]);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static short[] m143631h(@NotNull short[] storage) {
        C35645f0.m144276p(storage, "storage");
        return storage;
    }

    /* renamed from: l */
    public static boolean m143633l(short[] sArr, @NotNull Collection<C35467d2> elements) {
        C35645f0.m144276p(elements, "elements");
        Collection<C35467d2> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C35467d2) || !C35340a0.m140810C8(sArr, ((C35467d2) obj).m143624o0())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m143634m(short[] sArr, Object obj) {
        return (obj instanceof C35471e2) && C35645f0.m144267g(sArr, ((C35471e2) obj).m143644A());
    }

    /* renamed from: o */
    public static final short m143636o(short[] sArr, int i11) {
        return C35467d2.m143601j(sArr[i11]);
    }

    @NotNull
    /* renamed from: x */
    public static Iterator<C35467d2> m143641x(short[] sArr) {
        return new a(sArr);
    }

    /* renamed from: y */
    public static final void m143642y(short[] sArr, int i11, short s11) {
        sArr[i11] = s11;
    }

    /* renamed from: z */
    public static String m143643z(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    /* renamed from: A */
    public final /* synthetic */ short[] m143644A() {
        return this.f133510a;
    }

    /* renamed from: a */
    public boolean m143645a(short s11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C35467d2 c35467d2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C35467d2> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C35467d2) {
            return m143646i(((C35467d2) obj).m143624o0());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        return m143633l(this.f133510a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m143634m(this.f133510a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m143639u(this.f133510a);
    }

    /* renamed from: i */
    public boolean m143646i(short s11) {
        return m143632k(this.f133510a, s11);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m143640w(this.f133510a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<C35467d2> iterator() {
        return m143641x(this.f133510a);
    }

    @Override // java.util.Collection
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m143637s(this.f133510a);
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
        return m143643z(this.f133510a);
    }

    @InterfaceC36762y0
    public /* synthetic */ C35471e2(short[] sArr) {
        this.f133510a = sArr;
    }

    /* renamed from: k */
    public static boolean m143632k(short[] sArr, short s11) {
        return C35340a0.m140810C8(sArr, s11);
    }

    /* renamed from: n */
    public static final boolean m143635n(short[] sArr, short[] sArr2) {
        return C35645f0.m144267g(sArr, sArr2);
    }

    /* renamed from: u */
    public static int m143639u(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    @InterfaceC36762y0
    /* renamed from: t */
    public static /* synthetic */ void m143638t() {
    }
}
