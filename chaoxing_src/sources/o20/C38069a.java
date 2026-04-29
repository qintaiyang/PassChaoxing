package o20;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC35383i;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36572l;
import kotlin.reflect.InterfaceC36576p;
import kotlin.reflect.KParameter;
import n20.C37858c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38069a<T> extends AbstractC30154h<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35738i<T> f140587a;

    /* renamed from: b */
    @NotNull
    public final List<a<T, Object>> f140588b;

    /* renamed from: c */
    @NotNull
    public final List<a<T, Object>> f140589c;

    /* renamed from: d */
    @NotNull
    public final JsonReader.C30138b f140590d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o20.a$a */
    public static final class a<K, P> {

        /* renamed from: a */
        @NotNull
        public final String f140591a;

        /* renamed from: b */
        @NotNull
        public final AbstractC30154h<P> f140592b;

        /* renamed from: c */
        @NotNull
        public final InterfaceC36576p<K, P> f140593c;

        /* renamed from: d */
        @Nullable
        public final KParameter f140594d;

        /* renamed from: e */
        public final int f140595e;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C35645f0.m144267g(this.f140591a, aVar.f140591a) && C35645f0.m144267g(this.f140592b, aVar.f140592b) && C35645f0.m144267g(this.f140593c, aVar.f140593c) && C35645f0.m144267g(this.f140594d, aVar.f140594d) && this.f140595e == aVar.f140595e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String jsonName, @NotNull AbstractC30154h<P> adapter, @NotNull InterfaceC36576p<K, ? extends P> property, @Nullable KParameter kParameter, int i11) {
            C35645f0.m144276p(jsonName, "jsonName");
            C35645f0.m144276p(adapter, "adapter");
            C35645f0.m144276p(property, "property");
            this.f140591a = jsonName;
            this.f140592b = adapter;
            this.f140593c = property;
            this.f140594d = kParameter;
            this.f140595e = i11;
        }

        /* renamed from: g */
        public static /* synthetic */ a m156752g(a aVar, String str, AbstractC30154h abstractC30154h, InterfaceC36576p interfaceC36576p, KParameter kParameter, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = aVar.f140591a;
            }
            if ((i12 & 2) != 0) {
                abstractC30154h = aVar.f140592b;
            }
            if ((i12 & 4) != 0) {
                interfaceC36576p = aVar.f140593c;
            }
            if ((i12 & 8) != 0) {
                kParameter = aVar.f140594d;
            }
            if ((i12 & 16) != 0) {
                i11 = aVar.f140595e;
            }
            int i13 = i11;
            InterfaceC36576p interfaceC36576p2 = interfaceC36576p;
            return aVar.m156758f(str, abstractC30154h, interfaceC36576p2, kParameter, i13);
        }

        @NotNull
        /* renamed from: a */
        public final String m156753a() {
            return this.f140591a;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC30154h<P> m156754b() {
            return this.f140592b;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC36576p<K, P> m156755c() {
            return this.f140593c;
        }

        @Nullable
        /* renamed from: d */
        public final KParameter m156756d() {
            return this.f140594d;
        }

        /* renamed from: e */
        public final int m156757e() {
            return this.f140595e;
        }

        @NotNull
        /* renamed from: f */
        public final a<K, P> m156758f(@NotNull String jsonName, @NotNull AbstractC30154h<P> adapter, @NotNull InterfaceC36576p<K, ? extends P> property, @Nullable KParameter kParameter, int i11) {
            C35645f0.m144276p(jsonName, "jsonName");
            C35645f0.m144276p(adapter, "adapter");
            C35645f0.m144276p(property, "property");
            return new a<>(jsonName, adapter, property, kParameter, i11);
        }

        /* renamed from: h */
        public final P m156759h(K k11) {
            return this.f140593c.get(k11);
        }

        public int hashCode() {
            int iHashCode = ((((this.f140591a.hashCode() * 31) + this.f140592b.hashCode()) * 31) + this.f140593c.hashCode()) * 31;
            KParameter kParameter = this.f140594d;
            return ((iHashCode + (kParameter == null ? 0 : kParameter.hashCode())) * 31) + this.f140595e;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC30154h<P> m156760i() {
            return this.f140592b;
        }

        @NotNull
        /* renamed from: j */
        public final String m156761j() {
            return this.f140591a;
        }

        @Nullable
        /* renamed from: k */
        public final KParameter m156762k() {
            return this.f140594d;
        }

        @NotNull
        /* renamed from: l */
        public final InterfaceC36576p<K, P> m156763l() {
            return this.f140593c;
        }

        /* renamed from: m */
        public final int m156764m() {
            return this.f140595e;
        }

        @NotNull
        public String toString() {
            return "Binding(jsonName=" + this.f140591a + ", adapter=" + this.f140592b + ", property=" + this.f140593c + ", parameter=" + this.f140594d + ", propertyIndex=" + this.f140595e + ')';
        }

        /* renamed from: n */
        public final void m156765n(K k11, P p11) {
            if (p11 != C38071c.f140599b) {
                InterfaceC36576p<K, P> interfaceC36576p = this.f140593c;
                C35645f0.m144274n(interfaceC36576p, "null cannot be cast to non-null type kotlin.reflect.KMutableProperty1<K of com.squareup.moshi.kotlin.reflect.KotlinJsonAdapter.Binding, P of com.squareup.moshi.kotlin.reflect.KotlinJsonAdapter.Binding>");
                ((InterfaceC36572l) interfaceC36576p).set(k11, p11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o20.a$b */
    public static final class b extends AbstractC35383i<KParameter, Object> {

        /* renamed from: a */
        @NotNull
        public final List<KParameter> f140596a;

        /* renamed from: b */
        @NotNull
        public final Object[] f140597b;

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof KParameter) {
                return m156770l((KParameter) obj);
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull List<? extends KParameter> parameterKeys, @NotNull Object[] parameterValues) {
            C35645f0.m144276p(parameterKeys, "parameterKeys");
            C35645f0.m144276p(parameterValues, "parameterValues");
            this.f140596a = parameterKeys;
            this.f140597b = parameterValues;
        }

        @Override // kotlin.collections.AbstractC35383i
        @NotNull
        /* renamed from: a */
        public Set<Map.Entry<KParameter, Object>> mo142565a() {
            List<KParameter> list = this.f140596a;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            int i11 = 0;
            for (T t11 : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C35381h0.m142553b0();
                }
                arrayList.add(new AbstractMap.SimpleEntry((KParameter) t11, this.f140597b[i11]));
                i11 = i12;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (T t12 : arrayList) {
                if (((AbstractMap.SimpleEntry) t12).getValue() != C38071c.f140599b) {
                    linkedHashSet.add(t12);
                }
            }
            return linkedHashSet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof KParameter) {
                return m156766h((KParameter) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof KParameter) {
                return m156767i((KParameter) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof KParameter) ? obj2 : m156768j((KParameter) obj, obj2);
        }

        /* renamed from: h */
        public boolean m156766h(@NotNull KParameter key) {
            C35645f0.m144276p(key, "key");
            return this.f140597b[key.getIndex()] != C38071c.f140599b;
        }

        @Nullable
        /* renamed from: i */
        public Object m156767i(@NotNull KParameter key) {
            C35645f0.m144276p(key, "key");
            Object obj = this.f140597b[key.getIndex()];
            if (obj != C38071c.f140599b) {
                return obj;
            }
            return null;
        }

        @Override // kotlin.collections.AbstractC35383i, java.util.AbstractMap, java.util.Map
        @Nullable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object put(@NotNull KParameter key, @Nullable Object obj) {
            C35645f0.m144276p(key, "key");
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj instanceof KParameter) {
                return m156771m((KParameter) obj, obj2);
            }
            return false;
        }

        /* renamed from: j */
        public /* bridge */ Object m156768j(KParameter kParameter, Object obj) {
            return super.getOrDefault(kParameter, obj);
        }

        /* renamed from: l */
        public /* bridge */ Object m156770l(KParameter kParameter) {
            return super.remove(kParameter);
        }

        /* renamed from: m */
        public /* bridge */ boolean m156771m(KParameter kParameter, Object obj) {
            return super.remove(kParameter, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C38069a(@NotNull InterfaceC35738i<? extends T> constructor, @NotNull List<a<T, Object>> allBindings, @NotNull List<a<T, Object>> nonIgnoredBindings, @NotNull JsonReader.C30138b options) {
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(allBindings, "allBindings");
        C35645f0.m144276p(nonIgnoredBindings, "nonIgnoredBindings");
        C35645f0.m144276p(options, "options");
        this.f140587a = constructor;
        this.f140588b = allBindings;
        this.f140589c = nonIgnoredBindings;
        this.f140590d = options;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: b */
    public T mo121129b(@NotNull JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        int size = this.f140587a.getParameters().size();
        int size2 = this.f140588b.size();
        Object[] objArr = new Object[size2];
        for (int i11 = 0; i11 < size2; i11++) {
            objArr[i11] = C38071c.f140599b;
        }
        reader.mo121979h();
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f140590d);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else {
                a<T, Object> aVar = this.f140589c.get(iMo121995v0);
                int iM156764m = aVar.m156764m();
                if (objArr[iM156764m] != C38071c.f140599b) {
                    throw new JsonDataException("Multiple values for '" + aVar.m156763l().getName() + "' at " + reader.getPath());
                }
                Object objMo121129b = aVar.m156760i().mo121129b(reader);
                objArr[iM156764m] = objMo121129b;
                if (objMo121129b == null && !aVar.m156763l().getReturnType().mo144521e()) {
                    JsonDataException jsonDataExceptionM155786B = C37858c.m155786B(aVar.m156763l().getName(), aVar.m156761j(), reader);
                    C35645f0.m144275o(jsonDataExceptionM155786B, "unexpectedNull(\n        …         reader\n        )");
                    throw jsonDataExceptionM155786B;
                }
            }
        }
        reader.mo121982j();
        boolean z11 = this.f140588b.size() == size;
        for (int i12 = 0; i12 < size; i12++) {
            if (objArr[i12] == C38071c.f140599b) {
                if (this.f140587a.getParameters().get(i12).mo144781o()) {
                    z11 = false;
                } else {
                    if (!this.f140587a.getParameters().get(i12).getType().mo144521e()) {
                        String name = this.f140587a.getParameters().get(i12).getName();
                        a<T, Object> aVar2 = this.f140588b.get(i12);
                        JsonDataException jsonDataExceptionM155805s = C37858c.m155805s(name, aVar2 != null ? aVar2.m156761j() : null, reader);
                        C35645f0.m144275o(jsonDataExceptionM155805s, "missingProperty(\n       …       reader\n          )");
                        throw jsonDataExceptionM155805s;
                    }
                    objArr[i12] = null;
                }
            }
        }
        T tCall = z11 ? this.f140587a.call(Arrays.copyOf(objArr, size2)) : this.f140587a.callBy(new b(this.f140587a.getParameters(), objArr));
        int size3 = this.f140588b.size();
        while (size < size3) {
            a aVar3 = this.f140588b.get(size);
            C35645f0.m144273m(aVar3);
            aVar3.m156765n(tCall, objArr[size]);
            size++;
        }
        return tCall;
    }

    @NotNull
    /* renamed from: p */
    public final List<a<T, Object>> m156748p() {
        return this.f140588b;
    }

    @NotNull
    /* renamed from: q */
    public final InterfaceC35738i<T> m156749q() {
        return this.f140587a;
    }

    @NotNull
    /* renamed from: r */
    public final List<a<T, Object>> m156750r() {
        return this.f140589c;
    }

    @NotNull
    /* renamed from: s */
    public final JsonReader.C30138b m156751s() {
        return this.f140590d;
    }

    @NotNull
    public String toString() {
        return "KotlinJsonAdapter(" + this.f140587a.getReturnType() + ')';
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: m */
    public void mo121130m(@NotNull AbstractC30163q writer, @Nullable T t11) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (t11 != null) {
            writer.mo122078i();
            for (a<T, Object> aVar : this.f140588b) {
                if (aVar != null) {
                    writer.mo122079l0(aVar.m156761j());
                    aVar.m156760i().mo121130m(writer, aVar.m156759h(t11));
                }
            }
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value == null");
    }
}
