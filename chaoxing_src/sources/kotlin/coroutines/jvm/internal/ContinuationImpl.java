package kotlin.coroutines.jvm.internal;

import h50.C33544b;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC35673t0({"SMAP\nContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContinuationImpl.kt\nkotlin/coroutines/jvm/internal/ContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {

    @Nullable
    private final InterfaceC35450i _context;

    @Nullable
    private transient InterfaceC35446e<Object> intercepted;

    public ContinuationImpl(@Nullable InterfaceC35446e<Object> interfaceC35446e, @Nullable InterfaceC35450i interfaceC35450i) {
        super(interfaceC35446e);
        this._context = interfaceC35450i;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        InterfaceC35450i interfaceC35450i = this._context;
        C35645f0.m144273m(interfaceC35450i);
        return interfaceC35450i;
    }

    @NotNull
    public final InterfaceC35446e<Object> intercepted() {
        InterfaceC35446e<Object> interfaceC35446eInterceptContinuation = this.intercepted;
        if (interfaceC35446eInterceptContinuation == null) {
            InterfaceC35447f interfaceC35447f = (InterfaceC35447f) getContext().get(InterfaceC35447f.f133496v0);
            if (interfaceC35447f == null || (interfaceC35446eInterceptContinuation = interfaceC35447f.interceptContinuation(this)) == null) {
                interfaceC35446eInterceptContinuation = this;
            }
            this.intercepted = interfaceC35446eInterceptContinuation;
        }
        return interfaceC35446eInterceptContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        InterfaceC35446e<?> interfaceC35446e = this.intercepted;
        if (interfaceC35446e != null && interfaceC35446e != this) {
            InterfaceC35450i.b bVar = getContext().get(InterfaceC35447f.f133496v0);
            C35645f0.m144273m(bVar);
            ((InterfaceC35447f) bVar).releaseInterceptedContinuation(interfaceC35446e);
        }
        this.intercepted = C33544b.f128367a;
    }

    public ContinuationImpl(@Nullable InterfaceC35446e<Object> interfaceC35446e) {
        this(interfaceC35446e, interfaceC35446e != null ? interfaceC35446e.getContext() : null);
    }
}
