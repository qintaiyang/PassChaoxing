package kotlin.coroutines.jvm.internal;

import h50.InterfaceC33554l;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35637b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements InterfaceC35637b0<Object>, InterfaceC33554l {
    private final int arity;

    public RestrictedSuspendLambda(int i11, @Nullable InterfaceC35446e<Object> interfaceC35446e) {
        super(interfaceC35446e);
        this.arity = i11;
    }

    @Override // kotlin.jvm.internal.InterfaceC35637b0
    public int getArity() {
        return this.arity;
    }

    public RestrictedSuspendLambda(int i11) {
        this(i11, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public String toString() {
        if (getCompletion() == null) {
            String strM144358w = C35661n0.m144358w(this);
            C35645f0.m144275o(strM144358w, "renderLambdaToString(...)");
            return strM144358w;
        }
        return super.toString();
    }
}
