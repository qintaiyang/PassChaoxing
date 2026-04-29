package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36518v0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36522x0 {
    @NotNull
    /* renamed from: a */
    public static final C36520w0 m149065a(@NotNull C36520w0 c36520w0, @NotNull InterfaceC35844e newAnnotations) {
        C36520w0 c36520w0M149058n;
        C35645f0.m144276p(c36520w0, "<this>");
        C35645f0.m144276p(newAnnotations, "newAnnotations");
        if (C36480i.m148914a(c36520w0) == newAnnotations) {
            return c36520w0;
        }
        C36477h c36477hM148915b = C36480i.m148915b(c36520w0);
        if (c36477hM148915b != null && (c36520w0M149058n = c36520w0.m149058n(c36477hM148915b)) != null) {
            c36520w0 = c36520w0M149058n;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? c36520w0.m149057m(new C36477h(newAnnotations)) : c36520w0;
    }

    @NotNull
    /* renamed from: b */
    public static final C36520w0 m149066b(@NotNull InterfaceC35844e interfaceC35844e) {
        C35645f0.m144276p(interfaceC35844e, "<this>");
        return InterfaceC36518v0.a.m149051a(C36492m.f136112a, interfaceC35844e, null, null, 6, null);
    }
}
