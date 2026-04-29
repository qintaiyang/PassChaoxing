package androidx.room.coroutines;

import androidx.collection.CircularArray;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import h50.InterfaceC33546d;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.InterfaceC37215b;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/Pool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,556:1\n1#2:557\n28#3,5:558\n28#3,5:563\n28#3,3:568\n32#3:573\n28#3,3:574\n32#3:580\n13402#4,2:571\n13467#4,3:577\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/Pool\n*L\n233#1:558,5\n259#1:563,5\n264#1:568,3\n264#1:573\n272#1:574,3\n272#1:580\n266#1:571,2\n285#1:577,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class Pool {

    @NotNull
    private final CircularArray<ConnectionWithLock> availableConnections;
    private final int capacity;

    @NotNull
    private final InterfaceC39199a<SQLiteConnection> connectionFactory;

    @NotNull
    private final InterfaceC37215b connectionPermits;

    @NotNull
    private final ConnectionWithLock[] connections;
    private boolean isClosed;

    @NotNull
    private final ReentrantLock lock;
    private int size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.coroutines.Pool", m135786f = "ConnectionPoolImpl.kt", m135787i = {0}, m135788l = {231}, m135789m = "acquire", m135790n = {"this"}, m135791s = {"L$0"})
    /* renamed from: androidx.room.coroutines.Pool$acquire$1 */
    public static final class C19711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19711(InterfaceC35446e<? super C19711> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Pool.this.acquire(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Pool(int i11, @NotNull InterfaceC39199a<? extends SQLiteConnection> connectionFactory) {
        C35645f0.m144276p(connectionFactory, "connectionFactory");
        this.capacity = i11;
        this.connectionFactory = connectionFactory;
        this.lock = new ReentrantLock();
        this.connections = new ConnectionWithLock[i11];
        this.connectionPermits = SemaphoreKt.m153134b(i11, 0, 2, null);
        this.availableConnections = new CircularArray<>(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void tryOpenNewConnectionLocked() {
        if (this.size >= this.capacity) {
            return;
        }
        ConnectionWithLock connectionWithLock = new ConnectionWithLock(this.connectionFactory.invoke(), null, 2, 0 == true ? 1 : 0);
        ConnectionWithLock[] connectionWithLockArr = this.connections;
        int i11 = this.size;
        this.size = i11 + 1;
        connectionWithLockArr[i11] = connectionWithLock;
        this.availableConnections.addLast(connectionWithLock);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object acquire(@NotNull InterfaceC35446e<? super ConnectionWithLock> interfaceC35446e) throws Throwable {
        C19711 c19711;
        Pool pool;
        if (interfaceC35446e instanceof C19711) {
            c19711 = (C19711) interfaceC35446e;
            int i11 = c19711.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19711.label = i11 - Integer.MIN_VALUE;
            } else {
                c19711 = new C19711(interfaceC35446e);
            }
        }
        Object obj = c19711.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19711.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC37215b interfaceC37215b = this.connectionPermits;
            c19711.L$0 = this;
            c19711.label = 1;
            if (interfaceC37215b.mo153123c(c19711) == objM143544l) {
                return objM143544l;
            }
            pool = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pool = (Pool) c19711.L$0;
            C35328a1.m140697n(obj);
        }
        try {
            ReentrantLock reentrantLock = pool.lock;
            reentrantLock.lock();
            try {
                if (pool.isClosed) {
                    SQLite.throwSQLiteException(21, "Connection pool is closed");
                    throw new KotlinNothingValueException();
                }
                if (pool.availableConnections.isEmpty()) {
                    pool.tryOpenNewConnectionLocked();
                }
                ConnectionWithLock connectionWithLockPopFirst = pool.availableConnections.popFirst();
                reentrantLock.unlock();
                return connectionWithLockPopFirst;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            pool.connectionPermits.release();
            throw th3;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:47|28|(1:(1:38)(2:34|(1:36)))(1:30)|37|19|45|20|(1:22)(10:23|24|47|28|(0)(0)|37|19|45|20|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        r12 = r12;
        r11 = r11;
        r2 = r0;
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[Catch: all -> 0x007b, TryCatch #2 {all -> 0x007b, blocks: (B:28:0x0073, B:30:0x0077, B:34:0x007f, B:38:0x0086), top: B:47:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0062 -> B:24:0x0064). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: acquireWithTimeout-KLykuaI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m170251acquireWithTimeoutKLykuaI(long j11, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a, @NotNull InterfaceC35446e<? super ConnectionWithLock> interfaceC35446e) throws Throwable {
        Pool$acquireWithTimeout$1 pool$acquireWithTimeout$1;
        Pool pool;
        Ref.ObjectRef objectRef;
        Pool$acquireWithTimeout$1 pool$acquireWithTimeout$12;
        Throwable th2;
        Pool$acquireWithTimeout$2 pool$acquireWithTimeout$2;
        if (interfaceC35446e instanceof Pool$acquireWithTimeout$1) {
            pool$acquireWithTimeout$1 = (Pool$acquireWithTimeout$1) interfaceC35446e;
            int i11 = pool$acquireWithTimeout$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pool$acquireWithTimeout$1.label = i11 - Integer.MIN_VALUE;
            } else {
                pool$acquireWithTimeout$1 = new Pool$acquireWithTimeout$1(this, interfaceC35446e);
            }
        }
        Object obj = pool$acquireWithTimeout$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = pool$acquireWithTimeout$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            pool = this;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            pool$acquireWithTimeout$2 = new Pool$acquireWithTimeout$2(objectRef2, pool, null);
            pool$acquireWithTimeout$1.L$0 = pool;
            pool$acquireWithTimeout$1.L$1 = interfaceC39199a;
            pool$acquireWithTimeout$1.L$2 = objectRef2;
            pool$acquireWithTimeout$1.J$0 = j11;
            pool$acquireWithTimeout$1.label = 1;
            if (TimeoutKt.m151081d(j11, pool$acquireWithTimeout$2, pool$acquireWithTimeout$1) == objM143544l) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = pool$acquireWithTimeout$1.J$0;
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) pool$acquireWithTimeout$1.L$2;
            InterfaceC39199a<C35487h2> interfaceC39199a2 = (InterfaceC39199a) pool$acquireWithTimeout$1.L$1;
            pool = (Pool) pool$acquireWithTimeout$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th3) {
                objectRef = objectRef3;
                interfaceC39199a = interfaceC39199a2;
                pool$acquireWithTimeout$12 = pool$acquireWithTimeout$1;
                th2 = th3;
            }
            objectRef = objectRef3;
            interfaceC39199a = interfaceC39199a2;
            pool$acquireWithTimeout$12 = pool$acquireWithTimeout$1;
            th2 = null;
            try {
                if (th2 instanceof TimeoutCancellationException) {
                    interfaceC39199a.invoke();
                } else {
                    if (th2 != null) {
                        throw th2;
                    }
                    T t11 = objectRef.element;
                    if (t11 != 0) {
                        return t11;
                    }
                }
                pool$acquireWithTimeout$1 = pool$acquireWithTimeout$12;
                Ref.ObjectRef objectRef22 = new Ref.ObjectRef();
                pool$acquireWithTimeout$2 = new Pool$acquireWithTimeout$2(objectRef22, pool, null);
                pool$acquireWithTimeout$1.L$0 = pool;
                pool$acquireWithTimeout$1.L$1 = interfaceC39199a;
                pool$acquireWithTimeout$1.L$2 = objectRef22;
                pool$acquireWithTimeout$1.J$0 = j11;
                pool$acquireWithTimeout$1.label = 1;
                if (TimeoutKt.m151081d(j11, pool$acquireWithTimeout$2, pool$acquireWithTimeout$1) == objM143544l) {
                    return objM143544l;
                }
                interfaceC39199a2 = interfaceC39199a;
                objectRef3 = objectRef22;
                objectRef = objectRef3;
                interfaceC39199a = interfaceC39199a2;
                pool$acquireWithTimeout$12 = pool$acquireWithTimeout$1;
                th2 = null;
                if (th2 instanceof TimeoutCancellationException) {
                }
                pool$acquireWithTimeout$1 = pool$acquireWithTimeout$12;
                Ref.ObjectRef objectRef222 = new Ref.ObjectRef();
                pool$acquireWithTimeout$2 = new Pool$acquireWithTimeout$2(objectRef222, pool, null);
                pool$acquireWithTimeout$1.L$0 = pool;
                pool$acquireWithTimeout$1.L$1 = interfaceC39199a;
                pool$acquireWithTimeout$1.L$2 = objectRef222;
                pool$acquireWithTimeout$1.J$0 = j11;
                pool$acquireWithTimeout$1.label = 1;
                if (TimeoutKt.m151081d(j11, pool$acquireWithTimeout$2, pool$acquireWithTimeout$1) == objM143544l) {
                }
            } catch (Throwable th4) {
                ConnectionWithLock connectionWithLock = (ConnectionWithLock) objectRef.element;
                if (connectionWithLock != null) {
                    pool.recycle(connectionWithLock);
                }
                throw th4;
            }
        }
    }

    public final void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.isClosed = true;
            for (ConnectionWithLock connectionWithLock : this.connections) {
                if (connectionWithLock != null) {
                    connectionWithLock.close();
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void dump(@NotNull StringBuilder builder) {
        C35645f0.m144276p(builder, "builder");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            List listM142515j = C35378g0.m142515j();
            int size = this.availableConnections.size();
            for (int i11 = 0; i11 < size; i11++) {
                listM142515j.add(this.availableConnections.get(i11));
            }
            List listM142507b = C35378g0.m142507b(listM142515j);
            builder.append('\t' + super.toString() + " (");
            builder.append("capacity=" + this.capacity + ", ");
            builder.append("permits=" + this.connectionPermits.mo153122b() + ", ");
            builder.append("queue=(size=" + listM142507b.size() + ")[" + C35411r0.m143370r3(listM142507b, null, null, null, 0, null, null, 63, null) + "], ");
            builder.append(")");
            builder.append('\n');
            ConnectionWithLock[] connectionWithLockArr = this.connections;
            int length = connectionWithLockArr.length;
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                ConnectionWithLock connectionWithLock = connectionWithLockArr[i13];
                i12++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i12);
                sb2.append("] - ");
                sb2.append(connectionWithLock != null ? connectionWithLock.toString() : null);
                builder.append(sb2.toString());
                builder.append('\n');
                if (connectionWithLock != null) {
                    connectionWithLock.dump(builder);
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int getCapacity() {
        return this.capacity;
    }

    @NotNull
    public final InterfaceC39199a<SQLiteConnection> getConnectionFactory() {
        return this.connectionFactory;
    }

    public final void recycle(@NotNull ConnectionWithLock connection) {
        C35645f0.m144276p(connection, "connection");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.availableConnections.addLast(connection);
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            this.connectionPermits.release();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
