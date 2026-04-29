package p1070x1;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C38428a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41265a implements InterfaceC41273i, InterfaceC41274j {
    @Override // p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final Object mo167035a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C41270f.m167042b(obj2));
        }
        return arrayList;
    }

    @Override // p1070x1.InterfaceC41273i, p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final boolean mo167036a(Class<?> cls) {
        return cls.isArray();
    }

    @Override // p1070x1.InterfaceC41273i
    /* renamed from: b */
    public final Object mo167037b(Object obj, Type type) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (!obj.getClass().equals(C38428a.class)) {
            return null;
        }
        C38428a c38428a = (C38428a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int iM158125a = c38428a.m158125a();
            Object objNewInstance = Array.newInstance(componentType, iM158125a);
            for (int i11 = 0; i11 < iM158125a; i11++) {
                Array.set(objNewInstance, i11, C41269e.m167039a(c38428a.m158126a(i11), componentType));
            }
            return objNewInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }
}
