package p961t9;

import androidx.annotation.NonNull;
import com.chaoxing.android.gson.BooleanTypeAdapter;
import com.chaoxing.android.gson.DoubleTypeAdapter;
import com.chaoxing.android.gson.FloatTypeAdapter;
import com.chaoxing.android.gson.IntegerTypeAdapter;
import com.chaoxing.android.gson.LongTypeAdapter;
import com.chaoxing.android.gson.StringTypeAdapter;
import com.google.gson.C26861d;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40262a {

    /* renamed from: a */
    public static final IntegerTypeAdapter f146563a = new IntegerTypeAdapter();

    /* renamed from: b */
    public static final LongTypeAdapter f146564b = new LongTypeAdapter();

    /* renamed from: c */
    public static final FloatTypeAdapter f146565c = new FloatTypeAdapter();

    /* renamed from: d */
    public static final DoubleTypeAdapter f146566d = new DoubleTypeAdapter();

    /* renamed from: e */
    public static final BooleanTypeAdapter f146567e = new BooleanTypeAdapter();

    /* renamed from: f */
    public static final StringTypeAdapter f146568f = new StringTypeAdapter();

    /* renamed from: g */
    public static final Map<Type, Object> f146569g = new HashMap();

    /* renamed from: h */
    public static final Map<Class<?>, Object> f146570h = new HashMap();

    /* renamed from: i */
    public static volatile Gson f146571i;

    /* renamed from: c */
    public static Gson m163450c() {
        if (f146571i == null) {
            synchronized (C40262a.class) {
                try {
                    if (f146571i == null) {
                        C26861d c26861dM163451d = m163451d();
                        for (Map.Entry<Type, Object> entry : f146569g.entrySet()) {
                            c26861dM163451d.m107987m(entry.getKey(), entry.getValue());
                        }
                        for (Map.Entry<Class<?>, Object> entry2 : f146570h.entrySet()) {
                            c26861dM163451d.m107989o(entry2.getKey(), entry2.getValue());
                        }
                        f146571i = c26861dM163451d.m107979e();
                    }
                } finally {
                }
            }
        }
        return f146571i;
    }

    /* renamed from: d */
    public static C26861d m163451d() {
        C26861d c26861dM107980f = new C26861d().m107998x().m107980f();
        IntegerTypeAdapter integerTypeAdapter = f146563a;
        C26861d c26861dM107987m = c26861dM107980f.m107987m(Integer.TYPE, integerTypeAdapter).m107987m(Integer.class, integerTypeAdapter);
        LongTypeAdapter longTypeAdapter = f146564b;
        C26861d c26861dM107987m2 = c26861dM107987m.m107987m(Long.TYPE, longTypeAdapter).m107987m(Long.class, longTypeAdapter);
        FloatTypeAdapter floatTypeAdapter = f146565c;
        C26861d c26861dM107987m3 = c26861dM107987m2.m107987m(Float.TYPE, floatTypeAdapter).m107987m(Float.class, floatTypeAdapter);
        DoubleTypeAdapter doubleTypeAdapter = f146566d;
        C26861d c26861dM107987m4 = c26861dM107987m3.m107987m(Double.TYPE, doubleTypeAdapter).m107987m(Double.class, doubleTypeAdapter);
        BooleanTypeAdapter booleanTypeAdapter = f146567e;
        return c26861dM107987m4.m107987m(Boolean.TYPE, booleanTypeAdapter).m107987m(Boolean.class, booleanTypeAdapter).m107987m(String.class, f146568f);
    }

    /* renamed from: e */
    public static void m163452e(@NonNull Type type, @NonNull Object typeAdapter) {
        f146569g.put(type, typeAdapter);
        f146571i = null;
    }

    /* renamed from: f */
    public static void m163453f(Class<?> baseType, Object typeAdapter) {
        f146570h.put(baseType, typeAdapter);
        f146571i = null;
    }

    /* renamed from: a */
    public static <T> T m163448a(String str, Class<T> cls) {
        return (T) m163450c().m107935r(str, cls);
    }

    /* renamed from: b */
    public static <T> T m163449b(String str, Type type) {
        return (T) m163450c().m107936s(str, type);
    }

    /* renamed from: g */
    public static String m163454g(Object src) {
        return m163450c().m107913D(src);
    }
}
