package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33563c0;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaWildcardType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaWildcardType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaWildcardType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35928a0 extends AbstractC35951x implements InterfaceC33563c0 {

    /* renamed from: b */
    @NotNull
    public final WildcardType f134501b;

    /* renamed from: c */
    @NotNull
    public final Collection<InterfaceC33558a> f134502c;

    /* renamed from: d */
    public final boolean f134503d;

    public C35928a0(@NotNull WildcardType reflectType) {
        C35645f0.m144276p(reflectType, "reflectType");
        this.f134501b = reflectType;
        this.f134502c = C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x
    @NotNull
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public WildcardType mo145815O() {
        return this.f134501b;
    }

    @Override // h60.InterfaceC33564d
    @NotNull
    public Collection<InterfaceC33558a> getAnnotations() {
        return this.f134502c;
    }

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return this.f134503d;
    }

    @Override // h60.InterfaceC33563c0
    /* renamed from: M */
    public boolean mo135844M() {
        C35645f0.m144275o(mo145815O().getUpperBounds(), "reflectType.upperBounds");
        return !C35645f0.m144267g(C35340a0.m142290wc(r0), Object.class);
    }

    @Override // h60.InterfaceC33563c0
    @Nullable
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public AbstractC35951x mo135845q() {
        Type[] upperBounds = mo145815O().getUpperBounds();
        Type[] lowerBounds = mo145815O().getLowerBounds();
        if (upperBounds.length <= 1 && lowerBounds.length <= 1) {
            if (lowerBounds.length == 1) {
                AbstractC35951x.a aVar = AbstractC35951x.f134536a;
                C35645f0.m144275o(lowerBounds, "lowerBounds");
                Object objM142147rt = C35340a0.m142147rt(lowerBounds);
                C35645f0.m144275o(objM142147rt, "lowerBounds.single()");
                return aVar.m145847a((Type) objM142147rt);
            }
            if (upperBounds.length == 1) {
                C35645f0.m144275o(upperBounds, "upperBounds");
                Type ub2 = (Type) C35340a0.m142147rt(upperBounds);
                if (!C35645f0.m144267g(ub2, Object.class)) {
                    AbstractC35951x.a aVar2 = AbstractC35951x.f134536a;
                    C35645f0.m144275o(ub2, "ub");
                    return aVar2.m145847a(ub2);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + mo145815O());
    }
}
