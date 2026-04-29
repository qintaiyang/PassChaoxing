package androidx.room;

import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface TransactionScope<T> extends PooledConnection {
    @Nullable
    Object rollback(T t11, @NotNull InterfaceC35446e<?> interfaceC35446e);

    @Nullable
    <R> Object withNestedTransaction(@NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e);
}
