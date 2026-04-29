package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36280d extends AbstractC36289m<Byte> {
    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        AbstractC36484j0 abstractC36484j0M145235t = module.mo145426s().m145235t();
        C35645f0.m144275o(abstractC36484j0M145235t, "module.builtIns.byteType");
        return abstractC36484j0M145235t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    public String toString() {
        return mo148049b().intValue() + ".toByte()";
    }

    public C36280d(byte b11) {
        super(Byte.valueOf(b11));
    }
}
