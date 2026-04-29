package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import h60.InterfaceC33558a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.descriptors.C35923q;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35875a0;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C35999e;
import kotlin.reflect.jvm.internal.impl.load.java.C36090x;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35996e;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35992a;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C36023b;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36120t;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36481i0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import o60.C38108c;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1549#2:283\n1620#2,3:284\n1549#2:287\n1620#2,3:288\n1549#2:292\n1620#2,3:293\n1747#2,3:296\n1747#2,3:299\n1559#2:302\n1590#2,4:303\n1549#2:307\n1620#2,3:308\n1549#2:311\n1620#2,3:312\n1#3:291\n*S KotlinDebug\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n*L\n55#1:283\n55#1:284,3\n66#1:287\n66#1:288,3\n117#1:292\n117#1:293,3\n138#1:296,3\n144#1:299,3\n150#1:302\n150#1:303,4\n164#1:307\n164#1:308,3\n214#1:311\n214#1:312,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SignatureEnhancement {

    /* renamed from: a */
    @NotNull
    public final C36076c f134873a;

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01fe, code lost:
    
        if (r3 == null) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d5  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <D extends CallableMemberDescriptor> D m146374f(D d11, C36010d c36010d) {
        D d12;
        AbstractC36466d0 abstractC36466d0M146378j;
        boolean z11;
        boolean z12;
        boolean z13;
        AbstractC36466d0 type;
        List<C36084k> listM146412a;
        C35996e c35996e;
        C35875a0 c35875a0M145725O0;
        if (!(d11 instanceof InterfaceC35992a)) {
            return d11;
        }
        InterfaceC35992a interfaceC35992a = (InterfaceC35992a) d11;
        if (interfaceC35992a.mo145351h() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE || interfaceC35992a.mo145348a().mo145349e().size() != 1) {
            C36010d c36010dM146035h = ContextKt.m146035h(c36010d, m146379k(d11, c36010d));
            if (!(d11 instanceof C35996e) || (c35875a0M145725O0 = (c35996e = (C35996e) d11).getGetter()) == null || c35875a0M145725O0.mo145712Z()) {
                d12 = d11;
            } else {
                C35875a0 c35875a0M145725O02 = c35996e.getGetter();
                C35645f0.m144273m(c35875a0M145725O02);
                d12 = c35875a0M145725O02;
            }
            AbstractC36466d0 type2 = null;
            if (interfaceC35992a.mo145383g0() != null) {
                InterfaceC35962w interfaceC35962w = d12 instanceof InterfaceC35962w ? (InterfaceC35962w) d12 : null;
                abstractC36466d0M146378j = m146378j(d11, interfaceC35962w != null ? (InterfaceC35850b1) interfaceC35962w.mo145380P(JavaMethodDescriptor.f134632G) : null, c36010dM146035h, null, false, new InterfaceC39210l<CallableMemberDescriptor, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$receiverTypeEnhancement$1
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final AbstractC36466d0 invoke(@NotNull CallableMemberDescriptor it) {
                        C35645f0.m144276p(it, "it");
                        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = it.mo145383g0();
                        C35645f0.m144273m(interfaceC35926r0Mo145383g0);
                        AbstractC36466d0 type3 = interfaceC35926r0Mo145383g0.getType();
                        C35645f0.m144275o(type3, "it.extensionReceiverParameter!!.type");
                        return type3;
                    }
                });
            } else {
                abstractC36466d0M146378j = null;
            }
            JavaMethodDescriptor javaMethodDescriptor = d11 instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) d11 : null;
            int i11 = 0;
            if (javaMethodDescriptor != null) {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
                InterfaceC35911k interfaceC35911kMo468b = javaMethodDescriptor.mo468b();
                C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                String strM146669a = C36120t.m146669a(signatureBuildingComponents, (InterfaceC35854d) interfaceC35911kMo468b, C36121u.m146672c(javaMethodDescriptor, false, false, 3, null));
                C36080g c36080g = strM146669a != null ? PredefinedEnhancementInfoKt.m146368d().get(strM146669a) : null;
                if (c36080g != null) {
                    c36080g.m146412a().size();
                    interfaceC35992a.mo145382g().size();
                }
                boolean z14 = (C36090x.m146467c(c36010d.m146076a().m146055i()) || c36010dM146035h.m146076a().m146063q().mo146072b()) && C36090x.m146466b(d11);
                List<InterfaceC35850b1> listMo145382g = d12.mo145382g();
                C35645f0.m144275o(listMo145382g, "annotationOwnerForMember.valueParameters");
                List<InterfaceC35850b1> list = listMo145382g;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                for (final InterfaceC35850b1 interfaceC35850b1 : list) {
                    arrayList.add(m146378j(d11, interfaceC35850b1, c36010dM146035h, (c36080g == null || (listM146412a = c36080g.m146412a()) == null) ? null : (C36084k) C35411r0.m143290b3(listM146412a, interfaceC35850b1.getIndex()), z14, new InterfaceC39210l<CallableMemberDescriptor, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$1
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final AbstractC36466d0 invoke(@NotNull CallableMemberDescriptor it) {
                            C35645f0.m144276p(it, "it");
                            AbstractC36466d0 type3 = it.mo145382g().get(interfaceC35850b1.getIndex()).getType();
                            C35645f0.m144275o(type3, "it.valueParameters[p.index].type");
                            return type3;
                        }
                    }));
                }
                InterfaceC35920o0 interfaceC35920o0 = d11 instanceof InterfaceC35920o0 ? (InterfaceC35920o0) d11 : null;
                AbstractC36466d0 abstractC36466d0M146369d = m146369d(this, d11, d12, true, c36010dM146035h, (interfaceC35920o0 == null || !C36023b.m146239a(interfaceC35920o0)) ? AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE : AnnotationQualifierApplicabilityType.FIELD, c36080g != null ? c36080g.m146413b() : null, false, new InterfaceC39210l<CallableMemberDescriptor, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final AbstractC36466d0 invoke(@NotNull CallableMemberDescriptor it) {
                        C35645f0.m144276p(it, "it");
                        AbstractC36466d0 returnType = it.getReturnType();
                        C35645f0.m144273m(returnType);
                        return returnType;
                    }
                }, 32, null);
                AbstractC36466d0 returnType = interfaceC35992a.getReturnType();
                C35645f0.m144273m(returnType);
                if (m146371a(returnType)) {
                    z11 = true;
                    Pair<InterfaceC35834a.a<?>, ?> pairM144207a = z11 ? C35632j1.m144207a(C38108c.m156859a(), new C35999e(d11)) : null;
                    if (abstractC36466d0M146378j == null && abstractC36466d0M146369d == null) {
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((AbstractC36466d0) it.next()) != null) {
                                    z12 = true;
                                    break;
                                }
                            }
                        }
                        z12 = false;
                        if (!z12) {
                        }
                    }
                    if (abstractC36466d0M146378j == null) {
                        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = interfaceC35992a.mo145383g0();
                        if (interfaceC35926r0Mo145383g0 != null) {
                            type2 = interfaceC35926r0Mo145383g0.getType();
                        }
                    } else {
                        type2 = abstractC36466d0M146378j;
                    }
                    ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                    for (Object obj : arrayList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            C35381h0.m142553b0();
                        }
                        AbstractC36466d0 type3 = (AbstractC36466d0) obj;
                        if (type3 == null) {
                            type3 = interfaceC35992a.mo145382g().get(i11).getType();
                            C35645f0.m144275o(type3, "valueParameters[index].type");
                        }
                        arrayList2.add(type3);
                        i11 = i12;
                    }
                    if (abstractC36466d0M146369d == null) {
                        abstractC36466d0M146369d = interfaceC35992a.getReturnType();
                        C35645f0.m144273m(abstractC36466d0M146369d);
                    }
                    InterfaceC35992a interfaceC35992aMo145998l0 = interfaceC35992a.mo145998l0(type2, arrayList2, abstractC36466d0M146369d, pairM144207a);
                    C35645f0.m144274n(interfaceC35992aMo145998l0, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
                    return interfaceC35992aMo145998l0;
                }
                InterfaceC35926r0 interfaceC35926r0Mo145383g02 = interfaceC35992a.mo145383g0();
                if (!((interfaceC35926r0Mo145383g02 == null || (type = interfaceC35926r0Mo145383g02.getType()) == null) ? false : m146371a(type))) {
                    List<InterfaceC35850b1> valueParameters = interfaceC35992a.mo145382g();
                    C35645f0.m144275o(valueParameters, "valueParameters");
                    List<InterfaceC35850b1> list2 = valueParameters;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        z13 = false;
                        if (z13) {
                        }
                        if (z11) {
                        }
                        if (abstractC36466d0M146378j == null) {
                        }
                        if (abstractC36466d0M146378j == null) {
                        }
                        ArrayList arrayList22 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                        while (r4.hasNext()) {
                        }
                        if (abstractC36466d0M146369d == null) {
                        }
                        InterfaceC35992a interfaceC35992aMo145998l02 = interfaceC35992a.mo145998l0(type2, arrayList22, abstractC36466d0M146369d, pairM144207a);
                        C35645f0.m144274n(interfaceC35992aMo145998l02, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
                        return interfaceC35992aMo145998l02;
                    }
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        AbstractC36466d0 type4 = ((InterfaceC35850b1) it2.next()).getType();
                        C35645f0.m144275o(type4, "it.type");
                        if (m146371a(type4)) {
                            z13 = true;
                            break;
                        }
                    }
                    z13 = false;
                    if (z13) {
                        z11 = false;
                    }
                    if (z11) {
                    }
                    if (abstractC36466d0M146378j == null) {
                        if (!arrayList.isEmpty()) {
                        }
                        z12 = false;
                        if (!z12) {
                        }
                    }
                    if (abstractC36466d0M146378j == null) {
                    }
                    ArrayList arrayList222 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                    while (r4.hasNext()) {
                    }
                    if (abstractC36466d0M146369d == null) {
                    }
                    InterfaceC35992a interfaceC35992aMo145998l022 = interfaceC35992a.mo145998l0(type2, arrayList222, abstractC36466d0M146369d, pairM144207a);
                    C35645f0.m144274n(interfaceC35992aMo145998l022, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
                    return interfaceC35992aMo145998l022;
                }
            }
        }
        return d11;
    }

    public SignatureEnhancement(@NotNull C36076c typeEnhancement) {
        C35645f0.m144276p(typeEnhancement, "typeEnhancement");
        this.f134873a = typeEnhancement;
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC36466d0 m146369d(SignatureEnhancement signatureEnhancement, CallableMemberDescriptor callableMemberDescriptor, InterfaceC35840a interfaceC35840a, boolean z11, C36010d c36010d, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, C36084k c36084k, boolean z12, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        return signatureEnhancement.m146372b(callableMemberDescriptor, interfaceC35840a, z11, c36010d, annotationQualifierApplicabilityType, c36084k, (i11 & 32) != 0 ? false : z12, interfaceC39210l);
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC36466d0 m146370e(SignatureEnhancement signatureEnhancement, C36082i c36082i, AbstractC36466d0 abstractC36466d0, List list, C36084k c36084k, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            c36084k = null;
        }
        return signatureEnhancement.m146373c(c36082i, abstractC36466d0, list, c36084k, (i11 & 8) != 0 ? false : z11);
    }

    /* renamed from: a */
    public final boolean m146371a(AbstractC36466d0 abstractC36466d0) {
        return C36482i1.m148918c(abstractC36466d0, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$containsFunctionN$1
            @Override // q50.InterfaceC39210l
            public final Boolean invoke(AbstractC36491l1 abstractC36491l1) {
                InterfaceC35860f interfaceC35860fMo486c = abstractC36491l1.mo148013J0().mo486c();
                if (interfaceC35860fMo486c == null) {
                    return Boolean.FALSE;
                }
                C36206f name = interfaceC35860fMo486c.getName();
                C35818c c35818c = C35818c.f134143a;
                return Boolean.valueOf(C35645f0.m144267g(name, c35818c.m145315h().m147308g()) && C35645f0.m144267g(DescriptorUtilsKt.m148115h(interfaceC35860fMo486c), c35818c.m145315h()));
            }
        });
    }

    /* renamed from: b */
    public final AbstractC36466d0 m146372b(CallableMemberDescriptor callableMemberDescriptor, InterfaceC35840a interfaceC35840a, boolean z11, C36010d c36010d, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, C36084k c36084k, boolean z12, InterfaceC39210l<? super CallableMemberDescriptor, ? extends AbstractC36466d0> interfaceC39210l) {
        C36082i c36082i = new C36082i(interfaceC35840a, z11, c36010d, annotationQualifierApplicabilityType, false, 16, null);
        AbstractC36466d0 abstractC36466d0Invoke = interfaceC39210l.invoke(callableMemberDescriptor);
        Collection<? extends CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.mo145349e();
        C35645f0.m144275o(overriddenDescriptors, "overriddenDescriptors");
        Collection<? extends CallableMemberDescriptor> collection = overriddenDescriptors;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection, 10));
        for (CallableMemberDescriptor it : collection) {
            C35645f0.m144275o(it, "it");
            arrayList.add(interfaceC39210l.invoke(it));
        }
        return m146373c(c36082i, abstractC36466d0Invoke, arrayList, c36084k, z12);
    }

    /* renamed from: c */
    public final AbstractC36466d0 m146373c(C36082i c36082i, AbstractC36466d0 abstractC36466d0, List<? extends AbstractC36466d0> list, C36084k c36084k, boolean z11) {
        return this.f134873a.m146383a(abstractC36466d0, c36082i.m146337b(abstractC36466d0, list, c36084k, z11), c36082i.mo146356u());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: g */
    public final <D extends CallableMemberDescriptor> Collection<D> m146375g(@NotNull C36010d c11, @NotNull Collection<? extends D> platformSignatures) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(platformSignatures, "platformSignatures");
        Collection<? extends D> collection = platformSignatures;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m146374f((CallableMemberDescriptor) it.next(), c11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC36466d0 m146376h(@NotNull AbstractC36466d0 type, @NotNull C36010d context) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(context, "context");
        AbstractC36466d0 abstractC36466d0M146370e = m146370e(this, new C36082i(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, C35381h0.m142535J(), null, false, 12, null);
        return abstractC36466d0M146370e == null ? type : abstractC36466d0M146370e;
    }

    @NotNull
    /* renamed from: i */
    public final List<AbstractC36466d0> m146377i(@NotNull InterfaceC35967y0 typeParameter, @NotNull List<? extends AbstractC36466d0> bounds, @NotNull C36010d context) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        C35645f0.m144276p(bounds, "bounds");
        C35645f0.m144276p(context, "context");
        List<? extends AbstractC36466d0> list = bounds;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        for (AbstractC36466d0 abstractC36466d0M146370e : list) {
            if (!TypeUtilsKt.m149007b(abstractC36466d0M146370e, new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceTypeParameterBounds$1$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull AbstractC36491l1 it) {
                    C35645f0.m144276p(it, "it");
                    return Boolean.valueOf(it instanceof InterfaceC36481i0);
                }
            })) {
                abstractC36466d0M146370e = m146370e(this, new C36082i(typeParameter, false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), abstractC36466d0M146370e, C35381h0.m142535J(), null, false, 12, null);
                if (abstractC36466d0M146370e == null) {
                    abstractC36466d0M146370e = abstractC36466d0M146370e;
                }
            }
            arrayList.add(abstractC36466d0M146370e);
        }
        return arrayList;
    }

    /* renamed from: j */
    public final AbstractC36466d0 m146378j(CallableMemberDescriptor callableMemberDescriptor, InterfaceC35850b1 interfaceC35850b1, C36010d c36010d, C36084k c36084k, boolean z11, InterfaceC39210l<? super CallableMemberDescriptor, ? extends AbstractC36466d0> interfaceC39210l) {
        C36010d c36010dM146035h;
        return m146372b(callableMemberDescriptor, interfaceC35850b1, false, (interfaceC35850b1 == null || (c36010dM146035h = ContextKt.m146035h(c36010d, interfaceC35850b1.getAnnotations())) == null) ? c36010d : c36010dM146035h, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, c36084k, z11, interfaceC39210l);
    }

    /* renamed from: k */
    public final <D extends CallableMemberDescriptor> InterfaceC35844e m146379k(D d11, C36010d c36010d) {
        LazyJavaClassDescriptor lazyJavaClassDescriptor;
        InterfaceC35860f interfaceC35860fM145766a = C35923q.m145766a(d11);
        if (interfaceC35860fM145766a == null) {
            return d11.getAnnotations();
        }
        List<InterfaceC33558a> listM146115M0 = null;
        if (interfaceC35860fM145766a instanceof LazyJavaClassDescriptor) {
            lazyJavaClassDescriptor = (LazyJavaClassDescriptor) interfaceC35860fM145766a;
        } else {
            lazyJavaClassDescriptor = null;
        }
        if (lazyJavaClassDescriptor != null) {
            listM146115M0 = lazyJavaClassDescriptor.m146115M0();
        }
        List<InterfaceC33558a> list = listM146115M0;
        if (list != null && !list.isEmpty()) {
            List<InterfaceC33558a> list2 = listM146115M0;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new LazyJavaAnnotationDescriptor(c36010d, (InterfaceC33558a) it.next(), true));
            }
            return InterfaceC35844e.f134204w0.m145395a(C35411r0.m143177E4(d11.getAnnotations(), arrayList));
        }
        return d11.getAnnotations();
    }
}
