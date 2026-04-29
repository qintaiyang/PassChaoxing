package p1026vs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p1026vs.C40800f;
import p1133ys.C41762c;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import ws.InterfaceC41231a;
import ws.InterfaceC41232b;
import ws.InterfaceC41233c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vs.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40803i {

    /* renamed from: d */
    public static volatile C40803i f148568d;

    /* renamed from: a */
    public C40800f f148569a;

    /* renamed from: b */
    public List<InterfaceC41233c> f148570b = new ArrayList();

    /* renamed from: c */
    public HashMap<String, List<InterfaceC41232b>> f148571c = new HashMap<>();

    /* renamed from: c */
    public synchronized void m165726c(InterfaceC41233c interfaceC41233c) {
        if (interfaceC41233c != null) {
            try {
                if (!this.f148570b.contains(interfaceC41233c)) {
                    this.f148570b.add(interfaceC41233c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C40800f c40800f = this.f148569a;
        if (c40800f != null) {
            c40800f.m165693r(interfaceC41233c);
        }
    }

    /* renamed from: d */
    public synchronized void m165727d() {
        try {
            C40800f c40800f = this.f148569a;
            if (c40800f != null) {
                c40800f.m165695t();
            }
            this.f148569a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public synchronized C40800f m165728e(String str) {
        try {
            String str2 = "https://x.chaoxing.com/endpointWS?channel=" + str + "&user=resourcePageXXT_" + str;
            if (this.f148569a == null) {
                this.f148569a = new C40800f.n().m165718k(str2).m165717j(10000L).m165716i(new ArrayList()).m165719l(10000L).m165720m(0).m165721n(3000L).m165715h();
            }
            this.f148569a.m165696u();
            Iterator<InterfaceC41233c> it = this.f148570b.iterator();
            while (it.hasNext()) {
                this.f148569a.m165693r(it.next());
            }
            for (String str3 : this.f148571c.keySet()) {
                List<InterfaceC41232b> list = this.f148571c.get(str3);
                if (list != null && !list.isEmpty()) {
                    Iterator<InterfaceC41232b> it2 = list.iterator();
                    while (it2.hasNext()) {
                        this.f148569a.m165690G(str3, it2.next());
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f148569a;
    }

    /* renamed from: g */
    public synchronized void m165729g(InterfaceC41233c interfaceC41233c) {
        this.f148570b.remove(interfaceC41233c);
        C40800f c40800f = this.f148569a;
        if (c40800f != null) {
            c40800f.m165686C(interfaceC41233c);
        }
    }

    /* renamed from: j */
    public synchronized void m165732j(String str, InterfaceC41232b interfaceC41232b) {
        try {
            List<InterfaceC41232b> arrayList = this.f148571c.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(interfaceC41232b)) {
                arrayList.add(interfaceC41232b);
            }
            this.f148571c.put(str, arrayList);
            C40800f c40800f = this.f148569a;
            if (c40800f != null) {
                c40800f.m165690G(str, interfaceC41232b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: k */
    public synchronized void m165733k(String str, InterfaceC41232b interfaceC41232b) {
        try {
            List<InterfaceC41232b> list = this.f148571c.get(str);
            if (list != null) {
                list.remove(interfaceC41232b);
                if (list.isEmpty()) {
                    this.f148571c.remove(str);
                }
            }
            C40800f c40800f = this.f148569a;
            if (c40800f != null) {
                c40800f.m165692I(str, interfaceC41232b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public static C40803i m165725f() {
        if (f148568d == null) {
            synchronized (C40803i.class) {
                try {
                    if (f148568d == null) {
                        f148568d = new C40803i();
                    }
                } finally {
                }
            }
        }
        return f148568d;
    }

    /* renamed from: h */
    public void m165730h(C41762c c41762c) {
        C40800f c40800f = this.f148569a;
        if (c40800f != null) {
            c40800f.m165688E(c41762c).m137875H0(new InterfaceC39426a() { // from class: vs.g
                @Override // r40.InterfaceC39426a
                public final void run() {
                    C40803i.m165723a();
                }
            }, new InterfaceC39432g() { // from class: vs.h
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    C40803i.m165724b((Throwable) obj);
                }
            });
        }
    }

    /* renamed from: i */
    public void m165731i(C41762c c41762c, InterfaceC41231a interfaceC41231a) {
        C40800f c40800f = this.f148569a;
        if (c40800f != null) {
            c40800f.m165689F(c41762c, interfaceC41231a);
        } else if (interfaceC41231a != null) {
            interfaceC41231a.m166743a("send message error:not connect");
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m165724b(Throwable th2) {
    }

    /* renamed from: a */
    public static /* synthetic */ void m165723a() {
    }
}
