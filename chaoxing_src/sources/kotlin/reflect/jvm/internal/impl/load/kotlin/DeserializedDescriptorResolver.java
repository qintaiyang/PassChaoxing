package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36367e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36377o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36362g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.utils.C36553c;
import m60.C37674e;
import m60.C37675f;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeserializedDescriptorResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n126#1,14:155\n126#1,14:169\n1#2:183\n*S KotlinDebug\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n*L\n56#1:155,14\n68#1:169,14\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DeserializedDescriptorResolver {

    /* renamed from: b */
    @NotNull
    public static final C36098a f134948b = new C36098a(null);

    /* renamed from: c */
    @NotNull
    public static final Set<KotlinClassHeader.Kind> f134949c = C35421u1.m143431f(KotlinClassHeader.Kind.CLASS);

    /* renamed from: d */
    @NotNull
    public static final Set<KotlinClassHeader.Kind> f134950d = C35424v1.m143446u(KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);

    /* renamed from: e */
    @NotNull
    public static final C37674e f134951e = new C37674e(1, 1, 2);

    /* renamed from: f */
    @NotNull
    public static final C37674e f134952f = new C37674e(1, 1, 11);

    /* renamed from: g */
    @NotNull
    public static final C37674e f134953g = new C37674e(1, 1, 13);

    /* renamed from: a */
    public C36370h f134954a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver$a */
    public static final class C36098a {
        public /* synthetic */ C36098a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36098a() {
        }

        @NotNull
        /* renamed from: a */
        public final C37674e m146526a() {
            return DeserializedDescriptorResolver.f134953g;
        }
    }

    @Nullable
    /* renamed from: b */
    public final MemberScope m146513b(@NotNull InterfaceC35864g0 descriptor, @NotNull InterfaceC36116p kotlinClass) {
        String[] strArrM146582g;
        Pair<C37675f, ProtoBuf.Package> pairM154780m;
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(kotlinClass, "kotlinClass");
        String[] strArrM146522k = m146522k(kotlinClass, f134950d);
        if (strArrM146522k == null || (strArrM146582g = kotlinClass.mo132033b().m146582g()) == null) {
            return null;
        }
        try {
            try {
                pairM154780m = C37678i.m154780m(strArrM146522k, strArrM146582g);
            } catch (InvalidProtocolBufferException e11) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e11);
            }
        } catch (Throwable th2) {
            if (m146518g() || kotlinClass.mo132033b().m146579d().m154767h(m146517f())) {
                throw th2;
            }
            pairM154780m = null;
        }
        if (pairM154780m == null) {
            return null;
        }
        C37675f c37675fComponent1 = pairM154780m.component1();
        ProtoBuf.Package packageComponent2 = pairM154780m.component2();
        C36110j c36110j = new C36110j(kotlinClass, packageComponent2, c37675fComponent1, m146516e(kotlinClass), m146520i(kotlinClass), m146514c(kotlinClass));
        return new C36362g(descriptor, packageComponent2, c37675fComponent1, kotlinClass.mo132033b().m146579d(), c36110j, m146515d(), "scope for " + c36110j + " in " + descriptor, new InterfaceC39199a<Collection<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver$createKotlinPackagePartScope$2
            @Override // q50.InterfaceC39199a
            @NotNull
            public final Collection<? extends C36206f> invoke() {
                return C35381h0.m142535J();
            }
        });
    }

    @NotNull
    /* renamed from: d */
    public final C36370h m146515d() {
        C36370h c36370h = this.f134954a;
        if (c36370h != null) {
            return c36370h;
        }
        C35645f0.m144260S("components");
        return null;
    }

    @Nullable
    /* renamed from: j */
    public final C36367e m146521j(@NotNull InterfaceC36116p kotlinClass) {
        Pair<C37675f, ProtoBuf.Class> pairM154777i;
        C35645f0.m144276p(kotlinClass, "kotlinClass");
        String[] strArrM146522k = m146522k(kotlinClass, f134949c);
        if (strArrM146522k == null) {
            return null;
        }
        String[] strArrM146582g = kotlinClass.mo132033b().m146582g();
        try {
        } catch (Throwable th2) {
            if (m146518g() || kotlinClass.mo132033b().m146579d().m154767h(m146517f())) {
                throw th2;
            }
            pairM154777i = null;
        }
        if (strArrM146582g == null) {
            return null;
        }
        try {
            pairM154777i = C37678i.m154777i(strArrM146522k, strArrM146582g);
            if (pairM154777i == null) {
                return null;
            }
            return new C36367e(pairM154777i.component1(), pairM154777i.component2(), kotlinClass.mo132033b().m146579d(), new C36118r(kotlinClass, m146516e(kotlinClass), m146520i(kotlinClass), m146514c(kotlinClass)));
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e11);
        }
    }

    @Nullable
    /* renamed from: l */
    public final InterfaceC35854d m146523l(@NotNull InterfaceC36116p kotlinClass) {
        C35645f0.m144276p(kotlinClass, "kotlinClass");
        C36367e c36367eM146521j = m146521j(kotlinClass);
        if (c36367eM146521j == null) {
            return null;
        }
        return m146515d().m148489f().m148304d(kotlinClass.mo132034c(), c36367eM146521j);
    }

    /* renamed from: m */
    public final void m146524m(@NotNull C36103e components) {
        C35645f0.m144276p(components, "components");
        m146525n(components.m146567a());
    }

    /* renamed from: n */
    public final void m146525n(@NotNull C36370h c36370h) {
        C35645f0.m144276p(c36370h, "<set-?>");
        this.f134954a = c36370h;
    }

    /* renamed from: c */
    public final DeserializedContainerAbiStability m146514c(InterfaceC36116p interfaceC36116p) {
        if (m146515d().m148490g().mo148507b()) {
            return DeserializedContainerAbiStability.STABLE;
        }
        if (interfaceC36116p.mo132033b().m146585j()) {
            return DeserializedContainerAbiStability.FIR_UNSTABLE;
        }
        if (interfaceC36116p.mo132033b().m146586k()) {
            return DeserializedContainerAbiStability.IR_UNSTABLE;
        }
        return DeserializedContainerAbiStability.STABLE;
    }

    /* renamed from: e */
    public final C36377o<C37674e> m146516e(InterfaceC36116p interfaceC36116p) {
        if (!m146518g() && !interfaceC36116p.mo132033b().m146579d().m154767h(m146517f())) {
            return new C36377o<>(interfaceC36116p.mo132033b().m146579d(), C37674e.f138756i, m146517f(), m146517f().m154770k(interfaceC36116p.mo132033b().m146579d().m154769j()), interfaceC36116p.getLocation(), interfaceC36116p.mo132034c());
        }
        return null;
    }

    /* renamed from: f */
    public final C37674e m146517f() {
        return C36553c.m149129a(m146515d().m148490g());
    }

    /* renamed from: g */
    public final boolean m146518g() {
        return m146515d().m148490g().mo148512g();
    }

    /* renamed from: h */
    public final boolean m146519h(InterfaceC36116p interfaceC36116p) {
        if (!m146515d().m148490g().mo148510e() && interfaceC36116p.mo132033b().m146584i() && C35645f0.m144267g(interfaceC36116p.mo132033b().m146579d(), f134952f)) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m146520i(InterfaceC36116p interfaceC36116p) {
        if ((m146515d().m148490g().mo148508c() && (interfaceC36116p.mo132033b().m146584i() || C35645f0.m144267g(interfaceC36116p.mo132033b().m146579d(), f134951e))) || m146519h(interfaceC36116p)) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public final String[] m146522k(InterfaceC36116p interfaceC36116p, Set<? extends KotlinClassHeader.Kind> set) {
        KotlinClassHeader kotlinClassHeaderMo132033b = interfaceC36116p.mo132033b();
        String[] strArrM146576a = kotlinClassHeaderMo132033b.m146576a();
        if (strArrM146576a == null) {
            strArrM146576a = kotlinClassHeaderMo132033b.m146577b();
        }
        if (strArrM146576a == null || !set.contains(kotlinClassHeaderMo132033b.m146578c())) {
            return null;
        }
        return strArrM146576a;
    }
}
