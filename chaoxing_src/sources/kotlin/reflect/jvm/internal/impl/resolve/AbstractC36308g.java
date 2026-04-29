package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36308g extends AbstractC36309h {
    /* renamed from: e */
    public abstract void mo145605e(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2);

    @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
    /* renamed from: b */
    public void mo148147b(@NotNull CallableMemberDescriptor first, @NotNull CallableMemberDescriptor second) {
        C35645f0.m144276p(first, "first");
        C35645f0.m144276p(second, "second");
        mo145605e(first, second);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
    /* renamed from: c */
    public void mo148148c(@NotNull CallableMemberDescriptor fromSuper, @NotNull CallableMemberDescriptor fromCurrent) {
        C35645f0.m144276p(fromSuper, "fromSuper");
        C35645f0.m144276p(fromCurrent, "fromCurrent");
        mo145605e(fromSuper, fromCurrent);
    }
}
