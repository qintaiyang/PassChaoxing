package p1070x1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.alipay.C38429b;
import org.json.alipay.JSONException;
import p1107y1.C41510a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41272h implements InterfaceC41273i, InterfaceC41274j {
    @Override // p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final Object mo167035a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw new IllegalArgumentException("Map key must be String!");
            }
            treeMap.put((String) entry.getKey(), C41270f.m167042b(entry.getValue()));
        }
        return treeMap;
    }

    /* renamed from: c */
    public static Map<Object, Object> m167043c(Type type) {
        while (type != Properties.class) {
            if (type == Hashtable.class) {
                return new Hashtable();
            }
            if (type == IdentityHashMap.class) {
                return new IdentityHashMap();
            }
            if (type == SortedMap.class || type == TreeMap.class) {
                return new TreeMap();
            }
            if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
                return new ConcurrentHashMap();
            }
            if (type == Map.class || type == HashMap.class) {
                return new HashMap();
            }
            if (type == LinkedHashMap.class) {
                return new LinkedHashMap();
            }
            if (!(type instanceof ParameterizedType)) {
                Class cls = (Class) type;
                if (cls.isInterface()) {
                    throw new IllegalArgumentException("unsupport type " + type);
                }
                try {
                    return (Map) cls.newInstance();
                } catch (Exception e11) {
                    throw new IllegalArgumentException("unsupport type " + type, e11);
                }
            }
            type = ((ParameterizedType) type).getRawType();
        }
        return new Properties();
    }

    @Override // p1070x1.InterfaceC41273i, p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final boolean mo167036a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }

    @Override // p1070x1.InterfaceC41273i
    /* renamed from: b */
    public final Object mo167037b(Object obj, Type type) throws JSONException {
        Object objM167039a;
        if (!obj.getClass().equals(C38429b.class)) {
            return null;
        }
        C38429b c38429b = (C38429b) obj;
        Map<Object, Object> mapM167043c = m167043c(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                Iterator itM158131a = c38429b.m158131a();
                while (itM158131a.hasNext()) {
                    String str = (String) itM158131a.next();
                    if (C41510a.m167927b((Class) type3)) {
                        objM167039a = c38429b.m158130a(str);
                    } else {
                        objM167039a = C41269e.m167039a(c38429b.m158130a(str), type3);
                    }
                    mapM167043c.put(str, objM167039a);
                }
                return mapM167043c;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }
}
