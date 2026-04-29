package androidx.room.driver;

import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.coroutines.ConnectionPool;
import androidx.room.coroutines.RawConnectionAccessor;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import h50.C33543a;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import n50.C37877a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSupportSQLiteConnectionPool.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportSQLiteConnectionPool.android.kt\nandroidx/room/driver/SupportSQLitePooledConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class SupportSQLitePooledConnection implements Transactor, RawConnectionAccessor {

    @Nullable
    private Transactor.SQLiteTransactionType currentTransactionType;

    @NotNull
    private final SupportSQLiteConnection delegate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class SupportSQLiteTransactor<T> implements TransactionScope<T>, RawConnectionAccessor {
        public SupportSQLiteTransactor() {
        }

        @Override // androidx.room.coroutines.RawConnectionAccessor
        @NotNull
        public SQLiteConnection getRawConnection() {
            return SupportSQLitePooledConnection.this.getRawConnection();
        }

        @Override // androidx.room.TransactionScope
        @Nullable
        public Object rollback(T t11, @NotNull InterfaceC35446e<?> interfaceC35446e) throws ConnectionPool.RollbackException {
            throw new ConnectionPool.RollbackException(t11);
        }

        @Override // androidx.room.PooledConnection
        @Nullable
        public <R> Object usePrepared(@NotNull String str, @NotNull InterfaceC39210l<? super SQLiteStatement, ? extends R> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
            return SupportSQLitePooledConnection.this.usePrepared(str, interfaceC39210l, interfaceC35446e);
        }

        @Override // androidx.room.TransactionScope
        @Nullable
        public <R> Object withNestedTransaction(@NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
            SupportSQLitePooledConnection supportSQLitePooledConnection = SupportSQLitePooledConnection.this;
            Transactor.SQLiteTransactionType sQLiteTransactionType = supportSQLitePooledConnection.currentTransactionType;
            if (sQLiteTransactionType != null) {
                return supportSQLitePooledConnection.transaction(sQLiteTransactionType, interfaceC39214p, interfaceC35446e);
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.driver.SupportSQLitePooledConnection", m135786f = "SupportSQLiteConnectionPool.android.kt", m135787i = {0, 0}, m135788l = {83}, m135789m = "transaction", m135790n = {"this", "db"}, m135791s = {"L$0", "L$1"})
    /* renamed from: androidx.room.driver.SupportSQLitePooledConnection$transaction$1 */
    public static final class C19841<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19841(InterfaceC35446e<? super C19841> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SupportSQLitePooledConnection.this.transaction(null, null, this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Transactor.SQLiteTransactionType.values().length];
            try {
                iArr[Transactor.SQLiteTransactionType.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Transactor.SQLiteTransactionType.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Transactor.SQLiteTransactionType.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SupportSQLitePooledConnection(@NotNull SupportSQLiteConnection delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.room.Transactor$SQLiteTransactionType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.sqlite.db.SupportSQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [q50.p, q50.p<? super androidx.room.TransactionScope<R>, ? super kotlin.coroutines.e<? super R>, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.room.driver.SupportSQLitePooledConnection] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <R> Object transaction(Transactor.SQLiteTransactionType sQLiteTransactionType, InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        C19841 c19841;
        ConnectionPool.RollbackException e11;
        SupportSQLiteDatabase supportSQLiteDatabase;
        SupportSQLitePooledConnection supportSQLitePooledConnection;
        if (interfaceC35446e instanceof C19841) {
            c19841 = (C19841) interfaceC35446e;
            int i11 = c19841.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19841.label = i11 - Integer.MIN_VALUE;
            } else {
                c19841 = new C19841(interfaceC35446e);
            }
        }
        Object obj = c19841.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19841.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                SupportSQLiteDatabase db2 = this.delegate.getDb();
                if (!db2.inTransaction()) {
                    this.currentTransactionType = sQLiteTransactionType;
                }
                int i13 = WhenMappings.$EnumSwitchMapping$0[sQLiteTransactionType.ordinal()];
                if (i13 == 1) {
                    db2.beginTransactionReadOnly();
                } else if (i13 == 2) {
                    db2.beginTransactionNonExclusive();
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    db2.beginTransaction();
                }
                try {
                    SupportSQLiteTransactor supportSQLiteTransactor = new SupportSQLiteTransactor();
                    c19841.L$0 = this;
                    c19841.L$1 = db2;
                    c19841.label = 1;
                    Object objInvoke = interfaceC39214p.invoke(supportSQLiteTransactor, c19841);
                    if (objInvoke == objM143544l) {
                        return objM143544l;
                    }
                    obj = objInvoke;
                    supportSQLiteDatabase = db2;
                    supportSQLitePooledConnection = this;
                } catch (ConnectionPool.RollbackException e12) {
                    e11 = e12;
                    supportSQLiteDatabase = db2;
                    supportSQLitePooledConnection = this;
                    Object result = e11.getResult();
                    supportSQLiteDatabase.endTransaction();
                    if (!supportSQLiteDatabase.inTransaction()) {
                    }
                    return result;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteTransactionType = db2;
                    interfaceC39214p = (InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object>) this;
                    sQLiteTransactionType.endTransaction();
                    if (!sQLiteTransactionType.inTransaction()) {
                        interfaceC39214p.currentTransactionType = null;
                    }
                    throw th;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                supportSQLiteDatabase = (SupportSQLiteDatabase) c19841.L$1;
                supportSQLitePooledConnection = (SupportSQLitePooledConnection) c19841.L$0;
                try {
                    C35328a1.m140697n(obj);
                } catch (ConnectionPool.RollbackException e13) {
                    e11 = e13;
                    Object result2 = e11.getResult();
                    supportSQLiteDatabase.endTransaction();
                    if (!supportSQLiteDatabase.inTransaction()) {
                        supportSQLitePooledConnection.currentTransactionType = null;
                    }
                    return result2;
                }
            }
            supportSQLiteDatabase.setTransactionSuccessful();
            supportSQLiteDatabase.endTransaction();
            if (!supportSQLiteDatabase.inTransaction()) {
                supportSQLitePooledConnection.currentTransactionType = null;
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @NotNull
    public final SupportSQLiteConnection getDelegate() {
        return this.delegate;
    }

    @Override // androidx.room.coroutines.RawConnectionAccessor
    @NotNull
    public SQLiteConnection getRawConnection() {
        return this.delegate;
    }

    @Override // androidx.room.Transactor
    @Nullable
    public Object inTransaction(@NotNull InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return C33543a.m135777a(this.delegate.getDb().inTransaction());
    }

    @Override // androidx.room.PooledConnection
    @Nullable
    public <R> Object usePrepared(@NotNull String str, @NotNull InterfaceC39210l<? super SQLiteStatement, ? extends R> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        SupportSQLiteStatement supportSQLiteStatementPrepare = this.delegate.prepare(str);
        try {
            R rInvoke = interfaceC39210l.invoke(supportSQLiteStatementPrepare);
            C37877a.m155862c(supportSQLiteStatementPrepare, null);
            return rInvoke;
        } finally {
        }
    }

    @Override // androidx.room.Transactor
    @Nullable
    public <R> Object withTransaction(@NotNull Transactor.SQLiteTransactionType sQLiteTransactionType, @NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return transaction(sQLiteTransactionType, interfaceC39214p, interfaceC35446e);
    }
}
