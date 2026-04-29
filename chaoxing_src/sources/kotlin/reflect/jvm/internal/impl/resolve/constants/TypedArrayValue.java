package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypedArrayValue extends C36278b {

    /* renamed from: c */
    @NotNull
    public final AbstractC36466d0 f135649c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypedArrayValue(@NotNull List<? extends AbstractC36283g<?>> value, @NotNull final AbstractC36466d0 type) {
        super(value, new InterfaceC39210l<InterfaceC35855d0, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.TypedArrayValue.1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final AbstractC36466d0 invoke(@NotNull InterfaceC35855d0 it) {
                C35645f0.m144276p(it, "it");
                return type;
            }
        });
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(type, "type");
        this.f135649c = type;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC36466d0 m148038c() {
        return this.f135649c;
    }
}
