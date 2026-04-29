package kotlin.reflect.jvm.internal.impl.types;

import java.util.Set;
import kotlin.collections.C35421u1;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nErasureTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErasureTypeAttributes.kt\norg/jetbrains/kotlin/types/ErasureTypeAttributes\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36519w {

    /* renamed from: a */
    @NotNull
    public final TypeUsage f136145a;

    /* renamed from: b */
    @Nullable
    public final Set<InterfaceC35967y0> f136146b;

    /* renamed from: c */
    @Nullable
    public final AbstractC36484j0 f136147c;

    /* JADX WARN: Multi-variable type inference failed */
    public C36519w(@NotNull TypeUsage howThisTypeIsUsed, @Nullable Set<? extends InterfaceC35967y0> set, @Nullable AbstractC36484j0 abstractC36484j0) {
        C35645f0.m144276p(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f136145a = howThisTypeIsUsed;
        this.f136146b = set;
        this.f136147c = abstractC36484j0;
    }

    @Nullable
    /* renamed from: a */
    public AbstractC36484j0 mo146281a() {
        return this.f136147c;
    }

    @NotNull
    /* renamed from: b */
    public TypeUsage mo146282b() {
        return this.f136145a;
    }

    @Nullable
    /* renamed from: c */
    public Set<InterfaceC35967y0> mo146283c() {
        return this.f136146b;
    }

    @NotNull
    /* renamed from: d */
    public C36519w mo146284d(@NotNull InterfaceC35967y0 typeParameter) {
        Set setM143431f;
        C35645f0.m144276p(typeParameter, "typeParameter");
        TypeUsage typeUsageMo146282b = mo146282b();
        Set<InterfaceC35967y0> setMo146283c = mo146283c();
        if (setMo146283c == null || (setM143431f = C35427w1.m143452D(setMo146283c, typeParameter)) == null) {
            setM143431f = C35421u1.m143431f(typeParameter);
        }
        return new C36519w(typeUsageMo146282b, setM143431f, mo146281a());
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C36519w)) {
            return false;
        }
        C36519w c36519w = (C36519w) obj;
        return C35645f0.m144267g(c36519w.mo146281a(), mo146281a()) && c36519w.mo146282b() == mo146282b();
    }

    public int hashCode() {
        int iHashCode;
        AbstractC36484j0 abstractC36484j0Mo146281a = mo146281a();
        if (abstractC36484j0Mo146281a != null) {
            iHashCode = abstractC36484j0Mo146281a.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode + (iHashCode * 31) + mo146282b().hashCode();
    }
}
