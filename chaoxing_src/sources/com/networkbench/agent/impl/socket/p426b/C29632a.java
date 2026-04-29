package com.networkbench.agent.impl.socket.p426b;

import com.networkbench.agent.impl.data.C29291l;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.socket.C29639h;
import com.networkbench.agent.impl.socket.C29640i;
import com.networkbench.agent.impl.socket.C29641j;
import com.networkbench.agent.impl.socket.InterfaceC29644m;
import com.networkbench.agent.impl.socket.p425a.C29629a;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29715z;
import com.taobao.accs.utl.BaseMonitor;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketImpl;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29632a extends SocketImpl implements InterfaceC29644m {

    /* renamed from: A */
    private static boolean f111926A = false;

    /* renamed from: D */
    private static Throwable f111927D = null;

    /* renamed from: a */
    private static Field f111929a = null;

    /* renamed from: b */
    private static Field f111930b = null;

    /* renamed from: c */
    private static Field f111931c = null;

    /* renamed from: d */
    private static Field f111932d = null;

    /* renamed from: e */
    private static final int f111933e = 0;

    /* renamed from: f */
    private static final int f111934f = 1;

    /* renamed from: g */
    private static final int f111935g = 2;

    /* renamed from: h */
    private static final int f111936h = 3;

    /* renamed from: i */
    private static final int f111937i = 4;

    /* renamed from: j */
    private static final int f111938j = 5;

    /* renamed from: k */
    private static final int f111939k = 6;

    /* renamed from: l */
    private static final int f111940l = 7;

    /* renamed from: m */
    private static final int f111941m = 8;

    /* renamed from: n */
    private static final int f111942n = 9;

    /* renamed from: o */
    private static final int f111943o = 10;

    /* renamed from: p */
    private static final int f111944p = 11;

    /* renamed from: q */
    private static final int f111945q = 12;

    /* renamed from: r */
    private static final int f111946r = 13;

    /* renamed from: s */
    private static final int f111947s = 14;

    /* renamed from: t */
    private static final int f111948t = 15;

    /* renamed from: u */
    private static final int f111949u = 16;

    /* renamed from: v */
    private static final int f111950v = 17;

    /* renamed from: w */
    private static final int f111951w = 18;

    /* renamed from: x */
    private static final int f111952x = 19;

    /* renamed from: y */
    private static final int f111953y = 20;

    /* renamed from: B */
    private int f111955B;

    /* renamed from: E */
    private SocketImpl f111957E;

    /* renamed from: G */
    private boolean f111958G;

    /* renamed from: z */
    private static Method[] f111954z = new Method[20];

    /* renamed from: F */
    private static final InterfaceC29242e f111928F = C29243f.m117462a();

    /* renamed from: C */
    private String f111956C = "";

    /* renamed from: H */
    private C29641j f111959H = new C29641j();

    /* renamed from: b */
    public static Throwable m119159b() {
        return f111927D;
    }

    /* renamed from: c */
    private Object m119160c(int i11, Object[] objArr) throws IOException {
        try {
            return m119155a(i11, objArr);
        } catch (IOException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            throw e12;
        } catch (Throwable th2) {
            throw new C29629a(th2);
        }
    }

    @Override // com.networkbench.agent.impl.socket.InterfaceC29644m
    /* renamed from: a */
    public void mo119154a(NBSTransactionState nBSTransactionState) {
        this.f111959H.m119172a(nBSTransactionState);
    }

    @Override // java.net.SocketImpl
    public void accept(SocketImpl socketImpl) throws IOException {
        m119160c(0, new Object[]{socketImpl});
    }

    @Override // java.net.SocketImpl
    public int available() throws IOException {
        Integer num = (Integer) m119160c(1, new Object[0]);
        if (num != null) {
            return num.intValue();
        }
        throw new C29629a("Received a null Integer");
    }

    @Override // java.net.SocketImpl
    public void close() throws IOException {
        m119160c(3, new Object[0]);
    }

    @Override // java.net.SocketImpl
    public final void connect(String str, int i11) throws IOException {
        C29291l c29291l = new C29291l();
        try {
            try {
                f111928F.mo117454a("connect(String host, int port) host:" + str + ", port:" + i11);
                long jCurrentTimeMillis = System.currentTimeMillis();
                c29291l.m117862b(str);
                c29291l.m117861b(i11);
                m119160c(6, new Object[]{str, Integer.valueOf(i11)});
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                this.f111955B = iCurrentTimeMillis;
                c29291l.m117865c(iCurrentTimeMillis);
            } catch (IOException e11) {
                c29291l.m117857a(-1);
                c29291l.mo117691d(e11.getMessage());
                throw e11;
            }
        } finally {
            if (c29291l.m117868d() != null && !C29709t.m120051d(c29291l.m117868d())) {
                Harvest.addSocketDatasInfo(c29291l);
            }
        }
    }

    @Override // java.net.SocketImpl
    public FileDescriptor getFileDescriptor() {
        return (FileDescriptor) m119158b(8, new Object[0]);
    }

    @Override // java.net.SocketImpl
    public InetAddress getInetAddress() {
        return (InetAddress) m119158b(9, new Object[0]);
    }

    @Override // java.net.SocketImpl
    public InputStream getInputStream() throws IOException {
        InputStream inputStream = (InputStream) m119160c(10, new Object[0]);
        if (inputStream == null) {
            return null;
        }
        try {
            f111928F.mo117454a("CustomPlainSocketImpl getInputStream time:" + System.currentTimeMillis());
            if (inputStream instanceof C29640i) {
                return inputStream;
            }
            this.f111959H.m119174a(false);
            return new C29640i(this.f111959H, inputStream);
        } catch (Throwable th2) {
            f111928F.mo117454a("getInputStream error:" + th2.getMessage());
            return inputStream;
        }
    }

    @Override // java.net.SocketImpl
    public int getLocalPort() {
        return ((Integer) m119158b(11, new Object[0])).intValue();
    }

    @Override // java.net.SocketImpl
    public OutputStream getOutputStream() throws IOException {
        OutputStream outputStream = (OutputStream) m119160c(12, new Object[0]);
        if (outputStream == null) {
            return null;
        }
        try {
            f111928F.mo117454a("customplainSocketImpl getOutputStream time:" + System.currentTimeMillis());
            return outputStream instanceof C29639h ? outputStream : new C29639h(this.f111959H, outputStream);
        } catch (Throwable th2) {
            f111928F.mo117454a("getOutputStream error:" + th2.getMessage());
            return outputStream;
        }
    }

    @Override // java.net.SocketImpl
    public int getPort() {
        return ((Integer) m119158b(13, new Object[0])).intValue();
    }

    @Override // java.net.SocketImpl
    public void shutdownInput() throws IOException {
        m119160c(17, new Object[0]);
    }

    @Override // java.net.SocketImpl
    public void shutdownOutput() throws IOException {
        m119160c(18, new Object[0]);
    }

    @Override // java.net.SocketImpl
    public boolean supportsUrgentData() {
        return ((Boolean) m119158b(19, new Object[0])).booleanValue();
    }

    static {
        boolean z11;
        Method[] methodArr;
        Class cls;
        String str = "port";
        int i11 = 20;
        try {
            f111929a = SocketImpl.class.getDeclaredField("address");
            f111930b = SocketImpl.class.getDeclaredField(IjkMediaPlayer.OnNativeInvokeListener.ARG_FD);
            f111931c = SocketImpl.class.getDeclaredField("localport");
            Field declaredField = SocketImpl.class.getDeclaredField("port");
            f111932d = declaredField;
            C29715z.m120097a((AccessibleObject) f111929a, new AccessibleObject[]{f111930b, f111931c, declaredField});
            f111954z[0] = SocketImpl.class.getDeclaredMethod("accept", SocketImpl.class);
            f111954z[1] = SocketImpl.class.getDeclaredMethod("available", null);
            methodArr = f111954z;
            cls = Integer.TYPE;
            z11 = false;
        } catch (NoSuchFieldException e11) {
            e = e11;
            z11 = false;
        } catch (NoSuchMethodException e12) {
            e = e12;
            z11 = false;
        } catch (SecurityException e13) {
            e = e13;
            z11 = false;
        } catch (Throwable th2) {
            th = th2;
            z11 = false;
        }
        try {
            methodArr[2] = SocketImpl.class.getDeclaredMethod(BaseMonitor.ALARM_POINT_BIND, InetAddress.class, cls);
            f111954z[3] = SocketImpl.class.getDeclaredMethod("close", null);
            f111954z[4] = SocketImpl.class.getDeclaredMethod("connect", InetAddress.class, cls);
            f111954z[5] = SocketImpl.class.getDeclaredMethod("connect", SocketAddress.class, cls);
            f111954z[6] = SocketImpl.class.getDeclaredMethod("connect", String.class, cls);
            f111954z[7] = SocketImpl.class.getDeclaredMethod("create", Boolean.TYPE);
            f111954z[8] = SocketImpl.class.getDeclaredMethod("getFileDescriptor", null);
            f111954z[9] = SocketImpl.class.getDeclaredMethod("getInetAddress", null);
            f111954z[10] = SocketImpl.class.getDeclaredMethod("getInputStream", null);
            f111954z[11] = SocketImpl.class.getDeclaredMethod("getLocalPort", null);
            f111954z[12] = SocketImpl.class.getDeclaredMethod("getOutputStream", null);
            f111954z[13] = SocketImpl.class.getDeclaredMethod("getPort", null);
            f111954z[14] = SocketImpl.class.getDeclaredMethod("listen", cls);
            f111954z[15] = SocketImpl.class.getDeclaredMethod("sendUrgentData", cls);
            f111954z[16] = SocketImpl.class.getDeclaredMethod("setPerformancePreferences", cls, cls, cls);
            f111954z[17] = SocketImpl.class.getDeclaredMethod("shutdownInput", null);
            f111954z[18] = SocketImpl.class.getDeclaredMethod("shutdownOutput", null);
            f111954z[19] = SocketImpl.class.getDeclaredMethod("supportsUrgentData", null);
            C29715z.m120099a(f111954z);
            f111926A = true;
        } catch (NoSuchFieldException e14) {
            e = e14;
            f111926A = z11;
            if (f111929a == null) {
                str = "address";
            } else if (f111930b == null) {
                str = IjkMediaPlayer.OnNativeInvokeListener.ARG_FD;
            } else if (f111931c == null) {
                str = "localport";
            } else if (f111932d != null) {
                str = "unknown";
            }
            m119156a(new C29629a("No such field: " + str, e));
        } catch (NoSuchMethodException e15) {
            e = e15;
            f111926A = z11;
            int i12 = 0;
            while (true) {
                if (i12 >= 20) {
                    break;
                }
                if (f111954z[i12] == null) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
            m119156a(new C29629a("Bad method: " + i11, e));
        } catch (SecurityException e16) {
            e = e16;
            f111926A = z11;
            m119156a(e);
        } catch (Throwable th3) {
            th = th3;
            f111926A = z11;
            m119156a(th);
        }
    }

    /* renamed from: a */
    public static boolean m119157a() {
        return f111926A;
    }

    /* renamed from: b */
    private <T> T m119158b(int i11, Object[] objArr) {
        try {
            return (T) m119155a(i11, objArr);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Throwable th2) {
            throw new C29629a(th2);
        }
    }

    /* renamed from: d */
    private void m119161d() throws IllegalAccessException, IllegalArgumentException {
        try {
            f111929a.set(this.f111957E, ((SocketImpl) this).address);
            f111930b.set(this.f111957E, ((SocketImpl) this).fd);
            f111931c.setInt(this.f111957E, ((SocketImpl) this).localport);
            f111932d.setInt(this.f111957E, ((SocketImpl) this).port);
        } catch (IllegalAccessException | IllegalArgumentException unused) {
        }
    }

    /* renamed from: e */
    private void m119162e() {
        try {
            ((SocketImpl) this).address = (InetAddress) f111929a.get(this.f111957E);
            ((SocketImpl) this).fd = (FileDescriptor) f111930b.get(this.f111957E);
            ((SocketImpl) this).localport = f111931c.getInt(this.f111957E);
            ((SocketImpl) this).port = f111932d.getInt(this.f111957E);
        } catch (IllegalAccessException e11) {
            throw new C29629a(e11);
        } catch (IllegalArgumentException e12) {
            throw new C29629a(e12);
        }
    }

    @Override // java.net.SocketOptions
    public Object getOption(int i11) throws SocketException {
        return this.f111957E.getOption(i11);
    }

    @Override // java.net.SocketOptions
    public void setOption(int i11, Object obj) throws SocketException {
        this.f111957E.setOption(i11, obj);
    }

    @Override // java.net.SocketImpl
    public String toString() {
        return this.f111957E.toString();
    }

    public C29632a(SocketImpl socketImpl) {
        if (socketImpl != null) {
            this.f111957E = socketImpl;
            m119162e();
            return;
        }
        throw new NullPointerException("delegate was null");
    }

    /* renamed from: a */
    private static void m119156a(Throwable th2) {
        f111927D = th2;
    }

    @Override // java.net.SocketImpl
    public void bind(InetAddress inetAddress, int i11) throws IOException {
        m119160c(2, new Object[]{inetAddress, Integer.valueOf(i11)});
    }

    @Override // java.net.SocketImpl
    public void create(boolean z11) throws IOException {
        m119160c(7, new Object[]{Boolean.valueOf(z11)});
    }

    @Override // java.net.SocketImpl
    public void listen(int i11) throws IOException {
        m119160c(14, new Object[]{Integer.valueOf(i11)});
    }

    @Override // java.net.SocketImpl
    public void sendUrgentData(int i11) throws IOException {
        m119160c(15, new Object[]{Integer.valueOf(i11)});
    }

    @Override // java.net.SocketImpl
    public void setPerformancePreferences(int i11, int i12, int i13) {
        m119158b(16, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
    }

    /* renamed from: a */
    private <T> T m119155a(int i11, Object[] objArr) throws Exception {
        m119161d();
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                T t11 = (T) f111954z[i11].invoke(this.f111957E, objArr);
                                m119162e();
                                return t11;
                            } catch (ClassCastException e11) {
                                throw new C29629a(e11);
                            }
                        } catch (Throwable th2) {
                            throw new C29629a(th2);
                        }
                    } catch (InvocationTargetException e12) {
                        Throwable targetException = e12.getTargetException();
                        if (targetException != null) {
                            if (!(targetException instanceof Exception)) {
                                if (targetException instanceof Error) {
                                    throw ((Error) targetException);
                                }
                                throw new C29629a(targetException);
                            }
                            throw ((Exception) targetException);
                        }
                        throw new C29629a(e12);
                    }
                } catch (IllegalAccessException e13) {
                    throw new C29629a(e13);
                }
            } catch (IllegalArgumentException e14) {
                throw new C29629a(e14);
            }
        } catch (Throwable th3) {
            m119162e();
            throw th3;
        }
    }

    /* renamed from: c */
    public SocketImpl m119163c() {
        return this.f111957E;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [byte[], java.io.Serializable] */
    @Override // java.net.SocketImpl
    public final void connect(InetAddress inetAddress, int i11) throws IOException {
        C29291l c29291l = new C29291l();
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c29291l.m117858a(C29706q.m119979a(inetAddress));
                c29291l.m117862b(C29706q.m119984b(inetAddress.getAddress()));
                c29291l.m117861b(i11);
                m119160c(4, new Object[]{inetAddress, Integer.valueOf(i11)});
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                this.f111955B = iCurrentTimeMillis;
                c29291l.m117865c(iCurrentTimeMillis);
            } catch (IOException e11) {
                c29291l.m117857a(-1);
                c29291l.mo117691d(e11.getMessage());
                throw e11;
            }
        } finally {
            if (c29291l.m117868d() != null && !C29709t.m120051d(c29291l.m117868d())) {
                Harvest.addSocketDatasInfo(c29291l);
            }
        }
    }

    @Override // java.net.SocketImpl
    public final void connect(SocketAddress socketAddress, int i11) throws IOException {
        String strM119979a;
        String strM119984b = "";
        try {
            if (!(socketAddress instanceof InetSocketAddress)) {
                strM119979a = "";
            } else {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
                strM119979a = C29706q.m119979a(inetSocketAddress);
                try {
                    strM119984b = C29706q.m119984b(inetSocketAddress.getAddress());
                    this.f111956C = strM119984b;
                } catch (IOException e11) {
                    e = e11;
                    C29709t.m120036a(strM119984b, this.f111958G, strM119979a, e);
                    return;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            m119160c(5, new Object[]{socketAddress, Integer.valueOf(i11)});
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            this.f111955B = iCurrentTimeMillis;
            this.f111959H.m119170a(iCurrentTimeMillis);
            C29709t.m120035a(strM119984b, strM119979a, this.f111955B, ((SocketImpl) this).port, false);
            this.f111959H.m119173a(strM119979a);
        } catch (IOException e12) {
            e = e12;
            strM119979a = "";
        }
    }
}
