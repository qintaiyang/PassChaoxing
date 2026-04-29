package androidx.room;

import android.os.CancellationSignal;
import androidx.annotation.RestrictTo;
import androidx.room.CoroutinesRoom;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import h50.C33548f;
import java.util.concurrent.Callable;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CoroutinesRoom {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCoroutinesRoom.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutinesRoom.android.kt\nandroidx/room/CoroutinesRoom$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,93:1\n314#2,11:94\n*S KotlinDebug\n*F\n+ 1 CoroutinesRoom.android.kt\nandroidx/room/CoroutinesRoom$Companion\n*L\n65#1:94,11\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @InterfaceC35700o(message = "No longer called by generated implementation")
        @InterfaceC38930o
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <R> Object execute(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull Callable<R> callable, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
            CoroutinesRoom$Companion$execute$1 coroutinesRoom$Companion$execute$1;
            if (interfaceC35446e instanceof CoroutinesRoom$Companion$execute$1) {
                coroutinesRoom$Companion$execute$1 = (CoroutinesRoom$Companion$execute$1) interfaceC35446e;
                int i11 = coroutinesRoom$Companion$execute$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    coroutinesRoom$Companion$execute$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    coroutinesRoom$Companion$execute$1 = new CoroutinesRoom$Companion$execute$1(this, interfaceC35446e);
                }
            }
            Object coroutineContext = coroutinesRoom$Companion$execute$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = coroutinesRoom$Companion$execute$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(coroutineContext);
                if (roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
                    return callable.call();
                }
                coroutinesRoom$Companion$execute$1.L$0 = callable;
                coroutinesRoom$Companion$execute$1.label = 1;
                coroutineContext = DBUtil.getCoroutineContext(roomDatabase, z11, coroutinesRoom$Companion$execute$1);
                if (coroutineContext != objM143544l) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(coroutineContext);
                return coroutineContext;
            }
            callable = (Callable) coroutinesRoom$Companion$execute$1.L$0;
            C35328a1.m140697n(coroutineContext);
            CoroutinesRoom$Companion$execute$2 coroutinesRoom$Companion$execute$2 = new CoroutinesRoom$Companion$execute$2(callable, null);
            coroutinesRoom$Companion$execute$1.L$0 = null;
            coroutinesRoom$Companion$execute$1.label = 2;
            Object objM152350h = C37017h.m152350h((InterfaceC35450i) coroutineContext, coroutinesRoom$Companion$execute$2, coroutinesRoom$Companion$execute$1);
            return objM152350h == objM143544l ? objM143544l : objM152350h;
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object createFlow$lambda$1(Callable callable, SQLiteConnection it) {
            C35645f0.m144276p(it, "it");
            return callable.call();
        }

        @InterfaceC35700o(message = "No longer called by generated implementation")
        @InterfaceC38930o
        @NotNull
        public final <R> InterfaceC36951e<R> createFlow(@NotNull RoomDatabase db2, boolean z11, @NotNull String[] tableNames, @NotNull final Callable<R> callable) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(tableNames, "tableNames");
            C35645f0.m144276p(callable, "callable");
            return FlowUtil.createFlow(db2, z11, tableNames, new InterfaceC39210l() { // from class: androidx.room.e
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return CoroutinesRoom.Companion.createFlow$lambda$1(callable, (SQLiteConnection) obj);
                }
            });
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @InterfaceC35700o(message = "No longer called by generated implementation")
        @InterfaceC38930o
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <R> Object execute(@NotNull RoomDatabase roomDatabase, boolean z11, @Nullable CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
            CoroutinesRoom$Companion$execute$3 coroutinesRoom$Companion$execute$3;
            final CancellationSignal cancellationSignal2;
            Callable<R> callable2;
            Object coroutineContext;
            RoomDatabase roomDatabase2 = roomDatabase;
            if (interfaceC35446e instanceof CoroutinesRoom$Companion$execute$3) {
                coroutinesRoom$Companion$execute$3 = (CoroutinesRoom$Companion$execute$3) interfaceC35446e;
                int i11 = coroutinesRoom$Companion$execute$3.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    coroutinesRoom$Companion$execute$3.label = i11 - Integer.MIN_VALUE;
                } else {
                    coroutinesRoom$Companion$execute$3 = new CoroutinesRoom$Companion$execute$3(this, interfaceC35446e);
                }
            }
            Object obj = coroutinesRoom$Companion$execute$3.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = coroutinesRoom$Companion$execute$3.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                if (roomDatabase2.isOpenInternal() && roomDatabase2.inTransaction()) {
                    return callable.call();
                }
                coroutinesRoom$Companion$execute$3.L$0 = roomDatabase2;
                cancellationSignal2 = cancellationSignal;
                coroutinesRoom$Companion$execute$3.L$1 = cancellationSignal2;
                callable2 = callable;
                coroutinesRoom$Companion$execute$3.L$2 = callable2;
                coroutinesRoom$Companion$execute$3.label = 1;
                coroutineContext = DBUtil.getCoroutineContext(roomDatabase2, z11, coroutinesRoom$Companion$execute$3);
                if (coroutineContext != objM143544l) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
                return obj;
            }
            Callable<R> callable3 = (Callable) coroutinesRoom$Companion$execute$3.L$2;
            CancellationSignal cancellationSignal3 = (CancellationSignal) coroutinesRoom$Companion$execute$3.L$1;
            RoomDatabase roomDatabase3 = (RoomDatabase) coroutinesRoom$Companion$execute$3.L$0;
            C35328a1.m140697n(obj);
            callable2 = callable3;
            roomDatabase2 = roomDatabase3;
            coroutineContext = obj;
            cancellationSignal2 = cancellationSignal3;
            InterfaceC35450i interfaceC35450i = (InterfaceC35450i) coroutineContext;
            coroutinesRoom$Companion$execute$3.L$0 = roomDatabase2;
            coroutinesRoom$Companion$execute$3.L$1 = cancellationSignal2;
            coroutinesRoom$Companion$execute$3.L$2 = callable2;
            coroutinesRoom$Companion$execute$3.L$3 = interfaceC35450i;
            coroutinesRoom$Companion$execute$3.label = 2;
            C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(coroutinesRoom$Companion$execute$3), 1);
            c37114p.initCancellability();
            final InterfaceC36798c2 interfaceC36798c2M152652f = C37084j.m152652f(roomDatabase2.getCoroutineScope(), interfaceC35450i, null, new CoroutinesRoom$Companion$execute$4$job$1(callable2, c37114p, null), 2, null);
            c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: androidx.room.CoroutinesRoom$Companion$execute$4$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                    invoke2(th2);
                    return C35487h2.f133515a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    CancellationSignal cancellationSignal4 = cancellationSignal2;
                    if (cancellationSignal4 != null) {
                        cancellationSignal4.cancel();
                    }
                    InterfaceC36798c2.a.m151162b(interfaceC36798c2M152652f, null, 1, null);
                }
            });
            Object result = c37114p.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(coroutinesRoom$Companion$execute$3);
            }
            return result == objM143544l ? objM143544l : result;
        }
    }

    @InterfaceC35700o(message = "No longer called by generated implementation")
    @InterfaceC38930o
    @Nullable
    public static final <R> Object execute(@NotNull RoomDatabase roomDatabase, boolean z11, @Nullable CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return Companion.execute(roomDatabase, z11, cancellationSignal, callable, interfaceC35446e);
    }

    @InterfaceC35700o(message = "No longer called by generated implementation")
    @InterfaceC38930o
    @NotNull
    public static final <R> InterfaceC36951e<R> createFlow(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull String[] strArr, @NotNull Callable<R> callable) {
        return Companion.createFlow(roomDatabase, z11, strArr, callable);
    }

    @InterfaceC35700o(message = "No longer called by generated implementation")
    @InterfaceC38930o
    @Nullable
    public static final <R> Object execute(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull Callable<R> callable, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return Companion.execute(roomDatabase, z11, callable, interfaceC35446e);
    }

    private CoroutinesRoom() {
    }
}
