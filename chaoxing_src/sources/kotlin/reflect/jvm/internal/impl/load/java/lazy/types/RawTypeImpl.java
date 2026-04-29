package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36481i0;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.C36680l0;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRawType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1726#2,3:99\n1549#2:102\n1620#2,3:103\n*S KotlinDebug\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n*L\n80#1:99,3\n61#1:102\n61#1:103,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RawTypeImpl extends AbstractC36523y implements InterfaceC36481i0 {
    public RawTypeImpl(AbstractC36484j0 abstractC36484j0, AbstractC36484j0 abstractC36484j02, boolean z11) {
        super(abstractC36484j0, abstractC36484j02);
        if (z11) {
            return;
        }
        InterfaceC36447e.f136058a.mo148839d(abstractC36484j0, abstractC36484j02);
    }

    /* renamed from: W0 */
    public static final boolean m146267W0(String str, String str2) {
        return C35645f0.m144267g(str, C36680l0.m150246x4(str2, "out ")) || C35645f0.m144267g(str2, "*");
    }

    /* renamed from: Y0 */
    public static final String m146269Y0(String str, String str2) {
        if (!C36680l0.m150205m3(str, C36700v0.f136561e, false, 2, null)) {
            return str;
        }
        return C36680l0.m150139T5(str, C36700v0.f136561e, null, 2, null) + C36700v0.f136561e + str2 + C36700v0.f136562f + C36680l0.m150127P5(str, C36700v0.f136562f, null, 2, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: T0 */
    public String mo146275T0(@NotNull DescriptorRenderer renderer, @NotNull InterfaceC36253b options) {
        C35645f0.m144276p(renderer, "renderer");
        C35645f0.m144276p(options, "options");
        String strMo147688y = renderer.mo147688y(m149067R0());
        String strMo147688y2 = renderer.mo147688y(m149068S0());
        if (options.mo147783d()) {
            return "raw (" + strMo147688y + ".." + strMo147688y2 + ')';
        }
        if (m149068S0().mo148011H0().isEmpty()) {
            return renderer.mo147685v(strMo147688y, strMo147688y2, TypeUtilsKt.m149014i(this));
        }
        List<String> listM146268X0 = m146268X0(renderer, m149067R0());
        List<String> listM146268X02 = m146268X0(renderer, m149068S0());
        List<String> list = listM146268X0;
        String strM143370r3 = C35411r0.m143370r3(list, ", ", null, null, 0, null, new InterfaceC39210l<String, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl$render$newArgs$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull String it) {
                C35645f0.m144276p(it, "it");
                return "(raw) " + it;
            }
        }, 30, null);
        List<Pair> listM143358o6 = C35411r0.m143358o6(list, listM146268X02);
        if ((listM143358o6 instanceof Collection) && listM143358o6.isEmpty()) {
            strMo147688y2 = m146269Y0(strMo147688y2, strM143370r3);
        } else {
            for (Pair pair : listM143358o6) {
                if (!m146267W0((String) pair.getFirst(), (String) pair.getSecond())) {
                    break;
                }
            }
            strMo147688y2 = m146269Y0(strMo147688y2, strM143370r3);
        }
        String strM146269Y0 = m146269Y0(strMo147688y, strM143370r3);
        return C35645f0.m144267g(strM146269Y0, strMo147688y2) ? strM146269Y0 : renderer.mo147685v(strM146269Y0, strMo147688y2, TypeUtilsKt.m149014i(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl mo146400Q0(boolean z11) {
        return new RawTypeImpl(m149067R0().mo146400Q0(z11), m149068S0().mo146400Q0(z11));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public AbstractC36523y mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC36466d0 abstractC36466d0Mo148847a = kotlinTypeRefiner.mo148847a(m149067R0());
        C35645f0.m144274n(abstractC36466d0Mo148847a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC36466d0 abstractC36466d0Mo148847a2 = kotlinTypeRefiner.mo148847a(m149068S0());
        C35645f0.m144274n(abstractC36466d0Mo148847a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawTypeImpl((AbstractC36484j0) abstractC36466d0Mo148847a, (AbstractC36484j0) abstractC36466d0Mo148847a2, true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new RawTypeImpl(m149067R0().mo146273P0(newAttributes), m149068S0().mo146273P0(newAttributes));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RawTypeImpl(@NotNull AbstractC36484j0 lowerBound, @NotNull AbstractC36484j0 upperBound) {
        this(lowerBound, upperBound, false);
        C35645f0.m144276p(lowerBound, "lowerBound");
        C35645f0.m144276p(upperBound, "upperBound");
    }

    /* renamed from: X0 */
    public static final List<String> m146268X0(DescriptorRenderer descriptorRenderer, AbstractC36466d0 abstractC36466d0) {
        List<InterfaceC36437c1> listMo148011H0 = abstractC36466d0.mo148011H0();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo148011H0, 10));
        Iterator<T> it = listMo148011H0.iterator();
        while (it.hasNext()) {
            arrayList.add(descriptorRenderer.mo147689z((InterfaceC36437c1) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146274Q0() {
        return m149067R0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36523y, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        InterfaceC35854d interfaceC35854d;
        InterfaceC35860f interfaceC35860fMo486c = mo148013J0().mo486c();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
        Object[] objArr = 0;
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            interfaceC35854d = (InterfaceC35854d) interfaceC35860fMo486c;
        } else {
            interfaceC35854d = null;
        }
        if (interfaceC35854d != null) {
            MemberScope memberScopeMo145420w0 = interfaceC35854d.mo145420w0(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0));
            C35645f0.m144275o(memberScopeMo145420w0, "classDescriptor.getMemberScope(RawSubstitution())");
            return memberScopeMo145420w0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo148013J0().mo486c()).toString());
    }
}
