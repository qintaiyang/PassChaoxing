package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import f60.InterfaceC32981b;
import h60.InterfaceC33568g;
import h60.InterfaceC33582u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36115o;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.utils.C36553c;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1620#2,3:190\n1611#2:193\n1855#2:194\n1856#2:196\n1612#2:197\n766#2:198\n857#2,2:199\n1#3:195\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n*L\n160#1:190,3\n162#1:193\n162#1:194\n162#1:196\n162#1:197\n185#1:198\n185#1:199,2\n162#1:195\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaPackageScope extends AbstractC36025d {

    /* renamed from: n */
    @NotNull
    public final InterfaceC33582u f134761n;

    /* renamed from: o */
    @NotNull
    public final LazyJavaPackageFragment f134762o;

    /* renamed from: p */
    @NotNull
    public final InterfaceC36410i<Set<String>> f134763p;

    /* renamed from: q */
    @NotNull
    public final InterfaceC36408g<C36015a, InterfaceC35854d> f134764q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$a */
    public static final class C36015a {

        /* renamed from: a */
        @NotNull
        public final C36206f f134765a;

        /* renamed from: b */
        @Nullable
        public final InterfaceC33568g f134766b;

        public C36015a(@NotNull C36206f name, @Nullable InterfaceC33568g interfaceC33568g) {
            C35645f0.m144276p(name, "name");
            this.f134765a = name;
            this.f134766b = interfaceC33568g;
        }

        @Nullable
        /* renamed from: a */
        public final InterfaceC33568g m146198a() {
            return this.f134766b;
        }

        @NotNull
        /* renamed from: b */
        public final C36206f m146199b() {
            return this.f134765a;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof C36015a) && C35645f0.m144267g(this.f134765a, ((C36015a) obj).f134765a);
        }

        public int hashCode() {
            return this.f134765a.hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$b */
    public static abstract class AbstractC36016b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$b$a */
        public static final class a extends AbstractC36016b {

            /* renamed from: a */
            @NotNull
            public final InterfaceC35854d f134767a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull InterfaceC35854d descriptor) {
                super(null);
                C35645f0.m144276p(descriptor, "descriptor");
                this.f134767a = descriptor;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC35854d m146200a() {
                return this.f134767a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$b$b */
        public static final class b extends AbstractC36016b {

            /* renamed from: a */
            @NotNull
            public static final b f134768a = new b();

            public b() {
                super(null);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$b$c */
        public static final class c extends AbstractC36016b {

            /* renamed from: a */
            @NotNull
            public static final c f134769a = new c();

            public c() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC36016b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC36016b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageScope(@NotNull final C36010d c11, @NotNull InterfaceC33582u jPackage, @NotNull LazyJavaPackageFragment ownerDescriptor) {
        super(c11);
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(jPackage, "jPackage");
        C35645f0.m144276p(ownerDescriptor, "ownerDescriptor");
        this.f134761n = jPackage;
        this.f134762o = ownerDescriptor;
        this.f134763p = c11.m146080e().mo148556e(new InterfaceC39199a<Set<? extends String>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$knownClassNamesInPackage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Set<? extends String> invoke() {
                return c11.m146076a().m146050d().mo132028a(this.mo146135D().mo145436d());
            }
        });
        this.f134764q = c11.m146080e().mo148553b(new InterfaceC39210l<C36015a, InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$classes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35854d invoke(@NotNull LazyJavaPackageScope.C36015a request) {
                C35645f0.m144276p(request, "request");
                C36202b c36202b = new C36202b(this.this$0.mo146135D().mo145436d(), request.m146199b());
                InterfaceC36114n.a aVarMo132038a = request.m146198a() != null ? c11.m146076a().m146056j().mo132038a(request.m146198a(), this.this$0.m146195S()) : c11.m146076a().m146056j().mo132040c(c36202b, this.this$0.m146195S());
                InterfaceC36116p interfaceC36116pM146657a = aVarMo132038a != null ? aVarMo132038a.m146657a() : null;
                C36202b c36202bMo132034c = interfaceC36116pM146657a != null ? interfaceC36116pM146657a.mo132034c() : null;
                if (c36202bMo132034c != null && (c36202bMo132034c.m147300l() || c36202bMo132034c.m147299k())) {
                    return null;
                }
                LazyJavaPackageScope.AbstractC36016b abstractC36016bM146197U = this.this$0.m146197U(interfaceC36116pM146657a);
                if (abstractC36016bM146197U instanceof LazyJavaPackageScope.AbstractC36016b.a) {
                    return ((LazyJavaPackageScope.AbstractC36016b.a) abstractC36016bM146197U).m146200a();
                }
                if (abstractC36016bM146197U instanceof LazyJavaPackageScope.AbstractC36016b.c) {
                    return null;
                }
                if (!(abstractC36016bM146197U instanceof LazyJavaPackageScope.AbstractC36016b.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC33568g interfaceC33568gM146198a = request.m146198a();
                if (interfaceC33568gM146198a == null) {
                    InterfaceC36004j interfaceC36004jM146050d = c11.m146076a().m146050d();
                    InterfaceC36114n.a.C42261a c42261a = aVarMo132038a instanceof InterfaceC36114n.a.C42261a ? (InterfaceC36114n.a.C42261a) aVarMo132038a : null;
                    interfaceC33568gM146198a = interfaceC36004jM146050d.mo132029b(new InterfaceC36004j.a(c36202b, c42261a != null ? c42261a.m146658b() : null, null, 4, null));
                }
                InterfaceC33568g interfaceC33568g = interfaceC33568gM146198a;
                if ((interfaceC33568g != null ? interfaceC33568g.mo135849A() : null) != LightClassOriginKind.BINARY) {
                    C36203c c36203cMo135856d = interfaceC33568g != null ? interfaceC33568g.mo135856d() : null;
                    if (c36203cMo135856d == null || c36203cMo135856d.m147305d() || !C35645f0.m144267g(c36203cMo135856d.m147306e(), this.this$0.mo146135D().mo145436d())) {
                        return null;
                    }
                    LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(c11, this.this$0.mo146135D(), interfaceC33568g, null, 8, null);
                    c11.m146076a().m146051e().mo146022a(lazyJavaClassDescriptor);
                    return lazyJavaClassDescriptor;
                }
                throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + interfaceC33568g + "\nClassId: " + c36202b + "\nfindKotlinClass(JavaClass) = " + C36115o.m146660a(c11.m146076a().m146056j(), interfaceC33568g, this.this$0.m146195S()) + "\nfindKotlinClass(ClassId) = " + C36115o.m146661b(c11.m146076a().m146056j(), c36202b, this.this$0.m146195S()) + '\n');
            }
        });
    }

    /* renamed from: P */
    public final InterfaceC35854d m146192P(C36206f c36206f, InterfaceC33568g interfaceC33568g) {
        if (!C36208h.f135306a.m147345a(c36206f)) {
            return null;
        }
        Set<String> setInvoke = this.f134763p.invoke();
        if (interfaceC33568g != null || setInvoke == null || setInvoke.contains(c36206f.m147338b())) {
            return this.f134764q.invoke(new C36015a(c36206f, interfaceC33568g));
        }
        return null;
    }

    @Nullable
    /* renamed from: Q */
    public final InterfaceC35854d m146193Q(@NotNull InterfaceC33568g javaClass) {
        C35645f0.m144276p(javaClass, "javaClass");
        return m146192P(javaClass.getName(), javaClass);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public InterfaceC35854d mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return m146192P(name, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public LazyJavaPackageFragment mo146135D() {
        return this.f134762o;
    }

    /* renamed from: U */
    public final AbstractC36016b m146197U(InterfaceC36116p interfaceC36116p) {
        if (interfaceC36116p == null) {
            return AbstractC36016b.b.f134768a;
        }
        if (interfaceC36116p.mo132033b().m146578c() != KotlinClassHeader.Kind.CLASS) {
            return AbstractC36016b.c.f134769a;
        }
        InterfaceC35854d interfaceC35854dM146523l = m146218x().m146076a().m146048b().m146523l(interfaceC36116p);
        return interfaceC35854dM146523l != null ? new AbstractC36016b.a(interfaceC35854dM146523l) : AbstractC36016b.b.f134768a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        C36322d.a aVar = C36322d.f135712c;
        if (!kindFilter.m148275a(aVar.m148283e() | aVar.m148281c())) {
            return C35381h0.m142535J();
        }
        Collection<InterfaceC35911k> collectionInvoke = m146217w().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC35911k interfaceC35911k = (InterfaceC35911k) obj;
            if (interfaceC35911k instanceof InterfaceC35854d) {
                C36206f name = ((InterfaceC35854d) interfaceC35911k).getName();
                C35645f0.m144275o(name, "it.name");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: m */
    public Set<C36206f> mo146162m(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        if (!kindFilter.m148275a(C36322d.f135712c.m148283e())) {
            return C35424v1.m143436k();
        }
        Set<String> setInvoke = this.f134763p.invoke();
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(C36206f.m147335h((String) it.next()));
            }
            return hashSet;
        }
        InterfaceC33582u interfaceC33582u = this.f134761n;
        if (interfaceC39210l == null) {
            interfaceC39210l = FunctionsKt.m149102a();
        }
        Collection<InterfaceC33568g> collectionMo135885z = interfaceC33582u.mo135885z(interfaceC39210l);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC33568g interfaceC33568g : collectionMo135885z) {
            C36206f name = interfaceC33568g.mo135849A() == LightClassOriginKind.SOURCE ? null : interfaceC33568g.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: o */
    public Set<C36206f> mo146165o(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        return C35424v1.m143436k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: q */
    public InterfaceC36022a mo146169q() {
        return InterfaceC36022a.a.f134797a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: s */
    public void mo146172s(@NotNull Collection<InterfaceC35955s0> result, @NotNull C36206f name) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: u */
    public Set<C36206f> mo146176u(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        return C35424v1.m143436k();
    }

    /* renamed from: S */
    public final C37674e m146195S() {
        return C36553c.m149129a(m146218x().m146076a().m146048b().m146515d().m148490g());
    }
}
