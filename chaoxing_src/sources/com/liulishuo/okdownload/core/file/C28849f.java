package com.liulishuo.okdownload.core.file;

import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;
import p559ez.C32916a;
import p559ez.C32918c;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.file.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28849f {

    /* renamed from: y */
    public static final String f108567y = "MultiPointOutputStream";

    /* renamed from: z */
    public static final ExecutorService f108568z = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload file io", false));

    /* renamed from: a */
    public final SparseArray<InterfaceC28846c> f108569a;

    /* renamed from: b */
    public final SparseArray<AtomicLong> f108570b;

    /* renamed from: c */
    public final AtomicLong f108571c;

    /* renamed from: d */
    public final AtomicLong f108572d;

    /* renamed from: e */
    public boolean f108573e;

    /* renamed from: f */
    public final int f108574f;

    /* renamed from: g */
    public final int f108575g;

    /* renamed from: h */
    public final int f108576h;

    /* renamed from: i */
    public final C32918c f108577i;

    /* renamed from: j */
    public final C28854g f108578j;

    /* renamed from: k */
    public final InterfaceC32924i f108579k;

    /* renamed from: l */
    public final boolean f108580l;

    /* renamed from: m */
    public final boolean f108581m;

    /* renamed from: n */
    public volatile Future f108582n;

    /* renamed from: o */
    public volatile Thread f108583o;

    /* renamed from: p */
    public final SparseArray<Thread> f108584p;

    /* renamed from: q */
    @NonNull
    public final Runnable f108585q;

    /* renamed from: r */
    public String f108586r;

    /* renamed from: s */
    public IOException f108587s;

    /* renamed from: t */
    @NonNull
    public ArrayList<Integer> f108588t;

    /* renamed from: u */
    @SuppressFBWarnings({"IS2_INCONSISTENT_SYNC"})
    public List<Integer> f108589u;

    /* renamed from: v */
    public final c f108590v;

    /* renamed from: w */
    public c f108591w;

    /* renamed from: x */
    public volatile boolean f108592x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.file.f$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28849f.this.m115252v();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.file.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28849f.this.m115232a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.file.f$c */
    public static class c {

        /* renamed from: a */
        public boolean f108593a;

        /* renamed from: b */
        public List<Integer> f108594b = new ArrayList();

        /* renamed from: c */
        public List<Integer> f108595c = new ArrayList();

        /* renamed from: a */
        public boolean m115256a() {
            return this.f108593a || this.f108595c.size() > 0;
        }
    }

    public C28849f(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull InterfaceC32924i interfaceC32924i, @Nullable Runnable runnable) {
        this.f108569a = new SparseArray<>();
        this.f108570b = new SparseArray<>();
        this.f108571c = new AtomicLong();
        this.f108572d = new AtomicLong();
        this.f108573e = false;
        this.f108584p = new SparseArray<>();
        this.f108590v = new c();
        this.f108591w = new c();
        this.f108592x = true;
        this.f108578j = c28854g;
        this.f108574f = c28854g.m115300v();
        this.f108575g = c28854g.m115273L();
        this.f108576h = c28854g.m115272I();
        this.f108577i = c32918c;
        this.f108579k = interfaceC32924i;
        this.f108580l = C28856i.m115325l().m115333h().mo3043c();
        this.f108581m = C28856i.m115325l().m115334i().m115260e(c28854g);
        this.f108588t = new ArrayList<>();
        if (runnable == null) {
            this.f108585q = new a();
        } else {
            this.f108585q = runnable;
        }
        File fileM115298t = c28854g.m115298t();
        if (fileM115298t != null) {
            this.f108586r = fileM115298t.getAbsolutePath();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0007, B:12:0x000e, B:17:0x0022, B:18:0x0028, B:20:0x002e, B:21:0x0034, B:26:0x0040, B:27:0x0071, B:43:0x00cb, B:44:0x00d1, B:46:0x00d7, B:47:0x00dd, B:50:0x00e6, B:51:0x0117, B:54:0x0126, B:55:0x012c, B:57:0x0132, B:58:0x0138, B:61:0x0141, B:62:0x0172, B:63:0x017f, B:14:0x0016, B:30:0x0080, B:32:0x0084, B:34:0x008c, B:37:0x00a4, B:41:0x00b9, B:42:0x00ca, B:36:0x00a1), top: B:75:0x0001, inners: #0, #1, #3, #4 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m115232a() {
        List<Integer> list = this.f108589u;
        if (list == null) {
            return;
        }
        if (this.f108573e) {
            return;
        }
        this.f108573e = true;
        this.f108588t.addAll(list);
        try {
            if (this.f108571c.get() <= 0) {
                for (Integer num : this.f108589u) {
                    try {
                        mo115224d(num.intValue());
                    } catch (IOException e11) {
                        C28829c.m115075i(f108567y, "OutputStream close failed task[" + this.f108578j.mo115043c() + "] block[" + num + "]" + e11);
                    }
                }
                this.f108579k.mo115049c(this.f108578j.mo115043c(), EndCause.CANCELED, null);
                return;
            }
            if (this.f108582n != null && !this.f108582n.isDone()) {
                m115244n();
                C28856i.m115325l().m115334i().m115259d().m115227b(this.f108586r);
                try {
                    m115236f(true, -1);
                    C28856i.m115325l().m115334i().m115259d().m115226a(this.f108586r);
                    while (r1.hasNext()) {
                    }
                    this.f108579k.mo115049c(this.f108578j.mo115043c(), EndCause.CANCELED, null);
                    return;
                } catch (Throwable th2) {
                    C28856i.m115325l().m115334i().m115259d().m115226a(this.f108586r);
                    throw th2;
                }
            }
            for (Integer num2 : this.f108589u) {
                try {
                    mo115224d(num2.intValue());
                } catch (IOException e12) {
                    C28829c.m115075i(f108567y, "OutputStream close failed task[" + this.f108578j.mo115043c() + "] block[" + num2 + "]" + e12);
                }
            }
            this.f108579k.mo115049c(this.f108578j.mo115043c(), EndCause.CANCELED, null);
            return;
        } finally {
        }
    }

    /* renamed from: d */
    public synchronized void mo115224d(int i11) throws IOException {
        InterfaceC28846c interfaceC28846c = this.f108569a.get(i11);
        if (interfaceC28846c != null) {
            interfaceC28846c.close();
            this.f108569a.remove(i11);
            C28829c.m115075i(f108567y, "OutputStream close task[" + this.f108578j.mo115043c() + "] block[" + i11 + "]");
        }
    }

    /* renamed from: r */
    public synchronized InterfaceC28846c m115248r(int i11) throws IOException {
        InterfaceC28846c interfaceC28846c;
        Uri uriM115276O;
        try {
            interfaceC28846c = this.f108569a.get(i11);
            if (interfaceC28846c == null) {
                boolean zM115091y = C28829c.m115091y(this.f108578j.m115276O());
                if (zM115091y) {
                    File fileM115298t = this.f108578j.m115298t();
                    if (fileM115298t == null) {
                        throw new FileNotFoundException("Filename is not ready!");
                    }
                    File fileMo115044d = this.f108578j.mo115044d();
                    if (!fileMo115044d.exists() && !fileMo115044d.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (fileM115298t.createNewFile()) {
                        C28829c.m115075i(f108567y, "Create new file: " + fileM115298t.getName());
                    }
                    uriM115276O = Uri.fromFile(fileM115298t);
                } else {
                    uriM115276O = this.f108578j.m115276O();
                }
                InterfaceC28846c interfaceC28846cMo3041a = C28856i.m115325l().m115333h().mo3041a(C28856i.m115325l().m115329d(), uriM115276O, this.f108574f);
                if (this.f108580l) {
                    long jM133861d = this.f108577i.m133875e(i11).m133861d();
                    if (jM133861d > 0) {
                        interfaceC28846cMo3041a.seek(jM133861d);
                        C28829c.m115075i(f108567y, "Create output stream write from (" + this.f108578j.mo115043c() + ") block(" + i11 + ") " + jM133861d);
                    }
                }
                if (this.f108592x) {
                    this.f108579k.mo115051e(this.f108578j.mo115043c());
                }
                if (!this.f108577i.m133885o() && this.f108592x && this.f108581m) {
                    long jM133882l = this.f108577i.m133882l();
                    if (zM115091y) {
                        File fileM115298t2 = this.f108578j.m115298t();
                        long length = jM133882l - fileM115298t2.length();
                        if (length > 0) {
                            m115242l(new StatFs(fileM115298t2.getAbsolutePath()), length);
                            interfaceC28846cMo3041a.mo3039a(jM133882l);
                        }
                    } else {
                        interfaceC28846cMo3041a.mo3039a(jM133882l);
                    }
                }
                synchronized (this.f108570b) {
                    this.f108569a.put(i11, interfaceC28846cMo3041a);
                    this.f108570b.put(i11, new AtomicLong());
                }
                this.f108592x = false;
                interfaceC28846c = interfaceC28846cMo3041a;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC28846c;
    }

    /* renamed from: y */
    public synchronized void m115255y(int i11, byte[] bArr, int i12) throws IOException {
        if (this.f108573e) {
            return;
        }
        m115248r(i11).write(bArr, 0, i12);
        long j11 = i12;
        this.f108571c.addAndGet(j11);
        this.f108570b.get(i11).addAndGet(j11);
        m115240j();
    }

    /* renamed from: b */
    public void m115233b() {
        f108568z.execute(new b());
    }

    /* renamed from: c */
    public void m115234c(int i11) {
        this.f108588t.add(Integer.valueOf(i11));
    }

    /* renamed from: e */
    public void m115235e(int i11) throws IOException {
        this.f108588t.add(Integer.valueOf(i11));
        try {
            IOException iOException = this.f108587s;
            if (iOException != null) {
                throw iOException;
            }
            if (this.f108582n != null && !this.f108582n.isDone()) {
                AtomicLong atomicLong = this.f108570b.get(i11);
                if (atomicLong != null && atomicLong.get() > 0) {
                    m115243m(this.f108590v);
                    m115236f(this.f108590v.f108593a, i11);
                }
            } else if (this.f108582n == null) {
                C28829c.m115075i(f108567y, "OutputStream done but no need to ensure sync, because the sync job not run yet. task[" + this.f108578j.mo115043c() + "] block[" + i11 + "]");
            } else {
                C28829c.m115075i(f108567y, "OutputStream done but no need to ensure sync, because the syncFuture.isDone[" + this.f108582n.isDone() + "] task[" + this.f108578j.mo115043c() + "] block[" + i11 + "]");
            }
            mo115224d(i11);
        } catch (Throwable th2) {
            mo115224d(i11);
            throw th2;
        }
    }

    /* renamed from: f */
    public void m115236f(boolean z11, int i11) throws ExecutionException, InterruptedException {
        if (this.f108582n == null || this.f108582n.isDone()) {
            return;
        }
        if (!z11) {
            this.f108584p.put(i11, Thread.currentThread());
        }
        if (this.f108583o != null) {
            m115254x(this.f108583o);
        } else {
            while (!m115246p()) {
                m115250t(25L);
            }
            m115254x(this.f108583o);
        }
        if (!z11) {
            m115249s();
            return;
        }
        m115254x(this.f108583o);
        try {
            this.f108582n.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    /* renamed from: g */
    public Future m115237g() {
        return f108568z.submit(this.f108585q);
    }

    /* renamed from: h */
    public void m115238h() throws IOException {
        int size;
        long j11;
        synchronized (this.f108570b) {
            size = this.f108570b.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i11 = 0;
        while (true) {
            j11 = 0;
            if (i11 >= size) {
                break;
            }
            try {
                int iKeyAt = this.f108569a.keyAt(i11);
                long j12 = this.f108570b.get(iKeyAt).get();
                if (j12 > 0) {
                    sparseArray.put(iKeyAt, Long.valueOf(j12));
                    this.f108569a.get(iKeyAt).mo3040b();
                }
                i11++;
            } catch (IOException e11) {
                C28829c.m115066F(f108567y, "OutputStream flush and sync data to filesystem failed " + e11);
                return;
            }
        }
        int size2 = sparseArray.size();
        for (int i12 = 0; i12 < size2; i12++) {
            int iKeyAt2 = sparseArray.keyAt(i12);
            long jLongValue = ((Long) sparseArray.valueAt(i12)).longValue();
            this.f108579k.mo115055i(this.f108577i, iKeyAt2, jLongValue);
            j11 += jLongValue;
            this.f108570b.get(iKeyAt2).addAndGet(-jLongValue);
            C28829c.m115075i(f108567y, "OutputStream sync success (" + this.f108578j.mo115043c() + ") block(" + iKeyAt2 + ")  syncLength(" + jLongValue + ") currentOffset(" + this.f108577i.m133875e(iKeyAt2).m133860c() + ")");
        }
        this.f108571c.addAndGet(-j11);
        this.f108572d.set(SystemClock.uptimeMillis());
    }

    /* renamed from: j */
    public void m115240j() throws IOException {
        IOException iOException = this.f108587s;
        if (iOException != null) {
            throw iOException;
        }
        if (this.f108582n == null) {
            synchronized (this.f108585q) {
                try {
                    if (this.f108582n == null) {
                        this.f108582n = m115237g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: k */
    public void m115241k(int i11) throws IOException {
        C32916a c32916aM133875e = this.f108577i.m133875e(i11);
        if (C28829c.m115086t(c32916aM133875e.m133860c(), c32916aM133875e.m133859b())) {
            return;
        }
        throw new IOException("The current offset on block-info isn't update correct, " + c32916aM133875e.m133860c() + " != " + c32916aM133875e.m133859b() + " on " + i11);
    }

    /* renamed from: m */
    public void m115243m(c cVar) {
        cVar.f108595c.clear();
        int size = new HashSet((List) this.f108588t.clone()).size();
        if (size != this.f108589u.size()) {
            C28829c.m115075i(f108567y, "task[" + this.f108578j.mo115043c() + "] current need fetching block count " + this.f108589u.size() + " is not equal to no more stream block count " + size);
            cVar.f108593a = false;
        } else {
            C28829c.m115075i(f108567y, "task[" + this.f108578j.mo115043c() + "] current need fetching block count " + this.f108589u.size() + " is equal to no more stream block count " + size);
            cVar.f108593a = true;
        }
        SparseArray<InterfaceC28846c> sparseArrayClone = this.f108569a.clone();
        int size2 = sparseArrayClone.size();
        for (int i11 = 0; i11 < size2; i11++) {
            int iKeyAt = sparseArrayClone.keyAt(i11);
            if (this.f108588t.contains(Integer.valueOf(iKeyAt)) && !cVar.f108594b.contains(Integer.valueOf(iKeyAt))) {
                cVar.f108594b.add(Integer.valueOf(iKeyAt));
                cVar.f108595c.add(Integer.valueOf(iKeyAt));
            }
        }
    }

    /* renamed from: n */
    public final void m115244n() {
        if (this.f108586r != null || this.f108578j.m115298t() == null) {
            return;
        }
        this.f108586r = this.f108578j.m115298t().getAbsolutePath();
    }

    /* renamed from: o */
    public boolean m115245o() {
        return this.f108571c.get() < ((long) this.f108575g);
    }

    /* renamed from: p */
    public boolean m115246p() {
        return this.f108583o != null;
    }

    /* renamed from: t */
    public void m115250t(long j11) {
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(j11));
    }

    /* renamed from: u */
    public void m115251u() throws IOException {
        int i11;
        C28829c.m115075i(f108567y, "OutputStream start flush looper task[" + this.f108578j.mo115043c() + "] with syncBufferIntervalMills[" + this.f108576h + "] syncBufferSize[" + this.f108575g + "]");
        this.f108583o = Thread.currentThread();
        long jM115239i = (long) this.f108576h;
        m115238h();
        while (true) {
            m115250t(jM115239i);
            m115243m(this.f108591w);
            if (this.f108591w.m115256a()) {
                C28829c.m115075i(f108567y, "runSync state change isNoMoreStream[" + this.f108591w.f108593a + "] newNoMoreStreamBlockList[" + this.f108591w.f108595c + "]");
                if (this.f108571c.get() > 0) {
                    m115238h();
                }
                for (Integer num : this.f108591w.f108595c) {
                    Thread thread = this.f108584p.get(num.intValue());
                    this.f108584p.remove(num.intValue());
                    if (thread != null) {
                        m115254x(thread);
                    }
                }
                if (this.f108591w.f108593a) {
                    break;
                }
            } else {
                if (m115245o()) {
                    i11 = this.f108576h;
                } else {
                    jM115239i = m115239i();
                    if (jM115239i <= 0) {
                        m115238h();
                        i11 = this.f108576h;
                    }
                }
                jM115239i = i11;
            }
        }
        int size = this.f108584p.size();
        for (int i12 = 0; i12 < size; i12++) {
            Thread threadValueAt = this.f108584p.valueAt(i12);
            if (threadValueAt != null) {
                m115254x(threadValueAt);
            }
        }
        this.f108584p.clear();
        C28829c.m115075i(f108567y, "OutputStream stop flush looper task[" + this.f108578j.mo115043c() + "]");
    }

    /* renamed from: w */
    public void m115253w(List<Integer> list) {
        this.f108589u = list;
    }

    /* renamed from: i */
    public long m115239i() {
        return this.f108576h - (m115247q() - this.f108572d.get());
    }

    /* renamed from: l */
    public void m115242l(StatFs statFs, long j11) throws PreAllocateException {
        long jM115079m = C28829c.m115079m(statFs);
        if (jM115079m >= j11) {
        } else {
            throw new PreAllocateException(j11, jM115079m);
        }
    }

    /* renamed from: q */
    public long m115247q() {
        return SystemClock.uptimeMillis();
    }

    /* renamed from: s */
    public void m115249s() {
        LockSupport.park();
    }

    /* renamed from: v */
    public void m115252v() {
        try {
            m115251u();
        } catch (IOException e11) {
            this.f108587s = e11;
            C28829c.m115066F(f108567y, "Sync to breakpoint-store for task[" + this.f108578j.mo115043c() + "] failed with cause: " + e11);
        }
    }

    /* renamed from: x */
    public void m115254x(Thread thread) {
        LockSupport.unpark(thread);
    }

    public C28849f(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull InterfaceC32924i interfaceC32924i) {
        this(c28854g, c32918c, interfaceC32924i, null);
    }
}
