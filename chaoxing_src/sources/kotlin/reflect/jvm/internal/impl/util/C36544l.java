package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nmodifierChecks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/NoDefaultAndVarargsCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1726#2,3:265\n*S KotlinDebug\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/NoDefaultAndVarargsCheck\n*L\n105#1:265,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36544l implements InterfaceC36538f {

    /* renamed from: a */
    @NotNull
    public static final C36544l f136189a = new C36544l();

    /* renamed from: b */
    @NotNull
    public static final String f136190b = "should not have varargs or parameters with default values";

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    /* renamed from: b */
    public boolean mo149079b(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        List<InterfaceC35850b1> listMo145382g = functionDescriptor.mo145382g();
        C35645f0.m144275o(listMo145382g, "functionDescriptor.valueParameters");
        List<InterfaceC35850b1> list = listMo145382g;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (InterfaceC35850b1 it : list) {
            C35645f0.m144275o(it, "it");
            if (DescriptorUtilsKt.m148110c(it) || it.mo145409A0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @NotNull
    public String getDescription() {
        return f136190b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.InterfaceC36538f
    @Nullable
    /* renamed from: a */
    public String mo149078a(@NotNull InterfaceC35962w interfaceC35962w) {
        return InterfaceC36538f.a.m149092a(this, interfaceC35962w);
    }
}
