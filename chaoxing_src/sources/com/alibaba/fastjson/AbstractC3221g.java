package com.alibaba.fastjson;

import a1.g0;
import a1.x;
import a1.y;
import androidx.activity.C0069s;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.AbstractC3230a;
import com.alibaba.fastjson.serializer.AbstractC3234c;
import com.alibaba.fastjson.serializer.C3248o;
import com.alibaba.fastjson.serializer.C3256w;
import com.alibaba.fastjson.serializer.InterfaceC3240g;
import com.alibaba.fastjson.serializer.InterfaceC3243j;
import com.alibaba.fastjson.serializer.InterfaceC3249p;
import com.alibaba.fastjson.serializer.InterfaceC3257x;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C3725i0;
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
import p282n0.C6265j;
import p292o0.InterfaceC6307f;
import p379w1.C7484c7;
import p379w1.C7585p2;
import p388x0.C7723c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3221g {
    public static final String VERSION = "2.0.19";
    private static TimeZone DEFAULT_TIME_ZONE = TimeZone.getDefault();
    static final b CACHE = new b();
    static final AtomicReferenceFieldUpdater<b, char[]> CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(b.class, char[].class, "a");
    public static TimeZone defaultTimeZone = DEFAULT_TIME_ZONE;
    public static Locale defaultLocale = Locale.getDefault();
    public static String DEFAULT_TYPE_KEY = C7585p2.f23450x;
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
            return AbstractC3221g.m6509a();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.g$b */
    public static class b {

        /* renamed from: a */
        public volatile char[] f5694a;
    }

    public static JSONReader.C3311b createReadContext(int i9, Feature... featureArr) {
        return createReadContext(C3359l.m7331q(), i9, featureArr);
    }

    public static JSONWriter.C3313a createWriteContext(C3256w c3256w, int i9, SerializerFeature... serializerFeatureArr) {
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i9 |= serializerFeature.mask;
        }
        JSONWriter.C3313a c3313a = new JSONWriter.C3313a(c3256w.m6616g());
        if (c3256w.f5757a) {
            c3313a.m7068b(JSONWriter.Feature.FieldBased);
        }
        PropertyNamingStrategy propertyNamingStrategy = c3256w.f5758b;
        if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
            configFilter(c3313a, C3248o.m6608d(propertyNamingStrategy));
        }
        if ((SerializerFeature.DisableCircularReferenceDetect.mask & i9) == 0) {
            c3313a.m7068b(JSONWriter.Feature.ReferenceDetection);
        }
        if ((SerializerFeature.UseISO8601DateFormat.mask & i9) != 0) {
            c3313a.m7060F("iso8601");
        } else {
            c3313a.m7060F("millis");
        }
        if ((SerializerFeature.WriteMapNullValue.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteMapNullValue);
        }
        if ((SerializerFeature.WriteNullListAsEmpty.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteNullListAsEmpty);
        }
        if ((SerializerFeature.WriteNullStringAsEmpty.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteNullStringAsEmpty);
        }
        if ((SerializerFeature.WriteNullNumberAsZero.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteNullNumberAsZero);
        }
        if ((SerializerFeature.WriteNullBooleanAsFalse.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteNullBooleanAsFalse);
        }
        if ((SerializerFeature.BrowserCompatible.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.BrowserCompatible);
        }
        if ((SerializerFeature.WriteClassName.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteClassName);
        }
        if ((SerializerFeature.WriteNonStringValueAsString.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteNonStringValueAsString);
        }
        if ((SerializerFeature.WriteEnumUsingToString.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteEnumUsingToString);
        }
        if ((SerializerFeature.WriteEnumUsingName.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteEnumsUsingName);
        }
        if ((SerializerFeature.NotWriteRootClassName.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.NotWriteRootClassName);
        }
        if ((SerializerFeature.IgnoreErrorGetter.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.IgnoreErrorGetter);
        }
        if ((SerializerFeature.WriteDateUseDateFormat.mask & i9) != 0) {
            c3313a.m7060F(DEFFAULT_DATE_FORMAT);
        }
        if ((SerializerFeature.BeanToArray.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.BeanToArray);
        }
        if ((SerializerFeature.UseSingleQuotes.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.UseSingleQuotes);
        }
        if ((SerializerFeature.MapSortField.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.MapSortField);
        }
        if ((SerializerFeature.PrettyFormat.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.PrettyFormat);
        }
        if ((SerializerFeature.WriteNonStringKeyAsString.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.WriteNonStringKeyAsString);
        }
        if ((SerializerFeature.IgnoreNonFieldGetter.mask & i9) != 0) {
            c3313a.m7068b(JSONWriter.Feature.IgnoreNonFieldGetter);
        }
        TimeZone timeZone = defaultTimeZone;
        if (timeZone != null && timeZone != DEFAULT_TIME_ZONE) {
            c3313a.m7066L(timeZone.toZoneId());
        }
        c3313a.m7068b(JSONWriter.Feature.WriteByteArrayAsBase64);
        return c3313a;
    }

    public static Object parse(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                Object objMo6801Z1 = (!jSONReaderM6712D1.mo6794X0() || jSONReaderM6712D1.m6804a1(0L)) ? jSONReaderM6712D1.mo6801Z1() : jSONReaderM6712D1.mo6783T1(JSONObject.class);
                jSONReaderM6712D1.close();
                return objMo6801Z1;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static JSONArray parseArray(String str, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            if (jSONReaderM6712D1.mo6857p1()) {
                jSONReaderM6712D1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6712D1.m6792W1(jSONArray);
            jSONReaderM6712D1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6712D1 != null) {
                try {
                    jSONReaderM6712D1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static JSONObject parseObject(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
        try {
            HashMap map = new HashMap();
            jSONReaderM6712D1.m6795X1(map, 0L);
            JSONObject jSONObject = new JSONObject(map);
            jSONReaderM6712D1.m6759H0(jSONObject);
            return jSONObject;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static Object toJSON(Object obj) {
        if (obj instanceof AbstractC3221g) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj));
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static byte[] toJSONBytes(Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, i9, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static String toJSONString(Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, String str, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, i9, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3313aCreateWriteContext.m7060F(str);
        }
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
            try {
                jSONWriterM6925L0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6925L0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    public static String toJSONStringZ(Object obj, C3256w c3256w, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, c3256w, new InterfaceC3257x[0], null, 0, serializerFeatureArr);
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, SerializerFeature... serializerFeatureArr) throws IOException {
        return writeJSONString(outputStream, obj, new InterfaceC3257x[0], serializerFeatureArr);
    }

    public <T> T toJavaObject(C3228n c3228n) {
        return (T) toJavaObject(c3228n != null ? c3228n.m6545a() : Object.class);
    }

    public abstract <T> T toJavaObject(Class<T> cls);

    public abstract <T> T toJavaObject(Type type);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5693a;

        static {
            int[] iArr = new int[Feature.values().length];
            f5693a = iArr;
            try {
                iArr[Feature.SupportArrayToBean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5693a[Feature.SupportAutoType.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5693a[Feature.ErrorOnEnumNotMatch.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5693a[Feature.SupportNonPublicField.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Map m6509a() {
        return new JSONObject(true);
    }

    public static void addMixInAnnotations(Type type, Type type2) {
        if (type == null || type2 == null) {
            return;
        }
        Class cls = (Class) type;
        Class cls2 = (Class) type2;
        C3359l.m7331q().m7398u(cls, cls2);
        C3359l.m7333s().m24975n(cls, cls2);
    }

    public static void configFilter(JSONWriter.C3313a c3313a, InterfaceC3257x interfaceC3257x) {
        if (interfaceC3257x instanceof InterfaceC3249p) {
            c3313a.m7062H((InterfaceC3249p) interfaceC3257x);
        }
        if (interfaceC3257x instanceof g0) {
            c3313a.m7065K((g0) interfaceC3257x);
        }
        if (interfaceC3257x instanceof y) {
            c3313a.m7064J((y) interfaceC3257x);
        }
        if (interfaceC3257x instanceof x) {
            c3313a.m7063I((x) interfaceC3257x);
        }
        if (interfaceC3257x instanceof AbstractC3234c) {
            c3313a.m7057C((AbstractC3234c) interfaceC3257x);
        }
        if (interfaceC3257x instanceof AbstractC3230a) {
            c3313a.m7056B((AbstractC3230a) interfaceC3257x);
        }
        if (interfaceC3257x instanceof InterfaceC3243j) {
            c3313a.m7061G((InterfaceC3243j) interfaceC3257x);
        }
        if (interfaceC3257x instanceof InterfaceC3240g) {
            c3313a.m7059E((InterfaceC3240g) interfaceC3257x);
        }
    }

    public static JSONReader.C3311b createReadContext(ObjectReaderProvider objectReaderProvider, int i9, Feature... featureArr) {
        for (Feature feature : featureArr) {
            i9 |= feature.mask;
        }
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProvider);
        if ((Feature.UseBigDecimal.mask & i9) == 0) {
            c3311b.m6896d(JSONReader.Feature.UseBigDecimalForDoubles);
        }
        if ((Feature.SupportArrayToBean.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.SupportArrayToBean);
        }
        if ((Feature.ErrorOnEnumNotMatch.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.ErrorOnEnumNotMatch);
        }
        if ((Feature.SupportNonPublicField.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.FieldBased);
        }
        if ((Feature.SupportClassForName.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.SupportClassForName);
        }
        if ((Feature.TrimStringFieldValue.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.TrimString);
        }
        if ((Feature.ErrorOnNotSupportAutoType.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.ErrorOnNotSupportAutoType);
        }
        if ((Feature.AllowUnQuotedFieldNames.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.AllowUnQuotedFieldNames);
        }
        if ((Feature.UseNativeJavaObject.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.UseNativeObject);
        } else {
            c3311b.m6913u(arraySupplier);
            c3311b.m6918z((Feature.OrderedField.mask & i9) != 0 ? orderedSupplier : defaultSupplier);
        }
        if ((Feature.NonStringKeyAsString.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.NonStringKeyAsString);
        }
        if ((Feature.DisableFieldSmartMatch.mask & i9) == 0) {
            c3311b.m6896d(JSONReader.Feature.SupportSmartMatch);
        }
        if ((Feature.SupportAutoType.mask & i9) != 0) {
            c3311b.m6896d(JSONReader.Feature.SupportAutoType);
        }
        String str = DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str)) {
            c3311b.m6914v(str);
        }
        c3311b.m6896d(JSONReader.Feature.Base64StringAsByteArray);
        return c3311b;
    }

    public static String toJSONStringWithDateFormat(Object obj, String str, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
        try {
            c3313aCreateWriteContext.m7060F(str);
            if (obj == null) {
                jSONWriterM6925L0.mo6995g2();
            } else {
                c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
            }
            String string = jSONWriterM6925L0.toString();
            jSONWriterM6925L0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6925L0 == null) {
                throw th;
            }
            try {
                jSONWriterM6925L0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, InterfaceC3257x[] interfaceC3257xArr) throws IOException {
        return writeJSONString(outputStream, obj, interfaceC3257xArr, new SerializerFeature[0]);
    }

    static {
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        objectReaderProviderM7331q.m7400w(new C3215a(objectReaderProviderM7331q));
        C7484c7 c7484c7M7333s = C3359l.m7333s();
        c7484c7M7333s.m24977p(new C3216b(c7484c7M7333s));
    }

    public static void clearMixInAnnotations() {
        C3359l.m7331q().m7385h();
        C3359l.m7333s().m24967d();
    }

    public static Type getMixInAnnotations(Type type) {
        Class cls = (Class) type;
        Class clsMo7378a = C3359l.m7331q().mo7378a(cls);
        if (clsMo7378a == null) {
            return C3359l.m7333s().mo7378a(cls);
        }
        return clsMo7378a;
    }

    public static boolean isValid(String str) {
        return C3327d.m7205i(str);
    }

    public static boolean isValidArray(String str) {
        return C3327d.m7215m(str);
    }

    public static boolean isValidObject(String str) {
        return C3327d.m7219o(str);
    }

    public static void removeMixInAnnotations(Type type) {
        Class cls = (Class) type;
        C3359l.m7331q().m7398u(cls, null);
        C3359l.m7333s().m24975n(cls, null);
    }

    public static <T> T toJavaObject(AbstractC3221g abstractC3221g, Class<T> cls) {
        if (abstractC3221g instanceof JSONObject) {
            return (T) ((JSONObject) abstractC3221g).toJavaObject((Class) cls);
        }
        return (T) parseObject(toJSONString(abstractC3221g), cls);
    }

    public static final int writeJSONString(OutputStream outputStream, Charset charset, Object obj, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo6943D = jSONWriterM6935V0.mo6943D(charset);
                outputStream.write(bArrMo6943D);
                int length = bArrMo6943D.length;
                jSONWriterM6935V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("writeJSONString error", e11);
        }
    }

    public String toString(SerializerFeature... serializerFeatureArr) {
        return toJSONString(this, serializerFeatureArr);
    }

    public static Object toJSON(Object obj, C3256w c3256w) {
        if (obj instanceof AbstractC3221g) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj, c3256w, new SerializerFeature[0]));
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static JSONArray parseArray(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
        try {
            ArrayList arrayList = new ArrayList();
            jSONReaderM6712D1.m6792W1(arrayList);
            JSONArray jSONArray = new JSONArray(arrayList);
            jSONReaderM6712D1.m6759H0(jSONArray);
            return jSONArray;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static Object parse(String str, int i9) {
        return parse(str, C6265j.f19263g, i9);
    }

    public static JSONObject parseObject(String str, Feature... featureArr) {
        Map map;
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311bCreateReadContext);
        String str2 = DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str2)) {
            c3311bCreateReadContext.m6914v(str2);
        }
        int length = featureArr.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                map = new HashMap();
                break;
            }
            if (featureArr[i9] == Feature.OrderedField) {
                map = new LinkedHashMap();
                break;
            }
            try {
                i9++;
            } catch (com.alibaba.fastjson2.JSONException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    cause = e10;
                }
                throw new JSONException(e10.getMessage(), cause);
            }
        }
        jSONReaderM6712D1.m6795X1(map, 0L);
        JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
        jSONReaderM6712D1.m6759H0(jSONObject);
        return jSONObject;
    }

    public static Object toJSON(Object obj, C6265j c6265j) {
        if (obj instanceof AbstractC3221g) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj), c6265j);
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static Object parse(String str, Feature... featureArr) {
        Object objMo6801Z1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                if (jSONReaderM6712D1.mo6794X0() && !jSONReaderM6712D1.m6804a1(0L)) {
                    objMo6801Z1 = jSONReaderM6712D1.mo6783T1(JSONObject.class);
                } else {
                    objMo6801Z1 = jSONReaderM6712D1.mo6801Z1();
                }
                jSONReaderM6712D1.close();
                return objMo6801Z1;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static byte[] toJSONBytes(Object obj, C3256w c3256w, InterfaceC3257x interfaceC3257x, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                configFilter(c3313aCreateWriteContext, interfaceC3257x);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static void writeJSONString(Writer writer, Object obj, SerializerFeature... serializerFeatureArr) {
        writeJSONString(writer, obj, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static String toJSONString(Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, c3256w, interfaceC3257xArr, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static void writeJSONString(Writer writer, Object obj, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, i9, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                jSONWriterM6935V0.mo7024q(writer);
                jSONWriterM6935V0.close();
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("writeJSONString error", e11);
        }
    }

    public static String toJSONString(Object obj, InterfaceC3257x[] interfaceC3257xArr, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
            try {
                jSONWriterM6925L0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6925L0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        C3725i0 c3725i0 = new C3725i0(new Type[]{cls}, null, List.class);
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                List<T> list = (List) jSONReaderM6712D1.mo6786U1(c3725i0);
                jSONReaderM6712D1.close();
                return list;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static Object parse(String str, C6265j c6265j, Feature... featureArr) {
        Object objMo6783T1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(c6265j.m20843n(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                if (jSONReaderM6712D1.mo6794X0() && !jSONReaderM6712D1.m6804a1(0L)) {
                    objMo6783T1 = jSONReaderM6712D1.mo6783T1(JSONObject.class);
                } else {
                    objMo6783T1 = jSONReaderM6712D1.mo6783T1(Object.class);
                }
                jSONReaderM6712D1.close();
                return objMo6783T1;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static <T> T parseObject(byte[] bArr, Charset charset, Type type, C6265j c6265j, InterfaceC6307f interfaceC6307f, int i9, Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        if (c6265j == null) {
            c6265j = C6265j.f19263g;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(c6265j.m20843n(), i9, featureArr);
        if (interfaceC6307f != null) {
            c3311bCreateReadContext.m6893a(interfaceC6307f, new JSONReader.Feature[0]);
        }
        JSONReader jSONReaderM6716H1 = JSONReader.m6716H1(bArr, 0, bArr.length, charset, c3311bCreateReadContext);
        try {
            T t9 = (T) jSONReaderM6716H1.m6746B0(type).mo6470e(jSONReaderM6716H1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6716H1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, C6265j c6265j) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (c6265j == null) {
            c6265j = C6265j.f19263g;
        }
        C3725i0 c3725i0 = new C3725i0(new Type[]{cls}, null, List.class);
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(c6265j.m20843n(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                List<T> list = (List) jSONReaderM6712D1.mo6786U1(c3725i0);
                jSONReaderM6712D1.close();
                return list;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Charset charset, Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, String str, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, i9, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3313aCreateWriteContext.m7060F(str);
        }
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo6943D = jSONWriterM6935V0.mo6943D(charset);
                jSONWriterM6935V0.close();
                return bArrMo6943D;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, int i9, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, i9, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                outputStream.write(bArrMo7040v);
                int length = bArrMo7040v.length;
                jSONWriterM6935V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("writeJSONString error", e11);
        }
    }

    public static Object parse(String str, C6265j c6265j) {
        Object objMo6801Z1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(c6265j.m20843n(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                if (jSONReaderM6712D1.mo6794X0() && !jSONReaderM6712D1.m6804a1(0L)) {
                    objMo6801Z1 = jSONReaderM6712D1.mo6783T1(JSONObject.class);
                } else {
                    objMo6801Z1 = jSONReaderM6712D1.mo6801Z1();
                }
                jSONReaderM6712D1.close();
                return objMo6801Z1;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static String toJSONString(Object obj, boolean z9) {
        SerializerFeature[] serializerFeatureArr;
        if (z9) {
            serializerFeatureArr = new SerializerFeature[]{SerializerFeature.PrettyFormat};
        } else {
            serializerFeatureArr = new SerializerFeature[0];
        }
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
            try {
                jSONWriterM6925L0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6925L0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    public static <T> T parseObject(byte[] bArr, int i9, int i10, Charset charset, Type type, C6265j c6265j, InterfaceC6307f interfaceC6307f, int i11, Feature... featureArr) {
        if (bArr == null || bArr.length == 0 || i10 == 0) {
            return null;
        }
        if (c6265j == null) {
            c6265j = C6265j.f19263g;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(c6265j.m20843n(), i11, featureArr);
        if (interfaceC6307f != null) {
            c3311bCreateReadContext.m6893a(interfaceC6307f, new JSONReader.Feature[0]);
        }
        JSONReader jSONReaderM6716H1 = JSONReader.m6716H1(bArr, i9, i10, charset, c3311bCreateReadContext);
        try {
            T t9 = (T) jSONReaderM6716H1.m6746B0(type).mo6470e(jSONReaderM6716H1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6716H1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        C3725i0 c3725i0 = new C3725i0(new Type[]{cls}, null, List.class);
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                List<T> list = (List) jSONReaderM6712D1.mo6786U1(c3725i0);
                jSONReaderM6712D1.close();
                return list;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static Object parse(String str, C6265j c6265j, int i9) {
        Object objMo6801Z1;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(c6265j.m20843n(), i9, new Feature[0]));
            try {
                if (jSONReaderM6712D1.mo6794X0() && !jSONReaderM6712D1.m6804a1(0L)) {
                    objMo6801Z1 = jSONReaderM6712D1.mo6783T1(JSONObject.class);
                } else {
                    objMo6801Z1 = jSONReaderM6712D1.mo6801Z1();
                }
                jSONReaderM6712D1.close();
                return objMo6801Z1;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Charset charset, Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, String str, int i9, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, i9, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3313aCreateWriteContext.m7060F(str);
        }
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo6943D = jSONWriterM6935V0.mo6943D(charset);
                outputStream.write(bArrMo6943D);
                int length = bArrMo6943D.length;
                jSONWriterM6935V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new JSONException("writeJSONString error", e);
        } catch (RuntimeException e11) {
            throw new JSONException("writeJSONString error", e11);
        }
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3257x[] interfaceC3257xArr, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static List<Object> parseArray(String str, Type[] typeArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray(typeArr.length);
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_GENERATE_FEATURE, new Feature[0]));
        try {
            jSONReaderM6712D1.mo6859p3();
            for (Type type : typeArr) {
                jSONArray.add(jSONReaderM6712D1.mo6786U1(type));
            }
            jSONReaderM6712D1.m6848n0();
            jSONReaderM6712D1.m6759H0(jSONArray);
            jSONReaderM6712D1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6712D1 != null) {
                try {
                    jSONReaderM6712D1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static <T> T parseObject(char[] cArr, int i9, Type type, Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6720L1 = JSONReader.m6720L1(cArr, 0, i9, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6720L1.m6746B0(type).mo6470e(jSONReaderM6720L1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6720L1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static Object parse(byte[] bArr, Feature... featureArr) {
        Object objMo6801Z1;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            JSONReader jSONReaderM6717I1 = JSONReader.m6717I1(bArr, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                if (jSONReaderM6717I1.mo6794X0() && !jSONReaderM6717I1.m6804a1(0L)) {
                    objMo6801Z1 = jSONReaderM6717I1.mo6783T1(JSONObject.class);
                } else {
                    objMo6801Z1 = jSONReaderM6717I1.mo6801Z1();
                }
                jSONReaderM6717I1.close();
                return objMo6801Z1;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static String toJSONString(Object obj) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
            try {
                jSONWriterM6925L0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6925L0.mo6995g2();
                } else {
                    jSONWriterM6925L0.m6984c1(obj);
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            throw new JSONException(e10.getMessage(), e10.getCause() != null ? e10.getCause() : e10);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    public static <T> T parseObject(char[] cArr, Class<T> cls, Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6721M1 = JSONReader.m6721M1(cArr, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6721M1.m6746B0(cls).mo6470e(jSONReaderM6721M1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6721M1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static Object parse(byte[] bArr, int i9, int i10, CharsetDecoder charsetDecoder, Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int iConfig = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            iConfig = Feature.config(iConfig, feature, true);
        }
        return parse(bArr, i9, i10, charsetDecoder, iConfig);
    }

    public static byte[] toJSONBytes(Object obj, C3256w c3256w, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, InterfaceC3257x[] interfaceC3257xArr, SerializerFeature... serializerFeatureArr) throws IOException {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                outputStream.write(bArrMo7040v);
                int length = bArrMo7040v.length;
                jSONWriterM6935V0.close();
                return length;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("writeJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("writeJSONString error", e11);
        }
    }

    public static Object parse(byte[] bArr, int i9, int i10, CharsetDecoder charsetDecoder, int i11) {
        charsetDecoder.reset();
        int iMaxCharsPerByte = (int) (i10 * charsetDecoder.maxCharsPerByte());
        char[] andSet = CHARS_UPDATER.getAndSet(CACHE, null);
        if (andSet == null || andSet.length < iMaxCharsPerByte) {
            andSet = new char[iMaxCharsPerByte];
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i9, i10);
            CharBuffer charBufferWrap = CharBuffer.wrap(andSet);
            C7723c.m25277b(charsetDecoder, byteBufferWrap, charBufferWrap);
            int iPosition = charBufferWrap.position();
            JSONReader.C3311b c3311bCreateReadContext = createReadContext(C3359l.m7331q(), i11, new Feature[0]);
            JSONReader jSONReaderM6720L1 = JSONReader.m6720L1(andSet, 0, iPosition, c3311bCreateReadContext);
            for (Feature feature : Feature.values()) {
                if ((feature.mask & i11) != 0) {
                    int i12 = a.f5693a[feature.ordinal()];
                    if (i12 == 1) {
                        c3311bCreateReadContext.m6896d(JSONReader.Feature.SupportArrayToBean);
                    } else if (i12 != 2) {
                        if (i12 == 3) {
                            c3311bCreateReadContext.m6896d(JSONReader.Feature.ErrorOnEnumNotMatch);
                        } else if (i12 != 4) {
                        }
                        c3311bCreateReadContext.m6896d(JSONReader.Feature.FieldBased);
                    } else {
                        c3311bCreateReadContext.m6896d(JSONReader.Feature.SupportAutoType);
                    }
                }
            }
            Object objMo6783T1 = jSONReaderM6720L1.mo6783T1(Object.class);
            if (objMo6783T1 != null) {
                jSONReaderM6720L1.m6759H0(objMo6783T1);
            }
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
            return objMo6783T1;
        } catch (Throwable th) {
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
            throw th;
        }
    }

    public static String toJSONString(Object obj, InterfaceC3257x interfaceC3257x, InterfaceC3257x interfaceC3257x2, InterfaceC3257x... interfaceC3257xArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        configFilter(c3313aCreateWriteContext, interfaceC3257x);
        configFilter(c3313aCreateWriteContext, interfaceC3257x2);
        for (InterfaceC3257x interfaceC3257x3 : interfaceC3257xArr) {
            configFilter(c3313aCreateWriteContext, interfaceC3257x3);
        }
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
            try {
                jSONWriterM6925L0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6925L0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    public static <T> T parseObject(String str, Type type, C6265j c6265j, InterfaceC6307f interfaceC6307f, int i9, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (c6265j == null) {
            c6265j = C6265j.f19263g;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(c6265j.m20843n(), i9, featureArr);
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311bCreateReadContext);
        c3311bCreateReadContext.m6893a(interfaceC6307f, new JSONReader.Feature[0]);
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(type).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Object obj) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static <T> T parseObject(String str, Type type, C6265j c6265j, int i9, Feature... featureArr) {
        return (T) parseObject(str, type, c6265j, (InterfaceC6307f) null, i9, featureArr);
    }

    public static <T> T parseObject(String str, Type type, InterfaceC6307f interfaceC6307f, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311bCreateReadContext);
        c3311bCreateReadContext.m6893a(interfaceC6307f, new JSONReader.Feature[0]);
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(type).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public void writeJSONString(Appendable appendable) throws IOException {
        if (appendable instanceof Writer) {
            writeJSONString((Writer) appendable, this, new SerializerFeature[0]);
            return;
        }
        try {
            appendable.append(toJSONString(this));
        } catch (IOException e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static String toJSONString(Object obj, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
            try {
                jSONWriterM6925L0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6925L0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONString error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    public static <T> T parseObject(String str, Class<T> cls, InterfaceC6307f interfaceC6307f, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311bCreateReadContext);
        c3311bCreateReadContext.m6893a(interfaceC6307f, new JSONReader.Feature[0]);
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(cls).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3257x... interfaceC3257xArr) {
        return toJSONBytes(obj, interfaceC3257xArr, new SerializerFeature[0]);
    }

    public static byte[] toJSONBytes(Object obj, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, i9, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static String toJSONString(Object obj, C3256w c3256w, SerializerFeature... serializerFeatureArr) {
        JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(createWriteContext(c3256w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr));
        try {
            jSONWriterM6925L0.mo7009l1(obj);
            String string = jSONWriterM6925L0.toString();
            jSONWriterM6925L0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6925L0 != null) {
                try {
                    jSONWriterM6925L0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static <T> T parseObject(String str, C3228n c3228n, Feature... featureArr) {
        return (T) parseObject(str, c3228n.m6545a(), featureArr);
    }

    public static <T> T parseObject(String str, Type type, int i9, Feature... featureArr) {
        return (T) parseObject(str, type, C6265j.f19263g, i9, featureArr);
    }

    public static <T> T parseObject(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, new Feature[0]));
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(cls).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static String toJSONString(Object obj, C3256w c3256w, InterfaceC3257x interfaceC3257x, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
        try {
            PropertyNamingStrategy propertyNamingStrategy = c3256w.f5758b;
            if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
                InterfaceC3249p interfaceC3249pM6608d = C3248o.m6608d(propertyNamingStrategy);
                if (interfaceC3257x instanceof InterfaceC3249p) {
                    interfaceC3257x = C3248o.m6605a(interfaceC3249pM6608d, (InterfaceC3249p) interfaceC3257x);
                } else {
                    configFilter(c3313aCreateWriteContext, interfaceC3249pM6608d);
                }
            }
            configFilter(c3313aCreateWriteContext, interfaceC3257x);
            if (obj == null) {
                jSONWriterM6925L0.mo6995g2();
            } else {
                jSONWriterM6925L0.m6984c1(obj);
                Class<?> cls = obj.getClass();
                c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
            }
            String string = jSONWriterM6925L0.toString();
            jSONWriterM6925L0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6925L0 == null) {
                throw th;
            }
            try {
                jSONWriterM6925L0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3257x interfaceC3257x) {
        return toJSONBytes(obj, C3256w.f5755d, new InterfaceC3257x[]{interfaceC3257x}, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
    }

    public static byte[] toJSONBytes(Object obj, InterfaceC3257x interfaceC3257x, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, C3256w.f5755d, new InterfaceC3257x[]{interfaceC3257x}, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static byte[] toJSONBytes(Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, String str, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(c3256w, i9, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            c3313aCreateWriteContext.m7060F(str);
        }
        for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
            configFilter(c3313aCreateWriteContext, interfaceC3257x);
        }
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static <T> T parseObject(String str, Class<T> cls, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(cls).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static String toJSONString(Object obj, InterfaceC3257x interfaceC3257x, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        configFilter(c3313aCreateWriteContext, interfaceC3257x);
        JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
        try {
            if (obj == null) {
                jSONWriterM6925L0.mo6995g2();
            } else {
                jSONWriterM6925L0.m6984c1(obj);
                c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
            }
            String string = jSONWriterM6925L0.toString();
            jSONWriterM6925L0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6925L0 == null) {
                throw th;
            }
            try {
                jSONWriterM6925L0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static <T> T parseObject(String str, Type type, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(type).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static byte[] toJSONBytes(Object obj, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
            try {
                jSONWriterM6935V0.m6984c1(obj);
                if (obj == null) {
                    jSONWriterM6935V0.mo6995g2();
                } else {
                    Class<?> cls = obj.getClass();
                    c3313aCreateWriteContext.m7080n(cls, cls).mo6499c(jSONWriterM6935V0, obj, null, null, 0L);
                }
                byte[] bArrMo7040v = jSONWriterM6935V0.mo7040v();
                jSONWriterM6935V0.close();
                return bArrMo7040v;
            } finally {
            }
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            throw new JSONException("toJSONBytes error", cause);
        } catch (RuntimeException e11) {
            throw new JSONException("toJSONBytes error", e11);
        }
    }

    public static <T> T parseObject(String str, Type type, C6265j c6265j, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(c6265j.m20843n(), DEFAULT_PARSER_FEATURE, featureArr);
        if (c6265j.f19265b) {
            c3311bCreateReadContext.m6896d(JSONReader.Feature.FieldBased);
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311bCreateReadContext);
        try {
            T t9 = (T) jSONReaderM6712D1.m6746B0(type).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static String toJSONString(Object obj, int i9, SerializerFeature... serializerFeatureArr) {
        JSONWriter.C3313a c3313aCreateWriteContext = createWriteContext(C3256w.f5755d, i9, serializerFeatureArr);
        JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aCreateWriteContext);
        try {
            if (obj == null) {
                jSONWriterM6925L0.mo6995g2();
            } else {
                jSONWriterM6925L0.m6984c1(obj);
                c3313aCreateWriteContext.m7079m(obj.getClass()).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
            }
            String string = jSONWriterM6925L0.toString();
            jSONWriterM6925L0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6925L0 == null) {
                throw th;
            }
            try {
                jSONWriterM6925L0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static byte[] toJSONBytes(Object obj, C3256w c3256w, int i9, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, c3256w, new InterfaceC3257x[0], i9, serializerFeatureArr);
    }

    public String toJSONString() {
        return C3327d.m7198f1(this, JSONWriter.Feature.ReferenceDetection);
    }

    public static <T> T parseObject(InputStream inputStream, Type type, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, StandardCharsets.UTF_8, type, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Class<T> cls, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, StandardCharsets.UTF_8, cls, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, C6265j c6265j, InterfaceC6307f interfaceC6307f, int i9, Feature... featureArr) throws IOException {
        if (inputStream == null) {
            return null;
        }
        if (c6265j == null) {
            c6265j = C6265j.f19263g;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(c6265j.m20843n(), i9, featureArr);
        if (interfaceC6307f != null) {
            c3311bCreateReadContext.m6893a(interfaceC6307f, new JSONReader.Feature[0]);
        }
        JSONReader jSONReaderM6741x1 = JSONReader.m6741x1(inputStream, charset, c3311bCreateReadContext);
        try {
            T t9 = (T) jSONReaderM6741x1.m6746B0(type).mo6470e(jSONReaderM6741x1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6741x1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, C6265j c6265j, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, charset, type, c6265j, (InterfaceC6307f) null, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, Feature... featureArr) throws IOException {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM6741x1 = JSONReader.m6741x1(inputStream, charset, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6741x1.m6746B0(type).mo6470e(jSONReaderM6741x1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6741x1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static <T> JSONObject parseObject(byte[] bArr, Feature... featureArr) {
        Map map;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6717I1 = JSONReader.m6717I1(bArr, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        int length = featureArr.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                map = new HashMap();
                break;
            }
            if (featureArr[i9] == Feature.OrderedField) {
                map = new LinkedHashMap();
                break;
            }
            try {
                i9++;
            } catch (com.alibaba.fastjson2.JSONException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    cause = e10;
                }
                throw new JSONException(e10.getMessage(), cause);
            }
        }
        jSONReaderM6717I1.m6795X1(map, 0L);
        JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
        jSONReaderM6717I1.m6759H0(jSONObject);
        return jSONObject;
    }

    public static <T> T parseObject(byte[] bArr, Type type, Feature... featureArr) {
        if (bArr == null) {
            return null;
        }
        JSONReader jSONReaderM6717I1 = JSONReader.m6717I1(bArr, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6717I1.m6746B0(type).mo6470e(jSONReaderM6717I1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6717I1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static <T> T parseObject(byte[] bArr, Type type, InterfaceC3257x interfaceC3257x, Feature... featureArr) {
        if (bArr == null) {
            return null;
        }
        JSONReader.C3311b c3311bCreateReadContext = createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr);
        JSONReader jSONReaderM6717I1 = JSONReader.m6717I1(bArr, c3311bCreateReadContext);
        if (C0069s.m32a(interfaceC3257x)) {
            c3311bCreateReadContext.m6893a(interfaceC3257x, new JSONReader.Feature[0]);
        }
        try {
            T t9 = (T) jSONReaderM6717I1.m6746B0(type).mo6470e(jSONReaderM6717I1, null, null, 0L);
            if (t9 != null) {
                jSONReaderM6717I1.m6759H0(t9);
            }
            return t9;
        } catch (com.alibaba.fastjson2.JSONException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = e10;
            }
            throw new JSONException(e10.getMessage(), cause);
        }
    }

    public static <T> T parseObject(byte[] bArr, int i9, int i10, CharsetDecoder charsetDecoder, Type type, Feature... featureArr) {
        charsetDecoder.reset();
        int iMaxCharsPerByte = (int) (i10 * charsetDecoder.maxCharsPerByte());
        AtomicReferenceFieldUpdater<b, char[]> atomicReferenceFieldUpdater = CHARS_UPDATER;
        b bVar = CACHE;
        char[] andSet = atomicReferenceFieldUpdater.getAndSet(bVar, null);
        if (andSet == null || andSet.length < iMaxCharsPerByte) {
            andSet = new char[iMaxCharsPerByte];
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i9, i10);
            CharBuffer charBufferWrap = CharBuffer.wrap(andSet);
            C7723c.m25277b(charsetDecoder, byteBufferWrap, charBufferWrap);
            JSONReader jSONReaderM6720L1 = JSONReader.m6720L1(andSet, 0, charBufferWrap.position(), createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
            T t9 = (T) jSONReaderM6720L1.mo6786U1(type);
            if (t9 != null) {
                jSONReaderM6720L1.m6759H0(t9);
            }
            if (andSet.length <= 65536) {
                atomicReferenceFieldUpdater.set(bVar, andSet);
            }
            return t9;
        } catch (Throwable th) {
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
            throw th;
        }
    }

    public static <T> T parseObject(byte[] bArr, int i9, int i10, Charset charset, Type type, Feature... featureArr) {
        JSONReader jSONReaderM6716H1 = JSONReader.m6716H1(bArr, i9, i10, charset, createReadContext(C3359l.m7331q(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t9 = (T) jSONReaderM6716H1.mo6786U1(type);
            if (t9 != null) {
                jSONReaderM6716H1.m6759H0(t9);
            }
            jSONReaderM6716H1.close();
            return t9;
        } catch (Throwable th) {
            if (jSONReaderM6716H1 != null) {
                try {
                    jSONReaderM6716H1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
