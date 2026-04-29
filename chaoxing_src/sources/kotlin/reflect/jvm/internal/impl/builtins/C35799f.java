package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35632j1;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36288l;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36296t;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36522x0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nfunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,293:1\n1#2:294\n1549#3:295\n1620#3,3:296\n223#3,2:299\n1549#3:301\n1620#3,3:302\n1549#3:305\n1620#3,3:306\n1590#3,4:309\n*S KotlinDebug\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n*L\n152#1:295\n152#1:296,3\n187#1:299,2\n192#1:301\n192#1:302,3\n214#1:305\n214#1:306,3\n217#1:309,4\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35799f {
    /* renamed from: a */
    public static final int m145132a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35842c interfaceC35842cMo145390b = abstractC36466d0.getAnnotations().mo145390b(C35803h.a.f134022D);
        if (interfaceC35842cMo145390b == null) {
            return 0;
        }
        AbstractC36283g abstractC36283g = (AbstractC36283g) C35391k1.m142618K(interfaceC35842cMo145390b.mo145388a(), C35803h.f134001l);
        C35645f0.m144274n(abstractC36283g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((C36288l) abstractC36283g).mo148049b().intValue();
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: b */
    public static final AbstractC36484j0 m145133b(@NotNull AbstractC35802g builtIns, @NotNull InterfaceC35844e annotations, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull List<? extends AbstractC36466d0> contextReceiverTypes, @NotNull List<? extends AbstractC36466d0> parameterTypes, @Nullable List<C36206f> list, @NotNull AbstractC36466d0 returnType, boolean z11) {
        C35645f0.m144276p(builtIns, "builtIns");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(contextReceiverTypes, "contextReceiverTypes");
        C35645f0.m144276p(parameterTypes, "parameterTypes");
        C35645f0.m144276p(returnType, "returnType");
        List<InterfaceC36437c1> listM145138g = m145138g(abstractC36466d0, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        InterfaceC35854d interfaceC35854dM145137f = m145137f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (abstractC36466d0 == null ? 0 : 1), z11);
        if (abstractC36466d0 != null) {
            annotations = m145151t(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = m145150s(annotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.m148645g(C36522x0.m149066b(annotations), interfaceC35854dM145137f, listM145138g);
    }

    @Nullable
    /* renamed from: d */
    public static final C36206f m145135d(@NotNull AbstractC36466d0 abstractC36466d0) {
        String strMo148049b;
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35842c interfaceC35842cMo145390b = abstractC36466d0.getAnnotations().mo145390b(C35803h.a.f134024E);
        if (interfaceC35842cMo145390b == null) {
            return null;
        }
        Object objM143352n5 = C35411r0.m143352n5(interfaceC35842cMo145390b.mo145388a().values());
        C36296t c36296t = objM143352n5 instanceof C36296t ? (C36296t) objM143352n5 : null;
        if (c36296t != null && (strMo148049b = c36296t.mo148049b()) != null) {
            if (!C36206f.m147336j(strMo148049b)) {
                strMo148049b = null;
            }
            if (strMo148049b != null) {
                return C36206f.m147335h(strMo148049b);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final List<AbstractC36466d0> m145136e(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        m145146o(abstractC36466d0);
        int iM145132a = m145132a(abstractC36466d0);
        if (iM145132a == 0) {
            return C35381h0.m142535J();
        }
        List<InterfaceC36437c1> listSubList = abstractC36466d0.mo148011H0().subList(0, iM145132a);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            AbstractC36466d0 type = ((InterfaceC36437c1) it.next()).getType();
            C35645f0.m144275o(type, "it.type");
            arrayList.add(type);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC35854d m145137f(@NotNull AbstractC35802g builtIns, int i11, boolean z11) {
        C35645f0.m144276p(builtIns, "builtIns");
        InterfaceC35854d interfaceC35854dM145218X = z11 ? builtIns.m145218X(i11) : builtIns.m145199C(i11);
        C35645f0.m144275o(interfaceC35854dM145218X, "if (isSuspendFunction) b…tFunction(parameterCount)");
        return interfaceC35854dM145218X;
    }

    @NotNull
    /* renamed from: g */
    public static final List<InterfaceC36437c1> m145138g(@Nullable AbstractC36466d0 abstractC36466d0, @NotNull List<? extends AbstractC36466d0> contextReceiverTypes, @NotNull List<? extends AbstractC36466d0> parameterTypes, @Nullable List<C36206f> list, @NotNull AbstractC36466d0 returnType, @NotNull AbstractC35802g builtIns) {
        C36206f c36206f;
        C35645f0.m144276p(contextReceiverTypes, "contextReceiverTypes");
        C35645f0.m144276p(parameterTypes, "parameterTypes");
        C35645f0.m144276p(returnType, "returnType");
        C35645f0.m144276p(builtIns, "builtIns");
        int i11 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (abstractC36466d0 != null ? 1 : 0) + 1);
        List<? extends AbstractC36466d0> list2 = contextReceiverTypes;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(TypeUtilsKt.m149006a((AbstractC36466d0) it.next()));
        }
        arrayList.addAll(arrayList2);
        C36551a.m149112a(arrayList, abstractC36466d0 != null ? TypeUtilsKt.m149006a(abstractC36466d0) : null);
        for (Object obj : parameterTypes) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            AbstractC36466d0 abstractC36466d0M149029x = (AbstractC36466d0) obj;
            if (list == null || (c36206f = list.get(i11)) == null || c36206f.m147341i()) {
                c36206f = null;
            }
            if (c36206f != null) {
                C36203c c36203c = C35803h.a.f134024E;
                C36206f c36206fM147335h = C36206f.m147335h("name");
                String strM147338b = c36206f.m147338b();
                C35645f0.m144275o(strM147338b, "name.asString()");
                abstractC36466d0M149029x = TypeUtilsKt.m149029x(abstractC36466d0M149029x, InterfaceC35844e.f134204w0.m145395a(C35411r0.m143182F4(abstractC36466d0M149029x.getAnnotations(), new BuiltInAnnotationDescriptor(builtIns, c36203c, C35388j1.m142585k(C35632j1.m144207a(c36206fM147335h, new C36296t(strM147338b)))))));
            }
            arrayList.add(TypeUtilsKt.m149006a(abstractC36466d0M149029x));
            i11 = i12;
        }
        arrayList.add(TypeUtilsKt.m149006a(returnType));
        return arrayList;
    }

    @Nullable
    /* renamed from: h */
    public static final FunctionClassKind m145139h(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        if ((interfaceC35911k instanceof InterfaceC35854d) && AbstractC35802g.m145161B0(interfaceC35911k)) {
            return m145140i(DescriptorUtilsKt.m148120m(interfaceC35911k));
        }
        return null;
    }

    @Nullable
    /* renamed from: j */
    public static final AbstractC36466d0 m145141j(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        m145146o(abstractC36466d0);
        if (!m145149r(abstractC36466d0)) {
            return null;
        }
        return abstractC36466d0.mo148011H0().get(m145132a(abstractC36466d0)).getType();
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC36466d0 m145142k(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        m145146o(abstractC36466d0);
        AbstractC36466d0 type = ((InterfaceC36437c1) C35411r0.m143385u3(abstractC36466d0.mo148011H0())).getType();
        C35645f0.m144275o(type, "arguments.last().type");
        return type;
    }

    @NotNull
    /* renamed from: l */
    public static final List<InterfaceC36437c1> m145143l(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        m145146o(abstractC36466d0);
        return abstractC36466d0.mo148011H0().subList(m145132a(abstractC36466d0) + (m145144m(abstractC36466d0) ? 1 : 0), r0.size() - 1);
    }

    /* renamed from: m */
    public static final boolean m145144m(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return m145146o(abstractC36466d0) && m145149r(abstractC36466d0);
    }

    /* renamed from: n */
    public static final boolean m145145n(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        FunctionClassKind functionClassKindM145139h = m145139h(interfaceC35911k);
        return functionClassKindM145139h == FunctionClassKind.Function || functionClassKindM145139h == FunctionClassKind.SuspendFunction;
    }

    /* renamed from: o */
    public static final boolean m145146o(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return interfaceC35860fMo486c != null && m145145n(interfaceC35860fMo486c);
    }

    /* renamed from: p */
    public static final boolean m145147p(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return (interfaceC35860fMo486c != null ? m145139h(interfaceC35860fMo486c) : null) == FunctionClassKind.Function;
    }

    /* renamed from: q */
    public static final boolean m145148q(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return (interfaceC35860fMo486c != null ? m145139h(interfaceC35860fMo486c) : null) == FunctionClassKind.SuspendFunction;
    }

    @NotNull
    /* renamed from: s */
    public static final InterfaceC35844e m145150s(@NotNull InterfaceC35844e interfaceC35844e, @NotNull AbstractC35802g builtIns, int i11) {
        C35645f0.m144276p(interfaceC35844e, "<this>");
        C35645f0.m144276p(builtIns, "builtIns");
        C36203c c36203c = C35803h.a.f134022D;
        return interfaceC35844e.mo145391f0(c36203c) ? interfaceC35844e : InterfaceC35844e.f134204w0.m145395a(C35411r0.m143182F4(interfaceC35844e, new BuiltInAnnotationDescriptor(builtIns, c36203c, C35388j1.m142585k(C35632j1.m144207a(C35803h.f134001l, new C36288l(i11))))));
    }

    @NotNull
    /* renamed from: t */
    public static final InterfaceC35844e m145151t(@NotNull InterfaceC35844e interfaceC35844e, @NotNull AbstractC35802g builtIns) {
        C35645f0.m144276p(interfaceC35844e, "<this>");
        C35645f0.m144276p(builtIns, "builtIns");
        C36203c c36203c = C35803h.a.f134020C;
        return interfaceC35844e.mo145391f0(c36203c) ? interfaceC35844e : InterfaceC35844e.f134204w0.m145395a(C35411r0.m143182F4(interfaceC35844e, new BuiltInAnnotationDescriptor(builtIns, c36203c, C35391k1.m142667z())));
    }

    /* renamed from: i */
    public static final FunctionClassKind m145140i(C36204d c36204d) {
        if (c36204d.m147318f() && !c36204d.m147317e()) {
            FunctionClassKind.C35800a c35800a = FunctionClassKind.Companion;
            String strM147338b = c36204d.m147321i().m147338b();
            C35645f0.m144275o(strM147338b, "shortName().asString()");
            C36203c c36203cM147306e = c36204d.m147324l().m147306e();
            C35645f0.m144275o(c36203cM147306e, "toSafe().parent()");
            return c35800a.m145153b(strM147338b, c36203cM147306e);
        }
        return null;
    }

    /* renamed from: r */
    public static final boolean m145149r(AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0.getAnnotations().mo145390b(C35803h.a.f134020C) != null) {
            return true;
        }
        return false;
    }
}
