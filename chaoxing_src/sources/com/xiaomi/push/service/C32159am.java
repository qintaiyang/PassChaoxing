package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.am */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32159am {

    /* renamed from: a */
    private static C32159am f123964a;

    /* renamed from: a */
    private ConcurrentHashMap<String, HashMap<String, b>> f123966a = new ConcurrentHashMap<>();

    /* renamed from: a */
    private List<a> f123965a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.am$a */
    public interface a {
        /* renamed from: a */
        void mo130695a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.am$b */
    public static class b {

        /* renamed from: a */
        public Context f123968a;

        /* renamed from: a */
        Messenger f123970a;

        /* renamed from: a */
        private XMPushService f123972a;

        /* renamed from: a */
        public C32189h f123975a;

        /* renamed from: a */
        public String f123976a;

        /* renamed from: a */
        public boolean f123978a;

        /* renamed from: b */
        public String f123980b;

        /* renamed from: c */
        public String f123982c;

        /* renamed from: d */
        public String f123983d;

        /* renamed from: e */
        public String f123984e;

        /* renamed from: f */
        public String f123985f;

        /* renamed from: g */
        public String f123986g;

        /* renamed from: h */
        public String f123987h;

        /* renamed from: i */
        public String f123988i;

        /* renamed from: a */
        c f123974a = c.unbind;

        /* renamed from: a */
        private int f123967a = 0;

        /* renamed from: a */
        private final CopyOnWriteArrayList<a> f123977a = new CopyOnWriteArrayList<>();

        /* renamed from: b */
        c f123979b = null;

        /* renamed from: b */
        private boolean f123981b = false;

        /* renamed from: a */
        private XMPushService.C32127c f123971a = new XMPushService.C32127c(this);

        /* renamed from: a */
        IBinder.DeathRecipient f123969a = null;

        /* renamed from: a */
        final C42228b f123973a = new C42228b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.xiaomi.push.service.am$b$a */
        public interface a {
            /* renamed from: a */
            void mo129523a(c cVar, c cVar2, int i11);
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.xiaomi.push.service.am$b$b, reason: collision with other inner class name */
        public class C42228b extends XMPushService.AbstractC32134j {

            /* renamed from: a */
            String f123991a;

            /* renamed from: b */
            int f123992b;

            /* renamed from: b */
            String f123993b;

            /* renamed from: c */
            int f123994c;

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() throws RemoteException {
                if (b.this.m130853a(this.f123992b, this.f123994c, this.f123993b)) {
                    b.this.m130851a(this.f123992b, this.f123994c, this.f123991a, this.f123993b);
                    return;
                }
                AbstractC31818b.m128236b(" ignore notify client :" + b.this.f123986g);
            }

            public C42228b() {
                super(0);
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "notify job";
            }

            /* renamed from: a */
            public XMPushService.AbstractC32134j m130863a(int i11, int i12, String str, String str2) {
                this.f123992b = i11;
                this.f123994c = i12;
                this.f123993b = str2;
                this.f123991a = str;
                return this;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.xiaomi.push.service.am$b$c */
        public class c implements IBinder.DeathRecipient {

            /* renamed from: a */
            final Messenger f123995a;

            /* renamed from: a */
            final b f123996a;

            public c(b bVar, Messenger messenger) {
                this.f123996a = bVar;
                this.f123995a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                AbstractC31818b.m128236b("peer died, chid = " + this.f123996a.f123986g);
                int i11 = 0;
                b.this.f123972a.m130679a(new XMPushService.AbstractC32134j(i11) { // from class: com.xiaomi.push.service.am.b.c.1
                    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                    /* renamed from: a */
                    public void mo129525a() {
                        c cVar = c.this;
                        if (cVar.f123995a == cVar.f123996a.f123970a) {
                            AbstractC31818b.m128236b("clean peer, chid = " + c.this.f123996a.f123986g);
                            c.this.f123996a.f123970a = null;
                        }
                    }

                    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                    /* renamed from: a */
                    public String mo129524a() {
                        return "clear peer job";
                    }
                }, 0L);
                if ("9".equals(this.f123996a.f123986g) && "com.xiaomi.xmsf".equals(b.this.f123972a.getPackageName())) {
                    b.this.f123972a.m130679a(new XMPushService.AbstractC32134j(i11) { // from class: com.xiaomi.push.service.am.b.c.2
                        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                        /* renamed from: a */
                        public void mo129525a() {
                            C32159am c32159amM130833a = C32159am.m130833a();
                            b bVar = c.this.f123996a;
                            if (c32159amM130833a.m130836a(bVar.f123986g, bVar.f123980b).f123970a == null) {
                                XMPushService xMPushService = b.this.f123972a;
                                b bVar2 = c.this.f123996a;
                                xMPushService.m130682a(bVar2.f123986g, bVar2.f123980b, 2, null, null);
                            }
                        }

                        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                        /* renamed from: a */
                        public String mo129524a() {
                            return "check peer job";
                        }
                    }, 60000L);
                }
            }
        }

        public b() {
        }

        /* renamed from: b */
        private boolean m130855b(int i11, int i12, String str) {
            if (i11 == 1) {
                return (this.f123974a == c.binded || !this.f123972a.m130693c() || i12 == 21 || (i12 == 7 && "wait".equals(str))) ? false : true;
            }
            if (i11 == 2) {
                return this.f123972a.m130693c();
            }
            if (i11 != 3) {
                return false;
            }
            return !"wait".equals(str);
        }

        /* renamed from: a */
        public void m130858a() {
            try {
                Messenger messenger = this.f123970a;
                if (messenger != null && this.f123969a != null) {
                    messenger.getBinder().unlinkToDeath(this.f123969a, 0);
                }
            } catch (Exception unused) {
            }
            this.f123979b = null;
        }

        /* renamed from: b */
        public void m130862b(a aVar) {
            this.f123977a.remove(aVar);
        }

        /* renamed from: a */
        public void m130859a(Messenger messenger) {
            m130858a();
            try {
                if (messenger != null) {
                    this.f123970a = messenger;
                    this.f123981b = true;
                    this.f123969a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f123969a, 0);
                    return;
                }
                AbstractC31818b.m128236b("peer linked with old sdk chid = " + this.f123986g);
            } catch (Exception e11) {
                AbstractC31818b.m128236b("peer linkToDeath err: " + e11.getMessage());
                this.f123970a = null;
                this.f123981b = false;
            }
        }

        public b(XMPushService xMPushService) {
            this.f123972a = xMPushService;
            m130860a(new a() { // from class: com.xiaomi.push.service.am.b.1
                @Override // com.xiaomi.push.service.C32159am.b.a
                /* renamed from: a */
                public void mo129523a(c cVar, c cVar2, int i11) {
                    if (cVar2 == c.binding) {
                        b.this.f123972a.m130679a(b.this.f123971a, 60000L);
                    } else {
                        b.this.f123972a.m130691b(b.this.f123971a);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m130861a(c cVar, int i11, int i12, String str, String str2) {
            boolean z11;
            Iterator<a> it = this.f123977a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.mo129523a(this.f123974a, cVar, i12);
                }
            }
            c cVar2 = this.f123974a;
            int i13 = 0;
            if (cVar2 != cVar) {
                AbstractC31818b.m128227a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, m130857a(i11), AbstractC32160an.m130864a(i12), str, str2, this.f123986g));
                this.f123974a = cVar;
            }
            if (this.f123975a == null) {
                AbstractC31818b.m128241d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            if (this.f123979b != null && (z11 = this.f123981b)) {
                i13 = (this.f123970a == null || !z11) ? 10100 : 1000;
            }
            this.f123972a.m130691b(this.f123973a);
            if (m130855b(i11, i12, str2)) {
                m130851a(i11, i12, str, str2);
            } else {
                this.f123972a.m130679a(this.f123973a.m130863a(i11, i12, str, str2), i13);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m130851a(int i11, int i12, String str, String str2) throws RemoteException {
            c cVar = this.f123974a;
            this.f123979b = cVar;
            if (i11 == 2) {
                this.f123975a.m130991a(this.f123968a, this, i12);
                return;
            }
            if (i11 == 3) {
                this.f123975a.m130992a(this.f123968a, this, str2, str);
                return;
            }
            if (i11 == 1) {
                boolean z11 = cVar == c.binded;
                if (!z11 && "wait".equals(str2)) {
                    this.f123967a++;
                } else if (z11) {
                    this.f123967a = 0;
                    if (this.f123970a != null) {
                        try {
                            this.f123970a.send(Message.obtain(null, 16, this.f123972a.f123845a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f123975a.m130993a(this.f123972a, this, z11, i12, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m130853a(int i11, int i12, String str) {
            boolean z11;
            c cVar = this.f123979b;
            if (cVar == null || !(z11 = this.f123981b)) {
                return true;
            }
            if (cVar == this.f123974a) {
                AbstractC31818b.m128236b(" status recovered, don't notify client:" + this.f123986g);
                return false;
            }
            if (this.f123970a != null && z11) {
                AbstractC31818b.m128236b("Peer alive notify status to client:" + this.f123986g);
                return true;
            }
            AbstractC31818b.m128236b("peer died, ignore notify " + this.f123986g);
            return false;
        }

        /* renamed from: a */
        public String m130857a(int i11) {
            if (i11 == 1) {
                return "OPEN";
            }
            if (i11 == 2) {
                return "CLOSE";
            }
            if (i11 != 3) {
                return "unknown";
            }
            return "KICK";
        }

        /* renamed from: a */
        public void m130860a(a aVar) {
            this.f123977a.add(aVar);
        }

        /* renamed from: a */
        public long m130856a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((this.f123967a + 1) * 15)) * 1000;
        }

        /* renamed from: a */
        public static String m130850a(String str) {
            int iLastIndexOf;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf("/")) != -1) {
                return str.substring(iLastIndexOf + 1);
            }
            return "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.am$c */
    public enum c {
        unbind,
        binding,
        binded
    }

    /* renamed from: a */
    public static synchronized C32159am m130833a() {
        try {
            if (f123964a == null) {
                f123964a = new C32159am();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f123964a;
    }

    /* renamed from: b */
    public synchronized void m130847b() {
        this.f123965a.clear();
    }

    private C32159am() {
    }

    /* renamed from: a */
    public synchronized void m130844a(b bVar) {
        try {
            HashMap<String, b> map = this.f123966a.get(bVar.f123986g);
            if (map == null) {
                map = new HashMap<>();
                this.f123966a.put(bVar.f123986g, map);
            }
            map.put(m130834a(bVar.f123980b), bVar);
            AbstractC31818b.m128227a("add active client. " + bVar.f123976a);
            Iterator<a> it = this.f123965a.iterator();
            while (it.hasNext()) {
                it.next().mo130695a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m130846a(String str, String str2) {
        try {
            HashMap<String, b> map = this.f123966a.get(str);
            if (map != null) {
                b bVar = map.get(m130834a(str2));
                if (bVar != null) {
                    bVar.m130858a();
                }
                map.remove(m130834a(str2));
                if (map.isEmpty()) {
                    this.f123966a.remove(str);
                }
            }
            Iterator<a> it = this.f123965a.iterator();
            while (it.hasNext()) {
                it.next().mo130695a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m130845a(String str) {
        try {
            HashMap<String, b> map = this.f123966a.get(str);
            if (map != null) {
                Iterator<b> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().m130858a();
                }
                map.clear();
                this.f123966a.remove(str);
            }
            Iterator<a> it2 = this.f123965a.iterator();
            while (it2.hasNext()) {
                it2.next().mo130695a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized List<String> m130839a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f123966a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f123976a)) {
                    arrayList.add(bVar.f123986g);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized ArrayList<b> m130837a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f123966a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized Collection<b> m130838a(String str) {
        if (!this.f123966a.containsKey(str)) {
            return new ArrayList();
        }
        return ((HashMap) this.f123966a.get(str).clone()).values();
    }

    /* renamed from: a */
    public synchronized b m130836a(String str, String str2) {
        HashMap<String, b> map = this.f123966a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(m130834a(str2));
    }

    /* renamed from: a */
    public synchronized void m130842a(Context context, int i11) {
        Iterator<HashMap<String, b>> it = this.f123966a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                int i12 = i11;
                it2.next().m130861a(c.unbind, 2, i12, (String) null, (String) null);
                i11 = i12;
            }
        }
    }

    /* renamed from: a */
    public synchronized int m130835a() {
        return this.f123966a.size();
    }

    /* renamed from: a */
    public synchronized void m130840a() {
        try {
            Iterator<b> it = m130837a().iterator();
            while (it.hasNext()) {
                it.next().m130858a();
            }
            this.f123966a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m130841a(Context context) {
        Iterator<HashMap<String, b>> it = this.f123966a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().m130861a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a */
    private String m130834a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* renamed from: a */
    public synchronized void m130843a(a aVar) {
        this.f123965a.add(aVar);
    }
}
