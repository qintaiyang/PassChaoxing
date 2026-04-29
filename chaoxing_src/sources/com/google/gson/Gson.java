package com.google.gson;

import ax.C2815a;
import com.google.gson.internal.C26874b;
import com.google.gson.internal.C26931i;
import com.google.gson.internal.C26933k;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.C26923a;
import com.google.gson.internal.bind.C26924b;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.C26939a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p052bx.C3031a;
import p052bx.C3033c;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Gson {

    /* renamed from: A */
    public static final boolean f101174A = false;

    /* renamed from: B */
    public static final boolean f101175B = false;

    /* renamed from: C */
    public static final boolean f101176C = true;

    /* renamed from: D */
    public static final boolean f101177D = false;

    /* renamed from: E */
    public static final boolean f101178E = false;

    /* renamed from: F */
    public static final boolean f101179F = false;

    /* renamed from: G */
    public static final boolean f101180G = true;

    /* renamed from: H */
    public static final String f101181H = null;

    /* renamed from: I */
    public static final InterfaceC26860c f101182I = FieldNamingPolicy.IDENTITY;

    /* renamed from: J */
    public static final InterfaceC26947q f101183J = ToNumberPolicy.DOUBLE;

    /* renamed from: K */
    public static final InterfaceC26947q f101184K = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* renamed from: L */
    public static final String f101185L = ")]}'\n";

    /* renamed from: z */
    public static final boolean f101186z = false;

    /* renamed from: a */
    public final ThreadLocal<Map<C2815a<?>, TypeAdapter<?>>> f101187a;

    /* renamed from: b */
    public final ConcurrentMap<C2815a<?>, TypeAdapter<?>> f101188b;

    /* renamed from: c */
    public final C26874b f101189c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f101190d;

    /* renamed from: e */
    public final List<InterfaceC26948r> f101191e;

    /* renamed from: f */
    public final Excluder f101192f;

    /* renamed from: g */
    public final InterfaceC26860c f101193g;

    /* renamed from: h */
    public final Map<Type, InterfaceC26862e<?>> f101194h;

    /* renamed from: i */
    public final boolean f101195i;

    /* renamed from: j */
    public final boolean f101196j;

    /* renamed from: k */
    public final boolean f101197k;

    /* renamed from: l */
    public final boolean f101198l;

    /* renamed from: m */
    public final boolean f101199m;

    /* renamed from: n */
    public final boolean f101200n;

    /* renamed from: o */
    public final boolean f101201o;

    /* renamed from: p */
    public final boolean f101202p;

    /* renamed from: q */
    public final String f101203q;

    /* renamed from: r */
    public final int f101204r;

    /* renamed from: s */
    public final int f101205s;

    /* renamed from: t */
    public final LongSerializationPolicy f101206t;

    /* renamed from: u */
    public final List<InterfaceC26948r> f101207u;

    /* renamed from: v */
    public final List<InterfaceC26948r> f101208v;

    /* renamed from: w */
    public final InterfaceC26947q f101209w;

    /* renamed from: x */
    public final InterfaceC26947q f101210x;

    /* renamed from: y */
    public final List<ReflectionAccessFilter> f101211y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FutureTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

        /* renamed from: a */
        public TypeAdapter<T> f101216a = null;

        /* renamed from: k */
        private TypeAdapter<T> m107953k() {
            TypeAdapter<T> typeAdapter = this.f101216a;
            if (typeAdapter != null) {
                return typeAdapter;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        /* renamed from: l */
        public void m107955l(TypeAdapter<T> typeAdapter) {
            if (this.f101216a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f101216a = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: e */
        public T mo18837e(C3031a c3031a) throws IOException {
            return m107953k().mo18837e(c3031a);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: i */
        public void mo18838i(C3033c c3033c, T t11) throws IOException {
            m107953k().mo18838i(c3033c, t11);
        }

        @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
        /* renamed from: j */
        public TypeAdapter<T> mo107954j() {
            return m107953k();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Gson() {
        Excluder excluder = Excluder.f101247h;
        InterfaceC26860c interfaceC26860c = f101182I;
        Map map = Collections.EMPTY_MAP;
        LongSerializationPolicy longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        String str = f101181H;
        List list = Collections.EMPTY_LIST;
        this(excluder, interfaceC26860c, map, false, false, false, true, false, false, false, true, longSerializationPolicy, str, 2, 2, list, list, list, f101183J, f101184K, list);
    }

    /* renamed from: a */
    public static void m107905a(Object obj, C3031a c3031a) {
        if (obj != null) {
            try {
                if (c3031a.mo4741y0() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e11) {
                throw new JsonSyntaxException(e11);
            } catch (IOException e12) {
                throw new JsonIOException(e12);
            }
        }
    }

    /* renamed from: b */
    public static TypeAdapter<AtomicLong> m107906b(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLong>() { // from class: com.google.gson.Gson.4
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public AtomicLong mo18837e(C3031a c3031a) throws IOException {
                return new AtomicLong(((Number) typeAdapter.mo18837e(c3031a)).longValue());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, AtomicLong atomicLong) throws IOException {
                typeAdapter.mo18838i(c3033c, Long.valueOf(atomicLong.get()));
            }
        }.m107960d();
    }

    /* renamed from: c */
    public static TypeAdapter<AtomicLongArray> m107907c(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.Gson.5
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public AtomicLongArray mo18837e(C3031a c3031a) throws IOException {
                ArrayList arrayList = new ArrayList();
                c3031a.mo4720g();
                while (c3031a.mo4723i0()) {
                    arrayList.add(Long.valueOf(((Number) typeAdapter.mo18837e(c3031a)).longValue()));
                }
                c3031a.mo4731q();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicLongArray.set(i11, ((Long) arrayList.get(i11)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, AtomicLongArray atomicLongArray) throws IOException {
                c3033c.mo4756i();
                int length = atomicLongArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    typeAdapter.mo18838i(c3033c, Long.valueOf(atomicLongArray.get(i11)));
                }
                c3033c.mo4764q();
            }
        }.m107960d();
    }

    /* renamed from: x */
    public static TypeAdapter<Number> m107909x(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? TypeAdapters.f101413t : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.3
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                } else {
                    c3033c.mo4749D0(number.toString());
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return Long.valueOf(c3031a.mo4733r0());
            }
        };
    }

    /* renamed from: A */
    public C3033c m107910A(Writer writer) throws IOException {
        if (this.f101197k) {
            writer.write(f101185L);
        }
        C3033c c3033c = new C3033c(writer);
        if (this.f101199m) {
            c3033c.m4769u0("  ");
        }
        c3033c.m4768t0(this.f101198l);
        c3033c.m4771v0(this.f101200n);
        c3033c.m4772w0(this.f101195i);
        return c3033c;
    }

    /* renamed from: B */
    public boolean m107911B() {
        return this.f101195i;
    }

    /* renamed from: C */
    public String m107912C(AbstractC26866i abstractC26866i) throws JsonIOException {
        StringWriter stringWriter = new StringWriter();
        m107916G(abstractC26866i, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: D */
    public String m107913D(Object obj) {
        return obj == null ? m107912C(C26940j.f101486a) : m107914E(obj, obj.getClass());
    }

    /* renamed from: E */
    public String m107914E(Object obj, Type type) throws JsonIOException {
        StringWriter stringWriter = new StringWriter();
        m107919J(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: H */
    public void m107917H(Object obj, Appendable appendable) throws JsonIOException {
        if (obj != null) {
            m107919J(obj, obj.getClass(), appendable);
        } else {
            m107916G(C26940j.f101486a, appendable);
        }
    }

    /* renamed from: K */
    public AbstractC26866i m107920K(Object obj) {
        return obj == null ? C26940j.f101486a : m107921L(obj, obj.getClass());
    }

    /* renamed from: L */
    public AbstractC26866i m107921L(Object obj, Type type) throws JsonIOException {
        C26924b c26924b = new C26924b();
        m107918I(obj, type, c26924b);
        return c26924b.m108212G0();
    }

    /* renamed from: e */
    public final TypeAdapter<Number> m107922e(boolean z11) {
        return z11 ? TypeAdapters.f101415v : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                Gson.m107908d(dDoubleValue);
                c3033c.mo4774y0(dDoubleValue);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Double mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return Double.valueOf(c3031a.mo4730p0());
            }
        };
    }

    @Deprecated
    /* renamed from: f */
    public Excluder m107923f() {
        return this.f101192f;
    }

    /* renamed from: g */
    public InterfaceC26860c m107924g() {
        return this.f101193g;
    }

    /* renamed from: h */
    public final TypeAdapter<Number> m107925h(boolean z11) {
        return z11 ? TypeAdapters.f101414u : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                    return;
                }
                float fFloatValue = number.floatValue();
                Gson.m107908d(fFloatValue);
                if (!(number instanceof Float)) {
                    number = Float.valueOf(fFloatValue);
                }
                c3033c.mo4747C0(number);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Float mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return Float.valueOf((float) c3031a.mo4730p0());
            }
        };
    }

    /* renamed from: k */
    public <T> T m107928k(AbstractC26866i abstractC26866i, C2815a<T> c2815a) throws JsonSyntaxException {
        if (abstractC26866i == null) {
            return null;
        }
        return (T) m107926i(new C26923a(abstractC26866i), c2815a);
    }

    /* renamed from: q */
    public <T> T m107934q(String str, C2815a<T> c2815a) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) m107931n(new StringReader(str), c2815a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        r2.m107955l(r4);
        r0.put(r7, r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> TypeAdapter<T> m107937t(C2815a<T> c2815a) {
        boolean z11;
        Objects.requireNonNull(c2815a, "type must not be null");
        TypeAdapter<T> typeAdapter = (TypeAdapter) this.f101188b.get(c2815a);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        Map<? extends C2815a<?>, ? extends TypeAdapter<?>> map = this.f101187a.get();
        if (map == null) {
            map = new HashMap<>();
            this.f101187a.set(map);
            z11 = true;
        } else {
            TypeAdapter<T> typeAdapter2 = (TypeAdapter) map.get(c2815a);
            if (typeAdapter2 != null) {
                return typeAdapter2;
            }
            z11 = false;
        }
        try {
            FutureTypeAdapter futureTypeAdapter = new FutureTypeAdapter();
            map.put(c2815a, futureTypeAdapter);
            Iterator<InterfaceC26948r> it = this.f101191e.iterator();
            TypeAdapter<T> typeAdapterMo108057a = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                typeAdapterMo108057a = it.next().mo108057a(this, c2815a);
                if (typeAdapterMo108057a != null) {
                    break;
                }
            }
            if (typeAdapterMo108057a != null) {
                if (z11) {
                    this.f101188b.putAll(map);
                }
                return typeAdapterMo108057a;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + c2815a);
        } finally {
            if (z11) {
                this.f101187a.remove();
            }
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f101195i + ",factories:" + this.f101191e + ",instanceCreators:" + this.f101189c + C37850f.f139769d;
    }

    /* renamed from: v */
    public <T> TypeAdapter<T> m107939v(InterfaceC26948r interfaceC26948r, C2815a<T> c2815a) {
        if (!this.f101191e.contains(interfaceC26948r)) {
            interfaceC26948r = this.f101190d;
        }
        boolean z11 = false;
        for (InterfaceC26948r interfaceC26948r2 : this.f101191e) {
            if (z11) {
                TypeAdapter<T> typeAdapterMo108057a = interfaceC26948r2.mo108057a(this, c2815a);
                if (typeAdapterMo108057a != null) {
                    return typeAdapterMo108057a;
                }
            } else if (interfaceC26948r2 == interfaceC26948r) {
                z11 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c2815a);
    }

    /* renamed from: w */
    public boolean m107940w() {
        return this.f101198l;
    }

    /* renamed from: y */
    public C26861d m107941y() {
        return new C26861d(this);
    }

    /* renamed from: z */
    public C3031a m107942z(Reader reader) {
        C3031a c3031a = new C3031a(reader);
        c3031a.m4712D0(this.f101200n);
        return c3031a;
    }

    /* renamed from: d */
    public static void m107908d(double d11) {
        if (!Double.isNaN(d11) && !Double.isInfinite(d11)) {
            return;
        }
        throw new IllegalArgumentException(d11 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    /* renamed from: F */
    public void m107915F(AbstractC26866i abstractC26866i, C3033c c3033c) throws JsonIOException {
        boolean zM4753f0 = c3033c.m4753f0();
        c3033c.m4771v0(true);
        boolean zM4752c0 = c3033c.m4752c0();
        c3033c.m4768t0(this.f101198l);
        boolean zM4748D = c3033c.m4748D();
        c3033c.m4772w0(this.f101195i);
        try {
            try {
                C26933k.m108240b(abstractC26866i, c3033c);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e12.getMessage(), e12);
            }
        } finally {
            c3033c.m4771v0(zM4753f0);
            c3033c.m4768t0(zM4752c0);
            c3033c.m4772w0(zM4748D);
        }
    }

    /* renamed from: G */
    public void m107916G(AbstractC26866i abstractC26866i, Appendable appendable) throws JsonIOException {
        try {
            m107915F(abstractC26866i, m107910A(C26933k.m108241c(appendable)));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: I */
    public void m107918I(Object obj, Type type, C3033c c3033c) throws JsonIOException {
        TypeAdapter typeAdapterM107937t = m107937t(C2815a.m2961c(type));
        boolean zM4753f0 = c3033c.m4753f0();
        c3033c.m4771v0(true);
        boolean zM4752c0 = c3033c.m4752c0();
        c3033c.m4768t0(this.f101198l);
        boolean zM4748D = c3033c.m4748D();
        c3033c.m4772w0(this.f101195i);
        try {
            try {
                typeAdapterM107937t.mo18838i(c3033c, obj);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e12.getMessage(), e12);
            }
        } finally {
            c3033c.m4771v0(zM4753f0);
            c3033c.m4768t0(zM4752c0);
            c3033c.m4772w0(zM4748D);
        }
    }

    /* renamed from: J */
    public void m107919J(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            m107918I(obj, type, m107910A(C26933k.m108241c(appendable)));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: i */
    public <T> T m107926i(C3031a c3031a, C2815a<T> c2815a) throws JsonSyntaxException, JsonIOException {
        boolean zM4725l0 = c3031a.m4725l0();
        boolean z11 = true;
        c3031a.m4712D0(true);
        try {
            try {
                try {
                    c3031a.mo4741y0();
                    z11 = false;
                    return m107937t(c2815a).mo18837e(c3031a);
                } catch (AssertionError e11) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
                } catch (IllegalStateException e12) {
                    throw new JsonSyntaxException(e12);
                }
            } catch (EOFException e13) {
                if (z11) {
                    c3031a.m4712D0(zM4725l0);
                    return null;
                }
                throw new JsonSyntaxException(e13);
            } catch (IOException e14) {
                throw new JsonSyntaxException(e14);
            }
        } finally {
            c3031a.m4712D0(zM4725l0);
        }
    }

    /* renamed from: j */
    public <T> T m107927j(C3031a c3031a, Type type) throws JsonSyntaxException, JsonIOException {
        return (T) m107926i(c3031a, C2815a.m2961c(type));
    }

    /* renamed from: l */
    public <T> T m107929l(AbstractC26866i abstractC26866i, Class<T> cls) throws JsonSyntaxException {
        return (T) C26931i.m108230d(cls).cast(m107928k(abstractC26866i, C2815a.m2960b(cls)));
    }

    /* renamed from: m */
    public <T> T m107930m(AbstractC26866i abstractC26866i, Type type) throws JsonSyntaxException {
        return (T) m107928k(abstractC26866i, C2815a.m2961c(type));
    }

    /* renamed from: n */
    public <T> T m107931n(Reader reader, C2815a<T> c2815a) throws JsonSyntaxException, JsonIOException {
        C3031a c3031aM107942z = m107942z(reader);
        T t11 = (T) m107926i(c3031aM107942z, c2815a);
        m107905a(t11, c3031aM107942z);
        return t11;
    }

    /* renamed from: o */
    public <T> T m107932o(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        return (T) C26931i.m108230d(cls).cast(m107931n(reader, C2815a.m2960b(cls)));
    }

    /* renamed from: p */
    public <T> T m107933p(Reader reader, Type type) throws JsonSyntaxException, JsonIOException {
        return (T) m107931n(reader, C2815a.m2961c(type));
    }

    /* renamed from: r */
    public <T> T m107935r(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) C26931i.m108230d(cls).cast(m107934q(str, C2815a.m2960b(cls)));
    }

    /* renamed from: s */
    public <T> T m107936s(String str, Type type) throws JsonSyntaxException {
        return (T) m107934q(str, C2815a.m2961c(type));
    }

    /* renamed from: u */
    public <T> TypeAdapter<T> m107938u(Class<T> cls) {
        return m107937t(C2815a.m2960b(cls));
    }

    public Gson(Excluder excluder, InterfaceC26860c interfaceC26860c, Map<Type, InterfaceC26862e<?>> map, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, LongSerializationPolicy longSerializationPolicy, String str, int i11, int i12, List<InterfaceC26948r> list, List<InterfaceC26948r> list2, List<InterfaceC26948r> list3, InterfaceC26947q interfaceC26947q, InterfaceC26947q interfaceC26947q2, List<ReflectionAccessFilter> list4) {
        this.f101187a = new ThreadLocal<>();
        this.f101188b = new ConcurrentHashMap();
        this.f101192f = excluder;
        this.f101193g = interfaceC26860c;
        this.f101194h = map;
        C26874b c26874b = new C26874b(map, z18, list4);
        this.f101189c = c26874b;
        this.f101195i = z11;
        this.f101196j = z12;
        this.f101197k = z13;
        this.f101198l = z14;
        this.f101199m = z15;
        this.f101200n = z16;
        this.f101201o = z17;
        this.f101202p = z18;
        this.f101206t = longSerializationPolicy;
        this.f101203q = str;
        this.f101204r = i11;
        this.f101205s = i12;
        this.f101207u = list;
        this.f101208v = list2;
        this.f101209w = interfaceC26947q;
        this.f101210x = interfaceC26947q2;
        this.f101211y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f101392W);
        arrayList.add(ObjectTypeAdapter.m108111j(interfaceC26947q));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f101372C);
        arrayList.add(TypeAdapters.f101406m);
        arrayList.add(TypeAdapters.f101400g);
        arrayList.add(TypeAdapters.f101402i);
        arrayList.add(TypeAdapters.f101404k);
        TypeAdapter<Number> typeAdapterM107909x = m107909x(longSerializationPolicy);
        arrayList.add(TypeAdapters.m108139c(Long.TYPE, Long.class, typeAdapterM107909x));
        arrayList.add(TypeAdapters.m108139c(Double.TYPE, Double.class, m107922e(z17)));
        arrayList.add(TypeAdapters.m108139c(Float.TYPE, Float.class, m107925h(z17)));
        arrayList.add(NumberTypeAdapter.m108107j(interfaceC26947q2));
        arrayList.add(TypeAdapters.f101408o);
        arrayList.add(TypeAdapters.f101410q);
        arrayList.add(TypeAdapters.m108138b(AtomicLong.class, m107906b(typeAdapterM107909x)));
        arrayList.add(TypeAdapters.m108138b(AtomicLongArray.class, m107907c(typeAdapterM107909x)));
        arrayList.add(TypeAdapters.f101412s);
        arrayList.add(TypeAdapters.f101417x);
        arrayList.add(TypeAdapters.f101374E);
        arrayList.add(TypeAdapters.f101376G);
        arrayList.add(TypeAdapters.m108138b(BigDecimal.class, TypeAdapters.f101419z));
        arrayList.add(TypeAdapters.m108138b(BigInteger.class, TypeAdapters.f101370A));
        arrayList.add(TypeAdapters.m108138b(LazilyParsedNumber.class, TypeAdapters.f101371B));
        arrayList.add(TypeAdapters.f101378I);
        arrayList.add(TypeAdapters.f101380K);
        arrayList.add(TypeAdapters.f101384O);
        arrayList.add(TypeAdapters.f101386Q);
        arrayList.add(TypeAdapters.f101390U);
        arrayList.add(TypeAdapters.f101382M);
        arrayList.add(TypeAdapters.f101397d);
        arrayList.add(DateTypeAdapter.f101305b);
        arrayList.add(TypeAdapters.f101388S);
        if (C26939a.f101480a) {
            arrayList.add(C26939a.f101484e);
            arrayList.add(C26939a.f101483d);
            arrayList.add(C26939a.f101485f);
        }
        arrayList.add(ArrayTypeAdapter.f101299c);
        arrayList.add(TypeAdapters.f101395b);
        arrayList.add(new CollectionTypeAdapterFactory(c26874b));
        arrayList.add(new MapTypeAdapterFactory(c26874b, z12));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(c26874b);
        this.f101190d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.f101393X);
        arrayList.add(new ReflectiveTypeAdapterFactory(c26874b, interfaceC26860c, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f101191e = Collections.unmodifiableList(arrayList);
    }
}
