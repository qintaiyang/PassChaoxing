package p1035w1;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.C3842a0;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.C3893n;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4008i;
import com.alibaba.fastjson2.reader.C4019j;
import com.alibaba.fastjson2.reader.C4088p2;
import com.alibaba.fastjson2.reader.C4110r2;
import com.alibaba.fastjson2.reader.C4132t2;
import com.alibaba.fastjson2.reader.C4166w3;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4238c;
import com.alibaba.fastjson2.util.C4241d0;
import com.alibaba.fastjson2.util.C4249h0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.InterfaceC4240d;
import com.umeng.analytics.pro.C30777bt;
import com.vivo.push.PushClientConstants;
import hk.C33666o;
import io.noties.markwon.ext.latex.C34207e;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import p002a1.C0027e;
import p002a1.C0029f;
import p002a1.C0031g;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.C40939f3;
import p1106y0.InterfaceC41502a;
import p1106y0.InterfaceC41505d;
import p1106y0.InterfaceC41506e;
import p1141z0.C41819a;
import p1141z0.C41821c;
import p642i1.C33759h;
import p642i1.InterfaceC33758g;
import p642i1.InterfaceC33760i;
import p773n1.C37842a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40939f3 implements InterfaceC33760i {

    /* renamed from: c */
    public static C41018p2 f148936c;

    /* renamed from: a */
    public final C40917c7 f148937a;

    /* renamed from: b */
    public final c f148938b = new c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w1.f3$c */
    public class c implements InterfaceC33758g {
        /* renamed from: l */
        public final void m166100l(C41821c c41821c, Enum[] enumArr) {
            for (Enum r02 : enumArr) {
                String strName = r02.name();
                strName.getClass();
                switch (strName) {
                    case "WriteNullNumberAsZero":
                        c41821c.f151798e |= JSONWriter.Feature.WriteNullNumberAsZero.mask;
                        break;
                    case "IgnoreErrorGetter":
                        c41821c.f151798e |= JSONWriter.Feature.IgnoreErrorGetter.mask;
                        break;
                    case "UseISO8601DateFormat":
                        c41821c.f151795b = "iso8601";
                        break;
                    case "WriteBigDecimalAsPlain":
                        c41821c.f151798e |= JSONWriter.Feature.WriteBigDecimalAsPlain.mask;
                        break;
                    case "WriteEnumUsingToString":
                        c41821c.f151798e |= JSONWriter.Feature.WriteEnumUsingToString.mask;
                        break;
                    case "BrowserCompatible":
                        c41821c.f151798e |= JSONWriter.Feature.BrowserCompatible.mask;
                        break;
                    case "WriteNullStringAsEmpty":
                        c41821c.f151798e |= JSONWriter.Feature.WriteNullStringAsEmpty.mask;
                        break;
                    case "NotWriteRootClassName":
                        c41821c.f151798e |= JSONWriter.Feature.NotWriteRootClassName.mask;
                        break;
                    case "WriteNullListAsEmpty":
                        c41821c.f151798e |= JSONWriter.Feature.WriteNullListAsEmpty.mask;
                        break;
                    case "WriteNonStringValueAsString":
                        c41821c.f151798e |= JSONWriter.Feature.WriteNonStringValueAsString.mask;
                        break;
                    case "WriteNullBooleanAsFalse":
                        c41821c.f151798e |= JSONWriter.Feature.WriteNullBooleanAsFalse.mask;
                        break;
                    case "WriteClassName":
                        c41821c.f151798e |= JSONWriter.Feature.WriteClassName.mask;
                        break;
                    case "WriteMapNullValue":
                        c41821c.f151798e |= JSONWriter.Feature.WriteNulls.mask;
                        break;
                }
            }
        }

        /* renamed from: o */
        public final void m166103o(C41821c c41821c, Annotation[] annotationArr) throws SecurityException {
            for (Annotation annotation : annotationArr) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC41505d interfaceC41505d = (InterfaceC41505d) C4238c.m11108a(annotation, InterfaceC41505d.class);
                if (C3893n.m10636a(interfaceC41505d)) {
                    m166101m(c41821c, interfaceC41505d);
                } else {
                    boolean zM10617u = C3885l.m10617u();
                    String name = clsAnnotationType.getName();
                    if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (zM10617u) {
                            BeanUtils.m11062U(c41821c, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                        if (zM10617u) {
                            c41821c.f151798e |= C41821c.f151788o;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                        if (zM10617u) {
                            c41821c.f151798e |= C41821c.f151789p;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                        if (zM10617u) {
                            m166106r(c41821c, annotation);
                        }
                    } else if (name.equals("java.beans.Transient")) {
                        c41821c.f151804k = true;
                    } else if (name.equals("m0.b")) {
                        m166104p(c41821c, annotation);
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue") && zM10617u) {
                        c41821c.f151798e |= C41821c.f151790q;
                    }
                }
            }
        }

        public c() {
        }

        @Override // p642i1.InterfaceC33758g
        /* renamed from: a */
        public void mo136708a(final C41819a c41819a, Class cls) throws SecurityException {
            long j11;
            Class cls2;
            Class superclass = cls.getSuperclass();
            if (superclass != Object.class && superclass != null) {
                mo136708a(c41819a, superclass);
            }
            Annotation[] annotationArrM11112e = C4238c.m11112e(cls);
            int length = annotationArrM11112e.length;
            InterfaceC41506e interfaceC41506e = null;
            final Annotation annotation = null;
            int i11 = 0;
            while (true) {
                j11 = C41821c.f151793t;
                if (i11 >= length) {
                    break;
                }
                Annotation annotation2 = annotationArrM11112e[i11];
                Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
                InterfaceC41506e interfaceC41506e2 = (InterfaceC41506e) C4238c.m11108a(annotation2, InterfaceC41506e.class);
                if (interfaceC41506e2 != annotation2) {
                    if (clsAnnotationType == InterfaceC41502a.class) {
                        c41819a.f151761m = C41821c.f151793t | c41819a.f151761m;
                        String strWriter = ((InterfaceC41502a) annotation2).writer();
                        if (!strWriter.isEmpty()) {
                            c41819a.f151747B = strWriter;
                        }
                    } else {
                        boolean zM10617u = C3885l.m10617u();
                        String name = clsAnnotationType.getName();
                        if (name.equals("com.fasterxml.jackson.annotation.JsonPropertyOrder")) {
                            if (zM10617u) {
                                m166107s(c41819a, annotation2);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                            if (zM10617u) {
                                m166108t(c41819a, annotation2);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                            if (zM10617u) {
                                m166109u(c41819a, annotation2);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnoreProperties")) {
                            if (zM10617u) {
                                m166105q(c41819a, annotation2);
                            }
                        } else if (name.equals("kotlin.Metadata")) {
                            c41819a.f151768t = true;
                            BeanUtils.m11045D(cls, c41819a);
                            c41819a.f151759k = BeanUtils.m11046E(cls);
                        } else if (name.equals("m0.d")) {
                            annotation = annotation2;
                        }
                    }
                }
                i11++;
                interfaceC41506e = interfaceC41506e2;
            }
            if (interfaceC41506e == null && (cls2 = C40939f3.this.f148937a.f148878c.get(cls)) != null) {
                c41819a.f151767s = true;
                Annotation[] annotationArrM11112e2 = C4238c.m11112e(cls2);
                int length2 = annotationArrM11112e2.length;
                int i12 = 0;
                while (i12 < length2) {
                    Annotation annotation3 = annotationArrM11112e2[i12];
                    Class<? extends Annotation> clsAnnotationType2 = annotation3.annotationType();
                    long j12 = j11;
                    InterfaceC41506e interfaceC41506e3 = (InterfaceC41506e) C4238c.m11108a(annotation3, InterfaceC41506e.class);
                    if (interfaceC41506e3 != annotation3) {
                        if (clsAnnotationType2 == InterfaceC41502a.class) {
                            c41819a.f151761m |= j12;
                            String strWriter2 = ((InterfaceC41502a) annotation3).writer();
                            if (!strWriter2.isEmpty()) {
                                c41819a.f151747B = strWriter2;
                            }
                        } else if (clsAnnotationType2.getName().equals("m0.d")) {
                            annotation = annotation3;
                        }
                    }
                    i12++;
                    interfaceC41506e = interfaceC41506e3;
                    j11 = j12;
                }
            }
            if (interfaceC41506e != null) {
                Class<?>[] clsArrSeeAlso = interfaceC41506e.seeAlso();
                if (clsArrSeeAlso.length != 0) {
                    c41819a.f151754f = clsArrSeeAlso;
                }
                String strTypeKey = interfaceC41506e.typeKey();
                if (!strTypeKey.isEmpty()) {
                    c41819a.f151749a = strTypeKey;
                }
                String strTypeName = interfaceC41506e.typeName();
                if (!strTypeName.isEmpty()) {
                    c41819a.f151750b = strTypeName;
                }
                for (JSONWriter.Feature feature : interfaceC41506e.serializeFeatures()) {
                    c41819a.f151761m |= feature.mask;
                }
                c41819a.f151763o = interfaceC41506e.naming().name();
                String[] strArrIgnores = interfaceC41506e.ignores();
                if (strArrIgnores.length > 0) {
                    c41819a.f151764p = strArrIgnores;
                }
                String[] strArrIncludes = interfaceC41506e.includes();
                if (strArrIncludes.length > 0) {
                    c41819a.f151766r = strArrIncludes;
                }
                String[] strArrOrders = interfaceC41506e.orders();
                if (strArrOrders.length > 0) {
                    c41819a.f151765q = strArrOrders;
                }
                Class<?> clsSerializer = interfaceC41506e.serializer();
                if (InterfaceC41010o2.class.isAssignableFrom(clsSerializer)) {
                    c41819a.f151769u = clsSerializer;
                }
                Class<? extends InterfaceC0040o>[] clsArrSerializeFilters = interfaceC41506e.serializeFilters();
                if (clsArrSerializeFilters.length != 0) {
                    c41819a.f151771w = clsArrSerializeFilters;
                }
                String str = interfaceC41506e.format();
                if (!str.isEmpty()) {
                    c41819a.f151773y = str;
                }
                String strLocale = interfaceC41506e.locale();
                if (!strLocale.isEmpty()) {
                    String[] strArrSplit = strLocale.split("_");
                    if (strArrSplit.length == 2) {
                        c41819a.f151774z = new Locale(strArrSplit[0], strArrSplit[1]);
                    }
                }
                if (!interfaceC41506e.alphabetic()) {
                    c41819a.f151746A = false;
                }
                if (interfaceC41506e.writeEnumAsJavaBean()) {
                    c41819a.f151762n = true;
                }
            } else if (annotation != null) {
                BeanUtils.m11078f(annotation.annotationType(), new Consumer() { // from class: w1.j3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        BeanUtils.m11061T(c41819a, annotation, (Method) obj);
                    }
                });
            }
            Class[] clsArr = c41819a.f151754f;
            if (clsArr == null || clsArr.length == 0) {
                return;
            }
            for (Class cls3 : clsArr) {
                if (cls3 == cls) {
                    c41819a.f151750b = cls.getSimpleName();
                }
            }
        }

        @Override // p642i1.InterfaceC33758g
        /* renamed from: b */
        public void mo136709b(C41819a c41819a, C41821c c41821c, final Class cls, Method method) throws NoSuchMethodException, SecurityException {
            final C41819a c41819a2;
            final C41821c c41821c2;
            final String str;
            String str2;
            Method declaredMethod;
            Class cls2 = C40939f3.this.f148937a.f148878c.get(cls);
            String name = method.getName();
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
                } catch (Exception unused) {
                    declaredMethod = null;
                }
                if (declaredMethod != null) {
                    mo136709b(c41819a, c41821c, cls2, declaredMethod);
                }
            }
            if (C40939f3.this.f148937a.f148878c.get(method.getReturnType()) != null) {
                c41821c.f151803j = true;
            }
            m166103o(c41821c, C4238c.m11113f(method));
            int i11 = 0;
            if (cls.getName().startsWith("java.lang") || BeanUtils.m11057P(cls)) {
                c41819a2 = c41819a;
                c41821c2 = c41821c;
            } else {
                final String strM11051J = BeanUtils.m11051J(method, null);
                char cCharAt = strM11051J.charAt(0);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    char[] charArray = strM11051J.toCharArray();
                    charArray[0] = (char) (cCharAt + C34207e.f129636e);
                    str2 = new String(charArray);
                } else if (cCharAt < 'a' || cCharAt > 'z' || strM11051J.length() <= 2 || strM11051J.charAt(1) != '_') {
                    str = null;
                    c41819a2 = c41819a;
                    c41821c2 = c41821c;
                    BeanUtils.m11094q(cls, new Consumer() { // from class: w1.i3
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) throws NoSuchFieldException, SecurityException {
                            C40939f3.c.m166099k(this.f148974a, strM11051J, str, c41821c2, c41819a2, cls, (Field) obj);
                        }
                    });
                } else {
                    char[] charArray2 = strM11051J.toCharArray();
                    charArray2[0] = (char) (cCharAt - ' ');
                    str2 = new String(charArray2);
                }
                str = str2;
                c41819a2 = c41819a;
                c41821c2 = c41821c;
                BeanUtils.m11094q(cls, new Consumer() { // from class: w1.i3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws NoSuchFieldException, SecurityException {
                        C40939f3.c.m166099k(this.f148974a, strM11051J, str, c41821c2, c41819a2, cls, (Field) obj);
                    }
                });
            }
            if (!c41819a2.f151768t || c41819a2.f151756h == null || c41819a2.f151759k == null) {
                return;
            }
            String strM11051J2 = BeanUtils.m11051J(method, null);
            while (true) {
                String[] strArr = c41819a2.f151759k;
                if (i11 >= strArr.length) {
                    return;
                }
                if (strM11051J2.equals(strArr[i11])) {
                    m166103o(c41821c2, c41819a2.f151756h.getParameterAnnotations()[i11]);
                    return;
                }
                i11++;
            }
        }

        @Override // p642i1.InterfaceC33758g
        /* renamed from: c */
        public void mo136710c(C41819a c41819a, C41821c c41821c, Class cls, Field field) throws NoSuchFieldException, SecurityException {
            Field declaredField;
            Class cls2 = C40939f3.this.f148937a.f148878c.get(cls);
            InterfaceC41505d interfaceC41505d = null;
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredField = cls2.getDeclaredField(field.getName());
                } catch (Exception unused) {
                    declaredField = null;
                }
                if (declaredField != null) {
                    mo136710c(c41819a, c41821c, cls2, declaredField);
                }
            }
            if (C40939f3.this.f148937a.f148878c.get(field.getType()) != null) {
                c41821c.f151803j = true;
            }
            if (Modifier.isTransient(field.getModifiers())) {
                c41821c.f151799f = true;
            }
            Annotation[] annotationArrM11113f = C4238c.m11113f(field);
            for (Annotation annotation : annotationArrM11113f) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                if (interfaceC41505d != null || (interfaceC41505d = (InterfaceC41505d) C4238c.m11108a(annotation, InterfaceC41505d.class)) != annotation) {
                    String name = clsAnnotationType.getName();
                    boolean zM10617u = C3885l.m10617u();
                    if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (zM10617u) {
                            BeanUtils.m11062U(c41821c, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                        if (zM10617u) {
                            c41821c.f151798e |= C41821c.f151788o;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                        if (zM10617u) {
                            c41821c.f151798e |= C41821c.f151789p;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                        if (zM10617u) {
                            m166106r(c41821c, annotation);
                        }
                    } else if (name.equals("m0.b")) {
                        m166104p(c41821c, annotation);
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue") && zM10617u) {
                        c41821c.f151798e = C41821c.f151790q | c41821c.f151798e;
                    }
                }
            }
            if (interfaceC41505d == null) {
                return;
            }
            m166101m(c41821c, interfaceC41505d);
            Class<?> clsWriteUsing = interfaceC41505d.writeUsing();
            if (InterfaceC41010o2.class.isAssignableFrom(clsWriteUsing)) {
                c41821c.f151801h = clsWriteUsing;
            }
            Class<?> clsSerializeUsing = interfaceC41505d.serializeUsing();
            if (InterfaceC41010o2.class.isAssignableFrom(clsSerializeUsing)) {
                c41821c.f151801h = clsSerializeUsing;
            }
            if (interfaceC41505d.jsonDirect()) {
                c41821c.f151798e |= C41821c.f151790q;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* renamed from: d */
        public static /* synthetic */ void m166092d(c cVar, Annotation annotation, C41821c c41821c, Method method) {
            cVar.getClass();
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                switch (name.hashCode()) {
                    case -1371565692:
                        if (name.equals("serializeUsing")) {
                            Class<?> cls = (Class) objInvoke;
                            if (InterfaceC41010o2.class.isAssignableFrom(cls)) {
                                c41821c.f151801h = cls;
                                break;
                            }
                        }
                        break;
                    case -1268779017:
                        if (name.equals("format")) {
                            cVar.m166102n(c41821c, (String) objInvoke);
                            break;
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
                    case -987658292:
                        if (name.equals("unwrapped") && ((Boolean) objInvoke).booleanValue()) {
                            c41821c.f151798e |= C41821c.f151789p;
                            break;
                        }
                        break;
                    case -940893828:
                        if (name.equals("serialzeFeatures")) {
                            cVar.m166100l(c41821c, (Enum[]) objInvoke);
                            break;
                        }
                        break;
                    case -659125328:
                        if (name.equals("defaultValue")) {
                            String str = (String) objInvoke;
                            if (!str.isEmpty()) {
                                c41821c.f151805l = str;
                                break;
                            }
                        }
                        break;
                    case -573479200:
                        if (name.equals("serialize") && !((Boolean) objInvoke).booleanValue()) {
                            c41821c.f151799f = true;
                            break;
                        }
                        break;
                    case 3373707:
                        if (name.equals("name")) {
                            String str2 = (String) objInvoke;
                            if (!str2.isEmpty()) {
                                c41821c.f151794a = str2;
                                break;
                            }
                        }
                        break;
                    case 12396273:
                        if (name.equals("jsonDirect") && ((Boolean) objInvoke).booleanValue()) {
                            c41821c.f151798e |= C41821c.f151790q;
                            break;
                        }
                        break;
                    case 102727412:
                        if (name.equals("label")) {
                            String str3 = (String) objInvoke;
                            if (!str3.isEmpty()) {
                                c41821c.f151796c = str3;
                                break;
                            }
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: f */
        public static /* synthetic */ void m166094f(Annotation annotation, C41819a c41819a, Method method) {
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
        public static /* synthetic */ void m166095g(Annotation annotation, C41819a c41819a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        c41819a.f151764p = strArr;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: h */
        public static /* synthetic */ void m166096h(Annotation annotation, C41819a c41819a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        c41819a.f151765q = strArr;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: i */
        public static /* synthetic */ void m166097i(Annotation annotation, C41819a c41819a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == -993141291 && name.equals("property")) {
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        c41819a.f151749a = str;
                        c41819a.f151761m |= JSONWriter.Feature.WriteClassName.mask;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: j */
        public static /* synthetic */ void m166098j(Annotation annotation, C41821c c41821c, Method method) {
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
                    if (strName.hashCode() == -121606100 && strName.equals("WRITE_ONLY")) {
                        c41821c.f151799f = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: k */
        public static /* synthetic */ void m166099k(c cVar, String str, String str2, C41821c c41821c, C41819a c41819a, Class cls, Field field) throws NoSuchFieldException, SecurityException {
            cVar.getClass();
            String name = field.getName();
            if (name.equals(str) || (str2 != null && name.equals(str2))) {
                c41821c.f151798e |= 4503599627370496L;
                int modifiers = field.getModifiers();
                if (!Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                    cVar.mo136710c(c41819a, c41821c, cls, field);
                }
            }
        }

        /* renamed from: m */
        public final void m166101m(C41821c c41821c, InterfaceC41505d interfaceC41505d) {
            String strName = interfaceC41505d.name();
            if (!strName.isEmpty()) {
                c41821c.f151794a = strName;
            }
            String strDefaultValue = interfaceC41505d.defaultValue();
            if (!strDefaultValue.isEmpty()) {
                c41821c.f151805l = strDefaultValue;
            }
            m166102n(c41821c, interfaceC41505d.format());
            String strLabel = interfaceC41505d.label();
            if (!strLabel.isEmpty()) {
                c41821c.f151796c = strLabel;
            }
            if (!c41821c.f151799f) {
                c41821c.f151799f = !interfaceC41505d.serialize();
            }
            if (interfaceC41505d.unwrapped()) {
                c41821c.f151798e |= C41821c.f151789p;
            }
            for (JSONWriter.Feature feature : interfaceC41505d.serializeFeatures()) {
                c41821c.f151798e |= feature.mask;
            }
            int iOrdinal = interfaceC41505d.ordinal();
            if (iOrdinal != 0) {
                c41821c.f151797d = iOrdinal;
            }
            if (interfaceC41505d.value()) {
                c41821c.f151798e |= C41821c.f151788o;
            }
            if (interfaceC41505d.jsonDirect()) {
                c41821c.f151798e |= C41821c.f151790q;
            }
        }

        /* renamed from: n */
        public final void m166102n(C41821c c41821c, String str) {
            if (!str.isEmpty()) {
                String strTrim = str.trim();
                if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                    strTrim = strTrim.replaceAll(ExifInterface.GPS_DIRECTION_TRUE, "'T'");
                }
                if (!strTrim.isEmpty()) {
                    c41821c.f151795b = strTrim;
                }
            }
        }

        /* renamed from: p */
        public final void m166104p(final C41821c c41821c, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: w1.g3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C40939f3.c.m166092d(this.f148952a, annotation, c41821c, (Method) obj);
                }
            });
        }

        /* renamed from: q */
        public final void m166105q(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: w1.h3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C40939f3.c.m166095g(annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: r */
        public final void m166106r(final C41821c c41821c, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: w1.n3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C40939f3.c.m166098j(annotation, c41821c, (Method) obj);
                }
            });
        }

        /* renamed from: s */
        public final void m166107s(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: w1.l3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C40939f3.c.m166096h(annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: t */
        public final void m166108t(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: w1.k3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C40939f3.c.m166097i(annotation, c41819a, (Method) obj);
                }
            });
        }

        /* renamed from: u */
        public final void m166109u(final C41819a c41819a, final Annotation annotation) throws SecurityException {
            BeanUtils.m11078f(annotation.getClass(), new Consumer() { // from class: w1.m3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C40939f3.c.m166094f(annotation, c41819a, (Method) obj);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w1.f3$a */
    public static abstract class a<T> implements InterfaceC41010o2<T> {
        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: H */
        public void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            mo9787c(jSONWriter, obj, null, null, 0L);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: z */
        public void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            mo9791m(jSONWriter, obj, null, null, 0L);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: C */
        public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: E */
        public /* synthetic */ AbstractC40927e mo9778E(String str) {
            return C40903b2.m166000c(this, str);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: F */
        public /* synthetic */ boolean mo9779F(JSONWriter jSONWriter) {
            return C40903b2.m166002e(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: G */
        public /* synthetic */ boolean mo9780G(JSONWriter jSONWriter) {
            return C40903b2.m166013p(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: J */
        public /* synthetic */ List mo9782J() {
            return C40903b2.m166001d(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: M */
        public /* synthetic */ void mo9783M(InterfaceC0047v interfaceC0047v) {
            C40903b2.m166004g(this, interfaceC0047v);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: N */
        public /* synthetic */ AbstractC40927e mo9784N(long j11) {
            return C40903b2.m165999b(this, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: R */
        public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
            C40903b2.m166003f(this, interfaceC0040o);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: h */
        public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
            C40903b2.m166007j(this, interfaceC0032g0);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: j */
        public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
            C40903b2.m166006i(this, interfaceC0050y);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: l */
        public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166014q(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public /* synthetic */ void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166012o(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: o */
        public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
            C40903b2.m166005h(this, interfaceC0049x);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: t */
        public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166010m(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: y */
        public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166008k(this, jSONWriter, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w1.f3$b */
    public static class b implements InterfaceC41010o2 {

        /* renamed from: b */
        public static final b f148939b = new b();

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: C */
        public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: E */
        public /* synthetic */ AbstractC40927e mo9778E(String str) {
            return C40903b2.m166000c(this, str);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: F */
        public /* synthetic */ boolean mo9779F(JSONWriter jSONWriter) {
            return C40903b2.m166002e(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: G */
        public /* synthetic */ boolean mo9780G(JSONWriter jSONWriter) {
            return C40903b2.m166013p(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: H */
        public /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166009l(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: J */
        public /* synthetic */ List mo9782J() {
            return C40903b2.m166001d(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: M */
        public /* synthetic */ void mo9783M(InterfaceC0047v interfaceC0047v) {
            C40903b2.m166004g(this, interfaceC0047v);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: N */
        public /* synthetic */ AbstractC40927e mo9784N(long j11) {
            return C40903b2.m165999b(this, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: R */
        public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
            C40903b2.m166003f(this, interfaceC0040o);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: h */
        public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
            C40903b2.m166007j(this, interfaceC0032g0);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: j */
        public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
            C40903b2.m166006i(this, interfaceC0050y);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: l */
        public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166014q(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public /* synthetic */ void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166012o(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: o */
        public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
            C40903b2.m166005h(this, interfaceC0049x);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: t */
        public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166010m(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: y */
        public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166008k(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: z */
        public /* synthetic */ void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166011n(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        }
    }

    @Override // p642i1.InterfaceC33760i
    /* renamed from: a */
    public C40917c7 mo9772a() {
        return this.f148937a;
    }

    @Override // p642i1.InterfaceC33760i
    /* renamed from: b */
    public InterfaceC33758g mo9773b() {
        return this.f148938b;
    }

    @Override // p642i1.InterfaceC33760i
    /* renamed from: d */
    public InterfaceC41010o2 mo9775d(Type type, Class cls) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Type type2 = type;
        if (type2 == String.class) {
            return C41070v6.f149210b;
        }
        Class clsM11195k = cls == null ? type2 instanceof Class ? (Class) type2 : C4271s0.m11195k(type2) : cls;
        String name = clsM11195k.getName();
        InterfaceC41010o2 interfaceC41010o2M166091f = m166091f(name, clsM11195k);
        if (interfaceC41010o2M166091f != null) {
            return interfaceC41010o2M166091f;
        }
        if (!name.equals("java.util.regex.Pattern")) {
            if (!name.equals("com.google.common.collect.AbstractMapBasedMultimap$WrappedSet")) {
                if (name.equals("com.fasterxml.jackson.databind.node.ObjectNode")) {
                    return C41094y6.f149235d;
                }
                if (name.equals("org.javamoney.moneta.internal.JDKCurrencyAdapter")) {
                    return C41094y6.f149234c;
                }
                if (!name.equals("org.apache.commons.lang3.tuple.MutablePair")) {
                    if (name.equals("org.javamoney.moneta.Money")) {
                        return C37842a.m155670d();
                    }
                    if (!name.equals("org.apache.commons.lang3.tuple.Pair")) {
                        if (!name.equals("net.sf.json.JSONNull")) {
                            if (name.equals("org.javamoney.moneta.spi.DefaultNumberValue")) {
                                return C37842a.m155672f();
                            }
                            if (!name.equals("java.net.Inet6Address")) {
                                if (!name.equals("org.apache.commons.lang3.tuple.ImmutablePair")) {
                                    if (!name.equals("java.net.Inet4Address")) {
                                        if (!name.equals("com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList")) {
                                            if (!name.equals("java.text.SimpleDateFormat") && !name.equals("java.net.InetSocketAddress")) {
                                                if (type2 instanceof ParameterizedType) {
                                                    ParameterizedType parameterizedType = (ParameterizedType) type2;
                                                    Type rawType = parameterizedType.getRawType();
                                                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                                                    if (rawType == List.class || rawType == ArrayList.class) {
                                                        if (actualTypeArguments.length == 1 && actualTypeArguments[0] == String.class) {
                                                            return C40933e5.f148932b;
                                                        }
                                                        type2 = rawType;
                                                    }
                                                }
                                                if (type2 == LinkedList.class) {
                                                    return C40915c5.f148854i;
                                                }
                                                if (type2 == ArrayList.class || type2 == List.class || List.class.isAssignableFrom(clsM11195k)) {
                                                    return C40915c5.f148854i;
                                                }
                                                if (Collection.class.isAssignableFrom(clsM11195k)) {
                                                    return C40964i4.f148980d;
                                                }
                                                if (Map.class.isAssignableFrom(clsM11195k)) {
                                                    return C40989l5.m166120a(clsM11195k);
                                                }
                                                if (Map.Entry.class.isAssignableFrom(clsM11195k)) {
                                                    String name2 = clsM11195k.getName();
                                                    if (!"org.apache.commons.lang3.tuple.ImmutablePair".equals(name2) && !"org.apache.commons.lang3.tuple.MutablePair".equals(name2)) {
                                                        return C40997m5.f149067b;
                                                    }
                                                }
                                                if (type2 == Integer.class) {
                                                    return C41052t4.f149177b;
                                                }
                                                if (type2 == AtomicInteger.class) {
                                                    return C41067v3.f149203c;
                                                }
                                                if (type2 == Byte.class) {
                                                    return C41100z4.f149243b;
                                                }
                                                if (type2 == Short.class) {
                                                    return C41036r4.f149168b;
                                                }
                                                if (type2 == Long.class) {
                                                    return C41076w4.f149216c;
                                                }
                                                if (type2 == AtomicLong.class) {
                                                    return C41083x3.f149221c;
                                                }
                                                if (type2 == AtomicReference.class) {
                                                    return C41099z3.f149241c;
                                                }
                                                if (type2 == Float.class) {
                                                    return C41012o4.f149098b;
                                                }
                                                if (type2 == Double.class) {
                                                    return C40988l4.f149031b;
                                                }
                                                if (type2 == BigInteger.class) {
                                                    return C41011o3.f149096c;
                                                }
                                                if (type2 == BigDecimal.class) {
                                                    return C40896a4.f148820b;
                                                }
                                                if (type2 == BitSet.class) {
                                                    return C40905b4.f148834b;
                                                }
                                                if (type2 == C4088p2.m10956a()) {
                                                    return C41030q6.f149157b;
                                                }
                                                if (type2 == C4110r2.m10967a()) {
                                                    return C41062u6.f149200b;
                                                }
                                                if (type2 == C4132t2.m10971a()) {
                                                    return C40998m6.f149068b;
                                                }
                                                if (type2 == C4019j.m10860a()) {
                                                    return C40966i6.f148987f;
                                                }
                                                if (type2 == Boolean.class) {
                                                    return C40923d4.f148894b;
                                                }
                                                if (type2 == AtomicBoolean.class) {
                                                    return C41059u3.f149196b;
                                                }
                                                if (type2 == AtomicIntegerArray.class) {
                                                    return C41075w3.f149215b;
                                                }
                                                if (type2 == AtomicLongArray.class) {
                                                    return C41091y3.f149229b;
                                                }
                                                if (type2 == Character.class) {
                                                    return C40948g4.f148955b;
                                                }
                                                if (type2 instanceof Class) {
                                                    Class<?> cls2 = (Class) type2;
                                                    if (cls2.isEnum()) {
                                                        Member memberM11042A = BeanUtils.m11042A(cls2, this.f148937a);
                                                        if (memberM11042A == null) {
                                                            Member memberM11042A2 = BeanUtils.m11042A(this.f148937a.f148878c.get(clsM11195k), this.f148937a);
                                                            if (memberM11042A2 instanceof Field) {
                                                                try {
                                                                    memberM11042A = cls2.getField(memberM11042A2.getName());
                                                                } catch (NoSuchFieldException | NoSuchMethodException unused) {
                                                                }
                                                            } else if (memberM11042A2 instanceof Method) {
                                                                memberM11042A = cls2.getMethod(memberM11042A2.getName(), null);
                                                            }
                                                        }
                                                        Member member = memberM11042A;
                                                        C41819a c41819a = new C41819a();
                                                        this.f148938b.mo136708a(c41819a, cls2);
                                                        if (!c41819a.f151762n) {
                                                            return new C41004n4(null, cls2, member, 0L);
                                                        }
                                                    }
                                                    if (TimeUnit.class.isAssignableFrom(cls2)) {
                                                        return new C41004n4(null, TimeUnit.class, null, 0L);
                                                    }
                                                    if (cls2 == boolean[].class) {
                                                        return C40914c4.f148851b;
                                                    }
                                                    if (cls2 == char[].class) {
                                                        return C40940f4.f148941b;
                                                    }
                                                    if (cls2 == StringBuffer.class || cls2 == StringBuilder.class) {
                                                        return C41094y6.f149234c;
                                                    }
                                                    if (cls2 == byte[].class) {
                                                        return C40906b5.f148835b;
                                                    }
                                                    if (cls2 == short[].class) {
                                                        return C41044s4.f149171b;
                                                    }
                                                    if (cls2 == int[].class) {
                                                        return C41068v4.f149207b;
                                                    }
                                                    if (cls2 == long[].class) {
                                                        return C41092y4.f149230b;
                                                    }
                                                    if (cls2 == float[].class) {
                                                        return C41020p4.f149137b;
                                                    }
                                                    if (cls2 == double[].class) {
                                                        return C40996m4.f149064b;
                                                    }
                                                    if (cls2 == Byte[].class) {
                                                        return C40897a5.f148821b;
                                                    }
                                                    if (cls2 == Integer[].class) {
                                                        return C41060u4.f149197b;
                                                    }
                                                    if (cls2 == Long[].class) {
                                                        return C41084x4.f149225b;
                                                    }
                                                    if (cls2 == AtomicLongArray.class) {
                                                        return C41091y3.f149229b;
                                                    }
                                                    if (String[].class == cls2) {
                                                        return C41078w6.f149220d;
                                                    }
                                                    if (Object[].class.isAssignableFrom(cls2)) {
                                                        return cls2 == Object[].class ? C41026q2.f149144f : new C41026q2(cls2.getComponentType());
                                                    }
                                                    if (cls2 == UUID.class) {
                                                        return C41102z6.f149244b;
                                                    }
                                                    if (cls2 == Locale.class) {
                                                        return C40981k5.f149019b;
                                                    }
                                                    if (cls2 == Currency.class) {
                                                        return C40972j4.f149000c;
                                                    }
                                                    if (TimeZone.class.isAssignableFrom(cls2)) {
                                                        return C41086x6.f149228b;
                                                    }
                                                    if (cls2 == URI.class || cls2 == URL.class || cls2 == File.class || C4166w3.m10984a().isAssignableFrom(cls2) || Charset.class.isAssignableFrom(cls2)) {
                                                        return C41094y6.f149234c;
                                                    }
                                                    InterfaceC41010o2 interfaceC41010o2M166091f2 = m166091f(cls2.getName(), cls2);
                                                    if (interfaceC41010o2M166091f2 != null) {
                                                        return interfaceC41010o2M166091f2;
                                                    }
                                                    C41819a c41819a2 = new C41819a();
                                                    Class clsMo10660a = this.f148937a.mo10660a(cls2);
                                                    if (clsMo10660a != null) {
                                                        this.f148938b.mo136708a(c41819a2, clsMo10660a);
                                                    }
                                                    if (Date.class.isAssignableFrom(cls2)) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40980k4.f149014o : new C40980k4(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (Calendar.class.isAssignableFrom(cls2)) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40932e4.f148931o : new C40932e4(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C4008i.m10858a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40899a7.f148824o : new C40899a7(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C41042s2.m166143a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C41093y5.f149233o : new C41093y5(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C0031g.m117a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40957h5.f148967o : new C40957h5(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C0029f.m108a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40941f5.f148944o : new C40941f5(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C0027e.m107a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40973j5.f149005o : new C40973j5(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C41034r2.m166140a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C40934e6.f148933o : new C40934e6(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (C3842a0.m10395a() == cls2) {
                                                        return (c41819a2.f151773y == null && c41819a2.f151774z == null) ? C41028q4.f149156o : new C41028q4(c41819a2.f151773y, c41819a2.f151774z);
                                                    }
                                                    if (StackTraceElement.class == cls2) {
                                                        if (f148936c == null) {
                                                            f148936c = new C41018p2(StackTraceElement.class, Arrays.asList(C40926d7.m166043d("fileName", String.class, new Function() { // from class: w1.x2
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj) {
                                                                    return ((StackTraceElement) obj).getFileName();
                                                                }
                                                            }), C40926d7.m166048i("lineNumber", new ToIntFunction() { // from class: w1.y2
                                                                @Override // java.util.function.ToIntFunction
                                                                public final int applyAsInt(Object obj) {
                                                                    return ((StackTraceElement) obj).getLineNumber();
                                                                }
                                                            }), C40926d7.m166043d(PushClientConstants.TAG_CLASS_NAME, String.class, new Function() { // from class: w1.z2
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj) {
                                                                    return ((StackTraceElement) obj).getClassName();
                                                                }
                                                            }), C40926d7.m166043d("methodName", String.class, new Function() { // from class: w1.a3
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj) {
                                                                    return ((StackTraceElement) obj).getMethodName();
                                                                }
                                                            })));
                                                        }
                                                        return f148936c;
                                                    }
                                                    if (Class.class == cls2) {
                                                        return C40956h4.f148966b;
                                                    }
                                                    if (Method.class == cls2) {
                                                        return new C41018p2(Method.class, Arrays.asList(C40926d7.m166043d("declaringClass", Class.class, new Function() { // from class: w1.b3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Method) obj).getDeclaringClass();
                                                            }
                                                        }), C40926d7.m166043d("name", String.class, new Function() { // from class: w1.c3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Method) obj).getName();
                                                            }
                                                        }), C40926d7.m166043d("parameterTypes", Class[].class, new Function() { // from class: w1.d3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Method) obj).getParameterTypes();
                                                            }
                                                        })));
                                                    }
                                                    if (Field.class == cls2) {
                                                        return new C41018p2(Method.class, Arrays.asList(C40926d7.m166043d("declaringClass", Class.class, new Function() { // from class: w1.e3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Field) obj).getDeclaringClass();
                                                            }
                                                        }), C40926d7.m166043d("name", String.class, new Function() { // from class: w1.t2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Field) obj).getName();
                                                            }
                                                        })));
                                                    }
                                                    if (ParameterizedType.class.isAssignableFrom(cls2)) {
                                                        return C40926d7.m166053n(ParameterizedType.class, C40926d7.m166043d("actualTypeArguments", Type[].class, new Function() { // from class: w1.u2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((ParameterizedType) obj).getActualTypeArguments();
                                                            }
                                                        }), C40926d7.m166043d("ownerType", Type.class, new Function() { // from class: w1.v2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((ParameterizedType) obj).getOwnerType();
                                                            }
                                                        }), C40926d7.m166043d(C33666o.f128693a0, Type.class, new Function() { // from class: w1.w2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((ParameterizedType) obj).getRawType();
                                                            }
                                                        }));
                                                    }
                                                }
                                                return null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return new InterfaceC4240d.b(clsM11195k);
            }
            return null;
        }
        return C40908b7.f148838b;
    }

    public C40939f3(C40917c7 c40917c7) {
        this.f148937a = c40917c7;
    }

    @Override // p642i1.InterfaceC33760i
    /* renamed from: c */
    public /* synthetic */ void mo9774c(C40917c7 c40917c7) {
        C33759h.m136715e(this, c40917c7);
    }

    @Override // p642i1.InterfaceC33760i
    /* renamed from: e */
    public /* synthetic */ boolean mo9776e(C41043s3 c41043s3, Class cls, List list) {
        return C33759h.m136711a(this, c41043s3, cls, list);
    }

    /* renamed from: f */
    public InterfaceC41010o2 m166091f(String str, Class cls) {
        str.getClass();
        switch (str) {
            case "org.joda.time.LocalDate":
                return C4249h0.m11156h(cls, null);
            case "org.joda.time.chrono.GregorianChronology":
                return C4249h0.m11150b(cls);
            case "java.sql.Time":
                return C4241d0.m11137d(null);
            case "org.joda.time.chrono.ISOChronology":
                return C4249h0.m11151c(cls);
            case "java.sql.Timestamp":
                return C4241d0.m11139f(cls, null);
            case "org.joda.time.LocalDateTime":
                return C4249h0.m11155g(cls, null);
            default:
                if (!C4241d0.m11140g(cls)) {
                    return null;
                }
                return C4241d0.m11134a(cls);
        }
    }
}
