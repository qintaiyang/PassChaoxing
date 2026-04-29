package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import f60.InterfaceC32981b;
import h60.InterfaceC33561b0;
import h60.InterfaceC33567f;
import h60.InterfaceC33575n;
import h60.InterfaceC33579r;
import h60.InterfaceC33585x;
import h60.InterfaceC33586y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.C36090x;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35996e;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36009c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36031a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36032b;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36321c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,405:1\n1477#2:406\n1502#2,3:407\n1505#2,3:417\n1549#2:420\n1620#2,3:421\n1549#2:424\n1620#2,3:425\n361#3,7:410\n*S KotlinDebug\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n*L\n129#1:406\n129#1:407,3\n129#1:417,3\n165#1:420\n165#1:421,3\n212#1:424\n212#1:425,3\n129#1:410,7\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class LazyJavaScope extends AbstractC36324f {

    /* renamed from: m */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134772m = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* renamed from: b */
    @NotNull
    public final C36010d f134773b;

    /* renamed from: c */
    @Nullable
    public final LazyJavaScope f134774c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36409h<Collection<InterfaceC35911k>> f134775d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36409h<InterfaceC36022a> f134776e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC36407f<C36206f, Collection<InterfaceC35955s0>> f134777f;

    /* renamed from: g */
    @NotNull
    public final InterfaceC36408g<C36206f, InterfaceC35920o0> f134778g;

    /* renamed from: h */
    @NotNull
    public final InterfaceC36407f<C36206f, Collection<InterfaceC35955s0>> f134779h;

    /* renamed from: i */
    @NotNull
    public final InterfaceC36409h f134780i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC36409h f134781j;

    /* renamed from: k */
    @NotNull
    public final InterfaceC36409h f134782k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC36407f<C36206f, List<InterfaceC35920o0>> f134783l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$a */
    public static final class C36017a {

        /* renamed from: a */
        @NotNull
        public final AbstractC36466d0 f134784a;

        /* renamed from: b */
        @Nullable
        public final AbstractC36466d0 f134785b;

        /* renamed from: c */
        @NotNull
        public final List<InterfaceC35850b1> f134786c;

        /* renamed from: d */
        @NotNull
        public final List<InterfaceC35967y0> f134787d;

        /* renamed from: e */
        public final boolean f134788e;

        /* renamed from: f */
        @NotNull
        public final List<String> f134789f;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C36017a)) {
                return false;
            }
            C36017a c36017a = (C36017a) obj;
            return C35645f0.m144267g(this.f134784a, c36017a.f134784a) && C35645f0.m144267g(this.f134785b, c36017a.f134785b) && C35645f0.m144267g(this.f134786c, c36017a.f134786c) && C35645f0.m144267g(this.f134787d, c36017a.f134787d) && this.f134788e == c36017a.f134788e && C35645f0.m144267g(this.f134789f, c36017a.f134789f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C36017a(@NotNull AbstractC36466d0 returnType, @Nullable AbstractC36466d0 abstractC36466d0, @NotNull List<? extends InterfaceC35850b1> valueParameters, @NotNull List<? extends InterfaceC35967y0> typeParameters, boolean z11, @NotNull List<String> errors) {
            C35645f0.m144276p(returnType, "returnType");
            C35645f0.m144276p(valueParameters, "valueParameters");
            C35645f0.m144276p(typeParameters, "typeParameters");
            C35645f0.m144276p(errors, "errors");
            this.f134784a = returnType;
            this.f134785b = abstractC36466d0;
            this.f134786c = valueParameters;
            this.f134787d = typeParameters;
            this.f134788e = z11;
            this.f134789f = errors;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m146221a() {
            return this.f134789f;
        }

        /* renamed from: b */
        public final boolean m146222b() {
            return this.f134788e;
        }

        @Nullable
        /* renamed from: c */
        public final AbstractC36466d0 m146223c() {
            return this.f134785b;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC36466d0 m146224d() {
            return this.f134784a;
        }

        @NotNull
        /* renamed from: e */
        public final List<InterfaceC35967y0> m146225e() {
            return this.f134787d;
        }

        @NotNull
        /* renamed from: f */
        public final List<InterfaceC35850b1> m146226f() {
            return this.f134786c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = this.f134784a.hashCode() * 31;
            AbstractC36466d0 abstractC36466d0 = this.f134785b;
            int iHashCode2 = (((((iHashCode + (abstractC36466d0 == null ? 0 : abstractC36466d0.hashCode())) * 31) + this.f134786c.hashCode()) * 31) + this.f134787d.hashCode()) * 31;
            boolean z11 = this.f134788e;
            int i11 = z11;
            if (z11 != 0) {
                i11 = 1;
            }
            return ((iHashCode2 + i11) * 31) + this.f134789f.hashCode();
        }

        @NotNull
        public String toString() {
            return "MethodSignatureData(returnType=" + this.f134784a + ", receiverType=" + this.f134785b + ", valueParameters=" + this.f134786c + ", typeParameters=" + this.f134787d + ", hasStableParameterNames=" + this.f134788e + ", errors=" + this.f134789f + ')';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$b */
    public static final class C36018b {

        /* renamed from: a */
        @NotNull
        public final List<InterfaceC35850b1> f134790a;

        /* renamed from: b */
        public final boolean f134791b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36018b(@NotNull List<? extends InterfaceC35850b1> descriptors, boolean z11) {
            C35645f0.m144276p(descriptors, "descriptors");
            this.f134790a = descriptors;
            this.f134791b = z11;
        }

        @NotNull
        /* renamed from: a */
        public final List<InterfaceC35850b1> m146227a() {
            return this.f134790a;
        }

        /* renamed from: b */
        public final boolean m146228b() {
            return this.f134791b;
        }
    }

    public /* synthetic */ LazyJavaScope(C36010d c36010d, LazyJavaScope lazyJavaScope, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36010d, (i11 & 2) != 0 ? null : lazyJavaScope);
    }

    @Nullable
    /* renamed from: A */
    public abstract InterfaceC35926r0 mo146131A();

    @NotNull
    /* renamed from: D */
    public abstract InterfaceC35911k mo146135D();

    @NotNull
    /* renamed from: I */
    public abstract C36017a mo146142I(@NotNull InterfaceC33579r interfaceC33579r, @NotNull List<? extends InterfaceC35967y0> list, @NotNull AbstractC36466d0 abstractC36466d0, @NotNull List<? extends InterfaceC35850b1> list2);

    @NotNull
    /* renamed from: m */
    public abstract Set<C36206f> mo146162m(@NotNull C36322d c36322d, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l);

    @NotNull
    /* renamed from: o */
    public abstract Set<C36206f> mo146165o(@NotNull C36322d c36322d, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l);

    @NotNull
    /* renamed from: q */
    public abstract InterfaceC36022a mo146169q();

    /* renamed from: s */
    public abstract void mo146172s(@NotNull Collection<InterfaceC35955s0> collection, @NotNull C36206f c36206f);

    /* renamed from: t */
    public abstract void mo146174t(@NotNull C36206f c36206f, @NotNull Collection<InterfaceC35920o0> collection);

    @NotNull
    /* renamed from: u */
    public abstract Set<C36206f> mo146176u(@NotNull C36322d c36322d, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l);

    public LazyJavaScope(@NotNull C36010d c11, @Nullable LazyJavaScope lazyJavaScope) {
        C35645f0.m144276p(c11, "c");
        this.f134773b = c11;
        this.f134774c = lazyJavaScope;
        this.f134775d = c11.m146080e().mo148554c(new InterfaceC39199a<Collection<? extends InterfaceC35911k>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$allDescriptors$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Collection<? extends InterfaceC35911k> invoke() {
                return this.this$0.m146214n(C36322d.f135724o, MemberScope.f135690a.m148245a());
            }
        }, C35381h0.m142535J());
        this.f134776e = c11.m146080e().mo148555d(new InterfaceC39199a<InterfaceC36022a>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$declaredMemberIndex$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final InterfaceC36022a invoke() {
                return this.this$0.mo146169q();
            }
        });
        this.f134777f = c11.m146080e().mo148552a(new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$declaredFunctions$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<InterfaceC35955s0> invoke(@NotNull C36206f name) {
                C35645f0.m144276p(name, "name");
                if (this.this$0.m146206C() != null) {
                    return (Collection) this.this$0.m146206C().f134777f.invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                for (InterfaceC33579r interfaceC33579r : this.this$0.m146220z().invoke().mo146088e(name)) {
                    JavaMethodDescriptor javaMethodDescriptorM146210J = this.this$0.m146210J(interfaceC33579r);
                    if (this.this$0.mo146140H(javaMethodDescriptorM146210J)) {
                        this.this$0.m146218x().m146076a().m146054h().mo145980e(interfaceC33579r, javaMethodDescriptorM146210J);
                        arrayList.add(javaMethodDescriptorM146210J);
                    }
                }
                this.this$0.mo146167p(arrayList, name);
                return arrayList;
            }
        });
        this.f134778g = c11.m146080e().mo148553b(new InterfaceC39210l<C36206f, InterfaceC35920o0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$declaredField$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35920o0 invoke(@NotNull C36206f name) {
                C35645f0.m144276p(name, "name");
                if (this.this$0.m146206C() != null) {
                    return (InterfaceC35920o0) this.this$0.m146206C().f134778g.invoke(name);
                }
                InterfaceC33575n interfaceC33575nMo146086c = this.this$0.m146220z().invoke().mo146086c(name);
                if (interfaceC33575nMo146086c == null || interfaceC33575nMo146086c.mo135875K()) {
                    return null;
                }
                return this.this$0.m146211K(interfaceC33575nMo146086c);
            }
        });
        this.f134779h = c11.m146080e().mo148552a(new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$functions$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<InterfaceC35955s0> invoke(@NotNull C36206f name) {
                C35645f0.m144276p(name, "name");
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) this.this$0.f134777f.invoke(name));
                this.this$0.m146213M(linkedHashSet);
                this.this$0.mo146172s(linkedHashSet, name);
                return C35411r0.m143288a6(this.this$0.m146218x().m146076a().m146064r().m146375g(this.this$0.m146218x(), linkedHashSet));
            }
        });
        this.f134780i = c11.m146080e().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$functionNamesLazy$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Set<? extends C36206f> invoke() {
                return this.this$0.mo146165o(C36322d.f135731v, null);
            }
        });
        this.f134781j = c11.m146080e().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$propertyNamesLazy$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Set<? extends C36206f> invoke() {
                return this.this$0.mo146176u(C36322d.f135732w, null);
            }
        });
        this.f134782k = c11.m146080e().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$classNamesLazy$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Set<? extends C36206f> invoke() {
                return this.this$0.mo146162m(C36322d.f135729t, null);
            }
        });
        this.f134783l = c11.m146080e().mo148552a(new InterfaceC39210l<C36206f, List<? extends InterfaceC35920o0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$properties$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final List<InterfaceC35920o0> invoke(@NotNull C36206f name) {
                C35645f0.m144276p(name, "name");
                ArrayList arrayList = new ArrayList();
                C36551a.m149112a(arrayList, this.this$0.f134778g.invoke(name));
                this.this$0.mo146174t(name, arrayList);
                return C36302d.m148101t(this.this$0.mo146135D()) ? C35411r0.m143288a6(arrayList) : C35411r0.m143288a6(this.this$0.m146218x().m146076a().m146064r().m146375g(this.this$0.m146218x(), arrayList));
            }
        });
    }

    /* renamed from: B */
    public final Set<C36206f> m146205B() {
        return (Set) C36413l.m148597a(this.f134780i, this, f134772m[0]);
    }

    @Nullable
    /* renamed from: C */
    public final LazyJavaScope m146206C() {
        return this.f134774c;
    }

    /* renamed from: E */
    public final Set<C36206f> m146207E() {
        return (Set) C36413l.m148597a(this.f134781j, this, f134772m[1]);
    }

    /* renamed from: F */
    public final AbstractC36466d0 m146208F(InterfaceC33575n interfaceC33575n) {
        AbstractC36466d0 abstractC36466d0M146258o = this.f134773b.m146082g().m146258o(interfaceC33575n.getType(), C36032b.m146294b(TypeUsage.COMMON, false, false, null, 7, null));
        if ((!AbstractC35802g.m145190s0(abstractC36466d0M146258o) && !AbstractC35802g.m145193v0(abstractC36466d0M146258o)) || !m146209G(interfaceC33575n) || !interfaceC33575n.mo135874B()) {
            return abstractC36466d0M146258o;
        }
        AbstractC36466d0 abstractC36466d0M148929n = C36482i1.m148929n(abstractC36466d0M146258o);
        C35645f0.m144275o(abstractC36466d0M148929n, "makeNotNullable(propertyType)");
        return abstractC36466d0M148929n;
    }

    /* renamed from: H */
    public boolean mo146140H(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        C35645f0.m144276p(javaMethodDescriptor, "<this>");
        return true;
    }

    @NotNull
    /* renamed from: J */
    public final JavaMethodDescriptor m146210J(@NotNull InterfaceC33579r method) {
        C35645f0.m144276p(method, "method");
        JavaMethodDescriptor javaMethodDescriptorM145996l1 = JavaMethodDescriptor.m145996l1(mo146135D(), C36009c.m146075a(this.f134773b, method), method.getName(), this.f134773b.m146076a().m146066t().mo132051a(method), this.f134776e.invoke().mo146089f(method.getName()) != null && method.mo135881g().isEmpty());
        C35645f0.m144275o(javaMethodDescriptorM145996l1, "createJavaMethod(\n      …eters.isEmpty()\n        )");
        C36010d c36010dM146033f = ContextKt.m146033f(this.f134773b, javaMethodDescriptorM145996l1, method, 0, 4, null);
        List<InterfaceC33586y> typeParameters = method.getTypeParameters();
        List<? extends InterfaceC35967y0> arrayList = new ArrayList<>(C35384i0.m142570d0(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC35967y0 interfaceC35967y0Mo146046a = c36010dM146033f.m146081f().mo146046a((InterfaceC33586y) it.next());
            C35645f0.m144273m(interfaceC35967y0Mo146046a);
            arrayList.add(interfaceC35967y0Mo146046a);
        }
        C36018b c36018bM146212L = m146212L(c36010dM146033f, javaMethodDescriptorM145996l1, method.mo135881g());
        C36017a c36017aMo146142I = mo146142I(method, arrayList, m146215r(method, c36010dM146033f), c36018bM146212L.m146227a());
        AbstractC36466d0 abstractC36466d0M146223c = c36017aMo146142I.m146223c();
        javaMethodDescriptorM145996l1.mo145535k1(abstractC36466d0M146223c != null ? C36270c.m147994i(javaMethodDescriptorM145996l1, abstractC36466d0M146223c, InterfaceC35844e.f134204w0.m145396b()) : null, mo146131A(), C35381h0.m142535J(), c36017aMo146142I.m146225e(), c36017aMo146142I.m146226f(), c36017aMo146142I.m146224d(), Modality.Companion.m145356a(false, method.isAbstract(), !method.isFinal()), C36090x.m146468d(method.getVisibility()), c36017aMo146142I.m146223c() != null ? C35388j1.m142585k(C35632j1.m144207a(JavaMethodDescriptor.f134632G, C35411r0.m143185G2(c36018bM146212L.m146227a()))) : C35391k1.m142667z());
        javaMethodDescriptorM145996l1.m146001o1(c36017aMo146142I.m146222b(), c36018bM146212L.m146228b());
        if (!c36017aMo146142I.m146221a().isEmpty()) {
            c36010dM146033f.m146076a().m146065s().mo145982a(javaMethodDescriptorM145996l1, c36017aMo146142I.m146221a());
        }
        return javaMethodDescriptorM145996l1;
    }

    @NotNull
    /* renamed from: L */
    public final C36018b m146212L(@NotNull C36010d c11, @NotNull InterfaceC35962w interfaceC35962w, @NotNull List<? extends InterfaceC33561b0> jValueParameters) {
        Pair pairM144207a;
        C36206f name;
        C35645f0.m144276p(c11, "c");
        InterfaceC35962w function = interfaceC35962w;
        C35645f0.m144276p(function, "function");
        C35645f0.m144276p(jValueParameters, "jValueParameters");
        Iterable<C35435z0> iterableM143348m6 = C35411r0.m143348m6(jValueParameters);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterableM143348m6, 10));
        boolean z11 = false;
        for (C35435z0 c35435z0 : iterableM143348m6) {
            int iM143473a = c35435z0.m143473a();
            InterfaceC33561b0 interfaceC33561b0 = (InterfaceC33561b0) c35435z0.m143474b();
            InterfaceC35844e interfaceC35844eM146075a = C36009c.m146075a(c11, interfaceC33561b0);
            C36031a c36031aM146294b = C36032b.m146294b(TypeUsage.COMMON, false, false, null, 7, null);
            if (interfaceC33561b0.mo135842a()) {
                InterfaceC33585x type = interfaceC33561b0.getType();
                InterfaceC33567f interfaceC33567f = type instanceof InterfaceC33567f ? (InterfaceC33567f) type : null;
                if (interfaceC33567f == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + interfaceC33561b0);
                }
                AbstractC36466d0 abstractC36466d0M146256k = c11.m146082g().m146256k(interfaceC33567f, c36031aM146294b, true);
                pairM144207a = C35632j1.m144207a(abstractC36466d0M146256k, c11.m146079d().mo145426s().m145226k(abstractC36466d0M146256k));
            } else {
                pairM144207a = C35632j1.m144207a(c11.m146082g().m146258o(interfaceC33561b0.getType(), c36031aM146294b), null);
            }
            AbstractC36466d0 abstractC36466d0 = (AbstractC36466d0) pairM144207a.component1();
            AbstractC36466d0 abstractC36466d02 = (AbstractC36466d0) pairM144207a.component2();
            if (C35645f0.m144267g(function.getName().m147338b(), "equals") && jValueParameters.size() == 1 && C35645f0.m144267g(c11.m146079d().mo145426s().m145206I(), abstractC36466d0)) {
                name = C36206f.m147335h("other");
            } else {
                name = interfaceC33561b0.getName();
                if (name == null) {
                    z11 = true;
                }
                if (name == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('p');
                    sb2.append(iM143473a);
                    name = C36206f.m147335h(sb2.toString());
                    C35645f0.m144275o(name, "identifier(\"p$index\")");
                }
            }
            boolean z12 = z11;
            C35645f0.m144275o(name, "if (function.name.asStri…(\"p$index\")\n            }");
            arrayList.add(new ValueParameterDescriptorImpl(function, null, iM143473a, interfaceC35844eM146075a, name, abstractC36466d0, false, false, false, abstractC36466d02, c11.m146076a().m146066t().mo132051a(interfaceC33561b0)));
            function = interfaceC35962w;
            z11 = z12;
        }
        return new C36018b(C35411r0.m143288a6(arrayList), z11);
    }

    /* renamed from: M */
    public final void m146213M(Set<InterfaceC35955s0> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strM146672c = C36121u.m146672c((InterfaceC35955s0) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strM146672c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM146672c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                List list2 = list;
                Collection<? extends InterfaceC35955s0> collectionM147983a = OverridingUtilsKt.m147983a(list2, new InterfaceC39210l<InterfaceC35955s0, InterfaceC35834a>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$retainMostSpecificMethods$mostSpecificMethods$1
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final InterfaceC35834a invoke(@NotNull InterfaceC35955s0 selectMostSpecificInEachOverridableGroup) {
                        C35645f0.m144276p(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                        return selectMostSpecificInEachOverridableGroup;
                    }
                });
                set.removeAll(list2);
                set.addAll(collectionM147983a);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return !mo145592b().contains(name) ? C35381h0.m142535J() : this.f134779h.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return !mo145594d().contains(name) ? C35381h0.m142535J() : this.f134783l.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return this.f134775d.invoke();
    }

    @NotNull
    /* renamed from: n */
    public final List<InterfaceC35911k> m146214n(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        NoLookupLocation noLookupLocation = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.m148275a(C36322d.f135712c.m148281c())) {
            for (C36206f c36206f : mo146162m(kindFilter, nameFilter)) {
                if (nameFilter.invoke(c36206f).booleanValue()) {
                    C36551a.m149112a(linkedHashSet, mo146093h(c36206f, noLookupLocation));
                }
            }
        }
        if (kindFilter.m148275a(C36322d.f135712c.m148282d()) && !kindFilter.m148276l().contains(AbstractC36321c.a.f135709a)) {
            for (C36206f c36206f2 : mo146165o(kindFilter, nameFilter)) {
                if (nameFilter.invoke(c36206f2).booleanValue()) {
                    linkedHashSet.addAll(mo145591a(c36206f2, noLookupLocation));
                }
            }
        }
        if (kindFilter.m148275a(C36322d.f135712c.m148287i()) && !kindFilter.m148276l().contains(AbstractC36321c.a.f135709a)) {
            for (C36206f c36206f3 : mo146176u(kindFilter, nameFilter)) {
                if (nameFilter.invoke(c36206f3).booleanValue()) {
                    linkedHashSet.addAll(mo145593c(c36206f3, noLookupLocation));
                }
            }
        }
        return C35411r0.m143288a6(linkedHashSet);
    }

    /* renamed from: p */
    public void mo146167p(@NotNull Collection<InterfaceC35955s0> result, @NotNull C36206f name) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(name, "name");
    }

    @NotNull
    /* renamed from: r */
    public final AbstractC36466d0 m146215r(@NotNull InterfaceC33579r method, @NotNull C36010d c11) {
        C35645f0.m144276p(method, "method");
        C35645f0.m144276p(c11, "c");
        return c11.m146082g().m146258o(method.getReturnType(), C36032b.m146294b(TypeUsage.COMMON, method.mo135879C().mo135861p(), false, null, 6, null));
    }

    @NotNull
    public String toString() {
        return "Lazy scope for " + mo146135D();
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC36409h<Collection<InterfaceC35911k>> m146217w() {
        return this.f134775d;
    }

    @NotNull
    /* renamed from: x */
    public final C36010d m146218x() {
        return this.f134773b;
    }

    /* renamed from: y */
    public final Set<C36206f> m146219y() {
        return (Set) C36413l.m148597a(this.f134782k, this, f134772m[2]);
    }

    @NotNull
    /* renamed from: z */
    public final InterfaceC36409h<InterfaceC36022a> m146220z() {
        return this.f134776e;
    }

    /* renamed from: G */
    public final boolean m146209G(InterfaceC33575n interfaceC33575n) {
        if (interfaceC33575n.isFinal() && interfaceC33575n.isStatic()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public final InterfaceC35920o0 m146211K(final InterfaceC33575n interfaceC33575n) {
        final C35908z c35908zM146216v = m146216v(interfaceC33575n);
        c35908zM146216v.m145729S0(null, null, null, null);
        c35908zM146216v.m145734Y0(m146208F(interfaceC33575n), C35381h0.m142535J(), mo146131A(), null, C35381h0.m142535J());
        if (C36302d.m148079K(c35908zM146216v, c35908zM146216v.getType())) {
            c35908zM146216v.m145569I0(new InterfaceC39199a<InterfaceC36410i<? extends AbstractC36283g<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$resolveProperty$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final InterfaceC36410i<? extends AbstractC36283g<?>> invoke() {
                    InterfaceC36414m interfaceC36414mM146080e = this.this$0.m146218x().m146080e();
                    final LazyJavaScope lazyJavaScope = this.this$0;
                    final InterfaceC33575n interfaceC33575n2 = interfaceC33575n;
                    final C35908z c35908z = c35908zM146216v;
                    return interfaceC36414mM146080e.mo148556e(new InterfaceC39199a<AbstractC36283g<?>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$resolveProperty$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // q50.InterfaceC39199a
                        @Nullable
                        public final AbstractC36283g<?> invoke() {
                            return lazyJavaScope.m146218x().m146076a().m146053g().mo145975a(interfaceC33575n2, c35908z);
                        }
                    });
                }
            });
        }
        this.f134773b.m146076a().m146054h().mo145976a(interfaceC33575n, c35908zM146216v);
        return c35908zM146216v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        return m146205B();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        return m146207E();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        return m146219y();
    }

    /* renamed from: v */
    public final C35908z m146216v(InterfaceC33575n interfaceC33575n) {
        C35996e c35996eM146007c1 = C35996e.m146007c1(mo146135D(), C36009c.m146075a(this.f134773b, interfaceC33575n), Modality.FINAL, C36090x.m146468d(interfaceC33575n.getVisibility()), !interfaceC33575n.isFinal(), interfaceC33575n.getName(), this.f134773b.m146076a().m146066t().mo132051a(interfaceC33575n), m146209G(interfaceC33575n));
        C35645f0.m144275o(c35996eM146007c1, "create(\n            owne…d.isFinalStatic\n        )");
        return c35996eM146007c1;
    }
}
