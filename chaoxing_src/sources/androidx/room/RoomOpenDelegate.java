package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class RoomOpenDelegate implements RoomOpenDelegateMarker {

    @NotNull
    private final String identityHash;

    @NotNull
    private final String legacyIdentityHash;
    private final int version;

    public abstract void createAllTables(@NotNull SQLiteConnection sQLiteConnection);

    public abstract void dropAllTables(@NotNull SQLiteConnection sQLiteConnection);

    public abstract void onCreate(@NotNull SQLiteConnection sQLiteConnection);

    public abstract void onOpen(@NotNull SQLiteConnection sQLiteConnection);

    public abstract void onPostMigrate(@NotNull SQLiteConnection sQLiteConnection);

    public abstract void onPreMigrate(@NotNull SQLiteConnection sQLiteConnection);

    @NotNull
    public abstract ValidationResult onValidateSchema(@NotNull SQLiteConnection sQLiteConnection);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final class ValidationResult {

        @InterfaceC38922g
        @Nullable
        public final String expectedFoundMsg;

        @InterfaceC38922g
        public final boolean isValid;

        public ValidationResult(boolean z11, @Nullable String str) {
            this.isValid = z11;
            this.expectedFoundMsg = str;
        }
    }

    public RoomOpenDelegate(int i11, @NotNull String identityHash, @NotNull String legacyIdentityHash) {
        C35645f0.m144276p(identityHash, "identityHash");
        C35645f0.m144276p(legacyIdentityHash, "legacyIdentityHash");
        this.version = i11;
        this.identityHash = identityHash;
        this.legacyIdentityHash = legacyIdentityHash;
    }

    @NotNull
    public final String getIdentityHash() {
        return this.identityHash;
    }

    @NotNull
    public final String getLegacyIdentityHash() {
        return this.legacyIdentityHash;
    }

    public final int getVersion() {
        return this.version;
    }
}
