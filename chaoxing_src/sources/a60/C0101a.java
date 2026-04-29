package a60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35887g0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36432b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1549#2:140\n1620#2,3:141\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n*L\n51#1:140\n51#1:141,3\n*E\n"})
/* renamed from: a60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0101a extends AbstractC35874a {

    /* renamed from: n */
    @NotNull
    public static final a f324n = new a(null);

    /* renamed from: o */
    @NotNull
    public static final C36202b f325o = new C36202b(C35803h.f134011v, C36206f.m147335h("Function"));

    /* renamed from: p */
    @NotNull
    public static final C36202b f326p = new C36202b(C35803h.f134008s, C36206f.m147335h("KFunction"));

    /* renamed from: g */
    @NotNull
    public final InterfaceC36414m f327g;

    /* renamed from: h */
    @NotNull
    public final InterfaceC35864g0 f328h;

    /* renamed from: i */
    @NotNull
    public final FunctionClassKind f329i;

    /* renamed from: j */
    public final int f330j;

    /* renamed from: k */
    @NotNull
    public final b f331k;

    /* renamed from: l */
    @NotNull
    public final C0102b f332l;

    /* renamed from: m */
    @NotNull
    public final List<InterfaceC35967y0> f333m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a60.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1549#2:140\n1620#2,2:141\n1549#2:143\n1620#2,3:144\n1622#2:147\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor\n*L\n109#1:140\n109#1:141,2\n113#1:143\n113#1:144,3\n109#1:147\n*E\n"})
    /* renamed from: a60.a$b */
    public final class b extends AbstractC36432b {
        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        /* renamed from: d */
        public boolean mo487d() {
            return true;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: a60.a$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f335a;

            static {
                int[] iArr = new int[FunctionClassKind.values().length];
                try {
                    iArr[FunctionClassKind.Function.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FunctionClassKind.KFunction.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FunctionClassKind.SuspendFunction.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FunctionClassKind.KSuspendFunction.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f335a = iArr;
            }
        }

        public b() {
            super(C0101a.this.f327g);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        public List<InterfaceC35967y0> getParameters() {
            return C0101a.this.f333m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: k */
        public Collection<AbstractC36466d0> mo488k() {
            List listM142517l;
            int i11 = a.f335a[C0101a.this.m463Q0().ordinal()];
            if (i11 == 1) {
                listM142517l = C35378g0.m142517l(C0101a.f325o);
            } else if (i11 == 2) {
                listM142517l = C35381h0.m142542Q(C0101a.f326p, new C36202b(C35803h.f134011v, FunctionClassKind.Function.numberedClassName(C0101a.this.m459M0())));
            } else if (i11 == 3) {
                listM142517l = C35378g0.m142517l(C0101a.f325o);
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                listM142517l = C35381h0.m142542Q(C0101a.f326p, new C36202b(C35803h.f134003n, FunctionClassKind.SuspendFunction.numberedClassName(C0101a.this.m459M0())));
            }
            InterfaceC35855d0 interfaceC35855d0Mo468b = C0101a.this.f328h.mo468b();
            List<C36202b> list = listM142517l;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            for (C36202b c36202b : list) {
                InterfaceC35854d interfaceC35854dM145352a = FindClassInModuleKt.m145352a(interfaceC35855d0Mo468b, c36202b);
                if (interfaceC35854dM145352a == null) {
                    throw new IllegalStateException(("Built-in class " + c36202b + " not found").toString());
                }
                List listM143233P5 = C35411r0.m143233P5(getParameters(), interfaceC35854dM145352a.mo477q().getParameters().size());
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(listM143233P5, 10));
                Iterator it = listM143233P5.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C36470e1(((InterfaceC35967y0) it.next()).mo145407u()));
                }
                arrayList.add(KotlinTypeFactory.m148645g(C36520w0.f136148b.m149062h(), interfaceC35854dM145352a, arrayList2));
            }
            return C35411r0.m143288a6(arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: o */
        public InterfaceC35963w0 mo489o() {
            return InterfaceC35963w0.a.f134545a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36432b
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public C0101a mo486c() {
            return C0101a.this;
        }

        @NotNull
        public String toString() {
            return mo486c().toString();
        }
    }

    @Nullable
    /* renamed from: N0 */
    public Void m460N0() {
        return null;
    }

    @Nullable
    /* renamed from: U0 */
    public Void m467U0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: h0 */
    public AbstractC35969z0<AbstractC36484j0> mo471h0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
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

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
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
    public C0101a(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35864g0 containingDeclaration, @NotNull FunctionClassKind functionKind, int i11) {
        super(storageManager, functionKind.numberedClassName(i11));
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(functionKind, "functionKind");
        this.f327g = storageManager;
        this.f328h = containingDeclaration;
        this.f329i = functionKind;
        this.f330j = i11;
        this.f331k = new b();
        this.f332l = new C0102b(storageManager, this);
        ArrayList arrayList = new ArrayList();
        C41568l c41568l = new C41568l(1, i11);
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(c41568l, 10));
        Iterator<Integer> it = c41568l.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC35366c1) it).nextInt();
            Variance variance = Variance.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iNextInt);
            m452G0(arrayList, this, variance, sb2.toString());
            arrayList2.add(C35487h2.f133515a);
        }
        m452G0(arrayList, this, Variance.OUT_VARIANCE, "R");
        this.f333m = C35411r0.m143288a6(arrayList);
    }

    /* renamed from: G0 */
    public static final void m452G0(ArrayList<InterfaceC35967y0> arrayList, C0101a c0101a, Variance variance, String str) {
        arrayList.add(C35887g0.m145554N0(c0101a, InterfaceC35844e.f134204w0.m145396b(), false, variance, C36206f.m147335h(str), arrayList.size(), c0101a.f327g));
    }

    /* renamed from: M0 */
    public final int m459M0() {
        return this.f330j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35864g0 mo468b() {
        return this.f328h;
    }

    @NotNull
    /* renamed from: Q0 */
    public final FunctionClassKind m463Q0() {
        return this.f329i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public MemberScope.C36317b mo480s0() {
        return MemberScope.C36317b.f135693b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public C0102b mo476p0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f332l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return InterfaceC35844e.f134204w0.m145396b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
        C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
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
        return ClassKind.INTERFACE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        return Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        return this.f331k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        return this.f333m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: B */
    public /* bridge */ /* synthetic */ InterfaceC35851c mo458B() {
        return (InterfaceC35851c) m467U0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC35851c> mo469f() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC35854d> mo478r() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: t0 */
    public /* bridge */ /* synthetic */ InterfaceC35854d mo481t0() {
        return (InterfaceC35854d) m460N0();
    }

    @NotNull
    public String toString() {
        String strM147338b = getName().m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        return strM147338b;
    }
}
