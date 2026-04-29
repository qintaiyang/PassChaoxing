package p1035w1;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4237b0;
import io.noties.markwon.ext.latex.C34207e;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p002a1.InterfaceC0040o;
import p037b1.InterfaceC2842g;
import p037b1.InterfaceC2844i;
import p037b1.InterfaceC2845j;
import p1035w1.C40939f3;
import p1141z0.C41819a;
import p1141z0.C41821c;
import p501d1.C32352a;
import p642i1.InterfaceC33758g;
import p642i1.InterfaceC33760i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41043s3 {

    /* renamed from: a */
    public static final C41043s3 f149170a = new C41043s3();

    /* renamed from: e */
    public <T> AbstractC40927e<T> m166154e(Class<T> cls, String str, int i11, long j11, String str2, Method method) {
        return m166169t(null, cls, str, i11, j11, str2, null, method, null);
    }

    /* renamed from: f */
    public <T> AbstractC40927e<T> m166155f(Class<T> cls, String str, String str2, Method method) {
        return m166154e(cls, str, 0, 0L, str2, method);
    }

    /* renamed from: i */
    public <T, V> AbstractC40927e m166158i(String str, long j11, String str2, Class cls, Function<T, V> function) {
        return m166170u(null, null, str, 0, j11, str2, null, cls, cls, null, function);
    }

    /* renamed from: m */
    public <T, V> AbstractC40927e m166162m(String str, Class cls, Function<T, V> function) {
        return m166170u(null, null, str, 0, 0L, null, null, cls, cls, null, function);
    }

    /* renamed from: o */
    public <T, V> AbstractC40927e m166164o(String str, Type type, Class cls, Function<T, V> function) {
        return m166170u(null, null, str, 0, 0L, null, null, type, cls, null, function);
    }

    /* renamed from: u */
    public <T, V> AbstractC40927e<T> m166170u(C40917c7 c40917c7, Class<T> cls, String str, int i11, long j11, String str2, String str3, Type type, Class<V> cls2, Method method, Function<T, V> function) {
        if (cls2 == Byte.class) {
            return new C40920d1(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == Short.class) {
            return new C40960i0(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == Integer.class) {
            return new C41008o0(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == Long.class) {
            return new C41072w0(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == BigInteger.class) {
            return new C40959i(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == BigDecimal.class) {
            return new C40943g(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == String.class) {
            return new C41097z1(str, i11, j11, str2, str3, method, function);
        }
        if (cls2 == Date.class) {
            return new C41071w(str, i11, j11, str2, str3, method, function);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return new C41023q(str, i11, j11, str2, str3, method, function);
        }
        if (cls2.isEnum() && BeanUtils.m11042A(cls2, c40917c7) == null) {
            return new C40910c0(str, i11, j11, str2, str3, type, cls2, method, function);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if ((rawType == List.class || rawType == ArrayList.class) && actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                return type2 == String.class ? new C40985l1(str, i11, j11, str2, str3, method, function, type, cls2) : new C40969j1(str, i11, j11, str2, str3, type2, method, function, type, cls2);
            }
        }
        return Modifier.isFinal(cls2.getModifiers()) ? new C41073w1(str, i11, j11, str2, str3, type, cls2, null, function) : new C41065v1(str, i11, j11, str2, str3, type, cls2, null, function);
    }

    /* renamed from: z */
    public InterfaceC41010o2 m166175z(Class cls, long j11, AbstractC40927e... abstractC40927eArr) {
        if (abstractC40927eArr.length == 0) {
            return m166174y(cls, j11, C3885l.m10615s());
        }
        if (cls != null) {
            String name = cls.getName();
            if ("com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(name) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(name)) {
                return new C41018p2(cls, j11, abstractC40927eArr);
            }
        }
        switch (abstractC40927eArr.length) {
            case 1:
                return (abstractC40927eArr[0].f148903d & C41821c.f151788o) == 0 ? new C40938f2(cls, j11, abstractC40927eArr) : new C41018p2(cls, j11, abstractC40927eArr);
            case 2:
                return new C40946g2(cls, j11, abstractC40927eArr);
            case 3:
                return new C40954h2(cls, j11, abstractC40927eArr);
            case 4:
                return new C40962i2(cls, j11, abstractC40927eArr);
            case 5:
                return new C40970j2(cls, j11, abstractC40927eArr);
            case 6:
                return new C40978k2(cls, j11, abstractC40927eArr);
            case 7:
                return new C40986l2(cls, j11, abstractC40927eArr);
            case 8:
                return new C40994m2(cls, j11, abstractC40927eArr);
            case 9:
                return new C41002n2(cls, j11, abstractC40927eArr);
            case 10:
                return new C40912c2(cls, j11, abstractC40927eArr);
            case 11:
                return new C40921d2(cls, j11, abstractC40927eArr);
            case 12:
                return new C40930e2(cls, j11, abstractC40927eArr);
            default:
                return new C41018p2(cls, j11, abstractC40927eArr);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m166144a(C41043s3 c41043s3, C41821c c41821c, long j11, C40917c7 c40917c7, C41819a c41819a, Class cls, Map map, Method method) throws SecurityException {
        String strM11051J;
        char cCharAt;
        InterfaceC41010o2 interfaceC41010o2;
        String[] strArr;
        c41043s3.getClass();
        c41821c.m169108b();
        c41821c.f151798e = j11;
        Iterator<InterfaceC33760i> it = c40917c7.f148880e.iterator();
        while (it.hasNext()) {
            InterfaceC33758g interfaceC33758gMo9773b = it.next().mo9773b();
            if (interfaceC33758gMo9773b != null) {
                interfaceC33758gMo9773b.mo136709b(c41819a, c41821c, cls, method);
            }
        }
        if (c41821c.f151799f) {
            return;
        }
        String str = c41821c.f151794a;
        int i11 = 0;
        if (str == null || str.isEmpty()) {
            strM11051J = BeanUtils.m11051J(method, c41819a.f151763o);
            int length = strM11051J.length();
            char cCharAt2 = length > 0 ? strM11051J.charAt(0) : (char) 0;
            if ((length == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = strM11051J.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
                char[] charArray = strM11051J.toCharArray();
                if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                    charArray[0] = (char) (charArray[0] + C34207e.f129636e);
                } else {
                    charArray[0] = (char) (charArray[0] - ' ');
                }
                Field fieldM11102y = BeanUtils.m11102y(cls, new String(charArray));
                if (fieldM11102y != null && (length == 1 || Modifier.isPublic(fieldM11102y.getModifiers()))) {
                    strM11051J = fieldM11102y.getName();
                }
            }
        } else {
            strM11051J = c41821c.f151794a;
        }
        String[] strArr2 = c41819a.f151766r;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!str2.equals(strM11051J)) {
                }
            }
            return;
        }
        if (c41819a.f151765q != null) {
            boolean z11 = false;
            while (true) {
                strArr = c41819a.f151765q;
                if (i11 >= strArr.length) {
                    break;
                }
                if (strM11051J.equals(strArr[i11])) {
                    c41821c.f151797d = i11;
                    z11 = true;
                }
                i11++;
            }
            if (!z11 && c41821c.f151797d == 0) {
                c41821c.f151797d = strArr.length;
            }
        }
        Class<?> cls2 = c41821c.f151801h;
        if (cls2 != null) {
            try {
                interfaceC41010o2 = (InterfaceC41010o2) cls2.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException("create writeUsing Writer error", e11);
            }
        } else {
            interfaceC41010o2 = null;
        }
        if (interfaceC41010o2 == null && c41821c.f151803j) {
            interfaceC41010o2 = C40939f3.b.f148939b;
        }
        String str3 = strM11051J;
        AbstractC40927e abstractC40927eM166169t = c41043s3.m166169t(c40917c7, cls, str3, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151796c, method, interfaceC41010o2);
        AbstractC40927e abstractC40927e = (AbstractC40927e) map.putIfAbsent(abstractC40927eM166169t.f148900a, abstractC40927eM166169t);
        if (abstractC40927e == null || abstractC40927e.compareTo(abstractC40927eM166169t) <= 0) {
            return;
        }
        map.put(str3, abstractC40927eM166169t);
    }

    /* renamed from: d */
    public static void m166147d(C41819a c41819a, C41018p2 c41018p2) {
        for (Class<? extends InterfaceC0040o> cls : c41819a.f151771w) {
            if (InterfaceC0040o.class.isAssignableFrom(cls)) {
                try {
                    c41018p2.mo9785R(cls.newInstance());
                } catch (IllegalAccessException | InstantiationException unused) {
                }
            }
        }
    }

    /* renamed from: A */
    public InterfaceC41010o2 m166148A(Class cls, AbstractC40927e... abstractC40927eArr) {
        return m166175z(cls, 0L, abstractC40927eArr);
    }

    /* renamed from: B */
    public InterfaceC41010o2 m166149B(List<AbstractC40927e> list) {
        return new C41018p2(null, list);
    }

    /* renamed from: C */
    public InterfaceC41010o2 m166150C(AbstractC40927e... abstractC40927eArr) {
        return new C41018p2(null, 0L, abstractC40927eArr);
    }

    /* renamed from: D */
    public AbstractC40927e m166151D(Class cls, long j11, List<InterfaceC33760i> list, C41819a c41819a, C41821c c41821c, Field field) {
        String name;
        InterfaceC41010o2 interfaceC41010o2;
        C40917c7 c40917c7;
        Class<?> type;
        InterfaceC41010o2 interfaceC41010o22;
        InterfaceC33760i next;
        String[] strArr;
        c41821c.f151798e = j11;
        Iterator<InterfaceC33760i> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC33758g interfaceC33758gMo9773b = it.next().mo9773b();
            if (interfaceC33758gMo9773b != null) {
                interfaceC33758gMo9773b.mo136710c(c41819a, c41821c, cls, field);
            }
        }
        C40917c7 c40917c7Mo9772a = null;
        if (c41821c.f151799f) {
            return null;
        }
        String str = c41821c.f151794a;
        if (str == null || str.isEmpty()) {
            name = field.getName();
            String str2 = c41819a.f151763o;
            if (str2 != null) {
                name = BeanUtils.m11099v(name, str2);
            }
        } else {
            name = c41821c.f151794a;
        }
        String str3 = name;
        if (c41819a.f151765q != null) {
            int i11 = 0;
            boolean z11 = false;
            while (true) {
                strArr = c41819a.f151765q;
                if (i11 >= strArr.length) {
                    break;
                }
                if (str3.equals(strArr[i11])) {
                    c41821c.f151797d = i11;
                    z11 = true;
                }
                i11++;
            }
            if (!z11 && c41821c.f151797d == 0) {
                c41821c.f151797d = strArr.length;
            }
        }
        String[] strArr2 = c41819a.f151766r;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str4 : strArr2) {
                if (!str4.equals(str3)) {
                }
            }
            return null;
        }
        Class<?> cls2 = c41821c.f151801h;
        if (cls2 != null) {
            try {
                interfaceC41010o2 = (InterfaceC41010o2) cls2.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException("create writeUsing Writer error", e11);
            }
        } else {
            interfaceC41010o2 = null;
        }
        try {
            field.setAccessible(true);
        } catch (Throwable unused) {
        }
        if (interfaceC41010o2 == null && c41821c.f151803j) {
            interfaceC41010o2 = C40939f3.b.f148939b;
        }
        Iterator<InterfaceC33760i> it2 = list.iterator();
        loop3: while (true) {
            c40917c7 = c40917c7Mo9772a;
            while (it2.hasNext()) {
                next = it2.next();
                if (c40917c7 == null) {
                    break;
                }
            }
            c40917c7Mo9772a = next.mo9772a();
        }
        return m166171v(c40917c7, str3, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151796c, field, (interfaceC41010o2 != null || (type = field.getType()) != Date.class || c40917c7 == null || (interfaceC41010o22 = c40917c7.f148876a.get(type)) == C40980k4.f149014o) ? interfaceC41010o2 : interfaceC41010o22);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:8:0x0014, B:10:0x0018, B:12:0x0022, B:17:0x002b, B:19:0x0031, B:21:0x003d, B:23:0x0047), top: B:27:0x0014 }] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC41010o2 m166152E(C40917c7 c40917c7, Class cls, C41819a c41819a) {
        Field declaredField;
        Class cls2;
        if ((c41819a.f151761m & C41821c.f151793t) == 0) {
            return null;
        }
        String str = c41819a.f151747B;
        if (str == null) {
            str = "objectWriter";
        }
        try {
            if (!c41819a.f151767s || (cls2 = c40917c7.f148878c.get(cls)) == null) {
                declaredField = null;
                if (declaredField == null) {
                    declaredField = cls.getDeclaredField(str);
                }
                if (declaredField != null && InterfaceC41010o2.class.isAssignableFrom(declaredField.getType()) && Modifier.isStatic(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    return (InterfaceC41010o2) declaredField.get(null);
                }
            } else {
                try {
                    declaredField = cls2.getDeclaredField(str);
                } catch (NoSuchFieldException | SecurityException unused) {
                }
                if (declaredField == null) {
                }
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    return (InterfaceC41010o2) declaredField.get(null);
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* renamed from: F */
    public void m166153F(C41819a c41819a, List<AbstractC40927e> list) {
        String[] strArr = c41819a.f151764p;
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            AbstractC40927e abstractC40927e = list.get(size);
            String[] strArr2 = c41819a.f151764p;
            int length = strArr2.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (strArr2[i11].equals(abstractC40927e.f148900a)) {
                    list.remove(size);
                    break;
                }
                i11++;
            }
        }
    }

    /* renamed from: j */
    public <T> AbstractC40927e m166159j(String str, InterfaceC2842g<T> interfaceC2842g) {
        return new C40945g1(str, 0, 0L, null, null, null, interfaceC2842g);
    }

    /* renamed from: k */
    public <T> AbstractC40927e m166160k(String str, InterfaceC2844i<T> interfaceC2844i) {
        return new C40936f0(str, 0, 0L, null, null, null, interfaceC2844i);
    }

    /* renamed from: l */
    public <T> AbstractC40927e m166161l(String str, InterfaceC2845j<T> interfaceC2845j) {
        return new C40984l0(str, 0, 0L, null, null, null, interfaceC2845j);
    }

    /* renamed from: p */
    public <T> AbstractC40927e m166165p(String str, Predicate<T> predicate) {
        return new C40991m(str, 0, 0L, null, null, null, predicate);
    }

    /* renamed from: q */
    public <T> AbstractC40927e m166166q(String str, ToDoubleFunction<T> toDoubleFunction) {
        return new C40892a0(str, 0, 0L, null, null, null, toDoubleFunction);
    }

    /* renamed from: r */
    public <T> AbstractC40927e m166167r(String str, ToIntFunction<T> toIntFunction) {
        return new C41040s0(str, 0, 0L, null, null, null, toIntFunction);
    }

    /* renamed from: s */
    public <T> AbstractC40927e m166168s(String str, ToLongFunction<T> toLongFunction) {
        return new C40893a1(str, 0, 0L, null, null, null, toLongFunction);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC40927e<T> m166169t(C40917c7 c40917c7, Class<T> cls, String str, int i11, long j11, String str2, String str3, Method method, InterfaceC41010o2 interfaceC41010o2) throws SecurityException {
        InterfaceC41010o2 interfaceC41010o22;
        String str4;
        InterfaceC41010o2 interfaceC41010o23;
        method.setAccessible(true);
        Class<?> returnType = method.getReturnType();
        Type genericReturnType = method.getGenericReturnType();
        Class<?> cls2 = Long.TYPE;
        if (interfaceC41010o2 != null || c40917c7 == null) {
            interfaceC41010o22 = interfaceC41010o2;
        } else if (returnType == Date.class) {
            if ((c40917c7.f148881f & 16) != 0) {
                interfaceC41010o23 = c40917c7.f148876a.get(returnType);
                if (interfaceC41010o23 == C40980k4.f149014o) {
                    interfaceC41010o23 = interfaceC41010o2;
                }
                interfaceC41010o22 = interfaceC41010o23;
            }
            interfaceC41010o22 = interfaceC41010o2;
        } else if (returnType == cls2 || returnType == Long.class) {
            if ((c40917c7.f148881f & 4) != 0) {
                interfaceC41010o23 = c40917c7.f148876a.get(Long.class);
                if (interfaceC41010o23 == C41076w4.f149216c) {
                }
                interfaceC41010o22 = interfaceC41010o23;
            }
            interfaceC41010o22 = interfaceC41010o2;
        } else if (returnType == BigDecimal.class) {
            if ((c40917c7.f148881f & 8) != 0) {
                interfaceC41010o23 = c40917c7.f148876a.get(returnType);
                if (interfaceC41010o23 == C40896a4.f148820b) {
                }
                interfaceC41010o22 = interfaceC41010o23;
            }
            interfaceC41010o22 = interfaceC41010o2;
        } else {
            if (Enum.class.isAssignableFrom(returnType)) {
                interfaceC41010o23 = c40917c7.f148876a.get(returnType);
                if (!(interfaceC41010o23 instanceof C41004n4)) {
                    interfaceC41010o22 = interfaceC41010o23;
                }
            }
            interfaceC41010o22 = interfaceC41010o2;
        }
        if (interfaceC41010o22 != null) {
            C41081x1 c41081x1 = new C41081x1(str, i11, j11, str2, str3, genericReturnType, returnType, method);
            c41081x1.f149102t = returnType;
            if (interfaceC41010o22 != C40939f3.b.f148939b) {
                c41081x1.f149103u = interfaceC41010o22;
            }
            return c41081x1;
        }
        String strM11051J = str == null ? BeanUtils.m11051J(method, null) : str;
        if (returnType == Boolean.TYPE || returnType == Boolean.class) {
            return new C40967j(strM11051J, i11, j11, str2, str3, method, returnType);
        }
        if (returnType == Integer.TYPE || returnType == Integer.class) {
            return new C41016p0(strM11051J, i11, j11, str2, str3, method, returnType);
        }
        if (returnType == cls2 || returnType == Long.class) {
            String str5 = strM11051J;
            return (str2 == null || str2.isEmpty()) ? new C41080x0(str5, i11, j11, str2, str3, method, returnType) : new C41009o1(str5, i11, j11, str2, str3, returnType, method);
        }
        if (returnType == Short.TYPE || returnType == Short.class) {
            return new C40968j0(strM11051J, i11, j11, str2, str3, method, returnType);
        }
        if (returnType == Byte.TYPE || returnType == Byte.class) {
            return new C40929e1(strM11051J, i11, j11, str2, str3, method, returnType);
        }
        if (returnType == Character.TYPE || returnType == Character.class) {
            return new C41031r(strM11051J, i11, j11, str2, str3, method, returnType);
        }
        if (returnType.isEnum() && BeanUtils.m11042A(returnType, c40917c7) == null && interfaceC41010o22 == null && !BeanUtils.m11058Q(returnType)) {
            return new C40919d0(strM11051J, i11, j11, str2, str3, returnType, method);
        }
        if (returnType == Date.class) {
            if (str2 != null) {
                String strTrim = str2.trim();
                str4 = strTrim.isEmpty() ? null : strTrim;
            } else {
                str4 = str2;
            }
            return new C41079x(strM11051J, i11, j11, str4, str3, returnType, method);
        }
        String str6 = strM11051J;
        if (returnType == String.class) {
            return new C40894a2(str6, i11, str2, str3, j11, method);
        }
        if (returnType == List.class) {
            return new C40977k1(str6, genericReturnType instanceof ParameterizedType ? ((ParameterizedType) genericReturnType).getActualTypeArguments()[0] : Object.class, i11, j11, str2, str3, method, genericReturnType, returnType);
        }
        return new C41081x1(str6, i11, j11, str2, str3, genericReturnType, returnType, method);
    }

    /* renamed from: w */
    public InterfaceC41010o2 m166172w(Class cls) {
        return m166174y(cls, 0L, C3885l.m10615s());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bf  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC41010o2 m166174y(final Class cls, long j11, final C40917c7 c40917c7) {
        ArrayList arrayList;
        C41819a c41819a;
        ArrayList arrayList2;
        C41018p2 c40938f2;
        final C41819a c41819a2 = new C41819a();
        Iterator<InterfaceC33760i> it = c40917c7.f148880e.iterator();
        while (it.hasNext()) {
            InterfaceC33758g interfaceC33758gMo9773b = it.next().mo9773b();
            if (interfaceC33758gMo9773b != null) {
                interfaceC33758gMo9773b.mo136708a(c41819a2, cls);
            }
        }
        Class cls2 = c41819a2.f151769u;
        if (cls2 != null && InterfaceC41010o2.class.isAssignableFrom(cls2)) {
            try {
                return (InterfaceC41010o2) c41819a2.f151769u.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException("create serializer error", e11);
            }
        }
        InterfaceC41010o2 interfaceC41010o2M166152E = m166152E(c40917c7, cls, c41819a2);
        if (interfaceC41010o2M166152E != null) {
            return interfaceC41010o2M166152E;
        }
        final long j12 = j11 | c41819a2.f151761m;
        boolean z11 = (JSONWriter.Feature.FieldBased.mask & j12) != 0;
        boolean z12 = (z11 && (cls.isInterface() || cls.isInterface())) ? false : z11;
        final C41821c c41821c = new C41821c();
        if (!z12) {
            arrayList = new ArrayList();
            Iterator<InterfaceC33760i> it2 = c40917c7.f148880e.iterator();
            while (it2.hasNext()) {
                if (it2.next().mo9776e(this, cls, arrayList)) {
                }
            }
            final TreeMap treeMap = new TreeMap();
            BeanUtils.m11100w(cls, new Consumer() { // from class: w1.q3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C41043s3.m166146c(this.f149149a, c41821c, cls, j12, c40917c7, c41819a2, treeMap, (Field) obj);
                }
            });
            Consumer consumer = new Consumer() { // from class: w1.r3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C41043s3.m166144a(this.f149161a, c41821c, j12, c40917c7, c41819a2, cls, treeMap, (Method) obj);
                }
            };
            j12 = j12;
            c41819a = c41819a2;
            BeanUtils.m11052K(cls, consumer);
            arrayList2 = new ArrayList(treeMap.values());
            if (z12 && Throwable.class.isAssignableFrom(cls)) {
                return new C41051t3(cls, j12, arrayList2);
            }
            m166153F(c41819a, arrayList2);
            if (c41819a.f151746A) {
                Collections.sort(arrayList2);
            }
            if (cls == null) {
                String name = cls.getName();
                if (!"com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(name) && !"com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(name)) {
                    switch (arrayList2.size()) {
                        case 1:
                            if ((arrayList2.get(0).f148903d & C41821c.f151788o) == 0) {
                                c40938f2 = new C40938f2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                                break;
                            }
                            break;
                        case 2:
                            c40938f2 = new C40946g2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 3:
                            c40938f2 = new C40954h2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 4:
                            c40938f2 = new C40962i2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 5:
                            c40938f2 = new C40970j2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 6:
                            c40938f2 = new C40978k2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 7:
                            c40938f2 = new C40986l2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 8:
                            c40938f2 = new C40994m2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 9:
                            c40938f2 = new C41002n2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 10:
                            c40938f2 = new C40912c2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 11:
                            c40938f2 = new C40921d2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                        case 12:
                            c40938f2 = new C40930e2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
                            break;
                    }
                } else {
                    c40938f2 = null;
                }
            }
            if (c40938f2 == null) {
                c40938f2 = new C41018p2(cls, c41819a.f151749a, c41819a.f151750b, j12, arrayList2);
            }
            if (c41819a.f151771w != null) {
                m166147d(c41819a, c40938f2);
            }
            return c40938f2;
        }
        final TreeMap treeMap2 = new TreeMap();
        BeanUtils.m11094q(cls, new Consumer() { // from class: w1.p3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C41043s3.m166145b(this.f149130a, c41821c, cls, j12, c40917c7, c41819a2, treeMap2, (Field) obj);
            }
        });
        arrayList = new ArrayList(treeMap2.values());
        arrayList2 = arrayList;
        c41819a = c41819a2;
        if (z12) {
        }
        m166153F(c41819a, arrayList2);
        if (c41819a.f151746A) {
        }
        if (cls == null) {
        }
        if (c40938f2 == null) {
        }
        if (c41819a.f151771w != null) {
        }
        return c40938f2;
    }

    /* renamed from: b */
    public static /* synthetic */ void m166145b(C41043s3 c41043s3, C41821c c41821c, Class cls, long j11, C40917c7 c40917c7, C41819a c41819a, Map map, Field field) {
        c41043s3.getClass();
        if (!Modifier.isTransient(field.getModifiers())) {
            c41821c.m169108b();
            AbstractC40927e abstractC40927eM166151D = c41043s3.m166151D(cls, j11, c40917c7.f148880e, c41819a, c41821c, field);
            if (abstractC40927eM166151D != null) {
                map.put(abstractC40927eM166151D.f148900a, abstractC40927eM166151D);
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m166146c(C41043s3 c41043s3, C41821c c41821c, Class cls, long j11, C40917c7 c40917c7, C41819a c41819a, Map map, Field field) {
        c41043s3.getClass();
        if (Modifier.isPublic(field.getModifiers())) {
            c41821c.m169108b();
            AbstractC40927e abstractC40927eM166151D = c41043s3.m166151D(cls, j11, c40917c7.f148880e, c41819a, c41821c, field);
            if (abstractC40927eM166151D != null) {
                map.putIfAbsent(abstractC40927eM166151D.f148900a, abstractC40927eM166151D);
            }
        }
    }

    /* renamed from: g */
    public <T> AbstractC40927e<T> m166156g(String str, int i11, long j11, String str2, String str3, Field field, InterfaceC41010o2 interfaceC41010o2) {
        return m166171v(C3885l.m10615s(), str, i11, j11, str2, str3, field, interfaceC41010o2);
    }

    /* renamed from: h */
    public <T> AbstractC40927e<T> m166157h(String str, int i11, long j11, String str2, Field field) {
        return m166171v(C3885l.m10615s(), str, i11, j11, str2, null, field, null);
    }

    /* renamed from: n */
    public <T> AbstractC40927e<T> m166163n(String str, String str2, Field field) {
        return m166171v(C3885l.m10615s(), str, 0, 0L, str2, null, field, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC40927e<T> m166171v(C40917c7 c40917c7, String str, int i11, long j11, String str2, String str3, Field field, InterfaceC41010o2 interfaceC41010o2) throws SecurityException {
        String str4;
        Method method;
        Method methodM11047F;
        Type type;
        boolean z11;
        InterfaceC41010o2 interfaceC41010o22;
        Class<?> cls;
        String str5;
        Method methodM11047F2;
        Class<?> declaringClass = field.getDeclaringClass();
        if (declaringClass == Throwable.class) {
            String name = field.getName();
            name.getClass();
            switch (name) {
                case "cause":
                    methodM11047F2 = BeanUtils.m11047F(Throwable.class, "getCause");
                    str5 = str;
                    break;
                case "suppressedExceptions":
                    methodM11047F2 = BeanUtils.m11047F(Throwable.class, "getSuppressed");
                    str5 = "suppressed";
                    break;
                case "stackTrace":
                    if (C4237b0.f8807a > 11) {
                        methodM11047F2 = BeanUtils.m11047F(Throwable.class, "getStackTrace");
                        str5 = str;
                        break;
                    }
                    str5 = str;
                    methodM11047F2 = null;
                    break;
                case "detailMessage":
                    methodM11047F2 = BeanUtils.m11047F(Throwable.class, "getMessage");
                    str5 = "message";
                    break;
                default:
                    str5 = str;
                    methodM11047F2 = null;
                    break;
            }
            method = methodM11047F2;
            str4 = str5;
        } else if (declaringClass == C32352a.m131833a()) {
            String name2 = field.getName();
            name2.getClass();
            if (!name2.equals("errorIndex")) {
                if (name2.equals("parsedString")) {
                    methodM11047F = BeanUtils.m11047F(C32352a.m131833a(), "getParsedString");
                }
                str4 = str;
                method = null;
            } else {
                methodM11047F = BeanUtils.m11047F(C32352a.m131833a(), "getErrorIndex");
            }
            str4 = str;
            method = methodM11047F;
        } else {
            str4 = str;
            method = null;
        }
        if (method != null) {
            return m166169t(c40917c7, Throwable.class, str4, i11, j11, str2, str3, method, interfaceC41010o2);
        }
        field.setAccessible(true);
        Class<?> type2 = field.getType();
        Type genericType = field.getGenericType();
        Class<?> cls2 = Boolean.TYPE;
        Class<?> cls3 = Double.TYPE;
        Class<?> cls4 = Float.TYPE;
        Class<?> cls5 = Long.TYPE;
        Class<?> cls6 = Integer.TYPE;
        Class<?> cls7 = Short.TYPE;
        String str6 = str4;
        Class<?> cls8 = Byte.TYPE;
        if (interfaceC41010o2 != null) {
            if (type2 == cls8) {
                cls = Byte.class;
            } else if (type2 == cls7) {
                cls = Short.class;
            } else if (type2 == cls6) {
                cls = Integer.class;
            } else if (type2 == cls5) {
                cls = Long.class;
            } else {
                if (type2 == cls4) {
                    type2 = Float.class;
                } else if (type2 == cls3) {
                    type2 = Double.class;
                } else if (type2 == cls2) {
                    cls = Boolean.class;
                } else {
                    cls = genericType;
                    C41041s1 c41041s1 = new C41041s1(str6, i11, j11, str2, str3, cls, type2, field);
                    c41041s1.f149102t = type2;
                    if (interfaceC41010o2 != C40939f3.b.f148939b) {
                        c41041s1.f149103u = interfaceC41010o2;
                    }
                    return c41041s1;
                }
                cls = type2;
                C41041s1 c41041s12 = new C41041s1(str6, i11, j11, str2, str3, cls, type2, field);
                c41041s12.f149102t = type2;
                if (interfaceC41010o2 != C40939f3.b.f148939b) {
                }
                return c41041s12;
            }
            type2 = cls;
            C41041s1 c41041s122 = new C41041s1(str6, i11, j11, str2, str3, cls, type2, field);
            c41041s122.f149102t = type2;
            if (interfaceC41010o2 != C40939f3.b.f148939b) {
            }
            return c41041s122;
        }
        if (type2 == cls2) {
            return new C40983l(str6, i11, j11, str2, str3, field, type2);
        }
        if (type2 != cls2 && type2 != Boolean.class) {
            if (type2 == cls8) {
                return new C40937f1(str6, i11, j11, str2, str3, field);
            }
            if (type2 == cls7) {
                return new C40976k0(str6, i11, j11, str2, str3, field);
            }
            if (type2 == cls6) {
                return new C41024q0(str6, i11, j11, str2, str3, field);
            }
            if (type2 == cls5) {
                if (str2 != null && !str2.isEmpty()) {
                    return new C40993m1(str6, i11, j11, str2, str3, field);
                }
                return new C41088y0(str6, i11, j11, str2, str3, field);
            }
            if (type2 == cls4) {
                return new C40928e0(str6, i11, str2, str3, field);
            }
            if (type2 == cls3) {
                return new C41087y(str6, i11, str2, str3, field);
            }
            if (type2 == Character.TYPE) {
                return new C41039s(str6, i11, str2, str3, field);
            }
            if (type2 == Integer.class) {
                return new C41000n0(str6, i11, j11, str2, str3, field);
            }
            if (type2 == Long.class) {
                return new C41064v0(str6, i11, j11, str2, str3, field);
            }
            if (type2 == Short.class) {
                return new C40952h0(str6, i11, j11, str2, str3, field, type2);
            }
            if (type2 == Byte.class) {
                return new C40911c1(str6, i11, j11, str2, str3, field);
            }
            if (type2 == BigInteger.class) {
                return new C40951h(str6, i11, j11, str2, str3, field);
            }
            if (type2 == BigDecimal.class) {
                return new C40935f(str6, i11, j11, str2, str3, field);
            }
            if (type2 == Date.class) {
                return new C41063v(str6, i11, j11, str2, str3, field);
            }
            if (type2 == String.class) {
                return new C41089y1(str6, i11, j11, str2, str3, field);
            }
            if (type2.isEnum()) {
                C41819a c41819a = new C41819a();
                Iterator<InterfaceC33760i> it = c40917c7.f148880e.iterator();
                while (it.hasNext()) {
                    InterfaceC33758g interfaceC33758gMo9773b = it.next().mo9773b();
                    if (interfaceC33758gMo9773b != null) {
                        interfaceC33758gMo9773b.mo136708a(c41819a, type2);
                    }
                }
                boolean z12 = c41819a.f151762n;
                if (!z12 && (interfaceC41010o22 = c40917c7.f148876a.get(type2)) != null && !(interfaceC41010o22 instanceof C41004n4)) {
                    z11 = true;
                } else {
                    z11 = z12;
                }
                if (BeanUtils.m11042A(type2, c40917c7) == null && !z11) {
                    return new C40891a(str6, i11, j11, str2, str3, type2, field);
                }
            }
            if (type2 != List.class && type2 != ArrayList.class) {
                if (type2.isArray() && !type2.getComponentType().isPrimitive()) {
                    Class<?> componentType = type2.getComponentType();
                    return new C41025q1(str6, componentType, i11, j11, str2, str3, componentType, type2, field);
                }
                return new C41041s1(str6, i11, j11, str2, str3, field.getGenericType(), type2, field);
            }
            if (genericType instanceof ParameterizedType) {
                type = ((ParameterizedType) genericType).getActualTypeArguments()[0];
            } else {
                type = null;
            }
            return new C40961i1(str6, type, i11, j11, str2, str3, genericType, type2, field);
        }
        return new C41007o(str6, i11, j11, str2, str3, field, type2);
    }

    /* renamed from: x */
    public InterfaceC41010o2 m166173x(Class cls, long j11, List<InterfaceC33760i> list) {
        C40917c7 c40917c7Mo9772a = null;
        for (InterfaceC33760i interfaceC33760i : list) {
            if (c40917c7Mo9772a == null) {
                c40917c7Mo9772a = interfaceC33760i.mo9772a();
            }
        }
        return m166174y(cls, j11, c40917c7Mo9772a);
    }
}
