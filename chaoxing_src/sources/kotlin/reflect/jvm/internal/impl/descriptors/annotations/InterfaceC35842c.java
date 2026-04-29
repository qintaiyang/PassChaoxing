package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35842c {
    @NotNull
    /* renamed from: a */
    Map<C36206f, AbstractC36283g<?>> mo145388a();

    @Nullable
    /* renamed from: d */
    C36203c mo145389d();

    @NotNull
    InterfaceC35957t0 getSource();

    @NotNull
    AbstractC36466d0 getType();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAnnotationDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationDescriptor.kt\norg/jetbrains/kotlin/descriptors/annotations/AnnotationDescriptor$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.c$a */
    public static final class a {
        @Nullable
        /* renamed from: a */
        public static C36203c m145393a(@NotNull InterfaceC35842c interfaceC35842c) {
            InterfaceC35854d interfaceC35854dM148116i = DescriptorUtilsKt.m148116i(interfaceC35842c);
            if (interfaceC35854dM148116i != null) {
                if (C40218h.m163387m(interfaceC35854dM148116i)) {
                    interfaceC35854dM148116i = null;
                }
                if (interfaceC35854dM148116i != null) {
                    return DescriptorUtilsKt.m148115h(interfaceC35854dM148116i);
                }
            }
            return null;
        }
    }
}
