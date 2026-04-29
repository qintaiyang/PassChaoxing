package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n204#1:208\n204#1:209\n204#1:210\n1#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n106#1:208\n175#1:209\n188#1:210\n*E\n"})
/* renamed from: kotlin.collections.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35415s1<T> extends AbstractC35368d<T> implements RandomAccess {

    /* renamed from: a */
    @NotNull
    public final Object[] f133470a;

    /* renamed from: b */
    public final int f133471b;

    /* renamed from: c */
    public int f133472c;

    /* renamed from: d */
    public int f133473d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n+ 2 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n1#1,206:1\n204#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n*L\n121#1:207\n*E\n"})
    /* renamed from: kotlin.collections.s1$a */
    public static final class a extends AbstractC35364c<T> {

        /* renamed from: c */
        public int f133474c;

        /* renamed from: d */
        public int f133475d;

        /* renamed from: e */
        public final /* synthetic */ C35415s1<T> f133476e;

        public a(C35415s1<T> c35415s1) {
            this.f133476e = c35415s1;
            this.f133474c = c35415s1.size();
            this.f133475d = c35415s1.f133472c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.AbstractC35364c
        /* renamed from: a */
        public void mo142463a() {
            if (this.f133474c == 0) {
                m142464c();
                return;
            }
            m142465d(this.f133476e.f133470a[this.f133475d]);
            this.f133475d = (this.f133475d + 1) % this.f133476e.f133471b;
            this.f133474c--;
        }
    }

    public C35415s1(@NotNull Object[] buffer, int i11) {
        C35645f0.m144276p(buffer, "buffer");
        this.f133470a = buffer;
        if (i11 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i11).toString());
        }
        if (i11 <= buffer.length) {
            this.f133471b = buffer.length;
            this.f133473d = i11;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i11 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    /* renamed from: m */
    public final int m143417m(int i11, int i12) {
        return (i11 + i12) % this.f133471b;
    }

    @Override // kotlin.collections.AbstractC35343b, java.util.Collection
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        int length = array.length;
        Object[] objArr = array;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(array, size());
            C35645f0.m144275o(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = this.f133472c; i12 < size && i13 < this.f133471b; i13++) {
            objArr[i12] = this.f133470a[i13];
            i12++;
        }
        while (i12 < size) {
            objArr[i12] = this.f133470a[i11];
            i12++;
            i11++;
        }
        return (T[]) C35378g0.m142520o(size, objArr);
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public T get(int i11) {
        AbstractC35368d.Companion.m142476b(i11, size());
        return (T) this.f133470a[(this.f133472c + i11) % this.f133471b];
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
    public int getSize() {
        return this.f133473d;
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: l */
    public final C35415s1<T> m143416l(int i11) {
        Object[] array;
        int i12 = this.f133471b;
        int iM168251B = C41577u.m168251B(i12 + (i12 >> 1) + 1, i11);
        if (this.f133472c == 0) {
            array = Arrays.copyOf(this.f133470a, iM168251B);
            C35645f0.m144275o(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iM168251B]);
        }
        return new C35415s1<>(array, size());
    }

    /* renamed from: o */
    public final void m143419o(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i11).toString());
        }
        if (i11 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i11 + ", size = " + size()).toString());
        }
        if (i11 > 0) {
            int i12 = this.f133472c;
            int i13 = (i12 + i11) % this.f133471b;
            if (i12 > i13) {
                C35407q.m142901M1(this.f133470a, null, i12, this.f133471b);
                C35407q.m142901M1(this.f133470a, null, 0, i13);
            } else {
                C35407q.m142901M1(this.f133470a, null, i12, i13);
            }
            this.f133472c = i13;
            this.f133473d = size() - i11;
        }
    }

    /* renamed from: k */
    public final void m143415k(T t11) {
        if (!m143418n()) {
            this.f133470a[(this.f133472c + size()) % this.f133471b] = t11;
            this.f133473d = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    /* renamed from: n */
    public final boolean m143418n() {
        if (size() == this.f133471b) {
            return true;
        }
        return false;
    }

    public C35415s1(int i11) {
        this(new Object[i11], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractC35343b, java.util.Collection
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
