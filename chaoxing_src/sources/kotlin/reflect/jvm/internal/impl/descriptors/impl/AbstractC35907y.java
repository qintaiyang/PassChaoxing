package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35907y extends AbstractC35892j implements InterfaceC35918n0 {

    /* renamed from: m */
    public static final /* synthetic */ boolean f134429m = false;

    /* renamed from: e */
    public boolean f134430e;

    /* renamed from: f */
    public final boolean f134431f;

    /* renamed from: g */
    public final Modality f134432g;

    /* renamed from: h */
    public final InterfaceC35920o0 f134433h;

    /* renamed from: i */
    public final boolean f134434i;

    /* renamed from: j */
    public final CallableMemberDescriptor.Kind f134435j;

    /* renamed from: k */
    public AbstractC35954s f134436k;

    /* renamed from: l */
    @Nullable
    public InterfaceC35962w f134437l;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: A */
    public boolean mo493A() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: E0 */
    public boolean mo145611E0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC35918n0 mo145348a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: P */
    public <V> V mo145380P(InterfaceC35834a.a<V> aVar) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: U */
    public boolean mo145620U() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @NotNull
    /* renamed from: c */
    public InterfaceC35962w mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145706p(7);
        }
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isInfix() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isOperator() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isSuspend() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35907y(@NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, @NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, boolean z11, boolean z12, boolean z13, CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35920o0.mo468b(), interfaceC35844e, c36206f, interfaceC35957t0);
        if (modality == null) {
            m145706p(0);
        }
        if (abstractC35954s == null) {
            m145706p(1);
        }
        if (interfaceC35920o0 == null) {
            m145706p(2);
        }
        if (interfaceC35844e == null) {
            m145706p(3);
        }
        if (c36206f == null) {
            m145706p(4);
        }
        if (interfaceC35957t0 == null) {
            m145706p(5);
        }
        this.f134437l = null;
        this.f134432g = modality;
        this.f134436k = abstractC35954s;
        this.f134433h = interfaceC35920o0;
        this.f134430e = z11;
        this.f134431f = z12;
        this.f134434i = z13;
        this.f134435j = kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35918n0 mo145350f0(InterfaceC35911k interfaceC35911k, Modality modality, AbstractC35954s abstractC35954s, CallableMemberDescriptor.Kind kind, boolean z11) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @NotNull
    /* renamed from: H0 */
    public Collection<InterfaceC35918n0> m145708H0(boolean z11) {
        ArrayList arrayList = new ArrayList(0);
        for (InterfaceC35920o0 interfaceC35920o0 : mo145713i0().mo145349e()) {
            InterfaceC35913l getter = z11 ? interfaceC35920o0.getGetter() : interfaceC35920o0.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    /* renamed from: I0 */
    public void m145709I0(boolean z11) {
        this.f134430e = z11;
    }

    /* renamed from: J0 */
    public void m145710J0(@Nullable InterfaceC35962w interfaceC35962w) {
        this.f134437l = interfaceC35962w;
    }

    /* renamed from: K0 */
    public void m145711K0(AbstractC35954s abstractC35954s) {
        this.f134436k = abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo145347T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m145706p(16);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0
    /* renamed from: Z */
    public boolean mo145712Z() {
        return this.f134430e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    public List<InterfaceC35967y0> getTypeParameters() {
        List<InterfaceC35967y0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145706p(9);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s abstractC35954s = this.f134436k;
        if (abstractC35954s == null) {
            m145706p(11);
        }
        return abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: h */
    public CallableMemberDescriptor.Kind mo145351h() {
        CallableMemberDescriptor.Kind kind = this.f134435j;
        if (kind == null) {
            m145706p(6);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        Modality modality = this.f134432g;
        if (modality == null) {
            m145706p(10);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC35920o0 mo145713i0() {
        InterfaceC35920o0 interfaceC35920o0 = this.f134433h;
        if (interfaceC35920o0 == null) {
            m145706p(13);
        }
        return interfaceC35920o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        return this.f134431f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isInline() {
        return this.f134434i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0
    @NotNull
    /* renamed from: o */
    public InterfaceC35962w.a<? extends InterfaceC35962w> mo145536o() {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    @Nullable
    /* renamed from: y0 */
    public InterfaceC35962w mo145632y0() {
        return this.f134437l;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145706p(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i12 = 2;
                break;
            case 7:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i11) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: B0 */
    public List<InterfaceC35926r0> mo145379B0() {
        List<InterfaceC35926r0> listMo145379B0 = mo145713i0().mo145379B0();
        if (listMo145379B0 == null) {
            m145706p(14);
        }
        return listMo145379B0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: d0 */
    public InterfaceC35926r0 mo145381d0() {
        return mo145713i0().mo145381d0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: g0 */
    public InterfaceC35926r0 mo145383g0() {
        return mo145713i0().mo145383g0();
    }
}
