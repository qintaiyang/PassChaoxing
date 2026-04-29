package kotlinx.coroutines.channels;

import h50.C33543a;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37113o3;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConflatedBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 5 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n*L\n1#1,119:1\n548#2,5:120\n514#2,6:125\n514#2,6:212\n548#2,5:218\n244#3:131\n269#3,10:132\n280#3,68:143\n3038#4:142\n269#5:211\n*S KotlinDebug\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n*L\n41#1:120,5\n53#1:125,6\n106#1:212,6\n109#1:218,5\n80#1:131\n80#1:132,10\n80#1:143,68\n80#1:142\n80#1:211\n*E\n"})
/* renamed from: kotlinx.coroutines.channels.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36820n<E> extends BufferedChannel<E> {

    /* renamed from: m */
    public final int f136806m;

    /* renamed from: n */
    @NotNull
    public final BufferOverflow f136807n;

    public /* synthetic */ C36820n(int i11, BufferOverflow bufferOverflow, InterfaceC39210l interfaceC39210l, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, bufferOverflow, (i12 & 4) != 0 ? null : interfaceC39210l);
    }

    /* renamed from: G1 */
    public static /* synthetic */ <E> Object m151605G1(C36820n<E> c36820n, E e11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionM152430d;
        Object objM151609K1 = c36820n.m151609K1(e11, true);
        if (!(objM151609K1 instanceof C36816j.a)) {
            return C35487h2.f133515a;
        }
        C36816j.m151507f(objM151609K1);
        InterfaceC39210l<E, C35487h2> interfaceC39210l = c36820n.f136734b;
        if (interfaceC39210l == null || (undeliveredElementExceptionM152430d = OnUndeliveredElementKt.m152430d(interfaceC39210l, e11, null, 2, null)) == null) {
            throw c36820n.m151300m0();
        }
        C36585s.m149258a(undeliveredElementExceptionM152430d, c36820n.m151300m0());
        throw undeliveredElementExceptionM152430d;
    }

    /* renamed from: H1 */
    public static /* synthetic */ <E> Object m151606H1(C36820n<E> c36820n, E e11, InterfaceC35446e<? super Boolean> interfaceC35446e) {
        Object objM151609K1 = c36820n.m151609K1(e11, true);
        if (objM151609K1 instanceof C36816j.c) {
            return C33543a.m135777a(false);
        }
        return C33543a.m135777a(true);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        return m151609K1(e11, false);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: s1 */
    public boolean mo151313s1() {
        return false;
    }

    public C36820n(int i11, @NotNull BufferOverflow bufferOverflow, @Nullable InterfaceC39210l<? super E, C35487h2> interfaceC39210l) {
        super(i11, interfaceC39210l);
        this.f136806m = i11;
        this.f136807n = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + C35661n0.m144339d(BufferedChannel.class).mo144418E() + " instead").toString());
        }
        if (i11 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i11 + " was specified").toString());
    }

    /* renamed from: J1 */
    public final Object m151608J1(E e11) {
        C36817k c36817kM151281b0;
        int i11;
        C36820n<E> c36820n;
        Object obj = BufferedChannelKt.f136755f;
        C36817k c36817k = (C36817k) BufferedChannel.f136728h.get(this);
        while (true) {
            long andIncrement = BufferedChannel.f136724d.getAndIncrement(this);
            long j11 = BufferedChannelKt.f136747G & andIncrement;
            boolean zM151322x0 = m151322x0(andIncrement);
            int i12 = BufferedChannelKt.f136751b;
            long j12 = j11 / i12;
            int i13 = (int) (j11 % i12);
            if (c36817k.f137211c != j12) {
                c36817kM151281b0 = m151281b0(j12, c36817k);
                if (c36817kM151281b0 != null) {
                    c36820n = this;
                    i11 = i13;
                } else if (zM151322x0) {
                    return C36816j.f136798b.m151517a(m151300m0());
                }
            } else {
                c36817kM151281b0 = c36817k;
                i11 = i13;
                c36820n = this;
            }
            E e12 = e11;
            int iM151242B1 = c36820n.m151242B1(c36817kM151281b0, i11, e12, j11, obj, zM151322x0);
            c36817k = c36817kM151281b0;
            if (iM151242B1 == 0) {
                c36817k.m152476b();
                return C36816j.f136798b.m151519c(C35487h2.f133515a);
            }
            if (iM151242B1 == 1) {
                return C36816j.f136798b.m151519c(C35487h2.f133515a);
            }
            if (iM151242B1 == 2) {
                if (zM151322x0) {
                    c36817k.m152504r();
                    return C36816j.f136798b.m151517a(m151300m0());
                }
                InterfaceC37113o3 interfaceC37113o3 = obj instanceof InterfaceC37113o3 ? (InterfaceC37113o3) obj : null;
                if (interfaceC37113o3 != null) {
                    m151267S0(interfaceC37113o3, c36817k, i11);
                }
                m151275X((c36817k.f137211c * i12) + i11);
                return C36816j.f136798b.m151519c(C35487h2.f133515a);
            }
            if (iM151242B1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM151242B1 == 4) {
                if (j11 < m151297l0()) {
                    c36817k.m152476b();
                }
                return C36816j.f136798b.m151517a(m151300m0());
            }
            if (iM151242B1 == 5) {
                c36817k.m152476b();
            }
            e11 = e12;
        }
    }

    /* renamed from: K1 */
    public final Object m151609K1(E e11, boolean z11) {
        return this.f136807n == BufferOverflow.DROP_LATEST ? m151607I1(e11, z11) : m151608J1(e11);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: y0 */
    public boolean mo151324y0() {
        return this.f136807n == BufferOverflow.DROP_OLDEST;
    }

    /* renamed from: I1 */
    public final Object m151607I1(E e11, boolean z11) {
        InterfaceC39210l<E, C35487h2> interfaceC39210l;
        UndeliveredElementException undeliveredElementExceptionM152430d;
        Object objMo151188e = super.mo151188e(e11);
        if (!C36816j.m151514m(objMo151188e) && !C36816j.m151512k(objMo151188e)) {
            if (z11 && (interfaceC39210l = this.f136734b) != null && (undeliveredElementExceptionM152430d = OnUndeliveredElementKt.m152430d(interfaceC39210l, e11, null, 2, null)) != null) {
                throw undeliveredElementExceptionM152430d;
            }
            return C36816j.f136798b.m151519c(C35487h2.f133515a);
        }
        return objMo151188e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: f1 */
    public void mo151189f1(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        Object objMo151188e = mo151188e(obj);
        if (!(objMo151188e instanceof C36816j.c)) {
            interfaceC37204j.mo153043g(C35487h2.f133515a);
        } else {
            if (objMo151188e instanceof C36816j.a) {
                C36816j.m151507f(objMo151188e);
                interfaceC37204j.mo153043g(BufferedChannelKt.m151371z());
                return;
            }
            throw new IllegalStateException("unreachable");
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @Nullable
    /* renamed from: l1 */
    public Object mo151298l1(E e11, @NotNull InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return m151606H1(this, e11, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m151605G1(this, e11, interfaceC35446e);
    }
}
