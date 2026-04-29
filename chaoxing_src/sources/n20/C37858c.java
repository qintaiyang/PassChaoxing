package n20;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.C30170x;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import com.squareup.moshi.InterfaceC30156j;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n20.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C37858c {

    /* renamed from: a */
    public static final Set<Annotation> f139795a = Collections.EMPTY_SET;

    /* renamed from: b */
    public static final Type[] f139796b = new Type[0];

    /* renamed from: c */
    @Nullable
    public static final Class<?> f139797c;

    /* renamed from: d */
    @Nullable
    public static final Class<? extends Annotation> f139798d;

    /* renamed from: e */
    public static final Map<Class<?>, Class<?>> f139799e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n20.c$a */
    public static final class a implements GenericArrayType {

        /* renamed from: a */
        public final Type f139800a;

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C30170x.m122168e(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f139800a;
        }

        public int hashCode() {
            return this.f139800a.hashCode();
        }

        public String toString() {
            return C37858c.m155812z(this.f139800a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }

        public a(Type type) {
            this.f139800a = C37858c.m155788b(type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n20.c$b */
    public static final class b implements ParameterizedType {

        /* renamed from: a */
        @Nullable
        public final Type f139801a;

        /* renamed from: b */
        public final Type f139802b;

        /* renamed from: c */
        public final Type[] f139803c;

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C30170x.m122168e(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f139803c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        @Nullable
        public Type getOwnerType() {
            return this.f139801a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f139802b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f139803c) ^ this.f139802b.hashCode()) ^ C37858c.m155795i(this.f139801a);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((this.f139803c.length + 1) * 30);
            sb2.append(C37858c.m155812z(this.f139802b));
            if (this.f139803c.length == 0) {
                return sb2.toString();
            }
            sb2.append("<");
            sb2.append(C37858c.m155812z(this.f139803c[0]));
            for (int i11 = 1; i11 < this.f139803c.length; i11++) {
                sb2.append(", ");
                sb2.append(C37858c.m155812z(this.f139803c[i11]));
            }
            sb2.append(">");
            return sb2.toString();
        }

        public b(@Nullable Type type, Type type2, Type... typeArr) {
            Type typeM155788b;
            if (type2 instanceof Class) {
                Class<?> enclosingClass = ((Class) type2).getEnclosingClass();
                if (type != null) {
                    if (enclosingClass == null || C30170x.m122173j(type) != enclosingClass) {
                        throw new IllegalArgumentException("unexpected owner type for " + type2 + ": " + type);
                    }
                } else if (enclosingClass != null) {
                    throw new IllegalArgumentException("unexpected owner type for " + type2 + ": null");
                }
            }
            if (type == null) {
                typeM155788b = null;
            } else {
                typeM155788b = C37858c.m155788b(type);
            }
            this.f139801a = typeM155788b;
            this.f139802b = C37858c.m155788b(type2);
            this.f139803c = (Type[]) typeArr.clone();
            int i11 = 0;
            while (true) {
                Type[] typeArr2 = this.f139803c;
                if (i11 < typeArr2.length) {
                    typeArr2[i11].getClass();
                    C37858c.m155789c(this.f139803c[i11]);
                    Type[] typeArr3 = this.f139803c;
                    typeArr3[i11] = C37858c.m155788b(typeArr3[i11]);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n20.c$c */
    public static final class c implements WildcardType {

        /* renamed from: a */
        public final Type f139804a;

        /* renamed from: b */
        @Nullable
        public final Type f139805b;

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C30170x.m122168e(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f139805b;
            return type != null ? new Type[]{type} : C37858c.f139796b;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f139804a};
        }

        public int hashCode() {
            Type type = this.f139805b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f139804a.hashCode() + 31);
        }

        public String toString() {
            if (this.f139805b != null) {
                return "? super " + C37858c.m155812z(this.f139805b);
            }
            if (this.f139804a == Object.class) {
                return "?";
            }
            return "? extends " + C37858c.m155812z(this.f139804a);
        }

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length <= 1) {
                if (typeArr.length == 1) {
                    if (typeArr2.length == 1) {
                        typeArr2[0].getClass();
                        C37858c.m155789c(typeArr2[0]);
                        if (typeArr[0] == Object.class) {
                            this.f139805b = C37858c.m155788b(typeArr2[0]);
                            this.f139804a = Object.class;
                            return;
                        }
                        throw new IllegalArgumentException();
                    }
                    typeArr[0].getClass();
                    C37858c.m155789c(typeArr[0]);
                    this.f139805b = null;
                    this.f139804a = C37858c.m155788b(typeArr[0]);
                    return;
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: h */
    public static boolean m155794h(Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().getSimpleName().equals("Nullable")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static int m155796j(Object[] objArr, Object obj) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (obj.equals(objArr[i11])) {
                return i11;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: o */
    public static Set<? extends Annotation> m155801o(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(InterfaceC30156j.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : f139795a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class cls;
        try {
            cls = Class.forName(getKotlinMetadataClassName());
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        f139798d = cls;
        f139797c = DefaultConstructorMarker.class;
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        linkedHashMap.put(Boolean.TYPE, Boolean.class);
        linkedHashMap.put(Byte.TYPE, Byte.class);
        linkedHashMap.put(Character.TYPE, Character.class);
        linkedHashMap.put(Double.TYPE, Double.class);
        linkedHashMap.put(Float.TYPE, Float.class);
        linkedHashMap.put(Integer.TYPE, Integer.class);
        linkedHashMap.put(Long.TYPE, Long.class);
        linkedHashMap.put(Short.TYPE, Short.class);
        linkedHashMap.put(Void.TYPE, Void.class);
        f139799e = Collections.unmodifiableMap(linkedHashMap);
    }

    /* renamed from: a */
    public static <T> Class<T> m155787a(Class<T> cls) {
        Class<T> cls2 = (Class) f139799e.get(cls);
        return cls2 == null ? cls : cls2;
    }

    /* renamed from: b */
    public static Type m155788b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(m155788b(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            if (type instanceof b) {
                return type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return type instanceof a ? type : new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType) || (type instanceof c)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* renamed from: c */
    public static void m155789c(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException("Unexpected primitive " + type + ". Use the boxed type.");
        }
    }

    @Nullable
    /* renamed from: f */
    public static AbstractC30154h<?> m155792f(C30166t c30166t, Type type, Class<?> cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Constructor<?> declaredConstructor;
        Object[] objArr;
        InterfaceC30155i interfaceC30155i = (InterfaceC30155i) cls.getAnnotation(InterfaceC30155i.class);
        Class<?> cls2 = null;
        if (interfaceC30155i == null || !interfaceC30155i.generateAdapter()) {
            return null;
        }
        try {
            try {
                Class<?> cls3 = Class.forName(C30170x.m122170g(cls.getName()), true, cls.getClassLoader());
                try {
                    if (type instanceof ParameterizedType) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        try {
                            declaredConstructor = cls3.getDeclaredConstructor(C30166t.class, Type[].class);
                            objArr = new Object[]{c30166t, actualTypeArguments};
                        } catch (NoSuchMethodException unused) {
                            declaredConstructor = cls3.getDeclaredConstructor(Type[].class);
                            objArr = new Object[]{actualTypeArguments};
                        }
                    } else {
                        try {
                            declaredConstructor = cls3.getDeclaredConstructor(C30166t.class);
                            objArr = new Object[]{c30166t};
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = cls3.getDeclaredConstructor(null);
                            objArr = new Object[0];
                        }
                    }
                    declaredConstructor.setAccessible(true);
                    return ((AbstractC30154h) declaredConstructor.newInstance(objArr)).m122044j();
                } catch (NoSuchMethodException e11) {
                    e = e11;
                    cls2 = cls3;
                    if ((type instanceof ParameterizedType) || cls2.getTypeParameters().length == 0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type, e);
                    }
                    throw new RuntimeException("Failed to find the generated JsonAdapter constructor for '" + type + "'. Suspiciously, the type was not parameterized but the target class '" + cls2.getCanonicalName() + "' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", e);
                }
            } catch (NoSuchMethodException e12) {
                e = e12;
            }
        } catch (ClassNotFoundException e13) {
            throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type, e13);
        } catch (IllegalAccessException e14) {
            throw new RuntimeException("Failed to access the generated JsonAdapter for " + type, e14);
        } catch (InstantiationException e15) {
            throw new RuntimeException("Failed to instantiate the generated JsonAdapter for " + type, e15);
        } catch (InvocationTargetException e16) {
            throw m155810x(e16);
        }
    }

    /* renamed from: g */
    public static Type m155793g(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m155793g(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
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
                    return m155793g(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    private static String getKotlinMetadataClassName() {
        return "kotlin.Metadata";
    }

    /* renamed from: i */
    public static int m155795i(@Nullable Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: l */
    public static boolean m155798l(Class<?> cls) {
        Class<? extends Annotation> cls2 = f139798d;
        return cls2 != null && cls.isAnnotationPresent(cls2);
    }

    /* renamed from: p */
    public static String m155802p(String str, @Nullable InterfaceC30153g interfaceC30153g) {
        if (interfaceC30153g != null) {
            String strName = interfaceC30153g.name();
            if (!InterfaceC30153g.f114645I.equals(strName)) {
                return strName;
            }
        }
        return str;
    }

    /* renamed from: q */
    public static String m155803q(String str, AnnotatedElement annotatedElement) {
        return m155802p(str, (InterfaceC30153g) annotatedElement.getAnnotation(InterfaceC30153g.class));
    }

    /* renamed from: r */
    public static <T> Constructor<T> m155804r(Class<T> cls) throws SecurityException {
        if (f139797c == null) {
            throw new IllegalStateException("DefaultConstructorMarker not on classpath. Make sure the Kotlin stdlib is on the classpath.");
        }
        Constructor<T> constructorM155791e = m155791e(cls);
        constructorM155791e.setAccessible(true);
        return constructorM155791e;
    }

    /* renamed from: t */
    public static Type m155806t(Type type) {
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        if (wildcardType.getLowerBounds().length != 0) {
            return type;
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length == 1) {
            return upperBounds[0];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: u */
    public static Type m155807u(Type type, Class<?> cls, Type type2) {
        return m155808v(type, cls, type2, new LinkedHashSet());
    }

    /* renamed from: v */
    public static Type m155808v(Type type, Class<?> cls, Type type2, Collection<TypeVariable<?>> collection) {
        while (type2 instanceof TypeVariable) {
            TypeVariable<?> typeVariable = (TypeVariable) type2;
            if (collection.contains(typeVariable)) {
                return type2;
            }
            collection.add(typeVariable);
            type2 = m155809w(type, cls, typeVariable);
            if (type2 == typeVariable) {
                return type2;
            }
        }
        if (type2 instanceof Class) {
            Class cls2 = (Class) type2;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM155808v = m155808v(type, cls, componentType, collection);
                return componentType == typeM155808v ? cls2 : C30170x.m122165b(typeM155808v);
            }
        }
        if (type2 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM155808v2 = m155808v(type, cls, genericComponentType, collection);
            return genericComponentType == typeM155808v2 ? genericArrayType : C30170x.m122165b(typeM155808v2);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM155808v3 = m155808v(type, cls, ownerType, collection);
            boolean z11 = typeM155808v3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i11 = 0; i11 < length; i11++) {
                Type typeM155808v4 = m155808v(type, cls, actualTypeArguments[i11], collection);
                if (typeM155808v4 != actualTypeArguments[i11]) {
                    if (!z11) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z11 = true;
                    }
                    actualTypeArguments[i11] = typeM155808v4;
                }
            }
            return z11 ? new b(typeM155808v3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z12 = type2 instanceof WildcardType;
        Type type3 = type2;
        if (z12) {
            WildcardType wildcardType = (WildcardType) type2;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM155808v5 = m155808v(type, cls, lowerBounds[0], collection);
                type3 = wildcardType;
                if (typeM155808v5 != lowerBounds[0]) {
                    return C30170x.m122180q(typeM155808v5);
                }
            } else {
                type3 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM155808v6 = m155808v(type, cls, upperBounds[0], collection);
                    type3 = wildcardType;
                    if (typeM155808v6 != upperBounds[0]) {
                        return C30170x.m122179p(typeM155808v6);
                    }
                }
            }
        }
        return type3;
    }

    /* renamed from: y */
    public static String m155811y(Type type, Set<? extends Annotation> set) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(type);
        if (set.isEmpty()) {
            str = " (with no annotations)";
        } else {
            str = " annotated " + set;
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: z */
    public static String m155812z(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* renamed from: A */
    public static boolean m155785A(Type type, Type type2) {
        return C30170x.m122168e(type, type2);
    }

    /* renamed from: B */
    public static JsonDataException m155786B(String str, String str2, JsonReader jsonReader) {
        String str3;
        String path = jsonReader.getPath();
        if (str2.equals(str)) {
            str3 = String.format("Non-null value '%s' was null at %s", str, path);
        } else {
            str3 = String.format("Non-null value '%s' (JSON name '%s') was null at %s", str, str2, path);
        }
        return new JsonDataException(str3);
    }

    @Nullable
    /* renamed from: d */
    public static Class<?> m155790d(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: e */
    public static <T> Constructor<T> m155791e(Class<T> cls) throws SecurityException {
        for (Object obj : cls.getDeclaredConstructors()) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length != 0 && parameterTypes[parameterTypes.length - 1].equals(f139797c)) {
                return constructor;
            }
        }
        throw new IllegalStateException("No defaults constructor found for " + cls);
    }

    /* renamed from: k */
    public static boolean m155797k(Set<? extends Annotation> set, Class<? extends Annotation> cls) {
        if (set.isEmpty()) {
            return false;
        }
        Iterator<? extends Annotation> it = set.iterator();
        while (it.hasNext()) {
            if (it.next().annotationType() == cls) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m155799m(Class<?> cls) {
        String name = cls.getName();
        if (!name.startsWith("android.") && !name.startsWith("androidx.") && !name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("kotlin.") && !name.startsWith("kotlinx.") && !name.startsWith("scala.")) {
            return false;
        }
        return true;
    }

    /* renamed from: n */
    public static Set<? extends Annotation> m155800n(AnnotatedElement annotatedElement) {
        return m155801o(annotatedElement.getAnnotations());
    }

    /* renamed from: s */
    public static JsonDataException m155805s(String str, String str2, JsonReader jsonReader) {
        String str3;
        String path = jsonReader.getPath();
        if (str2.equals(str)) {
            str3 = String.format("Required value '%s' missing at %s", str, path);
        } else {
            str3 = String.format("Required value '%s' (JSON name '%s') missing at %s", str, str2, path);
        }
        return new JsonDataException(str3);
    }

    /* renamed from: w */
    public static Type m155809w(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM155790d = m155790d(typeVariable);
        if (clsM155790d != null) {
            Type typeM155793g = m155793g(type, cls, clsM155790d);
            if (typeM155793g instanceof ParameterizedType) {
                return ((ParameterizedType) typeM155793g).getActualTypeArguments()[m155796j(clsM155790d.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* renamed from: x */
    public static RuntimeException m155810x(InvocationTargetException invocationTargetException) {
        Throwable targetException = invocationTargetException.getTargetException();
        if (!(targetException instanceof RuntimeException)) {
            if (targetException instanceof Error) {
                throw ((Error) targetException);
            }
            throw new RuntimeException(targetException);
        }
        throw ((RuntimeException) targetException);
    }
}
