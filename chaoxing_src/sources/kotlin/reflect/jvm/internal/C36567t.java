package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ntypeOfImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeOfImpl.kt\nkotlin/reflect/jvm/internal/TypeOfImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36567t {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC36578r m149209a(@NotNull InterfaceC36578r type) {
        C35645f0.m144276p(type, "type");
        AbstractC36466d0 abstractC36466d0M145055g = ((KTypeImpl) type).m145055g();
        if (!(abstractC36466d0M145055g instanceof AbstractC36484j0)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a mutable collection type: " + type).toString());
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0M145055g.mo148013J0().mo486c();
        InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
        if (interfaceC35854d != null) {
            AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) abstractC36466d0M145055g;
            InterfaceC36526z0 interfaceC36526z0Mo477q = m149212d(interfaceC35854d).mo477q();
            C35645f0.m144275o(interfaceC36526z0Mo477q, "classifier.readOnlyToMutable().typeConstructor");
            return new KTypeImpl(KotlinTypeFactory.m148649k(abstractC36484j0, null, interfaceC36526z0Mo477q, null, false, 26, null), null, 2, null);
        }
        throw new IllegalArgumentException("Non-class type cannot be a mutable collection type: " + type);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC36578r m149210b(@NotNull InterfaceC36578r type) {
        C35645f0.m144276p(type, "type");
        AbstractC36466d0 abstractC36466d0M145055g = ((KTypeImpl) type).m145055g();
        if (abstractC36466d0M145055g instanceof AbstractC36484j0) {
            AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) abstractC36466d0M145055g;
            InterfaceC36526z0 interfaceC36526z0Mo477q = TypeUtilsKt.m149014i(abstractC36466d0M145055g).m145204G().mo477q();
            C35645f0.m144275o(interfaceC36526z0Mo477q, "kotlinType.builtIns.nothing.typeConstructor");
            return new KTypeImpl(KotlinTypeFactory.m148649k(abstractC36484j0, null, interfaceC36526z0Mo477q, null, false, 26, null), null, 2, null);
        }
        throw new IllegalArgumentException(("Non-simple type cannot be a Nothing type: " + type).toString());
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC36578r m149211c(@NotNull InterfaceC36578r lowerBound, @NotNull InterfaceC36578r upperBound) {
        C35645f0.m144276p(lowerBound, "lowerBound");
        C35645f0.m144276p(upperBound, "upperBound");
        AbstractC36466d0 abstractC36466d0M145055g = ((KTypeImpl) lowerBound).m145055g();
        C35645f0.m144274n(abstractC36466d0M145055g, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC36466d0 abstractC36466d0M145055g2 = ((KTypeImpl) upperBound).m145055g();
        C35645f0.m144274n(abstractC36466d0M145055g2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new KTypeImpl(KotlinTypeFactory.m148643d((AbstractC36484j0) abstractC36466d0M145055g, (AbstractC36484j0) abstractC36466d0M145055g2), null, 2, null);
    }

    /* renamed from: d */
    public static final InterfaceC35854d m149212d(InterfaceC35854d interfaceC35854d) {
        C36203c c36203cM145323p = C35818c.f134143a.m145323p(DescriptorUtilsKt.m148120m(interfaceC35854d));
        if (c36203cM145323p != null) {
            InterfaceC35854d interfaceC35854dM145230o = DescriptorUtilsKt.m148117j(interfaceC35854d).m145230o(c36203cM145323p);
            C35645f0.m144275o(interfaceC35854dM145230o, "builtIns.getBuiltInClassByFqName(fqName)");
            return interfaceC35854dM145230o;
        }
        throw new IllegalArgumentException("Not a readonly collection: " + interfaceC35854d);
    }
}
