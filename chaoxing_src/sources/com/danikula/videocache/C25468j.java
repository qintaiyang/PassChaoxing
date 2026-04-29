package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.file.C25457b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25468j {

    /* renamed from: a */
    public final AtomicInteger f97045a = new AtomicInteger(0);

    /* renamed from: b */
    public final String f97046b;

    /* renamed from: c */
    public final List<InterfaceC25453d> f97047c;

    /* renamed from: d */
    public final InterfaceC25453d f97048d;

    /* renamed from: e */
    public final C25454e f97049e;

    /* renamed from: f */
    public volatile C25465g f97050f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.danikula.videocache.j$a */
    public static final class a extends Handler implements InterfaceC25453d {
        private final List<InterfaceC25453d> listeners;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final String url;

        public a(String str, List<InterfaceC25453d> list) {
            super(Looper.getMainLooper());
            this.url = str;
            this.listeners = list;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator<InterfaceC25453d> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onCacheAvailable((File) message.obj, this.url, message.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // com.danikula.videocache.InterfaceC25453d
        public void onCacheAvailable(File file, String str, int i11) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i11;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }
    }

    /* renamed from: a */
    public final synchronized void m104182a() {
        if (this.f97045a.decrementAndGet() <= 0) {
            this.f97050f.m104221m();
            this.f97050f = null;
        }
    }

    /* renamed from: g */
    public final synchronized void m104188g() throws ProxyCacheException {
        try {
            this.f97050f = this.f97050f == null ? m104184c() : this.f97050f;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public int m104183b() {
        return this.f97045a.get();
    }

    /* renamed from: c */
    public final C25465g m104184c() throws ProxyCacheException {
        String str = this.f97046b;
        C25454e c25454e = this.f97049e;
        C25465g c25465g = new C25465g(new C25469k(str, c25454e.f97005d, c25454e.f97006e, c25454e.f97007f, c25454e.f97008g), new C25457b(this.f97049e.m104110a(this.f97046b), this.f97049e.f97004c));
        c25465g.m104135t(this.f97048d);
        return c25465g;
    }

    /* renamed from: e */
    public void m104186e(InterfaceC25453d interfaceC25453d) {
        this.f97047c.add(interfaceC25453d);
    }

    /* renamed from: f */
    public void m104187f() {
        this.f97047c.clear();
        if (this.f97050f != null) {
            this.f97050f.m104135t(null);
            this.f97050f.m104221m();
            this.f97050f = null;
        }
        this.f97045a.set(0);
    }

    /* renamed from: h */
    public void m104189h(InterfaceC25453d interfaceC25453d) {
        this.f97047c.remove(interfaceC25453d);
    }

    public C25468j(String str, C25454e c25454e) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f97047c = copyOnWriteArrayList;
        this.f97046b = (String) C25472n.m104208d(str);
        this.f97049e = (C25454e) C25472n.m104208d(c25454e);
        this.f97048d = new a(str, copyOnWriteArrayList);
    }

    /* renamed from: d */
    public void m104185d(C25455f c25455f, Socket socket) throws IOException, ProxyCacheException {
        m104188g();
        try {
            this.f97045a.incrementAndGet();
            this.f97050f.m104134s(c25455f, socket);
        } finally {
            m104182a();
        }
    }
}
