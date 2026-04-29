package f90;

import androidx.camera.view.C0764k;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5877f {

    /* renamed from: f */
    public static final C5877f f18488f = new C5877f();

    /* renamed from: g */
    public static final AbstractC5873b f18489g = new a();

    /* renamed from: a */
    public final AtomicReference<AbstractC5873b> f18490a = new AtomicReference<>();

    /* renamed from: b */
    public final AtomicReference<AbstractC5875d> f18491b = new AtomicReference<>();

    /* renamed from: c */
    public final AtomicReference<AbstractC5879h> f18492c = new AtomicReference<>();

    /* renamed from: d */
    public final AtomicReference<AbstractC5872a> f18493d = new AtomicReference<>();

    /* renamed from: e */
    public final AtomicReference<C5878g> f18494e = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f90.f$a */
    public static class a extends AbstractC5873b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f90.f$b */
    public class b extends AbstractC5872a {
        public b() {
        }
    }

    @Deprecated
    /* renamed from: c */
    public static C5877f m19842c() {
        return f18488f;
    }

    /* renamed from: a */
    public AbstractC5872a m19845a() {
        if (this.f18493d.get() == null) {
            Object objM19843e = m19843e(AbstractC5872a.class, m19844h());
            if (objM19843e == null) {
                C0764k.m594a(this.f18493d, null, new b());
            } else {
                C0764k.m594a(this.f18493d, null, (AbstractC5872a) objM19843e);
            }
        }
        return this.f18493d.get();
    }

    /* renamed from: b */
    public AbstractC5873b m19846b() {
        if (this.f18490a.get() == null) {
            Object objM19843e = m19843e(AbstractC5873b.class, m19844h());
            if (objM19843e == null) {
                C0764k.m594a(this.f18490a, null, f18489g);
            } else {
                C0764k.m594a(this.f18490a, null, (AbstractC5873b) objM19843e);
            }
        }
        return this.f18490a.get();
    }

    /* renamed from: d */
    public AbstractC5875d m19847d() {
        if (this.f18491b.get() == null) {
            Object objM19843e = m19843e(AbstractC5875d.class, m19844h());
            if (objM19843e == null) {
                C0764k.m594a(this.f18491b, null, C5876e.m19841f());
            } else {
                C0764k.m594a(this.f18491b, null, (AbstractC5875d) objM19843e);
            }
        }
        return this.f18491b.get();
    }

    /* renamed from: f */
    public C5878g m19848f() {
        if (this.f18494e.get() == null) {
            Object objM19843e = m19843e(C5878g.class, m19844h());
            if (objM19843e == null) {
                C0764k.m594a(this.f18494e, null, C5878g.m19862h());
            } else {
                C0764k.m594a(this.f18494e, null, (C5878g) objM19843e);
            }
        }
        return this.f18494e.get();
    }

    /* renamed from: g */
    public AbstractC5879h m19849g() {
        if (this.f18492c.get() == null) {
            Object objM19843e = m19843e(AbstractC5879h.class, m19844h());
            if (objM19843e == null) {
                C0764k.m594a(this.f18492c, null, C5880i.m19872f());
            } else {
                C0764k.m594a(this.f18492c, null, (AbstractC5879h) objM19843e);
            }
        }
        return this.f18492c.get();
    }

    /* renamed from: i */
    public void m19850i(AbstractC5872a abstractC5872a) {
        if (C0764k.m594a(this.f18493d, null, abstractC5872a)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f18492c.get());
    }

    /* renamed from: j */
    public void m19851j(AbstractC5873b abstractC5873b) {
        if (C0764k.m594a(this.f18490a, null, abstractC5873b)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f18490a.get());
    }

    /* renamed from: k */
    public void m19852k(AbstractC5875d abstractC5875d) {
        if (C0764k.m594a(this.f18491b, null, abstractC5875d)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f18491b.get());
    }

    /* renamed from: l */
    public void m19853l(C5878g c5878g) {
        if (C0764k.m594a(this.f18494e, null, c5878g)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f18494e.get());
    }

    /* renamed from: m */
    public void m19854m(AbstractC5879h abstractC5879h) {
        if (C0764k.m594a(this.f18492c, null, abstractC5879h)) {
            return;
        }
        throw new IllegalStateException("Another strategy was already registered: " + this.f18492c.get());
    }

    /* renamed from: n */
    public void m19855n() {
        C5877f c5877f = f18488f;
        c5877f.f18490a.set(null);
        c5877f.f18491b.set(null);
        c5877f.f18492c.set(null);
        c5877f.f18493d.set(null);
        c5877f.f18494e.set(null);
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
    public static Object m19843e(Class<?> cls, Properties properties) {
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
            } catch (SecurityException e10) {
                e10.printStackTrace();
            }
        }
        if (property != null) {
            try {
                return Class.forName(property).asSubclass(cls).newInstance();
            } catch (ClassCastException e11) {
                throw new IllegalStateException(simpleName + " implementation is not an instance of " + simpleName + ": " + property, e11);
            } catch (ClassNotFoundException e12) {
                throw new IllegalStateException(simpleName + " implementation class not found: " + property, e12);
            } catch (IllegalAccessException e13) {
                throw new IllegalStateException(simpleName + " implementation not able to be accessed: " + property, e13);
            } catch (InstantiationException e14) {
                throw new IllegalStateException(simpleName + " implementation not able to be instantiated: " + property, e14);
            }
        }
        return null;
    }

    /* renamed from: h */
    public static Properties m19844h() {
        try {
            return System.getProperties();
        } catch (SecurityException unused) {
            return new Properties();
        }
    }
}
