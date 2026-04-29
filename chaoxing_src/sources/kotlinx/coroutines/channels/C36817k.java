package kotlinx.coroutines.channels;

import e50.C32727a;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37113o3;
import kotlinx.coroutines.internal.AbstractC37057m0;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/ChannelSegment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3055:1\n1#2:3056\n*E\n"})
/* renamed from: kotlinx.coroutines.channels.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36817k<E> extends AbstractC37057m0<C36817k<E>> {

    /* renamed from: e */
    @Nullable
    public final BufferedChannel<E> f136802e;

    /* renamed from: f */
    @NotNull
    public final AtomicReferenceArray f136803f;

    /* renamed from: u */
    public final void m151527u(int i11) {
        m151521B(i11, null);
    }

    /* renamed from: B */
    public final void m151521B(int i11, Object obj) {
        this.f136803f.lazySet(i11 * 2, obj);
    }

    /* renamed from: C */
    public final void m151522C(int i11, @Nullable Object obj) {
        this.f136803f.set((i11 * 2) + 1, obj);
    }

    @Override // kotlinx.coroutines.internal.AbstractC37057m0
    /* renamed from: p */
    public int mo151524p() {
        return BufferedChannelKt.f136751b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        m151527u(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0068, code lost:
    
        r4 = m151529w().f136734b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0070, code lost:
    
        kotlinx.coroutines.internal.OnUndeliveredElementKt.m152428b(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.internal.AbstractC37057m0
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo151525q(int i11, @Nullable Throwable th2, @NotNull InterfaceC35450i interfaceC35450i) {
        InterfaceC39210l<E, C35487h2> interfaceC39210l;
        int i12 = BufferedChannelKt.f136751b;
        boolean z11 = i11 >= i12;
        if (z11) {
            i11 -= i12;
        }
        E eM151530x = m151530x(i11);
        while (true) {
            Object objM151531y = m151531y(i11);
            if ((objM151531y instanceof InterfaceC37113o3) || (objM151531y instanceof C36826t)) {
                if (m151526t(i11, objM151531y, z11 ? BufferedChannelKt.f136761l : BufferedChannelKt.f136762m)) {
                    m151527u(i11);
                    m151532z(i11, !z11);
                    if (!z11 || (interfaceC39210l = m151529w().f136734b) == null) {
                        return;
                    }
                    OnUndeliveredElementKt.m152428b(interfaceC39210l, eM151530x, interfaceC35450i);
                    return;
                }
            } else {
                if (objM151531y == BufferedChannelKt.f136761l || objM151531y == BufferedChannelKt.f136762m) {
                    break;
                }
                if (objM151531y != BufferedChannelKt.f136758i && objM151531y != BufferedChannelKt.f136757h) {
                    if (objM151531y == BufferedChannelKt.f136760k || objM151531y == BufferedChannelKt.f136755f || objM151531y == BufferedChannelKt.m151371z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM151531y).toString());
                }
            }
        }
    }

    /* renamed from: t */
    public final boolean m151526t(int i11, @Nullable Object obj, @Nullable Object obj2) {
        return C32727a.m133099a(this.f136803f, (i11 * 2) + 1, obj, obj2);
    }

    @Nullable
    /* renamed from: v */
    public final Object m151528v(int i11, @Nullable Object obj) {
        return this.f136803f.getAndSet((i11 * 2) + 1, obj);
    }

    @NotNull
    /* renamed from: w */
    public final BufferedChannel<E> m151529w() {
        BufferedChannel<E> bufferedChannel = this.f136802e;
        C35645f0.m144273m(bufferedChannel);
        return bufferedChannel;
    }

    /* renamed from: x */
    public final E m151530x(int i11) {
        return (E) this.f136803f.get(i11 * 2);
    }

    @Nullable
    /* renamed from: y */
    public final Object m151531y(int i11) {
        return this.f136803f.get((i11 * 2) + 1);
    }

    /* renamed from: z */
    public final void m151532z(int i11, boolean z11) {
        if (z11) {
            m151529w().m151250F1((this.f137211c * BufferedChannelKt.f136751b) + i11);
        }
        m152504r();
    }

    public C36817k(long j11, @Nullable C36817k<E> c36817k, @Nullable BufferedChannel<E> bufferedChannel, int i11) {
        super(j11, c36817k, i11);
        this.f136802e = bufferedChannel;
        this.f136803f = new AtomicReferenceArray(BufferedChannelKt.f136751b * 2);
    }

    /* renamed from: A */
    public final E m151520A(int i11) {
        E eM151530x = m151530x(i11);
        m151527u(i11);
        return eM151530x;
    }

    /* renamed from: D */
    public final void m151523D(int i11, E e11) {
        m151521B(i11, e11);
    }
}
