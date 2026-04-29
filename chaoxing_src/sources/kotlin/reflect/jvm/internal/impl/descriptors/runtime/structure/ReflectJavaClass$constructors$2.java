package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Constructor;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.InterfaceC35737h;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class ReflectJavaClass$constructors$2 extends FunctionReference implements InterfaceC39210l<Constructor<?>, C35940m> {
    public static final ReflectJavaClass$constructors$2 INSTANCE = new ReflectJavaClass$constructors$2();

    public ReflectJavaClass$constructors$2() {
        super(1);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC35724c
    @NotNull
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.CallableReference
    @NotNull
    public final InterfaceC35737h getOwner() {
        return C35661n0.m144339d(C35940m.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    @NotNull
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Constructor;)V";
    }

    @Override // q50.InterfaceC39210l
    @NotNull
    public final C35940m invoke(@NotNull Constructor<?> p02) {
        C35645f0.m144276p(p02, "p0");
        return new C35940m(p02);
    }
}
