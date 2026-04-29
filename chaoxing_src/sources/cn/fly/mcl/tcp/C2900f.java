package cn.fly.mcl.tcp;

import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: cn.fly.mcl.tcp.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2900f {

    /* renamed from: a */
    C2895a f3586a;

    /* renamed from: b */
    final InterfaceC2898d f3587b;

    /* renamed from: c */
    final AtomicLong f3588c = new AtomicLong();

    /* renamed from: a */
    public void m3819a() {
        C2895a c2895a = this.f3586a;
        if (c2895a != null) {
            c2895a.m3797a(false);
        }
    }

    /* renamed from: b */
    public boolean m3821b() {
        C2895a c2895a = this.f3586a;
        return c2895a != null && c2895a.f3560d.get();
    }

    public C2900f(InterfaceC2898d interfaceC2898d) {
        this.f3587b = interfaceC2898d;
    }

    /* renamed from: a */
    public void m3820a(SocketAddress socketAddress, boolean z9, boolean z10, int i9) throws Throwable {
        C2895a c2895a = this.f3586a;
        if (c2895a != null) {
            if (!socketAddress.equals(c2895a.f3559c)) {
                this.f3586a.m3797a(false);
            } else if (m3821b()) {
                return;
            }
        }
        Socket socket = new Socket();
        socket.setKeepAlive(z9);
        socket.setTcpNoDelay(z10);
        socket.connect(socketAddress, i9);
        C2895a c2895a2 = new C2895a(socket, this.f3587b);
        this.f3586a = c2895a2;
        c2895a2.f3559c = socketAddress;
    }

    /* renamed from: a */
    public FutureC2897c m3818a(C2899e c2899e) {
        if (c2899e.f3584c == 0) {
            c2899e.f3584c = this.f3588c.incrementAndGet();
        }
        return this.f3586a.m3794a(c2899e);
    }
}
