package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35995d extends C35996e {

    /* renamed from: H */
    @NotNull
    public final InterfaceC35955s0 f134640H;

    /* renamed from: I */
    @Nullable
    public final InterfaceC35955s0 f134641I;

    /* renamed from: J */
    @NotNull
    public final InterfaceC35920o0 f134642J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35995d(@NotNull InterfaceC35854d ownerDescriptor, @NotNull InterfaceC35955s0 getterMethod, @Nullable InterfaceC35955s0 interfaceC35955s0, @NotNull InterfaceC35920o0 overriddenProperty) {
        super(ownerDescriptor, InterfaceC35844e.f134204w0.m145396b(), getterMethod.mo472i(), getterMethod.getVisibility(), interfaceC35955s0 != null, overriddenProperty.getName(), getterMethod.getSource(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
        C35645f0.m144276p(ownerDescriptor, "ownerDescriptor");
        C35645f0.m144276p(getterMethod, "getterMethod");
        C35645f0.m144276p(overriddenProperty, "overriddenProperty");
        this.f134640H = getterMethod;
        this.f134641I = interfaceC35955s0;
        this.f134642J = overriddenProperty;
    }
}
