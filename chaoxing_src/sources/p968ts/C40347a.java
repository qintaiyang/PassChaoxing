package p968ts;

import com.chaoxing.library.app.C8104e;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1026vs.C40803i;
import p1133ys.C41762c;
import ws.InterfaceC41232b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ts.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40347a {

    /* renamed from: e */
    public static volatile C40347a f146999e = null;

    /* renamed from: f */
    public static final String f147000f = "/topic/synClassroom/";

    /* renamed from: a */
    public String f147001a;

    /* renamed from: c */
    public boolean f147003c;

    /* renamed from: b */
    public List<b> f147002b = new ArrayList();

    /* renamed from: d */
    public InterfaceC41232b f147004d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.a$a */
    public class a implements InterfaceC41232b {
        public a() {
        }

        @Override // ws.InterfaceC41232b
        /* renamed from: a */
        public void mo101275a(C41762c c41762c) {
            if (c41762c != null) {
                try {
                    String strM168871a = c41762c.m168871a();
                    if (C33960f.m137129e(strM168871a)) {
                        return;
                    }
                    Iterator it = C40347a.this.f147002b.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).mo64884a(strM168871a);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.a$b */
    public interface b {
        /* renamed from: a */
        void mo64884a(String str);
    }

    /* renamed from: f */
    public final synchronized void m163810f(String str, InterfaceC41232b interfaceC41232b) {
        try {
            C40803i.m165725f().m165732j(str, interfaceC41232b);
            if (!C40349c.m163836b().m163837c()) {
                C40349c.m163836b().m163843i(C8104e.m30969l().m30979m());
            }
            this.f147003c = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public synchronized void m163811g(String str) {
        if (!C33960f.m137127c(str) && !str.equals(this.f147001a)) {
            m163813i();
            this.f147001a = str;
            m163810f(f147000f + this.f147001a, this.f147004d);
        }
    }

    /* renamed from: h */
    public final synchronized void m163812h(String str, InterfaceC41232b interfaceC41232b) {
        C40803i.m165725f().m165733k(str, interfaceC41232b);
        this.f147003c = false;
    }

    /* renamed from: i */
    public synchronized void m163813i() {
        if (!C33960f.m137127c(this.f147001a)) {
            m163812h(f147000f + this.f147001a, this.f147004d);
            this.f147001a = null;
        }
    }

    /* renamed from: c */
    public static C40347a m163806c() {
        if (f146999e == null) {
            synchronized (C40347a.class) {
                try {
                    if (f146999e == null) {
                        f146999e = new C40347a();
                    }
                } finally {
                }
            }
        }
        return f146999e;
    }

    /* renamed from: b */
    public void m163807b(b bVar) {
        if (this.f147002b.contains(bVar)) {
            return;
        }
        this.f147002b.add(bVar);
    }

    /* renamed from: d */
    public boolean m163808d() {
        return this.f147003c;
    }

    /* renamed from: e */
    public void m163809e(b bVar) {
        this.f147002b.remove(bVar);
    }
}
