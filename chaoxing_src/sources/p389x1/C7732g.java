package p389x1;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import org.json.alipay.b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7732g implements InterfaceC7734i, InterfaceC7735j {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // p389x1.InterfaceC7735j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo25339a(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objM25346b;
        TreeMap treeMap = new TreeMap();
        Class<?> superclass = obj.getClass();
        while (true) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (superclass.equals(Object.class)) {
                return treeMap;
            }
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field == null || "this$0".equals(field.getName())) {
                        objM25346b = null;
                    } else {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            field.setAccessible(zIsAccessible);
                            objM25346b = C7731f.m25346b(obj2);
                        }
                    }
                    if (objM25346b != null) {
                        treeMap.put(field.getName(), objM25346b);
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
    }

    @Override // p389x1.InterfaceC7734i, p389x1.InterfaceC7735j
    /* renamed from: a */
    public final boolean mo25340a(Class<?> cls) {
        return true;
    }

    @Override // p389x1.InterfaceC7734i
    /* renamed from: b */
    public final Object mo25341b(Object obj, Type type) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException {
        if (!obj.getClass().equals(b.class)) {
            return null;
        }
        b bVar = (b) obj;
        Class superclass = (Class) type;
        Object objNewInstance = superclass.newInstance();
        while (!superclass.equals(Object.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (bVar.b(name)) {
                        field.setAccessible(true);
                        field.set(objNewInstance, C7730e.m25343a(bVar.a(name), genericType));
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        return objNewInstance;
    }
}
