package kotlin.jvm.internal;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35737h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MutablePropertyReference1Impl extends MutablePropertyReference1 {
    public MutablePropertyReference1Impl(InterfaceC35737h interfaceC35737h, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((InterfaceC35670s) interfaceC35737h).mo144319c(), str, str2, !(interfaceC35737h instanceof InterfaceC35725d) ? 1 : 0);
    }

    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public void set(Object obj, Object obj2) {
        getSetter().call(obj, obj2);
    }

    @InterfaceC35332b1(version = "1.4")
    public MutablePropertyReference1Impl(Class cls, String str, String str2, int i11) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i11);
    }

    @InterfaceC35332b1(version = "1.4")
    public MutablePropertyReference1Impl(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
