package androidx.room.migration;

import androidx.sqlite.p020db.SupportSQLiteDatabase;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "MigrationKt")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MigrationKt {
    @NotNull
    public static final Migration Migration(int i11, int i12, @NotNull InterfaceC39210l<? super SupportSQLiteDatabase, C35487h2> migrate) {
        C35645f0.m144276p(migrate, "migrate");
        return new MigrationImpl(i11, i12, migrate);
    }
}
