package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSubstitutingScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubstitutingScope.kt\norg/jetbrains/kotlin/resolve/scopes/SubstitutingScope\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n361#2,3:112\n364#2,4:116\n19#3:115\n1#4:120\n*S KotlinDebug\n*F\n+ 1 SubstitutingScope.kt\norg/jetbrains/kotlin/resolve/scopes/SubstitutingScope\n*L\n52#1:112,3\n52#1:116,4\n54#1:115\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SubstitutingScope implements MemberScope {

    /* renamed from: b */
    @NotNull
    public final MemberScope f135698b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35477f0 f135699c;

    /* renamed from: d */
    @NotNull
    public final TypeSubstitutor f135700d;

    /* renamed from: e */
    @Nullable
    public Map<InterfaceC35911k, InterfaceC35911k> f135701e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC35477f0 f135702f;

    public SubstitutingScope(@NotNull MemberScope workerScope, @NotNull final TypeSubstitutor givenSubstitutor) {
        C35645f0.m144276p(workerScope, "workerScope");
        C35645f0.m144276p(givenSubstitutor, "givenSubstitutor");
        this.f135698b = workerScope;
        this.f135699c = C35485h0.m143661c(new InterfaceC39199a<TypeSubstitutor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope$substitutor$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final TypeSubstitutor invoke() {
                return givenSubstitutor.m148706j().m148896c();
            }
        });
        AbstractC36473f1 abstractC36473f1M148706j = givenSubstitutor.m148706j();
        C35645f0.m144275o(abstractC36473f1M148706j, "givenSubstitutor.substitution");
        this.f135700d = CapturedTypeConstructorKt.m148009f(abstractC36473f1M148706j, false, 1, null).m148896c();
        this.f135702f = C35485h0.m143661c(new InterfaceC39199a<Collection<? extends InterfaceC35911k>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope$_allDescriptors$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Collection<? extends InterfaceC35911k> invoke() {
                SubstitutingScope substitutingScope = this.this$0;
                return substitutingScope.m148256l(InterfaceC36326h.a.m148293a(substitutingScope.f135698b, null, null, 3, null));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<? extends InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return m148256l(this.f135698b.mo145591a(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        return this.f135698b.mo145592b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<? extends InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return m148256l(this.f135698b.mo145593c(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        return this.f135698b.mo145594d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @Nullable
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        return this.f135698b.mo145546f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return m148255k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        InterfaceC35860f interfaceC35860fMo146093h = this.f135698b.mo146093h(name, location);
        if (interfaceC35860fMo146093h != null) {
            return (InterfaceC35860f) m148257m(interfaceC35860fMo146093h);
        }
        return null;
    }

    /* renamed from: k */
    public final Collection<InterfaceC35911k> m148255k() {
        return (Collection) this.f135702f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final <D extends InterfaceC35911k> Collection<D> m148256l(Collection<? extends D> collection) {
        if (this.f135700d.m148707k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetM149118g = C36551a.m149118g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetM149118g.add(m148257m((InterfaceC35911k) it.next()));
        }
        return linkedHashSetM149118g;
    }

    /* renamed from: m */
    public final <D extends InterfaceC35911k> D m148257m(D d11) {
        if (this.f135700d.m148707k()) {
            return d11;
        }
        if (this.f135701e == null) {
            this.f135701e = new HashMap();
        }
        Map<InterfaceC35911k, InterfaceC35911k> map = this.f135701e;
        C35645f0.m144273m(map);
        InterfaceC35911k interfaceC35911kMo145415c = map.get(d11);
        if (interfaceC35911kMo145415c == null) {
            if (!(d11 instanceof InterfaceC35961v0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d11).toString());
            }
            interfaceC35911kMo145415c = ((InterfaceC35961v0) d11).mo145415c(this.f135700d);
            if (interfaceC35911kMo145415c == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d11 + " substitution fails");
            }
            map.put(d11, interfaceC35911kMo145415c);
        }
        D d12 = (D) interfaceC35911kMo145415c;
        C35645f0.m144274n(d12, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return d12;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: e */
    public void mo146092e(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b) {
        MemberScope.C36316a.m148246a(this, c36206f, interfaceC32981b);
    }
}
