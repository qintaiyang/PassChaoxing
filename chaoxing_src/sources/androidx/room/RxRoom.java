package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.room.InvalidationTracker;
import androidx.room.RxRoom;
import androidx.room.coroutines.FlowUtil;
import androidx.sqlite.SQLiteConnection;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34860q;
import io.reactivex.AbstractC34882z;
import io.reactivex.BackpressureStrategy;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34824k0;
import io.reactivex.InterfaceC34825l;
import io.reactivex.InterfaceC34827m;
import io.reactivex.InterfaceC34828m0;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.C34341c;
import io.reactivex.schedulers.C34864b;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.rx2.C37153e;
import kotlinx.coroutines.rx2.C37157i;
import kotlinx.coroutines.rx2.C37163o;
import kotlinx.coroutines.rx2.RxConvertKt;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;
import r40.InterfaceC39426a;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RxRoom {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final Object NOTHING = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @NotNull
        public final <T> AbstractC34821j<T> createFlowable(@NotNull RoomDatabase db2, boolean z11, @NotNull String[] tableNames, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> block) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(block, "block");
            AbstractC34821j<T> flowable = createObservable(db2, z11, tableNames, block).toFlowable(BackpressureStrategy.LATEST);
            C35645f0.m144275o(flowable, "toFlowable(...)");
            return flowable;
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @NotNull
        public final <T> AbstractC34882z<T> createObservable(@NotNull RoomDatabase db2, boolean z11, @NotNull String[] tableNames, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> block) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(block, "block");
            return RxConvertKt.m152864h(C36953g.m152215t0(FlowUtil.createFlow(db2, z11, tableNames, block)), db2.getQueryContext());
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @NotNull
        public final <T> AbstractC34356i0<T> createSingle(@NotNull RoomDatabase db2, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> block) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(block, "block");
            return C37163o.m152923b(db2.getQueryContext().minusKey(InterfaceC36798c2.f136715y0), new RxRoom$Companion$createSingle$1(db2, z11, z12, block, null));
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.room.InvalidationTracker$Observer, androidx.room.RxRoom$Companion$createFlowable$1$observer$1] */
        public static final void createFlowable$lambda$1(final RoomDatabase roomDatabase, final String[] strArr, final InterfaceC34825l emitter) {
            C35645f0.m144276p(emitter, "emitter");
            final ?? r02 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RxRoom$Companion$createFlowable$1$observer$1
                @Override // androidx.room.InvalidationTracker.Observer
                public void onInvalidated(Set<String> tables) {
                    C35645f0.m144276p(tables, "tables");
                    if (emitter.isCancelled()) {
                        return;
                    }
                    emitter.onNext(RxRoom.NOTHING);
                }
            };
            if (!emitter.isCancelled()) {
                roomDatabase.getInvalidationTracker().addObserver(r02);
                emitter.setDisposable(C34341c.m137947c(new InterfaceC39426a() { // from class: androidx.room.z
                    @Override // r40.InterfaceC39426a
                    public final void run() {
                        RxRoom.Companion.createFlowable$lambda$1$lambda$0(roomDatabase, r02);
                    }
                }));
            }
            if (emitter.isCancelled()) {
                return;
            }
            emitter.onNext(RxRoom.NOTHING);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC34879w createFlowable$lambda$2(AbstractC34860q abstractC34860q, Object it) {
            C35645f0.m144276p(it, "it");
            return abstractC34860q;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.room.InvalidationTracker$Observer, androidx.room.RxRoom$Companion$createObservable$1$observer$1] */
        public static final void createObservable$lambda$4(final RoomDatabase roomDatabase, final String[] strArr, final InterfaceC34334b0 emitter) {
            C35645f0.m144276p(emitter, "emitter");
            final ?? r02 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RxRoom$Companion$createObservable$1$observer$1
                @Override // androidx.room.InvalidationTracker.Observer
                public void onInvalidated(Set<String> tables) {
                    C35645f0.m144276p(tables, "tables");
                    emitter.onNext(RxRoom.NOTHING);
                }
            };
            roomDatabase.getInvalidationTracker().addObserver(r02);
            emitter.setDisposable(C34341c.m137947c(new InterfaceC39426a() { // from class: androidx.room.v
                @Override // r40.InterfaceC39426a
                public final void run() {
                    RxRoom.Companion.createObservable$lambda$4$lambda$3(roomDatabase, r02);
                }
            }));
            emitter.onNext(RxRoom.NOTHING);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC34879w createObservable$lambda$5(AbstractC34860q abstractC34860q, Object it) {
            C35645f0.m144276p(it, "it");
            return abstractC34860q;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createSingle$lambda$6(Callable callable, InterfaceC34824k0 emitter) throws Exception {
            C35645f0.m144276p(emitter, "emitter");
            try {
                Object objCall = callable.call();
                if (objCall == null) {
                    throw new EmptyResultSetException("Query returned empty result set.");
                }
                emitter.onSuccess(objCall);
            } catch (EmptyResultSetException e11) {
                emitter.tryOnError(e11);
            }
        }

        private final Executor getExecutor(RoomDatabase roomDatabase, boolean z11) {
            return z11 ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor();
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @NotNull
        public final AbstractC34329a createCompletable(@NotNull RoomDatabase db2, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, C35487h2> block) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(block, "block");
            return C37153e.m152902b(db2.getQueryContext().minusKey(InterfaceC36798c2.f136715y0), new RxRoom$Companion$createCompletable$1(db2, z11, z12, block, null));
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @NotNull
        public final <T> AbstractC34860q<T> createMaybe(@NotNull RoomDatabase db2, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> block) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(block, "block");
            return C37157i.m152909b(db2.getQueryContext().minusKey(InterfaceC36798c2.f136715y0), new RxRoom$Companion$createMaybe$1(db2, z11, z12, block, null));
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @NotNull
        public final <T> AbstractC34356i0<T> createSingle(@NotNull final Callable<? extends T> callable) {
            C35645f0.m144276p(callable, "callable");
            AbstractC34356i0<T> abstractC34356i0M137972A = AbstractC34356i0.m137972A(new InterfaceC34828m0() { // from class: androidx.room.w
                @Override // io.reactivex.InterfaceC34828m0
                /* renamed from: a */
                public final void mo2140a(InterfaceC34824k0 interfaceC34824k0) throws Exception {
                    RxRoom.Companion.createSingle$lambda$6(callable, interfaceC34824k0);
                }
            });
            C35645f0.m144275o(abstractC34356i0M137972A, "create(...)");
            return abstractC34356i0M137972A;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createFlowable$lambda$1$lambda$0(RoomDatabase roomDatabase, RxRoom$Companion$createFlowable$1$observer$1 rxRoom$Companion$createFlowable$1$observer$1) {
            roomDatabase.getInvalidationTracker().removeObserver(rxRoom$Companion$createFlowable$1$observer$1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createObservable$lambda$4$lambda$3(RoomDatabase roomDatabase, RxRoom$Companion$createObservable$1$observer$1 rxRoom$Companion$createObservable$1$observer$1) {
            roomDatabase.getInvalidationTracker().removeObserver(rxRoom$Companion$createObservable$1$observer$1);
        }

        @InterfaceC38930o
        @NotNull
        public final AbstractC34821j<Object> createFlowable(@NotNull final RoomDatabase database, @NotNull final String... tableNames) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableNames, "tableNames");
            AbstractC34821j<Object> abstractC34821jCreate = AbstractC34821j.create(new InterfaceC34827m() { // from class: androidx.room.a0
                @Override // io.reactivex.InterfaceC34827m
                /* renamed from: a */
                public final void mo2109a(InterfaceC34825l interfaceC34825l) {
                    RxRoom.Companion.createFlowable$lambda$1(database, tableNames, interfaceC34825l);
                }
            }, BackpressureStrategy.LATEST);
            C35645f0.m144275o(abstractC34821jCreate, "create(...)");
            return abstractC34821jCreate;
        }

        @InterfaceC38930o
        @NotNull
        public final AbstractC34882z<Object> createObservable(@NotNull final RoomDatabase database, @NotNull final String... tableNames) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableNames, "tableNames");
            AbstractC34882z<Object> abstractC34882zCreate = AbstractC34882z.create(new InterfaceC34336c0() { // from class: androidx.room.u
                @Override // io.reactivex.InterfaceC34336c0
                /* renamed from: a */
                public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
                    RxRoom.Companion.createObservable$lambda$4(database, tableNames, interfaceC34334b0);
                }
            });
            C35645f0.m144275o(abstractC34882zCreate, "create(...)");
            return abstractC34882zCreate;
        }

        @NotNull
        @InterfaceC35700o(message = "No longer used by generated code.")
        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final <T> AbstractC34882z<T> createObservable(@NotNull RoomDatabase database, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(callable, "callable");
            return createObservable(database, false, tableNames, (Callable) callable);
        }

        @NotNull
        @InterfaceC35700o(message = "No longer used by generated code.")
        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final <T> AbstractC34821j<T> createFlowable(@NotNull RoomDatabase database, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(callable, "callable");
            return createFlowable(database, false, tableNames, (Callable) callable);
        }

        @NotNull
        @InterfaceC35700o(message = "No longer used by generated code.")
        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final <T> AbstractC34882z<T> createObservable(@NotNull RoomDatabase database, boolean z11, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(callable, "callable");
            AbstractC34354h0 abstractC34354h0M138667b = C34864b.m138667b(getExecutor(database, z11));
            C35645f0.m144275o(abstractC34354h0M138667b, "from(...)");
            final AbstractC34860q abstractC34860qFromCallable = AbstractC34860q.fromCallable(callable);
            C35645f0.m144275o(abstractC34860qFromCallable, "fromCallable(...)");
            AbstractC34882z<T> abstractC34882z = (AbstractC34882z<T>) createObservable(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).subscribeOn(abstractC34354h0M138667b).unsubscribeOn(abstractC34354h0M138667b).observeOn(abstractC34354h0M138667b).flatMapMaybe(new InterfaceC39440o() { // from class: androidx.room.x
                @Override // r40.InterfaceC39440o
                public final Object apply(Object obj) {
                    return RxRoom.Companion.createObservable$lambda$5(abstractC34860qFromCallable, obj);
                }
            });
            C35645f0.m144275o(abstractC34882z, "flatMapMaybe(...)");
            return abstractC34882z;
        }

        @NotNull
        @InterfaceC35700o(message = "No longer used by generated code.")
        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final <T> AbstractC34821j<T> createFlowable(@NotNull RoomDatabase database, boolean z11, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(callable, "callable");
            AbstractC34354h0 abstractC34354h0M138667b = C34864b.m138667b(getExecutor(database, z11));
            C35645f0.m144275o(abstractC34354h0M138667b, "from(...)");
            final AbstractC34860q abstractC34860qFromCallable = AbstractC34860q.fromCallable(callable);
            C35645f0.m144275o(abstractC34860qFromCallable, "fromCallable(...)");
            AbstractC34821j<T> abstractC34821j = (AbstractC34821j<T>) createFlowable(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).subscribeOn(abstractC34354h0M138667b).unsubscribeOn(abstractC34354h0M138667b).observeOn(abstractC34354h0M138667b).flatMapMaybe(new InterfaceC39440o() { // from class: androidx.room.y
                @Override // r40.InterfaceC39440o
                public final Object apply(Object obj) {
                    return RxRoom.Companion.createFlowable$lambda$2(abstractC34860qFromCallable, obj);
                }
            });
            C35645f0.m144275o(abstractC34821j, "flatMapMaybe(...)");
            return abstractC34821j;
        }
    }

    @NotNull
    @InterfaceC35700o(message = "No longer used by generated code.")
    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <T> AbstractC34821j<T> createFlowable(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull String[] strArr, @NotNull Callable<? extends T> callable) {
        return Companion.createFlowable(roomDatabase, z11, strArr, callable);
    }

    @NotNull
    @InterfaceC35700o(message = "No longer used by generated code.")
    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <T> AbstractC34882z<T> createObservable(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull String[] strArr, @NotNull Callable<? extends T> callable) {
        return Companion.createObservable(roomDatabase, z11, strArr, callable);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC34356i0<T> createSingle(@NotNull RoomDatabase roomDatabase, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> interfaceC39210l) {
        return Companion.createSingle(roomDatabase, z11, z12, interfaceC39210l);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final AbstractC34329a createCompletable(@NotNull RoomDatabase roomDatabase, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, C35487h2> interfaceC39210l) {
        return Companion.createCompletable(roomDatabase, z11, z12, interfaceC39210l);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC34821j<T> createFlowable(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull String[] strArr, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> interfaceC39210l) {
        return Companion.createFlowable(roomDatabase, z11, strArr, interfaceC39210l);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC34860q<T> createMaybe(@NotNull RoomDatabase roomDatabase, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> interfaceC39210l) {
        return Companion.createMaybe(roomDatabase, z11, z12, interfaceC39210l);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC34882z<T> createObservable(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull String[] strArr, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends T> interfaceC39210l) {
        return Companion.createObservable(roomDatabase, z11, strArr, interfaceC39210l);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC34356i0<T> createSingle(@NotNull Callable<? extends T> callable) {
        return Companion.createSingle(callable);
    }

    @InterfaceC35700o(message = "This type should not be instantiated as it contains only utility functions.")
    public RxRoom() {
    }

    @InterfaceC38930o
    @NotNull
    public static final AbstractC34821j<Object> createFlowable(@NotNull RoomDatabase roomDatabase, @NotNull String... strArr) {
        return Companion.createFlowable(roomDatabase, strArr);
    }

    @InterfaceC38930o
    @NotNull
    public static final AbstractC34882z<Object> createObservable(@NotNull RoomDatabase roomDatabase, @NotNull String... strArr) {
        return Companion.createObservable(roomDatabase, strArr);
    }

    @NotNull
    @InterfaceC35700o(message = "No longer used by generated code.")
    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <T> AbstractC34821j<T> createFlowable(@NotNull RoomDatabase roomDatabase, @NotNull String[] strArr, @NotNull Callable<? extends T> callable) {
        return Companion.createFlowable(roomDatabase, strArr, callable);
    }

    @NotNull
    @InterfaceC35700o(message = "No longer used by generated code.")
    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <T> AbstractC34882z<T> createObservable(@NotNull RoomDatabase roomDatabase, @NotNull String[] strArr, @NotNull Callable<? extends T> callable) {
        return Companion.createObservable(roomDatabase, strArr, callable);
    }
}
