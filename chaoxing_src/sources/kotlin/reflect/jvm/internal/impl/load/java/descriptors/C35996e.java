package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35866h;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35875a0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35877b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36085l;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35996e extends C35908z implements InterfaceC35992a {

    /* renamed from: E */
    public final boolean f134643E;

    /* renamed from: F */
    @Nullable
    public final Pair<InterfaceC35834a.a<?>, ?> f134644F;

    /* renamed from: G */
    public AbstractC36466d0 f134645G;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35996e(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, boolean z11, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0, @Nullable InterfaceC35920o0 interfaceC35920o0, @NotNull CallableMemberDescriptor.Kind kind, boolean z12, @Nullable Pair<InterfaceC35834a.a<?>, ?> pair) {
        super(interfaceC35911k, interfaceC35920o0, interfaceC35844e, modality, abstractC35954s, z11, c36206f, kind, interfaceC35957t0, false, false, false, false, false, false);
        if (interfaceC35911k == null) {
            m146008p(0);
        }
        if (interfaceC35844e == null) {
            m146008p(1);
        }
        if (modality == null) {
            m146008p(2);
        }
        if (abstractC35954s == null) {
            m146008p(3);
        }
        if (c36206f == null) {
            m146008p(4);
        }
        if (interfaceC35957t0 == null) {
            m146008p(5);
        }
        if (kind == null) {
            m146008p(6);
        }
        this.f134645G = null;
        this.f134643E = z12;
        this.f134644F = pair;
    }

    @NotNull
    /* renamed from: c1 */
    public static C35996e m146007c1(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, boolean z11, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z12) {
        if (interfaceC35911k == null) {
            m146008p(7);
        }
        if (interfaceC35844e == null) {
            m146008p(8);
        }
        if (modality == null) {
            m146008p(9);
        }
        if (abstractC35954s == null) {
            m146008p(10);
        }
        if (c36206f == null) {
            m146008p(11);
        }
        if (interfaceC35957t0 == null) {
            m146008p(12);
        }
        return new C35996e(interfaceC35911k, interfaceC35844e, modality, abstractC35954s, z11, c36206f, interfaceC35957t0, null, CallableMemberDescriptor.Kind.DECLARATION, z12, null);
    }

    /* renamed from: p */
    private static /* synthetic */ void m146008p(int i11) {
        String str = i11 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 21 ? 3 : 2];
        switch (i11) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i11 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z
    @NotNull
    /* renamed from: M0 */
    public C35908z mo145723M0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, @Nullable InterfaceC35920o0 interfaceC35920o0, @NotNull CallableMemberDescriptor.Kind kind, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m146008p(13);
        }
        if (modality == null) {
            m146008p(14);
        }
        if (abstractC35954s == null) {
            m146008p(15);
        }
        if (kind == null) {
            m146008p(16);
        }
        if (c36206f == null) {
            m146008p(17);
        }
        if (interfaceC35957t0 == null) {
            m146008p(18);
        }
        return new C35996e(interfaceC35911k, getAnnotations(), modality, abstractC35954s, mo145430E(), c36206f, interfaceC35957t0, interfaceC35920o0, kind, this.f134643E, this.f134644F);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: P */
    public <V> V mo145380P(InterfaceC35834a.a<V> aVar) {
        Pair<InterfaceC35834a.a<?>, ?> pair = this.f134644F;
        if (pair == null || !pair.getFirst().equals(aVar)) {
            return null;
        }
        return (V) this.f134644F.getSecond();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z
    /* renamed from: W0 */
    public void mo145732W0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m146008p(22);
        }
        this.f134645G = abstractC36466d0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35992a
    @NotNull
    /* renamed from: l0 */
    public InterfaceC35992a mo145998l0(@Nullable AbstractC36466d0 abstractC36466d0, @NotNull List<AbstractC36466d0> list, @NotNull AbstractC36466d0 abstractC36466d02, @Nullable Pair<InterfaceC35834a.a<?>, ?> pair) {
        C35875a0 c35875a0;
        C35877b0 c35877b0;
        if (list == null) {
            m146008p(19);
        }
        if (abstractC36466d02 == null) {
            m146008p(20);
        }
        InterfaceC35920o0 interfaceC35920o0Mo145348a = mo145348a() == this ? null : mo145348a();
        C35996e c35996e = new C35996e(mo468b(), getAnnotations(), mo472i(), getVisibility(), mo145430E(), getName(), getSource(), interfaceC35920o0Mo145348a, mo145351h(), this.f134643E, pair);
        C35875a0 getter = getGetter();
        if (getter != null) {
            C35875a0 c35875a02 = new C35875a0(c35996e, getter.getAnnotations(), getter.mo472i(), getter.getVisibility(), getter.mo145712Z(), getter.isExternal(), getter.isInline(), mo145351h(), interfaceC35920o0Mo145348a == null ? null : interfaceC35920o0Mo145348a.getGetter(), getter.getSource());
            c35875a02.m145710J0(getter.mo145632y0());
            c35875a02.m145508M0(abstractC36466d02);
            c35875a0 = c35875a02;
        } else {
            c35875a0 = null;
        }
        InterfaceC35924q0 setter = getSetter();
        if (setter != null) {
            c35877b0 = new C35877b0(c35996e, setter.getAnnotations(), setter.mo472i(), setter.getVisibility(), setter.mo145712Z(), setter.isExternal(), setter.isInline(), mo145351h(), interfaceC35920o0Mo145348a == null ? null : interfaceC35920o0Mo145348a.getSetter(), setter.getSource());
            c35877b0.m145710J0(c35877b0.mo145632y0());
            c35877b0.m145513N0(setter.mo145382g().get(0));
        } else {
            c35877b0 = null;
        }
        c35996e.m145729S0(c35875a0, c35877b0, mo145727Q(), mo145721F());
        c35996e.m145733X0(m145730T0());
        InterfaceC39199a<InterfaceC36410i<AbstractC36283g<?>>> interfaceC39199a = this.f134323i;
        if (interfaceC39199a != null) {
            c35996e.m145568H0(this.f134322h, interfaceC39199a);
        }
        c35996e.mo145347T(mo145349e());
        c35996e.m145734Y0(abstractC36466d02, getTypeParameters(), mo145381d0(), abstractC36466d0 != null ? C36270c.m147994i(this, abstractC36466d0, InterfaceC35844e.f134204w0.m145396b()) : null, C35381h0.m142535J());
        return c35996e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    public boolean isConst() {
        AbstractC36466d0 type = getType();
        if (this.f134643E && C35866h.m145438a(type)) {
            if (!C36085l.m146436i(type) || AbstractC35802g.m145193v0(type)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
