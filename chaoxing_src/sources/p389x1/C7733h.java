package p389x1;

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
import org.json.alipay.b;
import p399y1.C7800a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7733h implements InterfaceC7734i, InterfaceC7735j {
    @Override // p389x1.InterfaceC7735j
    /* renamed from: a */
    public final Object mo25339a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw new IllegalArgumentException("Map key must be String!");
            }
            treeMap.put((String) entry.getKey(), C7731f.m25346b(entry.getValue()));
        }
        return treeMap;
    }

    /* renamed from: c */
    public static Map<Object, Object> m25347c(Type type) {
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
                } catch (Exception e10) {
                    throw new IllegalArgumentException("unsupport type " + type, e10);
                }
            }
            type = ((ParameterizedType) type).getRawType();
        }
        return new Properties();
    }

    @Override // p389x1.InterfaceC7734i, p389x1.InterfaceC7735j
    /* renamed from: a */
    public final boolean mo25340a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }

    @Override // p389x1.InterfaceC7734i
    /* renamed from: b */
    public final Object mo25341b(Object obj, Type type) {
        Object objM25343a;
        if (!obj.getClass().equals(b.class)) {
            return null;
        }
        b bVar = (b) obj;
        Map<Object, Object> mapM25347c = m25347c(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                Iterator itA = bVar.a();
                while (itA.hasNext()) {
                    String str = (String) itA.next();
                    if (C7800a.m25743b((Class) type3)) {
                        objM25343a = bVar.a(str);
                    } else {
                        objM25343a = C7730e.m25343a(bVar.a(str), type3);
                    }
                    mapM25347c.put(str, objM25343a);
                }
                return mapM25347c;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }
}
