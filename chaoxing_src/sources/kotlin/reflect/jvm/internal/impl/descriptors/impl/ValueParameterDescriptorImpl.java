package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nValueParameterDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueParameterDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ValueParameterDescriptorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1549#2:135\n1620#2,3:136\n*S KotlinDebug\n*F\n+ 1 ValueParameterDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ValueParameterDescriptorImpl\n*L\n129#1:135\n129#1:136,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ValueParameterDescriptorImpl extends AbstractC35889h0 implements InterfaceC35850b1 {

    /* renamed from: m */
    @NotNull
    public static final C35873a f134259m = new C35873a(null);

    /* renamed from: g */
    public final int f134260g;

    /* renamed from: h */
    public final boolean f134261h;

    /* renamed from: i */
    public final boolean f134262i;

    /* renamed from: j */
    public final boolean f134263j;

    /* renamed from: k */
    @Nullable
    public final AbstractC36466d0 f134264k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC35850b1 f134265l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl {

        /* renamed from: n */
        @NotNull
        public final InterfaceC35477f0 f134266n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithDestructuringDeclaration(@NotNull InterfaceC35834a containingDeclaration, @Nullable InterfaceC35850b1 interfaceC35850b1, int i11, @NotNull InterfaceC35844e annotations, @NotNull C36206f name, @NotNull AbstractC36466d0 outType, boolean z11, boolean z12, boolean z13, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35957t0 source, @NotNull InterfaceC39199a<? extends List<? extends InterfaceC35856d1>> destructuringVariables) {
            super(containingDeclaration, interfaceC35850b1, i11, annotations, name, outType, z11, z12, z13, abstractC36466d0, source);
            C35645f0.m144276p(containingDeclaration, "containingDeclaration");
            C35645f0.m144276p(annotations, "annotations");
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(outType, "outType");
            C35645f0.m144276p(source, "source");
            C35645f0.m144276p(destructuringVariables, "destructuringVariables");
            this.f134266n = C35485h0.m143661c(destructuringVariables);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
        @NotNull
        /* renamed from: K */
        public InterfaceC35850b1 mo145410K(@NotNull InterfaceC35834a newOwner, @NotNull C36206f newName, int i11) {
            C35645f0.m144276p(newOwner, "newOwner");
            C35645f0.m144276p(newName, "newName");
            InterfaceC35844e annotations = getAnnotations();
            C35645f0.m144275o(annotations, "annotations");
            AbstractC36466d0 type = getType();
            C35645f0.m144275o(type, "type");
            boolean zMo145411S = mo145411S();
            boolean zMo145413x0 = mo145413x0();
            boolean zMo145412v0 = mo145412v0();
            AbstractC36466d0 abstractC36466d0Mo145409A0 = mo145409A0();
            InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
            C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
            return new WithDestructuringDeclaration(newOwner, null, i11, annotations, newName, type, zMo145411S, zMo145413x0, zMo145412v0, abstractC36466d0Mo145409A0, NO_SOURCE, new InterfaceC39199a<List<? extends InterfaceC35856d1>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl$WithDestructuringDeclaration$copy$1
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35856d1> invoke() {
                    return this.this$0.m145496K0();
                }
            });
        }

        @NotNull
        /* renamed from: K0 */
        public final List<InterfaceC35856d1> m145496K0() {
            return (List) this.f134266n.getValue();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl$a */
    public static final class C35873a {
        public /* synthetic */ C35873a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35873a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final ValueParameterDescriptorImpl m145497a(@NotNull InterfaceC35834a containingDeclaration, @Nullable InterfaceC35850b1 interfaceC35850b1, int i11, @NotNull InterfaceC35844e annotations, @NotNull C36206f name, @NotNull AbstractC36466d0 outType, boolean z11, boolean z12, boolean z13, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35957t0 source, @Nullable InterfaceC39199a<? extends List<? extends InterfaceC35856d1>> interfaceC39199a) {
            C35645f0.m144276p(containingDeclaration, "containingDeclaration");
            C35645f0.m144276p(annotations, "annotations");
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(outType, "outType");
            C35645f0.m144276p(source, "source");
            return interfaceC39199a == null ? new ValueParameterDescriptorImpl(containingDeclaration, interfaceC35850b1, i11, annotations, name, outType, z11, z12, z13, abstractC36466d0, source) : new WithDestructuringDeclaration(containingDeclaration, interfaceC35850b1, i11, annotations, name, outType, z11, z12, z13, abstractC36466d0, source, interfaceC39199a);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    /* renamed from: E */
    public boolean mo145430E() {
        return false;
    }

    @Nullable
    /* renamed from: I0 */
    public Void m145494I0() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueParameterDescriptorImpl(@NotNull InterfaceC35834a containingDeclaration, @Nullable InterfaceC35850b1 interfaceC35850b1, int i11, @NotNull InterfaceC35844e annotations, @NotNull C36206f name, @NotNull AbstractC36466d0 outType, boolean z11, boolean z12, boolean z13, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35957t0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(outType, "outType");
        C35645f0.m144276p(source, "source");
        this.f134260g = i11;
        this.f134261h = z11;
        this.f134262i = z12;
        this.f134263j = z13;
        this.f134264k = abstractC36466d0;
        this.f134265l = interfaceC35850b1 == null ? this : interfaceC35850b1;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: H0 */
    public static final ValueParameterDescriptorImpl m145492H0(@NotNull InterfaceC35834a interfaceC35834a, @Nullable InterfaceC35850b1 interfaceC35850b1, int i11, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull AbstractC36466d0 abstractC36466d0, boolean z11, boolean z12, boolean z13, @Nullable AbstractC36466d0 abstractC36466d02, @NotNull InterfaceC35957t0 interfaceC35957t0, @Nullable InterfaceC39199a<? extends List<? extends InterfaceC35856d1>> interfaceC39199a) {
        return f134259m.m145497a(interfaceC35834a, interfaceC35850b1, i11, interfaceC35844e, c36206f, abstractC36466d0, z11, z12, z13, abstractC36466d02, interfaceC35957t0, interfaceC39199a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
    @Nullable
    /* renamed from: A0 */
    public AbstractC36466d0 mo145409A0() {
        return this.f134264k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @NotNull
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35850b1 mo145415c(@NotNull TypeSubstitutor substitutor) {
        C35645f0.m144276p(substitutor, "substitutor");
        if (substitutor.m148707k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
    @NotNull
    /* renamed from: K */
    public InterfaceC35850b1 mo145410K(@NotNull InterfaceC35834a newOwner, @NotNull C36206f newName, int i11) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(newName, "newName");
        InterfaceC35844e annotations = getAnnotations();
        C35645f0.m144275o(annotations, "annotations");
        AbstractC36466d0 type = getType();
        C35645f0.m144275o(type, "type");
        boolean zMo145411S = mo145411S();
        boolean zMo145413x0 = mo145413x0();
        boolean zMo145412v0 = mo145412v0();
        AbstractC36466d0 abstractC36466d0Mo145409A0 = mo145409A0();
        InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
        C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, null, i11, annotations, newName, type, zMo145411S, zMo145413x0, zMo145412v0, abstractC36466d0Mo145409A0, NO_SOURCE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
    /* renamed from: S */
    public boolean mo145411S() {
        if (!this.f134261h) {
            return false;
        }
        InterfaceC35834a interfaceC35834aMo468b = mo468b();
        C35645f0.m144274n(interfaceC35834aMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
        return ((CallableMemberDescriptor) interfaceC35834aMo468b).mo145351h().isReal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(@NotNull InterfaceC35915m<R, D> visitor, D d11) {
        C35645f0.m144276p(visitor, "visitor");
        return visitor.mo145574e(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35834a mo468b() {
        InterfaceC35911k interfaceC35911kMo468b = super.mo468b();
        C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC35834a) interfaceC35911kMo468b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
    public int getIndex() {
        return this.f134260g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s LOCAL = C35925r.f134480f;
        C35645f0.m144275o(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
    /* renamed from: v0 */
    public boolean mo145412v0() {
        return this.f134263j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1
    /* renamed from: x0 */
    public boolean mo145413x0() {
        return this.f134262i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    /* renamed from: C0 */
    public boolean mo145429C0() {
        return InterfaceC35850b1.a.m145414a(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: a */
    public InterfaceC35850b1 mo145348a() {
        InterfaceC35850b1 interfaceC35850b1 = this.f134265l;
        return interfaceC35850b1 == this ? this : interfaceC35850b1.mo145348a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    public Collection<InterfaceC35850b1> mo145349e() {
        Collection<? extends InterfaceC35834a> collectionMo145349e = mo468b().mo145349e();
        C35645f0.m144275o(collectionMo145349e, "containingDeclaration.overriddenDescriptors");
        Collection<? extends InterfaceC35834a> collection = collectionMo145349e;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC35834a) it.next()).mo145382g().get(getIndex()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    /* renamed from: u0 */
    public /* bridge */ /* synthetic */ AbstractC36283g mo145431u0() {
        return (AbstractC36283g) m145494I0();
    }
}
