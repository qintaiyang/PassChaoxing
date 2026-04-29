package retrofit2;

import com.alibaba.android.arouter.utils.C3209b;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import javax.annotation.Nullable;
import kotlin.h2;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6817j0 {

    /* renamed from: a */
    public static final Type[] f20481a = new Type[0];

    /* renamed from: b */
    public static boolean f20482b = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j0$a */
    public static final class a implements GenericArrayType {

        /* renamed from: a */
        public final Type f20483a;

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C6817j0.m22332d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f20483a;
        }

        public int hashCode() {
            return this.f20483a.hashCode();
        }

        public String toString() {
            return C6817j0.m22349u(this.f20483a) + "[]";
        }

        public a(Type type) {
            this.f20483a = type;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j0$b */
    public static final class b implements ParameterizedType {

        /* renamed from: a */
        @Nullable
        public final Type f20484a;

        /* renamed from: b */
        public final Type f20485b;

        /* renamed from: c */
        public final Type[] f20486c;

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C6817j0.m22332d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f20486c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return this.f20484a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f20485b;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.f20486c) ^ this.f20485b.hashCode();
            Type type = this.f20484a;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f20486c;
            if (typeArr.length == 0) {
                return C6817j0.m22349u(this.f20485b);
            }
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(C6817j0.m22349u(this.f20485b));
            sb.append("<");
            sb.append(C6817j0.m22349u(this.f20486c[0]));
            for (int i9 = 1; i9 < this.f20486c.length; i9++) {
                sb.append(", ");
                sb.append(C6817j0.m22349u(this.f20486c[i9]));
            }
            sb.append(">");
            return sb.toString();
        }

        public b(@Nullable Type type, Type type2, Type... typeArr) {
            boolean z9;
            if (type2 instanceof Class) {
                if (type == null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9 != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                C6817j0.m22330b(type3);
            }
            this.f20484a = type;
            this.f20485b = type2;
            this.f20486c = (Type[]) typeArr.clone();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j0$c */
    public static final class c implements WildcardType {

        /* renamed from: a */
        public final Type f20487a;

        /* renamed from: b */
        @Nullable
        public final Type f20488b;

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C6817j0.m22332d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f20488b;
            return type != null ? new Type[]{type} : C6817j0.f20481a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f20487a};
        }

        public int hashCode() {
            Type type = this.f20488b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f20487a.hashCode() + 31);
        }

        public String toString() {
            if (this.f20488b != null) {
                return "? super " + C6817j0.m22349u(this.f20488b);
            }
            if (this.f20487a == Object.class) {
                return "?";
            }
            return "? extends " + C6817j0.m22349u(this.f20487a);
        }

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length <= 1) {
                if (typeArr.length == 1) {
                    if (typeArr2.length == 1) {
                        typeArr2[0].getClass();
                        C6817j0.m22330b(typeArr2[0]);
                        if (typeArr[0] == Object.class) {
                            this.f20488b = typeArr2[0];
                            this.f20487a = Object.class;
                            return;
                        }
                        throw new IllegalArgumentException();
                    }
                    typeArr[0].getClass();
                    C6817j0.m22330b(typeArr[0]);
                    this.f20488b = null;
                    this.f20487a = typeArr[0];
                    return;
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static boolean m22332d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m22332d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* renamed from: k */
    public static int m22339k(Object[] objArr, Object obj) {
        for (int i9 = 0; i9 < objArr.length; i9++) {
            if (obj.equals(objArr[i9])) {
                return i9;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: l */
    public static boolean m22340l(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static RuntimeException m22342n(Method method, String str, Object... objArr) {
        return m22343o(method, null, str, objArr);
    }

    /* renamed from: a */
    public static ResponseBody m22329a(ResponseBody responseBody) throws IOException {
        okio.l lVar = new okio.l();
        responseBody.source().N(lVar);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), lVar);
    }

    /* renamed from: b */
    public static void m22330b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e */
    public static Type m22333e(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i9 = 0; i9 < length; i9++) {
                Class<?> cls3 = interfaces[i9];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i9];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m22333e(cls.getGenericInterfaces()[i9], interfaces[i9], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m22333e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: h */
    public static Class<?> m22336h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m22336h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m22336h(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* renamed from: j */
    public static boolean m22338j(@Nullable Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m22338j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m22338j(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: m */
    public static boolean m22341m(Type type) {
        return f20482b && type == h2.class;
    }

    /* renamed from: p */
    public static RuntimeException m22344p(Method method, int i9, String str, Object... objArr) {
        return m22342n(method, str + " (" + C6833y.f20574b.mo22219a(method, i9) + ")", objArr);
    }

    /* renamed from: q */
    public static RuntimeException m22345q(Method method, Throwable th, int i9, String str, Object... objArr) {
        return m22343o(method, th, str + " (" + C6833y.f20574b.mo22219a(method, i9) + ")", objArr);
    }

    /* renamed from: r */
    public static Type m22346r(Type type, Class<?> cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM22347s = m22347s(type, cls, typeVariable);
            if (typeM22347s == typeVariable) {
                return typeM22347s;
            }
            type3 = typeM22347s;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM22346r = m22346r(type, cls, componentType);
                return componentType == typeM22346r ? cls2 : new a(typeM22346r);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM22346r2 = m22346r(type, cls, genericComponentType);
            return genericComponentType == typeM22346r2 ? genericArrayType : new a(typeM22346r2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM22346r3 = m22346r(type, cls, ownerType);
            boolean z9 = typeM22346r3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i9 = 0; i9 < length; i9++) {
                Type typeM22346r4 = m22346r(type, cls, actualTypeArguments[i9]);
                if (typeM22346r4 != actualTypeArguments[i9]) {
                    if (!z9) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z9 = true;
                    }
                    actualTypeArguments[i9] = typeM22346r4;
                }
            }
            return z9 ? new b(typeM22346r3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z10 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z10) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM22346r5 = m22346r(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeM22346r5 != lowerBounds[0]) {
                    return new c(new Type[]{Object.class}, new Type[]{typeM22346r5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM22346r6 = m22346r(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeM22346r6 != upperBounds[0]) {
                        return new c(new Type[]{typeM22346r6}, f20481a);
                    }
                }
            }
        }
        return type4;
    }

    /* renamed from: t */
    public static void m22348t(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    /* renamed from: u */
    public static String m22349u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    @Nullable
    /* renamed from: c */
    public static Class<?> m22331c(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: f */
    public static Type m22334f(int i9, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i9];
        if (type instanceof WildcardType) {
            return ((WildcardType) type).getLowerBounds()[0];
        }
        return type;
    }

    /* renamed from: g */
    public static Type m22335g(int i9, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i9 >= 0 && i9 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i9];
            if (type instanceof WildcardType) {
                return ((WildcardType) type).getUpperBounds()[0];
            }
            return type;
        }
        throw new IllegalArgumentException("Index " + i9 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* renamed from: i */
    public static Type m22337i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m22346r(type, cls, m22333e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: o */
    public static RuntimeException m22343o(Method method, @Nullable Throwable th, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + C3209b.f5673h + method.getName(), th);
    }

    /* renamed from: s */
    public static Type m22347s(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM22331c = m22331c(typeVariable);
        if (clsM22331c != null) {
            Type typeM22333e = m22333e(type, cls, clsM22331c);
            if (typeM22333e instanceof ParameterizedType) {
                return ((ParameterizedType) typeM22333e).getActualTypeArguments()[m22339k(clsM22331c.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }
}
