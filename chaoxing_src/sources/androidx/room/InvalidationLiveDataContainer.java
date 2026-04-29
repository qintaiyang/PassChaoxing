package androidx.room;

import androidx.lifecycle.LiveData;
import androidx.sqlite.SQLiteConnection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class InvalidationLiveDataContainer {

    @NotNull
    private final RoomDatabase database;

    @NotNull
    private final Set<LiveData<?>> liveDataSet;

    @NotNull
    public final <T> LiveData<T> create(@NotNull String[] tableNames, boolean z11, @NotNull Callable<T> callableFunction) {
        C35645f0.m144276p(tableNames, "tableNames");
        C35645f0.m144276p(callableFunction, "callableFunction");
        return new RoomCallableTrackingLiveData(this.database, this, z11, tableNames, callableFunction);
    }

    public InvalidationLiveDataContainer(@NotNull RoomDatabase database) {
        C35645f0.m144276p(database, "database");
        this.database = database;
        Set<LiveData<?>> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        C35645f0.m144275o(setNewSetFromMap, "newSetFromMap(...)");
        this.liveDataSet = setNewSetFromMap;
    }

    @NotNull
    public final Set<LiveData<?>> getLiveDataSet$room_runtime_release() {
        return this.liveDataSet;
    }

    public final void onActive(@NotNull LiveData<?> liveData) {
        C35645f0.m144276p(liveData, "liveData");
        this.liveDataSet.add(liveData);
    }

    public final void onInactive(@NotNull LiveData<?> liveData) {
        C35645f0.m144276p(liveData, "liveData");
        this.liveDataSet.remove(liveData);
    }

    @NotNull
    public final <T> LiveData<T> create(@NotNull String[] tableNames, boolean z11, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> lambdaFunction) {
        C35645f0.m144276p(tableNames, "tableNames");
        C35645f0.m144276p(lambdaFunction, "lambdaFunction");
        return new RoomLambdaTrackingLiveData(this.database, this, z11, tableNames, lambdaFunction);
    }
}
