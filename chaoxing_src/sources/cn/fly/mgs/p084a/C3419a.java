package cn.fly.mgs.p084a;

import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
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
public class C3419a {

    /* renamed from: a */
    private static C3419a f5363a = new C3419a();

    /* renamed from: b */
    private ExecutorService f5364b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    private ExecutorService f5365c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private ConcurrentHashMap<String, LinkedBlockingQueue<Boolean>> f5366d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private ConcurrentHashMap<Integer, String> f5367e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private ConcurrentHashMap<Integer, SelectionKey> f5368f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private Socket f5369g = null;

    /* renamed from: h */
    private int f5370h = 5;

    /* renamed from: i */
    private ScheduledExecutorService f5371i = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: j */
    private ScheduledFuture f5372j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7182c() {
        try {
            this.f5366d.clear();
            this.f5367e.clear();
            this.f5368f.clear();
        } catch (Throwable th2) {
            C3423e.m7241a().m7246b(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7185d() {
        try {
            m7187e();
            this.f5372j = this.f5371i.scheduleWithFixedDelay(new Runnable() { // from class: cn.fly.mgs.a.a.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        C3423e.m7241a().m7242a("[GdCon] p cli sct: " + C3419a.this.f5369g);
                        if (C3419a.this.f5369g != null && C3419a.this.f5369g.isConnected()) {
                            OutputStream outputStream = C3419a.this.f5369g.getOutputStream();
                            outputStream.write("p".getBytes());
                            outputStream.flush();
                        }
                    } catch (Throwable th2) {
                        C3423e.m7241a().m7244a(th2);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 0L, 240L, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            C3423e.m7241a().m7243a("[GdCon] HB timer error", th2);
        }
    }

    /* renamed from: e */
    private boolean m7187e() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.f5372j;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            C3423e.m7241a().m7242a("[GdCon] HB restart, cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return zCancel;
        }
    }

    /* renamed from: f */
    private void m7189f() {
        try {
            if (this.f5369g != null) {
                m7187e();
                this.f5369g.close();
                this.f5369g = null;
            }
        } catch (Throwable th2) {
            C3423e.m7241a().m7246b(th2);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ int m7190g(C3419a c3419a) {
        int i11 = c3419a.f5370h;
        c3419a.f5370h = i11 - 1;
        return i11;
    }

    /* renamed from: b */
    public void m7193b() {
        this.f5364b.execute(new Runnable() { // from class: cn.fly.mgs.a.a.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C3479DH.requester(FlySDK.getContext()).getIPAddressStrict().request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.a.2.1
                        @Override // cn.fly.tools.utils.C3479DH.DHResponder
                        public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                            try {
                                if (C3419a.this.f5369g != null) {
                                    C3419a.this.f5369g.close();
                                    C3419a.this.f5369g = null;
                                }
                                C3419a.this.f5369g = new Socket(dHResponse.getIPAddressStrict(), 59898);
                                if (C3419a.this.f5369g.isConnected()) {
                                    C3419a.this.f5370h = 5;
                                    C3423e.m7241a().m7242a("[GdCon] clientSocket connected");
                                    try {
                                        String packageName = FlySDK.getContext().getPackageName();
                                        OutputStream outputStream = C3419a.this.f5369g.getOutputStream();
                                        outputStream.write(("lg_" + packageName).getBytes("utf-8"));
                                        outputStream.flush();
                                    } catch (Throwable th2) {
                                        C3423e.m7241a().m7246b(th2);
                                    }
                                    C3419a.this.m7185d();
                                    InputStream inputStream = C3419a.this.f5369g.getInputStream();
                                    while (C3419a.this.f5369g.isConnected() && !C3419a.this.f5369g.isClosed()) {
                                        byte[] bArr = new byte[1024];
                                        int i11 = inputStream.read(bArr);
                                        if (i11 == -1) {
                                            C3423e.m7241a().m7242a("[GdCon] client received server disconnect");
                                            C3419a.this.m7179a(false);
                                        } else {
                                            String str = new String(bArr, 0, i11);
                                            C3423e.m7241a().m7242a("[GdCon] client received server msg: " + str);
                                            if ("chk".equals(str)) {
                                                try {
                                                    String packageName2 = FlySDK.getContext().getPackageName();
                                                    OutputStream outputStream2 = C3419a.this.f5369g.getOutputStream();
                                                    outputStream2.write(("chk_cb_" + packageName2).getBytes("utf-8"));
                                                    outputStream2.flush();
                                                    C3423e.m7241a().m7242a("[GdCon] client send alive check msg callback to server: chk_cb_" + packageName2);
                                                } catch (Throwable th3) {
                                                    C3423e.m7241a().m7246b(th3);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (SocketException e11) {
                                C3423e.m7241a().m7242a("[GdCon] client received socket exception: " + e11.getMessage());
                                C3423e.m7241a().m7244a(e11);
                                C3419a.this.m7179a(true);
                            }
                        }
                    });
                } catch (Throwable th2) {
                    C3423e.m7241a().m7242a("[GdCon] clientSocket exception: " + th2.getMessage());
                    C3423e.m7241a().m7244a(th2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private C3419a() {
    }

    /* renamed from: a */
    public static C3419a m7173a() {
        return f5363a;
    }

    /* renamed from: a */
    public void m7192a(final BlockingQueue<Boolean> blockingQueue) {
        this.f5364b.execute(new Runnable() { // from class: cn.fly.mgs.a.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
                    serverSocketChannelOpen.configureBlocking(false);
                    try {
                        serverSocketChannelOpen.socket().bind(new InetSocketAddress(59898));
                        C3423e.m7241a().m7242a("[GdCon] registerServerSocket success");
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
                                        int i11 = socketChannel.read(byteBufferAllocate);
                                        C3423e.m7241a().m7242a("[GdCon] serverSocket received bytes:" + i11);
                                        if (i11 > 0) {
                                            String str = new String(byteBufferAllocate.array(), 0, i11);
                                            C3423e.m7241a().m7242a("[GdCon] serverSocket received msg:" + str);
                                            if (!"p".equals(str)) {
                                                if (str.startsWith("lg_")) {
                                                    try {
                                                        int port = ((InetSocketAddress) socketChannel.socket().getRemoteSocketAddress()).getPort();
                                                        String strSubstring = str.substring(3);
                                                        C3419a.this.f5367e.put(Integer.valueOf(port), strSubstring);
                                                        C3419a.this.f5368f.put(Integer.valueOf(port), next);
                                                        C3421c.m7200a().m7231b(strSubstring);
                                                    } catch (Throwable th2) {
                                                        C3423e.m7241a().m7244a(th2);
                                                    }
                                                } else if (str.startsWith("chk_cb_")) {
                                                    C3419a.this.m7178a(str.substring(7));
                                                }
                                            }
                                        } else {
                                            try {
                                                int port2 = ((InetSocketAddress) socketChannel.socket().getRemoteSocketAddress()).getPort();
                                                String str2 = (String) C3419a.this.f5367e.remove(Integer.valueOf(port2));
                                                C3419a.this.f5368f.remove(Integer.valueOf(port2));
                                                C3423e.m7241a().m7242a("[GdCon] serverSocket received client disconnect pkg: " + str2);
                                                C3421c.m7200a().m7229a(str2, false);
                                            } catch (Throwable th3) {
                                                C3423e.m7241a().m7244a(th3);
                                            }
                                            try {
                                                socketChannel.close();
                                            } catch (Throwable th4) {
                                                C3423e.m7241a().m7244a(th4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused) {
                        C3423e.m7241a().m7242a("[GdCon] registerServerSocket failed");
                        blockingQueue.offer(Boolean.FALSE);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th5) {
                    C3423e.m7241a().m7242a("[GdCon] serverSocket exception: " + th5.getMessage());
                    C3423e.m7241a().m7246b(th5);
                    C3419a.this.m7182c();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7178a(String str) {
        LinkedBlockingQueue<Boolean> linkedBlockingQueueRemove = this.f5366d.remove(str);
        if (linkedBlockingQueueRemove != null) {
            linkedBlockingQueueRemove.offer(Boolean.TRUE);
        }
    }

    /* renamed from: a */
    public int m7191a(String str, LinkedBlockingQueue linkedBlockingQueue) {
        int i11 = 0;
        for (Map.Entry<Integer, String> entry : this.f5367e.entrySet()) {
            if (entry.getValue().equals(str) && entry.getKey() != null) {
                this.f5366d.put(str, linkedBlockingQueue);
                SelectionKey selectionKey = this.f5368f.get(entry.getKey());
                if (selectionKey != null) {
                    i11 = m7180a(selectionKey) ? 1 : 2;
                }
            }
        }
        return i11;
    }

    /* renamed from: a */
    private boolean m7180a(SelectionKey selectionKey) {
        try {
            if (!selectionKey.isValid()) {
                return false;
            }
            ((SocketChannel) selectionKey.channel()).write(ByteBuffer.wrap("chk".getBytes("utf-8")));
            return true;
        } catch (Throwable th2) {
            C3423e.m7241a().m7244a(th2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7179a(final boolean z11) {
        C3423e.m7241a().m7242a("[GdCon] onServerDisconnect maxRegisterClientFailedCount: " + this.f5370h + ", isConnectException: " + z11);
        m7189f();
        this.f5365c.execute(new Runnable() { // from class: cn.fly.mgs.a.a.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                } catch (Throwable th2) {
                    C3423e.m7241a().m7244a(th2);
                }
                if (C3421c.m7200a().m7232c()) {
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    C3419a.this.m7192a(linkedBlockingQueue);
                    try {
                        if (((Boolean) linkedBlockingQueue.take()).booleanValue()) {
                            C3421c.m7200a().m7229a((String) null, true);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } catch (Throwable th3) {
                        C3423e.m7241a().m7244a(th3);
                    }
                    C3423e.m7241a().m7244a(th2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
                if (C3419a.this.f5370h > 0) {
                    if (z11 && C3419a.this.f5370h < 5) {
                        try {
                            Thread.sleep((5 - C3419a.this.f5370h) * 1000);
                        } catch (Throwable unused) {
                        }
                    }
                    C3419a.m7190g(C3419a.this);
                    C3419a.this.m7193b();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
