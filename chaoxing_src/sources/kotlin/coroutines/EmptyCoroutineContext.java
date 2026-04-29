package kotlin.coroutines;

import java.io.Serializable;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class EmptyCoroutineContext implements InterfaceC35450i, Serializable {

    @NotNull
    public static final EmptyCoroutineContext INSTANCE = new EmptyCoroutineContext();
    private static final long serialVersionUID = 0;

    public int hashCode() {
        return 0;
    }

    private final Object readResolve() {
        return INSTANCE;
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        return r11;
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> key) {
        C35645f0.m144276p(key, "key");
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> key) {
        C35645f0.m144276p(key, "key");
        return this;
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i context) {
        C35645f0.m144276p(context, "context");
        return context;
    }

    @NotNull
    public String toString() {
        return "EmptyCoroutineContext";
    }

    private EmptyCoroutineContext() {
    }
}
