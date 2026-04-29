package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33586y;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaTypeParameter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaTypeParameter.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaTypeParameter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,50:1\n11335#2:51\n11670#2,3:52\n*S KotlinDebug\n*F\n+ 1 ReflectJavaTypeParameter.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaTypeParameter\n*L\n29#1:51\n29#1:52,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35952y extends AbstractC35941n implements InterfaceC35934g, InterfaceC33586y {

    /* renamed from: a */
    @NotNull
    public final TypeVariable<?> f134537a;

    @Override // h60.InterfaceC33564d
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC33558a mo135846b(C36203c c36203c) {
        return mo135846b(c36203c);
    }

    @Override // h60.InterfaceC33564d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return false;
    }

    public C35952y(@NotNull TypeVariable<?> typeVariable) {
        C35645f0.m144276p(typeVariable, "typeVariable");
        this.f134537a = typeVariable;
    }

    @Override // h60.InterfaceC33586y
    @NotNull
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public List<C35939l> getUpperBounds() {
        Type[] bounds = this.f134537a.getBounds();
        C35645f0.m144275o(bounds, "typeVariable.bounds");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new C35939l(type));
        }
        C35939l c35939l = (C35939l) C35411r0.m143362p5(arrayList);
        return C35645f0.m144267g(c35939l != null ? c35939l.mo145815O() : null, Object.class) ? C35381h0.m142535J() : arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g, h60.InterfaceC33564d
    @Nullable
    /* renamed from: b */
    public C35931d mo135846b(C36203c fqName) {
        Annotation[] declaredAnnotations;
        C35645f0.m144276p(fqName, "fqName");
        AnnotatedElement annotatedElementMo145808k = mo145808k();
        if (annotatedElementMo145808k == null || (declaredAnnotations = annotatedElementMo145808k.getDeclaredAnnotations()) == null) {
            return null;
        }
        return C35935h.m145835a(declaredAnnotations, fqName);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C35952y) && C35645f0.m144267g(this.f134537a, ((C35952y) obj).f134537a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g, h60.InterfaceC33564d
    @NotNull
    public List<C35931d> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<C35931d> listM145836b;
        AnnotatedElement annotatedElementMo145808k = mo145808k();
        return (annotatedElementMo145808k == null || (declaredAnnotations = annotatedElementMo145808k.getDeclaredAnnotations()) == null || (listM145836b = C35935h.m145836b(declaredAnnotations)) == null) ? C35381h0.m142535J() : listM145836b;
    }

    @Override // h60.InterfaceC33581t
    @NotNull
    public C36206f getName() {
        C36206f c36206fM147335h = C36206f.m147335h(this.f134537a.getName());
        C35645f0.m144275o(c36206fM147335h, "identifier(typeVariable.name)");
        return c36206fM147335h;
    }

    public int hashCode() {
        return this.f134537a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g
    @Nullable
    /* renamed from: k */
    public AnnotatedElement mo145808k() {
        TypeVariable<?> typeVariable = this.f134537a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @NotNull
    public String toString() {
        return C35952y.class.getName() + ": " + this.f134537a;
    }
}
