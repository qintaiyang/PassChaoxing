package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38217j extends C38204i1 {

    @NotNull
    public static final a Companion = new a(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;

    @NotNull
    private static final Condition condition;

    @Nullable
    private static C38217j head;

    @NotNull
    private static final ReentrantLock lock;
    private boolean inQueue;

    @Nullable
    private C38217j next;
    private long timeoutAt;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n1#2:332\n*E\n"})
    /* renamed from: okio.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: d */
        public final boolean m157610d(C38217j c38217j) {
            ReentrantLock reentrantLockM157612f = C38217j.Companion.m157612f();
            reentrantLockM157612f.lock();
            try {
                if (!c38217j.inQueue) {
                    return false;
                }
                c38217j.inQueue = false;
                for (C38217j c38217j2 = C38217j.head; c38217j2 != null; c38217j2 = c38217j2.next) {
                    if (c38217j2.next == c38217j) {
                        c38217j2.next = c38217j.next;
                        c38217j.next = null;
                        return false;
                    }
                }
                reentrantLockM157612f.unlock();
                return true;
            } finally {
                reentrantLockM157612f.unlock();
            }
        }

        /* renamed from: g */
        public final void m157613g(C38217j c38217j, long j11, boolean z11) {
            ReentrantLock reentrantLockM157612f = C38217j.Companion.m157612f();
            reentrantLockM157612f.lock();
            try {
                if (c38217j.inQueue) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                c38217j.inQueue = true;
                if (C38217j.head == null) {
                    C38217j.head = new C38217j();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j11 != 0 && z11) {
                    c38217j.timeoutAt = Math.min(j11, c38217j.deadlineNanoTime() - jNanoTime) + jNanoTime;
                } else if (j11 != 0) {
                    c38217j.timeoutAt = j11 + jNanoTime;
                } else {
                    if (!z11) {
                        throw new AssertionError();
                    }
                    c38217j.timeoutAt = c38217j.deadlineNanoTime();
                }
                long jM157606a = c38217j.m157606a(jNanoTime);
                C38217j c38217j2 = C38217j.head;
                C35645f0.m144273m(c38217j2);
                while (c38217j2.next != null) {
                    C38217j c38217j3 = c38217j2.next;
                    C35645f0.m144273m(c38217j3);
                    if (jM157606a < c38217j3.m157606a(jNanoTime)) {
                        break;
                    }
                    c38217j2 = c38217j2.next;
                    C35645f0.m144273m(c38217j2);
                }
                c38217j.next = c38217j2.next;
                c38217j2.next = c38217j;
                if (c38217j2 == C38217j.head) {
                    C38217j.Companion.m157611e().signal();
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                reentrantLockM157612f.unlock();
            } catch (Throwable th2) {
                reentrantLockM157612f.unlock();
                throw th2;
            }
        }

        @Nullable
        /* renamed from: c */
        public final C38217j m157609c() throws InterruptedException {
            C38217j c38217j = C38217j.head;
            C35645f0.m144273m(c38217j);
            C38217j c38217j2 = c38217j.next;
            if (c38217j2 != null) {
                long jM157606a = c38217j2.m157606a(System.nanoTime());
                if (jM157606a <= 0) {
                    C38217j c38217j3 = C38217j.head;
                    C35645f0.m144273m(c38217j3);
                    c38217j3.next = c38217j2.next;
                    c38217j2.next = null;
                    return c38217j2;
                }
                m157611e().await(jM157606a, TimeUnit.NANOSECONDS);
                return null;
            }
            long jNanoTime = System.nanoTime();
            m157611e().await(C38217j.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
            C38217j c38217j4 = C38217j.head;
            C35645f0.m144273m(c38217j4);
            if (c38217j4.next == null && System.nanoTime() - jNanoTime >= C38217j.IDLE_TIMEOUT_NANOS) {
                return C38217j.head;
            }
            return null;
        }

        @NotNull
        /* renamed from: e */
        public final Condition m157611e() {
            return C38217j.condition;
        }

        @NotNull
        /* renamed from: f */
        public final ReentrantLock m157612f() {
            return C38217j.lock;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.j$b */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLockM157612f;
            C38217j c38217jM157609c;
            while (true) {
                try {
                    a aVar = C38217j.Companion;
                    reentrantLockM157612f = aVar.m157612f();
                    reentrantLockM157612f.lock();
                    try {
                        c38217jM157609c = aVar.m157609c();
                    } finally {
                        reentrantLockM157612f.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (c38217jM157609c == C38217j.head) {
                    C38217j.head = null;
                    return;
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                reentrantLockM157612f.unlock();
                if (c38217jM157609c != null) {
                    c38217jM157609c.timedOut();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,331:1\n146#2,11:332\n146#2,11:343\n146#2,11:354\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n*L\n102#1:332,11\n108#1:343,11\n112#1:354,11\n*E\n"})
    /* renamed from: okio.j$c */
    public static final class c implements InterfaceC38192e1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC38192e1 f141057b;

        public c(InterfaceC38192e1 interfaceC38192e1) {
            this.f141057b = interfaceC38192e1;
        }

        @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C38217j c38217j = C38217j.this;
            InterfaceC38192e1 interfaceC38192e1 = this.f141057b;
            c38217j.enter();
            try {
                interfaceC38192e1.close();
                C35487h2 c35487h2 = C35487h2.f133515a;
                if (c38217j.exit()) {
                    throw c38217j.access$newTimeoutException(null);
                }
            } catch (IOException e11) {
                if (!c38217j.exit()) {
                    throw e11;
                }
                throw c38217j.access$newTimeoutException(e11);
            } finally {
                c38217j.exit();
            }
        }

        @Override // okio.InterfaceC38192e1, java.io.Flushable
        public void flush() throws IOException {
            C38217j c38217j = C38217j.this;
            InterfaceC38192e1 interfaceC38192e1 = this.f141057b;
            c38217j.enter();
            try {
                interfaceC38192e1.flush();
                C35487h2 c35487h2 = C35487h2.f133515a;
                if (c38217j.exit()) {
                    throw c38217j.access$newTimeoutException(null);
                }
            } catch (IOException e11) {
                if (!c38217j.exit()) {
                    throw e11;
                }
                throw c38217j.access$newTimeoutException(e11);
            } finally {
                c38217j.exit();
            }
        }

        @Override // okio.InterfaceC38192e1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C38217j timeout() {
            return C38217j.this;
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.sink(" + this.f141057b + ')';
        }

        @Override // okio.InterfaceC38192e1
        public void write(@NotNull C38223l source, long j11) throws IOException {
            C35645f0.m144276p(source, "source");
            C38202i.m157313e(source.size(), 0L, j11);
            while (true) {
                long j12 = 0;
                if (j11 <= 0) {
                    return;
                }
                C38186c1 c38186c1 = source.f141074a;
                C35645f0.m144273m(c38186c1);
                while (true) {
                    if (j12 >= 65536) {
                        break;
                    }
                    j12 += c38186c1.f140979c - c38186c1.f140978b;
                    if (j12 >= j11) {
                        j12 = j11;
                        break;
                    } else {
                        c38186c1 = c38186c1.f140982f;
                        C35645f0.m144273m(c38186c1);
                    }
                }
                C38217j c38217j = C38217j.this;
                InterfaceC38192e1 interfaceC38192e1 = this.f141057b;
                c38217j.enter();
                try {
                    try {
                        interfaceC38192e1.write(source, j12);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        if (c38217j.exit()) {
                            throw c38217j.access$newTimeoutException(null);
                        }
                        j11 -= j12;
                    } catch (IOException e11) {
                        if (!c38217j.exit()) {
                            throw e11;
                        }
                        throw c38217j.access$newTimeoutException(e11);
                    }
                } catch (Throwable th2) {
                    c38217j.exit();
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,331:1\n146#2,11:332\n146#2,11:343\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n*L\n128#1:332,11\n132#1:343,11\n*E\n"})
    /* renamed from: okio.j$d */
    public static final class d implements InterfaceC38198g1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC38198g1 f141059b;

        public d(InterfaceC38198g1 interfaceC38198g1) {
            this.f141059b = interfaceC38198g1;
        }

        @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C38217j c38217j = C38217j.this;
            InterfaceC38198g1 interfaceC38198g1 = this.f141059b;
            c38217j.enter();
            try {
                interfaceC38198g1.close();
                C35487h2 c35487h2 = C35487h2.f133515a;
                if (c38217j.exit()) {
                    throw c38217j.access$newTimeoutException(null);
                }
            } catch (IOException e11) {
                if (!c38217j.exit()) {
                    throw e11;
                }
                throw c38217j.access$newTimeoutException(e11);
            } finally {
                c38217j.exit();
            }
        }

        @Override // okio.InterfaceC38198g1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C38217j timeout() {
            return C38217j.this;
        }

        @Override // okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) throws IOException {
            C35645f0.m144276p(sink, "sink");
            C38217j c38217j = C38217j.this;
            InterfaceC38198g1 interfaceC38198g1 = this.f141059b;
            c38217j.enter();
            try {
                long j12 = interfaceC38198g1.read(sink, j11);
                if (c38217j.exit()) {
                    throw c38217j.access$newTimeoutException(null);
                }
                return j12;
            } catch (IOException e11) {
                if (c38217j.exit()) {
                    throw c38217j.access$newTimeoutException(e11);
                }
                throw e11;
            } finally {
                c38217j.exit();
            }
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.source(" + this.f141059b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        C35645f0.m144275o(conditionNewCondition, "newCondition(...)");
        condition = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: a */
    public final long m157606a(long j11) {
        return this.timeoutAt - j11;
    }

    public final boolean exit() {
        return Companion.m157610d(this);
    }

    @NotNull
    public IOException newTimeoutException(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @NotNull
    public final InterfaceC38192e1 sink(@NotNull InterfaceC38192e1 sink) {
        C35645f0.m144276p(sink, "sink");
        return new c(sink);
    }

    @NotNull
    public final InterfaceC38198g1 source(@NotNull InterfaceC38198g1 source) {
        C35645f0.m144276p(source, "source");
        return new d(source);
    }

    public final <T> T withTimeout(@NotNull InterfaceC39199a<? extends T> block) throws IOException {
        C35645f0.m144276p(block, "block");
        enter();
        try {
            try {
                T tInvoke = block.invoke();
                C35639c0.m144233d(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                C35639c0.m144232c(1);
                return tInvoke;
            } catch (IOException e11) {
                if (exit()) {
                    throw access$newTimeoutException(e11);
                }
                throw e11;
            }
        } catch (Throwable th2) {
            C35639c0.m144233d(1);
            exit();
            C35639c0.m144232c(1);
            throw th2;
        }
    }

    @InterfaceC36762y0
    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException iOException) {
        return newTimeoutException(iOException);
    }

    public final void enter() {
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            Companion.m157613g(this, jTimeoutNanos, zHasDeadline);
        }
    }

    public void timedOut() {
    }
}
