package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35914l0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r60.C39477k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35878c extends AbstractC35890i implements InterfaceC35926r0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35878c(@NotNull InterfaceC35844e interfaceC35844e) {
        super(interfaceC35844e, C36208h.f135314i);
        if (interfaceC35844e == null) {
            m145514p(0);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: P */
    public <V> V mo145380P(InterfaceC35834a.a<V> aVar) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: d0 */
    public InterfaceC35926r0 mo145381d0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: g0 */
    public InterfaceC35926r0 mo145383g0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35878c(@NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f) {
        super(interfaceC35844e, c36206f);
        if (interfaceC35844e == null) {
            m145514p(1);
        }
        if (c36206f == null) {
            m145514p(2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: B0 */
    public List<InterfaceC35926r0> mo145379B0() {
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145514p(4);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @Nullable
    /* renamed from: c */
    public InterfaceC35926r0 mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145514p(3);
        }
        if (!typeSubstitutor.m148707k()) {
            AbstractC36466d0 abstractC36466d0M148710p = mo468b() instanceof InterfaceC35854d ? typeSubstitutor.m148710p(getType(), Variance.OUT_VARIANCE) : typeSubstitutor.m148710p(getType(), Variance.INVARIANT);
            if (abstractC36466d0M148710p == null) {
                return null;
            }
            if (abstractC36466d0M148710p != getType()) {
                return new C35879c0(mo468b(), new C39477k(abstractC36466d0M148710p), getAnnotations());
            }
        }
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35834a> mo145349e() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m145514p(8);
        }
        return set;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: g */
    public List<InterfaceC35850b1> mo145382g() {
        List<InterfaceC35850b1> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145514p(7);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 interfaceC35957t0 = InterfaceC35957t0.f134543a;
        if (interfaceC35957t0 == null) {
            m145514p(11);
        }
        return interfaceC35957t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    public List<InterfaceC35967y0> getTypeParameters() {
        List<InterfaceC35967y0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145514p(5);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s abstractC35954s = C35925r.f134480f;
        if (abstractC35954s == null) {
            m145514p(9);
        }
        return abstractC35954s;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145514p(int i11) {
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
            case 11:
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
            case 11:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i11) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145575g(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @Nullable
    public AbstractC36466d0 getReturnType() {
        return getType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35836a1
    @NotNull
    public AbstractC36466d0 getType() {
        AbstractC36466d0 type = getValue().getType();
        if (type == null) {
            m145514p(6);
        }
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35914l0 mo145348a() {
        return this;
    }
}
