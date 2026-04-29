package p1069x0;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.util.C4271s0;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.analytics.pro.C30777bt;
import com.vivo.push.PushClientConstants;
import io.noties.markwon.ext.latex.C34207e;
import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.KParameter;
import p755m0.InterfaceC37587b;
import p755m0.InterfaceC37589d;
import p772n0.C37835j;
import uz.C40592d;
import y50.C41560d;
import y50.C41561e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41263e {

    /* renamed from: a */
    public static final long f149946a = -3750763034362895579L;

    /* renamed from: b */
    public static final long f149947b = 1099511628211L;

    /* renamed from: c */
    public static boolean f149948c = true;

    /* renamed from: d */
    public static boolean f149949d;

    /* renamed from: e */
    public static boolean f149950e;

    /* renamed from: f */
    public static volatile Class f149951f;

    /* renamed from: g */
    public static volatile boolean f149952g;

    /* renamed from: h */
    public static volatile boolean f149953h;

    /* renamed from: i */
    public static volatile Constructor f149954i;

    /* renamed from: j */
    public static volatile Method f149955j;

    /* renamed from: k */
    public static volatile Method f149956k;

    /* renamed from: l */
    public static volatile Method f149957l;

    /* renamed from: m */
    public static volatile boolean f149958m;

    /* renamed from: n */
    public static volatile Map<Class, String[]> f149959n;

    /* renamed from: o */
    public static volatile boolean f149960o;

    /* renamed from: p */
    public static ConcurrentMap<String, Class<?>> f149961p = new ConcurrentHashMap(256, 0.75f, 1);

    /* renamed from: q */
    public static Class<?> f149962q;

    /* renamed from: r */
    public static boolean f149963r;

    /* renamed from: s */
    public static boolean f149964s;

    /* renamed from: t */
    public static Class<? extends Annotation> f149965t;

    /* renamed from: K */
    public static Constructor m166991K(Constructor[] constructorArr) {
        return m166992L(constructorArr, null);
    }

    /* renamed from: L */
    public static Constructor m166992L(Constructor[] constructorArr, String[] strArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            if ((strArr == null || parameterTypes.length == strArr.length) && ((parameterTypes.length <= 0 || !parameterTypes[parameterTypes.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker")) && (constructor == null || constructor.getParameterTypes().length < parameterTypes.length))) {
                constructor = constructor2;
            }
        }
        return constructor;
    }

    /* renamed from: W */
    public static boolean m167003W(Method method) {
        if (method == null) {
            return false;
        }
        if (!f149964s) {
            try {
                f149965t = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } catch (Throwable th2) {
                f149964s = true;
                throw th2;
            }
            f149964s = true;
        }
        Class<? extends Annotation> cls = f149965t;
        return (cls == null || m166986F(method, cls) == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static <T> T m167011d(Object obj, Type type, C37835j c37835j) {
        if (obj == 0) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
        }
        if (type instanceof Class) {
            return (T) m167009b(obj, (Class) type, c37835j);
        }
        if (type instanceof ParameterizedType) {
            return (T) m167010c(obj, (ParameterizedType) type, c37835j);
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new JSONException("can not cast to : " + type);
    }

    /* renamed from: i */
    public static Character m167016i(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to char, value : " + obj);
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new JSONException("can not cast to char, value : " + obj);
    }

    /* renamed from: w */
    public static List<C41260b> m167030w(Class<?> cls, Map<String, String> map) {
        return m167031x(cls, map, true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x0.e$a */
    public static class a implements Comparator<Method> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Method method, Method method2) {
            int iCompareTo = method.getName().compareTo(method2.getName());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            Class<?> returnType = method.getReturnType();
            Class<?> returnType2 = method2.getReturnType();
            if (returnType.equals(returnType2)) {
                return 0;
            }
            if (returnType.isAssignableFrom(returnType2)) {
                return -1;
            }
            if (!returnType2.isAssignableFrom(returnType)) {
                return 0;
            }
            return 1;
        }
    }

    /* renamed from: H */
    public static List<C41260b> m166988H(Class<?> cls, boolean z11, Map<String, C41260b> map) {
        ArrayList arrayList = new ArrayList();
        InterfaceC37589d interfaceC37589d = (InterfaceC37589d) m166984D(cls, InterfaceC37589d.class);
        String[] strArrOrders = interfaceC37589d != null ? interfaceC37589d.orders() : null;
        if (strArrOrders == null || strArrOrders.length <= 0) {
            arrayList.addAll(map.values());
            if (z11) {
                Collections.sort(arrayList);
            }
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (C41260b c41260b : map.values()) {
            linkedHashMap.put(c41260b.f149913a, c41260b);
        }
        for (String str : strArrOrders) {
            C41260b c41260b2 = (C41260b) linkedHashMap.get(str);
            if (c41260b2 != null) {
                arrayList.add(c41260b2);
                linkedHashMap.remove(str);
            }
        }
        arrayList.addAll(linkedHashMap.values());
        return arrayList;
    }

    /* renamed from: I */
    public static Type m166989I(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? m166989I(((Class) type).getGenericSuperclass()) : type;
    }

    /* renamed from: J */
    public static String[] m166990J(Class cls) {
        if (f149954i == null && !f149953h) {
            try {
                f149954i = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                f149953h = true;
            }
        }
        if (f149954i == null) {
            return null;
        }
        if (f149955j == null && !f149953h) {
            try {
                f149955j = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", null);
            } catch (Throwable unused2) {
                f149953h = true;
            }
        }
        if (f149956k == null && !f149953h) {
            try {
                f149956k = InterfaceC35738i.class.getMethod("getParameters", null);
            } catch (Throwable unused3) {
                f149953h = true;
            }
        }
        if (f149957l == null && !f149953h) {
            try {
                f149957l = KParameter.class.getMethod("getName", null);
            } catch (Throwable unused4) {
                f149953h = true;
            }
        }
        if (f149958m) {
            return null;
        }
        try {
            Iterator it = ((Iterable) f149955j.invoke(f149954i.newInstance(cls), null)).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) f149956k.invoke(next, null);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) f149956k.invoke(obj, null);
            String[] strArr = new String[list2.size()];
            for (int i11 = 0; i11 < list2.size(); i11++) {
                strArr[i11] = (String) f149957l.invoke(list2.get(i11), null);
            }
            return strArr;
        } catch (Throwable th2) {
            th2.printStackTrace();
            f149958m = true;
            return null;
        }
    }

    /* renamed from: N */
    public static String m166994N(Map<String, Field> map, String str, String str2, int i11) {
        if (f149950e && !map.containsKey(str2)) {
            String strSubstring = str.substring(i11);
            if (map.containsKey(strSubstring)) {
                return strSubstring;
            }
        }
        return str2;
    }

    /* renamed from: O */
    public static String m166995O(String str) {
        return Character.toLowerCase(str.charAt(3)) + str.substring(4);
    }

    /* renamed from: Q */
    public static int m166997Q(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.intValueExact() : bigDecimal.intValue();
    }

    /* renamed from: R */
    public static boolean m166998R(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && m166998R(genericSuperclass);
    }

    /* renamed from: S */
    public static boolean m166999S(Class<?> cls, String str) {
        InterfaceC37589d interfaceC37589d = (InterfaceC37589d) m166984D(cls, InterfaceC37589d.class);
        if (interfaceC37589d != null) {
            String[] strArrIncludes = interfaceC37589d.includes();
            if (strArrIncludes.length > 0) {
                for (String str2 : strArrIncludes) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : interfaceC37589d.ignores()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        if (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) {
            return false;
        }
        return m166999S(cls.getSuperclass(), str);
    }

    /* renamed from: T */
    public static boolean m167000T(Class cls) {
        if (f149951f == null && !f149952g) {
            try {
                f149951f = Metadata.class;
            } catch (Throwable unused) {
                f149952g = true;
            }
        }
        return f149951f != null && cls.isAnnotationPresent(f149951f);
    }

    /* renamed from: U */
    public static boolean m167001U(Class cls, String str) {
        String[] strArr;
        if (f149959n == null && !f149960o) {
            try {
                HashMap map = new HashMap();
                map.put(Class.forName("y50.c"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(Class.forName("y50.l"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(Class.forName("y50.o"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(C41561e.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(C41560d.class, new String[]{"getEndInclusive", "isEmpty"});
                f149959n = map;
            } catch (Throwable unused) {
                f149960o = true;
            }
        }
        return (f149959n == null || (strArr = f149959n.get(cls)) == null || Arrays.binarySearch(strArr, str) < 0) ? false : true;
    }

    /* renamed from: X */
    public static long m167004X(Number number) {
        if (number == null) {
            return 0L;
        }
        return number instanceof BigDecimal ? ((BigDecimal) number).longValueExact() : number.longValue();
    }

    /* renamed from: Y */
    public static long m167005Y(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0L;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.longValueExact() : bigDecimal.longValue();
    }

    /* renamed from: Z */
    public static void m167006Z(AccessibleObject accessibleObject) {
        if (f149948c && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (Throwable unused) {
                f149948c = false;
            }
        }
    }

    /* renamed from: a */
    public static byte m167007a(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (byte) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.byteValueExact() : bigDecimal.byteValue();
    }

    /* renamed from: a0 */
    public static short m167008a0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (short) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.shortValueExact() : bigDecimal.shortValue();
    }

    /* renamed from: h */
    public static byte[] m167015h(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return C41261c.m166974c((String) obj);
        }
        throw new JSONException("can not cast to byte[], value : " + obj);
    }

    /* renamed from: o */
    public static <T> T m167022o(Map<String, Object> map, Class<T> cls, C37835j c37835j) {
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get(PushClientConstants.TAG_CLASS_NAME);
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                return (T) new StackTraceElement(str, str2, str3, number == null ? 0 : number instanceof BigDecimal ? ((BigDecimal) number).intValueExact() : number.intValue());
            }
            if (map.get(AbstractC3746g.DEFAULT_TYPE_KEY) instanceof String) {
                if (c37835j == null) {
                    C37835j c37835j2 = C37835j.f139702g;
                }
                throw new JSONException("TODO");
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                } else {
                    new JSONObject(map);
                }
                if (c37835j == null) {
                    C37835j.m155628m();
                }
                throw new JSONException("TODO");
            }
            if (cls == Locale.class) {
                Object obj = map.get("language");
                Object obj2 = map.get(C30777bt.f117938O);
                if (obj instanceof String) {
                    String str4 = (String) obj;
                    if (obj2 instanceof String) {
                        return (T) new Locale(str4, (String) obj2);
                    }
                    if (obj2 == null) {
                        return (T) new Locale(str4);
                    }
                }
            }
            if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            }
            if (cls == LinkedHashMap.class && (map instanceof JSONObject)) {
                T t11 = (T) ((JSONObject) map).getInnerMap();
                if (t11 instanceof LinkedHashMap) {
                    return t11;
                }
                new LinkedHashMap().putAll(t11);
            }
            return (T) C3885l.m10613q().m10675p(cls).mo9767s(map, 0L);
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    /* renamed from: r */
    public static Date m167025r(Object obj) {
        return (Date) C4271s0.m11185a(obj, Date.class);
    }

    /* renamed from: s */
    public static String m167026s(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: t */
    public static Timestamp m167027t(Object obj) {
        return (Timestamp) C4271s0.m11185a(obj, Timestamp.class);
    }

    /* renamed from: v */
    public static void m167029v(Class<?> cls, Map<String, String> map, PropertyNamingStrategy propertyNamingStrategy, Map<String, C41260b> map2, Field[] fieldArr) {
        String strLabel;
        int i11;
        int i12;
        int i13;
        for (Field field : fieldArr) {
            if (!Modifier.isStatic(field.getModifiers())) {
                InterfaceC37587b interfaceC37587b = (InterfaceC37587b) m166985E(field, InterfaceC37587b.class);
                String name = field.getName();
                if (interfaceC37587b == null) {
                    strLabel = null;
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                } else if (interfaceC37587b.serialize()) {
                    int iOrdinal = interfaceC37587b.ordinal();
                    int iM9856of = SerializerFeature.m9856of(interfaceC37587b.serialzeFeatures());
                    int iM9835of = Feature.m9835of(interfaceC37587b.parseFeatures());
                    if (interfaceC37587b.name().length() != 0) {
                        name = interfaceC37587b.name();
                    }
                    strLabel = interfaceC37587b.label().length() != 0 ? interfaceC37587b.label() : null;
                    i11 = iOrdinal;
                    i12 = iM9856of;
                    i13 = iM9835of;
                }
                if (map == null || (name = map.get(name)) != null) {
                    if (propertyNamingStrategy != null) {
                        name = propertyNamingStrategy.translate(name);
                    }
                    String str = name;
                    if (!map2.containsKey(str)) {
                        map2.put(str, new C41260b(str, null, field, cls, null, i11, i12, i13, null, interfaceC37587b, strLabel));
                    }
                }
            }
        }
    }

    /* renamed from: x */
    public static List<C41260b> m167031x(Class<?> cls, Map<String, String> map, boolean z11) {
        InterfaceC37589d interfaceC37589d = (InterfaceC37589d) m166984D(cls, InterfaceC37589d.class);
        HashMap map2 = new HashMap();
        C37835j.m155629r(cls, map2);
        return m167032y(cls, interfaceC37589d, map, map2, z11, PropertyNamingStrategy.CamelCase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x0468, code lost:
    
        if (r0 == null) goto L202;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0413 A[PHI: r12
  0x0413: PHI (r12v7 java.util.Map<java.lang.String, java.lang.reflect.Field>) = 
  (r12v6 java.util.Map<java.lang.String, java.lang.reflect.Field>)
  (r12v8 java.util.Map<java.lang.String, java.lang.reflect.Field>)
  (r12v8 java.util.Map<java.lang.String, java.lang.reflect.Field>)
 binds: [B:228:0x0411, B:231:0x041a, B:241:0x0439] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x046c A[PHI: r0
  0x046c: PHI (r0v29 java.lang.String) = (r0v19 java.lang.String), (r0v31 java.lang.String) binds: [B:244:0x0458, B:246:0x045e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105 A[PHI: r6 r8 r21
  0x0105: PHI (r6v14 java.lang.String[]) = (r6v1 java.lang.String[]), (r6v1 java.lang.String[]), (r6v16 java.lang.String[]) binds: [B:44:0x00c9, B:46:0x00d3, B:48:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r8v14 java.lang.annotation.Annotation[][]) = 
  (r8v1 java.lang.annotation.Annotation[][])
  (r8v1 java.lang.annotation.Annotation[][])
  (r8v16 java.lang.annotation.Annotation[][])
 binds: [B:44:0x00c9, B:46:0x00d3, B:48:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r21v2 java.lang.reflect.Constructor<?>[]) = 
  (r21v0 java.lang.reflect.Constructor<?>[])
  (r21v7 java.lang.reflect.Constructor<?>[])
  (r21v7 java.lang.reflect.Constructor<?>[])
 binds: [B:44:0x00c9, B:46:0x00d3, B:48:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<C41260b> m167032y(Class<?> cls, InterfaceC37589d interfaceC37589d, Map<String, String> map, Map<String, Field> map2, boolean z11, PropertyNamingStrategy propertyNamingStrategy) throws NoSuchMethodException, SecurityException {
        Method[] methodArr;
        Constructor<?>[] declaredConstructors;
        int i11;
        int i12;
        Class cls2;
        int i13;
        int i14;
        Method[] methodArr2;
        int iOrdinal;
        int iM9856of;
        int iM9835of;
        Class cls3;
        Class<?> cls4;
        String str;
        int i15;
        Map<String, String> map3;
        Map<String, Field> map4;
        String strSubstring;
        Field fieldM155627l;
        InterfaceC37587b interfaceC37587b;
        String strM166994N;
        Field fieldM155627l2;
        Method method;
        Field fieldM155627l3;
        InterfaceC37587b interfaceC37587b2;
        Boolean bool;
        char cCharAt;
        int iBinarySearch;
        int i16;
        Field fieldM155627l4;
        Constructor constructorM166991K;
        Class<?> cls5 = cls;
        Map<String, String> map5 = map;
        Map<String, Field> map6 = map2;
        PropertyNamingStrategy propertyNamingStrategy2 = propertyNamingStrategy;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM167000T = m167000T(cls5);
        Method[] methods = cls5.getMethods();
        try {
            Arrays.sort(methods, new a());
        } catch (Throwable unused) {
        }
        Constructor<?>[] constructorArr = null;
        String[] strArrM166990J = null;
        short[] sArr = null;
        Annotation[][] annotationArrM166993M = null;
        int i17 = 0;
        for (int length = methods.length; i17 < length; length = i14) {
            Method method2 = methods[i17];
            String name = method2.getName();
            if (Modifier.isStatic(method2.getModifiers())) {
                Map<String, Field> map7 = map6;
                map3 = map5;
                map4 = map7;
                methodArr2 = methods;
                i14 = length;
                i13 = i17;
                declaredConstructors = constructorArr;
            } else {
                Class<?> returnType = method2.getReturnType();
                if (!returnType.equals(Void.TYPE) && method2.getParameterTypes().length == 0 && returnType != ClassLoader.class && returnType != InputStream.class && returnType != Reader.class) {
                    if (name.equals("getMetaClass")) {
                        methodArr = methods;
                        if (!returnType.getName().equals("groovy.lang.MetaClass")) {
                        }
                        Map<String, Field> map8 = map6;
                        map3 = map5;
                        map4 = map8;
                        i14 = length;
                        i13 = i17;
                        declaredConstructors = constructorArr;
                        methodArr2 = methodArr;
                    } else {
                        methodArr = methods;
                    }
                    if ((!name.equals("getSuppressed") || method2.getDeclaringClass() != Throwable.class) && (!zM167000T || !m167001U(cls5, name))) {
                        Boolean bool2 = Boolean.FALSE;
                        InterfaceC37587b interfaceC37587bM166996P = (InterfaceC37587b) m166986F(method2, InterfaceC37587b.class);
                        if (interfaceC37587bM166996P == null) {
                            interfaceC37587bM166996P = m166996P(cls5, method2);
                        }
                        declaredConstructors = constructorArr;
                        if (interfaceC37587bM166996P != null || !zM167000T) {
                            i11 = length;
                            i12 = i17;
                            cls2 = InterfaceC37587b.class;
                        } else if (declaredConstructors != null || (constructorM166991K = m166991K((declaredConstructors = cls5.getDeclaredConstructors()))) == null) {
                            i11 = length;
                            i12 = i17;
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            if (strArrM166990J != null && sArr != null && name.startsWith(C40592d.f148095f)) {
                                String strM167033z = m167033z(name.substring(3));
                                iBinarySearch = Arrays.binarySearch(strArrM166990J, strM167033z);
                                if (iBinarySearch >= 0) {
                                    i16 = 0;
                                    while (i16 < strArrM166990J.length) {
                                        if (strM167033z.equalsIgnoreCase(strArrM166990J[i16])) {
                                            break;
                                        }
                                        i16++;
                                    }
                                    i16 = iBinarySearch;
                                    if (i16 >= 0) {
                                        Annotation[] annotationArr = annotationArrM166993M[sArr[i16]];
                                        if (annotationArr != null) {
                                            int length2 = annotationArr.length;
                                            int i18 = 0;
                                            while (true) {
                                                if (i18 >= length2) {
                                                    break;
                                                }
                                                int i19 = i18;
                                                Annotation annotation = annotationArr[i19];
                                                int i21 = length2;
                                                if (annotation instanceof InterfaceC37587b) {
                                                    interfaceC37587bM166996P = (InterfaceC37587b) annotation;
                                                    break;
                                                }
                                                i18 = i19 + 1;
                                                length2 = i21;
                                            }
                                        }
                                        if (interfaceC37587bM166996P == null && (fieldM155627l4 = C37835j.m155627l(strM167033z, map6)) != null) {
                                            interfaceC37587bM166996P = (InterfaceC37587b) m166985E(fieldM155627l4, InterfaceC37587b.class);
                                        }
                                    }
                                } else {
                                    i16 = iBinarySearch;
                                    if (i16 >= 0) {
                                    }
                                }
                            }
                            cls2 = InterfaceC37587b.class;
                            declaredConstructors = constructorArr2;
                        } else {
                            annotationArrM166993M = m166993M(constructorM166991K);
                            strArrM166990J = m166990J(cls5);
                            if (strArrM166990J != null) {
                                String[] strArr = new String[strArrM166990J.length];
                                i11 = length;
                                System.arraycopy(strArrM166990J, 0, strArr, 0, strArrM166990J.length);
                                Arrays.sort(strArr);
                                short[] sArr2 = new short[strArrM166990J.length];
                                i12 = i17;
                                for (short s11 = 0; s11 < strArrM166990J.length; s11 = (short) (s11 + 1)) {
                                    sArr2[Arrays.binarySearch(strArr, strArrM166990J[s11])] = s11;
                                }
                                strArrM166990J = strArr;
                                sArr = sArr2;
                            }
                            Constructor<?>[] constructorArr22 = declaredConstructors;
                            if (strArrM166990J != null) {
                                String strM167033z2 = m167033z(name.substring(3));
                                iBinarySearch = Arrays.binarySearch(strArrM166990J, strM167033z2);
                                if (iBinarySearch >= 0) {
                                }
                            }
                            cls2 = InterfaceC37587b.class;
                            declaredConstructors = constructorArr22;
                        }
                        short[] sArr3 = sArr;
                        Annotation[][] annotationArr2 = annotationArrM166993M;
                        Method method3 = method2;
                        InterfaceC37587b interfaceC37587b3 = interfaceC37587bM166996P;
                        String[] strArr2 = strArrM166990J;
                        String strLabel = null;
                        if (interfaceC37587b3 != null) {
                            if (interfaceC37587b3.serialize()) {
                                iOrdinal = interfaceC37587b3.ordinal();
                                iM9856of = SerializerFeature.m9856of(interfaceC37587b3.serialzeFeatures());
                                iM9835of = Feature.m9835of(interfaceC37587b3.parseFeatures());
                                if (interfaceC37587b3.name().length() != 0) {
                                    String strName = interfaceC37587b3.name();
                                    if (map5 == null || (strName = map5.get(strName)) != null) {
                                        String str2 = strName;
                                        cls5 = cls;
                                        i13 = i12;
                                        i14 = i11;
                                        methodArr2 = methodArr;
                                        linkedHashMap.put(str2, new C41260b(str2, method3, null, cls5, null, iOrdinal, iM9856of, iM9835of, interfaceC37587b3, null, null));
                                        Map<String, Field> map9 = map6;
                                        map3 = map5;
                                        map4 = map9;
                                        strArrM166990J = strArr2;
                                        sArr = sArr3;
                                        annotationArrM166993M = annotationArr2;
                                    }
                                } else {
                                    cls5 = cls;
                                    i13 = i12;
                                    i14 = i11;
                                    methodArr2 = methodArr;
                                    if (interfaceC37587b3.label().length() != 0) {
                                        strLabel = interfaceC37587b3.label();
                                    }
                                }
                            }
                            Map<String, Field> map10 = map6;
                            map3 = map5;
                            map4 = map10;
                            cls5 = cls;
                            i13 = i12;
                            i14 = i11;
                            methodArr2 = methodArr;
                            strArrM166990J = strArr2;
                            sArr = sArr3;
                            annotationArrM166993M = annotationArr2;
                        } else {
                            cls5 = cls;
                            i13 = i12;
                            i14 = i11;
                            methodArr2 = methodArr;
                            iOrdinal = 0;
                            iM9856of = 0;
                            iM9835of = 0;
                        }
                        if (name.startsWith(C40592d.f148095f)) {
                            if (name.length() >= 4 && !name.equals("getClass") && (!name.equals("getDeclaringClass") || !cls5.isEnum())) {
                                int i22 = 3;
                                char cCharAt2 = name.charAt(3);
                                if (Character.isUpperCase(cCharAt2)) {
                                    strM166994N = m166994N(map6, name, !f149949d ? m167033z(name.substring(i22)) : m166995O(name), i22);
                                    fieldM155627l2 = null;
                                    if (!m166999S(cls5, strM166994N)) {
                                        if (fieldM155627l2 == null) {
                                            fieldM155627l2 = C37835j.m155627l(strM166994N, map6);
                                        }
                                        Field field = fieldM155627l2;
                                        if (fieldM155627l2 == null) {
                                            method = method3;
                                            if (strM166994N.length() > 1 && (cCharAt = strM166994N.charAt(1)) >= 'A' && cCharAt <= 'Z') {
                                                fieldM155627l3 = C37835j.m155627l(m167033z(name.substring(3)), map6);
                                            }
                                            if (fieldM155627l3 == null) {
                                                interfaceC37587b2 = (InterfaceC37587b) m166985E(fieldM155627l3, cls2);
                                                if (interfaceC37587b2 != null) {
                                                    if (interfaceC37587b2.serialize()) {
                                                        iOrdinal = interfaceC37587b2.ordinal();
                                                        iM9856of = SerializerFeature.m9856of(interfaceC37587b2.serialzeFeatures());
                                                        iM9835of = Feature.m9835of(interfaceC37587b2.parseFeatures());
                                                        if (interfaceC37587b2.name().length() != 0) {
                                                            Boolean bool3 = Boolean.TRUE;
                                                            String strName2 = interfaceC37587b2.name();
                                                            if (map5 == null || (strName2 = map5.get(strName2)) != null) {
                                                                strM166994N = strName2;
                                                                bool = bool3;
                                                            }
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (interfaceC37587b2.label().length() != 0) {
                                                            strLabel = interfaceC37587b2.label();
                                                        }
                                                    }
                                                }
                                                if (map5 != null || (strM166994N = map5.get(strM166994N)) != null) {
                                                    if (propertyNamingStrategy2 != null && !bool.booleanValue()) {
                                                        strM166994N = propertyNamingStrategy2.translate(strM166994N);
                                                    }
                                                    Class cls6 = cls2;
                                                    String str3 = strM166994N;
                                                    cls4 = returnType;
                                                    str = name;
                                                    cls3 = cls6;
                                                    i15 = 3;
                                                    Field field2 = fieldM155627l3;
                                                    method3 = method;
                                                    linkedHashMap.put(str3, new C41260b(str3, method3, field2, cls5, null, iOrdinal, iM9856of, iM9835of, interfaceC37587b3, interfaceC37587b2, strLabel));
                                                }
                                            } else {
                                                interfaceC37587b2 = null;
                                            }
                                            bool = bool2;
                                            if (map5 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                strM166994N = propertyNamingStrategy2.translate(strM166994N);
                                            }
                                            Class cls62 = cls2;
                                            String str32 = strM166994N;
                                            cls4 = returnType;
                                            str = name;
                                            cls3 = cls62;
                                            i15 = 3;
                                            Field field22 = fieldM155627l3;
                                            method3 = method;
                                            linkedHashMap.put(str32, new C41260b(str32, method3, field22, cls5, null, iOrdinal, iM9856of, iM9835of, interfaceC37587b3, interfaceC37587b2, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldM155627l3 = field;
                                        if (fieldM155627l3 == null) {
                                        }
                                        bool = bool2;
                                        if (map5 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                        }
                                        Class cls622 = cls2;
                                        String str322 = strM166994N;
                                        cls4 = returnType;
                                        str = name;
                                        cls3 = cls622;
                                        i15 = 3;
                                        Field field222 = fieldM155627l3;
                                        method3 = method;
                                        linkedHashMap.put(str322, new C41260b(str322, method3, field222, cls5, null, iOrdinal, iM9856of, iM9835of, interfaceC37587b3, interfaceC37587b2, strLabel));
                                    }
                                } else if (cCharAt2 > 512) {
                                    i22 = 3;
                                    strM166994N = m166994N(map6, name, !f149949d ? m167033z(name.substring(i22)) : m166995O(name), i22);
                                    fieldM155627l2 = null;
                                    if (!m166999S(cls5, strM166994N)) {
                                    }
                                } else {
                                    if (cCharAt2 == '_') {
                                        strM166994N = name.substring(3);
                                        fieldM155627l2 = map6.get(strM166994N);
                                        if (fieldM155627l2 == null) {
                                            String strSubstring2 = name.substring(4);
                                            Field fieldM155627l5 = C37835j.m155627l(strSubstring2, map6);
                                            if (fieldM155627l5 != null) {
                                                strM166994N = strSubstring2;
                                            }
                                            fieldM155627l2 = fieldM155627l5;
                                        }
                                    } else if (cCharAt2 == 'f') {
                                        fieldM155627l2 = null;
                                        strM166994N = name.substring(3);
                                    } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                        strM166994N = name.substring(3);
                                        Field fieldM155627l6 = C37835j.m155627l(strM166994N, map6);
                                        if (fieldM155627l6 != null) {
                                            fieldM155627l2 = fieldM155627l6;
                                        }
                                    } else {
                                        strM166994N = m167033z(name.substring(3));
                                        fieldM155627l2 = null;
                                    }
                                    if (!m166999S(cls5, strM166994N)) {
                                    }
                                }
                            }
                            Map<String, Field> map92 = map6;
                            map3 = map5;
                            map4 = map92;
                            strArrM166990J = strArr2;
                            sArr = sArr3;
                            annotationArrM166993M = annotationArr2;
                        } else {
                            cls3 = cls2;
                            cls4 = returnType;
                            str = name;
                            i15 = 3;
                        }
                        if (str.startsWith("is") && str.length() >= i15 && (cls4 == Boolean.TYPE || cls4 == Boolean.class)) {
                            char cCharAt3 = str.charAt(2);
                            if (Character.isUpperCase(cCharAt3)) {
                                map4 = map2;
                                strSubstring = m166994N(map4, str, f149949d ? m167033z(str.substring(2)) : Character.toLowerCase(str.charAt(2)) + str.substring(i15), 2);
                            } else {
                                map4 = map2;
                                if (cCharAt3 == '_') {
                                    String strSubstring3 = str.substring(i15);
                                    fieldM155627l = map4.get(strSubstring3);
                                    if (fieldM155627l != null || (fieldM155627l = C37835j.m155627l((strSubstring = str.substring(2)), map4)) == null) {
                                        strSubstring = strSubstring3;
                                    }
                                } else if (cCharAt3 == 'f') {
                                    strSubstring = str.substring(2);
                                } else {
                                    strSubstring = str.substring(2);
                                    fieldM155627l = C37835j.m155627l(strSubstring, map4);
                                    if (fieldM155627l == null) {
                                        map3 = map;
                                    }
                                }
                                if (!m166999S(cls5, strSubstring)) {
                                    if (fieldM155627l == null) {
                                        fieldM155627l = C37835j.m155627l(strSubstring, map4);
                                    }
                                    if (fieldM155627l == null) {
                                        fieldM155627l = C37835j.m155627l(str, map4);
                                    }
                                    if (fieldM155627l != null) {
                                        InterfaceC37587b interfaceC37587b4 = (InterfaceC37587b) m166985E(fieldM155627l, cls3);
                                        if (interfaceC37587b4 == null) {
                                            map3 = map;
                                        } else if (interfaceC37587b4.serialize()) {
                                            iOrdinal = interfaceC37587b4.ordinal();
                                            iM9856of = SerializerFeature.m9856of(interfaceC37587b4.serialzeFeatures());
                                            iM9835of = Feature.m9835of(interfaceC37587b4.parseFeatures());
                                            if (interfaceC37587b4.name().length() != 0) {
                                                strSubstring = interfaceC37587b4.name();
                                                if (map != null) {
                                                    map3 = map;
                                                    strSubstring = map3.get(strSubstring);
                                                } else {
                                                    map3 = map;
                                                }
                                                if (interfaceC37587b4.label().length() != 0) {
                                                    strLabel = interfaceC37587b4.label();
                                                }
                                            }
                                        }
                                        interfaceC37587b = interfaceC37587b4;
                                    } else {
                                        map3 = map;
                                        interfaceC37587b = null;
                                    }
                                    if (map3 == null || (strSubstring = map3.get(strSubstring)) != null) {
                                        propertyNamingStrategy2 = propertyNamingStrategy;
                                        if (propertyNamingStrategy != null) {
                                            strSubstring = propertyNamingStrategy2.translate(strSubstring);
                                        }
                                        String str4 = strSubstring;
                                        if (!linkedHashMap.containsKey(str4)) {
                                            linkedHashMap.put(str4, new C41260b(str4, method3, fieldM155627l, cls5, null, iOrdinal, iM9856of, iM9835of, interfaceC37587b3, interfaceC37587b, strLabel));
                                        }
                                    }
                                    strArrM166990J = strArr2;
                                    sArr = sArr3;
                                    annotationArrM166993M = annotationArr2;
                                }
                            }
                            fieldM155627l = null;
                            if (!m166999S(cls5, strSubstring)) {
                            }
                        } else {
                            map3 = map;
                            map4 = map2;
                        }
                        propertyNamingStrategy2 = propertyNamingStrategy;
                        strArrM166990J = strArr2;
                        sArr = sArr3;
                        annotationArrM166993M = annotationArr2;
                    }
                    Map<String, Field> map82 = map6;
                    map3 = map5;
                    map4 = map82;
                    i14 = length;
                    i13 = i17;
                    declaredConstructors = constructorArr;
                    methodArr2 = methodArr;
                }
            }
            constructorArr = declaredConstructors;
            i17 = i13 + 1;
            Map<String, String> map11 = map3;
            map6 = map4;
            map5 = map11;
            methods = methodArr2;
        }
        m167029v(cls5, map5, propertyNamingStrategy2, linkedHashMap, cls5.getFields());
        return m166988H(cls5, z11, linkedHashMap);
    }

    /* renamed from: z */
    public static String m167033z(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    /* renamed from: D */
    public static <A extends Annotation> A m166984D(Class<?> cls, Class<A> cls2) {
        Class cls3;
        A a11 = (A) cls.getAnnotation(cls2);
        Type mixInAnnotations = AbstractC3746g.getMixInAnnotations(cls);
        if (mixInAnnotations instanceof Class) {
            cls3 = (Class) mixInAnnotations;
        } else {
            cls3 = null;
        }
        if (cls3 != null) {
            A a12 = (A) cls3.getAnnotation(cls2);
            Annotation[] annotations = cls3.getAnnotations();
            if (a12 == null && annotations.length > 0) {
                for (Annotation annotation : annotations) {
                    a12 = (A) annotation.annotationType().getAnnotation(cls2);
                    if (a12 != null) {
                        break;
                    }
                }
            }
            if (a12 != null) {
                return a12;
            }
        }
        Annotation[] annotations2 = cls.getAnnotations();
        if (a11 == null && annotations2.length > 0) {
            for (Annotation annotation2 : annotations2) {
                a11 = (A) annotation2.annotationType().getAnnotation(cls2);
                if (a11 != null) {
                    return a11;
                }
            }
        }
        return a11;
    }

    /* renamed from: E */
    public static <A extends Annotation> A m166985E(Field field, Class<A> cls) throws NoSuchFieldException {
        Class superclass;
        A a11;
        A a12 = (A) field.getAnnotation(cls);
        Type mixInAnnotations = AbstractC3746g.getMixInAnnotations(field.getDeclaringClass());
        Field declaredField = null;
        if (mixInAnnotations instanceof Class) {
            superclass = (Class) mixInAnnotations;
        } else {
            superclass = null;
        }
        if (superclass != null) {
            String name = field.getName();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredField = superclass.getDeclaredField(name);
                    break;
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField != null && (a11 = (A) declaredField.getAnnotation(cls)) != null) {
                return a11;
            }
        }
        return a12;
    }

    /* renamed from: F */
    public static <A extends Annotation> A m166986F(Method method, Class<A> cls) throws NoSuchMethodException, SecurityException {
        Class superclass;
        A a11;
        A a12 = (A) method.getAnnotation(cls);
        Type mixInAnnotations = AbstractC3746g.getMixInAnnotations(method.getDeclaringClass());
        Method declaredMethod = null;
        if (mixInAnnotations instanceof Class) {
            superclass = (Class) mixInAnnotations;
        } else {
            superclass = null;
        }
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (a11 = (A) declaredMethod.getAnnotation(cls)) != null) {
                return a11;
            }
        }
        return a12;
    }

    /* renamed from: G */
    public static Class<?> m166987G(Type type) {
        return C4271s0.m11190f(type);
    }

    /* renamed from: M */
    public static Annotation[][] m166993M(Constructor constructor) throws NoSuchMethodException, SecurityException {
        Class cls;
        Annotation[][] parameterAnnotations;
        Constructor declaredConstructor;
        Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
        Type mixInAnnotations = AbstractC3746g.getMixInAnnotations(constructor.getDeclaringClass());
        Constructor constructor2 = null;
        if (mixInAnnotations instanceof Class) {
            cls = (Class) mixInAnnotations;
        } else {
            cls = null;
        }
        if (cls != null) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ArrayList arrayList = new ArrayList(2);
            for (Class<?> enclosingClass = cls.getEnclosingClass(); enclosingClass != null; enclosingClass = enclosingClass.getEnclosingClass()) {
                arrayList.add(enclosingClass);
            }
            int size = arrayList.size();
            Class superclass = cls;
            while (true) {
                if (superclass == null || superclass == Object.class) {
                    break;
                }
                try {
                    if (size != 0) {
                        Class<?>[] clsArr = new Class[parameterTypes.length + size];
                        System.arraycopy(parameterTypes, 0, clsArr, size, parameterTypes.length);
                        for (int i11 = size; i11 > 0; i11--) {
                            int i12 = i11 - 1;
                            clsArr[i12] = (Class) arrayList.get(i12);
                        }
                        declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    } else {
                        declaredConstructor = cls.getDeclaredConstructor(parameterTypes);
                    }
                    constructor2 = declaredConstructor;
                } catch (NoSuchMethodException unused) {
                    size--;
                    superclass = superclass.getSuperclass();
                }
            }
            if (constructor2 != null && (parameterAnnotations = constructor2.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    /* renamed from: P */
    public static InterfaceC37587b m166996P(Class<?> cls, Method method) throws SecurityException {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i11 = 0;
                        while (true) {
                            if (i11 < parameterTypes.length) {
                                if (!parameterTypes2[i11].equals(parameterTypes[i11])) {
                                    break;
                                }
                                i11++;
                            } else {
                                InterfaceC37587b interfaceC37587b = (InterfaceC37587b) m166986F(method2, InterfaceC37587b.class);
                                if (interfaceC37587b != null) {
                                    return interfaceC37587b;
                                }
                            }
                        }
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < parameterTypes3.length) {
                            if (!parameterTypes4[i12].equals(parameterTypes3[i12])) {
                                break;
                            }
                            i12++;
                        } else {
                            InterfaceC37587b interfaceC37587b2 = (InterfaceC37587b) m166986F(method3, InterfaceC37587b.class);
                            if (interfaceC37587b2 != null) {
                                return interfaceC37587b2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: V */
    public static boolean m167002V(Class<?> cls) {
        return C4271s0.m11197m(cls);
    }

    /* renamed from: b */
    public static <T> T m167009b(Object obj, Class<T> cls, C37835j c37835j) {
        return (T) C4271s0.m11186b(obj, cls, c37835j.m155642n());
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [T, java.util.HashMap, java.util.Map] */
    /* renamed from: c */
    public static <T> T m167010c(Object obj, ParameterizedType parameterizedType, C37835j c37835j) {
        Object objM167011d;
        T t11;
        Object objM167011d2;
        Type rawType = parameterizedType.getRawType();
        if (rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof List) {
                List list = (List) obj;
                ?? r102 = (T) new ArrayList(list.size());
                for (int i11 = 0; i11 < list.size(); i11++) {
                    Object obj2 = list.get(i11);
                    if (type instanceof Class) {
                        if (obj2 != null && obj2.getClass() == JSONObject.class) {
                            objM167011d = ((JSONObject) obj2).toJavaObject((Class) type, c37835j, 0);
                        } else {
                            objM167011d = m167009b(obj2, (Class) type, c37835j);
                        }
                    } else {
                        objM167011d = m167011d(obj2, type, c37835j);
                    }
                    r102.add(objM167011d);
                }
                return r102;
            }
        }
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == Collection.class || rawType == List.class || rawType == ArrayList.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                if (rawType != Set.class && rawType != HashSet.class) {
                    if (rawType == TreeSet.class) {
                        t11 = (T) new TreeSet();
                    } else {
                        t11 = (T) new ArrayList();
                    }
                } else {
                    t11 = (T) new HashSet();
                }
                for (T t12 : (Iterable) obj) {
                    if (type2 instanceof Class) {
                        if (t12 != null && t12.getClass() == JSONObject.class) {
                            objM167011d2 = ((JSONObject) t12).toJavaObject((Class) type2, c37835j, 0);
                        } else {
                            objM167011d2 = m167009b(t12, (Class) type2, c37835j);
                        }
                    } else {
                        objM167011d2 = m167011d(t12, type2, c37835j);
                    }
                    ((Collection) t11).add(objM167011d2);
                }
                return t11;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                ?? r103 = (T) new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    r103.put(m167011d(entry.getKey(), type3, c37835j), m167011d(entry.getValue(), type4, c37835j));
                }
                return r103;
            }
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return null;
        }
        if (parameterizedType.getActualTypeArguments().length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return (T) m167011d(obj, rawType, c37835j);
        }
        if (rawType == Map.Entry.class && (obj instanceof Map)) {
            Map map = (Map) obj;
            if (map.size() == 1) {
                return (T) ((Map.Entry) map.entrySet().iterator().next());
            }
        }
        if (rawType instanceof Class) {
            if (c37835j == null) {
                C37835j c37835j2 = C37835j.f139702g;
            }
            throw new JSONException("TODO : " + parameterizedType);
        }
        throw new JSONException("can not cast to : " + parameterizedType);
    }

    /* renamed from: e */
    public static BigDecimal m167012e(Object obj) {
        return C4271s0.m11199o(obj);
    }

    /* renamed from: f */
    public static Boolean m167013f(Object obj) {
        return C4271s0.m11201q(obj);
    }

    /* renamed from: g */
    public static Byte m167014g(Object obj) {
        return C4271s0.m11203s(obj);
    }

    /* renamed from: j */
    public static java.util.Date m167017j(Object obj) {
        return C4271s0.m11205u(obj);
    }

    /* renamed from: k */
    public static Double m167018k(Object obj) {
        return C4271s0.m11206v(obj);
    }

    /* renamed from: l */
    public static Float m167019l(Object obj) {
        return C4271s0.m11208x(obj);
    }

    /* renamed from: m */
    public static Integer m167020m(Object obj) {
        return C4271s0.m11180B(obj);
    }

    /* renamed from: n */
    public static <T> T m167021n(Object obj, Class<T> cls) {
        return (T) C4271s0.m11185a(obj, cls);
    }

    /* renamed from: p */
    public static Long m167023p(Object obj) {
        return C4271s0.m11181C(obj);
    }

    /* renamed from: q */
    public static Short m167024q(Object obj) {
        return C4271s0.m11183E(obj);
    }

    /* renamed from: u */
    public static Type m167028u(GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        String str = "[";
        while (genericComponentType instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
            str = str + str;
        }
        if (genericComponentType instanceof Class) {
            Class cls = (Class) genericComponentType;
            if (cls.isPrimitive()) {
                try {
                    if (cls == Boolean.TYPE) {
                        return Class.forName(str + "Z");
                    }
                    if (cls == Character.TYPE) {
                        return Class.forName(str + "C");
                    }
                    if (cls == Byte.TYPE) {
                        return Class.forName(str + NBSSpanMetricUnit.Byte);
                    }
                    if (cls == Short.TYPE) {
                        return Class.forName(str + ExifInterface.LATITUDE_SOUTH);
                    }
                    if (cls == Integer.TYPE) {
                        return Class.forName(str + "I");
                    }
                    if (cls == Long.TYPE) {
                        return Class.forName(str + "J");
                    }
                    if (cls == Float.TYPE) {
                        return Class.forName(str + "F");
                    }
                    if (cls == Double.TYPE) {
                        return Class.forName(str + "D");
                    }
                    return genericArrayType;
                } catch (ClassNotFoundException unused) {
                    return genericArrayType;
                }
            }
            return genericArrayType;
        }
        return genericArrayType;
    }

    /* renamed from: A */
    public static long m166981A(String str) {
        long jCharAt = -3750763034362895579L;
        for (int i11 = 0; i11 < str.length(); i11++) {
            jCharAt = (jCharAt ^ str.charAt(i11)) * 1099511628211L;
        }
        return jCharAt;
    }

    /* renamed from: B */
    public static long m166982B(String str) {
        long j11 = -3750763034362895579L;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '_' && cCharAt != '-') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + C34207e.f129636e);
                }
                j11 = (j11 ^ cCharAt) * 1099511628211L;
            }
        }
        return j11;
    }

    /* renamed from: C */
    public static long m166983C(String str) {
        long j11 = -3750763034362895579L;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = (char) (cCharAt + C34207e.f129636e);
            }
            j11 = (j11 ^ cCharAt) * 1099511628211L;
        }
        return j11;
    }
}
