package kotlinx.coroutines.stream;

import h50.InterfaceC33546d;
import hk.C33666o;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StreamFlow<T> implements InterfaceC36951e<T> {

    /* renamed from: b */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137533b = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed");

    /* renamed from: a */
    @NotNull
    public final Stream<T> f137534a;

    @InterfaceC38939x
    private volatile int consumed = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.stream.StreamFlow", m135786f = "Stream.kt", m135787i = {0, 0}, m135788l = {26}, m135789m = C33666o.f128687U, m135790n = {"this", "collector"}, m135791s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.stream.StreamFlow$collect$1 */
    public static final class C372091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ StreamFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C372091(StreamFlow<T> streamFlow, InterfaceC35446e<? super C372091> interfaceC35446e) {
            super(interfaceC35446e);
            this.this$0 = streamFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C372091 c372091;
        StreamFlow<T> streamFlow;
        InterfaceC36952f interfaceC36952f2;
        Iterator it;
        if (interfaceC35446e instanceof C372091) {
            c372091 = (C372091) interfaceC35446e;
            int i11 = c372091.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c372091.label = i11 - Integer.MIN_VALUE;
            } else {
                c372091 = new C372091(this, interfaceC35446e);
            }
        }
        Object obj = c372091.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c372091.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            if (!f137533b.compareAndSet(this, 0, 1)) {
                throw new IllegalStateException("Stream.consumeAsFlow can be collected only once");
            }
            try {
                interfaceC36952f2 = interfaceC36952f;
                it = this.f137534a.iterator();
                streamFlow = this;
            } catch (Throwable th2) {
                th = th2;
                streamFlow = this;
                streamFlow.f137534a.close();
                throw th;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c372091.L$2;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) c372091.L$1;
            streamFlow = (StreamFlow) c372091.L$0;
            try {
                C35328a1.m140697n(obj);
                interfaceC36952f2 = interfaceC36952f3;
            } catch (Throwable th3) {
                th = th3;
                streamFlow.f137534a.close();
                throw th;
            }
        }
        while (it.hasNext()) {
            Object next = it.next();
            c372091.L$0 = streamFlow;
            c372091.L$1 = interfaceC36952f2;
            c372091.L$2 = it;
            c372091.label = 1;
            if (interfaceC36952f2.emit(next, c372091) == objM143544l) {
                return objM143544l;
            }
        }
        streamFlow.f137534a.close();
        return C35487h2.f133515a;
    }

    public StreamFlow(@NotNull Stream<T> stream) {
        this.f137534a = stream;
    }
}
