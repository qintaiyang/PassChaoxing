package p179d1;

import androidx.camera.view.C0764k;
import androidx.exifinterface.media.ExifInterface;
import b1.a;
import b1.b;
import b1.c;
import b1.d;
import b1.e;
import com.alibaba.fastjson2.C3363m;
import com.alibaba.fastjson2.C3766y;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3486i3;
import com.alibaba.fastjson2.reader.C3497j3;
import com.alibaba.fastjson2.reader.C3508k3;
import com.alibaba.fastjson2.reader.C3519l3;
import com.alibaba.fastjson2.reader.C3530m3;
import com.alibaba.fastjson2.reader.C3541n3;
import com.alibaba.fastjson2.reader.C3552o3;
import com.alibaba.fastjson2.reader.C3563p3;
import com.alibaba.fastjson2.reader.C3574q3;
import com.alibaba.fastjson2.reader.C3585r3;
import com.alibaba.fastjson2.reader.C3596s3;
import com.alibaba.fastjson2.reader.C3607t3;
import com.alibaba.fastjson2.reader.C3629v3;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.util.C3749u0;
import com.alibaba.fastjson2.util.C3755z;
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
import p379w1.AbstractC7494e;
import p379w1.C7479c2;
import p379w1.C7488d2;
import p379w1.C7497e2;
import p379w1.C7505f2;
import p379w1.C7513g2;
import p379w1.C7521h2;
import p379w1.C7529i2;
import p379w1.C7537j2;
import p379w1.C7545k2;
import p379w1.C7553l2;
import p379w1.C7561m2;
import p379w1.C7569n2;
import p379w1.C7585p2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5676g {

    /* renamed from: a */
    public static Map<Class, String> f17332a = new HashMap();

    /* renamed from: b */
    public static Map<Class, String> f17333b = new HashMap();

    /* renamed from: c */
    public static final AtomicReference<char[]> f17334c;

    static {
        Map<Class, String> map = f17332a;
        Class cls = Integer.TYPE;
        map.put(cls, "I");
        Map<Class, String> map2 = f17332a;
        Class cls2 = Void.TYPE;
        map2.put(cls2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        Map<Class, String> map3 = f17332a;
        Class cls3 = Boolean.TYPE;
        map3.put(cls3, "Z");
        Map<Class, String> map4 = f17332a;
        Class cls4 = Character.TYPE;
        map4.put(cls4, "C");
        Map<Class, String> map5 = f17332a;
        Class cls5 = Byte.TYPE;
        map5.put(cls5, "B");
        Map<Class, String> map6 = f17332a;
        Class cls6 = Short.TYPE;
        map6.put(cls6, ExifInterface.LATITUDE_SOUTH);
        Map<Class, String> map7 = f17332a;
        Class cls7 = Float.TYPE;
        map7.put(cls7, "F");
        Map<Class, String> map8 = f17332a;
        Class cls8 = Long.TYPE;
        map8.put(cls8, "J");
        Map<Class, String> map9 = f17332a;
        Class cls9 = Double.TYPE;
        map9.put(cls9, "D");
        f17332a.put(List.class, "Ljava/util/List;");
        f17333b.put(Collection.class, "Ljava/util/Collection;");
        f17333b.put(cls, "I");
        f17333b.put(cls2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        f17333b.put(cls3, "Z");
        f17333b.put(cls4, "C");
        f17333b.put(cls5, "B");
        f17333b.put(cls6, ExifInterface.LATITUDE_SOUTH);
        f17333b.put(cls7, "F");
        f17333b.put(cls8, "J");
        f17333b.put(cls9, "D");
        Class[] clsArr = {String.class, List.class, Collection.class, InterfaceC3618u3.class, C3519l3.class, C3530m3.class, C3541n3.class, C3552o3.class, C3563p3.class, C3574q3.class, C3585r3.class, C3596s3.class, C3607t3.class, C3486i3.class, C3497j3.class, C3508k3.class, C3629v3.class, AbstractC3504k.class, JSONReader.class, a.class, c.class, b.class, e.class, C5672c.m19080a(), C5673d.m19081a(), d.class, C5674e.m19082a(), C5675f.m19083a(), C3749u0.class, InterfaceC7577o2.class, C7585p2.class, C7505f2.class, C7513g2.class, C7521h2.class, C7529i2.class, C7537j2.class, C7545k2.class, C7553l2.class, C7561m2.class, C7569n2.class, C7479c2.class, C7488d2.class, C7497e2.class, AbstractC7494e.class, C3766y.b.class, JSONWriter.class, JSONWriter.C3313a.class, InterfaceC3351j.class};
        for (int i9 = 0; i9 < 48; i9++) {
            Class cls10 = clsArr[i9];
            f17333b.put(cls10, cls10.getName().replace('.', '/'));
        }
        f17334c = new AtomicReference<>();
    }

    /* renamed from: a */
    public static String m19084a(Class<?> cls) {
        String str = f17332a.get(cls);
        if (str != null) {
            return str;
        }
        if (cls.isPrimitive()) {
            return f17333b.get(cls);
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
            return "[" + m19084a(componentType);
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
        char[] andSet = f17334c.getAndSet(null);
        if (andSet == null) {
            andSet = new char[512];
        }
        andSet[0] = 'L';
        name2.getChars(0, name2.length(), andSet, 1);
        for (int i9 = 1; i9 < andSet.length; i9++) {
            if (andSet[i9] == '.') {
                andSet[i9] = '/';
            }
        }
        andSet[name2.length() + 1] = ';';
        String str2 = new String(andSet, 0, name2.length() + 2);
        C0764k.m594a(f17334c, null, andSet);
        return str2;
    }

    /* renamed from: b */
    public static String[] m19085b(AccessibleObject accessibleObject) throws IOException {
        Class<?>[] parameterTypes;
        Class<?> declaringClass;
        int parameterCount;
        String name;
        Class<?> declaringClass2;
        if (accessibleObject instanceof Constructor) {
            Constructor constructor = (Constructor) accessibleObject;
            Class<?>[] parameterTypes2 = constructor.getParameterTypes();
            Class declaringClass3 = constructor.getDeclaringClass();
            if (declaringClass3 == C5670a.m19078a()) {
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
            parameterCount = C3363m.m7350a(method);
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
            C5678i c5678i = new C5678i(resourceAsStream, false);
            C5691v c5691v = new C5691v(name, parameterTypes);
            c5678i.m19098a(c5691v);
            String[] strArrM19180b = c5691v.m19180b();
            if (strArrM19180b != null && strArrM19180b.length == parameterCount - 1 && (declaringClass2 = declaringClass.getDeclaringClass()) != null && declaringClass2.equals(parameterTypes[0])) {
                String[] strArr = new String[parameterCount];
                strArr[0] = "this$0";
                System.arraycopy(strArrM19180b, 0, strArr, 1, strArrM19180b.length);
                strArrM19180b = strArr;
            }
            return strArrM19180b;
        } catch (IOException unused) {
            return new String[parameterCount];
        } finally {
            C3755z.m7973a(resourceAsStream);
        }
    }

    /* renamed from: c */
    public static String m19086c(Class<?> cls) {
        String str = f17333b.get(cls);
        if (str != null) {
            return str;
        }
        if (!cls.isArray()) {
            return cls.isPrimitive() ? f17333b.get(cls) : cls.getName().replace('.', '/');
        }
        return "[" + m19084a(cls.getComponentType());
    }
}
