package com.alibaba.fastjson2.reader;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.C3842a0;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.C3943c5;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4238c;
import com.alibaba.fastjson2.util.C4241d0;
import com.alibaba.fastjson2.util.C4249h0;
import com.alibaba.fastjson2.util.C4251i0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4280y;
import com.alibaba.fastjson2.util.InterfaceC4240d;
import com.chaoxing.mobile.group.dao.C14156r;
import com.umeng.analytics.pro.C30777bt;
import com.vivo.push.PushClientConstants;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Pattern;
import p002a1.C0027e;
import p002a1.C0029f;
import p002a1.C0031g;
import p055c1.C3050a;
import p055c1.C3051b;
import p055c1.C3052c;
import p055c1.C3053d;
import p055c1.C3054e;
import p055c1.C3055f;
import p055c1.C3056g;
import p055c1.C3057h;
import p055c1.C3058i;
import p055c1.C3059j;
import p055c1.C3060k;
import p055c1.C3061l;
import p1106y0.InterfaceC41502a;
import p1106y0.InterfaceC41503b;
import p1106y0.InterfaceC41504c;
import p1106y0.InterfaceC41505d;
import p1106y0.InterfaceC41506e;
import p1141z0.C41819a;
import p1141z0.C41821c;
import p642i1.InterfaceC33754c;
import p642i1.InterfaceC33756e;
import p773n1.C37842a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3943c5 implements InterfaceC33756e {

    /* renamed from: a */
    public final ObjectReaderProvider f8027a;

    /* renamed from: b */
    public final a f8028b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.reader.c5$a */
    public class a implements InterfaceC33754c {
        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        /* renamed from: t */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m10764t(C41819a c41819a, Annotation[] annotationArr) throws SecurityException {
            for (Annotation annotation : annotationArr) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC41506e interfaceC41506e = (InterfaceC41506e) C4238c.m11108a(annotation, InterfaceC41506e.class);
                if (interfaceC41506e != null) {
                    m10765u(c41819a, annotation);
                    if (interfaceC41506e != annotation) {
                        if (clsAnnotationType == InterfaceC41502a.class) {
                            c41819a.f151760l |= C41821c.f151793t;
                            String erVar = ((InterfaceC41502a) annotation).reader();
                            if (!erVar.isEmpty()) {
                                c41819a.f151748C = erVar;
                            }
                        }
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        /* renamed from: w */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m10767w(C41821c c41821c, Annotation[] annotationArr) throws SecurityException {
            for (Annotation annotation : annotationArr) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC41505d interfaceC41505d = (InterfaceC41505d) C4238c.m11108a(annotation, InterfaceC41505d.class);
                if (interfaceC41505d != null) {
                    m10766v(c41821c, interfaceC41505d);
                    if (interfaceC41505d != annotation) {
                        boolean zM10617u = C3885l.m10617u();
                        String name = clsAnnotationType.getName();
                        if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                            if (zM10617u) {
                                BeanUtils.m11062U(c41821c, annotation);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                            if (zM10617u) {
                                m10769y(c41821c, annotation);
                            }
                        } else if (name.equals("com.taobao.api.internal.mapping.ApiField")) {
                            m10758E(c41821c, annotation);
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                            if (zM10617u) {
                                c41821c.f151798e |= C41821c.f151789p;
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                            if (zM10617u) {
                                m10770z(c41821c, annotation);
                            }
                        } else if (name.equals("m0.b")) {
                            m10768x(c41821c, annotation);
                        }
                    }
                }
            }
        }

        public a() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* renamed from: m */
        public static /* synthetic */ void m10747m(Annotation annotation, C41821c c41821c, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int i11 = 0;
                switch (name.hashCode()) {
                    case -1268779017:
                        if (name.equals("format")) {
                            String str = (String) objInvoke;
                            if (!str.isEmpty()) {
                                String strTrim = str.trim();
                                if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                                    strTrim = strTrim.replaceAll(ExifInterface.GPS_DIRECTION_TRUE, "'T'");
                                }
                                c41821c.f151795b = strTrim;
                                break;
                            }
                        }
                        break;
                    case -1206994319:
                        if (name.equals("ordinal")) {
                            Integer num = (Integer) objInvoke;
                            if (num.intValue() != 0) {
                                c41821c.f151797d = num.intValue();
                                break;
                            }
                        }
                        break;
                    case -1073807344:
                        if (name.equals("parseFeatures")) {
                            Enum[] enumArr = (Enum[]) objInvoke;
                            int length = enumArr.length;
                            while (i11 < length) {
                                String strName = enumArr[i11].name();
                                int iHashCode = strName.hashCode();
                                if (iHashCode != -894003883) {
                                    if (iHashCode != -200815016) {
                                        if (iHashCode == 2005790178 && strName.equals("InitStringFieldAsEmpty")) {
                                            c41821c.f151798e |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                                        }
                                    } else if (strName.equals("SupportAutoType")) {
                                        c41821c.f151798e |= JSONReader.Feature.SupportAutoType.mask;
                                    }
                                } else if (strName.equals("SupportArrayToBean")) {
                                    c41821c.f151798e |= JSONReader.Feature.SupportArrayToBean.mask;
                                }
                                i11++;
                            }
                            break;
                        }
                        break;
                    case -659125328:
                        if (name.equals("defaultValue")) {
                            String str2 = (String) objInvoke;
                            if (!str2.isEmpty()) {
                                c41821c.f151805l = str2;
                                break;
                            }
                        }
                        break;
                    case -224599314:
                        if (name.equals("alternateNames")) {
                            String[] strArr = (String[]) objInvoke;
                            if (strArr.length != 0) {
                                if (c41821c.f151800g == null) {
                                    c41821c.f151800g = strArr;
                                    break;
                                } else {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    for (String str3 : strArr) {
                                        linkedHashSet.add(str3);
                                    }
                                    String[] strArr2 = c41821c.f151800g;
                                    int length2 = strArr2.length;
                                    while (i11 < length2) {
                                        linkedHashSet.add(strArr2[i11]);
                                        i11++;
                                    }
                                    c41821c.f151800g = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                                    break;
                                }
                            }
                        }
                        break;
                    case 3373707:
                        if (name.equals("name")) {
                            String str4 = (String) objInvoke;
                            if (!str4.isEmpty()) {
                                c41821c.f151794a = str4;
                                break;
                            }
                        }
                        break;
                    case 102727412:
                        if (name.equals("label")) {
                            String str5 = (String) objInvoke;
                            if (!str5.isEmpty()) {
                                c41821c.f151796c = str5;
                                break;
                            }
                        }
                        break;
                    case 1053501509:
                        if (name.equals("deserializeUsing")) {
                            Class<?> cls = (Class) objInvoke;
                            if (InterfaceC4144u3.class.isAssignableFrom(cls)) {
                                c41821c.f151802i = cls;
                                break;
                            }
                        }
                        break;
                    case 1746983807:
                        if (name.equals("deserialize") && !((Boolean) objInvoke).booleanValue()) {
                            c41821c.f151799f = true;
                            break;
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // p642i1.InterfaceC33754c
        /* renamed from: a */
        public void mo10759a(final C41819a c41819a, final Class<?> cls) throws SecurityException {
            Class cls2 = C3943c5.this.f8027a.f7965e.get(cls);
            if (cls2 == null && cls.getName().equals("org.apache.commons.lang3.tuple.Triple")) {
                C3943c5.this.f8027a.m10680u(cls, InterfaceC4240d.c.class);
                cls2 = InterfaceC4240d.c.class;
            }
            if (cls2 != null && cls2 != cls) {
                c41819a.f151767s = true;
                m10764t(c41819a, C4238c.m11112e(cls2));
                BeanUtils.m11077e0(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.u4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                        C3943c5.this.m10736A(c41819a, cls, (Method) obj);
                    }
                });
                BeanUtils.m11092o(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.v4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                        C3943c5.this.m10739z(c41819a, cls, (Constructor) obj);
                    }
                });
            }
            Annotation[] annotationArrM11112e = C4238c.m11112e(cls);
            m10764t(c41819a, annotationArrM11112e);
            for (Annotation annotation : annotationArrM11112e) {
                boolean zM10617u = C3885l.m10617u();
                String name = annotation.annotationType().getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonSubTypes")) {
                    if (zM10617u) {
                        m10754A(c41819a, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                    if (zM10617u) {
                        m10756C(c41819a, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                    if (zM10617u) {
                        m10757D(c41819a, annotation);
                    }
                } else if (name.equals("kotlin.Metadata")) {
                    c41819a.f151768t = true;
                } else if (name.equals("m0.d")) {
                    m10765u(c41819a, annotation);
                }
            }
            BeanUtils.m11077e0(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.w4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                    C3943c5.this.m10736A(c41819a, cls, (Method) obj);
                }
            });
            BeanUtils.m11092o(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.x4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                    C3943c5.this.m10739z(c41819a, cls, (Constructor) obj);
                }
            });
            if (c41819a.f151756h == null && (c41819a.f151760l & JSONReader.Feature.FieldBased.mask) == 0 && c41819a.f151768t) {
                BeanUtils.m11045D(cls, c41819a);
                c41819a.f151759k = BeanUtils.m11046E(cls);
            }
        }

        @Override // p642i1.InterfaceC33754c
        /* renamed from: b */
        public void mo10760b(C41821c c41821c, Class cls, Method method, int i11, Parameter parameter) throws NoSuchMethodException, SecurityException {
            Method method2;
            Class cls2 = C3943c5.this.f8027a.f7965e.get(cls);
            if (cls2 != null && cls2 != cls) {
                try {
                    method2 = cls2.getMethod(method.getName(), method.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    method2 = null;
                }
                if (method2 != null) {
                    m10767w(c41821c, C4238c.m11115h(method2.getParameters()[i11]));
                }
            }
            m10767w(c41821c, C4238c.m11115h(parameter));
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r7
  0x0049: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:13:0x003d, B:15:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // p642i1.InterfaceC33754c
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo10761c(final C41821c c41821c, final Class cls, Method method) throws NoSuchMethodException, SecurityException {
            final String str;
            final String str2;
            char cCharAt;
            char cCharAt2;
            Method declaredMethod;
            Class cls2 = C3943c5.this.f8027a.f7965e.get(cls);
            String name = method.getName();
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
                } catch (Exception unused) {
                    declaredMethod = null;
                }
                if (declaredMethod != null) {
                    mo10761c(c41821c, cls2, declaredMethod);
                }
            }
            String strName = null;
            for (Annotation annotation : C4238c.m11113f(method)) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC41505d interfaceC41505d = (InterfaceC41505d) C4238c.m11108a(annotation, InterfaceC41505d.class);
                if (interfaceC41505d != null) {
                    m10766v(c41821c, interfaceC41505d);
                    strName = interfaceC41505d.name();
                    if (interfaceC41505d != annotation) {
                        boolean zM10617u = C3885l.m10617u();
                        String name2 = clsAnnotationType.getName();
                        if (name2.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                            if (zM10617u) {
                                BeanUtils.m11062U(c41821c, annotation);
                            }
                        } else if (name2.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                            if (zM10617u) {
                                m10769y(c41821c, annotation);
                            }
                        } else if (name2.equals("com.taobao.api.internal.mapping.ApiField")) {
                            m10758E(c41821c, annotation);
                        } else if (name2.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                            if (zM10617u) {
                                m10770z(c41821c, annotation);
                            }
                        } else if (name2.equals("com.fasterxml.jackson.annotation.JsonAnySetter")) {
                            if (zM10617u) {
                                c41821c.f151798e |= C41821c.f151789p;
                            }
                        } else if (name2.equals("m0.b")) {
                            m10768x(c41821c, annotation);
                        }
                    }
                }
            }
            String strM11069a0 = name.startsWith(C40592d.f148097h) ? BeanUtils.m11069a0(name, null) : BeanUtils.m11050I(name, null);
            if (strM11069a0.length() <= 1 || (cCharAt = strM11069a0.charAt(0)) < 'A' || cCharAt > 'Z' || (cCharAt2 = strM11069a0.charAt(1)) < 'A' || cCharAt2 > 'Z' || !(strName == null || strName.isEmpty())) {
                str = null;
                str2 = null;
            } else {
                char[] charArray = strM11069a0.toCharArray();
                charArray[0] = (char) (charArray[0] + C34207e.f129636e);
                String str3 = new String(charArray);
                charArray[1] = (char) (charArray[1] + C34207e.f129636e);
                str = str3;
                str2 = new String(charArray);
            }
            final String str4 = strM11069a0;
            BeanUtils.m11094q(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.s4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoSuchFieldException, SecurityException {
                    C3943c5.a.m10746l(this.f8571a, str4, c41821c, cls, str, str2, (Field) obj);
                }
            });
            if (str != null && c41821c.f151794a == null && c41821c.f151800g == null) {
                c41821c.f151800g = new String[]{str, str2};
            }
        }

        @Override // p642i1.InterfaceC33754c
        /* renamed from: d */
        public void mo10762d(C41821c c41821c, Class cls, Field field) throws NoSuchFieldException, SecurityException {
            Field declaredField;
            Class cls2 = C3943c5.this.f8027a.f7965e.get(cls);
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredField = cls2.getDeclaredField(field.getName());
                } catch (Exception unused) {
                    declaredField = null;
                }
                if (declaredField != null) {
                    mo10762d(c41821c, cls2, declaredField);
                }
            }
            m10767w(c41821c, C4238c.m11113f(field));
        }

        @Override // p642i1.InterfaceC33754c
        /* renamed from: e */
        public void mo10763e(C41821c c41821c, Class cls, Constructor constructor, int i11, Parameter parameter) throws NoSuchMethodException, SecurityException {
            Constructor declaredConstructor;
            Class cls2 = C3943c5.this.f8027a.f7965e.get(cls);
            Annotation[] annotationArrM11115h = null;
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredConstructor = cls2.getDeclaredConstructor(constructor.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    declaredConstructor = null;
                }
                if (declaredConstructor != null) {
                    m10767w(c41821c, C4238c.m11115h(declaredConstructor.getParameters()[i11]));
                }
            }
            try {
                annotationArrM11115h = C4238c.m11115h(parameter);
            } catch (ArrayIndexOutOfBoundsException unused2) {
            }
            if (annotationArrM11115h != null) {
                m10767w(c41821c, annotationArrM11115h);
            }
        }

        /* renamed from: v */
        public final void m10766v(C41821c c41821c, InterfaceC41505d interfaceC41505d) {
            if (interfaceC41505d == null) {
                return;
            }
            String strName = interfaceC41505d.name();
            if (!strName.isEmpty()) {
                c41821c.f151794a = strName;
            }
            String str = interfaceC41505d.format();
            if (!str.isEmpty()) {
                String strTrim = str.trim();
                if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                    strTrim = strTrim.replaceAll(ExifInterface.GPS_DIRECTION_TRUE, "'T'");
                }
                c41821c.f151795b = strTrim;
            }
            String strLabel = interfaceC41505d.label();
            if (!strLabel.isEmpty()) {
                c41821c.f151796c = strLabel.trim();
            }
            String strDefaultValue = interfaceC41505d.defaultValue();
            if (!strDefaultValue.isEmpty()) {
                c41821c.f151805l = strDefaultValue;
            }
            String strLocale = interfaceC41505d.locale();
            if (!strLocale.isEmpty()) {
                String[] strArrSplit = strLocale.split("_");
                if (strArrSplit.length == 2) {
                    c41821c.f151806m = new Locale(strArrSplit[0], strArrSplit[1]);
                }
            }
            String[] strArrAlternateNames = interfaceC41505d.alternateNames();
            if (strArrAlternateNames.length != 0) {
                if (c41821c.f151800g == null) {
                    c41821c.f151800g = strArrAlternateNames;
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (String str2 : strArrAlternateNames) {
                        linkedHashSet.add(str2);
                    }
                    for (String str3 : c41821c.f151800g) {
                        linkedHashSet.add(str3);
                    }
                    c41821c.f151800g = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                }
            }
            if (!c41821c.f151799f) {
                c41821c.f151799f = !interfaceC41505d.deserialize();
            }
            for (JSONReader.Feature feature : interfaceC41505d.deserializeFeatures()) {
                c41821c.f151798e |= feature.mask;
            }
            int iOrdinal = interfaceC41505d.ordinal();
            if (iOrdinal != 0) {
                c41821c.f151797d = iOrdinal;
            }
            if (interfaceC41505d.value()) {
                c41821c.f151798e |= C41821c.f151788o;
            }
            if (interfaceC41505d.unwrapped()) {
                c41821c.f151798e |= C41821c.f151789p;
            }
            String strTrim2 = interfaceC41505d.schema().trim();
            if (!strTrim2.isEmpty()) {
                c41821c.f151807n = strTrim2;
            }
            Class<?> clsDeserializeUsing = interfaceC41505d.deserializeUsing();
            if (InterfaceC4144u3.class.isAssignableFrom(clsDeserializeUsing)) {
                c41821c.f151802i = clsDeserializeUsing;
            }
        }

        /* renamed from: f */
        public static /* synthetic */ void m10740f(Annotation annotation, C41819a c41819a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        c41819a.f151750b = str;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: g */
        public static /* synthetic */ void m10741g(Annotation annotation, C41819a c41819a, int i11, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int iHashCode = name.hashCode();
                if (iHashCode != 3373707) {
                    if (iHashCode == 111972721 && name.equals("value")) {
                        c41819a.f151754f[i11] = (Class) objInvoke;
                        return;
                    }
                    return;
                }
                if (name.equals("name")) {
                    c41819a.f151755g[i11] = (String) objInvoke;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: i */
        public static /* synthetic */ void m10743i(Annotation annotation, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    ((String) objInvoke).isEmpty();
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: j */
        public static /* synthetic */ void m10744j(Annotation annotation, C41821c c41821c, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int iHashCode = name.hashCode();
                if (iHashCode != -1423461020) {
                    if (iHashCode == 111972721 && name.equals("value")) {
                        String str = (String) objInvoke;
                        if (!str.isEmpty()) {
                            c41821c.f151794a = str;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (name.equals(C30777bt.f117940Q)) {
                    String strName = ((Enum) objInvoke).name();
                    if (strName.hashCode() == 1702562997 && strName.equals("READ_ONLY")) {
                        c41821c.f151799f = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* renamed from: k */
        public static /* synthetic */ void m10745k(a aVar, Annotation annotation, C41819a c41819a, Method method) {
            Class cls;
            aVar.getClass();
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int i11 = 0;
                switch (name.hashCode()) {
                    case -1678076717:
                        if (name.equals("deserializer")) {
                            Class cls2 = (Class) objInvoke;
                            if (InterfaceC4144u3.class.isAssignableFrom(cls2)) {
                                c41819a.f151770v = cls2;
                                break;
                            }
                        }
                        break;
                    case -1073807344:
                        if (name.equals("parseFeatures")) {
                            Enum[] enumArr = (Enum[]) objInvoke;
                            int length = enumArr.length;
                            while (i11 < length) {
                                String strName = enumArr[i11].name();
                                switch (strName.hashCode()) {
                                    case -1604251670:
                                        strName.equals("TrimStringFieldValue");
                                        break;
                                    case -894003883:
                                        if (!strName.equals("SupportArrayToBean")) {
                                            break;
                                        } else {
                                            c41819a.f151760l |= JSONReader.Feature.SupportArrayToBean.mask;
                                            break;
                                        }
                                    case -200815016:
                                        if (!strName.equals("SupportAutoType")) {
                                            break;
                                        } else {
                                            c41819a.f151760l |= JSONReader.Feature.SupportAutoType.mask;
                                            break;
                                        }
                                    case 2005790178:
                                        if (!strName.equals("InitStringFieldAsEmpty")) {
                                            break;
                                        } else {
                                            c41819a.f151760l |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                                            break;
                                        }
                                }
                                i11++;
                            }
                            break;
                        }
                        break;
                    case -1052827512:
                        if (name.equals("naming")) {
                            c41819a.f151763o = ((Enum) objInvoke).name();
                            break;
                        }
                        break;
                    case -1008770331:
                        if (name.equals(C14156r.a.f48603d)) {
                            String[] strArr = (String[]) objInvoke;
                            if (strArr.length != 0) {
                                c41819a.f151765q = strArr;
                                break;
                            }
                        }
                        break;
                    case -907987551:
                        if (name.equals("schema")) {
                            String strTrim = ((String) objInvoke).trim();
                            if (!strTrim.isEmpty()) {
                                c41819a.f151772x = strTrim;
                                break;
                            }
                        }
                        break;
                    case -853109563:
                        if (name.equals("typeKey")) {
                            String str = (String) objInvoke;
                            if (!str.isEmpty()) {
                                c41819a.f151749a = str;
                                break;
                            }
                        }
                        break;
                    case -676507419:
                        if (name.equals("typeName")) {
                            String str2 = (String) objInvoke;
                            if (!str2.isEmpty()) {
                                c41819a.f151750b = str2;
                                break;
                            }
                        }
                        break;
                    case 230944667:
                        if (name.equals("builder") && (cls = (Class) objInvoke) != Void.TYPE && cls != Void.class) {
                            c41819a.f151751c = cls;
                            Annotation[] annotationArrM11112e = C4238c.m11112e(cls);
                            int length2 = annotationArrM11112e.length;
                            while (i11 < length2) {
                                Annotation annotation2 = annotationArrM11112e[i11];
                                Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
                                String name2 = clsAnnotationType.getName();
                                if (name2.hashCode() == 1501869883 && name2.equals("m0.c")) {
                                    C3943c5.this.m10738y(c41819a, cls, annotation2, clsAnnotationType);
                                } else {
                                    InterfaceC41503b interfaceC41503b = (InterfaceC41503b) C4238c.m11109b(cls, InterfaceC41503b.class);
                                    if (interfaceC41503b != null) {
                                        c41819a.f151752d = BeanUtils.m11082h(cls, interfaceC41503b.buildMethod());
                                        String strWithPrefix = interfaceC41503b.withPrefix();
                                        if (!strWithPrefix.isEmpty()) {
                                            c41819a.f151753e = strWithPrefix;
                                        }
                                    }
                                }
                                i11++;
                            }
                            if (c41819a.f151752d == null) {
                                c41819a.f151752d = BeanUtils.m11082h(cls, "build");
                            }
                            if (c41819a.f151752d == null) {
                                c41819a.f151752d = BeanUtils.m11082h(cls, "create");
                                break;
                            }
                        }
                        break;
                    case 1053501509:
                        if (name.equals("deserializeUsing")) {
                            Class cls3 = (Class) objInvoke;
                            if (InterfaceC4144u3.class.isAssignableFrom(cls3)) {
                                c41819a.f151770v = cls3;
                                break;
                            }
                        }
                        break;
                    case 1401959644:
                        if (name.equals("deserializeFeatures")) {
                            JSONReader.Feature[] featureArr = (JSONReader.Feature[]) objInvoke;
                            int length3 = featureArr.length;
                            while (i11 < length3) {
                                c41819a.f151760l |= featureArr[i11].mask;
                                i11++;
                            }
                            break;
                        }
                        break;
                    case 1752415457:
                        if (name.equals("ignores")) {
                            String[] strArr2 = (String[]) objInvoke;
                            if (strArr2.length > 0) {
                                c41819a.f151764p = strArr2;
                                break;
                            }
                        }
                        break;
                    case 1970571962:
                        if (name.equals("seeAlso")) {
                            Class<?>[] clsArr = (Class[]) objInvoke;
                            if (clsArr.length != 0) {
                                c41819a.f151754f = clsArr;
                                c41819a.f151755g = new String[clsArr.length];
                                while (i11 < clsArr.length) {
                                    Class<?> cls4 = clsArr[i11];
                                    C41819a c41819a2 = new C41819a();
                                    aVar.mo10759a(c41819a2, cls4);
                                    String simpleName = c41819a2.f151750b;
                                    if (simpleName == null || simpleName.isEmpty()) {
                                        simpleName = cls4.getSimpleName();
                                    }
                                    c41819a.f151755g[i11] = simpleName;
                                    i11++;
                                }
                                c41819a.f151760l |= JSONReader.Feature.SupportAutoType.mask;
                                break;
                            }
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: l */
        public static /* synthetic */ void m10746l(a aVar, String str, C41821c c41821c, Class cls, String str2, String str3, Field field) throws NoSuchFieldException, SecurityException {
            aVar.getClass();
            if (field.getName().equals(str)) {
                int modifiers = field.getModifiers();
                if (!Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                    aVar.mo10762d(c41821c, cls, field);
                }
                c41821c.f151798e |= 4503599627370496L;
                return;
            }
            if (str2 != null && field.getName().equals(str2)) {
                int modifiers2 = field.getModifiers();
                if (!Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2)) {
                    aVar.mo10762d(c41821c, cls, field);
                }
                c41821c.f151798e |= 4503599627370496L;
                return;
            }
            if (str3 != null && field.getName().equals(str3)) {
                int modifiers3 = field.getModifiers();
                if (!Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3)) {
                    aVar.mo10762d(c41821c, cls, field);
                }
                c41821c.f151798e |= 4503599627370496L;
            }
        }

        /* renamed from: p */
        public static /* synthetic */ void m10750p(Annotation annotation, C41819a c41819a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == -993141291 && name.equals("property")) {
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        c41819a.f151749a = str;
                        c41819a.f151760l |= JSONReader.Feature.SupportAutoType.mask;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: r */
        public static /* synthetic */ void m10752r(a aVar, Annotation annotation, C41819a c41819a, Method method) {
            aVar.getClass();
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    Object[] objArr = (Object[]) objInvoke;
                    if (objArr.length != 0) {
                        c41819a.f151754f = new Class[objArr.length];
                        c41819a.f151755g = new String[objArr.length];
                        for (int i11 = 0; i11 < objArr.length; i11++) {
                            aVar.m10755B(c41819a, i11, (Annotation) objArr[i11]);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: s */
        public static /* synthetic */ void m10753s(Annotation annotation, C41821c c41821c, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        c41821c.f151800g = strArr;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: A */
        public final void m10754A(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.a5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10752r(this.f7976a, annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: B */
        public final void m10755B(final C41819a c41819a, final int i11, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.b5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10741g(annotation, c41819a, i11, (Method) obj);
                }
            });
        }

        /* renamed from: C */
        public final void m10756C(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.o4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10750p(annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: D */
        public final void m10757D(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.y4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10740f(annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: E */
        public final void m10758E(C41821c c41821c, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.z4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10743i(annotation, (Method) obj);
                }
            });
        }

        /* renamed from: u */
        public void m10765u(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.t4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10745k(this.f8619a, annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: x */
        public final void m10768x(final C41821c c41821c, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.p4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10747m(annotation, c41821c, (Method) obj);
                }
            });
        }

        /* renamed from: y */
        public final void m10769y(final C41821c c41821c, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.r4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10753s(annotation, c41821c, (Method) obj);
                }
            });
        }

        /* renamed from: z */
        public final void m10770z(final C41821c c41821c, final Annotation annotation) throws SecurityException {
            if (!C3885l.m10617u()) {
                return;
            }
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.q4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3943c5.a.m10744j(annotation, c41821c, (Method) obj);
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:121:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x078b  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p642i1.InterfaceC33756e
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC4144u3 mo9746c(ObjectReaderProvider objectReaderProvider, Type type) throws SecurityException {
        String str;
        Type type2;
        Type type3;
        Class cls;
        Object obj;
        Class<?> cls2;
        Class<?> cls3;
        Class cls4;
        Class<?> cls5;
        Class<?> cls6;
        Class cls7;
        char c11;
        if (type == String.class || type == CharSequence.class) {
            return C4128s9.f8580c;
        }
        if (type == Character.TYPE || type == Character.class) {
            return C3968e6.f8077c;
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            return C3920a6.f7979c;
        }
        if (type == Byte.TYPE || type == Byte.class) {
            return C3932b6.f7995c;
        }
        if (type == Short.TYPE || type == Short.class) {
            return C4117r9.f8536c;
        }
        Class<?> cls8 = Integer.TYPE;
        if (type == cls8 || type == Integer.class) {
            return C4060m7.f8379c;
        }
        if (type == Long.TYPE || type == Long.class) {
            return C4005h7.f8143c;
        }
        if (type == Float.TYPE || type == Float.class) {
            return C4125s6.f8578c;
        }
        if (type == Double.TYPE || type == Double.class) {
            return C4059m6.f8378c;
        }
        if (type == BigInteger.class) {
            return C4179x5.f8669c;
        }
        if (type == BigDecimal.class) {
            return C4168w5.f8662d;
        }
        if (type == Number.class) {
            return C3995g9.f8132c;
        }
        if (type == BitSet.class) {
            return C4190y5.f8676c;
        }
        if (type == C4088p2.m10956a()) {
            return C4084o9.f8418c;
        }
        if (type == C4110r2.m10967a()) {
            return C4106q9.f8500c;
        }
        if (type == C4132t2.m10971a()) {
            return C4062m9.f8380c;
        }
        if (type == C4019j.m10860a()) {
            return C4040k9.f8352h;
        }
        if (type == UUID.class) {
            return C4139t9.f8624c;
        }
        if (type == URI.class) {
            return new C4202z6(URI.class, new Function() { // from class: com.alibaba.fastjson2.reader.y3
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return URI.create((String) obj2);
                }
            });
        }
        if (type == Charset.class) {
            return new C4202z6(Charset.class, new Function() { // from class: com.alibaba.fastjson2.reader.z3
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Charset.forName((String) obj2);
                }
            });
        }
        if (type == File.class) {
            return new C4202z6(File.class, new Function() { // from class: com.alibaba.fastjson2.reader.a4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return C3943c5.m10722j((String) obj2);
                }
            });
        }
        if (type == URL.class) {
            return new C4202z6(URL.class, new Function() { // from class: com.alibaba.fastjson2.reader.b4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return C3943c5.m10718f((String) obj2);
                }
            });
        }
        if (type == Pattern.class) {
            return new C4202z6(Pattern.class, new Function() { // from class: com.alibaba.fastjson2.reader.c4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Pattern.compile((String) obj2);
                }
            });
        }
        if (type == Class.class) {
            return C3980f6.f8103c;
        }
        if (type == Method.class) {
            return new C3983f9();
        }
        if (type == Field.class) {
            return new C4114r6();
        }
        if (type == Type.class) {
            return C3980f6.f8103c;
        }
        String typeName = type.getTypeName();
        typeName.getClass();
        switch (typeName) {
            case "org.springframework.security.authentication.UsernamePasswordAuthenticationToken":
                str = "org.springframework.security.jackson2.UsernamePasswordAuthenticationTokenMixin";
                break;
            case "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet":
            case "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList":
                return null;
            case "org.springframework.security.web.csrf.DefaultCsrfToken":
                str = "org.springframework.security.web.jackson2.DefaultCsrfTokenMixin";
                break;
            case "org.springframework.security.core.authority.AnonymousAuthenticationToken":
                str = "org.springframework.security.jackson2.RememberMeAuthenticationTokenMixin";
                break;
            case "org.springframework.security.web.savedrequest.SavedCookie":
                str = "org.springframework.security.web.jackson2.SavedCookieMixin";
                break;
            case "org.springframework.security.web.authentication.WebAuthenticationDetails":
                str = "org.springframework.security.web.jackson2.WebAuthenticationDetailsMixin";
                break;
            case "org.springframework.util.LinkedMultiValueMap":
                return C3935b9.m10702o(type, (Class) type, 0L);
            case "org.springframework.security.core.authority.RememberMeAuthenticationToken":
                str = "org.springframework.security.jackson2.AnonymousAuthenticationTokenMixin";
                break;
            case "org.springframework.security.authentication.BadCredentialsException":
                str = "org.springframework.security.jackson2.BadCredentialsExceptionMixin";
                break;
            case "org.springframework.security.core.userdetails.User":
                str = "org.springframework.security.jackson2.UserMixin";
                break;
            case "org.springframework.security.core.authority.SimpleGrantedAuthority":
                str = "org.springframework.security.jackson2.SimpleGrantedAuthorityMixin";
                break;
            default:
                str = null;
                break;
        }
        if (str != null && objectReaderProvider.f7965e.get(type) == null) {
            Class clsM11198n = C4271s0.m11198n(str);
            if (clsM11198n == null && str.equals("org.springframework.security.jackson2.SimpleGrantedAuthorityMixin")) {
                clsM11198n = C4271s0.m11198n("com.alibaba.fastjson2.internal.mixin.spring.SimpleGrantedAuthorityMixin");
            }
            if (clsM11198n != null) {
                objectReaderProvider.f7965e.putIfAbsent((Class) type, clsM11198n);
            }
        }
        if (type == Map.class || type == AbstractMap.class) {
            return C3935b9.m10702o(null, (Class) type, 0L);
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return m10716B((Class) type, ConcurrentHashMap.class, null, Object.class);
        }
        if (type == ConcurrentNavigableMap.class || type == ConcurrentSkipListMap.class) {
            return m10716B((Class) type, ConcurrentSkipListMap.class, null, Object.class);
        }
        if (type == SortedMap.class || type == NavigableMap.class || type == TreeMap.class) {
            return m10716B((Class) type, TreeMap.class, null, Object.class);
        }
        if (type == Calendar.class || "javax.xml.datatype.XMLGregorianCalendar".equals(typeName)) {
            return C3944c6.f8030o;
        }
        if (type == Date.class) {
            return C4048l6.f8366o;
        }
        if (type == C0029f.m108a()) {
            return C4094p8.f8450o;
        }
        if (type == C0027e.m107a()) {
            return C4116r8.f8535o;
        }
        if (type == C0031g.m117a()) {
            return C4105q8.f8499o;
        }
        if (type == C4008i.m10858a()) {
            return C4161v9.f8656o;
        }
        if (type == C3842a0.m10395a()) {
            return C3945c7.f8031o;
        }
        if (type == Locale.class) {
            return C4127s8.f8579c;
        }
        if (type == Currency.class) {
            return C3992g6.f8127c;
        }
        if (type == C4166w3.m10984a()) {
            return new C4202z6(C4166w3.m10984a(), new Function() { // from class: com.alibaba.fastjson2.reader.l4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return ZoneId.of((String) obj2);
                }
            });
        }
        if (type == TimeZone.class) {
            return new C4202z6(TimeZone.class, new Function() { // from class: com.alibaba.fastjson2.reader.m4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return TimeZone.getTimeZone((String) obj2);
                }
            });
        }
        if (type == char[].class) {
            return C3956d6.f8063c;
        }
        if (type == float[].class) {
            return C4147u6.f8631c;
        }
        if (type == double[].class) {
            return C4081o6.f8414c;
        }
        if (type == boolean[].class) {
            return C4201z5.f8685c;
        }
        if (type == byte[].class) {
            return C4049l7.f8367d;
        }
        if (type == short[].class) {
            return C3969e7.f8078c;
        }
        if (type == int[].class) {
            return C3993g7.f8130c;
        }
        if (type == long[].class) {
            return C4027j7.f8245c;
        }
        if (type == Byte[].class) {
            return C4038k7.f8347d;
        }
        if (type == Short[].class) {
            return C3957d7.f8065c;
        }
        if (type == Integer[].class) {
            return C3981f7.f8105c;
        }
        if (type == Long[].class) {
            return C4016i7.f8195c;
        }
        if (type == Float[].class) {
            return C4136t6.f8623c;
        }
        if (type == Double[].class) {
            return C4070n6.f8394c;
        }
        if (type == Number[].class) {
            return C4007h9.f8144c;
        }
        if (type == AtomicInteger.class) {
            return C4113r5.f8532c;
        }
        if (type == AtomicLong.class) {
            return C4135t5.f8622c;
        }
        if (type == AtomicIntegerArray.class) {
            return C4124s5.f8577c;
        }
        if (type == AtomicLongArray.class) {
            return C4146u5.f8630c;
        }
        if (type == AtomicReference.class) {
            return C4157v5.f8654d;
        }
        if (type == Object[].class) {
            return C3977f3.f8091c;
        }
        if (type == StringBuffer.class || type == StringBuilder.class) {
            try {
                Class cls9 = (Class) type;
                return new C4150u9(cls9, String.class, String.class, 0L, null, null, null, cls9.getConstructor(String.class), null, null);
            } catch (NoSuchMethodException e11) {
                throw new RuntimeException(e11);
            }
        }
        if (type == Iterable.class || type == Collection.class || type == List.class || type == AbstractCollection.class || type == AbstractList.class || type == ArrayList.class) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == Queue.class || type == Deque.class || type == AbstractSequentialList.class || type == LinkedList.class) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == Set.class || type == AbstractSet.class || type == EnumSet.class) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == NavigableSet.class || type == SortedSet.class) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == ConcurrentLinkedDeque.class || type == ConcurrentLinkedQueue.class || type == ConcurrentSkipListSet.class || type == LinkedHashSet.class || type == HashSet.class || type == TreeSet.class || type == CopyOnWriteArrayList.class) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == C4028j8.f8247m || type == C4028j8.f8248n || type == C4028j8.f8249o || type == C4028j8.f8250p || type == C4028j8.f8251q || type == C4028j8.f8252r || type == C4028j8.f8253s || type == C4028j8.f8254t || type == C4028j8.f8255u || type == C4028j8.f8256v) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == C4271s0.f8935d) {
            return C4028j8.m10871G(type, null, 0L);
        }
        if (type == Object.class || type == Cloneable.class || type == Closeable.class || type == Serializable.class || type == Comparable.class) {
            return C4018i9.f8196c;
        }
        if (type == Map.Entry.class) {
            return new C3947c9(null, null);
        }
        if (type instanceof Class) {
            Class<?> cls10 = (Class) type;
            if (Map.class.isAssignableFrom(cls10)) {
                return C3935b9.m10702o(null, cls10, 0L);
            }
            cls = ConcurrentSkipListMap.class;
            if (List.class.isAssignableFrom(cls10)) {
                return C4028j8.m10871G(cls10, null, 0L);
            }
            if (cls10.isArray()) {
                return new C3989g3(cls10);
            }
            C4058m5 c4058m5M10671l = C3885l.m10613q().m10671l();
            if (cls10 == StackTraceElement.class) {
                try {
                    obj = "org.springframework.util.LinkedMultiValueMap";
                    type3 = Object.class;
                    type2 = AbstractCollection.class;
                } catch (Throwable unused) {
                    type2 = AbstractCollection.class;
                    obj = "org.springframework.util.LinkedMultiValueMap";
                    type3 = Object.class;
                }
                try {
                    return c4058m5M10671l.m10925Q(cls10.getConstructor(String.class, String.class, String.class, cls8), PushClientConstants.TAG_CLASS_NAME, "methodName", "fileName", "lineNumber");
                } catch (Throwable unused2) {
                    if (cls10.isInterface()) {
                    }
                    if (type instanceof ParameterizedType) {
                    }
                }
            } else {
                type2 = AbstractCollection.class;
                obj = "org.springframework.util.LinkedMultiValueMap";
                type3 = Object.class;
            }
            if (cls10.isInterface()) {
                C41819a c41819a = new C41819a();
                this.f8028b.mo10759a(c41819a, cls10);
                Class[] clsArr = c41819a.f151754f;
                if (clsArr != null && clsArr.length == 0) {
                    return new C4183x9(type);
                }
            }
        } else {
            type2 = AbstractCollection.class;
            type3 = Object.class;
            cls = ConcurrentSkipListMap.class;
            obj = "org.springframework.util.LinkedMultiValueMap";
        }
        if (type instanceof ParameterizedType) {
            char c12 = 2;
            if (type instanceof GenericArrayType) {
                return new C3921a7((GenericArrayType) type);
            }
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                if (upperBounds.length == 1) {
                    return mo9746c(objectReaderProvider, upperBounds[0]);
                }
            }
            if (type == ParameterizedType.class) {
                return C3972ea.m10805w(C4251i0.class);
            }
            switch (typeName.hashCode()) {
                case -2050985813:
                    if (!typeName.equals("java.lang.RuntimeException")) {
                        c12 = 65535;
                        break;
                    } else {
                        c12 = 0;
                        break;
                    }
                case -2010664371:
                    if (typeName.equals("java.io.IOException")) {
                        c12 = 1;
                        break;
                    }
                    break;
                case -1976644094:
                    if (!typeName.equals("javax.money.NumberValue")) {
                    }
                    break;
                case -1922416486:
                    if (typeName.equals("org.joda.time.LocalDate")) {
                        c12 = 3;
                        break;
                    }
                    break;
                case -1492703689:
                    if (typeName.equals("java.io.UncheckedIOException")) {
                        c12 = 4;
                        break;
                    }
                    break;
                case -1264798181:
                    if (typeName.equals("javax.money.CurrencyUnit")) {
                        c12 = 5;
                        break;
                    }
                    break;
                case -720123389:
                    if (typeName.equals("java.net.InetAddress")) {
                        c12 = 6;
                        break;
                    }
                    break;
                case -137241147:
                    if (typeName.equals("org.apache.commons.lang3.tuple.Pair")) {
                        c12 = 7;
                        break;
                    }
                    break;
                case -715518:
                    if (typeName.equals("org.joda.time.Instant")) {
                        c12 = '\b';
                        break;
                    }
                    break;
                case 72706427:
                    if (typeName.equals("java.lang.Exception")) {
                        c12 = '\t';
                        break;
                    }
                    break;
                case 75599616:
                    if (typeName.equals("java.lang.IllegalStateException")) {
                        c12 = '\n';
                        break;
                    }
                    break;
                case 924843249:
                    if (typeName.equals("org.apache.commons.lang3.tuple.ImmutablePair")) {
                        c12 = 11;
                        break;
                    }
                    break;
                case 1087757882:
                    if (typeName.equals("java.sql.Date")) {
                        c12 = '\f';
                        break;
                    }
                    break;
                case 1088242009:
                    if (typeName.equals("java.sql.Time")) {
                        c12 = '\r';
                        break;
                    }
                    break;
                case 1247089131:
                    if (typeName.equals("javax.money.MonetaryAmount")) {
                        c12 = 14;
                        break;
                    }
                    break;
                case 1252880906:
                    if (typeName.equals("java.sql.Timestamp")) {
                        c12 = 15;
                        break;
                    }
                    break;
                case 1458317959:
                    if (typeName.equals("org.joda.time.LocalDateTime")) {
                        c12 = 16;
                        break;
                    }
                    break;
                case 1539653772:
                    if (typeName.equals("java.text.SimpleDateFormat")) {
                        c12 = 17;
                        break;
                    }
                    break;
                case 1585284048:
                    if (typeName.equals("java.net.InetSocketAddress")) {
                        c12 = 18;
                        break;
                    }
                    break;
                case 1630335596:
                    if (typeName.equals("java.lang.Throwable")) {
                        c12 = 19;
                        break;
                    }
                    break;
                case 1683410586:
                    if (typeName.equals("javax.money.Money")) {
                        c12 = 20;
                        break;
                    }
                    break;
                case 2080325655:
                    if (typeName.equals("org.joda.time.Chronology")) {
                        c12 = 21;
                        break;
                    }
                    break;
            }
            switch (c12) {
                case 0:
                case 1:
                case 4:
                case '\t':
                case '\n':
                case 19:
                    if (C4237b0.f8814h) {
                        return null;
                    }
                    return new C4102q5((Class) type);
                case 2:
                    return C37842a.m155671e();
                case 3:
                    return C4249h0.m11153e((Class) type);
                case 5:
                    return C37842a.m155667a();
                case 6:
                    return C4150u9.m10976h((Class) type, String.class, new Function() { // from class: com.alibaba.fastjson2.reader.n4
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return C3943c5.m10720h((String) obj2);
                        }
                    });
                case 7:
                case 11:
                    Type type4 = type3;
                    return new InterfaceC4240d.a((Class) type, type4, type4);
                case '\b':
                    return C4249h0.m11152d((Class) type);
                case '\f':
                    return C4241d0.m11135b((Class) type, null, null);
                case '\r':
                    return C4241d0.m11136c((Class) type, null, null);
                case 14:
                case 20:
                    return C37842a.m155669c();
                case 15:
                    return C4241d0.m11138e((Class) type, null, null);
                case 16:
                    return C4249h0.m11154f((Class) type);
                case 17:
                    return C4150u9.m10976h((Class) type, String.class, new Function() { // from class: com.alibaba.fastjson2.reader.x3
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return new SimpleDateFormat((String) obj2);
                        }
                    });
                case 18:
                    return new C4194y9((Class) type);
                case 21:
                    return C4249h0.m11149a((Class) type);
                default:
                    return null;
            }
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length == 2) {
            Type type5 = actualTypeArguments[0];
            Type type6 = actualTypeArguments[1];
            if (rawType == Map.class || rawType == AbstractMap.class || rawType == HashMap.class) {
                return m10716B((Class) rawType, HashMap.class, type5, type6);
            }
            if (rawType == ConcurrentMap.class || rawType == ConcurrentHashMap.class) {
                return m10716B((Class) rawType, ConcurrentHashMap.class, type5, type6);
            }
            Class cls11 = cls;
            if (rawType == ConcurrentNavigableMap.class || rawType == cls11) {
                return m10716B((Class) rawType, cls11, type5, type6);
            }
            if (rawType == LinkedHashMap.class || rawType == TreeMap.class) {
                Class cls12 = (Class) rawType;
                return m10716B(cls12, cls12, type5, type6);
            }
            if (rawType == Map.Entry.class) {
                return new C3947c9(type5, type6);
            }
            String typeName2 = rawType.getTypeName();
            typeName2.getClass();
            switch (typeName2.hashCode()) {
                case -1693810977:
                    if (!typeName2.equals("com.google.common.collect.SingletonImmutableBiMap")) {
                        c11 = 65535;
                        break;
                    } else {
                        c11 = 0;
                        break;
                    }
                case -166181530:
                    if (typeName2.equals(obj)) {
                        c11 = 1;
                        break;
                    }
                    break;
                case -137241147:
                    if (typeName2.equals("org.apache.commons.lang3.tuple.Pair")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case 905744473:
                    if (typeName2.equals("com.google.common.collect.ImmutableMap")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case 924843249:
                    if (typeName2.equals("org.apache.commons.lang3.tuple.ImmutablePair")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case 2035427703:
                    if (typeName2.equals("com.google.common.collect.RegularImmutableMap")) {
                        c11 = 5;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    return new C3971e9((Class) rawType, HashMap.class, type5, type6, 0L, C4280y.m11254f());
                case 1:
                    return C3935b9.m10702o(type, (Class) rawType, 0L);
                case 2:
                case 4:
                    return new InterfaceC4240d.a((Class) rawType, type5, type6);
                case 3:
                case 5:
                    return new C3971e9((Class) rawType, HashMap.class, type5, type6, 0L, C4280y.m11252d());
            }
        }
        if (actualTypeArguments.length != 1) {
            return null;
        }
        Type type7 = actualTypeArguments[0];
        Class<?> clsM11195k = C4271s0.m11195k(type7);
        if (rawType == Iterable.class || rawType == Collection.class || rawType == List.class || rawType == type2 || rawType == AbstractList.class) {
            cls2 = Long.class;
            cls3 = String.class;
            cls4 = ArrayList.class;
        } else {
            cls4 = ArrayList.class;
            if (rawType != cls4) {
                if (rawType == Queue.class || rawType == Deque.class || rawType == AbstractSequentialList.class) {
                    cls5 = Long.class;
                    cls6 = String.class;
                    cls7 = LinkedList.class;
                } else {
                    cls7 = LinkedList.class;
                    if (rawType != cls7) {
                        if (rawType == Set.class || rawType == AbstractSet.class || rawType == EnumSet.class) {
                            return clsM11195k == String.class ? new C4083o8((Class) rawType, HashSet.class) : clsM11195k == Long.class ? new C4039k8((Class) rawType, HashSet.class) : C4028j8.m10871G(type, null, 0L);
                        }
                        if (rawType == NavigableSet.class || rawType == SortedSet.class) {
                            return type7 == String.class ? new C4083o8((Class) rawType, TreeSet.class) : clsM11195k == Long.class ? new C4039k8((Class) rawType, TreeSet.class) : C4028j8.m10871G(type, null, 0L);
                        }
                        if (rawType == ConcurrentLinkedDeque.class || rawType == ConcurrentLinkedQueue.class || rawType == ConcurrentSkipListSet.class || rawType == LinkedHashSet.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == CopyOnWriteArrayList.class) {
                            if (type7 == String.class) {
                                Class cls13 = (Class) rawType;
                                return new C4083o8(cls13, cls13);
                            }
                            if (clsM11195k != Long.class) {
                                return C4028j8.m10871G(type, null, 0L);
                            }
                            Class cls14 = (Class) rawType;
                            return new C4039k8(cls14, cls14);
                        }
                        String typeName3 = rawType.getTypeName();
                        typeName3.getClass();
                        if (typeName3.equals("com.google.common.collect.ImmutableList")) {
                            return C4028j8.m10871G(type, null, 0L);
                        }
                        if (typeName3.equals("com.google.common.collect.ImmutableSet")) {
                            return C4028j8.m10871G(type, null, 0L);
                        }
                        if (rawType == C4019j.m10860a()) {
                            return C4040k9.m10898c(type, null, null);
                        }
                        if (rawType == AtomicReference.class) {
                            return new C4157v5(type7);
                        }
                        if (type7 instanceof WildcardType) {
                            return mo9746c(objectReaderProvider, rawType);
                        }
                        return null;
                    }
                    cls5 = Long.class;
                    cls6 = String.class;
                }
                return clsM11195k == cls6 ? new C4083o8((Class) rawType, cls7) : clsM11195k == cls5 ? new C4039k8((Class) rawType, cls7) : C4028j8.m10871G(type, null, 0L);
            }
            cls2 = Long.class;
            cls3 = String.class;
        }
        return clsM11195k == cls3 ? new C4083o8((Class) rawType, cls4) : clsM11195k == cls2 ? new C4039k8((Class) rawType, cls4) : C4028j8.m10871G(type, null, 0L);
    }

    /* renamed from: B */
    public static InterfaceC4144u3 m10716B(Class cls, Class cls2, Type type, Type type2) {
        return ((type == null || type == String.class) && type2 == String.class) ? new C3959d9(cls, cls2, 0L) : new C3971e9(cls, cls2, type, type2, 0L, null);
    }

    /* renamed from: f */
    public static /* synthetic */ URL m10718f(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e11) {
            throw new JSONException("read URL error", e11);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ File m10722j(String str) {
        return new File(str);
    }

    /* renamed from: m */
    public static /* synthetic */ Object m10725m(Object obj) {
        if (obj == null || "null".equals(obj) || obj.equals(0L)) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(((Long) obj).longValue()), ZoneId.systemDefault());
    }

    /* renamed from: n */
    public static /* synthetic */ Object m10726n(Object obj) {
        if (obj == null || "null".equals(obj) || "".equals(obj)) {
            return null;
        }
        return UUID.fromString((String) obj);
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: a */
    public ObjectReaderProvider mo9744a() {
        return this.f8027a;
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: d */
    public void mo9747d(ObjectReaderProvider objectReaderProvider) {
        Class cls;
        Class<Boolean> cls2;
        Class cls3;
        Class cls4;
        Class<BigInteger> cls5;
        Class cls6;
        Class<BigDecimal> cls7;
        Class cls8;
        Class<Integer> cls9;
        Class cls10;
        Class<Long> cls11;
        Class cls12;
        Class<Short> cls13;
        Class cls14;
        Class cls15;
        Double dValueOf = Double.valueOf(0.0d);
        Function function = new Function() { // from class: com.alibaba.fastjson2.reader.h4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3943c5.m10723k(obj);
            }
        };
        Class cls16 = Character.TYPE;
        objectReaderProvider.m10685z(Character.class, cls16, function);
        Class<Boolean> cls17 = Boolean.class;
        Class<Short> cls18 = Short.class;
        Class<Integer> cls19 = Integer.class;
        Class<Long> cls20 = Long.class;
        Class<BigInteger> cls21 = BigInteger.class;
        Class<BigDecimal> cls22 = BigDecimal.class;
        Type[] typeArr = {cls17, Byte.class, cls18, cls19, cls20, Number.class, Float.class, Double.class, cls21, cls22, AtomicInteger.class, AtomicLong.class};
        Function c3053d = new C3053d(null);
        for (int i11 = 0; i11 < 12; i11++) {
            objectReaderProvider.m10685z(typeArr[i11], cls17, c3053d);
        }
        Function c3053d2 = new C3053d(Boolean.FALSE);
        int i12 = 0;
        while (true) {
            cls = Boolean.TYPE;
            cls2 = cls17;
            if (i12 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i12], cls, c3053d2);
            i12++;
            cls17 = cls2;
        }
        Function c3061l = new C3061l();
        int i13 = 0;
        while (true) {
            cls3 = cls;
            if (i13 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i13], String.class, c3061l);
            i13++;
            cls = cls3;
        }
        Function c3051b = new C3051b();
        for (int i14 = 0; i14 < 12; i14++) {
            objectReaderProvider.m10685z(typeArr[i14], cls22, c3051b);
        }
        Function c3052c = new C3052c();
        for (int i15 = 0; i15 < 12; i15++) {
            objectReaderProvider.m10685z(typeArr[i15], cls21, c3052c);
        }
        Function c3054e = new C3054e(null);
        for (int i16 = 0; i16 < 12; i16++) {
            objectReaderProvider.m10685z(typeArr[i16], Byte.class, c3054e);
        }
        Function c3054e2 = new C3054e((byte) 0);
        int i17 = 0;
        while (true) {
            cls4 = Byte.TYPE;
            cls5 = cls21;
            if (i17 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i17], cls4, c3054e2);
            i17++;
            cls21 = cls5;
        }
        Function c3060k = new C3060k(null);
        for (int i18 = 0; i18 < 12; i18++) {
            objectReaderProvider.m10685z(typeArr[i18], cls18, c3060k);
        }
        Function c3060k2 = new C3060k((short) 0);
        int i19 = 0;
        while (true) {
            cls6 = Short.TYPE;
            cls7 = cls22;
            if (i19 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i19], cls6, c3060k2);
            i19++;
            cls22 = cls7;
        }
        Function c3057h = new C3057h(null);
        for (int i21 = 0; i21 < 12; i21++) {
            objectReaderProvider.m10685z(typeArr[i21], cls19, c3057h);
        }
        Function c3057h2 = new C3057h(0);
        int i22 = 0;
        while (true) {
            cls8 = Integer.TYPE;
            cls9 = cls19;
            if (i22 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i22], cls8, c3057h2);
            i22++;
            cls19 = cls9;
        }
        Function c3058i = new C3058i(null);
        for (int i23 = 0; i23 < 12; i23++) {
            objectReaderProvider.m10685z(typeArr[i23], cls20, c3058i);
        }
        Function c3058i2 = new C3058i(0L);
        int i24 = 0;
        while (true) {
            cls10 = Long.TYPE;
            cls11 = cls20;
            if (i24 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i24], cls10, c3058i2);
            i24++;
            cls20 = cls11;
        }
        Function c3056g = new C3056g(null);
        for (int i25 = 0; i25 < 12; i25++) {
            objectReaderProvider.m10685z(typeArr[i25], Float.class, c3056g);
        }
        Function c3056g2 = new C3056g(Float.valueOf(0.0f));
        int i26 = 0;
        while (true) {
            cls12 = Float.TYPE;
            cls13 = cls18;
            if (i26 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i26], cls12, c3056g2);
            i26++;
            cls18 = cls13;
        }
        Function c3055f = new C3055f(null);
        for (int i27 = 0; i27 < 12; i27++) {
            objectReaderProvider.m10685z(typeArr[i27], Double.class, c3055f);
        }
        Class cls23 = Double.class;
        Function c3055f2 = new C3055f(dValueOf);
        int i28 = 0;
        while (true) {
            cls14 = Double.TYPE;
            cls15 = cls23;
            if (i28 >= 12) {
                break;
            }
            objectReaderProvider.m10685z(typeArr[i28], cls14, c3055f2);
            i28++;
            cls23 = cls15;
        }
        Function c3059j = new C3059j(dValueOf);
        for (int i29 = 0; i29 < 12; i29++) {
            objectReaderProvider.m10685z(typeArr[i29], Number.class, c3059j);
        }
        objectReaderProvider.m10685z(String.class, cls16, new C3050a(cls16, '0'));
        objectReaderProvider.m10685z(String.class, cls3, new C3050a(cls3, Boolean.FALSE));
        objectReaderProvider.m10685z(String.class, cls12, new C3050a(cls12, Float.valueOf(0.0f)));
        objectReaderProvider.m10685z(String.class, cls14, new C3050a(cls14, dValueOf));
        objectReaderProvider.m10685z(String.class, cls4, new C3050a(cls4, (byte) 0));
        objectReaderProvider.m10685z(String.class, cls6, new C3050a(cls6, (short) 0));
        objectReaderProvider.m10685z(String.class, cls8, new C3050a(cls8, 0));
        objectReaderProvider.m10685z(String.class, cls10, new C3050a(cls10, 0L));
        objectReaderProvider.m10685z(String.class, Character.class, new C3050a(Character.class, null));
        objectReaderProvider.m10685z(String.class, cls2, new C3050a(cls2, null));
        objectReaderProvider.m10685z(String.class, cls15, new C3050a(cls15, null));
        objectReaderProvider.m10685z(String.class, Float.class, new C3050a(Float.class, null));
        objectReaderProvider.m10685z(String.class, Byte.class, new C3050a(Byte.class, null));
        objectReaderProvider.m10685z(String.class, cls13, new C3050a(cls13, null));
        objectReaderProvider.m10685z(String.class, cls9, new C3050a(cls9, null));
        objectReaderProvider.m10685z(String.class, cls11, new C3050a(cls11, null));
        objectReaderProvider.m10685z(String.class, cls7, new C3050a(cls7, null));
        objectReaderProvider.m10685z(String.class, cls5, new C3050a(cls5, null));
        objectReaderProvider.m10685z(String.class, Number.class, new C3050a(cls7, null));
        objectReaderProvider.m10685z(String.class, Collection.class, new C3050a(Collection.class, null));
        objectReaderProvider.m10685z(String.class, List.class, new C3050a(List.class, null));
        objectReaderProvider.m10685z(String.class, JSONArray.class, new C3050a(JSONArray.class, null));
        objectReaderProvider.m10685z(cls2, cls3, new Function() { // from class: com.alibaba.fastjson2.reader.i4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3943c5.m10732t(obj);
            }
        });
        objectReaderProvider.m10685z(cls11, C0031g.m117a(), new Function() { // from class: com.alibaba.fastjson2.reader.j4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3943c5.m10725m(obj);
            }
        });
        objectReaderProvider.m10685z(String.class, UUID.class, new Function() { // from class: com.alibaba.fastjson2.reader.k4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3943c5.m10726n(obj);
            }
        });
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public a mo9745b() {
        return this.f8028b;
    }

    /* renamed from: y */
    public final void m10738y(final C41819a c41819a, final Class<?> cls, final Annotation annotation, Class<? extends Annotation> cls2) throws SecurityException {
        BeanUtils.m11078f(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.e4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C3943c5.m10719g(annotation, c41819a, cls, (Method) obj);
            }
        });
    }

    public C3943c5(ObjectReaderProvider objectReaderProvider) {
        this.f8027a = objectReaderProvider;
    }

    /* renamed from: g */
    public static /* synthetic */ void m10719g(Annotation annotation, C41819a c41819a, Class cls, Method method) {
        try {
            String name = method.getName();
            int iHashCode = name.hashCode();
            if (iHashCode != 2068281583) {
                if (iHashCode == 2092901112 && name.equals("withPrefix")) {
                    String str = (String) method.invoke(annotation, null);
                    if (!str.isEmpty()) {
                        c41819a.f151753e = str;
                        return;
                    }
                    return;
                }
                return;
            }
            if (name.equals("buildMethod")) {
                c41819a.f151752d = BeanUtils.m11082h(cls, (String) method.invoke(annotation, null));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    public static /* synthetic */ InetAddress m10720h(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e11) {
            throw new JSONException("create address error", e11);
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m10724l(Annotation annotation, C41819a c41819a, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    c41819a.f151759k = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    public static /* synthetic */ void m10729q(Annotation annotation, C41819a c41819a, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    c41819a.f151759k = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: s */
    public static /* synthetic */ void m10731s(Annotation annotation, C41819a c41819a, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    c41819a.f151759k = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: A */
    public final void m10736A(final C41819a c41819a, Class<?> cls, Method method) throws NoSuchMethodException, SecurityException {
        Annotation[] annotationArrM11113f = C4238c.m11113f(method);
        int length = annotationArrM11113f.length;
        int i11 = 0;
        Method declaredMethod = null;
        InterfaceC41504c interfaceC41504c = null;
        boolean z11 = false;
        while (i11 < length) {
            final Annotation annotation = annotationArrM11113f[i11];
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            InterfaceC41504c interfaceC41504c2 = (InterfaceC41504c) C4238c.m11108a(annotation, InterfaceC41504c.class);
            if (interfaceC41504c2 != annotation) {
                String name = clsAnnotationType.getName();
                if (!name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                    if (name.equals("m0.a")) {
                        BeanUtils.m11078f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.f4
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                C3943c5.m10729q(annotation, c41819a, (Method) obj);
                            }
                        });
                        z11 = true;
                    }
                } else if (C3885l.m10617u()) {
                    BeanUtils.m11078f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.g4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            C3943c5.m10724l(annotation, c41819a, (Method) obj);
                        }
                    });
                    z11 = true;
                }
            }
            i11++;
            interfaceC41504c = interfaceC41504c2;
        }
        if (interfaceC41504c != null) {
            String[] strArrParameterNames = interfaceC41504c.parameterNames();
            if (strArrParameterNames.length != 0) {
                c41819a.f151759k = strArrParameterNames;
            }
            z11 = true;
        }
        if (z11) {
            try {
                declaredMethod = cls.getDeclaredMethod(method.getName(), method.getParameterTypes());
            } catch (NoSuchMethodException unused) {
            }
            if (declaredMethod != null) {
                c41819a.f151758j = declaredMethod;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10739z(final C41819a c41819a, Class<?> cls, Constructor constructor) throws NoSuchMethodException, SecurityException {
        Constructor<?> declaredConstructor;
        String name;
        boolean z11 = false;
        for (final Annotation annotation : C4238c.m11113f(constructor)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            InterfaceC41504c interfaceC41504c = (InterfaceC41504c) C4238c.m11108a(annotation, InterfaceC41504c.class);
            if (interfaceC41504c != null) {
                String[] strArrParameterNames = interfaceC41504c.parameterNames();
                if (strArrParameterNames.length != 0) {
                    c41819a.f151759k = strArrParameterNames;
                }
                if (interfaceC41504c != annotation) {
                    z11 = true;
                    name = clsAnnotationType.getName();
                    if (name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                        if (name.equals("m0.a")) {
                            BeanUtils.m11078f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.d4
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    C3943c5.m10731s(annotation, c41819a, (Method) obj);
                                }
                            });
                        }
                    } else if (C3885l.m10617u()) {
                    }
                }
                z11 = true;
            } else {
                name = clsAnnotationType.getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                }
            }
        }
        if (z11) {
            try {
                declaredConstructor = cls.getDeclaredConstructor(constructor.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                c41819a.f151756h = declaredConstructor;
            }
        }
    }

    /* renamed from: k */
    public static /* synthetic */ Object m10723k(Object obj) {
        return obj;
    }

    /* renamed from: t */
    public static /* synthetic */ Object m10732t(Object obj) {
        return obj;
    }
}
