package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nClassicBuiltinSpecialProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassicBuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/ClassicBuiltinSpecialProperties\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1#2:37\n1747#3,3:38\n*S KotlinDebug\n*F\n+ 1 ClassicBuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/ClassicBuiltinSpecialProperties\n*L\n33#1:38,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ClassicBuiltinSpecialProperties {

    /* renamed from: a */
    @NotNull
    public static final ClassicBuiltinSpecialProperties f134555a = new ClassicBuiltinSpecialProperties();

    @Nullable
    /* renamed from: a */
    public final String m145891a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        C36206f c36206f;
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        AbstractC35802g.m145178g0(callableMemberDescriptor);
        CallableMemberDescriptor callableMemberDescriptorM148113f = DescriptorUtilsKt.m148113f(DescriptorUtilsKt.m148126s(callableMemberDescriptor), false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties$getBuiltinSpecialPropertyGetterName$descriptor$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(ClassicBuiltinSpecialProperties.f134555a.m145892b(it));
            }
        }, 1, null);
        if (callableMemberDescriptorM148113f == null || (c36206f = C35983c.f134593a.m145950a().get(DescriptorUtilsKt.m148119l(callableMemberDescriptorM148113f))) == null) {
            return null;
        }
        return c36206f.m147338b();
    }

    /* renamed from: b */
    public final boolean m145892b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        C35645f0.m144276p(callableMemberDescriptor, "callableMemberDescriptor");
        if (C35983c.f134593a.m145953d().contains(callableMemberDescriptor.getName())) {
            return m145893c(callableMemberDescriptor);
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m145893c(CallableMemberDescriptor callableMemberDescriptor) {
        if (C35411r0.m143284a2(C35983c.f134593a.m145952c(), DescriptorUtilsKt.m148115h(callableMemberDescriptor)) && callableMemberDescriptor.mo145382g().isEmpty()) {
            return true;
        }
        if (!AbstractC35802g.m145178g0(callableMemberDescriptor)) {
            return false;
        }
        Collection<? extends CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.mo145349e();
        C35645f0.m144275o(overriddenDescriptors, "overriddenDescriptors");
        Collection<? extends CallableMemberDescriptor> collection = overriddenDescriptors;
        if (collection.isEmpty()) {
            return false;
        }
        for (CallableMemberDescriptor it : collection) {
            ClassicBuiltinSpecialProperties classicBuiltinSpecialProperties = f134555a;
            C35645f0.m144275o(it, "it");
            if (classicBuiltinSpecialProperties.m145892b(it)) {
                return true;
            }
        }
        return false;
    }
}
