package com.alibaba.fastjson2.reader;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.C3316a0;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.C3417c5;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3712c;
import com.alibaba.fastjson2.util.C3715d0;
import com.alibaba.fastjson2.util.C3723h0;
import com.alibaba.fastjson2.util.C3725i0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3754y;
import com.alibaba.fastjson2.util.InterfaceC3714d;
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
import p025c1.C2643a;
import p025c1.C2644b;
import p025c1.C2645c;
import p025c1.C2646d;
import p025c1.C2647e;
import p025c1.C2648f;
import p025c1.C2649g;
import p025c1.C2650h;
import p025c1.C2651i;
import p025c1.C2652j;
import p025c1.C2653k;
import p025c1.C2654l;
import p233i1.InterfaceC6010c;
import p233i1.InterfaceC6012e;
import p283n1.C6266a;
import p398y0.InterfaceC7795a;
import p398y0.InterfaceC7796b;
import p398y0.InterfaceC7797c;
import p398y0.InterfaceC7798d;
import p398y0.InterfaceC7799e;
import p408z0.C7863a;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3417c5 implements InterfaceC6012e {

    /* renamed from: a */
    public final ObjectReaderProvider f6300a;

    /* renamed from: b */
    public final a f6301b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.reader.c5$a */
    public class a implements InterfaceC6010c {
        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        /* renamed from: t */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m7482t(C7863a c7863a, Annotation[] annotationArr) {
            for (Annotation annotation : annotationArr) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC7799e interfaceC7799e = (InterfaceC7799e) C3712c.m7826a(annotation, InterfaceC7799e.class);
                if (interfaceC7799e != null) {
                    m7483u(c7863a, annotation);
                    if (interfaceC7799e != annotation) {
                        if (clsAnnotationType == InterfaceC7795a.class) {
                            c7863a.f24500l |= C7865c.f24533t;
                            String erVar = ((InterfaceC7795a) annotation).reader();
                            if (!erVar.isEmpty()) {
                                c7863a.f24488C = erVar;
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
        public final void m7485w(C7865c c7865c, Annotation[] annotationArr) {
            for (Annotation annotation : annotationArr) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC7798d interfaceC7798d = (InterfaceC7798d) C3712c.m7826a(annotation, InterfaceC7798d.class);
                if (interfaceC7798d != null) {
                    m7484v(c7865c, interfaceC7798d);
                    if (interfaceC7798d != annotation) {
                        boolean zM7335u = C3359l.m7335u();
                        String name = clsAnnotationType.getName();
                        if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                            if (zM7335u) {
                                BeanUtils.m7780U(c7865c, annotation);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                            if (zM7335u) {
                                m7487y(c7865c, annotation);
                            }
                        } else if (name.equals("com.taobao.api.internal.mapping.ApiField")) {
                            m7476E(c7865c, annotation);
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                            if (zM7335u) {
                                c7865c.f24538e |= C7865c.f24529p;
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                            if (zM7335u) {
                                m7488z(c7865c, annotation);
                            }
                        } else if (name.equals("m0.b")) {
                            m7486x(c7865c, annotation);
                        }
                    }
                }
            }
        }

        public a() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* renamed from: m */
        public static /* synthetic */ void m7465m(Annotation annotation, C7865c c7865c, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int i9 = 0;
                switch (name.hashCode()) {
                    case -1268779017:
                        if (name.equals("format")) {
                            String str = (String) objInvoke;
                            if (!str.isEmpty()) {
                                String strTrim = str.trim();
                                if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                                    strTrim = strTrim.replaceAll(ExifInterface.GPS_DIRECTION_TRUE, "'T'");
                                }
                                c7865c.f24535b = strTrim;
                                break;
                            }
                        }
                        break;
                    case -1206994319:
                        if (name.equals("ordinal")) {
                            Integer num = (Integer) objInvoke;
                            if (num.intValue() != 0) {
                                c7865c.f24537d = num.intValue();
                                break;
                            }
                        }
                        break;
                    case -1073807344:
                        if (name.equals("parseFeatures")) {
                            Enum[] enumArr = (Enum[]) objInvoke;
                            int length = enumArr.length;
                            while (i9 < length) {
                                String strName = enumArr[i9].name();
                                int iHashCode = strName.hashCode();
                                if (iHashCode != -894003883) {
                                    if (iHashCode != -200815016) {
                                        if (iHashCode == 2005790178 && strName.equals("InitStringFieldAsEmpty")) {
                                            c7865c.f24538e |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                                        }
                                    } else if (strName.equals("SupportAutoType")) {
                                        c7865c.f24538e |= JSONReader.Feature.SupportAutoType.mask;
                                    }
                                } else if (strName.equals("SupportArrayToBean")) {
                                    c7865c.f24538e |= JSONReader.Feature.SupportArrayToBean.mask;
                                }
                                i9++;
                            }
                            break;
                        }
                        break;
                    case -659125328:
                        if (name.equals("defaultValue")) {
                            String str2 = (String) objInvoke;
                            if (!str2.isEmpty()) {
                                c7865c.f24545l = str2;
                                break;
                            }
                        }
                        break;
                    case -224599314:
                        if (name.equals("alternateNames")) {
                            String[] strArr = (String[]) objInvoke;
                            if (strArr.length != 0) {
                                if (c7865c.f24540g == null) {
                                    c7865c.f24540g = strArr;
                                    break;
                                } else {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    for (String str3 : strArr) {
                                        linkedHashSet.add(str3);
                                    }
                                    String[] strArr2 = c7865c.f24540g;
                                    int length2 = strArr2.length;
                                    while (i9 < length2) {
                                        linkedHashSet.add(strArr2[i9]);
                                        i9++;
                                    }
                                    c7865c.f24540g = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                                    break;
                                }
                            }
                        }
                        break;
                    case 3373707:
                        if (name.equals("name")) {
                            String str4 = (String) objInvoke;
                            if (!str4.isEmpty()) {
                                c7865c.f24534a = str4;
                                break;
                            }
                        }
                        break;
                    case 102727412:
                        if (name.equals("label")) {
                            String str5 = (String) objInvoke;
                            if (!str5.isEmpty()) {
                                c7865c.f24536c = str5;
                                break;
                            }
                        }
                        break;
                    case 1053501509:
                        if (name.equals("deserializeUsing")) {
                            Class<?> cls = (Class) objInvoke;
                            if (InterfaceC3618u3.class.isAssignableFrom(cls)) {
                                c7865c.f24542i = cls;
                                break;
                            }
                        }
                        break;
                    case 1746983807:
                        if (name.equals("deserialize") && !((Boolean) objInvoke).booleanValue()) {
                            c7865c.f24539f = true;
                            break;
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // p233i1.InterfaceC6010c
        /* renamed from: a */
        public void mo7477a(final C7863a c7863a, final Class<?> cls) throws SecurityException {
            Class cls2 = C3417c5.this.f6300a.f6238e.get(cls);
            if (cls2 == null && cls.getName().equals("org.apache.commons.lang3.tuple.Triple")) {
                C3417c5.this.f6300a.m7398u(cls, InterfaceC3714d.c.class);
                cls2 = InterfaceC3714d.c.class;
            }
            if (cls2 != null && cls2 != cls) {
                c7863a.f24507s = true;
                m7482t(c7863a, C3712c.m7830e(cls2));
                BeanUtils.m7795e0(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.u4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                        C3417c5.this.m7454A(c7863a, cls, (Method) obj);
                    }
                });
                BeanUtils.m7810o(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.v4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                        C3417c5.this.m7457z(c7863a, cls, (Constructor) obj);
                    }
                });
            }
            Annotation[] annotationArrM7830e = C3712c.m7830e(cls);
            m7482t(c7863a, annotationArrM7830e);
            for (Annotation annotation : annotationArrM7830e) {
                boolean zM7335u = C3359l.m7335u();
                String name = annotation.annotationType().getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonSubTypes")) {
                    if (zM7335u) {
                        m7472A(c7863a, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                    if (zM7335u) {
                        m7474C(c7863a, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                    if (zM7335u) {
                        m7475D(c7863a, annotation);
                    }
                } else if (name.equals("kotlin.Metadata")) {
                    c7863a.f24508t = true;
                } else if (name.equals("m0.d")) {
                    m7483u(c7863a, annotation);
                }
            }
            BeanUtils.m7795e0(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.w4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                    C3417c5.this.m7454A(c7863a, cls, (Method) obj);
                }
            });
            BeanUtils.m7810o(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.x4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoSuchMethodException, SecurityException {
                    C3417c5.this.m7457z(c7863a, cls, (Constructor) obj);
                }
            });
            if (c7863a.f24496h == null && (c7863a.f24500l & JSONReader.Feature.FieldBased.mask) == 0 && c7863a.f24508t) {
                BeanUtils.m7763D(cls, c7863a);
                c7863a.f24499k = BeanUtils.m7764E(cls);
            }
        }

        @Override // p233i1.InterfaceC6010c
        /* renamed from: b */
        public void mo7478b(C7865c c7865c, Class cls, Method method, int i9, Parameter parameter) throws NoSuchMethodException, SecurityException {
            Method method2;
            Class cls2 = C3417c5.this.f6300a.f6238e.get(cls);
            if (cls2 != null && cls2 != cls) {
                try {
                    method2 = cls2.getMethod(method.getName(), method.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    method2 = null;
                }
                if (method2 != null) {
                    m7485w(c7865c, C3712c.m7833h(method2.getParameters()[i9]));
                }
            }
            m7485w(c7865c, C3712c.m7833h(parameter));
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r7
  0x0049: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:13:0x003d, B:15:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // p233i1.InterfaceC6010c
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo7479c(final C7865c c7865c, final Class cls, Method method) throws NoSuchMethodException, SecurityException {
            final String str;
            final String str2;
            char cCharAt;
            char cCharAt2;
            Method declaredMethod;
            Class cls2 = C3417c5.this.f6300a.f6238e.get(cls);
            String name = method.getName();
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
                } catch (Exception unused) {
                    declaredMethod = null;
                }
                if (declaredMethod != null) {
                    mo7479c(c7865c, cls2, declaredMethod);
                }
            }
            String strName = null;
            for (Annotation annotation : C3712c.m7831f(method)) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC7798d interfaceC7798d = (InterfaceC7798d) C3712c.m7826a(annotation, InterfaceC7798d.class);
                if (interfaceC7798d != null) {
                    m7484v(c7865c, interfaceC7798d);
                    strName = interfaceC7798d.name();
                    if (interfaceC7798d != annotation) {
                        boolean zM7335u = C3359l.m7335u();
                        String name2 = clsAnnotationType.getName();
                        if (name2.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                            if (zM7335u) {
                                BeanUtils.m7780U(c7865c, annotation);
                            }
                        } else if (name2.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                            if (zM7335u) {
                                m7487y(c7865c, annotation);
                            }
                        } else if (name2.equals("com.taobao.api.internal.mapping.ApiField")) {
                            m7476E(c7865c, annotation);
                        } else if (name2.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                            if (zM7335u) {
                                m7488z(c7865c, annotation);
                            }
                        } else if (name2.equals("com.fasterxml.jackson.annotation.JsonAnySetter")) {
                            if (zM7335u) {
                                c7865c.f24538e |= C7865c.f24529p;
                            }
                        } else if (name2.equals("m0.b")) {
                            m7486x(c7865c, annotation);
                        }
                    }
                }
            }
            String strM7787a0 = name.startsWith("set") ? BeanUtils.m7787a0(name, null) : BeanUtils.m7768I(name, null);
            if (strM7787a0.length() <= 1 || (cCharAt = strM7787a0.charAt(0)) < 'A' || cCharAt > 'Z' || (cCharAt2 = strM7787a0.charAt(1)) < 'A' || cCharAt2 > 'Z' || !(strName == null || strName.isEmpty())) {
                str = null;
                str2 = null;
            } else {
                char[] charArray = strM7787a0.toCharArray();
                charArray[0] = (char) (charArray[0] + ' ');
                String str3 = new String(charArray);
                charArray[1] = (char) (charArray[1] + ' ');
                str = str3;
                str2 = new String(charArray);
            }
            final String str4 = strM7787a0;
            BeanUtils.m7812q(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.s4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoSuchFieldException {
                    C3417c5.a.m7464l(this.f6844a, str4, c7865c, cls, str, str2, (Field) obj);
                }
            });
            if (str != null && c7865c.f24534a == null && c7865c.f24540g == null) {
                c7865c.f24540g = new String[]{str, str2};
            }
        }

        @Override // p233i1.InterfaceC6010c
        /* renamed from: d */
        public void mo7480d(C7865c c7865c, Class cls, Field field) throws NoSuchFieldException {
            Field declaredField;
            Class cls2 = C3417c5.this.f6300a.f6238e.get(cls);
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredField = cls2.getDeclaredField(field.getName());
                } catch (Exception unused) {
                    declaredField = null;
                }
                if (declaredField != null) {
                    mo7480d(c7865c, cls2, declaredField);
                }
            }
            m7485w(c7865c, C3712c.m7831f(field));
        }

        @Override // p233i1.InterfaceC6010c
        /* renamed from: e */
        public void mo7481e(C7865c c7865c, Class cls, Constructor constructor, int i9, Parameter parameter) throws NoSuchMethodException, SecurityException {
            Constructor declaredConstructor;
            Class cls2 = C3417c5.this.f6300a.f6238e.get(cls);
            Annotation[] annotationArrM7833h = null;
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredConstructor = cls2.getDeclaredConstructor(constructor.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    declaredConstructor = null;
                }
                if (declaredConstructor != null) {
                    m7485w(c7865c, C3712c.m7833h(declaredConstructor.getParameters()[i9]));
                }
            }
            try {
                annotationArrM7833h = C3712c.m7833h(parameter);
            } catch (ArrayIndexOutOfBoundsException unused2) {
            }
            if (annotationArrM7833h != null) {
                m7485w(c7865c, annotationArrM7833h);
            }
        }

        /* renamed from: v */
        public final void m7484v(C7865c c7865c, InterfaceC7798d interfaceC7798d) {
            if (interfaceC7798d == null) {
                return;
            }
            String strName = interfaceC7798d.name();
            if (!strName.isEmpty()) {
                c7865c.f24534a = strName;
            }
            String str = interfaceC7798d.format();
            if (!str.isEmpty()) {
                String strTrim = str.trim();
                if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                    strTrim = strTrim.replaceAll(ExifInterface.GPS_DIRECTION_TRUE, "'T'");
                }
                c7865c.f24535b = strTrim;
            }
            String strLabel = interfaceC7798d.label();
            if (!strLabel.isEmpty()) {
                c7865c.f24536c = strLabel.trim();
            }
            String strDefaultValue = interfaceC7798d.defaultValue();
            if (!strDefaultValue.isEmpty()) {
                c7865c.f24545l = strDefaultValue;
            }
            String strLocale = interfaceC7798d.locale();
            if (!strLocale.isEmpty()) {
                String[] strArrSplit = strLocale.split("_");
                if (strArrSplit.length == 2) {
                    c7865c.f24546m = new Locale(strArrSplit[0], strArrSplit[1]);
                }
            }
            String[] strArrAlternateNames = interfaceC7798d.alternateNames();
            if (strArrAlternateNames.length != 0) {
                if (c7865c.f24540g == null) {
                    c7865c.f24540g = strArrAlternateNames;
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (String str2 : strArrAlternateNames) {
                        linkedHashSet.add(str2);
                    }
                    for (String str3 : c7865c.f24540g) {
                        linkedHashSet.add(str3);
                    }
                    c7865c.f24540g = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                }
            }
            if (!c7865c.f24539f) {
                c7865c.f24539f = !interfaceC7798d.deserialize();
            }
            for (JSONReader.Feature feature : interfaceC7798d.deserializeFeatures()) {
                c7865c.f24538e |= feature.mask;
            }
            int iOrdinal = interfaceC7798d.ordinal();
            if (iOrdinal != 0) {
                c7865c.f24537d = iOrdinal;
            }
            if (interfaceC7798d.value()) {
                c7865c.f24538e |= C7865c.f24528o;
            }
            if (interfaceC7798d.unwrapped()) {
                c7865c.f24538e |= C7865c.f24529p;
            }
            String strTrim2 = interfaceC7798d.schema().trim();
            if (!strTrim2.isEmpty()) {
                c7865c.f24547n = strTrim2;
            }
            Class<?> clsDeserializeUsing = interfaceC7798d.deserializeUsing();
            if (InterfaceC3618u3.class.isAssignableFrom(clsDeserializeUsing)) {
                c7865c.f24542i = clsDeserializeUsing;
            }
        }

        /* renamed from: f */
        public static /* synthetic */ void m7458f(Annotation annotation, C7863a c7863a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        c7863a.f24490b = str;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: g */
        public static /* synthetic */ void m7459g(Annotation annotation, C7863a c7863a, int i9, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int iHashCode = name.hashCode();
                if (iHashCode != 3373707) {
                    if (iHashCode == 111972721 && name.equals("value")) {
                        c7863a.f24494f[i9] = (Class) objInvoke;
                        return;
                    }
                    return;
                }
                if (name.equals("name")) {
                    c7863a.f24495g[i9] = (String) objInvoke;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: i */
        public static /* synthetic */ void m7461i(Annotation annotation, Method method) {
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
        public static /* synthetic */ void m7462j(Annotation annotation, C7865c c7865c, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int iHashCode = name.hashCode();
                if (iHashCode != -1423461020) {
                    if (iHashCode == 111972721 && name.equals("value")) {
                        String str = (String) objInvoke;
                        if (!str.isEmpty()) {
                            c7865c.f24534a = str;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (name.equals("access")) {
                    String strName = ((Enum) objInvoke).name();
                    if (strName.hashCode() == 1702562997 && strName.equals("READ_ONLY")) {
                        c7865c.f24539f = true;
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
        public static /* synthetic */ void m7463k(a aVar, Annotation annotation, C7863a c7863a, Method method) {
            Class cls;
            aVar.getClass();
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                int i9 = 0;
                switch (name.hashCode()) {
                    case -1678076717:
                        if (name.equals("deserializer")) {
                            Class cls2 = (Class) objInvoke;
                            if (InterfaceC3618u3.class.isAssignableFrom(cls2)) {
                                c7863a.f24510v = cls2;
                                break;
                            }
                        }
                        break;
                    case -1073807344:
                        if (name.equals("parseFeatures")) {
                            Enum[] enumArr = (Enum[]) objInvoke;
                            int length = enumArr.length;
                            while (i9 < length) {
                                String strName = enumArr[i9].name();
                                switch (strName.hashCode()) {
                                    case -1604251670:
                                        strName.equals("TrimStringFieldValue");
                                        break;
                                    case -894003883:
                                        if (!strName.equals("SupportArrayToBean")) {
                                            break;
                                        } else {
                                            c7863a.f24500l |= JSONReader.Feature.SupportArrayToBean.mask;
                                            break;
                                        }
                                    case -200815016:
                                        if (!strName.equals("SupportAutoType")) {
                                            break;
                                        } else {
                                            c7863a.f24500l |= JSONReader.Feature.SupportAutoType.mask;
                                            break;
                                        }
                                    case 2005790178:
                                        if (!strName.equals("InitStringFieldAsEmpty")) {
                                            break;
                                        } else {
                                            c7863a.f24500l |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                                            break;
                                        }
                                }
                                i9++;
                            }
                            break;
                        }
                        break;
                    case -1052827512:
                        if (name.equals("naming")) {
                            c7863a.f24503o = ((Enum) objInvoke).name();
                            break;
                        }
                        break;
                    case -1008770331:
                        if (name.equals("orders")) {
                            String[] strArr = (String[]) objInvoke;
                            if (strArr.length != 0) {
                                c7863a.f24505q = strArr;
                                break;
                            }
                        }
                        break;
                    case -907987551:
                        if (name.equals("schema")) {
                            String strTrim = ((String) objInvoke).trim();
                            if (!strTrim.isEmpty()) {
                                c7863a.f24512x = strTrim;
                                break;
                            }
                        }
                        break;
                    case -853109563:
                        if (name.equals("typeKey")) {
                            String str = (String) objInvoke;
                            if (!str.isEmpty()) {
                                c7863a.f24489a = str;
                                break;
                            }
                        }
                        break;
                    case -676507419:
                        if (name.equals("typeName")) {
                            String str2 = (String) objInvoke;
                            if (!str2.isEmpty()) {
                                c7863a.f24490b = str2;
                                break;
                            }
                        }
                        break;
                    case 230944667:
                        if (name.equals("builder") && (cls = (Class) objInvoke) != Void.TYPE && cls != Void.class) {
                            c7863a.f24491c = cls;
                            Annotation[] annotationArrM7830e = C3712c.m7830e(cls);
                            int length2 = annotationArrM7830e.length;
                            while (i9 < length2) {
                                Annotation annotation2 = annotationArrM7830e[i9];
                                Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
                                String name2 = clsAnnotationType.getName();
                                if (name2.hashCode() == 1501869883 && name2.equals("m0.c")) {
                                    C3417c5.this.m7456y(c7863a, cls, annotation2, clsAnnotationType);
                                } else {
                                    InterfaceC7796b interfaceC7796b = (InterfaceC7796b) C3712c.m7827b(cls, InterfaceC7796b.class);
                                    if (interfaceC7796b != null) {
                                        c7863a.f24492d = BeanUtils.m7800h(cls, interfaceC7796b.buildMethod());
                                        String strWithPrefix = interfaceC7796b.withPrefix();
                                        if (!strWithPrefix.isEmpty()) {
                                            c7863a.f24493e = strWithPrefix;
                                        }
                                    }
                                }
                                i9++;
                            }
                            if (c7863a.f24492d == null) {
                                c7863a.f24492d = BeanUtils.m7800h(cls, "build");
                            }
                            if (c7863a.f24492d == null) {
                                c7863a.f24492d = BeanUtils.m7800h(cls, "create");
                                break;
                            }
                        }
                        break;
                    case 1053501509:
                        if (name.equals("deserializeUsing")) {
                            Class cls3 = (Class) objInvoke;
                            if (InterfaceC3618u3.class.isAssignableFrom(cls3)) {
                                c7863a.f24510v = cls3;
                                break;
                            }
                        }
                        break;
                    case 1401959644:
                        if (name.equals("deserializeFeatures")) {
                            JSONReader.Feature[] featureArr = (JSONReader.Feature[]) objInvoke;
                            int length3 = featureArr.length;
                            while (i9 < length3) {
                                c7863a.f24500l |= featureArr[i9].mask;
                                i9++;
                            }
                            break;
                        }
                        break;
                    case 1752415457:
                        if (name.equals("ignores")) {
                            String[] strArr2 = (String[]) objInvoke;
                            if (strArr2.length > 0) {
                                c7863a.f24504p = strArr2;
                                break;
                            }
                        }
                        break;
                    case 1970571962:
                        if (name.equals("seeAlso")) {
                            Class<?>[] clsArr = (Class[]) objInvoke;
                            if (clsArr.length != 0) {
                                c7863a.f24494f = clsArr;
                                c7863a.f24495g = new String[clsArr.length];
                                while (i9 < clsArr.length) {
                                    Class<?> cls4 = clsArr[i9];
                                    C7863a c7863a2 = new C7863a();
                                    aVar.mo7477a(c7863a2, cls4);
                                    String simpleName = c7863a2.f24490b;
                                    if (simpleName == null || simpleName.isEmpty()) {
                                        simpleName = cls4.getSimpleName();
                                    }
                                    c7863a.f24495g[i9] = simpleName;
                                    i9++;
                                }
                                c7863a.f24500l |= JSONReader.Feature.SupportAutoType.mask;
                                break;
                            }
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: l */
        public static /* synthetic */ void m7464l(a aVar, String str, C7865c c7865c, Class cls, String str2, String str3, Field field) throws NoSuchFieldException {
            aVar.getClass();
            if (field.getName().equals(str)) {
                int modifiers = field.getModifiers();
                if (!Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                    aVar.mo7480d(c7865c, cls, field);
                }
                c7865c.f24538e |= 4503599627370496L;
                return;
            }
            if (str2 != null && field.getName().equals(str2)) {
                int modifiers2 = field.getModifiers();
                if (!Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2)) {
                    aVar.mo7480d(c7865c, cls, field);
                }
                c7865c.f24538e |= 4503599627370496L;
                return;
            }
            if (str3 != null && field.getName().equals(str3)) {
                int modifiers3 = field.getModifiers();
                if (!Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3)) {
                    aVar.mo7480d(c7865c, cls, field);
                }
                c7865c.f24538e |= 4503599627370496L;
            }
        }

        /* renamed from: p */
        public static /* synthetic */ void m7468p(Annotation annotation, C7863a c7863a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == -993141291 && name.equals("property")) {
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        c7863a.f24489a = str;
                        c7863a.f24500l |= JSONReader.Feature.SupportAutoType.mask;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: r */
        public static /* synthetic */ void m7470r(a aVar, Annotation annotation, C7863a c7863a, Method method) {
            aVar.getClass();
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    Object[] objArr = (Object[]) objInvoke;
                    if (objArr.length != 0) {
                        c7863a.f24494f = new Class[objArr.length];
                        c7863a.f24495g = new String[objArr.length];
                        for (int i9 = 0; i9 < objArr.length; i9++) {
                            aVar.m7473B(c7863a, i9, (Annotation) objArr[i9]);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: s */
        public static /* synthetic */ void m7471s(Annotation annotation, C7865c c7865c, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        c7865c.f24540g = strArr;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: A */
        public final void m7472A(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.a5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7470r(this.f6249a, annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: B */
        public final void m7473B(final C7863a c7863a, final int i9, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.b5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7459g(annotation, c7863a, i9, (Method) obj);
                }
            });
        }

        /* renamed from: C */
        public final void m7474C(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.o4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7468p(annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: D */
        public final void m7475D(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.y4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7458f(annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: E */
        public final void m7476E(C7865c c7865c, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.z4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7461i(annotation, (Method) obj);
                }
            });
        }

        /* renamed from: u */
        public void m7483u(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.t4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7463k(this.f6892a, annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: x */
        public final void m7486x(final C7865c c7865c, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.p4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7465m(annotation, c7865c, (Method) obj);
                }
            });
        }

        /* renamed from: y */
        public final void m7487y(final C7865c c7865c, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.r4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7471s(annotation, c7865c, (Method) obj);
                }
            });
        }

        /* renamed from: z */
        public final void m7488z(final C7865c c7865c, final Annotation annotation) {
            if (!C3359l.m7335u()) {
                return;
            }
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.q4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C3417c5.a.m7462j(annotation, c7865c, (Method) obj);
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
    @Override // p233i1.InterfaceC6012e
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC3618u3 mo6458c(ObjectReaderProvider objectReaderProvider, Type type) throws SecurityException {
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
        char c10;
        if (type == String.class || type == CharSequence.class) {
            return C3602s9.f6853c;
        }
        if (type == Character.TYPE || type == Character.class) {
            return C3442e6.f6350c;
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            return C3394a6.f6252c;
        }
        if (type == Byte.TYPE || type == Byte.class) {
            return C3406b6.f6268c;
        }
        if (type == Short.TYPE || type == Short.class) {
            return C3591r9.f6809c;
        }
        Class<?> cls8 = Integer.TYPE;
        if (type == cls8 || type == Integer.class) {
            return C3534m7.f6652c;
        }
        if (type == Long.TYPE || type == Long.class) {
            return C3479h7.f6416c;
        }
        if (type == Float.TYPE || type == Float.class) {
            return C3599s6.f6851c;
        }
        if (type == Double.TYPE || type == Double.class) {
            return C3533m6.f6651c;
        }
        if (type == BigInteger.class) {
            return C3653x5.f6942c;
        }
        if (type == BigDecimal.class) {
            return C3642w5.f6935d;
        }
        if (type == Number.class) {
            return C3469g9.f6405c;
        }
        if (type == BitSet.class) {
            return C3664y5.f6949c;
        }
        if (type == C3562p2.m7674a()) {
            return C3558o9.f6691c;
        }
        if (type == C3584r2.m7685a()) {
            return C3580q9.f6773c;
        }
        if (type == C3606t2.m7689a()) {
            return C3536m9.f6653c;
        }
        if (type == C3493j.m7578a()) {
            return C3514k9.f6625h;
        }
        if (type == UUID.class) {
            return C3613t9.f6897c;
        }
        if (type == URI.class) {
            return new C3676z6(URI.class, new Function() { // from class: com.alibaba.fastjson2.reader.y3
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return URI.create((String) obj2);
                }
            });
        }
        if (type == Charset.class) {
            return new C3676z6(Charset.class, new Function() { // from class: com.alibaba.fastjson2.reader.z3
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Charset.forName((String) obj2);
                }
            });
        }
        if (type == File.class) {
            return new C3676z6(File.class, new Function() { // from class: com.alibaba.fastjson2.reader.a4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return C3417c5.m7440j((String) obj2);
                }
            });
        }
        if (type == URL.class) {
            return new C3676z6(URL.class, new Function() { // from class: com.alibaba.fastjson2.reader.b4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return C3417c5.m7436f((String) obj2);
                }
            });
        }
        if (type == Pattern.class) {
            return new C3676z6(Pattern.class, new Function() { // from class: com.alibaba.fastjson2.reader.c4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Pattern.compile((String) obj2);
                }
            });
        }
        if (type == Class.class) {
            return C3454f6.f6376c;
        }
        if (type == Method.class) {
            return new C3457f9();
        }
        if (type == Field.class) {
            return new C3588r6();
        }
        if (type == Type.class) {
            return C3454f6.f6376c;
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
                return C3409b9.m7420o(type, (Class) type, 0L);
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
        if (str != null && objectReaderProvider.f6238e.get(type) == null) {
            Class clsM7916n = C3745s0.m7916n(str);
            if (clsM7916n == null && str.equals("org.springframework.security.jackson2.SimpleGrantedAuthorityMixin")) {
                clsM7916n = C3745s0.m7916n("com.alibaba.fastjson2.internal.mixin.spring.SimpleGrantedAuthorityMixin");
            }
            if (clsM7916n != null) {
                objectReaderProvider.f6238e.putIfAbsent((Class) type, clsM7916n);
            }
        }
        if (type == Map.class || type == AbstractMap.class) {
            return C3409b9.m7420o(null, (Class) type, 0L);
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return m7434B((Class) type, ConcurrentHashMap.class, null, Object.class);
        }
        if (type == ConcurrentNavigableMap.class || type == ConcurrentSkipListMap.class) {
            return m7434B((Class) type, ConcurrentSkipListMap.class, null, Object.class);
        }
        if (type == SortedMap.class || type == NavigableMap.class || type == TreeMap.class) {
            return m7434B((Class) type, TreeMap.class, null, Object.class);
        }
        if (type == Calendar.class || "javax.xml.datatype.XMLGregorianCalendar".equals(typeName)) {
            return C3418c6.f6303o;
        }
        if (type == Date.class) {
            return C3522l6.f6639o;
        }
        if (type == a1.f.a()) {
            return C3568p8.f6723o;
        }
        if (type == a1.e.a()) {
            return C3590r8.f6808o;
        }
        if (type == a1.g.a()) {
            return C3579q8.f6772o;
        }
        if (type == C3482i.m7576a()) {
            return C3635v9.f6929o;
        }
        if (type == C3316a0.m7113a()) {
            return C3419c7.f6304o;
        }
        if (type == Locale.class) {
            return C3601s8.f6852c;
        }
        if (type == Currency.class) {
            return C3466g6.f6400c;
        }
        if (type == C3640w3.m7702a()) {
            return new C3676z6(C3640w3.m7702a(), new Function() { // from class: com.alibaba.fastjson2.reader.l4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return ZoneId.of((String) obj2);
                }
            });
        }
        if (type == TimeZone.class) {
            return new C3676z6(TimeZone.class, new Function() { // from class: com.alibaba.fastjson2.reader.m4
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return TimeZone.getTimeZone((String) obj2);
                }
            });
        }
        if (type == char[].class) {
            return C3430d6.f6336c;
        }
        if (type == float[].class) {
            return C3621u6.f6904c;
        }
        if (type == double[].class) {
            return C3555o6.f6687c;
        }
        if (type == boolean[].class) {
            return C3675z5.f6958c;
        }
        if (type == byte[].class) {
            return C3523l7.f6640d;
        }
        if (type == short[].class) {
            return C3443e7.f6351c;
        }
        if (type == int[].class) {
            return C3467g7.f6403c;
        }
        if (type == long[].class) {
            return C3501j7.f6518c;
        }
        if (type == Byte[].class) {
            return C3512k7.f6620d;
        }
        if (type == Short[].class) {
            return C3431d7.f6338c;
        }
        if (type == Integer[].class) {
            return C3455f7.f6378c;
        }
        if (type == Long[].class) {
            return C3490i7.f6468c;
        }
        if (type == Float[].class) {
            return C3610t6.f6896c;
        }
        if (type == Double[].class) {
            return C3544n6.f6667c;
        }
        if (type == Number[].class) {
            return C3481h9.f6417c;
        }
        if (type == AtomicInteger.class) {
            return C3587r5.f6805c;
        }
        if (type == AtomicLong.class) {
            return C3609t5.f6895c;
        }
        if (type == AtomicIntegerArray.class) {
            return C3598s5.f6850c;
        }
        if (type == AtomicLongArray.class) {
            return C3620u5.f6903c;
        }
        if (type == AtomicReference.class) {
            return C3631v5.f6927d;
        }
        if (type == Object[].class) {
            return C3451f3.f6364c;
        }
        if (type == StringBuffer.class || type == StringBuilder.class) {
            try {
                Class cls9 = (Class) type;
                return new C3624u9(cls9, String.class, String.class, 0L, null, null, null, cls9.getConstructor(String.class), null, null);
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException(e10);
            }
        }
        if (type == Iterable.class || type == Collection.class || type == List.class || type == AbstractCollection.class || type == AbstractList.class || type == ArrayList.class) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == Queue.class || type == Deque.class || type == AbstractSequentialList.class || type == LinkedList.class) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == Set.class || type == AbstractSet.class || type == EnumSet.class) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == NavigableSet.class || type == SortedSet.class) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == ConcurrentLinkedDeque.class || type == ConcurrentLinkedQueue.class || type == ConcurrentSkipListSet.class || type == LinkedHashSet.class || type == HashSet.class || type == TreeSet.class || type == CopyOnWriteArrayList.class) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == C3502j8.f6520m || type == C3502j8.f6521n || type == C3502j8.f6522o || type == C3502j8.f6523p || type == C3502j8.f6524q || type == C3502j8.f6525r || type == C3502j8.f6526s || type == C3502j8.f6527t || type == C3502j8.f6528u || type == C3502j8.f6529v) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == C3745s0.f7208d) {
            return C3502j8.m7589G(type, null, 0L);
        }
        if (type == Object.class || type == Cloneable.class || type == Closeable.class || type == Serializable.class || type == Comparable.class) {
            return C3492i9.f6469c;
        }
        if (type == Map.Entry.class) {
            return new C3421c9(null, null);
        }
        if (type instanceof Class) {
            Class<?> cls10 = (Class) type;
            if (Map.class.isAssignableFrom(cls10)) {
                return C3409b9.m7420o(null, cls10, 0L);
            }
            cls = ConcurrentSkipListMap.class;
            if (List.class.isAssignableFrom(cls10)) {
                return C3502j8.m7589G(cls10, null, 0L);
            }
            if (cls10.isArray()) {
                return new C3463g3(cls10);
            }
            C3532m5 c3532m5M7389l = C3359l.m7331q().m7389l();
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
                    return c3532m5M7389l.m7643Q(cls10.getConstructor(String.class, String.class, String.class, cls8), "className", "methodName", "fileName", "lineNumber");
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
                C7863a c7863a = new C7863a();
                this.f6301b.mo7477a(c7863a, cls10);
                Class[] clsArr = c7863a.f24494f;
                if (clsArr != null && clsArr.length == 0) {
                    return new C3657x9(type);
                }
            }
        } else {
            type2 = AbstractCollection.class;
            type3 = Object.class;
            cls = ConcurrentSkipListMap.class;
            obj = "org.springframework.util.LinkedMultiValueMap";
        }
        if (type instanceof ParameterizedType) {
            char c11 = 2;
            if (type instanceof GenericArrayType) {
                return new C3395a7((GenericArrayType) type);
            }
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                if (upperBounds.length == 1) {
                    return mo6458c(objectReaderProvider, upperBounds[0]);
                }
            }
            if (type == ParameterizedType.class) {
                return C3446ea.m7523w(C3725i0.class);
            }
            switch (typeName.hashCode()) {
                case -2050985813:
                    if (!typeName.equals("java.lang.RuntimeException")) {
                        c11 = 65535;
                        break;
                    } else {
                        c11 = 0;
                        break;
                    }
                case -2010664371:
                    if (typeName.equals("java.io.IOException")) {
                        c11 = 1;
                        break;
                    }
                    break;
                case -1976644094:
                    if (!typeName.equals("javax.money.NumberValue")) {
                    }
                    break;
                case -1922416486:
                    if (typeName.equals("org.joda.time.LocalDate")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case -1492703689:
                    if (typeName.equals("java.io.UncheckedIOException")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case -1264798181:
                    if (typeName.equals("javax.money.CurrencyUnit")) {
                        c11 = 5;
                        break;
                    }
                    break;
                case -720123389:
                    if (typeName.equals("java.net.InetAddress")) {
                        c11 = 6;
                        break;
                    }
                    break;
                case -137241147:
                    if (typeName.equals("org.apache.commons.lang3.tuple.Pair")) {
                        c11 = 7;
                        break;
                    }
                    break;
                case -715518:
                    if (typeName.equals("org.joda.time.Instant")) {
                        c11 = '\b';
                        break;
                    }
                    break;
                case 72706427:
                    if (typeName.equals("java.lang.Exception")) {
                        c11 = '\t';
                        break;
                    }
                    break;
                case 75599616:
                    if (typeName.equals("java.lang.IllegalStateException")) {
                        c11 = '\n';
                        break;
                    }
                    break;
                case 924843249:
                    if (typeName.equals("org.apache.commons.lang3.tuple.ImmutablePair")) {
                        c11 = 11;
                        break;
                    }
                    break;
                case 1087757882:
                    if (typeName.equals("java.sql.Date")) {
                        c11 = '\f';
                        break;
                    }
                    break;
                case 1088242009:
                    if (typeName.equals("java.sql.Time")) {
                        c11 = '\r';
                        break;
                    }
                    break;
                case 1247089131:
                    if (typeName.equals("javax.money.MonetaryAmount")) {
                        c11 = 14;
                        break;
                    }
                    break;
                case 1252880906:
                    if (typeName.equals("java.sql.Timestamp")) {
                        c11 = 15;
                        break;
                    }
                    break;
                case 1458317959:
                    if (typeName.equals("org.joda.time.LocalDateTime")) {
                        c11 = 16;
                        break;
                    }
                    break;
                case 1539653772:
                    if (typeName.equals("java.text.SimpleDateFormat")) {
                        c11 = 17;
                        break;
                    }
                    break;
                case 1585284048:
                    if (typeName.equals("java.net.InetSocketAddress")) {
                        c11 = 18;
                        break;
                    }
                    break;
                case 1630335596:
                    if (typeName.equals("java.lang.Throwable")) {
                        c11 = 19;
                        break;
                    }
                    break;
                case 1683410586:
                    if (typeName.equals("javax.money.Money")) {
                        c11 = 20;
                        break;
                    }
                    break;
                case 2080325655:
                    if (typeName.equals("org.joda.time.Chronology")) {
                        c11 = 21;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                case 1:
                case 4:
                case '\t':
                case '\n':
                case 19:
                    if (C3711b0.f7087h) {
                        return null;
                    }
                    return new C3576q5((Class) type);
                case 2:
                    return C6266a.m20859e();
                case 3:
                    return C3723h0.m7871e((Class) type);
                case 5:
                    return C6266a.m20855a();
                case 6:
                    return C3624u9.m7694h((Class) type, String.class, new Function() { // from class: com.alibaba.fastjson2.reader.n4
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return C3417c5.m7438h((String) obj2);
                        }
                    });
                case 7:
                case 11:
                    Type type4 = type3;
                    return new InterfaceC3714d.a((Class) type, type4, type4);
                case '\b':
                    return C3723h0.m7870d((Class) type);
                case '\f':
                    return C3715d0.m7853b((Class) type, null, null);
                case '\r':
                    return C3715d0.m7854c((Class) type, null, null);
                case 14:
                case 20:
                    return C6266a.m20857c();
                case 15:
                    return C3715d0.m7856e((Class) type, null, null);
                case 16:
                    return C3723h0.m7872f((Class) type);
                case 17:
                    return C3624u9.m7694h((Class) type, String.class, new Function() { // from class: com.alibaba.fastjson2.reader.x3
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return new SimpleDateFormat((String) obj2);
                        }
                    });
                case 18:
                    return new C3668y9((Class) type);
                case 21:
                    return C3723h0.m7867a((Class) type);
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
                return m7434B((Class) rawType, HashMap.class, type5, type6);
            }
            if (rawType == ConcurrentMap.class || rawType == ConcurrentHashMap.class) {
                return m7434B((Class) rawType, ConcurrentHashMap.class, type5, type6);
            }
            Class cls11 = cls;
            if (rawType == ConcurrentNavigableMap.class || rawType == cls11) {
                return m7434B((Class) rawType, cls11, type5, type6);
            }
            if (rawType == LinkedHashMap.class || rawType == TreeMap.class) {
                Class cls12 = (Class) rawType;
                return m7434B(cls12, cls12, type5, type6);
            }
            if (rawType == Map.Entry.class) {
                return new C3421c9(type5, type6);
            }
            String typeName2 = rawType.getTypeName();
            typeName2.getClass();
            switch (typeName2.hashCode()) {
                case -1693810977:
                    if (!typeName2.equals("com.google.common.collect.SingletonImmutableBiMap")) {
                        c10 = 65535;
                        break;
                    } else {
                        c10 = 0;
                        break;
                    }
                case -166181530:
                    if (typeName2.equals(obj)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -137241147:
                    if (typeName2.equals("org.apache.commons.lang3.tuple.Pair")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 905744473:
                    if (typeName2.equals("com.google.common.collect.ImmutableMap")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 924843249:
                    if (typeName2.equals("org.apache.commons.lang3.tuple.ImmutablePair")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 2035427703:
                    if (typeName2.equals("com.google.common.collect.RegularImmutableMap")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return new C3445e9((Class) rawType, HashMap.class, type5, type6, 0L, C3754y.m7972f());
                case 1:
                    return C3409b9.m7420o(type, (Class) rawType, 0L);
                case 2:
                case 4:
                    return new InterfaceC3714d.a((Class) rawType, type5, type6);
                case 3:
                case 5:
                    return new C3445e9((Class) rawType, HashMap.class, type5, type6, 0L, C3754y.m7970d());
            }
        }
        if (actualTypeArguments.length != 1) {
            return null;
        }
        Type type7 = actualTypeArguments[0];
        Class<?> clsM7913k = C3745s0.m7913k(type7);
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
                            return clsM7913k == String.class ? new C3557o8((Class) rawType, HashSet.class) : clsM7913k == Long.class ? new C3513k8((Class) rawType, HashSet.class) : C3502j8.m7589G(type, null, 0L);
                        }
                        if (rawType == NavigableSet.class || rawType == SortedSet.class) {
                            return type7 == String.class ? new C3557o8((Class) rawType, TreeSet.class) : clsM7913k == Long.class ? new C3513k8((Class) rawType, TreeSet.class) : C3502j8.m7589G(type, null, 0L);
                        }
                        if (rawType == ConcurrentLinkedDeque.class || rawType == ConcurrentLinkedQueue.class || rawType == ConcurrentSkipListSet.class || rawType == LinkedHashSet.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == CopyOnWriteArrayList.class) {
                            if (type7 == String.class) {
                                Class cls13 = (Class) rawType;
                                return new C3557o8(cls13, cls13);
                            }
                            if (clsM7913k != Long.class) {
                                return C3502j8.m7589G(type, null, 0L);
                            }
                            Class cls14 = (Class) rawType;
                            return new C3513k8(cls14, cls14);
                        }
                        String typeName3 = rawType.getTypeName();
                        typeName3.getClass();
                        if (typeName3.equals("com.google.common.collect.ImmutableList")) {
                            return C3502j8.m7589G(type, null, 0L);
                        }
                        if (typeName3.equals("com.google.common.collect.ImmutableSet")) {
                            return C3502j8.m7589G(type, null, 0L);
                        }
                        if (rawType == C3493j.m7578a()) {
                            return C3514k9.m7616c(type, null, null);
                        }
                        if (rawType == AtomicReference.class) {
                            return new C3631v5(type7);
                        }
                        if (type7 instanceof WildcardType) {
                            return mo6458c(objectReaderProvider, rawType);
                        }
                        return null;
                    }
                    cls5 = Long.class;
                    cls6 = String.class;
                }
                return clsM7913k == cls6 ? new C3557o8((Class) rawType, cls7) : clsM7913k == cls5 ? new C3513k8((Class) rawType, cls7) : C3502j8.m7589G(type, null, 0L);
            }
            cls2 = Long.class;
            cls3 = String.class;
        }
        return clsM7913k == cls3 ? new C3557o8((Class) rawType, cls4) : clsM7913k == cls2 ? new C3513k8((Class) rawType, cls4) : C3502j8.m7589G(type, null, 0L);
    }

    /* renamed from: B */
    public static InterfaceC3618u3 m7434B(Class cls, Class cls2, Type type, Type type2) {
        return ((type == null || type == String.class) && type2 == String.class) ? new C3433d9(cls, cls2, 0L) : new C3445e9(cls, cls2, type, type2, 0L, null);
    }

    /* renamed from: f */
    public static /* synthetic */ URL m7436f(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new JSONException("read URL error", e10);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ File m7440j(String str) {
        return new File(str);
    }

    /* renamed from: m */
    public static /* synthetic */ Object m7443m(Object obj) {
        if (obj == null || "null".equals(obj) || obj.equals(0L)) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(((Long) obj).longValue()), ZoneId.systemDefault());
    }

    /* renamed from: n */
    public static /* synthetic */ Object m7444n(Object obj) {
        if (obj == null || "null".equals(obj) || "".equals(obj)) {
            return null;
        }
        return UUID.fromString((String) obj);
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: a */
    public ObjectReaderProvider mo6456a() {
        return this.f6300a;
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: d */
    public void mo6459d(ObjectReaderProvider objectReaderProvider) {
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
                return C3417c5.m7441k(obj);
            }
        };
        Class cls16 = Character.TYPE;
        objectReaderProvider.m7403z(Character.class, cls16, function);
        Class<Boolean> cls17 = Boolean.class;
        Class<Short> cls18 = Short.class;
        Class<Integer> cls19 = Integer.class;
        Class<Long> cls20 = Long.class;
        Class<BigInteger> cls21 = BigInteger.class;
        Class<BigDecimal> cls22 = BigDecimal.class;
        Type[] typeArr = {cls17, Byte.class, cls18, cls19, cls20, Number.class, Float.class, Double.class, cls21, cls22, AtomicInteger.class, AtomicLong.class};
        Function c2646d = new C2646d(null);
        for (int i9 = 0; i9 < 12; i9++) {
            objectReaderProvider.m7403z(typeArr[i9], cls17, c2646d);
        }
        Function c2646d2 = new C2646d(Boolean.FALSE);
        int i10 = 0;
        while (true) {
            cls = Boolean.TYPE;
            cls2 = cls17;
            if (i10 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i10], cls, c2646d2);
            i10++;
            cls17 = cls2;
        }
        Function c2654l = new C2654l();
        int i11 = 0;
        while (true) {
            cls3 = cls;
            if (i11 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i11], String.class, c2654l);
            i11++;
            cls = cls3;
        }
        Function c2644b = new C2644b();
        for (int i12 = 0; i12 < 12; i12++) {
            objectReaderProvider.m7403z(typeArr[i12], cls22, c2644b);
        }
        Function c2645c = new C2645c();
        for (int i13 = 0; i13 < 12; i13++) {
            objectReaderProvider.m7403z(typeArr[i13], cls21, c2645c);
        }
        Function c2647e = new C2647e(null);
        for (int i14 = 0; i14 < 12; i14++) {
            objectReaderProvider.m7403z(typeArr[i14], Byte.class, c2647e);
        }
        Function c2647e2 = new C2647e((byte) 0);
        int i15 = 0;
        while (true) {
            cls4 = Byte.TYPE;
            cls5 = cls21;
            if (i15 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i15], cls4, c2647e2);
            i15++;
            cls21 = cls5;
        }
        Function c2653k = new C2653k(null);
        for (int i16 = 0; i16 < 12; i16++) {
            objectReaderProvider.m7403z(typeArr[i16], cls18, c2653k);
        }
        Function c2653k2 = new C2653k((short) 0);
        int i17 = 0;
        while (true) {
            cls6 = Short.TYPE;
            cls7 = cls22;
            if (i17 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i17], cls6, c2653k2);
            i17++;
            cls22 = cls7;
        }
        Function c2650h = new C2650h(null);
        for (int i18 = 0; i18 < 12; i18++) {
            objectReaderProvider.m7403z(typeArr[i18], cls19, c2650h);
        }
        Function c2650h2 = new C2650h(0);
        int i19 = 0;
        while (true) {
            cls8 = Integer.TYPE;
            cls9 = cls19;
            if (i19 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i19], cls8, c2650h2);
            i19++;
            cls19 = cls9;
        }
        Function c2651i = new C2651i(null);
        for (int i20 = 0; i20 < 12; i20++) {
            objectReaderProvider.m7403z(typeArr[i20], cls20, c2651i);
        }
        Function c2651i2 = new C2651i(0L);
        int i21 = 0;
        while (true) {
            cls10 = Long.TYPE;
            cls11 = cls20;
            if (i21 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i21], cls10, c2651i2);
            i21++;
            cls20 = cls11;
        }
        Function c2649g = new C2649g(null);
        for (int i22 = 0; i22 < 12; i22++) {
            objectReaderProvider.m7403z(typeArr[i22], Float.class, c2649g);
        }
        Function c2649g2 = new C2649g(Float.valueOf(0.0f));
        int i23 = 0;
        while (true) {
            cls12 = Float.TYPE;
            cls13 = cls18;
            if (i23 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i23], cls12, c2649g2);
            i23++;
            cls18 = cls13;
        }
        Function c2648f = new C2648f(null);
        for (int i24 = 0; i24 < 12; i24++) {
            objectReaderProvider.m7403z(typeArr[i24], Double.class, c2648f);
        }
        Class cls23 = Double.class;
        Function c2648f2 = new C2648f(dValueOf);
        int i25 = 0;
        while (true) {
            cls14 = Double.TYPE;
            cls15 = cls23;
            if (i25 >= 12) {
                break;
            }
            objectReaderProvider.m7403z(typeArr[i25], cls14, c2648f2);
            i25++;
            cls23 = cls15;
        }
        Function c2652j = new C2652j(dValueOf);
        for (int i26 = 0; i26 < 12; i26++) {
            objectReaderProvider.m7403z(typeArr[i26], Number.class, c2652j);
        }
        objectReaderProvider.m7403z(String.class, cls16, new C2643a(cls16, '0'));
        objectReaderProvider.m7403z(String.class, cls3, new C2643a(cls3, Boolean.FALSE));
        objectReaderProvider.m7403z(String.class, cls12, new C2643a(cls12, Float.valueOf(0.0f)));
        objectReaderProvider.m7403z(String.class, cls14, new C2643a(cls14, dValueOf));
        objectReaderProvider.m7403z(String.class, cls4, new C2643a(cls4, (byte) 0));
        objectReaderProvider.m7403z(String.class, cls6, new C2643a(cls6, (short) 0));
        objectReaderProvider.m7403z(String.class, cls8, new C2643a(cls8, 0));
        objectReaderProvider.m7403z(String.class, cls10, new C2643a(cls10, 0L));
        objectReaderProvider.m7403z(String.class, Character.class, new C2643a(Character.class, null));
        objectReaderProvider.m7403z(String.class, cls2, new C2643a(cls2, null));
        objectReaderProvider.m7403z(String.class, cls15, new C2643a(cls15, null));
        objectReaderProvider.m7403z(String.class, Float.class, new C2643a(Float.class, null));
        objectReaderProvider.m7403z(String.class, Byte.class, new C2643a(Byte.class, null));
        objectReaderProvider.m7403z(String.class, cls13, new C2643a(cls13, null));
        objectReaderProvider.m7403z(String.class, cls9, new C2643a(cls9, null));
        objectReaderProvider.m7403z(String.class, cls11, new C2643a(cls11, null));
        objectReaderProvider.m7403z(String.class, cls7, new C2643a(cls7, null));
        objectReaderProvider.m7403z(String.class, cls5, new C2643a(cls5, null));
        objectReaderProvider.m7403z(String.class, Number.class, new C2643a(cls7, null));
        objectReaderProvider.m7403z(String.class, Collection.class, new C2643a(Collection.class, null));
        objectReaderProvider.m7403z(String.class, List.class, new C2643a(List.class, null));
        objectReaderProvider.m7403z(String.class, JSONArray.class, new C2643a(JSONArray.class, null));
        objectReaderProvider.m7403z(cls2, cls3, new Function() { // from class: com.alibaba.fastjson2.reader.i4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3417c5.m7450t(obj);
            }
        });
        objectReaderProvider.m7403z(cls11, a1.g.a(), new Function() { // from class: com.alibaba.fastjson2.reader.j4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3417c5.m7443m(obj);
            }
        });
        objectReaderProvider.m7403z(String.class, UUID.class, new Function() { // from class: com.alibaba.fastjson2.reader.k4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3417c5.m7444n(obj);
            }
        });
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public a mo6457b() {
        return this.f6301b;
    }

    /* renamed from: y */
    public final void m7456y(final C7863a c7863a, final Class<?> cls, final Annotation annotation, Class<? extends Annotation> cls2) {
        BeanUtils.m7796f(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.e4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C3417c5.m7437g(annotation, c7863a, cls, (Method) obj);
            }
        });
    }

    public C3417c5(ObjectReaderProvider objectReaderProvider) {
        this.f6300a = objectReaderProvider;
    }

    /* renamed from: g */
    public static /* synthetic */ void m7437g(Annotation annotation, C7863a c7863a, Class cls, Method method) {
        try {
            String name = method.getName();
            int iHashCode = name.hashCode();
            if (iHashCode != 2068281583) {
                if (iHashCode == 2092901112 && name.equals("withPrefix")) {
                    String str = (String) method.invoke(annotation, null);
                    if (!str.isEmpty()) {
                        c7863a.f24493e = str;
                        return;
                    }
                    return;
                }
                return;
            }
            if (name.equals("buildMethod")) {
                c7863a.f24492d = BeanUtils.m7800h(cls, (String) method.invoke(annotation, null));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    public static /* synthetic */ InetAddress m7438h(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e10) {
            throw new JSONException("create address error", e10);
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m7442l(Annotation annotation, C7863a c7863a, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    c7863a.f24499k = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    public static /* synthetic */ void m7447q(Annotation annotation, C7863a c7863a, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    c7863a.f24499k = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: s */
    public static /* synthetic */ void m7449s(Annotation annotation, C7863a c7863a, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, null);
                if (strArr.length != 0) {
                    c7863a.f24499k = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: A */
    public final void m7454A(final C7863a c7863a, Class<?> cls, Method method) throws NoSuchMethodException, SecurityException {
        Annotation[] annotationArrM7831f = C3712c.m7831f(method);
        int length = annotationArrM7831f.length;
        int i9 = 0;
        Method declaredMethod = null;
        InterfaceC7797c interfaceC7797c = null;
        boolean z9 = false;
        while (i9 < length) {
            final Annotation annotation = annotationArrM7831f[i9];
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            InterfaceC7797c interfaceC7797c2 = (InterfaceC7797c) C3712c.m7826a(annotation, InterfaceC7797c.class);
            if (interfaceC7797c2 != annotation) {
                String name = clsAnnotationType.getName();
                if (!name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                    if (name.equals("m0.a")) {
                        BeanUtils.m7796f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.f4
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                C3417c5.m7447q(annotation, c7863a, (Method) obj);
                            }
                        });
                        z9 = true;
                    }
                } else if (C3359l.m7335u()) {
                    BeanUtils.m7796f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.g4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            C3417c5.m7442l(annotation, c7863a, (Method) obj);
                        }
                    });
                    z9 = true;
                }
            }
            i9++;
            interfaceC7797c = interfaceC7797c2;
        }
        if (interfaceC7797c != null) {
            String[] strArrParameterNames = interfaceC7797c.parameterNames();
            if (strArrParameterNames.length != 0) {
                c7863a.f24499k = strArrParameterNames;
            }
            z9 = true;
        }
        if (z9) {
            try {
                declaredMethod = cls.getDeclaredMethod(method.getName(), method.getParameterTypes());
            } catch (NoSuchMethodException unused) {
            }
            if (declaredMethod != null) {
                c7863a.f24498j = declaredMethod;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7457z(final C7863a c7863a, Class<?> cls, Constructor constructor) throws NoSuchMethodException, SecurityException {
        Constructor<?> declaredConstructor;
        String name;
        boolean z9 = false;
        for (final Annotation annotation : C3712c.m7831f(constructor)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            InterfaceC7797c interfaceC7797c = (InterfaceC7797c) C3712c.m7826a(annotation, InterfaceC7797c.class);
            if (interfaceC7797c != null) {
                String[] strArrParameterNames = interfaceC7797c.parameterNames();
                if (strArrParameterNames.length != 0) {
                    c7863a.f24499k = strArrParameterNames;
                }
                if (interfaceC7797c != annotation) {
                    z9 = true;
                    name = clsAnnotationType.getName();
                    if (name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                        if (name.equals("m0.a")) {
                            BeanUtils.m7796f(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.d4
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    C3417c5.m7449s(annotation, c7863a, (Method) obj);
                                }
                            });
                        }
                    } else if (C3359l.m7335u()) {
                    }
                }
                z9 = true;
            } else {
                name = clsAnnotationType.getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonCreator")) {
                }
            }
        }
        if (z9) {
            try {
                declaredConstructor = cls.getDeclaredConstructor(constructor.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                c7863a.f24496h = declaredConstructor;
            }
        }
    }

    /* renamed from: k */
    public static /* synthetic */ Object m7441k(Object obj) {
        return obj;
    }

    /* renamed from: t */
    public static /* synthetic */ Object m7450t(Object obj) {
        return obj;
    }
}
