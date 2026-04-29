package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26860c;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C26874b;
import com.google.gson.internal.C26931i;
import com.google.gson.internal.C26932j;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.InterfaceC26929g;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p052bx.C3031a;
import p052bx.C3033c;
import p1101xw.InterfaceC41490b;
import p1101xw.InterfaceC41491c;
import zw.C41994a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ReflectiveTypeAdapterFactory implements InterfaceC26948r {

    /* renamed from: a */
    public final C26874b f101328a;

    /* renamed from: b */
    public final InterfaceC26860c f101329b;

    /* renamed from: c */
    public final Excluder f101330c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f101331d;

    /* renamed from: e */
    public final List<ReflectionAccessFilter> f101332e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Adapter<T, A> extends TypeAdapter<T> {

        /* renamed from: a */
        public final Map<String, AbstractC26884b> f101333a;

        /* renamed from: j */
        public abstract A mo108121j();

        /* renamed from: k */
        public abstract T mo108122k(A a11);

        /* renamed from: l */
        public abstract void mo108123l(A a11, C3031a c3031a, AbstractC26884b abstractC26884b) throws IllegalAccessException, IOException;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: i */
        public void mo18838i(C3033c c3033c, T t11) throws IOException {
            if (t11 == null) {
                c3033c.mo4761o0();
                return;
            }
            c3033c.mo4757j();
            try {
                Iterator<AbstractC26884b> it = this.f101333a.values().iterator();
                while (it.hasNext()) {
                    it.next().mo108130c(c3033c, t11);
                }
                c3033c.mo4770v();
            } catch (IllegalAccessException e11) {
                throw C41994a.m170049e(e11);
            }
        }

        public Adapter(Map<String, AbstractC26884b> map) {
            this.f101333a = map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: e */
        public T mo18837e(C3031a c3031a) throws IOException {
            if (c3031a.mo4741y0() == JsonToken.NULL) {
                c3031a.mo4736u0();
                return null;
            }
            A aMo108121j = mo108121j();
            try {
                c3031a.mo4721h();
                while (c3031a.mo4723i0()) {
                    AbstractC26884b abstractC26884b = this.f101333a.get(c3031a.mo4734s0());
                    if (abstractC26884b != null && abstractC26884b.f101352e) {
                        mo108123l(aMo108121j, c3031a, abstractC26884b);
                    } else {
                        c3031a.mo4717I0();
                    }
                }
                c3031a.mo4737v();
                return mo108122k(aMo108121j);
            } catch (IllegalAccessException e11) {
                throw C41994a.m170049e(e11);
            } catch (IllegalStateException e12) {
                throw new JsonSyntaxException(e12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* renamed from: b */
        public final InterfaceC26929g<T> f101334b;

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: j */
        public T mo108121j() {
            return this.f101334b.construct();
        }

        public FieldReflectionAdapter(InterfaceC26929g<T> interfaceC26929g, Map<String, AbstractC26884b> map) {
            super(map);
            this.f101334b = interfaceC26929g;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: l */
        public void mo108123l(T t11, C3031a c3031a, AbstractC26884b abstractC26884b) throws IllegalAccessException, IOException {
            abstractC26884b.mo108129b(c3031a, t11);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: k */
        public T mo108122k(T t11) {
            return t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* renamed from: e */
        public static final Map<Class<?>, Object> f101335e = m108124o();

        /* renamed from: b */
        public final Constructor<T> f101336b;

        /* renamed from: c */
        public final Object[] f101337c;

        /* renamed from: d */
        public final Map<String, Integer> f101338d;

        /* renamed from: o */
        public static Map<Class<?>, Object> m108124o() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public Object[] mo108121j() {
            return (Object[]) this.f101337c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public T mo108122k(Object[] objArr) {
            try {
                return this.f101336b.newInstance(objArr);
            } catch (IllegalAccessException e11) {
                throw C41994a.m170049e(e11);
            } catch (IllegalArgumentException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + C41994a.m170047c(this.f101336b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e13) {
                e = e13;
                throw new RuntimeException("Failed to invoke constructor '" + C41994a.m170047c(this.f101336b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e14) {
                throw new RuntimeException("Failed to invoke constructor '" + C41994a.m170047c(this.f101336b) + "' with args " + Arrays.toString(objArr), e14.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo108123l(Object[] objArr, C3031a c3031a, AbstractC26884b abstractC26884b) throws JsonParseException, IOException {
            Integer num = this.f101338d.get(abstractC26884b.f101350c);
            if (num != null) {
                abstractC26884b.mo108128a(c3031a, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + C41994a.m170047c(this.f101336b) + "' for field with name '" + abstractC26884b.f101350c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }

        public RecordAdapter(Class<T> cls, Map<String, AbstractC26884b> map, boolean z11) throws JsonIOException, SecurityException {
            super(map);
            this.f101338d = new HashMap();
            Constructor<T> constructorM170053i = C41994a.m170053i(cls);
            this.f101336b = constructorM170053i;
            if (z11) {
                ReflectiveTypeAdapterFactory.m108116c(null, constructorM170053i);
            } else {
                C41994a.m170056l(constructorM170053i);
            }
            String[] strArrM170054j = C41994a.m170054j(cls);
            for (int i11 = 0; i11 < strArrM170054j.length; i11++) {
                this.f101338d.put(strArrM170054j[i11], Integer.valueOf(i11));
            }
            Class<?>[] parameterTypes = this.f101336b.getParameterTypes();
            this.f101337c = new Object[parameterTypes.length];
            for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                this.f101337c[i12] = f101335e.get(parameterTypes[i12]);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$a */
    public class C26883a extends AbstractC26884b {

        /* renamed from: f */
        public final /* synthetic */ boolean f101339f;

        /* renamed from: g */
        public final /* synthetic */ Method f101340g;

        /* renamed from: h */
        public final /* synthetic */ boolean f101341h;

        /* renamed from: i */
        public final /* synthetic */ TypeAdapter f101342i;

        /* renamed from: j */
        public final /* synthetic */ Gson f101343j;

        /* renamed from: k */
        public final /* synthetic */ C2815a f101344k;

        /* renamed from: l */
        public final /* synthetic */ boolean f101345l;

        /* renamed from: m */
        public final /* synthetic */ boolean f101346m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26883a(String str, Field field, boolean z11, boolean z12, boolean z13, Method method, boolean z14, TypeAdapter typeAdapter, Gson gson, C2815a c2815a, boolean z15, boolean z16) {
            super(str, field, z11, z12);
            this.f101339f = z13;
            this.f101340g = method;
            this.f101341h = z14;
            this.f101342i = typeAdapter;
            this.f101343j = gson;
            this.f101344k = c2815a;
            this.f101345l = z15;
            this.f101346m = z16;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC26884b
        /* renamed from: a */
        public void mo108128a(C3031a c3031a, int i11, Object[] objArr) throws JsonParseException, IOException {
            Object objMo18837e = this.f101342i.mo18837e(c3031a);
            if (objMo18837e != null || !this.f101345l) {
                objArr[i11] = objMo18837e;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f101350c + "' of primitive type; at path " + c3031a.getPath());
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC26884b
        /* renamed from: b */
        public void mo108129b(C3031a c3031a, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            Object objMo18837e = this.f101342i.mo18837e(c3031a);
            if (objMo18837e == null && this.f101345l) {
                return;
            }
            if (this.f101339f) {
                ReflectiveTypeAdapterFactory.m108116c(obj, this.f101349b);
            } else if (this.f101346m) {
                throw new JsonIOException("Cannot set value of 'static final' " + C41994a.m170051g(this.f101349b, false));
            }
            this.f101349b.set(obj, objMo18837e);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC26884b
        /* renamed from: c */
        public void mo108130c(C3033c c3033c, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            if (this.f101351d) {
                if (this.f101339f) {
                    Method method = this.f101340g;
                    if (method == null) {
                        ReflectiveTypeAdapterFactory.m108116c(obj, this.f101349b);
                    } else {
                        ReflectiveTypeAdapterFactory.m108116c(obj, method);
                    }
                }
                Method method2 = this.f101340g;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e11) {
                        throw new JsonIOException("Accessor " + C41994a.m170051g(this.f101340g, false) + " threw exception", e11.getCause());
                    }
                } else {
                    objInvoke = this.f101349b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                c3033c.mo4759m0(this.f101348a);
                (this.f101341h ? this.f101342i : new TypeAdapterRuntimeTypeWrapper(this.f101343j, this.f101342i, this.f101344k.m2969g())).mo18838i(c3033c, objInvoke);
            }
        }
    }

    /* renamed from: c */
    public static <M extends AccessibleObject & Member> void m108116c(Object obj, M m11) {
        if (Modifier.isStatic(m11.getModifiers())) {
            obj = null;
        }
        if (C26932j.m108231a(m11, obj)) {
            return;
        }
        throw new JsonIOException(C41994a.m170051g(m11, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$b */
    public static abstract class AbstractC26884b {

        /* renamed from: a */
        public final String f101348a;

        /* renamed from: b */
        public final Field f101349b;

        /* renamed from: c */
        public final String f101350c;

        /* renamed from: d */
        public final boolean f101351d;

        /* renamed from: e */
        public final boolean f101352e;

        /* renamed from: a */
        public abstract void mo108128a(C3031a c3031a, int i11, Object[] objArr) throws JsonParseException, IOException;

        /* renamed from: b */
        public abstract void mo108129b(C3031a c3031a, Object obj) throws IllegalAccessException, IOException;

        /* renamed from: c */
        public abstract void mo108130c(C3033c c3033c, Object obj) throws IllegalAccessException, IOException;

        public AbstractC26884b(String str, Field field, boolean z11, boolean z12) {
            this.f101348a = str;
            this.f101349b = field;
            this.f101350c = field.getName();
            this.f101351d = z11;
            this.f101352e = z12;
        }
    }

    /* renamed from: d */
    public final AbstractC26884b m108117d(Gson gson, Field field, Method method, String str, C2815a<?> c2815a, boolean z11, boolean z12, boolean z13) {
        boolean zM108227a = C26931i.m108227a(c2815a.m2968f());
        int modifiers = field.getModifiers();
        boolean z14 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        InterfaceC41490b interfaceC41490b = (InterfaceC41490b) field.getAnnotation(InterfaceC41490b.class);
        TypeAdapter<?> typeAdapterM108102b = interfaceC41490b != null ? this.f101331d.m108102b(this.f101328a, gson, c2815a, interfaceC41490b) : null;
        boolean z15 = typeAdapterM108102b != null;
        if (typeAdapterM108102b == null) {
            typeAdapterM108102b = gson.m107937t(c2815a);
        }
        return new C26883a(str, field, z11, z12, z13, method, z15, typeAdapterM108102b, gson, c2815a, zM108227a, z14);
    }

    /* renamed from: e */
    public final Map<String, AbstractC26884b> m108118e(Gson gson, C2815a<?> c2815a, Class<?> cls, boolean z11, boolean z12) throws JsonIOException, SecurityException {
        boolean z13;
        int i11;
        Method method;
        C2815a<?> c2815a2;
        int i12;
        int i13;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        Class<?> cls2 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls2.isInterface()) {
            C2815a<?> c2815aM2961c = c2815a;
            boolean z14 = z11;
            Class<?> clsM2968f = cls2;
            while (clsM2968f != Object.class) {
                Field[] declaredFields = clsM2968f.getDeclaredFields();
                boolean z15 = true;
                boolean z16 = false;
                if (clsM2968f != cls2 && declaredFields.length > 0) {
                    ReflectionAccessFilter.FilterResult filterResultM108232b = C26932j.m108232b(reflectiveTypeAdapterFactory.f101332e, clsM2968f);
                    if (filterResultM108232b == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsM2968f + " (supertype of " + cls2 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                    z14 = filterResultM108232b == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
                }
                boolean z17 = z14;
                int length = declaredFields.length;
                int i14 = 0;
                while (i14 < length) {
                    int i15 = i14;
                    Field field = declaredFields[i15];
                    boolean zM108120g = reflectiveTypeAdapterFactory.m108120g(field, z15);
                    boolean zM108120g2 = reflectiveTypeAdapterFactory.m108120g(field, z16);
                    if (zM108120g || zM108120g2) {
                        if (!z12) {
                            z13 = zM108120g2;
                            i11 = i15;
                            method = null;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            i11 = i15;
                            method = null;
                            z13 = false;
                        } else {
                            Method methodM170052h = C41994a.m170052h(clsM2968f, field);
                            if (!z17) {
                                C41994a.m170056l(methodM170052h);
                            }
                            if (methodM170052h.getAnnotation(InterfaceC41491c.class) != null && field.getAnnotation(InterfaceC41491c.class) == null) {
                                throw new JsonIOException("@SerializedName on " + C41994a.m170051g(methodM170052h, z16) + " is not supported");
                            }
                            i11 = i15;
                            method = methodM170052h;
                            z13 = zM108120g2;
                        }
                        if (!z17 && method == null) {
                            C41994a.m170056l(field);
                        }
                        Type typeM108051o = C$Gson$Types.m108051o(c2815aM2961c.m2969g(), clsM2968f, field.getGenericType());
                        List<String> listM108119f = reflectiveTypeAdapterFactory.m108119f(field);
                        int size = listM108119f.size();
                        c2815a2 = c2815aM2961c;
                        AbstractC26884b abstractC26884b = null;
                        int i16 = 0;
                        while (i16 < size) {
                            String str = listM108119f.get(i16);
                            if (i16 != 0) {
                                zM108120g = false;
                            }
                            int i17 = i11;
                            List<String> list = listM108119f;
                            boolean z18 = zM108120g;
                            int i18 = length;
                            AbstractC26884b abstractC26884b2 = (AbstractC26884b) linkedHashMap.put(str, reflectiveTypeAdapterFactory.m108117d(gson, field, method, str, C2815a.m2961c(typeM108051o), z18, z13, z17));
                            if (abstractC26884b == null) {
                                abstractC26884b = abstractC26884b2;
                            }
                            i16++;
                            reflectiveTypeAdapterFactory = this;
                            zM108120g = z18;
                            length = i18;
                            i11 = i17;
                            listM108119f = list;
                        }
                        i12 = length;
                        i13 = i11;
                        if (abstractC26884b != null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + abstractC26884b.f101348a + "'; conflict is caused by fields " + C41994a.m170050f(abstractC26884b.f101349b) + " and " + C41994a.m170050f(field));
                        }
                    } else {
                        i12 = length;
                        i13 = i15;
                        c2815a2 = c2815aM2961c;
                    }
                    i14 = i13 + 1;
                    reflectiveTypeAdapterFactory = this;
                    c2815aM2961c = c2815a2;
                    length = i12;
                    z15 = true;
                    z16 = false;
                }
                c2815aM2961c = C2815a.m2961c(C$Gson$Types.m108051o(c2815aM2961c.m2969g(), clsM2968f, clsM2968f.getGenericSuperclass()));
                clsM2968f = c2815aM2961c.m2968f();
                reflectiveTypeAdapterFactory = this;
                cls2 = cls;
                z14 = z17;
            }
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final List<String> m108119f(Field field) {
        InterfaceC41491c interfaceC41491c = (InterfaceC41491c) field.getAnnotation(InterfaceC41491c.class);
        if (interfaceC41491c == null) {
            return Collections.singletonList(this.f101329b.translateName(field));
        }
        String strValue = interfaceC41491c.value();
        String[] strArrAlternate = interfaceC41491c.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    /* renamed from: g */
    public final boolean m108120g(Field field, boolean z11) {
        return (this.f101330c.m108060d(field.getType(), z11) || this.f101330c.m108063g(field, z11)) ? false : true;
    }

    public ReflectiveTypeAdapterFactory(C26874b c26874b, InterfaceC26860c interfaceC26860c, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List<ReflectionAccessFilter> list) {
        this.f101328a = c26874b;
        this.f101329b = interfaceC26860c;
        this.f101330c = excluder;
        this.f101331d = jsonAdapterAnnotationTypeAdapterFactory;
        this.f101332e = list;
    }

    @Override // com.google.gson.InterfaceC26948r
    /* renamed from: a */
    public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
        boolean z11;
        Class<? super T> clsM2968f = c2815a.m2968f();
        if (!Object.class.isAssignableFrom(clsM2968f)) {
            return null;
        }
        ReflectionAccessFilter.FilterResult filterResultM108232b = C26932j.m108232b(this.f101332e, clsM2968f);
        if (filterResultM108232b != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            if (filterResultM108232b == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (C41994a.m170055k(clsM2968f)) {
                return new RecordAdapter(clsM2968f, m108118e(gson, c2815a, clsM2968f, z11, true), z11);
            }
            return new FieldReflectionAdapter(this.f101328a.m108086b(c2815a), m108118e(gson, c2815a, clsM2968f, z11, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsM2968f + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
