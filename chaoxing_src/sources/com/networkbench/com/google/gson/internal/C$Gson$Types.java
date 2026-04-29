package com.networkbench.com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.$Gson$Types, reason: invalid class name */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C$Gson$Types {

    /* renamed from: a */
    static final Type[] f112595a = new Type[0];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.$Gson$Types$a */
    public static final class C29754a implements Serializable, GenericArrayType {

        /* renamed from: b */
        private static final long f112596b = 0;

        /* renamed from: a */
        private final Type f112597a;

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C$Gson$Types.equals(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f112597a;
        }

        public int hashCode() {
            return this.f112597a.hashCode();
        }

        public String toString() {
            return C$Gson$Types.typeToString(this.f112597a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }

        public C29754a(Type type) {
            this.f112597a = C$Gson$Types.canonicalize(type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.$Gson$Types$b */
    public static final class C29755b implements Serializable, ParameterizedType {

        /* renamed from: d */
        private static final long f112598d = 0;

        /* renamed from: a */
        private final Type f112599a;

        /* renamed from: b */
        private final Type f112600b;

        /* renamed from: c */
        private final Type[] f112601c;

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C$Gson$Types.equals(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f112601c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f112599a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f112600b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f112601c) ^ this.f112600b.hashCode()) ^ C$Gson$Types.hashCodeOrZero(this.f112599a);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((this.f112601c.length + 1) * 30);
            sb2.append(C$Gson$Types.typeToString(this.f112600b));
            if (this.f112601c.length == 0) {
                return sb2.toString();
            }
            sb2.append("<");
            sb2.append(C$Gson$Types.typeToString(this.f112601c[0]));
            for (int i11 = 1; i11 < this.f112601c.length; i11++) {
                sb2.append(", ");
                sb2.append(C$Gson$Types.typeToString(this.f112601c[i11]));
            }
            sb2.append(">");
            return sb2.toString();
        }

        public C29755b(Type type, Type type2, Type... typeArr) {
            Type typeCanonicalize;
            boolean z11;
            int i11 = 0;
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z12 = true;
                if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (type == null && !z11) {
                    z12 = false;
                }
                C$Gson$Preconditions.checkArgument(z12);
            }
            if (type == null) {
                typeCanonicalize = null;
            } else {
                typeCanonicalize = C$Gson$Types.canonicalize(type);
            }
            this.f112599a = typeCanonicalize;
            this.f112600b = C$Gson$Types.canonicalize(type2);
            this.f112601c = (Type[]) typeArr.clone();
            while (true) {
                Type[] typeArr2 = this.f112601c;
                if (i11 < typeArr2.length) {
                    C$Gson$Preconditions.checkNotNull(typeArr2[i11]);
                    C$Gson$Types.checkNotPrimitive(this.f112601c[i11]);
                    Type[] typeArr3 = this.f112601c;
                    typeArr3[i11] = C$Gson$Types.canonicalize(typeArr3[i11]);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.$Gson$Types$c */
    public static final class C29756c implements Serializable, WildcardType {

        /* renamed from: c */
        private static final long f112602c = 0;

        /* renamed from: a */
        private final Type f112603a;

        /* renamed from: b */
        private final Type f112604b;

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C$Gson$Types.equals(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f112604b;
            return type != null ? new Type[]{type} : C$Gson$Types.f112595a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f112603a};
        }

        public int hashCode() {
            Type type = this.f112604b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f112603a.hashCode() + 31);
        }

        public String toString() {
            if (this.f112604b != null) {
                return "? super " + C$Gson$Types.typeToString(this.f112604b);
            }
            if (this.f112603a == Object.class) {
                return "?";
            }
            return "? extends " + C$Gson$Types.typeToString(this.f112603a);
        }

        public C29756c(Type[] typeArr, Type[] typeArr2) {
            boolean z11;
            boolean z12;
            if (typeArr2.length <= 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            C$Gson$Preconditions.checkArgument(z11);
            if (typeArr.length == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            C$Gson$Preconditions.checkArgument(z12);
            if (typeArr2.length == 1) {
                C$Gson$Preconditions.checkNotNull(typeArr2[0]);
                C$Gson$Types.checkNotPrimitive(typeArr2[0]);
                C$Gson$Preconditions.checkArgument(typeArr[0] == Object.class);
                this.f112604b = C$Gson$Types.canonicalize(typeArr2[0]);
                this.f112603a = Object.class;
                return;
            }
            C$Gson$Preconditions.checkNotNull(typeArr[0]);
            C$Gson$Types.checkNotPrimitive(typeArr[0]);
            this.f112604b = null;
            this.f112603a = C$Gson$Types.canonicalize(typeArr[0]);
        }
    }

    public static boolean equals(Type type, Type type2) {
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
            return m120366a(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return equals(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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

    public static Type getFirstTypeArgument(Type type) {
        try {
            if (!(type instanceof ParameterizedType)) {
                return null;
            }
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 0) {
                return null;
            }
            return canonicalize(actualTypeArguments[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int indexOf(Object[] objArr, Object obj) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (obj.equals(objArr[i11])) {
                return i11;
            }
        }
        throw new NoSuchElementException();
    }

    public static GenericArrayType arrayOf(Type type) {
        return new C29754a(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.networkbench.com.google.gson.internal.$Gson$Types$a] */
    public static Type canonicalize(Type type) {
        if (type instanceof Class) {
            Class c29754a = (Class) type;
            if (c29754a.isArray()) {
                c29754a = new C29754a(canonicalize(c29754a.getComponentType()));
            }
            return c29754a;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C29755b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new C29754a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new C29756c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkNotPrimitive(Type type) {
        C$Gson$Preconditions.checkArgument(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static Type getArrayComponentType(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static Type getCollectionElementType(Type type, Class<?> cls) {
        Type typeM120367b = m120367b(type, cls, Collection.class);
        if (typeM120367b instanceof WildcardType) {
            typeM120367b = ((WildcardType) typeM120367b).getUpperBounds()[0];
        }
        return typeM120367b instanceof ParameterizedType ? ((ParameterizedType) typeM120367b).getActualTypeArguments()[0] : Object.class;
    }

    public static Type[] getMapKeyAndValueTypes(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM120367b = m120367b(type, cls, Map.class);
        return typeM120367b instanceof ParameterizedType ? ((ParameterizedType) typeM120367b).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    public static Class<?> getRawType(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            C$Gson$Preconditions.checkArgument(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return getRawType(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int hashCodeOrZero(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type type, Type type2, Type... typeArr) {
        return new C29755b(type, type2, typeArr);
    }

    public static Type resolve(Type type, Class<?> cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM120364a = m120364a(type, cls, (TypeVariable<?>) typeVariable);
            if (typeM120364a == typeVariable) {
                return typeM120364a;
            }
            type3 = typeM120364a;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeResolve = resolve(type, cls, componentType);
                return componentType == typeResolve ? cls2 : arrayOf(typeResolve);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeResolve2 = resolve(type, cls, genericComponentType);
            return genericComponentType == typeResolve2 ? genericArrayType : arrayOf(typeResolve2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeResolve3 = resolve(type, cls, ownerType);
            boolean z11 = typeResolve3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i11 = 0; i11 < length; i11++) {
                Type typeResolve4 = resolve(type, cls, actualTypeArguments[i11]);
                if (typeResolve4 != actualTypeArguments[i11]) {
                    if (!z11) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z11 = true;
                    }
                    actualTypeArguments[i11] = typeResolve4;
                }
            }
            return z11 ? newParameterizedTypeWithOwner(typeResolve3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z12 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z12) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeResolve5 = resolve(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeResolve5 != lowerBounds[0]) {
                    return supertypeOf(typeResolve5);
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeResolve6 = resolve(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeResolve6 != upperBounds[0]) {
                        return subtypeOf(typeResolve6);
                    }
                }
            }
        }
        return type4;
    }

    public static WildcardType subtypeOf(Type type) {
        return new C29756c(new Type[]{type}, f112595a);
    }

    public static WildcardType supertypeOf(Type type) {
        return new C29756c(new Type[]{Object.class}, new Type[]{type});
    }

    public static String typeToString(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    private C$Gson$Types() {
    }

    /* renamed from: a */
    public static boolean m120366a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public static Type m120367b(Type type, Class<?> cls, Class<?> cls2) {
        C$Gson$Preconditions.checkArgument(cls2.isAssignableFrom(cls));
        return resolve(type, cls, m120363a(type, cls, cls2));
    }

    private static Class<?> declaringClassOf(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: a */
    public static Type m120363a(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m120363a(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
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
                    return m120363a(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: a */
    public static Type m120364a(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsDeclaringClassOf = declaringClassOf(typeVariable);
        if (clsDeclaringClassOf != null) {
            Type typeM120363a = m120363a(type, cls, clsDeclaringClassOf);
            if (typeM120363a instanceof ParameterizedType) {
                return ((ParameterizedType) typeM120363a).getActualTypeArguments()[indexOf(clsDeclaringClassOf.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }
}
