package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import c60.C3143a;
import h60.InterfaceC33558a;
import h60.InterfaceC33561b0;
import h60.InterfaceC33578q;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1;
import kotlin.reflect.jvm.internal.impl.descriptors.C35862f1;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaMember.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaMember\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35945r extends AbstractC35941n implements InterfaceC35934g, InterfaceC35947t, InterfaceC33578q {
    @NotNull
    /* renamed from: P */
    public abstract Member mo145838P();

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

    @Override // h60.InterfaceC33578q
    @NotNull
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo135879C() {
        Class<?> declaringClass = mo145838P().getDeclaringClass();
        C35645f0.m144275o(declaringClass, "member.declaringClass");
        return new ReflectJavaClass(declaringClass);
    }

    @NotNull
    /* renamed from: Q */
    public final List<InterfaceC33561b0> m145843Q(@NotNull Type[] parameterTypes, @NotNull Annotation[][] parameterAnnotations, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        C35645f0.m144276p(parameterTypes, "parameterTypes");
        C35645f0.m144276p(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List<String> listM145829b = C35930c.f134510a.m145829b(mo145838P());
        int size = listM145829b != null ? listM145829b.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i11 = 0;
        while (i11 < length) {
            AbstractC35951x abstractC35951xM145847a = AbstractC35951x.f134536a.m145847a(parameterTypes[i11]);
            if (listM145829b != null) {
                str = (String) C35411r0.m143290b3(listM145829b, i11 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i11 + '+' + size + " (name=" + getName() + " type=" + abstractC35951xM145847a + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new C35953z(abstractC35951xM145847a, parameterAnnotations[i11], str, z11 && i11 == C35340a0.m140913Fe(parameterTypes)));
            i11++;
        }
        return arrayList;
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
        return (obj instanceof AbstractC35945r) && C35645f0.m144267g(mo145838P(), ((AbstractC35945r) obj).mo145838P());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g, h60.InterfaceC33564d
    @NotNull
    public List<C35931d> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<C35931d> listM145836b;
        AnnotatedElement annotatedElementMo145808k = mo145808k();
        return (annotatedElementMo145808k == null || (declaredAnnotations = annotatedElementMo145808k.getDeclaredAnnotations()) == null || (listM145836b = C35935h.m145836b(declaredAnnotations)) == null) ? C35381h0.m142535J() : listM145836b;
    }

    @NotNull
    public String toString() {
        return getClass().getName() + ": " + mo145838P();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35947t
    public int getModifiers() {
        return mo145838P().getModifiers();
    }

    @Override // h60.InterfaceC33581t
    @NotNull
    public C36206f getName() {
        C36206f c36206fM147335h;
        String name = mo145838P().getName();
        if (name != null) {
            c36206fM147335h = C36206f.m147335h(name);
        } else {
            c36206fM147335h = null;
        }
        if (c36206fM147335h == null) {
            return C36208h.f135307b;
        }
        return c36206fM147335h;
    }

    @Override // h60.InterfaceC33580s
    @NotNull
    public AbstractC35865g1 getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return C35862f1.h.f134227c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return C35862f1.e.f134224c;
        }
        if (Modifier.isProtected(modifiers)) {
            if (Modifier.isStatic(modifiers)) {
                return C3143a.c.f3775c;
            }
            return C3143a.b.f3774c;
        }
        return C3143a.a.f3773c;
    }

    public int hashCode() {
        return mo145838P().hashCode();
    }

    @Override // h60.InterfaceC33580s
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // h60.InterfaceC33580s
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // h60.InterfaceC33580s
    public boolean isStatic() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g
    @NotNull
    /* renamed from: k */
    public AnnotatedElement mo145808k() {
        Member memberMo145838P = mo145838P();
        C35645f0.m144274n(memberMo145838P, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberMo145838P;
    }
}
