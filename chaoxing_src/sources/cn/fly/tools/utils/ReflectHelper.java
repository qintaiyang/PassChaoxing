package cn.fly.tools.utils;

import android.content.BroadcastReceiver;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import cn.fly.commons.C3397x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ReflectHelper implements PublicMemberKeeper {

    /* renamed from: a */
    private static HashSet<String> f6057a;

    /* renamed from: b */
    private static HashMap<String, Class<?>> f6058b;

    /* renamed from: c */
    private static HashMap<Class<?>, String> f6059c;

    /* renamed from: d */
    private static LinkedHashMap<String, Method> f6060d;

    /* renamed from: e */
    private static LinkedHashMap<String, Constructor<?>> f6061e;

    /* renamed from: cn.fly.tools.utils.ReflectHelper$a */
    public interface InterfaceC3501a<ArgType, RetType> {
        /* renamed from: a */
        RetType mo6937a(ArgType argtype);
    }

    /* renamed from: a */
    private static synchronized Class<?> m8157a(String str) {
        Class<?> cls;
        cls = f6058b.get(str);
        if (cls == null) {
            Iterator<String> it = f6057a.iterator();
            while (it.hasNext()) {
                try {
                    importClass(it.next() + C3734b.f7400h + str);
                } catch (Throwable unused) {
                }
                cls = f6058b.get(str);
                if (cls != null) {
                    break;
                }
            }
        }
        return cls;
    }

    /* renamed from: b */
    private static boolean m8171b(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length - clsArr2.length == 1) {
            int i11 = 0;
            while (true) {
                if (i11 < clsArr2.length) {
                    Class<?> cls = clsArr2[i11];
                    if (cls != null && !m8165a(clsArr[i11], cls) && !clsArr[i11].isAssignableFrom(clsArr2[i11])) {
                        break;
                    }
                    i11++;
                } else if (clsArr[clsArr.length - 1].isArray()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Object createProxy(HashMap<String, InterfaceC3501a<Object, Object[]>> map, Class<?>... clsArr) throws Throwable {
        HashMap map2 = new HashMap();
        for (final Map.Entry<String, InterfaceC3501a<Object, Object[]>> entry : map.entrySet()) {
            map2.put(entry.getKey(), new InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.ReflectHelper.3
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo6937a(Object[] objArr) {
                    return ((Object[]) ((InterfaceC3501a) entry.getValue()).mo6937a(objArr))[0];
                }
            });
        }
        return createProxy((Map<String, InterfaceC3501a<Object[], Object>>) map2, clsArr);
    }

    public static <T> T getInstanceField(Object obj, String str, T t11) {
        try {
            return (T) getInstanceField(obj, str);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return t11;
        }
    }

    public static <T> T getStaticField(String str, String str2, T t11) {
        try {
            getStaticField(str, str2);
            return t11;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return t11;
        }
    }

    public static String importClass(String str) throws Throwable {
        return importClass(null, str);
    }

    public static <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr, T t11) {
        try {
            return (T) invokeInstanceMethod(obj, str, objArr, clsArr);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return t11;
        }
    }

    public static <T> T invokeStaticMethod(String str, String str2, Object[] objArr, Class<?>[] clsArr, T t11) {
        try {
            invokeStaticMethod(str, str2, objArr, clsArr);
            return t11;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return t11;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f6057a = hashSet;
        hashSet.add(C3397x.m6972b("009Zgf?cVcc<cIckQfcd_di"));
        f6057a.add(C3397x.m6972b("007Tgf+c[ccTc6ckchcj"));
        f6057a.add(C3397x.m6972b("0086gfDc,ccOc0ck9dPchcj"));
        f6057a.add("java.net");
        f6057a.add(C3397x.m6972b("009UgfVc'cc9cFckcfPh0chBf"));
        HashMap<String, Class<?>> map = new HashMap<>();
        f6058b = map;
        map.put(C3397x.m6972b("006.cbcjcfeeHfe"), Double.TYPE);
        f6058b.put(C3397x.m6972b("005Xde'f)cjUch"), Float.TYPE);
        f6058b.put("long", Long.TYPE);
        f6058b.put(C3397x.m6972b("0033ch2dh"), Integer.TYPE);
        f6058b.put("short", Short.TYPE);
        f6058b.put("byte", Byte.TYPE);
        f6058b.put(C3397x.m6972b("004bgc%ci"), Character.TYPE);
        f6058b.put(TypedValues.Custom.S_BOOLEAN, Boolean.TYPE);
        f6058b.put("Object", Object.class);
        f6058b.put("String", String.class);
        f6058b.put("Thread", Thread.class);
        f6058b.put(C3397x.m6972b("008Aficf+ddcDeeOfe"), Runnable.class);
        f6058b.put(C3397x.m6972b("006Ldkdbeh'he^ce"), System.class);
        f6058b.put(C3397x.m6972b("006Bcbcjcfee5fe"), Double.class);
        f6058b.put("Float", Float.class);
        f6058b.put("Long", Long.class);
        f6058b.put("Integer", Integer.class);
        f6058b.put(C3397x.m6972b("005Rdk*g*cjci=h"), Short.class);
        f6058b.put("Byte", Byte.class);
        f6058b.put(C3397x.m6972b("0093dc+gcMciKcbhe7ci"), Character.class);
        f6058b.put("Boolean", Boolean.class);
        f6059c = new HashMap<>();
        for (Map.Entry<String, Class<?>> entry : f6058b.entrySet()) {
            f6059c.put(entry.getValue(), entry.getKey());
        }
        f6060d = new LinkedHashMap<String, Method>() { // from class: cn.fly.tools.utils.ReflectHelper.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Method> entry2) {
                if (size() > 10) {
                    return true;
                }
                return false;
            }
        };
        f6061e = new LinkedHashMap<String, Constructor<?>>() { // from class: cn.fly.tools.utils.ReflectHelper.2
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Constructor<?>> entry2) {
                if (size() > 10) {
                    return true;
                }
                return false;
            }
        };
    }

    public static String getName(Class<?> cls) throws Throwable {
        String simpleName = f6059c.get(cls);
        if (simpleName == null) {
            simpleName = cls.getSimpleName();
            if (f6058b.containsKey(simpleName)) {
                f6059c.remove(f6058b.get(simpleName));
            }
            f6058b.put(simpleName, cls);
            f6059c.put(cls, simpleName);
        }
        return simpleName;
    }

    public static synchronized String importClass(String str, String str2) throws Throwable {
        if (str2.endsWith(".*")) {
            f6057a.add(str2.substring(0, str2.length() - 2));
            return "*";
        }
        Class<?> cls = Class.forName(str2);
        if (str == null) {
            str = cls.getSimpleName();
        }
        if (f6058b.containsKey(str)) {
            f6059c.remove(f6058b.get(str));
        }
        f6058b.put(str, cls);
        f6059c.put(cls, str);
        return str;
    }

    public static Class<?> getClass(String str) throws Throwable {
        Class<?> clsM8157a = m8157a(str);
        if (clsM8157a == null) {
            try {
                clsM8157a = Class.forName(str);
                f6058b.put(str, clsM8157a);
                return clsM8157a;
            } catch (Throwable unused) {
                return clsM8157a;
            }
        }
        return clsM8157a;
    }

    public static <T> T getInstanceField(Object obj, String str) throws Throwable {
        try {
            return (T) m8158a(obj, str);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchFieldException) {
                throw th2;
            }
            throw new Throwable("className: " + obj.getClass() + ", fieldName: " + str, th2);
        }
    }

    public static <T> T getStaticField(String str, String str2) throws Throwable {
        try {
            return (T) m8161a(str, str2);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchFieldException) {
                throw th2;
            }
            throw new Throwable("className: " + str + ", fieldName: " + str2, th2);
        }
    }

    public static String importClassNoThrow(String str, String str2) {
        try {
            return importClass(str);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return str2;
        }
    }

    public static <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) throws Throwable {
        return (T) m8160a(null, obj, str, objArr, clsArr);
    }

    public static <T> T invokeInstanceMethodNoThrow(Object obj, String str, T t11, Object... objArr) {
        try {
            return (T) invokeInstanceMethod(obj, str, objArr);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return t11;
        }
    }

    public static <T> T invokeStaticMethod(String str, String str2, Object[] objArr, Class<?>[] clsArr) throws Throwable {
        return (T) m8160a(str, null, str2, objArr, clsArr);
    }

    public static <T> T invokeStaticMethodNoThrow(String str, String str2, T t11, Object... objArr) {
        try {
            return (T) invokeStaticMethod(str, str2, objArr);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return t11;
        }
    }

    public static Object newInstance(String str, Object... objArr) throws Throwable {
        try {
            return m8162a(str, objArr);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchMethodException) {
                throw th2;
            }
            throw new Throwable("className: " + str + ", methodName: <init>", th2);
        }
    }

    public static void setInstanceField(Object obj, String str, Object obj2) throws Throwable {
        try {
            m8163a(obj, str, obj2);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchFieldException) {
                throw th2;
            }
            throw new Throwable("className: " + obj.getClass() + ", fieldName: " + str + ", value: " + String.valueOf(obj2), th2);
        }
    }

    public static void setStaticField(String str, String str2, Object obj) throws Throwable {
        try {
            m8164a(str, str2, obj);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchFieldException) {
                throw th2;
            }
            throw new Throwable("className: " + str + ", fieldName: " + str2 + ", value: " + String.valueOf(obj), th2);
        }
    }

    public static <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) throws Throwable {
        try {
            return (T) m8159a(null, obj, str, objArr);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchMethodException) {
                throw th2;
            }
            throw new Throwable("className: " + obj.getClass() + ", methodName: " + str, th2);
        }
    }

    public static <T> T invokeStaticMethod(String str, String str2, Object... objArr) throws Throwable {
        try {
            return (T) m8159a(str, null, str2, objArr);
        } catch (Throwable th2) {
            if (th2 instanceof NoSuchMethodException) {
                throw th2;
            }
            throw new Throwable("className: " + str + ", methodName: " + str2, th2);
        }
    }

    public static Object createProxy(final Map<String, InterfaceC3501a<Object[], Object>> map, Class<?>... clsArr) throws Throwable {
        if (clsArr.length == 0) {
            return null;
        }
        return Proxy.newProxyInstance(clsArr[0].getClassLoader(), clsArr, new InvocationHandler() { // from class: cn.fly.tools.utils.ReflectHelper.4
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                InterfaceC3501a interfaceC3501a = (InterfaceC3501a) map.get(method.getName());
                if (interfaceC3501a != null) {
                    return interfaceC3501a.mo6937a(objArr);
                }
                return null;
            }
        });
    }

    /* renamed from: a */
    private static Class<?>[] m8167a(Object[] objArr) {
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj instanceof BroadcastReceiver) {
                clsArr[i11] = BroadcastReceiver.class;
            } else {
                clsArr[i11] = obj == null ? null : obj.getClass();
            }
        }
        return clsArr;
    }

    /* renamed from: b */
    private static Object m8169b(String str, Object... objArr) throws Throwable {
        Class<?> clsM8157a;
        int i11 = 0;
        String strSubstring = str;
        while (strSubstring.startsWith("[")) {
            i11++;
            strSubstring = strSubstring.substring(1);
        }
        int[] iArr = null;
        if (i11 == objArr.length) {
            int[] iArr2 = new int[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                try {
                    iArr2[i12] = Integer.parseInt(String.valueOf(objArr[i12]));
                } catch (Throwable unused) {
                }
            }
            iArr = iArr2;
        }
        if (iArr != null) {
            if (NBSSpanMetricUnit.Byte.equals(strSubstring)) {
                clsM8157a = Byte.TYPE;
            } else if (ExifInterface.LATITUDE_SOUTH.equals(strSubstring)) {
                clsM8157a = Short.TYPE;
            } else if ("I".equals(strSubstring)) {
                clsM8157a = Integer.TYPE;
            } else if ("J".equals(strSubstring)) {
                clsM8157a = Long.TYPE;
            } else if ("F".equals(strSubstring)) {
                clsM8157a = Float.TYPE;
            } else if ("D".equals(strSubstring)) {
                clsM8157a = Double.TYPE;
            } else if ("Z".equals(strSubstring)) {
                clsM8157a = Boolean.TYPE;
            } else if ("C".equals(strSubstring)) {
                clsM8157a = Character.TYPE;
            } else {
                clsM8157a = m8157a(strSubstring);
            }
            if (clsM8157a != null) {
                return Array.newInstance(clsM8157a, iArr);
            }
        }
        throw new NoSuchMethodException("className: [" + str + ", methodName: <init>");
    }

    /* renamed from: a */
    private static boolean m8165a(Class<?> cls, Class<?> cls2) {
        if (cls == Byte.TYPE && cls2 == Byte.class) {
            return true;
        }
        if (cls == Short.TYPE && (cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Character.TYPE && (cls2 == Character.class || cls2 == Short.class || cls2 == Byte.class)) {
            return true;
        }
        if (cls == Integer.TYPE && (cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Long.TYPE && (cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Float.TYPE && (cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Double.TYPE && (cls2 == Double.class || cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        return cls == Boolean.TYPE && cls2 == Boolean.class;
    }

    /* renamed from: a */
    private static boolean m8166a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < clsArr2.length; i11++) {
            Class<?> cls = clsArr2[i11];
            if (cls != null && !m8165a(clsArr[i11], cls) && !clsArr[i11].isAssignableFrom(clsArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d9, code lost:
    
        r0 = r0 + 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object m8162a(String str, Object... objArr) throws Throwable {
        if (str.startsWith("[")) {
            return m8169b(str, objArr);
        }
        Class<?> clsM8157a = m8157a(str);
        String str2 = clsM8157a.getName() + "#" + objArr.length;
        Constructor<?> constructor = f6061e.get(str2);
        Class<?>[] clsArrM8167a = m8167a(objArr);
        if (constructor != null && m8166a(constructor.getParameterTypes(), clsArrM8167a)) {
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        }
        Constructor<?>[] declaredConstructors = clsM8157a.getDeclaredConstructors();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Constructor<?> constructor2 : declaredConstructors) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            if (m8166a(parameterTypes, clsArrM8167a)) {
                f6061e.put(str2, constructor2);
                constructor2.setAccessible(true);
                return constructor2.newInstance(objArr);
            }
            if (parameterTypes.length > 0 && parameterTypes[parameterTypes.length - 1].isArray() && clsArrM8167a.length >= parameterTypes.length - 1) {
                arrayList.add(constructor2);
                arrayList2.add(parameterTypes);
            }
        }
        int i11 = 0;
        while (i11 < arrayList2.size()) {
            Class[] clsArr = (Class[]) arrayList2.get(i11);
            Class<?> componentType = clsArr[clsArr.length - 1].getComponentType();
            if (m8171b((Class<?>[]) clsArr, clsArrM8167a)) {
                Object[] objArr2 = new Object[objArr.length + 1];
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                objArr2[objArr.length] = Array.newInstance(componentType, 0);
                Constructor constructor3 = (Constructor) arrayList.get(i11);
                constructor3.setAccessible(true);
                return constructor3.newInstance(objArr);
            }
            for (int length = clsArr.length - 1; length < clsArrM8167a.length; length++) {
                if (!clsArrM8167a[length].equals(componentType)) {
                    break;
                }
            }
            int length2 = (clsArrM8167a.length - clsArr.length) + 1;
            Object objNewInstance = Array.newInstance(componentType, length2);
            for (int i12 = 0; i12 < length2; i12++) {
                Array.set(objNewInstance, i12, objArr[(clsArr.length - 1) + i12]);
            }
            Object[] objArr3 = new Object[objArr.length + 1];
            System.arraycopy(objArr, 0, objArr3, 0, objArr.length);
            objArr3[objArr.length] = objNewInstance;
            Constructor constructor4 = (Constructor) arrayList.get(i11);
            constructor4.setAccessible(true);
            return constructor4.newInstance(objArr);
        }
        throw new NoSuchMethodException("className: " + str + ", methodName: <init>");
    }

    /* renamed from: b */
    private static Object m8168b(Object obj, String str) throws Throwable {
        int i11;
        int i12;
        if (obj instanceof List) {
            if (str.startsWith("[") && str.endsWith("]")) {
                try {
                    i12 = Integer.parseInt(str.substring(1, str.length() - 1));
                } catch (Throwable unused) {
                    i12 = -1;
                }
                if (i12 != -1) {
                    return ((List) obj).get(i12);
                }
            }
        } else {
            if (C3397x.m6972b("006fedVdiLhg").equals(str)) {
                return Integer.valueOf(Array.getLength(obj));
            }
            if (str.startsWith("[") && str.endsWith("]")) {
                try {
                    i11 = Integer.parseInt(str.substring(1, str.length() - 1));
                } catch (Throwable unused2) {
                    i11 = -1;
                }
                if (i11 != -1) {
                    return Array.get(obj, i11);
                }
            }
        }
        throw new NoSuchFieldException("className: " + obj.getClass() + ", fieldName: " + str);
    }

    /* renamed from: b */
    private static void m8170b(Object obj, String str, Object obj2) throws Throwable {
        int i11;
        int i12;
        if (obj instanceof List) {
            if (str.startsWith("[") && str.endsWith("]")) {
                try {
                    i12 = Integer.parseInt(str.substring(1, str.length() - 1));
                } catch (Throwable unused) {
                    i12 = -1;
                }
                if (i12 != -1) {
                    ((List) obj).set(i12, obj2);
                    return;
                }
            }
        } else if (str.startsWith("[") && str.endsWith("]")) {
            try {
                i11 = Integer.parseInt(str.substring(1, str.length() - 1));
            } catch (Throwable unused2) {
                i11 = -1;
            }
            if (i11 != -1) {
                String name = obj.getClass().getName();
                while (name.startsWith("[")) {
                    name = name.substring(1);
                }
                Class<?> cls = obj2.getClass();
                if (!NBSSpanMetricUnit.Byte.equals(name)) {
                    Object objValueOf = null;
                    if (ExifInterface.LATITUDE_SOUTH.equals(name)) {
                        if (cls == Short.class) {
                            objValueOf = obj2;
                        } else if (cls == Byte.class) {
                            objValueOf = Short.valueOf(((Byte) obj2).byteValue());
                        }
                        if (objValueOf != null) {
                            Array.set(obj, i11, objValueOf);
                            return;
                        }
                    } else if ("I".equals(name)) {
                        if (cls == Integer.class) {
                            objValueOf = obj2;
                        } else if (cls == Short.class) {
                            objValueOf = Integer.valueOf(((Short) obj2).shortValue());
                        } else if (cls == Byte.class) {
                            objValueOf = Integer.valueOf(((Byte) obj2).byteValue());
                        }
                        if (objValueOf != null) {
                            Array.set(obj, i11, objValueOf);
                            return;
                        }
                    } else if ("J".equals(name)) {
                        if (cls == Long.class) {
                            objValueOf = obj2;
                        } else if (cls == Integer.class) {
                            objValueOf = Long.valueOf(((Integer) obj2).intValue());
                        } else if (cls == Short.class) {
                            objValueOf = Long.valueOf(((Short) obj2).shortValue());
                        } else if (cls == Byte.class) {
                            objValueOf = Long.valueOf(((Byte) obj2).byteValue());
                        }
                        if (objValueOf != null) {
                            Array.set(obj, i11, objValueOf);
                            return;
                        }
                    } else if ("F".equals(name)) {
                        if (cls == Float.class) {
                            objValueOf = obj2;
                        } else if (cls == Long.class) {
                            objValueOf = Float.valueOf(((Long) obj2).longValue());
                        } else if (cls == Integer.class) {
                            objValueOf = Float.valueOf(((Integer) obj2).intValue());
                        } else if (cls == Short.class) {
                            objValueOf = Float.valueOf(((Short) obj2).shortValue());
                        } else if (cls == Byte.class) {
                            objValueOf = Float.valueOf(((Byte) obj2).byteValue());
                        }
                        if (objValueOf != null) {
                            Array.set(obj, i11, objValueOf);
                            return;
                        }
                    } else if ("D".equals(name)) {
                        if (cls == Double.class) {
                            objValueOf = obj2;
                        } else if (cls == Float.class) {
                            objValueOf = Double.valueOf(((Float) obj2).floatValue());
                        } else if (cls == Long.class) {
                            objValueOf = Double.valueOf(((Long) obj2).longValue());
                        } else if (cls == Integer.class) {
                            objValueOf = Double.valueOf(((Integer) obj2).intValue());
                        } else if (cls == Short.class) {
                            objValueOf = Double.valueOf(((Short) obj2).shortValue());
                        } else if (cls == Byte.class) {
                            objValueOf = Double.valueOf(((Byte) obj2).byteValue());
                        }
                        if (objValueOf != null) {
                            Array.set(obj, i11, objValueOf);
                            return;
                        }
                    } else if ("Z".equals(name)) {
                        if (cls == Boolean.class) {
                            Array.set(obj, i11, obj2);
                            return;
                        }
                    } else if ("C".equals(name)) {
                        if (cls == Character.class) {
                            Array.set(obj, i11, obj2);
                            return;
                        }
                    } else if (name.equals(cls.getName())) {
                        Array.set(obj, i11, obj2);
                        return;
                    }
                } else if (cls == Byte.class) {
                    Array.set(obj, i11, obj2);
                    return;
                }
            }
        }
        throw new NoSuchFieldException("className: " + obj.getClass() + ", fieldName: " + str + ", value: " + String.valueOf(obj2));
    }

    /* renamed from: a */
    private static <T> T m8160a(String str, Object obj, String str2, Object[] objArr, Class<?>[] clsArr) throws Throwable {
        Class<?> superclass;
        if (objArr == null) {
            objArr = new Object[0];
        }
        if (clsArr == null) {
            clsArr = new Class[0];
        }
        if (obj == null) {
            superclass = m8157a(str);
        } else {
            superclass = obj.getClass();
        }
        String str3 = superclass.getName() + "#" + str2 + "#" + objArr.length;
        Method method = f6060d.get(str3);
        Class<?> cls = Void.TYPE;
        if (method != null) {
            method.setAccessible(true);
            if (method.getReturnType() == cls) {
                method.invoke(obj, objArr);
                return null;
            }
            return (T) method.invoke(obj, objArr);
        }
        while (superclass != null) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str2, clsArr);
                f6060d.put(str3, declaredMethod);
                declaredMethod.setAccessible(true);
                if (declaredMethod.getReturnType() == cls) {
                    declaredMethod.invoke(obj, objArr);
                    return null;
                }
                return (T) declaredMethod.invoke(obj, objArr);
            } catch (InvocationTargetException e11) {
                throw e11;
            } catch (Throwable unused) {
                superclass = superclass.getSuperclass();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("className: ");
        Object obj2 = str;
        if (obj != null) {
            obj2 = obj.getClass();
        }
        sb2.append(obj2);
        sb2.append(", methodName: ");
        sb2.append(str2);
        throw new NoSuchMethodException(sb2.toString());
    }

    /* renamed from: a */
    private static <T> T m8159a(String str, Object obj, String str2, Object... objArr) throws Throwable {
        Class<?> superclass;
        Class<?>[] clsArrM8167a;
        if (obj == null) {
            superclass = m8157a(str);
        } else {
            superclass = obj.getClass();
        }
        boolean z11 = false;
        if (str2.equals(C3397x.m6972b("009WdiWeh'gb<ehg^cjcb")) && objArr != null && objArr.length == 2) {
            clsArrM8167a = new Class[]{String.class, Class[].class};
            if (objArr[1] == String.class) {
                objArr[1] = new Class[]{String.class};
            }
        } else {
            clsArrM8167a = (str2.equals("getDeviceId") && objArr != null && objArr.length == 1) ? new Class[]{Integer.TYPE} : (str2.equals(C3397x.m6972b("006LchSdDcccjdg2e")) && objArr != null && objArr.length == 2) ? new Class[]{Object.class, Object[].class} : (str2.equals(C3397x.m6972b("013HehCehLecTbbeRehehchee(fe")) && objArr != null && objArr.length == 1) ? new Class[]{Boolean.TYPE} : m8167a(objArr);
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = clsArrM8167a.length;
        for (int i11 = 0; i11 < length; i11++) {
            Class<?> cls = clsArrM8167a[i11];
            stringBuffer.append(cls == null ? "" : cls.getName());
        }
        String str3 = superclass.getName() + "#" + str2 + "#" + objArr.length + stringBuffer.toString();
        Method method = f6060d.get(str3);
        Class<?> cls2 = Void.TYPE;
        if (method != null) {
            boolean zIsStatic = Modifier.isStatic(method.getModifiers());
            if (obj == null) {
                z11 = zIsStatic;
            } else if (!zIsStatic) {
                z11 = true;
            }
            if (z11 && m8166a(method.getParameterTypes(), clsArrM8167a)) {
                method.setAccessible(true);
                if (method.getReturnType() == cls2) {
                    method.invoke(obj, objArr);
                    return null;
                }
                return (T) method.invoke(obj, objArr);
            }
        }
        while (superclass != null) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str2, clsArrM8167a);
                f6060d.put(str3, declaredMethod);
                declaredMethod.setAccessible(true);
                if (declaredMethod.getReturnType() == cls2) {
                    declaredMethod.invoke(obj, objArr);
                    return null;
                }
                return (T) declaredMethod.invoke(obj, objArr);
            } catch (InvocationTargetException e11) {
                throw e11;
            } catch (Throwable unused) {
                superclass = superclass.getSuperclass();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("className: ");
        Object obj2 = str;
        if (obj != null) {
            obj2 = obj.getClass();
        }
        sb2.append(obj2);
        sb2.append(", methodName: ");
        sb2.append(str2);
        throw new NoSuchMethodException(sb2.toString());
    }

    /* renamed from: a */
    private static <T> T m8161a(String str, String str2) throws Throwable {
        Field declaredField;
        ArrayList arrayList = new ArrayList();
        for (Class<?> clsM8157a = m8157a(str); clsM8157a != null; clsM8157a = clsM8157a.getSuperclass()) {
            arrayList.add(clsM8157a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                declaredField = ((Class) it.next()).getDeclaredField(str2);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                return (T) declaredField.get(null);
            }
        }
        throw new NoSuchFieldException("className: " + str + ", fieldName: " + str2);
    }

    /* renamed from: a */
    private static void m8164a(String str, String str2, Object obj) throws Throwable {
        Field declaredField;
        ArrayList arrayList = new ArrayList();
        for (Class<?> clsM8157a = m8157a(str); clsM8157a != null; clsM8157a = clsM8157a.getSuperclass()) {
            arrayList.add(clsM8157a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                declaredField = ((Class) it.next()).getDeclaredField(str2);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(null, obj);
                return;
            }
        }
        throw new NoSuchFieldException("className: " + str + ", fieldName: " + str2 + ", value: " + String.valueOf(obj));
    }

    /* renamed from: a */
    private static <T> T m8158a(Object obj, String str) throws Throwable {
        Field declaredField;
        if (!(obj instanceof List) && !obj.getClass().isArray()) {
            if (obj instanceof Map) {
                return (T) ((Map) obj).get(str);
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                arrayList.add(superclass);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    declaredField = ((Class) it.next()).getDeclaredField(str);
                } catch (Throwable unused) {
                    declaredField = null;
                }
                if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    return (T) declaredField.get(obj);
                }
            }
            throw new NoSuchFieldException("className: " + obj.getClass() + ", fieldName: " + str);
        }
        return (T) m8168b(obj, str);
    }

    /* renamed from: a */
    private static void m8163a(Object obj, String str, Object obj2) throws Throwable {
        Field declaredField;
        if (!(obj instanceof List) && !obj.getClass().isArray()) {
            if (obj instanceof Map) {
                ((Map) obj).put(str, obj2);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                arrayList.add(superclass);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    declaredField = ((Class) it.next()).getDeclaredField(str);
                } catch (Throwable unused) {
                    declaredField = null;
                }
                if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    declaredField.set(obj, obj2);
                    return;
                }
            }
            throw new NoSuchFieldException("className: " + obj.getClass() + ", fieldName: " + str + ", value: " + String.valueOf(obj2));
        }
        m8170b(obj, str, obj2);
    }
}
