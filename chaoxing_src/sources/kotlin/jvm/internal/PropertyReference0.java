package kotlin.jvm.internal;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36575o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class PropertyReference0 extends PropertyReference implements InterfaceC36575o {
    public PropertyReference0() {
    }

    @InterfaceC35332b1(version = "1.1")
    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.reflect.InterfaceC36574n
    public InterfaceC36575o.a getGetter() {
        return ((InterfaceC36575o) getReflected()).getGetter();
    }

    @InterfaceC35332b1(version = "1.4")
    public PropertyReference0(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC35724c computeReflected() {
        return C35661n0.m144355t(this);
    }

    @Override // kotlin.reflect.InterfaceC36575o
    @InterfaceC35332b1(version = "1.1")
    public Object getDelegate() {
        return ((InterfaceC36575o) getReflected()).getDelegate();
    }

    @Override // q50.InterfaceC39199a
    public Object invoke() {
        return get();
    }
}
