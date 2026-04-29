package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33566e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35932e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaAnnotationArguments.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotationArguments.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,79:1\n11335#2:80\n11670#2,3:81\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotationArguments.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument\n*L\n48#1:80\n48#1:81,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35936i extends AbstractC35932e implements InterfaceC33566e {

    /* renamed from: c */
    @NotNull
    public final Object[] f134518c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35936i(@Nullable C36206f c36206f, @NotNull Object[] values) {
        super(c36206f, null);
        C35645f0.m144276p(values, "values");
        this.f134518c = values;
    }

    @Override // h60.InterfaceC33566e
    @NotNull
    public List<AbstractC35932e> getElements() {
        Object[] objArr = this.f134518c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            AbstractC35932e.a aVar = AbstractC35932e.f134515b;
            C35645f0.m144273m(obj);
            arrayList.add(aVar.m145834a(obj, null));
        }
        return arrayList;
    }
}
