package p501d1;

import androidx.camera.view.C0959k;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.C3889m;
import com.alibaba.fastjson2.C4292y;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4012i3;
import com.alibaba.fastjson2.reader.C4023j3;
import com.alibaba.fastjson2.reader.C4034k3;
import com.alibaba.fastjson2.reader.C4045l3;
import com.alibaba.fastjson2.reader.C4056m3;
import com.alibaba.fastjson2.reader.C4067n3;
import com.alibaba.fastjson2.reader.C4078o3;
import com.alibaba.fastjson2.reader.C4089p3;
import com.alibaba.fastjson2.reader.C4100q3;
import com.alibaba.fastjson2.reader.C4111r3;
import com.alibaba.fastjson2.reader.C4122s3;
import com.alibaba.fastjson2.reader.C4133t3;
import com.alibaba.fastjson2.reader.C4155v3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.util.C4275u0;
import com.alibaba.fastjson2.util.C4281z;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p037b1.InterfaceC2836a;
import p037b1.InterfaceC2837b;
import p037b1.InterfaceC2838c;
import p037b1.InterfaceC2839d;
import p037b1.InterfaceC2840e;
import p1035w1.AbstractC40927e;
import p1035w1.C40912c2;
import p1035w1.C40921d2;
import p1035w1.C40930e2;
import p1035w1.C40938f2;
import p1035w1.C40946g2;
import p1035w1.C40954h2;
import p1035w1.C40962i2;
import p1035w1.C40970j2;
import p1035w1.C40978k2;
import p1035w1.C40986l2;
import p1035w1.C40994m2;
import p1035w1.C41002n2;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32358g {

    /* renamed from: a */
    public static Map<Class, String> f124989a = new HashMap();

    /* renamed from: b */
    public static Map<Class, String> f124990b = new HashMap();

    /* renamed from: c */
    public static final AtomicReference<char[]> f124991c;

    static {
        Map<Class, String> map = f124989a;
        Class cls = Integer.TYPE;
        map.put(cls, "I");
        Map<Class, String> map2 = f124989a;
        Class cls2 = Void.TYPE;
        map2.put(cls2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        Map<Class, String> map3 = f124989a;
        Class cls3 = Boolean.TYPE;
        map3.put(cls3, "Z");
        Map<Class, String> map4 = f124989a;
        Class cls4 = Character.TYPE;
        map4.put(cls4, "C");
        Map<Class, String> map5 = f124989a;
        Class cls5 = Byte.TYPE;
        map5.put(cls5, NBSSpanMetricUnit.Byte);
        Map<Class, String> map6 = f124989a;
        Class cls6 = Short.TYPE;
        map6.put(cls6, ExifInterface.LATITUDE_SOUTH);
        Map<Class, String> map7 = f124989a;
        Class cls7 = Float.TYPE;
        map7.put(cls7, "F");
        Map<Class, String> map8 = f124989a;
        Class cls8 = Long.TYPE;
        map8.put(cls8, "J");
        Map<Class, String> map9 = f124989a;
        Class cls9 = Double.TYPE;
        map9.put(cls9, "D");
        f124989a.put(List.class, "Ljava/util/List;");
        f124990b.put(Collection.class, "Ljava/util/Collection;");
        f124990b.put(cls, "I");
        f124990b.put(cls2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        f124990b.put(cls3, "Z");
        f124990b.put(cls4, "C");
        f124990b.put(cls5, NBSSpanMetricUnit.Byte);
        f124990b.put(cls6, ExifInterface.LATITUDE_SOUTH);
        f124990b.put(cls7, "F");
        f124990b.put(cls8, "J");
        f124990b.put(cls9, "D");
        Class[] clsArr = {String.class, List.class, Collection.class, InterfaceC4144u3.class, C4045l3.class, C4056m3.class, C4067n3.class, C4078o3.class, C4089p3.class, C4100q3.class, C4111r3.class, C4122s3.class, C4133t3.class, C4012i3.class, C4023j3.class, C4034k3.class, C4155v3.class, AbstractC4030k.class, JSONReader.class, InterfaceC2836a.class, InterfaceC2838c.class, InterfaceC2837b.class, InterfaceC2840e.class, C32354c.m131835a(), C32355d.m131836a(), InterfaceC2839d.class, C32356e.m131837a(), C32357f.m131838a(), C4275u0.class, InterfaceC41010o2.class, C41018p2.class, C40938f2.class, C40946g2.class, C40954h2.class, C40962i2.class, C40970j2.class, C40978k2.class, C40986l2.class, C40994m2.class, C41002n2.class, C40912c2.class, C40921d2.class, C40930e2.class, AbstractC40927e.class, C4292y.b.class, JSONWriter.class, JSONWriter.C3839a.class, InterfaceC3877j.class};
        for (int i11 = 0; i11 < 48; i11++) {
            Class cls10 = clsArr[i11];
            f124990b.put(cls10, cls10.getName().replace('.', '/'));
        }
        f124991c = new AtomicReference<>();
    }

    /* renamed from: a */
    public static String m131839a(Class<?> cls) {
        String str = f124989a.get(cls);
        if (str != null) {
            return str;
        }
        if (cls.isPrimitive()) {
            return f124990b.get(cls);
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            String name = componentType.getName();
            if (name.equals("w1.e")) {
                return "[Lcom/alibaba/fastjson2/writer/FieldWriter;";
            }
            if (name.equals("com.alibaba.fastjson2.reader.k")) {
                return "[Lcom/alibaba/fastjson2/reader/FieldReader;";
            }
            return "[" + m131839a(componentType);
        }
        String name2 = cls.getName();
        if (name2.equals("w1.e")) {
            return "Lcom/alibaba/fastjson2/writer/FieldWriter;";
        }
        if (name2.equals("w1.o2")) {
            return "Lcom/alibaba/fastjson2/writer/ObjectWriter;";
        }
        if (name2.equals("java.util.function.Supplier")) {
            return "Ljava/util/function/Supplier;";
        }
        if (name2.equals("y0.e")) {
            return "Lcom/alibaba/fastjson2/annotation/JSONType;";
        }
        if (name2.equals("com.alibaba.fastjson2.reader.u3")) {
            return "Lcom/alibaba/fastjson2/reader/ObjectReader;";
        }
        if (name2.equals("com.alibaba.fastjson2.reader.k")) {
            return "Lcom/alibaba/fastjson2/reader/FieldReader;";
        }
        if (name2.equals("java.util.Date")) {
            return "Ljava/util/Date;";
        }
        if (name2.equals("java.lang.String")) {
            return "Ljava/lang/String;";
        }
        if (name2.equals("com.alibaba.fastjson2.schema.JSONSchema")) {
            return "Lcom/alibaba/fastjson2/schema/JSONSchema;";
        }
        if (name2.equals("com.alibaba.fastjson2.JSONReader")) {
            return "Lcom/alibaba/fastjson2/JSONReader;";
        }
        if (name2.equals("com.alibaba.fastjson2.JSONWriter")) {
            return "Lcom/alibaba/fastjson2/JSONWriter;";
        }
        char[] andSet = f124991c.getAndSet(null);
        if (andSet == null) {
            andSet = new char[512];
        }
        andSet[0] = 'L';
        name2.getChars(0, name2.length(), andSet, 1);
        for (int i11 = 1; i11 < andSet.length; i11++) {
            if (andSet[i11] == '.') {
                andSet[i11] = '/';
            }
        }
        andSet[name2.length() + 1] = ';';
        String str2 = new String(andSet, 0, name2.length() + 2);
        C0959k.m1530a(f124991c, null, andSet);
        return str2;
    }

    /* renamed from: b */
    public static String[] m131840b(AccessibleObject accessibleObject) throws IOException {
        Class<?>[] parameterTypes;
        Class<?> declaringClass;
        int parameterCount;
        String name;
        Class<?> declaringClass2;
        if (accessibleObject instanceof Constructor) {
            Constructor constructor = (Constructor) accessibleObject;
            Class<?>[] parameterTypes2 = constructor.getParameterTypes();
            Class declaringClass3 = constructor.getDeclaringClass();
            if (declaringClass3 == C32352a.m131833a()) {
                int length = parameterTypes2.length;
                Class<?> cls = Integer.TYPE;
                if (length == 3) {
                    if (parameterTypes2[0] == String.class && parameterTypes2[1] == CharSequence.class && parameterTypes2[2] == cls) {
                        return new String[]{"message", "parsedString", "errorIndex"};
                    }
                } else if (parameterTypes2.length == 4 && parameterTypes2[0] == String.class && parameterTypes2[1] == CharSequence.class && parameterTypes2[2] == cls && parameterTypes2[3] == Throwable.class) {
                    return new String[]{"message", "parsedString", "errorIndex", "cause"};
                }
            }
            if (Throwable.class.isAssignableFrom(declaringClass3)) {
                int length2 = parameterTypes2.length;
                if (length2 == 1) {
                    Class<?> cls2 = parameterTypes2[0];
                    if (cls2 == String.class) {
                        return new String[]{"message"};
                    }
                    if (Throwable.class.isAssignableFrom(cls2)) {
                        return new String[]{"cause"};
                    }
                } else if (length2 == 2 && parameterTypes2[0] == String.class && Throwable.class.isAssignableFrom(parameterTypes2[1])) {
                    return new String[]{"message", "cause"};
                }
            }
        }
        if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            parameterTypes = method.getParameterTypes();
            name = method.getName();
            declaringClass = method.getDeclaringClass();
            parameterCount = C3889m.m10632a(method);
        } else {
            Constructor constructor2 = (Constructor) accessibleObject;
            parameterTypes = constructor2.getParameterTypes();
            declaringClass = constructor2.getDeclaringClass();
            parameterCount = constructor2.getParameterCount();
            name = "<init>";
        }
        if (parameterTypes.length == 0) {
            return new String[parameterCount];
        }
        ClassLoader classLoader = declaringClass.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(declaringClass.getName().replace('.', '/') + ".class");
        try {
            if (resourceAsStream == null) {
                return new String[parameterCount];
            }
            C32360i c32360i = new C32360i(resourceAsStream, false);
            C32373v c32373v = new C32373v(name, parameterTypes);
            c32360i.m131853a(c32373v);
            String[] strArrM131935b = c32373v.m131935b();
            if (strArrM131935b != null && strArrM131935b.length == parameterCount - 1 && (declaringClass2 = declaringClass.getDeclaringClass()) != null && declaringClass2.equals(parameterTypes[0])) {
                String[] strArr = new String[parameterCount];
                strArr[0] = "this$0";
                System.arraycopy(strArrM131935b, 0, strArr, 1, strArrM131935b.length);
                strArrM131935b = strArr;
            }
            return strArrM131935b;
        } catch (IOException unused) {
            return new String[parameterCount];
        } finally {
            C4281z.m11255a(resourceAsStream);
        }
    }

    /* renamed from: c */
    public static String m131841c(Class<?> cls) {
        String str = f124990b.get(cls);
        if (str != null) {
            return str;
        }
        if (!cls.isArray()) {
            return cls.isPrimitive() ? f124990b.get(cls) : cls.getName().replace('.', '/');
        }
        return "[" + m131839a(cls.getComponentType());
    }
}
