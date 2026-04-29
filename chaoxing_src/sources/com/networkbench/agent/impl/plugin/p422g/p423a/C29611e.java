package com.networkbench.agent.impl.plugin.p422g.p423a;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29611e implements InterfaceC29610d {

    /* renamed from: a */
    public static final int f111832a = -3;

    /* renamed from: b */
    public static final int f111833b = -2;

    /* renamed from: c */
    public static final int f111834c = -4;

    /* renamed from: d */
    public static final int f111835d = -1;

    /* renamed from: e */
    public String f111836e = "";

    /* renamed from: f */
    private final String f111837f;

    /* renamed from: g */
    private final int f111838g;

    /* renamed from: h */
    private final int f111839h;

    /* renamed from: i */
    private final a f111840i;

    /* renamed from: j */
    private boolean f111841j;

    /* renamed from: k */
    private InterfaceC29609c f111842k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.g.a.e$a */
    public interface a {
        /* renamed from: a */
        void mo119094a(b bVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.g.a.e$b */
    public static final class b {

        /* renamed from: a */
        public final int f111843a;

        /* renamed from: b */
        public final String f111844b;

        /* renamed from: c */
        public final int f111845c;

        /* renamed from: d */
        public final int f111846d;

        /* renamed from: e */
        public final int f111847e;

        /* renamed from: f */
        public final int f111848f;

        /* renamed from: g */
        public final int f111849g;

        /* renamed from: h */
        public final int f111850h;

        /* renamed from: i */
        public final String f111851i;

        public String toString() {
            return String.format("code:%d, ip:%s, maxtime:%d, mintime:%d, avgtime:%d, stddevtime:%d, count:%d, dropped:%d", Integer.valueOf(this.f111843a), this.f111844b, Integer.valueOf(this.f111845c), Integer.valueOf(this.f111846d), Integer.valueOf(this.f111847e), Integer.valueOf(this.f111848f), Integer.valueOf(this.f111849g), Integer.valueOf(this.f111850h));
        }

        public b(String str, int i11, String str2, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f111843a = i11;
            this.f111844b = str2;
            this.f111845c = i12;
            this.f111846d = i13;
            this.f111847e = i14;
            this.f111848f = i15;
            this.f111849g = i16;
            this.f111850h = i17;
            this.f111851i = str;
        }
    }

    /* renamed from: a */
    public static InterfaceC29610d m119116a(String str, InterfaceC29609c interfaceC29609c, a aVar) {
        return m119115a(str, 80, 3, interfaceC29609c, aVar);
    }

    /* renamed from: a */
    public static InterfaceC29610d m119115a(String str, int i11, int i12, InterfaceC29609c interfaceC29609c, a aVar) {
        C29611e c29611e = new C29611e(str, i11, i12, interfaceC29609c, aVar);
        c29611e.m119119b();
        return c29611e;
    }

    /* renamed from: b */
    private void m119119b() {
        String hostAddress;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        try {
            try {
                try {
                    int i14 = 0;
                    hostAddress = InetAddress.getAllByName(this.f111837f)[0].getHostAddress();
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(hostAddress, this.f111838g);
                    this.f111842k.mo119113a("connect to " + hostAddress + Constants.COLON_SEPARATOR + this.f111838g);
                    iArr = new int[this.f111839h];
                    i11 = -1;
                    char c11 = 0;
                    i12 = 0;
                    i13 = 0;
                    while (i14 < this.f111839h && !this.f111841j) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            m119118a(inetSocketAddress, 5000);
                        } catch (IOException e11) {
                            this.f111836e = e11.getMessage();
                            this.f111842k.mo119113a(e11.getMessage());
                            c11 = e11 instanceof SocketTimeoutException ? (char) 65533 : (char) 65534;
                            i12++;
                        }
                        char c12 = c11;
                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                        if (c12 >= 0) {
                            i13 += iCurrentTimeMillis;
                        }
                        iArr[i14] = iCurrentTimeMillis;
                        try {
                            if (!this.f111841j && 100 > iCurrentTimeMillis && iCurrentTimeMillis > 0) {
                                Thread.sleep(100 - iCurrentTimeMillis);
                            }
                        } catch (Throwable th2) {
                            if (th2 instanceof InterruptedException) {
                                this.f111840i.mo119094a(null);
                            }
                        }
                        int i15 = i14;
                        i14++;
                        c11 = c12;
                        i11 = i15;
                    }
                } catch (Throwable unused) {
                }
            } catch (UnknownHostException e12) {
                this.f111836e = e12.getMessage();
                this.f111842k.mo119113a("Unknown host: " + this.f111837f);
                a aVar = this.f111840i;
                String str = this.f111836e;
                int i16 = this.f111839h;
                aVar.mo119094a(new b(str, -4, "", 0, 0, 0, 0, i16, i16));
            }
            if (i11 == -1) {
                this.f111840i.mo119094a(new b(this.f111836e, -1, hostAddress, 0, 0, 0, 0, 0, 0));
            } else {
                this.f111840i.mo119094a(m119117a(iArr, i11, hostAddress, i12, i13));
            }
        } catch (Throwable unused2) {
        }
    }

    private C29611e(String str, int i11, int i12, InterfaceC29609c interfaceC29609c, a aVar) {
        this.f111837f = str;
        this.f111838g = i11;
        this.f111839h = i12;
        this.f111840i = aVar;
        this.f111842k = interfaceC29609c;
    }

    /* renamed from: a */
    private b m119117a(int[] iArr, int i11, String str, int i12, int i13) {
        int i14 = 0;
        int i15 = 1000000;
        for (int i16 = 0; i16 <= i11; i16++) {
            int i17 = iArr[i16];
            if (i17 > i14) {
                i14 = i17;
            }
            if (i17 < i15) {
                i15 = i17;
            }
        }
        return new b(this.f111836e, 0, str, i14, i15, i13, 0, i11 + 1, i12);
    }

    /* renamed from: a */
    private void m119118a(InetSocketAddress inetSocketAddress, int i11) throws Throwable {
        Socket socket;
        Socket socket2 = null;
        try {
            try {
                socket = new Socket();
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            socket.connect(inetSocketAddress, i11);
            try {
                socket.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } catch (IOException e13) {
            e = e13;
            socket2 = socket;
            e.printStackTrace();
            throw e;
        } catch (Throwable th3) {
            th = th3;
            socket2 = socket;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    @Override // com.networkbench.agent.impl.plugin.p422g.p423a.InterfaceC29610d
    /* renamed from: a */
    public void mo119114a() {
        this.f111841j = true;
    }
}
