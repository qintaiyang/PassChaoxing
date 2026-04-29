package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.C35421u1;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36519w;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36031a extends C36519w {

    /* renamed from: d */
    @NotNull
    public final TypeUsage f134812d;

    /* renamed from: e */
    @NotNull
    public final JavaTypeFlexibility f134813e;

    /* renamed from: f */
    public final boolean f134814f;

    /* renamed from: g */
    public final boolean f134815g;

    /* renamed from: h */
    @Nullable
    public final Set<InterfaceC35967y0> f134816h;

    /* renamed from: i */
    @Nullable
    public final AbstractC36484j0 f134817i;

    public /* synthetic */ C36031a(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z11, boolean z12, Set set, AbstractC36484j0 abstractC36484j0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i11 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? false : z12, (i11 & 16) != 0 ? null : set, (i11 & 32) != 0 ? null : abstractC36484j0);
    }

    /* renamed from: f */
    public static /* synthetic */ C36031a m146280f(C36031a c36031a, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z11, boolean z12, Set set, AbstractC36484j0 abstractC36484j0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            typeUsage = c36031a.f134812d;
        }
        if ((i11 & 2) != 0) {
            javaTypeFlexibility = c36031a.f134813e;
        }
        if ((i11 & 4) != 0) {
            z11 = c36031a.f134814f;
        }
        if ((i11 & 8) != 0) {
            z12 = c36031a.f134815g;
        }
        if ((i11 & 16) != 0) {
            set = c36031a.f134816h;
        }
        if ((i11 & 32) != 0) {
            abstractC36484j0 = c36031a.f134817i;
        }
        Set set2 = set;
        AbstractC36484j0 abstractC36484j02 = abstractC36484j0;
        return c36031a.m146285e(typeUsage, javaTypeFlexibility, z11, z12, set2, abstractC36484j02);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36519w
    @Nullable
    /* renamed from: a */
    public AbstractC36484j0 mo146281a() {
        return this.f134817i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36519w
    @NotNull
    /* renamed from: b */
    public TypeUsage mo146282b() {
        return this.f134812d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36519w
    @Nullable
    /* renamed from: c */
    public Set<InterfaceC35967y0> mo146283c() {
        return this.f134816h;
    }

    @NotNull
    /* renamed from: e */
    public final C36031a m146285e(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z11, boolean z12, @Nullable Set<? extends InterfaceC35967y0> set, @Nullable AbstractC36484j0 abstractC36484j0) {
        C35645f0.m144276p(howThisTypeIsUsed, "howThisTypeIsUsed");
        C35645f0.m144276p(flexibility, "flexibility");
        return new C36031a(howThisTypeIsUsed, flexibility, z11, z12, set, abstractC36484j0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36519w
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C36031a)) {
            return false;
        }
        C36031a c36031a = (C36031a) obj;
        return C35645f0.m144267g(c36031a.mo146281a(), mo146281a()) && c36031a.mo146282b() == mo146282b() && c36031a.f134813e == this.f134813e && c36031a.f134814f == this.f134814f && c36031a.f134815g == this.f134815g;
    }

    @NotNull
    /* renamed from: g */
    public final JavaTypeFlexibility m146286g() {
        return this.f134813e;
    }

    /* renamed from: h */
    public final boolean m146287h() {
        return this.f134815g;
    }

    /* renamed from: i */
    public final boolean m146288i() {
        return this.f134814f;
    }

    @NotNull
    /* renamed from: j */
    public final C36031a m146289j(boolean z11) {
        return m146280f(this, null, null, z11, false, null, null, 59, null);
    }

    @NotNull
    /* renamed from: k */
    public C36031a m146290k(@Nullable AbstractC36484j0 abstractC36484j0) {
        return m146280f(this, null, null, false, false, null, abstractC36484j0, 31, null);
    }

    @NotNull
    /* renamed from: l */
    public final C36031a m146291l(@NotNull JavaTypeFlexibility flexibility) {
        C35645f0.m144276p(flexibility, "flexibility");
        return m146280f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36519w
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C36031a mo146284d(@NotNull InterfaceC35967y0 typeParameter) {
        C35645f0.m144276p(typeParameter, "typeParameter");
        return m146280f(this, null, null, false, false, mo146283c() != null ? C35427w1.m143452D(mo146283c(), typeParameter) : C35421u1.m143431f(typeParameter), null, 47, null);
    }

    @NotNull
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f134812d + ", flexibility=" + this.f134813e + ", isRaw=" + this.f134814f + ", isForAnnotationParameter=" + this.f134815g + ", visitedTypeParameters=" + this.f134816h + ", defaultType=" + this.f134817i + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C36031a(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z11, boolean z12, @Nullable Set<? extends InterfaceC35967y0> set, @Nullable AbstractC36484j0 abstractC36484j0) {
        super(howThisTypeIsUsed, set, abstractC36484j0);
        C35645f0.m144276p(howThisTypeIsUsed, "howThisTypeIsUsed");
        C35645f0.m144276p(flexibility, "flexibility");
        this.f134812d = howThisTypeIsUsed;
        this.f134813e = flexibility;
        this.f134814f = z11;
        this.f134815g = z12;
        this.f134816h = set;
        this.f134817i = abstractC36484j0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36519w
    public int hashCode() {
        int iHashCode;
        AbstractC36484j0 abstractC36484j0Mo146281a = mo146281a();
        if (abstractC36484j0Mo146281a != null) {
            iHashCode = abstractC36484j0Mo146281a.hashCode();
        } else {
            iHashCode = 0;
        }
        int iHashCode2 = iHashCode + (iHashCode * 31) + mo146282b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f134813e.hashCode();
        int i11 = iHashCode3 + (iHashCode3 * 31) + (this.f134814f ? 1 : 0);
        return i11 + (i11 * 31) + (this.f134815g ? 1 : 0);
    }
}
