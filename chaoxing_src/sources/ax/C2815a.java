package ax;

import com.google.gson.internal.C$Gson$Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ax.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2815a<T> {

    /* renamed from: a */
    public final Class<? super T> f2782a;

    /* renamed from: b */
    public final Type f2783b;

    /* renamed from: c */
    public final int f2784c;

    public C2815a() {
        Type typeM2970h = m2970h();
        this.f2783b = typeM2970h;
        this.f2782a = (Class<? super T>) C$Gson$Types.m108047k(typeM2970h);
        this.f2784c = typeM2970h.hashCode();
    }

    /* renamed from: m */
    public static boolean m2965m(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> clsM108047k = C$Gson$Types.m108047k(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<?>>[] typeParameters = clsM108047k.getTypeParameters();
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                Type type2 = actualTypeArguments[i11];
                TypeVariable<Class<?>> typeVariable = typeParameters[i11];
                while (type2 instanceof TypeVariable) {
                    type2 = map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (m2967o(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : clsM108047k.getGenericInterfaces()) {
            if (m2965m(type3, parameterizedType, new HashMap(map))) {
                return true;
            }
        }
        return m2965m(clsM108047k.getGenericSuperclass(), parameterizedType, new HashMap(map));
    }

    @Deprecated
    /* renamed from: k */
    public boolean m2973k(Type type) {
        if (type == null) {
            return false;
        }
        if (this.f2783b.equals(type)) {
            return true;
        }
        Type type2 = this.f2783b;
        if (type2 instanceof Class) {
            return this.f2782a.isAssignableFrom(C$Gson$Types.m108047k(type));
        }
        if (type2 instanceof ParameterizedType) {
            return m2965m(type, (ParameterizedType) type2, new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.f2782a.isAssignableFrom(C$Gson$Types.m108047k(type)) && m2964l(type, (GenericArrayType) this.f2783b);
        }
        throw m2959a(type2, Class.class, ParameterizedType.class, GenericArrayType.class);
    }

    /* renamed from: a */
    public static AssertionError m2959a(Type type, Class<?>... clsArr) {
        StringBuilder sb2 = new StringBuilder("Unexpected type. Expected one of: ");
        for (Class<?> cls : clsArr) {
            sb2.append(cls.getName());
            sb2.append(", ");
        }
        sb2.append("but got: ");
        sb2.append(type.getClass().getName());
        sb2.append(", for type token: ");
        sb2.append(type.toString());
        sb2.append('.');
        return new AssertionError(sb2.toString());
    }

    /* renamed from: b */
    public static <T> C2815a<T> m2960b(Class<T> cls) {
        return new C2815a<>(cls);
    }

    /* renamed from: c */
    public static C2815a<?> m2961c(Type type) {
        return new C2815a<>(type);
    }

    /* renamed from: d */
    public static C2815a<?> m2962d(Type type) {
        return new C2815a<>(C$Gson$Types.m108037a(type));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2815a) && C$Gson$Types.m108042f(this.f2783b, ((C2815a) obj).f2783b);
    }

    /* renamed from: f */
    public final Class<? super T> m2968f() {
        return this.f2782a;
    }

    /* renamed from: g */
    public final Type m2969g() {
        return this.f2783b;
    }

    public final int hashCode() {
        return this.f2784c;
    }

    public final String toString() {
        return C$Gson$Types.m108056t(this.f2783b);
    }

    /* renamed from: e */
    public static C2815a<?> m2963e(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        if (type instanceof Class) {
            Class cls = (Class) type;
            TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
            int length = typeParameters.length;
            int length2 = typeArr.length;
            if (length2 == length) {
                for (int i11 = 0; i11 < length; i11++) {
                    Type type2 = typeArr[i11];
                    Class<?> clsM108047k = C$Gson$Types.m108047k(type2);
                    TypeVariable<Class<T>> typeVariable = typeParameters[i11];
                    for (Type type3 : typeVariable.getBounds()) {
                        if (!C$Gson$Types.m108047k(type3).isAssignableFrom(clsM108047k)) {
                            throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                        }
                    }
                }
                return new C2815a<>(C$Gson$Types.m108050n(null, type, typeArr));
            }
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: l */
    public static boolean m2964l(Type type, GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof ParameterizedType) {
            if (type instanceof GenericArrayType) {
                type = ((GenericArrayType) type).getGenericComponentType();
            } else if (type instanceof Class) {
                type = (Class) type;
                while (type.isArray()) {
                    type = type.getComponentType();
                }
            }
            return m2965m(type, (ParameterizedType) genericComponentType, new HashMap());
        }
        return true;
    }

    /* renamed from: n */
    public static boolean m2966n(Type type, Type type2, Map<String, Type> map) {
        if (!type2.equals(type)) {
            if (!(type instanceof TypeVariable) || !type2.equals(map.get(((TypeVariable) type).getName()))) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* renamed from: o */
    public static boolean m2967o(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
            if (!m2966n(actualTypeArguments[i11], actualTypeArguments2[i11], map)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public final Type m2970h() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == C2815a.class) {
                return C$Gson$Types.m108038b(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == C2815a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    @Deprecated
    /* renamed from: i */
    public boolean m2971i(C2815a<?> c2815a) {
        return m2973k(c2815a.m2969g());
    }

    @Deprecated
    /* renamed from: j */
    public boolean m2972j(Class<?> cls) {
        return m2973k(cls);
    }

    public C2815a(Type type) {
        Objects.requireNonNull(type);
        Type typeM108038b = C$Gson$Types.m108038b(type);
        this.f2783b = typeM108038b;
        this.f2782a = (Class<? super T>) C$Gson$Types.m108047k(typeM108038b);
        this.f2784c = typeM108038b.hashCode();
    }
}
