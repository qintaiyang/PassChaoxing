package androidx.room.coroutines;

import androidx.room.Transactor;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface ConnectionPool extends AutoCloseable {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RollbackException extends Throwable {

        @Nullable
        private final Object result;

        @Nullable
        public final Object getResult() {
            return this.result;
        }

        public RollbackException(@Nullable Object obj) {
            this.result = obj;
        }
    }

    @Override // java.lang.AutoCloseable
    void close();

    @Nullable
    <R> Object useConnection(boolean z11, @NotNull InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e);
}
