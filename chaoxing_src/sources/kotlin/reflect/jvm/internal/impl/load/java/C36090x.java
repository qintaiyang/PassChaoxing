package kotlin.reflect.jvm.internal.impl.load.java;

import h60.InterfaceC33563c0;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/load/java/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,49:1\n1#2:50\n12744#3,2:51\n*S KotlinDebug\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/load/java/UtilsKt\n*L\n47#1:51,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36090x {
    @Nullable
    /* renamed from: a */
    public static final InterfaceC35842c m146465a(@NotNull C36010d c11, @NotNull InterfaceC33563c0 wildcardType) {
        InterfaceC35842c next;
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(wildcardType, "wildcardType");
        if (wildcardType.mo135845q() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator<InterfaceC35842c> it = new LazyJavaAnnotations(c11, wildcardType, false, 4, null).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC35842c interfaceC35842c = next;
            for (C36203c c36203c : C36038p.m146317f()) {
                if (C35645f0.m144267g(interfaceC35842c.mo145389d(), c36203c)) {
                    break loop0;
                }
            }
        }
        return next;
    }

    /* renamed from: b */
    public static final boolean m146466b(@NotNull CallableMemberDescriptor memberDescriptor) {
        C35645f0.m144276p(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof InterfaceC35962w) && C35645f0.m144267g(memberDescriptor.mo145380P(JavaMethodDescriptor.f134633H), Boolean.TRUE);
    }

    /* renamed from: c */
    public static final boolean m146467c(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        C35645f0.m144276p(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.m145898c().invoke(C36038p.m146316e()) == ReportLevel.STRICT;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC35954s m146468d(@NotNull AbstractC35865g1 abstractC35865g1) {
        C35645f0.m144276p(abstractC35865g1, "<this>");
        AbstractC35954s abstractC35954sM146303g = C36035m.m146303g(abstractC35865g1);
        C35645f0.m144275o(abstractC35954sM146303g, "toDescriptorVisibility(this)");
        return abstractC35954sM146303g;
    }
}
