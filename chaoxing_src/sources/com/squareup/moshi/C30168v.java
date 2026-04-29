package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.text.C36700v0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30168v {

    /* renamed from: b */
    public static final String f114767b = "Expected %s but was %s at path %s";

    /* renamed from: a */
    public static final AbstractC30154h.e f114766a = new c();

    /* renamed from: c */
    public static final AbstractC30154h<Boolean> f114768c = new d();

    /* renamed from: d */
    public static final AbstractC30154h<Byte> f114769d = new e();

    /* renamed from: e */
    public static final AbstractC30154h<Character> f114770e = new f();

    /* renamed from: f */
    public static final AbstractC30154h<Double> f114771f = new g();

    /* renamed from: g */
    public static final AbstractC30154h<Float> f114772g = new h();

    /* renamed from: h */
    public static final AbstractC30154h<Integer> f114773h = new i();

    /* renamed from: i */
    public static final AbstractC30154h<Long> f114774i = new j();

    /* renamed from: j */
    public static final AbstractC30154h<Short> f114775j = new k();

    /* renamed from: k */
    public static final AbstractC30154h<String> f114776k = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$a */
    public class a extends AbstractC30154h<String> {
        public String toString() {
            return "JsonAdapter(String)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public String mo121129b(JsonReader jsonReader) throws IOException {
            return jsonReader.mo121986o0();
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, String str) throws IOException {
            abstractC30163q.mo122068B0(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$d */
    public class d extends AbstractC30154h<Boolean> {
        public String toString() {
            return "JsonAdapter(Boolean)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Boolean mo121129b(JsonReader jsonReader) throws IOException {
            return Boolean.valueOf(jsonReader.mo121973D());
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Boolean bool) throws IOException {
            abstractC30163q.mo122069D0(bool.booleanValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$e */
    public class e extends AbstractC30154h<Byte> {
        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Byte mo121129b(JsonReader jsonReader) throws IOException {
            return Byte.valueOf((byte) C30168v.m122142a(jsonReader, "a byte", -128, 255));
        }

        public String toString() {
            return "JsonAdapter(Byte)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Byte b11) throws IOException {
            abstractC30163q.mo122085y0(b11.intValue() & 255);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$f */
    public class f extends AbstractC30154h<Character> {
        public String toString() {
            return "JsonAdapter(Character)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Character mo121129b(JsonReader jsonReader) throws IOException {
            String strMo121986o0 = jsonReader.mo121986o0();
            if (strMo121986o0.length() <= 1) {
                return Character.valueOf(strMo121986o0.charAt(0));
            }
            throw new JsonDataException(String.format(C30168v.f114767b, "a char", C36700v0.f136558b + strMo121986o0 + C36700v0.f136558b, jsonReader.getPath()));
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Character ch2) throws IOException {
            abstractC30163q.mo122068B0(ch2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$g */
    public class g extends AbstractC30154h<Double> {
        public String toString() {
            return "JsonAdapter(Double)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Double mo121129b(JsonReader jsonReader) throws IOException {
            return Double.valueOf(jsonReader.mo121976c0());
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Double d11) throws IOException {
            abstractC30163q.mo122084x0(d11.doubleValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$h */
    public class h extends AbstractC30154h<Float> {
        public String toString() {
            return "JsonAdapter(Float)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Float mo121129b(JsonReader jsonReader) throws IOException {
            float fMo121976c0 = (float) jsonReader.mo121976c0();
            if (!jsonReader.m121994v() && Float.isInfinite(fMo121976c0)) {
                throw new JsonDataException("JSON forbids NaN and infinities: " + fMo121976c0 + " at path " + jsonReader.getPath());
            }
            return Float.valueOf(fMo121976c0);
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Float f11) throws IOException {
            f11.getClass();
            abstractC30163q.mo122067A0(f11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$i */
    public class i extends AbstractC30154h<Integer> {
        public String toString() {
            return "JsonAdapter(Integer)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer mo121129b(JsonReader jsonReader) throws IOException {
            return Integer.valueOf(jsonReader.mo121977f0());
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Integer num) throws IOException {
            abstractC30163q.mo122085y0(num.intValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$j */
    public class j extends AbstractC30154h<Long> {
        public String toString() {
            return "JsonAdapter(Long)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Long mo121129b(JsonReader jsonReader) throws IOException {
            return Long.valueOf(jsonReader.mo121981i0());
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Long l11) throws IOException {
            abstractC30163q.mo122085y0(l11.longValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$k */
    public class k extends AbstractC30154h<Short> {
        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Short mo121129b(JsonReader jsonReader) throws IOException {
            return Short.valueOf((short) C30168v.m122142a(jsonReader, "a short", -32768, 32767));
        }

        public String toString() {
            return "JsonAdapter(Short)";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, Short sh2) throws IOException {
            abstractC30163q.mo122085y0(sh2.intValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$l */
    public static final class l<T extends Enum<T>> extends AbstractC30154h<T> {

        /* renamed from: a */
        public final Class<T> f114778a;

        /* renamed from: b */
        public final String[] f114779b;

        /* renamed from: c */
        public final T[] f114780c;

        /* renamed from: d */
        public final JsonReader.C30138b f114781d;

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public T mo121129b(JsonReader jsonReader) throws IOException {
            int iMo121996w0 = jsonReader.mo121996w0(this.f114781d);
            if (iMo121996w0 != -1) {
                return this.f114780c[iMo121996w0];
            }
            String path = jsonReader.getPath();
            throw new JsonDataException("Expected one of " + Arrays.asList(this.f114779b) + " but was " + jsonReader.mo121986o0() + " at path " + path);
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo121130m(AbstractC30163q abstractC30163q, T t11) throws IOException {
            abstractC30163q.mo122068B0(this.f114779b[t11.ordinal()]);
        }

        public String toString() {
            return "JsonAdapter(" + this.f114778a.getName() + ")";
        }

        public l(Class<T> cls) {
            this.f114778a = cls;
            try {
                T[] enumConstants = cls.getEnumConstants();
                this.f114780c = enumConstants;
                this.f114779b = new String[enumConstants.length];
                int i11 = 0;
                while (true) {
                    T[] tArr = this.f114780c;
                    if (i11 < tArr.length) {
                        String strName = tArr[i11].name();
                        this.f114779b[i11] = C37858c.m155803q(strName, cls.getField(strName));
                        i11++;
                    } else {
                        this.f114781d = JsonReader.C30138b.m122000a(this.f114779b);
                        return;
                    }
                }
            } catch (NoSuchFieldException e11) {
                throw new AssertionError("Missing field in " + cls.getName(), e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$m */
    public static final class m extends AbstractC30154h<Object> {

        /* renamed from: a */
        public final C30166t f114782a;

        /* renamed from: b */
        public final AbstractC30154h<List> f114783b;

        /* renamed from: c */
        public final AbstractC30154h<Map> f114784c;

        /* renamed from: d */
        public final AbstractC30154h<String> f114785d;

        /* renamed from: e */
        public final AbstractC30154h<Double> f114786e;

        /* renamed from: f */
        public final AbstractC30154h<Boolean> f114787f;

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: b */
        public Object mo121129b(JsonReader jsonReader) throws IOException {
            switch (b.f114777a[jsonReader.mo121989q0().ordinal()]) {
                case 1:
                    return this.f114783b.mo121129b(jsonReader);
                case 2:
                    return this.f114784c.mo121129b(jsonReader);
                case 3:
                    return this.f114785d.mo121129b(jsonReader);
                case 4:
                    return this.f114786e.mo121129b(jsonReader);
                case 5:
                    return this.f114787f.mo121129b(jsonReader);
                case 6:
                    return jsonReader.mo121984m0();
                default:
                    throw new IllegalStateException("Expected a value but was " + jsonReader.mo121989q0() + " at path " + jsonReader.getPath());
            }
        }

        /* renamed from: p */
        public final Class<?> m122163p(Class<?> cls) {
            return Map.class.isAssignableFrom(cls) ? Map.class : Collection.class.isAssignableFrom(cls) ? Collection.class : cls;
        }

        public String toString() {
            return "JsonAdapter(Object)";
        }

        public m(C30166t c30166t) {
            this.f114782a = c30166t;
            this.f114783b = c30166t.m122120c(List.class);
            this.f114784c = c30166t.m122120c(Map.class);
            this.f114785d = c30166t.m122120c(String.class);
            this.f114786e = c30166t.m122120c(Double.class);
            this.f114787f = c30166t.m122120c(Boolean.class);
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, Object obj) throws IOException {
            Class<?> cls = obj.getClass();
            if (cls == Object.class) {
                abstractC30163q.mo122078i();
                abstractC30163q.mo122083v();
            } else {
                this.f114782a.m122123f(m122163p(cls), C37858c.f139795a).mo121130m(abstractC30163q, obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114777a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f114777a = iArr;
            try {
                iArr[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114777a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114777a[JsonReader.Token.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114777a[JsonReader.Token.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114777a[JsonReader.Token.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114777a[JsonReader.Token.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.v$c */
    public class c implements AbstractC30154h.e {
        @Override // com.squareup.moshi.AbstractC30154h.e
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
            if (!set.isEmpty()) {
                return null;
            }
            if (type == Boolean.TYPE) {
                return C30168v.f114768c;
            }
            if (type == Byte.TYPE) {
                return C30168v.f114769d;
            }
            if (type == Character.TYPE) {
                return C30168v.f114770e;
            }
            if (type == Double.TYPE) {
                return C30168v.f114771f;
            }
            if (type == Float.TYPE) {
                return C30168v.f114772g;
            }
            if (type == Integer.TYPE) {
                return C30168v.f114773h;
            }
            if (type == Long.TYPE) {
                return C30168v.f114774i;
            }
            if (type == Short.TYPE) {
                return C30168v.f114775j;
            }
            if (type == Boolean.class) {
                return C30168v.f114768c.m122044j();
            }
            if (type == Byte.class) {
                return C30168v.f114769d.m122044j();
            }
            if (type == Character.class) {
                return C30168v.f114770e.m122044j();
            }
            if (type == Double.class) {
                return C30168v.f114771f.m122044j();
            }
            if (type == Float.class) {
                return C30168v.f114772g.m122044j();
            }
            if (type == Integer.class) {
                return C30168v.f114773h.m122044j();
            }
            if (type == Long.class) {
                return C30168v.f114774i.m122044j();
            }
            if (type == Short.class) {
                return C30168v.f114775j.m122044j();
            }
            if (type == String.class) {
                return C30168v.f114776k.m122044j();
            }
            if (type == Object.class) {
                return new m(c30166t).m122044j();
            }
            Class<?> clsM122173j = C30170x.m122173j(type);
            AbstractC30154h<?> abstractC30154hM155792f = C37858c.m155792f(c30166t, type, clsM122173j);
            if (abstractC30154hM155792f != null) {
                return abstractC30154hM155792f;
            }
            if (!clsM122173j.isEnum()) {
                return null;
            }
            return new l(clsM122173j).m122044j();
        }
    }

    /* renamed from: a */
    public static int m122142a(JsonReader jsonReader, String str, int i11, int i12) throws IOException {
        int iMo121977f0 = jsonReader.mo121977f0();
        if (iMo121977f0 >= i11 && iMo121977f0 <= i12) {
            return iMo121977f0;
        }
        throw new JsonDataException(String.format(f114767b, str, Integer.valueOf(iMo121977f0), jsonReader.getPath()));
    }
}
