package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36252a;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36512x8e300b6 extends Lambda implements InterfaceC39210l<InterfaceC36253b, C35487h2> {
    public static final C36512x8e300b6 INSTANCE = new C36512x8e300b6();

    public C36512x8e300b6() {
        super(1);
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
        invoke2(interfaceC36253b);
        return C35487h2.f133515a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull InterfaceC36253b withOptions) {
        C35645f0.m144276p(withOptions, "$this$withOptions");
        withOptions.mo147822q(InterfaceC36252a.a.f135603a);
    }
}
