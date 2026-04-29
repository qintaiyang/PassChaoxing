package kotlin.jvm.internal;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36577q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class PropertyReference2 extends PropertyReference implements InterfaceC36577q {
    public PropertyReference2() {
    }

    @InterfaceC35332b1(version = "1.4")
    public PropertyReference2(Class cls, String str, String str2, int i11) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i11);
    }

    @Override // kotlin.reflect.InterfaceC36574n
    public InterfaceC36577q.a getGetter() {
        return ((InterfaceC36577q) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC35724c computeReflected() {
        return C35661n0.m144357v(this);
    }

    @Override // kotlin.reflect.InterfaceC36577q
    @InterfaceC35332b1(version = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((InterfaceC36577q) getReflected()).getDelegate(obj, obj2);
    }

    @Override // q50.InterfaceC39214p
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }
}
