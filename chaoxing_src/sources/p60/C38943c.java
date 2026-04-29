package p60;

import h60.InterfaceC33568g;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38943c {

    /* renamed from: a */
    @NotNull
    public final LazyJavaPackageFragmentProvider f141909a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35987d f141910b;

    public C38943c(@NotNull LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull InterfaceC35987d javaResolverCache) {
        C35645f0.m144276p(packageFragmentProvider, "packageFragmentProvider");
        C35645f0.m144276p(javaResolverCache, "javaResolverCache");
        this.f141909a = packageFragmentProvider;
        this.f141910b = javaResolverCache;
    }

    @NotNull
    /* renamed from: a */
    public final LazyJavaPackageFragmentProvider m158902a() {
        return this.f141909a;
    }

    @Nullable
    /* renamed from: b */
    public final InterfaceC35854d m158903b(@NotNull InterfaceC33568g javaClass) {
        C35645f0.m144276p(javaClass, "javaClass");
        C36203c c36203cMo135856d = javaClass.mo135856d();
        if (c36203cMo135856d != null && javaClass.mo135849A() == LightClassOriginKind.SOURCE) {
            return this.f141910b.mo145979d(c36203cMo135856d);
        }
        InterfaceC33568g interfaceC33568gMo135860o = javaClass.mo135860o();
        if (interfaceC33568gMo135860o != null) {
            InterfaceC35854d interfaceC35854dM158903b = m158903b(interfaceC33568gMo135860o);
            MemberScope memberScopeMo145416I = interfaceC35854dM158903b != null ? interfaceC35854dM158903b.mo145416I() : null;
            InterfaceC35860f interfaceC35860fMo146093h = memberScopeMo145416I != null ? memberScopeMo145416I.mo146093h(javaClass.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
            if (interfaceC35860fMo146093h instanceof InterfaceC35854d) {
                return (InterfaceC35854d) interfaceC35860fMo146093h;
            }
            return null;
        }
        if (c36203cMo135856d == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = this.f141909a;
        C36203c c36203cM147306e = c36203cMo135856d.m147306e();
        C35645f0.m144275o(c36203cM147306e, "fqName.parent()");
        LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment) C35411r0.m143210L2(lazyJavaPackageFragmentProvider.mo145366a(c36203cM147306e));
        if (lazyJavaPackageFragment != null) {
            return lazyJavaPackageFragment.m146186I0(javaClass);
        }
        return null;
    }
}
