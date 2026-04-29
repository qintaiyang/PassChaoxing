package kotlin.coroutines.jvm.internal;

import h50.C33547e;
import h50.C33548f;
import h50.InterfaceC33545c;
import java.io.Serializable;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BaseContinuationImpl implements InterfaceC35446e<Object>, InterfaceC33545c, Serializable {

    @Nullable
    private final InterfaceC35446e<Object> completion;

    @NotNull
    public InterfaceC35446e<C35487h2> create(@NotNull InterfaceC35446e<?> completion) {
        C35645f0.m144276p(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Nullable
    public abstract Object invokeSuspend(@NotNull Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.InterfaceC35446e
    public final void resumeWith(@NotNull Object obj) {
        Object objInvokeSuspend;
        InterfaceC35446e interfaceC35446e = this;
        while (true) {
            C33548f.m135799b(interfaceC35446e);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) interfaceC35446e;
            InterfaceC35446e interfaceC35446e2 = baseContinuationImpl.completion;
            C35645f0.m144273m(interfaceC35446e2);
            try {
                objInvokeSuspend = baseContinuationImpl.invokeSuspend(obj);
            } catch (Throwable th2) {
                Result.C35324a c35324a = Result.Companion;
                obj = Result.m170506constructorimpl(C35328a1.m140684a(th2));
            }
            if (objInvokeSuspend == C35460b.m143544l()) {
                return;
            }
            Result.C35324a c35324a2 = Result.Companion;
            obj = Result.m170506constructorimpl(objInvokeSuspend);
            baseContinuationImpl.releaseIntercepted();
            if (!(interfaceC35446e2 instanceof BaseContinuationImpl)) {
                interfaceC35446e2.resumeWith(obj);
                return;
            }
            interfaceC35446e = interfaceC35446e2;
        }
    }

    @NotNull
    public InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> completion) {
        C35645f0.m144276p(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<Object> interfaceC35446e = this.completion;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }

    @Nullable
    public final InterfaceC35446e<Object> getCompletion() {
        return this.completion;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public BaseContinuationImpl(@Nullable InterfaceC35446e<Object> interfaceC35446e) {
        this.completion = interfaceC35446e;
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return C33547e.m135797e(this);
    }

    public void releaseIntercepted() {
    }
}
