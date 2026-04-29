package p1069x0;

import com.alibaba.fastjson.C3753n;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;
import kotlin.text.C36700v0;
import p755m0.InterfaceC37587b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41260b implements Comparable<C41260b> {

    /* renamed from: a */
    public final String f149913a;

    /* renamed from: b */
    public final Method f149914b;

    /* renamed from: c */
    public final Field f149915c;

    /* renamed from: d */
    public int f149916d;

    /* renamed from: e */
    public final Class<?> f149917e;

    /* renamed from: f */
    public final Type f149918f;

    /* renamed from: g */
    public final Class<?> f149919g;

    /* renamed from: h */
    public final boolean f149920h;

    /* renamed from: i */
    public final int f149921i;

    /* renamed from: j */
    public final int f149922j;

    /* renamed from: k */
    public final String f149923k;

    /* renamed from: l */
    public final InterfaceC37587b f149924l;

    /* renamed from: m */
    public final InterfaceC37587b f149925m;

    /* renamed from: n */
    public final boolean f149926n;

    /* renamed from: o */
    public final boolean f149927o;

    /* renamed from: p */
    public final char[] f149928p;

    /* renamed from: q */
    public final boolean f149929q;

    /* renamed from: r */
    public final boolean f149930r;

    /* renamed from: s */
    public final boolean f149931s;

    /* renamed from: t */
    public final String f149932t;

    /* renamed from: u */
    public final String[] f149933u;

    /* renamed from: v */
    public final long f149934v;

    public C41260b(String str, Method method, Field field, Class<?> cls, Type type, int i11, int i12, int i13, InterfaceC37587b interfaceC37587b, InterfaceC37587b interfaceC37587b2, String str2) {
        this(str, method, field, cls, type, i11, i12, i13, interfaceC37587b, interfaceC37587b2, str2, null);
    }

    /* renamed from: e */
    public static boolean m166958e(Type[] typeArr, Map<TypeVariable, Type> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        boolean z11 = false;
        for (int i11 = 0; i11 < typeArr.length; i11++) {
            Type type = typeArr[i11];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (m166958e(actualTypeArguments, map)) {
                    typeArr[i11] = C3753n.m9832c(new C41262d(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z11 = true;
                }
            } else if ((type instanceof TypeVariable) && map.containsKey(type)) {
                typeArr[i11] = map.get(type);
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: h */
    public static boolean m166959h(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z11 = false;
        for (int i11 = 0; i11 < typeArr.length; i11++) {
            Type type = typeArr[i11];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (m166959h(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i11] = C3753n.m9832c(new C41262d(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z11 = true;
                }
            } else if (type instanceof TypeVariable) {
                for (int i12 = 0; i12 < typeVariableArr.length; i12++) {
                    if (type.equals(typeVariableArr[i12])) {
                        typeArr[i11] = typeArr2[i12];
                        z11 = true;
                    }
                }
            }
        }
        return z11;
    }

    public C41260b(String str, Method method, Field field, Class<?> cls, Type type, int i11, int i12, int i13, InterfaceC37587b interfaceC37587b, InterfaceC37587b interfaceC37587b2, String str2, Map<TypeVariable, Type> map) {
        boolean zJsonDirect;
        boolean zIsFinal;
        Class<?> cls2;
        Type type2;
        Type typeM166961m;
        Class<?> cls3;
        Class<?> cls4;
        Type genericReturnType;
        Class<?> returnType;
        Type type3;
        if (field != null) {
            String name = field.getName();
            if (name.equals(str)) {
                str = name;
            }
        }
        boolean z11 = false;
        i11 = i11 < 0 ? 0 : i11;
        this.f149913a = str;
        this.f149914b = method;
        this.f149915c = field;
        this.f149916d = i11;
        this.f149921i = i12;
        this.f149922j = i13;
        this.f149924l = interfaceC37587b;
        this.f149925m = interfaceC37587b2;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.f149926n = (modifiers & 1) != 0 || method == null;
            this.f149927o = Modifier.isTransient(modifiers) || C41263e.m167003W(method);
        } else {
            this.f149926n = false;
            this.f149927o = C41263e.m167003W(method);
        }
        if (str2 == null || str2.length() <= 0) {
            this.f149923k = "";
        } else {
            this.f149923k = str2;
        }
        InterfaceC37587b interfaceC37587bM166965d = m166965d();
        this.f149934v = m166969o(str, interfaceC37587bM166965d);
        if (interfaceC37587bM166965d != null) {
            String str3 = interfaceC37587bM166965d.format();
            str = str3.trim().length() != 0 ? str3 : null;
            zJsonDirect = interfaceC37587bM166965d.jsonDirect();
            this.f149931s = interfaceC37587bM166965d.unwrapped();
            this.f149933u = interfaceC37587bM166965d.alternateNames();
        } else {
            this.f149931s = false;
            this.f149933u = new String[0];
            zJsonDirect = false;
        }
        this.f149932t = str;
        this.f149928p = m166963b();
        if (method != null) {
            C41263e.m167006Z(method);
        }
        if (field != null) {
            C41263e.m167006Z(field);
        }
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                cls4 = parameterTypes[0];
                type3 = method.getGenericParameterTypes()[0];
            } else if (parameterTypes.length == 2 && (cls3 = parameterTypes[0]) == String.class && parameterTypes[1] == Object.class) {
                cls4 = cls3;
                type3 = cls3;
            } else {
                zIsFinal = true;
                returnType = method.getReturnType();
                genericReturnType = method.getGenericReturnType();
                this.f149919g = method.getDeclaringClass();
                cls2 = returnType;
                type2 = genericReturnType;
            }
            zIsFinal = false;
            returnType = cls4;
            genericReturnType = type3;
            this.f149919g = method.getDeclaringClass();
            cls2 = returnType;
            type2 = genericReturnType;
        } else {
            Class<?> type4 = field.getType();
            Type genericType = field.getGenericType();
            this.f149919g = field.getDeclaringClass();
            zIsFinal = Modifier.isFinal(field.getModifiers());
            cls2 = type4;
            type2 = genericType;
        }
        this.f149920h = zIsFinal;
        if (zJsonDirect && cls2 == String.class) {
            z11 = true;
        }
        this.f149930r = z11;
        if (cls != null && cls2 == Object.class && (type2 instanceof TypeVariable) && (typeM166961m = m166961m(cls, type, (TypeVariable) type2)) != null) {
            this.f149917e = C41263e.m166987G(typeM166961m);
            this.f149918f = typeM166961m;
            this.f149929q = cls2.isEnum();
            return;
        }
        boolean z12 = type2 instanceof Class;
        Class<?> cls5 = cls2;
        Type type5 = type2;
        if (!z12) {
            Type typeM166960j = m166960j(cls, type == null ? cls : type, type2, map);
            Class<?> clsM166987G = cls2;
            if (typeM166960j != type2) {
                if (typeM166960j instanceof ParameterizedType) {
                    clsM166987G = C41263e.m166987G(typeM166960j);
                } else {
                    clsM166987G = cls2;
                    if (typeM166960j instanceof Class) {
                        clsM166987G = C41263e.m166987G(typeM166960j);
                    }
                }
            }
            type5 = typeM166960j;
            cls5 = clsM166987G;
        }
        this.f149918f = type5;
        this.f149917e = cls5;
        this.f149929q = cls5.isEnum();
    }

    /* renamed from: j */
    public static Type m166960j(Class<?> cls, Type type, Type type2, Map<TypeVariable, Type> map) {
        TypeVariable<Class<?>>[] typeParameters;
        ParameterizedType parameterizedType;
        if (cls != null && type != null) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type typeM166960j = m166960j(cls, type, genericComponentType, map);
                return genericComponentType != typeM166960j ? Array.newInstance(C41263e.m166987G(typeM166960j), 0).getClass() : type2;
            }
            if (C41263e.m166998R(type)) {
                if (type2 instanceof TypeVariable) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) C41263e.m166989I(type);
                    TypeVariable typeVariable = (TypeVariable) type2;
                    TypeVariable<Class<?>>[] typeParameters2 = C41263e.m166987G(parameterizedType2).getTypeParameters();
                    for (int i11 = 0; i11 < typeParameters2.length; i11++) {
                        if (typeParameters2[i11].getName().equals(typeVariable.getName())) {
                            return parameterizedType2.getActualTypeArguments()[i11];
                        }
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                    Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                    boolean zM166958e = m166958e(actualTypeArguments, map);
                    if (!zM166958e) {
                        if (type instanceof ParameterizedType) {
                            parameterizedType = (ParameterizedType) type;
                            typeParameters = cls.getTypeParameters();
                        } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                            parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
                            typeParameters = cls.getSuperclass().getTypeParameters();
                        } else {
                            typeParameters = type.getClass().getTypeParameters();
                            parameterizedType = parameterizedType3;
                        }
                        zM166958e = m166959h(actualTypeArguments, typeParameters, parameterizedType.getActualTypeArguments());
                    }
                    if (zM166958e) {
                        return C3753n.m9832c(new C41262d(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType()));
                    }
                }
            }
        }
        return type2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C41260b c41260b) {
        Method method = c41260b.f149914b;
        if (method != null && this.f149914b != null && method.isBridge() && !this.f149914b.isBridge() && c41260b.f149914b.getName().equals(this.f149914b.getName())) {
            return 1;
        }
        int i11 = this.f149916d;
        int i12 = c41260b.f149916d;
        if (i11 < i12) {
            return -1;
        }
        if (i11 > i12) {
            return 1;
        }
        int iCompareTo = this.f149913a.compareTo(c41260b.f149913a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Class<?> clsM166966i = m166966i();
        Class<?> clsM166966i2 = c41260b.m166966i();
        if (clsM166966i != null && clsM166966i2 != null && clsM166966i != clsM166966i2) {
            if (clsM166966i.isAssignableFrom(clsM166966i2)) {
                return -1;
            }
            if (clsM166966i2.isAssignableFrom(clsM166966i)) {
                return 1;
            }
        }
        Field field = this.f149915c;
        boolean z11 = false;
        boolean z12 = field != null && field.getType() == this.f149917e;
        Field field2 = c41260b.f149915c;
        if (field2 != null && field2.getType() == c41260b.f149917e) {
            z11 = true;
        }
        if (z12 && !z11) {
            return 1;
        }
        if (z11 && !z12) {
            return -1;
        }
        if (c41260b.f149917e.isPrimitive() && !this.f149917e.isPrimitive()) {
            return 1;
        }
        if (this.f149917e.isPrimitive() && !c41260b.f149917e.isPrimitive()) {
            return -1;
        }
        if (c41260b.f149917e.getName().startsWith("java.") && !this.f149917e.getName().startsWith("java.")) {
            return 1;
        }
        if (!this.f149917e.getName().startsWith("java.") || c41260b.f149917e.getName().startsWith("java.")) {
            return this.f149917e.getName().compareTo(c41260b.f149917e.getName());
        }
        return -1;
    }

    /* renamed from: b */
    public char[] m166963b() {
        int length = this.f149913a.length();
        char[] cArr = new char[length + 3];
        String str = this.f149913a;
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = C36700v0.f136558b;
        cArr[length + 1] = C36700v0.f136558b;
        cArr[length + 2] = ':';
        return cArr;
    }

    /* renamed from: c */
    public Object m166964c(Object obj) throws IllegalAccessException, InvocationTargetException {
        Method method = this.f149914b;
        return method != null ? method.invoke(obj, null) : this.f149915c.get(obj);
    }

    /* renamed from: d */
    public InterfaceC37587b m166965d() {
        InterfaceC37587b interfaceC37587b = this.f149924l;
        return interfaceC37587b != null ? interfaceC37587b : this.f149925m;
    }

    /* renamed from: i */
    public Class<?> m166966i() {
        Method method = this.f149914b;
        if (method != null) {
            return method.getDeclaringClass();
        }
        Field field = this.f149915c;
        if (field != null) {
            return field.getDeclaringClass();
        }
        return null;
    }

    /* renamed from: k */
    public String m166967k() {
        return this.f149932t;
    }

    /* renamed from: n */
    public Member m166968n() {
        Method method = this.f149914b;
        return method != null ? method : this.f149915c;
    }

    /* renamed from: o */
    public final long m166969o(String str, InterfaceC37587b interfaceC37587b) {
        return (interfaceC37587b == null || interfaceC37587b.name().length() == 0) ? C41263e.m166982B(str) : C41263e.m166983C(str);
    }

    /* renamed from: p */
    public void m166970p(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.f149914b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.f149915c.set(obj, obj2);
        }
    }

    /* renamed from: q */
    public void m166971q() throws SecurityException {
        Method method = this.f149914b;
        if (method != null) {
            C41263e.m167006Z(method);
        } else {
            C41263e.m167006Z(this.f149915c);
        }
    }

    public String toString() {
        return this.f149913a;
    }

    /* renamed from: m */
    public static Type m166961m(Class<?> cls, Type type, TypeVariable<?> typeVariable) {
        Class<?> cls2;
        Type[] actualTypeArguments;
        if (typeVariable.getGenericDeclaration() instanceof Class) {
            cls2 = (Class) typeVariable.getGenericDeclaration();
        } else {
            cls2 = null;
        }
        if (cls2 == cls) {
            if (type instanceof ParameterizedType) {
                actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            } else {
                actualTypeArguments = null;
            }
        } else {
            Type[] typeArr = null;
            while (cls != null && cls != Object.class && cls != cls2) {
                Type genericSuperclass = cls.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    Type[] actualTypeArguments2 = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    m166959h(actualTypeArguments2, cls.getTypeParameters(), typeArr);
                    typeArr = actualTypeArguments2;
                }
                cls = cls.getSuperclass();
            }
            actualTypeArguments = typeArr;
        }
        if (actualTypeArguments != null && cls2 != null) {
            TypeVariable<Class<?>>[] typeParameters = cls2.getTypeParameters();
            for (int i11 = 0; i11 < typeParameters.length; i11++) {
                if (typeVariable.equals(typeParameters[i11])) {
                    return actualTypeArguments[i11];
                }
            }
        }
        return null;
    }
}
