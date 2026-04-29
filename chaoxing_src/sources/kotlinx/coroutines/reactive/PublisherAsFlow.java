package kotlinx.coroutines.reactive;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36813g;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.flow.internal.C36977m;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReactiveFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/PublisherAsFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PublisherAsFlow<T> extends ChannelFlow<T> {

    /* renamed from: d */
    @NotNull
    public final Publisher<T> f137347d;

    public /* synthetic */ PublisherAsFlow(Publisher publisher, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(publisher, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new PublisherAsFlow(this.f137347d, interfaceC35450i, i11, bufferOverflow);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b3, code lost:
    
        if (r0 == r3) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x003c, B:33:0x00b6, B:35:0x00c1, B:23:0x0080, B:30:0x009e, B:20:0x005c), top: B:41:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.reactive.ReactiveSubscriber] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v8, types: [kotlinx.coroutines.reactive.ReactiveSubscriber] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b3 -> B:14:0x003f). Please report as a decompilation issue!!! */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m152800p(InterfaceC35450i interfaceC35450i, InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        PublisherAsFlow$collectImpl$1 publisherAsFlow$collectImpl$1;
        ReactiveSubscriber reactiveSubscriber;
        PublisherAsFlow<T> publisherAsFlow;
        long j11;
        InterfaceC36952f<? super T> interfaceC36952f2;
        PublisherAsFlow<T> publisherAsFlow2;
        ?? r11;
        long j12;
        ReactiveSubscriber reactiveSubscriber2;
        Object objM152817c;
        if (interfaceC35446e instanceof PublisherAsFlow$collectImpl$1) {
            publisherAsFlow$collectImpl$1 = (PublisherAsFlow$collectImpl$1) interfaceC35446e;
            int i11 = publisherAsFlow$collectImpl$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                publisherAsFlow$collectImpl$1.label = i11 - Integer.MIN_VALUE;
            } else {
                publisherAsFlow$collectImpl$1 = new PublisherAsFlow$collectImpl$1(this, interfaceC35446e);
            }
        }
        Object obj = publisherAsFlow$collectImpl$1.result;
        Object objM143544l = C35460b.m143544l();
        ?? r42 = publisherAsFlow$collectImpl$1.label;
        try {
            if (r42 == 0) {
                C35328a1.m140697n(obj);
                ReactiveSubscriber reactiveSubscriber3 = new ReactiveSubscriber(this.f137085b, this.f137086c, m152802r());
                C37137f.m152829e(this.f137347d, interfaceC35450i).subscribe(reactiveSubscriber3);
                reactiveSubscriber = reactiveSubscriber3;
                publisherAsFlow = this;
                j11 = 0;
                interfaceC36952f2 = interfaceC36952f;
                publisherAsFlow$collectImpl$1.L$0 = publisherAsFlow;
                publisherAsFlow$collectImpl$1.L$1 = interfaceC36952f2;
                publisherAsFlow$collectImpl$1.L$2 = reactiveSubscriber;
                publisherAsFlow$collectImpl$1.J$0 = j11;
                publisherAsFlow$collectImpl$1.label = 1;
                objM152817c = reactiveSubscriber.m152817c(publisherAsFlow$collectImpl$1);
                if (objM152817c != objM143544l) {
                }
                return objM143544l;
            }
            if (r42 != 1) {
                if (r42 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j12 = publisherAsFlow$collectImpl$1.J$0;
                ReactiveSubscriber reactiveSubscriber4 = (ReactiveSubscriber) publisherAsFlow$collectImpl$1.L$2;
                InterfaceC36952f<? super T> interfaceC36952f3 = (InterfaceC36952f) publisherAsFlow$collectImpl$1.L$1;
                publisherAsFlow2 = (PublisherAsFlow) publisherAsFlow$collectImpl$1.L$0;
                C35328a1.m140697n(obj);
                r42 = reactiveSubscriber4;
                InterfaceC36952f<? super T> interfaceC36952f4 = interfaceC36952f3;
                interfaceC36952f2 = interfaceC36952f4;
                long j13 = j12 + 1;
                if (j13 == publisherAsFlow2.m152802r()) {
                    r42.m152816b();
                    j11 = 0;
                } else {
                    j11 = j13;
                }
                publisherAsFlow = publisherAsFlow2;
                reactiveSubscriber = r42;
                publisherAsFlow$collectImpl$1.L$0 = publisherAsFlow;
                publisherAsFlow$collectImpl$1.L$1 = interfaceC36952f2;
                publisherAsFlow$collectImpl$1.L$2 = reactiveSubscriber;
                publisherAsFlow$collectImpl$1.J$0 = j11;
                publisherAsFlow$collectImpl$1.label = 1;
                objM152817c = reactiveSubscriber.m152817c(publisherAsFlow$collectImpl$1);
                if (objM152817c != objM143544l) {
                    r11 = interfaceC36952f2;
                    obj = objM152817c;
                    publisherAsFlow2 = publisherAsFlow;
                    j12 = j11;
                    reactiveSubscriber2 = reactiveSubscriber;
                    if (obj != null) {
                        reactiveSubscriber2.m152815a();
                        return C35487h2.f133515a;
                    }
                    C36859f2.m151785z(publisherAsFlow$collectImpl$1.getContext());
                    publisherAsFlow$collectImpl$1.L$0 = publisherAsFlow2;
                    publisherAsFlow$collectImpl$1.L$1 = r11;
                    publisherAsFlow$collectImpl$1.L$2 = reactiveSubscriber2;
                    publisherAsFlow$collectImpl$1.J$0 = j12;
                    publisherAsFlow$collectImpl$1.label = 2;
                    Object objEmit = r11.emit(obj, publisherAsFlow$collectImpl$1);
                    r42 = reactiveSubscriber2;
                    interfaceC36952f4 = r11;
                }
                return objM143544l;
            }
            j12 = publisherAsFlow$collectImpl$1.J$0;
            ReactiveSubscriber reactiveSubscriber5 = (ReactiveSubscriber) publisherAsFlow$collectImpl$1.L$2;
            InterfaceC36952f interfaceC36952f5 = (InterfaceC36952f) publisherAsFlow$collectImpl$1.L$1;
            publisherAsFlow2 = (PublisherAsFlow) publisherAsFlow$collectImpl$1.L$0;
            C35328a1.m140697n(obj);
            reactiveSubscriber2 = reactiveSubscriber5;
            r11 = interfaceC36952f5;
            if (obj != null) {
            }
        } catch (Throwable th2) {
            r42.m152815a();
            throw th2;
        }
    }

    /* renamed from: q */
    public final Object m152801q(InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152719g = C37115p0.m152719g(new PublisherAsFlow$collectSlowPath$2(interfaceC36952f, this, null), interfaceC35446e);
        return objM152719g == C35460b.m143544l() ? objM152719g : C35487h2.f133515a;
    }

    /* renamed from: r */
    public final long m152802r() {
        if (this.f137086c != BufferOverflow.SUSPEND) {
            return Long.MAX_VALUE;
        }
        int i11 = this.f137085b;
        if (i11 == -2) {
            return InterfaceC36813g.f136788z0.m151491a();
        }
        if (i11 == 0) {
            return 1L;
        }
        if (i11 == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        long j11 = i11;
        if (j11 >= 1) {
            return j11;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        InterfaceC35450i context = interfaceC35446e.getContext();
        InterfaceC35450i interfaceC35450i = this.f137084a;
        InterfaceC35447f.b bVar = InterfaceC35447f.f133496v0;
        InterfaceC35447f interfaceC35447f = (InterfaceC35447f) interfaceC35450i.get(bVar);
        if (interfaceC35447f != null && !C35645f0.m144267g(interfaceC35447f, context.get(bVar))) {
            Object objM152801q = m152801q(interfaceC36952f, interfaceC35446e);
            if (objM152801q == C35460b.m143544l()) {
                return objM152801q;
            }
            return C35487h2.f133515a;
        }
        Object objM152800p = m152800p(context.plus(this.f137084a), interfaceC36952f, interfaceC35446e);
        if (objM152800p == C35460b.m143544l()) {
            return objM152800p;
        }
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        Object objM152800p = m152800p(interfaceC36823q.getCoroutineContext(), new C36977m(interfaceC36823q.mo151483g()), interfaceC35446e);
        if (objM152800p == C35460b.m143544l()) {
            return objM152800p;
        }
        return C35487h2.f133515a;
    }

    public PublisherAsFlow(@NotNull Publisher<T> publisher, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC35450i, i11, bufferOverflow);
        this.f137347d = publisher;
    }

    /* renamed from: s */
    public static /* synthetic */ void m152799s() {
    }
}
