package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C35881d0 extends AbstractC35897o implements InterfaceC35955s0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35881d0(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35955s0 interfaceC35955s0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35911k, interfaceC35955s0, interfaceC35844e, c36206f, kind, interfaceC35957t0);
        if (interfaceC35911k == null) {
            m145530p(0);
        }
        if (interfaceC35844e == null) {
            m145530p(1);
        }
        if (c36206f == null) {
            m145530p(2);
        }
        if (kind == null) {
            m145530p(3);
        }
        if (interfaceC35957t0 == null) {
            m145530p(4);
        }
    }

    @NotNull
    /* renamed from: h1 */
    public static C35881d0 m145529h1(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m145530p(5);
        }
        if (interfaceC35844e == null) {
            m145530p(6);
        }
        if (c36206f == null) {
            m145530p(7);
        }
        if (kind == null) {
            m145530p(8);
        }
        if (interfaceC35957t0 == null) {
            m145530p(9);
        }
        return new C35881d0(interfaceC35911k, null, interfaceC35844e, c36206f, kind, interfaceC35957t0);
    }

    /* renamed from: p */
    private static /* synthetic */ void m145530p(int i11) {
        String str = (i11 == 13 || i11 == 18 || i11 == 23 || i11 == 24 || i11 == 29 || i11 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 13 || i11 == 18 || i11 == 23 || i11 == 24 || i11 == 29 || i11 == 30) ? 2 : 3];
        switch (i11) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i11 == 13 || i11 == 18 || i11 == 23) {
            objArr[1] = "initialize";
        } else if (i11 == 24) {
            objArr[1] = "getOriginal";
        } else if (i11 == 29) {
            objArr[1] = "copy";
        } else if (i11 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 13 && i11 != 18 && i11 != 23 && i11 != 24 && i11 != 29 && i11 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: H0 */
    public AbstractC35897o mo494H0(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m145530p(25);
        }
        if (kind == null) {
            m145530p(26);
        }
        if (interfaceC35844e == null) {
            m145530p(27);
        }
        if (interfaceC35957t0 == null) {
            m145530p(28);
        }
        InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) interfaceC35962w;
        if (c36206f == null) {
            c36206f = getName();
        }
        return new C35881d0(interfaceC35911k, interfaceC35955s0, interfaceC35844e, c36206f, kind, interfaceC35957t0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: j1, reason: merged with bridge method [inline-methods] */
    public C35881d0 mo145531N0(@Nullable InterfaceC35926r0 interfaceC35926r0, @Nullable InterfaceC35926r0 interfaceC35926r02, @NotNull List<InterfaceC35926r0> list, @NotNull List<? extends InterfaceC35967y0> list2, @NotNull List<InterfaceC35850b1> list3, @Nullable AbstractC36466d0 abstractC36466d0, @Nullable Modality modality, @NotNull AbstractC35954s abstractC35954s) {
        if (list == null) {
            m145530p(14);
        }
        if (list2 == null) {
            m145530p(15);
        }
        if (list3 == null) {
            m145530p(16);
        }
        if (abstractC35954s == null) {
            m145530p(17);
        }
        C35881d0 c35881d0Mo145535k1 = mo145535k1(interfaceC35926r0, interfaceC35926r02, list, list2, list3, abstractC36466d0, modality, abstractC35954s, null);
        if (c35881d0Mo145535k1 == null) {
            m145530p(18);
        }
        return c35881d0Mo145535k1;
    }

    @NotNull
    /* renamed from: k1 */
    public C35881d0 mo145535k1(@Nullable InterfaceC35926r0 interfaceC35926r0, @Nullable InterfaceC35926r0 interfaceC35926r02, @NotNull List<InterfaceC35926r0> list, @NotNull List<? extends InterfaceC35967y0> list2, @NotNull List<InterfaceC35850b1> list3, @Nullable AbstractC36466d0 abstractC36466d0, @Nullable Modality modality, @NotNull AbstractC35954s abstractC35954s, @Nullable Map<? extends InterfaceC35834a.a<?>, ?> map) {
        if (list == null) {
            m145530p(19);
        }
        if (list2 == null) {
            m145530p(20);
        }
        if (list3 == null) {
            m145530p(21);
        }
        if (abstractC35954s == null) {
            m145530p(22);
        }
        super.mo145531N0(interfaceC35926r0, interfaceC35926r02, list, list2, list3, abstractC36466d0, modality, abstractC35954s);
        if (map != null && !map.isEmpty()) {
            this.f134348D = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35955s0 mo145350f0(InterfaceC35911k interfaceC35911k, Modality modality, AbstractC35954s abstractC35954s, CallableMemberDescriptor.Kind kind, boolean z11) {
        InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) super.mo145350f0(interfaceC35911k, modality, abstractC35954s, kind, z11);
        if (interfaceC35955s0 == null) {
            m145530p(29);
        }
        return interfaceC35955s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35955s0 mo145348a() {
        InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) super.mo145348a();
        if (interfaceC35955s0 == null) {
            m145530p(24);
        }
        return interfaceC35955s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0
    @NotNull
    /* renamed from: o */
    public InterfaceC35962w.a<? extends InterfaceC35955s0> mo145536o() {
        InterfaceC35962w.a aVarMo145536o = super.mo145536o();
        if (aVarMo145536o == null) {
            m145530p(30);
        }
        return aVarMo145536o;
    }
}
