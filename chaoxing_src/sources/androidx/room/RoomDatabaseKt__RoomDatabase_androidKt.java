package androidx.room;

import h50.C33548f;
import h50.InterfaceC33546d;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36831d3;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabaseKt__RoomDatabase_androidKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,2151:1\n314#2,11:2152\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabaseKt__RoomDatabase_androidKt\n*L\n2038#1:2152,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final /* synthetic */ class RoomDatabaseKt__RoomDatabase_androidKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2", m135786f = "RoomDatabase.android.kt", m135787i = {}, m135788l = {2001}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2 */
    public static final class C19472<R> extends SuspendLambda implements InterfaceC39210l<InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $this_withTransaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C19472(RoomDatabase roomDatabase, InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super C19472> interfaceC35446e) {
            super(1, interfaceC35446e);
            this.$this_withTransaction = roomDatabase;
            this.$block = interfaceC39210l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(InterfaceC35446e<?> interfaceC35446e) {
            return new C19472(this.$this_withTransaction, this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39210l
        public final Object invoke(InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C19472) create(interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        C35328a1.m140697n(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    C35328a1.m140697n(obj);
                    this.$this_withTransaction.beginTransaction();
                    InterfaceC39210l<InterfaceC35446e<? super R>, Object> interfaceC39210l = this.$block;
                    this.label = 1;
                    obj = interfaceC39210l.invoke(this);
                    if (obj == objM143544l) {
                        return objM143544l;
                    }
                }
                this.$this_withTransaction.setTransactionSuccessful();
                return obj;
            } finally {
                this.$this_withTransaction.endTransaction();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC35450i createTransactionContext$RoomDatabaseKt__RoomDatabase_androidKt(RoomDatabase roomDatabase, InterfaceC35447f interfaceC35447f) {
        TransactionElement transactionElement = new TransactionElement(interfaceC35447f);
        return interfaceC35447f.plus(transactionElement).plus(C36831d3.m151628a(roomDatabase.getSuspendingTransactionId(), Integer.valueOf(System.identityHashCode(transactionElement))));
    }

    @InterfaceC35700o(message = "Replaced by equivalent API in InvalidationTracker.", replaceWith = @InterfaceC36765z0(expression = "this.invalidationTracker.createFlow(*tables)", imports = {}))
    @NotNull
    public static final InterfaceC36951e<Set<String>> invalidationTrackerFlow(@NotNull RoomDatabase roomDatabase, @NotNull String[] tables, boolean z11) {
        C35645f0.m144276p(roomDatabase, "<this>");
        C35645f0.m144276p(tables, "tables");
        return roomDatabase.getInvalidationTracker().createFlow((String[]) Arrays.copyOf(tables, tables.length), z11);
    }

    public static /* synthetic */ InterfaceC36951e invalidationTrackerFlow$default(RoomDatabase roomDatabase, String[] strArr, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return RoomDatabaseKt.invalidationTrackerFlow(roomDatabase, strArr, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R> Object startTransactionCoroutine$RoomDatabaseKt__RoomDatabase_androidKt(final RoomDatabase roomDatabase, final InterfaceC35450i interfaceC35450i, final InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super R> interfaceC35446e) {
        final C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        try {
            roomDatabase.getTransactionExecutor().execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC33546d(m135785c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", m135786f = "RoomDatabase.android.kt", m135787i = {}, m135788l = {2048}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
                /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
                    final /* synthetic */ InterfaceC37109o<R> $continuation;
                    final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
                    final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> $transactionBlock;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(RoomDatabase roomDatabase, InterfaceC37109o<? super R> interfaceC37109o, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super AnonymousClass1> interfaceC35446e) {
                        super(2, interfaceC35446e);
                        this.$this_startTransactionCoroutine = roomDatabase;
                        this.$continuation = interfaceC37109o;
                        this.$transactionBlock = interfaceC39214p;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, interfaceC35446e);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // q50.InterfaceC39214p
                    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                        return ((AnonymousClass1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        InterfaceC35446e interfaceC35446e;
                        Object objM143544l = C35460b.m143544l();
                        int i11 = this.label;
                        if (i11 != 0) {
                            if (i11 == 1) {
                                interfaceC35446e = (InterfaceC35446e) this.L$0;
                                C35328a1.m140697n(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            C35328a1.m140697n(obj);
                            InterfaceC35450i.b bVar = ((InterfaceC37110o0) this.L$0).getCoroutineContext().get(InterfaceC35447f.f133496v0);
                            C35645f0.m144273m(bVar);
                            InterfaceC35450i interfaceC35450iCreateTransactionContext$RoomDatabaseKt__RoomDatabase_androidKt = RoomDatabaseKt__RoomDatabase_androidKt.createTransactionContext$RoomDatabaseKt__RoomDatabase_androidKt(this.$this_startTransactionCoroutine, (InterfaceC35447f) bVar);
                            InterfaceC35446e interfaceC35446e2 = this.$continuation;
                            Result.C35324a c35324a = Result.Companion;
                            InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$transactionBlock;
                            this.L$0 = interfaceC35446e2;
                            this.label = 1;
                            obj = C37017h.m152350h(interfaceC35450iCreateTransactionContext$RoomDatabaseKt__RoomDatabase_androidKt, interfaceC39214p, this);
                            if (obj == objM143544l) {
                                return objM143544l;
                            }
                            interfaceC35446e = interfaceC35446e2;
                        }
                        interfaceC35446e.resumeWith(Result.m170506constructorimpl(obj));
                        return C35487h2.f133515a;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C37017h.m152348f(interfaceC35450i.minusKey(InterfaceC35447f.f133496v0), new AnonymousClass1(roomDatabase, c37114p, interfaceC39214p, null));
                    } catch (Throwable th2) {
                        c37114p.cancel(th2);
                    }
                }
            });
        } catch (RejectedExecutionException e11) {
            c37114p.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e11));
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @Nullable
    public static final <R> Object withTransaction(@NotNull RoomDatabase roomDatabase, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return RoomDatabaseKt.withTransactionContext(roomDatabase, new C19472(roomDatabase, interfaceC39210l, null), interfaceC35446e);
    }

    @Nullable
    public static final <R> Object withTransactionContext(@NotNull RoomDatabase roomDatabase, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        C1948x2e53b6b3 c1948x2e53b6b3 = new C1948x2e53b6b3(interfaceC39210l, null);
        TransactionElement transactionElement = (TransactionElement) interfaceC35446e.getContext().get(TransactionElement.Key);
        InterfaceC35447f transactionDispatcher$room_runtime_release = transactionElement != null ? transactionElement.getTransactionDispatcher$room_runtime_release() : null;
        return transactionDispatcher$room_runtime_release != null ? C37017h.m152350h(transactionDispatcher$room_runtime_release, c1948x2e53b6b3, interfaceC35446e) : startTransactionCoroutine$RoomDatabaseKt__RoomDatabase_androidKt(roomDatabase, interfaceC35446e.getContext(), c1948x2e53b6b3, interfaceC35446e);
    }
}
