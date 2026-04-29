package kotlinx.coroutines.rx2;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import h50.InterfaceC33546d;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36794b3;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC36778a0;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.C36815i;
import kotlinx.coroutines.channels.C36818l;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.InterfaceC36813g;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.rx2.DispatcherScheduler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DispatcherScheduler extends AbstractC34354h0 {

    /* renamed from: f */
    @NotNull
    public static final AtomicLongFieldUpdater f137365f = AtomicLongFieldUpdater.newUpdater(DispatcherScheduler.class, "workerCounter");

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public final CoroutineDispatcher f137366c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36778a0 f137367d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC37110o0 f137368e;

    @InterfaceC38939x
    private volatile long workerCounter;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DispatcherWorker extends AbstractC34354h0.c {

        /* renamed from: a */
        public final long f137369a;

        /* renamed from: b */
        @NotNull
        public final CoroutineDispatcher f137370b;

        /* renamed from: c */
        @NotNull
        public final InterfaceC36778a0 f137371c;

        /* renamed from: d */
        @NotNull
        public final InterfaceC37110o0 f137372d;

        /* renamed from: e */
        @NotNull
        public final InterfaceC36813g<InterfaceC39210l<InterfaceC35446e<? super C35487h2>, Object>> f137373e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nRxScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxScheduler.kt\nkotlinx/coroutines/rx2/DispatcherScheduler$DispatcherWorker$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,181:1\n105#2:182\n82#2,6:183\n106#2,2:189\n92#2:191\n88#2,3:192\n*S KotlinDebug\n*F\n+ 1 RxScheduler.kt\nkotlinx/coroutines/rx2/DispatcherScheduler$DispatcherWorker$1\n*L\n81#1:182\n81#1:183,6\n81#1:189,2\n81#1:191\n81#1:192,3\n*E\n"})
        @InterfaceC33546d(m135785c = "kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$1", m135786f = "RxScheduler.kt", m135787i = {0, 1}, m135788l = {189, 82}, m135789m = "invokeSuspend", m135790n = {"$this$consume$iv$iv", "$this$consume$iv$iv"}, m135791s = {"L$0", "L$0"})
        /* renamed from: kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$1 */
        public static final class C371391 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
            Object L$0;
            Object L$1;
            int label;

            public C371391(InterfaceC35446e<? super C371391> interfaceC35446e) {
                super(2, interfaceC35446e);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
                return DispatcherWorker.this.new C371391(interfaceC35446e);
            }

            @Override // q50.InterfaceC39214p
            @Nullable
            public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                return ((C371391) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
            
                if (r7.invoke(r6) == r0) goto L26;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: all -> 0x001b, TryCatch #1 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x003f, B:22:0x004f, B:24:0x0057, B:27:0x006a, B:14:0x002e, B:17:0x003b), top: B:36:0x0008 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #1 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x003f, B:22:0x004f, B:24:0x0057, B:27:0x006a, B:14:0x002e, B:17:0x003b), top: B:36:0x0008 }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0067 -> B:8:0x0019). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                ReceiveChannel receiveChannel;
                ChannelIterator it;
                ChannelIterator channelIterator;
                Object objMo151332b;
                Object objM143544l = C35460b.m143544l();
                int i11 = this.label;
                try {
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2) {
                                channelIterator = (ChannelIterator) this.L$1;
                                receiveChannel = (ReceiveChannel) this.L$0;
                                C35328a1.m140697n(obj);
                                it = channelIterator;
                                this.L$0 = receiveChannel;
                                this.L$1 = it;
                                this.label = 1;
                                objMo151332b = it.mo151332b(this);
                                if (objMo151332b == objM143544l) {
                                    channelIterator = it;
                                    obj = objMo151332b;
                                    if (!((Boolean) obj).booleanValue()) {
                                        InterfaceC39210l interfaceC39210l = (InterfaceC39210l) channelIterator.next();
                                        this.L$0 = receiveChannel;
                                        this.L$1 = channelIterator;
                                        this.label = 2;
                                    } else {
                                        C35487h2 c35487h2 = C35487h2.f133515a;
                                        C36818l.m151561b(receiveChannel, null);
                                        return c35487h2;
                                    }
                                } else {
                                    return objM143544l;
                                }
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            channelIterator = (ChannelIterator) this.L$1;
                            receiveChannel = (ReceiveChannel) this.L$0;
                            C35328a1.m140697n(obj);
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        }
                    } else {
                        C35328a1.m140697n(obj);
                        receiveChannel = DispatcherWorker.this.f137373e;
                        it = receiveChannel.iterator();
                        this.L$0 = receiveChannel;
                        this.L$1 = it;
                        this.label = 1;
                        objMo151332b = it.mo151332b(this);
                        if (objMo151332b == objM143544l) {
                        }
                    }
                } finally {
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC36825s.a.m151612a(this.f137373e, null, 1, null);
            InterfaceC36798c2.a.m151162b(this.f137371c, null, 1, null);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return !C37115p0.m152723k(this.f137372d);
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @NotNull
        public InterfaceC34340b schedule(@NotNull Runnable runnable, long j11, @NotNull TimeUnit timeUnit) {
            return RxSchedulerKt.m152896g(this.f137372d, runnable, timeUnit.toMillis(j11), new InterfaceC39210l<InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object>, Runnable>() { // from class: kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$schedule$1

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC35673t0({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 RxScheduler.kt\nkotlinx/coroutines/rx2/DispatcherScheduler$DispatcherWorker$schedule$1\n*L\n1#1,18:1\n89#2:19\n*E\n"})
                @NBSInstrumented
                /* renamed from: kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$schedule$1$a */
                public static final class RunnableC37140a implements Runnable {
                    final /* synthetic */ InterfaceC39210l $task$inlined;
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                    final /* synthetic */ DispatcherScheduler.DispatcherWorker this$0;

                    public RunnableC37140a(DispatcherScheduler.DispatcherWorker dispatcherWorker, InterfaceC39210l interfaceC39210l) {
                        this.this$0 = dispatcherWorker;
                        this.$task$inlined = interfaceC39210l;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        this.this$0.f137373e.mo151188e(this.$task$inlined);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final Runnable invoke(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39210l) {
                    return new RunnableC37140a(this.this$0, interfaceC39210l);
                }
            });
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f137370b);
            sb2.append(" (worker ");
            sb2.append(this.f137369a);
            sb2.append(", ");
            sb2.append(isDisposed() ? "disposed" : "active");
            sb2.append(')');
            return sb2.toString();
        }

        public DispatcherWorker(long j11, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull InterfaceC36798c2 interfaceC36798c2) {
            this.f137369a = j11;
            this.f137370b = coroutineDispatcher;
            InterfaceC36778a0 interfaceC36778a0M151143a = C36794b3.m151143a(interfaceC36798c2);
            this.f137371c = interfaceC36778a0M151143a;
            InterfaceC37110o0 interfaceC37110o0M152713a = C37115p0.m152713a(interfaceC36778a0M151143a.plus(coroutineDispatcher));
            this.f137372d = interfaceC37110o0M152713a;
            this.f137373e = C36815i.m151497d(Integer.MAX_VALUE, null, null, 6, null);
            C37084j.m152652f(interfaceC37110o0M152713a, null, null, new C371391(null), 3, null);
        }
    }

    @Override // io.reactivex.AbstractC34354h0
    @NotNull
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new DispatcherWorker(f137365f.getAndIncrement(this), this.f137366c, this.f137367d);
    }

    @Override // io.reactivex.AbstractC34354h0
    @NotNull
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@NotNull Runnable runnable, long j11, @NotNull TimeUnit timeUnit) {
        return RxSchedulerKt.m152896g(this.f137368e, runnable, timeUnit.toMillis(j11), new InterfaceC39210l<InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object>, Runnable>() { // from class: kotlinx.coroutines.rx2.DispatcherScheduler$scheduleDirect$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 RxScheduler.kt\nkotlinx/coroutines/rx2/DispatcherScheduler$scheduleDirect$1\n*L\n1#1,18:1\n60#2:19\n*E\n"})
            @NBSInstrumented
            /* renamed from: kotlinx.coroutines.rx2.DispatcherScheduler$scheduleDirect$1$a */
            public static final class RunnableC37141a implements Runnable {
                final /* synthetic */ InterfaceC39210l $task$inlined;
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ DispatcherScheduler this$0;

                public RunnableC37141a(DispatcherScheduler dispatcherScheduler, InterfaceC39210l interfaceC39210l) {
                    this.this$0 = dispatcherScheduler;
                    this.$task$inlined = interfaceC39210l;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C37084j.m152652f(this.this$0.f137368e, null, null, new DispatcherScheduler$scheduleDirect$1$1$1(this.$task$inlined, null), 3, null);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Runnable invoke(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39210l) {
                return new RunnableC37141a(this.this$0, interfaceC39210l);
            }
        });
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: i */
    public void mo137969i() {
        InterfaceC36798c2.a.m151162b(this.f137367d, null, 1, null);
    }

    @NotNull
    public String toString() {
        return this.f137366c.toString();
    }

    public DispatcherScheduler(@NotNull CoroutineDispatcher coroutineDispatcher) {
        this.f137366c = coroutineDispatcher;
        InterfaceC36778a0 interfaceC36778a0M151145c = C36794b3.m151145c(null, 1, null);
        this.f137367d = interfaceC36778a0M151145c;
        this.f137368e = C37115p0.m152713a(interfaceC36778a0M151145c.plus(coroutineDispatcher));
        this.workerCounter = 1L;
    }
}
