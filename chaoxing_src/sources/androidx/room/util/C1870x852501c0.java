package androidx.room.util;

import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.coroutines.RawConnectionAccessor;
import h50.d;
import kotlin.a1;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.h2;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import p284n2.C6276i;
import q50.l;
import q50.p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@t0({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1\n*L\n1#1,66:1\n75#2,2:67\n*E\n"})
@d(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", C6276i.f19320c}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
/* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1870x852501c0<R> extends SuspendLambda implements p<Transactor, e<? super R>, Object> {
    final /* synthetic */ l $block$inlined;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    final /* synthetic */ RoomDatabase $this_internalPerform;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @t0({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1\n*L\n1#1,59:1\n75#2,2:60\n*E\n"})
    @d(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements p<TransactionScope<R>, e<? super R>, Object> {
        final /* synthetic */ l $block$inlined;
        private /* synthetic */ Object L$0;
        int label;

        public final Object invoke(TransactionScope<R> transactionScope, e<? super R> eVar) {
            return create(transactionScope, eVar).invokeSuspend(h2.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, l lVar) {
            super(2, eVar);
            this.$block$inlined = lVar;
        }

        public final e<h2> create(Object obj, e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(eVar, this.$block$inlined);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            b.l();
            if (this.label == 0) {
                a1.n(obj);
                TransactionScope transactionScope = (TransactionScope) this.L$0;
                f0.n(transactionScope, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.$block$inlined.invoke(((RawConnectionAccessor) transactionScope).getRawConnection());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(Transactor transactor, e<? super R> eVar) {
        return create(transactor, eVar).invokeSuspend(h2.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1870x852501c0(boolean z9, boolean z10, RoomDatabase roomDatabase, e eVar, l lVar) {
        super(2, eVar);
        this.$inTransaction = z9;
        this.$isReadOnly = z10;
        this.$this_internalPerform = roomDatabase;
        this.$block$inlined = lVar;
    }

    public final e<h2> create(Object obj, e<?> eVar) {
        C1870x852501c0 c1870x852501c0 = new C1870x852501c0(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, eVar, this.$block$inlined);
        c1870x852501c0.L$0 = obj;
        return c1870x852501c0;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3 A[PHI: r1 r8
  0x00a3: PHI (r1v11 androidx.room.Transactor) = (r1v8 androidx.room.Transactor), (r1v18 androidx.room.Transactor) binds: [B:35:0x00a0, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x00a0, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Transactor.SQLiteTransactionType sQLiteTransactionType;
        Transactor transactor;
        Transactor transactor2;
        Transactor.SQLiteTransactionType sQLiteTransactionType2;
        Transactor transactor3;
        Object obj2;
        Object objL = b.l();
        int i9 = this.label;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4) {
                            obj2 = this.L$0;
                            a1.n(obj);
                            if (!((Boolean) obj).booleanValue()) {
                                this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                            }
                            return obj2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    transactor = (Transactor) this.L$0;
                    a1.n(obj);
                    if (this.$isReadOnly) {
                        this.L$0 = obj;
                        this.label = 4;
                        Object objInTransaction = transactor.inTransaction(this);
                        if (objInTransaction != objL) {
                            obj2 = obj;
                            obj = objInTransaction;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            return obj2;
                        }
                        return objL;
                    }
                    return obj;
                }
                sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) this.L$1;
                transactor3 = (Transactor) this.L$0;
                a1.n(obj);
                sQLiteTransactionType = sQLiteTransactionType2;
                transactor = transactor3;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = transactor;
                this.L$1 = null;
                this.label = 3;
                obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass1, this);
                if (obj != objL) {
                    if (this.$isReadOnly) {
                    }
                }
                return objL;
            }
            sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) this.L$1;
            transactor2 = (Transactor) this.L$0;
            a1.n(obj);
        } else {
            a1.n(obj);
            Transactor transactor4 = (Transactor) this.L$0;
            if (this.$inTransaction) {
                boolean z9 = this.$isReadOnly;
                if (z9) {
                    sQLiteTransactionType = Transactor.SQLiteTransactionType.DEFERRED;
                } else {
                    sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
                }
                if (!z9) {
                    this.L$0 = transactor4;
                    this.L$1 = sQLiteTransactionType;
                    this.label = 1;
                    Object objInTransaction2 = transactor4.inTransaction(this);
                    if (objInTransaction2 != objL) {
                        transactor2 = transactor4;
                        obj = objInTransaction2;
                        sQLiteTransactionType2 = sQLiteTransactionType;
                    }
                    return objL;
                }
                transactor = transactor4;
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = transactor;
                this.L$1 = null;
                this.label = 3;
                obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass12, this);
                if (obj != objL) {
                }
                return objL;
            }
            f0.n(transactor4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
            return this.$block$inlined.invoke(((RawConnectionAccessor) transactor4).getRawConnection());
        }
        if (!((Boolean) obj).booleanValue()) {
            InvalidationTracker invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
            this.L$0 = transactor2;
            this.L$1 = sQLiteTransactionType2;
            this.label = 2;
            if (invalidationTracker.sync$room_runtime_release(this) != objL) {
                transactor3 = transactor2;
                sQLiteTransactionType = sQLiteTransactionType2;
                transactor = transactor3;
                AnonymousClass1 anonymousClass122 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = transactor;
                this.L$1 = null;
                this.label = 3;
                obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass122, this);
                if (obj != objL) {
                }
            }
            return objL;
        }
        sQLiteTransactionType = sQLiteTransactionType2;
        transactor = transactor2;
        AnonymousClass1 anonymousClass1222 = new AnonymousClass1(null, this.$block$inlined);
        this.L$0 = transactor;
        this.L$1 = null;
        this.label = 3;
        obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass1222, this);
        if (obj != objL) {
        }
        return objL;
    }
}
