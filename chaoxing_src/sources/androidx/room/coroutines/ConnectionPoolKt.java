package androidx.room.coroutines;

import androidx.sqlite.SQLiteDriver;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ConnectionPoolKt {
    @NotNull
    public static final ConnectionPool newConnectionPool(@NotNull SQLiteDriver driver, @NotNull String fileName, int i11, int i12) {
        C35645f0.m144276p(driver, "driver");
        C35645f0.m144276p(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName, i11, i12);
    }

    @NotNull
    public static final ConnectionPool newSingleConnectionPool(@NotNull SQLiteDriver driver, @NotNull String fileName) {
        C35645f0.m144276p(driver, "driver");
        C35645f0.m144276p(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName);
    }
}
