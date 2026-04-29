package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36277a extends AbstractC36283g<InterfaceC35842c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36277a(@NotNull InterfaceC35842c value) {
        super(value);
        C35645f0.m144276p(value, "value");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: a */
    public AbstractC36466d0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        return mo148049b().getType();
    }
}
