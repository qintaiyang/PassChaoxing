package p379w1;

import a1.e;
import a1.f;
import a1.g;
import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.C3316a0;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.C3367n;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C3482i;
import com.alibaba.fastjson2.reader.C3493j;
import com.alibaba.fastjson2.reader.C3562p2;
import com.alibaba.fastjson2.reader.C3584r2;
import com.alibaba.fastjson2.reader.C3606t2;
import com.alibaba.fastjson2.reader.C3640w3;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3712c;
import com.alibaba.fastjson2.util.C3715d0;
import com.alibaba.fastjson2.util.C3723h0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.InterfaceC3714d;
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
import p233i1.C6015h;
import p233i1.InterfaceC6014g;
import p233i1.InterfaceC6016i;
import p283n1.C6266a;
import p379w1.C7506f3;
import p398y0.InterfaceC7795a;
import p398y0.InterfaceC7798d;
import p398y0.InterfaceC7799e;
import p408z0.C7863a;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7506f3 implements InterfaceC6016i {

    /* renamed from: c */
    public static C7585p2 f23279c;

    /* renamed from: a */
    public final C7484c7 f23280a;

    /* renamed from: b */
    public final c f23281b = new c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w1.f3$c */
    public class c implements InterfaceC6014g {
        /* renamed from: l */
        public final void m25044l(C7865c c7865c, Enum[] enumArr) {
            for (Enum r02 : enumArr) {
                String strName = r02.name();
                strName.getClass();
                switch (strName) {
                    case "WriteNullNumberAsZero":
                        c7865c.f24538e |= JSONWriter.Feature.WriteNullNumberAsZero.mask;
                        break;
                    case "IgnoreErrorGetter":
                        c7865c.f24538e |= JSONWriter.Feature.IgnoreErrorGetter.mask;
                        break;
                    case "UseISO8601DateFormat":
                        c7865c.f24535b = "iso8601";
                        break;
                    case "WriteBigDecimalAsPlain":
                        c7865c.f24538e |= JSONWriter.Feature.WriteBigDecimalAsPlain.mask;
                        break;
                    case "WriteEnumUsingToString":
                        c7865c.f24538e |= JSONWriter.Feature.WriteEnumUsingToString.mask;
                        break;
                    case "BrowserCompatible":
                        c7865c.f24538e |= JSONWriter.Feature.BrowserCompatible.mask;
                        break;
                    case "WriteNullStringAsEmpty":
                        c7865c.f24538e |= JSONWriter.Feature.WriteNullStringAsEmpty.mask;
                        break;
                    case "NotWriteRootClassName":
                        c7865c.f24538e |= JSONWriter.Feature.NotWriteRootClassName.mask;
                        break;
                    case "WriteNullListAsEmpty":
                        c7865c.f24538e |= JSONWriter.Feature.WriteNullListAsEmpty.mask;
                        break;
                    case "WriteNonStringValueAsString":
                        c7865c.f24538e |= JSONWriter.Feature.WriteNonStringValueAsString.mask;
                        break;
                    case "WriteNullBooleanAsFalse":
                        c7865c.f24538e |= JSONWriter.Feature.WriteNullBooleanAsFalse.mask;
                        break;
                    case "WriteClassName":
                        c7865c.f24538e |= JSONWriter.Feature.WriteClassName.mask;
                        break;
                    case "WriteMapNullValue":
                        c7865c.f24538e |= JSONWriter.Feature.WriteNulls.mask;
                        break;
                }
            }
        }

        /* renamed from: o */
        public final void m25047o(C7865c c7865c, Annotation[] annotationArr) {
            for (Annotation annotation : annotationArr) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                InterfaceC7798d interfaceC7798d = (InterfaceC7798d) C3712c.m7826a(annotation, InterfaceC7798d.class);
                if (C3367n.m7354a(interfaceC7798d)) {
                    m25045m(c7865c, interfaceC7798d);
                } else {
                    boolean zM7335u = C3359l.m7335u();
                    String name = clsAnnotationType.getName();
                    if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (zM7335u) {
                            BeanUtils.m7780U(c7865c, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                        if (zM7335u) {
                            c7865c.f24538e |= C7865c.f24528o;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                        if (zM7335u) {
                            c7865c.f24538e |= C7865c.f24529p;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                        if (zM7335u) {
                            m25050r(c7865c, annotation);
                        }
                    } else if (name.equals("java.beans.Transient")) {
                        c7865c.f24544k = true;
                    } else if (name.equals("m0.b")) {
                        m25048p(c7865c, annotation);
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue") && zM7335u) {
                        c7865c.f24538e |= C7865c.f24530q;
                    }
                }
            }
        }

        public c() {
        }

        @Override // p233i1.InterfaceC6014g
        /* renamed from: a */
        public void mo20270a(final C7863a c7863a, Class cls) {
            long j9;
            Class cls2;
            Class superclass = cls.getSuperclass();
            if (superclass != Object.class && superclass != null) {
                mo20270a(c7863a, superclass);
            }
            Annotation[] annotationArrM7830e = C3712c.m7830e(cls);
            int length = annotationArrM7830e.length;
            InterfaceC7799e interfaceC7799e = null;
            final Annotation annotation = null;
            int i9 = 0;
            while (true) {
                j9 = C7865c.f24533t;
                if (i9 >= length) {
                    break;
                }
                Annotation annotation2 = annotationArrM7830e[i9];
                Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
                InterfaceC7799e interfaceC7799e2 = (InterfaceC7799e) C3712c.m7826a(annotation2, InterfaceC7799e.class);
                if (interfaceC7799e2 != annotation2) {
                    if (clsAnnotationType == InterfaceC7795a.class) {
                        c7863a.f24501m = C7865c.f24533t | c7863a.f24501m;
                        String strWriter = ((InterfaceC7795a) annotation2).writer();
                        if (!strWriter.isEmpty()) {
                            c7863a.f24487B = strWriter;
                        }
                    } else {
                        boolean zM7335u = C3359l.m7335u();
                        String name = clsAnnotationType.getName();
                        if (name.equals("com.fasterxml.jackson.annotation.JsonPropertyOrder")) {
                            if (zM7335u) {
                                m25051s(c7863a, annotation2);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                            if (zM7335u) {
                                m25052t(c7863a, annotation2);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                            if (zM7335u) {
                                m25053u(c7863a, annotation2);
                            }
                        } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnoreProperties")) {
                            if (zM7335u) {
                                m25049q(c7863a, annotation2);
                            }
                        } else if (name.equals("kotlin.Metadata")) {
                            c7863a.f24508t = true;
                            BeanUtils.m7763D(cls, c7863a);
                            c7863a.f24499k = BeanUtils.m7764E(cls);
                        } else if (name.equals("m0.d")) {
                            annotation = annotation2;
                        }
                    }
                }
                i9++;
                interfaceC7799e = interfaceC7799e2;
            }
            if (interfaceC7799e == null && (cls2 = C7506f3.this.f23280a.f23221c.get(cls)) != null) {
                c7863a.f24507s = true;
                Annotation[] annotationArrM7830e2 = C3712c.m7830e(cls2);
                int length2 = annotationArrM7830e2.length;
                int i10 = 0;
                while (i10 < length2) {
                    Annotation annotation3 = annotationArrM7830e2[i10];
                    Class<? extends Annotation> clsAnnotationType2 = annotation3.annotationType();
                    long j10 = j9;
                    InterfaceC7799e interfaceC7799e3 = (InterfaceC7799e) C3712c.m7826a(annotation3, InterfaceC7799e.class);
                    if (interfaceC7799e3 != annotation3) {
                        if (clsAnnotationType2 == InterfaceC7795a.class) {
                            c7863a.f24501m |= j10;
                            String strWriter2 = ((InterfaceC7795a) annotation3).writer();
                            if (!strWriter2.isEmpty()) {
                                c7863a.f24487B = strWriter2;
                            }
                        } else if (clsAnnotationType2.getName().equals("m0.d")) {
                            annotation = annotation3;
                        }
                    }
                    i10++;
                    interfaceC7799e = interfaceC7799e3;
                    j9 = j10;
                }
            }
            if (interfaceC7799e != null) {
                Class<?>[] clsArrSeeAlso = interfaceC7799e.seeAlso();
                if (clsArrSeeAlso.length != 0) {
                    c7863a.f24494f = clsArrSeeAlso;
                }
                String strTypeKey = interfaceC7799e.typeKey();
                if (!strTypeKey.isEmpty()) {
                    c7863a.f24489a = strTypeKey;
                }
                String strTypeName = interfaceC7799e.typeName();
                if (!strTypeName.isEmpty()) {
                    c7863a.f24490b = strTypeName;
                }
                for (JSONWriter.Feature feature : interfaceC7799e.serializeFeatures()) {
                    c7863a.f24501m |= feature.mask;
                }
                c7863a.f24503o = interfaceC7799e.naming().name();
                String[] strArrIgnores = interfaceC7799e.ignores();
                if (strArrIgnores.length > 0) {
                    c7863a.f24504p = strArrIgnores;
                }
                String[] strArrIncludes = interfaceC7799e.includes();
                if (strArrIncludes.length > 0) {
                    c7863a.f24506r = strArrIncludes;
                }
                String[] strArrOrders = interfaceC7799e.orders();
                if (strArrOrders.length > 0) {
                    c7863a.f24505q = strArrOrders;
                }
                Class<?> clsSerializer = interfaceC7799e.serializer();
                if (InterfaceC7577o2.class.isAssignableFrom(clsSerializer)) {
                    c7863a.f24509u = clsSerializer;
                }
                Class<? extends o>[] clsArrSerializeFilters = interfaceC7799e.serializeFilters();
                if (clsArrSerializeFilters.length != 0) {
                    c7863a.f24511w = clsArrSerializeFilters;
                }
                String str = interfaceC7799e.format();
                if (!str.isEmpty()) {
                    c7863a.f24513y = str;
                }
                String strLocale = interfaceC7799e.locale();
                if (!strLocale.isEmpty()) {
                    String[] strArrSplit = strLocale.split("_");
                    if (strArrSplit.length == 2) {
                        c7863a.f24514z = new Locale(strArrSplit[0], strArrSplit[1]);
                    }
                }
                if (!interfaceC7799e.alphabetic()) {
                    c7863a.f24486A = false;
                }
                if (interfaceC7799e.writeEnumAsJavaBean()) {
                    c7863a.f24502n = true;
                }
            } else if (annotation != null) {
                BeanUtils.m7796f(annotation.annotationType(), new Consumer() { // from class: w1.j3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        BeanUtils.m7779T(c7863a, annotation, (Method) obj);
                    }
                });
            }
            Class[] clsArr = c7863a.f24494f;
            if (clsArr == null || clsArr.length == 0) {
                return;
            }
            for (Class cls3 : clsArr) {
                if (cls3 == cls) {
                    c7863a.f24490b = cls.getSimpleName();
                }
            }
        }

        @Override // p233i1.InterfaceC6014g
        /* renamed from: b */
        public void mo20271b(C7863a c7863a, C7865c c7865c, final Class cls, Method method) throws NoSuchMethodException, SecurityException {
            final C7863a c7863a2;
            final C7865c c7865c2;
            final String str;
            String str2;
            Method declaredMethod;
            Class cls2 = C7506f3.this.f23280a.f23221c.get(cls);
            String name = method.getName();
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
                } catch (Exception unused) {
                    declaredMethod = null;
                }
                if (declaredMethod != null) {
                    mo20271b(c7863a, c7865c, cls2, declaredMethod);
                }
            }
            if (C7506f3.this.f23280a.f23221c.get(method.getReturnType()) != null) {
                c7865c.f24543j = true;
            }
            m25047o(c7865c, C3712c.m7831f(method));
            int i9 = 0;
            if (cls.getName().startsWith("java.lang") || BeanUtils.m7775P(cls)) {
                c7863a2 = c7863a;
                c7865c2 = c7865c;
            } else {
                final String strM7769J = BeanUtils.m7769J(method, null);
                char cCharAt = strM7769J.charAt(0);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    char[] charArray = strM7769J.toCharArray();
                    charArray[0] = (char) (cCharAt + ' ');
                    str2 = new String(charArray);
                } else if (cCharAt < 'a' || cCharAt > 'z' || strM7769J.length() <= 2 || strM7769J.charAt(1) != '_') {
                    str = null;
                    c7863a2 = c7863a;
                    c7865c2 = c7865c;
                    BeanUtils.m7812q(cls, new Consumer() { // from class: w1.i3
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) throws NoSuchFieldException {
                            C7506f3.c.m25043k(this.f23317a, strM7769J, str, c7865c2, c7863a2, cls, (Field) obj);
                        }
                    });
                } else {
                    char[] charArray2 = strM7769J.toCharArray();
                    charArray2[0] = (char) (cCharAt - ' ');
                    str2 = new String(charArray2);
                }
                str = str2;
                c7863a2 = c7863a;
                c7865c2 = c7865c;
                BeanUtils.m7812q(cls, new Consumer() { // from class: w1.i3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws NoSuchFieldException {
                        C7506f3.c.m25043k(this.f23317a, strM7769J, str, c7865c2, c7863a2, cls, (Field) obj);
                    }
                });
            }
            if (!c7863a2.f24508t || c7863a2.f24496h == null || c7863a2.f24499k == null) {
                return;
            }
            String strM7769J2 = BeanUtils.m7769J(method, null);
            while (true) {
                String[] strArr = c7863a2.f24499k;
                if (i9 >= strArr.length) {
                    return;
                }
                if (strM7769J2.equals(strArr[i9])) {
                    m25047o(c7865c2, c7863a2.f24496h.getParameterAnnotations()[i9]);
                    return;
                }
                i9++;
            }
        }

        @Override // p233i1.InterfaceC6014g
        /* renamed from: c */
        public void mo20272c(C7863a c7863a, C7865c c7865c, Class cls, Field field) throws NoSuchFieldException {
            Field declaredField;
            Class cls2 = C7506f3.this.f23280a.f23221c.get(cls);
            InterfaceC7798d interfaceC7798d = null;
            if (cls2 != null && cls2 != cls) {
                try {
                    declaredField = cls2.getDeclaredField(field.getName());
                } catch (Exception unused) {
                    declaredField = null;
                }
                if (declaredField != null) {
                    mo20272c(c7863a, c7865c, cls2, declaredField);
                }
            }
            if (C7506f3.this.f23280a.f23221c.get(field.getType()) != null) {
                c7865c.f24543j = true;
            }
            if (Modifier.isTransient(field.getModifiers())) {
                c7865c.f24539f = true;
            }
            Annotation[] annotationArrM7831f = C3712c.m7831f(field);
            for (Annotation annotation : annotationArrM7831f) {
                Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                if (interfaceC7798d != null || (interfaceC7798d = (InterfaceC7798d) C3712c.m7826a(annotation, InterfaceC7798d.class)) != annotation) {
                    String name = clsAnnotationType.getName();
                    boolean zM7335u = C3359l.m7335u();
                    if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (zM7335u) {
                            BeanUtils.m7780U(c7865c, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                        if (zM7335u) {
                            c7865c.f24538e |= C7865c.f24528o;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                        if (zM7335u) {
                            c7865c.f24538e |= C7865c.f24529p;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                        if (zM7335u) {
                            m25050r(c7865c, annotation);
                        }
                    } else if (name.equals("m0.b")) {
                        m25048p(c7865c, annotation);
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue") && zM7335u) {
                        c7865c.f24538e = C7865c.f24530q | c7865c.f24538e;
                    }
                }
            }
            if (interfaceC7798d == null) {
                return;
            }
            m25045m(c7865c, interfaceC7798d);
            Class<?> clsWriteUsing = interfaceC7798d.writeUsing();
            if (InterfaceC7577o2.class.isAssignableFrom(clsWriteUsing)) {
                c7865c.f24541h = clsWriteUsing;
            }
            Class<?> clsSerializeUsing = interfaceC7798d.serializeUsing();
            if (InterfaceC7577o2.class.isAssignableFrom(clsSerializeUsing)) {
                c7865c.f24541h = clsSerializeUsing;
            }
            if (interfaceC7798d.jsonDirect()) {
                c7865c.f24538e |= C7865c.f24530q;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* renamed from: d */
        public static /* synthetic */ void m25036d(c cVar, Annotation annotation, C7865c c7865c, Method method) {
            cVar.getClass();
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                switch (name.hashCode()) {
                    case -1371565692:
                        if (name.equals("serializeUsing")) {
                            Class<?> cls = (Class) objInvoke;
                            if (InterfaceC7577o2.class.isAssignableFrom(cls)) {
                                c7865c.f24541h = cls;
                                break;
                            }
                        }
                        break;
                    case -1268779017:
                        if (name.equals("format")) {
                            cVar.m25046n(c7865c, (String) objInvoke);
                            break;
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
                    case -987658292:
                        if (name.equals("unwrapped") && ((Boolean) objInvoke).booleanValue()) {
                            c7865c.f24538e |= C7865c.f24529p;
                            break;
                        }
                        break;
                    case -940893828:
                        if (name.equals("serialzeFeatures")) {
                            cVar.m25044l(c7865c, (Enum[]) objInvoke);
                            break;
                        }
                        break;
                    case -659125328:
                        if (name.equals("defaultValue")) {
                            String str = (String) objInvoke;
                            if (!str.isEmpty()) {
                                c7865c.f24545l = str;
                                break;
                            }
                        }
                        break;
                    case -573479200:
                        if (name.equals("serialize") && !((Boolean) objInvoke).booleanValue()) {
                            c7865c.f24539f = true;
                            break;
                        }
                        break;
                    case 3373707:
                        if (name.equals("name")) {
                            String str2 = (String) objInvoke;
                            if (!str2.isEmpty()) {
                                c7865c.f24534a = str2;
                                break;
                            }
                        }
                        break;
                    case 12396273:
                        if (name.equals("jsonDirect") && ((Boolean) objInvoke).booleanValue()) {
                            c7865c.f24538e |= C7865c.f24530q;
                            break;
                        }
                        break;
                    case 102727412:
                        if (name.equals("label")) {
                            String str3 = (String) objInvoke;
                            if (!str3.isEmpty()) {
                                c7865c.f24536c = str3;
                                break;
                            }
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: f */
        public static /* synthetic */ void m25038f(Annotation annotation, C7863a c7863a, Method method) {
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
        public static /* synthetic */ void m25039g(Annotation annotation, C7863a c7863a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        c7863a.f24504p = strArr;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: h */
        public static /* synthetic */ void m25040h(Annotation annotation, C7863a c7863a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == 111972721 && name.equals("value")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        c7863a.f24505q = strArr;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: i */
        public static /* synthetic */ void m25041i(Annotation annotation, C7863a c7863a, Method method) {
            String name = method.getName();
            try {
                Object objInvoke = method.invoke(annotation, null);
                if (name.hashCode() == -993141291 && name.equals("property")) {
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        c7863a.f24489a = str;
                        c7863a.f24501m |= JSONWriter.Feature.WriteClassName.mask;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: j */
        public static /* synthetic */ void m25042j(Annotation annotation, C7865c c7865c, Method method) {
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
                    if (strName.hashCode() == -121606100 && strName.equals("WRITE_ONLY")) {
                        c7865c.f24539f = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: k */
        public static /* synthetic */ void m25043k(c cVar, String str, String str2, C7865c c7865c, C7863a c7863a, Class cls, Field field) throws NoSuchFieldException {
            cVar.getClass();
            String name = field.getName();
            if (name.equals(str) || (str2 != null && name.equals(str2))) {
                c7865c.f24538e |= 4503599627370496L;
                int modifiers = field.getModifiers();
                if (!Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                    cVar.mo20272c(c7863a, c7865c, cls, field);
                }
            }
        }

        /* renamed from: m */
        public final void m25045m(C7865c c7865c, InterfaceC7798d interfaceC7798d) {
            String strName = interfaceC7798d.name();
            if (!strName.isEmpty()) {
                c7865c.f24534a = strName;
            }
            String strDefaultValue = interfaceC7798d.defaultValue();
            if (!strDefaultValue.isEmpty()) {
                c7865c.f24545l = strDefaultValue;
            }
            m25046n(c7865c, interfaceC7798d.format());
            String strLabel = interfaceC7798d.label();
            if (!strLabel.isEmpty()) {
                c7865c.f24536c = strLabel;
            }
            if (!c7865c.f24539f) {
                c7865c.f24539f = !interfaceC7798d.serialize();
            }
            if (interfaceC7798d.unwrapped()) {
                c7865c.f24538e |= C7865c.f24529p;
            }
            for (JSONWriter.Feature feature : interfaceC7798d.serializeFeatures()) {
                c7865c.f24538e |= feature.mask;
            }
            int iOrdinal = interfaceC7798d.ordinal();
            if (iOrdinal != 0) {
                c7865c.f24537d = iOrdinal;
            }
            if (interfaceC7798d.value()) {
                c7865c.f24538e |= C7865c.f24528o;
            }
            if (interfaceC7798d.jsonDirect()) {
                c7865c.f24538e |= C7865c.f24530q;
            }
        }

        /* renamed from: n */
        public final void m25046n(C7865c c7865c, String str) {
            if (!str.isEmpty()) {
                String strTrim = str.trim();
                if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                    strTrim = strTrim.replaceAll(ExifInterface.GPS_DIRECTION_TRUE, "'T'");
                }
                if (!strTrim.isEmpty()) {
                    c7865c.f24535b = strTrim;
                }
            }
        }

        /* renamed from: p */
        public final void m25048p(final C7865c c7865c, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: w1.g3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7506f3.c.m25036d(this.f23295a, annotation, c7865c, (Method) obj);
                }
            });
        }

        /* renamed from: q */
        public final void m25049q(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: w1.h3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7506f3.c.m25039g(annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: r */
        public final void m25050r(final C7865c c7865c, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: w1.n3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7506f3.c.m25042j(annotation, c7865c, (Method) obj);
                }
            });
        }

        /* renamed from: s */
        public final void m25051s(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: w1.l3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7506f3.c.m25040h(annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: t */
        public final void m25052t(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: w1.k3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7506f3.c.m25041i(annotation, c7863a, (Method) obj);
                }
            });
        }

        /* renamed from: u */
        public final void m25053u(final C7863a c7863a, final Annotation annotation) {
            BeanUtils.m7796f(annotation.getClass(), new Consumer() { // from class: w1.m3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C7506f3.c.m25038f(annotation, c7863a, (Method) obj);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w1.f3$a */
    public static abstract class a<T> implements InterfaceC7577o2<T> {
        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            mo6499c(jSONWriter, obj, null, null, 0L);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            mo6503m(jSONWriter, obj, null, null, 0L);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w1.f3$b */
    public static class b implements InterfaceC7577o2 {

        /* renamed from: b */
        public static final b f23282b = new b();

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        }
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: a */
    public C7484c7 mo6484a() {
        return this.f23280a;
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: b */
    public InterfaceC6014g mo6485b() {
        return this.f23281b;
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: d */
    public InterfaceC7577o2 mo6487d(Type type, Class cls) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Type type2 = type;
        if (type2 == String.class) {
            return C7637v6.f23553b;
        }
        Class clsM7913k = cls == null ? type2 instanceof Class ? (Class) type2 : C3745s0.m7913k(type2) : cls;
        String name = clsM7913k.getName();
        InterfaceC7577o2 interfaceC7577o2M25035f = m25035f(name, clsM7913k);
        if (interfaceC7577o2M25035f != null) {
            return interfaceC7577o2M25035f;
        }
        if (!name.equals("java.util.regex.Pattern")) {
            if (!name.equals("com.google.common.collect.AbstractMapBasedMultimap$WrappedSet")) {
                if (name.equals("com.fasterxml.jackson.databind.node.ObjectNode")) {
                    return C7661y6.f23578d;
                }
                if (name.equals("org.javamoney.moneta.internal.JDKCurrencyAdapter")) {
                    return C7661y6.f23577c;
                }
                if (!name.equals("org.apache.commons.lang3.tuple.MutablePair")) {
                    if (name.equals("org.javamoney.moneta.Money")) {
                        return C6266a.m20858d();
                    }
                    if (!name.equals("org.apache.commons.lang3.tuple.Pair")) {
                        if (!name.equals("net.sf.json.JSONNull")) {
                            if (name.equals("org.javamoney.moneta.spi.DefaultNumberValue")) {
                                return C6266a.m20860f();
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
                                                            return C7500e5.f23275b;
                                                        }
                                                        type2 = rawType;
                                                    }
                                                }
                                                if (type2 == LinkedList.class) {
                                                    return C7482c5.f23197i;
                                                }
                                                if (type2 == ArrayList.class || type2 == List.class || List.class.isAssignableFrom(clsM7913k)) {
                                                    return C7482c5.f23197i;
                                                }
                                                if (Collection.class.isAssignableFrom(clsM7913k)) {
                                                    return C7531i4.f23323d;
                                                }
                                                if (Map.class.isAssignableFrom(clsM7913k)) {
                                                    return C7556l5.m25064a(clsM7913k);
                                                }
                                                if (Map.Entry.class.isAssignableFrom(clsM7913k)) {
                                                    String name2 = clsM7913k.getName();
                                                    if (!"org.apache.commons.lang3.tuple.ImmutablePair".equals(name2) && !"org.apache.commons.lang3.tuple.MutablePair".equals(name2)) {
                                                        return C7564m5.f23410b;
                                                    }
                                                }
                                                if (type2 == Integer.class) {
                                                    return C7619t4.f23520b;
                                                }
                                                if (type2 == AtomicInteger.class) {
                                                    return C7634v3.f23546c;
                                                }
                                                if (type2 == Byte.class) {
                                                    return C7667z4.f23586b;
                                                }
                                                if (type2 == Short.class) {
                                                    return C7603r4.f23511b;
                                                }
                                                if (type2 == Long.class) {
                                                    return C7643w4.f23559c;
                                                }
                                                if (type2 == AtomicLong.class) {
                                                    return C7650x3.f23564c;
                                                }
                                                if (type2 == AtomicReference.class) {
                                                    return C7666z3.f23584c;
                                                }
                                                if (type2 == Float.class) {
                                                    return C7579o4.f23441b;
                                                }
                                                if (type2 == Double.class) {
                                                    return C7555l4.f23374b;
                                                }
                                                if (type2 == BigInteger.class) {
                                                    return C7578o3.f23439c;
                                                }
                                                if (type2 == BigDecimal.class) {
                                                    return C7463a4.f23163b;
                                                }
                                                if (type2 == BitSet.class) {
                                                    return C7472b4.f23177b;
                                                }
                                                if (type2 == C3562p2.m7674a()) {
                                                    return C7597q6.f23500b;
                                                }
                                                if (type2 == C3584r2.m7685a()) {
                                                    return C7629u6.f23543b;
                                                }
                                                if (type2 == C3606t2.m7689a()) {
                                                    return C7565m6.f23411b;
                                                }
                                                if (type2 == C3493j.m7578a()) {
                                                    return C7533i6.f23330f;
                                                }
                                                if (type2 == Boolean.class) {
                                                    return C7490d4.f23237b;
                                                }
                                                if (type2 == AtomicBoolean.class) {
                                                    return C7626u3.f23539b;
                                                }
                                                if (type2 == AtomicIntegerArray.class) {
                                                    return C7642w3.f23558b;
                                                }
                                                if (type2 == AtomicLongArray.class) {
                                                    return C7658y3.f23572b;
                                                }
                                                if (type2 == Character.class) {
                                                    return C7515g4.f23298b;
                                                }
                                                if (type2 instanceof Class) {
                                                    Class<?> cls2 = (Class) type2;
                                                    if (cls2.isEnum()) {
                                                        Member memberM7760A = BeanUtils.m7760A(cls2, this.f23280a);
                                                        if (memberM7760A == null) {
                                                            Member memberM7760A2 = BeanUtils.m7760A(this.f23280a.f23221c.get(clsM7913k), this.f23280a);
                                                            if (memberM7760A2 instanceof Field) {
                                                                try {
                                                                    memberM7760A = cls2.getField(memberM7760A2.getName());
                                                                } catch (NoSuchFieldException | NoSuchMethodException unused) {
                                                                }
                                                            } else if (memberM7760A2 instanceof Method) {
                                                                memberM7760A = cls2.getMethod(memberM7760A2.getName(), null);
                                                            }
                                                        }
                                                        Member member = memberM7760A;
                                                        C7863a c7863a = new C7863a();
                                                        this.f23281b.mo20270a(c7863a, cls2);
                                                        if (!c7863a.f24502n) {
                                                            return new C7571n4(null, cls2, member, 0L);
                                                        }
                                                    }
                                                    if (TimeUnit.class.isAssignableFrom(cls2)) {
                                                        return new C7571n4(null, TimeUnit.class, null, 0L);
                                                    }
                                                    if (cls2 == boolean[].class) {
                                                        return C7481c4.f23194b;
                                                    }
                                                    if (cls2 == char[].class) {
                                                        return C7507f4.f23284b;
                                                    }
                                                    if (cls2 == StringBuffer.class || cls2 == StringBuilder.class) {
                                                        return C7661y6.f23577c;
                                                    }
                                                    if (cls2 == byte[].class) {
                                                        return C7473b5.f23178b;
                                                    }
                                                    if (cls2 == short[].class) {
                                                        return C7611s4.f23514b;
                                                    }
                                                    if (cls2 == int[].class) {
                                                        return C7635v4.f23550b;
                                                    }
                                                    if (cls2 == long[].class) {
                                                        return C7659y4.f23573b;
                                                    }
                                                    if (cls2 == float[].class) {
                                                        return C7587p4.f23480b;
                                                    }
                                                    if (cls2 == double[].class) {
                                                        return C7563m4.f23407b;
                                                    }
                                                    if (cls2 == Byte[].class) {
                                                        return C7464a5.f23164b;
                                                    }
                                                    if (cls2 == Integer[].class) {
                                                        return C7627u4.f23540b;
                                                    }
                                                    if (cls2 == Long[].class) {
                                                        return C7651x4.f23568b;
                                                    }
                                                    if (cls2 == AtomicLongArray.class) {
                                                        return C7658y3.f23572b;
                                                    }
                                                    if (String[].class == cls2) {
                                                        return C7645w6.f23563d;
                                                    }
                                                    if (Object[].class.isAssignableFrom(cls2)) {
                                                        return cls2 == Object[].class ? C7593q2.f23487f : new C7593q2(cls2.getComponentType());
                                                    }
                                                    if (cls2 == UUID.class) {
                                                        return C7669z6.f23587b;
                                                    }
                                                    if (cls2 == Locale.class) {
                                                        return C7548k5.f23362b;
                                                    }
                                                    if (cls2 == Currency.class) {
                                                        return C7539j4.f23343c;
                                                    }
                                                    if (TimeZone.class.isAssignableFrom(cls2)) {
                                                        return C7653x6.f23571b;
                                                    }
                                                    if (cls2 == URI.class || cls2 == URL.class || cls2 == File.class || C3640w3.m7702a().isAssignableFrom(cls2) || Charset.class.isAssignableFrom(cls2)) {
                                                        return C7661y6.f23577c;
                                                    }
                                                    InterfaceC7577o2 interfaceC7577o2M25035f2 = m25035f(cls2.getName(), cls2);
                                                    if (interfaceC7577o2M25035f2 != null) {
                                                        return interfaceC7577o2M25035f2;
                                                    }
                                                    C7863a c7863a2 = new C7863a();
                                                    Class clsMo7378a = this.f23280a.mo7378a(cls2);
                                                    if (clsMo7378a != null) {
                                                        this.f23281b.mo20270a(c7863a2, clsMo7378a);
                                                    }
                                                    if (Date.class.isAssignableFrom(cls2)) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7547k4.f23357o : new C7547k4(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (Calendar.class.isAssignableFrom(cls2)) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7499e4.f23274o : new C7499e4(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (C3482i.m7576a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7466a7.f23167o : new C7466a7(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (C7609s2.m25087a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7660y5.f23576o : new C7660y5(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (g.a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7524h5.f23310o : new C7524h5(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (f.a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7508f5.f23287o : new C7508f5(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (e.a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7540j5.f23348o : new C7540j5(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (C7601r2.m25084a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7501e6.f23276o : new C7501e6(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (C3316a0.m7113a() == cls2) {
                                                        return (c7863a2.f24513y == null && c7863a2.f24514z == null) ? C7595q4.f23499o : new C7595q4(c7863a2.f24513y, c7863a2.f24514z);
                                                    }
                                                    if (StackTraceElement.class == cls2) {
                                                        if (f23279c == null) {
                                                            f23279c = new C7585p2(StackTraceElement.class, Arrays.asList(C7493d7.m24987d("fileName", String.class, new Function() { // from class: w1.x2
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj) {
                                                                    return ((StackTraceElement) obj).getFileName();
                                                                }
                                                            }), C7493d7.m24992i("lineNumber", new ToIntFunction() { // from class: w1.y2
                                                                @Override // java.util.function.ToIntFunction
                                                                public final int applyAsInt(Object obj) {
                                                                    return ((StackTraceElement) obj).getLineNumber();
                                                                }
                                                            }), C7493d7.m24987d("className", String.class, new Function() { // from class: w1.z2
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj) {
                                                                    return ((StackTraceElement) obj).getClassName();
                                                                }
                                                            }), C7493d7.m24987d("methodName", String.class, new Function() { // from class: w1.a3
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj) {
                                                                    return ((StackTraceElement) obj).getMethodName();
                                                                }
                                                            })));
                                                        }
                                                        return f23279c;
                                                    }
                                                    if (Class.class == cls2) {
                                                        return C7523h4.f23309b;
                                                    }
                                                    if (Method.class == cls2) {
                                                        return new C7585p2(Method.class, Arrays.asList(C7493d7.m24987d("declaringClass", Class.class, new Function() { // from class: w1.b3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Method) obj).getDeclaringClass();
                                                            }
                                                        }), C7493d7.m24987d("name", String.class, new Function() { // from class: w1.c3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Method) obj).getName();
                                                            }
                                                        }), C7493d7.m24987d("parameterTypes", Class[].class, new Function() { // from class: w1.d3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Method) obj).getParameterTypes();
                                                            }
                                                        })));
                                                    }
                                                    if (Field.class == cls2) {
                                                        return new C7585p2(Method.class, Arrays.asList(C7493d7.m24987d("declaringClass", Class.class, new Function() { // from class: w1.e3
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Field) obj).getDeclaringClass();
                                                            }
                                                        }), C7493d7.m24987d("name", String.class, new Function() { // from class: w1.t2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((Field) obj).getName();
                                                            }
                                                        })));
                                                    }
                                                    if (ParameterizedType.class.isAssignableFrom(cls2)) {
                                                        return C7493d7.m24997n(ParameterizedType.class, C7493d7.m24987d("actualTypeArguments", Type[].class, new Function() { // from class: w1.u2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((ParameterizedType) obj).getActualTypeArguments();
                                                            }
                                                        }), C7493d7.m24987d("ownerType", Type.class, new Function() { // from class: w1.v2
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((ParameterizedType) obj).getOwnerType();
                                                            }
                                                        }), C7493d7.m24987d("rawType", Type.class, new Function() { // from class: w1.w2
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
                return new InterfaceC3714d.b(clsM7913k);
            }
            return null;
        }
        return C7475b7.f23181b;
    }

    public C7506f3(C7484c7 c7484c7) {
        this.f23280a = c7484c7;
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: c */
    public /* synthetic */ void mo6486c(C7484c7 c7484c7) {
        C6015h.m20277e(this, c7484c7);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: e */
    public /* synthetic */ boolean mo6488e(C7610s3 c7610s3, Class cls, List list) {
        return C6015h.m20273a(this, c7610s3, cls, list);
    }

    /* renamed from: f */
    public InterfaceC7577o2 m25035f(String str, Class cls) {
        str.getClass();
        switch (str) {
            case "org.joda.time.LocalDate":
                return C3723h0.m7874h(cls, null);
            case "org.joda.time.chrono.GregorianChronology":
                return C3723h0.m7868b(cls);
            case "java.sql.Time":
                return C3715d0.m7855d(null);
            case "org.joda.time.chrono.ISOChronology":
                return C3723h0.m7869c(cls);
            case "java.sql.Timestamp":
                return C3715d0.m7857f(cls, null);
            case "org.joda.time.LocalDateTime":
                return C3723h0.m7873g(cls, null);
            default:
                if (!C3715d0.m7858g(cls)) {
                    return null;
                }
                return C3715d0.m7852a(cls);
        }
    }
}
