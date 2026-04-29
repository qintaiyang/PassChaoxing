package com.alibaba.fastjson;

import androidx.activity.C0264s;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.AbstractC3755a;
import com.alibaba.fastjson.serializer.AbstractC3759c;
import com.alibaba.fastjson.serializer.C3773o;
import com.alibaba.fastjson.serializer.C3781w;
import com.alibaba.fastjson.serializer.InterfaceC3765g;
import com.alibaba.fastjson.serializer.InterfaceC3768j;
import com.alibaba.fastjson.serializer.InterfaceC3774p;
import com.alibaba.fastjson.serializer.InterfaceC3782x;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4251i0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.C40917c7;
import p1035w1.C41018p2;
import p1069x0.C41261c;
import p772n0.C37835j;
import p797o0.InterfaceC38038f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3746g {
    public static final String VERSION = "2.0.19";
    private static TimeZone DEFAULT_TIME_ZONE = TimeZone.getDefault();
    static final b CACHE = new b();
    static final AtomicReferenceFieldUpdater<b, char[]> CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(b.class, char[].class, "a");
    public static TimeZone defaultTimeZone = DEFAULT_TIME_ZONE;
    public static Locale defaultLocale = Locale.getDefault();
    public static String DEFAULT_TYPE_KEY = C41018p2.f149107x;
    public static String DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static int DEFAULT_PARSER_FEATURE = ((((((Feature.AutoCloseSource.getMask() | Feature.InternFieldNames.getMask()) | Feature.UseBigDecimal.getMask()) | Feature.AllowUnQuotedFieldNames.getMask()) | Feature.AllowSingleQuotes.getMask()) | Feature.AllowArbitraryCommas.getMask()) | Feature.SortFeidFastMatch.getMask()) | Feature.IgnoreNotMatch.getMask();
    public static int DEFAULT_GENERATE_FEATURE = ((SerializerFeature.QuoteFieldNames.getMask() | SerializerFeature.SkipTransientField.getMask()) | SerializerFeature.WriteEnumUsingName.getMask()) | SerializerFeature.SortField.getMask();
    static final Supplier<List> arraySupplier = new Supplier() { // from class: com.alibaba.fastjson.d
        @Override // java.util.function.Supplier
        public final Object get() {
            return new JSONArray();
        }
    };
    static final Supplier<Map> defaultSupplier = new Supplier() { // from class: com.alibaba.fastjson.e
        @Override // java.util.function.Supplier
        public final Object get() {
            return new JSONObject();
        }
    };
    static final Supplier<Map> orderedSupplier = new Supplier() { // from class: com.alibaba.fastjson.f
        @Override // java.util.function.Supplier
        public final Object get() {
            return AbstractC3746g.m9797a();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.g$b */
    public static class b {

        /* renamed from: a */
        public volatile char[] f7421a;
    }

    public static JSONReader.C3837b createReadContext(int i11, Feature... featureArr) {
        return createReadContext(C3885l.m10613q(), i11, featureArr);
    }

    public static JSONWriter.C3839a createWriteContext(C3781w c3781w, int i11, SerializerFeature... serializerFeatureArr) {
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i11 |= serializerFeature.mask;
        }
        JSONWriter.C3839a c3839a = new JSONWriter.C3839a(c3781w.m9900g());
        if (c3781w.f7484a) {
            c3839a.m10350b(JSONWriter.Feature.FieldBased);
        }
        PropertyNamingStrategy propertyNamingStrategy = c3781w.f7485b;
        if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
            configFilter(c3839a, C3773o.m9892d(propertyNamingStrategy));
        }
        if ((SerializerFeature.DisableCircularReferenceDetect.mask & i11) == 0) {
            c3839a.m10350b(JSONWriter.Feature.ReferenceDetection);
        }
        if ((SerializerFeature.UseISO8601DateFormat.mask & i11) != 0) {
            c3839a.m10342F("iso8601");
        } else {
            c3839a.m10342F("millis");
        }
        if ((SerializerFeature.WriteMapNullValue.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteMapNullValue);
        }
        if ((SerializerFeature.WriteNullListAsEmpty.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteNullListAsEmpty);
        }
        if ((SerializerFeature.WriteNullStringAsEmpty.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteNullStringAsEmpty);
        }
        if ((SerializerFeature.WriteNullNumberAsZero.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteNullNumberAsZero);
        }
        if ((SerializerFeature.WriteNullBooleanAsFalse.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteNullBooleanAsFalse);
        }
        if ((SerializerFeature.BrowserCompatible.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.BrowserCompatible);
        }
        if ((SerializerFeature.WriteClassName.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteClassName);
        }
        if ((SerializerFeature.WriteNonStringValueAsString.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteNonStringValueAsString);
        }
        if ((SerializerFeature.WriteEnumUsingToString.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteEnumUsingToString);
        }
        if ((SerializerFeature.WriteEnumUsingName.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteEnumsUsingName);
        }
        if ((SerializerFeature.NotWriteRootClassName.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.NotWriteRootClassName);
        }
        if ((SerializerFeature.IgnoreErrorGetter.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.IgnoreErrorGetter);
        }
        if ((SerializerFeature.WriteDateUseDateFormat.mask & i11) != 0) {
            c3839a.m10342F(DEFFAULT_DATE_FORMAT);
        }
        if ((SerializerFeature.BeanToArray.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.BeanToArray);
        }
        if ((SerializerFeature.UseSingleQuotes.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.UseSingleQuotes);
        }
        if ((SerializerFeature.MapSortField.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.MapSortField);
        }
        if ((SerializerFeature.PrettyFormat.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.PrettyFormat);
        }
        if ((SerializerFeature.WriteNonStringKeyAsString.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.WriteNonStringKeyAsString);
        }
        if ((SerializerFeature.IgnoreNonFieldGetter.mask & i11) != 0) {
            c3839a.m10350b(JSONWriter.Feature.IgnoreNonFieldGetter);
        }
        TimeZone timeZone = defaultTimeZone;
        if (timeZone != null && timeZone != DEFAULT_TIME_ZONE) {
            c3839a.m10348L(timeZone.toZoneId());
        }
        c3839a.m10350b(JSONWriter.Feature.WriteByteArrayAsBase64);
        return c3839a;
    }

    public static Object parse(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                Object objMo10083Z1 = (!jSONReaderM9994D1.mo10076X0() || jSONReaderM9994D1.m10086a1(0L)) ? jSONReaderM9994D1.mo10083Z1() : jSONReaderM9994D1.mo10065T1(JSONObject.class);
                jSONReaderM9994D1.close();
                return objMo10083Z1;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static JSONArray parseArray(String str, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            if (jSONReaderM9994D1.mo10139p1()) {
                jSONReaderM9994D1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM9994D1.m10074W1(jSONArray);
            jSONReaderM9994D1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM9994D1 != null) {
                try {
                    jSONReaderM9994D1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static JSONObject parseObject(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
        try {
            HashMap map = new HashMap();
            jSONReaderM9994D1.m10077X1(map, 0L);
            JSONObject jSONObject = new JSONObject(map);
            jSONReaderM9994D1.m10041H0(jSONObject);
            return jSONObject;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static Object toJSON(Object obj) {
        if (obj instanceof AbstractC3746g) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj));
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static byte[] toJSONBytes(Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, i11, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static String toJSONString(Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, String str, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, i11, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3839aCreateWriteContext.m10342F(str);
        }
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
            try {
                jSONWriterM10207L0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10207L0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONString error", e12);
        }
    }

    public static String toJSONStringZ(Object obj, C3781w c3781w, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, c3781w, new InterfaceC3782x[0], null, 0, serializerFeatureArr);
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, SerializerFeature... serializerFeatureArr) throws IOException {
        return writeJSONString(outputStream, obj, new InterfaceC3782x[0], serializerFeatureArr);
    }

    public <T> T toJavaObject(C3753n c3753n) {
        return (T) toJavaObject(c3753n != null ? c3753n.m9833a() : Object.class);
    }

    public abstract <T> T toJavaObject(Class<T> cls);

    public abstract <T> T toJavaObject(Type type);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7420a;

        static {
            int[] iArr = new int[Feature.values().length];
            f7420a = iArr;
            try {
                iArr[Feature.SupportArrayToBean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7420a[Feature.SupportAutoType.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7420a[Feature.ErrorOnEnumNotMatch.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7420a[Feature.SupportNonPublicField.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Map m9797a() {
        return new JSONObject(true);
    }

    public static void addMixInAnnotations(Type type, Type type2) {
        if (type == null || type2 == null) {
            return;
        }
        Class cls = (Class) type;
        Class cls2 = (Class) type2;
        C3885l.m10613q().m10680u(cls, cls2);
        C3885l.m10615s().m166031n(cls, cls2);
    }

    public static void configFilter(JSONWriter.C3839a c3839a, InterfaceC3782x interfaceC3782x) {
        if (interfaceC3782x instanceof InterfaceC3774p) {
            c3839a.m10344H((InterfaceC3774p) interfaceC3782x);
        }
        if (interfaceC3782x instanceof InterfaceC0032g0) {
            c3839a.m10347K((InterfaceC0032g0) interfaceC3782x);
        }
        if (interfaceC3782x instanceof InterfaceC0050y) {
            c3839a.m10346J((InterfaceC0050y) interfaceC3782x);
        }
        if (interfaceC3782x instanceof InterfaceC0049x) {
            c3839a.m10345I((InterfaceC0049x) interfaceC3782x);
        }
        if (interfaceC3782x instanceof AbstractC3759c) {
            c3839a.m10339C((AbstractC3759c) interfaceC3782x);
        }
        if (interfaceC3782x instanceof AbstractC3755a) {
            c3839a.m10338B((AbstractC3755a) interfaceC3782x);
        }
        if (interfaceC3782x instanceof InterfaceC3768j) {
            c3839a.m10343G((InterfaceC3768j) interfaceC3782x);
        }
        if (interfaceC3782x instanceof InterfaceC3765g) {
            c3839a.m10341E((InterfaceC3765g) interfaceC3782x);
        }
    }

    public static JSONReader.C3837b createReadContext(ObjectReaderProvider objectReaderProvider, int i11, Feature... featureArr) {
        for (Feature feature : featureArr) {
            i11 |= feature.mask;
        }
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProvider);
        if ((Feature.UseBigDecimal.mask & i11) == 0) {
            c3837b.m10178d(JSONReader.Feature.UseBigDecimalForDoubles);
        }
        if ((Feature.SupportArrayToBean.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.SupportArrayToBean);
        }
        if ((Feature.ErrorOnEnumNotMatch.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.ErrorOnEnumNotMatch);
        }
        if ((Feature.SupportNonPublicField.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.FieldBased);
        }
        if ((Feature.SupportClassForName.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.SupportClassForName);
        }
        if ((Feature.TrimStringFieldValue.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.TrimString);
        }
        if ((Feature.ErrorOnNotSupportAutoType.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.ErrorOnNotSupportAutoType);
        }
        if ((Feature.AllowUnQuotedFieldNames.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.AllowUnQuotedFieldNames);
        }
        if ((Feature.UseNativeJavaObject.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.UseNativeObject);
        } else {
            c3837b.m10195u(arraySupplier);
            c3837b.m10200z((Feature.OrderedField.mask & i11) != 0 ? orderedSupplier : defaultSupplier);
        }
        if ((Feature.NonStringKeyAsString.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.NonStringKeyAsString);
        }
        if ((Feature.DisableFieldSmartMatch.mask & i11) == 0) {
            c3837b.m10178d(JSONReader.Feature.SupportSmartMatch);
        }
        if ((Feature.SupportAutoType.mask & i11) != 0) {
            c3837b.m10178d(JSONReader.Feature.SupportAutoType);
        }
        String str = DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str)) {
            c3837b.m10196v(str);
        }
        c3837b.m10178d(JSONReader.Feature.Base64StringAsByteArray);
        return c3837b;
    }

    public static String toJSONStringWithDateFormat(Object obj, String str, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
        try {
            c3839aCreateWriteContext.m10342F(str);
            if (obj == null) {
                jSONWriterM10207L0.mo10277g2();
            } else {
                c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
            }
            String string = jSONWriterM10207L0.toString();
            jSONWriterM10207L0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10207L0 == null) {
                throw th2;
            }
            try {
                jSONWriterM10207L0.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, InterfaceC3782x[] interfaceC3782xArr) throws IOException {
        return writeJSONString(outputStream, obj, interfaceC3782xArr, new SerializerFeature[0]);
    }

    static {
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        objectReaderProviderM10613q.m10682w(new C3740a(objectReaderProviderM10613q));
        C40917c7 c40917c7M10615s = C3885l.m10615s();
        c40917c7M10615s.m166033p(new C3741b(c40917c7M10615s));
    }

    public static void clearMixInAnnotations() {
        C3885l.m10613q().m10667h();
        C3885l.m10615s().m166023d();
    }

    public static Type getMixInAnnotations(Type type) {
        Class cls = (Class) type;
        Class clsMo10660a = C3885l.m10613q().mo10660a(cls);
        if (clsMo10660a == null) {
            return C3885l.m10615s().mo10660a(cls);
        }
        return clsMo10660a;
    }

    public static boolean isValid(String str) {
        return C3853d.m10487i(str);
    }

    public static boolean isValidArray(String str) {
        return C3853d.m10497m(str);
    }

    public static boolean isValidObject(String str) {
        return C3853d.m10501o(str);
    }

    public static void removeMixInAnnotations(Type type) {
        Class cls = (Class) type;
        C3885l.m10613q().m10680u(cls, null);
        C3885l.m10615s().m166031n(cls, null);
    }

    public static <T> T toJavaObject(AbstractC3746g abstractC3746g, Class<T> cls) {
        if (abstractC3746g instanceof JSONObject) {
            return (T) ((JSONObject) abstractC3746g).toJavaObject((Class) cls);
        }
        return (T) parseObject(toJSONString(abstractC3746g), cls);
    }

    public static final int writeJSONString(OutputStream outputStream, Charset charset, Object obj, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10225D = jSONWriterM10217V0.mo10225D(charset);
                outputStream.write(bArrMo10225D);
                int length = bArrMo10225D.length;
                jSONWriterM10217V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("writeJSONString error", e12);
        }
    }

    public String toString(SerializerFeature... serializerFeatureArr) {
        return toJSONString(this, serializerFeatureArr);
    }

    public static Object toJSON(Object obj, C3781w c3781w) {
        if (obj instanceof AbstractC3746g) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj, c3781w, new SerializerFeature[0]));
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static JSONArray parseArray(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
        try {
            ArrayList arrayList = new ArrayList();
            jSONReaderM9994D1.m10074W1(arrayList);
            JSONArray jSONArray = new JSONArray(arrayList);
            jSONReaderM9994D1.m10041H0(jSONArray);
            return jSONArray;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static Object parse(String str, int i11) {
        return parse(str, C37835j.f139702g, i11);
    }

    public static JSONObject parseObject(String str, Feature... featureArr) {
        Map map;
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837bCreateReadContext);
        String str2 = DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str2)) {
            c3837bCreateReadContext.m10196v(str2);
        }
        int length = featureArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                map = new HashMap();
                break;
            }
            if (featureArr[i11] == Feature.OrderedField) {
                map = new LinkedHashMap();
                break;
            }
            try {
                i11++;
            } catch (com.alibaba.fastjson2.JSONException e11) {
                Throwable cause = e11.getCause();
                if (cause == null) {
                    cause = e11;
                }
                throw new JSONException(e11.getMessage(), cause);
            }
        }
        jSONReaderM9994D1.m10077X1(map, 0L);
        JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
        jSONReaderM9994D1.m10041H0(jSONObject);
        return jSONObject;
    }

    public static Object toJSON(Object obj, C37835j c37835j) {
        if (obj instanceof AbstractC3746g) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj), c37835j);
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static Object parse(String str, Feature... featureArr) {
        Object objMo10083Z1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                if (jSONReaderM9994D1.mo10076X0() && !jSONReaderM9994D1.m10086a1(0L)) {
                    objMo10083Z1 = jSONReaderM9994D1.mo10065T1(JSONObject.class);
                } else {
                    objMo10083Z1 = jSONReaderM9994D1.mo10083Z1();
                }
                jSONReaderM9994D1.close();
                return objMo10083Z1;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static byte[] toJSONBytes(Object obj, C3781w c3781w, InterfaceC3782x interfaceC3782x, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                configFilter(c3839aCreateWriteContext, interfaceC3782x);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static void writeJSONString(Writer writer, Object obj, SerializerFeature... serializerFeatureArr) {
        writeJSONString(writer, obj, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static String toJSONString(Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, c3781w, interfaceC3782xArr, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static void writeJSONString(Writer writer, Object obj, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, i11, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                jSONWriterM10217V0.mo10306q(writer);
                jSONWriterM10217V0.close();
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("writeJSONString error", e12);
        }
    }

    public static String toJSONString(Object obj, InterfaceC3782x[] interfaceC3782xArr, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
            try {
                jSONWriterM10207L0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10207L0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONString error", e12);
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        C4251i0 c4251i0 = new C4251i0(new Type[]{cls}, null, List.class);
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                List<T> list = (List) jSONReaderM9994D1.mo10068U1(c4251i0);
                jSONReaderM9994D1.close();
                return list;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static Object parse(String str, C37835j c37835j, Feature... featureArr) {
        Object objMo10065T1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(c37835j.m155642n(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                if (jSONReaderM9994D1.mo10076X0() && !jSONReaderM9994D1.m10086a1(0L)) {
                    objMo10065T1 = jSONReaderM9994D1.mo10065T1(JSONObject.class);
                } else {
                    objMo10065T1 = jSONReaderM9994D1.mo10065T1(Object.class);
                }
                jSONReaderM9994D1.close();
                return objMo10065T1;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static <T> T parseObject(byte[] bArr, Charset charset, Type type, C37835j c37835j, InterfaceC38038f interfaceC38038f, int i11, Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        if (c37835j == null) {
            c37835j = C37835j.f139702g;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(c37835j.m155642n(), i11, featureArr);
        if (interfaceC38038f != null) {
            c3837bCreateReadContext.m10175a(interfaceC38038f, new JSONReader.Feature[0]);
        }
        JSONReader jSONReaderM9998H1 = JSONReader.m9998H1(bArr, 0, bArr.length, charset, c3837bCreateReadContext);
        try {
            T t11 = (T) jSONReaderM9998H1.m10028B0(type).mo9758e(jSONReaderM9998H1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9998H1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, C37835j c37835j) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (c37835j == null) {
            c37835j = C37835j.f139702g;
        }
        C4251i0 c4251i0 = new C4251i0(new Type[]{cls}, null, List.class);
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(c37835j.m155642n(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                List<T> list = (List) jSONReaderM9994D1.mo10068U1(c4251i0);
                jSONReaderM9994D1.close();
                return list;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Charset charset, Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, String str, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, i11, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3839aCreateWriteContext.m10342F(str);
        }
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10225D = jSONWriterM10217V0.mo10225D(charset);
                jSONWriterM10217V0.close();
                return bArrMo10225D;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, int i11, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, i11, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                outputStream.write(bArrMo10322v);
                int length = bArrMo10322v.length;
                jSONWriterM10217V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("writeJSONString error", e12);
        }
    }

    public static Object parse(String str, C37835j c37835j) {
        Object objMo10083Z1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(c37835j.m155642n(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                if (jSONReaderM9994D1.mo10076X0() && !jSONReaderM9994D1.m10086a1(0L)) {
                    objMo10083Z1 = jSONReaderM9994D1.mo10065T1(JSONObject.class);
                } else {
                    objMo10083Z1 = jSONReaderM9994D1.mo10083Z1();
                }
                jSONReaderM9994D1.close();
                return objMo10083Z1;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static String toJSONString(Object obj, boolean z11) {
        SerializerFeature[] serializerFeatureArr;
        if (z11) {
            serializerFeatureArr = new SerializerFeature[]{SerializerFeature.PrettyFormat};
        } else {
            serializerFeatureArr = new SerializerFeature[0];
        }
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
            try {
                jSONWriterM10207L0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10207L0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONString error", e12);
        }
    }

    public static <T> T parseObject(byte[] bArr, int i11, int i12, Charset charset, Type type, C37835j c37835j, InterfaceC38038f interfaceC38038f, int i13, Feature... featureArr) {
        if (bArr == null || bArr.length == 0 || i12 == 0) {
            return null;
        }
        if (c37835j == null) {
            c37835j = C37835j.f139702g;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(c37835j.m155642n(), i13, featureArr);
        if (interfaceC38038f != null) {
            c3837bCreateReadContext.m10175a(interfaceC38038f, new JSONReader.Feature[0]);
        }
        JSONReader jSONReaderM9998H1 = JSONReader.m9998H1(bArr, i11, i12, charset, c3837bCreateReadContext);
        try {
            T t11 = (T) jSONReaderM9998H1.m10028B0(type).mo9758e(jSONReaderM9998H1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9998H1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        C4251i0 c4251i0 = new C4251i0(new Type[]{cls}, null, List.class);
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                List<T> list = (List) jSONReaderM9994D1.mo10068U1(c4251i0);
                jSONReaderM9994D1.close();
                return list;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static Object parse(String str, C37835j c37835j, int i11) {
        Object objMo10083Z1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(c37835j.m155642n(), i11, new Feature[0]));
            try {
                if (jSONReaderM9994D1.mo10076X0() && !jSONReaderM9994D1.m10086a1(0L)) {
                    objMo10083Z1 = jSONReaderM9994D1.mo10065T1(JSONObject.class);
                } else {
                    objMo10083Z1 = jSONReaderM9994D1.mo10083Z1();
                }
                jSONReaderM9994D1.close();
                return objMo10083Z1;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Charset charset, Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, String str, int i11, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, i11, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3839aCreateWriteContext.m10342F(str);
        }
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10225D = jSONWriterM10217V0.mo10225D(charset);
                outputStream.write(bArrMo10225D);
                int length = bArrMo10225D.length;
                jSONWriterM10217V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            e = e11;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new JSONException("writeJSONString error", e);
        } catch (RuntimeException e12) {
            throw new JSONException("writeJSONString error", e12);
        }
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3782x[] interfaceC3782xArr, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static List<Object> parseArray(String str, Type[] typeArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray(typeArr.length);
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_GENERATE_FEATURE, new Feature[0]));
        try {
            jSONReaderM9994D1.mo10141p3();
            for (Type type : typeArr) {
                jSONArray.add(jSONReaderM9994D1.mo10068U1(type));
            }
            jSONReaderM9994D1.m10130n0();
            jSONReaderM9994D1.m10041H0(jSONArray);
            jSONReaderM9994D1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM9994D1 != null) {
                try {
                    jSONReaderM9994D1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static <T> T parseObject(char[] cArr, int i11, Type type, Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10002L1 = JSONReader.m10002L1(cArr, 0, i11, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM10002L1.m10028B0(type).mo9758e(jSONReaderM10002L1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM10002L1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static Object parse(byte[] bArr, Feature... featureArr) {
        Object objMo10083Z1;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            JSONReader jSONReaderM9999I1 = JSONReader.m9999I1(bArr, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                if (jSONReaderM9999I1.mo10076X0() && !jSONReaderM9999I1.m10086a1(0L)) {
                    objMo10083Z1 = jSONReaderM9999I1.mo10065T1(JSONObject.class);
                } else {
                    objMo10083Z1 = jSONReaderM9999I1.mo10083Z1();
                }
                jSONReaderM9999I1.close();
                return objMo10083Z1;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static String toJSONString(Object obj) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
            try {
                jSONWriterM10207L0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10207L0.mo10277g2();
                } else {
                    jSONWriterM10207L0.m10266c1(obj);
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            throw new JSONException(e11.getMessage(), e11.getCause() != null ? e11.getCause() : e11);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONString error", e12);
        }
    }

    public static <T> T parseObject(char[] cArr, Class<T> cls, Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10003M1 = JSONReader.m10003M1(cArr, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM10003M1.m10028B0(cls).mo9758e(jSONReaderM10003M1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM10003M1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static Object parse(byte[] bArr, int i11, int i12, CharsetDecoder charsetDecoder, Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int iConfig = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            iConfig = Feature.config(iConfig, feature, true);
        }
        return parse(bArr, i11, i12, charsetDecoder, iConfig);
    }

    public static byte[] toJSONBytes(Object obj, C3781w c3781w, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, InterfaceC3782x[] interfaceC3782xArr, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                outputStream.write(bArrMo10322v);
                int length = bArrMo10322v.length;
                jSONWriterM10217V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("writeJSONString error", e12);
        }
    }

    public static Object parse(byte[] bArr, int i11, int i12, CharsetDecoder charsetDecoder, int i13) {
        charsetDecoder.reset();
        int iMaxCharsPerByte = (int) (i12 * charsetDecoder.maxCharsPerByte());
        char[] andSet = CHARS_UPDATER.getAndSet(CACHE, null);
        if (andSet == null || andSet.length < iMaxCharsPerByte) {
            andSet = new char[iMaxCharsPerByte];
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i11, i12);
            CharBuffer charBufferWrap = CharBuffer.wrap(andSet);
            C41261c.m166973b(charsetDecoder, byteBufferWrap, charBufferWrap);
            int iPosition = charBufferWrap.position();
            JSONReader.C3837b c3837bCreateReadContext = createReadContext(C3885l.m10613q(), i13, new Feature[0]);
            JSONReader jSONReaderM10002L1 = JSONReader.m10002L1(andSet, 0, iPosition, c3837bCreateReadContext);
            for (Feature feature : Feature.values()) {
                if ((feature.mask & i13) != 0) {
                    int i14 = a.f7420a[feature.ordinal()];
                    if (i14 == 1) {
                        c3837bCreateReadContext.m10178d(JSONReader.Feature.SupportArrayToBean);
                    } else if (i14 != 2) {
                        if (i14 == 3) {
                            c3837bCreateReadContext.m10178d(JSONReader.Feature.ErrorOnEnumNotMatch);
                        } else if (i14 != 4) {
                        }
                        c3837bCreateReadContext.m10178d(JSONReader.Feature.FieldBased);
                    } else {
                        c3837bCreateReadContext.m10178d(JSONReader.Feature.SupportAutoType);
                    }
                }
            }
            Object objMo10065T1 = jSONReaderM10002L1.mo10065T1(Object.class);
            if (objMo10065T1 != null) {
                jSONReaderM10002L1.m10041H0(objMo10065T1);
            }
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
            return objMo10065T1;
        } catch (Throwable th2) {
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
            throw th2;
        }
    }

    public static String toJSONString(Object obj, InterfaceC3782x interfaceC3782x, InterfaceC3782x interfaceC3782x2, InterfaceC3782x... interfaceC3782xArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        configFilter(c3839aCreateWriteContext, interfaceC3782x);
        configFilter(c3839aCreateWriteContext, interfaceC3782x2);
        for (InterfaceC3782x interfaceC3782x3 : interfaceC3782xArr) {
            configFilter(c3839aCreateWriteContext, interfaceC3782x3);
        }
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
            try {
                jSONWriterM10207L0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10207L0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONString error", e12);
        }
    }

    public static <T> T parseObject(String str, Type type, C37835j c37835j, InterfaceC38038f interfaceC38038f, int i11, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (c37835j == null) {
            c37835j = C37835j.f139702g;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(c37835j.m155642n(), i11, featureArr);
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837bCreateReadContext);
        c3837bCreateReadContext.m10175a(interfaceC38038f, new JSONReader.Feature[0]);
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(type).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Object obj) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static <T> T parseObject(String str, Type type, C37835j c37835j, int i11, Feature... featureArr) {
        return (T) parseObject(str, type, c37835j, (InterfaceC38038f) null, i11, featureArr);
    }

    public static <T> T parseObject(String str, Type type, InterfaceC38038f interfaceC38038f, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837bCreateReadContext);
        c3837bCreateReadContext.m10175a(interfaceC38038f, new JSONReader.Feature[0]);
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(type).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public void writeJSONString(Appendable appendable) throws IOException {
        if (appendable instanceof Writer) {
            writeJSONString((Writer) appendable, this, new SerializerFeature[0]);
            return;
        }
        try {
            appendable.append(toJSONString(this));
        } catch (IOException e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public static String toJSONString(Object obj, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
            try {
                jSONWriterM10207L0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10207L0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONString error", e12);
        }
    }

    public static <T> T parseObject(String str, Class<T> cls, InterfaceC38038f interfaceC38038f, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837bCreateReadContext);
        c3837bCreateReadContext.m10175a(interfaceC38038f, new JSONReader.Feature[0]);
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(cls).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3782x... interfaceC3782xArr) {
        return toJSONBytes(obj, interfaceC3782xArr, new SerializerFeature[0]);
    }

    public static byte[] toJSONBytes(Object obj, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, i11, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static String toJSONString(Object obj, C3781w c3781w, SerializerFeature... serializerFeatureArr) {
        JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(createWriteContext(c3781w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr));
        try {
            jSONWriterM10207L0.mo10291l1(obj);
            String string = jSONWriterM10207L0.toString();
            jSONWriterM10207L0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10207L0 != null) {
                try {
                    jSONWriterM10207L0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static <T> T parseObject(String str, C3753n c3753n, Feature... featureArr) {
        return (T) parseObject(str, c3753n.m9833a(), featureArr);
    }

    public static <T> T parseObject(String str, Type type, int i11, Feature... featureArr) {
        return (T) parseObject(str, type, C37835j.f139702g, i11, featureArr);
    }

    public static <T> T parseObject(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(cls).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static String toJSONString(Object obj, C3781w c3781w, InterfaceC3782x interfaceC3782x, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
        try {
            PropertyNamingStrategy propertyNamingStrategy = c3781w.f7485b;
            if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
                InterfaceC3774p interfaceC3774pM9892d = C3773o.m9892d(propertyNamingStrategy);
                if (interfaceC3782x instanceof InterfaceC3774p) {
                    interfaceC3782x = C3773o.m9889a(interfaceC3774pM9892d, (InterfaceC3774p) interfaceC3782x);
                } else {
                    configFilter(c3839aCreateWriteContext, interfaceC3774pM9892d);
                }
            }
            configFilter(c3839aCreateWriteContext, interfaceC3782x);
            if (obj == null) {
                jSONWriterM10207L0.mo10277g2();
            } else {
                jSONWriterM10207L0.m10266c1(obj);
                Class<?> cls = obj.getClass();
                c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
            }
            String string = jSONWriterM10207L0.toString();
            jSONWriterM10207L0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10207L0 == null) {
                throw th2;
            }
            try {
                jSONWriterM10207L0.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3782x interfaceC3782x) {
        return toJSONBytes(obj, C3781w.f7482d, new InterfaceC3782x[]{interfaceC3782x}, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3782x interfaceC3782x, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, C3781w.f7482d, new InterfaceC3782x[]{interfaceC3782x}, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static byte[] toJSONBytes(Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, String str, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(c3781w, i11, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3839aCreateWriteContext.m10342F(str);
        }
        for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
            configFilter(c3839aCreateWriteContext, interfaceC3782x);
        }
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static <T> T parseObject(String str, Class<T> cls, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(cls).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static String toJSONString(Object obj, InterfaceC3782x interfaceC3782x, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        configFilter(c3839aCreateWriteContext, interfaceC3782x);
        JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
        try {
            if (obj == null) {
                jSONWriterM10207L0.mo10277g2();
            } else {
                jSONWriterM10207L0.m10266c1(obj);
                c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
            }
            String string = jSONWriterM10207L0.toString();
            jSONWriterM10207L0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10207L0 == null) {
                throw th2;
            }
            try {
                jSONWriterM10207L0.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public static <T> T parseObject(String str, Type type, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(type).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Object obj, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
            try {
                jSONWriterM10217V0.m10266c1(obj);
                if (obj == null) {
                    jSONWriterM10217V0.mo10277g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3839aCreateWriteContext.m10362n(cls, cls).mo9787c(jSONWriterM10217V0, obj, null, null, 0L);
                }
                byte[] bArrMo10322v = jSONWriterM10217V0.mo10322v();
                jSONWriterM10217V0.close();
                return bArrMo10322v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e12) {
            throw new JSONException("toJSONBytes error", e12);
        }
    }

    public static <T> T parseObject(String str, Type type, C37835j c37835j, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(c37835j.m155642n(), DEFAULT_PARSER_FEATURE, featureArr);
        if (c37835j.f139704b) {
            c3837bCreateReadContext.m10178d(JSONReader.Feature.FieldBased);
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837bCreateReadContext);
        try {
            T t11 = (T) jSONReaderM9994D1.m10028B0(type).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static String toJSONString(Object obj, int i11, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3839a c3839aCreateWriteContext = createWriteContext(C3781w.f7482d, i11, serializerFeatureArr);
        JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aCreateWriteContext);
        try {
            if (obj == null) {
                jSONWriterM10207L0.mo10277g2();
            } else {
                jSONWriterM10207L0.m10266c1(obj);
                c3839aCreateWriteContext.m10361m(obj.getClass()).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
            }
            String string = jSONWriterM10207L0.toString();
            jSONWriterM10207L0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10207L0 == null) {
                throw th2;
            }
            try {
                jSONWriterM10207L0.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public static byte[] toJSONBytes(Object obj, C3781w c3781w, int i11, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, c3781w, new InterfaceC3782x[0], i11, serializerFeatureArr);
    }

    public String toJSONString() {
        return C3853d.m10480f1(this, JSONWriter.Feature.ReferenceDetection);
    }

    public static <T> T parseObject(InputStream inputStream, Type type, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, StandardCharsets.UTF_8, type, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Class<T> cls, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, StandardCharsets.UTF_8, cls, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, C37835j c37835j, InterfaceC38038f interfaceC38038f, int i11, Feature... featureArr) throws IOException {
        if (inputStream == null) {
            return null;
        }
        if (c37835j == null) {
            c37835j = C37835j.f139702g;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(c37835j.m155642n(), i11, featureArr);
        if (interfaceC38038f != null) {
            c3837bCreateReadContext.m10175a(interfaceC38038f, new JSONReader.Feature[0]);
        }
        JSONReader jSONReaderM10023x1 = JSONReader.m10023x1(inputStream, charset, c3837bCreateReadContext);
        try {
            T t11 = (T) jSONReaderM10023x1.m10028B0(type).mo9758e(jSONReaderM10023x1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM10023x1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, C37835j c37835j, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, charset, type, c37835j, (InterfaceC38038f) null, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, Feature... featureArr) throws IOException {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM10023x1 = JSONReader.m10023x1(inputStream, charset, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM10023x1.m10028B0(type).mo9758e(jSONReaderM10023x1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM10023x1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static <T> JSONObject parseObject(byte[] bArr, Feature... featureArr) {
        Map map;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9999I1 = JSONReader.m9999I1(bArr, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        int length = featureArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                map = new HashMap();
                break;
            }
            if (featureArr[i11] == Feature.OrderedField) {
                map = new LinkedHashMap();
                break;
            }
            try {
                i11++;
            } catch (com.alibaba.fastjson2.JSONException e11) {
                Throwable cause = e11.getCause();
                if (cause == null) {
                    cause = e11;
                }
                throw new JSONException(e11.getMessage(), cause);
            }
        }
        jSONReaderM9999I1.m10077X1(map, 0L);
        JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
        jSONReaderM9999I1.m10041H0(jSONObject);
        return jSONObject;
    }

    public static <T> T parseObject(byte[] bArr, Type type, Feature... featureArr) {
        if (bArr == null) {
            return null;
        }
        JSONReader jSONReaderM9999I1 = JSONReader.m9999I1(bArr, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM9999I1.m10028B0(type).mo9758e(jSONReaderM9999I1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9999I1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static <T> T parseObject(byte[] bArr, Type type, InterfaceC3782x interfaceC3782x, Feature... featureArr) {
        if (bArr == null) {
            return null;
        }
        JSONReader.C3837b c3837bCreateReadContext = createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM9999I1 = JSONReader.m9999I1(bArr, c3837bCreateReadContext);
        if (C0264s.m968a(interfaceC3782x)) {
            c3837bCreateReadContext.m10175a(interfaceC3782x, new JSONReader.Feature[0]);
        }
        try {
            T t11 = (T) jSONReaderM9999I1.m10028B0(type).mo9758e(jSONReaderM9999I1, null, null, 0L);
            if (t11 != null) {
                jSONReaderM9999I1.m10041H0(t11);
            }
            return t11;
        } catch (com.alibaba.fastjson2.JSONException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                cause = e11;
            }
            throw new JSONException(e11.getMessage(), cause);
        }
    }

    public static <T> T parseObject(byte[] bArr, int i11, int i12, CharsetDecoder charsetDecoder, Type type, Feature... featureArr) {
        charsetDecoder.reset();
        int iMaxCharsPerByte = (int) (i12 * charsetDecoder.maxCharsPerByte());
        AtomicReferenceFieldUpdater<b, char[]> atomicReferenceFieldUpdater = CHARS_UPDATER;
        b bVar = CACHE;
        char[] andSet = atomicReferenceFieldUpdater.getAndSet(bVar, null);
        if (andSet == null || andSet.length < iMaxCharsPerByte) {
            andSet = new char[iMaxCharsPerByte];
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i11, i12);
            CharBuffer charBufferWrap = CharBuffer.wrap(andSet);
            C41261c.m166973b(charsetDecoder, byteBufferWrap, charBufferWrap);
            JSONReader jSONReaderM10002L1 = JSONReader.m10002L1(andSet, 0, charBufferWrap.position(), createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
            T t11 = (T) jSONReaderM10002L1.mo10068U1(type);
            if (t11 != null) {
                jSONReaderM10002L1.m10041H0(t11);
            }
            if (andSet.length <= 65536) {
                atomicReferenceFieldUpdater.set(bVar, andSet);
            }
            return t11;
        } catch (Throwable th2) {
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
            throw th2;
        }
    }

    public static <T> T parseObject(byte[] bArr, int i11, int i12, Charset charset, Type type, Feature... featureArr) {
        JSONReader jSONReaderM9998H1 = JSONReader.m9998H1(bArr, i11, i12, charset, createReadContext(C3885l.m10613q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t11 = (T) jSONReaderM9998H1.mo10068U1(type);
            if (t11 != null) {
                jSONReaderM9998H1.m10041H0(t11);
            }
            jSONReaderM9998H1.close();
            return t11;
        } catch (Throwable th2) {
            if (jSONReaderM9998H1 != null) {
                try {
                    jSONReaderM9998H1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }
}
