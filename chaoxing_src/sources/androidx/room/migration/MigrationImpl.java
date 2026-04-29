package androidx.room.migration;

import androidx.sqlite.p020db.SupportSQLiteDatabase;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class MigrationImpl extends Migration {

    @NotNull
    private final InterfaceC39210l<SupportSQLiteDatabase, C35487h2> migrateCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MigrationImpl(int i11, int i12, @NotNull InterfaceC39210l<? super SupportSQLiteDatabase, C35487h2> migrateCallback) {
        super(i11, i12);
        C35645f0.m144276p(migrateCallback, "migrateCallback");
        this.migrateCallback = migrateCallback;
    }

    @NotNull
    public final InterfaceC39210l<SupportSQLiteDatabase, C35487h2> getMigrateCallback() {
        return this.migrateCallback;
    }

    @Override // androidx.room.migration.Migration
    public void migrate(@NotNull SupportSQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
        this.migrateCallback.invoke(db2);
    }
}
