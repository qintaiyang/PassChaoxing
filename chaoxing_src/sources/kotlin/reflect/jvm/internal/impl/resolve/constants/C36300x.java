package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36300x extends AbstractC36301y<Short> {
    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: a */
    public AbstractC36466d0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        InterfaceC35854d interfaceC35854dM145352a = FindClassInModuleKt.m145352a(module, C35803h.a.f134017A0);
        AbstractC36484j0 abstractC36484j0Mo145407u = interfaceC35854dM145352a != null ? interfaceC35854dM145352a.mo145407u() : null;
        return abstractC36484j0Mo145407u == null ? C40218h.m163386d(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UShort") : abstractC36484j0Mo145407u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    public String toString() {
        return mo148049b().intValue() + ".toUShort()";
    }

    public C36300x(short s11) {
        super(Short.valueOf(s11));
    }
}
