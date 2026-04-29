package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.InterfaceC35737h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class C36441x702eebb8 extends FunctionReference implements InterfaceC39214p<AbstractC36466d0, AbstractC36466d0, Boolean> {
    public C36441x702eebb8(Object obj) {
        super(2, obj);
    }

    @Override // q50.InterfaceC39214p
    @NotNull
    public final Boolean invoke(@NotNull AbstractC36466d0 p02, @NotNull AbstractC36466d0 p12) {
        C35645f0.m144276p(p02, "p0");
        C35645f0.m144276p(p12, "p1");
        return Boolean.valueOf(((TypeIntersector) this.receiver).m148763e(p02, p12));
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC35724c
    @NotNull
    public final String getName() {
        return "isStrictSupertype";
    }

    @Override // kotlin.jvm.internal.CallableReference
    @NotNull
    public final InterfaceC35737h getOwner() {
        return C35661n0.m144339d(TypeIntersector.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    @NotNull
    public final String getSignature() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }
}
