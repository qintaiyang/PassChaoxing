package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36296t extends AbstractC36283g<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36296t(@NotNull String value) {
        super(value);
        C35645f0.m144276p(value, "value");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        AbstractC36484j0 abstractC36484j0M145217W = module.mo145426s().m145217W();
        C35645f0.m144275o(abstractC36484j0M145217W, "module.builtIns.stringType");
        return abstractC36484j0M145217W;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    public String toString() {
        return C36700v0.f136558b + mo148049b() + C36700v0.f136558b;
    }
}
