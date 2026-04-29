package kotlin.reflect.jvm.internal.impl.types;

import c50.C3132g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p774n2.C37850f;
import q50.InterfaceC39210l;
import v60.InterfaceC40668f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntersectionTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,120:1\n1#2:121\n1045#3:122\n1549#3:129\n1620#3,2:130\n1622#3:138\n98#4,6:123\n104#4:132\n105#4,4:134\n112#4,7:139\n99#5:133\n*S KotlinDebug\n*F\n+ 1 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n*L\n66#1:122\n89#1:129\n89#1:130,2\n89#1:138\n89#1:123,6\n89#1:132\n89#1:134,4\n89#1:139,7\n89#1:133\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class IntersectionTypeConstructor implements InterfaceC36526z0, InterfaceC40668f {

    /* renamed from: a */
    @Nullable
    public AbstractC36466d0 f135997a;

    /* renamed from: b */
    @NotNull
    public final LinkedHashSet<AbstractC36466d0> f135998b;

    /* renamed from: c */
    public final int f135999c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n*L\n1#1,328:1\n66#2:329\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$a */
    public static final class C36421a<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l f136000a;

        public C36421a(InterfaceC39210l interfaceC39210l) {
            this.f136000a = interfaceC39210l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            AbstractC36466d0 it = (AbstractC36466d0) t11;
            InterfaceC39210l interfaceC39210l = this.f136000a;
            C35645f0.m144275o(it, "it");
            String string = interfaceC39210l.invoke(it).toString();
            AbstractC36466d0 it2 = (AbstractC36466d0) t12;
            InterfaceC39210l interfaceC39210l2 = this.f136000a;
            C35645f0.m144275o(it2, "it");
            return C3132g.m5184l(string, interfaceC39210l2.invoke(it2).toString());
        }
    }

    public IntersectionTypeConstructor(@NotNull Collection<? extends AbstractC36466d0> typesToIntersect) {
        C35645f0.m144276p(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<AbstractC36466d0> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f135998b = linkedHashSet;
        this.f135999c = linkedHashSet.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @Nullable
    /* renamed from: c */
    public InterfaceC35860f mo486c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return false;
    }

    @NotNull
    public String toString() {
        return m148634j(this, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static /* synthetic */ String m148634j(IntersectionTypeConstructor intersectionTypeConstructor, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39210l = new InterfaceC39210l<AbstractC36466d0, String>() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final String invoke(@NotNull AbstractC36466d0 it) {
                    C35645f0.m144276p(it, "it");
                    return it.toString();
                }
            };
        }
        return intersectionTypeConstructor.m148638h(interfaceC39210l);
    }

    @NotNull
    /* renamed from: e */
    public final MemberScope m148635e() {
        return TypeIntersectionScope.f135703d.m148259a("member scope for intersection type", this.f135998b);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntersectionTypeConstructor) {
            return C35645f0.m144267g(this.f135998b, ((IntersectionTypeConstructor) obj).f135998b);
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC36484j0 m148636f() {
        return KotlinTypeFactory.m148652n(C36520w0.f136148b.m149062h(), this, C35381h0.m142535J(), false, m148635e(), new InterfaceC39210l<AbstractC36448f, AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$createType$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final AbstractC36484j0 invoke(@NotNull AbstractC36448f kotlinTypeRefiner) {
                C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this.this$0.mo145450a(kotlinTypeRefiner).m148636f();
            }
        });
    }

    @Nullable
    /* renamed from: g */
    public final AbstractC36466d0 m148637g() {
        return this.f135997a;
    }

    @NotNull
    /* renamed from: h */
    public final String m148638h(@NotNull final InterfaceC39210l<? super AbstractC36466d0, ? extends Object> getProperTypeRelatedToStringify) {
        C35645f0.m144276p(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return C35411r0.m143370r3(C35411r0.m143409z5(this.f135998b, new C36421a(getProperTypeRelatedToStringify)), " & ", "{", C37850f.f139769d, 0, null, new InterfaceC39210l<AbstractC36466d0, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$3
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(AbstractC36466d0 it) {
                InterfaceC39210l<AbstractC36466d0, Object> interfaceC39210l = getProperTypeRelatedToStringify;
                C35645f0.m144275o(it, "it");
                return interfaceC39210l.invoke(it).toString();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        }, 24, null);
    }

    public int hashCode() {
        return this.f135999c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: i */
    public Collection<AbstractC36466d0> mo145452i() {
        return this.f135998b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public IntersectionTypeConstructor mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection<AbstractC36466d0> collectionMo145452i = mo145452i();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo145452i, 10));
        Iterator<T> it = collectionMo145452i.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            arrayList.add(((AbstractC36466d0) it.next()).mo148718T0(kotlinTypeRefiner));
            z11 = true;
        }
        IntersectionTypeConstructor intersectionTypeConstructorM148640l = null;
        if (z11) {
            AbstractC36466d0 abstractC36466d0M148637g = m148637g();
            intersectionTypeConstructorM148640l = new IntersectionTypeConstructor(arrayList).m148640l(abstractC36466d0M148637g != null ? abstractC36466d0M148637g.mo148718T0(kotlinTypeRefiner) : null);
        }
        return intersectionTypeConstructorM148640l == null ? this : intersectionTypeConstructorM148640l;
    }

    @NotNull
    /* renamed from: l */
    public final IntersectionTypeConstructor m148640l(@Nullable AbstractC36466d0 abstractC36466d0) {
        return new IntersectionTypeConstructor(this.f135998b, abstractC36466d0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        AbstractC35802g abstractC35802gMo145453s = this.f135998b.iterator().next().mo148013J0().mo145453s();
        C35645f0.m144275o(abstractC35802gMo145453s, "intersectedTypes.iterato…xt().constructor.builtIns");
        return abstractC35802gMo145453s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        return C35381h0.m142535J();
    }

    public IntersectionTypeConstructor(Collection<? extends AbstractC36466d0> collection, AbstractC36466d0 abstractC36466d0) {
        this(collection);
        this.f135997a = abstractC36466d0;
    }
}
