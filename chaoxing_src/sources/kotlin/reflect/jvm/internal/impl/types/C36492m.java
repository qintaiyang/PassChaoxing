package kotlin.reflect.jvm.internal.impl.types;

import kotlin.collections.C35378g0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36492m implements InterfaceC36518v0 {

    /* renamed from: a */
    @NotNull
    public static final C36492m f136112a = new C36492m();

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36518v0
    @NotNull
    /* renamed from: a */
    public C36520w0 mo148950a(@NotNull InterfaceC35844e annotations, @Nullable InterfaceC36526z0 interfaceC36526z0, @Nullable InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(annotations, "annotations");
        return annotations.isEmpty() ? C36520w0.f136148b.m149062h() : C36520w0.f136148b.m149061g(C35378g0.m142517l(new C36477h(annotations)));
    }
}
