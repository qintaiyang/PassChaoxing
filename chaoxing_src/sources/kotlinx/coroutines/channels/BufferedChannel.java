package kotlinx.coroutines.channels;

import androidx.activity.C0264s;
import androidx.concurrent.futures.C0995a;
import h50.C33543a;
import h50.C33548f;
import j50.InterfaceC35066i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.Result;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36694s0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37124r;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37113o3;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.InterfaceC36813g;
import kotlinx.coroutines.internal.AbstractC37044g;
import kotlinx.coroutines.internal.AbstractC37057m0;
import kotlinx.coroutines.internal.C37042f;
import kotlinx.coroutines.internal.C37059n0;
import kotlinx.coroutines.internal.C37061o0;
import kotlinx.coroutines.internal.C37062p;
import kotlinx.coroutines.internal.C37063p0;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.C37200f;
import kotlinx.coroutines.selects.C37202h;
import kotlinx.coroutines.selects.InterfaceC37199e;
import kotlinx.coroutines.selects.InterfaceC37201g;
import kotlinx.coroutines.selects.InterfaceC37204j;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38939x;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3055:1\n273#1,6:3058\n280#1,68:3065\n374#1,18:3156\n244#1:3174\n269#1,10:3175\n280#1,48:3186\n395#1:3234\n334#1,14:3235\n399#1,3:3250\n244#1:3263\n269#1,10:3264\n280#1,68:3275\n244#1:3353\n269#1,10:3354\n280#1,68:3365\n244#1:3437\n269#1,10:3438\n280#1,68:3449\n886#1,52:3519\n964#1,8:3575\n858#1:3583\n882#1,33:3584\n974#1:3617\n916#1,14:3618\n935#1,3:3633\n979#1,6:3636\n886#1,52:3650\n964#1,8:3706\n858#1:3714\n882#1,33:3715\n974#1:3748\n916#1,14:3749\n935#1,3:3764\n979#1,6:3767\n858#1:3782\n882#1,48:3783\n935#1,3:3832\n858#1:3835\n882#1,48:3836\n935#1,3:3885\n244#1:3897\n269#1,10:3898\n280#1,68:3909\n858#1:3978\n882#1,48:3979\n935#1,3:4028\n1#2:3056\n3038#3:3057\n3038#3:3064\n3038#3:3185\n3038#3:3274\n3038#3:3364\n3038#3:3436\n3038#3:3448\n3038#3:3518\n3038#3:3781\n3038#3:3888\n3038#3:3889\n3052#3:3890\n3052#3:3891\n3051#3:3892\n3051#3:3893\n3051#3:3894\n3052#3:3895\n3051#3:3896\n3038#3:3908\n3039#3:4031\n3038#3:4032\n3038#3:4033\n3038#3:4034\n3039#3:4035\n3038#3:4036\n3039#3:4059\n3038#3:4060\n3038#3:4061\n3039#3:4062\n3038#3:4112\n3039#3:4113\n3039#3:4114\n3039#3:4132\n3039#3:4133\n314#4,9:3133\n323#4,2:3150\n332#4,4:3152\n336#4,8:3253\n314#4,9:3344\n323#4,2:3434\n332#4,4:3571\n336#4,8:3642\n332#4,4:3702\n336#4,8:3773\n220#5:3142\n221#5:3145\n220#5:3146\n221#5:3149\n61#6,2:3143\n61#6,2:3147\n61#6,2:3261\n269#7:3249\n269#7:3343\n269#7:3433\n269#7:3517\n269#7:3977\n882#8:3632\n882#8:3763\n882#8:3831\n882#8:3884\n882#8:4027\n37#9,11:4037\n37#9,11:4048\n72#10,3:4063\n46#10,8:4066\n72#10,3:4074\n46#10,8:4077\n46#10,8:4085\n72#10,3:4093\n46#10,8:4096\n46#10,8:4104\n766#11:4115\n857#11,2:4116\n2310#11,14:4118\n766#11:4134\n857#11,2:4135\n2310#11,14:4137\n766#11:4151\n857#11,2:4152\n2310#11,14:4154\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n113#1:3058,6\n113#1:3065,68\n154#1:3156,18\n154#1:3174\n154#1:3175,10\n154#1:3186,48\n154#1:3234\n154#1:3235,14\n154#1:3250,3\n194#1:3263\n194#1:3264,10\n194#1:3275,68\n225#1:3353\n225#1:3354,10\n225#1:3365,68\n391#1:3437\n391#1:3438,10\n391#1:3449,68\n667#1:3519,52\n696#1:3575,8\n696#1:3583\n696#1:3584,33\n696#1:3617\n696#1:3618,14\n696#1:3633,3\n696#1:3636,6\n732#1:3650,52\n748#1:3706,8\n748#1:3714\n748#1:3715,33\n748#1:3748\n748#1:3749,14\n748#1:3764,3\n748#1:3767,6\n781#1:3782\n781#1:3783,48\n781#1:3832,3\n971#1:3835\n971#1:3836,48\n971#1:3885,3\n1464#1:3897\n1464#1:3898,10\n1464#1:3909,68\n1512#1:3978\n1512#1:3979,48\n1512#1:4028,3\n70#1:3057\n113#1:3064\n154#1:3185\n194#1:3274\n225#1:3364\n278#1:3436\n391#1:3448\n606#1:3518\n771#1:3781\n1007#1:3888\n1056#1:3889\n1374#1:3890\n1376#1:3891\n1406#1:3892\n1416#1:3893\n1425#1:3894\n1426#1:3895\n1433#1:3896\n1464#1:3908\n1865#1:4031\n1867#1:4032\n1869#1:4033\n1882#1:4034\n1893#1:4035\n1894#1:4036\n2196#1:4059\n2209#1:4060\n2219#1:4061\n2222#1:4062\n2539#1:4112\n2541#1:4113\n2566#1:4114\n2628#1:4132\n2629#1:4133\n134#1:3133,9\n134#1:3150,2\n153#1:3152,4\n153#1:3253,8\n221#1:3344,9\n221#1:3434,2\n695#1:3571,4\n695#1:3642,8\n746#1:3702,4\n746#1:3773,8\n138#1:3142\n138#1:3145\n141#1:3146\n141#1:3149\n138#1:3143,2\n141#1:3147,2\n183#1:3261,2\n154#1:3249\n194#1:3343\n225#1:3433\n391#1:3517\n1464#1:3977\n696#1:3632\n748#1:3763\n781#1:3831\n971#1:3884\n1512#1:4027\n2098#1:4037,11\n2153#1:4048,11\n2361#1:4063,3\n2361#1:4066,8\n2416#1:4074,3\n2416#1:4077,8\n2435#1:4085,8\n2465#1:4093,3\n2465#1:4096,8\n2526#1:4104,8\n2575#1:4115\n2575#1:4116,2\n2576#1:4118,14\n2640#1:4134\n2640#1:4135,2\n2641#1:4137,14\n2681#1:4151\n2681#1:4152,2\n2682#1:4154,14\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BufferedChannel<E> implements InterfaceC36813g<E> {

    /* renamed from: d */
    @NotNull
    public static final AtomicLongFieldUpdater f136724d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");

    /* renamed from: e */
    @NotNull
    public static final AtomicLongFieldUpdater f136725e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");

    /* renamed from: f */
    @NotNull
    public static final AtomicLongFieldUpdater f136726f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");

    /* renamed from: g */
    @NotNull
    public static final AtomicLongFieldUpdater f136727g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");

    /* renamed from: h */
    @NotNull
    public static final AtomicReferenceFieldUpdater f136728h = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");

    /* renamed from: i */
    @NotNull
    public static final AtomicReferenceFieldUpdater f136729i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");

    /* renamed from: j */
    @NotNull
    public static final AtomicReferenceFieldUpdater f136730j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");

    /* renamed from: k */
    @NotNull
    public static final AtomicReferenceFieldUpdater f136731k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");

    /* renamed from: l */
    @NotNull
    public static final AtomicReferenceFieldUpdater f136732l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");

    @InterfaceC38939x
    @Nullable
    private volatile Object _closeCause;

    /* renamed from: a */
    public final int f136733a;

    /* renamed from: b */
    @InterfaceC38922g
    @Nullable
    public final InterfaceC39210l<E, C35487h2> f136734b;

    @InterfaceC38939x
    private volatile long bufferEnd;

    @InterfaceC38939x
    @Nullable
    private volatile Object bufferEndSegment;

    /* renamed from: c */
    @Nullable
    public final InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> f136735c;

    @InterfaceC38939x
    @Nullable
    private volatile Object closeHandler;

    @InterfaceC38939x
    private volatile long completedExpandBuffersAndPauseFlag;

    @InterfaceC38939x
    @Nullable
    private volatile Object receiveSegment;

    @InterfaceC38939x
    private volatile long receivers;

    @InterfaceC38939x
    @Nullable
    private volatile Object sendSegment;

    @InterfaceC38939x
    private volatile long sendersAndCloseStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3055:1\n886#2,52:3056\n964#2,8:3112\n858#2:3120\n882#2,33:3121\n974#2:3154\n916#2,14:3155\n935#2,3:3170\n979#2,6:3173\n332#3,4:3108\n336#3,8:3179\n882#4:3169\n61#5,2:3187\n61#5,2:3190\n1#6:3189\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1590#1:3056,52\n1627#1:3112,8\n1627#1:3120\n1627#1:3121,33\n1627#1:3154\n1627#1:3155,14\n1627#1:3170,3\n1627#1:3173,6\n1625#1:3108,4\n1625#1:3179,8\n1627#1:3169\n1663#1:3187,2\n1708#1:3190,2\n*E\n"})
    /* renamed from: kotlinx.coroutines.channels.BufferedChannel$a */
    public final class C36803a implements ChannelIterator<E>, InterfaceC37113o3 {

        /* renamed from: a */
        @Nullable
        public Object f136736a = BufferedChannelKt.f136773x;

        /* renamed from: b */
        @Nullable
        public C37114p<? super Boolean> f136737b;

        public C36803a() {
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Nullable
        /* renamed from: b */
        public Object mo151332b(@NotNull InterfaceC35446e<? super Boolean> interfaceC35446e) {
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            C36817k<E> c36817k = (C36817k) BufferedChannel.f136729i.get(bufferedChannel);
            while (!bufferedChannel.mo151311s()) {
                long andIncrement = BufferedChannel.f136725e.getAndIncrement(bufferedChannel);
                int i11 = BufferedChannelKt.f136751b;
                long j11 = andIncrement / i11;
                int i12 = (int) (andIncrement % i11);
                if (c36817k.f137211c != j11) {
                    C36817k<E> c36817kM151279a0 = bufferedChannel.m151279a0(j11, c36817k);
                    if (c36817kM151279a0 == null) {
                        continue;
                    } else {
                        c36817k = c36817kM151279a0;
                    }
                }
                Object objM151326z1 = bufferedChannel.m151326z1(c36817k, i12, andIncrement, null);
                if (objM151326z1 == BufferedChannelKt.f136764o) {
                    throw new IllegalStateException("unreachable");
                }
                if (objM151326z1 != BufferedChannelKt.f136766q) {
                    if (objM151326z1 == BufferedChannelKt.f136765p) {
                        return m151333g(c36817k, i12, andIncrement, interfaceC35446e);
                    }
                    c36817k.m152476b();
                    this.f136736a = objM151326z1;
                    return C33543a.m135777a(true);
                }
                if (andIncrement < bufferedChannel.m151302n0()) {
                    c36817k.m152476b();
                }
            }
            return C33543a.m135777a(m151334h());
        }

        /* renamed from: g */
        public final Object m151333g(C36817k<E> c36817k, int i11, long j11, InterfaceC35446e<? super Boolean> interfaceC35446e) throws Throwable {
            Boolean boolM135777a;
            InterfaceC39210l<E, C35487h2> interfaceC39210l;
            InterfaceC35450i context;
            C36817k c36817kM151279a0;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            C37114p c37114pM152743b = C37124r.m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
            try {
                this.f136737b = c37114pM152743b;
                try {
                    Object objM151326z1 = bufferedChannel.m151326z1(c36817k, i11, j11, this);
                    if (objM151326z1 == BufferedChannelKt.f136764o) {
                        bufferedChannel.m151265R0(this, c36817k, i11);
                    } else {
                        InterfaceC39210l<Throwable, C35487h2> interfaceC39210lM152427a = null;
                        if (objM151326z1 == BufferedChannelKt.f136766q) {
                            if (j11 < bufferedChannel.m151302n0()) {
                                c36817k.m152476b();
                            }
                            C36817k c36817k2 = (C36817k) BufferedChannel.f136729i.get(bufferedChannel);
                            while (true) {
                                if (bufferedChannel.mo151311s()) {
                                    m151335i();
                                    break;
                                }
                                long andIncrement = BufferedChannel.f136725e.getAndIncrement(bufferedChannel);
                                int i12 = BufferedChannelKt.f136751b;
                                long j12 = andIncrement / i12;
                                int i13 = (int) (andIncrement % i12);
                                if (c36817k2.f137211c != j12) {
                                    c36817kM151279a0 = bufferedChannel.m151279a0(j12, c36817k2);
                                    if (c36817kM151279a0 == null) {
                                    }
                                } else {
                                    c36817kM151279a0 = c36817k2;
                                }
                                objM151326z1 = bufferedChannel.m151326z1(c36817kM151279a0, i13, andIncrement, this);
                                if (objM151326z1 == BufferedChannelKt.f136764o) {
                                    bufferedChannel.m151265R0(this, c36817kM151279a0, i13);
                                    break;
                                }
                                if (objM151326z1 == BufferedChannelKt.f136766q) {
                                    if (andIncrement < bufferedChannel.m151302n0()) {
                                        c36817kM151279a0.m152476b();
                                    }
                                    c36817k2 = c36817kM151279a0;
                                } else {
                                    if (objM151326z1 == BufferedChannelKt.f136765p) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    c36817kM151279a0.m152476b();
                                    this.f136736a = objM151326z1;
                                    this.f136737b = null;
                                    boolM135777a = C33543a.m135777a(true);
                                    interfaceC39210l = bufferedChannel.f136734b;
                                    if (interfaceC39210l != null) {
                                        context = c37114pM152743b.getContext();
                                    }
                                }
                            }
                            c37114pM152743b.resume(boolM135777a, interfaceC39210lM152427a);
                        } else {
                            c36817k.m152476b();
                            this.f136736a = objM151326z1;
                            this.f136737b = null;
                            boolM135777a = C33543a.m135777a(true);
                            interfaceC39210l = bufferedChannel.f136734b;
                            if (interfaceC39210l != null) {
                                context = c37114pM152743b.getContext();
                                interfaceC39210lM152427a = OnUndeliveredElementKt.m152427a(interfaceC39210l, objM151326z1, context);
                            }
                            c37114pM152743b.resume(boolM135777a, interfaceC39210lM152427a);
                        }
                    }
                    Object result = c37114pM152743b.getResult();
                    if (result == C35460b.m143544l()) {
                        C33548f.m135800c(interfaceC35446e);
                    }
                    return result;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        /* renamed from: i */
        public final void m151335i() {
            C37114p<? super Boolean> c37114p = this.f136737b;
            C35645f0.m144273m(c37114p);
            this.f136737b = null;
            this.f136736a = BufferedChannelKt.m151371z();
            Throwable thM151287e0 = BufferedChannel.this.m151287e0();
            if (thM151287e0 == null) {
                Result.C35324a c35324a = Result.Companion;
                c37114p.resumeWith(Result.m170506constructorimpl(Boolean.FALSE));
            } else {
                Result.C35324a c35324a2 = Result.Companion;
                c37114p.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(thM151287e0)));
            }
        }

        @Override // kotlinx.coroutines.InterfaceC37113o3
        public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
            C37114p<? super Boolean> c37114p = this.f136737b;
            if (c37114p != null) {
                c37114p.invokeOnCancellation(abstractC37057m0, i11);
            }
        }

        /* renamed from: j */
        public final boolean m151336j(E e11) {
            C37114p<? super Boolean> c37114p = this.f136737b;
            C35645f0.m144273m(c37114p);
            this.f136737b = null;
            this.f136736a = e11;
            Boolean bool = Boolean.TRUE;
            InterfaceC39210l<E, C35487h2> interfaceC39210l = BufferedChannel.this.f136734b;
            return BufferedChannelKt.m151344F(c37114p, bool, interfaceC39210l != null ? OnUndeliveredElementKt.m152427a(interfaceC39210l, e11, c37114p.getContext()) : null);
        }

        /* renamed from: k */
        public final void m151337k() {
            C37114p<? super Boolean> c37114p = this.f136737b;
            C35645f0.m144273m(c37114p);
            this.f136737b = null;
            this.f136736a = BufferedChannelKt.m151371z();
            Throwable thM151287e0 = BufferedChannel.this.m151287e0();
            if (thM151287e0 == null) {
                Result.C35324a c35324a = Result.Companion;
                c37114p.resumeWith(Result.m170506constructorimpl(Boolean.FALSE));
            } else {
                Result.C35324a c35324a2 = Result.Companion;
                c37114p.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(thM151287e0)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public E next() throws Throwable {
            E e11 = (E) this.f136736a;
            if (e11 == BufferedChannelKt.f136773x) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f136736a = BufferedChannelKt.f136773x;
            if (e11 != BufferedChannelKt.m151371z()) {
                return e11;
            }
            throw C37061o0.m152539o(BufferedChannel.this.m151295k0());
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @InterfaceC38925j(name = "next")
        @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        /* renamed from: a */
        public /* synthetic */ Object mo151331a(InterfaceC35446e interfaceC35446e) {
            return ChannelIterator.DefaultImpls.m151372a(this, interfaceC35446e);
        }

        /* renamed from: h */
        public final boolean m151334h() throws Throwable {
            this.f136736a = BufferedChannelKt.m151371z();
            Throwable thM151287e0 = BufferedChannel.this.m151287e0();
            if (thM151287e0 == null) {
                return false;
            }
            throw C37061o0.m152539o(thM151287e0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.BufferedChannel$b */
    public static final class C36804b implements InterfaceC37113o3 {

        /* renamed from: a */
        @NotNull
        public final InterfaceC37109o<Boolean> f136739a;

        /* renamed from: b */
        public final /* synthetic */ C37114p<Boolean> f136740b;

        @NotNull
        /* renamed from: a */
        public final InterfaceC37109o<Boolean> m151338a() {
            return this.f136739a;
        }

        @Override // kotlinx.coroutines.InterfaceC37113o3
        public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
            this.f136740b.invokeOnCancellation(abstractC37057m0, i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C36804b(@NotNull InterfaceC37109o<? super Boolean> interfaceC37109o) {
            this.f136739a = interfaceC37109o;
            C35645f0.m144274n(interfaceC37109o, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.f136740b = (C37114p) interfaceC37109o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [q50.l<? super E, kotlin.h2>, q50.l<E, kotlin.h2>] */
    public BufferedChannel(int i11, @Nullable InterfaceC39210l<? super E, C35487h2> interfaceC39210l) {
        this.f136733a = i11;
        this.f136734b = interfaceC39210l;
        if (i11 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i11 + ", should be >=0").toString());
        }
        this.bufferEnd = BufferedChannelKt.m151343E(i11);
        this.completedExpandBuffersAndPauseFlag = m151285d0();
        C36817k c36817k = new C36817k(0L, null, this, 3);
        this.sendSegment = c36817k;
        this.receiveSegment = c36817k;
        if (m151239A0()) {
            c36817k = BufferedChannelKt.f136750a;
            C35645f0.m144274n(c36817k, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = c36817k;
        this.f136735c = interfaceC39210l != 0 ? new InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<? super Throwable, ? extends C35487h2>>(this) { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1
            final /* synthetic */ BufferedChannel<E> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39215q
            @NotNull
            public final InterfaceC39210l<Throwable, C35487h2> invoke(@NotNull final InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj, @Nullable final Object obj2) {
                final BufferedChannel<E> bufferedChannel = this.this$0;
                return new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1.1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                        invoke2(th2);
                        return C35487h2.f133515a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Throwable th2) {
                        if (obj2 != BufferedChannelKt.m151371z()) {
                            OnUndeliveredElementKt.m152428b(bufferedChannel.f136734b, obj2, interfaceC37204j.getContext());
                        }
                    }
                };
            }
        } : null;
        this._closeCause = BufferedChannelKt.f136741A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public final void m151262Q(C36817k<E> c36817k, long j11) {
        Object objM152546c = C37062p.m152546c(null, 1, null);
        loop0: while (c36817k != null) {
            for (int i11 = BufferedChannelKt.f136751b - 1; -1 < i11; i11--) {
                if ((c36817k.f137211c * BufferedChannelKt.f136751b) + i11 < j11) {
                    break loop0;
                }
                while (true) {
                    Object objM151531y = c36817k.m151531y(i11);
                    if (objM151531y != null && objM151531y != BufferedChannelKt.f136756g) {
                        if (!(objM151531y instanceof C36826t)) {
                            if (!(objM151531y instanceof InterfaceC37113o3)) {
                                break;
                            }
                            if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                                objM152546c = C37062p.m152551h(objM152546c, objM151531y);
                                c36817k.m151532z(i11, true);
                                break;
                            }
                        } else {
                            if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                                objM152546c = C37062p.m152551h(objM152546c, ((C36826t) objM151531y).f136810a);
                                c36817k.m151532z(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                            c36817k.m152504r();
                            break;
                        }
                    }
                }
            }
            c36817k = (C36817k) c36817k.m152481g();
        }
        if (objM152546c != null) {
            if (!(objM152546c instanceof ArrayList)) {
                m151291h1((InterfaceC37113o3) objM152546c);
                return;
            }
            C35645f0.m144274n(objM152546c, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objM152546c;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m151291h1((InterfaceC37113o3) arrayList.get(size));
            }
        }
    }

    /* renamed from: Z */
    public final C36817k<E> m151277Z(long j11, C36817k<E> c36817k, long j12) {
        Object objM152463g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136730j;
        InterfaceC39214p interfaceC39214p = (InterfaceC39214p) BufferedChannelKt.m151370y();
        loop0: while (true) {
            objM152463g = C37042f.m152463g(c36817k, j11, interfaceC39214p);
            if (!C37059n0.m152521h(objM152463g)) {
                AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                        break loop0;
                    }
                    if (!abstractC37057m0M152519f.m152505s()) {
                        break;
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractC37057m0, abstractC37057m0M152519f)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                        }
                    } else if (abstractC37057m0M152519f.m152503o()) {
                        abstractC37057m0M152519f.m152486l();
                    }
                }
            } else {
                break;
            }
        }
        if (C37059n0.m152521h(objM152463g)) {
            m151274W();
            m151252H0(j11, c36817k);
            m151232q0(this, 0L, 1, null);
            return null;
        }
        C36817k<E> c36817k2 = (C36817k) C37059n0.m152519f(objM152463g);
        long j13 = c36817k2.f137211c;
        if (j13 <= j11) {
            return c36817k2;
        }
        int i11 = BufferedChannelKt.f136751b;
        if (f136726f.compareAndSet(this, j12 + 1, j13 * i11)) {
            m151306p0((c36817k2.f137211c * i11) - j12);
        } else {
            m151232q0(this, 0L, 1, null);
        }
        return null;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final boolean cancel(@Nullable Throwable th2) {
        return mo151186P(th2);
    }

    /* renamed from: h1 */
    public final void m151291h1(InterfaceC37113o3 interfaceC37113o3) {
        m151293j1(interfaceC37113o3, true);
    }

    /* renamed from: i1 */
    public final void m151292i1(InterfaceC37113o3 interfaceC37113o3) {
        m151293j1(interfaceC37113o3, false);
    }

    /* renamed from: p1 */
    public final void m151307p1(C36817k<E> c36817k, int i11, E e11, long j11, InterfaceC37113o3 interfaceC37113o3, InterfaceC39199a<C35487h2> interfaceC39199a, InterfaceC39199a<C35487h2> interfaceC39199a2) {
        BufferedChannel<E> bufferedChannel;
        E e12;
        InterfaceC37113o3 interfaceC37113o32;
        int iM151242B1 = m151242B1(c36817k, i11, e11, j11, interfaceC37113o3, false);
        if (iM151242B1 == 0) {
            c36817k.m152476b();
            interfaceC39199a.invoke();
            return;
        }
        if (iM151242B1 == 1) {
            interfaceC39199a.invoke();
            return;
        }
        if (iM151242B1 == 2) {
            m151267S0(interfaceC37113o3, c36817k, i11);
            return;
        }
        if (iM151242B1 == 4) {
            if (j11 < m151297l0()) {
                c36817k.m152476b();
            }
            interfaceC39199a2.invoke();
            return;
        }
        String str = "unexpected";
        if (iM151242B1 != 5) {
            throw new IllegalStateException("unexpected");
        }
        c36817k.m152476b();
        C36817k c36817k2 = (C36817k) f136728h.get(this);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(this);
            long j12 = BufferedChannelKt.f136747G & andIncrement;
            boolean zM151322x0 = m151322x0(andIncrement);
            int i12 = BufferedChannelKt.f136751b;
            long j13 = j12 / i12;
            int i13 = (int) (j12 % i12);
            String str2 = str;
            if (c36817k2.f137211c != j13) {
                C36817k c36817kM151281b0 = m151281b0(j13, c36817k2);
                if (c36817kM151281b0 != null) {
                    c36817k2 = c36817kM151281b0;
                    bufferedChannel = this;
                    interfaceC37113o32 = interfaceC37113o3;
                    e12 = e11;
                } else {
                    if (zM151322x0) {
                        interfaceC39199a2.invoke();
                        return;
                    }
                    str = str2;
                }
            } else {
                bufferedChannel = this;
                e12 = e11;
                interfaceC37113o32 = interfaceC37113o3;
            }
            int iM151242B12 = bufferedChannel.m151242B1(c36817k2, i13, e12, j12, interfaceC37113o32, zM151322x0);
            if (iM151242B12 == 0) {
                c36817k2.m152476b();
                interfaceC39199a.invoke();
                return;
            }
            if (iM151242B12 == 1) {
                interfaceC39199a.invoke();
                return;
            }
            if (iM151242B12 == 2) {
                if (zM151322x0) {
                    c36817k2.m152504r();
                    interfaceC39199a2.invoke();
                    return;
                } else {
                    InterfaceC37113o3 interfaceC37113o33 = C0264s.m968a(interfaceC37113o3) ? interfaceC37113o3 : null;
                    if (interfaceC37113o33 != null) {
                        m151267S0(interfaceC37113o33, c36817k2, i13);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    return;
                }
            }
            if (iM151242B12 == 3) {
                throw new IllegalStateException(str2);
            }
            if (iM151242B12 == 4) {
                if (j12 < m151297l0()) {
                    c36817k2.m152476b();
                }
                interfaceC39199a2.invoke();
                return;
            } else {
                if (iM151242B12 == 5) {
                    c36817k2.m152476b();
                }
                str = str2;
            }
        }
    }

    /* renamed from: v0 */
    public final boolean m151319v0(long j11) {
        return m151315t0(j11, true);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        return m151268T(th2, false);
    }

    /* renamed from: x0 */
    public final boolean m151322x0(long j11) {
        return m151315t0(j11, false);
    }

    /* renamed from: y0 */
    public boolean mo151324y0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r14v12, types: [kotlinx.coroutines.channels.j$b] */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.BufferedChannel] */
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <E> Object m151215Y0(BufferedChannel<E> bufferedChannel, InterfaceC35446e<? super C36816j<? extends E>> interfaceC35446e) throws Throwable {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        C36817k c36817k;
        if (interfaceC35446e instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) interfaceC35446e;
            int i11 = bufferedChannel$receiveCatching$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i11 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, interfaceC35446e);
            }
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$12 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$12.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = bufferedChannel$receiveCatching$12.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            return ((C36816j) obj).m151516o();
        }
        C35328a1.m140697n(obj);
        C36817k c36817k2 = (C36817k) f136729i.get(bufferedChannel);
        while (!bufferedChannel.mo151311s()) {
            long andIncrement = f136725e.getAndIncrement(bufferedChannel);
            int i13 = BufferedChannelKt.f136751b;
            long j11 = andIncrement / i13;
            int i14 = (int) (andIncrement % i13);
            if (c36817k2.f137211c != j11) {
                C36817k c36817kM151279a0 = bufferedChannel.m151279a0(j11, c36817k2);
                if (c36817kM151279a0 == null) {
                    continue;
                } else {
                    c36817k = c36817kM151279a0;
                }
            } else {
                c36817k = c36817k2;
            }
            ?? r72 = bufferedChannel;
            Object objM151326z1 = r72.m151326z1(c36817k, i14, andIncrement, null);
            if (objM151326z1 == BufferedChannelKt.f136764o) {
                throw new IllegalStateException("unexpected");
            }
            if (objM151326z1 != BufferedChannelKt.f136766q) {
                if (objM151326z1 != BufferedChannelKt.f136765p) {
                    c36817k.m152476b();
                    return C36816j.f136798b.m151519c(objM151326z1);
                }
                bufferedChannel$receiveCatching$12.label = 1;
                Object objM151278Z0 = r72.m151278Z0(c36817k, i14, andIncrement, bufferedChannel$receiveCatching$12);
                return objM151278Z0 == objM143544l ? objM143544l : objM151278Z0;
            }
            if (andIncrement < r72.m151302n0()) {
                c36817k.m152476b();
            }
            bufferedChannel = r72;
            c36817k2 = c36817k;
        }
        return C36816j.f136798b.m151517a(bufferedChannel.m151287e0());
    }

    /* renamed from: b1 */
    public static /* synthetic */ Object m151218b1(BufferedChannel bufferedChannel, Object obj, InterfaceC39210l interfaceC39210l, InterfaceC39215q interfaceC39215q, InterfaceC39199a interfaceC39199a, InterfaceC39215q interfaceC39215q2, int i11, Object obj2) {
        C36817k c36817k;
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: receiveImpl");
        }
        if ((i11 & 16) != 0) {
            interfaceC39215q2 = new InterfaceC39215q() { // from class: kotlinx.coroutines.channels.BufferedChannel$receiveImpl$1
                @Override // q50.InterfaceC39215q
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4, Object obj5) {
                    return invoke((C36817k) obj3, ((Number) obj4).intValue(), ((Number) obj5).longValue());
                }

                @NotNull
                public final Void invoke(@NotNull C36817k<E> c36817k2, int i12, long j11) {
                    throw new IllegalStateException("unexpected");
                }
            };
        }
        C36817k c36817k2 = (C36817k) f136729i.get(bufferedChannel);
        while (!bufferedChannel.mo151311s()) {
            long andIncrement = f136725e.getAndIncrement(bufferedChannel);
            int i12 = BufferedChannelKt.f136751b;
            long j11 = andIncrement / i12;
            int i13 = (int) (andIncrement % i12);
            if (c36817k2.f137211c != j11) {
                C36817k c36817kM151279a0 = bufferedChannel.m151279a0(j11, c36817k2);
                if (c36817kM151279a0 == null) {
                    continue;
                } else {
                    c36817k = c36817kM151279a0;
                }
            } else {
                c36817k = c36817k2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object obj3 = obj;
            Object objM151326z1 = bufferedChannel2.m151326z1(c36817k, i13, andIncrement, obj3);
            c36817k2 = c36817k;
            if (objM151326z1 == BufferedChannelKt.f136764o) {
                InterfaceC37113o3 interfaceC37113o3 = obj3 instanceof InterfaceC37113o3 ? (InterfaceC37113o3) obj3 : null;
                if (interfaceC37113o3 != null) {
                    bufferedChannel2.m151265R0(interfaceC37113o3, c36817k2, i13);
                }
                return interfaceC39215q.invoke(c36817k2, Integer.valueOf(i13), Long.valueOf(andIncrement));
            }
            if (objM151326z1 != BufferedChannelKt.f136766q) {
                if (objM151326z1 == BufferedChannelKt.f136765p) {
                    return interfaceC39215q2.invoke(c36817k2, Integer.valueOf(i13), Long.valueOf(andIncrement));
                }
                c36817k2.m152476b();
                return interfaceC39210l.invoke(objM151326z1);
            }
            if (andIncrement < bufferedChannel2.m151302n0()) {
                c36817k2.m152476b();
            }
            bufferedChannel = bufferedChannel2;
            obj = obj3;
        }
        return interfaceC39199a.invoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
    
        r14 = kotlin.Result.Companion;
        r0.resumeWith(kotlin.Result.m170506constructorimpl(h50.C33543a.m135777a(true)));
     */
    /* renamed from: m1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <E> Object m151228m1(BufferedChannel<E> bufferedChannel, E e11, InterfaceC35446e<? super Boolean> interfaceC35446e) {
        C36817k c36817kM151281b0;
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        if (bufferedChannel.f136734b != null) {
            throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
        }
        C36804b c36804b = new C36804b(c37114p);
        C36817k c36817k = (C36817k) f136728h.get(bufferedChannel);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(bufferedChannel);
            long j11 = andIncrement & BufferedChannelKt.f136747G;
            boolean zM151322x0 = bufferedChannel.m151322x0(andIncrement);
            int i11 = BufferedChannelKt.f136751b;
            long j12 = j11 / i11;
            int i12 = (int) (j11 % i11);
            if (c36817k.f137211c != j12) {
                c36817kM151281b0 = bufferedChannel.m151281b0(j12, c36817k);
                if (c36817kM151281b0 == null) {
                    if (zM151322x0) {
                        break;
                    }
                }
            } else {
                c36817kM151281b0 = c36817k;
            }
            int iM151242B1 = bufferedChannel.m151242B1(c36817kM151281b0, i12, e11, j11, c36804b, zM151322x0);
            if (iM151242B1 == 0) {
                c36817kM151281b0.m152476b();
                break;
            }
            if (iM151242B1 == 1) {
                break;
            }
            if (iM151242B1 != 2) {
                if (iM151242B1 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iM151242B1 != 4) {
                    if (iM151242B1 == 5) {
                        c36817kM151281b0.m152476b();
                    }
                    c36817k = c36817kM151281b0;
                } else if (j11 < bufferedChannel.m151297l0()) {
                    c36817kM151281b0.m152476b();
                }
            } else if (zM151322x0) {
                c36817kM151281b0.m152504r();
            } else {
                bufferedChannel.m151267S0(c36804b, c36817kM151281b0, i12);
            }
        }
        Result.C35324a c35324a = Result.Companion;
        c37114p.resumeWith(Result.m170506constructorimpl(C33543a.m135777a(false)));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* renamed from: o1 */
    public static /* synthetic */ Object m151229o1(BufferedChannel bufferedChannel, Object obj, Object obj2, InterfaceC39199a interfaceC39199a, InterfaceC39214p interfaceC39214p, InterfaceC39199a interfaceC39199a2, InterfaceC39216r interfaceC39216r, int i11, Object obj3) {
        BufferedChannel bufferedChannel2;
        Object obj4;
        Object obj5;
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendImpl");
        }
        InterfaceC39216r interfaceC39216r2 = (i11 & 32) != 0 ? new InterfaceC39216r() { // from class: kotlinx.coroutines.channels.BufferedChannel$sendImpl$1
            @Override // q50.InterfaceC39216r
            public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                return invoke((C36817k<int>) obj6, ((Number) obj7).intValue(), (int) obj8, ((Number) obj9).longValue());
            }

            @NotNull
            public final Void invoke(@NotNull C36817k<E> c36817k, int i12, E e11, long j11) {
                throw new IllegalStateException("unexpected");
            }
        } : interfaceC39216r;
        C36817k c36817k = (C36817k) f136728h.get(bufferedChannel);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(bufferedChannel);
            long j11 = BufferedChannelKt.f136747G & andIncrement;
            boolean zM151322x0 = bufferedChannel.m151322x0(andIncrement);
            int i12 = BufferedChannelKt.f136751b;
            long j12 = j11 / i12;
            int i13 = (int) (j11 % i12);
            if (c36817k.f137211c != j12) {
                C36817k c36817kM151281b0 = bufferedChannel.m151281b0(j12, c36817k);
                if (c36817kM151281b0 != null) {
                    c36817k = c36817kM151281b0;
                    bufferedChannel2 = bufferedChannel;
                    obj5 = obj2;
                    obj4 = obj;
                } else if (zM151322x0) {
                    return interfaceC39199a2.invoke();
                }
            } else {
                bufferedChannel2 = bufferedChannel;
                obj4 = obj;
                obj5 = obj2;
            }
            int iM151242B1 = bufferedChannel2.m151242B1(c36817k, i13, obj4, j11, obj5, zM151322x0);
            if (iM151242B1 == 0) {
                c36817k.m152476b();
                return interfaceC39199a.invoke();
            }
            if (iM151242B1 == 1) {
                return interfaceC39199a.invoke();
            }
            if (iM151242B1 == 2) {
                if (zM151322x0) {
                    c36817k.m152504r();
                    return interfaceC39199a2.invoke();
                }
                InterfaceC37113o3 interfaceC37113o3 = obj2 instanceof InterfaceC37113o3 ? (InterfaceC37113o3) obj2 : null;
                if (interfaceC37113o3 != null) {
                    bufferedChannel.m151267S0(interfaceC37113o3, c36817k, i13);
                }
                return interfaceC39214p.invoke(c36817k, Integer.valueOf(i13));
            }
            if (iM151242B1 == 3) {
                return interfaceC39216r2.invoke(c36817k, Integer.valueOf(i13), obj, Long.valueOf(j11));
            }
            if (iM151242B1 == 4) {
                if (j11 < bufferedChannel.m151297l0()) {
                    c36817k.m152476b();
                }
                return interfaceC39199a2.invoke();
            }
            if (iM151242B1 == 5) {
                c36817k.m152476b();
            }
        }
    }

    /* renamed from: q0 */
    public static /* synthetic */ void m151232q0(BufferedChannel bufferedChannel, long j11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i11 & 1) != 0) {
            j11 = 1;
        }
        bufferedChannel.m151306p0(j11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        r9 = (kotlinx.coroutines.channels.C36817k) r9.m152481g();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m151245D0(C36817k<E> c36817k) {
        do {
            int i11 = BufferedChannelKt.f136751b;
            while (true) {
                i11--;
                if (-1 >= i11) {
                    break;
                }
                long j11 = (c36817k.f137211c * BufferedChannelKt.f136751b) + i11;
                if (j11 < m151297l0()) {
                    return -1L;
                }
                while (true) {
                    Object objM151531y = c36817k.m151531y(i11);
                    if (objM151531y == null || objM151531y == BufferedChannelKt.f136756g) {
                        if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                            c36817k.m152504r();
                            break;
                        }
                    } else if (objM151531y == BufferedChannelKt.f136755f) {
                        return j11;
                    }
                }
            }
        } while (c36817k != null);
        return -1L;
    }

    /* renamed from: D1 */
    public final void m151246D1(long j11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f136725e;
        while (true) {
            long j12 = atomicLongFieldUpdater.get(this);
            if (j12 >= j11) {
                return;
            }
            long j13 = j11;
            if (f136725e.compareAndSet(this, j12, j13)) {
                return;
            } else {
                j11 = j13;
            }
        }
    }

    /* renamed from: E0 */
    public final void m151247E0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f136724d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (((int) (j11 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannelKt.m151368w(BufferedChannelKt.f136747G & j11, 1)));
    }

    /* renamed from: E1 */
    public final void m151248E1(long j11) {
        long j12;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f136724d;
        do {
            j12 = atomicLongFieldUpdater.get(this);
            j13 = BufferedChannelKt.f136747G & j12;
            if (j13 >= j11) {
                return;
            }
        } while (!f136724d.compareAndSet(this, j12, BufferedChannelKt.m151368w(j13, (int) (j12 >> 60))));
    }

    /* renamed from: F0 */
    public final void m151249F0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f136724d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannelKt.m151368w(BufferedChannelKt.f136747G & j11, 3)));
    }

    /* renamed from: F1 */
    public final void m151250F1(long j11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        BufferedChannel<E> bufferedChannel = this;
        if (bufferedChannel.m151239A0()) {
            return;
        }
        while (bufferedChannel.m151285d0() <= j11) {
            bufferedChannel = this;
        }
        int i11 = BufferedChannelKt.f136752c;
        for (int i12 = 0; i12 < i11; i12++) {
            long jM151285d0 = bufferedChannel.m151285d0();
            if (jM151285d0 == (4611686018427387903L & f136727g.get(bufferedChannel)) && jM151285d0 == bufferedChannel.m151285d0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f136727g;
        while (true) {
            long j12 = atomicLongFieldUpdater2.get(bufferedChannel);
            if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j12, BufferedChannelKt.m151367v(j12 & 4611686018427387903L, true))) {
                break;
            } else {
                bufferedChannel = this;
            }
        }
        while (true) {
            long jM151285d02 = bufferedChannel.m151285d0();
            atomicLongFieldUpdater = f136727g;
            long j13 = atomicLongFieldUpdater.get(bufferedChannel);
            long j14 = j13 & 4611686018427387903L;
            boolean z11 = (BufferedChannelKt.f136748H & j13) != 0;
            if (jM151285d02 == j14 && jM151285d02 == bufferedChannel.m151285d0()) {
                break;
            }
            if (z11) {
                bufferedChannel = this;
            } else {
                bufferedChannel = this;
                atomicLongFieldUpdater.compareAndSet(bufferedChannel, j13, BufferedChannelKt.m151367v(j14, true));
            }
        }
        while (true) {
            long j15 = atomicLongFieldUpdater.get(bufferedChannel);
            if (atomicLongFieldUpdater.compareAndSet(bufferedChannel, j15, BufferedChannelKt.m151367v(j15 & 4611686018427387903L, false))) {
                return;
            } else {
                bufferedChannel = this;
            }
        }
    }

    /* renamed from: G0 */
    public final void m151251G0() {
        long j11;
        long jM151368w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f136724d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            int i11 = (int) (j11 >> 60);
            if (i11 == 0) {
                jM151368w = BufferedChannelKt.m151368w(BufferedChannelKt.f136747G & j11, 2);
            } else if (i11 != 1) {
                return;
            } else {
                jM151368w = BufferedChannelKt.m151368w(BufferedChannelKt.f136747G & j11, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, jM151368w));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m151252H0(long j11, C36817k<E> c36817k) {
        C36817k<E> c36817k2;
        C36817k<E> c36817k3;
        while (c36817k.f137211c < j11 && (c36817k3 = (C36817k) c36817k.m152479e()) != null) {
            c36817k = c36817k3;
        }
        while (true) {
            if (!c36817k.mo152482h() || (c36817k2 = (C36817k) c36817k.m152479e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136730j;
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC37057m0.f137211c >= c36817k.f137211c) {
                        return;
                    }
                    if (!c36817k.m152505s()) {
                        break;
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractC37057m0, c36817k)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                            return;
                        }
                        return;
                    } else if (c36817k.m152503o()) {
                        c36817k.m152486l();
                    }
                }
            } else {
                c36817k = c36817k2;
            }
        }
    }

    /* renamed from: J0 */
    public final void m151254J0(InterfaceC37109o<? super C36816j<? extends E>> interfaceC37109o) {
        Result.C35324a c35324a = Result.Companion;
        interfaceC37109o.resumeWith(Result.m170506constructorimpl(C36816j.m151503b(C36816j.f136798b.m151517a(m151287e0()))));
    }

    /* renamed from: K0 */
    public final void m151255K0(InterfaceC37109o<? super E> interfaceC37109o) {
        Result.C35324a c35324a = Result.Companion;
        interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(m151295k0())));
    }

    /* renamed from: M0 */
    public final void m151257M0(E e11, InterfaceC37204j<?> interfaceC37204j) {
        InterfaceC39210l<E, C35487h2> interfaceC39210l = this.f136734b;
        if (interfaceC39210l != null) {
            OnUndeliveredElementKt.m152428b(interfaceC39210l, e11, interfaceC37204j.getContext());
        }
        interfaceC37204j.mo153043g(BufferedChannelKt.m151371z());
    }

    /* renamed from: N0 */
    public final Object m151258N0(E e11, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        UndeliveredElementException undeliveredElementExceptionM152430d;
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        InterfaceC39210l<E, C35487h2> interfaceC39210l = this.f136734b;
        if (interfaceC39210l == null || (undeliveredElementExceptionM152430d = OnUndeliveredElementKt.m152430d(interfaceC39210l, e11, null, 2, null)) == null) {
            Throwable thM151300m0 = m151300m0();
            Result.C35324a c35324a = Result.Companion;
            c37114p.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(thM151300m0)));
        } else {
            C36585s.m149258a(undeliveredElementExceptionM152430d, m151300m0());
            Result.C35324a c35324a2 = Result.Companion;
            c37114p.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(undeliveredElementExceptionM152430d)));
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result == C35460b.m143544l() ? result : C35487h2.f133515a;
    }

    /* renamed from: O0 */
    public final void m151260O0(E e11, InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        InterfaceC39210l<E, C35487h2> interfaceC39210l = this.f136734b;
        if (interfaceC39210l != null) {
            OnUndeliveredElementKt.m152428b(interfaceC39210l, e11, interfaceC37109o.getContext());
        }
        Throwable thM151300m0 = m151300m0();
        Result.C35324a c35324a = Result.Companion;
        interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(thM151300m0)));
    }

    /* renamed from: P */
    public boolean mo151186P(@Nullable Throwable th2) {
        if (th2 == null) {
            th2 = new CancellationException("Channel was cancelled");
        }
        return m151268T(th2, true);
    }

    /* renamed from: S */
    public final C36817k<E> m151266S() {
        Object obj = f136730j.get(this);
        C36817k c36817k = (C36817k) f136728h.get(this);
        if (c36817k.f137211c > ((C36817k) obj).f137211c) {
            obj = c36817k;
        }
        C36817k c36817k2 = (C36817k) f136729i.get(this);
        if (c36817k2.f137211c > ((C36817k) obj).f137211c) {
            obj = c36817k2;
        }
        return (C36817k) C37042f.m152460d((AbstractC37044g) obj);
    }

    /* renamed from: S0 */
    public final void m151267S0(InterfaceC37113o3 interfaceC37113o3, C36817k<E> c36817k, int i11) {
        interfaceC37113o3.invokeOnCancellation(c36817k, i11 + BufferedChannelKt.f136751b);
    }

    /* renamed from: T */
    public boolean m151268T(@Nullable Throwable th2, boolean z11) {
        if (z11) {
            m151247E0();
        }
        boolean zM1537a = C0995a.m1537a(f136731k, this, BufferedChannelKt.f136741A, th2);
        if (z11) {
            m151249F0();
        } else {
            m151251G0();
        }
        m151274W();
        mo151253I0();
        if (zM1537a) {
            m151309r0();
        }
        return zM1537a;
    }

    /* renamed from: X */
    public final void m151275X(long j11) {
        UndeliveredElementException undeliveredElementExceptionM152430d;
        C36817k<E> c36817k = (C36817k) f136729i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f136725e;
            long j12 = atomicLongFieldUpdater.get(this);
            if (j11 < Math.max(this.f136733a + j12, m151285d0())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j12, 1 + j12)) {
                int i11 = BufferedChannelKt.f136751b;
                long j13 = j12 / i11;
                int i12 = (int) (j12 % i11);
                if (c36817k.f137211c != j13) {
                    C36817k<E> c36817kM151279a0 = m151279a0(j13, c36817k);
                    if (c36817kM151279a0 == null) {
                        continue;
                    } else {
                        c36817k = c36817kM151279a0;
                    }
                }
                C36817k<E> c36817k2 = c36817k;
                Object objM151326z1 = m151326z1(c36817k2, i12, j12, null);
                if (objM151326z1 != BufferedChannelKt.f136766q) {
                    c36817k2.m152476b();
                    InterfaceC39210l<E, C35487h2> interfaceC39210l = this.f136734b;
                    if (interfaceC39210l != null && (undeliveredElementExceptionM152430d = OnUndeliveredElementKt.m152430d(interfaceC39210l, objM151326z1, null, 2, null)) != null) {
                        throw undeliveredElementExceptionM152430d;
                    }
                } else if (j12 < m151302n0()) {
                    c36817k2.m152476b();
                }
                c36817k = c36817k2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: Z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m151278Z0(C36817k<E> c36817k, int i11, long j11, InterfaceC35446e<? super C36816j<? extends E>> interfaceC35446e) throws Throwable {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        C36824r c36824r;
        C36816j c36816jM151503b;
        InterfaceC39210l<E, C35487h2> interfaceC39210l;
        InterfaceC35450i context;
        C36817k c36817k2;
        if (interfaceC35446e instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) interfaceC35446e;
            int i12 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i12 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, interfaceC35446e);
            }
        }
        Object result = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        Object objM143544l = C35460b.m143544l();
        int i13 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i13 == 0) {
            C35328a1.m140697n(result);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = c36817k;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i11;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j11;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            C37114p c37114pM152743b = C37124r.m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                C35645f0.m144274n(c37114pM152743b, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>");
                c36824r = new C36824r(c37114pM152743b);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                Object objM151326z1 = m151326z1(c36817k, i11, j11, c36824r);
                if (objM151326z1 == BufferedChannelKt.f136764o) {
                    m151265R0(c36824r, c36817k, i11);
                } else {
                    InterfaceC39210l<Throwable, C35487h2> interfaceC39210lM152427a = null;
                    if (objM151326z1 == BufferedChannelKt.f136766q) {
                        if (j11 < m151302n0()) {
                            c36817k.m152476b();
                        }
                        C36817k c36817k3 = (C36817k) f136729i.get(this);
                        while (true) {
                            if (mo151311s()) {
                                m151254J0(c37114pM152743b);
                                break;
                            }
                            long andIncrement = f136725e.getAndIncrement(this);
                            int i14 = BufferedChannelKt.f136751b;
                            long j12 = andIncrement / i14;
                            int i15 = (int) (andIncrement % i14);
                            if (c36817k3.f137211c != j12) {
                                C36817k c36817kM151279a0 = m151279a0(j12, c36817k3);
                                if (c36817kM151279a0 != null) {
                                    c36817k2 = c36817kM151279a0;
                                }
                            } else {
                                c36817k2 = c36817k3;
                            }
                            objM151326z1 = m151326z1(c36817k2, i15, andIncrement, c36824r);
                            C36817k c36817k4 = c36817k2;
                            if (objM151326z1 == BufferedChannelKt.f136764o) {
                                m151265R0(c36824r, c36817k4, i15);
                                break;
                            }
                            if (objM151326z1 == BufferedChannelKt.f136766q) {
                                if (andIncrement < m151302n0()) {
                                    c36817k4.m152476b();
                                }
                                c36817k3 = c36817k4;
                            } else {
                                if (objM151326z1 == BufferedChannelKt.f136765p) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c36817k4.m152476b();
                                c36816jM151503b = C36816j.m151503b(C36816j.f136798b.m151519c(objM151326z1));
                                interfaceC39210l = this.f136734b;
                                if (interfaceC39210l != null) {
                                    context = c37114pM152743b.getContext();
                                }
                            }
                        }
                    } else {
                        c36817k.m152476b();
                        c36816jM151503b = C36816j.m151503b(C36816j.f136798b.m151519c(objM151326z1));
                        interfaceC39210l = this.f136734b;
                        if (interfaceC39210l != null) {
                            context = c37114pM152743b.getContext();
                            interfaceC39210lM152427a = OnUndeliveredElementKt.m152427a(interfaceC39210l, objM151326z1, context);
                        }
                        c37114pM152743b.resume(c36816jM151503b, interfaceC39210lM152427a);
                    }
                }
                result = c37114pM152743b.getResult();
                if (result == C35460b.m143544l()) {
                    C33548f.m135800c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                }
                if (result == objM143544l) {
                    return objM143544l;
                }
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw th4;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(result);
        }
        return ((C36816j) result).m151516o();
    }

    /* renamed from: a0 */
    public final C36817k<E> m151279a0(long j11, C36817k<E> c36817k) {
        Object objM152463g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136729i;
        InterfaceC39214p interfaceC39214p = (InterfaceC39214p) BufferedChannelKt.m151370y();
        loop0: while (true) {
            objM152463g = C37042f.m152463g(c36817k, j11, interfaceC39214p);
            if (!C37059n0.m152521h(objM152463g)) {
                AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                        break loop0;
                    }
                    if (!abstractC37057m0M152519f.m152505s()) {
                        break;
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractC37057m0, abstractC37057m0M152519f)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                        }
                    } else if (abstractC37057m0M152519f.m152503o()) {
                        abstractC37057m0M152519f.m152486l();
                    }
                }
            } else {
                break;
            }
        }
        if (C37059n0.m152521h(objM152463g)) {
            m151274W();
            if (c36817k.f137211c * BufferedChannelKt.f136751b < m151302n0()) {
                c36817k.m152476b();
            }
            return null;
        }
        C36817k<E> c36817k2 = (C36817k) C37059n0.m152519f(objM152463g);
        if (!m151239A0() && j11 <= m151285d0() / BufferedChannelKt.f136751b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f136730j;
            while (true) {
                AbstractC37057m0 abstractC37057m02 = (AbstractC37057m0) atomicReferenceFieldUpdater2.get(this);
                if (abstractC37057m02.f137211c >= c36817k2.f137211c || !c36817k2.m152505s()) {
                    break;
                }
                if (C0995a.m1537a(atomicReferenceFieldUpdater2, this, abstractC37057m02, c36817k2)) {
                    if (abstractC37057m02.m152503o()) {
                        abstractC37057m02.m152486l();
                    }
                } else if (c36817k2.m152503o()) {
                    c36817k2.m152486l();
                }
            }
        }
        long j12 = c36817k2.f137211c;
        if (j12 <= j11) {
            return c36817k2;
        }
        int i11 = BufferedChannelKt.f136751b;
        m151246D1(j12 * i11);
        if (c36817k2.f137211c * i11 < m151302n0()) {
            c36817k2.m152476b();
        }
        return null;
    }

    /* renamed from: b0 */
    public final C36817k<E> m151281b0(long j11, C36817k<E> c36817k) {
        Object objM152463g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136728h;
        InterfaceC39214p interfaceC39214p = (InterfaceC39214p) BufferedChannelKt.m151370y();
        loop0: while (true) {
            objM152463g = C37042f.m152463g(c36817k, j11, interfaceC39214p);
            if (!C37059n0.m152521h(objM152463g)) {
                AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                        break loop0;
                    }
                    if (!abstractC37057m0M152519f.m152505s()) {
                        break;
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractC37057m0, abstractC37057m0M152519f)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                        }
                    } else if (abstractC37057m0M152519f.m152503o()) {
                        abstractC37057m0M152519f.m152486l();
                    }
                }
            } else {
                break;
            }
        }
        if (C37059n0.m152521h(objM152463g)) {
            m151274W();
            if (c36817k.f137211c * BufferedChannelKt.f136751b < m151297l0()) {
                c36817k.m152476b();
            }
            return null;
        }
        C36817k<E> c36817k2 = (C36817k) C37059n0.m152519f(objM152463g);
        long j12 = c36817k2.f137211c;
        if (j12 <= j11) {
            return c36817k2;
        }
        int i11 = BufferedChannelKt.f136751b;
        m151248E1(j12 * i11);
        if (c36817k2.f137211c * i11 < m151297l0()) {
            c36817k2.m152476b();
        }
        return null;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<E, BufferedChannel<E>> mo151282c() {
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onSend$1, 3);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onSend$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37202h(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onSend$2, 3), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel() {
        mo151186P(null);
    }

    /* renamed from: d0 */
    public final long m151285d0() {
        return f136726f.get(this);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        C36817k c36817kM151281b0;
        long j11;
        BufferedChannel<E> bufferedChannel;
        if (m151310r1(f136724d.get(this))) {
            return C36816j.f136798b.m151518b();
        }
        Object obj = BufferedChannelKt.f136761l;
        C36817k c36817k = (C36817k) f136728h.get(this);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(this);
            long j12 = BufferedChannelKt.f136747G & andIncrement;
            boolean zM151322x0 = m151322x0(andIncrement);
            int i11 = BufferedChannelKt.f136751b;
            long j13 = j12 / i11;
            int i12 = (int) (j12 % i11);
            if (c36817k.f137211c != j13) {
                c36817kM151281b0 = m151281b0(j13, c36817k);
                if (c36817kM151281b0 != null) {
                    bufferedChannel = this;
                    j11 = j12;
                } else if (zM151322x0) {
                    return C36816j.f136798b.m151517a(m151300m0());
                }
            } else {
                c36817kM151281b0 = c36817k;
                j11 = j12;
                bufferedChannel = this;
            }
            E e12 = e11;
            int iM151242B1 = bufferedChannel.m151242B1(c36817kM151281b0, i12, e12, j11, obj, zM151322x0);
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
                    m151267S0(interfaceC37113o3, c36817k, i12);
                }
                c36817k.m152504r();
                return C36816j.f136798b.m151518b();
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

    @Nullable
    /* renamed from: e0 */
    public final Throwable m151287e0() {
        return (Throwable) f136731k.get(this);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: f */
    public InterfaceC37199e<C36816j<E>> mo151289f() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37200f(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onReceiveCatching$2, 3), this.f136735c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        r13 = (kotlinx.coroutines.channels.C36817k) r13.m152481g();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m151290g1(C36817k<E> c36817k) {
        InterfaceC39210l<E, C35487h2> interfaceC39210l = this.f136734b;
        UndeliveredElementException undeliveredElementExceptionM152429c = null;
        Object objM152546c = C37062p.m152546c(null, 1, null);
        loop0: do {
            int i11 = BufferedChannelKt.f136751b - 1;
            while (true) {
                if (-1 >= i11) {
                    break;
                }
                long j11 = (c36817k.f137211c * BufferedChannelKt.f136751b) + i11;
                while (true) {
                    Object objM151531y = c36817k.m151531y(i11);
                    if (objM151531y == BufferedChannelKt.f136760k) {
                        break loop0;
                    }
                    if (objM151531y != BufferedChannelKt.f136755f) {
                        if (objM151531y != BufferedChannelKt.f136756g && objM151531y != null) {
                            if (!(objM151531y instanceof InterfaceC37113o3) && !(objM151531y instanceof C36826t)) {
                                if (objM151531y != BufferedChannelKt.f136758i && objM151531y != BufferedChannelKt.f136757h) {
                                    if (objM151531y != BufferedChannelKt.f136758i) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j11 < m151297l0()) {
                                    break loop0;
                                }
                                InterfaceC37113o3 interfaceC37113o3 = objM151531y instanceof C36826t ? ((C36826t) objM151531y).f136810a : (InterfaceC37113o3) objM151531y;
                                if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                                    if (interfaceC39210l != null) {
                                        undeliveredElementExceptionM152429c = OnUndeliveredElementKt.m152429c(interfaceC39210l, c36817k.m151530x(i11), undeliveredElementExceptionM152429c);
                                    }
                                    objM152546c = C37062p.m152551h(objM152546c, interfaceC37113o3);
                                    c36817k.m151527u(i11);
                                    c36817k.m152504r();
                                }
                            }
                        } else {
                            if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                                c36817k.m152504r();
                                break;
                            }
                        }
                    } else {
                        if (j11 < m151297l0()) {
                            break loop0;
                        }
                        if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.m151371z())) {
                            if (interfaceC39210l != null) {
                                undeliveredElementExceptionM152429c = OnUndeliveredElementKt.m152429c(interfaceC39210l, c36817k.m151530x(i11), undeliveredElementExceptionM152429c);
                            }
                            c36817k.m151527u(i11);
                            c36817k.m152504r();
                        }
                    }
                }
                i11--;
            }
        } while (c36817k != null);
        if (objM152546c != null) {
            if (objM152546c instanceof ArrayList) {
                C35645f0.m144274n(objM152546c, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) objM152546c;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m151292i1((InterfaceC37113o3) arrayList.get(size));
                }
            } else {
                m151292i1((InterfaceC37113o3) objM152546c);
            }
        }
        if (undeliveredElementExceptionM152429c != null) {
            throw undeliveredElementExceptionM152429c;
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator<E> iterator() {
        return new C36803a();
    }

    /* renamed from: j1 */
    public final void m151293j1(InterfaceC37113o3 interfaceC37113o3, boolean z11) {
        if (interfaceC37113o3 instanceof C36804b) {
            InterfaceC37109o<Boolean> interfaceC37109oM151338a = ((C36804b) interfaceC37113o3).m151338a();
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109oM151338a.resumeWith(Result.m170506constructorimpl(Boolean.FALSE));
            return;
        }
        if (interfaceC37113o3 instanceof InterfaceC37109o) {
            InterfaceC35446e interfaceC35446e = (InterfaceC35446e) interfaceC37113o3;
            Result.C35324a c35324a2 = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(z11 ? m151295k0() : m151300m0())));
        } else if (interfaceC37113o3 instanceof C36824r) {
            C37114p<C36816j<? extends E>> c37114p = ((C36824r) interfaceC37113o3).f136809a;
            Result.C35324a c35324a3 = Result.Companion;
            c37114p.resumeWith(Result.m170506constructorimpl(C36816j.m151503b(C36816j.f136798b.m151517a(m151287e0()))));
        } else if (interfaceC37113o3 instanceof C36803a) {
            ((C36803a) interfaceC37113o3).m151337k();
        } else {
            if (interfaceC37113o3 instanceof InterfaceC37204j) {
                ((InterfaceC37204j) interfaceC37113o3).mo153046k(this, BufferedChannelKt.m151371z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC37113o3).toString());
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: k */
    public InterfaceC37199e<E> mo151294k() {
        BufferedChannel$onReceiveOrNull$1 bufferedChannel$onReceiveOrNull$1 = BufferedChannel$onReceiveOrNull$1.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onReceiveOrNull$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onReceiveOrNull$1, 3);
        BufferedChannel$onReceiveOrNull$2 bufferedChannel$onReceiveOrNull$2 = BufferedChannel$onReceiveOrNull$2.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onReceiveOrNull$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37200f(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onReceiveOrNull$2, 3), this.f136735c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: l */
    public Object mo151296l() {
        C36817k c36817kM151279a0;
        long j11 = f136725e.get(this);
        long j12 = f136724d.get(this);
        if (m151319v0(j12)) {
            return C36816j.f136798b.m151517a(m151287e0());
        }
        if (j11 >= (j12 & BufferedChannelKt.f136747G)) {
            return C36816j.f136798b.m151518b();
        }
        Object obj = BufferedChannelKt.f136762m;
        C36817k c36817k = (C36817k) f136729i.get(this);
        while (!mo151311s()) {
            long andIncrement = f136725e.getAndIncrement(this);
            int i11 = BufferedChannelKt.f136751b;
            long j13 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c36817k.f137211c != j13) {
                c36817kM151279a0 = m151279a0(j13, c36817k);
                if (c36817kM151279a0 == null) {
                    continue;
                }
            } else {
                c36817kM151279a0 = c36817k;
            }
            Object objM151326z1 = m151326z1(c36817kM151279a0, i12, andIncrement, obj);
            if (objM151326z1 == BufferedChannelKt.f136764o) {
                InterfaceC37113o3 interfaceC37113o3 = obj instanceof InterfaceC37113o3 ? (InterfaceC37113o3) obj : null;
                if (interfaceC37113o3 != null) {
                    m151265R0(interfaceC37113o3, c36817kM151279a0, i12);
                }
                m151250F1(andIncrement);
                c36817kM151279a0.m152504r();
                return C36816j.f136798b.m151518b();
            }
            if (objM151326z1 != BufferedChannelKt.f136766q) {
                if (objM151326z1 == BufferedChannelKt.f136765p) {
                    throw new IllegalStateException("unexpected");
                }
                c36817kM151279a0.m152476b();
                return C36816j.f136798b.m151519c(objM151326z1);
            }
            if (andIncrement < m151302n0()) {
                c36817kM151279a0.m152476b();
            }
            c36817k = c36817kM151279a0;
        }
        return C36816j.f136798b.m151517a(m151287e0());
    }

    /* renamed from: l0 */
    public final long m151297l0() {
        return f136725e.get(this);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: m */
    public void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136732l;
        if (C0995a.m1537a(atomicReferenceFieldUpdater, this, null, interfaceC39210l)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.f136774y) {
                if (obj == BufferedChannelKt.f136775z) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!C0995a.m1537a(f136732l, this, BufferedChannelKt.f136774y, BufferedChannelKt.f136775z));
        interfaceC39210l.invoke(m151287e0());
    }

    /* renamed from: n0 */
    public final long m151302n0() {
        return f136724d.get(this) & BufferedChannelKt.f136747G;
    }

    /* renamed from: o0 */
    public final boolean m151305o0() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136729i;
            C36817k<E> c36817kM151279a0 = (C36817k) atomicReferenceFieldUpdater.get(this);
            long jM151297l0 = m151297l0();
            if (m151302n0() <= jM151297l0) {
                return false;
            }
            int i11 = BufferedChannelKt.f136751b;
            long j11 = jM151297l0 / i11;
            if (c36817kM151279a0.f137211c == j11 || (c36817kM151279a0 = m151279a0(j11, c36817kM151279a0)) != null) {
                c36817kM151279a0.m152476b();
                if (m151312s0(c36817kM151279a0, (int) (jM151297l0 % i11), jM151297l0)) {
                    return true;
                }
                f136725e.compareAndSet(this, jM151297l0, jM151297l0 + 1);
            } else if (((C36817k) atomicReferenceFieldUpdater.get(this)).f137211c < j11) {
                return false;
            }
        }
    }

    /* renamed from: p0 */
    public final void m151306p0(long j11) {
        if ((f136727g.addAndGet(this, j11) & BufferedChannelKt.f136748H) != 0) {
            while ((f136727g.get(this) & BufferedChannelKt.f136748H) != 0) {
            }
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        return m151322x0(f136724d.get(this));
    }

    /* renamed from: r0 */
    public final void m151309r0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136732l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.f136774y : BufferedChannelKt.f136775z));
        if (obj == null) {
            return;
        }
        ((InterfaceC39210l) obj).invoke(m151287e0());
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: s */
    public boolean mo151311s() {
        return m151319v0(f136724d.get(this));
    }

    /* renamed from: s1 */
    public boolean mo151313s1() {
        return m151310r1(f136724d.get(this));
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: t */
    public InterfaceC37199e<E> mo151314t() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onReceive$1, 3);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        C35645f0.m144274n(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37200f(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(bufferedChannel$onReceive$2, 3), this.f136735c);
    }

    /* renamed from: t0 */
    public final boolean m151315t0(long j11, boolean z11) {
        int i11 = (int) (j11 >> 60);
        if (i11 == 0 || i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            m151272V(j11 & BufferedChannelKt.f136747G);
            return (z11 && m151305o0()) ? false : true;
        }
        if (i11 == 3) {
            m151270U(j11 & BufferedChannelKt.f136747G);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i11).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: t1 */
    public final String m151316t1() {
        String strValueOf;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("S=");
        sb3.append(m151302n0());
        sb3.append(",R=");
        sb3.append(m151297l0());
        sb3.append(",B=");
        sb3.append(m151285d0());
        sb3.append(",B'=");
        sb3.append(f136727g.get(this));
        sb3.append(",C=");
        AtomicLongFieldUpdater atomicLongFieldUpdater = f136724d;
        sb3.append((int) (atomicLongFieldUpdater.get(this) >> 60));
        sb3.append(',');
        sb2.append(sb3.toString());
        int i11 = (int) (atomicLongFieldUpdater.get(this) >> 60);
        if (i11 == 1) {
            sb2.append("CANCELLATION_STARTED,");
        } else if (i11 == 2) {
            sb2.append("CLOSED,");
        } else if (i11 == 3) {
            sb2.append("CANCELLED,");
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("SEND_SEGM=");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136728h;
        sb4.append(C37125r0.m152749b(atomicReferenceFieldUpdater.get(this)));
        sb4.append(",RCV_SEGM=");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f136729i;
        sb4.append(C37125r0.m152749b(atomicReferenceFieldUpdater2.get(this)));
        sb2.append(sb4.toString());
        if (!m151239A0()) {
            sb2.append(",EB_SEGM=" + C37125r0.m152749b(f136730j.get(this)));
        }
        sb2.append("  ");
        List listM142542Q = C35381h0.m142542Q(atomicReferenceFieldUpdater2.get(this), atomicReferenceFieldUpdater.get(this), f136730j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM142542Q) {
            if (((C36817k) obj) != BufferedChannelKt.f136750a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j11 = ((C36817k) next).f137211c;
            do {
                Object next2 = it.next();
                long j12 = ((C36817k) next2).f137211c;
                if (j11 > j12) {
                    next = next2;
                    j11 = j12;
                }
            } while (it.hasNext());
        }
        C36817k c36817k = (C36817k) next;
        do {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(C37125r0.m152749b(c36817k));
            sb5.append("=[");
            sb5.append(c36817k.mo152482h() ? "*" : "");
            sb5.append(c36817k.f137211c);
            sb5.append(",prev=");
            C36817k c36817k2 = (C36817k) c36817k.m152481g();
            sb5.append(c36817k2 != null ? C37125r0.m152749b(c36817k2) : null);
            sb5.append(',');
            sb2.append(sb5.toString());
            int i12 = BufferedChannelKt.f136751b;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objM151531y = c36817k.m151531y(i13);
                Object objM151530x = c36817k.m151530x(i13);
                if (objM151531y instanceof InterfaceC37109o) {
                    strValueOf = "cont";
                } else if (objM151531y instanceof InterfaceC37204j) {
                    strValueOf = "select";
                } else if (objM151531y instanceof C36824r) {
                    strValueOf = "receiveCatching";
                } else if (objM151531y instanceof C36804b) {
                    strValueOf = "send(broadcast)";
                } else if (objM151531y instanceof C36826t) {
                    strValueOf = "EB(" + objM151531y + ')';
                } else {
                    strValueOf = String.valueOf(objM151531y);
                }
                sb2.append('[' + i13 + "]=(" + strValueOf + ',' + objM151530x + "),");
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("next=");
            C36817k c36817k3 = (C36817k) c36817k.m152479e();
            sb6.append(c36817k3 != null ? C37125r0.m152749b(c36817k3) : null);
            sb6.append("]  ");
            sb2.append(sb6.toString());
            c36817k = (C36817k) c36817k.m152479e();
        } while (c36817k != null);
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f3, code lost:
    
        r3 = (kotlinx.coroutines.channels.C36817k) r3.m152479e();
     */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i11 = (int) (f136724d.get(this) >> 60);
        if (i11 == 2) {
            sb2.append("closed,");
        } else if (i11 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f136733a + ',');
        sb2.append("data=[");
        List listM142542Q = C35381h0.m142542Q(f136729i.get(this), f136728h.get(this), f136730j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM142542Q) {
            if (((C36817k) obj) != BufferedChannelKt.f136750a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j11 = ((C36817k) next).f137211c;
            do {
                Object next2 = it.next();
                long j12 = ((C36817k) next2).f137211c;
                if (j11 > j12) {
                    next = next2;
                    j11 = j12;
                }
            } while (it.hasNext());
        }
        C36817k c36817k = (C36817k) next;
        long jM151297l0 = m151297l0();
        long jM151302n0 = m151302n0();
        loop2: do {
            int i12 = BufferedChannelKt.f136751b;
            int i13 = 0;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                long j13 = (c36817k.f137211c * BufferedChannelKt.f136751b) + i13;
                if (j13 >= jM151302n0 && j13 >= jM151297l0) {
                    break loop2;
                }
                Object objM151531y = c36817k.m151531y(i13);
                Object objM151530x = c36817k.m151530x(i13);
                if (objM151531y instanceof InterfaceC37109o) {
                    string = (j13 >= jM151297l0 || j13 < jM151302n0) ? (j13 >= jM151302n0 || j13 < jM151297l0) ? "cont" : "send" : "receive";
                } else if (objM151531y instanceof InterfaceC37204j) {
                    string = (j13 >= jM151297l0 || j13 < jM151302n0) ? (j13 >= jM151302n0 || j13 < jM151297l0) ? "select" : "onSend" : "onReceive";
                } else if (objM151531y instanceof C36824r) {
                    string = "receiveCatching";
                } else if (objM151531y instanceof C36804b) {
                    string = "sendBroadcast";
                } else if (objM151531y instanceof C36826t) {
                    string = "EB(" + objM151531y + ')';
                } else if (C35645f0.m144267g(objM151531y, BufferedChannelKt.f136757h) ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.f136758i)) {
                    string = "resuming_sender";
                } else if (objM151531y == null ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.f136756g) ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.f136760k) ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.f136759j) ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.f136762m) ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.f136761l) ? true : C35645f0.m144267g(objM151531y, BufferedChannelKt.m151371z())) {
                    i13++;
                } else {
                    string = objM151531y.toString();
                }
                if (objM151530x != null) {
                    sb2.append('(' + string + ',' + objM151530x + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
            }
        } while (c36817k != null);
        if (C36694s0.m150380W7(sb2) == ',') {
            C35645f0.m144275o(sb2.deleteCharAt(sb2.length() - 1), "this.deleteCharAt(index)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* renamed from: u1 */
    public final boolean m151318u1(Object obj, E e11) {
        if (obj instanceof InterfaceC37204j) {
            return ((InterfaceC37204j) obj).mo153046k(this, e11);
        }
        if (obj instanceof C36824r) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C36824r c36824r = (C36824r) obj;
            C37114p<C36816j<? extends E>> c37114p = c36824r.f136809a;
            C36816j c36816jM151503b = C36816j.m151503b(C36816j.f136798b.m151519c(e11));
            InterfaceC39210l<E, C35487h2> interfaceC39210l = this.f136734b;
            return BufferedChannelKt.m151344F(c37114p, c36816jM151503b, interfaceC39210l != null ? OnUndeliveredElementKt.m152427a(interfaceC39210l, e11, c36824r.f136809a.getContext()) : null);
        }
        if (obj instanceof C36803a) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((C36803a) obj).m151336j(e11);
        }
        if (obj instanceof InterfaceC37109o) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC37109o interfaceC37109o = (InterfaceC37109o) obj;
            InterfaceC39210l<E, C35487h2> interfaceC39210l2 = this.f136734b;
            return BufferedChannelKt.m151344F(interfaceC37109o, e11, interfaceC39210l2 != null ? OnUndeliveredElementKt.m152427a(interfaceC39210l2, e11, interfaceC37109o.getContext()) : null);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* renamed from: v1 */
    public final boolean m151320v1(Object obj, C36817k<E> c36817k, int i11) {
        if (obj instanceof InterfaceC37109o) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.m151345G((InterfaceC37109o) obj, C35487h2.f133515a, null, 2, null);
        }
        if (obj instanceof InterfaceC37204j) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult trySelectDetailedResultM153035K = ((SelectImplementation) obj).m153035K(this, C35487h2.f133515a);
            if (trySelectDetailedResultM153035K == TrySelectDetailedResult.REREGISTER) {
                c36817k.m151527u(i11);
            }
            return trySelectDetailedResultM153035K == TrySelectDetailedResult.SUCCESSFUL;
        }
        if (obj instanceof C36804b) {
            return BufferedChannelKt.m151345G(((C36804b) obj).m151338a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public final Object m151213W0(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.m151371z()) {
            return this;
        }
        throw m151300m0();
    }

    /* renamed from: X0 */
    public static /* synthetic */ <E> Object m151214X0(BufferedChannel<E> bufferedChannel, InterfaceC35446e<? super E> interfaceC35446e) throws Throwable {
        C36817k<E> c36817k;
        C36817k<E> c36817k2 = (C36817k) f136729i.get(bufferedChannel);
        while (!bufferedChannel.mo151311s()) {
            long andIncrement = f136725e.getAndIncrement(bufferedChannel);
            int i11 = BufferedChannelKt.f136751b;
            long j11 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c36817k2.f137211c != j11) {
                C36817k<E> c36817kM151279a0 = bufferedChannel.m151279a0(j11, c36817k2);
                if (c36817kM151279a0 == null) {
                    continue;
                } else {
                    c36817k = c36817kM151279a0;
                }
            } else {
                c36817k = c36817k2;
            }
            BufferedChannel<E> bufferedChannel2 = bufferedChannel;
            Object objM151326z1 = bufferedChannel2.m151326z1(c36817k, i12, andIncrement, null);
            if (objM151326z1 != BufferedChannelKt.f136764o) {
                if (objM151326z1 == BufferedChannelKt.f136766q) {
                    if (andIncrement < bufferedChannel2.m151302n0()) {
                        c36817k.m152476b();
                    }
                    bufferedChannel = bufferedChannel2;
                    c36817k2 = c36817k;
                } else {
                    if (objM151326z1 == BufferedChannelKt.f136765p) {
                        return bufferedChannel2.m151286d1(c36817k, i12, andIncrement, interfaceC35446e);
                    }
                    c36817k.m152476b();
                    return objM151326z1;
                }
            } else {
                throw new IllegalStateException("unexpected");
            }
        }
        throw C37061o0.m152539o(bufferedChannel.m151295k0());
    }

    /* renamed from: k1 */
    public static /* synthetic */ <E> Object m151227k1(BufferedChannel<E> bufferedChannel, E e11, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C36817k<E> c36817k;
        C36817k<E> c36817k2 = (C36817k) f136728h.get(bufferedChannel);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(bufferedChannel);
            long j11 = andIncrement & BufferedChannelKt.f136747G;
            boolean zM151322x0 = bufferedChannel.m151322x0(andIncrement);
            int i11 = BufferedChannelKt.f136751b;
            long j12 = j11 / i11;
            int i12 = (int) (j11 % i11);
            if (c36817k2.f137211c != j12) {
                C36817k<E> c36817kM151281b0 = bufferedChannel.m151281b0(j12, c36817k2);
                if (c36817kM151281b0 == null) {
                    if (zM151322x0) {
                        Object objM151258N0 = bufferedChannel.m151258N0(e11, interfaceC35446e);
                        if (objM151258N0 == C35460b.m143544l()) {
                            return objM151258N0;
                        }
                    }
                } else {
                    c36817k = c36817kM151281b0;
                }
            } else {
                c36817k = c36817k2;
            }
            BufferedChannel<E> bufferedChannel2 = bufferedChannel;
            E e12 = e11;
            int iM151242B1 = bufferedChannel2.m151242B1(c36817k, i12, e12, j11, null, zM151322x0);
            if (iM151242B1 != 0) {
                if (iM151242B1 == 1) {
                    break;
                }
                if (iM151242B1 != 2) {
                    if (iM151242B1 != 3) {
                        if (iM151242B1 != 4) {
                            if (iM151242B1 == 5) {
                                c36817k.m152476b();
                            }
                            bufferedChannel = bufferedChannel2;
                            c36817k2 = c36817k;
                            e11 = e12;
                        } else {
                            if (j11 < bufferedChannel2.m151297l0()) {
                                c36817k.m152476b();
                            }
                            Object objM151258N02 = bufferedChannel2.m151258N0(e12, interfaceC35446e);
                            if (objM151258N02 == C35460b.m143544l()) {
                                return objM151258N02;
                            }
                        }
                    } else {
                        Object objM151308q1 = bufferedChannel2.m151308q1(c36817k, i12, e12, j11, interfaceC35446e);
                        if (objM151308q1 == C35460b.m143544l()) {
                            return objM151308q1;
                        }
                    }
                } else if (zM151322x0) {
                    c36817k.m152504r();
                    Object objM151258N03 = bufferedChannel2.m151258N0(e12, interfaceC35446e);
                    if (objM151258N03 == C35460b.m143544l()) {
                        return objM151258N03;
                    }
                }
            } else {
                c36817k.m152476b();
                break;
            }
        }
        return C35487h2.f133515a;
    }

    /* renamed from: A0 */
    public final boolean m151239A0() {
        long jM151285d0 = m151285d0();
        if (jM151285d0 != 0 && jM151285d0 != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* renamed from: A1 */
    public final Object m151240A1(C36817k<E> c36817k, int i11, long j11, Object obj) {
        while (true) {
            Object objM151531y = c36817k.m151531y(i11);
            if (objM151531y != null && objM151531y != BufferedChannelKt.f136756g) {
                if (objM151531y == BufferedChannelKt.f136755f) {
                    if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136760k)) {
                        m151276Y();
                        return c36817k.m151520A(i11);
                    }
                } else {
                    if (objM151531y != BufferedChannelKt.f136761l && objM151531y != BufferedChannelKt.f136759j) {
                        if (objM151531y == BufferedChannelKt.m151371z()) {
                            m151276Y();
                            return BufferedChannelKt.f136766q;
                        }
                        if (objM151531y != BufferedChannelKt.f136758i && c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136757h)) {
                            boolean z11 = objM151531y instanceof C36826t;
                            if (z11) {
                                objM151531y = ((C36826t) objM151531y).f136810a;
                            }
                            if (m151320v1(objM151531y, c36817k, i11)) {
                                c36817k.m151522C(i11, BufferedChannelKt.f136760k);
                                m151276Y();
                                return c36817k.m151520A(i11);
                            }
                            c36817k.m151522C(i11, BufferedChannelKt.f136761l);
                            c36817k.m151532z(i11, false);
                            if (z11) {
                                m151276Y();
                            }
                            return BufferedChannelKt.f136766q;
                        }
                    }
                    return BufferedChannelKt.f136766q;
                }
            } else if (j11 < (f136724d.get(this) & BufferedChannelKt.f136747G)) {
                if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136759j)) {
                    m151276Y();
                    return BufferedChannelKt.f136766q;
                }
            } else {
                if (obj == null) {
                    return BufferedChannelKt.f136765p;
                }
                if (c36817k.m151526t(i11, objM151531y, obj)) {
                    m151276Y();
                    return BufferedChannelKt.f136764o;
                }
            }
        }
    }

    /* renamed from: B0 */
    public final void m151241B0(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    /* renamed from: B1 */
    public final int m151242B1(C36817k<E> c36817k, int i11, E e11, long j11, Object obj, boolean z11) {
        c36817k.m151523D(i11, e11);
        if (z11) {
            return m151244C1(c36817k, i11, e11, j11, obj, z11);
        }
        Object objM151531y = c36817k.m151531y(i11);
        if (objM151531y == null) {
            if (m151259O(j11)) {
                if (c36817k.m151526t(i11, null, BufferedChannelKt.f136755f)) {
                    return 1;
                }
            } else {
                if (obj == null) {
                    return 3;
                }
                if (c36817k.m151526t(i11, null, obj)) {
                    return 2;
                }
            }
        } else if (objM151531y instanceof InterfaceC37113o3) {
            c36817k.m151527u(i11);
            if (m151318u1(objM151531y, e11)) {
                c36817k.m151522C(i11, BufferedChannelKt.f136760k);
                mo151261P0();
                return 0;
            }
            if (c36817k.m151528v(i11, BufferedChannelKt.f136762m) != BufferedChannelKt.f136762m) {
                c36817k.m151532z(i11, true);
                return 5;
            }
            return 5;
        }
        return m151244C1(c36817k, i11, e11, j11, obj, z11);
    }

    /* renamed from: C0 */
    public final void m151243C0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    /* renamed from: C1 */
    public final int m151244C1(C36817k<E> c36817k, int i11, E e11, long j11, Object obj, boolean z11) {
        while (true) {
            Object objM151531y = c36817k.m151531y(i11);
            if (objM151531y == null) {
                if (m151259O(j11) && !z11) {
                    if (c36817k.m151526t(i11, null, BufferedChannelKt.f136755f)) {
                        return 1;
                    }
                } else if (z11) {
                    if (c36817k.m151526t(i11, null, BufferedChannelKt.f136761l)) {
                        c36817k.m151532z(i11, false);
                        return 4;
                    }
                } else {
                    if (obj == null) {
                        return 3;
                    }
                    if (c36817k.m151526t(i11, null, obj)) {
                        return 2;
                    }
                }
            } else if (objM151531y == BufferedChannelKt.f136756g) {
                if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136755f)) {
                    return 1;
                }
            } else {
                if (objM151531y == BufferedChannelKt.f136762m) {
                    c36817k.m151527u(i11);
                    return 5;
                }
                if (objM151531y == BufferedChannelKt.f136759j) {
                    c36817k.m151527u(i11);
                    return 5;
                }
                if (objM151531y == BufferedChannelKt.m151371z()) {
                    c36817k.m151527u(i11);
                    m151274W();
                    return 4;
                }
                c36817k.m151527u(i11);
                if (objM151531y instanceof C36826t) {
                    objM151531y = ((C36826t) objM151531y).f136810a;
                }
                if (m151318u1(objM151531y, e11)) {
                    c36817k.m151522C(i11, BufferedChannelKt.f136760k);
                    mo151261P0();
                    return 0;
                }
                if (c36817k.m151528v(i11, BufferedChannelKt.f136762m) != BufferedChannelKt.f136762m) {
                    c36817k.m151532z(i11, true);
                }
                return 5;
            }
        }
    }

    /* renamed from: L0 */
    public final void m151256L0(InterfaceC37204j<?> interfaceC37204j) {
        interfaceC37204j.mo153043g(BufferedChannelKt.m151371z());
    }

    /* renamed from: O */
    public final boolean m151259O(long j11) {
        if (j11 >= m151285d0() && j11 >= m151297l0() + this.f136733a) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public final void m151264R() {
        boolean z11;
        boolean zM144267g;
        boolean zM144267g2;
        boolean zM144267g3;
        boolean z12;
        boolean z13;
        if (m151239A0()) {
            if (f136730j.get(this) != BufferedChannelKt.f136750a) {
                throw new IllegalStateException(("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this).toString());
            }
        } else if (((C36817k) f136729i.get(this)).f137211c > ((C36817k) f136730j.get(this)).f137211c) {
            throw new IllegalStateException(("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this).toString());
        }
        List listM142542Q = C35381h0.m142542Q(f136729i.get(this), f136728h.get(this), f136730j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM142542Q) {
            if (((C36817k) obj) != BufferedChannelKt.f136750a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long j11 = ((C36817k) next).f137211c;
                do {
                    Object next2 = it.next();
                    long j12 = ((C36817k) next2).f137211c;
                    if (j11 > j12) {
                        next = next2;
                        j11 = j12;
                    }
                } while (it.hasNext());
            }
            C36817k c36817k = (C36817k) next;
            if (c36817k.m152481g() == 0) {
                while (c36817k.m152479e() != 0) {
                    S sM152479e = c36817k.m152479e();
                    C35645f0.m144273m(sM152479e);
                    if (((C36817k) sM152479e).m152481g() != 0) {
                        S sM152479e2 = c36817k.m152479e();
                        C35645f0.m144273m(sM152479e2);
                        if (((C36817k) sM152479e2).m152481g() != c36817k) {
                            throw new IllegalStateException(("The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this).toString());
                        }
                    }
                    int i11 = BufferedChannelKt.f136751b;
                    int i12 = 0;
                    for (int i13 = 0; i13 < i11; i13++) {
                        Object objM151531y = c36817k.m151531y(i13);
                        if (!C35645f0.m144267g(objM151531y, BufferedChannelKt.f136755f) && !(objM151531y instanceof InterfaceC37113o3)) {
                            if (C35645f0.m144267g(objM151531y, BufferedChannelKt.f136762m)) {
                                zM144267g = true;
                            } else {
                                zM144267g = C35645f0.m144267g(objM151531y, BufferedChannelKt.f136761l);
                            }
                            if (zM144267g) {
                                zM144267g2 = true;
                            } else {
                                zM144267g2 = C35645f0.m144267g(objM151531y, BufferedChannelKt.m151371z());
                            }
                            if (zM144267g2) {
                                if (c36817k.m151530x(i13) == null) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    i12++;
                                } else {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } else {
                                if (C35645f0.m144267g(objM151531y, BufferedChannelKt.f136759j)) {
                                    zM144267g3 = true;
                                } else {
                                    zM144267g3 = C35645f0.m144267g(objM151531y, BufferedChannelKt.f136760k);
                                }
                                if (zM144267g3) {
                                    if (c36817k.m151530x(i13) == null) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (!z12) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                } else {
                                    throw new IllegalStateException(("Unexpected segment cell state: " + objM151531y + ".\nChannel state: " + this).toString());
                                }
                            }
                        }
                    }
                    if (i12 == BufferedChannelKt.f136751b) {
                        if (c36817k != f136729i.get(this) && c36817k != f136728h.get(this) && c36817k != f136730j.get(this)) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (!z11) {
                            throw new IllegalStateException(("Logically removed segment is reachable.\nChannel state: " + this).toString());
                        }
                    }
                    S sM152479e3 = c36817k.m152479e();
                    C35645f0.m144273m(sM152479e3);
                    c36817k = (C36817k) sM152479e3;
                }
                return;
            }
            throw new IllegalStateException(("All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this).toString());
        }
        throw new NoSuchElementException();
    }

    /* renamed from: R0 */
    public final void m151265R0(InterfaceC37113o3 interfaceC37113o3, C36817k<E> c36817k, int i11) {
        mo151263Q0();
        interfaceC37113o3.invokeOnCancellation(c36817k, i11);
    }

    /* renamed from: T0 */
    public final Object m151269T0(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.m151371z()) {
            return obj2;
        }
        throw m151295k0();
    }

    /* renamed from: U */
    public final void m151270U(long j11) {
        m151290g1(m151272V(j11));
    }

    /* renamed from: U0 */
    public final Object m151271U0(Object obj, Object obj2) {
        Object objM151519c;
        if (obj2 == BufferedChannelKt.m151371z()) {
            objM151519c = C36816j.f136798b.m151517a(m151287e0());
        } else {
            objM151519c = C36816j.f136798b.m151519c(obj2);
        }
        return C36816j.m151503b(objM151519c);
    }

    /* renamed from: V */
    public final C36817k<E> m151272V(long j11) {
        C36817k<E> c36817kM151266S = m151266S();
        if (mo151324y0()) {
            long jM151245D0 = m151245D0(c36817kM151266S);
            if (jM151245D0 != -1) {
                m151275X(jM151245D0);
            }
        }
        m151262Q(c36817kM151266S, j11);
        return c36817kM151266S;
    }

    /* renamed from: V0 */
    public final Object m151273V0(Object obj, Object obj2) throws Throwable {
        if (obj2 == BufferedChannelKt.m151371z()) {
            if (m151287e0() == null) {
                return null;
            }
            throw m151295k0();
        }
        return obj2;
    }

    /* renamed from: W */
    public final void m151274W() {
        mo151190r();
    }

    /* renamed from: Y */
    public final void m151276Y() {
        if (m151239A0()) {
            return;
        }
        C36817k<E> c36817k = (C36817k) f136730j.get(this);
        while (true) {
            long andIncrement = f136726f.getAndIncrement(this);
            int i11 = BufferedChannelKt.f136751b;
            long j11 = andIncrement / i11;
            if (m151302n0() <= andIncrement) {
                if (c36817k.f137211c < j11 && c36817k.m152479e() != 0) {
                    m151252H0(j11, c36817k);
                }
                m151232q0(this, 0L, 1, null);
                return;
            }
            if (c36817k.f137211c != j11) {
                C36817k<E> c36817kM151277Z = m151277Z(j11, c36817k, andIncrement);
                if (c36817kM151277Z == null) {
                    continue;
                } else {
                    c36817k = c36817kM151277Z;
                }
            }
            if (m151323x1(c36817k, (int) (andIncrement % i11), andIncrement)) {
                m151232q0(this, 0L, 1, null);
                return;
            }
            m151232q0(this, 0L, 1, null);
        }
    }

    /* renamed from: a1 */
    public final <R> R m151280a1(Object obj, InterfaceC39210l<? super E, ? extends R> interfaceC39210l, InterfaceC39215q<? super C36817k<E>, ? super Integer, ? super Long, ? extends R> interfaceC39215q, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC39215q<? super C36817k<E>, ? super Integer, ? super Long, ? extends R> interfaceC39215q2) {
        C36817k c36817k;
        InterfaceC37113o3 interfaceC37113o3;
        C36817k c36817k2 = (C36817k) f136729i.get(this);
        while (!mo151311s()) {
            long andIncrement = f136725e.getAndIncrement(this);
            int i11 = BufferedChannelKt.f136751b;
            long j11 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c36817k2.f137211c != j11) {
                C36817k c36817kM151279a0 = m151279a0(j11, c36817k2);
                if (c36817kM151279a0 == null) {
                    continue;
                } else {
                    c36817k = c36817kM151279a0;
                }
            } else {
                c36817k = c36817k2;
            }
            Object obj2 = obj;
            C37063p0 c37063p0 = (Object) m151326z1(c36817k, i12, andIncrement, obj2);
            c36817k2 = c36817k;
            if (c37063p0 == BufferedChannelKt.f136764o) {
                if (obj2 instanceof InterfaceC37113o3) {
                    interfaceC37113o3 = (InterfaceC37113o3) obj2;
                } else {
                    interfaceC37113o3 = null;
                }
                if (interfaceC37113o3 != null) {
                    m151265R0(interfaceC37113o3, c36817k2, i12);
                }
                return interfaceC39215q.invoke(c36817k2, Integer.valueOf(i12), Long.valueOf(andIncrement));
            }
            if (c37063p0 == BufferedChannelKt.f136766q) {
                if (andIncrement < m151302n0()) {
                    c36817k2.m152476b();
                }
                obj = obj2;
            } else {
                if (c37063p0 == BufferedChannelKt.f136765p) {
                    return interfaceC39215q2.invoke(c36817k2, Integer.valueOf(i12), Long.valueOf(andIncrement));
                }
                c36817k2.m152476b();
                return interfaceC39210l.invoke(c37063p0);
            }
        }
        return interfaceC39199a.invoke();
    }

    /* renamed from: c0 */
    public final Object m151283c0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, ? extends Object> interfaceC39210l, Object obj) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, obj, obj2, interfaceC39210l.invoke(obj2)));
        return obj2;
    }

    /* renamed from: c1 */
    public final void m151284c1(C36817k<E> c36817k, int i11, long j11, InterfaceC37113o3 interfaceC37113o3, InterfaceC39210l<? super E, C35487h2> interfaceC39210l, InterfaceC39199a<C35487h2> interfaceC39199a) {
        C36817k c36817k2;
        InterfaceC37113o3 interfaceC37113o32;
        C37063p0 c37063p0 = (Object) m151326z1(c36817k, i11, j11, interfaceC37113o3);
        BufferedChannel<E> bufferedChannel = this;
        if (c37063p0 == BufferedChannelKt.f136764o) {
            m151265R0(interfaceC37113o3, c36817k, i11);
            return;
        }
        if (c37063p0 == BufferedChannelKt.f136766q) {
            if (j11 < m151302n0()) {
                c36817k.m152476b();
            }
            C36817k c36817k3 = (C36817k) f136729i.get(this);
            while (!mo151311s()) {
                long andIncrement = f136725e.getAndIncrement(this);
                int i12 = BufferedChannelKt.f136751b;
                long j12 = andIncrement / i12;
                int i13 = (int) (andIncrement % i12);
                if (c36817k3.f137211c != j12) {
                    C36817k c36817kM151279a0 = m151279a0(j12, c36817k3);
                    if (c36817kM151279a0 == null) {
                        continue;
                    } else {
                        c36817k2 = c36817kM151279a0;
                    }
                } else {
                    c36817k2 = c36817k3;
                }
                BufferedChannel<E> bufferedChannel2 = bufferedChannel;
                C37063p0 c37063p02 = (Object) bufferedChannel2.m151326z1(c36817k2, i13, andIncrement, interfaceC37113o3);
                c36817k3 = c36817k2;
                if (c37063p02 == BufferedChannelKt.f136764o) {
                    if (C0264s.m968a(interfaceC37113o3)) {
                        interfaceC37113o32 = interfaceC37113o3;
                    } else {
                        interfaceC37113o32 = null;
                    }
                    if (interfaceC37113o32 != null) {
                        m151265R0(interfaceC37113o32, c36817k3, i13);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    return;
                }
                if (c37063p02 == BufferedChannelKt.f136766q) {
                    if (andIncrement < m151302n0()) {
                        c36817k3.m152476b();
                    }
                    bufferedChannel = bufferedChannel2;
                } else {
                    if (c37063p02 != BufferedChannelKt.f136765p) {
                        c36817k3.m152476b();
                        interfaceC39210l.invoke(c37063p02);
                        return;
                    }
                    throw new IllegalStateException("unexpected");
                }
            }
            interfaceC39199a.invoke();
            return;
        }
        c36817k.m152476b();
        interfaceC39210l.invoke(c37063p0);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(@Nullable CancellationException cancellationException) {
        mo151186P(cancellationException);
    }

    /* renamed from: d1 */
    public final Object m151286d1(C36817k<E> c36817k, int i11, long j11, InterfaceC35446e<? super E> interfaceC35446e) {
        InterfaceC39210l<E, C35487h2> interfaceC39210l;
        InterfaceC35450i context;
        C36817k c36817k2;
        C37114p c37114pM152743b = C37124r.m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        try {
            Object objM151326z1 = m151326z1(c36817k, i11, j11, c37114pM152743b);
            if (objM151326z1 == BufferedChannelKt.f136764o) {
                m151265R0(c37114pM152743b, c36817k, i11);
            } else {
                InterfaceC39210l<Throwable, C35487h2> interfaceC39210lM152427a = null;
                interfaceC39210lM152427a = null;
                C37114p c37114p = null;
                if (objM151326z1 == BufferedChannelKt.f136766q) {
                    if (j11 < m151302n0()) {
                        c36817k.m152476b();
                    }
                    C36817k c36817k3 = (C36817k) f136729i.get(this);
                    while (true) {
                        if (mo151311s()) {
                            m151255K0(c37114pM152743b);
                            break;
                        }
                        long andIncrement = f136725e.getAndIncrement(this);
                        int i12 = BufferedChannelKt.f136751b;
                        long j12 = andIncrement / i12;
                        int i13 = (int) (andIncrement % i12);
                        if (c36817k3.f137211c != j12) {
                            C36817k c36817kM151279a0 = m151279a0(j12, c36817k3);
                            if (c36817kM151279a0 != null) {
                                c36817k2 = c36817kM151279a0;
                            }
                        } else {
                            c36817k2 = c36817k3;
                        }
                        objM151326z1 = m151326z1(c36817k2, i13, andIncrement, c37114pM152743b);
                        C36817k c36817k4 = c36817k2;
                        if (objM151326z1 == BufferedChannelKt.f136764o) {
                            if (C0264s.m968a(c37114pM152743b)) {
                                c37114p = c37114pM152743b;
                            }
                            if (c37114p != null) {
                                m151265R0(c37114p, c36817k4, i13);
                            }
                        } else if (objM151326z1 == BufferedChannelKt.f136766q) {
                            if (andIncrement < m151302n0()) {
                                c36817k4.m152476b();
                            }
                            c36817k3 = c36817k4;
                        } else if (objM151326z1 != BufferedChannelKt.f136765p) {
                            c36817k4.m152476b();
                            interfaceC39210l = this.f136734b;
                            if (interfaceC39210l != null) {
                                context = c37114pM152743b.getContext();
                            }
                        } else {
                            throw new IllegalStateException("unexpected");
                        }
                    }
                } else {
                    c36817k.m152476b();
                    interfaceC39210l = this.f136734b;
                    if (interfaceC39210l != null) {
                        context = c37114pM152743b.getContext();
                        interfaceC39210lM152427a = OnUndeliveredElementKt.m152427a(interfaceC39210l, objM151326z1, context);
                    }
                    c37114pM152743b.resume(objM151326z1, interfaceC39210lM152427a);
                }
            }
            Object result = c37114pM152743b.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            return result;
        } catch (Throwable th2) {
            c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th2;
        }
    }

    /* renamed from: e1 */
    public final void m151288e1(InterfaceC37204j<?> interfaceC37204j, Object obj) {
        C36817k c36817k;
        InterfaceC37113o3 interfaceC37113o3;
        C36817k c36817k2 = (C36817k) f136729i.get(this);
        while (!mo151311s()) {
            long andIncrement = f136725e.getAndIncrement(this);
            int i11 = BufferedChannelKt.f136751b;
            long j11 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c36817k2.f137211c != j11) {
                C36817k c36817kM151279a0 = m151279a0(j11, c36817k2);
                if (c36817kM151279a0 == null) {
                    continue;
                } else {
                    c36817k = c36817kM151279a0;
                }
            } else {
                c36817k = c36817k2;
            }
            InterfaceC37204j<?> interfaceC37204j2 = interfaceC37204j;
            Object objM151326z1 = m151326z1(c36817k, i12, andIncrement, interfaceC37204j2);
            c36817k2 = c36817k;
            if (objM151326z1 == BufferedChannelKt.f136764o) {
                if (interfaceC37204j2 instanceof InterfaceC37113o3) {
                    interfaceC37113o3 = (InterfaceC37113o3) interfaceC37204j2;
                } else {
                    interfaceC37113o3 = null;
                }
                if (interfaceC37113o3 != null) {
                    m151265R0(interfaceC37113o3, c36817k2, i12);
                    return;
                }
                return;
            }
            if (objM151326z1 == BufferedChannelKt.f136766q) {
                if (andIncrement < m151302n0()) {
                    c36817k2.m152476b();
                }
                interfaceC37204j = interfaceC37204j2;
            } else {
                if (objM151326z1 != BufferedChannelKt.f136765p) {
                    c36817k2.m152476b();
                    interfaceC37204j2.mo153043g(objM151326z1);
                    return;
                }
                throw new IllegalStateException("unexpected");
            }
        }
        m151256L0(interfaceC37204j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f1 */
    public void mo151189f1(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        C36817k c36817k;
        InterfaceC37113o3 interfaceC37113o3;
        C36817k c36817k2 = (C36817k) f136728h.get(this);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(this);
            long j11 = andIncrement & BufferedChannelKt.f136747G;
            boolean zM151322x0 = m151322x0(andIncrement);
            int i11 = BufferedChannelKt.f136751b;
            long j12 = j11 / i11;
            int i12 = (int) (j11 % i11);
            if (c36817k2.f137211c != j12) {
                C36817k c36817kM151281b0 = m151281b0(j12, c36817k2);
                if (c36817kM151281b0 == null) {
                    if (zM151322x0) {
                        m151257M0(obj, interfaceC37204j);
                        return;
                    }
                } else {
                    c36817k = c36817kM151281b0;
                }
            } else {
                c36817k = c36817k2;
            }
            InterfaceC37204j<?> interfaceC37204j2 = interfaceC37204j;
            Object obj2 = obj;
            int iM151242B1 = m151242B1(c36817k, i12, obj2, j11, interfaceC37204j2, zM151322x0);
            c36817k2 = c36817k;
            if (iM151242B1 != 0) {
                if (iM151242B1 != 1) {
                    if (iM151242B1 != 2) {
                        if (iM151242B1 != 3) {
                            if (iM151242B1 != 4) {
                                if (iM151242B1 == 5) {
                                    c36817k2.m152476b();
                                }
                                obj = obj2;
                                interfaceC37204j = interfaceC37204j2;
                            } else {
                                if (j11 < m151297l0()) {
                                    c36817k2.m152476b();
                                }
                                m151257M0(obj2, interfaceC37204j2);
                                return;
                            }
                        } else {
                            throw new IllegalStateException("unexpected");
                        }
                    } else {
                        if (zM151322x0) {
                            c36817k2.m152504r();
                            m151257M0(obj2, interfaceC37204j2);
                            return;
                        }
                        if (interfaceC37204j2 instanceof InterfaceC37113o3) {
                            interfaceC37113o3 = (InterfaceC37113o3) interfaceC37204j2;
                        } else {
                            interfaceC37113o3 = null;
                        }
                        if (interfaceC37113o3 != null) {
                            m151267S0(interfaceC37113o3, c36817k2, i12);
                            return;
                        }
                        return;
                    }
                } else {
                    interfaceC37204j2.mo153043g(C35487h2.f133515a);
                    return;
                }
            } else {
                c36817k2.m152476b();
                interfaceC37204j2.mo153043g(C35487h2.f133515a);
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public boolean isEmpty() {
        if (mo151311s() || m151305o0()) {
            return false;
        }
        return !mo151311s();
    }

    /* renamed from: k0 */
    public final Throwable m151295k0() {
        Throwable thM151287e0 = m151287e0();
        if (thM151287e0 == null) {
            return new ClosedReceiveChannelException(C36818l.f136804a);
        }
        return thM151287e0;
    }

    @Nullable
    /* renamed from: l1 */
    public Object mo151298l1(E e11, @NotNull InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return m151228m1(this, e11, interfaceC35446e);
    }

    @NotNull
    /* renamed from: m0 */
    public final Throwable m151300m0() {
        Throwable thM151287e0 = m151287e0();
        if (thM151287e0 == null) {
            return new ClosedSendChannelException(C36818l.f136804a);
        }
        return thM151287e0;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @InterfaceC35066i
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
    @Nullable
    /* renamed from: n */
    public Object mo151301n(@NotNull InterfaceC35446e<? super E> interfaceC35446e) {
        return InterfaceC36813g.a.m151490e(this, interfaceC35446e);
    }

    /* renamed from: n1 */
    public final <R> R m151303n1(E e11, @Nullable Object obj, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC39214p<? super C36817k<E>, ? super Integer, ? extends R> interfaceC39214p, @NotNull InterfaceC39199a<? extends R> interfaceC39199a2, @NotNull InterfaceC39216r<? super C36817k<E>, ? super Integer, ? super E, ? super Long, ? extends R> interfaceC39216r) {
        BufferedChannel<E> bufferedChannel;
        E e12;
        Object obj2;
        InterfaceC37113o3 interfaceC37113o3;
        C36817k c36817k = (C36817k) f136728h.get(this);
        while (true) {
            long andIncrement = f136724d.getAndIncrement(this);
            long j11 = BufferedChannelKt.f136747G & andIncrement;
            boolean zM151322x0 = m151322x0(andIncrement);
            int i11 = BufferedChannelKt.f136751b;
            long j12 = j11 / i11;
            int i12 = (int) (j11 % i11);
            if (c36817k.f137211c != j12) {
                C36817k c36817kM151281b0 = m151281b0(j12, c36817k);
                if (c36817kM151281b0 == null) {
                    if (zM151322x0) {
                        return interfaceC39199a2.invoke();
                    }
                } else {
                    c36817k = c36817kM151281b0;
                    bufferedChannel = this;
                    obj2 = obj;
                    e12 = e11;
                }
            } else {
                bufferedChannel = this;
                e12 = e11;
                obj2 = obj;
            }
            int iM151242B1 = bufferedChannel.m151242B1(c36817k, i12, e12, j11, obj2, zM151322x0);
            if (iM151242B1 != 0) {
                if (iM151242B1 != 1) {
                    if (iM151242B1 != 2) {
                        if (iM151242B1 != 3) {
                            if (iM151242B1 != 4) {
                                if (iM151242B1 == 5) {
                                    c36817k.m152476b();
                                }
                            } else {
                                if (j11 < m151297l0()) {
                                    c36817k.m152476b();
                                }
                                return interfaceC39199a2.invoke();
                            }
                        } else {
                            return interfaceC39216r.invoke(c36817k, Integer.valueOf(i12), e11, Long.valueOf(j11));
                        }
                    } else {
                        if (zM151322x0) {
                            c36817k.m152504r();
                            return interfaceC39199a2.invoke();
                        }
                        if (obj instanceof InterfaceC37113o3) {
                            interfaceC37113o3 = (InterfaceC37113o3) obj;
                        } else {
                            interfaceC37113o3 = null;
                        }
                        if (interfaceC37113o3 != null) {
                            m151267S0(interfaceC37113o3, c36817k, i12);
                        }
                        return interfaceC39214p.invoke(c36817k, Integer.valueOf(i12));
                    }
                } else {
                    return interfaceC39199a.invoke();
                }
            } else {
                c36817k.m152476b();
                return interfaceC39199a.invoke();
            }
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: o */
    public Object mo151304o(@NotNull InterfaceC35446e<? super C36816j<? extends E>> interfaceC35446e) {
        return m151215Y0(this, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e11) {
        return InterfaceC36813g.a.m151488c(this, e11);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC36765z0(expression = "tryReceive().getOrNull()", imports = {}))
    @Nullable
    public E poll() {
        return (E) InterfaceC36813g.a.m151489d(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0102  */
    /* renamed from: q1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m151308q1(C36817k<E> c36817k, int i11, E e11, long j11, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35487h2 c35487h2;
        Object result;
        C36817k c36817kM151281b0;
        C37114p c37114p;
        C37114p c37114pM152743b = C37124r.m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        try {
            int iM151242B1 = m151242B1(c36817k, i11, e11, j11, c37114pM152743b, false);
            if (iM151242B1 != 0) {
                if (iM151242B1 != 1) {
                    if (iM151242B1 == 2) {
                        m151267S0(c37114pM152743b, c36817k, i11);
                    } else {
                        if (iM151242B1 != 4) {
                            String str = "unexpected";
                            if (iM151242B1 == 5) {
                                c36817k.m152476b();
                                C36817k c36817k2 = (C36817k) f136728h.get(this);
                                while (true) {
                                    long andIncrement = f136724d.getAndIncrement(this);
                                    long j12 = BufferedChannelKt.f136747G & andIncrement;
                                    boolean zM151322x0 = m151322x0(andIncrement);
                                    int i12 = BufferedChannelKt.f136751b;
                                    long j13 = j12 / i12;
                                    int i13 = (int) (j12 % i12);
                                    String str2 = str;
                                    if (c36817k2.f137211c != j13) {
                                        c36817kM151281b0 = m151281b0(j13, c36817k2);
                                        if (c36817kM151281b0 == null) {
                                            if (zM151322x0) {
                                                break;
                                            }
                                            str = str2;
                                        }
                                    } else {
                                        c36817kM151281b0 = c36817k2;
                                    }
                                    int iM151242B12 = m151242B1(c36817kM151281b0, i13, e11, j12, c37114pM152743b, zM151322x0);
                                    if (iM151242B12 != 0) {
                                        if (iM151242B12 != 1) {
                                            if (iM151242B12 != 2) {
                                                if (iM151242B12 != 3) {
                                                    if (iM151242B12 != 4) {
                                                        if (iM151242B12 == 5) {
                                                            c36817kM151281b0.m152476b();
                                                        }
                                                        str = str2;
                                                        c36817k2 = c36817kM151281b0;
                                                    } else if (j12 < m151297l0()) {
                                                        c36817kM151281b0.m152476b();
                                                    }
                                                } else {
                                                    throw new IllegalStateException(str2);
                                                }
                                            } else if (zM151322x0) {
                                                c36817kM151281b0.m152504r();
                                            } else {
                                                if (C0264s.m968a(c37114pM152743b)) {
                                                    c37114p = c37114pM152743b;
                                                } else {
                                                    c37114p = null;
                                                }
                                                if (c37114p != null) {
                                                    m151267S0(c37114p, c36817kM151281b0, i13);
                                                }
                                            }
                                        } else {
                                            Result.C35324a c35324a = Result.Companion;
                                            c35487h2 = C35487h2.f133515a;
                                            break;
                                        }
                                    } else {
                                        c36817kM151281b0.m152476b();
                                        Result.C35324a c35324a2 = Result.Companion;
                                        c35487h2 = C35487h2.f133515a;
                                        break;
                                    }
                                }
                            } else {
                                throw new IllegalStateException("unexpected");
                            }
                        } else if (j11 < m151297l0()) {
                            c36817k.m152476b();
                        }
                        m151260O0(e11, c37114pM152743b);
                    }
                    result = c37114pM152743b.getResult();
                    if (result == C35460b.m143544l()) {
                        C33548f.m135800c(interfaceC35446e);
                    }
                    if (result != C35460b.m143544l()) {
                        return result;
                    }
                    return C35487h2.f133515a;
                }
                Result.C35324a c35324a3 = Result.Companion;
                c35487h2 = C35487h2.f133515a;
            } else {
                c36817k.m152476b();
                Result.C35324a c35324a4 = Result.Companion;
                c35487h2 = C35487h2.f133515a;
            }
            c37114pM152743b.resumeWith(Result.m170506constructorimpl(c35487h2));
            result = c37114pM152743b.getResult();
            if (result == C35460b.m143544l()) {
            }
            if (result != C35460b.m143544l()) {
            }
        } catch (Throwable th2) {
            c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th2;
        }
    }

    /* renamed from: r1 */
    public final boolean m151310r1(long j11) {
        if (m151322x0(j11)) {
            return false;
        }
        return !m151259O(j11 & BufferedChannelKt.f136747G);
    }

    /* renamed from: s0 */
    public final boolean m151312s0(C36817k<E> c36817k, int i11, long j11) {
        Object objM151531y;
        do {
            objM151531y = c36817k.m151531y(i11);
            if (objM151531y != null && objM151531y != BufferedChannelKt.f136756g) {
                if (objM151531y == BufferedChannelKt.f136755f) {
                    return true;
                }
                if (objM151531y == BufferedChannelKt.f136761l || objM151531y == BufferedChannelKt.m151371z() || objM151531y == BufferedChannelKt.f136760k || objM151531y == BufferedChannelKt.f136759j) {
                    return false;
                }
                if (objM151531y == BufferedChannelKt.f136758i) {
                    return true;
                }
                if (objM151531y == BufferedChannelKt.f136757h || j11 != m151297l0()) {
                    return false;
                }
                return true;
            }
        } while (!c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136759j));
        m151276Y();
        return false;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: u */
    public Object mo151317u(@NotNull InterfaceC35446e<? super E> interfaceC35446e) {
        return m151214X0(this, interfaceC35446e);
    }

    /* renamed from: w1 */
    public final void m151321w1(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, Long> interfaceC39210l, Object obj) {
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

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m151227k1(this, e11, interfaceC35446e);
    }

    /* renamed from: x1 */
    public final boolean m151323x1(C36817k<E> c36817k, int i11, long j11) {
        Object objM151531y = c36817k.m151531y(i11);
        if ((objM151531y instanceof InterfaceC37113o3) && j11 >= f136725e.get(this) && c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136758i)) {
            if (m151320v1(objM151531y, c36817k, i11)) {
                c36817k.m151522C(i11, BufferedChannelKt.f136755f);
                return true;
            }
            c36817k.m151522C(i11, BufferedChannelKt.f136761l);
            c36817k.m151532z(i11, false);
            return false;
        }
        return m151325y1(c36817k, i11, j11);
    }

    /* renamed from: y1 */
    public final boolean m151325y1(C36817k<E> c36817k, int i11, long j11) {
        while (true) {
            Object objM151531y = c36817k.m151531y(i11);
            if (objM151531y instanceof InterfaceC37113o3) {
                if (j11 < f136725e.get(this)) {
                    if (c36817k.m151526t(i11, objM151531y, new C36826t((InterfaceC37113o3) objM151531y))) {
                        return true;
                    }
                } else if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136758i)) {
                    if (m151320v1(objM151531y, c36817k, i11)) {
                        c36817k.m151522C(i11, BufferedChannelKt.f136755f);
                        return true;
                    }
                    c36817k.m151522C(i11, BufferedChannelKt.f136761l);
                    c36817k.m151532z(i11, false);
                    return false;
                }
            } else {
                if (objM151531y == BufferedChannelKt.f136761l) {
                    return false;
                }
                if (objM151531y == null) {
                    if (c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136756g)) {
                        return true;
                    }
                } else {
                    if (objM151531y == BufferedChannelKt.f136755f || objM151531y == BufferedChannelKt.f136759j || objM151531y == BufferedChannelKt.f136760k || objM151531y == BufferedChannelKt.f136762m || objM151531y == BufferedChannelKt.m151371z()) {
                        return true;
                    }
                    if (objM151531y != BufferedChannelKt.f136757h) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM151531y).toString());
                    }
                }
            }
        }
    }

    /* renamed from: z1 */
    public final Object m151326z1(C36817k<E> c36817k, int i11, long j11, Object obj) {
        Object objM151531y = c36817k.m151531y(i11);
        if (objM151531y == null) {
            if (j11 >= (f136724d.get(this) & BufferedChannelKt.f136747G)) {
                if (obj == null) {
                    return BufferedChannelKt.f136765p;
                }
                if (c36817k.m151526t(i11, objM151531y, obj)) {
                    m151276Y();
                    return BufferedChannelKt.f136764o;
                }
            }
        } else if (objM151531y == BufferedChannelKt.f136755f && c36817k.m151526t(i11, objM151531y, BufferedChannelKt.f136760k)) {
            m151276Y();
            return c36817k.m151520A(i11);
        }
        return m151240A1(c36817k, i11, j11, obj);
    }

    public /* synthetic */ BufferedChannel(int i11, InterfaceC39210l interfaceC39210l, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : interfaceC39210l);
    }

    /* renamed from: f0 */
    public static /* synthetic */ void m151219f0() {
    }

    /* renamed from: g0 */
    public static /* synthetic */ void m151220g0() {
    }

    /* renamed from: h0 */
    public static /* synthetic */ void m151222h0() {
    }

    /* renamed from: i0 */
    public static /* synthetic */ void m151224i0() {
    }

    /* renamed from: j0 */
    public static /* synthetic */ void m151226j0() {
    }

    @InterfaceC37170s1
    /* renamed from: u0 */
    public static /* synthetic */ void m151233u0() {
    }

    @InterfaceC37170s1
    /* renamed from: w0 */
    public static /* synthetic */ void m151235w0() {
    }

    @InterfaceC37170s1
    /* renamed from: z0 */
    public static /* synthetic */ void m151238z0() {
    }

    /* renamed from: I0 */
    public void mo151253I0() {
    }

    /* renamed from: P0 */
    public void mo151261P0() {
    }

    /* renamed from: Q0 */
    public void mo151263Q0() {
    }
}
