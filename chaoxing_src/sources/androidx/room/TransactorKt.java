package androidx.room;

import androidx.room.Transactor;
import androidx.sqlite.SQLiteStatement;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TransactorKt {
    @Nullable
    public static final <R> Object deferredTransaction(@NotNull Transactor transactor, @NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.DEFERRED, interfaceC39214p, interfaceC35446e);
    }

    @Nullable
    public static final <R> Object exclusiveTransaction(@NotNull Transactor transactor, @NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.EXCLUSIVE, interfaceC39214p, interfaceC35446e);
    }

    @Nullable
    public static final Object execSQL(@NotNull PooledConnection pooledConnection, @NotNull String str, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objUsePrepared = pooledConnection.usePrepared(str, new InterfaceC39210l() { // from class: androidx.room.d0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TransactorKt.execSQL$lambda$0((SQLiteStatement) obj));
            }
        }, interfaceC35446e);
        return objUsePrepared == C35460b.m143544l() ? objUsePrepared : C35487h2.f133515a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execSQL$lambda$0(SQLiteStatement it) {
        C35645f0.m144276p(it, "it");
        return it.step();
    }

    @Nullable
    public static final <R> Object immediateTransaction(@NotNull Transactor transactor, @NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, interfaceC39214p, interfaceC35446e);
    }
}
