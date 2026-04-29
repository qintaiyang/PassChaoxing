package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26940j;
import com.google.gson.C26941k;
import com.google.gson.C26943m;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p052bx.C3031a;
import p052bx.C3033c;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class TypeAdapters {

    /* renamed from: A */
    public static final TypeAdapter<BigInteger> f101370A;

    /* renamed from: B */
    public static final TypeAdapter<LazilyParsedNumber> f101371B;

    /* renamed from: C */
    public static final InterfaceC26948r f101372C;

    /* renamed from: D */
    public static final TypeAdapter<StringBuilder> f101373D;

    /* renamed from: E */
    public static final InterfaceC26948r f101374E;

    /* renamed from: F */
    public static final TypeAdapter<StringBuffer> f101375F;

    /* renamed from: G */
    public static final InterfaceC26948r f101376G;

    /* renamed from: H */
    public static final TypeAdapter<URL> f101377H;

    /* renamed from: I */
    public static final InterfaceC26948r f101378I;

    /* renamed from: J */
    public static final TypeAdapter<URI> f101379J;

    /* renamed from: K */
    public static final InterfaceC26948r f101380K;

    /* renamed from: L */
    public static final TypeAdapter<InetAddress> f101381L;

    /* renamed from: M */
    public static final InterfaceC26948r f101382M;

    /* renamed from: N */
    public static final TypeAdapter<UUID> f101383N;

    /* renamed from: O */
    public static final InterfaceC26948r f101384O;

    /* renamed from: P */
    public static final TypeAdapter<Currency> f101385P;

    /* renamed from: Q */
    public static final InterfaceC26948r f101386Q;

    /* renamed from: R */
    public static final TypeAdapter<Calendar> f101387R;

    /* renamed from: S */
    public static final InterfaceC26948r f101388S;

    /* renamed from: T */
    public static final TypeAdapter<Locale> f101389T;

    /* renamed from: U */
    public static final InterfaceC26948r f101390U;

    /* renamed from: V */
    public static final TypeAdapter<AbstractC26866i> f101391V;

    /* renamed from: W */
    public static final InterfaceC26948r f101392W;

    /* renamed from: X */
    public static final InterfaceC26948r f101393X;

    /* renamed from: a */
    public static final TypeAdapter<Class> f101394a;

    /* renamed from: b */
    public static final InterfaceC26948r f101395b;

    /* renamed from: c */
    public static final TypeAdapter<BitSet> f101396c;

    /* renamed from: d */
    public static final InterfaceC26948r f101397d;

    /* renamed from: e */
    public static final TypeAdapter<Boolean> f101398e;

    /* renamed from: f */
    public static final TypeAdapter<Boolean> f101399f;

    /* renamed from: g */
    public static final InterfaceC26948r f101400g;

    /* renamed from: h */
    public static final TypeAdapter<Number> f101401h;

    /* renamed from: i */
    public static final InterfaceC26948r f101402i;

    /* renamed from: j */
    public static final TypeAdapter<Number> f101403j;

    /* renamed from: k */
    public static final InterfaceC26948r f101404k;

    /* renamed from: l */
    public static final TypeAdapter<Number> f101405l;

    /* renamed from: m */
    public static final InterfaceC26948r f101406m;

    /* renamed from: n */
    public static final TypeAdapter<AtomicInteger> f101407n;

    /* renamed from: o */
    public static final InterfaceC26948r f101408o;

    /* renamed from: p */
    public static final TypeAdapter<AtomicBoolean> f101409p;

    /* renamed from: q */
    public static final InterfaceC26948r f101410q;

    /* renamed from: r */
    public static final TypeAdapter<AtomicIntegerArray> f101411r;

    /* renamed from: s */
    public static final InterfaceC26948r f101412s;

    /* renamed from: t */
    public static final TypeAdapter<Number> f101413t;

    /* renamed from: u */
    public static final TypeAdapter<Number> f101414u;

    /* renamed from: v */
    public static final TypeAdapter<Number> f101415v;

    /* renamed from: w */
    public static final TypeAdapter<Character> f101416w;

    /* renamed from: x */
    public static final InterfaceC26948r f101417x;

    /* renamed from: y */
    public static final TypeAdapter<String> f101418y;

    /* renamed from: z */
    public static final TypeAdapter<BigDecimal> f101419z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {

        /* renamed from: a */
        public final Map<String, T> f101440a = new HashMap();

        /* renamed from: b */
        public final Map<String, T> f101441b = new HashMap();

        /* renamed from: c */
        public final Map<T, String> f101442c = new HashMap();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter$a */
        public class C26921a implements PrivilegedAction<Field[]> {

            /* renamed from: a */
            public final /* synthetic */ Class f101443a;

            public C26921a(Class cls) {
                this.f101443a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() throws SecurityException {
                Field[] declaredFields = this.f101443a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo18838i(C3033c c3033c, T t11) throws IOException {
            c3033c.mo4749D0(t11 == null ? null : this.f101442c.get(t11));
        }

        public EnumTypeAdapter(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new C26921a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String strName = r42.name();
                    String string = r42.toString();
                    InterfaceC41491c interfaceC41491c = (InterfaceC41491c) field.getAnnotation(InterfaceC41491c.class);
                    if (interfaceC41491c != null) {
                        strName = interfaceC41491c.value();
                        for (String str : interfaceC41491c.alternate()) {
                            this.f101440a.put(str, r42);
                        }
                    }
                    this.f101440a.put(strName, r42);
                    this.f101441b.put(string, r42);
                    this.f101442c.put(r42, strName);
                }
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public T mo18837e(C3031a c3031a) throws IOException {
            if (c3031a.mo4741y0() == JsonToken.NULL) {
                c3031a.mo4736u0();
                return null;
            }
            String strMo4739w0 = c3031a.mo4739w0();
            T t11 = this.f101440a.get(strMo4739w0);
            if (t11 == null) {
                return this.f101441b.get(strMo4739w0);
            }
            return t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$a */
    public static /* synthetic */ class C26922a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101445a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f101445a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101445a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101445a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101445a[JsonToken.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101445a[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101445a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        TypeAdapter<Class> typeAdapterM107960d = new TypeAdapter<Class>() { // from class: com.google.gson.internal.bind.TypeAdapters.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class mo18837e(C3031a c3031a) throws IOException {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Class cls) throws IOException {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
            }
        }.m107960d();
        f101394a = typeAdapterM107960d;
        f101395b = m108138b(Class.class, typeAdapterM107960d);
        TypeAdapter<BitSet> typeAdapterM107960d2 = new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.bind.TypeAdapters.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public BitSet mo18837e(C3031a c3031a) throws IOException, NumberFormatException {
                BitSet bitSet = new BitSet();
                c3031a.mo4720g();
                JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
                int i11 = 0;
                while (jsonTokenMo4741y0 != JsonToken.END_ARRAY) {
                    int i12 = C26922a.f101445a[jsonTokenMo4741y0.ordinal()];
                    boolean zMo4728o0 = true;
                    if (i12 == 1 || i12 == 2) {
                        int iMo4732q0 = c3031a.mo4732q0();
                        if (iMo4732q0 == 0) {
                            zMo4728o0 = false;
                        } else if (iMo4732q0 != 1) {
                            throw new JsonSyntaxException("Invalid bitset value " + iMo4732q0 + ", expected 0 or 1; at path " + c3031a.mo4719f0());
                        }
                    } else {
                        if (i12 != 3) {
                            throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenMo4741y0 + "; at path " + c3031a.getPath());
                        }
                        zMo4728o0 = c3031a.mo4728o0();
                    }
                    if (zMo4728o0) {
                        bitSet.set(i11);
                    }
                    i11++;
                    jsonTokenMo4741y0 = c3031a.mo4741y0();
                }
                c3031a.mo4731q();
                return bitSet;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, BitSet bitSet) throws IOException {
                c3033c.mo4756i();
                int length = bitSet.length();
                for (int i11 = 0; i11 < length; i11++) {
                    c3033c.mo4745A0(bitSet.get(i11) ? 1L : 0L);
                }
                c3033c.mo4764q();
            }
        }.m107960d();
        f101396c = typeAdapterM107960d2;
        f101397d = m108138b(BitSet.class, typeAdapterM107960d2);
        TypeAdapter<Boolean> typeAdapter = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.3
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean mo18837e(C3031a c3031a) throws IOException {
                JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
                if (jsonTokenMo4741y0 == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                if (jsonTokenMo4741y0 == JsonToken.STRING) {
                    return Boolean.valueOf(Boolean.parseBoolean(c3031a.mo4739w0()));
                }
                return Boolean.valueOf(c3031a.mo4728o0());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Boolean bool) throws IOException {
                c3033c.mo4746B0(bool);
            }
        };
        f101398e = typeAdapter;
        f101399f = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.4
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Boolean bool) throws IOException {
                c3033c.mo4749D0(bool == null ? "null" : bool.toString());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return Boolean.valueOf(c3031a.mo4739w0());
            }
        };
        f101400g = m108139c(Boolean.TYPE, Boolean.class, typeAdapter);
        TypeAdapter<Number> typeAdapter2 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.5
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                } else {
                    c3033c.mo4745A0(number.byteValue());
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                try {
                    int iMo4732q0 = c3031a.mo4732q0();
                    if (iMo4732q0 <= 255 && iMo4732q0 >= -128) {
                        return Byte.valueOf((byte) iMo4732q0);
                    }
                    throw new JsonSyntaxException("Lossy conversion from " + iMo4732q0 + " to byte; at path " + c3031a.mo4719f0());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }
        };
        f101401h = typeAdapter2;
        f101402i = m108139c(Byte.TYPE, Byte.class, typeAdapter2);
        TypeAdapter<Number> typeAdapter3 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.6
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                } else {
                    c3033c.mo4745A0(number.shortValue());
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                try {
                    int iMo4732q0 = c3031a.mo4732q0();
                    if (iMo4732q0 <= 65535 && iMo4732q0 >= -32768) {
                        return Short.valueOf((short) iMo4732q0);
                    }
                    throw new JsonSyntaxException("Lossy conversion from " + iMo4732q0 + " to short; at path " + c3031a.mo4719f0());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }
        };
        f101403j = typeAdapter3;
        f101404k = m108139c(Short.TYPE, Short.class, typeAdapter3);
        TypeAdapter<Number> typeAdapter4 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.7
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                } else {
                    c3033c.mo4745A0(number.intValue());
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                try {
                    return Integer.valueOf(c3031a.mo4732q0());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }
        };
        f101405l = typeAdapter4;
        f101406m = m108139c(Integer.TYPE, Integer.class, typeAdapter4);
        TypeAdapter<AtomicInteger> typeAdapterM107960d3 = new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.8
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public AtomicInteger mo18837e(C3031a c3031a) throws IOException {
                try {
                    return new AtomicInteger(c3031a.mo4732q0());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, AtomicInteger atomicInteger) throws IOException {
                c3033c.mo4745A0(atomicInteger.get());
            }
        }.m107960d();
        f101407n = typeAdapterM107960d3;
        f101408o = m108138b(AtomicInteger.class, typeAdapterM107960d3);
        TypeAdapter<AtomicBoolean> typeAdapterM107960d4 = new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.9
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public AtomicBoolean mo18837e(C3031a c3031a) throws IOException {
                return new AtomicBoolean(c3031a.mo4728o0());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, AtomicBoolean atomicBoolean) throws IOException {
                c3033c.mo4750E0(atomicBoolean.get());
            }
        }.m107960d();
        f101409p = typeAdapterM107960d4;
        f101410q = m108138b(AtomicBoolean.class, typeAdapterM107960d4);
        TypeAdapter<AtomicIntegerArray> typeAdapterM107960d5 = new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.bind.TypeAdapters.10
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public AtomicIntegerArray mo18837e(C3031a c3031a) throws IOException {
                ArrayList arrayList = new ArrayList();
                c3031a.mo4720g();
                while (c3031a.mo4723i0()) {
                    try {
                        arrayList.add(Integer.valueOf(c3031a.mo4732q0()));
                    } catch (NumberFormatException e11) {
                        throw new JsonSyntaxException(e11);
                    }
                }
                c3031a.mo4731q();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicIntegerArray.set(i11, ((Integer) arrayList.get(i11)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, AtomicIntegerArray atomicIntegerArray) throws IOException {
                c3033c.mo4756i();
                int length = atomicIntegerArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    c3033c.mo4745A0(atomicIntegerArray.get(i11));
                }
                c3033c.mo4764q();
            }
        }.m107960d();
        f101411r = typeAdapterM107960d5;
        f101412s = m108138b(AtomicIntegerArray.class, typeAdapterM107960d5);
        f101413t = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.11
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                } else {
                    c3033c.mo4745A0(number.longValue());
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                try {
                    return Long.valueOf(c3031a.mo4733r0());
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException(e11);
                }
            }
        };
        f101414u = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.12
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                    return;
                }
                if (!(number instanceof Float)) {
                    number = Float.valueOf(number.floatValue());
                }
                c3033c.mo4747C0(number);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return Float.valueOf((float) c3031a.mo4730p0());
            }
        };
        f101415v = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.13
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Number number) throws IOException {
                if (number == null) {
                    c3033c.mo4761o0();
                } else {
                    c3033c.mo4774y0(number.doubleValue());
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Number mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return Double.valueOf(c3031a.mo4730p0());
            }
        };
        TypeAdapter<Character> typeAdapter5 = new TypeAdapter<Character>() { // from class: com.google.gson.internal.bind.TypeAdapters.14
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Character ch2) throws IOException {
                c3033c.mo4749D0(ch2 == null ? null : String.valueOf(ch2));
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Character mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                String strMo4739w0 = c3031a.mo4739w0();
                if (strMo4739w0.length() == 1) {
                    return Character.valueOf(strMo4739w0.charAt(0));
                }
                throw new JsonSyntaxException("Expecting character, got: " + strMo4739w0 + "; at " + c3031a.mo4719f0());
            }
        };
        f101416w = typeAdapter5;
        f101417x = m108139c(Character.TYPE, Character.class, typeAdapter5);
        TypeAdapter<String> typeAdapter6 = new TypeAdapter<String>() { // from class: com.google.gson.internal.bind.TypeAdapters.15
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public String mo18837e(C3031a c3031a) throws IOException {
                JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
                if (jsonTokenMo4741y0 == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                if (jsonTokenMo4741y0 == JsonToken.BOOLEAN) {
                    return Boolean.toString(c3031a.mo4728o0());
                }
                return c3031a.mo4739w0();
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, String str) throws IOException {
                c3033c.mo4749D0(str);
            }
        };
        f101418y = typeAdapter6;
        f101419z = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.bind.TypeAdapters.16
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public BigDecimal mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                String strMo4739w0 = c3031a.mo4739w0();
                try {
                    return new BigDecimal(strMo4739w0);
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as BigDecimal; at path " + c3031a.mo4719f0(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, BigDecimal bigDecimal) throws IOException {
                c3033c.mo4747C0(bigDecimal);
            }
        };
        f101370A = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.17
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public BigInteger mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                String strMo4739w0 = c3031a.mo4739w0();
                try {
                    return new BigInteger(strMo4739w0);
                } catch (NumberFormatException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as BigInteger; at path " + c3031a.mo4719f0(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, BigInteger bigInteger) throws IOException {
                c3033c.mo4747C0(bigInteger);
            }
        };
        f101371B = new TypeAdapter<LazilyParsedNumber>() { // from class: com.google.gson.internal.bind.TypeAdapters.18
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public LazilyParsedNumber mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return new LazilyParsedNumber(c3031a.mo4739w0());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, LazilyParsedNumber lazilyParsedNumber) throws IOException {
                c3033c.mo4747C0(lazilyParsedNumber);
            }
        };
        f101372C = m108138b(String.class, typeAdapter6);
        TypeAdapter<StringBuilder> typeAdapter7 = new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.bind.TypeAdapters.19
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, StringBuilder sb2) throws IOException {
                c3033c.mo4749D0(sb2 == null ? null : sb2.toString());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public StringBuilder mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return new StringBuilder(c3031a.mo4739w0());
            }
        };
        f101373D = typeAdapter7;
        f101374E = m108138b(StringBuilder.class, typeAdapter7);
        TypeAdapter<StringBuffer> typeAdapter8 = new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.bind.TypeAdapters.20
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, StringBuffer stringBuffer) throws IOException {
                c3033c.mo4749D0(stringBuffer == null ? null : stringBuffer.toString());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public StringBuffer mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return new StringBuffer(c3031a.mo4739w0());
            }
        };
        f101375F = typeAdapter8;
        f101376G = m108138b(StringBuffer.class, typeAdapter8);
        TypeAdapter<URL> typeAdapter9 = new TypeAdapter<URL>() { // from class: com.google.gson.internal.bind.TypeAdapters.21
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, URL url) throws IOException {
                c3033c.mo4749D0(url == null ? null : url.toExternalForm());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public URL mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                String strMo4739w0 = c3031a.mo4739w0();
                if ("null".equals(strMo4739w0)) {
                    return null;
                }
                return new URL(strMo4739w0);
            }
        };
        f101377H = typeAdapter9;
        f101378I = m108138b(URL.class, typeAdapter9);
        TypeAdapter<URI> typeAdapter10 = new TypeAdapter<URI>() { // from class: com.google.gson.internal.bind.TypeAdapters.22
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, URI uri) throws IOException {
                c3033c.mo4749D0(uri == null ? null : uri.toASCIIString());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public URI mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                try {
                    String strMo4739w0 = c3031a.mo4739w0();
                    if ("null".equals(strMo4739w0)) {
                        return null;
                    }
                    return new URI(strMo4739w0);
                } catch (URISyntaxException e11) {
                    throw new JsonIOException(e11);
                }
            }
        };
        f101379J = typeAdapter10;
        f101380K = m108138b(URI.class, typeAdapter10);
        TypeAdapter<InetAddress> typeAdapter11 = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.bind.TypeAdapters.23
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, InetAddress inetAddress) throws IOException {
                c3033c.mo4749D0(inetAddress == null ? null : inetAddress.getHostAddress());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public InetAddress mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return InetAddress.getByName(c3031a.mo4739w0());
            }
        };
        f101381L = typeAdapter11;
        f101382M = m108141e(InetAddress.class, typeAdapter11);
        TypeAdapter<UUID> typeAdapter12 = new TypeAdapter<UUID>() { // from class: com.google.gson.internal.bind.TypeAdapters.24
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, UUID uuid) throws IOException {
                c3033c.mo4749D0(uuid == null ? null : uuid.toString());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public UUID mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                String strMo4739w0 = c3031a.mo4739w0();
                try {
                    return UUID.fromString(strMo4739w0);
                } catch (IllegalArgumentException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as UUID; at path " + c3031a.mo4719f0(), e11);
                }
            }
        };
        f101383N = typeAdapter12;
        f101384O = m108138b(UUID.class, typeAdapter12);
        TypeAdapter<Currency> typeAdapterM107960d6 = new TypeAdapter<Currency>() { // from class: com.google.gson.internal.bind.TypeAdapters.25
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Currency mo18837e(C3031a c3031a) throws IOException {
                String strMo4739w0 = c3031a.mo4739w0();
                try {
                    return Currency.getInstance(strMo4739w0);
                } catch (IllegalArgumentException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as Currency; at path " + c3031a.mo4719f0(), e11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Currency currency) throws IOException {
                c3033c.mo4749D0(currency.getCurrencyCode());
            }
        }.m107960d();
        f101385P = typeAdapterM107960d6;
        f101386Q = m108138b(Currency.class, typeAdapterM107960d6);
        TypeAdapter<Calendar> typeAdapter13 = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.bind.TypeAdapters.26

            /* renamed from: a */
            public static final String f101420a = "year";

            /* renamed from: b */
            public static final String f101421b = "month";

            /* renamed from: c */
            public static final String f101422c = "dayOfMonth";

            /* renamed from: d */
            public static final String f101423d = "hourOfDay";

            /* renamed from: e */
            public static final String f101424e = "minute";

            /* renamed from: f */
            public static final String f101425f = "second";

            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Calendar calendar) throws IOException {
                if (calendar == null) {
                    c3033c.mo4761o0();
                    return;
                }
                c3033c.mo4757j();
                c3033c.mo4759m0("year");
                c3033c.mo4745A0(calendar.get(1));
                c3033c.mo4759m0(f101421b);
                c3033c.mo4745A0(calendar.get(2));
                c3033c.mo4759m0(f101422c);
                c3033c.mo4745A0(calendar.get(5));
                c3033c.mo4759m0(f101423d);
                c3033c.mo4745A0(calendar.get(11));
                c3033c.mo4759m0(f101424e);
                c3033c.mo4745A0(calendar.get(12));
                c3033c.mo4759m0(f101425f);
                c3033c.mo4745A0(calendar.get(13));
                c3033c.mo4770v();
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Calendar mo18837e(C3031a c3031a) throws IOException, NumberFormatException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                c3031a.mo4721h();
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (c3031a.mo4741y0() != JsonToken.END_OBJECT) {
                    String strMo4734s0 = c3031a.mo4734s0();
                    int iMo4732q0 = c3031a.mo4732q0();
                    if ("year".equals(strMo4734s0)) {
                        i11 = iMo4732q0;
                    } else if (f101421b.equals(strMo4734s0)) {
                        i12 = iMo4732q0;
                    } else if (f101422c.equals(strMo4734s0)) {
                        i13 = iMo4732q0;
                    } else if (f101423d.equals(strMo4734s0)) {
                        i14 = iMo4732q0;
                    } else if (f101424e.equals(strMo4734s0)) {
                        i15 = iMo4732q0;
                    } else if (f101425f.equals(strMo4734s0)) {
                        i16 = iMo4732q0;
                    }
                }
                c3031a.mo4737v();
                return new GregorianCalendar(i11, i12, i13, i14, i15, i16);
            }
        };
        f101387R = typeAdapter13;
        f101388S = m108140d(Calendar.class, GregorianCalendar.class, typeAdapter13);
        TypeAdapter<Locale> typeAdapter14 = new TypeAdapter<Locale>() { // from class: com.google.gson.internal.bind.TypeAdapters.27
            @Override // com.google.gson.TypeAdapter
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, Locale locale) throws IOException {
                c3033c.mo4749D0(locale == null ? null : locale.toString());
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Locale mo18837e(C3031a c3031a) throws IOException {
                String strNextToken;
                String strNextToken2;
                String strNextToken3 = null;
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(c3031a.mo4739w0(), "_");
                if (stringTokenizer.hasMoreElements()) {
                    strNextToken = stringTokenizer.nextToken();
                } else {
                    strNextToken = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    strNextToken2 = stringTokenizer.nextToken();
                } else {
                    strNextToken2 = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    strNextToken3 = stringTokenizer.nextToken();
                }
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                if (strNextToken3 == null) {
                    return new Locale(strNextToken, strNextToken2);
                }
                return new Locale(strNextToken, strNextToken2, strNextToken3);
            }
        };
        f101389T = typeAdapter14;
        f101390U = m108138b(Locale.class, typeAdapter14);
        TypeAdapter<AbstractC26866i> typeAdapter15 = new TypeAdapter<AbstractC26866i>() { // from class: com.google.gson.internal.bind.TypeAdapters.28
            @Override // com.google.gson.TypeAdapter
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public AbstractC26866i mo18837e(C3031a c3031a) throws IOException {
                if (c3031a instanceof C26923a) {
                    return ((C26923a) c3031a).m108205L0();
                }
                JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
                AbstractC26866i abstractC26866iM108184l = m108184l(c3031a, jsonTokenMo4741y0);
                if (abstractC26866iM108184l == null) {
                    return m108183k(c3031a, jsonTokenMo4741y0);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (c3031a.mo4723i0()) {
                        String strMo4734s0 = abstractC26866iM108184l instanceof C26941k ? c3031a.mo4734s0() : null;
                        JsonToken jsonTokenMo4741y02 = c3031a.mo4741y0();
                        AbstractC26866i abstractC26866iM108184l2 = m108184l(c3031a, jsonTokenMo4741y02);
                        boolean z11 = abstractC26866iM108184l2 != null;
                        if (abstractC26866iM108184l2 == null) {
                            abstractC26866iM108184l2 = m108183k(c3031a, jsonTokenMo4741y02);
                        }
                        if (abstractC26866iM108184l instanceof C26863f) {
                            ((C26863f) abstractC26866iM108184l).m108001B(abstractC26866iM108184l2);
                        } else {
                            ((C26941k) abstractC26866iM108184l).m108256B(strMo4734s0, abstractC26866iM108184l2);
                        }
                        if (z11) {
                            arrayDeque.addLast(abstractC26866iM108184l);
                            abstractC26866iM108184l = abstractC26866iM108184l2;
                        }
                    } else {
                        if (abstractC26866iM108184l instanceof C26863f) {
                            c3031a.mo4731q();
                        } else {
                            c3031a.mo4737v();
                        }
                        if (arrayDeque.isEmpty()) {
                            return abstractC26866iM108184l;
                        }
                        abstractC26866iM108184l = (AbstractC26866i) arrayDeque.removeLast();
                    }
                }
            }

            /* renamed from: k */
            public final AbstractC26866i m108183k(C3031a c3031a, JsonToken jsonToken) throws IOException {
                int i11 = C26922a.f101445a[jsonToken.ordinal()];
                if (i11 == 1) {
                    return new C26943m(new LazilyParsedNumber(c3031a.mo4739w0()));
                }
                if (i11 == 2) {
                    return new C26943m(c3031a.mo4739w0());
                }
                if (i11 == 3) {
                    return new C26943m(Boolean.valueOf(c3031a.mo4728o0()));
                }
                if (i11 == 6) {
                    c3031a.mo4736u0();
                    return C26940j.f101486a;
                }
                throw new IllegalStateException("Unexpected token: " + jsonToken);
            }

            /* renamed from: l */
            public final AbstractC26866i m108184l(C3031a c3031a, JsonToken jsonToken) throws IOException {
                int i11 = C26922a.f101445a[jsonToken.ordinal()];
                if (i11 == 4) {
                    c3031a.mo4720g();
                    return new C26863f();
                }
                if (i11 != 5) {
                    return null;
                }
                c3031a.mo4721h();
                return new C26941k();
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public void mo18838i(C3033c c3033c, AbstractC26866i abstractC26866i) throws IOException {
                if (abstractC26866i == null || abstractC26866i.m108035y()) {
                    c3033c.mo4761o0();
                    return;
                }
                if (abstractC26866i.m108029A()) {
                    C26943m c26943mM108033r = abstractC26866i.m108033r();
                    if (c26943mM108033r.m108280F()) {
                        c3033c.mo4747C0(c26943mM108033r.mo108025t());
                        return;
                    } else if (c26943mM108033r.m108279C()) {
                        c3033c.mo4750E0(c26943mM108033r.mo108018e());
                        return;
                    } else {
                        c3033c.mo4749D0(c26943mM108033r.mo108027w());
                        return;
                    }
                }
                if (abstractC26866i.m108034x()) {
                    c3033c.mo4756i();
                    Iterator<AbstractC26866i> it = abstractC26866i.m108030m().iterator();
                    while (it.hasNext()) {
                        mo18838i(c3033c, it.next());
                    }
                    c3033c.mo4764q();
                    return;
                }
                if (!abstractC26866i.m108036z()) {
                    throw new IllegalArgumentException("Couldn't write " + abstractC26866i.getClass());
                }
                c3033c.mo4757j();
                for (Map.Entry<String, AbstractC26866i> entry : abstractC26866i.m108032o().m108263J()) {
                    c3033c.mo4759m0(entry.getKey());
                    mo18838i(c3033c, entry.getValue());
                }
                c3033c.mo4770v();
            }
        };
        f101391V = typeAdapter15;
        f101392W = m108141e(AbstractC26866i.class, typeAdapter15);
        f101393X = new InterfaceC26948r() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
                Class<? super T> clsM2968f = c2815a.m2968f();
                if (Enum.class.isAssignableFrom(clsM2968f) && clsM2968f != Enum.class) {
                    if (!clsM2968f.isEnum()) {
                        clsM2968f = clsM2968f.getSuperclass();
                    }
                    return new EnumTypeAdapter(clsM2968f);
                }
                return null;
            }
        };
    }

    /* renamed from: a */
    public static <TT> InterfaceC26948r m108137a(final C2815a<TT> c2815a, final TypeAdapter<TT> typeAdapter) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a2) {
                if (c2815a2.equals(c2815a)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    /* renamed from: b */
    public static <TT> InterfaceC26948r m108138b(final Class<TT> cls, final TypeAdapter<TT> typeAdapter) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }

            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
                if (c2815a.m2968f() == cls) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    /* renamed from: c */
    public static <TT> InterfaceC26948r m108139c(final Class<TT> cls, final Class<TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }

            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
                Class<? super T> clsM2968f = c2815a.m2968f();
                if (clsM2968f != cls && clsM2968f != cls2) {
                    return null;
                }
                return typeAdapter;
            }
        };
    }

    /* renamed from: d */
    public static <TT> InterfaceC26948r m108140d(final Class<TT> cls, final Class<? extends TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + typeAdapter + "]";
            }

            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
                Class<? super T> clsM2968f = c2815a.m2968f();
                if (clsM2968f != cls && clsM2968f != cls2) {
                    return null;
                }
                return typeAdapter;
            }
        };
    }

    /* renamed from: e */
    public static <T1> InterfaceC26948r m108141e(final Class<T1> cls, final TypeAdapter<T1> typeAdapter) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }

            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T2> TypeAdapter<T2> mo108057a(Gson gson, C2815a<T2> c2815a) {
                final Class<? super T2> clsM2968f = c2815a.m2968f();
                if (!cls.isAssignableFrom(clsM2968f)) {
                    return null;
                }
                return (TypeAdapter<T2>) new TypeAdapter<T1>() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: e */
                    public T1 mo18837e(C3031a c3031a) throws IOException {
                        T1 t12 = (T1) typeAdapter.mo18837e(c3031a);
                        if (t12 == null || clsM2968f.isInstance(t12)) {
                            return t12;
                        }
                        throw new JsonSyntaxException("Expected a " + clsM2968f.getName() + " but was " + t12.getClass().getName() + "; at path " + c3031a.mo4719f0());
                    }

                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: i */
                    public void mo18838i(C3033c c3033c, T1 t12) throws IOException {
                        typeAdapter.mo18838i(c3033c, t12);
                    }
                };
            }
        };
    }

    public TypeAdapters() {
        throw new UnsupportedOperationException();
    }
}
