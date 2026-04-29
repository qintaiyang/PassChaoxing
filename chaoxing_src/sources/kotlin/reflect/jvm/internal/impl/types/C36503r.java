package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashMap;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35887g0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36503r {
    /* renamed from: a */
    public static /* synthetic */ void m148973a(int i11) {
        String str = i11 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 4 ? 3 : 2];
        switch (i11) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i11 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i11 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    @NotNull
    /* renamed from: b */
    public static TypeSubstitutor m148974b(@NotNull List<InterfaceC35967y0> list, @NotNull AbstractC36473f1 abstractC36473f1, @NotNull InterfaceC35911k interfaceC35911k, @NotNull List<InterfaceC35967y0> list2) {
        if (list == null) {
            m148973a(0);
        }
        if (abstractC36473f1 == null) {
            m148973a(1);
        }
        if (interfaceC35911k == null) {
            m148973a(2);
        }
        if (list2 == null) {
            m148973a(3);
        }
        TypeSubstitutor typeSubstitutorM148975c = m148975c(list, abstractC36473f1, interfaceC35911k, list2, null);
        if (typeSubstitutorM148975c != null) {
            return typeSubstitutorM148975c;
        }
        throw new AssertionError("Substitution failed");
    }

    @Nullable
    /* renamed from: c */
    public static TypeSubstitutor m148975c(@NotNull List<InterfaceC35967y0> list, @NotNull AbstractC36473f1 abstractC36473f1, @NotNull InterfaceC35911k interfaceC35911k, @NotNull List<InterfaceC35967y0> list2, @Nullable boolean[] zArr) {
        if (list == null) {
            m148973a(5);
        }
        if (abstractC36473f1 == null) {
            m148973a(6);
        }
        if (interfaceC35911k == null) {
            m148973a(7);
        }
        if (list2 == null) {
            m148973a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i11 = 0;
        for (InterfaceC35967y0 interfaceC35967y0 : list) {
            C35887g0 c35887g0M145552L0 = C35887g0.m145552L0(interfaceC35911k, interfaceC35967y0.getAnnotations(), interfaceC35967y0.mo145405j(), interfaceC35967y0.mo145406l(), interfaceC35967y0.getName(), i11, InterfaceC35957t0.f134543a, interfaceC35967y0.mo145404e0());
            map.put(interfaceC35967y0.mo477q(), new C36470e1(c35887g0M145552L0.mo145407u()));
            map2.put(interfaceC35967y0, c35887g0M145552L0);
            list2.add(c35887g0M145552L0);
            i11++;
        }
        AbstractC36431a1 abstractC36431a1M148729j = AbstractC36431a1.m148729j(map);
        TypeSubstitutor typeSubstitutorM148702h = TypeSubstitutor.m148702h(abstractC36473f1, abstractC36431a1M148729j);
        TypeSubstitutor typeSubstitutorM148702h2 = TypeSubstitutor.m148702h(abstractC36473f1.m148899h(), abstractC36431a1M148729j);
        for (InterfaceC35967y0 interfaceC35967y02 : list) {
            C35887g0 c35887g0 = (C35887g0) map2.get(interfaceC35967y02);
            for (AbstractC36466d0 abstractC36466d0 : interfaceC35967y02.getUpperBounds()) {
                InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
                AbstractC36466d0 abstractC36466d0M148710p = (((interfaceC35860fMo486c instanceof InterfaceC35967y0) && TypeUtilsKt.m149016k((InterfaceC35967y0) interfaceC35860fMo486c)) ? typeSubstitutorM148702h : typeSubstitutorM148702h2).m148710p(abstractC36466d0, Variance.OUT_VARIANCE);
                if (abstractC36466d0M148710p == null) {
                    return null;
                }
                if (abstractC36466d0M148710p != abstractC36466d0 && zArr != null) {
                    zArr[0] = true;
                }
                c35887g0.m145556I0(abstractC36466d0M148710p);
            }
            c35887g0.m145562R0();
        }
        return typeSubstitutorM148702h;
    }
}
