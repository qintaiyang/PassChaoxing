package okio;

import com.chaoxing.aicore.request.CozeBaseRequester;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,257:1\n1#2:258\n268#3,26:259\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe\n*L\n217#1:259,26\n*E\n"})
/* renamed from: okio.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38253z0 {

    /* renamed from: a */
    public final long f141150a;

    /* renamed from: b */
    @NotNull
    public final C38223l f141151b = new C38223l();

    /* renamed from: c */
    public boolean f141152c;

    /* renamed from: d */
    public boolean f141153d;

    /* renamed from: e */
    public boolean f141154e;

    /* renamed from: f */
    @Nullable
    public InterfaceC38192e1 f141155f;

    /* renamed from: g */
    @NotNull
    public final ReentrantLock f141156g;

    /* renamed from: h */
    @NotNull
    public final Condition f141157h;

    /* renamed from: i */
    @NotNull
    public final InterfaceC38192e1 f141158i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC38198g1 f141159j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Pipe.kt\nokio/Pipe\n+ 4 Timeout.kt\nokio/Timeout\n*L\n1#1,257:1\n1#2:258\n217#3:259\n218#3:286\n217#3:287\n218#3:314\n217#3:315\n218#3:342\n268#4,26:260\n268#4,26:288\n268#4,26:316\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n*L\n87#1:259\n87#1:286\n106#1:287\n106#1:314\n124#1:315\n124#1:342\n87#1:260,26\n106#1:288,26\n124#1:316,26\n*E\n"})
    /* renamed from: okio.z0$a */
    public static final class a implements InterfaceC38192e1 {

        /* renamed from: a */
        @NotNull
        public final C38204i1 f141160a = new C38204i1();

        public a() {
        }

        @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLock reentrantLockM157926j = C38253z0.this.m157926j();
            C38253z0 c38253z0 = C38253z0.this;
            reentrantLockM157926j.lock();
            try {
                if (c38253z0.m157928l()) {
                    reentrantLockM157926j.unlock();
                    return;
                }
                InterfaceC38192e1 interfaceC38192e1M157925i = c38253z0.m157925i();
                if (interfaceC38192e1M157925i == null) {
                    if (c38253z0.m157929m() && c38253z0.m157922f().size() > 0) {
                        throw new IOException("source is closed");
                    }
                    c38253z0.m157932p(true);
                    c38253z0.m157924h().signalAll();
                    interfaceC38192e1M157925i = null;
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                reentrantLockM157926j.unlock();
                if (interfaceC38192e1M157925i != null) {
                    C38253z0 c38253z02 = C38253z0.this;
                    C38204i1 c38204i1Timeout = interfaceC38192e1M157925i.timeout();
                    C38204i1 c38204i1Timeout2 = c38253z02.m157934r().timeout();
                    long jTimeoutNanos = c38204i1Timeout.timeoutNanos();
                    long jM157334a = C38204i1.Companion.m157334a(c38204i1Timeout2.timeoutNanos(), c38204i1Timeout.timeoutNanos());
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    c38204i1Timeout.timeout(jM157334a, timeUnit);
                    if (!c38204i1Timeout.hasDeadline()) {
                        if (c38204i1Timeout2.hasDeadline()) {
                            c38204i1Timeout.deadlineNanoTime(c38204i1Timeout2.deadlineNanoTime());
                        }
                        try {
                            interfaceC38192e1M157925i.close();
                            c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                            if (c38204i1Timeout2.hasDeadline()) {
                                c38204i1Timeout.clearDeadline();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                            if (c38204i1Timeout2.hasDeadline()) {
                                c38204i1Timeout.clearDeadline();
                            }
                            throw th2;
                        }
                    }
                    long jDeadlineNanoTime = c38204i1Timeout.deadlineNanoTime();
                    if (c38204i1Timeout2.hasDeadline()) {
                        c38204i1Timeout.deadlineNanoTime(Math.min(c38204i1Timeout.deadlineNanoTime(), c38204i1Timeout2.deadlineNanoTime()));
                    }
                    try {
                        interfaceC38192e1M157925i.close();
                        c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                        if (c38204i1Timeout2.hasDeadline()) {
                            c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                    } catch (Throwable th3) {
                        c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                        if (c38204i1Timeout2.hasDeadline()) {
                            c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                reentrantLockM157926j.unlock();
                throw th4;
            }
        }

        @Override // okio.InterfaceC38192e1, java.io.Flushable
        public void flush() {
            ReentrantLock reentrantLockM157926j = C38253z0.this.m157926j();
            C38253z0 c38253z0 = C38253z0.this;
            reentrantLockM157926j.lock();
            try {
                if (c38253z0.m157928l()) {
                    throw new IllegalStateException("closed");
                }
                if (c38253z0.m157923g()) {
                    throw new IOException(CozeBaseRequester.f17205p);
                }
                InterfaceC38192e1 interfaceC38192e1M157925i = c38253z0.m157925i();
                if (interfaceC38192e1M157925i == null) {
                    if (c38253z0.m157929m() && c38253z0.m157922f().size() > 0) {
                        throw new IOException("source is closed");
                    }
                    interfaceC38192e1M157925i = null;
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                reentrantLockM157926j.unlock();
                if (interfaceC38192e1M157925i != null) {
                    C38253z0 c38253z02 = C38253z0.this;
                    C38204i1 c38204i1Timeout = interfaceC38192e1M157925i.timeout();
                    C38204i1 c38204i1Timeout2 = c38253z02.m157934r().timeout();
                    long jTimeoutNanos = c38204i1Timeout.timeoutNanos();
                    long jM157334a = C38204i1.Companion.m157334a(c38204i1Timeout2.timeoutNanos(), c38204i1Timeout.timeoutNanos());
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    c38204i1Timeout.timeout(jM157334a, timeUnit);
                    if (!c38204i1Timeout.hasDeadline()) {
                        if (c38204i1Timeout2.hasDeadline()) {
                            c38204i1Timeout.deadlineNanoTime(c38204i1Timeout2.deadlineNanoTime());
                        }
                        try {
                            interfaceC38192e1M157925i.flush();
                            c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                            if (c38204i1Timeout2.hasDeadline()) {
                                c38204i1Timeout.clearDeadline();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                            if (c38204i1Timeout2.hasDeadline()) {
                                c38204i1Timeout.clearDeadline();
                            }
                            throw th2;
                        }
                    }
                    long jDeadlineNanoTime = c38204i1Timeout.deadlineNanoTime();
                    if (c38204i1Timeout2.hasDeadline()) {
                        c38204i1Timeout.deadlineNanoTime(Math.min(c38204i1Timeout.deadlineNanoTime(), c38204i1Timeout2.deadlineNanoTime()));
                    }
                    try {
                        interfaceC38192e1M157925i.flush();
                        c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                        if (c38204i1Timeout2.hasDeadline()) {
                            c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                    } catch (Throwable th3) {
                        c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                        if (c38204i1Timeout2.hasDeadline()) {
                            c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                reentrantLockM157926j.unlock();
                throw th4;
            }
        }

        @Override // okio.InterfaceC38192e1
        @NotNull
        public C38204i1 timeout() {
            return this.f141160a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        
            r1 = kotlin.C35487h2.f133515a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
        
            r0.unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        
            if (r2 == null) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            r0 = r12.f141161b;
            r1 = r2.timeout();
            r0 = r0.m157934r().timeout();
            r3 = r1.timeoutNanos();
            r5 = okio.C38204i1.Companion.m157334a(r0.timeoutNanos(), r1.timeoutNanos());
            r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
            r1.timeout(r5, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
        
            if (r1.hasDeadline() == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
        
            r5 = r1.deadlineNanoTime();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
        
            if (r0.hasDeadline() == false) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b7, code lost:
        
            r1.deadlineNanoTime(java.lang.Math.min(r1.deadlineNanoTime(), r0.deadlineNanoTime()));
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
        
            r2.write(r13, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c9, code lost:
        
            r1.timeout(r3, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d0, code lost:
        
            if (r0.hasDeadline() == false) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d2, code lost:
        
            r1.deadlineNanoTime(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d6, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d7, code lost:
        
            r1.timeout(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00e0, code lost:
        
            if (r0.hasDeadline() != false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00e2, code lost:
        
            r1.deadlineNanoTime(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e5, code lost:
        
            throw r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
        
            if (r0.hasDeadline() == false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ec, code lost:
        
            r1.deadlineNanoTime(r0.deadlineNanoTime());
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00f3, code lost:
        
            r2.write(r13, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f6, code lost:
        
            r1.timeout(r3, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00fd, code lost:
        
            if (r0.hasDeadline() == false) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00ff, code lost:
        
            r1.clearDeadline();
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0102, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0104, code lost:
        
            r1.timeout(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
        
            if (r0.hasDeadline() != false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x010f, code lost:
        
            r1.clearDeadline();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0112, code lost:
        
            throw r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0113, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
        
            return;
         */
        @Override // okio.InterfaceC38192e1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void write(@NotNull C38223l source, long j11) {
            InterfaceC38192e1 interfaceC38192e1M157925i;
            C35645f0.m144276p(source, "source");
            ReentrantLock reentrantLockM157926j = C38253z0.this.m157926j();
            C38253z0 c38253z0 = C38253z0.this;
            reentrantLockM157926j.lock();
            try {
                if (c38253z0.m157928l()) {
                    throw new IllegalStateException("closed");
                }
                if (!c38253z0.m157923g()) {
                    while (true) {
                        if (j11 <= 0) {
                            interfaceC38192e1M157925i = null;
                            break;
                        }
                        interfaceC38192e1M157925i = c38253z0.m157925i();
                        if (interfaceC38192e1M157925i != null) {
                            break;
                        }
                        if (c38253z0.m157929m()) {
                            throw new IOException("source is closed");
                        }
                        long jM157927k = c38253z0.m157927k() - c38253z0.m157922f().size();
                        if (jM157927k == 0) {
                            this.f141160a.awaitSignal(c38253z0.m157924h());
                            if (c38253z0.m157923g()) {
                                throw new IOException(CozeBaseRequester.f17205p);
                            }
                        } else {
                            long jMin = Math.min(jM157927k, j11);
                            c38253z0.m157922f().write(source, jMin);
                            j11 -= jMin;
                            c38253z0.m157924h().signalAll();
                        }
                    }
                } else {
                    throw new IOException(CozeBaseRequester.f17205p);
                }
            } catch (Throwable th2) {
                reentrantLockM157926j.unlock();
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe$source$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,257:1\n1#2:258\n*E\n"})
    /* renamed from: okio.z0$b */
    public static final class b implements InterfaceC38198g1 {

        /* renamed from: a */
        @NotNull
        public final C38204i1 f141162a = new C38204i1();

        public b() {
        }

        @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLock reentrantLockM157926j = C38253z0.this.m157926j();
            C38253z0 c38253z0 = C38253z0.this;
            reentrantLockM157926j.lock();
            try {
                c38253z0.m157933q(true);
                c38253z0.m157924h().signalAll();
                C35487h2 c35487h2 = C35487h2.f133515a;
            } finally {
                reentrantLockM157926j.unlock();
            }
        }

        @Override // okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) {
            C35645f0.m144276p(sink, "sink");
            ReentrantLock reentrantLockM157926j = C38253z0.this.m157926j();
            C38253z0 c38253z0 = C38253z0.this;
            reentrantLockM157926j.lock();
            try {
                if (c38253z0.m157929m()) {
                    throw new IllegalStateException("closed");
                }
                if (c38253z0.m157923g()) {
                    throw new IOException(CozeBaseRequester.f17205p);
                }
                while (c38253z0.m157922f().size() == 0) {
                    if (c38253z0.m157928l()) {
                        reentrantLockM157926j.unlock();
                        return -1L;
                    }
                    this.f141162a.awaitSignal(c38253z0.m157924h());
                    if (c38253z0.m157923g()) {
                        throw new IOException(CozeBaseRequester.f17205p);
                    }
                }
                long j12 = c38253z0.m157922f().read(sink, j11);
                c38253z0.m157924h().signalAll();
                reentrantLockM157926j.unlock();
                return j12;
            } catch (Throwable th2) {
                reentrantLockM157926j.unlock();
                throw th2;
            }
        }

        @Override // okio.InterfaceC38198g1
        @NotNull
        public C38204i1 timeout() {
            return this.f141162a;
        }
    }

    @InterfaceC38925j(name = "-deprecated_sink")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "sink", imports = {}))
    @NotNull
    /* renamed from: a */
    public final InterfaceC38192e1 m157917a() {
        return this.f141158i;
    }

    @InterfaceC38925j(name = "-deprecated_source")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "source", imports = {}))
    @NotNull
    /* renamed from: b */
    public final InterfaceC38198g1 m157918b() {
        return this.f141159j;
    }

    /* renamed from: c */
    public final void m157919c() {
        ReentrantLock reentrantLock = this.f141156g;
        reentrantLock.lock();
        try {
            this.f141152c = true;
            this.f141151b.clear();
            this.f141157h.signalAll();
            C35487h2 c35487h2 = C35487h2.f133515a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: d */
    public final void m157920d(@NotNull InterfaceC38192e1 sink) throws IOException {
        C35645f0.m144276p(sink, "sink");
        while (true) {
            this.f141156g.lock();
            try {
                if (this.f141155f != null) {
                    throw new IllegalStateException("sink already folded");
                }
                if (this.f141152c) {
                    this.f141155f = sink;
                    throw new IOException(CozeBaseRequester.f17205p);
                }
                if (this.f141151b.mo157153d0()) {
                    this.f141154e = true;
                    this.f141155f = sink;
                    return;
                }
                boolean z11 = this.f141153d;
                C38223l c38223l = new C38223l();
                C38223l c38223l2 = this.f141151b;
                c38223l.write(c38223l2, c38223l2.size());
                this.f141157h.signalAll();
                C35487h2 c35487h2 = C35487h2.f133515a;
                try {
                    sink.write(c38223l, c38223l.size());
                    if (z11) {
                        sink.close();
                    } else {
                        sink.flush();
                    }
                } catch (Throwable th2) {
                    this.f141156g.lock();
                    try {
                        this.f141154e = true;
                        this.f141157h.signalAll();
                        C35487h2 c35487h22 = C35487h2.f133515a;
                        throw th2;
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @NotNull
    /* renamed from: f */
    public final C38223l m157922f() {
        return this.f141151b;
    }

    /* renamed from: g */
    public final boolean m157923g() {
        return this.f141152c;
    }

    @NotNull
    /* renamed from: h */
    public final Condition m157924h() {
        return this.f141157h;
    }

    @Nullable
    /* renamed from: i */
    public final InterfaceC38192e1 m157925i() {
        return this.f141155f;
    }

    @NotNull
    /* renamed from: j */
    public final ReentrantLock m157926j() {
        return this.f141156g;
    }

    /* renamed from: k */
    public final long m157927k() {
        return this.f141150a;
    }

    /* renamed from: l */
    public final boolean m157928l() {
        return this.f141153d;
    }

    /* renamed from: m */
    public final boolean m157929m() {
        return this.f141154e;
    }

    /* renamed from: n */
    public final void m157930n(boolean z11) {
        this.f141152c = z11;
    }

    /* renamed from: o */
    public final void m157931o(@Nullable InterfaceC38192e1 interfaceC38192e1) {
        this.f141155f = interfaceC38192e1;
    }

    /* renamed from: p */
    public final void m157932p(boolean z11) {
        this.f141153d = z11;
    }

    /* renamed from: q */
    public final void m157933q(boolean z11) {
        this.f141154e = z11;
    }

    @InterfaceC38925j(name = "sink")
    @NotNull
    /* renamed from: r */
    public final InterfaceC38192e1 m157934r() {
        return this.f141158i;
    }

    @InterfaceC38925j(name = "source")
    @NotNull
    /* renamed from: s */
    public final InterfaceC38198g1 m157935s() {
        return this.f141159j;
    }

    public C38253z0(long j11) {
        this.f141150a = j11;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f141156g = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        C35645f0.m144275o(conditionNewCondition, "newCondition(...)");
        this.f141157h = conditionNewCondition;
        if (j11 >= 1) {
            this.f141158i = new a();
            this.f141159j = new b();
        } else {
            throw new IllegalArgumentException(("maxBufferSize < 1: " + j11).toString());
        }
    }

    /* renamed from: e */
    public final void m157921e(InterfaceC38192e1 interfaceC38192e1, InterfaceC39210l<? super InterfaceC38192e1, C35487h2> interfaceC39210l) {
        C38204i1 c38204i1Timeout = interfaceC38192e1.timeout();
        C38204i1 c38204i1Timeout2 = m157934r().timeout();
        long jTimeoutNanos = c38204i1Timeout.timeoutNanos();
        long jM157334a = C38204i1.Companion.m157334a(c38204i1Timeout2.timeoutNanos(), c38204i1Timeout.timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        c38204i1Timeout.timeout(jM157334a, timeUnit);
        if (c38204i1Timeout.hasDeadline()) {
            long jDeadlineNanoTime = c38204i1Timeout.deadlineNanoTime();
            if (c38204i1Timeout2.hasDeadline()) {
                c38204i1Timeout.deadlineNanoTime(Math.min(c38204i1Timeout.deadlineNanoTime(), c38204i1Timeout2.deadlineNanoTime()));
            }
            try {
                interfaceC39210l.invoke(interfaceC38192e1);
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35639c0.m144233d(1);
                c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                if (c38204i1Timeout2.hasDeadline()) {
                    c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                C35639c0.m144232c(1);
                return;
            } catch (Throwable th2) {
                C35639c0.m144233d(1);
                c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (c38204i1Timeout2.hasDeadline()) {
                    c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                C35639c0.m144232c(1);
                throw th2;
            }
        }
        if (c38204i1Timeout2.hasDeadline()) {
            c38204i1Timeout.deadlineNanoTime(c38204i1Timeout2.deadlineNanoTime());
        }
        try {
            interfaceC39210l.invoke(interfaceC38192e1);
            C35487h2 c35487h22 = C35487h2.f133515a;
            C35639c0.m144233d(1);
            c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
            if (c38204i1Timeout2.hasDeadline()) {
                c38204i1Timeout.clearDeadline();
            }
            C35639c0.m144232c(1);
        } catch (Throwable th3) {
            C35639c0.m144233d(1);
            c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            if (c38204i1Timeout2.hasDeadline()) {
                c38204i1Timeout.clearDeadline();
            }
            C35639c0.m144232c(1);
            throw th3;
        }
    }
}
