package p1145z4;

import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.gson.BooleanTypeAdapter;
import com.chaoxing.aicommon.utils.gson.DoubleTypeAdapter;
import com.chaoxing.aicommon.utils.gson.FloatTypeAdapter;
import com.chaoxing.aicommon.utils.gson.IntegerTypeAdapter;
import com.chaoxing.aicommon.utils.gson.LongTypeAdapter;
import com.chaoxing.aicommon.utils.gson.StringTypeAdapter;
import com.google.gson.C26861d;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41869a {

    /* renamed from: a */
    public static final IntegerTypeAdapter f151960a = new IntegerTypeAdapter();

    /* renamed from: b */
    public static final LongTypeAdapter f151961b = new LongTypeAdapter();

    /* renamed from: c */
    public static final FloatTypeAdapter f151962c = new FloatTypeAdapter();

    /* renamed from: d */
    public static final DoubleTypeAdapter f151963d = new DoubleTypeAdapter();

    /* renamed from: e */
    public static final BooleanTypeAdapter f151964e = new BooleanTypeAdapter();

    /* renamed from: f */
    public static final StringTypeAdapter f151965f = new StringTypeAdapter();

    /* renamed from: g */
    public static final Map<Type, Object> f151966g = new HashMap();

    /* renamed from: h */
    public static final Map<Class<?>, Object> f151967h = new HashMap();

    /* renamed from: i */
    public static volatile Gson f151968i;

    /* renamed from: c */
    public static Gson m169303c() {
        if (f151968i == null) {
            synchronized (C41869a.class) {
                try {
                    if (f151968i == null) {
                        C26861d c26861dM169304d = m169304d();
                        for (Map.Entry<Type, Object> entry : f151966g.entrySet()) {
                            c26861dM169304d.m107987m(entry.getKey(), entry.getValue());
                        }
                        for (Map.Entry<Class<?>, Object> entry2 : f151967h.entrySet()) {
                            c26861dM169304d.m107989o(entry2.getKey(), entry2.getValue());
                        }
                        f151968i = c26861dM169304d.m107979e();
                    }
                } finally {
                }
            }
        }
        return f151968i;
    }

    /* renamed from: d */
    public static C26861d m169304d() {
        C26861d c26861dM107980f = new C26861d().m107998x().m107980f();
        IntegerTypeAdapter integerTypeAdapter = f151960a;
        C26861d c26861dM107987m = c26861dM107980f.m107987m(Integer.TYPE, integerTypeAdapter).m107987m(Integer.class, integerTypeAdapter);
        LongTypeAdapter longTypeAdapter = f151961b;
        C26861d c26861dM107987m2 = c26861dM107987m.m107987m(Long.TYPE, longTypeAdapter).m107987m(Long.class, longTypeAdapter);
        FloatTypeAdapter floatTypeAdapter = f151962c;
        C26861d c26861dM107987m3 = c26861dM107987m2.m107987m(Float.TYPE, floatTypeAdapter).m107987m(Float.class, floatTypeAdapter);
        DoubleTypeAdapter doubleTypeAdapter = f151963d;
        C26861d c26861dM107987m4 = c26861dM107987m3.m107987m(Double.TYPE, doubleTypeAdapter).m107987m(Double.class, doubleTypeAdapter);
        BooleanTypeAdapter booleanTypeAdapter = f151964e;
        return c26861dM107987m4.m107987m(Boolean.TYPE, booleanTypeAdapter).m107987m(Boolean.class, booleanTypeAdapter).m107987m(String.class, f151965f);
    }

    /* renamed from: e */
    public static void m169305e(@NonNull Type type, @NonNull Object typeAdapter) {
        f151966g.put(type, typeAdapter);
        f151968i = null;
    }

    /* renamed from: f */
    public static void m169306f(Class<?> baseType, Object typeAdapter) {
        f151967h.put(baseType, typeAdapter);
        f151968i = null;
    }

    /* renamed from: a */
    public static <T> T m169301a(String str, Class<T> cls) {
        return (T) m169303c().m107935r(str, cls);
    }

    /* renamed from: b */
    public static <T> T m169302b(String str, Type type) {
        return (T) m169303c().m107936s(str, type);
    }

    /* renamed from: g */
    public static String m169307g(Object src) {
        return m169303c().m107913D(src);
    }
}
