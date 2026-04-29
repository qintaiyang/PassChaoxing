package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.AbstractC32160an;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.XMPushService;
import io.socket.client.Socket;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32004fa {

    /* renamed from: a */
    private static final AtomicInteger f122684a = new AtomicInteger(0);

    /* renamed from: a */
    public static boolean f122685a;

    /* renamed from: a */
    protected C32005fb f122688a;

    /* renamed from: a */
    protected XMPushService f122690a;

    /* renamed from: a */
    protected int f122686a = 0;

    /* renamed from: a */
    protected long f122687a = -1;

    /* renamed from: b */
    protected volatile long f122696b = 0;

    /* renamed from: c */
    protected volatile long f122700c = 0;

    /* renamed from: a */
    private LinkedList<Pair<Integer, Long>> f122693a = new LinkedList<>();

    /* renamed from: a */
    private final Collection<InterfaceC32007fd> f122692a = new CopyOnWriteArrayList();

    /* renamed from: a */
    protected final Map<InterfaceC32009ff, a> f122694a = new ConcurrentHashMap();

    /* renamed from: b */
    protected final Map<InterfaceC32009ff, a> f122698b = new ConcurrentHashMap();

    /* renamed from: a */
    protected InterfaceC32013fj f122689a = null;

    /* renamed from: a */
    protected String f122691a = "";

    /* renamed from: b */
    protected String f122697b = "";

    /* renamed from: c */
    private int f122699c = 2;

    /* renamed from: b */
    protected final int f122695b = f122684a.getAndIncrement();

    /* renamed from: e */
    private long f122702e = 0;

    /* renamed from: d */
    protected long f122701d = 0;

    /* renamed from: a */
    public abstract void mo129622a(AbstractC32018fo abstractC32018fo);

    /* renamed from: a */
    public abstract void mo129623a(C32159am.b bVar);

    /* renamed from: a */
    public abstract void mo129624a(String str, String str2);

    /* renamed from: a */
    public abstract void mo129626a(C31994er[] c31994erArr);

    /* renamed from: a */
    public boolean mo129627a() {
        return false;
    }

    /* renamed from: b */
    public String m129652b() {
        return this.f122688a.m129672b();
    }

    /* renamed from: b */
    public abstract void mo129654b(int i11, Exception exc);

    /* renamed from: b */
    public abstract void mo129629b(C31994er c31994er);

    /* renamed from: b */
    public abstract void mo129658b(boolean z11);

    /* renamed from: c */
    public boolean m129661c() {
        return this.f122699c == 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.fa$a */
    public static class a {

        /* renamed from: a */
        private InterfaceC32009ff f122703a;

        /* renamed from: a */
        private InterfaceC32014fk f122704a;

        /* renamed from: a */
        public void m129664a(AbstractC32018fo abstractC32018fo) {
            InterfaceC32014fk interfaceC32014fk = this.f122704a;
            if (interfaceC32014fk == null || interfaceC32014fk.mo128999a(abstractC32018fo)) {
                this.f122703a.mo128998a(abstractC32018fo);
            }
        }

        public a(InterfaceC32009ff interfaceC32009ff, InterfaceC32014fk interfaceC32014fk) {
            this.f122703a = interfaceC32009ff;
            this.f122704a = interfaceC32014fk;
        }

        /* renamed from: a */
        public void m129663a(C31994er c31994er) {
            this.f122703a.mo128997a(c31994er);
        }
    }

    static {
        f122685a = false;
        try {
            f122685a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        C32010fg.m129679a();
    }

    /* renamed from: a */
    public C32005fb m129642a() {
        return this.f122688a;
    }

    /* renamed from: b */
    public void m129655b(InterfaceC32007fd interfaceC32007fd) {
        this.f122692a.remove(interfaceC32007fd);
    }

    /* renamed from: c */
    public synchronized void m129660c() {
        this.f122702e = SystemClock.elapsedRealtime();
    }

    /* renamed from: d */
    public void m129662d() {
        synchronized (this.f122693a) {
            this.f122693a.clear();
        }
    }

    public AbstractC32004fa(XMPushService xMPushService, C32005fb c32005fb) throws ClassNotFoundException {
        this.f122688a = c32005fb;
        this.f122690a = xMPushService;
        m129653b();
    }

    /* renamed from: a */
    public String mo129643a() {
        return this.f122688a.m129674c();
    }

    /* renamed from: b */
    public void m129657b(InterfaceC32009ff interfaceC32009ff, InterfaceC32014fk interfaceC32014fk) {
        if (interfaceC32009ff != null) {
            this.f122698b.put(interfaceC32009ff, new a(interfaceC32009ff, interfaceC32014fk));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: a */
    public long m129641a() {
        return this.f122700c;
    }

    /* renamed from: a */
    public void m129646a(InterfaceC32007fd interfaceC32007fd) {
        if (interfaceC32007fd == null || this.f122692a.contains(interfaceC32007fd)) {
            return;
        }
        this.f122692a.add(interfaceC32007fd);
    }

    /* renamed from: b */
    public void m129656b(InterfaceC32009ff interfaceC32009ff) {
        this.f122698b.remove(interfaceC32009ff);
    }

    /* renamed from: a */
    public void m129648a(InterfaceC32009ff interfaceC32009ff, InterfaceC32014fk interfaceC32014fk) {
        if (interfaceC32009ff != null) {
            this.f122694a.put(interfaceC32009ff, new a(interfaceC32009ff, interfaceC32014fk));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: b */
    public void m129653b() throws ClassNotFoundException {
        String property;
        if (this.f122688a.m129670a() && this.f122689a == null) {
            Class<?> cls = null;
            try {
                property = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                property = null;
            }
            if (property != null) {
                try {
                    cls = Class.forName(property);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (cls == null) {
                this.f122689a = new C32002ez(this);
                return;
            }
            try {
                this.f122689a = (InterfaceC32013fj) cls.getConstructor(AbstractC32004fa.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e12) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e12);
            }
        }
    }

    /* renamed from: a */
    public void m129647a(InterfaceC32009ff interfaceC32009ff) {
        this.f122694a.remove(interfaceC32009ff);
    }

    /* renamed from: a */
    public Map<InterfaceC32009ff, a> m129644a() {
        return this.f122694a;
    }

    /* renamed from: a */
    public int m129640a() {
        return this.f122686a;
    }

    /* renamed from: a */
    public void m129645a(int i11, int i12, Exception exc) {
        int i13 = this.f122699c;
        if (i11 != i13) {
            AbstractC31818b.m128227a(String.format("update the connection status. %1$s -> %2$s : %3$s ", m129638a(i13), m129638a(i11), AbstractC32160an.m130864a(i12)));
        }
        if (C31889au.m128680a((Context) this.f122690a)) {
            m129639a(i11);
        }
        if (i11 == 1) {
            this.f122690a.m130675a(10);
            if (this.f122699c != 0) {
                AbstractC31818b.m128227a("try set connected while not connecting.");
            }
            this.f122699c = i11;
            Iterator<InterfaceC32007fd> it = this.f122692a.iterator();
            while (it.hasNext()) {
                it.next().mo129057b(this);
            }
            return;
        }
        if (i11 == 0) {
            if (this.f122699c != 2) {
                AbstractC31818b.m128227a("try set connecting while not disconnected.");
            }
            this.f122699c = i11;
            Iterator<InterfaceC32007fd> it2 = this.f122692a.iterator();
            while (it2.hasNext()) {
                it2.next().mo129054a(this);
            }
            return;
        }
        if (i11 == 2) {
            this.f122690a.m130675a(10);
            int i14 = this.f122699c;
            if (i14 == 0) {
                Iterator<InterfaceC32007fd> it3 = this.f122692a.iterator();
                while (it3.hasNext()) {
                    it3.next().mo129056a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i14 == 1) {
                Iterator<InterfaceC32007fd> it4 = this.f122692a.iterator();
                while (it4.hasNext()) {
                    it4.next().mo129055a(this, i12, exc);
                }
            }
            this.f122699c = i11;
        }
    }

    /* renamed from: b */
    public boolean m129659b() {
        return this.f122699c == 0;
    }

    /* renamed from: b */
    public int m129651b() {
        return this.f122699c;
    }

    /* renamed from: a */
    private String m129638a(int i11) {
        if (i11 == 1) {
            return "connected";
        }
        if (i11 == 0) {
            return Socket.EVENT_CONNECTING;
        }
        if (i11 == 2) {
            return NetworkUtil.NETWORK_CLASS_DISCONNECTED;
        }
        return "unknown";
    }

    /* renamed from: a */
    public synchronized void m129649a(String str) {
        try {
            if (this.f122699c == 0) {
                AbstractC31818b.m128227a("setChallenge hash = " + C31896ba.m128756a(str).substring(0, 8));
                this.f122691a = str;
                m129645a(1, 0, null);
            } else {
                AbstractC31818b.m128227a("ignore setChallenge because connection was disconnected");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized boolean m129650a(long j11) {
        return this.f122702e >= j11;
    }

    /* renamed from: a */
    private void m129639a(int i11) {
        synchronized (this.f122693a) {
            try {
                if (i11 == 1) {
                    this.f122693a.clear();
                } else {
                    this.f122693a.add(new Pair<>(Integer.valueOf(i11), Long.valueOf(System.currentTimeMillis())));
                    if (this.f122693a.size() > 6) {
                        this.f122693a.remove(0);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
