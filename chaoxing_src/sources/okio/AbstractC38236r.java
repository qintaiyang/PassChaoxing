package okio;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 5 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 6 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,444:1\n33#2:445\n33#2:447\n33#2:448\n33#2:449\n33#2:450\n33#2:451\n33#2:452\n33#2:453\n33#2:457\n33#2:459\n1#3:446\n62#4:454\n62#4:455\n62#4:456\n51#5:458\n86#6:460\n86#6:461\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n*L\n69#1:445\n81#1:447\n92#1:448\n105#1:449\n119#1:450\n129#1:451\n139#1:452\n151#1:453\n221#1:457\n287#1:459\n169#1:454\n195#1:455\n202#1:456\n248#1:458\n345#1:460\n374#1:461\n*E\n"})
/* renamed from: okio.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC38236r implements Closeable {

    /* renamed from: a */
    public final boolean f141099a;

    /* renamed from: b */
    public boolean f141100b;

    /* renamed from: c */
    public int f141101c;

    /* renamed from: d */
    @NotNull
    public final ReentrantLock f141102d = C38225l1.m157702b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,444:1\n1#2:445\n33#3:446\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSink\n*L\n410#1:446\n*E\n"})
    /* renamed from: okio.r$a */
    public static final class a implements InterfaceC38192e1 {

        /* renamed from: a */
        @NotNull
        public final AbstractC38236r f141103a;

        /* renamed from: b */
        public long f141104b;

        /* renamed from: c */
        public boolean f141105c;

        public a(@NotNull AbstractC38236r fileHandle, long j11) {
            C35645f0.m144276p(fileHandle, "fileHandle");
            this.f141103a = fileHandle;
            this.f141104b = j11;
        }

        @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f141105c) {
                return;
            }
            this.f141105c = true;
            ReentrantLock reentrantLockM157731p = this.f141103a.m157731p();
            reentrantLockM157731p.lock();
            try {
                AbstractC38236r abstractC38236r = this.f141103a;
                abstractC38236r.f141101c--;
                if (this.f141103a.f141101c == 0 && this.f141103a.f141100b) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    reentrantLockM157731p.unlock();
                    this.f141103a.mo157274c0();
                }
            } finally {
                reentrantLockM157731p.unlock();
            }
        }

        @Override // okio.InterfaceC38192e1, java.io.Flushable
        public void flush() throws IOException {
            if (this.f141105c) {
                throw new IllegalStateException("closed");
            }
            this.f141103a.mo157275f0();
        }

        /* renamed from: g */
        public final boolean m157743g() {
            return this.f141105c;
        }

        @NotNull
        /* renamed from: h */
        public final AbstractC38236r m157744h() {
            return this.f141103a;
        }

        /* renamed from: i */
        public final long m157745i() {
            return this.f141104b;
        }

        /* renamed from: j */
        public final void m157746j(boolean z11) {
            this.f141105c = z11;
        }

        /* renamed from: p */
        public final void m157747p(long j11) {
            this.f141104b = j11;
        }

        @Override // okio.InterfaceC38192e1
        @NotNull
        public C38204i1 timeout() {
            return C38204i1.NONE;
        }

        @Override // okio.InterfaceC38192e1
        public void write(@NotNull C38223l source, long j11) throws IOException {
            C35645f0.m144276p(source, "source");
            if (this.f141105c) {
                throw new IllegalStateException("closed");
            }
            this.f141103a.m157727A0(this.f141104b, source, j11);
            this.f141104b += j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,444:1\n1#2:445\n33#3:446\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSource\n*L\n436#1:446\n*E\n"})
    /* renamed from: okio.r$b */
    public static final class b implements InterfaceC38198g1 {

        /* renamed from: a */
        @NotNull
        public final AbstractC38236r f141106a;

        /* renamed from: b */
        public long f141107b;

        /* renamed from: c */
        public boolean f141108c;

        public b(@NotNull AbstractC38236r fileHandle, long j11) {
            C35645f0.m144276p(fileHandle, "fileHandle");
            this.f141106a = fileHandle;
            this.f141107b = j11;
        }

        @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f141108c) {
                return;
            }
            this.f141108c = true;
            ReentrantLock reentrantLockM157731p = this.f141106a.m157731p();
            reentrantLockM157731p.lock();
            try {
                AbstractC38236r abstractC38236r = this.f141106a;
                abstractC38236r.f141101c--;
                if (this.f141106a.f141101c == 0 && this.f141106a.f141100b) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    reentrantLockM157731p.unlock();
                    this.f141106a.mo157274c0();
                }
            } finally {
                reentrantLockM157731p.unlock();
            }
        }

        /* renamed from: g */
        public final boolean m157748g() {
            return this.f141108c;
        }

        @NotNull
        /* renamed from: h */
        public final AbstractC38236r m157749h() {
            return this.f141106a;
        }

        /* renamed from: i */
        public final long m157750i() {
            return this.f141107b;
        }

        /* renamed from: j */
        public final void m157751j(boolean z11) {
            this.f141108c = z11;
        }

        /* renamed from: p */
        public final void m157752p(long j11) {
            this.f141107b = j11;
        }

        @Override // okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) throws IOException {
            C35645f0.m144276p(sink, "sink");
            if (this.f141108c) {
                throw new IllegalStateException("closed");
            }
            long jM157734q0 = this.f141106a.m157734q0(this.f141107b, sink, j11);
            if (jM157734q0 != -1) {
                this.f141107b += jM157734q0;
            }
            return jM157734q0;
        }

        @Override // okio.InterfaceC38198g1
        @NotNull
        public C38204i1 timeout() {
            return C38204i1.NONE;
        }
    }

    /* renamed from: c0 */
    public abstract void mo157274c0() throws IOException;

    /* renamed from: f0 */
    public abstract void mo157275f0() throws IOException;

    /* renamed from: i0 */
    public abstract int mo157276i0(long j11, @NotNull byte[] bArr, int i11, int i12) throws IOException;

    /* renamed from: l0 */
    public abstract void mo157277l0(long j11) throws IOException;

    /* renamed from: m0 */
    public abstract long mo157278m0() throws IOException;

    /* renamed from: n0 */
    public abstract void mo157279n0(long j11, @NotNull byte[] bArr, int i11, int i12) throws IOException;

    /* renamed from: v0 */
    public static /* synthetic */ InterfaceC38192e1 m157725v0(AbstractC38236r abstractC38236r, long j11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        return abstractC38236r.m157738u0(j11);
    }

    /* renamed from: x0 */
    public static /* synthetic */ InterfaceC38198g1 m157726x0(AbstractC38236r abstractC38236r, long j11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
        }
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        return abstractC38236r.m157740w0(j11);
    }

    /* renamed from: D */
    public final long m157728D(@NotNull InterfaceC38198g1 source) throws IOException {
        long size;
        C35645f0.m144276p(source, "source");
        if (source instanceof C38183b1) {
            C38183b1 c38183b1 = (C38183b1) source;
            size = c38183b1.f140968b.size();
            source = c38183b1.f140967a;
        } else {
            size = 0;
        }
        if (!(source instanceof b) || ((b) source).m157749h() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar = (b) source;
        if (bVar.m157748g()) {
            throw new IllegalStateException("closed");
        }
        return bVar.m157750i() - size;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                return;
            }
            this.f141100b = true;
            if (this.f141101c != 0) {
                return;
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            mo157274c0();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void flush() throws IOException {
        if (!this.f141099a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            mo157275f0();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: o0 */
    public final int m157730o0(long j11, @NotNull byte[] array, int i11, int i12) throws IOException {
        C35645f0.m144276p(array, "array");
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            return mo157276i0(j11, array, i11, i12);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @NotNull
    /* renamed from: p */
    public final ReentrantLock m157731p() {
        return this.f141102d;
    }

    /* renamed from: p0 */
    public final long m157732p0(long j11, @NotNull C38223l sink, long j12) throws IOException {
        C35645f0.m144276p(sink, "sink");
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            return m157734q0(j11, sink, j12);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: q */
    public final boolean m157733q() {
        return this.f141099a;
    }

    /* renamed from: q0 */
    public final long m157734q0(long j11, C38223l c38223l, long j12) throws IOException {
        if (j12 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j12).toString());
        }
        long j13 = j12 + j11;
        long j14 = j11;
        while (true) {
            if (j14 >= j13) {
                break;
            }
            C38186c1 c38186c1M157652N0 = c38223l.m157652N0(1);
            int iMo157276i0 = mo157276i0(j14, c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, (int) Math.min(j13 - j14, 8192 - r7));
            if (iMo157276i0 == -1) {
                if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
                    c38223l.f141074a = c38186c1M157652N0.m157266b();
                    C38189d1.m157280d(c38186c1M157652N0);
                }
                if (j11 == j14) {
                    return -1L;
                }
            } else {
                c38186c1M157652N0.f140979c += iMo157276i0;
                long j15 = iMo157276i0;
                j14 += j15;
                c38223l.m157646H0(c38223l.size() + j15);
            }
        }
        return j14 - j11;
    }

    /* renamed from: r0 */
    public final void m157735r0(@NotNull InterfaceC38192e1 sink, long j11) throws IOException {
        C35645f0.m144276p(sink, "sink");
        if (!(sink instanceof C38180a1)) {
            if (!(sink instanceof a) || ((a) sink).m157744h() != this) {
                throw new IllegalArgumentException("sink was not created by this FileHandle");
            }
            a aVar = (a) sink;
            if (aVar.m157743g()) {
                throw new IllegalStateException("closed");
            }
            aVar.m157747p(j11);
            return;
        }
        C38180a1 c38180a1 = (C38180a1) sink;
        InterfaceC38192e1 interfaceC38192e1 = c38180a1.f140959a;
        if (!(interfaceC38192e1 instanceof a) || ((a) interfaceC38192e1).m157744h() != this) {
            throw new IllegalArgumentException("sink was not created by this FileHandle");
        }
        a aVar2 = (a) interfaceC38192e1;
        if (aVar2.m157743g()) {
            throw new IllegalStateException("closed");
        }
        c38180a1.mo157235P();
        aVar2.m157747p(j11);
    }

    /* renamed from: s0 */
    public final void m157736s0(@NotNull InterfaceC38198g1 source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        if (!(source instanceof C38183b1)) {
            if (!(source instanceof b) || ((b) source).m157749h() != this) {
                throw new IllegalArgumentException("source was not created by this FileHandle");
            }
            b bVar = (b) source;
            if (bVar.m157748g()) {
                throw new IllegalStateException("closed");
            }
            bVar.m157752p(j11);
            return;
        }
        C38183b1 c38183b1 = (C38183b1) source;
        InterfaceC38198g1 interfaceC38198g1 = c38183b1.f140967a;
        if (!(interfaceC38198g1 instanceof b) || ((b) interfaceC38198g1).m157749h() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar2 = (b) interfaceC38198g1;
        if (bVar2.m157748g()) {
            throw new IllegalStateException("closed");
        }
        long size = c38183b1.f140968b.size();
        long jM157750i = j11 - (bVar2.m157750i() - size);
        if (0 <= jM157750i && jM157750i < size) {
            c38183b1.skip(jM157750i);
        } else {
            c38183b1.f140968b.clear();
            bVar2.m157752p(j11);
        }
    }

    public final long size() throws IOException {
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            return mo157278m0();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: t0 */
    public final void m157737t0(long j11) throws IOException {
        if (!this.f141099a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            mo157277l0(j11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @NotNull
    /* renamed from: u0 */
    public final InterfaceC38192e1 m157738u0(long j11) throws IOException {
        if (!this.f141099a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            this.f141101c++;
            reentrantLock.unlock();
            return new a(this, j11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: v */
    public final long m157739v(@NotNull InterfaceC38192e1 sink) throws IOException {
        long size;
        C35645f0.m144276p(sink, "sink");
        if (sink instanceof C38180a1) {
            C38180a1 c38180a1 = (C38180a1) sink;
            size = c38180a1.f140960b.size();
            sink = c38180a1.f140959a;
        } else {
            size = 0;
        }
        if (!(sink instanceof a) || ((a) sink).m157744h() != this) {
            throw new IllegalArgumentException("sink was not created by this FileHandle");
        }
        a aVar = (a) sink;
        if (aVar.m157743g()) {
            throw new IllegalStateException("closed");
        }
        return aVar.m157745i() + size;
    }

    @NotNull
    /* renamed from: w0 */
    public final InterfaceC38198g1 m157740w0(long j11) throws IOException {
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            this.f141101c++;
            reentrantLock.unlock();
            return new b(this, j11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: y0 */
    public final void m157741y0(long j11, @NotNull C38223l source, long j12) throws IOException {
        C35645f0.m144276p(source, "source");
        if (!this.f141099a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            m157727A0(j11, source, j12);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: z0 */
    public final void m157742z0(long j11, @NotNull byte[] array, int i11, int i12) throws IOException {
        C35645f0.m144276p(array, "array");
        if (!this.f141099a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f141102d;
        reentrantLock.lock();
        try {
            if (this.f141100b) {
                throw new IllegalStateException("closed");
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
            mo157279n0(j11, array, i11, i12);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public AbstractC38236r(boolean z11) {
        this.f141099a = z11;
    }

    /* renamed from: A0 */
    public final void m157727A0(long j11, C38223l c38223l, long j12) throws IOException {
        C38202i.m157313e(c38223l.size(), 0L, j12);
        long j13 = j11 + j12;
        long j14 = j11;
        while (j14 < j13) {
            C38186c1 c38186c1 = c38223l.f141074a;
            C35645f0.m144273m(c38186c1);
            int iMin = (int) Math.min(j13 - j14, c38186c1.f140979c - c38186c1.f140978b);
            mo157279n0(j14, c38186c1.f140977a, c38186c1.f140978b, iMin);
            c38186c1.f140978b += iMin;
            long j15 = iMin;
            j14 += j15;
            c38223l.m157646H0(c38223l.size() - j15);
            if (c38186c1.f140978b == c38186c1.f140979c) {
                c38223l.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            }
        }
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC38192e1 m157729j() throws IOException {
        return m157738u0(size());
    }
}
