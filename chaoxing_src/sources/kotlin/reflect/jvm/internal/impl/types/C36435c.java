package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40664b;
import v60.InterfaceC40669g;
import v60.InterfaceC40671i;
import v60.InterfaceC40675m;
import v60.InterfaceC40678p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n+ 2 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n132#2,16:836\n148#2,13:853\n132#2,16:866\n148#2,13:883\n1#3:852\n1#3:882\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n*L\n779#1:836,16\n779#1:853,13\n793#1:866,16\n793#1:883,13\n779#1:852\n793#1:882\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36435c {

    /* renamed from: a */
    @NotNull
    public static final C36435c f136045a = new C36435c();

    /* renamed from: a */
    public final boolean m148744a(@NotNull TypeCheckerState typeCheckerState, @NotNull InterfaceC40671i type, @NotNull TypeCheckerState.AbstractC36424b supertypesPolicy) {
        C35645f0.m144276p(typeCheckerState, "<this>");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(supertypesPolicy, "supertypesPolicy");
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        if ((interfaceC40678pM148674j.mo148165I(type) && !interfaceC40678pM148674j.mo148211n0(type)) || interfaceC40678pM148674j.mo148172O(type)) {
            return true;
        }
        typeCheckerState.m148675k();
        ArrayDeque<InterfaceC40671i> arrayDequeM148672h = typeCheckerState.m148672h();
        C35645f0.m144273m(arrayDequeM148672h);
        Set<InterfaceC40671i> setM148673i = typeCheckerState.m148673i();
        C35645f0.m144273m(setM148673i);
        arrayDequeM148672h.push(type);
        while (!arrayDequeM148672h.isEmpty()) {
            if (setM148673i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + C35411r0.m143370r3(setM148673i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC40671i current = arrayDequeM148672h.pop();
            C35645f0.m144275o(current, "current");
            if (setM148673i.add(current)) {
                TypeCheckerState.AbstractC36424b abstractC36424b = interfaceC40678pM148674j.mo148211n0(current) ? TypeCheckerState.AbstractC36424b.c.f136022a : supertypesPolicy;
                if (C35645f0.m144267g(abstractC36424b, TypeCheckerState.AbstractC36424b.c.f136022a)) {
                    abstractC36424b = null;
                }
                if (abstractC36424b == null) {
                    continue;
                } else {
                    InterfaceC40678p interfaceC40678pM148674j2 = typeCheckerState.m148674j();
                    Iterator<InterfaceC40669g> it = interfaceC40678pM148674j2.mo148199h0(interfaceC40678pM148674j2.mo148194f(current)).iterator();
                    while (it.hasNext()) {
                        InterfaceC40671i interfaceC40671iMo148684a = abstractC36424b.mo148684a(typeCheckerState, it.next());
                        if ((interfaceC40678pM148674j.mo148165I(interfaceC40671iMo148684a) && !interfaceC40678pM148674j.mo148211n0(interfaceC40671iMo148684a)) || interfaceC40678pM148674j.mo148172O(interfaceC40671iMo148684a)) {
                            typeCheckerState.m148670e();
                            return true;
                        }
                        arrayDequeM148672h.add(interfaceC40671iMo148684a);
                    }
                }
            }
        }
        typeCheckerState.m148670e();
        return false;
    }

    /* renamed from: b */
    public final boolean m148745b(@NotNull TypeCheckerState state, @NotNull InterfaceC40671i start, @NotNull InterfaceC40675m end) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(start, "start");
        C35645f0.m144276p(end, "end");
        InterfaceC40678p interfaceC40678pM148674j = state.m148674j();
        if (f136045a.m148746c(state, start, end)) {
            return true;
        }
        state.m148675k();
        ArrayDeque<InterfaceC40671i> arrayDequeM148672h = state.m148672h();
        C35645f0.m144273m(arrayDequeM148672h);
        Set<InterfaceC40671i> setM148673i = state.m148673i();
        C35645f0.m144273m(setM148673i);
        arrayDequeM148672h.push(start);
        while (!arrayDequeM148672h.isEmpty()) {
            if (setM148673i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + C35411r0.m143370r3(setM148673i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC40671i current = arrayDequeM148672h.pop();
            C35645f0.m144275o(current, "current");
            if (setM148673i.add(current)) {
                TypeCheckerState.AbstractC36424b abstractC36424b = interfaceC40678pM148674j.mo148211n0(current) ? TypeCheckerState.AbstractC36424b.c.f136022a : TypeCheckerState.AbstractC36424b.b.f136021a;
                if (C35645f0.m144267g(abstractC36424b, TypeCheckerState.AbstractC36424b.c.f136022a)) {
                    abstractC36424b = null;
                }
                if (abstractC36424b == null) {
                    continue;
                } else {
                    InterfaceC40678p interfaceC40678pM148674j2 = state.m148674j();
                    Iterator<InterfaceC40669g> it = interfaceC40678pM148674j2.mo148199h0(interfaceC40678pM148674j2.mo148194f(current)).iterator();
                    while (it.hasNext()) {
                        InterfaceC40671i interfaceC40671iMo148684a = abstractC36424b.mo148684a(state, it.next());
                        if (f136045a.m148746c(state, interfaceC40671iMo148684a, end)) {
                            state.m148670e();
                            return true;
                        }
                        arrayDequeM148672h.add(interfaceC40671iMo148684a);
                    }
                }
            }
        }
        state.m148670e();
        return false;
    }

    /* renamed from: d */
    public final boolean m148747d(@NotNull TypeCheckerState state, @NotNull InterfaceC40671i subType, @NotNull InterfaceC40671i superType) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        return m148748e(state, subType, superType);
    }

    /* renamed from: c */
    public final boolean m148746c(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40675m interfaceC40675m) {
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        if (interfaceC40678pM148674j.mo148228w(interfaceC40671i)) {
            return true;
        }
        if (interfaceC40678pM148674j.mo148211n0(interfaceC40671i)) {
            return false;
        }
        if (typeCheckerState.m148678n() && interfaceC40678pM148674j.mo148169L(interfaceC40671i)) {
            return true;
        }
        return interfaceC40678pM148674j.mo148203j0(interfaceC40678pM148674j.mo148194f(interfaceC40671i), interfaceC40675m);
    }

    /* renamed from: e */
    public final boolean m148748e(TypeCheckerState typeCheckerState, InterfaceC40671i interfaceC40671i, InterfaceC40671i interfaceC40671i2) {
        InterfaceC40678p interfaceC40678pM148674j = typeCheckerState.m148674j();
        if (AbstractTypeChecker.f135987b) {
            if (!interfaceC40678pM148674j.mo148190d(interfaceC40671i) && !interfaceC40678pM148674j.mo148219r0(interfaceC40678pM148674j.mo148194f(interfaceC40671i))) {
                typeCheckerState.m148676l(interfaceC40671i);
            }
            if (!interfaceC40678pM148674j.mo148190d(interfaceC40671i2)) {
                typeCheckerState.m148676l(interfaceC40671i2);
            }
        }
        if (interfaceC40678pM148674j.mo148211n0(interfaceC40671i2) || interfaceC40678pM148674j.mo148172O(interfaceC40671i) || interfaceC40678pM148674j.mo148232y(interfaceC40671i)) {
            return true;
        }
        if ((interfaceC40671i instanceof InterfaceC40664b) && interfaceC40678pM148674j.mo148217q0((InterfaceC40664b) interfaceC40671i)) {
            return true;
        }
        C36435c c36435c = f136045a;
        if (c36435c.m148744a(typeCheckerState, interfaceC40671i, TypeCheckerState.AbstractC36424b.b.f136021a)) {
            return true;
        }
        if (interfaceC40678pM148674j.mo148172O(interfaceC40671i2) || c36435c.m148744a(typeCheckerState, interfaceC40671i2, TypeCheckerState.AbstractC36424b.d.f136023a) || interfaceC40678pM148674j.mo148165I(interfaceC40671i)) {
            return false;
        }
        return c36435c.m148745b(typeCheckerState, interfaceC40671i, interfaceC40678pM148674j.mo148194f(interfaceC40671i2));
    }
}
