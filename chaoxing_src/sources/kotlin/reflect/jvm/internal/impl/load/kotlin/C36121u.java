package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractC36111k;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38944d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nmethodSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n*L\n1#1,184:1\n13#2:185\n*S KotlinDebug\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n*L\n65#1:185\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36121u {
    @NotNull
    /* renamed from: b */
    public static final String m146671b(@NotNull InterfaceC35962w interfaceC35962w, boolean z11, boolean z12) {
        String strM147338b;
        C35645f0.m144276p(interfaceC35962w, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z12) {
            if (interfaceC35962w instanceof InterfaceC35909j) {
                strM147338b = "<init>";
            } else {
                strM147338b = interfaceC35962w.getName().m147338b();
                C35645f0.m144275o(strM147338b, "name.asString()");
            }
            sb2.append(strM147338b);
        }
        sb2.append("(");
        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = interfaceC35962w.mo145383g0();
        if (interfaceC35926r0Mo145383g0 != null) {
            AbstractC36466d0 type = interfaceC35926r0Mo145383g0.getType();
            C35645f0.m144275o(type, "it.type");
            m146670a(sb2, type);
        }
        Iterator<InterfaceC35850b1> it = interfaceC35962w.mo145382g().iterator();
        while (it.hasNext()) {
            AbstractC36466d0 type2 = it.next().getType();
            C35645f0.m144275o(type2, "parameter.type");
            m146670a(sb2, type2);
        }
        sb2.append(")");
        if (z11) {
            if (C36102d.m146564c(interfaceC35962w)) {
                sb2.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
            } else {
                AbstractC36466d0 returnType = interfaceC35962w.getReturnType();
                C35645f0.m144273m(returnType);
                m146670a(sb2, returnType);
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: c */
    public static /* synthetic */ String m146672c(InterfaceC35962w interfaceC35962w, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        return m146671b(interfaceC35962w, z11, z12);
    }

    @Nullable
    /* renamed from: d */
    public static final String m146673d(@NotNull InterfaceC35834a interfaceC35834a) {
        C35645f0.m144276p(interfaceC35834a, "<this>");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
        if (C36302d.m148073E(interfaceC35834a)) {
            return null;
        }
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35834a.mo468b();
        InterfaceC35854d interfaceC35854d = interfaceC35911kMo468b instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kMo468b : null;
        if (interfaceC35854d == null || interfaceC35854d.getName().m147341i()) {
            return null;
        }
        InterfaceC35834a interfaceC35834aMo145348a = interfaceC35834a.mo145348a();
        InterfaceC35955s0 interfaceC35955s0 = interfaceC35834aMo145348a instanceof InterfaceC35955s0 ? (InterfaceC35955s0) interfaceC35834aMo145348a : null;
        if (interfaceC35955s0 == null) {
            return null;
        }
        return C36120t.m146669a(signatureBuildingComponents, interfaceC35854d, m146672c(interfaceC35955s0, false, false, 3, null));
    }

    /* renamed from: e */
    public static final boolean m146674e(@NotNull InterfaceC35834a f11) {
        InterfaceC35962w interfaceC35962wM145887k;
        C35645f0.m144276p(f11, "f");
        if (!(f11 instanceof InterfaceC35962w)) {
            return false;
        }
        InterfaceC35962w interfaceC35962w = (InterfaceC35962w) f11;
        if (C35645f0.m144267g(interfaceC35962w.getName().m147338b(), "remove") && interfaceC35962w.mo145382g().size() == 1 && !SpecialBuiltinMembers.m145914h((CallableMemberDescriptor) f11)) {
            List<InterfaceC35850b1> listMo145382g = interfaceC35962w.mo145348a().mo145382g();
            C35645f0.m144275o(listMo145382g, "f.original.valueParameters");
            AbstractC36466d0 type = ((InterfaceC35850b1) C35411r0.m143347m5(listMo145382g)).getType();
            C35645f0.m144275o(type, "f.original.valueParameters.single().type");
            AbstractC36111k abstractC36111kM146676g = m146676g(type);
            AbstractC36111k.d dVar = abstractC36111kM146676g instanceof AbstractC36111k.d ? (AbstractC36111k.d) abstractC36111kM146676g : null;
            if ((dVar != null ? dVar.m146644i() : null) != JvmPrimitiveType.INT || (interfaceC35962wM145887k = BuiltinMethodsWithSpecialGenericSignature.m145887k(interfaceC35962w)) == null) {
                return false;
            }
            List<InterfaceC35850b1> listMo145382g2 = interfaceC35962wM145887k.mo145348a().mo145382g();
            C35645f0.m144275o(listMo145382g2, "overridden.original.valueParameters");
            AbstractC36466d0 type2 = ((InterfaceC35850b1) C35411r0.m143347m5(listMo145382g2)).getType();
            C35645f0.m144275o(type2, "overridden.original.valueParameters.single().type");
            AbstractC36111k abstractC36111kM146676g2 = m146676g(type2);
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35962wM145887k.mo468b();
            C35645f0.m144275o(interfaceC35911kMo468b, "overridden.containingDeclaration");
            if (C35645f0.m144267g(DescriptorUtilsKt.m148120m(interfaceC35911kMo468b), C35803h.a.f134060d0.m147311j()) && (abstractC36111kM146676g2 instanceof AbstractC36111k.c) && C35645f0.m144267g(((AbstractC36111k.c) abstractC36111kM146676g2).m146643i(), "java/lang/Object")) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public static final String m146675f(@NotNull InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        C35818c c35818c = C35818c.f134143a;
        C36204d c36204dM147311j = DescriptorUtilsKt.m148119l(interfaceC35854d).m147311j();
        C35645f0.m144275o(c36204dM147311j, "fqNameSafe.toUnsafe()");
        C36202b c36202bM145321n = c35818c.m145321n(c36204dM147311j);
        if (c36202bM145321n == null) {
            return C36102d.m146563b(interfaceC35854d, null, 2, null);
        }
        String strM158909f = C38944d.m158905b(c36202bM145321n).m158909f();
        C35645f0.m144275o(strM158909f, "byClassId(it).internalName");
        return strM158909f;
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC36111k m146676g(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return (AbstractC36111k) C36102d.m146566e(abstractC36466d0, C36113m.f135039a, C36125y.f135057o, C36124x.f135052a, null, null, 32, null);
    }

    /* renamed from: a */
    public static final void m146670a(StringBuilder sb2, AbstractC36466d0 abstractC36466d0) {
        sb2.append(m146676g(abstractC36466d0));
    }
}
