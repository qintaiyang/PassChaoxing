package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.C35381h0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaToKotlinClassMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n1#1,80:1\n75#1,3:81\n75#1,3:84\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n59#1:81,3\n65#1:84,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35819d {

    /* renamed from: a */
    @NotNull
    public static final C35819d f134163a = new C35819d();

    /* renamed from: f */
    public static /* synthetic */ InterfaceC35854d m145328f(C35819d c35819d, C36203c c36203c, AbstractC35802g abstractC35802g, Integer num, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        return c35819d.m145333e(c36203c, abstractC35802g, num);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC35854d m145329a(@NotNull InterfaceC35854d mutable) {
        C35645f0.m144276p(mutable, "mutable");
        C36203c c36203cM145322o = C35818c.f134143a.m145322o(C36302d.m148094m(mutable));
        if (c36203cM145322o != null) {
            InterfaceC35854d interfaceC35854dM145230o = DescriptorUtilsKt.m148117j(mutable).m145230o(c36203cM145322o);
            C35645f0.m144275o(interfaceC35854dM145230o, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
            return interfaceC35854dM145230o;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35854d m145330b(@NotNull InterfaceC35854d readOnly) {
        C35645f0.m144276p(readOnly, "readOnly");
        C36203c c36203cM145323p = C35818c.f134143a.m145323p(C36302d.m148094m(readOnly));
        if (c36203cM145323p != null) {
            InterfaceC35854d interfaceC35854dM145230o = DescriptorUtilsKt.m148117j(readOnly).m145230o(c36203cM145323p);
            C35645f0.m144275o(interfaceC35854dM145230o, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
            return interfaceC35854dM145230o;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    /* renamed from: c */
    public final boolean m145331c(@NotNull InterfaceC35854d mutable) {
        C35645f0.m144276p(mutable, "mutable");
        return C35818c.f134143a.m145318k(C36302d.m148094m(mutable));
    }

    /* renamed from: d */
    public final boolean m145332d(@NotNull InterfaceC35854d readOnly) {
        C35645f0.m144276p(readOnly, "readOnly");
        return C35818c.f134143a.m145319l(C36302d.m148094m(readOnly));
    }

    @Nullable
    /* renamed from: e */
    public final InterfaceC35854d m145333e(@NotNull C36203c fqName, @NotNull AbstractC35802g builtIns, @Nullable Integer num) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(builtIns, "builtIns");
        C36202b c36202bM145320m = (num == null || !C35645f0.m144267g(fqName, C35818c.f134143a.m145315h())) ? C35818c.f134143a.m145320m(fqName) : C35803h.m145247a(num.intValue());
        if (c36202bM145320m != null) {
            return builtIns.m145230o(c36202bM145320m.m147292b());
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public final Collection<InterfaceC35854d> m145334g(@NotNull C36203c fqName, @NotNull AbstractC35802g builtIns) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(builtIns, "builtIns");
        InterfaceC35854d interfaceC35854dM145328f = m145328f(this, fqName, builtIns, null, 4, null);
        if (interfaceC35854dM145328f == null) {
            return C35424v1.m143436k();
        }
        C36203c c36203cM145323p = C35818c.f134143a.m145323p(DescriptorUtilsKt.m148120m(interfaceC35854dM145328f));
        if (c36203cM145323p == null) {
            return C35421u1.m143431f(interfaceC35854dM145328f);
        }
        InterfaceC35854d interfaceC35854dM145230o = builtIns.m145230o(c36203cM145323p);
        C35645f0.m144275o(interfaceC35854dM145230o, "builtIns.getBuiltInClass…otlinMutableAnalogFqName)");
        return C35381h0.m142542Q(interfaceC35854dM145328f, interfaceC35854dM145230o);
    }
}
