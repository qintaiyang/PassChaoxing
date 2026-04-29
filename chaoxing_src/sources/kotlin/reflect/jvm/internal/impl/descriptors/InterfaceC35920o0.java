package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35920o0 extends CallableMemberDescriptor, InterfaceC35859e1 {
    @Nullable
    /* renamed from: F */
    InterfaceC35960v mo145721F();

    @Nullable
    /* renamed from: Q */
    InterfaceC35960v mo145727Q();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    InterfaceC35920o0 mo145348a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    /* renamed from: c */
    InterfaceC35920o0 mo145415c(@NotNull TypeSubstitutor typeSubstitutor);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    Collection<? extends InterfaceC35920o0> mo145349e();

    @Nullable
    InterfaceC35922p0 getGetter();

    @Nullable
    InterfaceC35924q0 getSetter();

    @NotNull
    /* renamed from: z */
    List<InterfaceC35918n0> mo145736z();
}
