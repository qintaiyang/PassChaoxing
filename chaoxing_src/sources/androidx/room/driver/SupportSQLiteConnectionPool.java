package androidx.room.driver;

import androidx.room.Transactor;
import androidx.room.coroutines.ConnectionPool;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SupportSQLiteConnectionPool implements ConnectionPool {

    @NotNull
    private final SupportSQLiteDriver supportDriver;

    public SupportSQLiteConnectionPool(@NotNull SupportSQLiteDriver supportDriver) {
        C35645f0.m144276p(supportDriver, "supportDriver");
        this.supportDriver = supportDriver;
    }

    private final SupportSQLitePooledConnection getSupportConnection() {
        String databaseName = this.supportDriver.getOpenHelper().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return new SupportSQLitePooledConnection(this.supportDriver.open(databaseName));
    }

    @Override // androidx.room.coroutines.ConnectionPool, java.lang.AutoCloseable
    public void close() {
        this.supportDriver.getOpenHelper().close();
    }

    @NotNull
    public final SupportSQLiteDriver getSupportDriver$room_runtime_release() {
        return this.supportDriver;
    }

    @Override // androidx.room.coroutines.ConnectionPool
    @Nullable
    public <R> Object useConnection(boolean z11, @NotNull InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return interfaceC39214p.invoke(getSupportConnection(), interfaceC35446e);
    }
}
