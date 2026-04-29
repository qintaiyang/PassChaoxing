package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35875a0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35877b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35879c0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36207g;
import kotlin.reflect.jvm.internal.impl.name.C36209i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r60.C39468b;
import r60.C39469c;
import r60.C39470d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36270c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.c$a */
    public static class a extends C35882e {
        /* renamed from: p */
        private static /* synthetic */ void m148003p(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z11) {
            super(interfaceC35854d, null, InterfaceC35844e.f134204w0.m145396b(), true, CallableMemberDescriptor.Kind.DECLARATION, interfaceC35957t0);
            if (interfaceC35854d == null) {
                m148003p(0);
            }
            if (interfaceC35957t0 == null) {
                m148003p(1);
            }
            m145544m1(Collections.EMPTY_LIST, C36302d.m148092k(interfaceC35854d, z11));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m147986a(int i11) {
        String str = (i11 == 12 || i11 == 23 || i11 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 12 || i11 == 23 || i11 == 25) ? 2 : 3];
        switch (i11) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i11 == 12) {
            objArr[1] = "createSetter";
        } else if (i11 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i11 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i11) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 12 && i11 != 23 && i11 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Nullable
    /* renamed from: b */
    public static InterfaceC35926r0 m147987b(@NotNull InterfaceC35834a interfaceC35834a, @Nullable AbstractC36466d0 abstractC36466d0, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, int i11) {
        if (interfaceC35834a == null) {
            m147986a(32);
        }
        if (interfaceC35844e == null) {
            m147986a(33);
        }
        if (abstractC36466d0 == null) {
            return null;
        }
        return new C35879c0(interfaceC35834a, new C39469c(interfaceC35834a, abstractC36466d0, c36206f, null), interfaceC35844e, C36207g.m147342a(i11));
    }

    @Nullable
    /* renamed from: c */
    public static InterfaceC35926r0 m147988c(@NotNull InterfaceC35854d interfaceC35854d, @Nullable AbstractC36466d0 abstractC36466d0, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, int i11) {
        if (interfaceC35854d == null) {
            m147986a(34);
        }
        if (interfaceC35844e == null) {
            m147986a(35);
        }
        if (abstractC36466d0 == null) {
            return null;
        }
        return new C35879c0(interfaceC35854d, new C39468b(interfaceC35854d, abstractC36466d0, c36206f, null), interfaceC35844e, C36207g.m147342a(i11));
    }

    @NotNull
    /* renamed from: d */
    public static C35875a0 m147989d(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e) {
        if (interfaceC35920o0 == null) {
            m147986a(13);
        }
        if (interfaceC35844e == null) {
            m147986a(14);
        }
        return m147995j(interfaceC35920o0, interfaceC35844e, true, false, false);
    }

    @NotNull
    /* renamed from: e */
    public static C35877b0 m147990e(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35844e interfaceC35844e2) {
        if (interfaceC35920o0 == null) {
            m147986a(0);
        }
        if (interfaceC35844e == null) {
            m147986a(1);
        }
        if (interfaceC35844e2 == null) {
            m147986a(2);
        }
        return m147999n(interfaceC35920o0, interfaceC35844e, interfaceC35844e2, true, false, false, interfaceC35920o0.getSource());
    }

    @Nullable
    /* renamed from: f */
    public static InterfaceC35920o0 m147991f(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m147986a(26);
        }
        InterfaceC35854d interfaceC35854dM145352a = FindClassInModuleKt.m145352a(C36302d.m148088g(interfaceC35854d), C36209i.f135353a.m147354i());
        if (interfaceC35854dM145352a == null) {
            return null;
        }
        InterfaceC35844e.a aVar = InterfaceC35844e.f134204w0;
        InterfaceC35844e interfaceC35844eM145396b = aVar.m145396b();
        Modality modality = Modality.FINAL;
        AbstractC35954s abstractC35954s = C35925r.f134479e;
        C36206f c36206f = C35803h.f133994e;
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.SYNTHESIZED;
        C35908z c35908zM145715L0 = C35908z.m145715L0(interfaceC35854d, interfaceC35844eM145396b, modality, abstractC35954s, false, c36206f, kind, interfaceC35854d.getSource(), false, false, false, false, false, false);
        C35875a0 c35875a0 = new C35875a0(c35908zM145715L0, aVar.m145396b(), modality, abstractC35954s, false, false, false, kind, null, interfaceC35854d.getSource());
        c35908zM145715L0.m145728R0(c35875a0, null);
        AbstractC36484j0 abstractC36484j0M148647i = KotlinTypeFactory.m148647i(C36520w0.f136148b.m149062h(), interfaceC35854dM145352a.mo477q(), Collections.singletonList(new C36470e1(interfaceC35854d.mo145407u())), false);
        List<? extends InterfaceC35967y0> list = Collections.EMPTY_LIST;
        c35908zM145715L0.m145734Y0(abstractC36484j0M148647i, list, null, null, list);
        c35875a0.m145508M0(c35908zM145715L0.getReturnType());
        return c35908zM145715L0;
    }

    @NotNull
    /* renamed from: g */
    public static InterfaceC35955s0 m147992g(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m147986a(24);
        }
        InterfaceC35844e.a aVar = InterfaceC35844e.f134204w0;
        C35881d0 c35881d0M145529h1 = C35881d0.m145529h1(interfaceC35854d, aVar.m145396b(), C35803h.f133995f, CallableMemberDescriptor.Kind.SYNTHESIZED, interfaceC35854d.getSource());
        ValueParameterDescriptorImpl valueParameterDescriptorImpl = new ValueParameterDescriptorImpl(c35881d0M145529h1, null, 0, aVar.m145396b(), C36206f.m147335h("value"), DescriptorUtilsKt.m148117j(interfaceC35854d).m145217W(), false, false, false, null, interfaceC35854d.getSource());
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        C35881d0 c35881d0M145534j1 = c35881d0M145529h1.mo145531N0(null, null, list, list, Collections.singletonList(valueParameterDescriptorImpl), interfaceC35854d.mo145407u(), Modality.FINAL, C35925r.f134479e);
        if (c35881d0M145534j1 == null) {
            m147986a(25);
        }
        return c35881d0M145534j1;
    }

    @NotNull
    /* renamed from: h */
    public static InterfaceC35955s0 m147993h(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m147986a(22);
        }
        C35881d0 c35881d0M145529h1 = C35881d0.m145529h1(interfaceC35854d, InterfaceC35844e.f134204w0.m145396b(), C35803h.f133993d, CallableMemberDescriptor.Kind.SYNTHESIZED, interfaceC35854d.getSource());
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        C35881d0 c35881d0M145534j1 = c35881d0M145529h1.mo145531N0(null, null, list, list, list, DescriptorUtilsKt.m148117j(interfaceC35854d).m145227l(Variance.INVARIANT, interfaceC35854d.mo145407u()), Modality.FINAL, C35925r.f134479e);
        if (c35881d0M145534j1 == null) {
            m147986a(23);
        }
        return c35881d0M145534j1;
    }

    @Nullable
    /* renamed from: i */
    public static InterfaceC35926r0 m147994i(@NotNull InterfaceC35834a interfaceC35834a, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35844e interfaceC35844e) {
        if (interfaceC35834a == null) {
            m147986a(30);
        }
        if (interfaceC35844e == null) {
            m147986a(31);
        }
        if (abstractC36466d0 == null) {
            return null;
        }
        return new C35879c0(interfaceC35834a, new C39470d(interfaceC35834a, abstractC36466d0, null), interfaceC35844e);
    }

    @NotNull
    /* renamed from: j */
    public static C35875a0 m147995j(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, boolean z12, boolean z13) {
        if (interfaceC35920o0 == null) {
            m147986a(15);
        }
        if (interfaceC35844e == null) {
            m147986a(16);
        }
        return m147996k(interfaceC35920o0, interfaceC35844e, z11, z12, z13, interfaceC35920o0.getSource());
    }

    @NotNull
    /* renamed from: k */
    public static C35875a0 m147996k(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, boolean z12, boolean z13, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35920o0 == null) {
            m147986a(17);
        }
        if (interfaceC35844e == null) {
            m147986a(18);
        }
        if (interfaceC35957t0 == null) {
            m147986a(19);
        }
        return new C35875a0(interfaceC35920o0, interfaceC35844e, interfaceC35920o0.mo472i(), interfaceC35920o0.getVisibility(), z11, z12, z13, CallableMemberDescriptor.Kind.DECLARATION, null, interfaceC35957t0);
    }

    @NotNull
    /* renamed from: l */
    public static C35882e m147997l(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35854d == null) {
            m147986a(20);
        }
        if (interfaceC35957t0 == null) {
            m147986a(21);
        }
        return new a(interfaceC35854d, interfaceC35957t0, false);
    }

    @NotNull
    /* renamed from: m */
    public static C35877b0 m147998m(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35844e interfaceC35844e2, boolean z11, boolean z12, boolean z13, @NotNull AbstractC35954s abstractC35954s, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35920o0 == null) {
            m147986a(7);
        }
        if (interfaceC35844e == null) {
            m147986a(8);
        }
        if (interfaceC35844e2 == null) {
            m147986a(9);
        }
        if (abstractC35954s == null) {
            m147986a(10);
        }
        if (interfaceC35957t0 == null) {
            m147986a(11);
        }
        C35877b0 c35877b0 = new C35877b0(interfaceC35920o0, interfaceC35844e, interfaceC35920o0.mo472i(), abstractC35954s, z11, z12, z13, CallableMemberDescriptor.Kind.DECLARATION, null, interfaceC35957t0);
        c35877b0.m145513N0(C35877b0.m145510L0(c35877b0, interfaceC35920o0.getType(), interfaceC35844e2));
        return c35877b0;
    }

    @NotNull
    /* renamed from: n */
    public static C35877b0 m147999n(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35844e interfaceC35844e2, boolean z11, boolean z12, boolean z13, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35920o0 == null) {
            m147986a(3);
        }
        if (interfaceC35844e == null) {
            m147986a(4);
        }
        if (interfaceC35844e2 == null) {
            m147986a(5);
        }
        if (interfaceC35957t0 == null) {
            m147986a(6);
        }
        return m147998m(interfaceC35920o0, interfaceC35844e, interfaceC35844e2, z11, z12, z13, interfaceC35920o0.getVisibility(), interfaceC35957t0);
    }

    /* renamed from: o */
    public static boolean m148000o(@NotNull InterfaceC35962w interfaceC35962w) {
        if (interfaceC35962w == null) {
            m147986a(29);
        }
        return interfaceC35962w.mo145351h() == CallableMemberDescriptor.Kind.SYNTHESIZED && C36302d.m148069A(interfaceC35962w.mo468b());
    }

    /* renamed from: p */
    public static boolean m148001p(@NotNull InterfaceC35962w interfaceC35962w) {
        if (interfaceC35962w == null) {
            m147986a(28);
        }
        return interfaceC35962w.getName().equals(C35803h.f133995f) && m148000o(interfaceC35962w);
    }

    /* renamed from: q */
    public static boolean m148002q(@NotNull InterfaceC35962w interfaceC35962w) {
        if (interfaceC35962w == null) {
            m147986a(27);
        }
        return interfaceC35962w.getName().equals(C35803h.f133993d) && m148000o(interfaceC35962w);
    }
}
