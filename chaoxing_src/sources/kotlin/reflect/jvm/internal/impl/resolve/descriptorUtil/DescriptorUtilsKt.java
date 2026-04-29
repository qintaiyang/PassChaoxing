package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import f60.InterfaceC32981b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35964x;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36463u;
import kotlin.reflect.jvm.internal.impl.types.checker.C36449g;
import kotlin.reflect.jvm.internal.impl.types.checker.C36456n;
import kotlin.reflect.jvm.internal.impl.utils.C36552b;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDescriptorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorUtils.kt\norg/jetbrains/kotlin/resolve/descriptorUtil/DescriptorUtilsKt\n+ 2 ClassKind.kt\norg/jetbrains/kotlin/descriptors/ClassKindKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,458:1\n34#2:459\n819#3:460\n847#3,2:461\n1603#3,9:463\n1855#3:472\n1856#3:474\n1612#3:475\n819#3:476\n847#3,2:477\n819#3:481\n847#3,2:482\n350#3,7:485\n1747#3,3:492\n2624#3,3:495\n1549#3:498\n1620#3,3:499\n1#4:473\n1#4:484\n1282#5,2:479\n*S KotlinDebug\n*F\n+ 1 DescriptorUtils.kt\norg/jetbrains/kotlin/resolve/descriptorUtil/DescriptorUtilsKt\n*L\n141#1:459\n160#1:460\n160#1:461,2\n161#1:463,9\n161#1:472\n161#1:474\n161#1:475\n168#1:476\n168#1:477,2\n229#1:481\n229#1:482,2\n299#1:485,7\n441#1:492,3\n447#1:495,3\n201#1:498\n201#1:499,3\n161#1:473\n222#1:479,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DescriptorUtilsKt {

    /* renamed from: a */
    @NotNull
    public static final C36206f f135666a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$a */
    public static final class C36303a extends C36552b.b<CallableMemberDescriptor, CallableMemberDescriptor> {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef<CallableMemberDescriptor> f135667a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<CallableMemberDescriptor, Boolean> f135668b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36303a(Ref.ObjectRef<CallableMemberDescriptor> objectRef, InterfaceC39210l<? super CallableMemberDescriptor, Boolean> interfaceC39210l) {
            this.f135667a = objectRef;
            this.f135668b = interfaceC39210l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.b, kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo148130c(@NotNull CallableMemberDescriptor current) {
            C35645f0.m144276p(current, "current");
            if (this.f135667a.element == null && this.f135668b.invoke(current).booleanValue()) {
                this.f135667a.element = current;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.b, kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo144876b(@NotNull CallableMemberDescriptor current) {
            C35645f0.m144276p(current, "current");
            return this.f135667a.element == null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        @Nullable
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor mo145300a() {
            return this.f135667a.element;
        }
    }

    /* renamed from: g */
    public static final Iterable m148114g(boolean z11, CallableMemberDescriptor callableMemberDescriptor) {
        if (z11) {
            callableMemberDescriptor = callableMemberDescriptor != null ? callableMemberDescriptor.mo145348a() : null;
        }
        Collection<? extends CallableMemberDescriptor> collectionMo145349e = callableMemberDescriptor != null ? callableMemberDescriptor.mo145349e() : null;
        return collectionMo145349e == null ? C35381h0.m142535J() : collectionMo145349e;
    }

    @Nullable
    /* renamed from: k */
    public static final C36202b m148118k(@Nullable InterfaceC35860f interfaceC35860f) {
        InterfaceC35911k interfaceC35911kMo468b;
        C36202b c36202bM148118k;
        if (interfaceC35860f != null && (interfaceC35911kMo468b = interfaceC35860f.mo468b()) != null) {
            if (interfaceC35911kMo468b instanceof InterfaceC35864g0) {
                return new C36202b(((InterfaceC35864g0) interfaceC35911kMo468b).mo145436d(), interfaceC35860f.getName());
            }
            if ((interfaceC35911kMo468b instanceof InterfaceC35863g) && (c36202bM148118k = m148118k((InterfaceC35860f) interfaceC35911kMo468b)) != null) {
                return c36202bM148118k.m147294d(interfaceC35860f.getName());
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: n */
    public static final C35964x<AbstractC36484j0> m148121n(@Nullable InterfaceC35854d interfaceC35854d) {
        AbstractC35969z0<AbstractC36484j0> abstractC35969z0Mo471h0 = interfaceC35854d != null ? interfaceC35854d.mo471h0() : null;
        if (abstractC35969z0Mo471h0 instanceof C35964x) {
            return (C35964x) abstractC35969z0Mo471h0;
        }
        return null;
    }

    static {
        C36206f c36206fM147335h = C36206f.m147335h("value");
        C35645f0.m144275o(c36206fM147335h, "identifier(\"value\")");
        f135666a = c36206fM147335h;
    }

    /* renamed from: c */
    public static final boolean m148110c(@NotNull InterfaceC35850b1 interfaceC35850b1) {
        C35645f0.m144276p(interfaceC35850b1, "<this>");
        Boolean boolM149123e = C36552b.m149123e(C35378g0.m142517l(interfaceC35850b1), C36304a.f135669a, DescriptorUtilsKt$declaresOrInheritsDefaultValue$2.INSTANCE);
        C35645f0.m144275o(boolM149123e, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
        return boolM149123e.booleanValue();
    }

    @Nullable
    /* renamed from: e */
    public static final CallableMemberDescriptor m148112e(@NotNull CallableMemberDescriptor callableMemberDescriptor, boolean z11, @NotNull InterfaceC39210l<? super CallableMemberDescriptor, Boolean> predicate) {
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return (CallableMemberDescriptor) C36552b.m149120b(C35378g0.m142517l(callableMemberDescriptor), new C36305b(z11), new C36303a(new Ref.ObjectRef(), predicate));
    }

    /* renamed from: f */
    public static /* synthetic */ CallableMemberDescriptor m148113f(CallableMemberDescriptor callableMemberDescriptor, boolean z11, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m148112e(callableMemberDescriptor, z11, interfaceC39210l);
    }

    @Nullable
    /* renamed from: h */
    public static final C36203c m148115h(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        C36204d c36204dM148120m = m148120m(interfaceC35911k);
        if (!c36204dM148120m.m147318f()) {
            c36204dM148120m = null;
        }
        if (c36204dM148120m != null) {
            return c36204dM148120m.m147324l();
        }
        return null;
    }

    @Nullable
    /* renamed from: i */
    public static final InterfaceC35854d m148116i(@NotNull InterfaceC35842c interfaceC35842c) {
        C35645f0.m144276p(interfaceC35842c, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = interfaceC35842c.getType().mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            return (InterfaceC35854d) interfaceC35860fMo486c;
        }
        return null;
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC35802g m148117j(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return m148123p(interfaceC35911k).mo145426s();
    }

    @NotNull
    /* renamed from: l */
    public static final C36203c m148119l(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        C36203c c36203cM148095n = C36302d.m148095n(interfaceC35911k);
        C35645f0.m144275o(c36203cM148095n, "getFqNameSafe(this)");
        return c36203cM148095n;
    }

    @NotNull
    /* renamed from: m */
    public static final C36204d m148120m(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        C36204d c36204dM148094m = C36302d.m148094m(interfaceC35911k);
        C35645f0.m144275o(c36204dM148094m, "getFqName(this)");
        return c36204dM148094m;
    }

    @NotNull
    /* renamed from: o */
    public static final AbstractC36448f m148122o(@NotNull InterfaceC35855d0 interfaceC35855d0) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C36456n c36456n = (C36456n) interfaceC35855d0.mo145424V(C36449g.m148849a());
        AbstractC36463u abstractC36463u = c36456n != null ? (AbstractC36463u) c36456n.m148868a() : null;
        return abstractC36463u instanceof AbstractC36463u.a ? ((AbstractC36463u.a) abstractC36463u).m148879b() : AbstractC36448f.a.f136059a;
    }

    @NotNull
    /* renamed from: p */
    public static final InterfaceC35855d0 m148123p(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        InterfaceC35855d0 interfaceC35855d0M148088g = C36302d.m148088g(interfaceC35911k);
        C35645f0.m144275o(interfaceC35855d0M148088g, "getContainingModule(this)");
        return interfaceC35855d0M148088g;
    }

    @NotNull
    /* renamed from: q */
    public static final InterfaceC36625m<InterfaceC35911k> m148124q(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return SequencesKt___SequencesKt.m149336J0(m148125r(interfaceC35911k), 1);
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC36625m<InterfaceC35911k> m148125r(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return SequencesKt__SequencesKt.m149293t(interfaceC35911k, new InterfaceC39210l<InterfaceC35911k, InterfaceC35911k>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$parentsWithSelf$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35911k invoke(@NotNull InterfaceC35911k it) {
                C35645f0.m144276p(it, "it");
                return it.mo468b();
            }
        });
    }

    @NotNull
    /* renamed from: s */
    public static final CallableMemberDescriptor m148126s(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof InterfaceC35918n0)) {
            return callableMemberDescriptor;
        }
        InterfaceC35920o0 correspondingProperty = ((InterfaceC35918n0) callableMemberDescriptor).mo145713i0();
        C35645f0.m144275o(correspondingProperty, "correspondingProperty");
        return correspondingProperty;
    }

    @Nullable
    /* renamed from: t */
    public static final InterfaceC35854d m148127t(@NotNull InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        for (AbstractC36466d0 abstractC36466d0 : interfaceC35854d.mo145407u().mo148013J0().mo145452i()) {
            if (!AbstractC35802g.m145170b0(abstractC36466d0)) {
                InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
                if (C36302d.m148104w(interfaceC35860fMo486c)) {
                    C35645f0.m144274n(interfaceC35860fMo486c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (InterfaceC35854d) interfaceC35860fMo486c;
                }
            }
        }
        return null;
    }

    /* renamed from: u */
    public static final boolean m148128u(@NotNull InterfaceC35855d0 interfaceC35855d0) {
        AbstractC36463u abstractC36463u;
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C36456n c36456n = (C36456n) interfaceC35855d0.mo145424V(C36449g.m148849a());
        return (c36456n == null || (abstractC36463u = (AbstractC36463u) c36456n.m148868a()) == null || !abstractC36463u.m148878a()) ? false : true;
    }

    @Nullable
    /* renamed from: v */
    public static final InterfaceC35854d m148129v(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull C36203c topLevelClassFqName, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C35645f0.m144276p(topLevelClassFqName, "topLevelClassFqName");
        C35645f0.m144276p(location, "location");
        topLevelClassFqName.m147305d();
        C36203c c36203cM147306e = topLevelClassFqName.m147306e();
        C35645f0.m144275o(c36203cM147306e, "topLevelClassFqName.parent()");
        MemberScope memberScopeMo145460t = interfaceC35855d0.mo145422O(c36203cM147306e).mo145460t();
        C36206f c36206fM147308g = topLevelClassFqName.m147308g();
        C35645f0.m144275o(c36206fM147308g, "topLevelClassFqName.shortName()");
        InterfaceC35860f interfaceC35860fMo146093h = memberScopeMo145460t.mo146093h(c36206fM147308g, location);
        if (interfaceC35860fMo146093h instanceof InterfaceC35854d) {
            return (InterfaceC35854d) interfaceC35860fMo146093h;
        }
        return null;
    }

    /* renamed from: d */
    public static final Iterable m148111d(InterfaceC35850b1 interfaceC35850b1) {
        Collection<InterfaceC35850b1> collectionMo145349e = interfaceC35850b1.mo145349e();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo145349e, 10));
        Iterator<T> it = collectionMo145349e.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC35850b1) it.next()).mo145348a());
        }
        return arrayList;
    }
}
