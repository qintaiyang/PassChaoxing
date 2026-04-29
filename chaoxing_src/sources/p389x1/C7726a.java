package p389x1;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7726a implements InterfaceC7734i, InterfaceC7735j {
    @Override // p389x1.InterfaceC7735j
    /* renamed from: a */
    public final Object mo25339a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C7731f.m25346b(obj2));
        }
        return arrayList;
    }

    @Override // p389x1.InterfaceC7734i, p389x1.InterfaceC7735j
    /* renamed from: a */
    public final boolean mo25340a(Class<?> cls) {
        return cls.isArray();
    }

    @Override // p389x1.InterfaceC7734i
    /* renamed from: b */
    public final Object mo25341b(Object obj, Type type) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (!obj.getClass().equals(a.class)) {
            return null;
        }
        a aVar = (a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int iA = aVar.a();
            Object objNewInstance = Array.newInstance(componentType, iA);
            for (int i9 = 0; i9 < iA; i9++) {
                Array.set(objNewInstance, i9, C7730e.m25343a(aVar.a(i9), componentType));
            }
            return objNewInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }
}
