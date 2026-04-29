package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30151e<C extends Collection<T>, T> extends AbstractC30154h<C> {

    /* renamed from: b */
    public static final AbstractC30154h.e f114643b = new a();

    /* renamed from: a */
    public final AbstractC30154h<T> f114644a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.e$b */
    public class b extends AbstractC30151e<Collection<T>, T> {
        public b(AbstractC30154h abstractC30154h) {
            super(abstractC30154h, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.moshi.AbstractC30151e, com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public /* bridge */ /* synthetic */ void mo121130m(AbstractC30163q abstractC30163q, Object obj) throws IOException {
            super.mo121130m(abstractC30163q, (Collection) obj);
        }

        @Override // com.squareup.moshi.AbstractC30151e
        /* renamed from: r */
        public Collection<T> mo122033r() {
            return new ArrayList();
        }

        @Override // com.squareup.moshi.AbstractC30151e, com.squareup.moshi.AbstractC30154h
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Object mo121129b(JsonReader jsonReader) throws IOException {
            return super.mo121129b(jsonReader);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.e$c */
    public class c extends AbstractC30151e<Set<T>, T> {
        public c(AbstractC30154h abstractC30154h) {
            super(abstractC30154h, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.moshi.AbstractC30151e, com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public /* bridge */ /* synthetic */ void mo121130m(AbstractC30163q abstractC30163q, Object obj) throws IOException {
            super.mo121130m(abstractC30163q, (Collection) obj);
        }

        @Override // com.squareup.moshi.AbstractC30151e
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public Set<T> mo122033r() {
            return new LinkedHashSet();
        }

        @Override // com.squareup.moshi.AbstractC30151e, com.squareup.moshi.AbstractC30154h
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Object mo121129b(JsonReader jsonReader) throws IOException {
            return super.mo121129b(jsonReader);
        }
    }

    public /* synthetic */ AbstractC30151e(AbstractC30154h abstractC30154h, a aVar) {
        this(abstractC30154h);
    }

    /* renamed from: r */
    public abstract C mo122033r();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.e$a */
    public class a implements AbstractC30154h.e {
        @Override // com.squareup.moshi.AbstractC30154h.e
        @Nullable
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
            Class<?> clsM122173j = C30170x.m122173j(type);
            if (!set.isEmpty()) {
                return null;
            }
            if (clsM122173j != List.class && clsM122173j != Collection.class) {
                if (clsM122173j != Set.class) {
                    return null;
                }
                return AbstractC30151e.m122031s(type, c30166t).m122044j();
            }
            return AbstractC30151e.m122030q(type, c30166t).m122044j();
        }
    }

    public AbstractC30151e(AbstractC30154h<T> abstractC30154h) {
        this.f114644a = abstractC30154h;
    }

    /* renamed from: q */
    public static <T> AbstractC30154h<Collection<T>> m122030q(Type type, C30166t c30166t) {
        return new b(c30166t.m122121d(C30170x.m122166c(type, Collection.class)));
    }

    /* renamed from: s */
    public static <T> AbstractC30154h<Set<T>> m122031s(Type type, C30166t c30166t) {
        return new c(c30166t.m122121d(C30170x.m122166c(type, Collection.class)));
    }

    public String toString() {
        return this.f114644a + ".collection()";
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C mo121129b(JsonReader jsonReader) throws IOException {
        C c11 = (C) mo122033r();
        jsonReader.mo121978g();
        while (jsonReader.mo121988q()) {
            c11.add(this.f114644a.mo121129b(jsonReader));
        }
        jsonReader.mo121980i();
        return c11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q abstractC30163q, C c11) throws IOException {
        abstractC30163q.mo122077g();
        Iterator it = c11.iterator();
        while (it.hasNext()) {
            this.f114644a.mo121130m(abstractC30163q, it.next());
        }
        abstractC30163q.mo122081p();
    }
}
