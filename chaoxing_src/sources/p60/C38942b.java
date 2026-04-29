package p60;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ninlineClassManglingRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 inlineClassManglingRules.kt\norg/jetbrains/kotlin/resolve/jvm/InlineClassManglingRulesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1747#2,3:58\n1747#2,3:61\n*S KotlinDebug\n*F\n+ 1 inlineClassManglingRules.kt\norg/jetbrains/kotlin/resolve/jvm/InlineClassManglingRulesKt\n*L\n25#1:58,3\n31#1:61,3\n*E\n"})
/* renamed from: p60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38942b {
    /* renamed from: b */
    public static final boolean m158897b(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return C36306e.m148135b(interfaceC35911k) && !m158896a((InterfaceC35854d) interfaceC35911k);
    }

    /* renamed from: c */
    public static final boolean m158898c(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return interfaceC35860fMo486c != null && m158897b(interfaceC35860fMo486c);
    }

    /* renamed from: f */
    public static final boolean m158901f(@NotNull CallableMemberDescriptor descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        InterfaceC35851c interfaceC35851c = descriptor instanceof InterfaceC35851c ? (InterfaceC35851c) descriptor : null;
        if (interfaceC35851c == null || C35925r.m145776g(interfaceC35851c.getVisibility())) {
            return false;
        }
        InterfaceC35854d interfaceC35854dMo145480L = interfaceC35851c.mo145480L();
        C35645f0.m144275o(interfaceC35854dMo145480L, "constructorDescriptor.constructedClass");
        if (C36306e.m148135b(interfaceC35854dMo145480L) || C36302d.m148075G(interfaceC35851c.mo145480L())) {
            return false;
        }
        List<InterfaceC35850b1> listMo145382g = interfaceC35851c.mo145382g();
        C35645f0.m144275o(listMo145382g, "constructorDescriptor.valueParameters");
        List<InterfaceC35850b1> list = listMo145382g;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC36466d0 type = ((InterfaceC35850b1) it.next()).getType();
            C35645f0.m144275o(type, "it.type");
            if (m158900e(type)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static final boolean m158896a(InterfaceC35854d interfaceC35854d) {
        return C35645f0.m144267g(DescriptorUtilsKt.m148119l(interfaceC35854d), C35803h.f134007r);
    }

    /* renamed from: d */
    public static final boolean m158899d(AbstractC36466d0 abstractC36466d0) {
        InterfaceC35967y0 interfaceC35967y0;
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
            interfaceC35967y0 = (InterfaceC35967y0) interfaceC35860fMo486c;
        } else {
            interfaceC35967y0 = null;
        }
        if (interfaceC35967y0 == null) {
            return false;
        }
        return m158900e(TypeUtilsKt.m149015j(interfaceC35967y0));
    }

    /* renamed from: e */
    public static final boolean m158900e(AbstractC36466d0 abstractC36466d0) {
        if (!m158898c(abstractC36466d0) && !m158899d(abstractC36466d0)) {
            return false;
        }
        return true;
    }
}
