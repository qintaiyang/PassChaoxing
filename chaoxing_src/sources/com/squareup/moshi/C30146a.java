package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30146a implements AbstractC30154h.e {

    /* renamed from: a */
    public final List<f> f114597a;

    /* renamed from: b */
    public final List<f> f114598b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.a$a */
    public class a extends AbstractC30154h<Object> {

        /* renamed from: a */
        public final /* synthetic */ f f114599a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC30154h f114600b;

        /* renamed from: c */
        public final /* synthetic */ C30166t f114601c;

        /* renamed from: d */
        public final /* synthetic */ f f114602d;

        /* renamed from: e */
        public final /* synthetic */ Set f114603e;

        /* renamed from: f */
        public final /* synthetic */ Type f114604f;

        public a(f fVar, AbstractC30154h abstractC30154h, C30166t c30166t, f fVar2, Set set, Type type) {
            this.f114599a = fVar;
            this.f114600b = abstractC30154h;
            this.f114601c = c30166t;
            this.f114602d = fVar2;
            this.f114603e = set;
            this.f114604f = type;
        }

        @Override // com.squareup.moshi.AbstractC30154h
        @Nullable
        /* renamed from: b */
        public Object mo121129b(JsonReader jsonReader) throws IOException {
            f fVar = this.f114602d;
            if (fVar == null) {
                return this.f114600b.mo121129b(jsonReader);
            }
            if (!fVar.f114622g && jsonReader.mo121989q0() == JsonReader.Token.NULL) {
                jsonReader.mo121984m0();
                return null;
            }
            try {
                return this.f114602d.mo122020b(this.f114601c, jsonReader);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new JsonDataException(cause + " at " + jsonReader.getPath(), cause);
            }
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, @Nullable Object obj) throws IOException {
            f fVar = this.f114599a;
            if (fVar == null) {
                this.f114600b.mo121130m(abstractC30163q, obj);
                return;
            }
            if (!fVar.f114622g && obj == null) {
                abstractC30163q.mo122080m0();
                return;
            }
            try {
                fVar.mo122018e(this.f114601c, abstractC30163q, obj);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new JsonDataException(cause + " at " + abstractC30163q.getPath(), cause);
            }
        }

        public String toString() {
            return "JsonAdapter" + this.f114603e + "(" + this.f114604f + ")";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.a$c */
    public class c extends f {

        /* renamed from: h */
        public AbstractC30154h<Object> f114606h;

        /* renamed from: i */
        public final /* synthetic */ Type[] f114607i;

        /* renamed from: j */
        public final /* synthetic */ Type f114608j;

        /* renamed from: k */
        public final /* synthetic */ Set f114609k;

        /* renamed from: l */
        public final /* synthetic */ Set f114610l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Type type, Set set, Object obj, Method method, int i11, int i12, boolean z11, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i11, i12, z11);
            this.f114607i = typeArr;
            this.f114608j = type2;
            this.f114609k = set2;
            this.f114610l = set3;
        }

        @Override // com.squareup.moshi.C30146a.f
        /* renamed from: a */
        public void mo122019a(C30166t c30166t, AbstractC30154h.e eVar) {
            AbstractC30154h<Object> abstractC30154hM122123f;
            super.mo122019a(c30166t, eVar);
            if (C30170x.m122168e(this.f114607i[0], this.f114608j) && this.f114609k.equals(this.f114610l)) {
                abstractC30154hM122123f = c30166t.m122128m(eVar, this.f114608j, this.f114610l);
            } else {
                abstractC30154hM122123f = c30166t.m122123f(this.f114608j, this.f114610l);
            }
            this.f114606h = abstractC30154hM122123f;
        }

        @Override // com.squareup.moshi.C30146a.f
        /* renamed from: e */
        public void mo122018e(C30166t c30166t, AbstractC30163q abstractC30163q, @Nullable Object obj) throws IOException, InvocationTargetException {
            this.f114606h.mo121130m(abstractC30163q, m122021c(obj));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.a$e */
    public class e extends f {

        /* renamed from: h */
        public AbstractC30154h<Object> f114611h;

        /* renamed from: i */
        public final /* synthetic */ Type[] f114612i;

        /* renamed from: j */
        public final /* synthetic */ Type f114613j;

        /* renamed from: k */
        public final /* synthetic */ Set f114614k;

        /* renamed from: l */
        public final /* synthetic */ Set f114615l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Type type, Set set, Object obj, Method method, int i11, int i12, boolean z11, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i11, i12, z11);
            this.f114612i = typeArr;
            this.f114613j = type2;
            this.f114614k = set2;
            this.f114615l = set3;
        }

        @Override // com.squareup.moshi.C30146a.f
        /* renamed from: b */
        public Object mo122020b(C30166t c30166t, JsonReader jsonReader) throws IOException, InvocationTargetException {
            return m122021c(this.f114611h.mo121129b(jsonReader));
        }

        @Override // com.squareup.moshi.C30146a.f
        /* renamed from: a */
        public void mo122019a(C30166t c30166t, AbstractC30154h.e eVar) {
            AbstractC30154h<Object> abstractC30154hM122123f;
            super.mo122019a(c30166t, eVar);
            if (C30170x.m122168e(this.f114612i[0], this.f114613j) && this.f114614k.equals(this.f114615l)) {
                abstractC30154hM122123f = c30166t.m122128m(eVar, this.f114612i[0], this.f114614k);
            } else {
                abstractC30154hM122123f = c30166t.m122123f(this.f114612i[0], this.f114614k);
            }
            this.f114611h = abstractC30154hM122123f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.a$f */
    public static abstract class f {

        /* renamed from: a */
        public final Type f114616a;

        /* renamed from: b */
        public final Set<? extends Annotation> f114617b;

        /* renamed from: c */
        public final Object f114618c;

        /* renamed from: d */
        public final Method f114619d;

        /* renamed from: e */
        public final int f114620e;

        /* renamed from: f */
        public final AbstractC30154h<?>[] f114621f;

        /* renamed from: g */
        public final boolean f114622g;

        /* renamed from: a */
        public void mo122019a(C30166t c30166t, AbstractC30154h.e eVar) {
            if (this.f114621f.length > 0) {
                Type[] genericParameterTypes = this.f114619d.getGenericParameterTypes();
                Annotation[][] parameterAnnotations = this.f114619d.getParameterAnnotations();
                int length = genericParameterTypes.length;
                for (int i11 = this.f114620e; i11 < length; i11++) {
                    Type type = ((ParameterizedType) genericParameterTypes[i11]).getActualTypeArguments()[0];
                    Set<? extends Annotation> setM155801o = C37858c.m155801o(parameterAnnotations[i11]);
                    this.f114621f[i11 - this.f114620e] = (C30170x.m122168e(this.f114616a, type) && this.f114617b.equals(setM155801o)) ? c30166t.m122128m(eVar, type, setM155801o) : c30166t.m122123f(type, setM155801o);
                }
            }
        }

        @Nullable
        /* renamed from: b */
        public Object mo122020b(C30166t c30166t, JsonReader jsonReader) throws IOException, InvocationTargetException {
            throw new AssertionError();
        }

        @Nullable
        /* renamed from: c */
        public Object m122021c(@Nullable Object obj) throws InvocationTargetException {
            AbstractC30154h<?>[] abstractC30154hArr = this.f114621f;
            Object[] objArr = new Object[abstractC30154hArr.length + 1];
            objArr[0] = obj;
            System.arraycopy(abstractC30154hArr, 0, objArr, 1, abstractC30154hArr.length);
            try {
                return this.f114619d.invoke(this.f114618c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        /* renamed from: d */
        public Object m122022d(@Nullable Object obj, @Nullable Object obj2) throws InvocationTargetException {
            AbstractC30154h<?>[] abstractC30154hArr = this.f114621f;
            Object[] objArr = new Object[abstractC30154hArr.length + 2];
            objArr[0] = obj;
            objArr[1] = obj2;
            System.arraycopy(abstractC30154hArr, 0, objArr, 2, abstractC30154hArr.length);
            try {
                return this.f114619d.invoke(this.f114618c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        /* renamed from: e */
        public void mo122018e(C30166t c30166t, AbstractC30163q abstractC30163q, @Nullable Object obj) throws IOException, InvocationTargetException {
            throw new AssertionError();
        }

        public f(Type type, Set<? extends Annotation> set, Object obj, Method method, int i11, int i12, boolean z11) {
            this.f114616a = C37858c.m155788b(type);
            this.f114617b = set;
            this.f114618c = obj;
            this.f114619d = method;
            this.f114620e = i12;
            this.f114621f = new AbstractC30154h[i11 - i12];
            this.f114622g = z11;
        }
    }

    /* renamed from: b */
    public static f m122012b(Object obj, Method method) throws SecurityException {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Set<? extends Annotation> setM155800n = C37858c.m155800n(method);
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 1 && genericParameterTypes[0] == JsonReader.class && genericReturnType != cls && m122015e(1, genericParameterTypes)) {
            return new d(genericReturnType, setM155800n, obj, method, genericParameterTypes.length, 1, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            return new e(genericReturnType, setM155800n, obj, method, genericParameterTypes.length, 1, C37858c.m155794h(parameterAnnotations[0]), genericParameterTypes, genericReturnType, C37858c.m155801o(parameterAnnotations[0]), setM155800n);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
    }

    /* renamed from: e */
    public static boolean m122015e(int i11, Type[] typeArr) {
        int length = typeArr.length;
        while (i11 < length) {
            Type type = typeArr[i11];
            if (!(type instanceof ParameterizedType) || ((ParameterizedType) type).getRawType() != AbstractC30154h.class) {
                return false;
            }
            i11++;
        }
        return true;
    }

    /* renamed from: f */
    public static f m122016f(Object obj, Method method) throws SecurityException {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 2 && genericParameterTypes[0] == AbstractC30163q.class && genericReturnType == cls && m122015e(2, genericParameterTypes)) {
            return new b(genericParameterTypes[1], C37858c.m155801o(parameterAnnotations[1]), obj, method, genericParameterTypes.length, 2, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            Set<? extends Annotation> setM155800n = C37858c.m155800n(method);
            Set<? extends Annotation> setM155801o = C37858c.m155801o(parameterAnnotations[0]);
            return new c(genericParameterTypes[0], setM155801o, obj, method, genericParameterTypes.length, 1, C37858c.m155794h(parameterAnnotations[0]), genericParameterTypes, genericReturnType, setM155801o, setM155800n);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.a$b */
    public class b extends f {
        public b(Type type, Set set, Object obj, Method method, int i11, int i12, boolean z11) {
            super(type, set, obj, method, i11, i12, z11);
        }

        @Override // com.squareup.moshi.C30146a.f
        /* renamed from: e */
        public void mo122018e(C30166t c30166t, AbstractC30163q abstractC30163q, @Nullable Object obj) throws IOException, InvocationTargetException {
            m122022d(abstractC30163q, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.a$d */
    public class d extends f {
        public d(Type type, Set set, Object obj, Method method, int i11, int i12, boolean z11) {
            super(type, set, obj, method, i11, i12, z11);
        }

        @Override // com.squareup.moshi.C30146a.f
        /* renamed from: b */
        public Object mo122020b(C30166t c30166t, JsonReader jsonReader) throws IOException, InvocationTargetException {
            return m122021c(jsonReader);
        }
    }

    /* renamed from: d */
    public static C30146a m122014d(Object obj) throws SecurityException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(InterfaceC30169w.class)) {
                    f fVarM122016f = m122016f(obj, method);
                    f fVarM122013c = m122013c(arrayList, fVarM122016f.f114616a, fVarM122016f.f114617b);
                    if (fVarM122013c != null) {
                        throw new IllegalArgumentException("Conflicting @ToJson methods:\n    " + fVarM122013c.f114619d + "\n    " + fVarM122016f.f114619d);
                    }
                    arrayList.add(fVarM122016f);
                }
                if (method.isAnnotationPresent(InterfaceC30152f.class)) {
                    f fVarM122012b = m122012b(obj, method);
                    f fVarM122013c2 = m122013c(arrayList2, fVarM122012b.f114616a, fVarM122012b.f114617b);
                    if (fVarM122013c2 != null) {
                        throw new IllegalArgumentException("Conflicting @FromJson methods:\n    " + fVarM122013c2.f114619d + "\n    " + fVarM122012b.f114619d);
                    }
                    arrayList2.add(fVarM122012b);
                }
            }
        }
        if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return new C30146a(arrayList, arrayList2);
        }
        throw new IllegalArgumentException("Expected at least one @ToJson or @FromJson method on " + obj.getClass().getName());
    }

    @Override // com.squareup.moshi.AbstractC30154h.e
    @Nullable
    /* renamed from: a */
    public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
        f fVarM122013c = m122013c(this.f114597a, type, set);
        f fVarM122013c2 = m122013c(this.f114598b, type, set);
        AbstractC30154h abstractC30154hM122128m = null;
        if (fVarM122013c == null && fVarM122013c2 == null) {
            return null;
        }
        if (fVarM122013c == null || fVarM122013c2 == null) {
            try {
                abstractC30154hM122128m = c30166t.m122128m(this, type, set);
            } catch (IllegalArgumentException e11) {
                throw new IllegalArgumentException("No " + (fVarM122013c == null ? "@ToJson" : "@FromJson") + " adapter for " + C37858c.m155811y(type, set), e11);
            }
        }
        AbstractC30154h abstractC30154h = abstractC30154hM122128m;
        if (fVarM122013c != null) {
            fVarM122013c.mo122019a(c30166t, this);
        }
        if (fVarM122013c2 != null) {
            fVarM122013c2.mo122019a(c30166t, this);
        }
        return new a(fVarM122013c, abstractC30154h, c30166t, fVarM122013c2, set, type);
    }

    public C30146a(List<f> list, List<f> list2) {
        this.f114597a = list;
        this.f114598b = list2;
    }

    @Nullable
    /* renamed from: c */
    public static f m122013c(List<f> list, Type type, Set<? extends Annotation> set) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = list.get(i11);
            if (C30170x.m122168e(fVar.f114616a, type) && fVar.f114617b.equals(set)) {
                return fVar;
            }
        }
        return null;
    }
}
