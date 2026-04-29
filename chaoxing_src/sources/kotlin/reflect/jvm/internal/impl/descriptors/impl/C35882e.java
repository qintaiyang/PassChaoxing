package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35882e extends AbstractC35897o implements InterfaceC35851c {

    /* renamed from: F */
    public static final /* synthetic */ boolean f134298F = false;

    /* renamed from: E */
    public final boolean f134299E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35882e(@NotNull InterfaceC35854d interfaceC35854d, @Nullable InterfaceC35909j interfaceC35909j, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35854d, interfaceC35909j, interfaceC35844e, C36208h.f135315j, kind, interfaceC35957t0);
        if (interfaceC35854d == null) {
            m145538p(0);
        }
        if (interfaceC35844e == null) {
            m145538p(1);
        }
        if (kind == null) {
            m145538p(2);
        }
        if (interfaceC35957t0 == null) {
            m145538p(3);
        }
        this.f134299E = z11;
    }

    @NotNull
    /* renamed from: j1 */
    public static C35882e m145537j1(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35854d == null) {
            m145538p(4);
        }
        if (interfaceC35844e == null) {
            m145538p(5);
        }
        if (interfaceC35957t0 == null) {
            m145538p(6);
        }
        return new C35882e(interfaceC35854d, null, interfaceC35844e, z11, CallableMemberDescriptor.Kind.DECLARATION, interfaceC35957t0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ void m145538p(int i11) {
        String str;
        int i12;
        if (i11 != 21 && i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 21 && i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i11 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 21 && i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo145347T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m145538p(22);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35962w> mo145349e() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m145538p(21);
        }
        return set;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: k1, reason: merged with bridge method [inline-methods] */
    public C35882e mo494H0(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m145538p(23);
        }
        if (kind == null) {
            m145538p(24);
        }
        if (interfaceC35844e == null) {
            m145538p(25);
        }
        if (interfaceC35957t0 == null) {
            m145538p(26);
        }
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind == kind2 || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            return new C35882e((InterfaceC35854d) interfaceC35911k, this, interfaceC35844e, this.f134299E, kind2, interfaceC35957t0);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC35911k + "\nkind: " + kind);
    }

    /* renamed from: m1 */
    public C35882e m145544m1(@NotNull List<InterfaceC35850b1> list, @NotNull AbstractC35954s abstractC35954s) {
        if (list == null) {
            m145538p(13);
        }
        if (abstractC35954s == null) {
            m145538p(14);
        }
        m145545n1(list, abstractC35954s, mo468b().mo482v());
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    /* renamed from: n0 */
    public boolean mo145488n0() {
        return this.f134299E;
    }

    /* renamed from: n1 */
    public C35882e m145545n1(@NotNull List<InterfaceC35850b1> list, @NotNull AbstractC35954s abstractC35954s, @NotNull List<InterfaceC35967y0> list2) {
        if (list == null) {
            m145538p(10);
        }
        if (abstractC35954s == null) {
            m145538p(11);
        }
        if (list2 == null) {
            m145538p(12);
        }
        super.mo145531N0(null, m145540h1(), m145539g1(), list2, list, null, Modality.FINAL, abstractC35954s);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @NotNull
    /* renamed from: L */
    public InterfaceC35854d mo145480L() {
        InterfaceC35854d interfaceC35854dMo468b = mo468b();
        if (interfaceC35854dMo468b == null) {
            m145538p(18);
        }
        return interfaceC35854dMo468b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145001f(this, d11);
    }

    @NotNull
    /* renamed from: g1 */
    public final List<InterfaceC35926r0> m145539g1() {
        InterfaceC35854d interfaceC35854dMo468b = mo468b();
        if (!interfaceC35854dMo468b.mo145419k0().isEmpty()) {
            List<InterfaceC35926r0> listMo145419k0 = interfaceC35854dMo468b.mo145419k0();
            if (listMo145419k0 == null) {
                m145538p(15);
            }
            return listMo145419k0;
        }
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145538p(16);
        }
        return list;
    }

    @Nullable
    /* renamed from: h1 */
    public InterfaceC35926r0 m145540h1() {
        InterfaceC35854d interfaceC35854dMo468b = mo468b();
        if (interfaceC35854dMo468b.mo474k()) {
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35854dMo468b.mo468b();
            if (interfaceC35911kMo468b instanceof InterfaceC35854d) {
                return ((InterfaceC35854d) interfaceC35911kMo468b).mo145418W();
            }
            return null;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35851c mo145350f0(InterfaceC35911k interfaceC35911k, Modality modality, AbstractC35954s abstractC35954s, CallableMemberDescriptor.Kind kind, boolean z11) {
        InterfaceC35851c interfaceC35851c = (InterfaceC35851c) super.mo145350f0(interfaceC35911k, modality, abstractC35954s, kind, z11);
        if (interfaceC35851c == null) {
            m145538p(27);
        }
        return interfaceC35851c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: l1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35854d mo468b() {
        InterfaceC35854d interfaceC35854d = (InterfaceC35854d) super.mo468b();
        if (interfaceC35854d == null) {
            m145538p(17);
        }
        return interfaceC35854d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @Nullable
    /* renamed from: c */
    public InterfaceC35851c mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145538p(20);
        }
        return (InterfaceC35851c) super.mo145415c(typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: a */
    public InterfaceC35851c mo145348a() {
        InterfaceC35851c interfaceC35851c = (InterfaceC35851c) super.mo145348a();
        if (interfaceC35851c == null) {
            m145538p(19);
        }
        return interfaceC35851c;
    }
}
