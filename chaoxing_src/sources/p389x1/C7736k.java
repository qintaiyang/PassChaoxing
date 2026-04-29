package p389x1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7736k implements InterfaceC7734i {
    @Override // p389x1.InterfaceC7734i, p389x1.InterfaceC7735j
    /* renamed from: a */
    public final boolean mo25340a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }

    @Override // p389x1.InterfaceC7734i
    /* renamed from: b */
    public final Object mo25341b(Object obj, Type type) {
        Type type2;
        if (!obj.getClass().equals(a.class)) {
            return null;
        }
        a aVar = (a) obj;
        HashSet hashSet = new HashSet();
        if (type instanceof ParameterizedType) {
            type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        } else {
            type2 = Object.class;
        }
        for (int i9 = 0; i9 < aVar.a(); i9++) {
            hashSet.add(C7730e.m25343a(aVar.a(i9), type2));
        }
        return hashSet;
    }
}
