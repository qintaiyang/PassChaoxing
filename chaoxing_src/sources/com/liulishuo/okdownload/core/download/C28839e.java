package com.liulishuo.okdownload.core.download;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.AbstractRunnableC28828b;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.download.C28838d;
import com.liulishuo.okdownload.core.file.C28850g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p559ez.C32916a;
import p559ez.C32918c;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.download.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28839e extends AbstractRunnableC28828b implements Comparable<C28839e> {
    private static final ExecutorService EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload Block", false));
    static final int MAX_COUNT_RETRY_FOR_PRECONDITION_FAILED = 1;
    private static final String TAG = "DownloadCall";
    public final boolean asyncExecuted;

    @NonNull
    final ArrayList<RunnableC28840f> blockChainList;

    @Nullable
    volatile C28838d cache;
    volatile boolean canceled;
    volatile Thread currentThread;
    volatile boolean finishing;

    @NonNull
    private final InterfaceC32924i store;
    public final C28854g task;

    private C28839e(C28854g c28854g, boolean z11, @NonNull InterfaceC32924i interfaceC32924i) {
        this(c28854g, z11, new ArrayList(), interfaceC32924i);
    }

    public boolean cancel() {
        synchronized (this) {
            try {
                if (this.canceled) {
                    return false;
                }
                if (this.finishing) {
                    return false;
                }
                this.canceled = true;
                long jUptimeMillis = SystemClock.uptimeMillis();
                C28856i.m115325l().m115330e().m115145p(this);
                C28838d c28838d = this.cache;
                if (c28838d != null) {
                    c28838d.m115205s();
                }
                Object[] array = this.blockChainList.toArray();
                if (array != null && array.length != 0) {
                    for (Object obj : array) {
                        if (obj instanceof RunnableC28840f) {
                            ((RunnableC28840f) obj).cancel();
                        }
                    }
                } else if (this.currentThread != null) {
                    C28829c.m115075i(TAG, "interrupt thread with cancel operation because of chains are not running " + this.task.mo115043c());
                    this.currentThread.interrupt();
                }
                if (c28838d != null) {
                    c28838d.m115188b().m115233b();
                }
                C28829c.m115075i(TAG, "cancel task " + this.task.mo115043c() + " consume: " + (SystemClock.uptimeMillis() - jUptimeMillis) + NBSSpanMetricUnit.Millisecond);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C28839e(C28854g c28854g, boolean z11, @NonNull ArrayList<RunnableC28840f> arrayList, @NonNull InterfaceC32924i interfaceC32924i) {
        super("download call: " + c28854g.mo115043c());
        this.task = c28854g;
        this.asyncExecuted = z11;
        this.blockChainList = arrayList;
        this.store = interfaceC32924i;
    }

    public static C28839e create(C28854g c28854g, boolean z11, @NonNull InterfaceC32924i interfaceC32924i) {
        return new C28839e(c28854g, z11, interfaceC32924i);
    }

    private void inspectTaskEnd(C28838d c28838d, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause == EndCause.CANCELED) {
            throw new IllegalAccessError("can't recognize cancelled on here");
        }
        synchronized (this) {
            try {
                if (this.canceled) {
                    return;
                }
                this.finishing = true;
                this.store.mo115049c(this.task.mo115043c(), endCause, exc);
                if (endCause == EndCause.COMPLETED) {
                    this.store.mo115060p(this.task.mo115043c());
                    C28856i.m115325l().m115334i().m115257a(c28838d.m115188b(), this.task);
                }
                C28856i.m115325l().m115327b().m115116a().taskEnd(this.task, endCause, exc);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void inspectTaskStart() {
        this.store.mo115047a(this.task.mo115043c());
        C28856i.m115325l().m115327b().m115116a().taskStart(this.task);
    }

    public void assembleBlockAndCallbackFromBeginning(@NonNull C32918c c32918c, @NonNull C28836b c28836b, @NonNull ResumeFailedCause resumeFailedCause) {
        C28829c.m115070d(this.task, c32918c, c28836b.m115166e(), c28836b.m115167f());
        C28856i.m115325l().m115327b().m115116a().downloadFromBeginning(this.task, c32918c, resumeFailedCause);
    }

    @Override // java.lang.Comparable
    @SuppressFBWarnings(justification = "This special case is just for task priority", value = {"Eq"})
    public int compareTo(@NonNull C28839e c28839e) {
        return c28839e.getPriority() - getPriority();
    }

    @NonNull
    public C28835a createLocalCheck(@NonNull C32918c c32918c, long j11) {
        return new C28835a(this.task, c32918c, j11);
    }

    @NonNull
    public C28836b createRemoteCheck(@NonNull C32918c c32918c) {
        return new C28836b(this.task, c32918c);
    }

    public boolean equalsTask(@NonNull C28854g c28854g) {
        return this.task.equals(c28854g);
    }

    @Nullable
    public File getFile() {
        return this.task.m115298t();
    }

    public int getPriority() {
        return this.task.m115267B();
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public void setInfoToTask(@NonNull C32918c c32918c) {
        C28854g.c.m115322b(this.task, c32918c);
    }

    public void startBlocks(List<RunnableC28840f> list) throws InterruptedException {
        ArrayList arrayList = new ArrayList(list.size());
        try {
            Iterator<RunnableC28840f> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(submitChain(it.next()));
            }
            this.blockChainList.addAll(list);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Future future = (Future) it2.next();
                if (!future.isDone()) {
                    try {
                        future.get();
                    } catch (CancellationException | ExecutionException unused) {
                    }
                }
            }
            this.blockChainList.removeAll(list);
        } catch (Throwable th2) {
            try {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((Future) it3.next()).cancel(true);
                }
                throw th2;
            } finally {
                this.blockChainList.removeAll(list);
            }
        }
    }

    public Future<?> submitChain(RunnableC28840f runnableC28840f) {
        return EXECUTOR.submit(runnableC28840f);
    }

    public C28838d createCache(@NonNull C32918c c32918c) {
        return new C28838d(C28856i.m115325l().m115334i().mo115225b(this.task, c32918c, this.store));
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0164 A[EDGE_INSN: B:78:0x0164->B:47:0x0164 BREAK  A[LOOP:0: B:3:0x0013->B:81:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[LOOP:0: B:3:0x0013->B:81:?, LOOP_END, SYNTHETIC] */
    @Override // com.liulishuo.okdownload.core.AbstractRunnableC28828b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute() throws InterruptedException {
        EndCause endCause;
        IOException iOExceptionM115189c;
        boolean z11;
        this.currentThread = Thread.currentThread();
        C28856i c28856iM115325l = C28856i.m115325l();
        C28850g c28850gM115334i = c28856iM115325l.m115334i();
        inspectTaskStart();
        int i11 = 0;
        while (true) {
            if (this.task.mo115046h().length() <= 0) {
                this.cache = new C28838d.a(new IOException("unexpected url: " + this.task.mo115046h()));
                break;
            }
            if (this.canceled) {
                break;
            }
            try {
                C32918c c32918cMo115048b = this.store.get(this.task.mo115043c());
                if (c32918cMo115048b == null) {
                    c32918cMo115048b = this.store.mo115048b(this.task);
                }
                setInfoToTask(c32918cMo115048b);
                if (this.canceled) {
                    break;
                }
                C28838d c28838dCreateCache = createCache(c32918cMo115048b);
                this.cache = c28838dCreateCache;
                C28836b c28836bCreateRemoteCheck = createRemoteCheck(c32918cMo115048b);
                try {
                    c28836bCreateRemoteCheck.m115162a();
                    c28838dCreateCache.m115202p(this.task.m115269F());
                    c28850gM115334i.m115259d().m115231f(this.task.m115298t().getAbsolutePath());
                    C28856i.m115325l().m115331f().m115209d(this.task, c32918cMo115048b, c28836bCreateRemoteCheck.m115166e());
                    try {
                        if (c28836bCreateRemoteCheck.m115168g()) {
                            C28835a c28835aCreateLocalCheck = createLocalCheck(c32918cMo115048b, c28836bCreateRemoteCheck.m115166e());
                            c28835aCreateLocalCheck.m115156a();
                            if (c28835aCreateLocalCheck.m115158c()) {
                                C28829c.m115075i(TAG, "breakpoint invalid: download from beginning because of local check is dirty " + this.task.mo115043c() + " " + c28835aCreateLocalCheck);
                                c28850gM115334i.m115258c(this.task);
                                assembleBlockAndCallbackFromBeginning(c32918cMo115048b, c28836bCreateRemoteCheck, c28835aCreateLocalCheck.m115157b());
                            } else {
                                c28856iM115325l.m115327b().m115116a().downloadFromBreakpoint(this.task, c32918cMo115048b);
                            }
                        } else {
                            C28829c.m115075i(TAG, "breakpoint invalid: download from beginning because of remote check not resumable " + this.task.mo115043c() + " " + c28836bCreateRemoteCheck);
                            c28850gM115334i.m115258c(this.task);
                            assembleBlockAndCallbackFromBeginning(c32918cMo115048b, c28836bCreateRemoteCheck, c28836bCreateRemoteCheck.m115165d());
                        }
                        start(c28838dCreateCache, c32918cMo115048b);
                        if (this.canceled) {
                            break;
                        }
                        if (c28838dCreateCache.m115195i()) {
                            int i12 = i11 + 1;
                            if (i11 < 1) {
                                this.store.remove(this.task.mo115043c());
                                i11 = i12;
                                z11 = true;
                                if (!z11) {
                                    break;
                                }
                            } else {
                                i11 = i12;
                                z11 = false;
                                if (!z11) {
                                }
                            }
                        } else {
                            z11 = false;
                            if (!z11) {
                            }
                        }
                    } catch (IOException e11) {
                        c28838dCreateCache.m115204r(e11);
                    }
                } catch (IOException e12) {
                    c28838dCreateCache.m115187a(e12);
                }
            } catch (IOException e13) {
                this.cache = new C28838d.a(e13);
            }
        }
        this.finishing = true;
        this.blockChainList.clear();
        C28838d c28838d = this.cache;
        if (!this.canceled && c28838d != null) {
            if (!c28838d.m115196j() && !c28838d.m115197k() && !c28838d.m115195i()) {
                iOExceptionM115189c = null;
                if (c28838d.m115192f()) {
                    endCause = EndCause.FILE_BUSY;
                } else if (c28838d.m115194h()) {
                    endCause = EndCause.PRE_ALLOCATE_FAILED;
                    iOExceptionM115189c = c28838d.m115189c();
                } else {
                    endCause = EndCause.COMPLETED;
                }
            } else {
                endCause = EndCause.ERROR;
                iOExceptionM115189c = c28838d.m115189c();
            }
            inspectTaskEnd(c28838d, endCause, iOExceptionM115189c);
        }
    }

    @Override // com.liulishuo.okdownload.core.AbstractRunnableC28828b
    public void finished() {
        C28856i.m115325l().m115330e().m115144o(this);
        C28829c.m115075i(TAG, "call is finished " + this.task.mo115043c());
    }

    public void start(C28838d c28838d, C32918c c32918c) throws InterruptedException {
        int iM133876f = c32918c.m133876f();
        ArrayList arrayList = new ArrayList(c32918c.m133876f());
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < iM133876f; i11++) {
            C32916a c32916aM133875e = c32918c.m133875e(i11);
            if (!C28829c.m115086t(c32916aM133875e.m133860c(), c32916aM133875e.m133859b())) {
                C28829c.m115063C(c32916aM133875e);
                RunnableC28840f runnableC28840fCreateChain = RunnableC28840f.createChain(i11, this.task, c32918c, c28838d, this.store);
                arrayList.add(runnableC28840fCreateChain);
                arrayList2.add(Integer.valueOf(runnableC28840fCreateChain.getBlockIndex()));
            }
        }
        if (this.canceled) {
            return;
        }
        c28838d.m115188b().m115253w(arrayList2);
        startBlocks(arrayList);
    }

    @Override // com.liulishuo.okdownload.core.AbstractRunnableC28828b
    public void interrupted(InterruptedException interruptedException) {
    }
}
