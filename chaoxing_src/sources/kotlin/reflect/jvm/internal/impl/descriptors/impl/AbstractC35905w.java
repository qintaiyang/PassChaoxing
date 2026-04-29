package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35905w extends AbstractC35892j implements InterfaceC35864g0 {

    /* renamed from: e */
    @NotNull
    public final C36203c f134423e;

    /* renamed from: f */
    @NotNull
    public final String f134424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35905w(@NotNull InterfaceC35855d0 module, @NotNull C36203c fqName) {
        super(module, InterfaceC35844e.f134204w0.m145396b(), fqName.m147309h(), InterfaceC35957t0.f134543a);
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(fqName, "fqName");
        this.f134423e = fqName;
        this.f134424f = "package " + fqName + " of " + module;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(@NotNull InterfaceC35915m<R, D> visitor, D d11) {
        C35645f0.m144276p(visitor, "visitor");
        return visitor.mo145579k(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35855d0 mo468b() {
        InterfaceC35911k interfaceC35911kMo468b = super.mo468b();
        C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC35855d0) interfaceC35911kMo468b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0
    @NotNull
    /* renamed from: d */
    public final C36203c mo145436d() {
        return this.f134423e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
        C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    @NotNull
    public String toString() {
        return this.f134424f;
    }
}
