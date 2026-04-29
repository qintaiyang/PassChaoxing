package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.Nullable;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30150d<T> extends AbstractC30154h<T> {

    /* renamed from: d */
    public static final AbstractC30154h.e f114636d = new a();

    /* renamed from: a */
    public final AbstractC30149c<T> f114637a;

    /* renamed from: b */
    public final b<?>[] f114638b;

    /* renamed from: c */
    public final JsonReader.C30138b f114639c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.d$a */
    public class a implements AbstractC30154h.e {
        @Override // com.squareup.moshi.AbstractC30154h.e
        @Nullable
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) throws NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException {
            if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
                return null;
            }
            Class<?> clsM122173j = C30170x.m122173j(type);
            if (clsM122173j.isInterface() || clsM122173j.isEnum() || !set.isEmpty()) {
                return null;
            }
            if (C37858c.m155799m(clsM122173j)) {
                m122027d(type, List.class);
                m122027d(type, Set.class);
                m122027d(type, Map.class);
                m122027d(type, Collection.class);
                String str = "Platform " + clsM122173j;
                if (type instanceof ParameterizedType) {
                    str = str + " in " + type;
                }
                throw new IllegalArgumentException(str + " requires explicit JsonAdapter to be registered");
            }
            if (clsM122173j.isAnonymousClass()) {
                throw new IllegalArgumentException("Cannot serialize anonymous class " + clsM122173j.getName());
            }
            if (clsM122173j.isLocalClass()) {
                throw new IllegalArgumentException("Cannot serialize local class " + clsM122173j.getName());
            }
            if (clsM122173j.getEnclosingClass() != null && !Modifier.isStatic(clsM122173j.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize non-static nested class " + clsM122173j.getName());
            }
            if (Modifier.isAbstract(clsM122173j.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize abstract class " + clsM122173j.getName());
            }
            if (C37858c.m155798l(clsM122173j)) {
                throw new IllegalArgumentException("Cannot serialize Kotlin type " + clsM122173j.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
            }
            AbstractC30149c abstractC30149cM122023a = AbstractC30149c.m122023a(clsM122173j);
            TreeMap treeMap = new TreeMap();
            while (type != Object.class) {
                m122025b(c30166t, type, treeMap);
                type = C30170x.m122172i(type);
            }
            return new C30150d(abstractC30149cM122023a, treeMap).m122044j();
        }

        /* renamed from: b */
        public final void m122025b(C30166t c30166t, Type type, Map<String, b<?>> map) throws SecurityException {
            InterfaceC30153g interfaceC30153g;
            Class<?> clsM122173j = C30170x.m122173j(type);
            boolean zM155799m = C37858c.m155799m(clsM122173j);
            for (Field field : clsM122173j.getDeclaredFields()) {
                if (m122026c(zM155799m, field.getModifiers()) && ((interfaceC30153g = (InterfaceC30153g) field.getAnnotation(InterfaceC30153g.class)) == null || !interfaceC30153g.ignore())) {
                    Type typeM155807u = C37858c.m155807u(type, clsM122173j, field.getGenericType());
                    Set<? extends Annotation> setM155800n = C37858c.m155800n(field);
                    String name = field.getName();
                    AbstractC30154h<T> abstractC30154hM122124g = c30166t.m122124g(typeM155807u, setM155800n, name);
                    field.setAccessible(true);
                    String strM155802p = C37858c.m155802p(name, interfaceC30153g);
                    b<?> bVar = new b<>(strM155802p, field, abstractC30154hM122124g);
                    b<?> bVarPut = map.put(strM155802p, bVar);
                    if (bVarPut != null) {
                        throw new IllegalArgumentException("Conflicting fields:\n    " + bVarPut.f114641b + "\n    " + bVar.f114641b);
                    }
                }
            }
        }

        /* renamed from: c */
        public final boolean m122026c(boolean z11, int i11) {
            if (Modifier.isStatic(i11) || Modifier.isTransient(i11)) {
                return false;
            }
            if (!Modifier.isPublic(i11) && !Modifier.isProtected(i11) && z11) {
                return false;
            }
            return true;
        }

        /* renamed from: d */
        public final void m122027d(Type type, Class<?> cls) {
            Class<?> clsM122173j = C30170x.m122173j(type);
            if (!cls.isAssignableFrom(clsM122173j)) {
                return;
            }
            throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + clsM122173j.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.d$b */
    public static class b<T> {

        /* renamed from: a */
        public final String f114640a;

        /* renamed from: b */
        public final Field f114641b;

        /* renamed from: c */
        public final AbstractC30154h<T> f114642c;

        /* renamed from: a */
        public void m122028a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            this.f114641b.set(obj, this.f114642c.mo121129b(jsonReader));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m122029b(AbstractC30163q abstractC30163q, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            this.f114642c.mo121130m(abstractC30163q, this.f114641b.get(obj));
        }

        public b(String str, Field field, AbstractC30154h<T> abstractC30154h) {
            this.f114640a = str;
            this.f114641b = field;
            this.f114642c = abstractC30154h;
        }
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: b */
    public T mo121129b(JsonReader jsonReader) throws IOException, IllegalArgumentException {
        try {
            T tMo122024b = this.f114637a.mo122024b();
            try {
                jsonReader.mo121979h();
                while (jsonReader.mo121988q()) {
                    int iMo121995v0 = jsonReader.mo121995v0(this.f114639c);
                    if (iMo121995v0 == -1) {
                        jsonReader.mo121970A0();
                        jsonReader.mo121971B0();
                    } else {
                        this.f114638b[iMo121995v0].m122028a(jsonReader, tMo122024b);
                    }
                }
                jsonReader.mo121982j();
                return tMo122024b;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw C37858c.m155810x(e12);
        }
    }

    public String toString() {
        return "JsonAdapter(" + this.f114637a + ")";
    }

    public C30150d(AbstractC30149c<T> abstractC30149c, Map<String, b<?>> map) {
        this.f114637a = abstractC30149c;
        this.f114638b = (b[]) map.values().toArray(new b[map.size()]);
        this.f114639c = JsonReader.C30138b.m122000a((String[]) map.keySet().toArray(new String[map.size()]));
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: m */
    public void mo121130m(AbstractC30163q abstractC30163q, T t11) throws IOException, IllegalArgumentException {
        try {
            abstractC30163q.mo122078i();
            for (b<?> bVar : this.f114638b) {
                abstractC30163q.mo122079l0(bVar.f114640a);
                bVar.m122029b(abstractC30163q, t11);
            }
            abstractC30163q.mo122083v();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }
}
