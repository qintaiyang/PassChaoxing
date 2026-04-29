package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.C35485h0;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35477f0;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavGraphViewModelLazyKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$1\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1 */
    public static final class C18011 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18011(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            return NavGraphViewModelLazyKt.m170244navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$2\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2 */
    public static final class C18022 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18022(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazyKt.m170244navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$3\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3 */
    public static final class C18033 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;
        final /* synthetic */ InterfaceC39199a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18033(InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$extrasProducer = interfaceC39199a;
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC39199a<CreationExtras> interfaceC39199a = this.$extrasProducer;
            return (interfaceC39199a == null || (creationExtrasInvoke = interfaceC39199a.invoke()) == null) ? NavGraphViewModelLazyKt.m170245navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$4\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4 */
    public static final class C18044 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18044(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazyKt.m170245navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$5\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5 */
    public static final class C18055 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18055(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            return NavGraphViewModelLazyKt.m170246navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$6\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6 */
    public static final class C18066 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18066(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazyKt.m170246navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$7\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7 */
    public static final class C18077 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;
        final /* synthetic */ InterfaceC39199a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18077(InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$extrasProducer = interfaceC39199a;
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC39199a<CreationExtras> interfaceC39199a = this.$extrasProducer;
            return (interfaceC39199a == null || (creationExtrasInvoke = interfaceC39199a.invoke()) == null) ? NavGraphViewModelLazyKt.m170247navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nNavGraphViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphViewModelLazy.kt\nandroidx/navigation/NavGraphViewModelLazyKt$navGraphViewModels$8\n*L\n1#1,220:1\n*E\n"})
    /* renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8 */
    public static final class C18088 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ InterfaceC35477f0<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18088(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
            super(0);
            this.$backStackEntry$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            return NavGraphViewModelLazyKt.m170247navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Superseded by navGraphViewModels that takes a CreationExtras producer")
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> navGraphViewModels(Fragment fragment, @IdRes int i11, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a) {
        C35645f0.m144276p(fragment, "<this>");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(fragment, i11));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18011 c18011 = new C18011(interfaceC35477f0M143661c);
        if (interfaceC39199a == null) {
            interfaceC39199a = new C18022(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1, c18011, interfaceC39199a);
    }

    public static /* synthetic */ InterfaceC35477f0 navGraphViewModels$default(Fragment fragment, int i11, InterfaceC39199a interfaceC39199a, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC39199a = null;
        }
        C35645f0.m144276p(fragment, "<this>");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(fragment, i11));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18011 c18011 = new C18011(interfaceC35477f0M143661c);
        if (interfaceC39199a == null) {
            interfaceC39199a = new C18022(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1, c18011, interfaceC39199a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: navGraphViewModels$lambda-0, reason: not valid java name */
    public static final NavBackStackEntry m170244navGraphViewModels$lambda0(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: navGraphViewModels$lambda-1, reason: not valid java name */
    public static final NavBackStackEntry m170245navGraphViewModels$lambda1(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: navGraphViewModels$lambda-2, reason: not valid java name */
    public static final NavBackStackEntry m170246navGraphViewModels$lambda2(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: navGraphViewModels$lambda-3, reason: not valid java name */
    public static final NavBackStackEntry m170247navGraphViewModels$lambda3(InterfaceC35477f0<NavBackStackEntry> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> navGraphViewModels(Fragment fragment, @IdRes int i11, InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a2) {
        C35645f0.m144276p(fragment, "<this>");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4(fragment, i11));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18033 c18033 = new C18033(interfaceC39199a, interfaceC35477f0M143661c);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C18044(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2, c18033, interfaceC39199a2);
    }

    public static /* synthetic */ InterfaceC35477f0 navGraphViewModels$default(Fragment fragment, int i11, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC39199a = null;
        }
        if ((i12 & 4) != 0) {
            interfaceC39199a2 = null;
        }
        C35645f0.m144276p(fragment, "<this>");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4(fragment, i11));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18033 c18033 = new C18033(interfaceC39199a, interfaceC35477f0M143661c);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C18044(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2, c18033, interfaceC39199a2);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Superseded by navGraphViewModels that takes a CreationExtras producer")
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> navGraphViewModels(Fragment fragment, String navGraphRoute, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a) {
        C35645f0.m144276p(fragment, "<this>");
        C35645f0.m144276p(navGraphRoute, "navGraphRoute");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6(fragment, navGraphRoute));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18055 c18055 = new C18055(interfaceC35477f0M143661c);
        if (interfaceC39199a == null) {
            interfaceC39199a = new C18066(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3, c18055, interfaceC39199a);
    }

    public static /* synthetic */ InterfaceC35477f0 navGraphViewModels$default(Fragment fragment, String navGraphRoute, InterfaceC39199a interfaceC39199a, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC39199a = null;
        }
        C35645f0.m144276p(fragment, "<this>");
        C35645f0.m144276p(navGraphRoute, "navGraphRoute");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6(fragment, navGraphRoute));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18055 c18055 = new C18055(interfaceC35477f0M143661c);
        if (interfaceC39199a == null) {
            interfaceC39199a = new C18066(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3, c18055, interfaceC39199a);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> navGraphViewModels(Fragment fragment, String navGraphRoute, InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a2) {
        C35645f0.m144276p(fragment, "<this>");
        C35645f0.m144276p(navGraphRoute, "navGraphRoute");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8(fragment, navGraphRoute));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18077 c18077 = new C18077(interfaceC39199a, interfaceC35477f0M143661c);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C18088(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4, c18077, interfaceC39199a2);
    }

    public static /* synthetic */ InterfaceC35477f0 navGraphViewModels$default(Fragment fragment, String navGraphRoute, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC39199a = null;
        }
        if ((i11 & 4) != 0) {
            interfaceC39199a2 = null;
        }
        C35645f0.m144276p(fragment, "<this>");
        C35645f0.m144276p(navGraphRoute, "navGraphRoute");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8(fragment, navGraphRoute));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4(interfaceC35477f0M143661c);
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C18077 c18077 = new C18077(interfaceC39199a, interfaceC35477f0M143661c);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C18088(interfaceC35477f0M143661c);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, interfaceC35725dM144339d, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4, c18077, interfaceC39199a2);
    }
}
