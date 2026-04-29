package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DescriptorEquivalenceForOverrides {

    /* renamed from: a */
    @NotNull
    public static final DescriptorEquivalenceForOverrides f135609a = new DescriptorEquivalenceForOverrides();

    /* renamed from: c */
    public static /* synthetic */ boolean m147921c(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2, boolean z11, boolean z12, boolean z13, AbstractC36448f abstractC36448f, int i11, Object obj) {
        return descriptorEquivalenceForOverrides.m147925b(interfaceC35834a, interfaceC35834a2, z11, (i11 & 8) != 0 ? true : z12, (i11 & 16) != 0 ? false : z13, abstractC36448f);
    }

    /* renamed from: d */
    public static final boolean m147922d(boolean z11, final InterfaceC35834a a11, final InterfaceC35834a b11, InterfaceC36526z0 c12, InterfaceC36526z0 c22) {
        C35645f0.m144276p(a11, "$a");
        C35645f0.m144276p(b11, "$b");
        C35645f0.m144276p(c12, "c1");
        C35645f0.m144276p(c22, "c2");
        if (C35645f0.m144267g(c12, c22)) {
            return true;
        }
        InterfaceC35860f interfaceC35860fMo486c = c12.mo486c();
        InterfaceC35860f interfaceC35860fMo486c2 = c22.mo486c();
        if ((interfaceC35860fMo486c instanceof InterfaceC35967y0) && (interfaceC35860fMo486c2 instanceof InterfaceC35967y0)) {
            return f135609a.m147929i((InterfaceC35967y0) interfaceC35860fMo486c, (InterfaceC35967y0) interfaceC35860fMo486c2, z11, new InterfaceC39214p<InterfaceC35911k, InterfaceC35911k, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$overridingUtil$1$1
                @Override // q50.InterfaceC39214p
                @NotNull
                public final Boolean invoke(@Nullable InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35911k interfaceC35911k2) {
                    return Boolean.valueOf(C35645f0.m144267g(interfaceC35911k, a11) && C35645f0.m144267g(interfaceC35911k2, b11));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return false;
    }

    /* renamed from: g */
    public static /* synthetic */ boolean m147923g(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, InterfaceC35911k interfaceC35911k, InterfaceC35911k interfaceC35911k2, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        return descriptorEquivalenceForOverrides.m147927f(interfaceC35911k, interfaceC35911k2, z11, z12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static /* synthetic */ boolean m147924j(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, InterfaceC35967y0 interfaceC35967y0, InterfaceC35967y0 interfaceC35967y02, boolean z11, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            interfaceC39214p = new InterfaceC39214p<InterfaceC35911k, InterfaceC35911k, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$areTypeParametersEquivalent$1
                @Override // q50.InterfaceC39214p
                @NotNull
                public final Boolean invoke(@Nullable InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35911k interfaceC35911k2) {
                    return Boolean.FALSE;
                }
            };
        }
        return descriptorEquivalenceForOverrides.m147929i(interfaceC35967y0, interfaceC35967y02, z11, interfaceC39214p);
    }

    /* renamed from: b */
    public final boolean m147925b(@NotNull InterfaceC35834a a11, @NotNull InterfaceC35834a b11, boolean z11, boolean z12, boolean z13, @NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (C35645f0.m144267g(a11, b11)) {
            return true;
        }
        if (!C35645f0.m144267g(a11.getName(), b11.getName())) {
            return false;
        }
        if (z12 && (a11 instanceof InterfaceC35835a0) && (b11 instanceof InterfaceC35835a0) && ((InterfaceC35835a0) a11).mo479r0() != ((InterfaceC35835a0) b11).mo479r0()) {
            return false;
        }
        if ((C35645f0.m144267g(a11.mo468b(), b11.mo468b()) && (!z11 || !C35645f0.m144267g(m147931l(a11), m147931l(b11)))) || C36302d.m148073E(a11) || C36302d.m148073E(b11) || !m147930k(a11, b11, new InterfaceC39214p<InterfaceC35911k, InterfaceC35911k, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$1
            @Override // q50.InterfaceC39214p
            @NotNull
            public final Boolean invoke(@Nullable InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35911k interfaceC35911k2) {
                return Boolean.FALSE;
            }
        }, z11)) {
            return false;
        }
        OverridingUtil overridingUtilM147949i = OverridingUtil.m147949i(kotlinTypeRefiner, new C36269b(z11, a11, b11));
        C35645f0.m144275o(overridingUtilM147949i, "create(kotlinTypeRefiner…= a && y == b }\n        }");
        OverridingUtil.OverrideCompatibilityInfo.Result resultM147974c = overridingUtilM147949i.m147965E(a11, b11, null, !z13).m147974c();
        OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
        return resultM147974c == result && overridingUtilM147949i.m147965E(b11, a11, null, z13 ^ true).m147974c() == result;
    }

    /* renamed from: f */
    public final boolean m147927f(@Nullable InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35911k interfaceC35911k2, boolean z11, boolean z12) {
        return ((interfaceC35911k instanceof InterfaceC35854d) && (interfaceC35911k2 instanceof InterfaceC35854d)) ? m147926e((InterfaceC35854d) interfaceC35911k, (InterfaceC35854d) interfaceC35911k2) : ((interfaceC35911k instanceof InterfaceC35967y0) && (interfaceC35911k2 instanceof InterfaceC35967y0)) ? m147924j(this, (InterfaceC35967y0) interfaceC35911k, (InterfaceC35967y0) interfaceC35911k2, z11, null, 8, null) : ((interfaceC35911k instanceof InterfaceC35834a) && (interfaceC35911k2 instanceof InterfaceC35834a)) ? m147921c(this, (InterfaceC35834a) interfaceC35911k, (InterfaceC35834a) interfaceC35911k2, z11, z12, false, AbstractC36448f.a.f136059a, 16, null) : ((interfaceC35911k instanceof InterfaceC35864g0) && (interfaceC35911k2 instanceof InterfaceC35864g0)) ? C35645f0.m144267g(((InterfaceC35864g0) interfaceC35911k).mo145436d(), ((InterfaceC35864g0) interfaceC35911k2).mo145436d()) : C35645f0.m144267g(interfaceC35911k, interfaceC35911k2);
    }

    @InterfaceC38926k
    /* renamed from: h */
    public final boolean m147928h(@NotNull InterfaceC35967y0 a11, @NotNull InterfaceC35967y0 b11, boolean z11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return m147924j(this, a11, b11, z11, null, 8, null);
    }

    @InterfaceC38926k
    /* renamed from: i */
    public final boolean m147929i(@NotNull InterfaceC35967y0 a11, @NotNull InterfaceC35967y0 b11, boolean z11, @NotNull InterfaceC39214p<? super InterfaceC35911k, ? super InterfaceC35911k, Boolean> equivalentCallables) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        C35645f0.m144276p(equivalentCallables, "equivalentCallables");
        if (C35645f0.m144267g(a11, b11)) {
            return true;
        }
        return !C35645f0.m144267g(a11.mo468b(), b11.mo468b()) && m147930k(a11, b11, equivalentCallables, z11) && a11.getIndex() == b11.getIndex();
    }

    /* renamed from: l */
    public final InterfaceC35957t0 m147931l(InterfaceC35834a interfaceC35834a) {
        while (interfaceC35834a instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) interfaceC35834a;
            if (callableMemberDescriptor.mo145351h() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.mo145349e();
            C35645f0.m144275o(overriddenDescriptors, "overriddenDescriptors");
            interfaceC35834a = (CallableMemberDescriptor) C35411r0.m143352n5(overriddenDescriptors);
            if (interfaceC35834a == null) {
                return null;
            }
        }
        return interfaceC35834a.getSource();
    }

    /* renamed from: e */
    public final boolean m147926e(InterfaceC35854d interfaceC35854d, InterfaceC35854d interfaceC35854d2) {
        return C35645f0.m144267g(interfaceC35854d.mo477q(), interfaceC35854d2.mo477q());
    }

    /* renamed from: k */
    public final boolean m147930k(InterfaceC35911k interfaceC35911k, InterfaceC35911k interfaceC35911k2, InterfaceC39214p<? super InterfaceC35911k, ? super InterfaceC35911k, Boolean> interfaceC39214p, boolean z11) {
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35911k.mo468b();
        InterfaceC35911k interfaceC35911kMo468b2 = interfaceC35911k2.mo468b();
        if (!(interfaceC35911kMo468b instanceof CallableMemberDescriptor) && !(interfaceC35911kMo468b2 instanceof CallableMemberDescriptor)) {
            return m147923g(this, interfaceC35911kMo468b, interfaceC35911kMo468b2, z11, false, 8, null);
        }
        return interfaceC39214p.invoke(interfaceC35911kMo468b, interfaceC35911kMo468b2).booleanValue();
    }
}
