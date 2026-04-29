package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35796c {
    /* renamed from: a */
    public static final boolean m145129a(@NotNull C35795b c35795b, @NotNull InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(c35795b, "<this>");
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        if (!C36302d.m148105x(classDescriptor)) {
            return false;
        }
        Set<C36202b> setM145128b = c35795b.m145128b();
        C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(classDescriptor);
        return C35411r0.m143284a2(setM145128b, c36202bM148118k != null ? c36202bM148118k.m147295g() : null);
    }
}
