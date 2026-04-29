package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w50.InterfaceC41135e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotationsTypeAttribute.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n+ 2 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n*L\n1#1,40:1\n42#2:41\n*S KotlinDebug\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n*L\n37#1:41\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36480i {

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f136094a = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144343h(C36480i.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* renamed from: b */
    @NotNull
    public static final InterfaceC41135e f136095b;

    static {
        InterfaceC41135e interfaceC41135eM149081c = C36520w0.f136148b.m149081c(C35661n0.m144339d(C36477h.class));
        C35645f0.m144274n(interfaceC41135eM149081c, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f136095b = interfaceC41135eM149081c;
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC35844e m148914a(@NotNull C36520w0 c36520w0) {
        InterfaceC35844e interfaceC35844eM148911e;
        C35645f0.m144276p(c36520w0, "<this>");
        C36477h c36477hM148915b = m148915b(c36520w0);
        return (c36477hM148915b == null || (interfaceC35844eM148911e = c36477hM148915b.m148911e()) == null) ? InterfaceC35844e.f134204w0.m145396b() : interfaceC35844eM148911e;
    }

    @Nullable
    /* renamed from: b */
    public static final C36477h m148915b(@NotNull C36520w0 c36520w0) {
        C35645f0.m144276p(c36520w0, "<this>");
        return (C36477h) f136095b.mo149098a(c36520w0, f136094a[0]);
    }
}
