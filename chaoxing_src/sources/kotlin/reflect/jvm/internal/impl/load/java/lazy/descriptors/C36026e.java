package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import h60.InterfaceC33571j;
import h60.InterfaceC33586y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35876b;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36032b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaTypeParameterDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1549#2:76\n1620#2,3:77\n*S KotlinDebug\n*F\n+ 1 LazyJavaTypeParameterDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor\n*L\n62#1:76\n62#1:77,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36026e extends AbstractC35876b {

    /* renamed from: k */
    @NotNull
    public final C36010d f134799k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC33586y f134800l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36026e(@NotNull C36010d c11, @NotNull InterfaceC33586y javaTypeParameter, int i11, @NotNull InterfaceC35911k containingDeclaration) {
        super(c11.m146080e(), containingDeclaration, new LazyJavaAnnotations(c11, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.INVARIANT, false, i11, InterfaceC35957t0.f134543a, c11.m146076a().m146068v());
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(javaTypeParameter, "javaTypeParameter");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        this.f134799k = c11;
        this.f134800l = javaTypeParameter;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    @NotNull
    /* renamed from: F0 */
    public List<AbstractC36466d0> mo145518F0(@NotNull List<? extends AbstractC36466d0> bounds) {
        C35645f0.m144276p(bounds, "bounds");
        return this.f134799k.m146076a().m146064r().m146377i(this, bounds, this.f134799k);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    /* renamed from: G0 */
    public void mo145519G0(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
    }

    /* renamed from: I0 */
    public final List<AbstractC36466d0> m146240I0() {
        Collection<InterfaceC33571j> upperBounds = this.f134800l.getUpperBounds();
        if (upperBounds.isEmpty()) {
            AbstractC36484j0 abstractC36484j0M145224i = this.f134799k.m146079d().mo145426s().m145224i();
            C35645f0.m144275o(abstractC36484j0M145224i, "c.module.builtIns.anyType");
            AbstractC36484j0 abstractC36484j0M145206I = this.f134799k.m146079d().mo145426s().m145206I();
            C35645f0.m144275o(abstractC36484j0M145206I, "c.module.builtIns.nullableAnyType");
            return C35378g0.m142517l(KotlinTypeFactory.m148643d(abstractC36484j0M145224i, abstractC36484j0M145206I));
        }
        Collection<InterfaceC33571j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f134799k.m146082g().m146258o((InterfaceC33571j) it.next(), C36032b.m146294b(TypeUsage.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    @NotNull
    /* renamed from: H0 */
    public List<AbstractC36466d0> mo145520H0() {
        return m146240I0();
    }
}
