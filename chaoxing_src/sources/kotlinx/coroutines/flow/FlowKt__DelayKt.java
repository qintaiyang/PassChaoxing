package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.InterfaceC36586s0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.C36723h;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37219t1;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n1#2:416\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__DelayKt {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC37219t1
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m151831a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, final long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? interfaceC36951e : m151835e(interfaceC36951e, new InterfaceC39210l<T, Long>() { // from class: kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Long invoke(T t11) {
                    return Long.valueOf(j11);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Long invoke(Object obj) {
                    return invoke((FlowKt__DelayKt$debounce$2<T>) obj);
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    @InterfaceC38925j(name = "debounceDuration")
    @InterfaceC36586s0
    @InterfaceC37219t1
    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151834d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull final InterfaceC39210l<? super T, C36723h> interfaceC39210l) {
        return m151835e(interfaceC36951e, new InterfaceC39210l<T, Long>() { // from class: kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Long invoke(Object obj) {
                return invoke((FlowKt__DelayKt$debounce$3<T>) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Long invoke(T t11) {
                return Long.valueOf(DelayKt.m151021e(interfaceC39210l.invoke(t11).m150701o0()));
            }
        });
    }

    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151835e(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39210l<? super T, Long> interfaceC39210l) {
        return FlowCoroutineKt.m152257b(new FlowKt__DelayKt$debounceInternal$1(interfaceC39210l, interfaceC36951e, null));
    }

    @NotNull
    /* renamed from: f */
    public static final ReceiveChannel<C35487h2> m151836f(@NotNull InterfaceC37110o0 interfaceC37110o0, long j11, long j12) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j11 + " ms").toString());
        }
        if (j12 >= 0) {
            return ProduceKt.m151455h(interfaceC37110o0, null, 0, new FlowKt__DelayKt$fixedPeriodTicker$3(j12, j11, null), 1, null);
        }
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j12 + " ms").toString());
    }

    /* renamed from: g */
    public static /* synthetic */ ReceiveChannel m151837g(InterfaceC37110o0 interfaceC37110o0, long j11, long j12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j12 = j11;
        }
        return C36953g.m152230y0(interfaceC37110o0, j11, j12);
    }

    @InterfaceC37219t1
    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36951e<T> m151838h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        if (j11 > 0) {
            return FlowCoroutineKt.m152257b(new FlowKt__DelayKt$sample$2(j11, interfaceC36951e, null));
        }
        throw new IllegalArgumentException("Sample period should be positive");
    }

    /* renamed from: k */
    public static final <T> InterfaceC36951e<T> m151841k(InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        return FlowCoroutineKt.m152257b(new FlowKt__DelayKt$timeoutInternal$1(j11, interfaceC36951e, null));
    }

    @InterfaceC36586s0
    @InterfaceC37219t1
    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36951e<T> m151832b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39210l<? super T, Long> interfaceC39210l) {
        return m151835e(interfaceC36951e, interfaceC39210l);
    }

    @InterfaceC37219t1
    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36951e<T> m151833c(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        return C36953g.m152150a0(interfaceC36951e, DelayKt.m151021e(j11));
    }

    @InterfaceC37219t1
    @NotNull
    /* renamed from: i */
    public static final <T> InterfaceC36951e<T> m151839i(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        return C36953g.m152076B1(interfaceC36951e, DelayKt.m151021e(j11));
    }

    @InterfaceC37219t1
    @NotNull
    /* renamed from: j */
    public static final <T> InterfaceC36951e<T> m151840j(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        return m151841k(interfaceC36951e, j11);
    }
}
