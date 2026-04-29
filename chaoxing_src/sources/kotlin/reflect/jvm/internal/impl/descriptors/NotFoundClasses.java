package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35884f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35887g0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35894l;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36483j;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class NotFoundClasses {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36414m f134174a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35855d0 f134175b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36407f<C36203c, InterfaceC35864g0> f134176c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36407f<C35828a, InterfaceC35854d> f134177d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$a */
    public static final class C35828a {

        /* renamed from: a */
        @NotNull
        public final C36202b f134178a;

        /* renamed from: b */
        @NotNull
        public final List<Integer> f134179b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C35828a)) {
                return false;
            }
            C35828a c35828a = (C35828a) obj;
            return C35645f0.m144267g(this.f134178a, c35828a.f134178a) && C35645f0.m144267g(this.f134179b, c35828a.f134179b);
        }

        public C35828a(@NotNull C36202b classId, @NotNull List<Integer> typeParametersCount) {
            C35645f0.m144276p(classId, "classId");
            C35645f0.m144276p(typeParametersCount, "typeParametersCount");
            this.f134178a = classId;
            this.f134179b = typeParametersCount;
        }

        @NotNull
        /* renamed from: a */
        public final C36202b m145361a() {
            return this.f134178a;
        }

        @NotNull
        /* renamed from: b */
        public final List<Integer> m145362b() {
            return this.f134179b;
        }

        public int hashCode() {
            return (this.f134178a.hashCode() * 31) + this.f134179b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClassRequest(classId=" + this.f134178a + ", typeParametersCount=" + this.f134179b + ')';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNotFoundClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotFoundClasses.kt\norg/jetbrains/kotlin/descriptors/NotFoundClasses$MockClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1549#2:101\n1620#2,3:102\n*S KotlinDebug\n*F\n+ 1 NotFoundClasses.kt\norg/jetbrains/kotlin/descriptors/NotFoundClasses$MockClassDescriptor\n*L\n55#1:101\n55#1:102,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$b */
    public static final class C35829b extends AbstractC35884f {

        /* renamed from: j */
        public final boolean f134180j;

        /* renamed from: k */
        @NotNull
        public final List<InterfaceC35967y0> f134181k;

        /* renamed from: l */
        @NotNull
        public final C36483j f134182l;

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @Nullable
        /* renamed from: B */
        public InterfaceC35851c mo458B() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @Nullable
        /* renamed from: h0 */
        public AbstractC35969z0<AbstractC36484j0> mo471h0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35884f, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
        public boolean isExternal() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        public boolean isInline() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
        /* renamed from: j0 */
        public boolean mo473j0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        /* renamed from: m0 */
        public boolean mo475m0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
        /* renamed from: r0 */
        public boolean mo479r0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @Nullable
        /* renamed from: t0 */
        public InterfaceC35854d mo481t0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        /* renamed from: w */
        public boolean mo483w() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        /* renamed from: x */
        public boolean mo484x() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        /* renamed from: y */
        public boolean mo485y() {
            return false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35829b(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35911k container, @NotNull C36206f name, boolean z11, int i11) {
            super(storageManager, container, name, InterfaceC35957t0.f134543a, false);
            C35645f0.m144276p(storageManager, "storageManager");
            C35645f0.m144276p(container, "container");
            C35645f0.m144276p(name, "name");
            this.f134180j = z11;
            C41568l c41568lM168316W1 = C41577u.m168316W1(0, i11);
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(c41568lM168316W1, 10));
            Iterator<Integer> it = c41568lM168316W1.iterator();
            while (it.hasNext()) {
                int iNextInt = ((AbstractC35366c1) it).nextInt();
                InterfaceC35844e interfaceC35844eM145396b = InterfaceC35844e.f134204w0.m145396b();
                Variance variance = Variance.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(iNextInt);
                arrayList.add(C35887g0.m145554N0(this, interfaceC35844eM145396b, false, variance, C36206f.m147335h(sb2.toString()), iNextInt, storageManager));
            }
            this.f134181k = arrayList;
            this.f134182l = new C36483j(this, TypeParameterUtilsKt.m145378d(this), C35421u1.m143431f(DescriptorUtilsKt.m148123p(this).mo145426s().m145224i()), storageManager);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @NotNull
        /* renamed from: G0, reason: merged with bridge method [inline-methods] */
        public MemberScope.C36317b mo480s0() {
            return MemberScope.C36317b.f135693b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
        @NotNull
        /* renamed from: H0, reason: merged with bridge method [inline-methods] */
        public C36483j mo477q() {
            return this.f134182l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
        @NotNull
        /* renamed from: I0, reason: merged with bridge method [inline-methods] */
        public MemberScope.C36317b mo476p0(@NotNull AbstractC36448f kotlinTypeRefiner) {
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            return MemberScope.C36317b.f135693b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
        @NotNull
        public InterfaceC35844e getAnnotations() {
            return InterfaceC35844e.f134204w0.m145396b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
        @NotNull
        public AbstractC35954s getVisibility() {
            AbstractC35954s PUBLIC = C35925r.f134479e;
            C35645f0.m144275o(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @NotNull
        /* renamed from: h */
        public ClassKind mo470h() {
            return ClassKind.CLASS;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
        @NotNull
        /* renamed from: i */
        public Modality mo472i() {
            return Modality.FINAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
        /* renamed from: k */
        public boolean mo474k() {
            return this.f134180j;
        }

        @NotNull
        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
        @NotNull
        /* renamed from: v */
        public List<InterfaceC35967y0> mo482v() {
            return this.f134181k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @NotNull
        /* renamed from: f */
        public Collection<InterfaceC35851c> mo469f() {
            return C35424v1.m143436k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
        @NotNull
        /* renamed from: r */
        public Collection<InterfaceC35854d> mo478r() {
            return C35381h0.m142535J();
        }
    }

    public NotFoundClasses(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(module, "module");
        this.f134174a = storageManager;
        this.f134175b = module;
        this.f134176c = storageManager.mo148552a(new InterfaceC39210l<C36203c, InterfaceC35864g0>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$packageFragments$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35864g0 invoke(@NotNull C36203c fqName) {
                C35645f0.m144276p(fqName, "fqName");
                return new C35894l(this.this$0.f134175b, fqName);
            }
        });
        this.f134177d = storageManager.mo148552a(new InterfaceC39210l<C35828a, InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$classes$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35854d invoke(@NotNull NotFoundClasses.C35828a c35828a) {
                InterfaceC35911k interfaceC35911kM145360d;
                C35645f0.m144276p(c35828a, "<name for destructuring parameter 0>");
                C36202b c36202bM145361a = c35828a.m145361a();
                List<Integer> listM145362b = c35828a.m145362b();
                if (c36202bM145361a.m147299k()) {
                    throw new UnsupportedOperationException("Unresolved local class: " + c36202bM145361a);
                }
                C36202b c36202bM147295g = c36202bM145361a.m147295g();
                if (c36202bM147295g == null || (interfaceC35911kM145360d = this.this$0.m145360d(c36202bM147295g, C35411r0.m143314g2(listM145362b, 1))) == null) {
                    InterfaceC36407f interfaceC36407f = this.this$0.f134176c;
                    C36203c c36203cM147296h = c36202bM145361a.m147296h();
                    C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
                    interfaceC35911kM145360d = (InterfaceC35857e) interfaceC36407f.invoke(c36203cM147296h);
                }
                InterfaceC35911k interfaceC35911k = interfaceC35911kM145360d;
                boolean zM147300l = c36202bM145361a.m147300l();
                InterfaceC36414m interfaceC36414m = this.this$0.f134174a;
                C36206f c36206fM147298j = c36202bM145361a.m147298j();
                C35645f0.m144275o(c36206fM147298j, "classId.shortClassName");
                Integer num = (Integer) C35411r0.m143210L2(listM145362b);
                return new NotFoundClasses.C35829b(interfaceC36414m, interfaceC35911k, c36206fM147298j, zM147300l, num != null ? num.intValue() : 0);
            }
        });
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC35854d m145360d(@NotNull C36202b classId, @NotNull List<Integer> typeParametersCount) {
        C35645f0.m144276p(classId, "classId");
        C35645f0.m144276p(typeParametersCount, "typeParametersCount");
        return this.f134177d.invoke(new C35828a(classId, typeParametersCount));
    }
}
