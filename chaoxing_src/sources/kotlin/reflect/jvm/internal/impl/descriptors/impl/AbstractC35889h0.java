package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35889h0 extends AbstractC35892j implements InterfaceC35856d1 {

    /* renamed from: f */
    public static final /* synthetic */ boolean f134317f = false;

    /* renamed from: e */
    public AbstractC36466d0 f134318e;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: P */
    public <V> V mo145380P(InterfaceC35834a.a<V> aVar) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: d0 */
    public InterfaceC35926r0 mo145381d0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: g0 */
    public InterfaceC35926r0 mo145383g0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    public boolean isConst() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35889h0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35911k, interfaceC35844e, c36206f, interfaceC35957t0);
        if (interfaceC35911k == null) {
            m145563p(0);
        }
        if (interfaceC35844e == null) {
            m145563p(1);
        }
        if (c36206f == null) {
            m145563p(2);
        }
        if (interfaceC35957t0 == null) {
            m145563p(3);
        }
        this.f134318e = abstractC36466d0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: B0 */
    public List<InterfaceC35926r0> mo145379B0() {
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145563p(9);
        }
        return list;
    }

    /* renamed from: G0 */
    public void m145564G0(AbstractC36466d0 abstractC36466d0) {
        this.f134318e = abstractC36466d0;
    }

    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35834a> mo145349e() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m145563p(7);
        }
        return set;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: g */
    public List<InterfaceC35850b1> mo145382g() {
        List<InterfaceC35850b1> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145563p(6);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35836a1
    @NotNull
    public AbstractC36466d0 getType() {
        AbstractC36466d0 abstractC36466d0 = this.f134318e;
        if (abstractC36466d0 == null) {
            m145563p(4);
        }
        return abstractC36466d0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    public List<InterfaceC35967y0> getTypeParameters() {
        List<InterfaceC35967y0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145563p(8);
        }
        return list;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145563p(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35856d1 mo145348a() {
        InterfaceC35856d1 interfaceC35856d1 = (InterfaceC35856d1) super.mo145348a();
        if (interfaceC35856d1 == null) {
            m145563p(5);
        }
        return interfaceC35856d1;
    }

    /* renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC35913l mo145415c(TypeSubstitutor typeSubstitutor) {
        return mo145415c(typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @NotNull
    public AbstractC36466d0 getReturnType() {
        AbstractC36466d0 type = getType();
        if (type == null) {
            m145563p(10);
        }
        return type;
    }
}
