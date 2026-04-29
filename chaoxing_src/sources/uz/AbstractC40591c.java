package uz;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40591c<T, V> {

    /* renamed from: a */
    public final String f148093a;

    /* renamed from: b */
    public final Class<V> f148094b;

    /* renamed from: a */
    public abstract V mo164122a(T t11);

    /* renamed from: d */
    public boolean mo165170d() {
        return false;
    }

    /* renamed from: e */
    public static <T, V> AbstractC40591c<T, V> m165167e(Class<T> cls, Class<V> cls2, String str) {
        return new C40592d(cls, cls2, str);
    }

    /* renamed from: b */
    public String m165168b() {
        return this.f148093a;
    }

    /* renamed from: c */
    public Class<V> m165169c() {
        return this.f148094b;
    }

    /* renamed from: f */
    public void mo165164f(T t11, V v11) {
        throw new UnsupportedOperationException("Property " + m165168b() + " is read-only");
    }

    public AbstractC40591c(Class<V> cls, String str) {
        this.f148093a = str;
        this.f148094b = cls;
    }
}
