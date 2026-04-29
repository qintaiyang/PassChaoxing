package com.efs.sdk.net.p287a.p288a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25700e extends FilterOutputStream {

    /* renamed from: b */
    private static final ExecutorService f98302b = Executors.newCachedThreadPool();

    /* renamed from: a */
    private final Future<Void> f98303a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.efs.sdk.net.a.a.e$a */
    public static class a implements Callable<Void> {

        /* renamed from: a */
        private final InputStream f98304a;

        /* renamed from: b */
        private final OutputStream f98305b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InputStream inputStream, OutputStream outputStream) {
            this.f98304a = inputStream;
            this.f98305b = outputStream;
        }

        /* renamed from: a */
        private Void m105103a() throws IOException {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.f98304a);
            try {
                C25704i.m105111a(gZIPInputStream, this.f98305b, new byte[1024]);
                gZIPInputStream.close();
                this.f98305b.close();
                return null;
            } catch (Throwable th2) {
                gZIPInputStream.close();
                this.f98305b.close();
                throw th2;
            }
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Void call() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM105103a = m105103a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM105103a;
        }
    }

    /* renamed from: a */
    public static C25700e m105101a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new C25700e(new PipedOutputStream(pipedInputStream), f98302b.submit(new a(pipedInputStream, outputStream)));
    }

    private C25700e(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.f98303a = future;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        try {
            super.close();
            m105102a(this.f98303a);
        } catch (Throwable th2) {
            try {
                m105102a(this.f98303a);
            } catch (IOException unused) {
            }
            throw th2;
        }
    }

    /* renamed from: a */
    private static <T> T m105102a(Future<T> future) throws Throwable {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e11) {
                Throwable cause = e11.getCause();
                C25699d.m105100a(cause, IOException.class);
                C25699d.m105100a(cause, Error.class);
                C25699d.m105100a(cause, RuntimeException.class);
                throw new RuntimeException(cause);
            }
        }
    }
}
