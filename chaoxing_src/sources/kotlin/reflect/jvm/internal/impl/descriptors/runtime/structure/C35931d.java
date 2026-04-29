package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33560b;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35932e;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaAnnotation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotation.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotation\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,43:1\n11335#2:44\n11670#2,3:45\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotation.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotation\n*L\n26#1:44\n26#1:45,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35931d extends AbstractC35941n implements InterfaceC33558a {

    /* renamed from: a */
    @NotNull
    public final Annotation f134514a;

    @Override // h60.InterfaceC33558a
    /* renamed from: e */
    public boolean mo135839e() {
        return false;
    }

    @Override // h60.InterfaceC33558a
    /* renamed from: x */
    public boolean mo135840x() {
        return false;
    }

    public C35931d(@NotNull Annotation annotation) {
        C35645f0.m144276p(annotation, "annotation");
        this.f134514a = annotation;
    }

    @NotNull
    /* renamed from: O */
    public final Annotation m145832O() {
        return this.f134514a;
    }

    @Override // h60.InterfaceC33558a
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo135837H() {
        return new ReflectJavaClass(C38917b.m158879e(C38917b.m158875a(this.f134514a)));
    }

    @Override // h60.InterfaceC33558a
    @NotNull
    /* renamed from: c */
    public C36202b mo135838c() {
        return ReflectClassUtilKt.m145792a(C38917b.m158879e(C38917b.m158875a(this.f134514a)));
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C35931d) && this.f134514a == ((C35931d) obj).f134514a;
    }

    @Override // h60.InterfaceC33558a
    @NotNull
    public Collection<InterfaceC33560b> getArguments() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] declaredMethods = C38917b.m158879e(C38917b.m158875a(this.f134514a)).getDeclaredMethods();
        C35645f0.m144275o(declaredMethods, "annotation.annotationClass.java.declaredMethods");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            AbstractC35932e.a aVar = AbstractC35932e.f134515b;
            Object objInvoke = method.invoke(this.f134514a, null);
            C35645f0.m144275o(objInvoke, "method.invoke(annotation)");
            arrayList.add(aVar.m145834a(objInvoke, C36206f.m147335h(method.getName())));
        }
        return arrayList;
    }

    public int hashCode() {
        return System.identityHashCode(this.f134514a);
    }

    @NotNull
    public String toString() {
        return C35931d.class.getName() + ": " + this.f134514a;
    }
}
