package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35894l extends AbstractC35905w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35894l(@NotNull InterfaceC35855d0 module, @NotNull C36203c fqName) {
        super(module, fqName);
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(fqName, "fqName");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0
    @NotNull
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public MemberScope.C36317b mo145299t() {
        return MemberScope.C36317b.f135693b;
    }
}
