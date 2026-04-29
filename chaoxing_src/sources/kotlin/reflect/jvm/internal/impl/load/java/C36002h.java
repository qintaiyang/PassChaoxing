package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C36023b;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36002h implements ExternalOverridabilityCondition {
    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: a */
    public ExternalOverridabilityCondition.Contract mo145894a() {
        return ExternalOverridabilityCondition.Contract.BOTH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: b */
    public ExternalOverridabilityCondition.Result mo145895b(@NotNull InterfaceC35834a superDescriptor, @NotNull InterfaceC35834a subDescriptor, @Nullable InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(superDescriptor, "superDescriptor");
        C35645f0.m144276p(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof InterfaceC35920o0) || !(superDescriptor instanceof InterfaceC35920o0)) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        InterfaceC35920o0 interfaceC35920o0 = (InterfaceC35920o0) subDescriptor;
        InterfaceC35920o0 interfaceC35920o02 = (InterfaceC35920o0) superDescriptor;
        return !C35645f0.m144267g(interfaceC35920o0.getName(), interfaceC35920o02.getName()) ? ExternalOverridabilityCondition.Result.UNKNOWN : (C36023b.m146239a(interfaceC35920o0) && C36023b.m146239a(interfaceC35920o02)) ? ExternalOverridabilityCondition.Result.OVERRIDABLE : (C36023b.m146239a(interfaceC35920o0) || C36023b.m146239a(interfaceC35920o02)) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
