package androidx.room.coroutines;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import kotlinx.coroutines.selects.InterfaceC37201g;
import kotlinx.coroutines.sync.InterfaceC37214a;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionWithLock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,556:1\n1#2:557\n1863#3,2:558\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionWithLock\n*L\n317#1:558,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ConnectionWithLock implements SQLiteConnection, InterfaceC37214a {

    @Nullable
    private InterfaceC35450i acquireCoroutineContext;

    @Nullable
    private Throwable acquireThrowable;

    @NotNull
    private final SQLiteConnection delegate;

    @NotNull
    private final InterfaceC37214a lock;

    public ConnectionWithLock(@NotNull SQLiteConnection delegate, @NotNull InterfaceC37214a lock) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(lock, "lock");
        this.delegate = delegate;
        this.lock = lock;
    }

    @NotNull
    public final ConnectionWithLock markReleased() {
        this.acquireCoroutineContext = null;
        this.acquireThrowable = null;
        return this;
    }

    @Override // androidx.sqlite.SQLiteConnection, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final void dump(@NotNull StringBuilder builder) {
        C35645f0.m144276p(builder, "builder");
        if (this.acquireCoroutineContext == null && this.acquireThrowable == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        InterfaceC35450i interfaceC35450i = this.acquireCoroutineContext;
        if (interfaceC35450i != null) {
            builder.append("\t\tCoroutine: " + interfaceC35450i);
            builder.append('\n');
        }
        Throwable th2 = this.acquireThrowable;
        if (th2 != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it = C35411r0.m143314g2(C36680l0.m150174e4(C36585s.m149266i(th2)), 1).iterator();
            while (it.hasNext()) {
                builder.append("\t\t" + ((String) it.next()));
                builder.append('\n');
            }
        }
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    @NotNull
    public InterfaceC37201g<Object, InterfaceC37214a> getOnLock() {
        return this.lock.getOnLock();
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public boolean holdsLock(@NotNull Object owner) {
        C35645f0.m144276p(owner, "owner");
        return this.lock.holdsLock(owner);
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public boolean isLocked() {
        return this.lock.isLocked();
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    @Nullable
    public Object lock(@Nullable Object obj, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return this.lock.lock(obj, interfaceC35446e);
    }

    @NotNull
    public final ConnectionWithLock markAcquired(@NotNull InterfaceC35450i context) {
        C35645f0.m144276p(context, "context");
        this.acquireCoroutineContext = context;
        this.acquireThrowable = new Throwable();
        return this;
    }

    @Override // androidx.sqlite.SQLiteConnection
    @NotNull
    public SQLiteStatement prepare(@NotNull String sql) {
        C35645f0.m144276p(sql, "sql");
        return this.delegate.prepare(sql);
    }

    @NotNull
    public String toString() {
        return this.delegate.toString();
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public boolean tryLock(@Nullable Object obj) {
        return this.lock.tryLock(obj);
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public void unlock(@Nullable Object obj) {
        this.lock.unlock(obj);
    }

    public /* synthetic */ ConnectionWithLock(SQLiteConnection sQLiteConnection, InterfaceC37214a interfaceC37214a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(sQLiteConnection, (i11 & 2) != 0 ? MutexKt.m153112b(false, 1, null) : interfaceC37214a);
    }
}
