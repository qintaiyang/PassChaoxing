package p1070x1;

import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41268d implements InterfaceC41273i, InterfaceC41274j {
    @Override // p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final Object mo167035a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // p1070x1.InterfaceC41273i, p1070x1.InterfaceC41274j
    /* renamed from: a */
    public final boolean mo167036a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    @Override // p1070x1.InterfaceC41273i
    /* renamed from: b */
    public final Object mo167037b(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }
}
