package com.danikula.videocache;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25471m {

    /* renamed from: d */
    public static final String f97063d = "ping";

    /* renamed from: e */
    public static final String f97064e = "ping ok";

    /* renamed from: a */
    public final ExecutorService f97065a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final String f97066b;

    /* renamed from: c */
    public final int f97067c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.danikula.videocache.m$b */
    public class b implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C25471m.this.m104203f());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }
    }

    /* renamed from: e */
    public boolean m104202e(int i11, int i12) {
        C25472n.m104206b(i11 >= 1);
        C25472n.m104206b(i12 > 0);
        int i13 = 0;
        while (i13 < i11) {
            try {
            } catch (InterruptedException e11) {
                e = e11;
                C25466h.m104142e("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e12) {
                e = e12;
                C25466h.m104142e("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                C25466h.m104146i("Error pinging server (attempt: " + i13 + ", timeout: " + i12 + "). ");
            }
            if (((Boolean) this.f97065a.submit(new b()).get(i12, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i13++;
            i12 *= 2;
        }
        String str = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i13), Integer.valueOf(i12 / 2), m104199b());
        C25466h.m104142e(str, new ProxyCacheException(str));
        return false;
    }

    /* renamed from: c */
    public final String m104200c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f97066b, Integer.valueOf(this.f97067c), "ping");
    }

    /* renamed from: d */
    public boolean m104201d(String str) {
        return "ping".equals(str);
    }

    public C25471m(String str, int i11) {
        this.f97066b = (String) C25472n.m104208d(str);
        this.f97067c = i11;
    }

    /* renamed from: b */
    public final List<Proxy> m104199b() {
        try {
            return ProxySelector.getDefault().select(new URI(m104200c()));
        } catch (URISyntaxException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: f */
    public final boolean m104203f() throws ProxyCacheException {
        C25469k c25469k = new C25469k(m104200c(), null, null);
        try {
            try {
                byte[] bytes = f97064e.getBytes();
                c25469k.mo104109a(0L);
                byte[] bArr = new byte[bytes.length];
                c25469k.read(bArr);
                boolean zEquals = Arrays.equals(bytes, bArr);
                C25466h.m104144g("Ping response: `" + new String(bArr) + "`, pinged? " + zEquals);
                return zEquals;
            } catch (ProxyCacheException e11) {
                C25466h.m104142e("Error reading ping response", e11);
                c25469k.close();
                return false;
            }
        } finally {
            c25469k.close();
        }
    }

    /* renamed from: g */
    public void m104204g(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(f97064e.getBytes());
    }
}
