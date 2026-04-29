package p958t6;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40210n {

    /* renamed from: b */
    public static volatile C40210n f146482b;

    /* renamed from: a */
    public final ConcurrentHashMap<String, InterfaceC40207k> f146483a = new ConcurrentHashMap<>();

    /* renamed from: c */
    public InterfaceC40207k m163369c(Class<? extends InterfaceC40207k> clazz, InterfaceC40209m taskGroup, Object... params) {
        Object[] objArr = new Object[params.length + 1];
        objArr[0] = taskGroup;
        System.arraycopy(params, 0, objArr, 1, params.length);
        InterfaceC40207k interfaceC40207kM163364a = C40208l.m163364a(clazz, objArr);
        if (interfaceC40207kM163364a != null && interfaceC40207kM163364a.getParent() == null) {
            this.f146483a.put(interfaceC40207kM163364a.hashCode() + "", interfaceC40207kM163364a);
        }
        return interfaceC40207kM163364a;
    }

    /* renamed from: f */
    public static C40210n m163365f() {
        if (f146482b == null) {
            synchronized (C40210n.class) {
                try {
                    if (f146482b == null) {
                        f146482b = new C40210n();
                    }
                } finally {
                }
            }
        }
        return f146482b;
    }

    /* renamed from: g */
    public static void m163366g() {
        if (f146482b != null) {
            f146482b.m163368b();
        }
        f146482b = null;
    }

    /* renamed from: a */
    public void m163367a(String id2) {
        InterfaceC40207k interfaceC40207kRemove = this.f146483a.remove(id2);
        if (interfaceC40207kRemove != null) {
            interfaceC40207kRemove.cancel();
        }
    }

    /* renamed from: b */
    public void m163368b() {
        Iterator<String> it = this.f146483a.keySet().iterator();
        while (it.hasNext()) {
            m163367a(it.next());
        }
    }

    /* renamed from: d */
    public C40200d m163370d() {
        C40200d c40200d = new C40200d();
        this.f146483a.put(c40200d.hashCode() + "", c40200d);
        return c40200d;
    }

    /* renamed from: e */
    public C40206j m163371e() {
        C40206j c40206j = new C40206j();
        this.f146483a.put(c40206j.hashCode() + "", c40206j);
        return c40206j;
    }

    /* renamed from: h */
    public void m163372h(String id2) {
        this.f146483a.remove(id2);
    }
}
