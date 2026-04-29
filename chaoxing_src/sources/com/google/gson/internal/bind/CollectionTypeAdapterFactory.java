package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C26874b;
import com.google.gson.internal.InterfaceC26929g;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class CollectionTypeAdapterFactory implements InterfaceC26948r {

    /* renamed from: a */
    public final C26874b f101302a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Adapter<E> extends TypeAdapter<Collection<E>> {

        /* renamed from: a */
        public final TypeAdapter<E> f101303a;

        /* renamed from: b */
        public final InterfaceC26929g<? extends Collection<E>> f101304b;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo18838i(C3033c c3033c, Collection<E> collection) throws IOException {
            if (collection == null) {
                c3033c.mo4761o0();
                return;
            }
            c3033c.mo4756i();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f101303a.mo18838i(c3033c, it.next());
            }
            c3033c.mo4764q();
        }

        public Adapter(Gson gson, Type type, TypeAdapter<E> typeAdapter, InterfaceC26929g<? extends Collection<E>> interfaceC26929g) {
            this.f101303a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f101304b = interfaceC26929g;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Collection<E> mo18837e(C3031a c3031a) throws IOException {
            if (c3031a.mo4741y0() == JsonToken.NULL) {
                c3031a.mo4736u0();
                return null;
            }
            Collection<E> collectionConstruct = this.f101304b.construct();
            c3031a.mo4720g();
            while (c3031a.mo4723i0()) {
                collectionConstruct.add(this.f101303a.mo18837e(c3031a));
            }
            c3031a.mo4731q();
            return collectionConstruct;
        }
    }

    public CollectionTypeAdapterFactory(C26874b c26874b) {
        this.f101302a = c26874b;
    }

    @Override // com.google.gson.InterfaceC26948r
    /* renamed from: a */
    public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
        Type typeM2969g = c2815a.m2969g();
        Class<? super T> clsM2968f = c2815a.m2968f();
        if (!Collection.class.isAssignableFrom(clsM2968f)) {
            return null;
        }
        Type typeM108044h = C$Gson$Types.m108044h(typeM2969g, clsM2968f);
        return new Adapter(gson, typeM108044h, gson.m107937t(C2815a.m2961c(typeM108044h)), this.f101302a.m108086b(c2815a));
    }
}
