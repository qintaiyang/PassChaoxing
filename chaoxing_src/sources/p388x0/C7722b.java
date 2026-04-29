package p388x0;

import com.alibaba.fastjson.C3228n;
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
import p272m0.InterfaceC6206b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7722b implements Comparable<C7722b> {

    /* renamed from: a */
    public final String f23704a;

    /* renamed from: b */
    public final Method f23705b;

    /* renamed from: c */
    public final Field f23706c;

    /* renamed from: d */
    public int f23707d;

    /* renamed from: e */
    public final Class<?> f23708e;

    /* renamed from: f */
    public final Type f23709f;

    /* renamed from: g */
    public final Class<?> f23710g;

    /* renamed from: h */
    public final boolean f23711h;

    /* renamed from: i */
    public final int f23712i;

    /* renamed from: j */
    public final int f23713j;

    /* renamed from: k */
    public final String f23714k;

    /* renamed from: l */
    public final InterfaceC6206b f23715l;

    /* renamed from: m */
    public final InterfaceC6206b f23716m;

    /* renamed from: n */
    public final boolean f23717n;

    /* renamed from: o */
    public final boolean f23718o;

    /* renamed from: p */
    public final char[] f23719p;

    /* renamed from: q */
    public final boolean f23720q;

    /* renamed from: r */
    public final boolean f23721r;

    /* renamed from: s */
    public final boolean f23722s;

    /* renamed from: t */
    public final String f23723t;

    /* renamed from: u */
    public final String[] f23724u;

    /* renamed from: v */
    public final long f23725v;

    public C7722b(String str, Method method, Field field, Class<?> cls, Type type, int i9, int i10, int i11, InterfaceC6206b interfaceC6206b, InterfaceC6206b interfaceC6206b2, String str2) {
        this(str, method, field, cls, type, i9, i10, i11, interfaceC6206b, interfaceC6206b2, str2, null);
    }

    /* renamed from: e */
    public static boolean m25262e(Type[] typeArr, Map<TypeVariable, Type> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        boolean z9 = false;
        for (int i9 = 0; i9 < typeArr.length; i9++) {
            Type type = typeArr[i9];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (m25262e(actualTypeArguments, map)) {
                    typeArr[i9] = C3228n.m6544c(new C7724d(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z9 = true;
                }
            } else if ((type instanceof TypeVariable) && map.containsKey(type)) {
                typeArr[i9] = map.get(type);
                z9 = true;
            }
        }
        return z9;
    }

    /* renamed from: h */
    public static boolean m25263h(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z9 = false;
        for (int i9 = 0; i9 < typeArr.length; i9++) {
            Type type = typeArr[i9];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (m25263h(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i9] = C3228n.m6544c(new C7724d(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z9 = true;
                }
            } else if (type instanceof TypeVariable) {
                for (int i10 = 0; i10 < typeVariableArr.length; i10++) {
                    if (type.equals(typeVariableArr[i10])) {
                        typeArr[i9] = typeArr2[i10];
                        z9 = true;
                    }
                }
            }
        }
        return z9;
    }

    public C7722b(String str, Method method, Field field, Class<?> cls, Type type, int i9, int i10, int i11, InterfaceC6206b interfaceC6206b, InterfaceC6206b interfaceC6206b2, String str2, Map<TypeVariable, Type> map) {
        boolean zJsonDirect;
        boolean zIsFinal;
        Class<?> cls2;
        Type type2;
        Type typeM25265m;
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
        boolean z9 = false;
        i9 = i9 < 0 ? 0 : i9;
        this.f23704a = str;
        this.f23705b = method;
        this.f23706c = field;
        this.f23707d = i9;
        this.f23712i = i10;
        this.f23713j = i11;
        this.f23715l = interfaceC6206b;
        this.f23716m = interfaceC6206b2;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.f23717n = (modifiers & 1) != 0 || method == null;
            this.f23718o = Modifier.isTransient(modifiers) || C7725e.m25307W(method);
        } else {
            this.f23717n = false;
            this.f23718o = C7725e.m25307W(method);
        }
        if (str2 == null || str2.length() <= 0) {
            this.f23714k = "";
        } else {
            this.f23714k = str2;
        }
        InterfaceC6206b interfaceC6206bM25269d = m25269d();
        this.f23725v = m25273o(str, interfaceC6206bM25269d);
        if (interfaceC6206bM25269d != null) {
            String str3 = interfaceC6206bM25269d.format();
            str = str3.trim().length() != 0 ? str3 : null;
            zJsonDirect = interfaceC6206bM25269d.jsonDirect();
            this.f23722s = interfaceC6206bM25269d.unwrapped();
            this.f23724u = interfaceC6206bM25269d.alternateNames();
        } else {
            this.f23722s = false;
            this.f23724u = new String[0];
            zJsonDirect = false;
        }
        this.f23723t = str;
        this.f23719p = m25267b();
        if (method != null) {
            C7725e.m25310Z(method);
        }
        if (field != null) {
            C7725e.m25310Z(field);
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
                this.f23710g = method.getDeclaringClass();
                cls2 = returnType;
                type2 = genericReturnType;
            }
            zIsFinal = false;
            returnType = cls4;
            genericReturnType = type3;
            this.f23710g = method.getDeclaringClass();
            cls2 = returnType;
            type2 = genericReturnType;
        } else {
            Class<?> type4 = field.getType();
            Type genericType = field.getGenericType();
            this.f23710g = field.getDeclaringClass();
            zIsFinal = Modifier.isFinal(field.getModifiers());
            cls2 = type4;
            type2 = genericType;
        }
        this.f23711h = zIsFinal;
        if (zJsonDirect && cls2 == String.class) {
            z9 = true;
        }
        this.f23721r = z9;
        if (cls != null && cls2 == Object.class && (type2 instanceof TypeVariable) && (typeM25265m = m25265m(cls, type, (TypeVariable) type2)) != null) {
            this.f23708e = C7725e.m25291G(typeM25265m);
            this.f23709f = typeM25265m;
            this.f23720q = cls2.isEnum();
            return;
        }
        boolean z10 = type2 instanceof Class;
        Class<?> cls5 = cls2;
        Type type5 = type2;
        if (!z10) {
            Type typeM25264j = m25264j(cls, type == null ? cls : type, type2, map);
            Class<?> clsM25291G = cls2;
            if (typeM25264j != type2) {
                if (typeM25264j instanceof ParameterizedType) {
                    clsM25291G = C7725e.m25291G(typeM25264j);
                } else {
                    clsM25291G = cls2;
                    if (typeM25264j instanceof Class) {
                        clsM25291G = C7725e.m25291G(typeM25264j);
                    }
                }
            }
            type5 = typeM25264j;
            cls5 = clsM25291G;
        }
        this.f23709f = type5;
        this.f23708e = cls5;
        this.f23720q = cls5.isEnum();
    }

    /* renamed from: j */
    public static Type m25264j(Class<?> cls, Type type, Type type2, Map<TypeVariable, Type> map) {
        TypeVariable<Class<?>>[] typeParameters;
        ParameterizedType parameterizedType;
        if (cls != null && type != null) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type typeM25264j = m25264j(cls, type, genericComponentType, map);
                return genericComponentType != typeM25264j ? Array.newInstance(C7725e.m25291G(typeM25264j), 0).getClass() : type2;
            }
            if (C7725e.m25302R(type)) {
                if (type2 instanceof TypeVariable) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) C7725e.m25293I(type);
                    TypeVariable typeVariable = (TypeVariable) type2;
                    TypeVariable<Class<?>>[] typeParameters2 = C7725e.m25291G(parameterizedType2).getTypeParameters();
                    for (int i9 = 0; i9 < typeParameters2.length; i9++) {
                        if (typeParameters2[i9].getName().equals(typeVariable.getName())) {
                            return parameterizedType2.getActualTypeArguments()[i9];
                        }
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                    Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                    boolean zM25262e = m25262e(actualTypeArguments, map);
                    if (!zM25262e) {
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
                        zM25262e = m25263h(actualTypeArguments, typeParameters, parameterizedType.getActualTypeArguments());
                    }
                    if (zM25262e) {
                        return C3228n.m6544c(new C7724d(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType()));
                    }
                }
            }
        }
        return type2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7722b c7722b) {
        Method method = c7722b.f23705b;
        if (method != null && this.f23705b != null && method.isBridge() && !this.f23705b.isBridge() && c7722b.f23705b.getName().equals(this.f23705b.getName())) {
            return 1;
        }
        int i9 = this.f23707d;
        int i10 = c7722b.f23707d;
        if (i9 < i10) {
            return -1;
        }
        if (i9 > i10) {
            return 1;
        }
        int iCompareTo = this.f23704a.compareTo(c7722b.f23704a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Class<?> clsM25270i = m25270i();
        Class<?> clsM25270i2 = c7722b.m25270i();
        if (clsM25270i != null && clsM25270i2 != null && clsM25270i != clsM25270i2) {
            if (clsM25270i.isAssignableFrom(clsM25270i2)) {
                return -1;
            }
            if (clsM25270i2.isAssignableFrom(clsM25270i)) {
                return 1;
            }
        }
        Field field = this.f23706c;
        boolean z9 = false;
        boolean z10 = field != null && field.getType() == this.f23708e;
        Field field2 = c7722b.f23706c;
        if (field2 != null && field2.getType() == c7722b.f23708e) {
            z9 = true;
        }
        if (z10 && !z9) {
            return 1;
        }
        if (z9 && !z10) {
            return -1;
        }
        if (c7722b.f23708e.isPrimitive() && !this.f23708e.isPrimitive()) {
            return 1;
        }
        if (this.f23708e.isPrimitive() && !c7722b.f23708e.isPrimitive()) {
            return -1;
        }
        if (c7722b.f23708e.getName().startsWith("java.") && !this.f23708e.getName().startsWith("java.")) {
            return 1;
        }
        if (!this.f23708e.getName().startsWith("java.") || c7722b.f23708e.getName().startsWith("java.")) {
            return this.f23708e.getName().compareTo(c7722b.f23708e.getName());
        }
        return -1;
    }

    /* renamed from: b */
    public char[] m25267b() {
        int length = this.f23704a.length();
        char[] cArr = new char[length + 3];
        String str = this.f23704a;
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = '\"';
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        return cArr;
    }

    /* renamed from: c */
    public Object m25268c(Object obj) throws IllegalAccessException, InvocationTargetException {
        Method method = this.f23705b;
        return method != null ? method.invoke(obj, null) : this.f23706c.get(obj);
    }

    /* renamed from: d */
    public InterfaceC6206b m25269d() {
        InterfaceC6206b interfaceC6206b = this.f23715l;
        return interfaceC6206b != null ? interfaceC6206b : this.f23716m;
    }

    /* renamed from: i */
    public Class<?> m25270i() {
        Method method = this.f23705b;
        if (method != null) {
            return method.getDeclaringClass();
        }
        Field field = this.f23706c;
        if (field != null) {
            return field.getDeclaringClass();
        }
        return null;
    }

    /* renamed from: k */
    public String m25271k() {
        return this.f23723t;
    }

    /* renamed from: n */
    public Member m25272n() {
        Method method = this.f23705b;
        return method != null ? method : this.f23706c;
    }

    /* renamed from: o */
    public final long m25273o(String str, InterfaceC6206b interfaceC6206b) {
        return (interfaceC6206b == null || interfaceC6206b.name().length() == 0) ? C7725e.m25286B(str) : C7725e.m25287C(str);
    }

    /* renamed from: p */
    public void m25274p(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.f23705b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.f23706c.set(obj, obj2);
        }
    }

    /* renamed from: q */
    public void m25275q() throws SecurityException {
        Method method = this.f23705b;
        if (method != null) {
            C7725e.m25310Z(method);
        } else {
            C7725e.m25310Z(this.f23706c);
        }
    }

    public String toString() {
        return this.f23704a;
    }

    /* renamed from: m */
    public static Type m25265m(Class<?> cls, Type type, TypeVariable<?> typeVariable) {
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
                    m25263h(actualTypeArguments2, cls.getTypeParameters(), typeArr);
                    typeArr = actualTypeArguments2;
                }
                cls = cls.getSuperclass();
            }
            actualTypeArguments = typeArr;
        }
        if (actualTypeArguments != null && cls2 != null) {
            TypeVariable<Class<?>>[] typeParameters = cls2.getTypeParameters();
            for (int i9 = 0; i9 < typeParameters.length; i9++) {
                if (typeVariable.equals(typeParameters[i9])) {
                    return actualTypeArguments[i9];
                }
            }
        }
        return null;
    }
}
