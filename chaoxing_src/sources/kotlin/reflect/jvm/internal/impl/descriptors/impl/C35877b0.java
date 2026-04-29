package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.rongkecloud.chat.p437db.table.ChatRequests;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35877b0 extends AbstractC35907y implements InterfaceC35924q0 {

    /* renamed from: p */
    public static final /* synthetic */ boolean f134278p = false;

    /* renamed from: n */
    public InterfaceC35850b1 f134279n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35924q0 f134280o;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35924q0> mo145349e() {
        Collection<InterfaceC35918n0> collectionM145708H0 = super.m145708H0(false);
        if (collectionM145708H0 == null) {
            m145511p(10);
        }
        return collectionM145708H0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35877b0(@NotNull InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, boolean z11, boolean z12, boolean z13, @NotNull CallableMemberDescriptor.Kind kind, @Nullable InterfaceC35924q0 interfaceC35924q0, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(modality, abstractC35954s, interfaceC35920o0, interfaceC35844e, C36206f.m147337k("<set-" + interfaceC35920o0.getName() + ">"), z11, z12, z13, kind, interfaceC35957t0);
        if (interfaceC35920o0 == null) {
            m145511p(0);
        }
        if (interfaceC35844e == null) {
            m145511p(1);
        }
        if (modality == null) {
            m145511p(2);
        }
        if (abstractC35954s == null) {
            m145511p(3);
        }
        if (kind == null) {
            m145511p(4);
        }
        if (interfaceC35957t0 == null) {
            m145511p(5);
        }
        this.f134280o = interfaceC35924q0 != null ? interfaceC35924q0 : this;
    }

    /* renamed from: L0 */
    public static ValueParameterDescriptorImpl m145510L0(@NotNull InterfaceC35924q0 interfaceC35924q0, @NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35844e interfaceC35844e) {
        if (interfaceC35924q0 == null) {
            m145511p(7);
        }
        if (abstractC36466d0 == null) {
            m145511p(8);
        }
        if (interfaceC35844e == null) {
            m145511p(9);
        }
        return new ValueParameterDescriptorImpl(interfaceC35924q0, null, 0, interfaceC35844e, C36208h.f135320o, abstractC36466d0, false, false, false, null, InterfaceC35957t0.f134543a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35907y, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: M0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35924q0 mo145348a() {
        InterfaceC35924q0 interfaceC35924q0 = this.f134280o;
        if (interfaceC35924q0 == null) {
            m145511p(13);
        }
        return interfaceC35924q0;
    }

    /* renamed from: N0 */
    public void m145513N0(@NotNull InterfaceC35850b1 interfaceC35850b1) {
        if (interfaceC35850b1 == null) {
            m145511p(6);
        }
        this.f134279n = interfaceC35850b1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: g */
    public List<InterfaceC35850b1> mo145382g() {
        InterfaceC35850b1 interfaceC35850b1 = this.f134279n;
        if (interfaceC35850b1 == null) {
            throw new IllegalStateException();
        }
        List<InterfaceC35850b1> listSingletonList = Collections.singletonList(interfaceC35850b1);
        if (listSingletonList == null) {
            m145511p(11);
        }
        return listSingletonList;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145511p(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 9:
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
                objArr[0] = ChatRequests.PARAMETER;
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i11) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i11) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145573d(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @NotNull
    public AbstractC36466d0 getReturnType() {
        AbstractC36484j0 abstractC36484j0M145220Z = DescriptorUtilsKt.m148117j(this).m145220Z();
        if (abstractC36484j0M145220Z == null) {
            m145511p(12);
        }
        return abstractC36484j0M145220Z;
    }
}
