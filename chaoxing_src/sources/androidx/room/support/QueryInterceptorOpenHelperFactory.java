package androidx.room.support;

import androidx.room.RoomDatabase;
import androidx.sqlite.p020db.SupportSQLiteOpenHelper;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class QueryInterceptorOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {

    @NotNull
    private final SupportSQLiteOpenHelper.Factory delegate;

    @NotNull
    private final RoomDatabase.QueryCallback queryCallback;

    @NotNull
    private final InterfaceC37110o0 queryCallbackScope;

    public QueryInterceptorOpenHelperFactory(@NotNull SupportSQLiteOpenHelper.Factory delegate, @NotNull InterfaceC37110o0 queryCallbackScope, @NotNull RoomDatabase.QueryCallback queryCallback) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(queryCallbackScope, "queryCallbackScope");
        C35645f0.m144276p(queryCallback, "queryCallback");
        this.delegate = delegate;
        this.queryCallbackScope = queryCallbackScope;
        this.queryCallback = queryCallback;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
    @NotNull
    public SupportSQLiteOpenHelper create(@NotNull SupportSQLiteOpenHelper.Configuration configuration) {
        C35645f0.m144276p(configuration, "configuration");
        return new QueryInterceptorOpenHelper(this.delegate.create(configuration), this.queryCallbackScope, this.queryCallback);
    }
}
