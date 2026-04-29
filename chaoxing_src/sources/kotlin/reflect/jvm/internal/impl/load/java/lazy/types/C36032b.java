package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeAttributes.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36032b {
    @NotNull
    /* renamed from: a */
    public static final C36031a m146293a(@NotNull TypeUsage typeUsage, boolean z11, boolean z12, @Nullable InterfaceC35967y0 interfaceC35967y0) {
        C35645f0.m144276p(typeUsage, "<this>");
        return new C36031a(typeUsage, null, z12, z11, interfaceC35967y0 != null ? C35421u1.m143431f(interfaceC35967y0) : null, null, 34, null);
    }

    /* renamed from: b */
    public static /* synthetic */ C36031a m146294b(TypeUsage typeUsage, boolean z11, boolean z12, InterfaceC35967y0 interfaceC35967y0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            interfaceC35967y0 = null;
        }
        return m146293a(typeUsage, z11, z12, interfaceC35967y0);
    }
}
