package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.AbstractC26866i;
import com.google.gson.C26943m;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.AbstractC26927e;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C26874b;
import com.google.gson.internal.C26933k;
import com.google.gson.internal.InterfaceC26929g;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class MapTypeAdapterFactory implements InterfaceC26948r {

    /* renamed from: a */
    public final C26874b f101313a;

    /* renamed from: b */
    public final boolean f101314b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: a */
        public final TypeAdapter<K> f101315a;

        /* renamed from: b */
        public final TypeAdapter<V> f101316b;

        /* renamed from: c */
        public final InterfaceC26929g<? extends Map<K, V>> f101317c;

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, InterfaceC26929g<? extends Map<K, V>> interfaceC26929g) {
            this.f101315a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f101316b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f101317c = interfaceC26929g;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo18838i(C3033c c3033c, Map<K, V> map) throws IOException {
            if (map == null) {
                c3033c.mo4761o0();
                return;
            }
            if (!MapTypeAdapterFactory.this.f101314b) {
                c3033c.mo4757j();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c3033c.mo4759m0(String.valueOf(entry.getKey()));
                    this.f101316b.mo18838i(c3033c, entry.getValue());
                }
                c3033c.mo4770v();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i11 = 0;
            boolean z11 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC26866i abstractC26866iM107963h = this.f101315a.m107963h(entry2.getKey());
                arrayList.add(abstractC26866iM107963h);
                arrayList2.add(entry2.getValue());
                z11 |= abstractC26866iM107963h.m108034x() || abstractC26866iM107963h.m108036z();
            }
            if (!z11) {
                c3033c.mo4757j();
                int size = arrayList.size();
                while (i11 < size) {
                    c3033c.mo4759m0(m108104j((AbstractC26866i) arrayList.get(i11)));
                    this.f101316b.mo18838i(c3033c, arrayList2.get(i11));
                    i11++;
                }
                c3033c.mo4770v();
                return;
            }
            c3033c.mo4756i();
            int size2 = arrayList.size();
            while (i11 < size2) {
                c3033c.mo4756i();
                C26933k.m108240b((AbstractC26866i) arrayList.get(i11), c3033c);
                this.f101316b.mo18838i(c3033c, arrayList2.get(i11));
                c3033c.mo4764q();
                i11++;
            }
            c3033c.mo4764q();
        }

        /* renamed from: j */
        public final String m108104j(AbstractC26866i abstractC26866i) {
            if (abstractC26866i.m108029A()) {
                C26943m c26943mM108033r = abstractC26866i.m108033r();
                if (c26943mM108033r.m108280F()) {
                    return String.valueOf(c26943mM108033r.mo108025t());
                }
                if (c26943mM108033r.m108279C()) {
                    return Boolean.toString(c26943mM108033r.mo108018e());
                }
                if (c26943mM108033r.m108281G()) {
                    return c26943mM108033r.mo108027w();
                }
                throw new AssertionError();
            }
            if (abstractC26866i.m108035y()) {
                return "null";
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<K, V> mo18837e(C3031a c3031a) throws IOException {
            JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
            if (jsonTokenMo4741y0 == JsonToken.NULL) {
                c3031a.mo4736u0();
                return null;
            }
            Map<K, V> mapConstruct = this.f101317c.construct();
            if (jsonTokenMo4741y0 == JsonToken.BEGIN_ARRAY) {
                c3031a.mo4720g();
                while (c3031a.mo4723i0()) {
                    c3031a.mo4720g();
                    K kMo18837e = this.f101315a.mo18837e(c3031a);
                    if (mapConstruct.put(kMo18837e, this.f101316b.mo18837e(c3031a)) == null) {
                        c3031a.mo4731q();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + kMo18837e);
                    }
                }
                c3031a.mo4731q();
                return mapConstruct;
            }
            c3031a.mo4721h();
            while (c3031a.mo4723i0()) {
                AbstractC26927e.f101460a.mo4743a(c3031a);
                K kMo18837e2 = this.f101315a.mo18837e(c3031a);
                if (mapConstruct.put(kMo18837e2, this.f101316b.mo18837e(c3031a)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + kMo18837e2);
                }
            }
            c3031a.mo4737v();
            return mapConstruct;
        }
    }

    /* renamed from: b */
    public final TypeAdapter<?> m108103b(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f101399f : gson.m107937t(C2815a.m2961c(type));
    }

    public MapTypeAdapterFactory(C26874b c26874b, boolean z11) {
        this.f101313a = c26874b;
        this.f101314b = z11;
    }

    @Override // com.google.gson.InterfaceC26948r
    /* renamed from: a */
    public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) throws NoSuchMethodException, SecurityException {
        Type typeM2969g = c2815a.m2969g();
        Class<? super T> clsM2968f = c2815a.m2968f();
        if (!Map.class.isAssignableFrom(clsM2968f)) {
            return null;
        }
        Type[] typeArrM108046j = C$Gson$Types.m108046j(typeM2969g, clsM2968f);
        return new Adapter(gson, typeArrM108046j[0], m108103b(gson, typeArrM108046j[0]), typeArrM108046j[1], gson.m107937t(C2815a.m2961c(typeArrM108046j[1])), this.f101313a.m108086b(c2815a));
    }
}
