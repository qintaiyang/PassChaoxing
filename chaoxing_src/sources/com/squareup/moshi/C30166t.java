package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30166t {

    /* renamed from: e */
    public static final List<AbstractC30154h.e> f114745e;

    /* renamed from: a */
    public final List<AbstractC30154h.e> f114746a;

    /* renamed from: b */
    public final int f114747b;

    /* renamed from: c */
    public final ThreadLocal<e> f114748c = new ThreadLocal<>();

    /* renamed from: d */
    public final Map<Object, AbstractC30154h<?>> f114749d = new LinkedHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.t$a */
    public class a implements AbstractC30154h.e {

        /* renamed from: a */
        public final /* synthetic */ Type f114750a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC30154h f114751b;

        public a(Type type, AbstractC30154h abstractC30154h) {
            this.f114750a = type;
            this.f114751b = abstractC30154h;
        }

        @Override // com.squareup.moshi.AbstractC30154h.e
        @Nullable
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
            if (set.isEmpty() && C37858c.m155785A(this.f114750a, type)) {
                return this.f114751b;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.t$b */
    public class b implements AbstractC30154h.e {

        /* renamed from: a */
        public final /* synthetic */ Type f114752a;

        /* renamed from: b */
        public final /* synthetic */ Class f114753b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC30154h f114754c;

        public b(Type type, Class cls, AbstractC30154h abstractC30154h) {
            this.f114752a = type;
            this.f114753b = cls;
            this.f114754c = abstractC30154h;
        }

        @Override // com.squareup.moshi.AbstractC30154h.e
        @Nullable
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
            if (C37858c.m155785A(this.f114752a, type) && set.size() == 1 && C37858c.m155797k(set, this.f114753b)) {
                return this.f114754c;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.t$c */
    public static final class c {

        /* renamed from: a */
        public final List<AbstractC30154h.e> f114755a = new ArrayList();

        /* renamed from: b */
        public int f114756b = 0;

        /* renamed from: a */
        public c m122129a(AbstractC30154h.e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("factory == null");
            }
            List<AbstractC30154h.e> list = this.f114755a;
            int i11 = this.f114756b;
            this.f114756b = i11 + 1;
            list.add(i11, eVar);
            return this;
        }

        /* renamed from: b */
        public c m122130b(Object obj) {
            if (obj != null) {
                return m122129a(C30146a.m122014d(obj));
            }
            throw new IllegalArgumentException("adapter == null");
        }

        /* renamed from: e */
        public c m122133e(AbstractC30154h.e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("factory == null");
            }
            this.f114755a.add(eVar);
            return this;
        }

        /* renamed from: f */
        public c m122134f(Object obj) {
            if (obj != null) {
                return m122133e(C30146a.m122014d(obj));
            }
            throw new IllegalArgumentException("adapter == null");
        }

        @CheckReturnValue
        /* renamed from: i */
        public C30166t m122137i() {
            return new C30166t(this);
        }

        /* renamed from: c */
        public <T> c m122131c(Type type, AbstractC30154h<T> abstractC30154h) {
            return m122129a(C30166t.m122118j(type, abstractC30154h));
        }

        /* renamed from: d */
        public <T> c m122132d(Type type, Class<? extends Annotation> cls, AbstractC30154h<T> abstractC30154h) {
            return m122129a(C30166t.m122119k(type, cls, abstractC30154h));
        }

        /* renamed from: g */
        public <T> c m122135g(Type type, AbstractC30154h<T> abstractC30154h) {
            return m122133e(C30166t.m122118j(type, abstractC30154h));
        }

        /* renamed from: h */
        public <T> c m122136h(Type type, Class<? extends Annotation> cls, AbstractC30154h<T> abstractC30154h) {
            return m122133e(C30166t.m122119k(type, cls, abstractC30154h));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.t$d */
    public static final class d<T> extends AbstractC30154h<T> {

        /* renamed from: a */
        public final Type f114757a;

        /* renamed from: b */
        @Nullable
        public final String f114758b;

        /* renamed from: c */
        public final Object f114759c;

        /* renamed from: d */
        @Nullable
        public AbstractC30154h<T> f114760d;

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: b */
        public T mo121129b(JsonReader jsonReader) throws IOException {
            AbstractC30154h<T> abstractC30154h = this.f114760d;
            if (abstractC30154h != null) {
                return abstractC30154h.mo121129b(jsonReader);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, T t11) throws IOException {
            AbstractC30154h<T> abstractC30154h = this.f114760d;
            if (abstractC30154h == null) {
                throw new IllegalStateException("JsonAdapter isn't ready");
            }
            abstractC30154h.mo121130m(abstractC30163q, t11);
        }

        public String toString() {
            AbstractC30154h<T> abstractC30154h = this.f114760d;
            return abstractC30154h != null ? abstractC30154h.toString() : super.toString();
        }

        public d(Type type, @Nullable String str, Object obj) {
            this.f114757a = type;
            this.f114758b = str;
            this.f114759c = obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.t$e */
    public final class e {

        /* renamed from: a */
        public final List<d<?>> f114761a = new ArrayList();

        /* renamed from: b */
        public final Deque<d<?>> f114762b = new ArrayDeque();

        /* renamed from: c */
        public boolean f114763c;

        public e() {
        }

        /* renamed from: a */
        public <T> void m122138a(AbstractC30154h<T> abstractC30154h) {
            this.f114762b.getLast().f114760d = abstractC30154h;
        }

        /* renamed from: b */
        public IllegalArgumentException m122139b(IllegalArgumentException illegalArgumentException) {
            if (!this.f114763c) {
                this.f114763c = true;
                if (this.f114762b.size() != 1 || this.f114762b.getFirst().f114758b != null) {
                    StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
                    Iterator<d<?>> itDescendingIterator = this.f114762b.descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        d<?> next = itDescendingIterator.next();
                        sb2.append("\nfor ");
                        sb2.append(next.f114757a);
                        if (next.f114758b != null) {
                            sb2.append(C34207e.f129636e);
                            sb2.append(next.f114758b);
                        }
                    }
                    return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
                }
            }
            return illegalArgumentException;
        }

        /* renamed from: c */
        public void m122140c(boolean z11) {
            this.f114762b.removeLast();
            if (this.f114762b.isEmpty()) {
                C30166t.this.f114748c.remove();
                if (z11) {
                    synchronized (C30166t.this.f114749d) {
                        try {
                            int size = this.f114761a.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                d<?> dVar = this.f114761a.get(i11);
                                AbstractC30154h<T> abstractC30154h = (AbstractC30154h) C30166t.this.f114749d.put(dVar.f114759c, dVar.f114760d);
                                if (abstractC30154h != 0) {
                                    dVar.f114760d = abstractC30154h;
                                    C30166t.this.f114749d.put(dVar.f114759c, abstractC30154h);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        /* renamed from: d */
        public <T> AbstractC30154h<T> m122141d(Type type, @Nullable String str, Object obj) {
            int size = this.f114761a.size();
            for (int i11 = 0; i11 < size; i11++) {
                d<?> dVar = this.f114761a.get(i11);
                if (dVar.f114759c.equals(obj)) {
                    this.f114762b.add(dVar);
                    AbstractC30154h<T> abstractC30154h = (AbstractC30154h<T>) dVar.f114760d;
                    return abstractC30154h != null ? abstractC30154h : dVar;
                }
            }
            d<?> dVar2 = new d<>(type, str, obj);
            this.f114761a.add(dVar2);
            this.f114762b.add(dVar2);
            return null;
        }
    }

    @CheckReturnValue
    /* renamed from: f */
    public <T> AbstractC30154h<T> m122123f(Type type, Set<? extends Annotation> set) {
        return m122124g(type, set, null);
    }

    @CheckReturnValue
    /* renamed from: h */
    public <T> AbstractC30154h<T> m122125h(Type type, Class<? extends Annotation>... clsArr) {
        if (clsArr.length == 1) {
            return m122122e(type, clsArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(clsArr.length);
        for (Class<? extends Annotation> cls : clsArr) {
            linkedHashSet.add(C30170x.m122167d(cls));
        }
        return m122123f(type, Collections.unmodifiableSet(linkedHashSet));
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        f114745e = arrayList;
        arrayList.add(C30168v.f114766a);
        arrayList.add(AbstractC30151e.f114643b);
        arrayList.add(C30165s.f114742c);
        arrayList.add(C30148b.f114623c);
        arrayList.add(C30167u.f114765a);
        arrayList.add(C30150d.f114636d);
    }

    /* renamed from: j */
    public static <T> AbstractC30154h.e m122118j(Type type, AbstractC30154h<T> abstractC30154h) {
        if (type == null) {
            throw new IllegalArgumentException("type == null");
        }
        if (abstractC30154h != null) {
            return new a(type, abstractC30154h);
        }
        throw new IllegalArgumentException("jsonAdapter == null");
    }

    /* renamed from: k */
    public static <T> AbstractC30154h.e m122119k(Type type, Class<? extends Annotation> cls, AbstractC30154h<T> abstractC30154h) {
        if (type == null) {
            throw new IllegalArgumentException("type == null");
        }
        if (cls == null) {
            throw new IllegalArgumentException("annotation == null");
        }
        if (abstractC30154h == null) {
            throw new IllegalArgumentException("jsonAdapter == null");
        }
        if (cls.isAnnotationPresent(InterfaceC30156j.class)) {
            if (cls.getDeclaredMethods().length <= 0) {
                return new b(type, cls, abstractC30154h);
            }
            throw new IllegalArgumentException("Use JsonAdapter.Factory for annotations with elements");
        }
        throw new IllegalArgumentException(cls + " does not have @JsonQualifier");
    }

    @CheckReturnValue
    /* renamed from: c */
    public <T> AbstractC30154h<T> m122120c(Class<T> cls) {
        return m122123f(cls, C37858c.f139795a);
    }

    @CheckReturnValue
    /* renamed from: d */
    public <T> AbstractC30154h<T> m122121d(Type type) {
        return m122123f(type, C37858c.f139795a);
    }

    @CheckReturnValue
    /* renamed from: e */
    public <T> AbstractC30154h<T> m122122e(Type type, Class<? extends Annotation> cls) {
        if (cls != null) {
            return m122123f(type, Collections.singleton(C30170x.m122167d(cls)));
        }
        throw new NullPointerException("annotationType == null");
    }

    @CheckReturnValue
    /* renamed from: g */
    public <T> AbstractC30154h<T> m122124g(Type type, Set<? extends Annotation> set, @Nullable String str) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeM155806t = C37858c.m155806t(C37858c.m155788b(type));
        Object objM122126i = m122126i(typeM155806t, set);
        synchronized (this.f114749d) {
            try {
                AbstractC30154h<T> abstractC30154h = (AbstractC30154h) this.f114749d.get(objM122126i);
                if (abstractC30154h != null) {
                    return abstractC30154h;
                }
                e eVar = this.f114748c.get();
                if (eVar == null) {
                    eVar = new e();
                    this.f114748c.set(eVar);
                }
                AbstractC30154h<T> abstractC30154hM122141d = eVar.m122141d(typeM155806t, str, objM122126i);
                try {
                    if (abstractC30154hM122141d != null) {
                        return abstractC30154hM122141d;
                    }
                    try {
                        int size = this.f114746a.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            AbstractC30154h<T> abstractC30154h2 = (AbstractC30154h<T>) this.f114746a.get(i11).mo122017a(typeM155806t, set, this);
                            if (abstractC30154h2 != null) {
                                eVar.m122138a(abstractC30154h2);
                                eVar.m122140c(true);
                                return abstractC30154h2;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + C37858c.m155811y(typeM155806t, set));
                    } catch (IllegalArgumentException e11) {
                        throw eVar.m122139b(e11);
                    }
                } finally {
                    eVar.m122140c(false);
                }
            } finally {
            }
        }
    }

    @CheckReturnValue
    /* renamed from: l */
    public c m122127l() {
        c cVar = new c();
        int i11 = this.f114747b;
        for (int i12 = 0; i12 < i11; i12++) {
            cVar.m122129a(this.f114746a.get(i12));
        }
        int size = this.f114746a.size() - f114745e.size();
        for (int i13 = this.f114747b; i13 < size; i13++) {
            cVar.m122133e(this.f114746a.get(i13));
        }
        return cVar;
    }

    @CheckReturnValue
    /* renamed from: m */
    public <T> AbstractC30154h<T> m122128m(AbstractC30154h.e eVar, Type type, Set<? extends Annotation> set) {
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeM155806t = C37858c.m155806t(C37858c.m155788b(type));
        int iIndexOf = this.f114746a.indexOf(eVar);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Unable to skip past unknown factory " + eVar);
        }
        int size = this.f114746a.size();
        for (int i11 = iIndexOf + 1; i11 < size; i11++) {
            AbstractC30154h<T> abstractC30154h = (AbstractC30154h<T>) this.f114746a.get(i11).mo122017a(typeM155806t, set, this);
            if (abstractC30154h != null) {
                return abstractC30154h;
            }
        }
        throw new IllegalArgumentException("No next JsonAdapter for " + C37858c.m155811y(typeM155806t, set));
    }

    public C30166t(c cVar) {
        int size = cVar.f114755a.size();
        List<AbstractC30154h.e> list = f114745e;
        ArrayList arrayList = new ArrayList(size + list.size());
        arrayList.addAll(cVar.f114755a);
        arrayList.addAll(list);
        this.f114746a = Collections.unmodifiableList(arrayList);
        this.f114747b = cVar.f114756b;
    }

    /* renamed from: i */
    public final Object m122126i(Type type, Set<? extends Annotation> set) {
        if (set.isEmpty()) {
            return type;
        }
        return Arrays.asList(type, set);
    }
}
