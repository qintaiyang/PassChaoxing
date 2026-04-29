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
public class C2895a {

    /* renamed from: a */
    final Socket f3557a;

    /* renamed from: b */
    public final InterfaceC2898d f3558b;

    /* renamed from: c */
    public SocketAddress f3559c;

    /* renamed from: d */
    public final AtomicBoolean f3560d;

    /* renamed from: e */
    final Map<FutureC2897c, Long> f3561e;

    /* renamed from: cn.fly.mcl.tcp.a$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C2895a.this.m3795a();
        }
    }

    /* renamed from: a */
    public FutureC2897c m3794a(C2899e c2899e) {
        FutureC2897c futureC2897c = new FutureC2897c();
        synchronized (this.f3561e) {
            this.f3561e.put(futureC2897c, Long.valueOf(c2899e.f3584c));
        }
        try {
            OutputStream outputStream = this.f3557a.getOutputStream();
            outputStream.write(c2899e.m3816a());
            outputStream.flush();
            return futureC2897c;
        } catch (Throwable th) {
            this.f3558b.mo3811a(this, th);
            return null;
        }
    }

    public C2895a(Socket socket, InterfaceC2898d interfaceC2898d) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f3560d = atomicBoolean;
        this.f3561e = new WeakHashMap();
        this.f3557a = socket;
        this.f3558b = interfaceC2898d;
        atomicBoolean.getAndSet(true);
        interfaceC2898d.mo3809a(this);
        new a("mlp-worker").start();
    }

    /* renamed from: a */
    public void m3795a() {
        try {
            InputStream inputStream = this.f3557a.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8096];
            while (true) {
                int i9 = inputStream.read(bArr);
                if (-1 == i9) {
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i9);
                if (i9 < 8096) {
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArray);
                    int iM3817b = 0;
                    while (byteBufferWrap.hasRemaining() && byteBufferWrap.get() != 1) {
                        iM3817b++;
                    }
                    List<C2899e> listM3813a = C2899e.m3813a((ByteBuffer) ((Buffer) new Object[]{byteBufferWrap}[0]).position(iM3817b));
                    Iterator<C2899e> it = listM3813a.iterator();
                    while (it.hasNext()) {
                        iM3817b += it.next().m3817b();
                    }
                    m3796a(listM3813a);
                    byteArrayOutputStream.reset();
                    if (byteArray.length - iM3817b > 0) {
                        byteArrayOutputStream.write(byteArray, iM3817b, byteArray.length - iM3817b);
                    }
                }
            }
        } catch (Throwable th) {
            this.f3558b.mo3811a(this, th);
            m3797a(true);
        }
    }

    /* renamed from: a */
    public void m3796a(List<C2899e> list) {
        for (C2899e c2899e : list) {
            InterfaceC2898d interfaceC2898d = this.f3558b;
            if (interfaceC2898d != null && c2899e.f3583b >= 9001) {
                interfaceC2898d.mo3810a(this, c2899e);
            }
            if (c2899e.f3583b < 9001) {
                Iterator<Map.Entry<FutureC2897c, Long>> it = this.f3561e.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<FutureC2897c, Long> next = it.next();
                        if (next.getValue().equals(Long.valueOf(c2899e.f3584c))) {
                            next.getKey().m3808a(c2899e);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m3797a(boolean z9) {
        if (this.f3560d.getAndSet(false)) {
            try {
                this.f3557a.close();
                this.f3558b.mo3812a(this, z9);
            } catch (Throwable unused) {
            }
            this.f3560d.getAndSet(false);
            this.f3561e.clear();
        }
    }
}
