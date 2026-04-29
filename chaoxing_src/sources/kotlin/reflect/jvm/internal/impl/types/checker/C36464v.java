package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/types/checker/UtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1747#2,3:109\n*S KotlinDebug\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/types/checker/UtilsKt\n*L\n51#1:109,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36464v {
    /* renamed from: b */
    public static final String m148881b(InterfaceC36526z0 interfaceC36526z0) {
        StringBuilder sb2 = new StringBuilder();
        m148882c("type: " + interfaceC36526z0, sb2);
        m148882c("hashCode: " + interfaceC36526z0.hashCode(), sb2);
        m148882c("javaClass: " + interfaceC36526z0.getClass().getCanonicalName(), sb2);
        for (InterfaceC35911k interfaceC35911kMo486c = interfaceC36526z0.mo486c(); interfaceC35911kMo486c != null; interfaceC35911kMo486c = interfaceC35911kMo486c.mo468b()) {
            m148882c("fqName: " + DescriptorRenderer.f135539g.mo147683s(interfaceC35911kMo486c), sb2);
            m148882c("javaClass: " + interfaceC35911kMo486c.getClass().getCanonicalName(), sb2);
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: c */
    public static final StringBuilder m148882c(String str, StringBuilder sb2) {
        C35645f0.m144276p(str, "<this>");
        sb2.append(str);
        C35645f0.m144275o(sb2, "append(value)");
        sb2.append('\n');
        C35645f0.m144275o(sb2, "append('\\n')");
        return sb2;
    }

    @Nullable
    /* renamed from: d */
    public static final AbstractC36466d0 m148883d(@NotNull AbstractC36466d0 subtype, @NotNull AbstractC36466d0 supertype, @NotNull InterfaceC36462t typeCheckingProcedureCallbacks) {
        C35645f0.m144276p(subtype, "subtype");
        C35645f0.m144276p(supertype, "supertype");
        C35645f0.m144276p(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new C36459q(subtype, null));
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = supertype.mo148013J0();
        while (!arrayDeque.isEmpty()) {
            C36459q c36459q = (C36459q) arrayDeque.poll();
            AbstractC36466d0 abstractC36466d0M148872b = c36459q.m148872b();
            InterfaceC36526z0 interfaceC36526z0Mo148013J02 = abstractC36466d0M148872b.mo148013J0();
            if (typeCheckingProcedureCallbacks.mo148874a(interfaceC36526z0Mo148013J02, interfaceC36526z0Mo148013J0)) {
                boolean zMo146399K0 = abstractC36466d0M148872b.mo146399K0();
                for (C36459q c36459qM148871a = c36459q.m148871a(); c36459qM148871a != null; c36459qM148871a = c36459qM148871a.m148871a()) {
                    AbstractC36466d0 abstractC36466d0M148872b2 = c36459qM148871a.m148872b();
                    List<InterfaceC36437c1> listMo148011H0 = abstractC36466d0M148872b2.mo148011H0();
                    if ((listMo148011H0 instanceof Collection) && listMo148011H0.isEmpty()) {
                        abstractC36466d0M148872b = AbstractC36431a1.f136040c.m148732a(abstractC36466d0M148872b2).m148896c().m148709n(abstractC36466d0M148872b, Variance.INVARIANT);
                        C35645f0.m144275o(abstractC36466d0M148872b, "{\n                    Ty…ARIANT)\n                }");
                    } else {
                        Iterator<T> it = listMo148011H0.iterator();
                        while (it.hasNext()) {
                            Variance varianceMo148664c = ((InterfaceC36437c1) it.next()).mo148664c();
                            Variance variance = Variance.INVARIANT;
                            if (varianceMo148664c != variance) {
                                AbstractC36466d0 abstractC36466d0M148709n = CapturedTypeConstructorKt.m148009f(AbstractC36431a1.f136040c.m148732a(abstractC36466d0M148872b2), false, 1, null).m148896c().m148709n(abstractC36466d0M148872b, variance);
                                C35645f0.m144275o(abstractC36466d0M148709n, "TypeConstructorSubstitut…uted, Variance.INVARIANT)");
                                abstractC36466d0M148872b = m148880a(abstractC36466d0M148709n);
                                break;
                            }
                        }
                        abstractC36466d0M148872b = AbstractC36431a1.f136040c.m148732a(abstractC36466d0M148872b2).m148896c().m148709n(abstractC36466d0M148872b, Variance.INVARIANT);
                        C35645f0.m144275o(abstractC36466d0M148872b, "{\n                    Ty…ARIANT)\n                }");
                    }
                    zMo146399K0 = zMo146399K0 || abstractC36466d0M148872b2.mo146399K0();
                }
                InterfaceC36526z0 interfaceC36526z0Mo148013J03 = abstractC36466d0M148872b.mo148013J0();
                if (typeCheckingProcedureCallbacks.mo148874a(interfaceC36526z0Mo148013J03, interfaceC36526z0Mo148013J0)) {
                    return C36482i1.m148931p(abstractC36466d0M148872b, zMo146399K0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + m148881b(interfaceC36526z0Mo148013J03) + ", \n\nsupertype: " + m148881b(interfaceC36526z0Mo148013J0) + " \n" + typeCheckingProcedureCallbacks.mo148874a(interfaceC36526z0Mo148013J03, interfaceC36526z0Mo148013J0));
            }
            for (AbstractC36466d0 immediateSupertype : interfaceC36526z0Mo148013J02.mo145452i()) {
                C35645f0.m144275o(immediateSupertype, "immediateSupertype");
                arrayDeque.add(new C36459q(immediateSupertype, c36459q));
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final AbstractC36466d0 m148880a(AbstractC36466d0 abstractC36466d0) {
        return CapturedTypeApproximationKt.m149032a(abstractC36466d0).m149044d();
    }
}
