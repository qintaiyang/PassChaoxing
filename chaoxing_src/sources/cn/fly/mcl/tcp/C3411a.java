package cn.fly.mcl.tcp;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.mcl.tcp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3411a {

    /* renamed from: a */
    final Socket f5264a;

    /* renamed from: b */
    public final InterfaceC3414d f5265b;

    /* renamed from: c */
    public SocketAddress f5266c;

    /* renamed from: d */
    public final AtomicBoolean f5267d;

    /* renamed from: e */
    final Map<FutureC3413c, Long> f5268e;

    /* renamed from: cn.fly.mcl.tcp.a$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C3411a.this.m7086a();
        }
    }

    /* renamed from: a */
    public FutureC3413c m7085a(C3415e c3415e) {
        FutureC3413c futureC3413c = new FutureC3413c();
        synchronized (this.f5268e) {
            this.f5268e.put(futureC3413c, Long.valueOf(c3415e.f5291c));
        }
        try {
            OutputStream outputStream = this.f5264a.getOutputStream();
            outputStream.write(c3415e.m7107a());
            outputStream.flush();
            return futureC3413c;
        } catch (Throwable th2) {
            this.f5265b.mo7102a(this, th2);
            return null;
        }
    }

    public C3411a(Socket socket, InterfaceC3414d interfaceC3414d) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f5267d = atomicBoolean;
        this.f5268e = new WeakHashMap();
        this.f5264a = socket;
        this.f5265b = interfaceC3414d;
        atomicBoolean.getAndSet(true);
        interfaceC3414d.mo7100a(this);
        new a("mlp-worker").start();
    }

    /* renamed from: a */
    public void m7086a() {
        try {
            InputStream inputStream = this.f5264a.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8096];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (-1 == i11) {
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
                if (i11 < 8096) {
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArray);
                    int iM7108b = 0;
                    while (byteBufferWrap.hasRemaining() && byteBufferWrap.get() != 1) {
                        iM7108b++;
                    }
                    List<C3415e> listM7104a = C3415e.m7104a((ByteBuffer) ((Buffer) new Object[]{byteBufferWrap}[0]).position(iM7108b));
                    Iterator<C3415e> it = listM7104a.iterator();
                    while (it.hasNext()) {
                        iM7108b += it.next().m7108b();
                    }
                    m7087a(listM7104a);
                    byteArrayOutputStream.reset();
                    if (byteArray.length - iM7108b > 0) {
                        byteArrayOutputStream.write(byteArray, iM7108b, byteArray.length - iM7108b);
                    }
                }
            }
        } catch (Throwable th2) {
            this.f5265b.mo7102a(this, th2);
            m7088a(true);
        }
    }

    /* renamed from: a */
    public void m7087a(List<C3415e> list) {
        for (C3415e c3415e : list) {
            InterfaceC3414d interfaceC3414d = this.f5265b;
            if (interfaceC3414d != null && c3415e.f5290b >= 9001) {
                interfaceC3414d.mo7101a(this, c3415e);
            }
            if (c3415e.f5290b < 9001) {
                Iterator<Map.Entry<FutureC3413c, Long>> it = this.f5268e.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<FutureC3413c, Long> next = it.next();
                        if (next.getValue().equals(Long.valueOf(c3415e.f5291c))) {
                            next.getKey().m7099a(c3415e);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m7088a(boolean z11) {
        if (this.f5267d.getAndSet(false)) {
            try {
                this.f5264a.close();
                this.f5265b.mo7103a(this, z11);
            } catch (Throwable unused) {
            }
            this.f5267d.getAndSet(false);
            this.f5268e.clear();
        }
    }
}
