package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33561b0;
import h60.InterfaceC33572k;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaConstructor.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaConstructor\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,51:1\n11335#2:52\n11670#2,3:53\n*S KotlinDebug\n*F\n+ 1 ReflectJavaConstructor.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaConstructor\n*L\n49#1:52\n49#1:53,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35940m extends AbstractC35945r implements InterfaceC33572k {

    /* renamed from: a */
    @NotNull
    public final Constructor<?> f134526a;

    public C35940m(@NotNull Constructor<?> member) {
        C35645f0.m144276p(member, "member");
        this.f134526a = member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35945r
    @NotNull
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public Constructor<?> mo145838P() {
        return this.f134526a;
    }

    @Override // h60.InterfaceC33572k
    @NotNull
    /* renamed from: g */
    public List<InterfaceC33561b0> mo135871g() {
        Type[] realTypes = mo145838P().getGenericParameterTypes();
        C35645f0.m144275o(realTypes, "types");
        if (realTypes.length == 0) {
            return C35381h0.m142535J();
        }
        Class<?> declaringClass = mo145838P().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            realTypes = (Type[]) C35407q.m143033l1(realTypes, 1, realTypes.length);
        }
        Annotation[][] realAnnotations = mo145838P().getParameterAnnotations();
        if (realAnnotations.length >= realTypes.length) {
            if (realAnnotations.length > realTypes.length) {
                C35645f0.m144275o(realAnnotations, "annotations");
                realAnnotations = (Annotation[][]) C35407q.m143033l1(realAnnotations, realAnnotations.length - realTypes.length, realAnnotations.length);
            }
            C35645f0.m144275o(realTypes, "realTypes");
            C35645f0.m144275o(realAnnotations, "realAnnotations");
            return m145843Q(realTypes, realAnnotations, mo145838P().isVarArgs());
        }
        throw new IllegalStateException("Illegal generic signature: " + mo145838P());
    }

    @Override // h60.InterfaceC33587z
    @NotNull
    public List<C35952y> getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = mo145838P().getTypeParameters();
        C35645f0.m144275o(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new C35952y(typeVariable));
        }
        return arrayList;
    }
}
