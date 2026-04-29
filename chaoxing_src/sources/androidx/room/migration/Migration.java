package androidx.room.migration;

import androidx.room.driver.SupportSQLiteConnection;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Migration {

    @InterfaceC38922g
    public final int endVersion;

    @InterfaceC38922g
    public final int startVersion;

    public void migrate(@NotNull SupportSQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
        throw new NotImplementedError("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }

    public Migration(int i11, int i12) {
        this.startVersion = i11;
        this.endVersion = i12;
    }

    public void migrate(@NotNull SQLiteConnection connection) {
        C35645f0.m144276p(connection, "connection");
        if (connection instanceof SupportSQLiteConnection) {
            migrate(((SupportSQLiteConnection) connection).getDb());
            return;
        }
        throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
    }
}
