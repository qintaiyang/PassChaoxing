package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3\n*L\n1#1,220:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 extends Lambda implements InterfaceC39199a<ViewModelStore> {
    final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
        super(0);
        this.$backStackEntry$delegate = interfaceC35477f0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // q50.InterfaceC39199a
    @NotNull
    public final ViewModelStore invoke() {
        return NavGraphViewModelLazyKt.m170246navGraphViewModels$lambda2(this.$backStackEntry$delegate).getViewModelStore();
    }
}
