package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", m135786f = "TickerChannels.kt", m135787i = {}, m135788l = {72, 73}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TickerChannelsKt$ticker$3 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super C35487h2>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ long $initialDelayMillis;
    final /* synthetic */ TickerMode $mode;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.TickerChannelsKt$ticker$3$a */
    public /* synthetic */ class C36806a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136779a;

        static {
            int[] iArr = new int[TickerMode.values().length];
            try {
                iArr[TickerMode.FIXED_PERIOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TickerMode.FIXED_DELAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f136779a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickerChannelsKt$ticker$3(TickerMode tickerMode, long j11, long j12, InterfaceC35446e<? super TickerChannelsKt$ticker$3> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$mode = tickerMode;
        this.$delayMillis = j11;
        this.$initialDelayMillis = j12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        TickerChannelsKt$ticker$3 tickerChannelsKt$ticker$3 = new TickerChannelsKt$ticker$3(this.$mode, this.$delayMillis, this.$initialDelayMillis, interfaceC35446e);
        tickerChannelsKt$ticker$3.L$0 = obj;
        return tickerChannelsKt$ticker$3;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super C35487h2> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((TickerChannelsKt$ticker$3) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (kotlinx.coroutines.channels.TickerChannelsKt.m151467c(r4, r6, r8, r10) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        if (kotlinx.coroutines.channels.TickerChannelsKt.m151468d(r1, r3, r11, r10) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1 || i11 == 2) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q = (InterfaceC36823q) this.L$0;
            int i12 = C36806a.f136779a[this.$mode.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    long j11 = this.$delayMillis;
                    long j12 = this.$initialDelayMillis;
                    InterfaceC36825s interfaceC36825sMo151483g = interfaceC36823q.mo151483g();
                    this.label = 2;
                }
            } else {
                long j13 = this.$delayMillis;
                long j14 = this.$initialDelayMillis;
                InterfaceC36825s interfaceC36825sMo151483g2 = interfaceC36823q.mo151483g();
                this.label = 1;
            }
        }
        return C35487h2.f133515a;
    }
}
