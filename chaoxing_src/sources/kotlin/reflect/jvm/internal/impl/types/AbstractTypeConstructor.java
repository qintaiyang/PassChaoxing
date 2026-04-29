package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.C35485h0;
import kotlin.C35487h2;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.C36449g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractTypeConstructor extends AbstractC36486k {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36409h<C36418a> f135990b;

    /* renamed from: c */
    public final boolean f135991c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public final class ModuleViewTypeConstructor implements InterfaceC36526z0 {

        /* renamed from: a */
        @NotNull
        public final AbstractC36448f f135992a;

        /* renamed from: b */
        @NotNull
        public final InterfaceC35477f0 f135993b;

        /* renamed from: c */
        public final /* synthetic */ AbstractTypeConstructor f135994c;

        public ModuleViewTypeConstructor(@NotNull final AbstractTypeConstructor abstractTypeConstructor, AbstractC36448f kotlinTypeRefiner) {
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f135994c = abstractTypeConstructor;
            this.f135992a = kotlinTypeRefiner;
            this.f135993b = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<List<? extends AbstractC36466d0>>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends AbstractC36466d0> invoke() {
                    return C36449g.m148850b(this.this$0.f135992a, abstractTypeConstructor.mo145452i());
                }
            });
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: a */
        public InterfaceC36526z0 mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f135994c.mo145450a(kotlinTypeRefiner);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: c */
        public InterfaceC35860f mo486c() {
            return this.f135994c.mo486c();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        /* renamed from: d */
        public boolean mo487d() {
            return this.f135994c.mo487d();
        }

        public boolean equals(@Nullable Object obj) {
            return this.f135994c.equals(obj);
        }

        /* renamed from: f */
        public final List<AbstractC36466d0> m148629f() {
            return (List) this.f135993b.getValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        public List<InterfaceC35967y0> getParameters() {
            List<InterfaceC35967y0> parameters = this.f135994c.getParameters();
            C35645f0.m144275o(parameters, "this@AbstractTypeConstructor.parameters");
            return parameters;
        }

        public int hashCode() {
            return this.f135994c.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: s */
        public AbstractC35802g mo145453s() {
            AbstractC35802g abstractC35802gMo145453s = this.f135994c.mo145453s();
            C35645f0.m144275o(abstractC35802gMo145453s, "this@AbstractTypeConstructor.builtIns");
            return abstractC35802gMo145453s;
        }

        @NotNull
        public String toString() {
            return this.f135994c.toString();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<AbstractC36466d0> mo145452i() {
            return m148629f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class C36418a {

        /* renamed from: a */
        @NotNull
        public final Collection<AbstractC36466d0> f135995a;

        /* renamed from: b */
        @NotNull
        public List<? extends AbstractC36466d0> f135996b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36418a(@NotNull Collection<? extends AbstractC36466d0> allSupertypes) {
            C35645f0.m144276p(allSupertypes, "allSupertypes");
            this.f135995a = allSupertypes;
            this.f135996b = C35378g0.m142517l(C40218h.f146504a.m163397l());
        }

        @NotNull
        /* renamed from: a */
        public final Collection<AbstractC36466d0> m148631a() {
            return this.f135995a;
        }

        @NotNull
        /* renamed from: b */
        public final List<AbstractC36466d0> m148632b() {
            return this.f135996b;
        }

        /* renamed from: c */
        public final void m148633c(@NotNull List<? extends AbstractC36466d0> list) {
            C35645f0.m144276p(list, "<set-?>");
            this.f135996b = list;
        }
    }

    @NotNull
    /* renamed from: k */
    public abstract Collection<AbstractC36466d0> mo488k();

    @Nullable
    /* renamed from: l */
    public AbstractC36466d0 mo145526l() {
        return null;
    }

    @NotNull
    /* renamed from: o */
    public abstract InterfaceC35963w0 mo489o();

    public AbstractTypeConstructor(@NotNull InterfaceC36414m storageManager) {
        C35645f0.m144276p(storageManager, "storageManager");
        this.f135990b = storageManager.mo148557f(new InterfaceC39199a<C36418a>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractTypeConstructor.C36418a invoke() {
                return new AbstractTypeConstructor.C36418a(this.this$0.mo488k());
            }
        }, new InterfaceC39210l<Boolean, C36418a>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ AbstractTypeConstructor.C36418a invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            @NotNull
            public final AbstractTypeConstructor.C36418a invoke(boolean z11) {
                return new AbstractTypeConstructor.C36418a(C35378g0.m142517l(C40218h.f146504a.m163397l()));
            }
        }, new InterfaceC39210l<C36418a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(AbstractTypeConstructor.C36418a c36418a) {
                invoke2(c36418a);
                return C35487h2.f133515a;
            }

            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull AbstractTypeConstructor.C36418a supertypes) {
                C35645f0.m144276p(supertypes, "supertypes");
                InterfaceC35963w0 interfaceC35963w0Mo489o = this.this$0.mo489o();
                AbstractTypeConstructor abstractTypeConstructor = this.this$0;
                Collection<AbstractC36466d0> collectionM148631a = supertypes.m148631a();
                final AbstractTypeConstructor abstractTypeConstructor2 = this.this$0;
                InterfaceC39210l<InterfaceC36526z0, Iterable<? extends AbstractC36466d0>> interfaceC39210l = new InterfaceC39210l<InterfaceC36526z0, Iterable<? extends AbstractC36466d0>>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1
                    {
                        super(1);
                    }

                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final Iterable<AbstractC36466d0> invoke(@NotNull InterfaceC36526z0 it) {
                        C35645f0.m144276p(it, "it");
                        return abstractTypeConstructor2.m148623j(it, false);
                    }
                };
                final AbstractTypeConstructor abstractTypeConstructor3 = this.this$0;
                List listMo145853a = interfaceC35963w0Mo489o.mo145853a(abstractTypeConstructor, collectionM148631a, interfaceC39210l, new InterfaceC39210l<AbstractC36466d0, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(AbstractC36466d0 abstractC36466d0) {
                        invoke2(abstractC36466d0);
                        return C35487h2.f133515a;
                    }

                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull AbstractC36466d0 it) {
                        C35645f0.m144276p(it, "it");
                        abstractTypeConstructor3.mo145528t(it);
                    }
                });
                if (listMo145853a.isEmpty()) {
                    AbstractC36466d0 abstractC36466d0Mo145526l = this.this$0.mo145526l();
                    List listM142517l = abstractC36466d0Mo145526l != null ? C35378g0.m142517l(abstractC36466d0Mo145526l) : null;
                    if (listM142517l == null) {
                        listM142517l = C35381h0.m142535J();
                    }
                    listMo145853a = listM142517l;
                }
                if (this.this$0.m148625n()) {
                    InterfaceC35963w0 interfaceC35963w0Mo489o2 = this.this$0.mo489o();
                    final AbstractTypeConstructor abstractTypeConstructor4 = this.this$0;
                    InterfaceC39210l<InterfaceC36526z0, Iterable<? extends AbstractC36466d0>> interfaceC39210l2 = new InterfaceC39210l<InterfaceC36526z0, Iterable<? extends AbstractC36466d0>>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.2
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final Iterable<AbstractC36466d0> invoke(@NotNull InterfaceC36526z0 it) {
                            C35645f0.m144276p(it, "it");
                            return abstractTypeConstructor4.m148623j(it, true);
                        }
                    };
                    final AbstractTypeConstructor abstractTypeConstructor5 = this.this$0;
                    interfaceC35963w0Mo489o2.mo145853a(abstractTypeConstructor4, listMo145853a, interfaceC39210l2, new InterfaceC39210l<AbstractC36466d0, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.3
                        @Override // q50.InterfaceC39210l
                        public /* bridge */ /* synthetic */ C35487h2 invoke(AbstractC36466d0 abstractC36466d0) {
                            invoke2(abstractC36466d0);
                            return C35487h2.f133515a;
                        }

                        {
                            super(1);
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull AbstractC36466d0 it) {
                            C35645f0.m144276p(it, "it");
                            abstractTypeConstructor5.m148627r(it);
                        }
                    });
                }
                AbstractTypeConstructor abstractTypeConstructor6 = this.this$0;
                List<AbstractC36466d0> listM143288a6 = listMo145853a instanceof List ? (List) listMo145853a : null;
                if (listM143288a6 == null) {
                    listM143288a6 = C35411r0.m143288a6(listMo145853a);
                }
                supertypes.m148633c(abstractTypeConstructor6.mo145527q(listM143288a6));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: a */
    public InterfaceC36526z0 mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new ModuleViewTypeConstructor(this, kotlinTypeRefiner);
    }

    /* renamed from: j */
    public final Collection<AbstractC36466d0> m148623j(InterfaceC36526z0 interfaceC36526z0, boolean z11) {
        List listM143197I4;
        AbstractTypeConstructor abstractTypeConstructor = interfaceC36526z0 instanceof AbstractTypeConstructor ? (AbstractTypeConstructor) interfaceC36526z0 : null;
        if (abstractTypeConstructor != null && (listM143197I4 = C35411r0.m143197I4(abstractTypeConstructor.f135990b.invoke().m148631a(), abstractTypeConstructor.mo148624m(z11))) != null) {
            return listM143197I4;
        }
        Collection<AbstractC36466d0> supertypes = interfaceC36526z0.mo145452i();
        C35645f0.m144275o(supertypes, "supertypes");
        return supertypes;
    }

    /* renamed from: n */
    public boolean m148625n() {
        return this.f135991c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public List<AbstractC36466d0> mo145452i() {
        return this.f135990b.invoke().m148632b();
    }

    @NotNull
    /* renamed from: q */
    public List<AbstractC36466d0> mo145527q(@NotNull List<AbstractC36466d0> supertypes) {
        C35645f0.m144276p(supertypes, "supertypes");
        return supertypes;
    }

    /* renamed from: r */
    public void m148627r(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
    }

    /* renamed from: t */
    public void mo145528t(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
    }

    @NotNull
    /* renamed from: m */
    public Collection<AbstractC36466d0> mo148624m(boolean z11) {
        return C35381h0.m142535J();
    }
}
