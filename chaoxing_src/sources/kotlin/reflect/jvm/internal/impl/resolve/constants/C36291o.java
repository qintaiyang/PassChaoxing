package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36291o extends AbstractC36283g<b> {

    /* renamed from: b */
    @NotNull
    public static final a f135661b = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @Nullable
        /* renamed from: a */
        public final AbstractC36283g<?> m148059a(@NotNull AbstractC36466d0 argumentType) {
            C35645f0.m144276p(argumentType, "argumentType");
            if (C36469e0.m148892a(argumentType)) {
                return null;
            }
            AbstractC36466d0 type = argumentType;
            int i11 = 0;
            while (AbstractC35802g.m145172c0(type)) {
                type = ((InterfaceC36437c1) C35411r0.m143347m5(type.mo148011H0())).getType();
                C35645f0.m144275o(type, "type.arguments.single().type");
                i11++;
            }
            InterfaceC35860f interfaceC35860fMo486c = type.mo148013J0().mo486c();
            if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
                C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(interfaceC35860fMo486c);
                return c36202bM148118k == null ? new C36291o(new b.a(argumentType)) : new C36291o(c36202bM148118k, i11);
            }
            if (!(interfaceC35860fMo486c instanceof InterfaceC35967y0)) {
                return null;
            }
            C36202b c36202bM147291m = C36202b.m147291m(C35803h.a.f134055b.m147324l());
            C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.FqNames.any.toSafe())");
            return new C36291o(c36202bM147291m, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.o$b */
    public static abstract class b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.o$b$a */
        public static final class a extends b {

            /* renamed from: a */
            @NotNull
            public final AbstractC36466d0 f135662a;

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && C35645f0.m144267g(this.f135662a, ((a) obj).f135662a);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull AbstractC36466d0 type) {
                super(null);
                C35645f0.m144276p(type, "type");
                this.f135662a = type;
            }

            @NotNull
            /* renamed from: a */
            public final AbstractC36466d0 m148060a() {
                return this.f135662a;
            }

            public int hashCode() {
                return this.f135662a.hashCode();
            }

            @NotNull
            public String toString() {
                return "LocalClass(type=" + this.f135662a + ')';
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.o$b$b, reason: collision with other inner class name */
        public static final class C42264b extends b {

            /* renamed from: a */
            @NotNull
            public final C36282f f135663a;

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C42264b) && C35645f0.m144267g(this.f135663a, ((C42264b) obj).f135663a);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C42264b(@NotNull C36282f value) {
                super(null);
                C35645f0.m144276p(value, "value");
                this.f135663a = value;
            }

            /* renamed from: a */
            public final int m148061a() {
                return this.f135663a.m148047c();
            }

            @NotNull
            /* renamed from: b */
            public final C36202b m148062b() {
                return this.f135663a.m148048d();
            }

            @NotNull
            /* renamed from: c */
            public final C36282f m148063c() {
                return this.f135663a;
            }

            public int hashCode() {
                return this.f135663a.hashCode();
            }

            @NotNull
            public String toString() {
                return "NormalClass(value=" + this.f135663a + ')';
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36291o(@NotNull b value) {
        super(value);
        C35645f0.m144276p(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36291o(@NotNull C36282f value) {
        this(new b.C42264b(value));
        C35645f0.m144276p(value, "value");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: a */
    public AbstractC36466d0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        C36520w0 c36520w0M149062h = C36520w0.f136148b.m149062h();
        InterfaceC35854d interfaceC35854dM145201E = module.mo145426s().m145201E();
        C35645f0.m144275o(interfaceC35854dM145201E, "module.builtIns.kClass");
        return KotlinTypeFactory.m148645g(c36520w0M149062h, interfaceC35854dM145201E, C35378g0.m142517l(new C36470e1(m148058c(module))));
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC36466d0 m148058c(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        b bVarMo148049b = mo148049b();
        if (bVarMo148049b instanceof b.a) {
            return ((b.a) mo148049b()).m148060a();
        }
        if (!(bVarMo148049b instanceof b.C42264b)) {
            throw new NoWhenBranchMatchedException();
        }
        C36282f c36282fM148063c = ((b.C42264b) mo148049b()).m148063c();
        C36202b c36202bM148045a = c36282fM148063c.m148045a();
        int iM148046b = c36282fM148063c.m148046b();
        InterfaceC35854d interfaceC35854dM145352a = FindClassInModuleKt.m145352a(module, c36202bM148045a);
        if (interfaceC35854dM145352a == null) {
            ErrorTypeKind errorTypeKind = ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE;
            String string = c36202bM148045a.toString();
            C35645f0.m144275o(string, "classId.toString()");
            return C40218h.m163386d(errorTypeKind, string, String.valueOf(iM148046b));
        }
        AbstractC36484j0 abstractC36484j0Mo145407u = interfaceC35854dM145352a.mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "descriptor.defaultType");
        AbstractC36466d0 abstractC36466d0M149030y = TypeUtilsKt.m149030y(abstractC36484j0Mo145407u);
        for (int i11 = 0; i11 < iM148046b; i11++) {
            abstractC36466d0M149030y = module.mo145426s().m145227l(Variance.INVARIANT, abstractC36466d0M149030y);
            C35645f0.m144275o(abstractC36466d0M149030y, "module.builtIns.getArray…Variance.INVARIANT, type)");
        }
        return abstractC36466d0M149030y;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36291o(@NotNull C36202b classId, int i11) {
        this(new C36282f(classId, i11));
        C35645f0.m144276p(classId, "classId");
    }
}
