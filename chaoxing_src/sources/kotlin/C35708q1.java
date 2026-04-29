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
@InterfaceC35673t0({"SMAP\nUByteArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UByteArray.kt\nkotlin/UByteArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1740#2,3:83\n*S KotlinDebug\n*F\n+ 1 UByteArray.kt\nkotlin/UByteArray\n*L\n58#1:83,3\n*E\n"})
@InterfaceC38923h
@InterfaceC35332b1(version = "1.3")
@InterfaceC36755w
/* renamed from: kotlin.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35708q1 implements Collection<C35705p1>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final byte[] f133767a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.q1$a */
    public static final class a implements Iterator<C35705p1>, InterfaceC39452a {

        /* renamed from: a */
        @NotNull
        public final byte[] f133768a;

        /* renamed from: b */
        public int f133769b;

        public a(@NotNull byte[] array) {
            C35645f0.m144276p(array, "array");
            this.f133768a = array;
        }

        /* renamed from: a */
        public byte m144747a() {
            int i11 = this.f133769b;
            byte[] bArr = this.f133768a;
            if (i11 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f133769b));
            }
            this.f133769b = i11 + 1;
            return C35705p1.m144704j(bArr[i11]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f133769b < this.f133768a.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C35705p1 next() {
            return C35705p1.m144691b(m144747a());
        }
    }

    /* renamed from: s */
    public static int m144736s(byte[] bArr) {
        return bArr.length;
    }

    /* renamed from: w */
    public static boolean m144739w(byte[] bArr) {
        return bArr.length == 0;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C35674u.m144434a(this);
    }

    /* renamed from: c */
    public static final /* synthetic */ C35708q1 m144728c(byte[] bArr) {
        return new C35708q1(bArr);
    }

    @NotNull
    /* renamed from: d */
    public static byte[] m144729d(int i11) {
        return m144730h(new byte[i11]);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static byte[] m144730h(@NotNull byte[] storage) {
        C35645f0.m144276p(storage, "storage");
        return storage;
    }

    /* renamed from: l */
    public static boolean m144732l(byte[] bArr, @NotNull Collection<C35705p1> elements) {
        C35645f0.m144276p(elements, "elements");
        Collection<C35705p1> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C35705p1) || !C35340a0.m142253v8(bArr, ((C35705p1) obj).m144727o0())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m144733m(byte[] bArr, Object obj) {
        return (obj instanceof C35708q1) && C35645f0.m144267g(bArr, ((C35708q1) obj).m144743A());
    }

    /* renamed from: o */
    public static final byte m144735o(byte[] bArr, int i11) {
        return C35705p1.m144704j(bArr[i11]);
    }

    @NotNull
    /* renamed from: x */
    public static Iterator<C35705p1> m144740x(byte[] bArr) {
        return new a(bArr);
    }

    /* renamed from: y */
    public static final void m144741y(byte[] bArr, int i11, byte b11) {
        bArr[i11] = b11;
    }

    /* renamed from: z */
    public static String m144742z(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    /* renamed from: A */
    public final /* synthetic */ byte[] m144743A() {
        return this.f133767a;
    }

    /* renamed from: a */
    public boolean m144744a(byte b11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C35705p1 c35705p1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C35705p1> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C35705p1) {
            return m144745i(((C35705p1) obj).m144727o0());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        return m144732l(this.f133767a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m144733m(this.f133767a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m144738u(this.f133767a);
    }

    /* renamed from: i */
    public boolean m144745i(byte b11) {
        return m144731k(this.f133767a, b11);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m144739w(this.f133767a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<C35705p1> iterator() {
        return m144740x(this.f133767a);
    }

    @Override // java.util.Collection
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m144736s(this.f133767a);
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
        return m144742z(this.f133767a);
    }

    @InterfaceC36762y0
    public /* synthetic */ C35708q1(byte[] bArr) {
        this.f133767a = bArr;
    }

    /* renamed from: k */
    public static boolean m144731k(byte[] bArr, byte b11) {
        return C35340a0.m142253v8(bArr, b11);
    }

    /* renamed from: n */
    public static final boolean m144734n(byte[] bArr, byte[] bArr2) {
        return C35645f0.m144267g(bArr, bArr2);
    }

    /* renamed from: u */
    public static int m144738u(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    @InterfaceC36762y0
    /* renamed from: t */
    public static /* synthetic */ void m144737t() {
    }
}
