package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.C35923q;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36542j;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36548p;
import kotlin.reflect.jvm.internal.impl.util.ReturnsCheck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import r60.C39471e;
import r60.InterfaceC39474h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class OperatorChecks extends AbstractC36534b {

    /* renamed from: a */
    @NotNull
    public static final OperatorChecks f136160a = new OperatorChecks();

    /* renamed from: b */
    @NotNull
    public static final List<Checks> f136161b;

    static {
        C36206f c36206f = C36547o.f136228k;
        AbstractC36542j.b bVar = AbstractC36542j.b.f136187b;
        Checks checks = new Checks(c36206f, new InterfaceC36538f[]{bVar, new AbstractC36548p.a(1)}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null);
        Checks checks2 = new Checks(C36547o.f136229l, new InterfaceC36538f[]{bVar, new AbstractC36548p.a(2)}, new InterfaceC39210l<InterfaceC35962w, String>() { // from class: kotlin.reflect.jvm.internal.impl.util.OperatorChecks$checks$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final String invoke(@NotNull InterfaceC35962w $receiver) {
                C35645f0.m144276p($receiver, "$this$$receiver");
                List<InterfaceC35850b1> valueParameters = $receiver.mo145382g();
                C35645f0.m144275o(valueParameters, "valueParameters");
                InterfaceC35850b1 interfaceC35850b1 = (InterfaceC35850b1) C35411r0.m143156A3(valueParameters);
                boolean z11 = false;
                if (interfaceC35850b1 != null && !DescriptorUtilsKt.m148110c(interfaceC35850b1) && interfaceC35850b1.mo145409A0() == null) {
                    z11 = true;
                }
                OperatorChecks operatorChecks = OperatorChecks.f136160a;
                if (z11) {
                    return null;
                }
                return "last parameter should not have a default value or be a vararg";
            }
        });
        C36206f c36206f2 = C36547o.f136219b;
        C36544l c36544l = C36544l.f136189a;
        AbstractC36548p.a aVar = new AbstractC36548p.a(2);
        C36541i c36541i = C36541i.f136183a;
        Checks checks3 = new Checks(c36206f2, new InterfaceC36538f[]{bVar, c36544l, aVar, c36541i}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null);
        Checks checks4 = new Checks(C36547o.f136220c, new InterfaceC36538f[]{bVar, c36544l, new AbstractC36548p.a(3), c36541i}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null);
        Checks checks5 = new Checks(C36547o.f136221d, new InterfaceC36538f[]{bVar, c36544l, new AbstractC36548p.b(2), c36541i}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null);
        Checks checks6 = new Checks(C36547o.f136226i, new InterfaceC36538f[]{bVar}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null);
        C36206f c36206f3 = C36547o.f136225h;
        AbstractC36548p.d dVar = AbstractC36548p.d.f136248b;
        ReturnsCheck.ReturnsBoolean returnsBoolean = ReturnsCheck.ReturnsBoolean.f136165d;
        Checks checks7 = new Checks(c36206f3, new InterfaceC36538f[]{bVar, dVar, c36544l, returnsBoolean}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null);
        C36206f c36206f4 = C36547o.f136227j;
        AbstractC36548p.c cVar = AbstractC36548p.c.f136247b;
        f136161b = C35381h0.m142542Q(checks, checks2, checks3, checks4, checks5, checks6, checks7, new Checks(c36206f4, new InterfaceC36538f[]{bVar, cVar}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136230m, new InterfaceC36538f[]{bVar, cVar}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136231n, new InterfaceC36538f[]{bVar, cVar, returnsBoolean}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136203I, new InterfaceC36538f[]{bVar, dVar, c36544l}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136204J, new InterfaceC36538f[]{bVar, dVar, c36544l}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136222e, new InterfaceC36538f[]{AbstractC36542j.a.f136186b}, new InterfaceC39210l<InterfaceC35962w, String>() { // from class: kotlin.reflect.jvm.internal.impl.util.OperatorChecks$checks$2
            private static final boolean invoke$isAny(InterfaceC35911k interfaceC35911k) {
                return (interfaceC35911k instanceof InterfaceC35854d) && AbstractC35802g.m145168a0((InterfaceC35854d) interfaceC35911k);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[EDGE_INSN: B:27:0x0058->B:17:0x0058 BREAK  A[LOOP:0: B:8:0x0032->B:28:?]] */
            @Override // q50.InterfaceC39210l
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final String invoke(@NotNull InterfaceC35962w $receiver) {
                boolean z11;
                C35645f0.m144276p($receiver, "$this$$receiver");
                OperatorChecks operatorChecks = OperatorChecks.f136160a;
                InterfaceC35911k containingDeclaration = $receiver.mo468b();
                C35645f0.m144275o(containingDeclaration, "containingDeclaration");
                if (!invoke$isAny(containingDeclaration)) {
                    Collection<? extends InterfaceC35962w> overriddenDescriptors = $receiver.mo145349e();
                    C35645f0.m144275o(overriddenDescriptors, "overriddenDescriptors");
                    Collection<? extends InterfaceC35962w> collection = overriddenDescriptors;
                    if (collection.isEmpty()) {
                        z11 = !C35923q.m145768c($receiver);
                    } else {
                        Iterator<T> it = collection.iterator();
                        while (it.hasNext()) {
                            InterfaceC35911k interfaceC35911kMo468b = ((InterfaceC35962w) it.next()).mo468b();
                            C35645f0.m144275o(interfaceC35911kMo468b, "it.containingDeclaration");
                            if (invoke$isAny(interfaceC35911kMo468b)) {
                                break;
                            }
                        }
                        if (!C35923q.m145768c($receiver)) {
                        }
                    }
                }
                if (z11) {
                    return null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("must override ''equals()'' in Any");
                InterfaceC35911k containingDeclaration2 = $receiver.mo468b();
                C35645f0.m144275o(containingDeclaration2, "containingDeclaration");
                if (C36306e.m148139f(containingDeclaration2)) {
                    DescriptorRenderer descriptorRenderer = DescriptorRenderer.f135541i;
                    InterfaceC35911k interfaceC35911kMo468b2 = $receiver.mo468b();
                    C35645f0.m144274n(interfaceC35911kMo468b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    AbstractC36484j0 abstractC36484j0Mo145407u = ((InterfaceC35854d) interfaceC35911kMo468b2).mo145407u();
                    C35645f0.m144275o(abstractC36484j0Mo145407u, "containingDeclaration as…ssDescriptor).defaultType");
                    sb2.append(" or define ''equals(other: " + descriptorRenderer.mo147688y(TypeUtilsKt.m149030y(abstractC36484j0Mo145407u)) + "): Boolean''");
                }
                String string = sb2.toString();
                C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
        }), new Checks(C36547o.f136224g, new InterfaceC36538f[]{bVar, ReturnsCheck.ReturnsInt.f136166d, dVar, c36544l}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136213S, new InterfaceC36538f[]{bVar, dVar, c36544l}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136212R, new InterfaceC36538f[]{bVar, cVar}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C35381h0.m142542Q(C36547o.f136241x, C36547o.f136242y), new InterfaceC36538f[]{bVar}, new InterfaceC39210l<InterfaceC35962w, String>() { // from class: kotlin.reflect.jvm.internal.impl.util.OperatorChecks$checks$3
            @Override // q50.InterfaceC39210l
            @Nullable
            public final String invoke(@NotNull InterfaceC35962w $receiver) {
                boolean zM149023r;
                C35645f0.m144276p($receiver, "$this$$receiver");
                InterfaceC35926r0 interfaceC35926r0Mo145381d0 = $receiver.mo145381d0();
                if (interfaceC35926r0Mo145381d0 == null) {
                    interfaceC35926r0Mo145381d0 = $receiver.mo145383g0();
                }
                OperatorChecks operatorChecks = OperatorChecks.f136160a;
                boolean z11 = false;
                if (interfaceC35926r0Mo145381d0 != null) {
                    AbstractC36466d0 returnType = $receiver.getReturnType();
                    if (returnType != null) {
                        AbstractC36466d0 type = interfaceC35926r0Mo145381d0.getType();
                        C35645f0.m144275o(type, "receiver.type");
                        zM149023r = TypeUtilsKt.m149023r(returnType, type);
                    } else {
                        zM149023r = false;
                    }
                    if (zM149023r || operatorChecks.m149077d($receiver, interfaceC35926r0Mo145381d0)) {
                        z11 = true;
                    }
                }
                if (z11) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
        }), new Checks(C36547o.f136216V, new InterfaceC36538f[]{bVar, ReturnsCheck.ReturnsUnit.f136167d, dVar, c36544l}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null), new Checks(C36547o.f136233p, new InterfaceC36538f[]{bVar, cVar}, (InterfaceC39210l) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36534b
    @NotNull
    /* renamed from: b */
    public List<Checks> mo149076b() {
        return f136161b;
    }

    /* renamed from: d */
    public final boolean m149077d(InterfaceC35962w interfaceC35962w, InterfaceC35926r0 interfaceC35926r0) {
        C36202b c36202bM148118k;
        InterfaceC35965x0 interfaceC35965x0;
        AbstractC36466d0 returnType;
        InterfaceC39474h value = interfaceC35926r0.getValue();
        C35645f0.m144275o(value, "receiver.value");
        if (!(value instanceof C39471e)) {
            return false;
        }
        InterfaceC35854d interfaceC35854dMo160264m = ((C39471e) value).mo160264m();
        if (!interfaceC35854dMo160264m.mo479r0() || (c36202bM148118k = DescriptorUtilsKt.m148118k(interfaceC35854dMo160264m)) == null) {
            return false;
        }
        InterfaceC35860f interfaceC35860fM145353b = FindClassInModuleKt.m145353b(DescriptorUtilsKt.m148123p(interfaceC35854dMo160264m), c36202bM148118k);
        if (interfaceC35860fM145353b instanceof InterfaceC35965x0) {
            interfaceC35965x0 = (InterfaceC35965x0) interfaceC35860fM145353b;
        } else {
            interfaceC35965x0 = null;
        }
        if (interfaceC35965x0 == null || (returnType = interfaceC35962w.getReturnType()) == null) {
            return false;
        }
        return TypeUtilsKt.m149023r(returnType, interfaceC35965x0.mo145856a0());
    }
}
