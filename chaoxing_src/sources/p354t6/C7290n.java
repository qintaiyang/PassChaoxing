package p354t6;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7290n {

    /* renamed from: b */
    public static volatile C7290n f22818b;

    /* renamed from: a */
    public final ConcurrentHashMap<String, InterfaceC7287k> f22819a = new ConcurrentHashMap<>();

    /* renamed from: c */
    public InterfaceC7287k m24475c(Class<? extends InterfaceC7287k> clazz, InterfaceC7289m taskGroup, Object... params) {
        Object[] objArr = new Object[params.length + 1];
        objArr[0] = taskGroup;
        System.arraycopy(params, 0, objArr, 1, params.length);
        InterfaceC7287k interfaceC7287kM24470a = C7288l.m24470a(clazz, objArr);
        if (interfaceC7287kM24470a != null && interfaceC7287kM24470a.getParent() == null) {
            this.f22819a.put(interfaceC7287kM24470a.hashCode() + "", interfaceC7287kM24470a);
        }
        return interfaceC7287kM24470a;
    }

    /* renamed from: f */
    public static C7290n m24471f() {
        if (f22818b == null) {
            synchronized (C7290n.class) {
                try {
                    if (f22818b == null) {
                        f22818b = new C7290n();
                    }
                } finally {
                }
            }
        }
        return f22818b;
    }

    /* renamed from: g */
    public static void m24472g() {
        if (f22818b != null) {
            f22818b.m24474b();
        }
        f22818b = null;
    }

    /* renamed from: a */
    public void m24473a(String id) {
        InterfaceC7287k interfaceC7287kRemove = this.f22819a.remove(id);
        if (interfaceC7287kRemove != null) {
            interfaceC7287kRemove.cancel();
        }
    }

    /* renamed from: b */
    public void m24474b() {
        Iterator<String> it = this.f22819a.keySet().iterator();
        while (it.hasNext()) {
            m24473a(it.next());
        }
    }

    /* renamed from: d */
    public C7280d m24476d() {
        C7280d c7280d = new C7280d();
        this.f22819a.put(c7280d.hashCode() + "", c7280d);
        return c7280d;
    }

    /* renamed from: e */
    public C7286j m24477e() {
        C7286j c7286j = new C7286j();
        this.f22819a.put(c7286j.hashCode() + "", c7286j);
        return c7286j;
    }

    /* renamed from: h */
    public void m24478h(String id) {
        this.f22819a.remove(id);
    }
}
