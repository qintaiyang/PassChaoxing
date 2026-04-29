package f90;

import androidx.camera.view.C0959k;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C33018f {

    /* renamed from: f */
    public static final C33018f f127171f = new C33018f();

    /* renamed from: g */
    public static final AbstractC33014b f127172g = new a();

    /* renamed from: a */
    public final AtomicReference<AbstractC33014b> f127173a = new AtomicReference<>();

    /* renamed from: b */
    public final AtomicReference<AbstractC33016d> f127174b = new AtomicReference<>();

    /* renamed from: c */
    public final AtomicReference<AbstractC33020h> f127175c = new AtomicReference<>();

    /* renamed from: d */
    public final AtomicReference<AbstractC33013a> f127176d = new AtomicReference<>();

    /* renamed from: e */
    public final AtomicReference<C33019g> f127177e = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f90.f$a */
    public static class a extends AbstractC33014b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f90.f$b */
    public class b extends AbstractC33013a {
        public b() {
        }
    }

    @Deprecated
    /* renamed from: c */
    public static C33018f m134223c() {
        return f127171f;
    }

    /* renamed from: a */
    public AbstractC33013a m134226a() {
        if (this.f127176d.get() == null) {
            Object objM134224e = m134224e(AbstractC33013a.class, m134225h());
            if (objM134224e == null) {
                C0959k.m1530a(this.f127176d, null, new b());
            } else {
                C0959k.m1530a(this.f127176d, null, (AbstractC33013a) objM134224e);
            }
        }
        return this.f127176d.get();
    }

    /* renamed from: b */
    public AbstractC33014b m134227b() {
        if (this.f127173a.get() == null) {
            Object objM134224e = m134224e(AbstractC33014b.class, m134225h());
            if (objM134224e == null) {
                C0959k.m1530a(this.f127173a, null, f127172g);
            } else {
                C0959k.m1530a(this.f127173a, null, (AbstractC33014b) objM134224e);
            }
        }
        return this.f127173a.get();
    }

    /* renamed from: d */
    public AbstractC33016d m134228d() {
        if (this.f127174b.get() == null) {
            Object objM134224e = m134224e(AbstractC33016d.class, m134225h());
            if (objM134224e == null) {
                C0959k.m1530a(this.f127174b, null, C33017e.m134222f());
            } else {
                C0959k.m1530a(this.f127174b, null, (AbstractC33016d) objM134224e);
            }
        }
        return this.f127174b.get();
    }

    /* renamed from: f */
    public C33019g m134229f() {
        if (this.f127177e.get() == null) {
            Object objM134224e = m134224e(C33019g.class, m134225h());
            if (objM134224e == null) {
                C0959k.m1530a(this.f127177e, null, C33019g.m134243h());
            } else {
                C0959k.m1530a(this.f127177e, null, (C33019g) objM134224e);
            }
        }
        return this.f127177e.get();
    }

    /* renamed from: g */
    public AbstractC33020h m134230g() {
        if (this.f127175c.get() == null) {
            Object objM134224e = m134224e(AbstractC33020h.class, m134225h());
            if (objM134224e == null) {
                C0959k.m1530a(this.f127175c, null, C33021i.m134253f());
            } else {
                C0959k.m1530a(this.f127175c, null, (AbstractC33020h) objM134224e);
            }
        }
        return this.f127175c.get();
    }

    /* renamed from: i */
    public void m134231i(AbstractC33013a abstractC33013a) {
        if (C0959k.m1530a(this.f127176d, null, abstractC33013a)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f127175c.get());
    }

    /* renamed from: j */
    public void m134232j(AbstractC33014b abstractC33014b) {
        if (C0959k.m1530a(this.f127173a, null, abstractC33014b)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f127173a.get());
    }

    /* renamed from: k */
    public void m134233k(AbstractC33016d abstractC33016d) {
        if (C0959k.m1530a(this.f127174b, null, abstractC33016d)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f127174b.get());
    }

    /* renamed from: l */
    public void m134234l(C33019g c33019g) {
        if (C0959k.m1530a(this.f127177e, null, c33019g)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f127177e.get());
    }

    /* renamed from: m */
    public void m134235m(AbstractC33020h abstractC33020h) {
        if (C0959k.m1530a(this.f127175c, null, abstractC33020h)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f127175c.get());
    }

    /* renamed from: n */
    public void m134236n() {
        C33018f c33018f = f127171f;
        c33018f.f127173a.set(null);
        c33018f.f127174b.set(null);
        c33018f.f127175c.set(null);
        c33018f.f127176d.set(null);
        c33018f.f127177e.set(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        r2 = "rxjava.plugin." + r7.substring(0, r7.length() - 6).substring(14) + ".impl";
        r1 = r10.getProperty(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008b, code lost:
    
        if (r1 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ae, code lost:
    
        throw new java.lang.IllegalStateException("Implementing class declaration for " + r0 + " missing: " + r2);
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m134224e(Class<?> cls, Properties properties) {
        Properties properties2 = (Properties) properties.clone();
        String simpleName = cls.getSimpleName();
        String property = properties2.getProperty("rxjava.plugin." + simpleName + ".implementation");
        if (property == null) {
            try {
                Iterator it = properties2.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String string = entry.getKey().toString();
                    if (string.startsWith("rxjava.plugin.") && string.endsWith(".class") && simpleName.equals(entry.getValue().toString())) {
                        break;
                    }
                }
            } catch (SecurityException e11) {
                e11.printStackTrace();
            }
        }
        if (property != null) {
            try {
                return Class.forName(property).asSubclass(cls).newInstance();
            } catch (ClassCastException e12) {
                throw new IllegalStateException(simpleName + " implementation is not an instance of " + simpleName + ": " + property, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(simpleName + " implementation class not found: " + property, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(simpleName + " implementation not able to be accessed: " + property, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(simpleName + " implementation not able to be instantiated: " + property, e15);
            }
        }
        return null;
    }

    /* renamed from: h */
    public static Properties m134225h() {
        try {
            return System.getProperties();
        } catch (SecurityException unused) {
            return new Properties();
        }
    }
}
