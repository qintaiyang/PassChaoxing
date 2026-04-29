package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.reflect.InterfaceC35738i;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.internal.C37063p0;
import kotlinx.coroutines.internal.C37073u0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BufferedChannelKt {

    /* renamed from: B */
    public static final int f136742B = 0;

    /* renamed from: C */
    public static final int f136743C = 1;

    /* renamed from: D */
    public static final int f136744D = 2;

    /* renamed from: E */
    public static final int f136745E = 3;

    /* renamed from: F */
    public static final int f136746F = 60;

    /* renamed from: G */
    public static final long f136747G = 1152921504606846975L;

    /* renamed from: H */
    public static final long f136748H = 4611686018427387904L;

    /* renamed from: I */
    public static final long f136749I = 4611686018427387903L;

    /* renamed from: d */
    public static final long f136753d = 0;

    /* renamed from: e */
    public static final long f136754e = Long.MAX_VALUE;

    /* renamed from: r */
    public static final int f136767r = 0;

    /* renamed from: s */
    public static final int f136768s = 1;

    /* renamed from: t */
    public static final int f136769t = 2;

    /* renamed from: u */
    public static final int f136770u = 3;

    /* renamed from: v */
    public static final int f136771v = 4;

    /* renamed from: w */
    public static final int f136772w = 5;

    /* renamed from: a */
    @NotNull
    public static final C36817k<Object> f136750a = new C36817k<>(-1, null, null, 0);

    /* renamed from: b */
    @InterfaceC38922g
    public static final int f136751b = C37073u0.m152582e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* renamed from: c */
    public static final int f136752c = C37073u0.m152582e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* renamed from: f */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f136755f = new C37063p0("BUFFERED");

    /* renamed from: g */
    @NotNull
    public static final C37063p0 f136756g = new C37063p0("SHOULD_BUFFER");

    /* renamed from: h */
    @NotNull
    public static final C37063p0 f136757h = new C37063p0("S_RESUMING_BY_RCV");

    /* renamed from: i */
    @NotNull
    public static final C37063p0 f136758i = new C37063p0("RESUMING_BY_EB");

    /* renamed from: j */
    @NotNull
    public static final C37063p0 f136759j = new C37063p0("POISONED");

    /* renamed from: k */
    @NotNull
    public static final C37063p0 f136760k = new C37063p0("DONE_RCV");

    /* renamed from: l */
    @NotNull
    public static final C37063p0 f136761l = new C37063p0("INTERRUPTED_SEND");

    /* renamed from: m */
    @NotNull
    public static final C37063p0 f136762m = new C37063p0("INTERRUPTED_RCV");

    /* renamed from: n */
    @NotNull
    public static final C37063p0 f136763n = new C37063p0("CHANNEL_CLOSED");

    /* renamed from: o */
    @NotNull
    public static final C37063p0 f136764o = new C37063p0("SUSPEND");

    /* renamed from: p */
    @NotNull
    public static final C37063p0 f136765p = new C37063p0("SUSPEND_NO_WAITER");

    /* renamed from: q */
    @NotNull
    public static final C37063p0 f136766q = new C37063p0("FAILED");

    /* renamed from: x */
    @NotNull
    public static final C37063p0 f136773x = new C37063p0("NO_RECEIVE_RESULT");

    /* renamed from: y */
    @NotNull
    public static final C37063p0 f136774y = new C37063p0("CLOSE_HANDLER_CLOSED");

    /* renamed from: z */
    @NotNull
    public static final C37063p0 f136775z = new C37063p0("CLOSE_HANDLER_INVOKED");

    /* renamed from: A */
    @NotNull
    public static final C37063p0 f136741A = new C37063p0("NO_CLOSE_CAUSE");

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public static final <T> boolean m151344F(InterfaceC37109o<? super T> interfaceC37109o, T t11, InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        Object objTryResume = interfaceC37109o.tryResume(t11, null, interfaceC39210l);
        if (objTryResume == null) {
            return false;
        }
        interfaceC37109o.completeResume(objTryResume);
        return true;
    }

    /* renamed from: w */
    public static final long m151368w(long j11, int i11) {
        return (i11 << 60) + j11;
    }

    /* renamed from: B */
    public static final boolean m151340B(long j11) {
        return (j11 & f136748H) != 0;
    }

    /* renamed from: C */
    public static final int m151341C(long j11) {
        return (int) (j11 >> 60);
    }

    /* renamed from: E */
    public static final long m151343E(int i11) {
        if (i11 == 0) {
            return 0L;
        }
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: G */
    public static /* synthetic */ boolean m151345G(InterfaceC37109o interfaceC37109o, Object obj, InterfaceC39210l interfaceC39210l, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            interfaceC39210l = null;
        }
        return m151344F(interfaceC37109o, obj, interfaceC39210l);
    }

    /* renamed from: v */
    public static final long m151367v(long j11, boolean z11) {
        return (z11 ? f136748H : 0L) + j11;
    }

    /* renamed from: x */
    public static final <E> C36817k<E> m151369x(long j11, C36817k<E> c36817k) {
        return new C36817k<>(j11, c36817k, c36817k.m151529w(), 0);
    }

    @NotNull
    /* renamed from: y */
    public static final <E> InterfaceC35738i<C36817k<E>> m151370y() {
        return BufferedChannelKt$createSegmentFunction$1.INSTANCE;
    }

    @NotNull
    /* renamed from: z */
    public static final C37063p0 m151371z() {
        return f136763n;
    }

    /* renamed from: A */
    public static final long m151339A(long j11) {
        return j11 & 4611686018427387903L;
    }

    /* renamed from: D */
    public static final long m151342D(long j11) {
        return j11 & f136747G;
    }
}
