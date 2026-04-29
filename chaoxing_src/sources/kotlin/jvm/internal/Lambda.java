package kotlin.jvm.internal;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class Lambda<R> implements InterfaceC35637b0<R>, Serializable {
    private final int arity;

    @Override // kotlin.jvm.internal.InterfaceC35637b0
    public int getArity() {
        return this.arity;
    }

    public Lambda(int i11) {
        this.arity = i11;
    }

    @NotNull
    public String toString() {
        String strM144359x = C35661n0.m144359x(this);
        C35645f0.m144275o(strM144359x, "renderLambdaToString(...)");
        return strM144359x;
    }
}
