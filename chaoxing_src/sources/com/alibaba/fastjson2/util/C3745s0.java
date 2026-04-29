package com.alibaba.fastjson2.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.C3316a0;
import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3335f;
import com.alibaba.fastjson2.C3339g;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3331e;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.C3419c7;
import com.alibaba.fastjson2.reader.C3493j;
import com.alibaba.fastjson2.reader.C3562p2;
import com.alibaba.fastjson2.reader.C3577q6;
import com.alibaba.fastjson2.reader.C3584r2;
import com.alibaba.fastjson2.reader.C3606t2;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.baidu.entity.p099pb.PoiResult;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;
import p203f2.C5833a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3745s0 {

    /* renamed from: a */
    public static final Class f7205a;

    /* renamed from: b */
    public static final Field f7206b;

    /* renamed from: c */
    public static final Class f7207c;

    /* renamed from: d */
    public static final Class f7208d = Collections.singleton(1).getClass();

    /* renamed from: e */
    public static final Class f7209e = Collections.singletonList(1).getClass();

    /* renamed from: f */
    public static final Class f7210f = Collections.unmodifiableCollection(new ArrayList()).getClass();

    /* renamed from: g */
    public static final Class f7211g = Collections.unmodifiableList(new ArrayList()).getClass();

    /* renamed from: h */
    public static final Class f7212h = Collections.unmodifiableSet(new HashSet()).getClass();

    /* renamed from: i */
    public static final Class f7213i = Collections.unmodifiableSortedSet(new TreeSet()).getClass();

    /* renamed from: j */
    public static final Class f7214j = Collections.unmodifiableNavigableSet(new TreeSet()).getClass();

    /* renamed from: k */
    public static final a f7215k = new a();

    /* renamed from: l */
    public static final AtomicReferenceFieldUpdater<a, char[]> f7216l = AtomicReferenceFieldUpdater.newUpdater(a.class, char[].class, "a");

    /* renamed from: m */
    public static final Map<Class, String> f7217m = new IdentityHashMap();

    /* renamed from: n */
    public static final Map<String, Class> f7218n = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.s0$a */
    public static class a {

        /* renamed from: a */
        public volatile char[] f7219a;
    }

    static {
        Class clsM7916n = m7916n("com.alibaba.fastjson.JSONObject");
        f7205a = clsM7916n;
        Field declaredField = null;
        if (clsM7916n != null) {
            try {
                declaredField = clsM7916n.getDeclaredField("map");
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
            }
        }
        f7206b = declaredField;
        f7207c = m7916n("com.alibaba.fastjson.JSONArray");
        Map<Class, String> map = f7217m;
        map.put(Byte.TYPE, "B");
        map.put(Short.TYPE, ExifInterface.LATITUDE_SOUTH);
        map.put(Integer.TYPE, "I");
        map.put(Long.TYPE, "J");
        map.put(Float.TYPE, "F");
        map.put(Double.TYPE, "D");
        map.put(Character.TYPE, "C");
        map.put(Boolean.TYPE, "Z");
        map.put(Object[].class, "[O");
        map.put(Object[][].class, "[[O");
        map.put(byte[].class, "[B");
        map.put(byte[][].class, "[[B");
        map.put(short[].class, "[S");
        map.put(short[][].class, "[[S");
        map.put(int[].class, "[I");
        map.put(int[][].class, "[[I");
        map.put(long[].class, "[J");
        map.put(long[][].class, "[[J");
        map.put(float[].class, "[F");
        map.put(float[][].class, "[[F");
        map.put(double[].class, "[D");
        map.put(double[][].class, "[[D");
        map.put(char[].class, "[C");
        map.put(char[][].class, "[[C");
        map.put(boolean[].class, "[Z");
        map.put(boolean[][].class, "[[Z");
        map.put(Byte[].class, "[Byte");
        map.put(Byte[][].class, "[[Byte");
        map.put(Short[].class, "[Short");
        map.put(Short[][].class, "[[Short");
        map.put(Integer[].class, "[Integer");
        map.put(Integer[][].class, "[[Integer");
        map.put(Long[].class, "[Long");
        map.put(Long[][].class, "[[Long");
        map.put(Float[].class, "[Float");
        map.put(Float[][].class, "[[Float");
        map.put(Double[].class, "[Double");
        map.put(Double[][].class, "[[Double");
        map.put(Character[].class, "[Character");
        map.put(Character[][].class, "[[Character");
        map.put(Boolean[].class, "[Boolean");
        map.put(Boolean[][].class, "[[Boolean");
        map.put(String[].class, "[String");
        map.put(String[][].class, "[[String");
        map.put(BigDecimal[].class, "[BigDecimal");
        map.put(BigDecimal[][].class, "[[BigDecimal");
        map.put(BigInteger[].class, "[BigInteger");
        map.put(BigInteger[][].class, "[[BigInteger");
        map.put(UUID[].class, "[UUID");
        map.put(UUID[][].class, "[[UUID");
        map.put(Object.class, "Object");
        map.put(Object[].class, "[O");
        map.put(HashMap.class, "M");
        Map<String, Class> map2 = f7218n;
        map2.put("HashMap", HashMap.class);
        map2.put("java.util.HashMap", HashMap.class);
        map.put(LinkedHashMap.class, "LM");
        map2.put("LinkedHashMap", LinkedHashMap.class);
        map2.put("java.util.LinkedHashMap", LinkedHashMap.class);
        map.put(TreeMap.class, "TM");
        map2.put("TreeMap", TreeMap.class);
        map.put(ArrayList.class, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        map2.put("ArrayList", ArrayList.class);
        map2.put("java.util.ArrayList", ArrayList.class);
        map.put(LinkedList.class, "LA");
        map2.put("LA", LinkedList.class);
        map2.put("LinkedList", LinkedList.class);
        map2.put("java.util.LinkedList", LinkedList.class);
        map2.put("java.util.concurrent.ConcurrentLinkedQueue", ConcurrentLinkedQueue.class);
        map2.put("java.util.concurrent.ConcurrentLinkedDeque", ConcurrentLinkedDeque.class);
        map.put(HashSet.class, "HashSet");
        map.put(TreeSet.class, "TreeSet");
        map.put(LinkedHashSet.class, "LinkedHashSet");
        map.put(ConcurrentHashMap.class, "ConcurrentHashMap");
        map.put(ConcurrentLinkedQueue.class, "ConcurrentLinkedQueue");
        map.put(ConcurrentLinkedDeque.class, "ConcurrentLinkedDeque");
        map.put(JSONObject.class, "JSONObject");
        map.put(JSONArray.class, "JSONArray");
        map.put(Currency.class, "Currency");
        map.put(TimeUnit.class, "TimeUnit");
        Class[] clsArr = {Object.class, Cloneable.class, AutoCloseable.class, Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, LinkedList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Currency.class, SimpleDateFormat.class, JSONObject.class, JSONArray.class, ConcurrentSkipListMap.class, ConcurrentSkipListSet.class};
        for (int i9 = 0; i9 < 68; i9++) {
            Class cls = clsArr[i9];
            Map<String, Class> map3 = f7218n;
            map3.put(cls.getSimpleName(), cls);
            map3.put(cls.getName(), cls);
            f7217m.put(cls, cls.getSimpleName());
        }
        Map<String, Class> map4 = f7218n;
        map4.put("JO10", JSONObject1O.class);
        map4.put("[O", Object[].class);
        map4.put("[Ljava.lang.Object;", Object[].class);
        map4.put("[java.lang.Object", Object[].class);
        map4.put("[Object", Object[].class);
        map4.put("StackTraceElement", StackTraceElement.class);
        map4.put("[StackTraceElement", StackTraceElement[].class);
        String[] strArr = {"java.util.Collections$UnmodifiableMap", "java.util.Collections$UnmodifiableCollection"};
        for (int i10 = 0; i10 < 2; i10++) {
            Class clsM7916n2 = m7916n(strArr[i10]);
            f7218n.put(clsM7916n2.getName(), clsM7916n2);
        }
        Class cls2 = f7205a;
        if (cls2 != null) {
            Map<String, Class> map5 = f7218n;
            a1.d.a(map5, "JO1", cls2);
            a1.d.a(map5, cls2.getName(), cls2);
        }
        Class cls3 = f7207c;
        if (cls3 != null) {
            Map<String, Class> map6 = f7218n;
            a1.d.a(map6, "JA1", cls3);
            a1.d.a(map6, cls3.getName(), cls3);
        }
        Map<Class, String> map7 = f7217m;
        map7.put(new HashMap().keySet().getClass(), "Set");
        map7.put(new LinkedHashMap().keySet().getClass(), "Set");
        map7.put(new TreeMap().keySet().getClass(), "Set");
        map7.put(new ConcurrentHashMap().keySet().getClass(), "Set");
        map7.put(new ConcurrentSkipListMap().keySet().getClass(), "Set");
        Map<String, Class> map8 = f7218n;
        map8.put("Set", HashSet.class);
        map7.put(new HashMap().values().getClass(), "List");
        map7.put(new LinkedHashMap().values().getClass(), "List");
        map7.put(new TreeMap().values().getClass(), "List");
        map7.put(new ConcurrentHashMap().values().getClass(), "List");
        map7.put(new ConcurrentSkipListMap().values().getClass(), "List");
        map8.put("List", ArrayList.class);
        map8.put("java.util.ImmutableCollections$Map1", HashMap.class);
        map8.put("java.util.ImmutableCollections$MapN", LinkedHashMap.class);
        map8.put("java.util.ImmutableCollections$Set12", LinkedHashSet.class);
        map8.put("java.util.ImmutableCollections$SetN", LinkedHashSet.class);
        map8.put("java.util.ImmutableCollections$List12", ArrayList.class);
        map8.put("java.util.ImmutableCollections$ListN", ArrayList.class);
        map8.put("java.util.ImmutableCollections$SubList", ArrayList.class);
        for (Map.Entry<Class, String> entry : map7.entrySet()) {
            a1.d.a(f7218n, entry.getValue(), entry.getKey());
        }
    }

    /* renamed from: A */
    public static int m7897A(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to decimal");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0;
        }
        return str.indexOf(46) != -1 ? new BigDecimal(str).intValueExact() : Integer.parseInt(str);
    }

    /* renamed from: F */
    public static short m7902F(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Short) {
            return ((Short) obj).shortValue();
        }
        if (obj instanceof Number) {
            return (byte) ((Number) obj).shortValue();
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to byte");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return (short) 0;
        }
        return Short.parseShort(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> T m7904b(Object obj, Class<T> cls, ObjectReaderProvider objectReaderProvider) {
        if (obj == 0) {
            return null;
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        if (cls == Date.class) {
            return (T) m7923u(obj);
        }
        if (cls == C3316a0.m7113a()) {
            return (T) m7928z(obj);
        }
        if (cls == String.class) {
            return obj instanceof Character ? (T) obj.toString() : (T) C3327d.m7180Z0(obj);
        }
        if (cls == AtomicInteger.class) {
            return (T) new AtomicInteger(m7897A(obj));
        }
        if (cls == AtomicLong.class) {
            return (T) new AtomicLong(m7900D(obj));
        }
        if (cls == AtomicBoolean.class) {
            return (T) new AtomicBoolean(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Map) {
            return (T) objectReaderProvider.m7393p(cls).mo6479s((Map) obj, 0L);
        }
        Function functionM7396s = objectReaderProvider.m7396s(obj.getClass(), cls);
        if (functionM7396s != null) {
            return (T) functionM7396s.apply(obj);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            char cCharAt = str.trim().charAt(0);
            return (T) C3359l.m7331q().m7393p(cls).mo6470e((cCharAt == '\"' || cCharAt == '{' || cCharAt == '[') ? JSONReader.m6709A1(str) : JSONReader.m6709A1(C3327d.m7180Z0(str)), null, null, 0L);
        }
        if (cls.isEnum() && (obj instanceof Integer)) {
            int iIntValue = ((Integer) obj).intValue();
            InterfaceC3618u3 interfaceC3618u3M7393p = C3359l.m7331q().m7393p(cls);
            if (interfaceC3618u3M7393p instanceof C3577q6) {
                return (T) ((C3577q6) interfaceC3618u3M7393p).m7683h(iIntValue);
            }
        }
        if (obj instanceof Collection) {
            return (T) objectReaderProvider.m7393p(cls).mo6476p((Collection) obj);
        }
        throw new JSONException("can not cast to " + cls.getName() + ", from " + obj.getClass());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: n */
    public static Class m7916n(String str) {
        if (str.length() >= 192) {
            return null;
        }
        if (str.startsWith("java.util.ImmutableCollections$")) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                return f7211g;
            }
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2073921873:
                if (str.equals("java.util.OptionalInt")) {
                    c10 = 0;
                    break;
                }
                break;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    c10 = 1;
                    break;
                }
                break;
            case -2010664371:
                if (str.equals("java.io.IOException")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1939501217:
                if (str.equals("Object")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1932803762:
                if (str.equals("HashMap")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1932797868:
                if (str.equals("HashSet")) {
                    c10 = 5;
                    break;
                }
                break;
            case -1899270121:
                if (str.equals("java.util.LinkedList")) {
                    c10 = 6;
                    break;
                }
                break;
            case -1808118735:
                if (str.equals("String")) {
                    c10 = 7;
                    break;
                }
                break;
            case -1671476816:
                if (str.equals("ConcurrentLinkedDeque")) {
                    c10 = '\b';
                    break;
                }
                break;
            case -1659005919:
                if (str.equals("ConcurrentLinkedQueue")) {
                    c10 = '\t';
                    break;
                }
                break;
            case -1418007307:
                if (str.equals("LinkedHashMap")) {
                    c10 = '\n';
                    break;
                }
                break;
            case -1418001413:
                if (str.equals("LinkedHashSet")) {
                    c10 = 11;
                    break;
                }
                break;
            case -1402722386:
                if (str.equals("java.util.HashMap")) {
                    c10 = '\f';
                    break;
                }
                break;
            case -1402716492:
                if (str.equals("java.util.HashSet")) {
                    c10 = '\r';
                    break;
                }
                break;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    c10 = 14;
                    break;
                }
                break;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    c10 = 15;
                    break;
                }
                break;
            case -1374008726:
                if (str.equals("byte[]")) {
                    c10 = 16;
                    break;
                }
                break;
            case -1361632968:
                if (str.equals("char[]")) {
                    c10 = 17;
                    break;
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    c10 = 18;
                    break;
                }
                break;
            case -1158400890:
                if (str.equals("class java.util.Collections$EmptyMap")) {
                    c10 = 19;
                    break;
                }
                break;
            case -1114099497:
                if (str.equals("java.util.ArrayList")) {
                    c10 = 20;
                    break;
                }
                break;
            case -1097129250:
                if (str.equals("long[]")) {
                    c10 = 21;
                    break;
                }
                break;
            case -1074506598:
                if (str.equals("java.util.Collections$SingletonList")) {
                    c10 = 22;
                    break;
                }
                break;
            case -958795145:
                if (str.equals("LinkedList")) {
                    c10 = 23;
                    break;
                }
                break;
            case -766441794:
                if (str.equals("float[]")) {
                    c10 = 24;
                    break;
                }
                break;
            case -761719520:
                if (str.equals("java.util.Optional")) {
                    c10 = 25;
                    break;
                }
                break;
            case -530663260:
                if (str.equals("java.lang.Class")) {
                    c10 = 26;
                    break;
                }
                break;
            case -413656092:
                if (str.equals("java.util.Collections$EmptySet")) {
                    c10 = 27;
                    break;
                }
                break;
            case -113680546:
                if (str.equals("Calendar")) {
                    c10 = 28;
                    break;
                }
                break;
            case 65:
                if (str.equals(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS)) {
                    c10 = 29;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c10 = 30;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c10 = 31;
                    break;
                }
                break;
            case 68:
                if (str.equals("D")) {
                    c10 = ' ';
                    break;
                }
                break;
            case 70:
                if (str.equals("F")) {
                    c10 = '!';
                    break;
                }
                break;
            case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                if (str.equals("I")) {
                    c10 = '\"';
                    break;
                }
                break;
            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                if (str.equals("J")) {
                    c10 = '#';
                    break;
                }
                break;
            case 77:
                if (str.equals("M")) {
                    c10 = '$';
                    break;
                }
                break;
            case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                if (str.equals(DeviceId.CUIDInfo.I_FIXED)) {
                    c10 = '%';
                    break;
                }
                break;
            case 83:
                if (str.equals(ExifInterface.LATITUDE_SOUTH)) {
                    c10 = '&';
                    break;
                }
                break;
            case InterfaceC5441d.f15849i /* 90 */:
                if (str.equals("Z")) {
                    c10 = '\'';
                    break;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    c10 = '(';
                    break;
                }
                break;
            case 2433:
                if (str.equals("LM")) {
                    c10 = ')';
                    break;
                }
                break;
            case 2887:
                if (str.equals("[B")) {
                    c10 = '*';
                    break;
                }
                break;
            case 2888:
                if (str.equals("[C")) {
                    c10 = '+';
                    break;
                }
                break;
            case 2889:
                if (str.equals("[D")) {
                    c10 = ',';
                    break;
                }
                break;
            case 2891:
                if (str.equals("[F")) {
                    c10 = '-';
                    break;
                }
                break;
            case 2894:
                if (str.equals("[I")) {
                    c10 = '.';
                    break;
                }
                break;
            case 2895:
                if (str.equals("[J")) {
                    c10 = '/';
                    break;
                }
                break;
            case 2900:
                if (str.equals("[O")) {
                    c10 = '0';
                    break;
                }
                break;
            case 2904:
                if (str.equals("[S")) {
                    c10 = '1';
                    break;
                }
                break;
            case 2911:
                if (str.equals("[Z")) {
                    c10 = '2';
                    break;
                }
                break;
            case 73612:
                if (str.equals("JO1")) {
                    c10 = '3';
                    break;
                }
                break;
            case 77116:
                if (str.equals(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL)) {
                    c10 = '4';
                    break;
                }
                break;
            case 83010:
                if (str.equals("Set")) {
                    c10 = '5';
                    break;
                }
                break;
            case 104431:
                if (str.equals("int")) {
                    c10 = '6';
                    break;
                }
                break;
            case 2122702:
                if (str.equals("Date")) {
                    c10 = '7';
                    break;
                }
                break;
            case 2368702:
                if (str.equals("List")) {
                    c10 = '8';
                    break;
                }
                break;
            case 2616251:
                if (str.equals("UUID")) {
                    c10 = '9';
                    break;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    c10 = ':';
                    break;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    c10 = ';';
                    break;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    c10 = '<';
                    break;
                }
                break;
            case 61358428:
                if (str.equals("java.util.Collections$EmptyList")) {
                    c10 = C5833a.f18328h;
                    break;
                }
                break;
            case 64711720:
                if (str.equals(TypedValues.Custom.S_BOOLEAN)) {
                    c10 = '>';
                    break;
                }
                break;
            case 65821278:
                if (str.equals("java.util.List")) {
                    c10 = '?';
                    break;
                }
                break;
            case 97526364:
                if (str.equals(TypedValues.Custom.S_FLOAT)) {
                    c10 = '@';
                    break;
                }
                break;
            case 100361105:
                if (str.equals("int[]")) {
                    c10 = 'A';
                    break;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    c10 = 'B';
                    break;
                }
                break;
            case 133021628:
                if (str.equals("java.util.OptionalLong")) {
                    c10 = 'C';
                    break;
                }
                break;
            case 179563853:
                if (str.equals("java.util.Arrays$ArrayList")) {
                    c10 = 'D';
                    break;
                }
                break;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    c10 = 'E';
                    break;
                }
                break;
            case 578806391:
                if (str.equals("ArrayList")) {
                    c10 = 'F';
                    break;
                }
                break;
            case 600988612:
                if (str.equals("TreeSet")) {
                    c10 = 'G';
                    break;
                }
                break;
            case 889669201:
                if (str.equals("java.util.Collections$UnmodifiableRandomAccessList")) {
                    c10 = 'H';
                    break;
                }
                break;
            case 935176422:
                if (str.equals("java.util.Collections$SingletonSet")) {
                    c10 = 'I';
                    break;
                }
                break;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    c10 = 'J';
                    break;
                }
                break;
            case 1131069988:
                if (str.equals("java.util.TreeSet")) {
                    c10 = 'K';
                    break;
                }
                break;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    c10 = 'L';
                    break;
                }
                break;
            case 1258621781:
                if (str.equals("java.util.LinkedHashMap")) {
                    c10 = 'M';
                    break;
                }
                break;
            case 1258627675:
                if (str.equals("java.util.LinkedHashSet")) {
                    c10 = 'N';
                    break;
                }
                break;
            case 1359468275:
                if (str.equals("double[]")) {
                    c10 = 'O';
                    break;
                }
                break;
            case 1372295063:
                if (str.equals("ConcurrentHashMap")) {
                    c10 = 'P';
                    break;
                }
                break;
            case 1645304908:
                if (str.equals("[String")) {
                    c10 = 'Q';
                    break;
                }
                break;
            case 1752376903:
                if (str.equals("JSONObject")) {
                    c10 = 'R';
                    break;
                }
                break;
            case 2058423690:
                if (str.equals("boolean[]")) {
                    c10 = 'S';
                    break;
                }
                break;
            case 2067161310:
                if (str.equals("short[]")) {
                    c10 = 'T';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return C3562p2.m7674a();
            case 1:
                return Integer.class;
            case 2:
                return IOException.class;
            case 3:
            case '%':
            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                return Object.class;
            case 4:
            case '\f':
            case '$':
                return HashMap.class;
            case 5:
            case '\r':
                return HashSet.class;
            case 6:
            case 23:
            case '(':
                return LinkedList.class;
            case 7:
            case 'L':
                return String.class;
            case '\b':
                return ConcurrentLinkedDeque.class;
            case '\t':
                return ConcurrentLinkedQueue.class;
            case '\n':
            case ')':
            case 'M':
                return LinkedHashMap.class;
            case 11:
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                return LinkedHashSet.class;
            case 14:
            case '4':
                return Map.class;
            case 15:
            case '5':
                return Set.class;
            case 16:
            case '*':
                return byte[].class;
            case 17:
            case '+':
                return char[].class;
            case 18:
            case ' ':
                return Double.TYPE;
            case 19:
                return Collections.EMPTY_MAP.getClass();
            case 20:
            case 29:
            case 'F':
                return ArrayList.class;
            case 21:
            case '/':
                return long[].class;
            case 22:
                return f7209e;
            case 24:
            case '-':
                return float[].class;
            case 25:
                return C3493j.m7578a();
            case 26:
                return Class.class;
            case 27:
                return Collections.EMPTY_SET.getClass();
            case 28:
                return Calendar.class;
            case 30:
            case ':':
                return Byte.TYPE;
            case 31:
            case ';':
                return Character.TYPE;
            case '!':
            case '@':
                return Float.TYPE;
            case '\"':
            case '6':
                return Integer.TYPE;
            case '#':
            case '<':
                return Long.TYPE;
            case '&':
            case 'B':
                return Short.TYPE;
            case '\'':
            case '>':
                return Boolean.TYPE;
            case ',':
            case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                return double[].class;
            case '.':
            case 'A':
                return int[].class;
            case '0':
                return Object[].class;
            case '1':
            case 'T':
                return short[].class;
            case '2':
            case 'S':
                return boolean[].class;
            case '3':
                str = "com.alibaba.fastjson.JSONObject";
                break;
            case '7':
                return Date.class;
            case '8':
            case '?':
                return List.class;
            case '9':
                return UUID.class;
            case '=':
                return Collections.EMPTY_LIST.getClass();
            case 'C':
                return C3584r2.m7685a();
            case 'D':
                return Arrays.asList(1).getClass();
            case 'E':
                return Long.class;
            case 'G':
            case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                return TreeSet.class;
            case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                return f7211g;
            case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                return f7208d;
            case 'P':
                return ConcurrentHashMap.class;
            case 'Q':
                return String[].class;
            case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                return JSONObject.class;
        }
        Class cls = f7218n.get(str);
        if (cls != null) {
            return cls;
        }
        if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
            str = str.substring(1, str.length() - 1);
        }
        if (str.charAt(0) != '[' && !str.endsWith("[]")) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                try {
                    return contextClassLoader.loadClass(str);
                } catch (ClassNotFoundException unused2) {
                }
            }
            try {
                try {
                    return InterfaceC3331e.class.getClassLoader().loadClass(str);
                } catch (ClassNotFoundException unused3) {
                    return null;
                }
            } catch (ClassNotFoundException unused4) {
                return Class.forName(str);
            }
        }
        Class clsM7916n = m7916n(str.charAt(0) == '[' ? str.substring(1) : str.substring(0, str.length() - 2));
        if (clsM7916n != null) {
            return Array.newInstance((Class<?>) clsM7916n, 0).getClass();
        }
        throw new JSONException("load class error " + str);
    }

    /* renamed from: q */
    public static Boolean m7919q(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return Boolean.TRUE;
            }
            if (iIntValue == 0) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException("can not cast to boolean");
    }

    /* renamed from: r */
    public static boolean m7920r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return false;
            }
            return Boolean.parseBoolean(str);
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return true;
            }
            if (iIntValue == 0) {
                return false;
            }
        }
        throw new JSONException("can not cast to boolean");
    }

    /* renamed from: t */
    public static byte m7922t(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Byte) {
            return ((Byte) obj).byteValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to byte");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return (byte) 0;
        }
        return Byte.parseByte(str);
    }

    /* renamed from: y */
    public static float m7927y(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to decimal");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0.0f;
        }
        return Float.parseFloat(str);
    }

    /* renamed from: z */
    public static Instant m7928z(Object obj) {
        JSONReader jSONReaderM6709A1;
        if (obj == null) {
            return null;
        }
        if (C3335f.m7249a(obj)) {
            return C3339g.m7253a(obj);
        }
        if (obj instanceof Date) {
            return ((Date) obj).toInstant();
        }
        if (C3733m0.m7885a(obj)) {
            return C3735n0.m7887a(obj).toInstant();
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Map) {
                return C3339g.m7253a(C3419c7.f6304o.mo6479s((Map) obj, 0L));
            }
            throw new JSONException("can not cast to Date from " + obj.getClass());
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        if (str.charAt(0) != '\"') {
            jSONReaderM6709A1 = JSONReader.m6709A1('\"' + str + '\"');
        } else {
            jSONReaderM6709A1 = JSONReader.m6709A1(str);
        }
        return C3339g.m7253a(jSONReaderM6709A1.mo6783T1(C3316a0.m7113a()));
    }

    /* renamed from: B */
    public static Integer m7898B(Object obj) {
        if (obj == null || (obj instanceof Integer)) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        if ((obj instanceof Map) && ((Map) obj).isEmpty()) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        throw new JSONException("can not cast to integer");
    }

    /* renamed from: C */
    public static Long m7899C(Object obj) {
        if (obj == null || (obj instanceof Long)) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to long, class " + obj.getClass());
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Long.valueOf(Long.parseLong(str));
    }

    /* renamed from: D */
    public static long m7900D(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to long from " + obj.getClass());
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    /* renamed from: E */
    public static Short m7901E(Object obj) {
        if (obj == null || (obj instanceof Short)) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to byte");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    /* renamed from: c */
    public static <T> T m7905c(Object obj, Type type) {
        if (type instanceof Class) {
            return (T) m7903a(obj, (Class) type);
        }
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        return obj instanceof Collection ? (T) objectReaderProviderM7331q.m7393p(type).mo6476p((Collection) obj) : obj instanceof Map ? (T) objectReaderProviderM7331q.m7393p(type).mo6479s((Map) obj, 0L) : (T) C3327d.m7214l0(C3327d.m7180Z0(obj), type);
    }

    /* renamed from: e */
    public static Class<?> m7907e(Class cls) {
        return cls == Integer.TYPE ? int[].class : cls == Byte.TYPE ? byte[].class : cls == Short.TYPE ? short[].class : cls == Long.TYPE ? long[].class : cls == String.class ? String[].class : cls == Object.class ? Object[].class : Array.newInstance((Class<?>) cls, 1).getClass();
    }

    /* renamed from: f */
    public static Class<?> m7908f(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m7908f(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : m7908f(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return m7908f(upperBounds[0]);
            }
        }
        return type instanceof GenericArrayType ? m7907e(m7908f(((GenericArrayType) type).getGenericComponentType())) : Object.class;
    }

    /* renamed from: g */
    public static Type m7909g(Type type) {
        return type instanceof ParameterizedType ? m7909g((ParameterizedType) type) : type instanceof Class ? m7909g((Class) type) : Object.class;
    }

    /* renamed from: h */
    public static Object m7910h(Type type) {
        if (type == Integer.TYPE) {
            return 0;
        }
        if (type == Long.TYPE) {
            return 0L;
        }
        if (type == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (type == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Short.TYPE) {
            return (short) 0;
        }
        if (type == Byte.TYPE) {
            return (byte) 0;
        }
        if (type == Character.TYPE) {
            return (char) 0;
        }
        if (type == C3493j.m7578a()) {
            return Optional.empty();
        }
        if (type == C3562p2.m7674a()) {
            return OptionalInt.empty();
        }
        if (type == C3584r2.m7685a()) {
            return OptionalLong.empty();
        }
        if (type == C3606t2.m7689a()) {
            return OptionalDouble.empty();
        }
        return null;
    }

    /* renamed from: i */
    public static Map m7911i(Map map) {
        Class cls;
        Field field;
        if (map != null && (cls = f7205a) != null && cls.isInstance(map) && (field = f7206b) != null) {
            try {
                return (Map) field.get(map);
            } catch (IllegalAccessException unused) {
            }
        }
        return map;
    }

    /* renamed from: j */
    public static Class m7912j(String str) {
        return f7218n.get(str);
    }

    /* renamed from: k */
    public static Class<?> m7913k(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m7913k(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : m7913k(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return m7913k(upperBounds[0]);
            }
        }
        return type instanceof GenericArrayType ? m7907e(m7908f(((GenericArrayType) type).getGenericComponentType())) : Object.class;
    }

    /* renamed from: l */
    public static String m7914l(Class cls) {
        Map<Class, String> map = f7217m;
        String str = map.get(cls);
        if (str != null) {
            return str;
        }
        if (Proxy.isProxyClass(cls)) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces.length > 0) {
                cls = interfaces[0];
            }
        }
        String typeName = cls.getTypeName();
        typeName.getClass();
        if (typeName.equals("com.alibaba.fastjson.JSONObject")) {
            a1.d.a(map, cls, "JO1");
            return map.get(cls);
        }
        if (!typeName.equals("com.alibaba.fastjson.JSONArray")) {
            return typeName;
        }
        a1.d.a(map, cls, "JA1");
        return map.get(cls);
    }

    /* renamed from: o */
    public static BigDecimal m7917o(Object obj) {
        if (obj == null || (obj instanceof BigDecimal)) {
            return (BigDecimal) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigDecimal.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to decimal from " + obj.getClass());
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return new BigDecimal(str);
    }

    /* renamed from: p */
    public static BigInteger m7918p(Object obj) {
        if (obj == null || (obj instanceof BigInteger)) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to bigint");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return new BigInteger(str);
    }

    /* renamed from: s */
    public static Byte m7921s(Object obj) {
        if (obj == null || (obj instanceof Byte)) {
            return (Byte) obj;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to byte");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    /* renamed from: u */
    public static Date m7923u(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (C3335f.m7249a(obj)) {
            return new Date(C3339g.m7253a(obj).toEpochMilli());
        }
        if (C3733m0.m7885a(obj)) {
            return new Date(C3735n0.m7887a(obj).toInstant().toEpochMilli());
        }
        if (C3739p0.m7891a(obj)) {
            return new Date(C3741q0.m7893a(obj).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        if (C3737o0.m7889a(obj)) {
            return new Date(C3719f0.m7865a(obj).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        if (obj instanceof String) {
            return C3746t.m7932d((String) obj);
        }
        if ((obj instanceof Long) || (obj instanceof Integer)) {
            return new Date(((Number) obj).longValue());
        }
        throw new JSONException("can not cast to Date from " + obj.getClass());
    }

    /* renamed from: v */
    public static Double m7924v(Object obj) {
        if (obj == null || (obj instanceof Double)) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to decimal");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str));
    }

    /* renamed from: w */
    public static double m7925w(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to decimal");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0.0d;
        }
        return Double.parseDouble(str);
    }

    /* renamed from: x */
    public static Float m7926x(Object obj) {
        if (obj == null || (obj instanceof Float)) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException("can not cast to decimal");
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(str));
    }

    /* renamed from: a */
    public static <T> T m7903a(Object obj, Class<T> cls) {
        return (T) m7904b(obj, cls, C3359l.m7331q());
    }

    /* renamed from: d */
    public static int m7906d(Object obj, Object obj2) {
        Object bigDecimal;
        Object d10;
        BigDecimal bigDecimal2;
        if (obj.getClass() == obj2.getClass()) {
            return ((Comparable) obj).compareTo(obj2);
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        if (cls == BigDecimal.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new BigDecimal(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                bigDecimal = new BigDecimal(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                bigDecimal = new BigDecimal(((Float) obj2).floatValue());
            } else if (cls2 == Double.class) {
                bigDecimal = new BigDecimal(((Double) obj2).doubleValue());
            } else if (cls2 == BigInteger.class) {
                bigDecimal = new BigDecimal((BigInteger) obj2);
            }
            obj2 = bigDecimal;
        } else if (cls == BigInteger.class) {
            if (cls2 == Integer.class) {
                obj2 = BigInteger.valueOf(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                obj2 = BigInteger.valueOf(((Long) obj2).longValue());
            } else {
                if (cls2 == Float.class) {
                    bigDecimal = new BigDecimal(((Float) obj2).floatValue());
                    bigDecimal2 = new BigDecimal((BigInteger) obj);
                } else if (cls2 == Double.class) {
                    bigDecimal = new BigDecimal(((Double) obj2).doubleValue());
                    bigDecimal2 = new BigDecimal((BigInteger) obj);
                } else if (cls2 == BigDecimal.class) {
                    d10 = new BigDecimal((BigInteger) obj);
                    obj = d10;
                }
                obj = bigDecimal2;
                obj2 = bigDecimal;
            }
        } else if (cls == Long.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new Long(((Integer) obj2).intValue());
            } else {
                if (cls2 == BigDecimal.class) {
                    d10 = new BigDecimal(((Long) obj).longValue());
                } else if (cls2 == Float.class) {
                    d10 = new Float(((Long) obj).longValue());
                } else if (cls2 == Double.class) {
                    d10 = new Double(((Long) obj).longValue());
                } else if (cls2 == BigInteger.class) {
                    obj = BigInteger.valueOf(((Long) obj).longValue());
                } else if (cls2 == String.class) {
                    obj = BigDecimal.valueOf(((Long) obj).longValue());
                    bigDecimal = new BigDecimal((String) obj2);
                }
                obj = d10;
            }
            obj2 = bigDecimal;
        } else if (cls == Integer.class) {
            if (cls2 == Long.class) {
                d10 = new Long(((Integer) obj).intValue());
            } else if (cls2 == BigDecimal.class) {
                d10 = new BigDecimal(((Integer) obj).intValue());
            } else if (cls2 == BigInteger.class) {
                obj = BigInteger.valueOf(((Integer) obj).intValue());
            } else if (cls2 == Float.class) {
                d10 = new Float(((Integer) obj).intValue());
            } else if (cls2 == Double.class) {
                d10 = new Double(((Integer) obj).intValue());
            } else if (cls2 == String.class) {
                obj = BigDecimal.valueOf(((Integer) obj).intValue());
                bigDecimal = new BigDecimal((String) obj2);
                obj2 = bigDecimal;
            }
            obj = d10;
        } else if (cls == Double.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new Double(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                bigDecimal = new Double(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                bigDecimal = new Double(((Float) obj2).floatValue());
            } else if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
            } else if (cls2 == String.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
                bigDecimal = new BigDecimal((String) obj2);
            } else if (cls2 == BigInteger.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
                bigDecimal = new BigDecimal((BigInteger) obj2);
            }
            obj2 = bigDecimal;
        } else if (cls == Float.class) {
            if (cls2 == Integer.class) {
                bigDecimal = new Float(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                bigDecimal = new Float(((Long) obj2).longValue());
            } else if (cls2 == Double.class) {
                d10 = new Double(((Float) obj).floatValue());
                obj = d10;
            } else if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
            } else if (cls2 == String.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
                bigDecimal = new BigDecimal((String) obj2);
            } else if (cls2 == BigInteger.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
                bigDecimal = new BigDecimal((BigInteger) obj2);
            }
            obj2 = bigDecimal;
        } else if (cls == String.class) {
            String str = (String) obj;
            if (cls2 == Integer.class) {
                NumberFormatException e10 = null;
                try {
                    obj = Integer.valueOf(Integer.parseInt(str));
                    e = null;
                } catch (NumberFormatException e11) {
                    e = e11;
                }
                if (e != null) {
                    try {
                        obj = Long.valueOf(Long.parseLong(str));
                        obj2 = Long.valueOf(((Integer) obj2).intValue());
                    } catch (NumberFormatException e12) {
                        e10 = e12;
                    }
                } else {
                    e10 = e;
                }
                if (e10 != null) {
                    obj = new BigDecimal(str);
                    obj2 = BigDecimal.valueOf(((Integer) obj2).intValue());
                }
            } else if (cls2 == Long.class) {
                obj = new BigDecimal(str);
                obj2 = BigDecimal.valueOf(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                obj = Float.valueOf(Float.parseFloat(str));
            } else if (cls2 == Double.class) {
                obj = Double.valueOf(Double.parseDouble(str));
            } else if (cls2 == BigInteger.class) {
                obj = new BigInteger(str);
            } else if (cls2 == BigDecimal.class) {
                obj = new BigDecimal(str);
            }
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    /* renamed from: m */
    public static boolean m7915m(Class<?> cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            String name = cls2.getName();
            if (name.equals("javassist.util.proxy.ProxyObject") || name.equals("org.springframework.cglib.proxy.Factory") || name.equals("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration") || name.equals("org.mockito.cglib.proxy.Factory") || name.equals("org.apache.ibatis.javassist.util.proxy.ProxyObject") || name.equals("org.hibernate.proxy.HibernateProxy")) {
                return true;
            }
        }
        return false;
    }
}
