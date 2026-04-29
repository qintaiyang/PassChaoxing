package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34821j;
import j50.InterfaceC35066i;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.reactive.PublishKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxFlowable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxFlowable.kt\nkotlinx/coroutines/rx2/RxFlowableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxFlowableKt {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC39214p<Throwable, InterfaceC35450i, C35487h2> f137389a = RxFlowableKt$RX_HANDLER$1.INSTANCE;

    @NotNull
    /* renamed from: a */
    public static final <T> AbstractC34821j<T> m152874a(@NotNull InterfaceC35450i interfaceC35450i, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return AbstractC34821j.fromPublisher(PublishKt.m152795f(C37223u1.f137569a, interfaceC35450i, f137389a, interfaceC39214p));
        }
        throw new IllegalArgumentException(("Flowable context cannot contain job in it.Its lifecycle should be managed via Disposable handle. Had " + interfaceC35450i).toString());
    }

    @InterfaceC35066i
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "CoroutineScope.rxFlowable is deprecated in favour of top-level rxFlowable", replaceWith = @InterfaceC36765z0(expression = "rxFlowable(context, block)", imports = {}))
    /* renamed from: b */
    public static final /* synthetic */ AbstractC34821j m152875b(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, @InterfaceC35330b InterfaceC39214p interfaceC39214p) {
        return AbstractC34821j.fromPublisher(PublishKt.m152795f(interfaceC37110o0, interfaceC35450i, f137389a, interfaceC39214p));
    }

    /* renamed from: c */
    public static /* synthetic */ AbstractC34821j m152876c(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152874a(interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC34821j m152877d(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152875b(interfaceC37110o0, interfaceC35450i, interfaceC39214p);
    }
}
