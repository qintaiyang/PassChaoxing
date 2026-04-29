package com.google.gson.internal;

import ax.C2815a;
import com.google.gson.InterfaceC26862e;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import zw.C41994a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26874b {

    /* renamed from: a */
    public final Map<Type, InterfaceC26862e<?>> f101277a;

    /* renamed from: b */
    public final boolean f101278b;

    /* renamed from: c */
    public final List<ReflectionAccessFilter> f101279c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$a */
    public class a<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$b */
    public class b<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$c */
    public class c<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$d */
    public class d<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$e */
    public class e<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$f */
    public class f<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$g */
    public class g<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$h */
    public class h<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$i */
    public class i<T> implements InterfaceC26929g<T> {
        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) new LinkedTreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$j */
    public class j<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ Class f101280a;

        public j(Class cls) {
            this.f101280a = cls;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            try {
                return (T) AbstractC26934l.f101468a.mo108246d(this.f101280a);
            } catch (Exception e11) {
                throw new RuntimeException("Unable to create instance of " + this.f101280a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e11);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$k */
    public class k<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26862e f101282a;

        /* renamed from: b */
        public final /* synthetic */ Type f101283b;

        public k(InterfaceC26862e interfaceC26862e, Type type) {
            this.f101282a = interfaceC26862e;
            this.f101283b = type;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) this.f101282a.createInstance(this.f101283b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$l */
    public class l<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ String f101285a;

        public l(String str) {
            this.f101285a = str;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            throw new JsonIOException(this.f101285a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$m */
    public class m<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26862e f101287a;

        /* renamed from: b */
        public final /* synthetic */ Type f101288b;

        public m(InterfaceC26862e interfaceC26862e, Type type) {
            this.f101287a = interfaceC26862e;
            this.f101288b = type;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            return (T) this.f101287a.createInstance(this.f101288b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$n */
    public class n<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ String f101290a;

        public n(String str) {
            this.f101290a = str;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            throw new JsonIOException(this.f101290a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$o */
    public class o<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ String f101292a;

        public o(String str) {
            this.f101292a = str;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            throw new JsonIOException(this.f101292a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$p */
    public class p<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ Type f101294a;

        public p(Type type) {
            this.f101294a = type;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            Type type = this.f101294a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f101294a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f101294a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$q */
    public class q<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ Type f101295a;

        public q(Type type) {
            this.f101295a = type;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            Type type = this.f101295a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.f101295a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f101295a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$r */
    public class r<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ String f101296a;

        public r(String str) {
            this.f101296a = str;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            throw new JsonIOException(this.f101296a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$s */
    public class s<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ String f101297a;

        public s(String str) {
            this.f101297a = str;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            throw new JsonIOException(this.f101297a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.b$t */
    public class t<T> implements InterfaceC26929g<T> {

        /* renamed from: a */
        public final /* synthetic */ Constructor f101298a;

        public t(Constructor constructor) {
            this.f101298a = constructor;
        }

        @Override // com.google.gson.internal.InterfaceC26929g
        public T construct() {
            try {
                return (T) this.f101298a.newInstance(null);
            } catch (IllegalAccessException e11) {
                throw C41994a.m170049e(e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + C41994a.m170047c(this.f101298a) + "' with no args", e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + C41994a.m170047c(this.f101298a) + "' with no args", e13.getCause());
            }
        }
    }

    /* renamed from: d */
    public static <T> InterfaceC26929g<T> m108084d(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new a() : Set.class.isAssignableFrom(cls) ? new b() : Queue.class.isAssignableFrom(cls) ? new c() : new d();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new e() : ConcurrentMap.class.isAssignableFrom(cls) ? new f() : SortedMap.class.isAssignableFrom(cls) ? new g() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C2815a.m2961c(((ParameterizedType) type).getActualTypeArguments()[0]).m2968f())) ? new i() : new h();
        }
        return null;
    }

    /* renamed from: e */
    public static <T> InterfaceC26929g<T> m108085e(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    /* renamed from: f */
    public final <T> InterfaceC26929g<T> m108087f(Class<? super T> cls) {
        if (this.f101278b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public String toString() {
        return this.f101277a.toString();
    }

    public C26874b(Map<Type, InterfaceC26862e<?>> map, boolean z11, List<ReflectionAccessFilter> list) {
        this.f101277a = map;
        this.f101278b = z11;
        this.f101279c = list;
    }

    /* renamed from: a */
    public static String m108082a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
        }
        return null;
    }

    /* renamed from: c */
    public static <T> InterfaceC26929g<T> m108083c(Class<? super T> cls, ReflectionAccessFilter.FilterResult filterResult) throws NoSuchMethodException, SecurityException {
        String strM170057m;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter.FilterResult filterResult2 = ReflectionAccessFilter.FilterResult.ALLOW;
            if (filterResult != filterResult2 && (!C26932j.m108231a(declaredConstructor, null) || (filterResult == ReflectionAccessFilter.FilterResult.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
            }
            if (filterResult == filterResult2 && (strM170057m = C41994a.m170057m(declaredConstructor)) != null) {
                return new s(strM170057m);
            }
            return new t(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public <T> InterfaceC26929g<T> m108086b(C2815a<T> c2815a) throws NoSuchMethodException, SecurityException {
        Type typeM2969g = c2815a.m2969g();
        Class<? super T> clsM2968f = c2815a.m2968f();
        InterfaceC26862e<?> interfaceC26862e = this.f101277a.get(typeM2969g);
        if (interfaceC26862e != null) {
            return new k(interfaceC26862e, typeM2969g);
        }
        InterfaceC26862e<?> interfaceC26862e2 = this.f101277a.get(clsM2968f);
        if (interfaceC26862e2 != null) {
            return new m(interfaceC26862e2, typeM2969g);
        }
        InterfaceC26929g<T> interfaceC26929gM108085e = m108085e(typeM2969g, clsM2968f);
        if (interfaceC26929gM108085e != null) {
            return interfaceC26929gM108085e;
        }
        ReflectionAccessFilter.FilterResult filterResultM108232b = C26932j.m108232b(this.f101279c, clsM2968f);
        InterfaceC26929g<T> interfaceC26929gM108083c = m108083c(clsM2968f, filterResultM108232b);
        if (interfaceC26929gM108083c != null) {
            return interfaceC26929gM108083c;
        }
        InterfaceC26929g<T> interfaceC26929gM108084d = m108084d(typeM2969g, clsM2968f);
        if (interfaceC26929gM108084d != null) {
            return interfaceC26929gM108084d;
        }
        String strM108082a = m108082a(clsM2968f);
        if (strM108082a != null) {
            return new n(strM108082a);
        }
        if (filterResultM108232b == ReflectionAccessFilter.FilterResult.ALLOW) {
            return m108087f(clsM2968f);
        }
        return new o("Unable to create instance of " + clsM2968f + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }
}
