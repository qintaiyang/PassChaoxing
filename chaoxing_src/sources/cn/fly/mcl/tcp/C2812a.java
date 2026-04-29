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
public class C2812a {

    /* renamed from: a */
    final Socket f3315a;

    /* renamed from: b */
    public final InterfaceC2815d f3316b;

    /* renamed from: c */
    public SocketAddress f3317c;

    /* renamed from: d */
    public final AtomicBoolean f3318d;

    /* renamed from: e */
    final Map<FutureC2814c, Long> f3319e;

    /* renamed from: cn.fly.mcl.tcp.a$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C2812a.this.m3557a();
        }
    }

    /* renamed from: a */
    public FutureC2814c m3556a(C2816e c2816e) {
        FutureC2814c futureC2814c = new FutureC2814c();
        synchronized (this.f3319e) {
            this.f3319e.put(futureC2814c, Long.valueOf(c2816e.f3342c));
        }
        try {
            OutputStream outputStream = this.f3315a.getOutputStream();
            outputStream.write(c2816e.m3584a());
            outputStream.flush();
            return futureC2814c;
        } catch (Throwable th) {
            this.f3316b.mo3579a(this, th);
            return null;
        }
    }

    public C2812a(Socket socket, InterfaceC2815d interfaceC2815d) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f3318d = atomicBoolean;
        this.f3319e = new WeakHashMap();
        this.f3315a = socket;
        this.f3316b = interfaceC2815d;
        atomicBoolean.getAndSet(true);
        interfaceC2815d.mo3577a(this);
        new a("mlp-worker").start();
    }

    /* renamed from: a */
    public void m3557a() {
        try {
            InputStream inputStream = this.f3315a.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8096];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (-1 == i2) {
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
                if (i2 < 8096) {
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArray);
                    int iM3585b = 0;
                    while (byteBufferWrap.hasRemaining() && byteBufferWrap.get() != 1) {
                        iM3585b++;
                    }
                    List<C2816e> listM3581a = C2816e.m3581a((ByteBuffer) ((Buffer) new Object[]{byteBufferWrap}[0]).position(iM3585b));
                    Iterator<C2816e> it = listM3581a.iterator();
                    while (it.hasNext()) {
                        iM3585b += it.next().m3585b();
                    }
                    m3558a(listM3581a);
                    byteArrayOutputStream.reset();
                    if (byteArray.length - iM3585b > 0) {
                        byteArrayOutputStream.write(byteArray, iM3585b, byteArray.length - iM3585b);
                    }
                }
            }
        } catch (Throwable th) {
            this.f3316b.mo3579a(this, th);
            m3559a(true);
        }
    }

    /* renamed from: a */
    public void m3558a(List<C2816e> list) {
        for (C2816e c2816e : list) {
            InterfaceC2815d interfaceC2815d = this.f3316b;
            if (interfaceC2815d != null && c2816e.f3341b >= 9001) {
                interfaceC2815d.mo3578a(this, c2816e);
            }
            if (c2816e.f3341b < 9001) {
                Iterator<Map.Entry<FutureC2814c, Long>> it = this.f3319e.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<FutureC2814c, Long> next = it.next();
                        if (next.getValue().equals(Long.valueOf(c2816e.f3342c))) {
                            next.getKey().m3576a(c2816e);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m3559a(boolean z) {
        if (this.f3318d.getAndSet(false)) {
            try {
                this.f3315a.close();
                this.f3316b.mo3580a(this, z);
            } catch (Throwable unused) {
            }
            this.f3318d.getAndSet(false);
            this.f3319e.clear();
        }
    }
}
