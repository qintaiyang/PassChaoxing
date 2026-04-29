package p412z4;

import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.gson.BooleanTypeAdapter;
import com.chaoxing.aicommon.utils.gson.DoubleTypeAdapter;
import com.chaoxing.aicommon.utils.gson.FloatTypeAdapter;
import com.chaoxing.aicommon.utils.gson.IntegerTypeAdapter;
import com.chaoxing.aicommon.utils.gson.LongTypeAdapter;
import com.chaoxing.aicommon.utils.gson.StringTypeAdapter;
import com.google.gson.Gson;
import com.google.gson.d;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7905a {

    /* renamed from: a */
    public static final IntegerTypeAdapter f24683a = new IntegerTypeAdapter();

    /* renamed from: b */
    public static final LongTypeAdapter f24684b = new LongTypeAdapter();

    /* renamed from: c */
    public static final FloatTypeAdapter f24685c = new FloatTypeAdapter();

    /* renamed from: d */
    public static final DoubleTypeAdapter f24686d = new DoubleTypeAdapter();

    /* renamed from: e */
    public static final BooleanTypeAdapter f24687e = new BooleanTypeAdapter();

    /* renamed from: f */
    public static final StringTypeAdapter f24688f = new StringTypeAdapter();

    /* renamed from: g */
    public static final Map<Type, Object> f24689g = new HashMap();

    /* renamed from: h */
    public static final Map<Class<?>, Object> f24690h = new HashMap();

    /* renamed from: i */
    public static volatile Gson f24691i;

    /* renamed from: c */
    public static Gson m26115c() {
        if (f24691i == null) {
            synchronized (C7905a.class) {
                try {
                    if (f24691i == null) {
                        d dVarM26116d = m26116d();
                        for (Map.Entry<Type, Object> entry : f24689g.entrySet()) {
                            dVarM26116d.m(entry.getKey(), entry.getValue());
                        }
                        for (Map.Entry<Class<?>, Object> entry2 : f24690h.entrySet()) {
                            dVarM26116d.o(entry2.getKey(), entry2.getValue());
                        }
                        f24691i = dVarM26116d.e();
                    }
                } finally {
                }
            }
        }
        return f24691i;
    }

    /* renamed from: d */
    public static d m26116d() {
        d dVarF = new d().x().f();
        IntegerTypeAdapter integerTypeAdapter = f24683a;
        d dVarM = dVarF.m(Integer.TYPE, integerTypeAdapter).m(Integer.class, integerTypeAdapter);
        LongTypeAdapter longTypeAdapter = f24684b;
        d dVarM2 = dVarM.m(Long.TYPE, longTypeAdapter).m(Long.class, longTypeAdapter);
        FloatTypeAdapter floatTypeAdapter = f24685c;
        d dVarM3 = dVarM2.m(Float.TYPE, floatTypeAdapter).m(Float.class, floatTypeAdapter);
        DoubleTypeAdapter doubleTypeAdapter = f24686d;
        d dVarM4 = dVarM3.m(Double.TYPE, doubleTypeAdapter).m(Double.class, doubleTypeAdapter);
        BooleanTypeAdapter booleanTypeAdapter = f24687e;
        return dVarM4.m(Boolean.TYPE, booleanTypeAdapter).m(Boolean.class, booleanTypeAdapter).m(String.class, f24688f);
    }

    /* renamed from: e */
    public static void m26117e(@NonNull Type type, @NonNull Object typeAdapter) {
        f24689g.put(type, typeAdapter);
        f24691i = null;
    }

    /* renamed from: f */
    public static void m26118f(Class<?> baseType, Object typeAdapter) {
        f24690h.put(baseType, typeAdapter);
        f24691i = null;
    }

    /* renamed from: a */
    public static <T> T m26113a(String str, Class<T> cls) {
        return (T) m26115c().r(str, cls);
    }

    /* renamed from: b */
    public static <T> T m26114b(String str, Type type) {
        return (T) m26115c().s(str, type);
    }

    /* renamed from: g */
    public static String m26119g(Object src) {
        return m26115c().D(src);
    }
}
