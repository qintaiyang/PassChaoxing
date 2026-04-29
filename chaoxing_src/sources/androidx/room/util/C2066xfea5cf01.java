package androidx.room.util;

import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n1#1,66:1\n91#2:67\n*E\n"})
@InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1", m135786f = "DBUtil.android.kt", m135787i = {0, 0, 1, 1, 2, 3}, m135788l = {56, 57, 59, 60, 67}, m135789m = "invokeSuspend", m135790n = {"transactor", "type", "transactor", "type", "transactor", "result"}, m135791s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
/* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2066xfea5cf01<R> extends SuspendLambda implements InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> {
    final /* synthetic */ InterfaceC39210l $block$inlined;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    final /* synthetic */ RoomDatabase $this_internalPerform;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n1#1,59:1\n91#2:60\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1", m135786f = "DBUtil.android.kt", m135787i = {}, m135788l = {60}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39214p<TransactionScope<R>, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39210l $block$inlined;
        private /* synthetic */ Object L$0;
        int label;

        @Override // q50.InterfaceC39214p
        public final Object invoke(TransactionScope<R> transactionScope, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((AnonymousClass1) create(transactionScope, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC35446e interfaceC35446e, InterfaceC39210l interfaceC39210l) {
            super(2, interfaceC35446e);
            this.$block$inlined = interfaceC39210l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(interfaceC35446e, this.$block$inlined);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            InterfaceC39210l interfaceC39210l = this.$block$inlined;
            this.label = 1;
            C35639c0.m144234e(6);
            Object objInvoke = interfaceC39210l.invoke(this);
            C35639c0.m144234e(7);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            return objInvoke;
        }
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(Transactor transactor, InterfaceC35446e<? super R> interfaceC35446e) {
        return ((C2066xfea5cf01) create(transactor, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2066xfea5cf01(boolean z11, boolean z12, RoomDatabase roomDatabase, InterfaceC35446e interfaceC35446e, InterfaceC39210l interfaceC39210l) {
        super(2, interfaceC35446e);
        this.$inTransaction = z11;
        this.$isReadOnly = z12;
        this.$this_internalPerform = roomDatabase;
        this.$block$inlined = interfaceC39210l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        C2066xfea5cf01 c2066xfea5cf01 = new C2066xfea5cf01(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, interfaceC35446e, this.$block$inlined);
        c2066xfea5cf01.L$0 = obj;
        return c2066xfea5cf01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if (r9.sync$room_runtime_release(r8) == r0) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9 A[PHI: r1 r9
  0x00a9: PHI (r1v12 androidx.room.Transactor) = (r1v9 androidx.room.Transactor), (r1v19 androidx.room.Transactor) binds: [B:36:0x00a6, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a6, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Transactor.SQLiteTransactionType sQLiteTransactionType;
        Transactor transactor;
        Transactor transactor2;
        Transactor.SQLiteTransactionType sQLiteTransactionType2;
        Object obj2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                C35328a1.m140697n(obj);
                                return obj;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = this.L$0;
                        C35328a1.m140697n(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                        }
                        return obj2;
                    }
                    transactor = (Transactor) this.L$0;
                    C35328a1.m140697n(obj);
                    if (this.$isReadOnly) {
                        this.L$0 = obj;
                        this.label = 4;
                        Object objInTransaction = transactor.inTransaction(this);
                        if (objInTransaction != objM143544l) {
                            obj2 = obj;
                            obj = objInTransaction;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            return obj2;
                        }
                        return objM143544l;
                    }
                    return obj;
                }
                sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) this.L$1;
                transactor2 = (Transactor) this.L$0;
                C35328a1.m140697n(obj);
                Transactor transactor3 = transactor2;
                sQLiteTransactionType = sQLiteTransactionType2;
                transactor = transactor3;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = transactor;
                this.L$1 = null;
                this.label = 3;
                obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass1, this);
                if (obj != objM143544l) {
                    if (this.$isReadOnly) {
                    }
                }
                return objM143544l;
            }
            sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) this.L$1;
            transactor2 = (Transactor) this.L$0;
            C35328a1.m140697n(obj);
        } else {
            C35328a1.m140697n(obj);
            Transactor transactor4 = (Transactor) this.L$0;
            if (this.$inTransaction) {
                boolean z11 = this.$isReadOnly;
                if (z11) {
                    sQLiteTransactionType = Transactor.SQLiteTransactionType.DEFERRED;
                } else {
                    sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
                }
                if (!z11) {
                    this.L$0 = transactor4;
                    this.L$1 = sQLiteTransactionType;
                    this.label = 1;
                    Object objInTransaction2 = transactor4.inTransaction(this);
                    if (objInTransaction2 != objM143544l) {
                        Transactor.SQLiteTransactionType sQLiteTransactionType3 = sQLiteTransactionType;
                        transactor2 = transactor4;
                        obj = objInTransaction2;
                        sQLiteTransactionType2 = sQLiteTransactionType3;
                    }
                } else {
                    transactor = transactor4;
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(null, this.$block$inlined);
                    this.L$0 = transactor;
                    this.L$1 = null;
                    this.label = 3;
                    obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass12, this);
                    if (obj != objM143544l) {
                    }
                }
            } else {
                InterfaceC39210l interfaceC39210l = this.$block$inlined;
                this.label = 5;
                C35639c0.m144234e(6);
                Object objInvoke = interfaceC39210l.invoke(this);
                C35639c0.m144234e(7);
                if (objInvoke != objM143544l) {
                    return objInvoke;
                }
            }
            return objM143544l;
        }
        if (!((Boolean) obj).booleanValue()) {
            InvalidationTracker invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
            this.L$0 = transactor2;
            this.L$1 = sQLiteTransactionType2;
            this.label = 2;
        }
        Transactor transactor32 = transactor2;
        sQLiteTransactionType = sQLiteTransactionType2;
        transactor = transactor32;
        AnonymousClass1 anonymousClass122 = new AnonymousClass1(null, this.$block$inlined);
        this.L$0 = transactor;
        this.L$1 = null;
        this.label = 3;
        obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass122, this);
        if (obj != objM143544l) {
        }
        return objM143544l;
    }
}
