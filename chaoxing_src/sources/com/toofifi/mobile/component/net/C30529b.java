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
import u20.C40430j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.net.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30529b {

    /* renamed from: h */
    public static BlockingQueue<C40132c> f116279h = new ArrayBlockingQueue(128);

    /* renamed from: i */
    public static int f116280i = 0;

    /* renamed from: a */
    public a f116281a = new a(this, null);

    /* renamed from: b */
    public int f116282b = 10000;

    /* renamed from: c */
    public c f116283c;

    /* renamed from: d */
    public b f116284d;

    /* renamed from: e */
    public String f116285e;

    /* renamed from: f */
    public Object f116286f;

    /* renamed from: g */
    public Thread f116287g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.b$a */
    public class a {

        /* renamed from: a */
        public SocketChannel f116288a;

        /* renamed from: b */
        public int f116289b;

        /* renamed from: c */
        public String f116290c;

        /* renamed from: d */
        public Lock f116291d;

        public a(C30529b c30529b) {
            this.f116288a = null;
            this.f116289b = 0;
            this.f116290c = "";
            this.f116291d = new ReentrantLock();
        }

        public /* synthetic */ a(C30529b c30529b, RunnableC30528a runnableC30528a) {
            this(c30529b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.b$b */
    public class b extends Thread {

        /* renamed from: a */
        int f116292a = 1;

        /* renamed from: a */
        String f116293a;

        /* renamed from: a */
        SocketChannel f116294a;

        /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0031 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws InterruptedException, IOException {
            boolean z11;
            StringBuilder sb2;
            String str;
            int i11;
            StringBuilder sb3;
            String str2;
            int i12;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(1024);
            Log.e("ClientCmdTcpThreadMgr", "ReadCmdThread() enter loop,client_socket=" + this.f116294a + ",break_frame_tag_data=" + byteBufferAllocate);
            int i13 = 0;
            loop0: while (1 == this.f116292a) {
                byteBufferAllocate.clear();
                byteBufferAllocate.position(0);
                byteBufferAllocate.limit(12);
                int i14 = 12;
                while (i14 > 0) {
                    try {
                        i12 = this.f116294a.read(byteBufferAllocate);
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        sb3 = new StringBuilder();
                        str2 = "ReadCmdThread()_1 call m_client_socket.read(break_frame_tag_data) failed,ip=";
                    }
                    if (-1 == i12) {
                        sb3 = new StringBuilder();
                        str2 = "ReadCmdThread()_1 call m_client_socket.read(break_frame_tag_data),-1 == readBytes,ip=";
                        sb3.append(str2);
                        sb3.append(this.f116293a);
                        Log.e("ClientCmdTcpThreadMgr", sb3.toString());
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
                        Log.e("ClientCmdTcpThreadMgr", "ReadCmdThread()_1 error,0 < pic_data_len = " + i13);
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
                                i11 = this.f116294a.read(byteBufferAllocate2);
                            } catch (IOException e12) {
                                Log.e("ClientCmdTcpThreadMgr", "ReadCmdThread()_2-->call m_client_socket.read(heart_beat_data) caught IOException,ex_name=" + e12.toString() + ",ex_Message=" + e12.getMessage());
                                e12.printStackTrace();
                            }
                            if (-1 == i11) {
                                Log.e("ClientCmdTcpThreadMgr", "ReadCmdThread()_2-->call m_client_socket.read(heart_beat_data),-1 == readBytes,ip=" + this.f116293a);
                                sb2 = new StringBuilder();
                                str = "ReadCmdThread()_2 is error,break loop,1 == tag_read_err,ip=";
                                sb2.append(str);
                                sb2.append(this.f116293a);
                                Log.e("ClientCmdTcpThreadMgr", sb2.toString());
                                break loop0;
                            }
                            i15 -= i11;
                        }
                        int iM124464c = C30688d.m124464c(byteBufferAllocate2.array(), 3, 2);
                        if (ApplicationC0064a.m247b().f216a != null) {
                            if (162 == iM124464c) {
                                ApplicationC0064a.m247b().f216a.m123775V(byteBufferAllocate2.array(), this.f116293a);
                            } else {
                                ApplicationC0064a.m247b().f216a.m123773U(byteBufferAllocate2.array(), i13, this.f116293a);
                            }
                        }
                    }
                }
            }
            Log.e("ClientCmdTcpThreadMgr", "ReadCmdThread() exit run,ip=" + this.f116293a);
        }

        public b(C30529b c30529b, String str, SocketChannel socketChannel) {
            this.f116293a = str;
            this.f116294a = socketChannel;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.b$c */
    public class c extends Thread {

        /* renamed from: a */
        int f116295a = 1;

        /* renamed from: a */
        String f116296a;

        /* renamed from: a */
        SocketChannel f116297a;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0});
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
            Log.e("ClientCmdTcpThreadMgr", "SendCmdThread() enter loop.");
            while (true) {
                if (1 != this.f116295a) {
                    break;
                }
                try {
                    C40132c c40132c = (C40132c) C30529b.f116279h.take();
                    if (c40132c == null) {
                        continue;
                    } else {
                        if (1 == c40132c.f146261m) {
                            C30685a.m124438h("ClientCmdTcpThreadMgr", "SendThread.run() exit,for accept stop_tag,remote_ip=" + this.f116296a);
                            C40430j.m164343f(c40132c);
                            break;
                        }
                        if (this.f116297a == null) {
                            C30685a.m124438h("ClientCmdTcpThreadMgr", "SendThread.run() exit, client_socket == null,remote_ip=" + this.f116296a);
                        } else {
                            System.arraycopy(C30688d.m124467f(c40132c.f146258j), 0, byteBufferWrap.array(), 6, 4);
                            byteBufferWrap.position(0);
                            byteBufferWrap.limit(12);
                            try {
                                this.f116297a.write(byteBufferWrap);
                                System.arraycopy(c40132c.f146259k, 0, byteBufferAllocate.array(), 0, c40132c.f146258j);
                                byteBufferAllocate.position(0);
                                byteBufferAllocate.limit(c40132c.f146258j);
                                try {
                                    this.f116297a.write(byteBufferAllocate);
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread_2() write  cmd_data  ERROR,ip=" + this.f116296a);
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                                C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread_1() write  cmd_data_head  ERROR,ip=" + this.f116296a);
                            }
                        }
                        C40430j.m164343f(c40132c);
                    }
                } catch (InterruptedException e13) {
                    e13.printStackTrace();
                }
            }
            Log.e("ClientCmdTcpThreadMgr", "SendCmdThread() exit.");
        }

        public c(C30529b c30529b, String str, SocketChannel socketChannel) {
            this.f116296a = str;
            this.f116297a = socketChannel;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.b$d */
    public class d {

        /* renamed from: a */
        public SocketChannel f116298a;

        public d(C30529b c30529b) {
            this.f116298a = null;
        }

        public /* synthetic */ d(C30529b c30529b, RunnableC30528a runnableC30528a) {
            this(c30529b);
        }
    }

    /* renamed from: c */
    public int m123833c(String str) {
        int i11;
        if (str == null || str.isEmpty() || str.equals("0.0.0.0")) {
            C30685a.m124438h("ClientCmdTcpThreadMgr", "openClientSocket() failed, server_ip=" + str + ",rstCode=1");
            return 1;
        }
        m123836i();
        SystemClock.sleep(80L);
        int[] iArr = {1};
        Log.e("ClientCmdTcpThreadMgr", "createThreadToOpenClientSocket() enter. server_ip=" + str);
        Thread thread = this.f116287g;
        RunnableC30528a runnableC30528a = null;
        if (thread != null) {
            thread.interrupt();
            this.f116287g = null;
        }
        Thread thread2 = new Thread(new RunnableC30528a(this, iArr, str, 7889));
        this.f116287g = thread2;
        thread2.start();
        synchronized (this.f116286f) {
            try {
                this.f116286f.wait(C23470c.f86893b);
                i11 = iArr[0] != 0 ? 1 : 0;
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                i11 = 2;
            }
        }
        Thread thread3 = this.f116287g;
        if (thread3 != null) {
            thread3.interrupt();
        }
        Log.e("ClientCmdTcpThreadMgr", "createThreadToOpenClientSocket() exit. rstCode=" + i11);
        if (i11 != 0) {
            C30685a.m124438h("ClientCmdTcpThreadMgr", "createTcpConnect() failed,server_ip=" + str + ",callCode=" + i11 + ",rstCode=2");
            return 2;
        }
        d dVar = new d(this, runnableC30528a);
        dVar.f116298a = null;
        this.f116281a.f116291d.lock();
        if (this.f116281a.f116288a != null) {
            dVar.f116298a = this.f116281a.f116288a;
            int i12 = this.f116281a.f116289b;
        }
        this.f116281a.f116291d.unlock();
        if (dVar.f116298a == null) {
            C30685a.m124438h("ClientCmdTcpThreadMgr", "createTcpConnect() failed,server_ip=" + str + ",callCode=" + i11 + ",rstCode=3");
            return 3;
        }
        c cVar = new c(this, str, dVar.f116298a);
        this.f116283c = cVar;
        cVar.start();
        b bVar = new b(this, str, dVar.f116298a);
        this.f116284d = bVar;
        bVar.start();
        f116280i = 1;
        this.f116285e = str;
        C30685a.m124438h("ClientCmdTcpThreadMgr", "createTcpConnect() server_ip=" + str + ",tag_connected=1");
        return 0;
    }

    /* renamed from: a */
    public static int m123828a() {
        return f116280i;
    }

    /* renamed from: h */
    public static void m123832h(C40132c c40132c) {
        boolean zOffer = f116279h.offer(c40132c);
        if (zOffer) {
            return;
        }
        C30685a.m124438h("ClientCmdTcpThreadMgr", "sendCmd() call BasicSendTcpCmd_queue.offer(cmd) failed, bSuccess=" + zOffer);
        C40430j.m164343f(c40132c);
    }

    /* renamed from: f */
    public final void m123834f() throws IOException {
        Log.i("ClientCmdTcpThreadMgr", "closeClientSocket() called by who=" + C30685a.m124451u(2));
        this.f116281a.f116291d.lock();
        if (this.f116281a.f116288a != null) {
            try {
                this.f116281a.f116288a.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        this.f116281a.f116288a = null;
        a aVar = this.f116281a;
        aVar.f116290c = "";
        aVar.f116291d.unlock();
        Log.e("ClientCmdTcpThreadMgr", "closeClientSocket() exit.");
    }

    /* renamed from: i */
    public void m123836i() {
        Log.e("ClientCmdTcpThreadMgr", "exit() connected_ip=" + this.f116285e);
        m123835g(this.f116285e);
    }

    public C30529b() {
        new ArrayBlockingQueue(4);
        this.f116285e = null;
        this.f116286f = 0;
        this.f116287g = null;
    }

    /* renamed from: b */
    public static int m123829b(C30529b c30529b, String str, int i11) throws IOException {
        c30529b.m123834f();
        InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i11);
        int i12 = 0;
        C30685a.m124438h("server_ip=" + str + ",port=" + i11, new Object[0]);
        c30529b.f116281a.f116291d.lock();
        try {
            SocketChannel socketChannelOpen = SocketChannel.open();
            socketChannelOpen.socket().setReuseAddress(true);
            socketChannelOpen.socket().setTcpNoDelay(true);
            socketChannelOpen.socket().setTrafficClass(4);
            if (socketChannelOpen.connect(inetSocketAddress)) {
                c30529b.f116281a.f116288a = socketChannelOpen;
                a aVar = c30529b.f116281a;
                aVar.f116290c = str;
                int i13 = aVar.f116289b + 1;
                aVar.f116289b = i13;
                if (c30529b.f116282b < i13) {
                    aVar.f116289b = 1;
                }
            } else {
                i12 = 1;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            i12 = 2;
        }
        c30529b.f116281a.f116291d.unlock();
        return i12;
    }

    /* renamed from: g */
    public void m123835g(String str) throws IOException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f116285e) && this.f116285e.equals(str)) {
            m123834f();
            c cVar = this.f116283c;
            if (cVar != null) {
                C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread.exit() enter");
                C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread.stopThread() enter");
                cVar.f116295a = 0;
                C40132c c40132cM164339b = C40430j.m164339b();
                C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread.sendStopData() enter,ip=" + cVar.f116296a);
                if (c40132cM164339b == null) {
                    C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread.sendStopData() call allocateGeneralCmdInfoObj() failed,ip=" + cVar.f116296a);
                } else {
                    c40132cM164339b.f146261m = 1;
                    if (!f116279h.offer(c40132cM164339b)) {
                        C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread.sendStopData() call generalTcpCmd_queue.offer() error");
                        C40430j.m164343f(c40132cM164339b);
                    }
                }
                SystemClock.sleep(50L);
                C30685a.m124438h("ClientCmdTcpThreadMgr", "SendCmdThread.clearQueue() enter,ip=" + cVar.f116296a);
                while (f116279h.size() > 0) {
                    C40132c c40132c = (C40132c) f116279h.poll();
                    if (c40132c != null) {
                        C40430j.m164343f(c40132c);
                    }
                }
                this.f116283c = null;
            }
            b bVar = this.f116284d;
            if (bVar != null) {
                Log.e("ClientCmdTcpThreadMgr", "ReadCmdThread() call exit(),ip=" + bVar.f116293a);
                bVar.f116292a = 0;
                this.f116284d = null;
            }
            f116280i = 0;
            this.f116285e = null;
            return;
        }
        Log.e("ClientCmdTcpThreadMgr", "exit() failed, ip=" + str + ", connected_ip=" + this.f116285e);
    }
}
