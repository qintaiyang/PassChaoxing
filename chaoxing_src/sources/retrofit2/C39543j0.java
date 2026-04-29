package retrofit2;

import com.alibaba.android.arouter.utils.C3734b;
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
import kotlin.C35487h2;
import okhttp3.HttpUrl;
import okhttp3.ResponseBody;
import okio.C38223l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39543j0 {

    /* renamed from: a */
    public static final Type[] f143467a = new Type[0];

    /* renamed from: b */
    public static boolean f143468b = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j0$a */
    public static final class a implements GenericArrayType {

        /* renamed from: a */
        public final Type f143469a;

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C39543j0.m160462d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f143469a;
        }

        public int hashCode() {
            return this.f143469a.hashCode();
        }

        public String toString() {
            return C39543j0.m160479u(this.f143469a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }

        public a(Type type) {
            this.f143469a = type;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j0$b */
    public static final class b implements ParameterizedType {

        /* renamed from: a */
        @Nullable
        public final Type f143470a;

        /* renamed from: b */
        public final Type f143471b;

        /* renamed from: c */
        public final Type[] f143472c;

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C39543j0.m160462d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f143472c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return this.f143470a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f143471b;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.f143472c) ^ this.f143471b.hashCode();
            Type type = this.f143470a;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f143472c;
            if (typeArr.length == 0) {
                return C39543j0.m160479u(this.f143471b);
            }
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(C39543j0.m160479u(this.f143471b));
            sb2.append("<");
            sb2.append(C39543j0.m160479u(this.f143472c[0]));
            for (int i11 = 1; i11 < this.f143472c.length; i11++) {
                sb2.append(", ");
                sb2.append(C39543j0.m160479u(this.f143472c[i11]));
            }
            sb2.append(">");
            return sb2.toString();
        }

        public b(@Nullable Type type, Type type2, Type... typeArr) {
            boolean z11;
            if (type2 instanceof Class) {
                if (type == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                C39543j0.m160460b(type3);
            }
            this.f143470a = type;
            this.f143471b = type2;
            this.f143472c = (Type[]) typeArr.clone();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j0$c */
    public static final class c implements WildcardType {

        /* renamed from: a */
        public final Type f143473a;

        /* renamed from: b */
        @Nullable
        public final Type f143474b;

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C39543j0.m160462d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f143474b;
            return type != null ? new Type[]{type} : C39543j0.f143467a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f143473a};
        }

        public int hashCode() {
            Type type = this.f143474b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f143473a.hashCode() + 31);
        }

        public String toString() {
            if (this.f143474b != null) {
                return "? super " + C39543j0.m160479u(this.f143474b);
            }
            if (this.f143473a == Object.class) {
                return "?";
            }
            return "? extends " + C39543j0.m160479u(this.f143473a);
        }

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length <= 1) {
                if (typeArr.length == 1) {
                    if (typeArr2.length == 1) {
                        typeArr2[0].getClass();
                        C39543j0.m160460b(typeArr2[0]);
                        if (typeArr[0] == Object.class) {
                            this.f143474b = typeArr2[0];
                            this.f143473a = Object.class;
                            return;
                        }
                        throw new IllegalArgumentException();
                    }
                    typeArr[0].getClass();
                    C39543j0.m160460b(typeArr[0]);
                    this.f143474b = null;
                    this.f143473a = typeArr[0];
                    return;
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static boolean m160462d(Type type, Type type2) {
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
                return m160462d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
    public static int m160469k(Object[] objArr, Object obj) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (obj.equals(objArr[i11])) {
                return i11;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: l */
    public static boolean m160470l(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static RuntimeException m160472n(Method method, String str, Object... objArr) {
        return m160473o(method, null, str, objArr);
    }

    /* renamed from: a */
    public static ResponseBody m160459a(ResponseBody responseBody) throws IOException {
        C38223l c38223l = new C38223l();
        responseBody.source().mo157142N(c38223l);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), c38223l);
    }

    /* renamed from: b */
    public static void m160460b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e */
    public static Type m160463e(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i11 = 0; i11 < length; i11++) {
                Class<?> cls3 = interfaces[i11];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i11];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m160463e(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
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
                    return m160463e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: h */
    public static Class<?> m160466h(Type type) {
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
            return Array.newInstance(m160466h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m160466h(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* renamed from: j */
    public static boolean m160468j(@Nullable Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m160468j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m160468j(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: m */
    public static boolean m160471m(Type type) {
        return f143468b && type == C35487h2.class;
    }

    /* renamed from: p */
    public static RuntimeException m160474p(Method method, int i11, String str, Object... objArr) {
        return m160472n(method, str + " (" + C39559y.f143560b.mo160353a(method, i11) + ")", objArr);
    }

    /* renamed from: q */
    public static RuntimeException m160475q(Method method, Throwable th2, int i11, String str, Object... objArr) {
        return m160473o(method, th2, str + " (" + C39559y.f143560b.mo160353a(method, i11) + ")", objArr);
    }

    /* renamed from: r */
    public static Type m160476r(Type type, Class<?> cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM160477s = m160477s(type, cls, typeVariable);
            if (typeM160477s == typeVariable) {
                return typeM160477s;
            }
            type3 = typeM160477s;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM160476r = m160476r(type, cls, componentType);
                return componentType == typeM160476r ? cls2 : new a(typeM160476r);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM160476r2 = m160476r(type, cls, genericComponentType);
            return genericComponentType == typeM160476r2 ? genericArrayType : new a(typeM160476r2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM160476r3 = m160476r(type, cls, ownerType);
            boolean z11 = typeM160476r3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i11 = 0; i11 < length; i11++) {
                Type typeM160476r4 = m160476r(type, cls, actualTypeArguments[i11]);
                if (typeM160476r4 != actualTypeArguments[i11]) {
                    if (!z11) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z11 = true;
                    }
                    actualTypeArguments[i11] = typeM160476r4;
                }
            }
            return z11 ? new b(typeM160476r3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z12 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z12) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM160476r5 = m160476r(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeM160476r5 != lowerBounds[0]) {
                    return new c(new Type[]{Object.class}, new Type[]{typeM160476r5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM160476r6 = m160476r(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeM160476r6 != upperBounds[0]) {
                        return new c(new Type[]{typeM160476r6}, f143467a);
                    }
                }
            }
        }
        return type4;
    }

    /* renamed from: t */
    public static void m160478t(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    /* renamed from: u */
    public static String m160479u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    @Nullable
    /* renamed from: c */
    public static Class<?> m160461c(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: f */
    public static Type m160464f(int i11, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i11];
        if (type instanceof WildcardType) {
            return ((WildcardType) type).getLowerBounds()[0];
        }
        return type;
    }

    /* renamed from: g */
    public static Type m160465g(int i11, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i11 >= 0 && i11 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i11];
            if (type instanceof WildcardType) {
                return ((WildcardType) type).getUpperBounds()[0];
            }
            return type;
        }
        throw new IllegalArgumentException("Index " + i11 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* renamed from: i */
    public static Type m160467i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m160476r(type, cls, m160463e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: o */
    public static RuntimeException m160473o(Method method, @Nullable Throwable th2, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + C3734b.f7400h + method.getName(), th2);
    }

    /* renamed from: s */
    public static Type m160477s(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM160461c = m160461c(typeVariable);
        if (clsM160461c != null) {
            Type typeM160463e = m160463e(type, cls, clsM160461c);
            if (typeM160463e instanceof ParameterizedType) {
                return ((ParameterizedType) typeM160463e).getActualTypeArguments()[m160469k(clsM160461c.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }
}
