package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.dispatcher.C28833a;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.file.C28849f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p559ez.C32918c;
import p559ez.InterfaceC32924i;
import p590fz.C33191a;
import p590fz.C33192b;
import p590fz.C33194d;
import p590fz.InterfaceC33193c;
import p608gz.C33457a;
import p608gz.C33458b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.liulishuo.okdownload.core.download.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC28840f implements Runnable {
    private static final ExecutorService EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload Cancel Block", false));
    private static final String TAG = "DownloadChain";
    private final int blockIndex;

    @NonNull
    private final C28838d cache;
    private volatile InterfaceC28831a connection;
    volatile Thread currentThread;

    @NonNull
    private final C32918c info;
    long noCallbackIncreaseBytes;
    private long responseContentLength;

    @NonNull
    private final InterfaceC32924i store;

    @NonNull
    private final C28854g task;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    final List<InterfaceC33193c.a> connectInterceptorList = new ArrayList();
    final List<InterfaceC33193c.b> fetchInterceptorList = new ArrayList();
    int connectIndex = 0;
    int fetchIndex = 0;
    final AtomicBoolean finished = new AtomicBoolean(false);
    private final Runnable releaseConnectionRunnable = new a();
    private final C28833a callbackDispatcher = C28856i.m115325l().m115327b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.download.f$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RunnableC28840f.this.releaseConnection();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Nullable
    public synchronized InterfaceC28831a getConnection() {
        return this.connection;
    }

    @NonNull
    public synchronized InterfaceC28831a getConnectionOrCreate() throws IOException {
        try {
            if (this.cache.m115193g()) {
                throw InterruptException.SIGNAL;
            }
            if (this.connection == null) {
                String strM115190d = this.cache.m115190d();
                if (strM115190d == null) {
                    strM115190d = this.info.m133884n();
                }
                C28829c.m115075i(TAG, "create connection on url: " + strM115190d);
                this.connection = C28856i.m115325l().m115328c().create(strM115190d);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.connection;
    }

    public synchronized void releaseConnection() {
        try {
            if (this.connection != null) {
                this.connection.release();
                C28829c.m115075i(TAG, "release connection " + this.connection + " task[" + this.task.mo115043c() + "] block[" + this.blockIndex + "]");
            }
            this.connection = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void resetConnectForRetry() {
        this.connectIndex = 1;
        releaseConnection();
    }

    public synchronized void setConnection(@NonNull InterfaceC28831a interfaceC28831a) {
        this.connection = interfaceC28831a;
    }

    private RunnableC28840f(int i11, @NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull C28838d c28838d, @NonNull InterfaceC32924i interfaceC32924i) {
        this.blockIndex = i11;
        this.task = c28854g;
        this.cache = c28838d;
        this.info = c32918c;
        this.store = interfaceC32924i;
    }

    public static RunnableC28840f createChain(int i11, C28854g c28854g, @NonNull C32918c c32918c, @NonNull C28838d c28838d, @NonNull InterfaceC32924i interfaceC32924i) {
        return new RunnableC28840f(i11, c28854g, c32918c, c28838d, interfaceC32924i);
    }

    public void cancel() {
        if (this.finished.get() || this.currentThread == null) {
            return;
        }
        this.currentThread.interrupt();
    }

    public void flushNoCallbackIncreaseBytes() {
        if (this.noCallbackIncreaseBytes == 0) {
            return;
        }
        this.callbackDispatcher.m115116a().fetchProgress(this.task, this.blockIndex, this.noCallbackIncreaseBytes);
        this.noCallbackIncreaseBytes = 0L;
    }

    public int getBlockIndex() {
        return this.blockIndex;
    }

    @NonNull
    public C28838d getCache() {
        return this.cache;
    }

    @NonNull
    public InterfaceC32924i getDownloadStore() {
        return this.store;
    }

    @NonNull
    public C32918c getInfo() {
        return this.info;
    }

    public C28849f getOutputStream() {
        return this.cache.m115188b();
    }

    public long getResponseContentLength() {
        return this.responseContentLength;
    }

    @NonNull
    public C28854g getTask() {
        return this.task;
    }

    public void increaseCallbackBytes(long j11) {
        this.noCallbackIncreaseBytes += j11;
    }

    public boolean isFinished() {
        return this.finished.get();
    }

    public long loopFetch() throws IOException {
        if (this.fetchIndex == this.fetchInterceptorList.size()) {
            this.fetchIndex--;
        }
        return processFetch();
    }

    public InterfaceC28831a.a processConnect() throws IOException {
        if (this.cache.m115193g()) {
            throw InterruptException.SIGNAL;
        }
        List<InterfaceC33193c.a> list = this.connectInterceptorList;
        int i11 = this.connectIndex;
        this.connectIndex = i11 + 1;
        return list.get(i11).mo134825b(this);
    }

    public long processFetch() throws IOException {
        if (this.cache.m115193g()) {
            throw InterruptException.SIGNAL;
        }
        List<InterfaceC33193c.b> list = this.fetchInterceptorList;
        int i11 = this.fetchIndex;
        this.fetchIndex = i11 + 1;
        return list.get(i11).mo134824a(this);
    }

    public void releaseConnectionAsync() {
        EXECUTOR.execute(this.releaseConnectionRunnable);
    }

    public void setRedirectLocation(String str) {
        this.cache.m115202p(str);
    }

    public void setResponseContentLength(long j11) {
        this.responseContentLength = j11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!isFinished()) {
            this.currentThread = Thread.currentThread();
            try {
                start();
            } catch (IOException unused) {
            } catch (Throwable th2) {
                this.finished.set(true);
                releaseConnectionAsync();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            this.finished.set(true);
            releaseConnectionAsync();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        IllegalAccessError illegalAccessError = new IllegalAccessError("The chain has been finished!");
        NBSRunnableInstrumentation.sufRunMethod(this);
        throw illegalAccessError;
    }

    public void start() throws IOException {
        C28833a c28833aM115327b = C28856i.m115325l().m115327b();
        C33194d c33194d = new C33194d();
        C33191a c33191a = new C33191a();
        this.connectInterceptorList.add(c33194d);
        this.connectInterceptorList.add(c33191a);
        this.connectInterceptorList.add(new C33458b());
        this.connectInterceptorList.add(new C33457a());
        this.connectIndex = 0;
        InterfaceC28831a.a aVarProcessConnect = processConnect();
        if (!this.cache.m115193g()) {
            c28833aM115327b.m115116a().fetchStart(this.task, this.blockIndex, getResponseContentLength());
            C33192b c33192b = new C33192b(this.blockIndex, aVarProcessConnect.getInputStream(), getOutputStream(), this.task);
            this.fetchInterceptorList.add(c33194d);
            this.fetchInterceptorList.add(c33191a);
            this.fetchInterceptorList.add(c33192b);
            this.fetchIndex = 0;
            c28833aM115327b.m115116a().fetchEnd(this.task, this.blockIndex, processFetch());
            return;
        }
        throw InterruptException.SIGNAL;
    }
}
