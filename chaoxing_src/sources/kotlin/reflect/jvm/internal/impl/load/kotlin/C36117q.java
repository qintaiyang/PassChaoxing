package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35959u0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36117q implements InterfaceC35957t0 {

    /* renamed from: b */
    @NotNull
    public final LazyJavaPackageFragment f135044b;

    public C36117q(@NotNull LazyJavaPackageFragment packageFragment) {
        C35645f0.m144276p(packageFragment, "packageFragment");
        this.f135044b = packageFragment;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0
    @NotNull
    /* renamed from: b */
    public InterfaceC35959u0 mo132017b() {
        InterfaceC35959u0 NO_SOURCE_FILE = InterfaceC35959u0.f134544a;
        C35645f0.m144275o(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @NotNull
    public String toString() {
        return this.f135044b + ": " + this.f135044b.m146187J0().keySet();
    }
}
