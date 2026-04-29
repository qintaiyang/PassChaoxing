package cn.fly.mgs.p036a;

import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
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
public class C2820a {

    /* renamed from: a */
    private static C2820a f3414a = new C2820a();

    /* renamed from: b */
    private ExecutorService f3415b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    private ExecutorService f3416c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private ConcurrentHashMap<String, LinkedBlockingQueue<Boolean>> f3417d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private ConcurrentHashMap<Integer, String> f3418e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private ConcurrentHashMap<Integer, SelectionKey> f3419f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private Socket f3420g = null;

    /* renamed from: h */
    private int f3421h = 5;

    /* renamed from: i */
    private ScheduledExecutorService f3422i = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: j */
    private ScheduledFuture f3423j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3670c() {
        try {
            this.f3417d.clear();
            this.f3418e.clear();
            this.f3419f.clear();
        } catch (Throwable th) {
            C2824e.m3761a().m3766b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3673d() {
        try {
            m3675e();
            this.f3423j = this.f3422i.scheduleWithFixedDelay(new Runnable() { // from class: cn.fly.mgs.a.a.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        C2824e.m3761a().m3762a("[GdCon] p cli sct: " + C2820a.this.f3420g);
                        if (C2820a.this.f3420g != null && C2820a.this.f3420g.isConnected()) {
                            OutputStream outputStream = C2820a.this.f3420g.getOutputStream();
                            outputStream.write("p".getBytes());
                            outputStream.flush();
                        }
                    } catch (Throwable th) {
                        C2824e.m3761a().m3764a(th);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 0L, 240L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C2824e.m3761a().m3763a("[GdCon] HB timer error", th);
        }
    }

    /* renamed from: e */
    private boolean m3675e() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.f3423j;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            C2824e.m3761a().m3762a("[GdCon] HB restart, cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return zCancel;
        }
    }

    /* renamed from: f */
    private void m3677f() {
        try {
            if (this.f3420g != null) {
                m3675e();
                this.f3420g.close();
                this.f3420g = null;
            }
        } catch (Throwable th) {
            C2824e.m3761a().m3766b(th);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ int m3678g(C2820a c2820a) {
        int i2 = c2820a.f3421h;
        c2820a.f3421h = i2 - 1;
        return i2;
    }

    /* renamed from: b */
    public void m3681b() {
        this.f3415b.execute(new Runnable() { // from class: cn.fly.mgs.a.a.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    DH.requester(FlySDK.getContext()).getIPAddressStrict().request(new DH.DHResponder() { // from class: cn.fly.mgs.a.a.2.1
                        public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                            try {
                                if (C2820a.this.f3420g != null) {
                                    C2820a.this.f3420g.close();
                                    C2820a.this.f3420g = null;
                                }
                                C2820a.this.f3420g = new Socket(dHResponse.getIPAddressStrict(), 59898);
                                if (C2820a.this.f3420g.isConnected()) {
                                    C2820a.this.f3421h = 5;
                                    C2824e.m3761a().m3762a("[GdCon] clientSocket connected");
                                    try {
                                        String packageName = FlySDK.getContext().getPackageName();
                                        OutputStream outputStream = C2820a.this.f3420g.getOutputStream();
                                        outputStream.write(("lg_" + packageName).getBytes("utf-8"));
                                        outputStream.flush();
                                    } catch (Throwable th) {
                                        C2824e.m3761a().m3766b(th);
                                    }
                                    C2820a.this.m3673d();
                                    InputStream inputStream = C2820a.this.f3420g.getInputStream();
                                    while (C2820a.this.f3420g.isConnected() && !C2820a.this.f3420g.isClosed()) {
                                        byte[] bArr = new byte[1024];
                                        int i2 = inputStream.read(bArr);
                                        if (i2 == -1) {
                                            C2824e.m3761a().m3762a("[GdCon] client received server disconnect");
                                            C2820a.this.m3667a(false);
                                        } else {
                                            String str = new String(bArr, 0, i2);
                                            C2824e.m3761a().m3762a("[GdCon] client received server msg: " + str);
                                            if ("chk".equals(str)) {
                                                try {
                                                    String packageName2 = FlySDK.getContext().getPackageName();
                                                    OutputStream outputStream2 = C2820a.this.f3420g.getOutputStream();
                                                    outputStream2.write(("chk_cb_" + packageName2).getBytes("utf-8"));
                                                    outputStream2.flush();
                                                    C2824e.m3761a().m3762a("[GdCon] client send alive check msg callback to server: chk_cb_" + packageName2);
                                                } catch (Throwable th2) {
                                                    C2824e.m3761a().m3766b(th2);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (SocketException e2) {
                                C2824e.m3761a().m3762a("[GdCon] client received socket exception: " + e2.getMessage());
                                C2824e.m3761a().m3764a(e2);
                                C2820a.this.m3667a(true);
                            }
                        }
                    });
                } catch (Throwable th) {
                    C2824e.m3761a().m3762a("[GdCon] clientSocket exception: " + th.getMessage());
                    C2824e.m3761a().m3764a(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private C2820a() {
    }

    /* renamed from: a */
    public static C2820a m3661a() {
        return f3414a;
    }

    /* renamed from: a */
    public void m3680a(final BlockingQueue<Boolean> blockingQueue) {
        this.f3415b.execute(new Runnable() { // from class: cn.fly.mgs.a.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
                    serverSocketChannelOpen.configureBlocking(false);
                    try {
                        serverSocketChannelOpen.socket().bind(new InetSocketAddress(59898));
                        C2824e.m3761a().m3762a("[GdCon] registerServerSocket success");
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
                                        int i2 = socketChannel.read(byteBufferAllocate);
                                        C2824e.m3761a().m3762a("[GdCon] serverSocket received bytes:" + i2);
                                        if (i2 > 0) {
                                            String str = new String(byteBufferAllocate.array(), 0, i2);
                                            C2824e.m3761a().m3762a("[GdCon] serverSocket received msg:" + str);
                                            if (!"p".equals(str)) {
                                                if (str.startsWith("lg_")) {
                                                    try {
                                                        int port = ((InetSocketAddress) socketChannel.socket().getRemoteSocketAddress()).getPort();
                                                        String strSubstring = str.substring(3);
                                                        C2820a.this.f3418e.put(Integer.valueOf(port), strSubstring);
                                                        C2820a.this.f3419f.put(Integer.valueOf(port), next);
                                                        C2822c.m3691a().m3722b(strSubstring);
                                                    } catch (Throwable th) {
                                                        C2824e.m3761a().m3764a(th);
                                                    }
                                                } else if (str.startsWith("chk_cb_")) {
                                                    C2820a.this.m3666a(str.substring(7));
                                                }
                                            }
                                        } else {
                                            try {
                                                int port2 = ((InetSocketAddress) socketChannel.socket().getRemoteSocketAddress()).getPort();
                                                String str2 = (String) C2820a.this.f3418e.remove(Integer.valueOf(port2));
                                                C2820a.this.f3419f.remove(Integer.valueOf(port2));
                                                C2824e.m3761a().m3762a("[GdCon] serverSocket received client disconnect pkg: " + str2);
                                                C2822c.m3691a().m3720a(str2, false);
                                            } catch (Throwable th2) {
                                                C2824e.m3761a().m3764a(th2);
                                            }
                                            try {
                                                socketChannel.close();
                                            } catch (Throwable th3) {
                                                C2824e.m3761a().m3764a(th3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused) {
                        C2824e.m3761a().m3762a("[GdCon] registerServerSocket failed");
                        blockingQueue.offer(Boolean.FALSE);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th4) {
                    C2824e.m3761a().m3762a("[GdCon] serverSocket exception: " + th4.getMessage());
                    C2824e.m3761a().m3766b(th4);
                    C2820a.this.m3670c();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3666a(String str) {
        LinkedBlockingQueue<Boolean> linkedBlockingQueueRemove = this.f3417d.remove(str);
        if (linkedBlockingQueueRemove != null) {
            linkedBlockingQueueRemove.offer(Boolean.TRUE);
        }
    }

    /* renamed from: a */
    public int m3679a(String str, LinkedBlockingQueue linkedBlockingQueue) {
        int i2 = 0;
        for (Map.Entry<Integer, String> entry : this.f3418e.entrySet()) {
            if (entry.getValue().equals(str) && entry.getKey() != null) {
                this.f3417d.put(str, linkedBlockingQueue);
                SelectionKey selectionKey = this.f3419f.get(entry.getKey());
                if (selectionKey != null) {
                    i2 = m3668a(selectionKey) ? 1 : 2;
                }
            }
        }
        return i2;
    }

    /* renamed from: a */
    private boolean m3668a(SelectionKey selectionKey) {
        try {
            if (!selectionKey.isValid()) {
                return false;
            }
            ((SocketChannel) selectionKey.channel()).write(ByteBuffer.wrap("chk".getBytes("utf-8")));
            return true;
        } catch (Throwable th) {
            C2824e.m3761a().m3764a(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3667a(final boolean z) {
        C2824e.m3761a().m3762a("[GdCon] onServerDisconnect maxRegisterClientFailedCount: " + this.f3421h + ", isConnectException: " + z);
        m3677f();
        this.f3416c.execute(new Runnable() { // from class: cn.fly.mgs.a.a.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                } catch (Throwable th) {
                    C2824e.m3761a().m3764a(th);
                }
                if (C2822c.m3691a().m3723c()) {
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    C2820a.this.m3680a(linkedBlockingQueue);
                    try {
                        if (((Boolean) linkedBlockingQueue.take()).booleanValue()) {
                            C2822c.m3691a().m3720a((String) null, true);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } catch (Throwable th2) {
                        C2824e.m3761a().m3764a(th2);
                    }
                    C2824e.m3761a().m3764a(th);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
                if (C2820a.this.f3421h > 0) {
                    if (z && C2820a.this.f3421h < 5) {
                        try {
                            Thread.sleep((5 - C2820a.this.f3421h) * 1000);
                        } catch (Throwable unused) {
                        }
                    }
                    C2820a.m3678g(C2820a.this);
                    C2820a.this.m3681b();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
