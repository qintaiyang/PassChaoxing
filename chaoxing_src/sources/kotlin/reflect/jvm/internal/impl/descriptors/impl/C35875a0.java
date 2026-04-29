package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35875a0 extends AbstractC35907y implements InterfaceC35922p0 {

    /* renamed from: n */
    public AbstractC36466d0 f134276n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35922p0 f134277o;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35922p0> mo145349e() {
        Collection<InterfaceC35918n0> collectionM145708H0 = super.m145708H0(true);
        if (collectionM145708H0 == null) {
            m145505p(6);
        }
        return collectionM145708H0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35875a0(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, boolean z11, boolean z12, boolean z13, @NotNull CallableMemberDescriptor.Kind kind, @Nullable InterfaceC35922p0 interfaceC35922p0, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(modality, abstractC35954s, interfaceC35920o0, interfaceC35844e, C36206f.m147337k("<get-" + interfaceC35920o0.getName() + ">"), z11, z12, z13, kind, interfaceC35957t0);
        if (interfaceC35920o0 == null) {
            m145505p(0);
        }
        if (interfaceC35844e == null) {
            m145505p(1);
        }
        if (modality == null) {
            m145505p(2);
        }
        if (abstractC35954s == null) {
            m145505p(3);
        }
        if (kind == null) {
            m145505p(4);
        }
        if (interfaceC35957t0 == null) {
            m145505p(5);
        }
        this.f134277o = interfaceC35922p0 != null ? interfaceC35922p0 : this;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145505p(int i11) {
        String str = (i11 == 6 || i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 6 || i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i11 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i11 != 6 && i11 != 7 && i11 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 6 && i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35907y, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35922p0 mo145348a() {
        InterfaceC35922p0 interfaceC35922p0 = this.f134277o;
        if (interfaceC35922p0 == null) {
            m145505p(8);
        }
        return interfaceC35922p0;
    }

    /* renamed from: M0 */
    public void m145508M0(AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            abstractC36466d0 = mo145713i0().getType();
        }
        this.f134276n = abstractC36466d0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: g */
    public List<InterfaceC35850b1> mo145382g() {
        List<InterfaceC35850b1> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145505p(7);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    public AbstractC36466d0 getReturnType() {
        return this.f134276n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145578j(this, d11);
    }
}
