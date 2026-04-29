package kotlin.reflect.jvm.internal.impl.renderer;

import com.alibaba.android.arouter.utils.C3734b;
import com.umeng.analytics.pro.C30777bt;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import junit.framework.C35212b;
import kotlin.C35485h0;
import kotlin.C35487h2;
import kotlin.InterfaceC35477f0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35799f;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35916m0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35960v;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36277a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36278b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36291o;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36494m1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36429a;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36495n;
import kotlin.reflect.jvm.internal.impl.types.C36496n0;
import kotlin.reflect.jvm.internal.impl.types.C36502q0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.C36661c;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36694s0;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import p774n2.C37850f;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import t60.C40216f;
import t60.C40217g;
import t60.C40218h;
import w60.C41138a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDescriptorRendererImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1205:1\n2624#2,3:1206\n766#2:1209\n857#2,2:1210\n1549#2:1212\n1620#2,3:1213\n766#2:1216\n857#2,2:1217\n1549#2:1219\n1620#2,3:1220\n1549#2:1223\n1620#2,3:1224\n2624#2,3:1228\n2624#2,3:1231\n766#2:1234\n857#2,2:1235\n1620#2,3:1237\n1#3:1227\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n*L\n183#1:1206,3\n483#1:1209\n483#1:1210,2\n484#1:1212\n484#1:1213,3\n486#1:1216\n486#1:1217,2\n486#1:1219\n486#1:1220,3\n488#1:1223\n488#1:1224,3\n587#1:1228,3\n589#1:1231,3\n805#1:1234\n805#1:1235,2\n828#1:1237,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DescriptorRendererImpl extends DescriptorRenderer implements InterfaceC36253b {

    /* renamed from: l */
    @NotNull
    public final DescriptorRendererOptionsImpl f135546l;

    /* renamed from: m */
    @NotNull
    public final InterfaceC35477f0 f135547m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$a */
    public final class C36247a implements InterfaceC35915m<C35487h2, StringBuilder> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$a$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f135549a;

            static {
                int[] iArr = new int[PropertyAccessorRenderingPolicy.values().length];
                try {
                    iArr[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f135549a = iArr;
            }
        }

        public C36247a() {
        }

        /* renamed from: A */
        public void m147844A(@NotNull InterfaceC35850b1 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147758U1(descriptor, true, builder, true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C35487h2 mo145571a(InterfaceC35854d interfaceC35854d, StringBuilder sb2) {
            m147845n(interfaceC35854d, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C35487h2 mo145572b(InterfaceC35912k0 interfaceC35912k0, StringBuilder sb2) {
            m147850s(interfaceC35912k0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C35487h2 mo145114c(InterfaceC35920o0 interfaceC35920o0, StringBuilder sb2) {
            m147852u(interfaceC35920o0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: d */
        public /* bridge */ /* synthetic */ C35487h2 mo145573d(InterfaceC35924q0 interfaceC35924q0, StringBuilder sb2) {
            m147854w(interfaceC35924q0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: e */
        public /* bridge */ /* synthetic */ C35487h2 mo145574e(InterfaceC35850b1 interfaceC35850b1, StringBuilder sb2) {
            m147844A(interfaceC35850b1, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: f */
        public /* bridge */ /* synthetic */ C35487h2 mo145001f(InterfaceC35909j interfaceC35909j, StringBuilder sb2) {
            m147846o(interfaceC35909j, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: g */
        public /* bridge */ /* synthetic */ C35487h2 mo145575g(InterfaceC35926r0 interfaceC35926r0, StringBuilder sb2) {
            m147855x(interfaceC35926r0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: h */
        public /* bridge */ /* synthetic */ C35487h2 mo145576h(InterfaceC35967y0 interfaceC35967y0, StringBuilder sb2) {
            m147857z(interfaceC35967y0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: i */
        public /* bridge */ /* synthetic */ C35487h2 mo145577i(InterfaceC35965x0 interfaceC35965x0, StringBuilder sb2) {
            m147856y(interfaceC35965x0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: j */
        public /* bridge */ /* synthetic */ C35487h2 mo145578j(InterfaceC35922p0 interfaceC35922p0, StringBuilder sb2) {
            m147853v(interfaceC35922p0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: k */
        public /* bridge */ /* synthetic */ C35487h2 mo145579k(InterfaceC35864g0 interfaceC35864g0, StringBuilder sb2) {
            m147849r(interfaceC35864g0, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: l */
        public /* bridge */ /* synthetic */ C35487h2 mo145115l(InterfaceC35962w interfaceC35962w, StringBuilder sb2) {
            m147847p(interfaceC35962w, sb2);
            return C35487h2.f133515a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        /* renamed from: m */
        public /* bridge */ /* synthetic */ C35487h2 mo145580m(InterfaceC35855d0 interfaceC35855d0, StringBuilder sb2) {
            m147848q(interfaceC35855d0, sb2);
            return C35487h2.f133515a;
        }

        /* renamed from: n */
        public void m147845n(@NotNull InterfaceC35854d descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147771Z0(descriptor, builder);
        }

        /* renamed from: o */
        public void m147846o(@NotNull InterfaceC35909j constructorDescriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(constructorDescriptor, "constructorDescriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147788e1(constructorDescriptor, builder);
        }

        /* renamed from: p */
        public void m147847p(@NotNull InterfaceC35962w descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147806k1(descriptor, builder);
        }

        /* renamed from: q */
        public void m147848q(@NotNull InterfaceC35855d0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147833u1(descriptor, builder, true);
        }

        /* renamed from: r */
        public void m147849r(@NotNull InterfaceC35864g0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147841y1(descriptor, builder);
        }

        /* renamed from: s */
        public void m147850s(@NotNull InterfaceC35912k0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147712A1(descriptor, builder);
        }

        /* renamed from: t */
        public final void m147851t(InterfaceC35918n0 interfaceC35918n0, StringBuilder sb2, String str) {
            int i11 = a.f135549a[DescriptorRendererImpl.this.m147814n0().ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                m147847p(interfaceC35918n0, sb2);
                return;
            }
            DescriptorRendererImpl.this.m147755T0(interfaceC35918n0, sb2);
            sb2.append(str + " for ");
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            InterfaceC35920o0 interfaceC35920o0Mo145713i0 = interfaceC35918n0.mo145713i0();
            C35645f0.m144275o(interfaceC35920o0Mo145713i0, "descriptor.correspondingProperty");
            descriptorRendererImpl.m147716C1(interfaceC35920o0Mo145713i0, sb2);
        }

        /* renamed from: u */
        public void m147852u(@NotNull InterfaceC35920o0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147716C1(descriptor, builder);
        }

        /* renamed from: v */
        public void m147853v(@NotNull InterfaceC35922p0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            m147851t(descriptor, builder, "getter");
        }

        /* renamed from: w */
        public void m147854w(@NotNull InterfaceC35924q0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            m147851t(descriptor, builder, "setter");
        }

        /* renamed from: x */
        public void m147855x(@NotNull InterfaceC35926r0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            builder.append(descriptor.getName());
        }

        /* renamed from: y */
        public void m147856y(@NotNull InterfaceC35965x0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147732K1(descriptor, builder);
        }

        /* renamed from: z */
        public void m147857z(@NotNull InterfaceC35967y0 descriptor, @NotNull StringBuilder builder) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(builder, "builder");
            DescriptorRendererImpl.this.m147744P1(descriptor, builder, true);
        }
    }

    /* renamed from: K1 */
    public final void m147732K1(InterfaceC35965x0 interfaceC35965x0, StringBuilder sb2) {
        m147710X0(this, sb2, interfaceC35965x0, null, 2, null);
        AbstractC35954s visibility = interfaceC35965x0.getVisibility();
        C35645f0.m144275o(visibility, "typeAlias.visibility");
        m147766X1(visibility, sb2);
        m147821p1(interfaceC35965x0, sb2);
        sb2.append(m147815n1("typealias"));
        sb2.append(" ");
        m147833u1(interfaceC35965x0, sb2, true);
        List<InterfaceC35967y0> listMo482v = interfaceC35965x0.mo482v();
        C35645f0.m144275o(listMo482v, "typeAlias.declaredTypeParameters");
        m147750R1(listMo482v, sb2, false);
        m147768Y0(interfaceC35965x0, sb2);
        sb2.append(" = ");
        sb2.append(mo147688y(interfaceC35965x0.mo145858z0()));
    }

    /* renamed from: O */
    public final void m147740O(StringBuilder sb2, List<? extends InterfaceC36437c1> list) {
        C35411r0.m143360p3(list, sb2, ", ", null, null, 0, null, new InterfaceC39210l<InterfaceC36437c1, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$appendTypeProjections$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull InterfaceC36437c1 it) {
                C35645f0.m144276p(it, "it");
                if (it.mo148663b()) {
                    return "*";
                }
                DescriptorRendererImpl descriptorRendererImpl = this.this$0;
                AbstractC36466d0 type = it.getType();
                C35645f0.m144275o(type, "it.type");
                String strMo147688y = descriptorRendererImpl.mo147688y(type);
                if (it.mo148664c() == Variance.INVARIANT) {
                    return strMo147688y;
                }
                return it.mo148664c() + C34207e.f129636e + strMo147688y;
            }
        }, 60, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* renamed from: e1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m147788e1(InterfaceC35909j interfaceC35909j, StringBuilder sb2) {
        boolean z11;
        InterfaceC35851c interfaceC35851cMo458B;
        m147710X0(this, sb2, interfaceC35909j, null, 2, null);
        if (this.f135546l.m147878U() || interfaceC35909j.mo145480L().mo472i() != Modality.SEALED) {
            AbstractC35954s visibility = interfaceC35909j.getVisibility();
            C35645f0.m144275o(visibility, "constructor.visibility");
            z11 = m147766X1(visibility, sb2);
        }
        m147818o1(interfaceC35909j, sb2);
        boolean z12 = m147826r0() || !interfaceC35909j.mo145488n0() || z11;
        if (z12) {
            sb2.append(m147815n1("constructor"));
        }
        InterfaceC35863g interfaceC35863gMo468b = interfaceC35909j.mo468b();
        C35645f0.m144275o(interfaceC35863gMo468b, "constructor.containingDeclaration");
        if (m147840y0()) {
            if (z12) {
                sb2.append(" ");
            }
            m147833u1(interfaceC35863gMo468b, sb2, true);
            List<InterfaceC35967y0> typeParameters = interfaceC35909j.getTypeParameters();
            C35645f0.m144275o(typeParameters, "constructor.typeParameters");
            m147750R1(typeParameters, sb2, false);
        }
        List<InterfaceC35850b1> listMo145382g = interfaceC35909j.mo145382g();
        C35645f0.m144275o(listMo145382g, "constructor.valueParameters");
        m147761V1(listMo145382g, interfaceC35909j.mo145384o0(), sb2);
        if (m147823q0() && !interfaceC35909j.mo145488n0() && (interfaceC35863gMo468b instanceof InterfaceC35854d) && (interfaceC35851cMo458B = ((InterfaceC35854d) interfaceC35863gMo468b).mo458B()) != null) {
            List<InterfaceC35850b1> listMo145382g2 = interfaceC35851cMo458B.mo145382g();
            C35645f0.m144275o(listMo145382g2, "primaryConstructor.valueParameters");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo145382g2) {
                InterfaceC35850b1 interfaceC35850b1 = (InterfaceC35850b1) obj;
                if (!interfaceC35850b1.mo145411S() && interfaceC35850b1.mo145409A0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" : ");
                sb2.append(m147815n1("this"));
                sb2.append(C35411r0.m143370r3(arrayList, ", ", "(", ")", 0, null, new InterfaceC39210l<InterfaceC35850b1, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderConstructor$1
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final CharSequence invoke(InterfaceC35850b1 interfaceC35850b12) {
                        return "";
                    }
                }, 24, null));
            }
        }
        if (m147840y0()) {
            List<InterfaceC35967y0> typeParameters2 = interfaceC35909j.getTypeParameters();
            C35645f0.m144275o(typeParameters2, "constructor.typeParameters");
            m147769Y1(typeParameters2, sb2);
        }
    }

    /* renamed from: f1 */
    public final void m147791f1(List<? extends InterfaceC35926r0> list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        int i11 = 0;
        for (InterfaceC35926r0 interfaceC35926r0 : list) {
            int i12 = i11 + 1;
            m147763W0(sb2, interfaceC35926r0, AnnotationUseSiteTarget.RECEIVER);
            AbstractC36466d0 type = interfaceC35926r0.getType();
            C35645f0.m144275o(type, "contextReceiver.type");
            sb2.append(m147800i1(type));
            if (i11 == C35381h0.m142537L(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i11 = i12;
        }
    }

    /* renamed from: g1 */
    public final void m147794g1(StringBuilder sb2, AbstractC36466d0 abstractC36466d0) {
        m147710X0(this, sb2, abstractC36466d0, null, 2, null);
        C36495n c36495n = abstractC36466d0 instanceof C36495n ? (C36495n) abstractC36466d0 : null;
        AbstractC36484j0 abstractC36484j0M148954V0 = c36495n != null ? c36495n.m148954V0() : null;
        if (C36469e0.m148892a(abstractC36466d0)) {
            if (TypeUtilsKt.m149026u(abstractC36466d0) && m147811m0()) {
                sb2.append(m147797h1(C40218h.f146504a.m163399p(abstractC36466d0)));
            } else {
                if (!(abstractC36466d0 instanceof C40216f) || m147790f0()) {
                    sb2.append(abstractC36466d0.mo148013J0().toString());
                } else {
                    sb2.append(((C40216f) abstractC36466d0).m163378S0());
                }
                sb2.append(m147734L1(abstractC36466d0.mo148011H0()));
            }
        } else if (abstractC36466d0 instanceof C36502q0) {
            sb2.append(((C36502q0) abstractC36466d0).m148889S0().toString());
        } else if (abstractC36484j0M148954V0 instanceof C36502q0) {
            sb2.append(((C36502q0) abstractC36484j0M148954V0).m148889S0().toString());
        } else {
            m147708O1(this, sb2, abstractC36466d0, null, 2, null);
        }
        if (abstractC36466d0.mo146399K0()) {
            sb2.append("?");
        }
        if (C36496n0.m148962c(abstractC36466d0)) {
            sb2.append(" & Any");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$b */
    public /* synthetic */ class C36248b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135550a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f135551b;

        static {
            int[] iArr = new int[RenderingFormat.values().length];
            try {
                iArr[RenderingFormat.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderingFormat.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f135550a = iArr;
            int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
            try {
                iArr2[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f135551b = iArr2;
        }
    }

    public DescriptorRendererImpl(@NotNull DescriptorRendererOptionsImpl options) {
        C35645f0.m144276p(options, "options");
        this.f135546l = options;
        options.m147896m0();
        this.f135547m = C35485h0.m143661c(new InterfaceC39199a<DescriptorRendererImpl>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$functionTypeAnnotationsRenderer$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final DescriptorRendererImpl invoke() {
                DescriptorRenderer descriptorRendererM147682A = this.this$0.m147682A(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$functionTypeAnnotationsRenderer$2.1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                        invoke2(interfaceC36253b);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                        C35645f0.m144276p(withOptions, "$this$withOptions");
                        withOptions.mo147789f(C35427w1.m143451C(withOptions.mo147780c(), C35381h0.m142542Q(C35803h.a.f134020C, C35803h.a.f134022D)));
                    }
                });
                C35645f0.m144274n(descriptorRendererM147682A, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
                return (DescriptorRendererImpl) descriptorRendererM147682A;
            }
        });
    }

    /* renamed from: O1 */
    public static /* synthetic */ void m147708O1(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb2, AbstractC36466d0 abstractC36466d0, InterfaceC36526z0 interfaceC36526z0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC36526z0 = abstractC36466d0.mo148013J0();
        }
        descriptorRendererImpl.m147739N1(sb2, abstractC36466d0, interfaceC36526z0);
    }

    /* renamed from: T1 */
    public static /* synthetic */ void m147709T1(DescriptorRendererImpl descriptorRendererImpl, InterfaceC35856d1 interfaceC35856d1, StringBuilder sb2, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        descriptorRendererImpl.m147753S1(interfaceC35856d1, sb2, z11);
    }

    /* renamed from: X0 */
    public static /* synthetic */ void m147710X0(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb2, InterfaceC35840a interfaceC35840a, AnnotationUseSiteTarget annotationUseSiteTarget, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.m147763W0(sb2, interfaceC35840a, annotationUseSiteTarget);
    }

    /* renamed from: A0 */
    public boolean m147711A0() {
        return this.f135546l.m147884a0();
    }

    @NotNull
    /* renamed from: B0 */
    public RenderingFormat m147713B0() {
        return this.f135546l.m147885b0();
    }

    @NotNull
    /* renamed from: C0 */
    public InterfaceC39210l<AbstractC36466d0, AbstractC36466d0> m147715C0() {
        return this.f135546l.m147886c0();
    }

    /* renamed from: D0 */
    public boolean m147717D0() {
        return this.f135546l.m147887d0();
    }

    /* renamed from: E0 */
    public boolean m147719E0() {
        return this.f135546l.m147888e0();
    }

    @NotNull
    /* renamed from: F0 */
    public DescriptorRenderer.InterfaceC36246b m147721F0() {
        return this.f135546l.m147889f0();
    }

    /* renamed from: G0 */
    public boolean m147723G0() {
        return this.f135546l.m147890g0();
    }

    /* renamed from: G1 */
    public final void m147724G1(StringBuilder sb2, AbstractC36484j0 abstractC36484j0) {
        if (C35645f0.m144267g(abstractC36484j0, C36482i1.f136097b) || C36482i1.m148926k(abstractC36484j0)) {
            sb2.append("???");
            return;
        }
        if (C40218h.m163388o(abstractC36484j0)) {
            if (!m147717D0()) {
                sb2.append("???");
                return;
            }
            InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36484j0.mo148013J0();
            C35645f0.m144274n(interfaceC36526z0Mo148013J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(m147797h1(((C40217g) interfaceC36526z0Mo148013J0).m163383f(0)));
            return;
        }
        if (C36469e0.m148892a(abstractC36484j0)) {
            m147794g1(sb2, abstractC36484j0);
        } else if (m147772Z1(abstractC36484j0)) {
            m147809l1(sb2, abstractC36484j0);
        } else {
            m147794g1(sb2, abstractC36484j0);
        }
    }

    /* renamed from: H0 */
    public boolean m147725H0() {
        return this.f135546l.m147891h0();
    }

    /* renamed from: I0 */
    public boolean m147727I0() {
        return this.f135546l.m147892i0();
    }

    /* renamed from: J0 */
    public boolean m147729J0() {
        return this.f135546l.m147893j0();
    }

    /* renamed from: K0 */
    public boolean m147731K0() {
        return this.f135546l.m147894k0();
    }

    /* renamed from: L0 */
    public boolean m147733L0() {
        return this.f135546l.m147895l0();
    }

    @NotNull
    /* renamed from: L1 */
    public String m147734L1(@NotNull List<? extends InterfaceC36437c1> typeArguments) {
        C35645f0.m144276p(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m147746Q0());
        m147740O(sb2, typeArguments);
        sb2.append(m147735M0());
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: M0 */
    public final String m147735M0() {
        return m147745Q(">");
    }

    @NotNull
    /* renamed from: M1 */
    public String m147736M1(@NotNull InterfaceC36526z0 typeConstructor) {
        C35645f0.m144276p(typeConstructor, "typeConstructor");
        InterfaceC35860f interfaceC35860fMo486c = typeConstructor.mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0 ? true : interfaceC35860fMo486c instanceof InterfaceC35854d ? true : interfaceC35860fMo486c instanceof InterfaceC35965x0) {
            return m147779b1(interfaceC35860fMo486c);
        }
        if (interfaceC35860fMo486c == null) {
            return typeConstructor instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor) typeConstructor).m148638h(new InterfaceC39210l<AbstractC36466d0, Object>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderTypeConstructor$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Object invoke(@NotNull AbstractC36466d0 it) {
                    C35645f0.m144276p(it, "it");
                    return it instanceof C36502q0 ? ((C36502q0) it).m148889S0() : it;
                }
            }) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + interfaceC35860fMo486c.getClass()).toString());
    }

    /* renamed from: N */
    public final void m147737N(StringBuilder sb2, InterfaceC35911k interfaceC35911k) {
        InterfaceC35911k interfaceC35911kMo468b;
        String name;
        if ((interfaceC35911k instanceof InterfaceC35864g0) || (interfaceC35911k instanceof InterfaceC35912k0) || (interfaceC35911kMo468b = interfaceC35911k.mo468b()) == null || (interfaceC35911kMo468b instanceof InterfaceC35855d0)) {
            return;
        }
        sb2.append(" ");
        sb2.append(m147824q1("defined in"));
        sb2.append(" ");
        C36204d c36204dM148094m = C36302d.m148094m(interfaceC35911kMo468b);
        C35645f0.m144275o(c36204dM148094m, "getFqName(containingDeclaration)");
        sb2.append(c36204dM148094m.m147317e() ? "root package" : mo147686w(c36204dM148094m));
        if (m147727I0() && (interfaceC35911kMo468b instanceof InterfaceC35864g0) && (interfaceC35911k instanceof InterfaceC35917n) && (name = ((InterfaceC35917n) interfaceC35911k).getSource().mo132017b().getName()) != null) {
            sb2.append(" ");
            sb2.append(m147824q1("in file"));
            sb2.append(" ");
            sb2.append(name);
        }
    }

    /* renamed from: O0 */
    public final Modality m147741O0(InterfaceC35835a0 interfaceC35835a0) {
        if (interfaceC35835a0 instanceof InterfaceC35854d) {
            return ((InterfaceC35854d) interfaceC35835a0).mo470h() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35835a0.mo468b();
        InterfaceC35854d interfaceC35854d = interfaceC35911kMo468b instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kMo468b : null;
        if (interfaceC35854d == null) {
            return Modality.FINAL;
        }
        if (!(interfaceC35835a0 instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) interfaceC35835a0;
        Collection<? extends CallableMemberDescriptor> collectionMo145349e = callableMemberDescriptor.mo145349e();
        C35645f0.m144275o(collectionMo145349e, "this.overriddenDescriptors");
        if (!collectionMo145349e.isEmpty() && interfaceC35854d.mo472i() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (interfaceC35854d.mo470h() != ClassKind.INTERFACE || C35645f0.m144267g(callableMemberDescriptor.getVisibility(), C35925r.f134475a)) {
            return Modality.FINAL;
        }
        Modality modalityMo472i = callableMemberDescriptor.mo472i();
        Modality modality = Modality.ABSTRACT;
        return modalityMo472i == modality ? modality : Modality.OPEN;
    }

    /* renamed from: P1 */
    public final void m147744P1(InterfaceC35967y0 interfaceC35967y0, StringBuilder sb2, boolean z11) {
        if (z11) {
            sb2.append(m147746Q0());
        }
        if (m147723G0()) {
            sb2.append("/*");
            sb2.append(interfaceC35967y0.getIndex());
            sb2.append("*/ ");
        }
        m147831t1(sb2, interfaceC35967y0.mo145405j(), "reified");
        String label = interfaceC35967y0.mo145406l().getLabel();
        boolean z12 = true;
        m147831t1(sb2, label.length() > 0, label);
        m147710X0(this, sb2, interfaceC35967y0, null, 2, null);
        m147833u1(interfaceC35967y0, sb2, z11);
        int size = interfaceC35967y0.getUpperBounds().size();
        if ((size > 1 && !z11) || size == 1) {
            AbstractC36466d0 upperBound = interfaceC35967y0.getUpperBounds().iterator().next();
            if (!AbstractC35802g.m145181j0(upperBound)) {
                sb2.append(" : ");
                C35645f0.m144275o(upperBound, "upperBound");
                sb2.append(mo147688y(upperBound));
            }
        } else if (z11) {
            for (AbstractC36466d0 upperBound2 : interfaceC35967y0.getUpperBounds()) {
                if (!AbstractC35802g.m145181j0(upperBound2)) {
                    if (z12) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    C35645f0.m144275o(upperBound2, "upperBound");
                    sb2.append(mo147688y(upperBound2));
                    z12 = false;
                }
            }
        }
        if (z11) {
            sb2.append(m147735M0());
        }
    }

    /* renamed from: Q0 */
    public final String m147746Q0() {
        return m147745Q("<");
    }

    /* renamed from: R */
    public boolean m147748R() {
        return this.f135546l.m147900t();
    }

    /* renamed from: S */
    public boolean m147751S() {
        return this.f135546l.m147901u();
    }

    /* renamed from: S1 */
    public final void m147753S1(InterfaceC35856d1 interfaceC35856d1, StringBuilder sb2, boolean z11) {
        if (z11 || !(interfaceC35856d1 instanceof InterfaceC35850b1)) {
            sb2.append(m147815n1(interfaceC35856d1.mo145430E() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Nullable
    /* renamed from: T */
    public InterfaceC39210l<InterfaceC35842c, Boolean> m147754T() {
        return this.f135546l.m147902v();
    }

    /* renamed from: U */
    public boolean m147756U() {
        return this.f135546l.m147903w();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* renamed from: U1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m147758U1(InterfaceC35850b1 interfaceC35850b1, boolean z11, StringBuilder sb2, boolean z12) {
        boolean z13;
        if (z12) {
            sb2.append(m147815n1("value-parameter"));
            sb2.append(" ");
        }
        if (m147723G0()) {
            sb2.append("/*");
            sb2.append(interfaceC35850b1.getIndex());
            sb2.append("*/ ");
        }
        m147710X0(this, sb2, interfaceC35850b1, null, 2, null);
        m147831t1(sb2, interfaceC35850b1.mo145413x0(), "crossinline");
        m147831t1(sb2, interfaceC35850b1.mo145412v0(), "noinline");
        boolean z14 = false;
        if (m147834v0()) {
            InterfaceC35834a interfaceC35834aMo468b = interfaceC35850b1.mo468b();
            InterfaceC35851c interfaceC35851c = interfaceC35834aMo468b instanceof InterfaceC35851c ? (InterfaceC35851c) interfaceC35834aMo468b : null;
            z13 = interfaceC35851c != null && interfaceC35851c.mo145488n0();
        }
        if (z13) {
            m147831t1(sb2, m147748R(), "actual");
        }
        m147764W1(interfaceC35850b1, z11, sb2, z12, z13);
        if (m147765X() != null) {
            if (mo147783d() ? interfaceC35850b1.mo145411S() : DescriptorUtilsKt.m148110c(interfaceC35850b1)) {
                z14 = true;
            }
        }
        if (z14) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" = ");
            InterfaceC39210l<InterfaceC35850b1, String> interfaceC39210lM147765X = m147765X();
            C35645f0.m144273m(interfaceC39210lM147765X);
            sb3.append(interfaceC39210lM147765X.invoke(interfaceC35850b1));
            sb2.append(sb3.toString());
        }
    }

    /* renamed from: V */
    public boolean m147759V() {
        return this.f135546l.m147904x();
    }

    @NotNull
    /* renamed from: W */
    public InterfaceC36252a m147762W() {
        return this.f135546l.m147905y();
    }

    @Nullable
    /* renamed from: X */
    public InterfaceC39210l<InterfaceC35850b1, String> m147765X() {
        return this.f135546l.m147906z();
    }

    /* renamed from: Y */
    public boolean m147767Y() {
        return this.f135546l.m147858A();
    }

    @NotNull
    /* renamed from: Z */
    public Set<C36203c> m147770Z() {
        return this.f135546l.m147859B();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: a */
    public void mo147773a(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        C35645f0.m144276p(parameterNameRenderingPolicy, "<set-?>");
        this.f135546l.mo147773a(parameterNameRenderingPolicy);
    }

    /* renamed from: a0 */
    public final DescriptorRendererImpl m147774a0() {
        return (DescriptorRendererImpl) this.f135547m.getValue();
    }

    /* renamed from: a1 */
    public final void m147775a1(InterfaceC35854d interfaceC35854d, StringBuilder sb2) {
        sb2.append(m147815n1(DescriptorRenderer.f135533a.m147690a(interfaceC35854d)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: b */
    public boolean mo147777b() {
        return this.f135546l.mo147777b();
    }

    /* renamed from: b0 */
    public boolean m147778b0() {
        return this.f135546l.m147860C();
    }

    @NotNull
    /* renamed from: b1 */
    public String m147779b1(@NotNull InterfaceC35860f klass) {
        C35645f0.m144276p(klass, "klass");
        return C40218h.m163387m(klass) ? klass.mo477q().toString() : m147762W().mo147908a(klass, this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    @NotNull
    /* renamed from: c */
    public Set<C36203c> mo147780c() {
        return this.f135546l.mo147780c();
    }

    /* renamed from: c0 */
    public boolean m147781c0() {
        return this.f135546l.m147861D();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: d */
    public boolean mo147783d() {
        return this.f135546l.mo147783d();
    }

    /* renamed from: d0 */
    public boolean m147784d0() {
        return this.f135546l.m147862E();
    }

    /* renamed from: d1 */
    public final String m147785d1(AbstractC36283g<?> abstractC36283g) {
        if (abstractC36283g instanceof C36278b) {
            return C35411r0.m143370r3(((C36278b) abstractC36283g).mo148049b(), ", ", "{", C37850f.f139769d, 0, null, new InterfaceC39210l<AbstractC36283g<?>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderConstant$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final CharSequence invoke(@NotNull AbstractC36283g<?> it) {
                    C35645f0.m144276p(it, "it");
                    return this.this$0.m147785d1(it);
                }

                {
                    super(1);
                }
            }, 24, null);
        }
        if (abstractC36283g instanceof C36277a) {
            return C36680l0.m150246x4(DescriptorRenderer.m147681u(this, ((C36277a) abstractC36283g).mo148049b(), null, 2, null), "@");
        }
        if (!(abstractC36283g instanceof C36291o)) {
            return abstractC36283g.toString();
        }
        C36291o.b bVarMo148049b = ((C36291o) abstractC36283g).mo148049b();
        if (bVarMo148049b instanceof C36291o.b.a) {
            return ((C36291o.b.a) bVarMo148049b).m148060a() + "::class";
        }
        if (!(bVarMo148049b instanceof C36291o.b.C42264b)) {
            throw new NoWhenBranchMatchedException();
        }
        C36291o.b.C42264b c42264b = (C36291o.b.C42264b) bVarMo148049b;
        String strM147303b = c42264b.m148062b().m147292b().m147303b();
        C35645f0.m144275o(strM147303b, "classValue.classId.asSingleFqName().asString()");
        int iM148061a = c42264b.m148061a();
        for (int i11 = 0; i11 < iM148061a; i11++) {
            strM147303b = "kotlin.Array<" + strM147303b + C36700v0.f136562f;
        }
        return strM147303b + "::class";
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    @NotNull
    /* renamed from: e */
    public AnnotationArgumentsRenderingPolicy mo147786e() {
        return this.f135546l.mo147786e();
    }

    /* renamed from: e0 */
    public boolean m147787e0() {
        return this.f135546l.m147863F();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: f */
    public void mo147789f(@NotNull Set<C36203c> set) {
        C35645f0.m144276p(set, "<set-?>");
        this.f135546l.mo147789f(set);
    }

    /* renamed from: f0 */
    public boolean m147790f0() {
        return this.f135546l.m147864G();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: g */
    public void mo147792g(@NotNull Set<? extends DescriptorRendererModifier> set) {
        C35645f0.m144276p(set, "<set-?>");
        this.f135546l.mo147792g(set);
    }

    @NotNull
    /* renamed from: g0 */
    public Set<DescriptorRendererModifier> m147793g0() {
        return this.f135546l.m147865H();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: h */
    public void mo147795h(boolean z11) {
        this.f135546l.mo147795h(z11);
    }

    /* renamed from: h0 */
    public boolean m147796h0() {
        return this.f135546l.m147866I();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: i */
    public void mo147798i(boolean z11) {
        this.f135546l.mo147798i(z11);
    }

    @NotNull
    /* renamed from: i0 */
    public final DescriptorRendererOptionsImpl m147799i0() {
        return this.f135546l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: j */
    public void mo147801j(boolean z11) {
        this.f135546l.mo147801j(z11);
    }

    @NotNull
    /* renamed from: j0 */
    public OverrideRenderingPolicy m147802j0() {
        return this.f135546l.m147867J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: k */
    public void mo147804k(boolean z11) {
        this.f135546l.mo147804k(z11);
    }

    @NotNull
    /* renamed from: k0 */
    public ParameterNameRenderingPolicy m147805k0() {
        return this.f135546l.m147868K();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: l */
    public void mo147807l(boolean z11) {
        this.f135546l.mo147807l(z11);
    }

    /* renamed from: l0 */
    public boolean m147808l0() {
        return this.f135546l.m147869L();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: m */
    public void mo147810m(boolean z11) {
        this.f135546l.mo147810m(z11);
    }

    /* renamed from: m0 */
    public boolean m147811m0() {
        return this.f135546l.m147870M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: n */
    public void mo147813n(boolean z11) {
        this.f135546l.mo147813n(z11);
    }

    @NotNull
    /* renamed from: n0 */
    public PropertyAccessorRenderingPolicy m147814n0() {
        return this.f135546l.m147871N();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: o */
    public void mo147816o(@NotNull RenderingFormat renderingFormat) {
        C35645f0.m144276p(renderingFormat, "<set-?>");
        this.f135546l.mo147816o(renderingFormat);
    }

    /* renamed from: o0 */
    public boolean m147817o0() {
        return this.f135546l.m147872O();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: p */
    public void mo147819p(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        C35645f0.m144276p(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f135546l.mo147819p(annotationArgumentsRenderingPolicy);
    }

    /* renamed from: p0 */
    public boolean m147820p0() {
        return this.f135546l.m147873P();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: q */
    public void mo147822q(@NotNull InterfaceC36252a interfaceC36252a) {
        C35645f0.m144276p(interfaceC36252a, "<set-?>");
        this.f135546l.mo147822q(interfaceC36252a);
    }

    /* renamed from: q0 */
    public boolean m147823q0() {
        return this.f135546l.m147874Q();
    }

    @NotNull
    /* renamed from: q1 */
    public String m147824q1(@NotNull String message) {
        C35645f0.m144276p(message, "message");
        int i11 = C36248b.f135550a[m147713B0().ordinal()];
        if (i11 == 1) {
            return message;
        }
        if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: r */
    public void mo147825r(boolean z11) {
        this.f135546l.mo147825r(z11);
    }

    /* renamed from: r0 */
    public boolean m147826r0() {
        return this.f135546l.m147875R();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: s */
    public String mo147683s(@NotNull InterfaceC35911k declarationDescriptor) {
        C35645f0.m144276p(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.mo145403X(new C36247a(), sb2);
        if (m147725H0()) {
            m147737N(sb2, declarationDescriptor);
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: s0 */
    public boolean m147828s0() {
        return this.f135546l.m147876S();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: t */
    public String mo147684t(@NotNull InterfaceC35842c annotation, @Nullable AnnotationUseSiteTarget annotationUseSiteTarget) {
        C35645f0.m144276p(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (annotationUseSiteTarget != null) {
            sb2.append(annotationUseSiteTarget.getRenderName() + ':');
        }
        AbstractC36466d0 type = annotation.getType();
        sb2.append(mo147688y(type));
        if (m147781c0()) {
            List<String> listM147760V0 = m147760V0(annotation);
            if (m147784d0() || !listM147760V0.isEmpty()) {
                C35411r0.m143360p3(listM147760V0, sb2, ", ", "(", ")", 0, null, null, 112, null);
            }
        }
        if (m147723G0() && (C36469e0.m148892a(type) || (type.mo148013J0().mo486c() instanceof NotFoundClasses.C35829b))) {
            sb2.append(" /* annotation class not found */");
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: t0 */
    public boolean m147830t0() {
        return this.f135546l.m147877T();
    }

    /* renamed from: t1 */
    public final void m147831t1(StringBuilder sb2, boolean z11, String str) {
        if (z11) {
            sb2.append(m147815n1(str));
            sb2.append(" ");
        }
    }

    /* renamed from: u0 */
    public boolean m147832u0() {
        return this.f135546l.m147878U();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: v */
    public String mo147685v(@NotNull String lowerRendered, @NotNull String upperRendered, @NotNull AbstractC35802g builtIns) {
        C35645f0.m144276p(lowerRendered, "lowerRendered");
        C35645f0.m144276p(upperRendered, "upperRendered");
        C35645f0.m144276p(builtIns, "builtIns");
        if (C36256e.m147919f(lowerRendered, upperRendered)) {
            if (!C36670g0.m149884J2(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        InterfaceC36252a interfaceC36252aM147762W = m147762W();
        InterfaceC35854d interfaceC35854dM145238w = builtIns.m145238w();
        C35645f0.m144275o(interfaceC35854dM145238w, "builtIns.collection");
        String strM150142U5 = C36680l0.m150142U5(interfaceC36252aM147762W.mo147908a(interfaceC35854dM145238w, this), "Collection", null, 2, null);
        String strM147917d = C36256e.m147917d(lowerRendered, strM150142U5 + "Mutable", upperRendered, strM150142U5, strM150142U5 + "(Mutable)");
        if (strM147917d != null) {
            return strM147917d;
        }
        String strM147917d2 = C36256e.m147917d(lowerRendered, strM150142U5 + "MutableMap.MutableEntry", upperRendered, strM150142U5 + "Map.Entry", strM150142U5 + "(Mutable)Map.(Mutable)Entry");
        if (strM147917d2 != null) {
            return strM147917d2;
        }
        InterfaceC36252a interfaceC36252aM147762W2 = m147762W();
        InterfaceC35854d interfaceC35854dM145225j = builtIns.m145225j();
        C35645f0.m144275o(interfaceC35854dM145225j, "builtIns.array");
        String strM150142U52 = C36680l0.m150142U5(interfaceC36252aM147762W2.mo147908a(interfaceC35854dM145225j, this), "Array", null, 2, null);
        String strM147917d3 = C36256e.m147917d(lowerRendered, strM150142U52 + m147745Q("Array<"), upperRendered, strM150142U52 + m147745Q("Array<out "), strM150142U52 + m147745Q("Array<(out) "));
        if (strM147917d3 != null) {
            return strM147917d3;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    /* renamed from: v0 */
    public boolean m147834v0() {
        return this.f135546l.m147879V();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: w */
    public String mo147686w(@NotNull C36204d fqName) {
        C35645f0.m144276p(fqName, "fqName");
        List<C36206f> listM147320h = fqName.m147320h();
        C35645f0.m144275o(listM147320h, "fqName.pathSegments()");
        return m147803j1(listM147320h);
    }

    /* renamed from: w0 */
    public boolean m147836w0() {
        return this.f135546l.m147880W();
    }

    /* renamed from: w1 */
    public final void m147837w1(StringBuilder sb2, AbstractC36466d0 abstractC36466d0) {
        if ((abstractC36466d0 instanceof AbstractC36494m1) && mo147783d() && !((AbstractC36494m1) abstractC36466d0).mo148659O0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            sb2.append(((AbstractC36523y) abstractC36491l1Mo148888M0).mo146275T0(this, this));
        } else if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
            m147724G1(sb2, (AbstractC36484j0) abstractC36491l1Mo148888M0);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: x */
    public String mo147687x(@NotNull C36206f name, boolean z11) {
        C35645f0.m144276p(name, "name");
        String strM147745Q = m147745Q(C36256e.m147915b(name));
        if (!m147756U() || m147713B0() != RenderingFormat.HTML || !z11) {
            return strM147745Q;
        }
        return "<b>" + strM147745Q + "</b>";
    }

    /* renamed from: x0 */
    public boolean m147838x0() {
        return this.f135546l.m147881X();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: y */
    public String mo147688y(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
        StringBuilder sb2 = new StringBuilder();
        m147835v1(sb2, m147715C0().invoke(type));
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: y0 */
    public boolean m147840y0() {
        return this.f135546l.m147882Y();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: z */
    public String mo147689z(@NotNull InterfaceC36437c1 typeProjection) {
        C35645f0.m144276p(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        m147740O(sb2, C35378g0.m142517l(typeProjection));
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: z0 */
    public boolean m147842z0() {
        return this.f135546l.m147883Z();
    }

    /* renamed from: A1 */
    public final void m147712A1(InterfaceC35912k0 interfaceC35912k0, StringBuilder sb2) {
        m147843z1(interfaceC35912k0.mo145458d(), "package", sb2);
        if (mo147783d()) {
            sb2.append(" in context of ");
            m147833u1(interfaceC35912k0.mo145454D0(), sb2, false);
        }
    }

    /* renamed from: B1 */
    public final void m147714B1(StringBuilder sb2, C35916m0 c35916m0) {
        C35916m0 c35916m0M145762c = c35916m0.m145762c();
        if (c35916m0M145762c != null) {
            m147714B1(sb2, c35916m0M145762c);
            sb2.append('.');
            C36206f name = c35916m0.m145761b().getName();
            C35645f0.m144275o(name, "possiblyInnerType.classifierDescriptor.name");
            sb2.append(mo147687x(name, false));
        } else {
            InterfaceC36526z0 interfaceC36526z0Mo477q = c35916m0.m145761b().mo477q();
            C35645f0.m144275o(interfaceC36526z0Mo477q, "possiblyInnerType.classi…escriptor.typeConstructor");
            sb2.append(m147736M1(interfaceC36526z0Mo477q));
        }
        sb2.append(m147734L1(c35916m0.m145760a()));
    }

    /* renamed from: C1 */
    public final void m147716C1(InterfaceC35920o0 interfaceC35920o0, StringBuilder sb2) {
        InterfaceC35920o0 interfaceC35920o02;
        StringBuilder sb3;
        boolean z11;
        if (!m147711A0()) {
            if (!m147842z0()) {
                m147718D1(interfaceC35920o0, sb2);
                List<InterfaceC35926r0> listMo145379B0 = interfaceC35920o0.mo145379B0();
                C35645f0.m144275o(listMo145379B0, "property.contextReceiverParameters");
                m147791f1(listMo145379B0, sb2);
                AbstractC35954s visibility = interfaceC35920o0.getVisibility();
                C35645f0.m144275o(visibility, "property.visibility");
                m147766X1(visibility, sb2);
                boolean z12 = false;
                if (m147793g0().contains(DescriptorRendererModifier.CONST) && interfaceC35920o0.isConst()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                m147831t1(sb2, z11, "const");
                m147821p1(interfaceC35920o0, sb2);
                m147829s1(interfaceC35920o0, sb2);
                m147839x1(interfaceC35920o0, sb2);
                if (m147793g0().contains(DescriptorRendererModifier.LATEINIT) && interfaceC35920o0.mo145429C0()) {
                    z12 = true;
                }
                m147831t1(sb2, z12, "lateinit");
                m147818o1(interfaceC35920o0, sb2);
            }
            interfaceC35920o02 = interfaceC35920o0;
            sb3 = sb2;
            m147709T1(this, interfaceC35920o02, sb3, false, 4, null);
            List<InterfaceC35967y0> typeParameters = interfaceC35920o02.getTypeParameters();
            C35645f0.m144275o(typeParameters, "property.typeParameters");
            m147750R1(typeParameters, sb3, true);
            m147720E1(interfaceC35920o02, sb3);
        } else {
            interfaceC35920o02 = interfaceC35920o0;
            sb3 = sb2;
        }
        m147833u1(interfaceC35920o02, sb3, true);
        sb3.append(": ");
        AbstractC36466d0 type = interfaceC35920o02.getType();
        C35645f0.m144275o(type, "property.type");
        sb3.append(mo147688y(type));
        m147722F1(interfaceC35920o02, sb3);
        m147812m1(interfaceC35920o02, sb3);
        List<InterfaceC35967y0> typeParameters2 = interfaceC35920o02.getTypeParameters();
        C35645f0.m144275o(typeParameters2, "property.typeParameters");
        m147769Y1(typeParameters2, sb3);
    }

    /* renamed from: D1 */
    public final void m147718D1(InterfaceC35920o0 interfaceC35920o0, StringBuilder sb2) {
        if (m147793g0().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            m147710X0(this, sb2, interfaceC35920o0, null, 2, null);
            InterfaceC35960v interfaceC35960vMo145727Q = interfaceC35920o0.mo145727Q();
            if (interfaceC35960vMo145727Q != null) {
                m147763W0(sb2, interfaceC35960vMo145727Q, AnnotationUseSiteTarget.FIELD);
            }
            InterfaceC35960v interfaceC35960vMo145721F = interfaceC35920o0.mo145721F();
            if (interfaceC35960vMo145721F != null) {
                m147763W0(sb2, interfaceC35960vMo145721F, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
            }
            if (m147814n0() == PropertyAccessorRenderingPolicy.NONE) {
                InterfaceC35922p0 getter = interfaceC35920o0.getGetter();
                if (getter != null) {
                    m147763W0(sb2, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                }
                InterfaceC35924q0 setter = interfaceC35920o0.getSetter();
                if (setter != null) {
                    m147763W0(sb2, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                    List<InterfaceC35850b1> listMo145382g = setter.mo145382g();
                    C35645f0.m144275o(listMo145382g, "setter.valueParameters");
                    InterfaceC35850b1 it = (InterfaceC35850b1) C35411r0.m143347m5(listMo145382g);
                    C35645f0.m144275o(it, "it");
                    m147763W0(sb2, it, AnnotationUseSiteTarget.SETTER_PARAMETER);
                }
            }
        }
    }

    /* renamed from: E1 */
    public final void m147720E1(InterfaceC35834a interfaceC35834a, StringBuilder sb2) {
        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = interfaceC35834a.mo145383g0();
        if (interfaceC35926r0Mo145383g0 != null) {
            m147763W0(sb2, interfaceC35926r0Mo145383g0, AnnotationUseSiteTarget.RECEIVER);
            AbstractC36466d0 type = interfaceC35926r0Mo145383g0.getType();
            C35645f0.m144275o(type, "receiver.type");
            sb2.append(m147800i1(type));
            sb2.append(C3734b.f7400h);
        }
    }

    /* renamed from: F1 */
    public final void m147722F1(InterfaceC35834a interfaceC35834a, StringBuilder sb2) {
        InterfaceC35926r0 interfaceC35926r0Mo145383g0;
        if (m147817o0() && (interfaceC35926r0Mo145383g0 = interfaceC35834a.mo145383g0()) != null) {
            sb2.append(" on ");
            AbstractC36466d0 type = interfaceC35926r0Mo145383g0.getType();
            C35645f0.m144275o(type, "receiver.type");
            sb2.append(mo147688y(type));
        }
    }

    /* renamed from: H1 */
    public final void m147726H1(StringBuilder sb2) {
        int length = sb2.length();
        if (length != 0 && sb2.charAt(length - 1) == ' ') {
            return;
        }
        sb2.append(C34207e.f129636e);
    }

    /* renamed from: I1 */
    public final void m147728I1(InterfaceC35854d interfaceC35854d, StringBuilder sb2) {
        if (!m147731K0() && !AbstractC35802g.m145185n0(interfaceC35854d.mo145407u())) {
            Collection<AbstractC36466d0> collectionMo145452i = interfaceC35854d.mo477q().mo145452i();
            C35645f0.m144275o(collectionMo145452i, "klass.typeConstructor.supertypes");
            if (!collectionMo145452i.isEmpty()) {
                if (collectionMo145452i.size() != 1 || !AbstractC35802g.m145170b0(collectionMo145452i.iterator().next())) {
                    m147726H1(sb2);
                    sb2.append(": ");
                    C35411r0.m143360p3(collectionMo145452i, sb2, ", ", null, null, 0, null, new InterfaceC39210l<AbstractC36466d0, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderSuperTypes$1
                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final CharSequence invoke(AbstractC36466d0 it) {
                            DescriptorRendererImpl descriptorRendererImpl = this.this$0;
                            C35645f0.m144275o(it, "it");
                            return descriptorRendererImpl.mo147688y(it);
                        }

                        {
                            super(1);
                        }
                    }, 60, null);
                }
            }
        }
    }

    /* renamed from: J1 */
    public final void m147730J1(InterfaceC35962w interfaceC35962w, StringBuilder sb2) {
        m147831t1(sb2, interfaceC35962w.isSuspend(), "suspend");
    }

    /* renamed from: N0 */
    public final boolean m147738N0(AbstractC36466d0 abstractC36466d0) {
        if (!C35799f.m145148q(abstractC36466d0) && abstractC36466d0.getAnnotations().isEmpty()) {
            return false;
        }
        return true;
    }

    /* renamed from: N1 */
    public final void m147739N1(StringBuilder sb2, AbstractC36466d0 abstractC36466d0, InterfaceC36526z0 interfaceC36526z0) {
        C35916m0 c35916m0M145375a = TypeParameterUtilsKt.m145375a(abstractC36466d0);
        if (c35916m0M145375a == null) {
            sb2.append(m147736M1(interfaceC36526z0));
            sb2.append(m147734L1(abstractC36466d0.mo148011H0()));
        } else {
            m147714B1(sb2, c35916m0M145375a);
        }
    }

    /* renamed from: P */
    public final String m147742P() {
        int i11 = C36248b.f135550a[m147713B0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return "&rarr;";
            }
            throw new NoWhenBranchMatchedException();
        }
        return m147745Q("->");
    }

    /* renamed from: P0 */
    public final boolean m147743P0(InterfaceC35842c interfaceC35842c) {
        return C35645f0.m144267g(interfaceC35842c.mo145389d(), C35803h.a.f134024E);
    }

    /* renamed from: Q */
    public final String m147745Q(String str) {
        return m147713B0().escape(str);
    }

    /* renamed from: Q1 */
    public final void m147747Q1(StringBuilder sb2, List<? extends InterfaceC35967y0> list) {
        Iterator<? extends InterfaceC35967y0> it = list.iterator();
        while (it.hasNext()) {
            m147744P1(it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    /* renamed from: R0 */
    public final boolean m147749R0(CallableMemberDescriptor callableMemberDescriptor) {
        return !callableMemberDescriptor.mo145349e().isEmpty();
    }

    /* renamed from: R1 */
    public final void m147750R1(List<? extends InterfaceC35967y0> list, StringBuilder sb2, boolean z11) {
        if (!m147733L0() && !list.isEmpty()) {
            sb2.append(m147746Q0());
            m147747Q1(sb2, list);
            sb2.append(m147735M0());
            if (z11) {
                sb2.append(" ");
            }
        }
    }

    /* renamed from: S0 */
    public final void m147752S0(StringBuilder sb2, C36429a c36429a) {
        RenderingFormat renderingFormatM147713B0 = m147713B0();
        RenderingFormat renderingFormat = RenderingFormat.HTML;
        if (renderingFormatM147713B0 == renderingFormat) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* = ");
        m147837w1(sb2, c36429a.m148723a0());
        sb2.append(" */");
        if (m147713B0() == renderingFormat) {
            sb2.append("</i></font>");
        }
    }

    /* renamed from: T0 */
    public final void m147755T0(InterfaceC35918n0 interfaceC35918n0, StringBuilder sb2) {
        m147821p1(interfaceC35918n0, sb2);
    }

    /* renamed from: U0 */
    public final void m147757U0(InterfaceC35962w interfaceC35962w, StringBuilder sb2) {
        boolean z11;
        boolean z12 = false;
        if (interfaceC35962w.isOperator()) {
            Collection<? extends InterfaceC35962w> collectionMo145349e = interfaceC35962w.mo145349e();
            C35645f0.m144275o(collectionMo145349e, "functionDescriptor.overriddenDescriptors");
            Collection<? extends InterfaceC35962w> collection = collectionMo145349e;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((InterfaceC35962w) it.next()).isOperator()) {
                        if (m147751S()) {
                            break;
                        }
                    }
                }
                z11 = false;
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (interfaceC35962w.isInfix()) {
            Collection<? extends InterfaceC35962w> collectionMo145349e2 = interfaceC35962w.mo145349e();
            C35645f0.m144275o(collectionMo145349e2, "functionDescriptor.overriddenDescriptors");
            Collection<? extends InterfaceC35962w> collection2 = collectionMo145349e2;
            if (!collection2.isEmpty()) {
                Iterator<T> it2 = collection2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (((InterfaceC35962w) it2.next()).isInfix()) {
                        if (m147751S()) {
                            break;
                        }
                    }
                }
            } else {
                z12 = true;
            }
        }
        m147831t1(sb2, interfaceC35962w.mo493A(), "tailrec");
        m147730J1(interfaceC35962w, sb2);
        m147831t1(sb2, interfaceC35962w.isInline(), "inline");
        m147831t1(sb2, z12, "infix");
        m147831t1(sb2, z11, "operator");
    }

    /* renamed from: V0 */
    public final List<String> m147760V0(InterfaceC35842c interfaceC35842c) {
        InterfaceC35854d interfaceC35854dM148116i;
        String strM147785d1;
        InterfaceC35851c interfaceC35851cMo458B;
        List<InterfaceC35850b1> listMo145382g;
        Map<C36206f, AbstractC36283g<?>> mapMo145388a = interfaceC35842c.mo145388a();
        List listM142535J = null;
        if (m147828s0()) {
            interfaceC35854dM148116i = DescriptorUtilsKt.m148116i(interfaceC35842c);
        } else {
            interfaceC35854dM148116i = null;
        }
        if (interfaceC35854dM148116i != null && (interfaceC35851cMo458B = interfaceC35854dM148116i.mo458B()) != null && (listMo145382g = interfaceC35851cMo458B.mo145382g()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo145382g) {
                if (((InterfaceC35850b1) obj).mo145411S()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InterfaceC35850b1) it.next()).getName());
            }
            listM142535J = arrayList2;
        }
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM142535J) {
            C36206f it2 = (C36206f) obj2;
            C35645f0.m144275o(it2, "it");
            if (!mapMo145388a.containsKey(it2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(C35384i0.m142570d0(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((C36206f) it3.next()).m147338b() + " = ...");
        }
        Set<Map.Entry<C36206f, AbstractC36283g<?>>> setEntrySet = mapMo145388a.entrySet();
        ArrayList arrayList5 = new ArrayList(C35384i0.m142570d0(setEntrySet, 10));
        Iterator<T> it4 = setEntrySet.iterator();
        while (it4.hasNext()) {
            Map.Entry entry = (Map.Entry) it4.next();
            C36206f c36206f = (C36206f) entry.getKey();
            AbstractC36283g<?> abstractC36283g = (AbstractC36283g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c36206f.m147338b());
            sb2.append(" = ");
            if (!listM142535J.contains(c36206f)) {
                strM147785d1 = m147785d1(abstractC36283g);
            } else {
                strM147785d1 = C35212b.f133044f;
            }
            sb2.append(strM147785d1);
            arrayList5.add(sb2.toString());
        }
        return C35411r0.m143391v5(C35411r0.m143197I4(arrayList4, arrayList5));
    }

    /* renamed from: V1 */
    public final void m147761V1(Collection<? extends InterfaceC35850b1> collection, boolean z11, StringBuilder sb2) {
        boolean zM147776a2 = m147776a2(z11);
        int size = collection.size();
        m147721F0().mo147692a(size, sb2);
        int i11 = 0;
        for (InterfaceC35850b1 interfaceC35850b1 : collection) {
            m147721F0().mo147694c(interfaceC35850b1, i11, size, sb2);
            m147758U1(interfaceC35850b1, zM147776a2, sb2, false);
            m147721F0().mo147695d(interfaceC35850b1, i11, size, sb2);
            i11++;
        }
        m147721F0().mo147693b(size, sb2);
    }

    /* renamed from: W0 */
    public final void m147763W0(StringBuilder sb2, InterfaceC35840a interfaceC35840a, AnnotationUseSiteTarget annotationUseSiteTarget) {
        Set<C36203c> setM147770Z;
        if (m147793g0().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            if (interfaceC35840a instanceof AbstractC36466d0) {
                setM147770Z = mo147780c();
            } else {
                setM147770Z = m147770Z();
            }
            InterfaceC39210l<InterfaceC35842c, Boolean> interfaceC39210lM147754T = m147754T();
            for (InterfaceC35842c interfaceC35842c : interfaceC35840a.getAnnotations()) {
                if (!C35411r0.m143284a2(setM147770Z, interfaceC35842c.mo145389d()) && !m147743P0(interfaceC35842c) && (interfaceC39210lM147754T == null || interfaceC39210lM147754T.invoke(interfaceC35842c).booleanValue())) {
                    sb2.append(mo147684t(interfaceC35842c, annotationUseSiteTarget));
                    if (m147767Y()) {
                        sb2.append('\n');
                        C35645f0.m144275o(sb2, "append('\\n')");
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    /* renamed from: W1 */
    public final void m147764W1(InterfaceC35856d1 interfaceC35856d1, boolean z11, StringBuilder sb2, boolean z12, boolean z13) {
        InterfaceC35850b1 interfaceC35850b1;
        AbstractC36466d0 abstractC36466d0;
        boolean z14;
        AbstractC36466d0 type = interfaceC35856d1.getType();
        C35645f0.m144275o(type, "variable.type");
        AbstractC36466d0 abstractC36466d0Mo145409A0 = null;
        if (interfaceC35856d1 instanceof InterfaceC35850b1) {
            interfaceC35850b1 = (InterfaceC35850b1) interfaceC35856d1;
        } else {
            interfaceC35850b1 = null;
        }
        if (interfaceC35850b1 != null) {
            abstractC36466d0Mo145409A0 = interfaceC35850b1.mo145409A0();
        }
        if (abstractC36466d0Mo145409A0 == null) {
            abstractC36466d0 = type;
        } else {
            abstractC36466d0 = abstractC36466d0Mo145409A0;
        }
        if (abstractC36466d0Mo145409A0 != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        m147831t1(sb2, z14, "vararg");
        if (z13 || (z12 && !m147711A0())) {
            m147753S1(interfaceC35856d1, sb2, z13);
        }
        if (z11) {
            m147833u1(interfaceC35856d1, sb2, z12);
            sb2.append(": ");
        }
        sb2.append(mo147688y(abstractC36466d0));
        m147812m1(interfaceC35856d1, sb2);
        if (m147723G0() && abstractC36466d0Mo145409A0 != null) {
            sb2.append(" /*");
            sb2.append(mo147688y(type));
            sb2.append("*/");
        }
    }

    /* renamed from: X1 */
    public final boolean m147766X1(AbstractC35954s abstractC35954s, StringBuilder sb2) {
        if (!m147793g0().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if (m147796h0()) {
            abstractC35954s = abstractC35954s.mo145765f();
        }
        if (!m147832u0() && C35645f0.m144267g(abstractC35954s, C35925r.f134486l)) {
            return false;
        }
        sb2.append(m147815n1(abstractC35954s.mo145764c()));
        sb2.append(" ");
        return true;
    }

    /* renamed from: Y0 */
    public final void m147768Y0(InterfaceC35863g interfaceC35863g, StringBuilder sb2) {
        List<InterfaceC35967y0> listMo482v = interfaceC35863g.mo482v();
        C35645f0.m144275o(listMo482v, "classifier.declaredTypeParameters");
        List<InterfaceC35967y0> parameters = interfaceC35863g.mo477q().getParameters();
        C35645f0.m144275o(parameters, "classifier.typeConstructor.parameters");
        if (m147723G0() && interfaceC35863g.mo474k() && parameters.size() > listMo482v.size()) {
            sb2.append(" /*captured type parameters: ");
            m147747Q1(sb2, parameters.subList(listMo482v.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    /* renamed from: Y1 */
    public final void m147769Y1(List<? extends InterfaceC35967y0> list, StringBuilder sb2) {
        if (!m147733L0()) {
            ArrayList arrayList = new ArrayList(0);
            for (InterfaceC35967y0 interfaceC35967y0 : list) {
                List<AbstractC36466d0> upperBounds = interfaceC35967y0.getUpperBounds();
                C35645f0.m144275o(upperBounds, "typeParameter.upperBounds");
                for (AbstractC36466d0 it : C35411r0.m143314g2(upperBounds, 1)) {
                    StringBuilder sb3 = new StringBuilder();
                    C36206f name = interfaceC35967y0.getName();
                    C35645f0.m144275o(name, "typeParameter.name");
                    sb3.append(mo147687x(name, false));
                    sb3.append(" : ");
                    C35645f0.m144275o(it, "it");
                    sb3.append(mo147688y(it));
                    arrayList.add(sb3.toString());
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" ");
                sb2.append(m147815n1("where"));
                sb2.append(" ");
                C35411r0.m143360p3(arrayList, sb2, ", ", null, null, 0, null, null, InterfaceC32369r.f125218l0, null);
            }
        }
    }

    /* renamed from: Z0 */
    public final void m147771Z0(InterfaceC35854d interfaceC35854d, StringBuilder sb2) {
        boolean z11;
        InterfaceC35851c interfaceC35851cMo458B;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (interfaceC35854d.mo470h() == ClassKind.ENUM_ENTRY) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!m147711A0()) {
            m147710X0(this, sb2, interfaceC35854d, null, 2, null);
            List<InterfaceC35926r0> listMo145419k0 = interfaceC35854d.mo145419k0();
            C35645f0.m144275o(listMo145419k0, "klass.contextReceivers");
            m147791f1(listMo145419k0, sb2);
            if (!z11) {
                AbstractC35954s visibility = interfaceC35854d.getVisibility();
                C35645f0.m144275o(visibility, "klass.visibility");
                m147766X1(visibility, sb2);
            }
            if ((interfaceC35854d.mo470h() != ClassKind.INTERFACE || interfaceC35854d.mo472i() != Modality.ABSTRACT) && (!interfaceC35854d.mo470h().isSingleton() || interfaceC35854d.mo472i() != Modality.FINAL)) {
                Modality modalityMo472i = interfaceC35854d.mo472i();
                C35645f0.m144275o(modalityMo472i, "klass.modality");
                m147827r1(modalityMo472i, sb2, m147741O0(interfaceC35854d));
            }
            m147821p1(interfaceC35854d, sb2);
            if (m147793g0().contains(DescriptorRendererModifier.INNER) && interfaceC35854d.mo474k()) {
                z12 = true;
            } else {
                z12 = false;
            }
            m147831t1(sb2, z12, C30777bt.f117951aA);
            if (m147793g0().contains(DescriptorRendererModifier.DATA) && interfaceC35854d.mo485y()) {
                z13 = true;
            } else {
                z13 = false;
            }
            m147831t1(sb2, z13, "data");
            if (m147793g0().contains(DescriptorRendererModifier.INLINE) && interfaceC35854d.isInline()) {
                z14 = true;
            } else {
                z14 = false;
            }
            m147831t1(sb2, z14, "inline");
            if (m147793g0().contains(DescriptorRendererModifier.VALUE) && interfaceC35854d.mo484x()) {
                z15 = true;
            } else {
                z15 = false;
            }
            m147831t1(sb2, z15, "value");
            if (m147793g0().contains(DescriptorRendererModifier.FUN) && interfaceC35854d.mo483w()) {
                z16 = true;
            } else {
                z16 = false;
            }
            m147831t1(sb2, z16, "fun");
            m147775a1(interfaceC35854d, sb2);
        }
        if (!C36302d.m148105x(interfaceC35854d)) {
            if (!m147711A0()) {
                m147726H1(sb2);
            }
            m147833u1(interfaceC35854d, sb2, true);
        } else {
            m147782c1(interfaceC35854d, sb2);
        }
        if (z11) {
            return;
        }
        List<InterfaceC35967y0> listMo482v = interfaceC35854d.mo482v();
        C35645f0.m144275o(listMo482v, "klass.declaredTypeParameters");
        m147750R1(listMo482v, sb2, false);
        m147768Y0(interfaceC35854d, sb2);
        if (!interfaceC35854d.mo470h().isSingleton() && m147759V() && (interfaceC35851cMo458B = interfaceC35854d.mo458B()) != null) {
            sb2.append(" ");
            m147710X0(this, sb2, interfaceC35851cMo458B, null, 2, null);
            AbstractC35954s visibility2 = interfaceC35851cMo458B.getVisibility();
            C35645f0.m144275o(visibility2, "primaryConstructor.visibility");
            m147766X1(visibility2, sb2);
            sb2.append(m147815n1("constructor"));
            List<InterfaceC35850b1> listMo145382g = interfaceC35851cMo458B.mo145382g();
            C35645f0.m144275o(listMo145382g, "primaryConstructor.valueParameters");
            m147761V1(listMo145382g, interfaceC35851cMo458B.mo145384o0(), sb2);
        }
        m147728I1(interfaceC35854d, sb2);
        m147769Y1(listMo482v, sb2);
    }

    /* renamed from: Z1 */
    public final boolean m147772Z1(AbstractC36466d0 abstractC36466d0) {
        if (C35799f.m145146o(abstractC36466d0)) {
            List<InterfaceC36437c1> listMo148011H0 = abstractC36466d0.mo148011H0();
            if (!(listMo148011H0 instanceof Collection) || !listMo148011H0.isEmpty()) {
                Iterator<T> it = listMo148011H0.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC36437c1) it.next()).mo148663b()) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return false;
    }

    /* renamed from: a2 */
    public final boolean m147776a2(boolean z11) {
        int i11 = C36248b.f135551b[m147805k0().ordinal()];
        if (i11 == 1) {
            return true;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!z11) {
            return true;
        }
        return false;
    }

    /* renamed from: c1 */
    public final void m147782c1(InterfaceC35911k interfaceC35911k, StringBuilder sb2) {
        if (m147820p0()) {
            if (m147711A0()) {
                sb2.append("companion object");
            }
            m147726H1(sb2);
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35911k.mo468b();
            if (interfaceC35911kMo468b != null) {
                sb2.append("of ");
                C36206f name = interfaceC35911kMo468b.getName();
                C35645f0.m144275o(name, "containingDeclaration.name");
                sb2.append(mo147687x(name, false));
            }
        }
        if (!m147723G0() && C35645f0.m144267g(interfaceC35911k.getName(), C36208h.f135309d)) {
            return;
        }
        if (!m147711A0()) {
            m147726H1(sb2);
        }
        C36206f name2 = interfaceC35911k.getName();
        C35645f0.m144275o(name2, "descriptor.name");
        sb2.append(mo147687x(name2, true));
    }

    /* renamed from: h1 */
    public final String m147797h1(String str) {
        int i11 = C36248b.f135550a[m147713B0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return "<font color=red><b>" + str + "</b></font>";
            }
            throw new NoWhenBranchMatchedException();
        }
        return str;
    }

    /* renamed from: i1 */
    public final String m147800i1(AbstractC36466d0 abstractC36466d0) {
        String strMo147688y = mo147688y(abstractC36466d0);
        if ((m147772Z1(abstractC36466d0) && !C36482i1.m148927l(abstractC36466d0)) || (abstractC36466d0 instanceof C36495n)) {
            return '(' + strMo147688y + ')';
        }
        return strMo147688y;
    }

    /* renamed from: j1 */
    public final String m147803j1(List<C36206f> list) {
        return m147745Q(C36256e.m147916c(list));
    }

    /* renamed from: k1 */
    public final void m147806k1(InterfaceC35962w interfaceC35962w, StringBuilder sb2) {
        InterfaceC35962w interfaceC35962w2;
        StringBuilder sb3;
        String strMo147688y;
        if (!m147711A0()) {
            if (!m147842z0()) {
                interfaceC35962w2 = interfaceC35962w;
                sb3 = sb2;
                m147710X0(this, sb3, interfaceC35962w2, null, 2, null);
                List<InterfaceC35926r0> listMo145379B0 = interfaceC35962w2.mo145379B0();
                C35645f0.m144275o(listMo145379B0, "function.contextReceiverParameters");
                m147791f1(listMo145379B0, sb3);
                AbstractC35954s visibility = interfaceC35962w2.getVisibility();
                C35645f0.m144275o(visibility, "function.visibility");
                m147766X1(visibility, sb3);
                m147829s1(interfaceC35962w2, sb3);
                if (m147778b0()) {
                    m147821p1(interfaceC35962w2, sb3);
                }
                m147839x1(interfaceC35962w2, sb3);
                if (m147778b0()) {
                    m147757U0(interfaceC35962w2, sb3);
                } else {
                    m147730J1(interfaceC35962w2, sb3);
                }
                m147818o1(interfaceC35962w2, sb3);
                if (m147723G0()) {
                    if (interfaceC35962w2.mo145611E0()) {
                        sb3.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (interfaceC35962w2.mo145620U()) {
                        sb3.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            } else {
                interfaceC35962w2 = interfaceC35962w;
                sb3 = sb2;
            }
            sb3.append(m147815n1("fun"));
            sb3.append(" ");
            List<InterfaceC35967y0> typeParameters = interfaceC35962w2.getTypeParameters();
            C35645f0.m144275o(typeParameters, "function.typeParameters");
            m147750R1(typeParameters, sb3, true);
            m147720E1(interfaceC35962w2, sb3);
        } else {
            interfaceC35962w2 = interfaceC35962w;
            sb3 = sb2;
        }
        m147833u1(interfaceC35962w2, sb3, true);
        List<InterfaceC35850b1> listMo145382g = interfaceC35962w2.mo145382g();
        C35645f0.m144275o(listMo145382g, "function.valueParameters");
        m147761V1(listMo145382g, interfaceC35962w2.mo145384o0(), sb3);
        m147722F1(interfaceC35962w2, sb3);
        AbstractC36466d0 returnType = interfaceC35962w2.getReturnType();
        if (!m147729J0() && (m147719E0() || returnType == null || !AbstractC35802g.m145162C0(returnType))) {
            sb3.append(": ");
            if (returnType == null) {
                strMo147688y = "[NULL]";
            } else {
                strMo147688y = mo147688y(returnType);
            }
            sb3.append(strMo147688y);
        }
        List<InterfaceC35967y0> typeParameters2 = interfaceC35962w2.getTypeParameters();
        C35645f0.m144275o(typeParameters2, "function.typeParameters");
        m147769Y1(typeParameters2, sb3);
    }

    /* renamed from: l1 */
    public final void m147809l1(StringBuilder sb2, AbstractC36466d0 abstractC36466d0) {
        boolean z11;
        boolean z12;
        C36206f c36206fM145135d;
        boolean z13;
        int length = sb2.length();
        m147710X0(m147774a0(), sb2, abstractC36466d0, null, 2, null);
        if (sb2.length() != length) {
            z11 = true;
        } else {
            z11 = false;
        }
        AbstractC36466d0 abstractC36466d0M145141j = C35799f.m145141j(abstractC36466d0);
        List<AbstractC36466d0> listM145136e = C35799f.m145136e(abstractC36466d0);
        if (!listM145136e.isEmpty()) {
            sb2.append("context(");
            Iterator<AbstractC36466d0> it = listM145136e.subList(0, C35381h0.m142537L(listM145136e)).iterator();
            while (it.hasNext()) {
                m147835v1(sb2, it.next());
                sb2.append(", ");
            }
            m147835v1(sb2, (AbstractC36466d0) C35411r0.m143385u3(listM145136e));
            sb2.append(") ");
        }
        boolean zM145148q = C35799f.m145148q(abstractC36466d0);
        boolean zMo146399K0 = abstractC36466d0.mo146399K0();
        if (!zMo146399K0 && (!z11 || abstractC36466d0M145141j == null)) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            if (zM145148q) {
                sb2.insert(length, '(');
            } else {
                if (z11) {
                    C36661c.m149728r(C36694s0.m150380W7(sb2));
                    if (sb2.charAt(C36680l0.m150080A3(sb2) - 1) != ')') {
                        sb2.insert(C36680l0.m150080A3(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        m147831t1(sb2, zM145148q, "suspend");
        if (abstractC36466d0M145141j != null) {
            if ((!m147772Z1(abstractC36466d0M145141j) || abstractC36466d0M145141j.mo146399K0()) && !m147738N0(abstractC36466d0M145141j) && !(abstractC36466d0M145141j instanceof C36495n)) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (z13) {
                sb2.append("(");
            }
            m147835v1(sb2, abstractC36466d0M145141j);
            if (z13) {
                sb2.append(")");
            }
            sb2.append(C3734b.f7400h);
        }
        sb2.append("(");
        if (C35799f.m145144m(abstractC36466d0) && abstractC36466d0.mo148011H0().size() <= 1) {
            sb2.append("???");
        } else {
            int i11 = 0;
            for (InterfaceC36437c1 interfaceC36437c1 : C35799f.m145143l(abstractC36466d0)) {
                int i12 = i11 + 1;
                if (i11 > 0) {
                    sb2.append(", ");
                }
                if (m147808l0()) {
                    AbstractC36466d0 type = interfaceC36437c1.getType();
                    C35645f0.m144275o(type, "typeProjection.type");
                    c36206fM145135d = C35799f.m145135d(type);
                } else {
                    c36206fM145135d = null;
                }
                if (c36206fM145135d != null) {
                    sb2.append(mo147687x(c36206fM145135d, false));
                    sb2.append(": ");
                }
                sb2.append(mo147689z(interfaceC36437c1));
                i11 = i12;
            }
        }
        sb2.append(") ");
        sb2.append(m147742P());
        sb2.append(" ");
        m147835v1(sb2, C35799f.m145142k(abstractC36466d0));
        if (z12) {
            sb2.append(")");
        }
        if (zMo146399K0) {
            sb2.append("?");
        }
    }

    /* renamed from: m1 */
    public final void m147812m1(InterfaceC35856d1 interfaceC35856d1, StringBuilder sb2) {
        AbstractC36283g<?> abstractC36283gMo145431u0;
        if (m147787e0() && (abstractC36283gMo145431u0 = interfaceC35856d1.mo145431u0()) != null) {
            sb2.append(" = ");
            sb2.append(m147745Q(m147785d1(abstractC36283gMo145431u0)));
        }
    }

    /* renamed from: n1 */
    public final String m147815n1(String str) {
        int i11 = C36248b.f135550a[m147713B0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                if (!m147756U()) {
                    return "<b>" + str + "</b>";
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return str;
    }

    /* renamed from: o1 */
    public final void m147818o1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb2) {
        if (m147793g0().contains(DescriptorRendererModifier.MEMBER_KIND) && m147723G0() && callableMemberDescriptor.mo145351h() != CallableMemberDescriptor.Kind.DECLARATION) {
            sb2.append("/*");
            sb2.append(C41138a.m166431f(callableMemberDescriptor.mo145351h().name()));
            sb2.append("*/ ");
        }
    }

    /* renamed from: p1 */
    public final void m147821p1(InterfaceC35835a0 interfaceC35835a0, StringBuilder sb2) {
        boolean z11;
        m147831t1(sb2, interfaceC35835a0.isExternal(), "external");
        boolean z12 = false;
        if (m147793g0().contains(DescriptorRendererModifier.EXPECT) && interfaceC35835a0.mo479r0()) {
            z11 = true;
        } else {
            z11 = false;
        }
        m147831t1(sb2, z11, "expect");
        if (m147793g0().contains(DescriptorRendererModifier.ACTUAL) && interfaceC35835a0.mo473j0()) {
            z12 = true;
        }
        m147831t1(sb2, z12, "actual");
    }

    /* renamed from: r1 */
    public final void m147827r1(Modality modality, StringBuilder sb2, Modality modality2) {
        if (!m147830t0() && modality == modality2) {
            return;
        }
        m147831t1(sb2, m147793g0().contains(DescriptorRendererModifier.MODALITY), C41138a.m166431f(modality.name()));
    }

    /* renamed from: s1 */
    public final void m147829s1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb2) {
        if (!C36302d.m148078J(callableMemberDescriptor) || callableMemberDescriptor.mo472i() != Modality.FINAL) {
            if (m147802j0() == OverrideRenderingPolicy.RENDER_OVERRIDE && callableMemberDescriptor.mo472i() == Modality.OPEN && m147749R0(callableMemberDescriptor)) {
                return;
            }
            Modality modalityMo472i = callableMemberDescriptor.mo472i();
            C35645f0.m144275o(modalityMo472i, "callable.modality");
            m147827r1(modalityMo472i, sb2, m147741O0(callableMemberDescriptor));
        }
    }

    /* renamed from: u1 */
    public final void m147833u1(InterfaceC35911k interfaceC35911k, StringBuilder sb2, boolean z11) {
        C36206f name = interfaceC35911k.getName();
        C35645f0.m144275o(name, "descriptor.name");
        sb2.append(mo147687x(name, z11));
    }

    /* renamed from: v1 */
    public final void m147835v1(StringBuilder sb2, AbstractC36466d0 abstractC36466d0) {
        C36429a c36429a;
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof C36429a) {
            c36429a = (C36429a) abstractC36491l1Mo148888M0;
        } else {
            c36429a = null;
        }
        if (c36429a != null) {
            if (m147836w0()) {
                m147837w1(sb2, c36429a.m148723a0());
                return;
            }
            m147837w1(sb2, c36429a.m148719V0());
            if (m147838x0()) {
                m147752S0(sb2, c36429a);
                return;
            }
            return;
        }
        m147837w1(sb2, abstractC36466d0);
    }

    /* renamed from: x1 */
    public final void m147839x1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb2) {
        if (m147793g0().contains(DescriptorRendererModifier.OVERRIDE) && m147749R0(callableMemberDescriptor) && m147802j0() != OverrideRenderingPolicy.RENDER_OPEN) {
            m147831t1(sb2, true, "override");
            if (m147723G0()) {
                sb2.append("/*");
                sb2.append(callableMemberDescriptor.mo145349e().size());
                sb2.append("*/ ");
            }
        }
    }

    /* renamed from: y1 */
    public final void m147841y1(InterfaceC35864g0 interfaceC35864g0, StringBuilder sb2) {
        m147843z1(interfaceC35864g0.mo145436d(), "package-fragment", sb2);
        if (mo147783d()) {
            sb2.append(" in ");
            m147833u1(interfaceC35864g0.mo468b(), sb2, false);
        }
    }

    /* renamed from: z1 */
    public final void m147843z1(C36203c c36203c, String str, StringBuilder sb2) {
        sb2.append(m147815n1(str));
        C36204d c36204dM147311j = c36203c.m147311j();
        C35645f0.m144275o(c36204dM147311j, "fqName.toUnsafe()");
        String strMo147686w = mo147686w(c36204dM147311j);
        if (strMo147686w.length() > 0) {
            sb2.append(" ");
            sb2.append(strMo147686w);
        }
    }
}
