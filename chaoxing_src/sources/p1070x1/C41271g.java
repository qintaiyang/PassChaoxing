package p1070x1;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import org.json.alipay.C38429b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41271g implements InterfaceC41273i, InterfaceC41274j {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // p1070x1.InterfaceC41274j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo167035a(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objM167042b;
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
                        objM167042b = null;
                    } else {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            field.setAccessible(zIsAccessible);
                            objM167042b = C41270f.m167042b(obj2);
                        }
                    }
                    if (objM167042b != null) {
                        treeMap.put(field.getName(), objM167042b);
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
    }

    @Override // p1070x1.InterfaceC41273i, p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final boolean mo167036a(Class<?> cls) {
        return true;
    }

    @Override // p1070x1.InterfaceC41273i
    /* renamed from: b */
    public final Object mo167037b(Object obj, Type type) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException {
        if (!obj.getClass().equals(C38429b.class)) {
            return null;
        }
        C38429b c38429b = (C38429b) obj;
        Class superclass = (Class) type;
        Object objNewInstance = superclass.newInstance();
        while (!superclass.equals(Object.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (c38429b.m158132b(name)) {
                        field.setAccessible(true);
                        field.set(objNewInstance, C41269e.m167039a(c38429b.m158130a(name), genericType));
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        return objNewInstance;
    }
}
