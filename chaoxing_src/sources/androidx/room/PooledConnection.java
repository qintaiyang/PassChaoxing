package androidx.room;

import androidx.sqlite.SQLiteStatement;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface PooledConnection {
    @Nullable
    <R> Object usePrepared(@NotNull String str, @NotNull InterfaceC39210l<? super SQLiteStatement, ? extends R> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e);
}
