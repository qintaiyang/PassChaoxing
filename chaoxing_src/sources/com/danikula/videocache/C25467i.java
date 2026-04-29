package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.file.C25461f;
import com.danikula.videocache.file.C25462g;
import com.danikula.videocache.file.C25463h;
import com.danikula.videocache.file.InterfaceC25456a;
import com.danikula.videocache.file.InterfaceC25458c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p840ov.C38837a;
import p840ov.InterfaceC38838b;
import p865pv.C39139d;
import p865pv.InterfaceC39138c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25467i {

    /* renamed from: i */
    public static final String f97028i = "127.0.0.1";

    /* renamed from: a */
    public final Object f97029a;

    /* renamed from: b */
    public final ExecutorService f97030b;

    /* renamed from: c */
    public final Map<String, C25468j> f97031c;

    /* renamed from: d */
    public final ServerSocket f97032d;

    /* renamed from: e */
    public final int f97033e;

    /* renamed from: f */
    public final Thread f97034f;

    /* renamed from: g */
    public final C25454e f97035g;

    /* renamed from: h */
    public final C25471m f97036h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.danikula.videocache.i$b */
    public static final class b {

        /* renamed from: h */
        public static final long f97037h = 536870912;

        /* renamed from: a */
        public File f97038a;

        /* renamed from: d */
        public final InterfaceC39138c f97041d;

        /* renamed from: f */
        public HostnameVerifier f97043f;

        /* renamed from: g */
        public TrustManager[] f97044g;

        /* renamed from: c */
        public InterfaceC25456a f97040c = new C25463h(536870912);

        /* renamed from: b */
        public InterfaceC25458c f97039b = new C25461f();

        /* renamed from: e */
        public InterfaceC38838b f97042e = new C38837a();

        /* renamed from: c */
        public final C25454e m104173c() {
            return new C25454e(this.f97038a, this.f97039b, this.f97040c, this.f97041d, this.f97042e, this.f97043f, this.f97044g);
        }

        /* renamed from: h */
        public b m104178h(HostnameVerifier hostnameVerifier) {
            this.f97043f = hostnameVerifier;
            return this;
        }

        /* renamed from: i */
        public b m104179i(int i11) {
            this.f97040c = new C25462g(i11);
            return this;
        }

        /* renamed from: j */
        public b m104180j(long j11) {
            this.f97040c = new C25463h(j11);
            return this;
        }

        /* renamed from: k */
        public b m104181k(TrustManager[] trustManagerArr) {
            this.f97044g = trustManagerArr;
            return this;
        }

        public b(Context context) {
            this.f97041d = C39139d.m159361b(context);
            this.f97038a = C25478t.m104233b(context);
        }

        /* renamed from: b */
        public C25467i m104172b() {
            return new C25467i(m104173c());
        }

        /* renamed from: d */
        public b m104174d(File file) {
            this.f97038a = (File) C25472n.m104208d(file);
            return this;
        }

        /* renamed from: e */
        public b m104175e(InterfaceC25456a interfaceC25456a) {
            this.f97040c = (InterfaceC25456a) C25472n.m104208d(interfaceC25456a);
            return this;
        }

        /* renamed from: f */
        public b m104176f(InterfaceC25458c interfaceC25458c) {
            this.f97039b = (InterfaceC25458c) C25472n.m104208d(interfaceC25458c);
            return this;
        }

        /* renamed from: g */
        public b m104177g(InterfaceC38838b interfaceC38838b) {
            this.f97042e = (InterfaceC38838b) C25472n.m104208d(interfaceC38838b);
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.danikula.videocache.i$c */
    public final class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final Socket socket;

        public c(Socket socket) {
            this.socket = socket;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C25467i.this.m104162o(this.socket);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.danikula.videocache.i$d */
    public final class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final CountDownLatch startSignal;

        public d(CountDownLatch countDownLatch) {
            this.startSignal = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.startSignal.countDown();
            C25467i.this.m104170w();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: j */
    public String m104157j(String str) {
        return m104158k(str, true);
    }

    /* renamed from: p */
    public void m104163p(InterfaceC25453d interfaceC25453d, String str) {
        C25472n.m104205a(interfaceC25453d, str);
        synchronized (this.f97029a) {
            try {
                m104155h(str).m104186e(interfaceC25453d);
            } catch (ProxyCacheException e11) {
                C25466h.m104147j("Error registering cache listener", e11.getMessage());
            }
        }
    }

    /* renamed from: v */
    public void m104169v(InterfaceC25453d interfaceC25453d, String str) {
        C25472n.m104205a(interfaceC25453d, str);
        synchronized (this.f97029a) {
            try {
                m104155h(str).m104189h(interfaceC25453d);
            } catch (ProxyCacheException e11) {
                C25466h.m104147j("Error registering cache listener", e11.getMessage());
            }
        }
    }

    public C25467i(Context context) {
        this(new b(context).m104173c());
    }

    /* renamed from: c */
    public final String m104150c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", f97028i, Integer.valueOf(this.f97033e), C25474p.m104229f(str));
    }

    /* renamed from: g */
    public final File m104154g(String str) {
        C25454e c25454e = this.f97035g;
        return new File(c25454e.f97002a, c25454e.f97003b.generate(str));
    }

    /* renamed from: h */
    public final C25468j m104155h(String str) throws ProxyCacheException {
        C25468j c25468j;
        synchronized (this.f97029a) {
            try {
                c25468j = this.f97031c.get(str);
                if (c25468j == null) {
                    c25468j = new C25468j(str, this.f97035g);
                    this.f97031c.put(str, c25468j);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c25468j;
    }

    /* renamed from: i */
    public final int m104156i() {
        int iM104183b;
        synchronized (this.f97029a) {
            try {
                Iterator<C25468j> it = this.f97031c.values().iterator();
                iM104183b = 0;
                while (it.hasNext()) {
                    iM104183b += it.next().m104183b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM104183b;
    }

    /* renamed from: k */
    public String m104158k(String str, boolean z11) {
        if (!z11 || !m104160m(str)) {
            return m104159l() ? m104150c(str) : str;
        }
        File fileM104154g = m104154g(str);
        m104167t(fileM104154g);
        return Uri.fromFile(fileM104154g).toString();
    }

    /* renamed from: l */
    public final boolean m104159l() {
        return this.f97036h.m104202e(3, 70);
    }

    /* renamed from: m */
    public boolean m104160m(String str) {
        C25472n.m104209e(str, "Url can't be null!");
        return m104154g(str).exists();
    }

    /* renamed from: n */
    public final void m104161n(Throwable th2) {
        C25466h.m104143f("HttpProxyCacheServer error", th2.getMessage());
    }

    /* renamed from: o */
    public final void m104162o(Socket socket) throws IOException {
        StringBuilder sb2;
        try {
            try {
                C25455f c25455fM104111c = C25455f.m104111c(socket.getInputStream());
                String strM104228e = C25474p.m104228e(c25455fM104111c.f97011a);
                if (this.f97036h.m104201d(strM104228e)) {
                    this.f97036h.m104204g(socket);
                } else {
                    m104155h(strM104228e).m104185d(c25455fM104111c, socket);
                }
                m104164q(socket);
                C25466h.m104144g("Opened connections: " + m104156i());
            } catch (Throwable th2) {
                m104164q(socket);
                C25466h.m104144g("Opened connections: " + m104156i());
                throw th2;
            }
        } catch (ProxyCacheException e11) {
            e = e11;
            m104161n(new ProxyCacheException("Error processing request", e));
            m104164q(socket);
            sb2 = new StringBuilder();
            sb2.append("Opened connections: ");
            sb2.append(m104156i());
            C25466h.m104144g(sb2.toString());
        } catch (SocketException unused) {
            m104164q(socket);
            sb2 = new StringBuilder();
            sb2.append("Opened connections: ");
            sb2.append(m104156i());
            C25466h.m104144g(sb2.toString());
        } catch (IOException e12) {
            e = e12;
            m104161n(new ProxyCacheException("Error processing request", e));
            m104164q(socket);
            sb2 = new StringBuilder();
            sb2.append("Opened connections: ");
            sb2.append(m104156i());
            C25466h.m104144g(sb2.toString());
        }
    }

    /* renamed from: r */
    public void m104165r() throws IOException {
        C25466h.m104144g("Shutdown proxy server");
        m104166s();
        this.f97035g.f97005d.release();
        this.f97034f.interrupt();
        try {
            if (this.f97032d.isClosed()) {
                return;
            }
            this.f97032d.close();
        } catch (IOException e11) {
            m104161n(new ProxyCacheException("Error shutting down proxy server", e11));
        }
    }

    /* renamed from: s */
    public final void m104166s() {
        synchronized (this.f97029a) {
            try {
                Iterator<C25468j> it = this.f97031c.values().iterator();
                while (it.hasNext()) {
                    it.next().m104187f();
                }
                this.f97031c.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: t */
    public final void m104167t(File file) {
        try {
            this.f97035g.f97004c.mo104114a(file);
        } catch (IOException e11) {
            C25466h.m104142e("Error touching file " + file, e11);
        }
    }

    public C25467i(C25454e c25454e) throws InterruptedException {
        this.f97029a = new Object();
        this.f97030b = Executors.newFixedThreadPool(8);
        this.f97031c = new ConcurrentHashMap();
        this.f97035g = (C25454e) C25472n.m104208d(c25454e);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName(f97028i));
            this.f97032d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f97033e = localPort;
            C25470l.m104197a(f97028i, localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new d(countDownLatch));
            this.f97034f = thread;
            thread.start();
            countDownLatch.await();
            this.f97036h = new C25471m(f97028i, localPort);
            C25466h.m104144g("Proxy cache server started. Is it alive? " + m104159l());
        } catch (IOException | InterruptedException e11) {
            this.f97030b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e11);
        }
    }

    /* renamed from: d */
    public final void m104151d(Socket socket) throws IOException {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: e */
    public final void m104152e(Socket socket) throws IOException {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: f */
    public final void m104153f(Socket socket) throws IOException {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e11) {
            C25466h.m104147j("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e11.getMessage());
        }
    }

    /* renamed from: q */
    public final void m104164q(Socket socket) throws IOException {
        m104152e(socket);
        m104153f(socket);
        m104151d(socket);
    }

    /* renamed from: u */
    public void m104168u(InterfaceC25453d interfaceC25453d) {
        C25472n.m104208d(interfaceC25453d);
        synchronized (this.f97029a) {
            try {
                Iterator<C25468j> it = this.f97031c.values().iterator();
                while (it.hasNext()) {
                    it.next().m104189h(interfaceC25453d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public final void m104170w() throws IOException {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f97030b.submit(new c(this.f97032d.accept()));
            } catch (IOException e11) {
                m104161n(new ProxyCacheException("Error during waiting connection", e11));
                return;
            }
        }
    }
}
