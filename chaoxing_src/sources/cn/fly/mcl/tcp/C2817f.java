package cn.fly.mcl.tcp;

import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: cn.fly.mcl.tcp.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2817f {

    /* renamed from: a */
    C2812a f3344a;

    /* renamed from: b */
    final InterfaceC2815d f3345b;

    /* renamed from: c */
    final AtomicLong f3346c = new AtomicLong();

    /* renamed from: a */
    public void m3587a() {
        C2812a c2812a = this.f3344a;
        if (c2812a != null) {
            c2812a.m3559a(false);
        }
    }

    /* renamed from: b */
    public boolean m3589b() {
        C2812a c2812a = this.f3344a;
        return c2812a != null && c2812a.f3318d.get();
    }

    public C2817f(InterfaceC2815d interfaceC2815d) {
        this.f3345b = interfaceC2815d;
    }

    /* renamed from: a */
    public void m3588a(SocketAddress socketAddress, boolean z, boolean z2, int i2) throws Throwable {
        C2812a c2812a = this.f3344a;
        if (c2812a != null) {
            if (!socketAddress.equals(c2812a.f3317c)) {
                this.f3344a.m3559a(false);
            } else if (m3589b()) {
                return;
            }
        }
        Socket socket = new Socket();
        socket.setKeepAlive(z);
        socket.setTcpNoDelay(z2);
        socket.connect(socketAddress, i2);
        C2812a c2812a2 = new C2812a(socket, this.f3345b);
        this.f3344a = c2812a2;
        c2812a2.f3317c = socketAddress;
    }

    /* renamed from: a */
    public FutureC2814c m3586a(C2816e c2816e) {
        if (c2816e.f3342c == 0) {
            c2816e.f3342c = this.f3346c.incrementAndGet();
        }
        return this.f3344a.m3556a(c2816e);
    }
}
