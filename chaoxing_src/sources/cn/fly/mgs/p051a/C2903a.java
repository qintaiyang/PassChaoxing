package cn.fly.mgs.p051a;

import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.mgs.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2903a {

    /* renamed from: a */
    private static C2903a f3656a = new C2903a();

    /* renamed from: b */
    private ExecutorService f3657b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    private ExecutorService f3658c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private ConcurrentHashMap<String, LinkedBlockingQueue<Boolean>> f3659d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private ConcurrentHashMap<Integer, String> f3660e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private ConcurrentHashMap<Integer, SelectionKey> f3661f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private Socket f3662g = null;

    /* renamed from: h */
    private int f3663h = 5;

    /* renamed from: i */
    private ScheduledExecutorService f3664i = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: j */
    private ScheduledFuture f3665j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3891c() {
        try {
            this.f3659d.clear();
            this.f3660e.clear();
            this.f3661f.clear();
        } catch (Throwable th) {
            C2907e.m3950a().m3955b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3894d() {
        try {
            m3896e();
            this.f3665j = this.f3664i.scheduleWithFixedDelay(new Runnable() { // from class: cn.fly.mgs.a.a.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        C2907e.m3950a().m3951a("[GdCon] p cli sct: " + C2903a.this.f3662g);
                        if (C2903a.this.f3662g != null && C2903a.this.f3662g.isConnected()) {
                            OutputStream outputStream = C2903a.this.f3662g.getOutputStream();
                            outputStream.write("p".getBytes());
                            outputStream.flush();
                        }
                    } catch (Throwable th) {
                        C2907e.m3950a().m3953a(th);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 0L, 240L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C2907e.m3950a().m3952a("[GdCon] HB timer error", th);
        }
    }

    /* renamed from: e */
    private boolean m3896e() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.f3665j;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            C2907e.m3950a().m3951a("[GdCon] HB restart, cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return zCancel;
        }
    }

    /* renamed from: f */
    private void m3898f() {
        try {
            if (this.f3662g != null) {
                m3896e();
                this.f3662g.close();
                this.f3662g = null;
            }
        } catch (Throwable th) {
            C2907e.m3950a().m3955b(th);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ int m3899g(C2903a c2903a) {
        int i9 = c2903a.f3663h;
        c2903a.f3663h = i9 - 1;
        return i9;
    }

    /* renamed from: b */
    public void m3902b() {
        this.f3657b.execute(new Runnable() { // from class: cn.fly.mgs.a.a.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C2963DH.requester(FlySDK.getContext()).getIPAddressStrict().request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.a.2.1
                        @Override // cn.fly.tools.utils.C2963DH.DHResponder
                        public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                            try {
                                if (C2903a.this.f3662g != null) {
                                    C2903a.this.f3662g.close();
                                    C2903a.this.f3662g = null;
                                }
                                C2903a.this.f3662g = new Socket(dHResponse.getIPAddressStrict(), 59898);
                                if (C2903a.this.f3662g.isConnected()) {
                                    C2903a.this.f3663h = 5;
                                    C2907e.m3950a().m3951a("[GdCon] clientSocket connected");
                                    try {
                                        String packageName = FlySDK.getContext().getPackageName();
                                        OutputStream outputStream = C2903a.this.f3662g.getOutputStream();
                                        outputStream.write(("lg_" + packageName).getBytes("utf-8"));
                                        outputStream.flush();
                                    } catch (Throwable th) {
                                        C2907e.m3950a().m3955b(th);
                                    }
                                    C2903a.this.m3894d();
                                    InputStream inputStream = C2903a.this.f3662g.getInputStream();
                                    while (C2903a.this.f3662g.isConnected() && !C2903a.this.f3662g.isClosed()) {
                                        byte[] bArr = new byte[1024];
                                        int i9 = inputStream.read(bArr);
                                        if (i9 == -1) {
                                            C2907e.m3950a().m3951a("[GdCon] client received server disconnect");
                                            C2903a.this.m3888a(false);
                                        } else {
                                            String str = new String(bArr, 0, i9);
                                            C2907e.m3950a().m3951a("[GdCon] client received server msg: " + str);
                                            if ("chk".equals(str)) {
                                                try {
                                                    String packageName2 = FlySDK.getContext().getPackageName();
                                                    OutputStream outputStream2 = C2903a.this.f3662g.getOutputStream();
                                                    outputStream2.write(("chk_cb_" + packageName2).getBytes("utf-8"));
                                                    outputStream2.flush();
                                                    C2907e.m3950a().m3951a("[GdCon] client send alive check msg callback to server: chk_cb_" + packageName2);
                                                } catch (Throwable th2) {
                                                    C2907e.m3950a().m3955b(th2);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (SocketException e10) {
                                C2907e.m3950a().m3951a("[GdCon] client received socket exception: " + e10.getMessage());
                                C2907e.m3950a().m3953a(e10);
                                C2903a.this.m3888a(true);
                            }
                        }
                    });
                } catch (Throwable th) {
                    C2907e.m3950a().m3951a("[GdCon] clientSocket exception: " + th.getMessage());
                    C2907e.m3950a().m3953a(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private C2903a() {
    }

    /* renamed from: a */
    public static C2903a m3882a() {
        return f3656a;
    }

    /* renamed from: a */
    public void m3901a(final BlockingQueue<Boolean> blockingQueue) {
        this.f3657b.execute(new Runnable() { // from class: cn.fly.mgs.a.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
                    serverSocketChannelOpen.configureBlocking(false);
                    try {
                        serverSocketChannelOpen.socket().bind(new InetSocketAddress(59898));
                        C2907e.m3950a().m3951a("[GdCon] registerServerSocket success");
                        blockingQueue.offer(Boolean.TRUE);
                        Selector selectorOpen = Selector.open();
                        serverSocketChannelOpen.register(selectorOpen, 16);
                        while (selectorOpen != null && selectorOpen.isOpen()) {
                            if (selectorOpen.select() > 0) {
                                Iterator<SelectionKey> it = selectorOpen.selectedKeys().iterator();
                                while (it.hasNext()) {
                                    SelectionKey next = it.next();
                                    it.remove();
                                    if (next.isValid() && next.isAcceptable()) {
                                        SocketChannel socketChannelAccept = ((ServerSocketChannel) next.channel()).accept();
                                        socketChannelAccept.configureBlocking(false);
                                        socketChannelAccept.register(selectorOpen, 1);
                                    }
                                    if (next.isValid() && next.isReadable()) {
                                        SocketChannel socketChannel = (SocketChannel) next.channel();
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
                                        int i9 = socketChannel.read(byteBufferAllocate);
                                        C2907e.m3950a().m3951a("[GdCon] serverSocket received bytes:" + i9);
                                        if (i9 > 0) {
                                            String str = new String(byteBufferAllocate.array(), 0, i9);
                                            C2907e.m3950a().m3951a("[GdCon] serverSocket received msg:" + str);
                                            if (!"p".equals(str)) {
                                                if (str.startsWith("lg_")) {
                                                    try {
                                                        int port = ((InetSocketAddress) socketChannel.socket().getRemoteSocketAddress()).getPort();
                                                        String strSubstring = str.substring(3);
                                                        C2903a.this.f3660e.put(Integer.valueOf(port), strSubstring);
                                                        C2903a.this.f3661f.put(Integer.valueOf(port), next);
                                                        C2905c.m3909a().m3940b(strSubstring);
                                                    } catch (Throwable th) {
                                                        C2907e.m3950a().m3953a(th);
                                                    }
                                                } else if (str.startsWith("chk_cb_")) {
                                                    C2903a.this.m3887a(str.substring(7));
                                                }
                                            }
                                        } else {
                                            try {
                                                int port2 = ((InetSocketAddress) socketChannel.socket().getRemoteSocketAddress()).getPort();
                                                String str2 = (String) C2903a.this.f3660e.remove(Integer.valueOf(port2));
                                                C2903a.this.f3661f.remove(Integer.valueOf(port2));
                                                C2907e.m3950a().m3951a("[GdCon] serverSocket received client disconnect pkg: " + str2);
                                                C2905c.m3909a().m3938a(str2, false);
                                            } catch (Throwable th2) {
                                                C2907e.m3950a().m3953a(th2);
                                            }
                                            try {
                                                socketChannel.close();
                                            } catch (Throwable th3) {
                                                C2907e.m3950a().m3953a(th3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused) {
                        C2907e.m3950a().m3951a("[GdCon] registerServerSocket failed");
                        blockingQueue.offer(Boolean.FALSE);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th4) {
                    C2907e.m3950a().m3951a("[GdCon] serverSocket exception: " + th4.getMessage());
                    C2907e.m3950a().m3955b(th4);
                    C2903a.this.m3891c();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3887a(String str) {
        LinkedBlockingQueue<Boolean> linkedBlockingQueueRemove = this.f3659d.remove(str);
        if (linkedBlockingQueueRemove != null) {
            linkedBlockingQueueRemove.offer(Boolean.TRUE);
        }
    }

    /* renamed from: a */
    public int m3900a(String str, LinkedBlockingQueue linkedBlockingQueue) {
        int i9 = 0;
        for (Map.Entry<Integer, String> entry : this.f3660e.entrySet()) {
            if (entry.getValue().equals(str) && entry.getKey() != null) {
                this.f3659d.put(str, linkedBlockingQueue);
                SelectionKey selectionKey = this.f3661f.get(entry.getKey());
                if (selectionKey != null) {
                    i9 = m3889a(selectionKey) ? 1 : 2;
                }
            }
        }
        return i9;
    }

    /* renamed from: a */
    private boolean m3889a(SelectionKey selectionKey) {
        try {
            if (!selectionKey.isValid()) {
                return false;
            }
            ((SocketChannel) selectionKey.channel()).write(ByteBuffer.wrap("chk".getBytes("utf-8")));
            return true;
        } catch (Throwable th) {
            C2907e.m3950a().m3953a(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3888a(final boolean z9) {
        C2907e.m3950a().m3951a("[GdCon] onServerDisconnect maxRegisterClientFailedCount: " + this.f3663h + ", isConnectException: " + z9);
        m3898f();
        this.f3658c.execute(new Runnable() { // from class: cn.fly.mgs.a.a.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                } catch (Throwable th) {
                    C2907e.m3950a().m3953a(th);
                }
                if (C2905c.m3909a().m3941c()) {
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    C2903a.this.m3901a(linkedBlockingQueue);
                    try {
                        if (((Boolean) linkedBlockingQueue.take()).booleanValue()) {
                            C2905c.m3909a().m3938a((String) null, true);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } catch (Throwable th2) {
                        C2907e.m3950a().m3953a(th2);
                    }
                    C2907e.m3950a().m3953a(th);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
                if (C2903a.this.f3663h > 0) {
                    if (z9 && C2903a.this.f3663h < 5) {
                        try {
                            Thread.sleep((5 - C2903a.this.f3663h) * 1000);
                        } catch (Throwable unused) {
                        }
                    }
                    C2903a.m3899g(C2903a.this);
                    C2903a.this.m3902b();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
