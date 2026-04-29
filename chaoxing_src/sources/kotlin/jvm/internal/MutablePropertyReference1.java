package kotlin.jvm.internal;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36572l;
import kotlin.reflect.InterfaceC36576p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements InterfaceC36572l {
    public MutablePropertyReference1() {
    }

    @InterfaceC35332b1(version = "1.1")
    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.reflect.InterfaceC36574n
    public InterfaceC36576p.a getGetter() {
        return ((InterfaceC36572l) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.InterfaceC35739j
    public InterfaceC36572l.a getSetter() {
        return ((InterfaceC36572l) getReflected()).getSetter();
    }

    @InterfaceC35332b1(version = "1.4")
    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC35724c computeReflected() {
        return C35661n0.m144346k(this);
    }

    @Override // kotlin.reflect.InterfaceC36576p
    @InterfaceC35332b1(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((InterfaceC36572l) getReflected()).getDelegate(obj);
    }

    @Override // q50.InterfaceC39210l
    public Object invoke(Object obj) {
        return get(obj);
    }
}
