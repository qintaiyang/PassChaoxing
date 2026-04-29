package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30165s<K, V> extends AbstractC30154h<Map<K, V>> {

    /* renamed from: c */
    public static final AbstractC30154h.e f114742c = new a();

    /* renamed from: a */
    public final AbstractC30154h<K> f114743a;

    /* renamed from: b */
    public final AbstractC30154h<V> f114744b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.s$a */
    public class a implements AbstractC30154h.e {
        @Override // com.squareup.moshi.AbstractC30154h.e
        @Nullable
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
            Class<?> clsM122173j;
            if (!set.isEmpty() || (clsM122173j = C30170x.m122173j(type)) != Map.class) {
                return null;
            }
            Type[] typeArrM122175l = C30170x.m122175l(type, clsM122173j);
            return new C30165s(c30166t, typeArrM122175l[0], typeArrM122175l[1]).m122044j();
        }
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Map<K, V> mo121129b(JsonReader jsonReader) throws IOException {
        LinkedHashTreeMap linkedHashTreeMap = new LinkedHashTreeMap();
        jsonReader.mo121979h();
        while (jsonReader.mo121988q()) {
            jsonReader.mo121991s0();
            K kMo121129b = this.f114743a.mo121129b(jsonReader);
            V vMo121129b = this.f114744b.mo121129b(jsonReader);
            V vPut = linkedHashTreeMap.put(kMo121129b, vMo121129b);
            if (vPut != null) {
                throw new JsonDataException("Map key '" + kMo121129b + "' has multiple values at path " + jsonReader.getPath() + ": " + vPut + " and " + vMo121129b);
            }
        }
        jsonReader.mo121982j();
        return linkedHashTreeMap;
    }

    public String toString() {
        return "JsonAdapter(" + this.f114743a + "=" + this.f114744b + ")";
    }

    public C30165s(C30166t c30166t, Type type, Type type2) {
        this.f114743a = c30166t.m122121d(type);
        this.f114744b = c30166t.m122121d(type2);
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q abstractC30163q, Map<K, V> map) throws IOException {
        abstractC30163q.mo122078i();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                abstractC30163q.m122106p0();
                this.f114743a.mo121130m(abstractC30163q, entry.getKey());
                this.f114744b.mo121130m(abstractC30163q, entry.getValue());
            } else {
                throw new JsonDataException("Map key is null at " + abstractC30163q.getPath());
            }
        }
        abstractC30163q.mo122083v();
    }
}
