package p389x1;

import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7729d implements InterfaceC7734i, InterfaceC7735j {
    @Override // p389x1.InterfaceC7735j
    /* renamed from: a */
    public final Object mo25339a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // p389x1.InterfaceC7734i, p389x1.InterfaceC7735j
    /* renamed from: a */
    public final boolean mo25340a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    @Override // p389x1.InterfaceC7734i
    /* renamed from: b */
    public final Object mo25341b(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }
}
