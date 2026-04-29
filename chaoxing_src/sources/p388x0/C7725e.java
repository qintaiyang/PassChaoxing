package p388x0;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.util.C3745s0;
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
import kotlin.reflect.KParameter;
import kotlin.reflect.i;
import p272m0.InterfaceC6206b;
import p272m0.InterfaceC6208d;
import p282n0.C6265j;
import y50.d;
import y50.e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7725e {

    /* renamed from: a */
    public static final long f23737a = -3750763034362895579L;

    /* renamed from: b */
    public static final long f23738b = 1099511628211L;

    /* renamed from: c */
    public static boolean f23739c = true;

    /* renamed from: d */
    public static boolean f23740d;

    /* renamed from: e */
    public static boolean f23741e;

    /* renamed from: f */
    public static volatile Class f23742f;

    /* renamed from: g */
    public static volatile boolean f23743g;

    /* renamed from: h */
    public static volatile boolean f23744h;

    /* renamed from: i */
    public static volatile Constructor f23745i;

    /* renamed from: j */
    public static volatile Method f23746j;

    /* renamed from: k */
    public static volatile Method f23747k;

    /* renamed from: l */
    public static volatile Method f23748l;

    /* renamed from: m */
    public static volatile boolean f23749m;

    /* renamed from: n */
    public static volatile Map<Class, String[]> f23750n;

    /* renamed from: o */
    public static volatile boolean f23751o;

    /* renamed from: p */
    public static ConcurrentMap<String, Class<?>> f23752p = new ConcurrentHashMap(256, 0.75f, 1);

    /* renamed from: q */
    public static Class<?> f23753q;

    /* renamed from: r */
    public static boolean f23754r;

    /* renamed from: s */
    public static boolean f23755s;

    /* renamed from: t */
    public static Class<? extends Annotation> f23756t;

    /* renamed from: K */
    public static Constructor m25295K(Constructor[] constructorArr) {
        return m25296L(constructorArr, null);
    }

    /* renamed from: L */
    public static Constructor m25296L(Constructor[] constructorArr, String[] strArr) {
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
    public static boolean m25307W(Method method) {
        if (method == null) {
            return false;
        }
        if (!f23755s) {
            try {
                f23756t = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } catch (Throwable th) {
                f23755s = true;
                throw th;
            }
            f23755s = true;
        }
        Class<? extends Annotation> cls = f23756t;
        return (cls == null || m25290F(method, cls) == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static <T> T m25315d(Object obj, Type type, C6265j c6265j) {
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
            return (T) m25313b(obj, (Class) type, c6265j);
        }
        if (type instanceof ParameterizedType) {
            return (T) m25314c(obj, (ParameterizedType) type, c6265j);
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new JSONException("can not cast to : " + type);
    }

    /* renamed from: i */
    public static Character m25320i(Object obj) {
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
    public static List<C7722b> m25334w(Class<?> cls, Map<String, String> map) {
        return m25335x(cls, map, true);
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
    public static List<C7722b> m25292H(Class<?> cls, boolean z9, Map<String, C7722b> map) {
        ArrayList arrayList = new ArrayList();
        InterfaceC6208d interfaceC6208d = (InterfaceC6208d) m25288D(cls, InterfaceC6208d.class);
        String[] strArrOrders = interfaceC6208d != null ? interfaceC6208d.orders() : null;
        if (strArrOrders == null || strArrOrders.length <= 0) {
            arrayList.addAll(map.values());
            if (z9) {
                Collections.sort(arrayList);
            }
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (C7722b c7722b : map.values()) {
            linkedHashMap.put(c7722b.f23704a, c7722b);
        }
        for (String str : strArrOrders) {
            C7722b c7722b2 = (C7722b) linkedHashMap.get(str);
            if (c7722b2 != null) {
                arrayList.add(c7722b2);
                linkedHashMap.remove(str);
            }
        }
        arrayList.addAll(linkedHashMap.values());
        return arrayList;
    }

    /* renamed from: I */
    public static Type m25293I(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? m25293I(((Class) type).getGenericSuperclass()) : type;
    }

    /* renamed from: J */
    public static String[] m25294J(Class cls) {
        if (f23745i == null && !f23744h) {
            try {
                f23745i = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                f23744h = true;
            }
        }
        if (f23745i == null) {
            return null;
        }
        if (f23746j == null && !f23744h) {
            try {
                f23746j = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", null);
            } catch (Throwable unused2) {
                f23744h = true;
            }
        }
        if (f23747k == null && !f23744h) {
            try {
                f23747k = i.class.getMethod("getParameters", null);
            } catch (Throwable unused3) {
                f23744h = true;
            }
        }
        if (f23748l == null && !f23744h) {
            try {
                f23748l = KParameter.class.getMethod("getName", null);
            } catch (Throwable unused4) {
                f23744h = true;
            }
        }
        if (f23749m) {
            return null;
        }
        try {
            Iterator it = ((Iterable) f23746j.invoke(f23745i.newInstance(cls), null)).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) f23747k.invoke(next, null);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) f23747k.invoke(obj, null);
            String[] strArr = new String[list2.size()];
            for (int i9 = 0; i9 < list2.size(); i9++) {
                strArr[i9] = (String) f23748l.invoke(list2.get(i9), null);
            }
            return strArr;
        } catch (Throwable th) {
            th.printStackTrace();
            f23749m = true;
            return null;
        }
    }

    /* renamed from: N */
    public static String m25298N(Map<String, Field> map, String str, String str2, int i9) {
        if (f23741e && !map.containsKey(str2)) {
            String strSubstring = str.substring(i9);
            if (map.containsKey(strSubstring)) {
                return strSubstring;
            }
        }
        return str2;
    }

    /* renamed from: O */
    public static String m25299O(String str) {
        return Character.toLowerCase(str.charAt(3)) + str.substring(4);
    }

    /* renamed from: Q */
    public static int m25301Q(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.intValueExact() : bigDecimal.intValue();
    }

    /* renamed from: R */
    public static boolean m25302R(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && m25302R(genericSuperclass);
    }

    /* renamed from: S */
    public static boolean m25303S(Class<?> cls, String str) {
        InterfaceC6208d interfaceC6208d = (InterfaceC6208d) m25288D(cls, InterfaceC6208d.class);
        if (interfaceC6208d != null) {
            String[] strArrIncludes = interfaceC6208d.includes();
            if (strArrIncludes.length > 0) {
                for (String str2 : strArrIncludes) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : interfaceC6208d.ignores()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        if (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) {
            return false;
        }
        return m25303S(cls.getSuperclass(), str);
    }

    /* renamed from: T */
    public static boolean m25304T(Class cls) {
        if (f23742f == null && !f23743g) {
            try {
                f23742f = Metadata.class;
            } catch (Throwable unused) {
                f23743g = true;
            }
        }
        return f23742f != null && cls.isAnnotationPresent(f23742f);
    }

    /* renamed from: U */
    public static boolean m25305U(Class cls, String str) {
        String[] strArr;
        if (f23750n == null && !f23751o) {
            try {
                HashMap map = new HashMap();
                map.put(Class.forName("y50.c"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(Class.forName("y50.l"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(Class.forName("y50.o"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(e.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(d.class, new String[]{"getEndInclusive", "isEmpty"});
                f23750n = map;
            } catch (Throwable unused) {
                f23751o = true;
            }
        }
        return (f23750n == null || (strArr = f23750n.get(cls)) == null || Arrays.binarySearch(strArr, str) < 0) ? false : true;
    }

    /* renamed from: X */
    public static long m25308X(Number number) {
        if (number == null) {
            return 0L;
        }
        return number instanceof BigDecimal ? ((BigDecimal) number).longValueExact() : number.longValue();
    }

    /* renamed from: Y */
    public static long m25309Y(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0L;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.longValueExact() : bigDecimal.longValue();
    }

    /* renamed from: Z */
    public static void m25310Z(AccessibleObject accessibleObject) {
        if (f23739c && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (Throwable unused) {
                f23739c = false;
            }
        }
    }

    /* renamed from: a */
    public static byte m25311a(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (byte) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.byteValueExact() : bigDecimal.byteValue();
    }

    /* renamed from: a0 */
    public static short m25312a0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (short) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.shortValueExact() : bigDecimal.shortValue();
    }

    /* renamed from: h */
    public static byte[] m25319h(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return C7723c.m25278c((String) obj);
        }
        throw new JSONException("can not cast to byte[], value : " + obj);
    }

    /* renamed from: o */
    public static <T> T m25326o(Map<String, Object> map, Class<T> cls, C6265j c6265j) {
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                return (T) new StackTraceElement(str, str2, str3, number == null ? 0 : number instanceof BigDecimal ? ((BigDecimal) number).intValueExact() : number.intValue());
            }
            if (map.get(AbstractC3221g.DEFAULT_TYPE_KEY) instanceof String) {
                if (c6265j == null) {
                    C6265j c6265j2 = C6265j.f19263g;
                }
                throw new JSONException("TODO");
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                } else {
                    new JSONObject(map);
                }
                if (c6265j == null) {
                    C6265j.m20829m();
                }
                throw new JSONException("TODO");
            }
            if (cls == Locale.class) {
                Object obj = map.get("language");
                Object obj2 = map.get("country");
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
                T t9 = (T) ((JSONObject) map).getInnerMap();
                if (t9 instanceof LinkedHashMap) {
                    return t9;
                }
                new LinkedHashMap().putAll(t9);
            }
            return (T) C3359l.m7331q().m7393p(cls).mo6479s(map, 0L);
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    /* renamed from: r */
    public static Date m25329r(Object obj) {
        return (Date) C3745s0.m7903a(obj, Date.class);
    }

    /* renamed from: s */
    public static String m25330s(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: t */
    public static Timestamp m25331t(Object obj) {
        return (Timestamp) C3745s0.m7903a(obj, Timestamp.class);
    }

    /* renamed from: v */
    public static void m25333v(Class<?> cls, Map<String, String> map, PropertyNamingStrategy propertyNamingStrategy, Map<String, C7722b> map2, Field[] fieldArr) {
        String strLabel;
        int i9;
        int i10;
        int i11;
        for (Field field : fieldArr) {
            if (!Modifier.isStatic(field.getModifiers())) {
                InterfaceC6206b interfaceC6206b = (InterfaceC6206b) m25289E(field, InterfaceC6206b.class);
                String name = field.getName();
                if (interfaceC6206b == null) {
                    strLabel = null;
                    i9 = 0;
                    i10 = 0;
                    i11 = 0;
                } else if (interfaceC6206b.serialize()) {
                    int iOrdinal = interfaceC6206b.ordinal();
                    int iM6568of = SerializerFeature.m6568of(interfaceC6206b.serialzeFeatures());
                    int iM6547of = Feature.m6547of(interfaceC6206b.parseFeatures());
                    if (interfaceC6206b.name().length() != 0) {
                        name = interfaceC6206b.name();
                    }
                    strLabel = interfaceC6206b.label().length() != 0 ? interfaceC6206b.label() : null;
                    i9 = iOrdinal;
                    i10 = iM6568of;
                    i11 = iM6547of;
                }
                if (map == null || (name = map.get(name)) != null) {
                    if (propertyNamingStrategy != null) {
                        name = propertyNamingStrategy.translate(name);
                    }
                    String str = name;
                    if (!map2.containsKey(str)) {
                        map2.put(str, new C7722b(str, null, field, cls, null, i9, i10, i11, null, interfaceC6206b, strLabel));
                    }
                }
            }
        }
    }

    /* renamed from: x */
    public static List<C7722b> m25335x(Class<?> cls, Map<String, String> map, boolean z9) {
        InterfaceC6208d interfaceC6208d = (InterfaceC6208d) m25288D(cls, InterfaceC6208d.class);
        HashMap map2 = new HashMap();
        C6265j.m20830r(cls, map2);
        return m25336y(cls, interfaceC6208d, map, map2, z9, PropertyNamingStrategy.CamelCase);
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
    public static List<C7722b> m25336y(Class<?> cls, InterfaceC6208d interfaceC6208d, Map<String, String> map, Map<String, Field> map2, boolean z9, PropertyNamingStrategy propertyNamingStrategy) throws NoSuchMethodException, SecurityException {
        Method[] methodArr;
        Constructor<?>[] declaredConstructors;
        int i9;
        int i10;
        Class cls2;
        int i11;
        int i12;
        Method[] methodArr2;
        int iOrdinal;
        int iM6568of;
        int iM6547of;
        Class cls3;
        Class<?> cls4;
        String str;
        int i13;
        Map<String, String> map3;
        Map<String, Field> map4;
        String strSubstring;
        Field fieldM20828l;
        InterfaceC6206b interfaceC6206b;
        String strM25298N;
        Field fieldM20828l2;
        Method method;
        Field fieldM20828l3;
        InterfaceC6206b interfaceC6206b2;
        Boolean bool;
        char cCharAt;
        int iBinarySearch;
        int i14;
        Field fieldM20828l4;
        Constructor constructorM25295K;
        Class<?> cls5 = cls;
        Map<String, String> map5 = map;
        Map<String, Field> map6 = map2;
        PropertyNamingStrategy propertyNamingStrategy2 = propertyNamingStrategy;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM25304T = m25304T(cls5);
        Method[] methods = cls5.getMethods();
        try {
            Arrays.sort(methods, new a());
        } catch (Throwable unused) {
        }
        Constructor<?>[] constructorArr = null;
        String[] strArrM25294J = null;
        short[] sArr = null;
        Annotation[][] annotationArrM25297M = null;
        int i15 = 0;
        for (int length = methods.length; i15 < length; length = i12) {
            Method method2 = methods[i15];
            String name = method2.getName();
            if (Modifier.isStatic(method2.getModifiers())) {
                Map<String, Field> map7 = map6;
                map3 = map5;
                map4 = map7;
                methodArr2 = methods;
                i12 = length;
                i11 = i15;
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
                        i12 = length;
                        i11 = i15;
                        declaredConstructors = constructorArr;
                        methodArr2 = methodArr;
                    } else {
                        methodArr = methods;
                    }
                    if ((!name.equals("getSuppressed") || method2.getDeclaringClass() != Throwable.class) && (!zM25304T || !m25305U(cls5, name))) {
                        Boolean bool2 = Boolean.FALSE;
                        InterfaceC6206b interfaceC6206bM25300P = (InterfaceC6206b) m25290F(method2, InterfaceC6206b.class);
                        if (interfaceC6206bM25300P == null) {
                            interfaceC6206bM25300P = m25300P(cls5, method2);
                        }
                        declaredConstructors = constructorArr;
                        if (interfaceC6206bM25300P != null || !zM25304T) {
                            i9 = length;
                            i10 = i15;
                            cls2 = InterfaceC6206b.class;
                        } else if (declaredConstructors != null || (constructorM25295K = m25295K((declaredConstructors = cls5.getDeclaredConstructors()))) == null) {
                            i9 = length;
                            i10 = i15;
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            if (strArrM25294J != null && sArr != null && name.startsWith("get")) {
                                String strM25337z = m25337z(name.substring(3));
                                iBinarySearch = Arrays.binarySearch(strArrM25294J, strM25337z);
                                if (iBinarySearch >= 0) {
                                    i14 = 0;
                                    while (i14 < strArrM25294J.length) {
                                        if (strM25337z.equalsIgnoreCase(strArrM25294J[i14])) {
                                            break;
                                        }
                                        i14++;
                                    }
                                    i14 = iBinarySearch;
                                    if (i14 >= 0) {
                                        Annotation[] annotationArr = annotationArrM25297M[sArr[i14]];
                                        if (annotationArr != null) {
                                            int length2 = annotationArr.length;
                                            int i16 = 0;
                                            while (true) {
                                                if (i16 >= length2) {
                                                    break;
                                                }
                                                int i17 = i16;
                                                Annotation annotation = annotationArr[i17];
                                                int i18 = length2;
                                                if (annotation instanceof InterfaceC6206b) {
                                                    interfaceC6206bM25300P = (InterfaceC6206b) annotation;
                                                    break;
                                                }
                                                i16 = i17 + 1;
                                                length2 = i18;
                                            }
                                        }
                                        if (interfaceC6206bM25300P == null && (fieldM20828l4 = C6265j.m20828l(strM25337z, map6)) != null) {
                                            interfaceC6206bM25300P = (InterfaceC6206b) m25289E(fieldM20828l4, InterfaceC6206b.class);
                                        }
                                    }
                                } else {
                                    i14 = iBinarySearch;
                                    if (i14 >= 0) {
                                    }
                                }
                            }
                            cls2 = InterfaceC6206b.class;
                            declaredConstructors = constructorArr2;
                        } else {
                            annotationArrM25297M = m25297M(constructorM25295K);
                            strArrM25294J = m25294J(cls5);
                            if (strArrM25294J != null) {
                                String[] strArr = new String[strArrM25294J.length];
                                i9 = length;
                                System.arraycopy(strArrM25294J, 0, strArr, 0, strArrM25294J.length);
                                Arrays.sort(strArr);
                                short[] sArr2 = new short[strArrM25294J.length];
                                i10 = i15;
                                for (short s9 = 0; s9 < strArrM25294J.length; s9 = (short) (s9 + 1)) {
                                    sArr2[Arrays.binarySearch(strArr, strArrM25294J[s9])] = s9;
                                }
                                strArrM25294J = strArr;
                                sArr = sArr2;
                            }
                            Constructor<?>[] constructorArr22 = declaredConstructors;
                            if (strArrM25294J != null) {
                                String strM25337z2 = m25337z(name.substring(3));
                                iBinarySearch = Arrays.binarySearch(strArrM25294J, strM25337z2);
                                if (iBinarySearch >= 0) {
                                }
                            }
                            cls2 = InterfaceC6206b.class;
                            declaredConstructors = constructorArr22;
                        }
                        short[] sArr3 = sArr;
                        Annotation[][] annotationArr2 = annotationArrM25297M;
                        Method method3 = method2;
                        InterfaceC6206b interfaceC6206b3 = interfaceC6206bM25300P;
                        String[] strArr2 = strArrM25294J;
                        String strLabel = null;
                        if (interfaceC6206b3 != null) {
                            if (interfaceC6206b3.serialize()) {
                                iOrdinal = interfaceC6206b3.ordinal();
                                iM6568of = SerializerFeature.m6568of(interfaceC6206b3.serialzeFeatures());
                                iM6547of = Feature.m6547of(interfaceC6206b3.parseFeatures());
                                if (interfaceC6206b3.name().length() != 0) {
                                    String strName = interfaceC6206b3.name();
                                    if (map5 == null || (strName = map5.get(strName)) != null) {
                                        String str2 = strName;
                                        cls5 = cls;
                                        i11 = i10;
                                        i12 = i9;
                                        methodArr2 = methodArr;
                                        linkedHashMap.put(str2, new C7722b(str2, method3, null, cls5, null, iOrdinal, iM6568of, iM6547of, interfaceC6206b3, null, null));
                                        Map<String, Field> map9 = map6;
                                        map3 = map5;
                                        map4 = map9;
                                        strArrM25294J = strArr2;
                                        sArr = sArr3;
                                        annotationArrM25297M = annotationArr2;
                                    }
                                } else {
                                    cls5 = cls;
                                    i11 = i10;
                                    i12 = i9;
                                    methodArr2 = methodArr;
                                    if (interfaceC6206b3.label().length() != 0) {
                                        strLabel = interfaceC6206b3.label();
                                    }
                                }
                            }
                            Map<String, Field> map10 = map6;
                            map3 = map5;
                            map4 = map10;
                            cls5 = cls;
                            i11 = i10;
                            i12 = i9;
                            methodArr2 = methodArr;
                            strArrM25294J = strArr2;
                            sArr = sArr3;
                            annotationArrM25297M = annotationArr2;
                        } else {
                            cls5 = cls;
                            i11 = i10;
                            i12 = i9;
                            methodArr2 = methodArr;
                            iOrdinal = 0;
                            iM6568of = 0;
                            iM6547of = 0;
                        }
                        if (name.startsWith("get")) {
                            if (name.length() >= 4 && !name.equals("getClass") && (!name.equals("getDeclaringClass") || !cls5.isEnum())) {
                                int i19 = 3;
                                char cCharAt2 = name.charAt(3);
                                if (Character.isUpperCase(cCharAt2)) {
                                    strM25298N = m25298N(map6, name, !f23740d ? m25337z(name.substring(i19)) : m25299O(name), i19);
                                    fieldM20828l2 = null;
                                    if (!m25303S(cls5, strM25298N)) {
                                        if (fieldM20828l2 == null) {
                                            fieldM20828l2 = C6265j.m20828l(strM25298N, map6);
                                        }
                                        Field field = fieldM20828l2;
                                        if (fieldM20828l2 == null) {
                                            method = method3;
                                            if (strM25298N.length() > 1 && (cCharAt = strM25298N.charAt(1)) >= 'A' && cCharAt <= 'Z') {
                                                fieldM20828l3 = C6265j.m20828l(m25337z(name.substring(3)), map6);
                                            }
                                            if (fieldM20828l3 == null) {
                                                interfaceC6206b2 = (InterfaceC6206b) m25289E(fieldM20828l3, cls2);
                                                if (interfaceC6206b2 != null) {
                                                    if (interfaceC6206b2.serialize()) {
                                                        iOrdinal = interfaceC6206b2.ordinal();
                                                        iM6568of = SerializerFeature.m6568of(interfaceC6206b2.serialzeFeatures());
                                                        iM6547of = Feature.m6547of(interfaceC6206b2.parseFeatures());
                                                        if (interfaceC6206b2.name().length() != 0) {
                                                            Boolean bool3 = Boolean.TRUE;
                                                            String strName2 = interfaceC6206b2.name();
                                                            if (map5 == null || (strName2 = map5.get(strName2)) != null) {
                                                                strM25298N = strName2;
                                                                bool = bool3;
                                                            }
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (interfaceC6206b2.label().length() != 0) {
                                                            strLabel = interfaceC6206b2.label();
                                                        }
                                                    }
                                                }
                                                if (map5 != null || (strM25298N = map5.get(strM25298N)) != null) {
                                                    if (propertyNamingStrategy2 != null && !bool.booleanValue()) {
                                                        strM25298N = propertyNamingStrategy2.translate(strM25298N);
                                                    }
                                                    Class cls6 = cls2;
                                                    String str3 = strM25298N;
                                                    cls4 = returnType;
                                                    str = name;
                                                    cls3 = cls6;
                                                    i13 = 3;
                                                    Field field2 = fieldM20828l3;
                                                    method3 = method;
                                                    linkedHashMap.put(str3, new C7722b(str3, method3, field2, cls5, null, iOrdinal, iM6568of, iM6547of, interfaceC6206b3, interfaceC6206b2, strLabel));
                                                }
                                            } else {
                                                interfaceC6206b2 = null;
                                            }
                                            bool = bool2;
                                            if (map5 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                strM25298N = propertyNamingStrategy2.translate(strM25298N);
                                            }
                                            Class cls62 = cls2;
                                            String str32 = strM25298N;
                                            cls4 = returnType;
                                            str = name;
                                            cls3 = cls62;
                                            i13 = 3;
                                            Field field22 = fieldM20828l3;
                                            method3 = method;
                                            linkedHashMap.put(str32, new C7722b(str32, method3, field22, cls5, null, iOrdinal, iM6568of, iM6547of, interfaceC6206b3, interfaceC6206b2, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldM20828l3 = field;
                                        if (fieldM20828l3 == null) {
                                        }
                                        bool = bool2;
                                        if (map5 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                        }
                                        Class cls622 = cls2;
                                        String str322 = strM25298N;
                                        cls4 = returnType;
                                        str = name;
                                        cls3 = cls622;
                                        i13 = 3;
                                        Field field222 = fieldM20828l3;
                                        method3 = method;
                                        linkedHashMap.put(str322, new C7722b(str322, method3, field222, cls5, null, iOrdinal, iM6568of, iM6547of, interfaceC6206b3, interfaceC6206b2, strLabel));
                                    }
                                } else if (cCharAt2 > 512) {
                                    i19 = 3;
                                    strM25298N = m25298N(map6, name, !f23740d ? m25337z(name.substring(i19)) : m25299O(name), i19);
                                    fieldM20828l2 = null;
                                    if (!m25303S(cls5, strM25298N)) {
                                    }
                                } else {
                                    if (cCharAt2 == '_') {
                                        strM25298N = name.substring(3);
                                        fieldM20828l2 = map6.get(strM25298N);
                                        if (fieldM20828l2 == null) {
                                            String strSubstring2 = name.substring(4);
                                            Field fieldM20828l5 = C6265j.m20828l(strSubstring2, map6);
                                            if (fieldM20828l5 != null) {
                                                strM25298N = strSubstring2;
                                            }
                                            fieldM20828l2 = fieldM20828l5;
                                        }
                                    } else if (cCharAt2 == 'f') {
                                        fieldM20828l2 = null;
                                        strM25298N = name.substring(3);
                                    } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                        strM25298N = name.substring(3);
                                        Field fieldM20828l6 = C6265j.m20828l(strM25298N, map6);
                                        if (fieldM20828l6 != null) {
                                            fieldM20828l2 = fieldM20828l6;
                                        }
                                    } else {
                                        strM25298N = m25337z(name.substring(3));
                                        fieldM20828l2 = null;
                                    }
                                    if (!m25303S(cls5, strM25298N)) {
                                    }
                                }
                            }
                            Map<String, Field> map92 = map6;
                            map3 = map5;
                            map4 = map92;
                            strArrM25294J = strArr2;
                            sArr = sArr3;
                            annotationArrM25297M = annotationArr2;
                        } else {
                            cls3 = cls2;
                            cls4 = returnType;
                            str = name;
                            i13 = 3;
                        }
                        if (str.startsWith("is") && str.length() >= i13 && (cls4 == Boolean.TYPE || cls4 == Boolean.class)) {
                            char cCharAt3 = str.charAt(2);
                            if (Character.isUpperCase(cCharAt3)) {
                                map4 = map2;
                                strSubstring = m25298N(map4, str, f23740d ? m25337z(str.substring(2)) : Character.toLowerCase(str.charAt(2)) + str.substring(i13), 2);
                            } else {
                                map4 = map2;
                                if (cCharAt3 == '_') {
                                    String strSubstring3 = str.substring(i13);
                                    fieldM20828l = map4.get(strSubstring3);
                                    if (fieldM20828l != null || (fieldM20828l = C6265j.m20828l((strSubstring = str.substring(2)), map4)) == null) {
                                        strSubstring = strSubstring3;
                                    }
                                } else if (cCharAt3 == 'f') {
                                    strSubstring = str.substring(2);
                                } else {
                                    strSubstring = str.substring(2);
                                    fieldM20828l = C6265j.m20828l(strSubstring, map4);
                                    if (fieldM20828l == null) {
                                        map3 = map;
                                    }
                                }
                                if (!m25303S(cls5, strSubstring)) {
                                    if (fieldM20828l == null) {
                                        fieldM20828l = C6265j.m20828l(strSubstring, map4);
                                    }
                                    if (fieldM20828l == null) {
                                        fieldM20828l = C6265j.m20828l(str, map4);
                                    }
                                    if (fieldM20828l != null) {
                                        InterfaceC6206b interfaceC6206b4 = (InterfaceC6206b) m25289E(fieldM20828l, cls3);
                                        if (interfaceC6206b4 == null) {
                                            map3 = map;
                                        } else if (interfaceC6206b4.serialize()) {
                                            iOrdinal = interfaceC6206b4.ordinal();
                                            iM6568of = SerializerFeature.m6568of(interfaceC6206b4.serialzeFeatures());
                                            iM6547of = Feature.m6547of(interfaceC6206b4.parseFeatures());
                                            if (interfaceC6206b4.name().length() != 0) {
                                                strSubstring = interfaceC6206b4.name();
                                                if (map != null) {
                                                    map3 = map;
                                                    strSubstring = map3.get(strSubstring);
                                                } else {
                                                    map3 = map;
                                                }
                                                if (interfaceC6206b4.label().length() != 0) {
                                                    strLabel = interfaceC6206b4.label();
                                                }
                                            }
                                        }
                                        interfaceC6206b = interfaceC6206b4;
                                    } else {
                                        map3 = map;
                                        interfaceC6206b = null;
                                    }
                                    if (map3 == null || (strSubstring = map3.get(strSubstring)) != null) {
                                        propertyNamingStrategy2 = propertyNamingStrategy;
                                        if (propertyNamingStrategy != null) {
                                            strSubstring = propertyNamingStrategy2.translate(strSubstring);
                                        }
                                        String str4 = strSubstring;
                                        if (!linkedHashMap.containsKey(str4)) {
                                            linkedHashMap.put(str4, new C7722b(str4, method3, fieldM20828l, cls5, null, iOrdinal, iM6568of, iM6547of, interfaceC6206b3, interfaceC6206b, strLabel));
                                        }
                                    }
                                    strArrM25294J = strArr2;
                                    sArr = sArr3;
                                    annotationArrM25297M = annotationArr2;
                                }
                            }
                            fieldM20828l = null;
                            if (!m25303S(cls5, strSubstring)) {
                            }
                        } else {
                            map3 = map;
                            map4 = map2;
                        }
                        propertyNamingStrategy2 = propertyNamingStrategy;
                        strArrM25294J = strArr2;
                        sArr = sArr3;
                        annotationArrM25297M = annotationArr2;
                    }
                    Map<String, Field> map82 = map6;
                    map3 = map5;
                    map4 = map82;
                    i12 = length;
                    i11 = i15;
                    declaredConstructors = constructorArr;
                    methodArr2 = methodArr;
                }
            }
            constructorArr = declaredConstructors;
            i15 = i11 + 1;
            Map<String, String> map11 = map3;
            map6 = map4;
            map5 = map11;
            methods = methodArr2;
        }
        m25333v(cls5, map5, propertyNamingStrategy2, linkedHashMap, cls5.getFields());
        return m25292H(cls5, z9, linkedHashMap);
    }

    /* renamed from: z */
    public static String m25337z(String str) {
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
    public static <A extends Annotation> A m25288D(Class<?> cls, Class<A> cls2) {
        Class cls3;
        A a2 = (A) cls.getAnnotation(cls2);
        Type mixInAnnotations = AbstractC3221g.getMixInAnnotations(cls);
        if (mixInAnnotations instanceof Class) {
            cls3 = (Class) mixInAnnotations;
        } else {
            cls3 = null;
        }
        if (cls3 != null) {
            A a3 = (A) cls3.getAnnotation(cls2);
            Annotation[] annotations = cls3.getAnnotations();
            if (a3 == null && annotations.length > 0) {
                for (Annotation annotation : annotations) {
                    a3 = (A) annotation.annotationType().getAnnotation(cls2);
                    if (a3 != null) {
                        break;
                    }
                }
            }
            if (a3 != null) {
                return a3;
            }
        }
        Annotation[] annotations2 = cls.getAnnotations();
        if (a2 == null && annotations2.length > 0) {
            for (Annotation annotation2 : annotations2) {
                a2 = (A) annotation2.annotationType().getAnnotation(cls2);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return a2;
    }

    /* renamed from: E */
    public static <A extends Annotation> A m25289E(Field field, Class<A> cls) throws NoSuchFieldException {
        Class superclass;
        A a2;
        A a3 = (A) field.getAnnotation(cls);
        Type mixInAnnotations = AbstractC3221g.getMixInAnnotations(field.getDeclaringClass());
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
            if (declaredField != null && (a2 = (A) declaredField.getAnnotation(cls)) != null) {
                return a2;
            }
        }
        return a3;
    }

    /* renamed from: F */
    public static <A extends Annotation> A m25290F(Method method, Class<A> cls) throws NoSuchMethodException, SecurityException {
        Class superclass;
        A a2;
        A a3 = (A) method.getAnnotation(cls);
        Type mixInAnnotations = AbstractC3221g.getMixInAnnotations(method.getDeclaringClass());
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
            if (declaredMethod != null && (a2 = (A) declaredMethod.getAnnotation(cls)) != null) {
                return a2;
            }
        }
        return a3;
    }

    /* renamed from: G */
    public static Class<?> m25291G(Type type) {
        return C3745s0.m7908f(type);
    }

    /* renamed from: M */
    public static Annotation[][] m25297M(Constructor constructor) throws NoSuchMethodException, SecurityException {
        Class cls;
        Annotation[][] parameterAnnotations;
        Constructor declaredConstructor;
        Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
        Type mixInAnnotations = AbstractC3221g.getMixInAnnotations(constructor.getDeclaringClass());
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
                        for (int i9 = size; i9 > 0; i9--) {
                            int i10 = i9 - 1;
                            clsArr[i10] = (Class) arrayList.get(i10);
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
    public static InterfaceC6206b m25300P(Class<?> cls, Method method) throws SecurityException {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i9 = 0;
                        while (true) {
                            if (i9 < parameterTypes.length) {
                                if (!parameterTypes2[i9].equals(parameterTypes[i9])) {
                                    break;
                                }
                                i9++;
                            } else {
                                InterfaceC6206b interfaceC6206b = (InterfaceC6206b) m25290F(method2, InterfaceC6206b.class);
                                if (interfaceC6206b != null) {
                                    return interfaceC6206b;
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
                    int i10 = 0;
                    while (true) {
                        if (i10 < parameterTypes3.length) {
                            if (!parameterTypes4[i10].equals(parameterTypes3[i10])) {
                                break;
                            }
                            i10++;
                        } else {
                            InterfaceC6206b interfaceC6206b2 = (InterfaceC6206b) m25290F(method3, InterfaceC6206b.class);
                            if (interfaceC6206b2 != null) {
                                return interfaceC6206b2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: V */
    public static boolean m25306V(Class<?> cls) {
        return C3745s0.m7915m(cls);
    }

    /* renamed from: b */
    public static <T> T m25313b(Object obj, Class<T> cls, C6265j c6265j) {
        return (T) C3745s0.m7904b(obj, cls, c6265j.m20843n());
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [T, java.util.HashMap, java.util.Map] */
    /* renamed from: c */
    public static <T> T m25314c(Object obj, ParameterizedType parameterizedType, C6265j c6265j) {
        Object objM25315d;
        T t9;
        Object objM25315d2;
        Type rawType = parameterizedType.getRawType();
        if (rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof List) {
                List list = (List) obj;
                ?? r10 = (T) new ArrayList(list.size());
                for (int i9 = 0; i9 < list.size(); i9++) {
                    Object obj2 = list.get(i9);
                    if (type instanceof Class) {
                        if (obj2 != null && obj2.getClass() == JSONObject.class) {
                            objM25315d = ((JSONObject) obj2).toJavaObject((Class) type, c6265j, 0);
                        } else {
                            objM25315d = m25313b(obj2, (Class) type, c6265j);
                        }
                    } else {
                        objM25315d = m25315d(obj2, type, c6265j);
                    }
                    r10.add(objM25315d);
                }
                return r10;
            }
        }
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == Collection.class || rawType == List.class || rawType == ArrayList.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                if (rawType != Set.class && rawType != HashSet.class) {
                    if (rawType == TreeSet.class) {
                        t9 = (T) new TreeSet();
                    } else {
                        t9 = (T) new ArrayList();
                    }
                } else {
                    t9 = (T) new HashSet();
                }
                for (T t10 : (Iterable) obj) {
                    if (type2 instanceof Class) {
                        if (t10 != null && t10.getClass() == JSONObject.class) {
                            objM25315d2 = ((JSONObject) t10).toJavaObject((Class) type2, c6265j, 0);
                        } else {
                            objM25315d2 = m25313b(t10, (Class) type2, c6265j);
                        }
                    } else {
                        objM25315d2 = m25315d(t10, type2, c6265j);
                    }
                    ((Collection) t9).add(objM25315d2);
                }
                return t9;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                ?? r102 = (T) new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    r102.put(m25315d(entry.getKey(), type3, c6265j), m25315d(entry.getValue(), type4, c6265j));
                }
                return r102;
            }
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return null;
        }
        if (parameterizedType.getActualTypeArguments().length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return (T) m25315d(obj, rawType, c6265j);
        }
        if (rawType == Map.Entry.class && (obj instanceof Map)) {
            Map map = (Map) obj;
            if (map.size() == 1) {
                return (T) ((Map.Entry) map.entrySet().iterator().next());
            }
        }
        if (rawType instanceof Class) {
            if (c6265j == null) {
                C6265j c6265j2 = C6265j.f19263g;
            }
            throw new JSONException("TODO : " + parameterizedType);
        }
        throw new JSONException("can not cast to : " + parameterizedType);
    }

    /* renamed from: e */
    public static BigDecimal m25316e(Object obj) {
        return C3745s0.m7917o(obj);
    }

    /* renamed from: f */
    public static Boolean m25317f(Object obj) {
        return C3745s0.m7919q(obj);
    }

    /* renamed from: g */
    public static Byte m25318g(Object obj) {
        return C3745s0.m7921s(obj);
    }

    /* renamed from: j */
    public static java.util.Date m25321j(Object obj) {
        return C3745s0.m7923u(obj);
    }

    /* renamed from: k */
    public static Double m25322k(Object obj) {
        return C3745s0.m7924v(obj);
    }

    /* renamed from: l */
    public static Float m25323l(Object obj) {
        return C3745s0.m7926x(obj);
    }

    /* renamed from: m */
    public static Integer m25324m(Object obj) {
        return C3745s0.m7898B(obj);
    }

    /* renamed from: n */
    public static <T> T m25325n(Object obj, Class<T> cls) {
        return (T) C3745s0.m7903a(obj, cls);
    }

    /* renamed from: p */
    public static Long m25327p(Object obj) {
        return C3745s0.m7899C(obj);
    }

    /* renamed from: q */
    public static Short m25328q(Object obj) {
        return C3745s0.m7901E(obj);
    }

    /* renamed from: u */
    public static Type m25332u(GenericArrayType genericArrayType) {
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
                        return Class.forName(str + "B");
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
    public static long m25285A(String str) {
        long jCharAt = -3750763034362895579L;
        for (int i9 = 0; i9 < str.length(); i9++) {
            jCharAt = (jCharAt ^ str.charAt(i9)) * 1099511628211L;
        }
        return jCharAt;
    }

    /* renamed from: B */
    public static long m25286B(String str) {
        long j9 = -3750763034362895579L;
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt != '_' && cCharAt != '-') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                }
                j9 = (j9 ^ cCharAt) * 1099511628211L;
            }
        }
        return j9;
    }

    /* renamed from: C */
    public static long m25287C(String str) {
        long j9 = -3750763034362895579L;
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = (char) (cCharAt + ' ');
            }
            j9 = (j9 ^ cCharAt) * 1099511628211L;
        }
        return j9;
    }
}
