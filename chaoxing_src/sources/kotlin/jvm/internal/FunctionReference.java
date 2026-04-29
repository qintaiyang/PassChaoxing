package kotlin.jvm.internal;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FunctionReference extends CallableReference implements InterfaceC35637b0, InterfaceC35738i {
    private final int arity;

    @InterfaceC35332b1(version = "1.4")
    private final int flags;

    public FunctionReference(int i11) {
        this(i11, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && C35645f0.m144267g(getBoundReceiver(), functionReference.getBoundReceiver()) && C35645f0.m144267g(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof InterfaceC35738i) {
            return obj.equals(compute());
        }
        return false;
    }

    @InterfaceC35332b1(version = "1.1")
    public FunctionReference(int i11, Object obj) {
        this(i11, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.InterfaceC35637b0
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.jvm.internal.CallableReference
    @InterfaceC35332b1(version = "1.1")
    public InterfaceC35738i getReflected() {
        return (InterfaceC35738i) super.getReflected();
    }

    @InterfaceC35332b1(version = "1.4")
    public FunctionReference(int i11, Object obj, Class cls, String str, String str2, int i12) {
        super(obj, cls, str, str2, (i12 & 1) == 1);
        this.arity = i11;
        this.flags = i12 >> 1;
    }

    @Override // kotlin.jvm.internal.CallableReference
    @InterfaceC35332b1(version = "1.1")
    public InterfaceC35724c computeReflected() {
        return C35661n0.m144338c(this);
    }

    public int hashCode() {
        int iHashCode;
        if (getOwner() == null) {
            iHashCode = 0;
        } else {
            iHashCode = getOwner().hashCode() * 31;
        }
        return ((iHashCode + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    @InterfaceC35332b1(version = "1.1")
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    @InterfaceC35332b1(version = "1.1")
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    @InterfaceC35332b1(version = "1.1")
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.InterfaceC35738i
    @InterfaceC35332b1(version = "1.1")
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.1")
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC35724c interfaceC35724cCompute = compute();
        if (interfaceC35724cCompute != this) {
            return interfaceC35724cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + C35661n0.f133679b;
    }
}
