package cn.fly.tools.utils;

import cn.fly.commons.C3397x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.C36700v0;
import org.json.JSONArray;
import org.json.JSONObject;
import p774n2.C37850f;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HashonHelper implements PublicMemberKeeper {

    /* renamed from: cn.fly.tools.utils.HashonHelper$a */
    public interface InterfaceC3494a {
        /* renamed from: a */
        Object m8139a();
    }

    /* renamed from: a */
    private static <T> HashMap<String, T> m8133a(JSONObject jSONObject) throws Throwable {
        com.alibaba.fastjson2.JSONObject jSONObject2 = (HashMap<String, T>) new HashMap();
        Iterator itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String str = (String) itKeys.next();
            Object objOpt = jSONObject.opt(str);
            if (JSONObject.NULL.equals(objOpt)) {
                objOpt = null;
            }
            if (objOpt != null) {
                if (objOpt instanceof JSONObject) {
                    objOpt = m8133a((JSONObject) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    objOpt = m8132a((JSONArray) objOpt);
                }
                jSONObject2.put(str, objOpt);
            }
        }
        return jSONObject2;
    }

    public static <T> HashMap<String, T> fromJson(String str) {
        if (str == null || str.isEmpty()) {
            return new HashMap<>();
        }
        try {
            if (str.startsWith("[") && str.endsWith("]")) {
                str = "{\"fakelist\":" + str + C37850f.f139769d;
            }
            return m8133a(new JSONObject(str));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7935w(str);
            FlyLog.getInstance().m7936w(th2);
            return new HashMap<>();
        }
    }

    /* renamed from: b */
    private static ArrayList<?> m8137b(Object obj) {
        int i11 = 0;
        if (obj instanceof byte[]) {
            ArrayList<?> arrayList = new ArrayList<>();
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            while (i11 < length) {
                arrayList.add(Byte.valueOf(bArr[i11]));
                i11++;
            }
            return arrayList;
        }
        if (obj instanceof short[]) {
            ArrayList<?> arrayList2 = new ArrayList<>();
            short[] sArr = (short[]) obj;
            int length2 = sArr.length;
            while (i11 < length2) {
                arrayList2.add(Short.valueOf(sArr[i11]));
                i11++;
            }
            return arrayList2;
        }
        if (obj instanceof int[]) {
            ArrayList<?> arrayList3 = new ArrayList<>();
            int[] iArr = (int[]) obj;
            int length3 = iArr.length;
            while (i11 < length3) {
                arrayList3.add(Integer.valueOf(iArr[i11]));
                i11++;
            }
            return arrayList3;
        }
        if (obj instanceof long[]) {
            ArrayList<?> arrayList4 = new ArrayList<>();
            long[] jArr = (long[]) obj;
            int length4 = jArr.length;
            while (i11 < length4) {
                arrayList4.add(Long.valueOf(jArr[i11]));
                i11++;
            }
            return arrayList4;
        }
        if (obj instanceof float[]) {
            ArrayList<?> arrayList5 = new ArrayList<>();
            float[] fArr = (float[]) obj;
            int length5 = fArr.length;
            while (i11 < length5) {
                arrayList5.add(Float.valueOf(fArr[i11]));
                i11++;
            }
            return arrayList5;
        }
        if (obj instanceof double[]) {
            ArrayList<?> arrayList6 = new ArrayList<>();
            double[] dArr = (double[]) obj;
            int length6 = dArr.length;
            while (i11 < length6) {
                arrayList6.add(Double.valueOf(dArr[i11]));
                i11++;
            }
            return arrayList6;
        }
        if (obj instanceof char[]) {
            ArrayList<?> arrayList7 = new ArrayList<>();
            char[] cArr = (char[]) obj;
            int length7 = cArr.length;
            while (i11 < length7) {
                arrayList7.add(Character.valueOf(cArr[i11]));
                i11++;
            }
            return arrayList7;
        }
        if (!(obj instanceof boolean[])) {
            if (obj instanceof String[]) {
                return new ArrayList<>(Arrays.asList((String[]) obj));
            }
            return null;
        }
        ArrayList<?> arrayList8 = new ArrayList<>();
        boolean[] zArr = (boolean[]) obj;
        int length8 = zArr.length;
        while (i11 < length8) {
            arrayList8.add(Boolean.valueOf(zArr[i11]));
            i11++;
        }
        return arrayList8;
    }

    /* renamed from: c */
    private static Object m8138c(Object obj) throws Throwable {
        if (obj == null || obj.getClass().isPrimitive() || (obj instanceof String) || (obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean)) {
            return obj;
        }
        if (obj instanceof InterfaceC3494a) {
            return m8138c(((InterfaceC3494a) obj).m8139a());
        }
        if (obj instanceof Enum) {
            HashMap map = new HashMap();
            map.put(C3397x.m6972b("004ed:cfce"), ((Enum) obj).name());
            return map;
        }
        if (obj.getClass().isArray()) {
            ArrayList arrayList = new ArrayList();
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                arrayList.add(m8138c(Array.get(obj, i11)));
            }
            return arrayList;
        }
        if (obj instanceof Collection) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                arrayList2.add(m8138c(it.next()));
            }
            return arrayList2;
        }
        if (obj instanceof Map) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    map2.put((String) key, m8138c(entry.getValue()));
                }
            }
            return map2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Class<?> superclass = obj.getClass(); !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            arrayList3.add(0, superclass);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            for (Field field : ((Class) it2.next()).getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.getName().contains("$")) {
                    arrayList4.add(field);
                }
            }
        }
        HashMap map3 = new HashMap();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            Field field2 = (Field) it3.next();
            field2.setAccessible(true);
            map3.put(field2.getName(), m8138c(field2.get(obj)));
        }
        return map3;
    }

    public static String format(String str) {
        try {
            return m8131a("", (HashMap<String, Object>) fromJson(str));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return "";
        }
    }

    public static <T> String fromHashMap(HashMap<String, T> map) {
        try {
            JSONObject jSONObjectM8135a = m8135a((HashMap) map);
            return jSONObjectM8135a == null ? "" : jSONObjectM8135a.toString();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return "";
        }
    }

    public static String fromObject(Object obj) {
        Object objM8138c;
        try {
            objM8138c = m8138c(obj);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            objM8138c = null;
        }
        if (objM8138c == null) {
            return "";
        }
        if (objM8138c instanceof ArrayList) {
            HashMap map = new HashMap();
            map.put(C3397x.m6972b("004fZcheh7h"), objM8138c);
            return fromHashMap(map).substring(8, r2.length() - 1).trim();
        }
        return fromHashMap((HashMap) objM8138c);
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        HashMap mapFromJson = fromJson(str);
        Object obj = mapFromJson;
        if (str.startsWith("[")) {
            obj = mapFromJson;
            if (str.endsWith("]")) {
                obj = mapFromJson.get(C3397x.m6972b("0088de2cFdg3ef'chehMh"));
            }
        }
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            return (T) m8129a(obj, cls, genericSuperclass instanceof ParameterizedType ? ((ParameterizedType) genericSuperclass).getActualTypeArguments() : null);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* renamed from: a */
    private static ArrayList<Object> m8132a(JSONArray jSONArray) throws Throwable {
        ArrayList<Object> arrayList = new ArrayList<>();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            Object objOpt = jSONArray.opt(i11);
            if (objOpt instanceof JSONObject) {
                objOpt = m8133a((JSONObject) objOpt);
            } else if (objOpt instanceof JSONArray) {
                objOpt = m8132a((JSONArray) objOpt);
            }
            arrayList.add(objOpt);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static <T> JSONObject m8135a(HashMap<String, T> map) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, T> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof HashMap) {
                value = m8135a((HashMap) value);
            } else if (value instanceof ArrayList) {
                value = m8134a((ArrayList<Object>) value);
            } else if (m8136a(value)) {
                value = m8134a((ArrayList<Object>) m8137b(value));
            }
            jSONObject.put(entry.getKey(), value);
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static boolean m8136a(Object obj) {
        return (obj instanceof byte[]) || (obj instanceof short[]) || (obj instanceof int[]) || (obj instanceof long[]) || (obj instanceof float[]) || (obj instanceof double[]) || (obj instanceof char[]) || (obj instanceof boolean[]) || (obj instanceof String[]);
    }

    /* renamed from: a */
    private static JSONArray m8134a(ArrayList<Object> arrayList) throws Throwable {
        JSONArray jSONArray = new JSONArray();
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof HashMap) {
                next = m8135a((HashMap) next);
            } else if (next instanceof ArrayList) {
                next = m8134a((ArrayList<Object>) next);
            }
            jSONArray.put(next);
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static String m8131a(String str, HashMap<String, Object> map) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{\n");
        String str2 = str + "\t";
        int i11 = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (i11 > 0) {
                sb2.append(",\n");
            }
            sb2.append(str2);
            sb2.append(C36700v0.f136558b);
            sb2.append(entry.getKey());
            sb2.append("\":");
            Object value = entry.getValue();
            if (value instanceof HashMap) {
                sb2.append(m8131a(str2, (HashMap<String, Object>) value));
            } else if (value instanceof ArrayList) {
                sb2.append(m8130a(str2, (ArrayList<Object>) value));
            } else if (value instanceof String) {
                sb2.append(C36700v0.f136558b);
                sb2.append(value);
                sb2.append(C36700v0.f136558b);
            } else {
                sb2.append(value);
            }
            i11++;
        }
        sb2.append('\n');
        sb2.append(str);
        sb2.append('}');
        return sb2.toString();
    }

    /* renamed from: a */
    private static String m8130a(String str, ArrayList<Object> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[\n");
        String str2 = str + "\t";
        Iterator<Object> it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i11 > 0) {
                sb2.append(",\n");
            }
            sb2.append(str2);
            if (next instanceof HashMap) {
                sb2.append(m8131a(str2, (HashMap<String, Object>) next));
            } else if (next instanceof ArrayList) {
                sb2.append(m8130a(str2, (ArrayList<Object>) next));
            } else if (next instanceof String) {
                sb2.append(C36700v0.f136558b);
                sb2.append(next);
                sb2.append(C36700v0.f136558b);
            } else {
                sb2.append(next);
            }
            i11++;
        }
        sb2.append('\n');
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX WARN: Type inference failed for: r9v11, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.util.Map] */
    /* renamed from: a */
    private static <T> T m8129a(Object obj, Class<T> cls, Type[] typeArr) throws Throwable {
        Field declaredField;
        Type type;
        Type type2;
        Object objM8129a;
        Object objM8129a2;
        int i11 = 0;
        if (!cls.isPrimitive() && !Number.class.isAssignableFrom(cls) && !cls.equals(Character.class)) {
            if (InterfaceC3494a.class.isAssignableFrom(cls)) {
                try {
                    return (T) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(cls.getName()), C3397x.m6972b("0072cc:cf?cfFe$fgde"), obj);
                } catch (Throwable unused) {
                    return null;
                }
            }
            if (cls.equals(String.class) || cls.equals(Boolean.class)) {
                return obj;
            }
            if (cls.isEnum()) {
                return (T) Enum.valueOf(cls, String.valueOf(((HashMap) obj).get(C3397x.m6972b("004ed?cfce"))));
            }
            if (cls.isArray()) {
                ArrayList arrayList = (ArrayList) obj;
                Class<?> componentType = cls.getComponentType();
                T t11 = (T) Array.newInstance(componentType, arrayList.size());
                int size = arrayList.size();
                while (i11 < size) {
                    Array.set(t11, i11, m8129a(arrayList.get(i11), componentType, null));
                    i11++;
                }
                return t11;
            }
            if (Collection.class.isAssignableFrom(cls)) {
                ?? r92 = (T) ((Collection) cls.newInstance());
                Type type3 = (typeArr == null || typeArr.length <= 0) ? null : typeArr[0];
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i11 < size2) {
                    if (type3 != null && (type3 instanceof Class) && !type3.equals(Object.class)) {
                        r92.add(m8129a(arrayList2.get(i11), (Class) type3, null));
                    } else if (type3 != null && (type3 instanceof ParameterizedType)) {
                        ParameterizedType parameterizedType = (ParameterizedType) type3;
                        r92.add(m8129a(arrayList2.get(i11), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments()));
                    } else {
                        r92.add(arrayList2.get(i11));
                    }
                    i11++;
                }
                return r92;
            }
            if (Map.class.isAssignableFrom(cls)) {
                ?? r93 = (T) ((Map) cls.newInstance());
                if (typeArr == null || typeArr.length <= 1) {
                    type = null;
                    type2 = null;
                } else {
                    type2 = typeArr[0];
                    type = typeArr[1];
                }
                HashMap map = (HashMap) obj;
                for (Object obj2 : map.keySet()) {
                    if (type2 != null && (type2 instanceof Class) && !type.equals(Object.class)) {
                        objM8129a = m8129a(obj2, (Class) type2, null);
                    } else if (type2 == null || !(type2 instanceof ParameterizedType)) {
                        objM8129a = obj2;
                    } else {
                        ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                        objM8129a = m8129a(obj2, (Class) parameterizedType2.getRawType(), parameterizedType2.getActualTypeArguments());
                    }
                    if (type != null && (type instanceof Class) && !type.equals(Object.class)) {
                        objM8129a2 = m8129a(map.get(obj2), (Class) type, null);
                    } else if (type != null && (type instanceof ParameterizedType)) {
                        ParameterizedType parameterizedType3 = (ParameterizedType) type;
                        objM8129a2 = m8129a(map.get(obj2), (Class) parameterizedType3.getRawType(), parameterizedType3.getActualTypeArguments());
                    } else {
                        objM8129a2 = map.get(obj2);
                    }
                    r93.put(objM8129a, objM8129a2);
                }
                return r93;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Class<T> superclass = cls; !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                arrayList3.add(superclass);
            }
            HashMap map2 = (HashMap) obj;
            HashMap map3 = new HashMap();
            for (String str : map2.keySet()) {
                if (map2.get(str) != null) {
                    Iterator it = arrayList3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            try {
                                declaredField = ((Class) it.next()).getDeclaredField(str);
                            } catch (Throwable unused2) {
                                declaredField = null;
                            }
                            if (declaredField != null) {
                                map3.put(str, declaredField);
                                break;
                            }
                        }
                    }
                }
            }
            T t12 = (T) ReflectHelper.newInstance(ReflectHelper.getName(cls), new Object[0]);
            for (String str2 : map3.keySet()) {
                Object obj3 = map2.get(str2);
                Field field = (Field) map3.get(str2);
                Class<?> type4 = field.getType();
                Type genericType = field.getGenericType();
                Type[] actualTypeArguments = genericType instanceof ParameterizedType ? ((ParameterizedType) genericType).getActualTypeArguments() : null;
                field.setAccessible(true);
                field.set(t12, m8129a(obj3, type4, actualTypeArguments));
            }
            return t12;
        }
        if (!cls.equals(Boolean.TYPE) && !cls.equals(Boolean.class)) {
            if (!cls.equals(Character.TYPE) && !cls.equals(Character.class)) {
                if (!cls.equals(Byte.TYPE) && !cls.equals(Byte.class)) {
                    if (!cls.equals(Short.TYPE) && !cls.equals(Short.class)) {
                        if (!cls.equals(Integer.TYPE) && !cls.equals(Integer.class)) {
                            if (!cls.equals(Long.TYPE) && !cls.equals(Long.class)) {
                                if (!cls.equals(Float.TYPE) && !cls.equals(Float.class)) {
                                    return (T) Double.valueOf(String.valueOf(obj));
                                }
                                return (T) Float.valueOf(String.valueOf(obj));
                            }
                            return (T) Long.valueOf(String.valueOf(obj));
                        }
                        return (T) Integer.valueOf(String.valueOf(obj));
                    }
                    return (T) Short.valueOf(String.valueOf(obj));
                }
                return (T) Byte.valueOf(String.valueOf(obj));
            }
            return (T) Character.valueOf(String.valueOf(obj).charAt(0));
        }
        return (T) Boolean.valueOf(C3397x.m6972b("004hLcicf*e").equals(String.valueOf(obj)));
    }
}
