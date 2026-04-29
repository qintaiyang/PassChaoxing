package cn.fly.mcl.tcp;

import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: cn.fly.mcl.tcp.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3416f {

    /* renamed from: a */
    C3411a f5293a;

    /* renamed from: b */
    final InterfaceC3414d f5294b;

    /* renamed from: c */
    final AtomicLong f5295c = new AtomicLong();

    /* renamed from: a */
    public void m7110a() {
        C3411a c3411a = this.f5293a;
        if (c3411a != null) {
            c3411a.m7088a(false);
        }
    }

    /* renamed from: b */
    public boolean m7112b() {
        C3411a c3411a = this.f5293a;
        return c3411a != null && c3411a.f5267d.get();
    }

    public C3416f(InterfaceC3414d interfaceC3414d) {
        this.f5294b = interfaceC3414d;
    }

    /* renamed from: a */
    public void m7111a(SocketAddress socketAddress, boolean z11, boolean z12, int i11) throws Throwable {
        C3411a c3411a = this.f5293a;
        if (c3411a != null) {
            if (!socketAddress.equals(c3411a.f5266c)) {
                this.f5293a.m7088a(false);
            } else if (m7112b()) {
                return;
            }
        }
        Socket socket = new Socket();
        socket.setKeepAlive(z11);
        socket.setTcpNoDelay(z12);
        socket.connect(socketAddress, i11);
        C3411a c3411a2 = new C3411a(socket, this.f5294b);
        this.f5293a = c3411a2;
        c3411a2.f5266c = socketAddress;
    }

    /* renamed from: a */
    public FutureC3413c m7109a(C3415e c3415e) {
        if (c3415e.f5291c == 0) {
            c3415e.f5291c = this.f5295c.incrementAndGet();
        }
        return this.f5293a.m7085a(c3415e);
    }
}
