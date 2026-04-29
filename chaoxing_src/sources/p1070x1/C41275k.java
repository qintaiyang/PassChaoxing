package p1070x1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C38428a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41275k implements InterfaceC41273i {
    @Override // p1070x1.InterfaceC41273i, p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final boolean mo167036a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }

    @Override // p1070x1.InterfaceC41273i
    /* renamed from: b */
    public final Object mo167037b(Object obj, Type type) {
        Type type2;
        if (!obj.getClass().equals(C38428a.class)) {
            return null;
        }
        C38428a c38428a = (C38428a) obj;
        HashSet hashSet = new HashSet();
        if (type instanceof ParameterizedType) {
            type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        } else {
            type2 = Object.class;
        }
        for (int i11 = 0; i11 < c38428a.m158125a(); i11++) {
            hashSet.add(C41269e.m167039a(c38428a.m158126a(i11), type2));
        }
        return hashSet;
    }
}
