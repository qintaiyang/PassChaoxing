package kotlin.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC36742u;
import kotlin.NotImplementedError;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n1563#2:231\n1634#2,3:232\n37#3:235\n36#3,3:236\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n*L\n116#1:231\n116#1:232,3\n116#1:235\n116#1:236,3\n*E\n"})
@InterfaceC36742u
/* renamed from: kotlin.reflect.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36583w implements TypeVariable<GenericDeclaration>, InterfaceC36581u {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36579s f136304a;

    @NotNull
    /* renamed from: b */
    public final Annotation[] m149254b() {
        return new Annotation[0];
    }

    @NotNull
    /* renamed from: c */
    public final Annotation[] m149255c() {
        return new Annotation[0];
    }

    public C36583w(@NotNull InterfaceC36579s typeParameter) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        this.f136304a = typeParameter;
    }

    @Nullable
    /* renamed from: a */
    public final <T extends Annotation> T m149253a(@NotNull Class<T> annotationClass) {
        C35645f0.m144276p(annotationClass, "annotationClass");
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) obj;
        return C35645f0.m144267g(getName(), typeVariable.getName()) && C35645f0.m144267g(getGenericDeclaration(), typeVariable.getGenericDeclaration());
    }

    @Override // java.lang.reflect.TypeVariable
    @NotNull
    public Type[] getBounds() {
        List<InterfaceC36578r> upperBounds = this.f136304a.getUpperBounds();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(TypesJVMKt.m144785c((InterfaceC36578r) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    @NotNull
    public GenericDeclaration getGenericDeclaration() {
        throw new NotImplementedError("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f136304a));
    }

    @Override // java.lang.reflect.TypeVariable
    @NotNull
    public String getName() {
        return this.f136304a.getName();
    }

    @Override // java.lang.reflect.Type, kotlin.reflect.InterfaceC36581u
    @NotNull
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
