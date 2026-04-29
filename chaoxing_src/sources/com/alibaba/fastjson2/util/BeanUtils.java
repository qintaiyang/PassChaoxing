package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.AbstractC4285v2;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.C3889m;
import com.alibaba.fastjson2.C3893n;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.chaoxing.mobile.group.dao.C14156r;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.KParameter;
import okhttp3.HttpUrl;
import p1106y0.InterfaceC41505d;
import p1106y0.InterfaceC41506e;
import p1141z0.C41819a;
import p1141z0.C41821c;
import p642i1.InterfaceC33752a;
import p996uq.C40559g;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BeanUtils {

    /* renamed from: a */
    public static final Type[] f8792a = new Type[0];

    /* renamed from: b */
    public static ConcurrentMap<Class, Field[]> f8793b = new ConcurrentHashMap();

    /* renamed from: c */
    public static ConcurrentMap<Class, Map<String, Field>> f8794c = new ConcurrentHashMap();

    /* renamed from: d */
    public static ConcurrentMap<Class, Field[]> f8795d = new ConcurrentHashMap();

    /* renamed from: e */
    public static ConcurrentMap<Class, Method[]> f8796e = new ConcurrentHashMap();

    /* renamed from: f */
    public static ConcurrentMap<Class, Constructor[]> f8797f = new ConcurrentHashMap();

    /* renamed from: g */
    public static volatile Class f8798g;

    /* renamed from: h */
    public static volatile Method f8799h;

    /* renamed from: i */
    public static volatile Method f8800i;

    /* renamed from: j */
    public static volatile boolean f8801j;

    /* renamed from: k */
    public static volatile Constructor<?> f8802k;

    /* renamed from: l */
    public static volatile Method f8803l;

    /* renamed from: m */
    public static volatile Method f8804m;

    /* renamed from: n */
    public static volatile Method f8805n;

    /* renamed from: o */
    public static volatile boolean f8806o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && BeanUtils.m11098u(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return BeanUtils.m11083h0(this.componentType) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }

        public GenericArrayTypeImpl(Type type) {
            this.componentType = BeanUtils.m11084i(type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && BeanUtils.m11098u(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ BeanUtils.m11053L(this.ownerType);
        }

        public String toString() {
            int length = this.typeArguments.length;
            if (length == 0) {
                return BeanUtils.m11083h0(this.rawType);
            }
            StringBuilder sb2 = new StringBuilder((length + 1) * 30);
            sb2.append(BeanUtils.m11083h0(this.rawType));
            sb2.append("<");
            sb2.append(BeanUtils.m11083h0(this.typeArguments[0]));
            for (int i11 = 1; i11 < length; i11++) {
                sb2.append(", ");
                sb2.append(BeanUtils.m11083h0(this.typeArguments[i11]));
            }
            sb2.append(">");
            return sb2.toString();
        }

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            Type typeM11084i;
            boolean z11;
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
                BeanUtils.m11086j(z12);
            }
            if (type == null) {
                typeM11084i = null;
            } else {
                typeM11084i = BeanUtils.m11084i(type);
            }
            this.ownerType = typeM11084i;
            this.rawType = BeanUtils.m11084i(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.typeArguments = typeArr2;
            int length = typeArr2.length;
            for (int i11 = 0; i11 < length; i11++) {
                BeanUtils.m11088k(this.typeArguments[i11]);
                BeanUtils.m11089l(this.typeArguments[i11]);
                Type[] typeArr3 = this.typeArguments;
                typeArr3[i11] = BeanUtils.m11084i(typeArr3[i11]);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && BeanUtils.m11098u(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.lowerBound;
            return type != null ? new Type[]{type} : BeanUtils.f8792a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        public int hashCode() {
            Type type = this.lowerBound;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
        }

        public String toString() {
            if (this.lowerBound != null) {
                return "? super " + BeanUtils.m11083h0(this.lowerBound);
            }
            if (this.upperBound == Object.class) {
                return "?";
            }
            return "? extends " + BeanUtils.m11083h0(this.upperBound);
        }

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            boolean z11;
            boolean z12;
            if (typeArr2.length <= 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            BeanUtils.m11086j(z11);
            if (typeArr.length == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            BeanUtils.m11086j(z12);
            if (typeArr2.length == 1) {
                BeanUtils.m11088k(typeArr2[0]);
                BeanUtils.m11089l(typeArr2[0]);
                BeanUtils.m11086j(typeArr[0] == Object.class);
                this.lowerBound = BeanUtils.m11084i(typeArr2[0]);
                this.upperBound = Object.class;
                return;
            }
            BeanUtils.m11088k(typeArr[0]);
            BeanUtils.m11089l(typeArr[0]);
            this.lowerBound = null;
            this.upperBound = BeanUtils.m11084i(typeArr[0]);
        }
    }

    /* renamed from: A */
    public static Member m11042A(Class cls, InterfaceC33752a interfaceC33752a) throws SecurityException {
        if (cls == null) {
            return null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (final Method method : methods) {
            if (method.getReturnType() != Void.class && C3889m.m10632a(method) == 0) {
                if (m11055N(C4238c.m11113f(method))) {
                    return method;
                }
                final AtomicReference atomicReference = new AtomicReference();
                for (Class<?> cls2 : interfaces) {
                    m11052K(cls2, new Consumer() { // from class: com.alibaba.fastjson2.util.i
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            BeanUtils.m11068a(method, atomicReference, (Method) obj);
                        }
                    });
                    Class clsMo10660a = interfaceC33752a != null ? interfaceC33752a.mo10660a(cls2) : C3885l.m10615s().mo10660a(cls2);
                    if (clsMo10660a != null) {
                        m11052K(clsMo10660a, new Consumer() { // from class: com.alibaba.fastjson2.util.j
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                BeanUtils.m11070b(method, atomicReference, (Method) obj);
                            }
                        });
                    }
                }
                Member member = (Member) atomicReference.get();
                if (member != null) {
                    return member;
                }
            }
        }
        Field[] fields = f8793b.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            f8793b.putIfAbsent(cls, fields);
        }
        for (Field field : fields) {
            if (m11055N(C4238c.m11113f(field))) {
                return field;
            }
        }
        return null;
    }

    /* renamed from: M */
    public static int m11054M(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (obj.equals(objArr[i11])) {
                return i11;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: N */
    public static boolean m11055N(Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            String name = annotation.annotationType().getName();
            if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                return C3885l.m10617u();
            }
            if (name.equals("m0.b") || name.equals("y0.d")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O */
    public static boolean m11056O(Class cls, Class cls2) throws SecurityException {
        Class<?> enclosingClass;
        if (cls2 == null || cls2.isPrimitive() || cls2 == String.class || cls2 == List.class || (enclosingClass = cls2.getEnclosingClass()) == null) {
            return false;
        }
        if (cls != null && !cls.equals(enclosingClass)) {
            return false;
        }
        Constructor[] declaredConstructors = f8797f.get(cls2);
        if (declaredConstructors == null) {
            declaredConstructors = cls2.getDeclaredConstructors();
            f8797f.putIfAbsent(cls2, declaredConstructors);
        }
        if (declaredConstructors.length == 0) {
            return false;
        }
        Constructor<?> constructor = declaredConstructors[0];
        if (constructor.getParameterCount() == 0) {
            return false;
        }
        return enclosingClass.equals(constructor.getParameterTypes()[0]);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: T */
    public static void m11061T(C41819a c41819a, Annotation annotation, Method method) {
        try {
            Object objInvoke = method.invoke(annotation, null);
            String name = method.getName();
            int i11 = 0;
            switch (name.hashCode()) {
                case -1315832283:
                    if (name.equals("serializeEnumAsJavaBean") && ((Boolean) objInvoke).booleanValue()) {
                        c41819a.f151762n = true;
                        return;
                    }
                    return;
                case -1210506547:
                    if (!name.equals("alphabetic") || ((Boolean) objInvoke).booleanValue()) {
                        return;
                    }
                    c41819a.f151746A = false;
                    return;
                case -1052827512:
                    if (name.equals("naming")) {
                        c41819a.f151763o = ((Enum) objInvoke).name();
                        return;
                    }
                    return;
                case -1008770331:
                    if (name.equals(C14156r.a.f48603d)) {
                        String[] strArr = (String[]) objInvoke;
                        if (strArr.length != 0) {
                            c41819a.f151765q = strArr;
                            return;
                        }
                        return;
                    }
                    return;
                case -940893828:
                    if (!name.equals("serialzeFeatures")) {
                        return;
                    }
                    break;
                case -853109563:
                    if (name.equals("typeKey")) {
                        String str = (String) objInvoke;
                        if (str.isEmpty()) {
                            return;
                        }
                        c41819a.f151749a = str;
                        return;
                    }
                    return;
                case -676507419:
                    if (name.equals("typeName")) {
                        String str2 = (String) objInvoke;
                        if (str2.isEmpty()) {
                            return;
                        }
                        c41819a.f151750b = str2;
                        return;
                    }
                    return;
                case 90259659:
                    if (name.equals("includes")) {
                        String[] strArr2 = (String[]) objInvoke;
                        if (strArr2.length != 0) {
                            c41819a.f151766r = strArr2;
                            return;
                        }
                        return;
                    }
                    return;
                case 1752415457:
                    if (name.equals("ignores")) {
                        String[] strArr3 = (String[]) objInvoke;
                        if (strArr3.length != 0) {
                            if (c41819a.f151764p == null) {
                                c41819a.f151764p = strArr3;
                                return;
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            for (String str3 : c41819a.f151764p) {
                                linkedHashSet.add(str3);
                            }
                            int length = strArr3.length;
                            while (i11 < length) {
                                linkedHashSet.add(strArr3[i11]);
                                i11++;
                            }
                            c41819a.f151764p = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                            return;
                        }
                        return;
                    }
                    return;
                case 1869860669:
                    if (name.equals("serializeFeatures")) {
                        break;
                    } else {
                        return;
                    }
                case 1970571962:
                    if (name.equals("seeAlso")) {
                        Class[] clsArr = (Class[]) objInvoke;
                        if (clsArr.length != 0) {
                            c41819a.f151754f = clsArr;
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
            Enum[] enumArr = (Enum[]) objInvoke;
            int length2 = enumArr.length;
            while (i11 < length2) {
                String strName = enumArr[i11].name();
                switch (strName.hashCode()) {
                    case -1937516631:
                        if (strName.equals("WriteNullNumberAsZero")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteNullNumberAsZero.mask;
                            break;
                        } else {
                            break;
                        }
                    case -1779797023:
                        if (strName.equals("IgnoreErrorGetter")) {
                            c41819a.f151761m |= JSONWriter.Feature.IgnoreErrorGetter.mask;
                            break;
                        } else {
                            break;
                        }
                    case -335314544:
                        if (strName.equals("WriteEnumUsingToString")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteEnumUsingToString.mask;
                            break;
                        } else {
                            break;
                        }
                    case -211922948:
                        if (strName.equals("BrowserCompatible")) {
                            c41819a.f151761m |= JSONWriter.Feature.BrowserCompatible.mask;
                            break;
                        } else {
                            break;
                        }
                    case -102443356:
                        if (strName.equals("WriteNullStringAsEmpty")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteNullStringAsEmpty.mask;
                            break;
                        } else {
                            break;
                        }
                    case -62964779:
                        if (strName.equals("NotWriteRootClassName")) {
                            c41819a.f151761m |= JSONWriter.Feature.NotWriteRootClassName.mask;
                            break;
                        } else {
                            break;
                        }
                    case 1009181687:
                        if (strName.equals("WriteNullListAsEmpty")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteNullListAsEmpty.mask;
                            break;
                        } else {
                            break;
                        }
                    case 1519175029:
                        if (strName.equals("WriteNonStringValueAsString")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteNonStringValueAsString.mask;
                            break;
                        } else {
                            break;
                        }
                    case 1808123471:
                        if (strName.equals("WriteNullBooleanAsFalse")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteNullBooleanAsFalse.mask;
                            break;
                        } else {
                            break;
                        }
                    case 1879776036:
                        if (strName.equals("WriteClassName")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteClassName.mask;
                            break;
                        } else {
                            break;
                        }
                    case 2049970061:
                        if (strName.equals("WriteMapNullValue")) {
                            c41819a.f151761m |= JSONWriter.Feature.WriteNulls.mask;
                            break;
                        } else {
                            break;
                        }
                }
                i11++;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: U */
    public static void m11062U(final C41821c c41821c, final Annotation annotation) throws SecurityException {
        c41821c.f151799f = true;
        m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.util.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                BeanUtils.m11072c(annotation, c41821c, (Method) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type m11064W(Type type, Class<?> cls, Type type2, Map<TypeVariable<?>, Type> map) {
        Type typeM11059R;
        TypeVariable typeVariable = null;
        while (true) {
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = type2;
                Type type3 = (Type) map.get(typeVariable2);
                Class cls2 = Void.TYPE;
                if (type3 != null) {
                    return type3 == cls2 ? type2 : type3;
                }
                map.put(typeVariable2, cls2);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                type2 = m11065X(type, cls, typeVariable2);
                if (type2 == typeVariable2) {
                    break;
                }
            } else if (type2 instanceof Class) {
                Class cls3 = type2;
                if (cls3.isArray()) {
                    Class<?> componentType = cls3.getComponentType();
                    Type typeM11064W = m11064W(type, cls, componentType, map);
                    if (m11097t(componentType, typeM11064W)) {
                        type2 = cls3;
                    } else {
                        typeM11059R = m11080g(typeM11064W);
                        type2 = typeM11059R;
                    }
                } else if (type2 instanceof GenericArrayType) {
                    type2 = (GenericArrayType) type2;
                    Type genericComponentType = type2.getGenericComponentType();
                    Type typeM11064W2 = m11064W(type, cls, genericComponentType, map);
                    if (!m11097t(genericComponentType, typeM11064W2)) {
                        typeM11059R = m11080g(typeM11064W2);
                        type2 = typeM11059R;
                    }
                } else {
                    if (type2 instanceof ParameterizedType) {
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type typeM11064W3 = m11064W(type, cls, ownerType, map);
                        boolean z11 = !m11097t(typeM11064W3, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        int length = actualTypeArguments.length;
                        for (int i11 = 0; i11 < length; i11++) {
                            Type typeM11064W4 = m11064W(type, cls, actualTypeArguments[i11], map);
                            if (!m11097t(typeM11064W4, actualTypeArguments[i11])) {
                                if (!z11) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z11 = true;
                                }
                                actualTypeArguments[i11] = typeM11064W4;
                            }
                        }
                        if (z11) {
                            typeM11059R = m11059R(typeM11064W3, type2.getRawType(), actualTypeArguments);
                            type2 = typeM11059R;
                        }
                    } else if (type2 instanceof WildcardType) {
                        WildcardType wildcardType = type2;
                        Type[] lowerBounds = wildcardType.getLowerBounds();
                        Type[] upperBounds = wildcardType.getUpperBounds();
                        if (lowerBounds.length == 1) {
                            Type typeM11064W5 = m11064W(type, cls, lowerBounds[0], map);
                            if (typeM11064W5 != lowerBounds[0]) {
                                type2 = m11081g0(typeM11064W5);
                            }
                        } else if (upperBounds.length == 1) {
                            Type typeM11064W6 = m11064W(type, cls, upperBounds[0], map);
                            if (typeM11064W6 != upperBounds[0]) {
                                type2 = m11079f0(typeM11064W6);
                            }
                        }
                    }
                }
            }
        }
        if (typeVariable != null) {
            map.put(typeVariable, type2);
        }
        return type2;
    }

    /* renamed from: u */
    public static boolean m11098u(Type type, Type type2) {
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
            return m11097t(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m11098u(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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

    /* renamed from: C */
    public static Type m11044C(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m11044C(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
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
                    return m11044C(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11045D(Class<?> cls, C41819a c41819a) throws SecurityException {
        Constructor[] declaredConstructors = f8797f.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            f8797f.putIfAbsent(cls, declaredConstructors);
        }
        String[] strArr = c41819a.f151759k;
        Constructor<?> constructor = null;
        for (Constructor<?> constructor2 : declaredConstructors) {
            int parameterCount = constructor2.getParameterCount();
            if (strArr == null || parameterCount == strArr.length) {
                if (parameterCount > 2) {
                    Class<?>[] parameterTypes = constructor2.getParameterTypes();
                    if (parameterTypes[parameterCount - 2] == Integer.TYPE && "kotlin.jvm.internal.DefaultConstructorMarker".equals(parameterTypes[parameterCount - 1].getName())) {
                        c41819a.f151757i = constructor2;
                    } else if (constructor == null || constructor.getParameterCount() < parameterCount) {
                        constructor = constructor2;
                    }
                }
            }
        }
        c41819a.f151756h = constructor;
    }

    /* renamed from: E */
    public static String[] m11046E(Class<?> cls) {
        if (f8802k == null && !f8801j) {
            try {
                f8802k = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                f8801j = true;
            }
        }
        if (f8802k == null) {
            return null;
        }
        if (f8803l == null && !f8801j) {
            try {
                f8803l = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", null);
            } catch (Throwable unused2) {
                f8801j = true;
            }
        }
        if (f8804m == null && !f8801j) {
            try {
                f8804m = InterfaceC35738i.class.getMethod("getParameters", null);
            } catch (Throwable unused3) {
                f8801j = true;
            }
        }
        if (f8805n == null && !f8801j) {
            try {
                f8805n = KParameter.class.getMethod("getName", null);
            } catch (Throwable unused4) {
                f8801j = true;
            }
        }
        if (f8806o) {
            return null;
        }
        try {
            Iterator it = ((Iterable) f8803l.invoke(f8802k.newInstance(cls), null)).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) f8804m.invoke(next, null);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) f8804m.invoke(obj, null);
            String[] strArr = new String[list2.size()];
            for (int i11 = 0; i11 < list2.size(); i11++) {
                strArr[i11] = (String) f8805n.invoke(list2.get(i11), null);
            }
            return strArr;
        } catch (Throwable th2) {
            th2.printStackTrace();
            f8806o = true;
            return null;
        }
    }

    /* renamed from: F */
    public static Method m11047F(Class cls, String str) throws SecurityException {
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            if (method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    /* renamed from: G */
    public static Class<?> m11048G(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            m11086j(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m11048G(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m11048G(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: H */
    public static String[] m11049H(Class<?> cls) {
        if (C4237b0.f8807a < 14) {
            return new String[0];
        }
        try {
            if (f8799h == null) {
                f8799h = Class.class.getMethod("getRecordComponents", null);
            }
            if (f8800i == null) {
                f8800i = Class.forName("java.lang.reflect.RecordComponent").getMethod("getName", null);
            }
            Object[] objArr = (Object[]) f8799h.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i11 = 0; i11 < objArr.length; i11++) {
                strArr[i11] = (String) f8800i.invoke(objArr[i11], null);
            }
            return strArr;
        } catch (Exception e11) {
            throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e11.getClass().getName(), e11.getMessage()), e11);
        }
    }

    /* renamed from: I */
    public static String m11050I(String str, String str2) {
        int length;
        boolean zStartsWith;
        boolean zStartsWith2;
        int i11;
        int i12;
        char c11;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        length = str.length();
        zStartsWith = str.startsWith("is");
        zStartsWith2 = str.startsWith(C40592d.f148095f);
        i11 = 3;
        i12 = zStartsWith ? 2 : zStartsWith2 ? 3 : 0;
        switch (str2) {
            case "UpperCase":
                return str.substring(i12).toUpperCase();
            case "UpperCaseWithDots":
                return m11096s(str, i12, true);
            case "NeverUseThisValueExceptDefaultValue":
            case "CamelCase":
                int i13 = length - i12;
                char[] cArr = new char[i13];
                str.getChars(i12, length, cArr, 0);
                char c12 = cArr[0];
                boolean z11 = i13 > 1 && (c11 = cArr[1]) >= 'A' && c11 <= 'Z';
                if (c12 >= 'A' && c12 <= 'Z' && !z11) {
                    cArr[0] = (char) (c12 + C34207e.f129636e);
                }
                return new String(cArr);
            case "UpperCaseWithDashes":
                return m11093p(str, i12, true);
            case "PascalCase":
                return m11060S(str, length, i12);
            case "UpperCamelCaseWithSpaces":
                return m11087j0(str, i12, C34207e.f129636e);
            case "KebabCase":
                StringBuilder sb2 = new StringBuilder();
                if (zStartsWith) {
                    i11 = 2;
                } else if (!zStartsWith2) {
                    i11 = 0;
                }
                for (int i14 = i11; i14 < str.length(); i14++) {
                    char cCharAt = str.charAt(i14);
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        sb2.append(cCharAt);
                    } else {
                        char c13 = (char) (cCharAt + C34207e.f129636e);
                        if (i14 > i11) {
                            sb2.append('-');
                        }
                        sb2.append(c13);
                    }
                }
                return sb2.toString();
            case "UpperCaseWithUnderScores":
                return m11085i0(str, i12, true);
            case "SnakeCase":
                return m11075d0(str, i12);
            default:
                throw new JSONException("TODO : " + str2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x027a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018d  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11052K(Class cls, Consumer<Method> consumer) throws SecurityException {
        Class<?> returnType;
        boolean z11;
        Method[] methodArr;
        boolean z12;
        boolean z13;
        char cCharAt;
        boolean z14;
        int i11;
        boolean z15;
        if (cls == null) {
            return;
        }
        int i12 = 1;
        if (Proxy.isProxyClass(cls)) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces.length == 1) {
                m11052K(interfaces[0], consumer);
                return;
            }
        }
        Class<?> superclass = cls.getSuperclass();
        if (C4271s0.m11197m(cls)) {
            m11052K(superclass, consumer);
            return;
        }
        boolean zM11057P = m11057P(cls);
        String str = null;
        String[] strArrM11049H = zM11057P ? m11049H(cls) : null;
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        boolean z16 = superclass != null && superclass.getName().equals("com.google.protobuf.GeneratedMessageV3");
        int length = methods.length;
        int i13 = 0;
        while (i13 < length) {
            Method method = methods[i13];
            if (C3889m.m10632a(method) != 0 || Modifier.isStatic(method.getModifiers()) || (returnType = method.getReturnType()) == Void.class || method.getDeclaringClass() == Enum.class) {
                z11 = zM11057P;
                methodArr = methods;
                z12 = z16;
            } else {
                String name = method.getName();
                boolean zStartsWith = name.startsWith("isSet");
                Class<?> cls2 = Boolean.TYPE;
                if (zStartsWith && returnType == cls2) {
                    String strM11050I = m11050I(name, str);
                    StringBuilder sb2 = new StringBuilder();
                    z11 = zM11057P;
                    sb2.append(C40559g.f147957g);
                    sb2.append(strM11050I.substring(i12));
                    String string = sb2.toString();
                    String str2 = "un" + strM11050I;
                    int length2 = methods.length;
                    methodArr = methods;
                    int i14 = 0;
                    boolean z17 = false;
                    boolean z18 = false;
                    boolean z19 = false;
                    while (i14 < length2) {
                        Method method2 = methodArr[i14];
                        int i15 = length2;
                        boolean zEquals = method2.getName().equals(strM11050I);
                        Class<?> cls3 = Void.TYPE;
                        if (zEquals) {
                            i11 = i14;
                            z15 = z16;
                            if (C3889m.m10632a(method2) == 1 && method2.getReturnType() == cls3) {
                                z17 = true;
                            }
                            i14 = i11 + 1;
                            length2 = i15;
                            z16 = z15;
                        } else {
                            i11 = i14;
                            z15 = z16;
                        }
                        if (method2.getName().equals(string) && C3889m.m10632a(method2) == 0) {
                            z19 = true;
                        } else if (method2.getName().equals(str2) && C3889m.m10632a(method2) == 0 && method2.getReturnType() == cls3) {
                            z18 = true;
                        }
                        i14 = i11 + 1;
                        length2 = i15;
                        z16 = z15;
                    }
                    z12 = z16;
                    if (!z17 || !z18 || !z19 || C4238c.m11109b(method, InterfaceC41505d.class) != null) {
                    }
                } else {
                    z11 = zM11057P;
                    methodArr = methods;
                    z12 = z16;
                }
                if (z11) {
                    for (String str3 : strArrM11049H) {
                        if (name.equals(str3)) {
                            consumer.accept(method);
                        }
                    }
                    int length3 = name.length();
                    char c11 = 3;
                    z13 = length3 <= 3 && name.startsWith(C40592d.f148095f);
                    if (z13) {
                        if (returnType == cls2 || returnType == Boolean.class) {
                            z13 = length3 > 2 && name.startsWith("is");
                            if (z13 && (cCharAt = name.charAt(2)) >= 'a' && cCharAt <= 'z' && length3 == 3) {
                                z13 = false;
                            }
                        }
                        if (!z13) {
                            for (Annotation annotation : C4238c.m11113f(method)) {
                                String name2 = annotation.annotationType().getName();
                                if (name2.equals("com.alibaba.fastjson.annotation2.JSONField")) {
                                    z13 = true;
                                } else if (name2.equals("com.fasterxml.jackson.annotation.JsonValue") || name2.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                                    if (C3885l.m10617u()) {
                                    }
                                } else if (!name2.equals("m0.b")) {
                                    if (!name2.equals("com.fasterxml.jackson.annotation.JsonRawValue")) {
                                    }
                                }
                            }
                        }
                        if (!z13 && (returnType != Class.class || !"getClass".equals(name))) {
                            if (!z12) {
                                consumer.accept(method);
                            } else if (method.getDeclaringClass() != superclass) {
                                Class<?> returnType2 = method.getReturnType();
                                switch (name.hashCode()) {
                                    case -1650707301:
                                        if (name.equals("getSerializedSize")) {
                                            c11 = 0;
                                            break;
                                        } else {
                                            c11 = 65535;
                                            break;
                                        }
                                    case 132778702:
                                        if (name.equals("getParserForType")) {
                                            c11 = 1;
                                            break;
                                        }
                                        break;
                                    case 208401389:
                                        if (name.equals("getUnknownFields")) {
                                            c11 = 2;
                                            break;
                                        }
                                        break;
                                    case 313806618:
                                        if (!name.equals("getMessageBytes")) {
                                        }
                                        break;
                                    case 2019988419:
                                        if (name.equals("getDefaultInstanceForType")) {
                                            c11 = 4;
                                            break;
                                        }
                                        break;
                                }
                                switch (c11) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                        if (returnType2.getName().startsWith("com.google.protobuf.") || returnType2 == cls) {
                                            z14 = true;
                                            break;
                                        }
                                    default:
                                        z14 = false;
                                        break;
                                }
                                if (z14) {
                                }
                            }
                        }
                    } else {
                        char cCharAt2 = name.charAt(3);
                        if (cCharAt2 >= 'a' && cCharAt2 <= 'z' && length3 == 4) {
                            z13 = false;
                        }
                    }
                    if (!z13) {
                    }
                    if (!z13) {
                        if (!z12) {
                        }
                    }
                } else {
                    int length32 = name.length();
                    char c112 = 3;
                    if (length32 <= 3) {
                        if (z13) {
                        }
                        if (!z13) {
                        }
                        if (!z13) {
                        }
                    }
                }
            }
            i13++;
            zM11057P = z11;
            methods = methodArr;
            z16 = z12;
            i12 = 1;
            str = null;
        }
    }

    /* renamed from: L */
    public static int m11053L(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: R */
    public static ParameterizedType m11059R(Type type, Type type2, Type... typeArr) {
        return new ParameterizedTypeImpl(type, type2, typeArr);
    }

    /* renamed from: S */
    public static String m11060S(String str, int i11, int i12) {
        char c11;
        char c12;
        int i13 = i11 - i12;
        char[] cArr = new char[i13];
        str.getChars(i12, i11, cArr, 0);
        char c13 = cArr[0];
        if (c13 >= 'a' && c13 <= 'z' && i13 > 1) {
            cArr[0] = (char) (c13 - ' ');
        } else if (c13 == '_' && i13 > 2 && (c11 = cArr[1]) >= 'a' && c11 <= 'z' && (c12 = cArr[2]) >= 'a' && c12 <= 'z') {
            cArr[1] = (char) (c11 - ' ');
        }
        return new String(cArr);
    }

    /* renamed from: V */
    public static Type m11063V(Type type, Class<?> cls, Type type2) {
        return m11064W(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m11069a0(String str, String str2) {
        char c11;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        int length = str.length();
        char c12 = 3;
        if (length <= 3) {
            return str;
        }
        int i11 = str.startsWith(C40592d.f148097h) ? 3 : 0;
        switch (str2.hashCode()) {
            case -2068429102:
                if (str2.equals("UpperCase")) {
                    c12 = 0;
                    break;
                } else {
                    c12 = 65535;
                    break;
                }
            case -1112704575:
                if (str2.equals("NeverUseThisValueExceptDefaultValue")) {
                    c12 = 1;
                    break;
                }
                break;
            case 1336502620:
                if (str2.equals("PascalCase")) {
                    c12 = 2;
                    break;
                }
                break;
            case 1655544038:
                if (!str2.equals("CamelCase")) {
                }
                break;
            case 1976554305:
                if (str2.equals("UpperCaseWithUnderScores")) {
                    c12 = 4;
                    break;
                }
                break;
            case 2087942256:
                if (str2.equals("SnakeCase")) {
                    c12 = 5;
                    break;
                }
                break;
        }
        switch (c12) {
            case 0:
                int i12 = length - i11;
                char[] cArr = new char[i12];
                str.getChars(i11, length, cArr, 0);
                char c13 = cArr[0];
                for (int i13 = 0; i13 < i12; i13++) {
                    char c14 = cArr[i13];
                    if (c14 >= 'a' && c13 <= 'z') {
                        cArr[i13] = (char) (c14 - ' ');
                    }
                }
                return new String(cArr);
            case 1:
            case 3:
                int i14 = length - i11;
                char[] cArr2 = new char[i14];
                str.getChars(i11, length, cArr2, 0);
                char c15 = cArr2[0];
                boolean z11 = i14 > 1 && (c11 = cArr2[1]) >= 'A' && c11 <= 'Z';
                if (c15 >= 'A' && c15 <= 'Z' && !z11) {
                    cArr2[0] = (char) (c15 + C34207e.f129636e);
                }
                return new String(cArr2);
            case 2:
                return m11060S(str, length, i11);
            case 4:
                return m11085i0(str, i11, true);
            case 5:
                return m11075d0(str, i11);
            default:
                throw new JSONException("TODO : " + str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11071b0(Class cls, Consumer<Method> consumer) throws SecurityException {
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            int iM10632a = C3889m.m10632a(method);
            if (iM10632a == 0) {
                String name = method.getName();
                if (name.length() > 3 && name.startsWith(C40592d.f148095f)) {
                    Class<?> returnType = method.getReturnType();
                    if (returnType == AtomicInteger.class || returnType == AtomicLong.class || returnType == AtomicBoolean.class || returnType == AtomicIntegerArray.class || returnType == AtomicLongArray.class || returnType == AtomicReference.class || Collection.class.isAssignableFrom(returnType) || Map.class.isAssignableFrom(returnType)) {
                        consumer.accept(method);
                    } else {
                        boolean z11 = true;
                        if (iM10632a == 2 && method.getReturnType() == Void.TYPE && method.getParameterTypes()[0] == String.class) {
                            Annotation[] annotationArrM11113f = C4238c.m11113f(method);
                            int length = annotationArrM11113f.length;
                            int i11 = 0;
                            boolean z12 = false;
                            while (true) {
                                if (i11 >= length) {
                                    z11 = z12;
                                    break;
                                }
                                Annotation annotation = annotationArrM11113f[i11];
                                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                                InterfaceC41505d interfaceC41505d = (InterfaceC41505d) C4238c.m11108a(annotation, InterfaceC41505d.class);
                                if (C3893n.m10636a(interfaceC41505d)) {
                                    if (interfaceC41505d.unwrapped()) {
                                        break;
                                    }
                                } else if (clsAnnotationType.getName().equals("com.fasterxml.jackson.annotation.JsonAnySetter") && C3885l.m10617u()) {
                                    z12 = true;
                                }
                                i11++;
                            }
                            if (z11) {
                                consumer.accept(method);
                            }
                        } else if (iM10632a == 1 && !Modifier.isStatic(method.getModifiers())) {
                            String name2 = method.getName();
                            if (name2.length() > 3 && name2.startsWith(C40592d.f148097h)) {
                                consumer.accept(method);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11073c0(Class cls, boolean z11, Consumer<Method> consumer) throws SecurityException {
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            int iM10632a = C3889m.m10632a(method);
            if (iM10632a == 0) {
                String name = method.getName();
                if (name.length() > 3 && (!z11 || name.startsWith(C40592d.f148095f))) {
                    Class<?> returnType = method.getReturnType();
                    if (returnType == AtomicInteger.class || returnType == AtomicLong.class || returnType == AtomicBoolean.class || returnType == AtomicIntegerArray.class || returnType == AtomicLongArray.class || Collection.class.isAssignableFrom(returnType)) {
                        consumer.accept(method);
                    } else if (iM10632a == 1 && !Modifier.isStatic(method.getModifiers())) {
                        String name2 = method.getName();
                        if (name2.length() > 3 && (!z11 || name2.startsWith(C40592d.f148097h))) {
                            consumer.accept(method);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: e0 */
    public static void m11077e0(Class cls, Consumer<Method> consumer) throws SecurityException {
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            if (Modifier.isStatic(method.getModifiers())) {
                consumer.accept(method);
            }
        }
    }

    /* renamed from: f */
    public static void m11078f(Class cls, Consumer<Method> consumer) throws SecurityException {
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            if (C3889m.m10632a(method) == 0) {
                String name = method.getName();
                name.getClass();
                switch (name) {
                    case "toString":
                    case "notify":
                    case "wait":
                    case "hashCode":
                    case "annotationType":
                    case "notifyAll":
                    case "getClass":
                        break;
                    default:
                        consumer.accept(method);
                        break;
                }
            }
        }
    }

    /* renamed from: f0 */
    public static WildcardType m11079f0(Type type) {
        return new WildcardTypeImpl(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f8792a);
    }

    /* renamed from: g */
    public static GenericArrayType m11080g(Type type) {
        return new GenericArrayTypeImpl(type);
    }

    /* renamed from: g0 */
    public static WildcardType m11081g0(Type type) {
        return new WildcardTypeImpl(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* renamed from: h */
    public static Method m11082h(Class cls, String str) throws SecurityException {
        Method[] methods = f8796e.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            f8796e.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            if (!Modifier.isStatic(method.getModifiers()) && C3889m.m10632a(method) == 0 && method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    /* renamed from: h0 */
    public static String m11083h0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* renamed from: i */
    public static Type m11084i(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new GenericArrayTypeImpl(m11084i(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new ParameterizedTypeImpl(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new GenericArrayTypeImpl(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new WildcardTypeImpl(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* renamed from: j */
    public static void m11086j(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: l */
    public static void m11089l(Type type) {
        m11086j(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* renamed from: m */
    public static void m11090m(Class cls) {
        if (cls == null) {
            return;
        }
        f8793b.remove(cls);
        f8794c.remove(cls);
        f8795d.remove(cls);
        f8796e.remove(cls);
        f8797f.remove(cls);
    }

    /* renamed from: n */
    public static void m11091n(ClassLoader classLoader) {
        Iterator<Map.Entry<Class, Field[]>> it = f8793b.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().getClassLoader() == classLoader) {
                it.remove();
            }
        }
        Iterator<Map.Entry<Class, Map<String, Field>>> it2 = f8794c.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getKey().getClassLoader() == classLoader) {
                it2.remove();
            }
        }
        Iterator<Map.Entry<Class, Field[]>> it3 = f8795d.entrySet().iterator();
        while (it3.hasNext()) {
            if (it3.next().getKey().getClassLoader() == classLoader) {
                it3.remove();
            }
        }
        Iterator<Map.Entry<Class, Method[]>> it4 = f8796e.entrySet().iterator();
        while (it4.hasNext()) {
            if (it4.next().getKey().getClassLoader() == classLoader) {
                it4.remove();
            }
        }
        Iterator<Map.Entry<Class, Constructor[]>> it5 = f8797f.entrySet().iterator();
        while (it5.hasNext()) {
            if (it5.next().getKey().getClassLoader() == classLoader) {
                it5.remove();
            }
        }
    }

    /* renamed from: o */
    public static void m11092o(Class cls, Consumer<Constructor> consumer) throws SecurityException {
        Constructor[] declaredConstructors = f8797f.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            f8797f.putIfAbsent(cls, declaredConstructors);
        }
        for (Constructor<?> constructor : declaredConstructors) {
            consumer.accept(constructor);
        }
    }

    /* renamed from: t */
    public static boolean m11097t(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: v */
    public static String m11099v(String str, String str2) {
        int i11;
        char cCharAt;
        char cCharAt2;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        switch (str2) {
            case "UpperCase":
                return str.toUpperCase();
            case "UpperCaseWithDots":
                return m11096s(str, 0, true);
            case "NeverUseThisValueExceptDefaultValue":
            case "NoChange":
            case "CamelCase":
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.length() > 1 ? str.charAt(1) : (char) 0;
                if (cCharAt3 < 'A' || cCharAt3 > 'Z' || str.length() <= 1 || (cCharAt4 >= 'A' && cCharAt4 <= 'Z')) {
                    return str;
                }
                char[] charArray = str.toCharArray();
                charArray[0] = (char) (cCharAt3 + C34207e.f129636e);
                return new String(charArray);
            case "LowerCaseWithUnderScores":
                return m11085i0(str, 0, false);
            case "UpperCamelCaseWithUnderScores":
                return m11087j0(str, 0, '_');
            case "UpperCaseWithDashes":
                return m11093p(str, 0, true);
            case "UpperCamelCaseWithDashes":
                return m11087j0(str, 0, '-');
            case "UpperCamelCaseWithDots":
                return m11087j0(str, 0, '.');
            case "LowerCaseWithDots":
                return m11096s(str, 0, false);
            case "PascalCase":
                if (!str.isEmpty()) {
                    char cCharAt5 = str.charAt(0);
                    if (cCharAt5 >= 'a' && cCharAt5 <= 'z' && str.length() > 1 && (cCharAt2 = str.charAt(1)) >= 'a' && cCharAt2 <= 'z') {
                        char[] charArray2 = str.toCharArray();
                        charArray2[0] = (char) (cCharAt5 - C34207e.f129636e);
                        return new String(charArray2);
                    }
                    if (cCharAt5 == '_' && str.length() > 1 && (cCharAt = str.charAt(1)) >= 'a' && cCharAt <= 'z') {
                        char[] charArray3 = str.toCharArray();
                        charArray3[1] = (char) (cCharAt - C34207e.f129636e);
                        return new String(charArray3);
                    }
                }
                return str;
            case "UpperCamelCaseWithSpaces":
                return m11087j0(str, 0, C34207e.f129636e);
            case "KebabCase":
                StringBuilder sb2 = new StringBuilder();
                for (i11 = 0; i11 < str.length(); i11++) {
                    char cCharAt6 = str.charAt(i11);
                    if (cCharAt6 < 'A' || cCharAt6 > 'Z') {
                        sb2.append(cCharAt6);
                    } else {
                        char c11 = (char) (cCharAt6 + C34207e.f129636e);
                        if (i11 > 0) {
                            sb2.append('-');
                        }
                        sb2.append(c11);
                    }
                }
                return sb2.toString();
            case "LowerCase":
                return str.toLowerCase();
            case "LowerCaseWithDashes":
                return m11093p(str, 0, false);
            case "UpperCaseWithUnderScores":
                return m11085i0(str, 0, true);
            case "SnakeCase":
                return m11075d0(str, 0);
            default:
                throw new JSONException("TODO : " + str2);
        }
    }

    /* renamed from: x */
    public static Constructor[] m11101x(Class cls) throws SecurityException {
        Constructor[] constructorArr = f8797f.get(cls);
        if (constructorArr != null) {
            return constructorArr;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        f8797f.putIfAbsent(cls, declaredConstructors);
        return declaredConstructors;
    }

    /* renamed from: y */
    public static Field m11102y(Class cls, String str) {
        Map<String, Field> map = f8794c.get(cls);
        if (map == null) {
            final HashMap map2 = new HashMap();
            m11094q(cls, new Consumer() { // from class: com.alibaba.fastjson2.util.h
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Field field = (Field) obj;
                    map2.put(field.getName(), field);
                }
            });
            f8794c.putIfAbsent(cls, map2);
            map = f8794c.get(cls);
        }
        return map.get(str);
    }

    /* renamed from: z */
    public static Constructor m11103z(Class cls, boolean z11) throws SecurityException {
        Class<?> declaringClass;
        if (cls == StackTraceElement.class && C4237b0.f8807a >= 9) {
            return null;
        }
        Constructor[] declaredConstructors = f8797f.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            f8797f.putIfAbsent(cls, declaredConstructors);
        }
        for (Constructor<?> constructor : declaredConstructors) {
            if (constructor.getParameterCount() == 0) {
                return constructor;
            }
        }
        if (z11 && (declaringClass = cls.getDeclaringClass()) != null) {
            for (Constructor<?> constructor2 : declaredConstructors) {
                if (constructor2.getParameterCount() == 1 && declaringClass.equals(constructor2.getParameterTypes()[0])) {
                    return constructor2;
                }
            }
        }
        return null;
    }

    /* renamed from: B */
    public static Type m11043B(AbstractC4285v2 abstractC4285v2, Class<?> cls, Member member, Type type) {
        Class<?> declaringClass = member.getDeclaringClass();
        while (cls != Object.class) {
            if (declaringClass == cls) {
                return m11063V(abstractC4285v2.m11274d(), declaringClass, type);
            }
            abstractC4285v2 = AbstractC4285v2.m11272b(m11063V(abstractC4285v2.m11274d(), cls, cls.getGenericSuperclass()));
            cls = abstractC4285v2.m11273c();
        }
        return null;
    }

    /* renamed from: J */
    public static String m11051J(Method method, String str) {
        String strM11050I = m11050I(method.getName(), str);
        if (strM11050I.length() > 2 && strM11050I.charAt(0) >= 'A' && strM11050I.charAt(0) <= 'Z' && strM11050I.charAt(1) >= 'A' && strM11050I.charAt(1) <= 'Z') {
            char[] charArray = strM11050I.toCharArray();
            charArray[0] = (char) (charArray[0] + C34207e.f129636e);
            Field fieldM11102y = m11102y(method.getDeclaringClass(), new String(charArray));
            if (fieldM11102y != null && Modifier.isPublic(fieldM11102y.getModifiers())) {
                return fieldM11102y.getName();
            }
        }
        return strM11050I;
    }

    /* renamed from: P */
    public static boolean m11057P(Class cls) {
        Class superclass = cls.getSuperclass();
        if (superclass == null) {
            return false;
        }
        if (f8798g == null) {
            if (!"com.android.tools.r8.RecordTag".equals(superclass.getName())) {
                return false;
            }
            f8798g = superclass;
            return true;
        }
        if (superclass != f8798g) {
            return false;
        }
        return true;
    }

    /* renamed from: Q */
    public static boolean m11058Q(Class cls) throws SecurityException {
        for (final Annotation annotation : C4238c.m11112e(cls)) {
            InterfaceC41506e interfaceC41506e = (InterfaceC41506e) C4238c.m11108a(annotation, InterfaceC41506e.class);
            if (interfaceC41506e != null) {
                return interfaceC41506e.writeEnumAsJavaBean();
            }
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            if ("m0.d".equals(clsAnnotationType.getName())) {
                final C41819a c41819a = new C41819a();
                m11078f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.util.f
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        BeanUtils.m11061T(c41819a, annotation, (Method) obj);
                    }
                });
                if (c41819a.f151762n) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: X */
    public static Type m11065X(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM11095r = m11095r(typeVariable);
        if (clsM11095r != null) {
            Type typeM11044C = m11044C(type, cls, clsM11095r);
            if (typeM11044C instanceof ParameterizedType) {
                return ((ParameterizedType) typeM11044C).getActualTypeArguments()[m11054M(clsM11095r.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* renamed from: Y */
    public static void m11066Y(Object obj, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Class<?> cls = obj.getClass();
        Field[] declaredFields = f8795d.get(cls);
        if (declaredFields == null) {
            declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (Modifier.isStatic(declaredFields[i11].getModifiers())) {
                    ArrayList arrayList = new ArrayList(declaredFields.length);
                    for (Field field : declaredFields) {
                        if (!Modifier.isStatic(field.getModifiers())) {
                            arrayList.add(field);
                        }
                    }
                    declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                } else {
                    i11++;
                }
            }
            f8793b.putIfAbsent(cls, declaredFields);
        }
        Field field2 = null;
        for (Field field3 : declaredFields) {
            if ("this$0".equals(field3.getName())) {
                field2 = field3;
            }
        }
        if (field2 != null) {
            field2.setAccessible(true);
            try {
                field2.set(obj, obj2);
            } catch (IllegalAccessException unused) {
                throw new JSONException("setNoneStaticMemberClassParent error, class " + cls);
            }
        }
    }

    /* renamed from: Z */
    public static String m11067Z(String str, int i11) {
        char c11;
        int length = str.length();
        int i12 = length - i11;
        char[] cArr = new char[i12];
        str.getChars(i11, length, cArr, 0);
        char c12 = cArr[0];
        boolean z11 = true;
        if (i12 <= 1 || (c11 = cArr[1]) < 'A' || c11 > 'Z') {
            z11 = false;
        }
        if (c12 >= 'A' && c12 <= 'Z' && !z11) {
            cArr[0] = (char) (c12 + C34207e.f129636e);
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static /* synthetic */ void m11068a(Method method, AtomicReference atomicReference, Method method2) {
        if (method2.getName().equals(method.getName()) && m11055N(C4238c.m11113f(method2))) {
            atomicReference.set(method);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m11070b(Method method, AtomicReference atomicReference, Method method2) {
        if (method2.getName().equals(method.getName()) && m11055N(C4238c.m11113f(method2))) {
            atomicReference.set(method);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m11072c(Annotation annotation, C41821c c41821c, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.hashCode() == 111972721 && name.equals("value")) {
                c41821c.f151799f = ((Boolean) objInvoke).booleanValue();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d0 */
    public static String m11075d0(String str, int i11) {
        int i12;
        int length = str.length();
        char[] andSet = C4271s0.f8943l.getAndSet(C4271s0.f8942k, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i13 = 0;
        for (int i14 = i11; i14 < length; i14++) {
            try {
                char cCharAt = str.charAt(i14);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    char c11 = (char) (cCharAt + C34207e.f129636e);
                    if (i14 > i11) {
                        andSet[i13] = '_';
                        i13++;
                    }
                    i12 = i13 + 1;
                    andSet[i13] = c11;
                } else {
                    i12 = i13 + 1;
                    andSet[i13] = cCharAt;
                }
                i13 = i12;
            } catch (Throwable th2) {
                C4271s0.f8943l.set(C4271s0.f8942k, andSet);
                throw th2;
            }
        }
        String str2 = new String(andSet, 0, i13);
        C4271s0.f8943l.set(C4271s0.f8942k, andSet);
        return str2;
    }

    /* renamed from: i0 */
    public static String m11085i0(String str, int i11, boolean z11) {
        int i12;
        int length = str.length();
        char[] andSet = C4271s0.f8943l.getAndSet(C4271s0.f8942k, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i13 = 0;
        for (int i14 = i11; i14 < length; i14++) {
            try {
                char cCharAt = str.charAt(i14);
                if (z11) {
                    if (cCharAt >= 'A' && cCharAt <= 'Z') {
                        if (i14 > i11) {
                            andSet[i13] = '_';
                            i13++;
                        }
                        i12 = i13 + 1;
                        andSet[i13] = cCharAt;
                    } else {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                        i12 = i13 + 1;
                        andSet[i13] = cCharAt;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    if (i14 > i11) {
                        andSet[i13] = '_';
                        i13++;
                    }
                    i12 = i13 + 1;
                    andSet[i13] = (char) (cCharAt + C34207e.f129636e);
                } else {
                    i12 = i13 + 1;
                    andSet[i13] = cCharAt;
                }
                i13 = i12;
            } catch (Throwable th2) {
                C4271s0.f8943l.set(C4271s0.f8942k, andSet);
                throw th2;
            }
        }
        String str2 = new String(andSet, 0, i13);
        C4271s0.f8943l.set(C4271s0.f8942k, andSet);
        return str2;
    }

    /* renamed from: j0 */
    public static String m11087j0(String str, int i11, char c11) {
        int i12;
        int i13;
        char cCharAt;
        char cCharAt2;
        int i14;
        char cCharAt3;
        int i15;
        char cCharAt4;
        int i16;
        char cCharAt5;
        int length = str.length();
        char[] andSet = C4271s0.f8943l.getAndSet(C4271s0.f8942k, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i17 = i11;
        int i18 = 0;
        while (i17 < length) {
            try {
                char cCharAt6 = str.charAt(i17);
                if (i17 == i11) {
                    if (cCharAt6 >= 'a' && cCharAt6 <= 'z' && (i16 = i17 + 1) < length && (cCharAt5 = str.charAt(i16)) >= 'a' && cCharAt5 <= 'z') {
                        i12 = i18 + 1;
                        andSet[i18] = (char) (cCharAt6 - ' ');
                    } else if (cCharAt6 == '_' && (i15 = i17 + 1) < length && (cCharAt4 = str.charAt(i15)) >= 'a' && cCharAt4 <= 'z') {
                        int i19 = i18 + 1;
                        andSet[i18] = cCharAt6;
                        i18 += 2;
                        andSet[i19] = (char) (cCharAt4 - ' ');
                        i17 = i15;
                        i17++;
                    } else {
                        i12 = i18 + 1;
                        andSet[i18] = cCharAt6;
                    }
                } else if (cCharAt6 >= 'A' && cCharAt6 <= 'Z' && (i14 = i17 + 1) < length && ((cCharAt3 = str.charAt(i14)) < 'A' || cCharAt3 > 'Z')) {
                    if (i17 > i11) {
                        andSet[i18] = c11;
                        i18++;
                    }
                    i12 = i18 + 1;
                    andSet[i18] = cCharAt6;
                } else if (cCharAt6 >= 'A' && cCharAt6 <= 'Z' && i17 > i11 && (i13 = i17 + 1) < length && (cCharAt = str.charAt(i13)) >= 'A' && cCharAt <= 'Z' && (cCharAt2 = str.charAt(i17 - 1)) >= 'a' && cCharAt2 <= 'z') {
                    if (i17 > i11) {
                        andSet[i18] = c11;
                        i18++;
                    }
                    i12 = i18 + 1;
                    andSet[i18] = cCharAt6;
                } else {
                    i12 = i18 + 1;
                    andSet[i18] = cCharAt6;
                }
                i18 = i12;
                i17++;
            } catch (Throwable th2) {
                C4271s0.f8943l.set(C4271s0.f8942k, andSet);
                throw th2;
            }
        }
        String str2 = new String(andSet, 0, i18);
        C4271s0.f8943l.set(C4271s0.f8942k, andSet);
        return str2;
    }

    /* renamed from: k */
    public static <T> T m11088k(T t11) {
        t11.getClass();
        return t11;
    }

    /* renamed from: p */
    public static String m11093p(String str, int i11, boolean z11) {
        int i12;
        int length = str.length();
        char[] andSet = C4271s0.f8943l.getAndSet(C4271s0.f8942k, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i13 = 0;
        for (int i14 = i11; i14 < length; i14++) {
            try {
                char cCharAt = str.charAt(i14);
                if (z11) {
                    if (cCharAt >= 'A' && cCharAt <= 'Z') {
                        if (i14 > i11) {
                            andSet[i13] = '-';
                            i13++;
                        }
                        i12 = i13 + 1;
                        andSet[i13] = cCharAt;
                    } else {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                        i12 = i13 + 1;
                        andSet[i13] = cCharAt;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    if (i14 > i11) {
                        andSet[i13] = '-';
                        i13++;
                    }
                    i12 = i13 + 1;
                    andSet[i13] = (char) (cCharAt + C34207e.f129636e);
                } else {
                    i12 = i13 + 1;
                    andSet[i13] = cCharAt;
                }
                i13 = i12;
            } catch (Throwable th2) {
                C4271s0.f8943l.set(C4271s0.f8942k, andSet);
                throw th2;
            }
        }
        String str2 = new String(andSet, 0, i13);
        C4271s0.f8943l.set(C4271s0.f8942k, andSet);
        return str2;
    }

    /* renamed from: q */
    public static void m11094q(Class cls, Consumer<Field> consumer) {
        Class superclass = cls.getSuperclass();
        if (superclass != null && superclass != Object.class) {
            m11094q(superclass, consumer);
        }
        Field[] declaredFields = f8795d.get(cls);
        if (declaredFields == null) {
            declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (Modifier.isStatic(declaredFields[i11].getModifiers())) {
                    ArrayList arrayList = new ArrayList(declaredFields.length);
                    for (Field field : declaredFields) {
                        if (!Modifier.isStatic(field.getModifiers())) {
                            arrayList.add(field);
                        }
                    }
                    declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                } else {
                    i11++;
                }
            }
            f8793b.putIfAbsent(cls, declaredFields);
        }
        for (Field field2 : declaredFields) {
            if (!Modifier.isStatic(field2.getModifiers())) {
                consumer.accept(field2);
            }
        }
    }

    /* renamed from: r */
    public static Class<?> m11095r(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: s */
    public static String m11096s(String str, int i11, boolean z11) {
        int i12;
        int length = str.length();
        char[] andSet = C4271s0.f8943l.getAndSet(C4271s0.f8942k, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i13 = 0;
        for (int i14 = i11; i14 < length; i14++) {
            try {
                char cCharAt = str.charAt(i14);
                if (z11) {
                    if (cCharAt >= 'A' && cCharAt <= 'Z') {
                        if (i14 > i11) {
                            andSet[i13] = '.';
                            i13++;
                        }
                        i12 = i13 + 1;
                        andSet[i13] = cCharAt;
                    } else {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                        i12 = i13 + 1;
                        andSet[i13] = cCharAt;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    if (i14 > i11) {
                        andSet[i13] = '.';
                        i13++;
                    }
                    i12 = i13 + 1;
                    andSet[i13] = (char) (cCharAt + C34207e.f129636e);
                } else {
                    i12 = i13 + 1;
                    andSet[i13] = cCharAt;
                }
                i13 = i12;
            } catch (Throwable th2) {
                C4271s0.f8943l.set(C4271s0.f8942k, andSet);
                throw th2;
            }
        }
        String str2 = new String(andSet, 0, i13);
        C4271s0.f8943l.set(C4271s0.f8942k, andSet);
        return str2;
    }

    /* renamed from: w */
    public static void m11100w(Class cls, Consumer<Field> consumer) throws SecurityException {
        if (C4271s0.m11197m(cls)) {
            m11100w(cls.getSuperclass(), consumer);
            return;
        }
        Field[] fields = f8793b.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            f8793b.putIfAbsent(cls, fields);
        }
        for (Field field : fields) {
            if (!Modifier.isStatic(field.getModifiers())) {
                consumer.accept(field);
            }
        }
    }
}
