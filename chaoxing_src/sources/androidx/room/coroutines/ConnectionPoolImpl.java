package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.Transactor;
import androidx.room.concurrent.ThreadLocal_jvmAndroidKt;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import h50.InterfaceC33546d;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.time.C36723h;
import kotlin.time.C36725j;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import p559ez.C32920e;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionPoolImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,556:1\n1#2:557\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ConnectionPoolImpl implements ConnectionPool {

    @NotNull
    private final AtomicBoolean _isClosed;

    @NotNull
    private final SQLiteDriver driver;

    @NotNull
    private final Pool readers;

    @NotNull
    private final ThreadLocal<PooledConnectionImpl> threadLocal;
    private boolean throwOnTimeout;
    private long timeout;

    @NotNull
    private final Pool writers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.coroutines.ConnectionPoolImpl", m135786f = "ConnectionPoolImpl.kt", m135787i = {2, 2, 2, 2, 2, 2, 3, 3}, m135788l = {116, 120, 138, InterfaceC32369r.f125252x0}, m135789m = "useConnection", m135790n = {"this", C32920e.f126849e, "pool", "connection", "currentContext", "isReadOnly", "pool", "connection"}, m135791s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1"})
    /* renamed from: androidx.room.coroutines.ConnectionPoolImpl$useConnection$1 */
    public static final class C19671<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C19671(InterfaceC35446e<? super C19671> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectionPoolImpl.this.useConnection(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", m135786f = "ConnectionPoolImpl.kt", m135787i = {}, m135788l = {117}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.coroutines.ConnectionPoolImpl$useConnection$2 */
    public static final class C19682<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ PooledConnectionImpl $confinedConnection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C19682(InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, PooledConnectionImpl pooledConnectionImpl, InterfaceC35446e<? super C19682> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$block = interfaceC39214p;
            this.$confinedConnection = pooledConnectionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19682(this.$block, this.$confinedConnection, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C19682) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$block;
            PooledConnectionImpl pooledConnectionImpl = this.$confinedConnection;
            this.label = 1;
            Object objInvoke = interfaceC39214p.invoke(pooledConnectionImpl, this);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            return objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", m135786f = "ConnectionPoolImpl.kt", m135787i = {}, m135788l = {InterfaceC32369r.f125252x0}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.coroutines.ConnectionPoolImpl$useConnection$4 */
    public static final class C19694<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ Ref.ObjectRef<PooledConnectionImpl> $connection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C19694(InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, Ref.ObjectRef<PooledConnectionImpl> objectRef, InterfaceC35446e<? super C19694> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$block = interfaceC39214p;
            this.$connection = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19694(this.$block, this.$connection, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C19694) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$block;
            PooledConnectionImpl pooledConnectionImpl = this.$connection.element;
            this.label = 1;
            Object objInvoke = interfaceC39214p.invoke(pooledConnectionImpl, this);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            return objInvoke;
        }
    }

    public ConnectionPoolImpl(@NotNull final SQLiteDriver driver, @NotNull final String fileName) {
        C35645f0.m144276p(driver, "driver");
        C35645f0.m144276p(fileName, "fileName");
        this.threadLocal = new ThreadLocal<>();
        this._isClosed = new AtomicBoolean(false);
        C36723h.a aVar = C36723h.f136619b;
        this.timeout = C36725j.m150777w(30, DurationUnit.SECONDS);
        this.driver = driver;
        Pool pool = new Pool(1, new InterfaceC39199a() { // from class: androidx.room.coroutines.d
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return driver.open(fileName);
            }
        });
        this.readers = pool;
        this.writers = pool;
    }

    private final InterfaceC35450i createConnectionContext(PooledConnectionImpl pooledConnectionImpl) {
        return new ConnectionElement(pooledConnectionImpl).plus(ThreadLocal_jvmAndroidKt.asContextElement(this.threadLocal, pooledConnectionImpl));
    }

    private final boolean isClosed() {
        return this._isClosed.get();
    }

    private final void onTimeout(boolean z11) {
        String str = z11 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append('\n');
        sb2.append('\n');
        sb2.append("Writer pool:");
        sb2.append('\n');
        this.writers.dump(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.readers.dump(sb2);
        try {
            SQLite.throwSQLiteException(5, sb2.toString());
            throw new KotlinNothingValueException();
        } catch (SQLException e11) {
            if (this.throwOnTimeout) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // androidx.room.coroutines.ConnectionPool, java.lang.AutoCloseable
    public void close() {
        if (this._isClosed.compareAndSet(false, true)) {
            this.readers.close();
            this.writers.close();
        }
    }

    public final boolean getThrowOnTimeout$room_runtime_release() {
        return this.throwOnTimeout;
    }

    /* renamed from: getTimeout-UwyO8pc$room_runtime_release, reason: not valid java name */
    public final long m170249getTimeoutUwyO8pc$room_runtime_release() {
        return this.timeout;
    }

    public final void setThrowOnTimeout$room_runtime_release(boolean z11) {
        this.throwOnTimeout = z11;
    }

    /* renamed from: setTimeout-LRDsOJo$room_runtime_release, reason: not valid java name */
    public final void m170250setTimeoutLRDsOJo$room_runtime_release(long j11) {
        this.timeout = j11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012e A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #3 {all -> 0x0169, blocks: (B:63:0x0113, B:68:0x0123, B:70:0x012e, B:80:0x016e, B:81:0x0176, B:59:0x00ee), top: B:100:0x00ee }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157 A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #2 {all -> 0x0168, blocks: (B:74:0x0151, B:76:0x0157), top: B:98:0x0151 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016e A[Catch: all -> 0x0169, TRY_ENTER, TryCatch #3 {all -> 0x0169, blocks: (B:63:0x0113, B:68:0x0123, B:70:0x012e, B:80:0x016e, B:81:0x0176, B:59:0x00ee), top: B:100:0x00ee }] */
    /* JADX WARN: Type inference failed for: r13v14, types: [T, androidx.room.coroutines.PooledConnectionImpl] */
    @Override // androidx.room.coroutines.ConnectionPool
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object useConnection(final boolean z11, @NotNull InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        C19671 c19671;
        Pool pool;
        Ref.ObjectRef objectRef;
        Pool pool2;
        Throwable th2;
        Ref.ObjectRef objectRef2;
        InterfaceC35450i context;
        Object objM170251acquireWithTimeoutKLykuaI;
        ConnectionPoolImpl connectionPoolImpl;
        InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p2;
        Ref.ObjectRef objectRef3;
        T t11;
        PooledConnectionImpl pooledConnectionImpl;
        if (interfaceC35446e instanceof C19671) {
            c19671 = (C19671) interfaceC35446e;
            int i11 = c19671.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19671.label = i11 - Integer.MIN_VALUE;
            } else {
                c19671 = new C19671(interfaceC35446e);
            }
        }
        Object obj = c19671.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19671.label;
        boolean z12 = true;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            if (isClosed()) {
                SQLite.throwSQLiteException(21, "Connection pool is closed");
                throw new KotlinNothingValueException();
            }
            PooledConnectionImpl connectionWrapper = this.threadLocal.get();
            if (connectionWrapper == null) {
                ConnectionElement connectionElement = (ConnectionElement) c19671.getContext().get(ConnectionElement.Key);
                connectionWrapper = connectionElement != null ? connectionElement.getConnectionWrapper() : null;
            }
            if (connectionWrapper == null) {
                pool = z11 ? this.readers : this.writers;
                objectRef = new Ref.ObjectRef();
                try {
                    context = c19671.getContext();
                    long j11 = this.timeout;
                    InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a() { // from class: androidx.room.coroutines.e
                        @Override // q50.InterfaceC39199a
                        public final Object invoke() {
                            return ConnectionPoolImpl.useConnection$lambda$6(this.f1763a, z11);
                        }
                    };
                    c19671.L$0 = this;
                    c19671.L$1 = interfaceC39214p;
                    c19671.L$2 = pool;
                    c19671.L$3 = objectRef;
                    c19671.L$4 = context;
                    c19671.L$5 = objectRef;
                    c19671.Z$0 = z11;
                    c19671.label = 3;
                    objM170251acquireWithTimeoutKLykuaI = pool.m170251acquireWithTimeoutKLykuaI(j11, interfaceC39199a, c19671);
                    if (objM170251acquireWithTimeoutKLykuaI != objM143544l) {
                        connectionPoolImpl = this;
                        interfaceC39214p2 = interfaceC39214p;
                        objectRef3 = objectRef;
                        ConnectionWithLock connectionWithLockMarkAcquired = ((ConnectionWithLock) objM170251acquireWithTimeoutKLykuaI).markAcquired(context);
                        if (connectionPoolImpl.readers != connectionPoolImpl.writers) {
                        }
                        z12 = false;
                        objectRef3.element = new PooledConnectionImpl(connectionWithLockMarkAcquired, z12);
                        t11 = objectRef.element;
                        if (t11 != 0) {
                        }
                    }
                } catch (Throwable th3) {
                    pool2 = pool;
                    th2 = th3;
                    objectRef2 = objectRef;
                }
            } else {
                if (!z11 && connectionWrapper.isReadOnly()) {
                    SQLite.throwSQLiteException(1, "Cannot upgrade connection from reader to writer");
                    throw new KotlinNothingValueException();
                }
                if (c19671.getContext().get(ConnectionElement.Key) == null) {
                    InterfaceC35450i interfaceC35450iCreateConnectionContext = createConnectionContext(connectionWrapper);
                    C19682 c19682 = new C19682(interfaceC39214p, connectionWrapper, null);
                    c19671.label = 1;
                    Object objM152350h = C37017h.m152350h(interfaceC35450iCreateConnectionContext, c19682, c19671);
                    if (objM152350h != objM143544l) {
                        return objM152350h;
                    }
                } else {
                    c19671.label = 2;
                    Object objInvoke = interfaceC39214p.invoke(connectionWrapper, c19671);
                    if (objInvoke != objM143544l) {
                        return objInvoke;
                    }
                }
            }
            return objM143544l;
        }
        if (i12 == 1) {
            C35328a1.m140697n(obj);
            return obj;
        }
        if (i12 == 2) {
            C35328a1.m140697n(obj);
            return obj;
        }
        if (i12 == 3) {
            z11 = c19671.Z$0;
            objectRef3 = (Ref.ObjectRef) c19671.L$5;
            InterfaceC35450i interfaceC35450i = (InterfaceC35450i) c19671.L$4;
            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) c19671.L$3;
            Pool pool3 = (Pool) c19671.L$2;
            interfaceC39214p2 = (InterfaceC39214p) c19671.L$1;
            connectionPoolImpl = (ConnectionPoolImpl) c19671.L$0;
            try {
                C35328a1.m140697n(obj);
                objM170251acquireWithTimeoutKLykuaI = obj;
                pool = pool3;
                context = interfaceC35450i;
                objectRef = objectRef4;
                ConnectionWithLock connectionWithLockMarkAcquired2 = ((ConnectionWithLock) objM170251acquireWithTimeoutKLykuaI).markAcquired(context);
                if (connectionPoolImpl.readers != connectionPoolImpl.writers || !z11) {
                    z12 = false;
                }
                objectRef3.element = new PooledConnectionImpl(connectionWithLockMarkAcquired2, z12);
                t11 = objectRef.element;
                if (t11 != 0) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                InterfaceC35450i interfaceC35450iCreateConnectionContext2 = connectionPoolImpl.createConnectionContext((PooledConnectionImpl) t11);
                C19694 c19694 = new C19694(interfaceC39214p2, objectRef, null);
                c19671.L$0 = pool;
                c19671.L$1 = objectRef;
                c19671.L$2 = null;
                c19671.L$3 = null;
                c19671.L$4 = null;
                c19671.L$5 = null;
                c19671.label = 4;
                Object objM152350h2 = C37017h.m152350h(interfaceC35450iCreateConnectionContext2, c19694, c19671);
                if (objM152350h2 != objM143544l) {
                    pool2 = pool;
                    obj = objM152350h2;
                    objectRef2 = objectRef;
                    pooledConnectionImpl = (PooledConnectionImpl) objectRef2.element;
                    if (pooledConnectionImpl != null) {
                    }
                    return obj;
                }
                return objM143544l;
            } catch (Throwable th4) {
                th2 = th4;
                objectRef2 = objectRef4;
                pool2 = pool3;
            }
        } else {
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) c19671.L$1;
            pool2 = (Pool) c19671.L$0;
            try {
                C35328a1.m140697n(obj);
                try {
                    pooledConnectionImpl = (PooledConnectionImpl) objectRef2.element;
                    if (pooledConnectionImpl != null) {
                        pooledConnectionImpl.markRecycled();
                        pooledConnectionImpl.getDelegate().markReleased();
                        pool2.recycle(pooledConnectionImpl.getDelegate());
                    }
                } catch (Throwable unused) {
                }
                return obj;
            } catch (Throwable th5) {
                th2 = th5;
            }
        }
        try {
            throw th2;
        } catch (Throwable th6) {
            try {
                PooledConnectionImpl pooledConnectionImpl2 = (PooledConnectionImpl) objectRef2.element;
                if (pooledConnectionImpl2 != null) {
                    pooledConnectionImpl2.markRecycled();
                    pooledConnectionImpl2.getDelegate().markReleased();
                    pool2.recycle(pooledConnectionImpl2.getDelegate());
                }
            } catch (Throwable th7) {
                C36585s.m149258a(th2, th7);
            }
            throw th6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SQLiteConnection _init_$lambda$4(SQLiteDriver sQLiteDriver, String str) {
        SQLiteConnection sQLiteConnectionOpen = sQLiteDriver.open(str);
        SQLite.execSQL(sQLiteConnectionOpen, "PRAGMA query_only = 1");
        return sQLiteConnectionOpen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 useConnection$lambda$6(ConnectionPoolImpl connectionPoolImpl, boolean z11) {
        connectionPoolImpl.onTimeout(z11);
        return C35487h2.f133515a;
    }

    public ConnectionPoolImpl(@NotNull final SQLiteDriver driver, @NotNull final String fileName, int i11, int i12) {
        C35645f0.m144276p(driver, "driver");
        C35645f0.m144276p(fileName, "fileName");
        this.threadLocal = new ThreadLocal<>();
        this._isClosed = new AtomicBoolean(false);
        C36723h.a aVar = C36723h.f136619b;
        this.timeout = C36725j.m150777w(30, DurationUnit.SECONDS);
        if (i11 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i12 > 0) {
            this.driver = driver;
            this.readers = new Pool(i11, new InterfaceC39199a() { // from class: androidx.room.coroutines.b
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return ConnectionPoolImpl._init_$lambda$4(driver, fileName);
                }
            });
            this.writers = new Pool(i12, new InterfaceC39199a() { // from class: androidx.room.coroutines.c
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return driver.open(fileName);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
