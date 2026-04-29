package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35852c0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36312k {

    /* renamed from: a */
    @NotNull
    public static final C35852c0<InterfaceC36311j> f135683a = new C35852c0<>("ResolutionAnchorProvider");

    @Nullable
    /* renamed from: a */
    public static final InterfaceC35855d0 m148238a(@NotNull InterfaceC35855d0 interfaceC35855d0) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        InterfaceC36311j interfaceC36311j = (InterfaceC36311j) interfaceC35855d0.mo145424V(f135683a);
        if (interfaceC36311j != null) {
            return interfaceC36311j.m148237a(interfaceC35855d0);
        }
        return null;
    }
}
