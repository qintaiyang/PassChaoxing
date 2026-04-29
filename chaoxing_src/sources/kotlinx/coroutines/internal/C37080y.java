package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001a0.AbstractC0000a;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLockFreeTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n+ 2 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n299#2,3:309\n299#2,3:312\n299#2,3:315\n299#2,3:318\n299#2,3:321\n299#2,3:325\n299#2,3:328\n1#3:324\n*S KotlinDebug\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n*L\n91#1:309,3\n92#1:312,3\n107#1:315,3\n167#1:318,3\n200#1:321,3\n231#1:325,3\n247#1:328,3\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37080y<E> {

    /* renamed from: h */
    public static final int f137242h = 8;

    /* renamed from: i */
    public static final int f137243i = 30;

    /* renamed from: j */
    public static final int f137244j = 1073741823;

    /* renamed from: k */
    public static final int f137245k = 0;

    /* renamed from: l */
    public static final long f137246l = 1073741823;

    /* renamed from: m */
    public static final int f137247m = 30;

    /* renamed from: n */
    public static final long f137248n = 1152921503533105152L;

    /* renamed from: o */
    public static final int f137249o = 60;

    /* renamed from: p */
    public static final long f137250p = 1152921504606846976L;

    /* renamed from: q */
    public static final int f137251q = 61;

    /* renamed from: r */
    public static final long f137252r = 2305843009213693952L;

    /* renamed from: s */
    public static final int f137253s = 1024;

    /* renamed from: u */
    public static final int f137255u = 0;

    /* renamed from: v */
    public static final int f137256v = 1;

    /* renamed from: w */
    public static final int f137257w = 2;

    @InterfaceC38939x
    @Nullable
    private volatile Object _next;

    @InterfaceC38939x
    private volatile long _state;

    /* renamed from: a */
    public final int f137258a;

    /* renamed from: b */
    public final boolean f137259b;

    /* renamed from: c */
    public final int f137260c;

    /* renamed from: d */
    @NotNull
    public final AtomicReferenceArray f137261d;

    /* renamed from: e */
    @NotNull
    public static final a f137239e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137240f = AtomicReferenceFieldUpdater.newUpdater(C37080y.class, Object.class, "_next");

    /* renamed from: g */
    @NotNull
    public static final AtomicLongFieldUpdater f137241g = AtomicLongFieldUpdater.newUpdater(C37080y.class, "_state");

    /* renamed from: t */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137254t = new C37063p0("REMOVE_FROZEN");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.internal.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public final long m152628e(long j11, long j12) {
            return j11 & (~j12);
        }

        public a() {
        }

        /* renamed from: a */
        public final int m152624a(long j11) {
            return (j11 & C37080y.f137252r) != 0 ? 2 : 1;
        }

        /* renamed from: b */
        public final long m152625b(long j11, int i11) {
            return m152628e(j11, C37080y.f137246l) | i11;
        }

        /* renamed from: d */
        public final <T> T m152627d(long j11, @NotNull InterfaceC39214p<? super Integer, ? super Integer, ? extends T> interfaceC39214p) {
            return interfaceC39214p.invoke(Integer.valueOf((int) (C37080y.f137246l & j11)), Integer.valueOf((int) ((j11 & C37080y.f137248n) >> 30)));
        }

        /* renamed from: c */
        public final long m152626c(long j11, int i11) {
            return m152628e(j11, C37080y.f137248n) | (i11 << 30);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.internal.y$b */
    public static final class b {

        /* renamed from: a */
        @InterfaceC38922g
        public final int f137262a;

        public b(int i11) {
            this.f137262a = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        return 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m152607a(@NotNull E e11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137241g;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j11) != 0) {
                return f137239e.m152624a(j11);
            }
            int i11 = (int) (f137246l & j11);
            int i12 = (int) ((f137248n & j11) >> 30);
            int i13 = this.f137260c;
            if (((i12 + 2) & i13) == (i11 & i13)) {
                return 1;
            }
            if (!this.f137259b && this.f137261d.get(i12 & i13) != null) {
                int i14 = this.f137258a;
                if (i14 < 1024 || ((i12 - i11) & 1073741823) > (i14 >> 1)) {
                    break;
                }
            } else if (f137241g.compareAndSet(this, j11, f137239e.m152626c(j11, (i12 + 1) & 1073741823))) {
                this.f137261d.set(i12 & i13, e11);
                C37080y<E> c37080yM152611e = this;
                while ((f137241g.get(c37080yM152611e) & f137250p) != 0 && (c37080yM152611e = c37080yM152611e.m152619m().m152611e(i12, e11)) != null) {
                }
                return 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C37080y<E> m152608b(long j11) {
        C37080y<E> c37080y = new C37080y<>(this.f137258a * 2, this.f137259b);
        int i11 = (int) (f137246l & j11);
        int i12 = (int) ((f137248n & j11) >> 30);
        while (true) {
            int i13 = this.f137260c;
            if ((i11 & i13) == (i12 & i13)) {
                f137241g.set(c37080y, f137239e.m152628e(j11, f137250p));
                return c37080y;
            }
            Object bVar = this.f137261d.get(i13 & i11);
            if (bVar == null) {
                bVar = new b(i11);
            }
            c37080y.f137261d.set(c37080y.f137260c & i11, bVar);
            i11++;
        }
    }

    /* renamed from: c */
    public final C37080y<E> m152609c(long j11) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137240f;
        while (true) {
            C37080y<E> c37080y = (C37080y) atomicReferenceFieldUpdater.get(this);
            if (c37080y != null) {
                return c37080y;
            }
            C0995a.m1537a(f137240f, this, null, m152608b(j11));
        }
    }

    /* renamed from: d */
    public final boolean m152610d() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137241g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & f137252r) != 0) {
                return true;
            }
            if ((f137250p & j11) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, f137252r | j11));
        return true;
    }

    /* renamed from: e */
    public final C37080y<E> m152611e(int i11, E e11) {
        Object obj = this.f137261d.get(this.f137260c & i11);
        if (!(obj instanceof b) || ((b) obj).f137262a != i11) {
            return null;
        }
        this.f137261d.set(i11 & this.f137260c, e11);
        return this;
    }

    /* renamed from: f */
    public final int m152612f() {
        long j11 = f137241g.get(this);
        return 1073741823 & (((int) ((j11 & f137248n) >> 30)) - ((int) (f137246l & j11)));
    }

    /* renamed from: g */
    public final boolean m152613g() {
        return (f137241g.get(this) & f137252r) != 0;
    }

    /* renamed from: h */
    public final boolean m152614h() {
        long j11 = f137241g.get(this);
        return ((int) (f137246l & j11)) == ((int) ((j11 & f137248n) >> 30));
    }

    @NotNull
    /* renamed from: k */
    public final <R> List<R> m152617k(@NotNull InterfaceC39210l<? super E, ? extends R> interfaceC39210l) {
        ArrayList arrayList = new ArrayList(this.f137258a);
        long j11 = f137241g.get(this);
        int i11 = (int) (f137246l & j11);
        int i12 = (int) ((j11 & f137248n) >> 30);
        while (true) {
            int i13 = this.f137260c;
            if ((i11 & i13) == (i12 & i13)) {
                return arrayList;
            }
            AbstractC0000a.a aVar = (Object) this.f137261d.get(i13 & i11);
            if (aVar != null && !(aVar instanceof b)) {
                arrayList.add(interfaceC39210l.invoke(aVar));
            }
            i11++;
        }
    }

    /* renamed from: l */
    public final long m152618l() {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137241g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & f137250p) != 0) {
                return j11;
            }
            j12 = f137250p | j11;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, j12));
        return j12;
    }

    @Nullable
    /* renamed from: n */
    public final Object m152620n() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137241g;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if ((f137250p & j11) != 0) {
                return f137254t;
            }
            int i11 = (int) (f137246l & j11);
            int i12 = (int) ((f137248n & j11) >> 30);
            int i13 = this.f137260c;
            if ((i12 & i13) == (i11 & i13)) {
                return null;
            }
            Object obj = this.f137261d.get(i13 & i11);
            if (obj == null) {
                if (this.f137259b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i14 = (i11 + 1) & 1073741823;
                if (f137241g.compareAndSet(this, j11, f137239e.m152625b(j11, i14))) {
                    this.f137261d.set(this.f137260c & i11, null);
                    return obj;
                }
                if (this.f137259b) {
                    C37080y<E> c37080yM152621o = this;
                    do {
                        c37080yM152621o = c37080yM152621o.m152621o(i11, i14);
                    } while (c37080yM152621o != null);
                    return obj;
                }
            }
        }
    }

    /* renamed from: o */
    public final C37080y<E> m152621o(int i11, int i12) {
        long j11;
        int i13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137241g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            i13 = (int) (f137246l & j11);
            if ((f137250p & j11) != 0) {
                return m152619m();
            }
        } while (!f137241g.compareAndSet(this, j11, f137239e.m152625b(j11, i12)));
        this.f137261d.set(this.f137260c & i13, null);
        return null;
    }

    public C37080y(int i11, boolean z11) {
        this.f137258a = i11;
        this.f137259b = z11;
        int i12 = i11 - 1;
        this.f137260c = i12;
        this.f137261d = new AtomicReferenceArray(i11);
        if (i12 <= 1073741823) {
            if ((i11 & i12) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    /* renamed from: i */
    public final void m152615i(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    /* renamed from: j */
    public final void m152616j(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    @NotNull
    /* renamed from: m */
    public final C37080y<E> m152619m() {
        return m152609c(m152618l());
    }

    /* renamed from: p */
    public final void m152622p(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, Long> interfaceC39210l, Object obj) {
        while (true) {
            long j11 = atomicLongFieldUpdater.get(obj);
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            Object obj2 = obj;
            if (atomicLongFieldUpdater2.compareAndSet(obj2, j11, interfaceC39210l.invoke(Long.valueOf(j11)).longValue())) {
                return;
            }
            atomicLongFieldUpdater = atomicLongFieldUpdater2;
            obj = obj2;
        }
    }

    /* renamed from: q */
    public final long m152623q(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, Long> interfaceC39210l, Object obj) {
        while (true) {
            long j11 = atomicLongFieldUpdater.get(obj);
            Long lInvoke = interfaceC39210l.invoke(Long.valueOf(j11));
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            Object obj2 = obj;
            if (atomicLongFieldUpdater2.compareAndSet(obj2, j11, lInvoke.longValue())) {
                return lInvoke.longValue();
            }
            atomicLongFieldUpdater = atomicLongFieldUpdater2;
            obj = obj2;
        }
    }
}
