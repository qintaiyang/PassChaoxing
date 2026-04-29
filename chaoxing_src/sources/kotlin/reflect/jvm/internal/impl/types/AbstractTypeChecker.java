package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38926k;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import v60.InterfaceC40664b;
import v60.InterfaceC40665c;
import v60.InterfaceC40668f;
import v60.InterfaceC40669g;
import v60.InterfaceC40671i;
import v60.InterfaceC40673k;
import v60.InterfaceC40674l;
import v60.InterfaceC40675m;
import v60.InterfaceC40676n;
import v60.InterfaceC40678p;
import v60.InterfaceC40682t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextKt\n*L\n1#1,835:1\n1#2:836\n1#2:853\n1#2:905\n1#2:943\n132#3,16:837\n148#3,13:854\n46#3,8:875\n132#3,16:889\n148#3,13:906\n132#3,16:927\n148#3,13:944\n1549#4:867\n1620#4,3:868\n1549#4:871\n1620#4,3:872\n1726#4,3:883\n1726#4,3:886\n766#4:919\n857#4:920\n858#4:926\n1360#4:957\n1446#4,5:958\n1747#4,3:963\n1747#4,3:966\n556#5,5:921\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n*L\n342#1:853\n622#1:905\n692#1:943\n342#1:837,16\n342#1:854,13\n475#1:875,8\n622#1:889,16\n622#1:906,13\n692#1:927,16\n692#1:944,13\n378#1:867\n378#1:868,3\n389#1:871\n389#1:872,3\n561#1:883,3\n572#1:886,3\n667#1:919\n667#1:920\n667#1:926\n701#1:957\n701#1:958,5\n295#1:963,3\n303#1:966,3\n668#1:921,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AbstractTypeChecker {

    /* renamed from: a */
    @NotNull
    public static final AbstractTypeChecker f135986a = new AbstractTypeChecker();

    /* renamed from: b */
    @InterfaceC38922g
    public static boolean f135987b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$a */
    public /* synthetic */ class C36415a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135988a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f135989b;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f135988a = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f135989b = iArr2;
        }
    }

    /* renamed from: b */
    public static final boolean m148599b(InterfaceC40678p interfaceC40678p, InterfaceC40671i interfaceC40671i) {
        if (!(interfaceC40671i instanceof InterfaceC40664b)) {
            return false;
        }
        InterfaceC40674l interfaceC40674lMo148210n = interfaceC40678p.mo148210n(interfaceC40678p.mo148173P((InterfaceC40664b) interfaceC40671i));
        return !interfaceC40678p.mo148215p0(interfaceC40674lMo148210n) && interfaceC40678p.mo148161F0(interfaceC40678p.mo148197g0(interfaceC40678p.mo148198h(interfaceC40674lMo148210n)));
    }

    /* renamed from: t */
    public static /* synthetic */ boolean m148603t(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, InterfaceC40669g interfaceC40669g, InterfaceC40669g interfaceC40669g2, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return abstractTypeChecker.m148618s(typeCheckerState, interfaceC40669g, interfaceC40669g2, z11);
    }

    @Nullable
    /* renamed from: j */
    public final TypeVariance m148609j(@NotNull TypeVariance declared, @NotNull TypeVariance useSite) {
        C35645f0.m144276p(declared, "declared");
        C35645f0.m144276p(useSite, "useSite");
        TypeVariance typeVariance = TypeVariance.INV;
        if (declared == typeVariance) {
            return useSite;
        }
        if (useSite == typeVariance || declared == useSite) {
            return declared;
        }
        return null;
    }

    /* renamed from: k */
    public final boolean m148610k(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g a11, @NotNull InterfaceC40669g b11) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        InterfaceC40678p interfaceC40678pM148674j = state.m148674j();
        if (a11 == b11) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = f135986a;
        if (abstractTypeChecker.m148614o(interfaceC40678pM148674j, a11) && abstractTypeChecker.m148614o(interfaceC40678pM148674j, b11)) {
            InterfaceC40669g interfaceC40669gM148679o = state.m148679o(state.m148680p(a11));
            InterfaceC40669g interfaceC40669gM148679o2 = state.m148679o(state.m148680p(b11));
            InterfaceC40671i interfaceC40671iMo148230x = interfaceC40678pM148674j.mo148230x(interfaceC40669gM148679o);
            if (!interfaceC40678pM148674j.mo148203j0(interfaceC40678pM148674j.mo148170M(interfaceC40669gM148679o), interfaceC40678pM148674j.mo148170M(interfaceC40669gM148679o2))) {
                return false;
            }
            if (interfaceC40678pM148674j.mo148152B(interfaceC40671iMo148230x) == 0) {
                return interfaceC40678pM148674j.mo148234z(interfaceC40669gM148679o) || interfaceC40678pM148674j.mo148234z(interfaceC40669gM148679o2) || interfaceC40678pM148674j.mo148211n0(interfaceC40671iMo148230x) == interfaceC40678pM148674j.mo148211n0(interfaceC40678pM148674j.mo148230x(interfaceC40669gM148679o2));
            }
        }
        return m148603t(abstractTypeChecker, state, a11, b11, false, 8, null) && m148603t(abstractTypeChecker, state, b11, a11, false, 8, null);
    }

    @NotNull
    /* renamed from: l */
    public final List<InterfaceC40671i> m148611l(@NotNull TypeCheckerState state, @NotNull InterfaceC40671i subType, @NotNull InterfaceC40675m superConstructor) {
        TypeCheckerState.AbstractC36424b abstractC36424b;
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superConstructor, "superConstructor");
        InterfaceC40678p interfaceC40678pM148674j = state.m148674j();
        if (interfaceC40678pM148674j.mo148165I(subType)) {
            return f135986a.m148607h(state, subType, superConstructor);
        }
        if (!interfaceC40678pM148674j.mo148213o0(superConstructor) && !interfaceC40678pM148674j.mo148162G(superConstructor)) {
            return f135986a.m148606g(state, subType, superConstructor);
        }
        C36555e<InterfaceC40671i> c36555e = new C36555e();
        state.m148675k();
        ArrayDeque<InterfaceC40671i> arrayDequeM148672h = state.m148672h();
        C35645f0.m144273m(arrayDequeM148672h);
        Set<InterfaceC40671i> setM148673i = state.m148673i();
        C35645f0.m144273m(setM148673i);
        arrayDequeM148672h.push(subType);
        while (!arrayDequeM148672h.isEmpty()) {
            if (setM148673i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + C35411r0.m143370r3(setM148673i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC40671i current = arrayDequeM148672h.pop();
            C35645f0.m144275o(current, "current");
            if (setM148673i.add(current)) {
                if (interfaceC40678pM148674j.mo148165I(current)) {
                    c36555e.add(current);
                    abstractC36424b = TypeCheckerState.AbstractC36424b.c.f136022a;
                } else {
                    abstractC36424b = TypeCheckerState.AbstractC36424b.b.f136021a;
                }
                if (C35645f0.m144267g(abstractC36424b, TypeCheckerState.AbstractC36424b.c.f136022a)) {
                    abstractC36424b = null;
                }
                if (abstractC36424b != null) {
                    InterfaceC40678p interfaceC40678pM148674j2 = state.m148674j();
                    Iterator<InterfaceC40669g> it = interfaceC40678pM148674j2.mo148199h0(interfaceC40678pM148674j2.mo148194f(current)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM148672h.add(abstractC36424b.mo148684a(state, it.next()));
                    }
                }
            }
        }
        state.m148670e();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC40671i it2 : c36555e) {
            AbstractTypeChecker abstractTypeChecker = f135986a;
            C35645f0.m144275o(it2, "it");
            C35396m0.m142729s0(arrayList, abstractTypeChecker.m148607h(state, it2, superConstructor));
        }
        return arrayList;
    }

    /* renamed from: q */
    public final boolean m148616q(@NotNull TypeCheckerState typeCheckerState, @NotNull InterfaceC40673k capturedSubArguments, @NotNull InterfaceC40671i superType) {
        boolean zM148610k;
        TypeCheckerState typeCheckerState2 = typeCheckerState;
        C35645f0.m144276p(typeCheckerState2, "<this>");
        C35645f0.m144276p(capturedSubArguments, "capturedSubArguments");
        C35645f0.m144276p(superType, "superType");
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState2.m148674j();
        InterfaceC40675m interfaceC40675mMo148194f = interfaceC40678pM148674j.mo148194f(superType);
        int iMo148176S = interfaceC40678pM148674j.mo148176S(capturedSubArguments);
        int iMo148193e0 = interfaceC40678pM148674j.mo148193e0(interfaceC40675mMo148194f);
        if (iMo148176S != iMo148193e0 || iMo148176S != interfaceC40678pM148674j.mo148152B(superType)) {
            return false;
        }
        for (int i11 = 0; i11 < iMo148193e0; i11++) {
            InterfaceC40674l interfaceC40674lMo148177T = interfaceC40678pM148674j.mo148177T(superType, i11);
            if (!interfaceC40678pM148674j.mo148215p0(interfaceC40674lMo148177T)) {
                InterfaceC40669g interfaceC40669gMo148198h = interfaceC40678pM148674j.mo148198h(interfaceC40674lMo148177T);
                InterfaceC40674l interfaceC40674lMo148233y0 = interfaceC40678pM148674j.mo148233y0(capturedSubArguments, i11);
                interfaceC40678pM148674j.mo148209m0(interfaceC40674lMo148233y0);
                TypeVariance typeVariance = TypeVariance.INV;
                InterfaceC40669g interfaceC40669gMo148198h2 = interfaceC40678pM148674j.mo148198h(interfaceC40674lMo148233y0);
                AbstractTypeChecker abstractTypeChecker = f135986a;
                TypeVariance typeVarianceM148609j = abstractTypeChecker.m148609j(interfaceC40678pM148674j.mo148154C(interfaceC40678pM148674j.mo148224u(interfaceC40675mMo148194f, i11)), interfaceC40678pM148674j.mo148209m0(interfaceC40674lMo148177T));
                if (typeVarianceM148609j == null) {
                    return typeCheckerState2.m148677m();
                }
                if (typeVarianceM148609j != typeVariance || (!abstractTypeChecker.m148620v(interfaceC40678pM148674j, interfaceC40669gMo148198h2, interfaceC40669gMo148198h, interfaceC40675mMo148194f) && !abstractTypeChecker.m148620v(interfaceC40678pM148674j, interfaceC40669gMo148198h, interfaceC40669gMo148198h2, interfaceC40675mMo148194f))) {
                    if (typeCheckerState2.f136016g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + interfaceC40669gMo148198h2).toString());
                    }
                    typeCheckerState2.f136016g++;
                    int i12 = C36415a.f135988a[typeVarianceM148609j.ordinal()];
                    if (i12 == 1) {
                        zM148610k = abstractTypeChecker.m148610k(typeCheckerState2, interfaceC40669gMo148198h2, interfaceC40669gMo148198h);
                    } else if (i12 == 2) {
                        typeCheckerState2 = typeCheckerState;
                        zM148610k = m148603t(abstractTypeChecker, typeCheckerState2, interfaceC40669gMo148198h2, interfaceC40669gMo148198h, false, 8, null);
                    } else {
                        if (i12 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM148610k = m148603t(abstractTypeChecker, typeCheckerState2, interfaceC40669gMo148198h, interfaceC40669gMo148198h2, false, 8, null);
                        typeCheckerState2 = typeCheckerState;
                    }
                    typeCheckerState2.f136016g--;
                    if (!zM148610k) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @InterfaceC38926k
    /* renamed from: r */
    public final boolean m148617r(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g subType, @NotNull InterfaceC40669g superType) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        return m148603t(this, state, subType, superType, false, 8, null);
    }

    @InterfaceC38926k
    /* renamed from: s */
    public final boolean m148618s(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g subType, @NotNull InterfaceC40669g superType, boolean z11) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.mo148236f(subType, superType)) {
            return m148608i(state, subType, superType, z11);
        }
        return false;
    }

    /* renamed from: u */
    public final boolean m148619u(final TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, final InterfaceC40671i interfaceC40671i2) {
        InterfaceC40669g interfaceC40669gMo148198h;
        final InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        if (f135987b) {
            if (!interfaceC40678pM148674j.mo148190d(interfaceC40671i) && !interfaceC40678pM148674j.mo148219r0(interfaceC40678pM148674j.mo148194f(interfaceC40671i))) {
                typeCheckerState.m148676l(interfaceC40671i);
            }
            if (!interfaceC40678pM148674j.mo148190d(interfaceC40671i2)) {
                typeCheckerState.m148676l(interfaceC40671i2);
            }
        }
        if (!C36435c.f136045a.m148747d(typeCheckerState, interfaceC40671i, interfaceC40671i2)) {
            return false;
        }
        AbstractTypeChecker abstractTypeChecker = f135986a;
        Boolean boolM148604a = abstractTypeChecker.m148604a(typeCheckerState, interfaceC40678pM148674j.mo148230x(interfaceC40671i), interfaceC40678pM148674j.mo148197g0(interfaceC40671i2));
        if (boolM148604a != null) {
            boolean zBooleanValue = boolM148604a.booleanValue();
            TypeCheckerState.m148668d(typeCheckerState, interfaceC40671i, interfaceC40671i2, false, 4, null);
            return zBooleanValue;
        }
        InterfaceC40675m interfaceC40675mMo148194f = interfaceC40678pM148674j.mo148194f(interfaceC40671i2);
        if ((interfaceC40678pM148674j.mo148203j0(interfaceC40678pM148674j.mo148194f(interfaceC40671i), interfaceC40675mMo148194f) && interfaceC40678pM148674j.mo148193e0(interfaceC40675mMo148194f) == 0) || interfaceC40678pM148674j.mo148180W(interfaceC40678pM148674j.mo148194f(interfaceC40671i2))) {
            return true;
        }
        List<InterfaceC40671i> listM148611l = abstractTypeChecker.m148611l(typeCheckerState, interfaceC40671i, interfaceC40675mMo148194f);
        int i11 = 10;
        final ArrayList<InterfaceC40671i> arrayList = new ArrayList(C35384i0.m142570d0(listM148611l, 10));
        for (InterfaceC40671i interfaceC40671i3 : listM148611l) {
            InterfaceC40671i interfaceC40671iMo148192e = interfaceC40678pM148674j.mo148192e(typeCheckerState.m148679o(interfaceC40671i3));
            if (interfaceC40671iMo148192e != null) {
                interfaceC40671i3 = interfaceC40671iMo148192e;
            }
            arrayList.add(interfaceC40671i3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return f135986a.m148613n(typeCheckerState, interfaceC40671i);
        }
        if (size == 1) {
            return f135986a.m148616q(typeCheckerState, interfaceC40678pM148674j.mo148160F((InterfaceC40671i) C35411r0.m143185G2(arrayList)), interfaceC40671i2);
        }
        ArgumentList argumentList = new ArgumentList(interfaceC40678pM148674j.mo148193e0(interfaceC40675mMo148194f));
        int iMo148193e0 = interfaceC40678pM148674j.mo148193e0(interfaceC40675mMo148194f);
        int i12 = 0;
        boolean z11 = false;
        while (i12 < iMo148193e0) {
            z11 = z11 || interfaceC40678pM148674j.mo148154C(interfaceC40678pM148674j.mo148224u(interfaceC40675mMo148194f, i12)) != TypeVariance.OUT;
            if (!z11) {
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, i11));
                for (InterfaceC40671i interfaceC40671i4 : arrayList) {
                    InterfaceC40674l interfaceC40674lMo148187b0 = interfaceC40678pM148674j.mo148187b0(interfaceC40671i4, i12);
                    if (interfaceC40674lMo148187b0 != null) {
                        if (interfaceC40678pM148674j.mo148209m0(interfaceC40674lMo148187b0) != TypeVariance.INV) {
                            interfaceC40674lMo148187b0 = null;
                        }
                        if (interfaceC40674lMo148187b0 != null && (interfaceC40669gMo148198h = interfaceC40678pM148674j.mo148198h(interfaceC40674lMo148187b0)) != null) {
                            arrayList2.add(interfaceC40669gMo148198h);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + interfaceC40671i4 + ", subType: " + interfaceC40671i + ", superType: " + interfaceC40671i2).toString());
                }
                argumentList.add(interfaceC40678pM148674j.mo148151A0(interfaceC40678pM148674j.mo148163H(arrayList2)));
            }
            i12++;
            i11 = 10;
        }
        if (z11 || !f135986a.m148616q(typeCheckerState, argumentList, interfaceC40671i2)) {
            return typeCheckerState.m148681q(new InterfaceC39210l<TypeCheckerState.InterfaceC36423a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$4
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(TypeCheckerState.InterfaceC36423a interfaceC36423a) {
                    invoke2(interfaceC36423a);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull TypeCheckerState.InterfaceC36423a runForkingPoint) {
                    C35645f0.m144276p(runForkingPoint, "$this$runForkingPoint");
                    for (final InterfaceC40671i interfaceC40671i5 : arrayList) {
                        final TypeCheckerState typeCheckerState2 = typeCheckerState;
                        final InterfaceC40678p interfaceC40678p = interfaceC40678pM148674j;
                        final InterfaceC40671i interfaceC40671i6 = interfaceC40671i2;
                        runForkingPoint.mo148682a(new InterfaceC39199a<Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$4.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // q50.InterfaceC39199a
                            @NotNull
                            public final Boolean invoke() {
                                return Boolean.valueOf(AbstractTypeChecker.f135986a.m148616q(typeCheckerState2, interfaceC40678p.mo148160F(interfaceC40671i5), interfaceC40671i6));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }
                        });
                    }
                }
            });
        }
        return true;
    }

    /* renamed from: c */
    public static final boolean m148600c(InterfaceC40678p interfaceC40678p, InterfaceC40671i interfaceC40671i) {
        InterfaceC40675m interfaceC40675mMo148194f = interfaceC40678p.mo148194f(interfaceC40671i);
        if (interfaceC40675mMo148194f instanceof InterfaceC40668f) {
            Collection<InterfaceC40669g> collectionMo148199h0 = interfaceC40678p.mo148199h0(interfaceC40675mMo148194f);
            if (!(collectionMo148199h0 instanceof Collection) || !collectionMo148199h0.isEmpty()) {
                Iterator<T> it = collectionMo148199h0.iterator();
                while (it.hasNext()) {
                    InterfaceC40671i interfaceC40671iMo148192e = interfaceC40678p.mo148192e((InterfaceC40669g) it.next());
                    if (interfaceC40671iMo148192e != null && interfaceC40678p.mo148161F0(interfaceC40671iMo148192e)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* renamed from: d */
    public static final boolean m148601d(InterfaceC40678p interfaceC40678p, InterfaceC40671i interfaceC40671i) {
        if (!interfaceC40678p.mo148161F0(interfaceC40671i) && !m148599b(interfaceC40678p, interfaceC40671i)) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static final boolean m148602e(InterfaceC40678p interfaceC40678p, TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40671i interfaceC40671i2, boolean z11) {
        TypeCheckerState typeCheckerState2;
        InterfaceC40671i interfaceC40671i3;
        Collection<InterfaceC40669g> collectionMo148202j = interfaceC40678p.mo148202j(interfaceC40671i);
        if ((collectionMo148202j instanceof Collection) && collectionMo148202j.isEmpty()) {
            return false;
        }
        for (InterfaceC40669g interfaceC40669g : collectionMo148202j) {
            if (!C35645f0.m144267g(interfaceC40678p.mo148170M(interfaceC40669g), interfaceC40678p.mo148194f(interfaceC40671i2))) {
                if (z11) {
                    typeCheckerState2 = typeCheckerState;
                    interfaceC40671i3 = interfaceC40671i2;
                    if (m148603t(f135986a, typeCheckerState2, interfaceC40671i3, interfaceC40669g, false, 8, null)) {
                        return true;
                    }
                } else {
                    typeCheckerState2 = typeCheckerState;
                    interfaceC40671i3 = interfaceC40671i2;
                }
                typeCheckerState = typeCheckerState2;
                interfaceC40671i2 = interfaceC40671i3;
            } else {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final Boolean m148604a(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40671i interfaceC40671i2) {
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        if (!interfaceC40678pM148674j.mo148161F0(interfaceC40671i) && !interfaceC40678pM148674j.mo148161F0(interfaceC40671i2)) {
            return null;
        }
        if (m148601d(interfaceC40678pM148674j, interfaceC40671i) && m148601d(interfaceC40678pM148674j, interfaceC40671i2)) {
            return Boolean.TRUE;
        }
        if (interfaceC40678pM148674j.mo148161F0(interfaceC40671i)) {
            if (m148602e(interfaceC40678pM148674j, typeCheckerState, interfaceC40671i, interfaceC40671i2, false)) {
                return Boolean.TRUE;
            }
        } else if (interfaceC40678pM148674j.mo148161F0(interfaceC40671i2) && (m148600c(interfaceC40678pM148674j, interfaceC40671i) || m148602e(interfaceC40678pM148674j, typeCheckerState, interfaceC40671i2, interfaceC40671i, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean m148605f(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40671i interfaceC40671i2) {
        InterfaceC40671i interfaceC40671iMo148171N;
        InterfaceC40669g interfaceC40669gMo148231x0;
        InterfaceC40676n interfaceC40676nM148612m;
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        boolean z11 = false;
        if (!interfaceC40678pM148674j.mo148222t(interfaceC40671i) && !interfaceC40678pM148674j.mo148222t(interfaceC40671i2)) {
            if (interfaceC40678pM148674j.mo148225u0(interfaceC40671i) && interfaceC40678pM148674j.mo148225u0(interfaceC40671i2)) {
                if (f135986a.m148615p(interfaceC40678pM148674j, interfaceC40671i, interfaceC40671i2) || typeCheckerState.m148678n()) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            }
            if (!interfaceC40678pM148674j.mo148169L(interfaceC40671i) && !interfaceC40678pM148674j.mo148169L(interfaceC40671i2)) {
                InterfaceC40665c interfaceC40665cMo148223t0 = interfaceC40678pM148674j.mo148223t0(interfaceC40671i2);
                if (interfaceC40665cMo148223t0 == null || (interfaceC40671iMo148171N = interfaceC40678pM148674j.mo148171N(interfaceC40665cMo148223t0)) == null) {
                    interfaceC40671iMo148171N = interfaceC40671i2;
                }
                InterfaceC40664b interfaceC40664bMo148188c = interfaceC40678pM148674j.mo148188c(interfaceC40671iMo148171N);
                if (interfaceC40664bMo148188c != null) {
                    interfaceC40669gMo148231x0 = interfaceC40678pM148674j.mo148220s(interfaceC40664bMo148188c);
                } else {
                    interfaceC40669gMo148231x0 = null;
                }
                if (interfaceC40664bMo148188c != null && interfaceC40669gMo148231x0 != null) {
                    if (interfaceC40678pM148674j.mo148211n0(interfaceC40671i2)) {
                        interfaceC40669gMo148231x0 = interfaceC40678pM148674j.mo148229w0(interfaceC40669gMo148231x0, true);
                    } else if (interfaceC40678pM148674j.mo148172O(interfaceC40671i2)) {
                        interfaceC40669gMo148231x0 = interfaceC40678pM148674j.mo148231x0(interfaceC40669gMo148231x0);
                    }
                    InterfaceC40669g interfaceC40669g = interfaceC40669gMo148231x0;
                    int i11 = C36415a.f135989b[typeCheckerState.m148671g(interfaceC40671i, interfaceC40664bMo148188c).ordinal()];
                    if (i11 != 1) {
                        if (i11 == 2 && m148603t(f135986a, typeCheckerState, interfaceC40671i, interfaceC40669g, false, 8, null)) {
                            return Boolean.TRUE;
                        }
                    } else {
                        return Boolean.valueOf(m148603t(f135986a, typeCheckerState, interfaceC40671i, interfaceC40669g, false, 8, null));
                    }
                }
                InterfaceC40675m interfaceC40675mMo148194f = interfaceC40678pM148674j.mo148194f(interfaceC40671i2);
                if (interfaceC40678pM148674j.mo148219r0(interfaceC40675mMo148194f)) {
                    interfaceC40678pM148674j.mo148211n0(interfaceC40671i2);
                    Collection<InterfaceC40669g> collectionMo148199h0 = interfaceC40678pM148674j.mo148199h0(interfaceC40675mMo148194f);
                    if ((collectionMo148199h0 instanceof Collection) && collectionMo148199h0.isEmpty()) {
                        z11 = true;
                    } else {
                        Iterator<T> it = collectionMo148199h0.iterator();
                        while (it.hasNext()) {
                            if (!m148603t(f135986a, typeCheckerState, interfaceC40671i, (InterfaceC40669g) it.next(), false, 8, null)) {
                                break;
                            }
                        }
                        z11 = true;
                    }
                    return Boolean.valueOf(z11);
                }
                InterfaceC40675m interfaceC40675mMo148194f2 = interfaceC40678pM148674j.mo148194f(interfaceC40671i);
                if (!(interfaceC40671i instanceof InterfaceC40664b)) {
                    if (interfaceC40678pM148674j.mo148219r0(interfaceC40675mMo148194f2)) {
                        Collection<InterfaceC40669g> collectionMo148199h02 = interfaceC40678pM148674j.mo148199h0(interfaceC40675mMo148194f2);
                        if (!(collectionMo148199h02 instanceof Collection) || !collectionMo148199h02.isEmpty()) {
                            Iterator<T> it2 = collectionMo148199h02.iterator();
                            while (it2.hasNext()) {
                                if (!(((InterfaceC40669g) it2.next()) instanceof InterfaceC40664b)) {
                                    break;
                                }
                            }
                            interfaceC40676nM148612m = f135986a.m148612m(typeCheckerState.m148674j(), interfaceC40671i2, interfaceC40671i);
                            if (interfaceC40676nM148612m != null) {
                                return Boolean.TRUE;
                            }
                        }
                    }
                } else {
                    interfaceC40676nM148612m = f135986a.m148612m(typeCheckerState.m148674j(), interfaceC40671i2, interfaceC40671i);
                    if (interfaceC40676nM148612m != null && interfaceC40678pM148674j.mo148156D(interfaceC40676nM148612m, interfaceC40678pM148674j.mo148194f(interfaceC40671i2))) {
                        return Boolean.TRUE;
                    }
                }
                return null;
            }
            return Boolean.valueOf(typeCheckerState.m148678n());
        }
        if (typeCheckerState.m148677m()) {
            return Boolean.TRUE;
        }
        if (interfaceC40678pM148674j.mo148211n0(interfaceC40671i) && !interfaceC40678pM148674j.mo148211n0(interfaceC40671i2)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(C36465d.f136082a.m148885b(interfaceC40678pM148674j, interfaceC40678pM148674j.mo148184a(interfaceC40671i, false), interfaceC40678pM148674j.mo148184a(interfaceC40671i2, false)));
    }

    /* renamed from: g */
    public final List<InterfaceC40671i> m148606g(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40675m interfaceC40675m) {
        TypeCheckerState.AbstractC36424b abstractC36424bMo148159E0;
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        List<InterfaceC40671i> listMo148182Y = interfaceC40678pM148674j.mo148182Y(interfaceC40671i, interfaceC40675m);
        if (listMo148182Y != null) {
            return listMo148182Y;
        }
        if (!interfaceC40678pM148674j.mo148213o0(interfaceC40675m) && interfaceC40678pM148674j.mo148165I(interfaceC40671i)) {
            return C35381h0.m142535J();
        }
        if (interfaceC40678pM148674j.mo148189c0(interfaceC40675m)) {
            if (interfaceC40678pM148674j.mo148203j0(interfaceC40678pM148674j.mo148194f(interfaceC40671i), interfaceC40675m)) {
                InterfaceC40671i interfaceC40671iMo148204k = interfaceC40678pM148674j.mo148204k(interfaceC40671i, CaptureStatus.FOR_SUBTYPING);
                if (interfaceC40671iMo148204k != null) {
                    interfaceC40671i = interfaceC40671iMo148204k;
                }
                return C35378g0.m142517l(interfaceC40671i);
            }
            return C35381h0.m142535J();
        }
        C36555e c36555e = new C36555e();
        typeCheckerState.m148675k();
        ArrayDeque<InterfaceC40671i> arrayDequeM148672h = typeCheckerState.m148672h();
        C35645f0.m144273m(arrayDequeM148672h);
        Set<InterfaceC40671i> setM148673i = typeCheckerState.m148673i();
        C35645f0.m144273m(setM148673i);
        arrayDequeM148672h.push(interfaceC40671i);
        while (!arrayDequeM148672h.isEmpty()) {
            if (setM148673i.size() <= 1000) {
                InterfaceC40671i current = arrayDequeM148672h.pop();
                C35645f0.m144275o(current, "current");
                if (setM148673i.add(current)) {
                    InterfaceC40671i interfaceC40671iMo148204k2 = interfaceC40678pM148674j.mo148204k(current, CaptureStatus.FOR_SUBTYPING);
                    if (interfaceC40671iMo148204k2 == null) {
                        interfaceC40671iMo148204k2 = current;
                    }
                    if (interfaceC40678pM148674j.mo148203j0(interfaceC40678pM148674j.mo148194f(interfaceC40671iMo148204k2), interfaceC40675m)) {
                        c36555e.add(interfaceC40671iMo148204k2);
                        abstractC36424bMo148159E0 = TypeCheckerState.AbstractC36424b.c.f136022a;
                    } else if (interfaceC40678pM148674j.mo148152B(interfaceC40671iMo148204k2) == 0) {
                        abstractC36424bMo148159E0 = TypeCheckerState.AbstractC36424b.b.f136021a;
                    } else {
                        abstractC36424bMo148159E0 = typeCheckerState.m148674j().mo148159E0(interfaceC40671iMo148204k2);
                    }
                    if (C35645f0.m144267g(abstractC36424bMo148159E0, TypeCheckerState.AbstractC36424b.c.f136022a)) {
                        abstractC36424bMo148159E0 = null;
                    }
                    if (abstractC36424bMo148159E0 != null) {
                        InterfaceC40678p interfaceC40678pM148674j2 = typeCheckerState.m148674j();
                        Iterator<InterfaceC40669g> it = interfaceC40678pM148674j2.mo148199h0(interfaceC40678pM148674j2.mo148194f(current)).iterator();
                        while (it.hasNext()) {
                            arrayDequeM148672h.add(abstractC36424bMo148159E0.mo148684a(typeCheckerState, it.next()));
                        }
                    }
                }
            } else {
                throw new IllegalStateException(("Too many supertypes for type: " + interfaceC40671i + ". Supertypes = " + C35411r0.m143370r3(setM148673i, null, null, null, 0, null, null, 63, null)).toString());
            }
        }
        typeCheckerState.m148670e();
        return c36555e;
    }

    /* renamed from: h */
    public final List<InterfaceC40671i> m148607h(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40675m interfaceC40675m) {
        return m148621w(typeCheckerState, m148606g(typeCheckerState, interfaceC40671i, interfaceC40675m));
    }

    /* renamed from: i */
    public final boolean m148608i(TypeCheckerState typeCheckerState, InterfaceC40669g interfaceC40669g, InterfaceC40669g interfaceC40669g2, boolean z11) {
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        InterfaceC40669g interfaceC40669gM148679o = typeCheckerState.m148679o(typeCheckerState.m148680p(interfaceC40669g));
        InterfaceC40669g interfaceC40669gM148679o2 = typeCheckerState.m148679o(typeCheckerState.m148680p(interfaceC40669g2));
        AbstractTypeChecker abstractTypeChecker = f135986a;
        Boolean boolM148605f = abstractTypeChecker.m148605f(typeCheckerState, interfaceC40678pM148674j.mo148230x(interfaceC40669gM148679o), interfaceC40678pM148674j.mo148197g0(interfaceC40669gM148679o2));
        if (boolM148605f != null) {
            boolean zBooleanValue = boolM148605f.booleanValue();
            typeCheckerState.m148669c(interfaceC40669gM148679o, interfaceC40669gM148679o2, z11);
            return zBooleanValue;
        }
        Boolean boolM148669c = typeCheckerState.m148669c(interfaceC40669gM148679o, interfaceC40669gM148679o2, z11);
        if (boolM148669c != null) {
            return boolM148669c.booleanValue();
        }
        return abstractTypeChecker.m148619u(typeCheckerState, interfaceC40678pM148674j.mo148230x(interfaceC40669gM148679o), interfaceC40678pM148674j.mo148197g0(interfaceC40669gM148679o2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        return r7.mo148224u(r7.mo148170M(r8), r2);
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC40676n m148612m(InterfaceC40678p interfaceC40678p, InterfaceC40669g interfaceC40669g, InterfaceC40669g interfaceC40669g2) {
        InterfaceC40669g interfaceC40669gMo148198h;
        boolean z11;
        int iMo148152B = interfaceC40678p.mo148152B(interfaceC40669g);
        int i11 = 0;
        while (true) {
            InterfaceC40674l interfaceC40674l = null;
            if (i11 >= iMo148152B) {
                return null;
            }
            InterfaceC40674l interfaceC40674lMo148177T = interfaceC40678p.mo148177T(interfaceC40669g, i11);
            if (!interfaceC40678p.mo148215p0(interfaceC40674lMo148177T)) {
                interfaceC40674l = interfaceC40674lMo148177T;
            }
            if (interfaceC40674l != null && (interfaceC40669gMo148198h = interfaceC40678p.mo148198h(interfaceC40674l)) != null) {
                if (interfaceC40678p.mo148157D0(interfaceC40678p.mo148200i(interfaceC40678p.mo148230x(interfaceC40669gMo148198h))) && interfaceC40678p.mo148157D0(interfaceC40678p.mo148200i(interfaceC40678p.mo148230x(interfaceC40669g2)))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (C35645f0.m144267g(interfaceC40669gMo148198h, interfaceC40669g2) || (z11 && C35645f0.m144267g(interfaceC40678p.mo148170M(interfaceC40669gMo148198h), interfaceC40678p.mo148170M(interfaceC40669g2)))) {
                    break;
                }
                InterfaceC40676n interfaceC40676nM148612m = m148612m(interfaceC40678p, interfaceC40669gMo148198h, interfaceC40669g2);
                if (interfaceC40676nM148612m != null) {
                    return interfaceC40676nM148612m;
                }
            }
            i11++;
        }
    }

    /* renamed from: n */
    public final boolean m148613n(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i) {
        TypeCheckerState.AbstractC36424b abstractC36424b;
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        InterfaceC40675m interfaceC40675mMo148194f = interfaceC40678pM148674j.mo148194f(interfaceC40671i);
        if (interfaceC40678pM148674j.mo148213o0(interfaceC40675mMo148194f)) {
            return interfaceC40678pM148674j.mo148195f0(interfaceC40675mMo148194f);
        }
        if (interfaceC40678pM148674j.mo148195f0(interfaceC40678pM148674j.mo148194f(interfaceC40671i))) {
            return true;
        }
        typeCheckerState.m148675k();
        ArrayDeque<InterfaceC40671i> arrayDequeM148672h = typeCheckerState.m148672h();
        C35645f0.m144273m(arrayDequeM148672h);
        Set<InterfaceC40671i> setM148673i = typeCheckerState.m148673i();
        C35645f0.m144273m(setM148673i);
        arrayDequeM148672h.push(interfaceC40671i);
        while (!arrayDequeM148672h.isEmpty()) {
            if (setM148673i.size() <= 1000) {
                InterfaceC40671i current = arrayDequeM148672h.pop();
                C35645f0.m144275o(current, "current");
                if (setM148673i.add(current)) {
                    if (interfaceC40678pM148674j.mo148165I(current)) {
                        abstractC36424b = TypeCheckerState.AbstractC36424b.c.f136022a;
                    } else {
                        abstractC36424b = TypeCheckerState.AbstractC36424b.b.f136021a;
                    }
                    if (C35645f0.m144267g(abstractC36424b, TypeCheckerState.AbstractC36424b.c.f136022a)) {
                        abstractC36424b = null;
                    }
                    if (abstractC36424b == null) {
                        continue;
                    } else {
                        InterfaceC40678p interfaceC40678pM148674j2 = typeCheckerState.m148674j();
                        Iterator<InterfaceC40669g> it = interfaceC40678pM148674j2.mo148199h0(interfaceC40678pM148674j2.mo148194f(current)).iterator();
                        while (it.hasNext()) {
                            InterfaceC40671i interfaceC40671iMo148684a = abstractC36424b.mo148684a(typeCheckerState, it.next());
                            if (interfaceC40678pM148674j.mo148195f0(interfaceC40678pM148674j.mo148194f(interfaceC40671iMo148684a))) {
                                typeCheckerState.m148670e();
                                return true;
                            }
                            arrayDequeM148672h.add(interfaceC40671iMo148684a);
                        }
                    }
                }
            } else {
                throw new IllegalStateException(("Too many supertypes for type: " + interfaceC40671i + ". Supertypes = " + C35411r0.m143370r3(setM148673i, null, null, null, 0, null, null, 63, null)).toString());
            }
        }
        typeCheckerState.m148670e();
        return false;
    }

    /* renamed from: o */
    public final boolean m148614o(InterfaceC40678p interfaceC40678p, InterfaceC40669g interfaceC40669g) {
        if (interfaceC40678p.mo148183Z(interfaceC40678p.mo148170M(interfaceC40669g)) && !interfaceC40678p.mo148185a0(interfaceC40669g) && !interfaceC40678p.mo148172O(interfaceC40669g) && !interfaceC40678p.mo148232y(interfaceC40669g) && C35645f0.m144267g(interfaceC40678p.mo148194f(interfaceC40678p.mo148230x(interfaceC40669g)), interfaceC40678p.mo148194f(interfaceC40678p.mo148197g0(interfaceC40669g)))) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m148615p(InterfaceC40678p interfaceC40678p, InterfaceC40671i interfaceC40671i, InterfaceC40671i interfaceC40671i2) {
        InterfaceC40671i interfaceC40671iMo148171N;
        InterfaceC40671i interfaceC40671iMo148171N2;
        InterfaceC40665c interfaceC40665cMo148223t0 = interfaceC40678p.mo148223t0(interfaceC40671i);
        if (interfaceC40665cMo148223t0 == null || (interfaceC40671iMo148171N = interfaceC40678p.mo148171N(interfaceC40665cMo148223t0)) == null) {
            interfaceC40671iMo148171N = interfaceC40671i;
        }
        InterfaceC40665c interfaceC40665cMo148223t02 = interfaceC40678p.mo148223t0(interfaceC40671i2);
        if (interfaceC40665cMo148223t02 == null || (interfaceC40671iMo148171N2 = interfaceC40678p.mo148171N(interfaceC40665cMo148223t02)) == null) {
            interfaceC40671iMo148171N2 = interfaceC40671i2;
        }
        if (interfaceC40678p.mo148194f(interfaceC40671iMo148171N) != interfaceC40678p.mo148194f(interfaceC40671iMo148171N2)) {
            return false;
        }
        if (!interfaceC40678p.mo148172O(interfaceC40671i) && interfaceC40678p.mo148172O(interfaceC40671i2)) {
            return false;
        }
        if (interfaceC40678p.mo148211n0(interfaceC40671i) && !interfaceC40678p.mo148211n0(interfaceC40671i2)) {
            return false;
        }
        return true;
    }

    /* renamed from: v */
    public final boolean m148620v(InterfaceC40678p interfaceC40678p, InterfaceC40669g interfaceC40669g, InterfaceC40669g interfaceC40669g2, InterfaceC40675m interfaceC40675m) {
        InterfaceC40682t interfaceC40682t;
        InterfaceC40676n interfaceC40676nMo148226v;
        InterfaceC40671i interfaceC40671iMo148192e = interfaceC40678p.mo148192e(interfaceC40669g);
        if (interfaceC40671iMo148192e instanceof InterfaceC40664b) {
            InterfaceC40664b interfaceC40664b = (InterfaceC40664b) interfaceC40671iMo148192e;
            if (interfaceC40678p.mo148179V(interfaceC40664b) || !interfaceC40678p.mo148215p0(interfaceC40678p.mo148210n(interfaceC40678p.mo148173P(interfaceC40664b))) || interfaceC40678p.mo148235z0(interfaceC40664b) != CaptureStatus.FOR_SUBTYPING) {
                return false;
            }
            InterfaceC40675m interfaceC40675mMo148170M = interfaceC40678p.mo148170M(interfaceC40669g2);
            if (interfaceC40675mMo148170M instanceof InterfaceC40682t) {
                interfaceC40682t = (InterfaceC40682t) interfaceC40675mMo148170M;
            } else {
                interfaceC40682t = null;
            }
            if (interfaceC40682t != null && (interfaceC40676nMo148226v = interfaceC40678p.mo148226v(interfaceC40682t)) != null && interfaceC40678p.mo148156D(interfaceC40676nMo148226v, interfaceC40675m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final List<InterfaceC40671i> m148621w(TypeCheckerState typeCheckerState, List<? extends InterfaceC40671i> list) {
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                InterfaceC40673k interfaceC40673kMo148160F = interfaceC40678pM148674j.mo148160F((InterfaceC40671i) obj);
                int iMo148176S = interfaceC40678pM148674j.mo148176S(interfaceC40673kMo148160F);
                int i11 = 0;
                while (true) {
                    if (i11 < iMo148176S) {
                        if (interfaceC40678pM148674j.mo148174Q(interfaceC40678pM148674j.mo148198h(interfaceC40678pM148674j.mo148233y0(interfaceC40673kMo148160F, i11))) == null) {
                            i11++;
                        }
                    } else {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }
}
