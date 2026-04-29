package p379w1;

import a1.d;
import a1.o;
import b1.g;
import b1.i;
import b1.j;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3711b0;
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
import p179d1.C5670a;
import p233i1.InterfaceC6014g;
import p233i1.InterfaceC6016i;
import p379w1.C7506f3;
import p408z0.C7863a;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7610s3 {

    /* renamed from: a */
    public static final C7610s3 f23513a = new C7610s3();

    /* renamed from: e */
    public <T> AbstractC7494e<T> m25098e(Class<T> cls, String str, int i9, long j9, String str2, Method method) {
        return m25113t(null, cls, str, i9, j9, str2, null, method, null);
    }

    /* renamed from: f */
    public <T> AbstractC7494e<T> m25099f(Class<T> cls, String str, String str2, Method method) {
        return m25098e(cls, str, 0, 0L, str2, method);
    }

    /* renamed from: i */
    public <T, V> AbstractC7494e m25102i(String str, long j9, String str2, Class cls, Function<T, V> function) {
        return m25114u(null, null, str, 0, j9, str2, null, cls, cls, null, function);
    }

    /* renamed from: m */
    public <T, V> AbstractC7494e m25106m(String str, Class cls, Function<T, V> function) {
        return m25114u(null, null, str, 0, 0L, null, null, cls, cls, null, function);
    }

    /* renamed from: o */
    public <T, V> AbstractC7494e m25108o(String str, Type type, Class cls, Function<T, V> function) {
        return m25114u(null, null, str, 0, 0L, null, null, type, cls, null, function);
    }

    /* renamed from: u */
    public <T, V> AbstractC7494e<T> m25114u(C7484c7 c7484c7, Class<T> cls, String str, int i9, long j9, String str2, String str3, Type type, Class<V> cls2, Method method, Function<T, V> function) {
        if (cls2 == Byte.class) {
            return new C7487d1(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == Short.class) {
            return new C7527i0(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == Integer.class) {
            return new C7575o0(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == Long.class) {
            return new C7639w0(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == BigInteger.class) {
            return new C7526i(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == BigDecimal.class) {
            return new C7510g(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == String.class) {
            return new C7664z1(str, i9, j9, str2, str3, method, function);
        }
        if (cls2 == Date.class) {
            return new C7638w(str, i9, j9, str2, str3, method, function);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return new C7590q(str, i9, j9, str2, str3, method, function);
        }
        if (cls2.isEnum() && BeanUtils.m7760A(cls2, c7484c7) == null) {
            return new C7477c0(str, i9, j9, str2, str3, type, cls2, method, function);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if ((rawType == List.class || rawType == ArrayList.class) && actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                return type2 == String.class ? new C7552l1(str, i9, j9, str2, str3, method, function, type, cls2) : new C7536j1(str, i9, j9, str2, str3, type2, method, function, type, cls2);
            }
        }
        return Modifier.isFinal(cls2.getModifiers()) ? new C7640w1(str, i9, j9, str2, str3, type, cls2, null, function) : new C7632v1(str, i9, j9, str2, str3, type, cls2, null, function);
    }

    /* renamed from: z */
    public InterfaceC7577o2 m25119z(Class cls, long j9, AbstractC7494e... abstractC7494eArr) {
        if (abstractC7494eArr.length == 0) {
            return m25118y(cls, j9, C3359l.m7333s());
        }
        if (cls != null) {
            String name = cls.getName();
            if ("com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(name) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(name)) {
                return new C7585p2(cls, j9, abstractC7494eArr);
            }
        }
        switch (abstractC7494eArr.length) {
            case 1:
                return (abstractC7494eArr[0].f23246d & C7865c.f24528o) == 0 ? new C7505f2(cls, j9, abstractC7494eArr) : new C7585p2(cls, j9, abstractC7494eArr);
            case 2:
                return new C7513g2(cls, j9, abstractC7494eArr);
            case 3:
                return new C7521h2(cls, j9, abstractC7494eArr);
            case 4:
                return new C7529i2(cls, j9, abstractC7494eArr);
            case 5:
                return new C7537j2(cls, j9, abstractC7494eArr);
            case 6:
                return new C7545k2(cls, j9, abstractC7494eArr);
            case 7:
                return new C7553l2(cls, j9, abstractC7494eArr);
            case 8:
                return new C7561m2(cls, j9, abstractC7494eArr);
            case 9:
                return new C7569n2(cls, j9, abstractC7494eArr);
            case 10:
                return new C7479c2(cls, j9, abstractC7494eArr);
            case 11:
                return new C7488d2(cls, j9, abstractC7494eArr);
            case 12:
                return new C7497e2(cls, j9, abstractC7494eArr);
            default:
                return new C7585p2(cls, j9, abstractC7494eArr);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m25088a(C7610s3 c7610s3, C7865c c7865c, long j9, C7484c7 c7484c7, C7863a c7863a, Class cls, Map map, Method method) throws SecurityException {
        String strM7769J;
        char cCharAt;
        InterfaceC7577o2 interfaceC7577o2;
        String[] strArr;
        c7610s3.getClass();
        c7865c.m25937b();
        c7865c.f24538e = j9;
        Iterator<InterfaceC6016i> it = c7484c7.f23223e.iterator();
        while (it.hasNext()) {
            InterfaceC6014g interfaceC6014gMo6485b = it.next().mo6485b();
            if (interfaceC6014gMo6485b != null) {
                interfaceC6014gMo6485b.mo20271b(c7863a, c7865c, cls, method);
            }
        }
        if (c7865c.f24539f) {
            return;
        }
        String str = c7865c.f24534a;
        int i9 = 0;
        if (str == null || str.isEmpty()) {
            strM7769J = BeanUtils.m7769J(method, c7863a.f24503o);
            int length = strM7769J.length();
            char cCharAt2 = length > 0 ? strM7769J.charAt(0) : (char) 0;
            if ((length == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = strM7769J.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
                char[] charArray = strM7769J.toCharArray();
                if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                    charArray[0] = (char) (charArray[0] + ' ');
                } else {
                    charArray[0] = (char) (charArray[0] - ' ');
                }
                Field fieldM7820y = BeanUtils.m7820y(cls, new String(charArray));
                if (fieldM7820y != null && (length == 1 || Modifier.isPublic(fieldM7820y.getModifiers()))) {
                    strM7769J = fieldM7820y.getName();
                }
            }
        } else {
            strM7769J = c7865c.f24534a;
        }
        String[] strArr2 = c7863a.f24506r;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!str2.equals(strM7769J)) {
                }
            }
            return;
        }
        if (c7863a.f24505q != null) {
            boolean z9 = false;
            while (true) {
                strArr = c7863a.f24505q;
                if (i9 >= strArr.length) {
                    break;
                }
                if (strM7769J.equals(strArr[i9])) {
                    c7865c.f24537d = i9;
                    z9 = true;
                }
                i9++;
            }
            if (!z9 && c7865c.f24537d == 0) {
                c7865c.f24537d = strArr.length;
            }
        }
        Class<?> cls2 = c7865c.f24541h;
        if (cls2 != null) {
            try {
                interfaceC7577o2 = (InterfaceC7577o2) cls2.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException("create writeUsing Writer error", e10);
            }
        } else {
            interfaceC7577o2 = null;
        }
        if (interfaceC7577o2 == null && c7865c.f24543j) {
            interfaceC7577o2 = C7506f3.b.f23282b;
        }
        String str3 = strM7769J;
        AbstractC7494e abstractC7494eM25113t = c7610s3.m25113t(c7484c7, cls, str3, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24536c, method, interfaceC7577o2);
        AbstractC7494e abstractC7494e = (AbstractC7494e) d.a(map, abstractC7494eM25113t.f23243a, abstractC7494eM25113t);
        if (abstractC7494e == null || abstractC7494e.compareTo(abstractC7494eM25113t) <= 0) {
            return;
        }
        map.put(str3, abstractC7494eM25113t);
    }

    /* renamed from: d */
    public static void m25091d(C7863a c7863a, C7585p2 c7585p2) {
        for (Class<? extends o> cls : c7863a.f24511w) {
            if (o.class.isAssignableFrom(cls)) {
                try {
                    c7585p2.mo6497R(cls.newInstance());
                } catch (IllegalAccessException | InstantiationException unused) {
                }
            }
        }
    }

    /* renamed from: A */
    public InterfaceC7577o2 m25092A(Class cls, AbstractC7494e... abstractC7494eArr) {
        return m25119z(cls, 0L, abstractC7494eArr);
    }

    /* renamed from: B */
    public InterfaceC7577o2 m25093B(List<AbstractC7494e> list) {
        return new C7585p2(null, list);
    }

    /* renamed from: C */
    public InterfaceC7577o2 m25094C(AbstractC7494e... abstractC7494eArr) {
        return new C7585p2(null, 0L, abstractC7494eArr);
    }

    /* renamed from: D */
    public AbstractC7494e m25095D(Class cls, long j9, List<InterfaceC6016i> list, C7863a c7863a, C7865c c7865c, Field field) {
        String name;
        InterfaceC7577o2 interfaceC7577o2;
        C7484c7 c7484c7;
        Class<?> type;
        InterfaceC7577o2 interfaceC7577o22;
        InterfaceC6016i next;
        String[] strArr;
        c7865c.f24538e = j9;
        Iterator<InterfaceC6016i> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC6014g interfaceC6014gMo6485b = it.next().mo6485b();
            if (interfaceC6014gMo6485b != null) {
                interfaceC6014gMo6485b.mo20272c(c7863a, c7865c, cls, field);
            }
        }
        C7484c7 c7484c7Mo6484a = null;
        if (c7865c.f24539f) {
            return null;
        }
        String str = c7865c.f24534a;
        if (str == null || str.isEmpty()) {
            name = field.getName();
            String str2 = c7863a.f24503o;
            if (str2 != null) {
                name = BeanUtils.m7817v(name, str2);
            }
        } else {
            name = c7865c.f24534a;
        }
        String str3 = name;
        if (c7863a.f24505q != null) {
            int i9 = 0;
            boolean z9 = false;
            while (true) {
                strArr = c7863a.f24505q;
                if (i9 >= strArr.length) {
                    break;
                }
                if (str3.equals(strArr[i9])) {
                    c7865c.f24537d = i9;
                    z9 = true;
                }
                i9++;
            }
            if (!z9 && c7865c.f24537d == 0) {
                c7865c.f24537d = strArr.length;
            }
        }
        String[] strArr2 = c7863a.f24506r;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str4 : strArr2) {
                if (!str4.equals(str3)) {
                }
            }
            return null;
        }
        Class<?> cls2 = c7865c.f24541h;
        if (cls2 != null) {
            try {
                interfaceC7577o2 = (InterfaceC7577o2) cls2.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException("create writeUsing Writer error", e10);
            }
        } else {
            interfaceC7577o2 = null;
        }
        try {
            field.setAccessible(true);
        } catch (Throwable unused) {
        }
        if (interfaceC7577o2 == null && c7865c.f24543j) {
            interfaceC7577o2 = C7506f3.b.f23282b;
        }
        Iterator<InterfaceC6016i> it2 = list.iterator();
        loop3: while (true) {
            c7484c7 = c7484c7Mo6484a;
            while (it2.hasNext()) {
                next = it2.next();
                if (c7484c7 == null) {
                    break;
                }
            }
            c7484c7Mo6484a = next.mo6484a();
        }
        return m25115v(c7484c7, str3, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24536c, field, (interfaceC7577o2 != null || (type = field.getType()) != Date.class || c7484c7 == null || (interfaceC7577o22 = c7484c7.f23219a.get(type)) == C7547k4.f23357o) ? interfaceC7577o2 : interfaceC7577o22);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:8:0x0014, B:10:0x0018, B:12:0x0022, B:17:0x002b, B:19:0x0031, B:21:0x003d, B:23:0x0047), top: B:27:0x0014 }] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC7577o2 m25096E(C7484c7 c7484c7, Class cls, C7863a c7863a) {
        Field declaredField;
        Class cls2;
        if ((c7863a.f24501m & C7865c.f24533t) == 0) {
            return null;
        }
        String str = c7863a.f24487B;
        if (str == null) {
            str = "objectWriter";
        }
        try {
            if (!c7863a.f24507s || (cls2 = c7484c7.f23221c.get(cls)) == null) {
                declaredField = null;
                if (declaredField == null) {
                    declaredField = cls.getDeclaredField(str);
                }
                if (declaredField != null && InterfaceC7577o2.class.isAssignableFrom(declaredField.getType()) && Modifier.isStatic(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    return (InterfaceC7577o2) declaredField.get(null);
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
                    return (InterfaceC7577o2) declaredField.get(null);
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* renamed from: F */
    public void m25097F(C7863a c7863a, List<AbstractC7494e> list) {
        String[] strArr = c7863a.f24504p;
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            AbstractC7494e abstractC7494e = list.get(size);
            String[] strArr2 = c7863a.f24504p;
            int length = strArr2.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                if (strArr2[i9].equals(abstractC7494e.f23243a)) {
                    list.remove(size);
                    break;
                }
                i9++;
            }
        }
    }

    /* renamed from: j */
    public <T> AbstractC7494e m25103j(String str, g<T> gVar) {
        return new C7512g1(str, 0, 0L, null, null, null, gVar);
    }

    /* renamed from: k */
    public <T> AbstractC7494e m25104k(String str, i<T> iVar) {
        return new C7503f0(str, 0, 0L, null, null, null, iVar);
    }

    /* renamed from: l */
    public <T> AbstractC7494e m25105l(String str, j<T> jVar) {
        return new C7551l0(str, 0, 0L, null, null, null, jVar);
    }

    /* renamed from: p */
    public <T> AbstractC7494e m25109p(String str, Predicate<T> predicate) {
        return new C7558m(str, 0, 0L, null, null, null, predicate);
    }

    /* renamed from: q */
    public <T> AbstractC7494e m25110q(String str, ToDoubleFunction<T> toDoubleFunction) {
        return new C7459a0(str, 0, 0L, null, null, null, toDoubleFunction);
    }

    /* renamed from: r */
    public <T> AbstractC7494e m25111r(String str, ToIntFunction<T> toIntFunction) {
        return new C7607s0(str, 0, 0L, null, null, null, toIntFunction);
    }

    /* renamed from: s */
    public <T> AbstractC7494e m25112s(String str, ToLongFunction<T> toLongFunction) {
        return new C7460a1(str, 0, 0L, null, null, null, toLongFunction);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC7494e<T> m25113t(C7484c7 c7484c7, Class<T> cls, String str, int i9, long j9, String str2, String str3, Method method, InterfaceC7577o2 interfaceC7577o2) throws SecurityException {
        InterfaceC7577o2 interfaceC7577o22;
        String str4;
        InterfaceC7577o2 interfaceC7577o23;
        method.setAccessible(true);
        Class<?> returnType = method.getReturnType();
        Type genericReturnType = method.getGenericReturnType();
        Class<?> cls2 = Long.TYPE;
        if (interfaceC7577o2 != null || c7484c7 == null) {
            interfaceC7577o22 = interfaceC7577o2;
        } else if (returnType == Date.class) {
            if ((c7484c7.f23224f & 16) != 0) {
                interfaceC7577o23 = c7484c7.f23219a.get(returnType);
                if (interfaceC7577o23 == C7547k4.f23357o) {
                    interfaceC7577o23 = interfaceC7577o2;
                }
                interfaceC7577o22 = interfaceC7577o23;
            }
            interfaceC7577o22 = interfaceC7577o2;
        } else if (returnType == cls2 || returnType == Long.class) {
            if ((c7484c7.f23224f & 4) != 0) {
                interfaceC7577o23 = c7484c7.f23219a.get(Long.class);
                if (interfaceC7577o23 == C7643w4.f23559c) {
                }
                interfaceC7577o22 = interfaceC7577o23;
            }
            interfaceC7577o22 = interfaceC7577o2;
        } else if (returnType == BigDecimal.class) {
            if ((c7484c7.f23224f & 8) != 0) {
                interfaceC7577o23 = c7484c7.f23219a.get(returnType);
                if (interfaceC7577o23 == C7463a4.f23163b) {
                }
                interfaceC7577o22 = interfaceC7577o23;
            }
            interfaceC7577o22 = interfaceC7577o2;
        } else {
            if (Enum.class.isAssignableFrom(returnType)) {
                interfaceC7577o23 = c7484c7.f23219a.get(returnType);
                if (!(interfaceC7577o23 instanceof C7571n4)) {
                    interfaceC7577o22 = interfaceC7577o23;
                }
            }
            interfaceC7577o22 = interfaceC7577o2;
        }
        if (interfaceC7577o22 != null) {
            C7648x1 c7648x1 = new C7648x1(str, i9, j9, str2, str3, genericReturnType, returnType, method);
            c7648x1.f23445t = returnType;
            if (interfaceC7577o22 != C7506f3.b.f23282b) {
                c7648x1.f23446u = interfaceC7577o22;
            }
            return c7648x1;
        }
        String strM7769J = str == null ? BeanUtils.m7769J(method, null) : str;
        if (returnType == Boolean.TYPE || returnType == Boolean.class) {
            return new C7534j(strM7769J, i9, j9, str2, str3, method, returnType);
        }
        if (returnType == Integer.TYPE || returnType == Integer.class) {
            return new C7583p0(strM7769J, i9, j9, str2, str3, method, returnType);
        }
        if (returnType == cls2 || returnType == Long.class) {
            String str5 = strM7769J;
            return (str2 == null || str2.isEmpty()) ? new C7647x0(str5, i9, j9, str2, str3, method, returnType) : new C7576o1(str5, i9, j9, str2, str3, returnType, method);
        }
        if (returnType == Short.TYPE || returnType == Short.class) {
            return new C7535j0(strM7769J, i9, j9, str2, str3, method, returnType);
        }
        if (returnType == Byte.TYPE || returnType == Byte.class) {
            return new C7496e1(strM7769J, i9, j9, str2, str3, method, returnType);
        }
        if (returnType == Character.TYPE || returnType == Character.class) {
            return new C7598r(strM7769J, i9, j9, str2, str3, method, returnType);
        }
        if (returnType.isEnum() && BeanUtils.m7760A(returnType, c7484c7) == null && interfaceC7577o22 == null && !BeanUtils.m7776Q(returnType)) {
            return new C7486d0(strM7769J, i9, j9, str2, str3, returnType, method);
        }
        if (returnType == Date.class) {
            if (str2 != null) {
                String strTrim = str2.trim();
                str4 = strTrim.isEmpty() ? null : strTrim;
            } else {
                str4 = str2;
            }
            return new C7646x(strM7769J, i9, j9, str4, str3, returnType, method);
        }
        String str6 = strM7769J;
        if (returnType == String.class) {
            return new C7461a2(str6, i9, str2, str3, j9, method);
        }
        if (returnType == List.class) {
            return new C7544k1(str6, genericReturnType instanceof ParameterizedType ? ((ParameterizedType) genericReturnType).getActualTypeArguments()[0] : Object.class, i9, j9, str2, str3, method, genericReturnType, returnType);
        }
        return new C7648x1(str6, i9, j9, str2, str3, genericReturnType, returnType, method);
    }

    /* renamed from: w */
    public InterfaceC7577o2 m25116w(Class cls) {
        return m25118y(cls, 0L, C3359l.m7333s());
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
    public InterfaceC7577o2 m25118y(final Class cls, long j9, final C7484c7 c7484c7) {
        ArrayList arrayList;
        C7863a c7863a;
        ArrayList arrayList2;
        C7585p2 c7505f2;
        final C7863a c7863a2 = new C7863a();
        Iterator<InterfaceC6016i> it = c7484c7.f23223e.iterator();
        while (it.hasNext()) {
            InterfaceC6014g interfaceC6014gMo6485b = it.next().mo6485b();
            if (interfaceC6014gMo6485b != null) {
                interfaceC6014gMo6485b.mo20270a(c7863a2, cls);
            }
        }
        Class cls2 = c7863a2.f24509u;
        if (cls2 != null && InterfaceC7577o2.class.isAssignableFrom(cls2)) {
            try {
                return (InterfaceC7577o2) c7863a2.f24509u.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException("create serializer error", e10);
            }
        }
        InterfaceC7577o2 interfaceC7577o2M25096E = m25096E(c7484c7, cls, c7863a2);
        if (interfaceC7577o2M25096E != null) {
            return interfaceC7577o2M25096E;
        }
        final long j10 = j9 | c7863a2.f24501m;
        boolean z9 = (JSONWriter.Feature.FieldBased.mask & j10) != 0;
        boolean z10 = (z9 && (cls.isInterface() || cls.isInterface())) ? false : z9;
        final C7865c c7865c = new C7865c();
        if (!z10) {
            arrayList = new ArrayList();
            Iterator<InterfaceC6016i> it2 = c7484c7.f23223e.iterator();
            while (it2.hasNext()) {
                if (it2.next().mo6488e(this, cls, arrayList)) {
                }
            }
            final TreeMap treeMap = new TreeMap();
            BeanUtils.m7818w(cls, new Consumer() { // from class: w1.q3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7610s3.m25090c(this.f23492a, c7865c, cls, j10, c7484c7, c7863a2, treeMap, (Field) obj);
                }
            });
            Consumer consumer = new Consumer() { // from class: w1.r3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C7610s3.m25088a(this.f23504a, c7865c, j10, c7484c7, c7863a2, cls, treeMap, (Method) obj);
                }
            };
            j10 = j10;
            c7863a = c7863a2;
            BeanUtils.m7770K(cls, consumer);
            arrayList2 = new ArrayList(treeMap.values());
            if (z10 && Throwable.class.isAssignableFrom(cls)) {
                return new C7618t3(cls, j10, arrayList2);
            }
            m25097F(c7863a, arrayList2);
            if (c7863a.f24486A) {
                Collections.sort(arrayList2);
            }
            if (cls == null) {
                String name = cls.getName();
                if (!"com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(name) && !"com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(name)) {
                    switch (arrayList2.size()) {
                        case 1:
                            if ((arrayList2.get(0).f23246d & C7865c.f24528o) == 0) {
                                c7505f2 = new C7505f2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                                break;
                            }
                            break;
                        case 2:
                            c7505f2 = new C7513g2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 3:
                            c7505f2 = new C7521h2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 4:
                            c7505f2 = new C7529i2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 5:
                            c7505f2 = new C7537j2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 6:
                            c7505f2 = new C7545k2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 7:
                            c7505f2 = new C7553l2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 8:
                            c7505f2 = new C7561m2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 9:
                            c7505f2 = new C7569n2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 10:
                            c7505f2 = new C7479c2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 11:
                            c7505f2 = new C7488d2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                        case 12:
                            c7505f2 = new C7497e2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
                            break;
                    }
                } else {
                    c7505f2 = null;
                }
            }
            if (c7505f2 == null) {
                c7505f2 = new C7585p2(cls, c7863a.f24489a, c7863a.f24490b, j10, arrayList2);
            }
            if (c7863a.f24511w != null) {
                m25091d(c7863a, c7505f2);
            }
            return c7505f2;
        }
        final TreeMap treeMap2 = new TreeMap();
        BeanUtils.m7812q(cls, new Consumer() { // from class: w1.p3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C7610s3.m25089b(this.f23473a, c7865c, cls, j10, c7484c7, c7863a2, treeMap2, (Field) obj);
            }
        });
        arrayList = new ArrayList(treeMap2.values());
        arrayList2 = arrayList;
        c7863a = c7863a2;
        if (z10) {
        }
        m25097F(c7863a, arrayList2);
        if (c7863a.f24486A) {
        }
        if (cls == null) {
        }
        if (c7505f2 == null) {
        }
        if (c7863a.f24511w != null) {
        }
        return c7505f2;
    }

    /* renamed from: b */
    public static /* synthetic */ void m25089b(C7610s3 c7610s3, C7865c c7865c, Class cls, long j9, C7484c7 c7484c7, C7863a c7863a, Map map, Field field) {
        c7610s3.getClass();
        if (!Modifier.isTransient(field.getModifiers())) {
            c7865c.m25937b();
            AbstractC7494e abstractC7494eM25095D = c7610s3.m25095D(cls, j9, c7484c7.f23223e, c7863a, c7865c, field);
            if (abstractC7494eM25095D != null) {
                map.put(abstractC7494eM25095D.f23243a, abstractC7494eM25095D);
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m25090c(C7610s3 c7610s3, C7865c c7865c, Class cls, long j9, C7484c7 c7484c7, C7863a c7863a, Map map, Field field) {
        c7610s3.getClass();
        if (Modifier.isPublic(field.getModifiers())) {
            c7865c.m25937b();
            AbstractC7494e abstractC7494eM25095D = c7610s3.m25095D(cls, j9, c7484c7.f23223e, c7863a, c7865c, field);
            if (abstractC7494eM25095D != null) {
                d.a(map, abstractC7494eM25095D.f23243a, abstractC7494eM25095D);
            }
        }
    }

    /* renamed from: g */
    public <T> AbstractC7494e<T> m25100g(String str, int i9, long j9, String str2, String str3, Field field, InterfaceC7577o2 interfaceC7577o2) {
        return m25115v(C3359l.m7333s(), str, i9, j9, str2, str3, field, interfaceC7577o2);
    }

    /* renamed from: h */
    public <T> AbstractC7494e<T> m25101h(String str, int i9, long j9, String str2, Field field) {
        return m25115v(C3359l.m7333s(), str, i9, j9, str2, null, field, null);
    }

    /* renamed from: n */
    public <T> AbstractC7494e<T> m25107n(String str, String str2, Field field) {
        return m25115v(C3359l.m7333s(), str, 0, 0L, str2, null, field, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC7494e<T> m25115v(C7484c7 c7484c7, String str, int i9, long j9, String str2, String str3, Field field, InterfaceC7577o2 interfaceC7577o2) throws SecurityException {
        String str4;
        Method method;
        Method methodM7765F;
        Type type;
        boolean z9;
        InterfaceC7577o2 interfaceC7577o22;
        Class<?> cls;
        String str5;
        Method methodM7765F2;
        Class<?> declaringClass = field.getDeclaringClass();
        if (declaringClass == Throwable.class) {
            String name = field.getName();
            name.getClass();
            switch (name) {
                case "cause":
                    methodM7765F2 = BeanUtils.m7765F(Throwable.class, "getCause");
                    str5 = str;
                    break;
                case "suppressedExceptions":
                    methodM7765F2 = BeanUtils.m7765F(Throwable.class, "getSuppressed");
                    str5 = "suppressed";
                    break;
                case "stackTrace":
                    if (C3711b0.f7080a > 11) {
                        methodM7765F2 = BeanUtils.m7765F(Throwable.class, "getStackTrace");
                        str5 = str;
                        break;
                    }
                    str5 = str;
                    methodM7765F2 = null;
                    break;
                case "detailMessage":
                    methodM7765F2 = BeanUtils.m7765F(Throwable.class, "getMessage");
                    str5 = "message";
                    break;
                default:
                    str5 = str;
                    methodM7765F2 = null;
                    break;
            }
            method = methodM7765F2;
            str4 = str5;
        } else if (declaringClass == C5670a.m19078a()) {
            String name2 = field.getName();
            name2.getClass();
            if (!name2.equals("errorIndex")) {
                if (name2.equals("parsedString")) {
                    methodM7765F = BeanUtils.m7765F(C5670a.m19078a(), "getParsedString");
                }
                str4 = str;
                method = null;
            } else {
                methodM7765F = BeanUtils.m7765F(C5670a.m19078a(), "getErrorIndex");
            }
            str4 = str;
            method = methodM7765F;
        } else {
            str4 = str;
            method = null;
        }
        if (method != null) {
            return m25113t(c7484c7, Throwable.class, str4, i9, j9, str2, str3, method, interfaceC7577o2);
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
        if (interfaceC7577o2 != null) {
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
                    C7608s1 c7608s1 = new C7608s1(str6, i9, j9, str2, str3, cls, type2, field);
                    c7608s1.f23445t = type2;
                    if (interfaceC7577o2 != C7506f3.b.f23282b) {
                        c7608s1.f23446u = interfaceC7577o2;
                    }
                    return c7608s1;
                }
                cls = type2;
                C7608s1 c7608s12 = new C7608s1(str6, i9, j9, str2, str3, cls, type2, field);
                c7608s12.f23445t = type2;
                if (interfaceC7577o2 != C7506f3.b.f23282b) {
                }
                return c7608s12;
            }
            type2 = cls;
            C7608s1 c7608s122 = new C7608s1(str6, i9, j9, str2, str3, cls, type2, field);
            c7608s122.f23445t = type2;
            if (interfaceC7577o2 != C7506f3.b.f23282b) {
            }
            return c7608s122;
        }
        if (type2 == cls2) {
            return new C7550l(str6, i9, j9, str2, str3, field, type2);
        }
        if (type2 != cls2 && type2 != Boolean.class) {
            if (type2 == cls8) {
                return new C7504f1(str6, i9, j9, str2, str3, field);
            }
            if (type2 == cls7) {
                return new C7543k0(str6, i9, j9, str2, str3, field);
            }
            if (type2 == cls6) {
                return new C7591q0(str6, i9, j9, str2, str3, field);
            }
            if (type2 == cls5) {
                if (str2 != null && !str2.isEmpty()) {
                    return new C7560m1(str6, i9, j9, str2, str3, field);
                }
                return new C7655y0(str6, i9, j9, str2, str3, field);
            }
            if (type2 == cls4) {
                return new C7495e0(str6, i9, str2, str3, field);
            }
            if (type2 == cls3) {
                return new C7654y(str6, i9, str2, str3, field);
            }
            if (type2 == Character.TYPE) {
                return new C7606s(str6, i9, str2, str3, field);
            }
            if (type2 == Integer.class) {
                return new C7567n0(str6, i9, j9, str2, str3, field);
            }
            if (type2 == Long.class) {
                return new C7631v0(str6, i9, j9, str2, str3, field);
            }
            if (type2 == Short.class) {
                return new C7519h0(str6, i9, j9, str2, str3, field, type2);
            }
            if (type2 == Byte.class) {
                return new C7478c1(str6, i9, j9, str2, str3, field);
            }
            if (type2 == BigInteger.class) {
                return new C7518h(str6, i9, j9, str2, str3, field);
            }
            if (type2 == BigDecimal.class) {
                return new C7502f(str6, i9, j9, str2, str3, field);
            }
            if (type2 == Date.class) {
                return new C7630v(str6, i9, j9, str2, str3, field);
            }
            if (type2 == String.class) {
                return new C7656y1(str6, i9, j9, str2, str3, field);
            }
            if (type2.isEnum()) {
                C7863a c7863a = new C7863a();
                Iterator<InterfaceC6016i> it = c7484c7.f23223e.iterator();
                while (it.hasNext()) {
                    InterfaceC6014g interfaceC6014gMo6485b = it.next().mo6485b();
                    if (interfaceC6014gMo6485b != null) {
                        interfaceC6014gMo6485b.mo20270a(c7863a, type2);
                    }
                }
                boolean z10 = c7863a.f24502n;
                if (!z10 && (interfaceC7577o22 = c7484c7.f23219a.get(type2)) != null && !(interfaceC7577o22 instanceof C7571n4)) {
                    z9 = true;
                } else {
                    z9 = z10;
                }
                if (BeanUtils.m7760A(type2, c7484c7) == null && !z9) {
                    return new C7458a(str6, i9, j9, str2, str3, type2, field);
                }
            }
            if (type2 != List.class && type2 != ArrayList.class) {
                if (type2.isArray() && !type2.getComponentType().isPrimitive()) {
                    Class<?> componentType = type2.getComponentType();
                    return new C7592q1(str6, componentType, i9, j9, str2, str3, componentType, type2, field);
                }
                return new C7608s1(str6, i9, j9, str2, str3, field.getGenericType(), type2, field);
            }
            if (genericType instanceof ParameterizedType) {
                type = ((ParameterizedType) genericType).getActualTypeArguments()[0];
            } else {
                type = null;
            }
            return new C7528i1(str6, type, i9, j9, str2, str3, genericType, type2, field);
        }
        return new C7574o(str6, i9, j9, str2, str3, field, type2);
    }

    /* renamed from: x */
    public InterfaceC7577o2 m25117x(Class cls, long j9, List<InterfaceC6016i> list) {
        C7484c7 c7484c7Mo6484a = null;
        for (InterfaceC6016i interfaceC6016i : list) {
            if (c7484c7Mo6484a == null) {
                c7484c7Mo6484a = interfaceC6016i.mo6484a();
            }
        }
        return m25118y(cls, j9, c7484c7Mo6484a);
    }
}
