package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35966y {

    /* renamed from: a */
    @NotNull
    public static final C35852c0<InterfaceC35968z> f134548a = new C35852c0<>("InvalidModuleNotifier");

    /* renamed from: a */
    public static final void m145859a(@NotNull InterfaceC35855d0 interfaceC35855d0) {
        C35487h2 c35487h2;
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        InterfaceC35968z interfaceC35968z = (InterfaceC35968z) interfaceC35855d0.mo145424V(f134548a);
        if (interfaceC35968z != null) {
            interfaceC35968z.m145860a(interfaceC35855d0);
            c35487h2 = C35487h2.f133515a;
        } else {
            c35487h2 = null;
        }
        if (c35487h2 != null) {
            return;
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + interfaceC35855d0);
    }
}
