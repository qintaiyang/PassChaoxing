package kotlinx.coroutines.channels;

import f70.C32987a;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlinx.coroutines.selects.C37202h;
import kotlinx.coroutines.selects.InterfaceC37201g;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyActorCoroutine<E> extends C36807a<E> {

    /* renamed from: b */
    @NotNull
    public InterfaceC35446e<? super C35487h2> f136778b;

    public LazyActorCoroutine(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC36813g<E> interfaceC36813g, @NotNull InterfaceC39214p<? super InterfaceC36809c<E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        super(interfaceC35450i, interfaceC36813g, false);
        this.f136778b = IntrinsicsKt__IntrinsicsJvmKt.m143535c(interfaceC39214p, this, this);
    }

    @Override // kotlinx.coroutines.channels.C36814h, kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<E, InterfaceC36825s<E>> mo151282c() {
        LazyActorCoroutine$onSend$1 lazyActorCoroutine$onSend$1 = LazyActorCoroutine$onSend$1.INSTANCE;
        C35645f0.m144274n(lazyActorCoroutine$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new C37202h(this, (InterfaceC39215q) C35679w0.m144486q(lazyActorCoroutine$onSend$1, 3), super.mo151282c().mo153081b(), null, 8, null);
    }

    @Override // kotlinx.coroutines.JobSupport
    public void onStart() throws Throwable {
        C32987a.m134057c(this.f136778b, this);
    }

    @Override // kotlinx.coroutines.channels.C36814h, kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        start();
        return super.mo151188e(e11);
    }

    /* renamed from: n0 */
    public final void m151447n0(InterfaceC37204j<?> interfaceC37204j, Object obj) throws Throwable {
        onStart();
        super.mo151282c().mo153082c().invoke(this, interfaceC37204j, obj);
    }

    @Override // kotlinx.coroutines.channels.C36814h, kotlinx.coroutines.channels.InterfaceC36825s
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e11) {
        start();
        return super.offer(e11);
    }

    @Override // kotlinx.coroutines.channels.C36814h, kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        boolean zMo151191w = super.mo151191w(th2);
        start();
        return zMo151191w;
    }

    @Override // kotlinx.coroutines.channels.C36814h, kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        start();
        Object objMo151192x = super.mo151192x(e11, interfaceC35446e);
        if (objMo151192x == C35460b.m143544l()) {
            return objMo151192x;
        }
        return C35487h2.f133515a;
    }

    /* renamed from: m0 */
    public static /* synthetic */ void m151446m0() {
    }
}
