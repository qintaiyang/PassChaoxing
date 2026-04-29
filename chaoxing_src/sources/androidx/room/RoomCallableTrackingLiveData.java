package androidx.room;

import java.util.concurrent.Callable;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RoomCallableTrackingLiveData<T> extends RoomTrackingLiveData<T> {

    @NotNull
    private final Callable<T> callableFunction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomCallableTrackingLiveData(@NotNull RoomDatabase database, @NotNull InvalidationLiveDataContainer container, boolean z11, @NotNull String[] tableNames, @NotNull Callable<T> callableFunction) {
        super(database, container, z11, tableNames, null);
        C35645f0.m144276p(database, "database");
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(tableNames, "tableNames");
        C35645f0.m144276p(callableFunction, "callableFunction");
        this.callableFunction = callableFunction;
    }

    @Override // androidx.room.RoomTrackingLiveData
    @Nullable
    public Object compute(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return this.callableFunction.call();
    }
}
