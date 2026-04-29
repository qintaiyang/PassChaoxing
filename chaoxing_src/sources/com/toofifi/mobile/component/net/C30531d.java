package com.toofifi.mobile.component.net;

import a30.ApplicationC0064a;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30688d;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t20.C40132c;
import u20.C40428h;
import u20.C40430j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.net.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30531d {

    /* renamed from: h */
    public static BlockingQueue<C40132c> f116303h = new ArrayBlockingQueue(128);

    /* renamed from: i */
    public static int f116304i = 0;

    /* renamed from: a */
    public a f116305a = new a(this, null);

    /* renamed from: b */
    public int f116306b = 10000;

    /* renamed from: c */
    public c f116307c;

    /* renamed from: d */
    public b f116308d;

    /* renamed from: e */
    public String f116309e;

    /* renamed from: f */
    public Object f116310f;

    /* renamed from: g */
    public Thread f116311g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.d$a */
    public class a {

        /* renamed from: a */
        public SocketChannel f116312a;

        /* renamed from: b */
        public int f116313b;

        /* renamed from: c */
        public String f116314c;

        /* renamed from: d */
        public Lock f116315d;

        public a(C30531d c30531d) {
            this.f116312a = null;
            this.f116313b = 0;
            this.f116314c = "";
            this.f116315d = new ReentrantLock();
        }

        public /* synthetic */ a(C30531d c30531d, RunnableC30530c runnableC30530c) {
            this(c30531d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.d$b */
    public class b extends Thread {

        /* renamed from: a */
        int f116316a = 1;

        /* renamed from: a */
        String f116317a;

        /* renamed from: a */
        SocketChannel f116318a;

        /* JADX WARN: Removed duplicated region for block: B:59:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0031 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws IOException {
            boolean z11;
            StringBuilder sb2;
            String str;
            int i11;
            StringBuilder sb3;
            String str2;
            int i12;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(1024);
            Log.e("heartbeat_tcp", "ReadCmdThread() enter loop,client_socket=" + this.f116318a + ",break_frame_tag_data=" + byteBufferAllocate);
            int i13 = 0;
            loop0: while (1 == this.f116316a) {
                byteBufferAllocate.clear();
                byteBufferAllocate.position(0);
                byteBufferAllocate.limit(12);
                int i14 = 12;
                while (i14 > 0) {
                    try {
                        i12 = this.f116318a.read(byteBufferAllocate);
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        sb3 = new StringBuilder();
                        str2 = "ReadCmdThread()_1 call m_client_socket.read(break_frame_tag_data) failed,ip=";
                    }
                    if (-1 == i12) {
                        sb3 = new StringBuilder();
                        str2 = "ReadCmdThread()_1 call m_client_socket.read(break_frame_tag_data),-1 == readBytes,ip=";
                        sb3.append(str2);
                        sb3.append(this.f116317a);
                        Log.e("heartbeat_tcp", sb3.toString());
                        sb2 = new StringBuilder();
                        str = "ReadCmdThread()_1 is error,break loop,1 == tag_read_err,ip=";
                        break loop0;
                    }
                    i14 -= i12;
                }
                byteBufferAllocate.flip();
                byte[] bArrArray = byteBufferAllocate.array();
                if (bArrArray[0] == 0 && bArrArray[1] == 0 && bArrArray[2] == 0 && bArrArray[3] == 0 && bArrArray[4] == 0 && 1 == bArrArray[5]) {
                    i13 = ((bArrArray[9] & 255) << 24) | ((bArrArray[8] & 255) << 16) | ((bArrArray[7] & 255) << 8) | (bArrArray[6] & 255);
                    if (i13 <= 0 || i13 > 1024000) {
                        Log.e("heartbeat_tcp", "ReadCmdThread()_1 error,0 < pic_data_len = " + i13);
                        z11 = true;
                        if (true != z11) {
                        }
                    } else {
                        z11 = false;
                        if (true != z11) {
                        }
                    }
                } else {
                    z11 = true;
                    if (true != z11) {
                        byteBufferAllocate2.clear();
                        byteBufferAllocate2.position(0);
                        byteBufferAllocate2.limit(i13);
                        int i15 = i13;
                        while (i15 > 0) {
                            try {
                                i11 = this.f116318a.read(byteBufferAllocate2);
                            } catch (IOException e12) {
                                Log.e("heartbeat_tcp", "ReadCmdThread()_2-->call m_client_socket.read(heart_beat_data) caught IOException,ex_name=" + e12.toString() + ",ex_Message=" + e12.getMessage());
                                e12.printStackTrace();
                            }
                            if (-1 == i11) {
                                Log.e("heartbeat_tcp", "ReadCmdThread()_2-->call m_client_socket.read(heart_beat_data),-1 == readBytes,ip=" + this.f116317a);
                                sb2 = new StringBuilder();
                                str = "ReadCmdThread()_2 is error,break loop,1 == tag_read_err,ip=";
                                sb2.append(str);
                                sb2.append(this.f116317a);
                                Log.e("heartbeat_tcp", sb2.toString());
                                break loop0;
                            }
                            i15 -= i11;
                        }
                        if (ApplicationC0064a.m247b().f216a != null) {
                            ApplicationC0064a.m247b().f216a.m123771T(byteBufferAllocate2.array());
                        }
                    }
                }
            }
            Log.e("heartbeat_tcp", "ReadCmdThread() exit run,ip=" + this.f116317a);
        }

        public b(C30531d c30531d, String str, SocketChannel socketChannel) {
            this.f116317a = str;
            this.f116318a = socketChannel;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.d$c */
    public class c extends Thread {

        /* renamed from: a */
        int f116319a = 1;

        /* renamed from: a */
        String f116320a;

        /* renamed from: a */
        SocketChannel f116321a;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            StringBuilder sb2;
            String str;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0});
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
            Log.e("heartbeat_tcp", "SendCmdThread() enter loop.");
            while (true) {
                if (1 != this.f116319a) {
                    break;
                }
                try {
                    C40132c c40132c = (C40132c) C30531d.f116303h.take();
                    if (c40132c == null) {
                        continue;
                    } else {
                        if (1 == c40132c.f146261m) {
                            Log.e("heartbeat_tcp", "SendThread.run() exit,for accept stop_tag,remote_ip=" + this.f116320a);
                            C40430j.m164343f(c40132c);
                            break;
                        }
                        if (this.f116321a == null) {
                            sb2 = new StringBuilder();
                            str = "SendThread.run() exit, client_socket == null,remote_ip=";
                        } else {
                            System.arraycopy(C30688d.m124467f(c40132c.f146258j), 0, byteBufferWrap.array(), 6, 4);
                            byteBufferWrap.position(0);
                            byteBufferWrap.limit(12);
                            try {
                                this.f116321a.write(byteBufferWrap);
                                System.arraycopy(c40132c.f146259k, 0, byteBufferAllocate.array(), 0, c40132c.f146258j);
                                byteBufferAllocate.position(0);
                                byteBufferAllocate.limit(c40132c.f146258j);
                                try {
                                    this.f116321a.write(byteBufferAllocate);
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    sb2 = new StringBuilder();
                                    str = "SendCmdThread_2() write  cmd_data  ERROR,ip=";
                                }
                                C40430j.m164343f(c40132c);
                            } catch (Exception e12) {
                                e12.printStackTrace();
                                Log.e("heartbeat_tcp", "SendCmdThread_1() write  cmd_data_head  ERROR,ip=" + this.f116320a);
                                C40430j.m164343f(c40132c);
                                Log.e("heartbeat_tcp", "SendCmdThread_1() to checkAndReconnectTcp()");
                                C30531d.m123846f();
                            }
                        }
                        sb2.append(str);
                        sb2.append(this.f116320a);
                        Log.e("heartbeat_tcp", sb2.toString());
                        C40430j.m164343f(c40132c);
                    }
                } catch (InterruptedException e13) {
                    e13.printStackTrace();
                }
            }
            Log.e("heartbeat_tcp", "SendCmdThread() exit.");
        }

        public c(C30531d c30531d, String str, SocketChannel socketChannel) {
            this.f116320a = str;
            this.f116321a = socketChannel;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.d$d */
    public class d {

        /* renamed from: a */
        public SocketChannel f116322a;

        public d(C30531d c30531d) {
            this.f116322a = null;
        }

        public /* synthetic */ d(C30531d c30531d, RunnableC30530c runnableC30530c) {
            this(c30531d);
        }
    }

    /* renamed from: c */
    public int m123848c(String str) {
        int i11;
        if (str == null || str.isEmpty() || str.equals("0.0.0.0")) {
            Log.e("heartbeat_tcp", "openClientSocket() failed, server_ip=" + str + ",rstCode=1");
            return 1;
        }
        m123851j();
        SystemClock.sleep(80L);
        int[] iArr = {0};
        C30685a.m124438h("heartbeat_tcp", "createThreadToOpenClientSocket() enter. server_ip=" + str);
        Thread thread = this.f116311g;
        RunnableC30530c runnableC30530c = null;
        if (thread != null) {
            thread.interrupt();
            this.f116311g = null;
        }
        Thread thread2 = new Thread(new RunnableC30530c(this, iArr, str, 7890));
        this.f116311g = thread2;
        thread2.start();
        synchronized (this.f116310f) {
            try {
                this.f116310f.wait(C23470c.f86893b);
                i11 = iArr[0] != 0 ? 1 : 0;
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                i11 = 2;
            }
        }
        Thread thread3 = this.f116311g;
        if (thread3 != null) {
            thread3.interrupt();
        }
        Log.e("heartbeat_tcp", "createThreadToOpenClientSocket() exit. rstCode=" + i11);
        if (i11 != 0) {
            Log.e("heartbeat_tcp", "createTcpConnect() failed,server_ip=" + str + ",callCode=" + i11 + ",rstCode=2");
            return 2;
        }
        d dVar = new d(this, runnableC30530c);
        dVar.f116322a = null;
        this.f116305a.f116315d.lock();
        if (this.f116305a.f116312a != null) {
            dVar.f116322a = this.f116305a.f116312a;
            int i12 = this.f116305a.f116313b;
        }
        this.f116305a.f116315d.unlock();
        if (dVar.f116322a == null) {
            Log.e("heartbeat_tcp", "createTcpConnect() failed,server_ip=" + str + ",callCode=" + i11 + ",rstCode=3");
            return 3;
        }
        if (this.f116307c == null) {
            c cVar = new c(this, str, dVar.f116322a);
            this.f116307c = cVar;
            cVar.start();
        }
        if (this.f116308d == null) {
            b bVar = new b(this, str, dVar.f116322a);
            this.f116308d = bVar;
            bVar.start();
        }
        f116304i = 1;
        this.f116309e = str;
        C30685a.m124438h("heartbeat_tcp", "createTcpConnect() server_ip=" + str + ",tag_connected=1");
        return 0;
    }

    /* renamed from: a */
    public static int m123842a() {
        return f116304i;
    }

    /* renamed from: f */
    public static void m123846f() {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ApplicationC0064a.m247b().f216a.f116193X0.m123833c(str);
            ApplicationC0064a.m247b().f216a.f116195Y0.m123848c(str);
            ApplicationC0064a.m247b().f216a.m123749G0(str);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public static void m123847h(C40132c c40132c) {
        boolean zOffer = f116303h.offer(c40132c);
        if (zOffer) {
            return;
        }
        Log.e("heartbeat_tcp", "sendCmd() call HeartBeatTcpCmd_queue.offer(cmd) failed, bSuccess=" + zOffer);
        C40430j.m164343f(c40132c);
    }

    /* renamed from: g */
    public void m123849g(String str) throws IOException {
        String str2;
        Log.e("heartbeat_tcp", "exit() enter, ip=" + str);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.f116309e) || !this.f116309e.equals(str)) {
            str2 = "exit() failed, ip=" + str + ", connected_ip=" + this.f116309e;
        } else {
            Log.e("heartbeat_tcp", "exit() call closeClientSocket().");
            m123850i();
            c cVar = this.f116307c;
            if (cVar != null) {
                Log.e("heartbeat_tcp", "SendCmdThread.exit() enter");
                Log.e("heartbeat_tcp", "SendCmdThread.stopThread() enter");
                cVar.f116319a = 0;
                C40132c c40132cM164339b = C40430j.m164339b();
                Log.e("heartbeat_tcp", "SendCmdThread.sendStopData() enter,ip=" + cVar.f116320a);
                if (c40132cM164339b == null) {
                    Log.e("heartbeat_tcp", "SendCmdThread.sendStopData() call allocateGeneralCmdInfoObj() failed,ip=" + cVar.f116320a);
                } else {
                    c40132cM164339b.f146261m = 1;
                    if (!f116303h.offer(c40132cM164339b)) {
                        Log.e("heartbeat_tcp", "SendCmdThread.sendStopData() call generalTcpCmd_queue.offer() error");
                        C40430j.m164343f(c40132cM164339b);
                    }
                }
                SystemClock.sleep(50L);
                Log.e("heartbeat_tcp", "SendCmdThread.clearQueue() enter,ip=" + cVar.f116320a);
                while (f116303h.size() > 0) {
                    C40132c c40132c = (C40132c) f116303h.poll();
                    if (c40132c != null) {
                        C40430j.m164343f(c40132c);
                    }
                }
                this.f116307c = null;
            }
            b bVar = this.f116308d;
            if (bVar != null) {
                Log.e("heartbeat_tcp", "ReadCmdThread() call exit(),ip=" + bVar.f116317a);
                bVar.f116316a = 0;
                this.f116308d = null;
            }
            f116304i = 0;
            this.f116309e = null;
            str2 = "exit() exit.";
        }
        Log.e("heartbeat_tcp", str2);
    }

    /* renamed from: i */
    public final void m123850i() throws IOException {
        Log.e("heartbeat_tcp", "closeClientSocket() enter called by who=" + C30685a.m124451u(2));
        this.f116305a.f116315d.lock();
        if (this.f116305a.f116312a != null) {
            try {
                this.f116305a.f116312a.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        this.f116305a.f116312a = null;
        a aVar = this.f116305a;
        aVar.f116314c = "";
        aVar.f116315d.unlock();
        Log.e("heartbeat_tcp", "closeClientSocket() exit.");
    }

    /* renamed from: j */
    public void m123851j() {
        Log.e("heartbeat_tcp", "exit() connected_ip=" + this.f116309e);
        m123849g(this.f116309e);
    }

    public C30531d() {
        new ArrayBlockingQueue(4);
        this.f116309e = null;
        this.f116310f = 0;
        this.f116311g = null;
    }

    /* renamed from: b */
    public static int m123843b(C30531d c30531d, String str, int i11) throws IOException {
        c30531d.m123850i();
        InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i11);
        int i12 = 0;
        C30685a.m124438h("server_ip=" + str + ",port=" + i11, new Object[0]);
        c30531d.f116305a.f116315d.lock();
        try {
            SocketChannel socketChannelOpen = SocketChannel.open();
            socketChannelOpen.socket().setReuseAddress(true);
            socketChannelOpen.socket().setTcpNoDelay(true);
            socketChannelOpen.socket().setTrafficClass(4);
            if (socketChannelOpen.connect(inetSocketAddress)) {
                c30531d.f116305a.f116312a = socketChannelOpen;
                a aVar = c30531d.f116305a;
                aVar.f116314c = str;
                int i13 = aVar.f116313b + 1;
                aVar.f116313b = i13;
                if (c30531d.f116306b < i13) {
                    aVar.f116313b = 1;
                }
            } else {
                i12 = 1;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C30685a.m124438h("openClientSocket() failed, e=" + e11.toString(), new Object[0]);
            i12 = 2;
        }
        c30531d.f116305a.f116315d.unlock();
        return i12;
    }
}
