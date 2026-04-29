package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.internal.InterfaceC37083z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nThreadSafeHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n28#2,4:169\n28#2,4:174\n28#2,4:179\n28#2,4:184\n28#2,4:189\n28#2,4:194\n28#2,4:199\n28#2,4:204\n20#3:173\n20#3:178\n20#3:183\n20#3:188\n20#3:193\n20#3:198\n20#3:203\n20#3:208\n1#4:209\n*S KotlinDebug\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n35#1:169,4\n42#1:174,4\n50#1:179,4\n52#1:184,4\n60#1:189,4\n69#1:194,4\n72#1:199,4\n81#1:204,4\n35#1:173\n42#1:178\n50#1:183\n52#1:188\n60#1:193\n69#1:198\n72#1:203\n81#1:208\n*E\n"})
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.internal.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37081y0<T extends InterfaceC37083z0 & Comparable<? super T>> {

    /* renamed from: b */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137263b = AtomicIntegerFieldUpdater.newUpdater(C37081y0.class, "_size");

    @InterfaceC38939x
    private volatile int _size;

    /* renamed from: a */
    @Nullable
    public T[] f137264a;

    /* renamed from: b */
    public final void m152630b(@NotNull T t11) {
        synchronized (this) {
            m152629a(t11);
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    /* renamed from: c */
    public final boolean m152631c(@NotNull T t11, @NotNull InterfaceC39210l<? super T, Boolean> interfaceC39210l) {
        boolean z11;
        synchronized (this) {
            try {
                if (interfaceC39210l.invoke(m152634f()).booleanValue()) {
                    m152629a(t11);
                    z11 = true;
                } else {
                    z11 = false;
                }
                C35639c0.m144233d(1);
            } catch (Throwable th2) {
                C35639c0.m144233d(1);
                C35639c0.m144232c(1);
                throw th2;
            }
        }
        C35639c0.m144232c(1);
        return z11;
    }

    /* renamed from: d */
    public final void m152632d() {
        synchronized (this) {
            try {
                T[] tArr = this.f137264a;
                if (tArr != null) {
                    C35407q.m142954V1(tArr, null, 0, 0, 6, null);
                }
                f137263b.set(this, 0);
                C35487h2 c35487h2 = C35487h2.f133515a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Nullable
    /* renamed from: e */
    public final T m152633e(@NotNull InterfaceC39210l<? super T, Boolean> interfaceC39210l) {
        T t11;
        synchronized (this) {
            try {
                int iM152635g = m152635g();
                int i11 = 0;
                while (true) {
                    t11 = null;
                    if (i11 >= iM152635g) {
                        break;
                    }
                    T[] tArr = this.f137264a;
                    if (tArr != null) {
                        t11 = (Object) tArr[i11];
                    }
                    C35645f0.m144273m(t11);
                    if (interfaceC39210l.invoke(t11).booleanValue()) {
                        break;
                    }
                    i11++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }

    @Nullable
    /* renamed from: i */
    public final T m152637i() {
        T t11;
        synchronized (this) {
            t11 = (T) m152634f();
        }
        return t11;
    }

    /* renamed from: k */
    public final boolean m152639k(@NotNull T t11) {
        boolean z11;
        synchronized (this) {
            if (t11.getHeap() == null) {
                z11 = false;
            } else {
                m152640l(t11.getIndex());
                z11 = true;
            }
        }
        return z11;
    }

    @Nullable
    /* renamed from: m */
    public final T m152641m(@NotNull InterfaceC39210l<? super T, Boolean> interfaceC39210l) {
        synchronized (this) {
            try {
                InterfaceC37083z0 interfaceC37083z0M152634f = m152634f();
                T t11 = null;
                if (interfaceC37083z0M152634f == null) {
                    C35639c0.m144233d(2);
                    C35639c0.m144232c(2);
                    return null;
                }
                if (interfaceC39210l.invoke(interfaceC37083z0M152634f).booleanValue()) {
                    t11 = (T) m152640l(0);
                }
                C35639c0.m144233d(1);
                C35639c0.m144232c(1);
                return t11;
            } catch (Throwable th2) {
                C35639c0.m144233d(1);
                C35639c0.m144232c(1);
                throw th2;
            }
        }
    }

    @Nullable
    /* renamed from: n */
    public final T m152642n() {
        T t11;
        synchronized (this) {
            t11 = m152635g() > 0 ? (T) m152640l(0) : null;
        }
        return t11;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: f */
    public final T m152634f() {
        T[] tArr = this.f137264a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: g */
    public final int m152635g() {
        return f137263b.get(this);
    }

    /* renamed from: j */
    public final T[] m152638j() {
        T[] tArr = this.f137264a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new InterfaceC37083z0[4];
            this.f137264a = tArr2;
            return tArr2;
        }
        if (m152635g() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, m152635g() * 2);
        C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((InterfaceC37083z0[]) objArrCopyOf);
        this.f137264a = tArr3;
        return tArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @InterfaceC36762y0
    @NotNull
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T m152640l(int i11) {
        T[] tArr = this.f137264a;
        C35645f0.m144273m(tArr);
        m152643o(m152635g() - 1);
        if (i11 < m152635g()) {
            m152646r(i11, m152635g());
            int i12 = (i11 - 1) / 2;
            if (i11 > 0) {
                T t11 = tArr[i11];
                C35645f0.m144273m(t11);
                T t12 = tArr[i12];
                C35645f0.m144273m(t12);
                if (((Comparable) t11).compareTo(t12) < 0) {
                    m152646r(i11, i12);
                    m152645q(i12);
                } else {
                    m152644p(i11);
                }
            }
        }
        T t13 = tArr[m152635g()];
        C35645f0.m144273m(t13);
        t13.setHeap(null);
        t13.setIndex(-1);
        tArr[m152635g()] = null;
        return t13;
    }

    /* renamed from: o */
    public final void m152643o(int i11) {
        f137263b.set(this, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m152644p(int i11) {
        while (true) {
            int i12 = i11 * 2;
            int i13 = i12 + 1;
            if (i13 >= m152635g()) {
                return;
            }
            T[] tArr = this.f137264a;
            C35645f0.m144273m(tArr);
            int i14 = i12 + 2;
            if (i14 < m152635g()) {
                T t11 = tArr[i14];
                C35645f0.m144273m(t11);
                T t12 = tArr[i13];
                C35645f0.m144273m(t12);
                if (((Comparable) t11).compareTo(t12) >= 0) {
                    i14 = i13;
                }
            }
            T t13 = tArr[i11];
            C35645f0.m144273m(t13);
            T t14 = tArr[i14];
            C35645f0.m144273m(t14);
            if (((Comparable) t13).compareTo(t14) <= 0) {
                return;
            }
            m152646r(i11, i14);
            i11 = i14;
        }
    }

    /* renamed from: q */
    public final void m152645q(int i11) {
        while (i11 > 0) {
            T[] tArr = this.f137264a;
            C35645f0.m144273m(tArr);
            int i12 = (i11 - 1) / 2;
            T t11 = tArr[i12];
            C35645f0.m144273m(t11);
            T t12 = tArr[i11];
            C35645f0.m144273m(t12);
            if (((Comparable) t11).compareTo(t12) <= 0) {
                return;
            }
            m152646r(i11, i12);
            i11 = i12;
        }
    }

    /* renamed from: r */
    public final void m152646r(int i11, int i12) {
        T[] tArr = this.f137264a;
        C35645f0.m144273m(tArr);
        T t11 = tArr[i12];
        C35645f0.m144273m(t11);
        T t12 = tArr[i11];
        C35645f0.m144273m(t12);
        tArr[i11] = t11;
        tArr[i12] = t12;
        t11.setIndex(i11);
        t12.setIndex(i12);
    }

    @InterfaceC36762y0
    /* renamed from: a */
    public final void m152629a(@NotNull T t11) {
        t11.setHeap(this);
        InterfaceC37083z0[] interfaceC37083z0ArrM152638j = m152638j();
        int iM152635g = m152635g();
        m152643o(iM152635g + 1);
        interfaceC37083z0ArrM152638j[iM152635g] = t11;
        t11.setIndex(iM152635g);
        m152645q(iM152635g);
    }

    /* renamed from: h */
    public final boolean m152636h() {
        if (m152635g() == 0) {
            return true;
        }
        return false;
    }
}
