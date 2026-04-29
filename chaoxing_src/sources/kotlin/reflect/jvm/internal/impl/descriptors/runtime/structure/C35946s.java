package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33560b;
import h60.InterfaceC33561b0;
import h60.InterfaceC33579r;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaMethod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaMethod.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaMethod\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,37:1\n1#2:38\n11335#3:39\n11670#3,3:40\n*S KotlinDebug\n*F\n+ 1 ReflectJavaMethod.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaMethod\n*L\n35#1:39\n35#1:40,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35946s extends AbstractC35945r implements InterfaceC33579r {

    /* renamed from: a */
    @NotNull
    public final Method f134530a;

    public C35946s(@NotNull Method member) {
        C35645f0.m144276p(member, "member");
        this.f134530a = member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35945r
    @NotNull
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public Method mo145838P() {
        return this.f134530a;
    }

    @Override // h60.InterfaceC33579r
    @NotNull
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public AbstractC35951x getReturnType() {
        AbstractC35951x.a aVar = AbstractC35951x.f134536a;
        Type genericReturnType = mo145838P().getGenericReturnType();
        C35645f0.m144275o(genericReturnType, "member.genericReturnType");
        return aVar.m145847a(genericReturnType);
    }

    @Override // h60.InterfaceC33579r
    /* renamed from: N */
    public boolean mo135880N() {
        if (mo135882j() != null) {
            return true;
        }
        return false;
    }

    @Override // h60.InterfaceC33579r
    @NotNull
    /* renamed from: g */
    public List<InterfaceC33561b0> mo135881g() {
        Type[] genericParameterTypes = mo145838P().getGenericParameterTypes();
        C35645f0.m144275o(genericParameterTypes, "member.genericParameterTypes");
        Annotation[][] parameterAnnotations = mo145838P().getParameterAnnotations();
        C35645f0.m144275o(parameterAnnotations, "member.parameterAnnotations");
        return m145843Q(genericParameterTypes, parameterAnnotations, mo145838P().isVarArgs());
    }

    @Override // h60.InterfaceC33587z
    @NotNull
    public List<C35952y> getTypeParameters() {
        TypeVariable<Method>[] typeParameters = mo145838P().getTypeParameters();
        C35645f0.m144275o(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new C35952y(typeVariable));
        }
        return arrayList;
    }

    @Override // h60.InterfaceC33579r
    @Nullable
    /* renamed from: j */
    public InterfaceC33560b mo135882j() {
        Object defaultValue = mo145838P().getDefaultValue();
        if (defaultValue == null) {
            return null;
        }
        return AbstractC35932e.f134515b.m145834a(defaultValue, null);
    }
}
