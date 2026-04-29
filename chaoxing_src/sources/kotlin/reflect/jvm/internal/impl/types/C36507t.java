package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40666d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36507t extends AbstractC36523y implements InterfaceC40666d {

    /* renamed from: d */
    @NotNull
    public final C36520w0 f136137d;

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C36507t(@NotNull AbstractC35802g builtIns, @NotNull C36520w0 attributes) {
        C35645f0.m144276p(builtIns, "builtIns");
        C35645f0.m144276p(attributes, "attributes");
        AbstractC36484j0 abstractC36484j0M145205H = builtIns.m145205H();
        C35645f0.m144275o(abstractC36484j0M145205H, "builtIns.nothingType");
        AbstractC36484j0 abstractC36484j0M145206I = builtIns.m145206I();
        C35645f0.m144275o(abstractC36484j0M145206I, "builtIns.nullableAnyType");
        super(abstractC36484j0M145205H, abstractC36484j0M145206I);
        this.f136137d = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return this.f136137d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: T0 */
    public String mo146275T0(@NotNull DescriptorRenderer renderer, @NotNull InterfaceC36253b options) {
        C35645f0.m144276p(renderer, "renderer");
        C35645f0.m144276p(options, "options");
        return "dynamic";
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C36507t mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C36507t mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new C36507t(TypeUtilsKt.m149014i(mo146274Q0()), newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146274Q0() {
        return m149068S0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C36507t mo146400Q0(boolean z11) {
        return this;
    }
}
