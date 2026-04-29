package kotlin.jvm.internal;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36571k;
import kotlin.reflect.InterfaceC36575o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements InterfaceC36571k {
    public MutablePropertyReference0() {
    }

    @InterfaceC35332b1(version = "1.1")
    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.reflect.InterfaceC36574n
    public InterfaceC36575o.a getGetter() {
        return ((InterfaceC36571k) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.InterfaceC35739j
    public InterfaceC36571k.a getSetter() {
        return ((InterfaceC36571k) getReflected()).getSetter();
    }

    @InterfaceC35332b1(version = "1.4")
    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC35724c computeReflected() {
        return C35661n0.m144345j(this);
    }

    @Override // kotlin.reflect.InterfaceC36575o
    @InterfaceC35332b1(version = "1.1")
    public Object getDelegate() {
        return ((InterfaceC36571k) getReflected()).getDelegate();
    }

    @Override // q50.InterfaceC39199a
    public Object invoke() {
        return get();
    }
}
