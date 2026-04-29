package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35909j extends InterfaceC35962w {
    @NotNull
    /* renamed from: L */
    InterfaceC35854d mo145480L();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    InterfaceC35863g mo468b();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @Nullable
    /* renamed from: c */
    InterfaceC35909j mo145415c(@NotNull TypeSubstitutor typeSubstitutor);

    @NotNull
    AbstractC36466d0 getReturnType();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    List<InterfaceC35967y0> getTypeParameters();

    /* renamed from: n0 */
    boolean mo145488n0();
}
