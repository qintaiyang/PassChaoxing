package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.C36274c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36290n;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36471f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36488k1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40669g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKotlinTypePreparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,76:1\n1#2:77\n1549#3:78\n1620#3,3:79\n1549#3:82\n1620#3,3:83\n1549#3:92\n1620#3,2:93\n1622#3:101\n98#4,6:86\n104#4:95\n105#4,4:97\n112#4,7:102\n99#5:96\n*S KotlinDebug\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n*L\n27#1:78\n27#1:79,3\n37#1:82\n37#1:83,3\n48#1:92\n48#1:93,2\n48#1:101\n48#1:86,6\n48#1:95\n48#1:97,4\n48#1:102,7\n48#1:96\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class KotlinTypePreparator extends AbstractC36471f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator$a */
    public static final class C36438a extends KotlinTypePreparator {

        /* renamed from: a */
        @NotNull
        public static final C36438a f136049a = new C36438a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36471f
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC36491l1 mo148751a(@NotNull InterfaceC40669g type) {
        AbstractC36491l1 abstractC36491l1M148643d;
        C35645f0.m144276p(type, "type");
        if (!(type instanceof AbstractC36466d0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC36491l1 abstractC36491l1Mo148888M0 = ((AbstractC36466d0) type).mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
            abstractC36491l1M148643d = m148753c((AbstractC36484j0) abstractC36491l1Mo148888M0);
        } else {
            if (!(abstractC36491l1Mo148888M0 instanceof AbstractC36523y)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC36523y abstractC36523y = (AbstractC36523y) abstractC36491l1Mo148888M0;
            AbstractC36484j0 abstractC36484j0M148753c = m148753c(abstractC36523y.m149067R0());
            AbstractC36484j0 abstractC36484j0M148753c2 = m148753c(abstractC36523y.m149068S0());
            abstractC36491l1M148643d = (abstractC36484j0M148753c == abstractC36523y.m149067R0() && abstractC36484j0M148753c2 == abstractC36523y.m149068S0()) ? abstractC36491l1Mo148888M0 : KotlinTypeFactory.m148643d(abstractC36484j0M148753c, abstractC36484j0M148753c2);
        }
        return C36488k1.m148947c(abstractC36491l1M148643d, abstractC36491l1Mo148888M0, new KotlinTypePreparator$prepareType$1(this));
    }

    /* renamed from: c */
    public final AbstractC36484j0 m148753c(AbstractC36484j0 abstractC36484j0) {
        AbstractC36466d0 type;
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36484j0.mo148013J0();
        IntersectionTypeConstructor intersectionTypeConstructorM148640l = null;
        abstractC36491l1Mo148888M0 = null;
        AbstractC36491l1 abstractC36491l1Mo148888M0 = null;
        AbstractC36466d0 abstractC36466d0M149028w = null;
        if (interfaceC36526z0Mo148013J0 instanceof C36274c) {
            C36274c c36274c = (C36274c) interfaceC36526z0Mo148013J0;
            InterfaceC36437c1 projection = c36274c.getProjection();
            if (projection.mo148664c() != Variance.IN_VARIANCE) {
                projection = null;
            }
            if (projection != null && (type = projection.getType()) != null) {
                abstractC36491l1Mo148888M0 = type.mo148888M0();
            }
            AbstractC36491l1 abstractC36491l1 = abstractC36491l1Mo148888M0;
            if (c36274c.m148018f() == null) {
                InterfaceC36437c1 projection2 = c36274c.getProjection();
                Collection<AbstractC36466d0> collectionMo145452i = c36274c.mo145452i();
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo145452i, 10));
                Iterator<T> it = collectionMo145452i.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC36466d0) it.next()).mo148888M0());
                }
                c36274c.m148020h(new NewCapturedTypeConstructor(projection2, arrayList, null, 4, null));
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            NewCapturedTypeConstructor newCapturedTypeConstructorM148018f = c36274c.m148018f();
            C35645f0.m144273m(newCapturedTypeConstructorM148018f);
            return new C36450h(captureStatus, newCapturedTypeConstructorM148018f, abstractC36491l1, abstractC36484j0.mo148012I0(), abstractC36484j0.mo146399K0(), false, 32, null);
        }
        boolean z11 = false;
        if (interfaceC36526z0Mo148013J0 instanceof C36290n) {
            Collection<AbstractC36466d0> collectionMo145452i2 = ((C36290n) interfaceC36526z0Mo148013J0).mo145452i();
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(collectionMo145452i2, 10));
            Iterator<T> it2 = collectionMo145452i2.iterator();
            while (it2.hasNext()) {
                AbstractC36466d0 abstractC36466d0M148931p = C36482i1.m148931p((AbstractC36466d0) it2.next(), abstractC36484j0.mo146399K0());
                C35645f0.m144275o(abstractC36466d0M148931p, "makeNullableAsSpecified(it, type.isMarkedNullable)");
                arrayList2.add(abstractC36466d0M148931p);
            }
            return KotlinTypeFactory.m148651m(abstractC36484j0.mo148012I0(), new IntersectionTypeConstructor(arrayList2), C35381h0.m142535J(), false, abstractC36484j0.mo146279t());
        }
        if ((interfaceC36526z0Mo148013J0 instanceof IntersectionTypeConstructor) && abstractC36484j0.mo146399K0()) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) interfaceC36526z0Mo148013J0;
            Collection<AbstractC36466d0> collectionMo145452i3 = intersectionTypeConstructor.mo145452i();
            ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(collectionMo145452i3, 10));
            Iterator<T> it3 = collectionMo145452i3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(TypeUtilsKt.m149028w((AbstractC36466d0) it3.next()));
                z11 = true;
            }
            if (z11) {
                AbstractC36466d0 abstractC36466d0M148637g = intersectionTypeConstructor.m148637g();
                if (abstractC36466d0M148637g != null) {
                    abstractC36466d0M149028w = TypeUtilsKt.m149028w(abstractC36466d0M148637g);
                }
                intersectionTypeConstructorM148640l = new IntersectionTypeConstructor(arrayList3).m148640l(abstractC36466d0M149028w);
            }
            if (intersectionTypeConstructorM148640l != null) {
                intersectionTypeConstructor = intersectionTypeConstructorM148640l;
            }
            return intersectionTypeConstructor.m148636f();
        }
        return abstractC36484j0;
    }
}
