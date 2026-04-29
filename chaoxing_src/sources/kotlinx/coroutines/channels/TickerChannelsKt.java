package kotlinx.coroutines.channels;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36790b;
import kotlinx.coroutines.C36795c;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37111o1;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC37127r2;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TickerChannelsKt {
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (kotlinx.coroutines.DelayKt.m151018b(r6, r0) != r1) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007e -> B:14:0x0034). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m151467c(long j11, long j12, InterfaceC36825s<? super C35487h2> interfaceC36825s, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        TickerChannelsKt$fixedDelayTicker$1 tickerChannelsKt$fixedDelayTicker$1;
        InterfaceC36825s<? super C35487h2> interfaceC36825s2;
        if (interfaceC35446e instanceof TickerChannelsKt$fixedDelayTicker$1) {
            tickerChannelsKt$fixedDelayTicker$1 = (TickerChannelsKt$fixedDelayTicker$1) interfaceC35446e;
            int i11 = tickerChannelsKt$fixedDelayTicker$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tickerChannelsKt$fixedDelayTicker$1.label = i11 - Integer.MIN_VALUE;
            } else {
                tickerChannelsKt$fixedDelayTicker$1 = new TickerChannelsKt$fixedDelayTicker$1(interfaceC35446e);
            }
        }
        Object obj = tickerChannelsKt$fixedDelayTicker$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = tickerChannelsKt$fixedDelayTicker$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            tickerChannelsKt$fixedDelayTicker$1.L$0 = interfaceC36825s;
            tickerChannelsKt$fixedDelayTicker$1.J$0 = j11;
            tickerChannelsKt$fixedDelayTicker$1.label = 1;
            if (DelayKt.m151018b(j12, tickerChannelsKt$fixedDelayTicker$1) != objM143544l) {
            }
            return objM143544l;
        }
        if (i12 == 1) {
            j11 = tickerChannelsKt$fixedDelayTicker$1.J$0;
            interfaceC36825s = (InterfaceC36825s) tickerChannelsKt$fixedDelayTicker$1.L$0;
            C35328a1.m140697n(obj);
        } else if (i12 == 2) {
            j11 = tickerChannelsKt$fixedDelayTicker$1.J$0;
            interfaceC36825s2 = (InterfaceC36825s) tickerChannelsKt$fixedDelayTicker$1.L$0;
            C35328a1.m140697n(obj);
            tickerChannelsKt$fixedDelayTicker$1.L$0 = interfaceC36825s2;
            tickerChannelsKt$fixedDelayTicker$1.J$0 = j11;
            tickerChannelsKt$fixedDelayTicker$1.label = 3;
        } else {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = tickerChannelsKt$fixedDelayTicker$1.J$0;
            interfaceC36825s2 = (InterfaceC36825s) tickerChannelsKt$fixedDelayTicker$1.L$0;
            C35328a1.m140697n(obj);
            interfaceC36825s = interfaceC36825s2;
        }
        C35487h2 c35487h2 = C35487h2.f133515a;
        tickerChannelsKt$fixedDelayTicker$1.L$0 = interfaceC36825s;
        tickerChannelsKt$fixedDelayTicker$1.J$0 = j11;
        tickerChannelsKt$fixedDelayTicker$1.label = 2;
        if (interfaceC36825s.mo151192x(c35487h2, tickerChannelsKt$fixedDelayTicker$1) != objM143544l) {
            interfaceC36825s2 = interfaceC36825s;
            tickerChannelsKt$fixedDelayTicker$1.L$0 = interfaceC36825s2;
            tickerChannelsKt$fixedDelayTicker$1.J$0 = j11;
            tickerChannelsKt$fixedDelayTicker$1.label = 3;
        }
        return objM143544l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f5, code lost:
    
        if (kotlinx.coroutines.DelayKt.m151018b(r4, r1) == r2) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010e, code lost:
    
        if (kotlinx.coroutines.DelayKt.m151018b(r4, r1) != r2) goto L18;
     */
    /* JADX WARN: Path cross not found for [B:40:0x00d9, B:46:0x00fc], limit reached: 46 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f5 -> B:18:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x010e -> B:18:0x0053). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m151468d(long j11, long j12, InterfaceC36825s<? super C35487h2> interfaceC36825s, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        TickerChannelsKt$fixedPeriodTicker$1 tickerChannelsKt$fixedPeriodTicker$1;
        InterfaceC36825s interfaceC36825s2;
        long j13;
        long j14;
        long jM152706d;
        long j15;
        long j16;
        InterfaceC36825s interfaceC36825s3;
        long jM168388v;
        C35487h2 c35487h2;
        if (interfaceC35446e instanceof TickerChannelsKt$fixedPeriodTicker$1) {
            tickerChannelsKt$fixedPeriodTicker$1 = (TickerChannelsKt$fixedPeriodTicker$1) interfaceC35446e;
            int i11 = tickerChannelsKt$fixedPeriodTicker$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tickerChannelsKt$fixedPeriodTicker$1.label = i11 - Integer.MIN_VALUE;
            } else {
                tickerChannelsKt$fixedPeriodTicker$1 = new TickerChannelsKt$fixedPeriodTicker$1(interfaceC35446e);
            }
        }
        Object obj = tickerChannelsKt$fixedPeriodTicker$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = tickerChannelsKt$fixedPeriodTicker$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            long jM151118b = (abstractC36790bM151149b != null ? abstractC36790bM151149b.m151118b() : System.nanoTime()) + C37111o1.m152706d(j12);
            interfaceC36825s2 = interfaceC36825s;
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s2;
            j13 = j11;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j13;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = jM151118b;
            tickerChannelsKt$fixedPeriodTicker$1.label = 1;
            if (DelayKt.m151018b(j12, tickerChannelsKt$fixedPeriodTicker$1) != objM143544l) {
                j14 = jM151118b;
            }
            return objM143544l;
        }
        if (i12 == 1) {
            j14 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
            long j17 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
            InterfaceC36825s interfaceC36825s4 = (InterfaceC36825s) tickerChannelsKt$fixedPeriodTicker$1.L$0;
            C35328a1.m140697n(obj);
            interfaceC36825s2 = interfaceC36825s4;
            j13 = j17;
        } else {
            if (i12 != 2) {
                if (i12 != 3 && i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j16 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
                j15 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
                interfaceC36825s3 = (InterfaceC36825s) tickerChannelsKt$fixedPeriodTicker$1.L$0;
                C35328a1.m140697n(obj);
                long j18 = j15;
                jM152706d = j16;
                j14 = j18;
                interfaceC36825s2 = interfaceC36825s3;
                long j19 = j14 + jM152706d;
                c35487h2 = C35487h2.f133515a;
                tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s2;
                tickerChannelsKt$fixedPeriodTicker$1.J$0 = j19;
                tickerChannelsKt$fixedPeriodTicker$1.J$1 = jM152706d;
                tickerChannelsKt$fixedPeriodTicker$1.label = 2;
                if (interfaceC36825s2.mo151192x(c35487h2, tickerChannelsKt$fixedPeriodTicker$1) != objM143544l) {
                    long j21 = jM152706d;
                    j15 = j19;
                    j16 = j21;
                    interfaceC36825s3 = interfaceC36825s2;
                    AbstractC36790b abstractC36790bM151149b2 = C36795c.m151149b();
                    long jM151118b2 = abstractC36790bM151149b2 == null ? abstractC36790bM151149b2.m151118b() : System.nanoTime();
                    jM168388v = C41577u.m168388v(j15 - jM151118b2, 0L);
                    if (jM168388v == 0 || j16 == 0) {
                        long jM152705c = C37111o1.m152705c(jM168388v);
                        tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s3;
                        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j15;
                        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j16;
                        tickerChannelsKt$fixedPeriodTicker$1.label = 4;
                    } else {
                        long j22 = j16 - ((jM151118b2 - j15) % j16);
                        j15 = jM151118b2 + j22;
                        long jM152705c2 = C37111o1.m152705c(j22);
                        tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s3;
                        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j15;
                        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j16;
                        tickerChannelsKt$fixedPeriodTicker$1.label = 3;
                    }
                    long j192 = j14 + jM152706d;
                    c35487h2 = C35487h2.f133515a;
                    tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s2;
                    tickerChannelsKt$fixedPeriodTicker$1.J$0 = j192;
                    tickerChannelsKt$fixedPeriodTicker$1.J$1 = jM152706d;
                    tickerChannelsKt$fixedPeriodTicker$1.label = 2;
                    if (interfaceC36825s2.mo151192x(c35487h2, tickerChannelsKt$fixedPeriodTicker$1) != objM143544l) {
                    }
                }
                return objM143544l;
            }
            j16 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
            j15 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
            interfaceC36825s3 = (InterfaceC36825s) tickerChannelsKt$fixedPeriodTicker$1.L$0;
            C35328a1.m140697n(obj);
            AbstractC36790b abstractC36790bM151149b22 = C36795c.m151149b();
            if (abstractC36790bM151149b22 == null) {
            }
            jM168388v = C41577u.m168388v(j15 - jM151118b2, 0L);
            if (jM168388v == 0) {
            }
            long jM152705c3 = C37111o1.m152705c(jM168388v);
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s3;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j15;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = j16;
            tickerChannelsKt$fixedPeriodTicker$1.label = 4;
        }
        jM152706d = C37111o1.m152706d(j13);
        long j1922 = j14 + jM152706d;
        c35487h2 = C35487h2.f133515a;
        tickerChannelsKt$fixedPeriodTicker$1.L$0 = interfaceC36825s2;
        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j1922;
        tickerChannelsKt$fixedPeriodTicker$1.J$1 = jM152706d;
        tickerChannelsKt$fixedPeriodTicker$1.label = 2;
        if (interfaceC36825s2.mo151192x(c35487h2, tickerChannelsKt$fixedPeriodTicker$1) != objM143544l) {
        }
        return objM143544l;
    }

    @InterfaceC37127r2
    @NotNull
    /* renamed from: e */
    public static final ReceiveChannel<C35487h2> m151469e(long j11, long j12, @NotNull InterfaceC35450i interfaceC35450i, @NotNull TickerMode tickerMode) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j11 + " ms").toString());
        }
        if (j12 >= 0) {
            return ProduceKt.m151452e(C37223u1.f137569a, C36829d1.m151625g().plus(interfaceC35450i), 0, new TickerChannelsKt$ticker$3(tickerMode, j11, j12, null));
        }
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j12 + " ms").toString());
    }

    /* renamed from: f */
    public static /* synthetic */ ReceiveChannel m151470f(long j11, long j12, InterfaceC35450i interfaceC35450i, TickerMode tickerMode, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j12 = j11;
        }
        if ((i11 & 4) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 8) != 0) {
            tickerMode = TickerMode.FIXED_PERIOD;
        }
        return m151469e(j11, j12, interfaceC35450i, tickerMode);
    }
}
