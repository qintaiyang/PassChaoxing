package androidx.room.coroutines;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.coroutines.ConnectionPool;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.driver.AndroidSQLiteConnection;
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
@InterfaceC35673t0({"SMAP\nAndroidSQLiteDriverConnectionPool.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSQLiteDriverConnectionPool.android.kt\nandroidx/room/coroutines/AndroidSQLiteDriverPooledConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1#2:126\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class AndroidSQLiteDriverPooledConnection implements Transactor, RawConnectionAccessor {

    @Nullable
    private Transactor.SQLiteTransactionType currentTransactionType;

    @NotNull
    private final AndroidSQLiteConnection delegate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class AndroidSQLiteDriverTransactor<T> implements TransactionScope<T>, RawConnectionAccessor {
        public AndroidSQLiteDriverTransactor() {
        }

        @Override // androidx.room.coroutines.RawConnectionAccessor
        @NotNull
        public SQLiteConnection getRawConnection() {
            return AndroidSQLiteDriverPooledConnection.this.getRawConnection();
        }

        @Override // androidx.room.TransactionScope
        @Nullable
        public Object rollback(T t11, @NotNull InterfaceC35446e<?> interfaceC35446e) throws ConnectionPool.RollbackException {
            throw new ConnectionPool.RollbackException(t11);
        }

        @Override // androidx.room.PooledConnection
        @Nullable
        public <R> Object usePrepared(@NotNull String str, @NotNull InterfaceC39210l<? super SQLiteStatement, ? extends R> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
            return AndroidSQLiteDriverPooledConnection.this.usePrepared(str, interfaceC39210l, interfaceC35446e);
        }

        @Override // androidx.room.TransactionScope
        @Nullable
        public <R> Object withNestedTransaction(@NotNull InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
            AndroidSQLiteDriverPooledConnection androidSQLiteDriverPooledConnection = AndroidSQLiteDriverPooledConnection.this;
            Transactor.SQLiteTransactionType sQLiteTransactionType = androidSQLiteDriverPooledConnection.currentTransactionType;
            if (sQLiteTransactionType != null) {
                return androidSQLiteDriverPooledConnection.transaction(sQLiteTransactionType, interfaceC39214p, interfaceC35446e);
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.coroutines.AndroidSQLiteDriverPooledConnection", m135786f = "AndroidSQLiteDriverConnectionPool.android.kt", m135787i = {0, 0}, m135788l = {87}, m135789m = "transaction", m135790n = {"this", "db"}, m135791s = {"L$0", "L$1"})
    /* renamed from: androidx.room.coroutines.AndroidSQLiteDriverPooledConnection$transaction$1 */
    public static final class C19661<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19661(InterfaceC35446e<? super C19661> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSQLiteDriverPooledConnection.this.transaction(null, null, this);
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

    public AndroidSQLiteDriverPooledConnection(@NotNull AndroidSQLiteConnection delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <R> Object transaction(Transactor.SQLiteTransactionType sQLiteTransactionType, InterfaceC39214p<? super TransactionScope<R>, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        C19661 c19661;
        ConnectionPool.RollbackException e11;
        SQLiteDatabase sQLiteDatabase;
        AndroidSQLiteDriverPooledConnection androidSQLiteDriverPooledConnection;
        if (interfaceC35446e instanceof C19661) {
            c19661 = (C19661) interfaceC35446e;
            int i11 = c19661.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19661.label = i11 - Integer.MIN_VALUE;
            } else {
                c19661 = new C19661(interfaceC35446e);
            }
        }
        Object obj = c19661.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19661.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                SQLiteDatabase db2 = this.delegate.getDb();
                if (!db2.inTransaction()) {
                    this.currentTransactionType = sQLiteTransactionType;
                }
                int i13 = WhenMappings.$EnumSwitchMapping$0[sQLiteTransactionType.ordinal()];
                if (i13 == 1 || i13 == 2) {
                    db2.beginTransactionNonExclusive();
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    db2.beginTransaction();
                }
                try {
                    AndroidSQLiteDriverTransactor androidSQLiteDriverTransactor = new AndroidSQLiteDriverTransactor();
                    c19661.L$0 = this;
                    c19661.L$1 = db2;
                    c19661.label = 1;
                    Object objInvoke = interfaceC39214p.invoke(androidSQLiteDriverTransactor, c19661);
                    if (objInvoke == objM143544l) {
                        return objM143544l;
                    }
                    obj = objInvoke;
                    sQLiteDatabase = db2;
                    androidSQLiteDriverPooledConnection = this;
                } catch (ConnectionPool.RollbackException e12) {
                    e11 = e12;
                    sQLiteDatabase = db2;
                    androidSQLiteDriverPooledConnection = this;
                    Object result = e11.getResult();
                    sQLiteDatabase.endTransaction();
                    if (!sQLiteDatabase.inTransaction()) {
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
                sQLiteDatabase = (SQLiteDatabase) c19661.L$1;
                androidSQLiteDriverPooledConnection = (AndroidSQLiteDriverPooledConnection) c19661.L$0;
                try {
                    C35328a1.m140697n(obj);
                } catch (ConnectionPool.RollbackException e13) {
                    e11 = e13;
                    Object result2 = e11.getResult();
                    sQLiteDatabase.endTransaction();
                    if (!sQLiteDatabase.inTransaction()) {
                        androidSQLiteDriverPooledConnection.currentTransactionType = null;
                    }
                    return result2;
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            if (!sQLiteDatabase.inTransaction()) {
                androidSQLiteDriverPooledConnection.currentTransactionType = null;
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @NotNull
    public final AndroidSQLiteConnection getDelegate() {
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
        SQLiteStatement sQLiteStatementPrepare = this.delegate.prepare(str);
        try {
            R rInvoke = interfaceC39210l.invoke(sQLiteStatementPrepare);
            C37877a.m155862c(sQLiteStatementPrepare, null);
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
