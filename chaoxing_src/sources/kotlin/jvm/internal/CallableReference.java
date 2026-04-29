package kotlin.jvm.internal;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35737h;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KParameter;
import kotlin.reflect.KVisibility;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class CallableReference implements InterfaceC35724c, Serializable {

    @InterfaceC35332b1(version = "1.1")
    public static final Object NO_RECEIVER = NoReceiver.INSTANCE;

    @InterfaceC35332b1(version = "1.4")
    private final boolean isTopLevel;

    @InterfaceC35332b1(version = "1.4")
    private final String name;

    @InterfaceC35332b1(version = "1.4")
    private final Class owner;

    @InterfaceC35332b1(version = "1.1")
    protected final Object receiver;
    private transient InterfaceC35724c reflected;

    @InterfaceC35332b1(version = "1.4")
    private final String signature;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35332b1(version = "1.2")
    public static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE = new NoReceiver();

        private Object readResolve() throws ObjectStreamException {
            return INSTANCE;
        }

        private NoReceiver() {
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    public abstract InterfaceC35724c computeReflected();

    @InterfaceC35332b1(version = "1.1")
    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    @InterfaceC35332b1(version = "1.1")
    public InterfaceC35724c compute() {
        InterfaceC35724c interfaceC35724c = this.reflected;
        if (interfaceC35724c != null) {
            return interfaceC35724c;
        }
        InterfaceC35724c interfaceC35724cComputeReflected = computeReflected();
        this.reflected = interfaceC35724cComputeReflected;
        return interfaceC35724cComputeReflected;
    }

    @InterfaceC35332b1(version = "1.1")
    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public String getName() {
        return this.name;
    }

    public InterfaceC35737h getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C35661n0.m144342g(cls) : C35661n0.m144339d(cls);
    }

    public String getSignature() {
        return this.signature;
    }

    @InterfaceC35332b1(version = "1.4")
    public CallableReference(Object obj, Class cls, String str, String str2, boolean z11) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z11;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public Object call(Object... objArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Object objCall = getReflected().call(objArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return objCall;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    @Override // kotlin.reflect.InterfaceC35723b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    @InterfaceC35332b1(version = "1.1")
    public InterfaceC35724c getReflected() {
        InterfaceC35724c interfaceC35724cCompute = compute();
        if (interfaceC35724cCompute != this) {
            return interfaceC35724cCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public InterfaceC36578r getReturnType() {
        return getReflected().getReturnType();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.1")
    public List<InterfaceC36579s> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.1")
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.1")
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.1")
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.1")
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @InterfaceC35332b1(version = "1.3")
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
