package kotlinx.coroutines.flow.internal;

import h50.C33548f;
import h50.InterfaceC33545c;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36707z;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.kt\nkotlinx/coroutines/flow/internal/SafeCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SafeCollector<T> extends ContinuationImpl implements InterfaceC36952f<T>, InterfaceC33545c {

    @InterfaceC38922g
    @NotNull
    public final InterfaceC35450i collectContext;

    @InterfaceC38922g
    public final int collectContextSize;

    @InterfaceC38922g
    @NotNull
    public final InterfaceC36952f<T> collector;

    @Nullable
    private InterfaceC35446e<? super C35487h2> completion;

    @Nullable
    private InterfaceC35450i lastEmissionContext;

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        try {
            Object objEmit = emit(interfaceC35446e, (InterfaceC35446e<? super C35487h2>) t11);
            if (objEmit == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            return objEmit == C35460b.m143544l() ? objEmit : C35487h2.f133515a;
        } catch (Throwable th2) {
            this.lastEmissionContext = new C36970f(th2, interfaceC35446e.getContext());
            throw th2;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, h50.InterfaceC33545c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35450i interfaceC35450i) {
        super(C36974j.f137125a, EmptyCoroutineContext.INSTANCE);
        this.collector = interfaceC36952f;
        this.collectContext = interfaceC35450i;
        this.collectContextSize = ((Number) interfaceC35450i.fold(0, new InterfaceC39214p<Integer, InterfaceC35450i.b, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector$collectContextSize$1
            @NotNull
            public final Integer invoke(int i11, @NotNull InterfaceC35450i.b bVar) {
                return Integer.valueOf(i11 + 1);
            }

            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, InterfaceC35450i.b bVar) {
                return invoke(num.intValue(), bVar);
            }
        })).intValue();
    }

    private final void checkContext(InterfaceC35450i interfaceC35450i, InterfaceC35450i interfaceC35450i2, T t11) {
        if (interfaceC35450i2 instanceof C36970f) {
            exceptionTransparencyViolated((C36970f) interfaceC35450i2, t11);
        }
        SafeCollector_commonKt.m152260a(this, interfaceC35450i);
    }

    private final void exceptionTransparencyViolated(C36970f c36970f, Object obj) {
        throw new IllegalStateException(C36707z.m150560v("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c36970f.f137123a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<? super C35487h2> interfaceC35446e = this.completion;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        InterfaceC35450i interfaceC35450i = this.lastEmissionContext;
        return interfaceC35450i == null ? EmptyCoroutineContext.INSTANCE : interfaceC35450i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public Object invokeSuspend(@NotNull Object obj) {
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl != null) {
            this.lastEmissionContext = new C36970f(thM170509exceptionOrNullimpl, getContext());
        }
        InterfaceC35446e<? super C35487h2> interfaceC35446e = this.completion;
        if (interfaceC35446e != null) {
            interfaceC35446e.resumeWith(obj);
        }
        return C35460b.m143544l();
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    private final Object emit(InterfaceC35446e<? super C35487h2> interfaceC35446e, T t11) {
        InterfaceC35450i context = interfaceC35446e.getContext();
        C36859f2.m151785z(context);
        InterfaceC35450i interfaceC35450i = this.lastEmissionContext;
        if (interfaceC35450i != context) {
            checkContext(context, interfaceC35450i, t11);
            this.lastEmissionContext = context;
        }
        this.completion = interfaceC35446e;
        InterfaceC39215q interfaceC39215q = SafeCollectorKt.f137113a;
        InterfaceC36952f<T> interfaceC36952f = this.collector;
        C35645f0.m144274n(interfaceC36952f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        C35645f0.m144274n(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = interfaceC39215q.invoke(interfaceC36952f, t11, this);
        if (!C35645f0.m144267g(objInvoke, C35460b.m143544l())) {
            this.completion = null;
        }
        return objInvoke;
    }
}
