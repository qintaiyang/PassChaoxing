package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.C35485h0;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35477f0;
import kotlin.InterfaceC35700o;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FragmentViewModelLazyKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1 */
    public static final class C16471 extends Lambda implements InterfaceC39199a<ViewModelStore> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16471(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelStore invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2 */
    public static final class C16482 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16482(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$3\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3 */
    public static final class C16493 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16493(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$4\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4 */
    public static final class C16504 extends Lambda implements InterfaceC39199a<ViewModelStore> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16504(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelStore invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$5\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5 */
    public static final class C16515 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC39199a<CreationExtras> $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16515(InterfaceC39199a<? extends CreationExtras> interfaceC39199a, Fragment fragment) {
            super(0);
            this.$extrasProducer = interfaceC39199a;
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC39199a<CreationExtras> interfaceC39199a = this.$extrasProducer;
            return (interfaceC39199a == null || (creationExtrasInvoke = interfaceC39199a.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$6\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6 */
    public static final class C16526 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16526(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$2\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2 */
    public static final class C16562 extends Lambda implements InterfaceC39199a<ViewModelStore> {
        final /* synthetic */ InterfaceC35477f0<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16562(InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
            super(0);
            this.$owner$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelStore invoke() {
            return FragmentViewModelLazyKt.m170238viewModels$lambda0(this.$owner$delegate).getViewModelStore();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$3\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3 */
    public static final class C16573 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC35477f0<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16573(InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
            super(0);
            this.$owner$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ViewModelStoreOwner viewModelStoreOwnerM170238viewModels$lambda0 = FragmentViewModelLazyKt.m170238viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM170238viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM170238viewModels$lambda0 : null;
            return (hasDefaultViewModelProviderFactory == null || (defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras()) == null) ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$4\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4 */
    public static final class C16584 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ InterfaceC35477f0<ViewModelStoreOwner> $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16584(Fragment fragment, InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM170238viewModels$lambda0 = FragmentViewModelLazyKt.m170238viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM170238viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM170238viewModels$lambda0 : null;
            return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? this.$this_viewModels.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6 */
    public static final class C16606 extends Lambda implements InterfaceC39199a<ViewModelStore> {
        final /* synthetic */ InterfaceC35477f0<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16606(InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
            super(0);
            this.$owner$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelStore invoke() {
            return FragmentViewModelLazyKt.m170239viewModels$lambda1(this.$owner$delegate).getViewModelStore();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7 */
    public static final class C16617 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC39199a<CreationExtras> $extrasProducer;
        final /* synthetic */ InterfaceC35477f0<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16617(InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
            super(0);
            this.$extrasProducer = interfaceC39199a;
            this.$owner$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC39199a<CreationExtras> interfaceC39199a = this.$extrasProducer;
            if (interfaceC39199a != null && (creationExtrasInvoke = interfaceC39199a.invoke()) != null) {
                return creationExtrasInvoke;
            }
            ViewModelStoreOwner viewModelStoreOwnerM170239viewModels$lambda1 = FragmentViewModelLazyKt.m170239viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM170239viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM170239viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$8\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8 */
    public static final class C16628 extends Lambda implements InterfaceC39199a<ViewModelProvider.Factory> {
        final /* synthetic */ InterfaceC35477f0<ViewModelStoreOwner> $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16628(Fragment fragment, InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = interfaceC35477f0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM170239viewModels$lambda1 = FragmentViewModelLazyKt.m170239viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM170239viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM170239viewModels$lambda1 : null;
            return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? this.$this_viewModels.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Superseded by activityViewModels that takes a CreationExtras producer")
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> activityViewModels(Fragment fragment, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a) {
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16471 c16471 = new C16471(fragment);
        C16482 c16482 = new C16482(fragment);
        if (interfaceC39199a == null) {
            interfaceC39199a = new C16493(fragment);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16471, c16482, interfaceC39199a);
    }

    public static /* synthetic */ InterfaceC35477f0 activityViewModels$default(Fragment fragment, InterfaceC39199a interfaceC39199a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = null;
        }
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16471 c16471 = new C16471(fragment);
        C16482 c16482 = new C16482(fragment);
        if (interfaceC39199a == null) {
            interfaceC39199a = new C16493(fragment);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16471, c16482, interfaceC39199a);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Superseded by createViewModelLazy that takes a CreationExtras producer")
    @MainThread
    public static final /* synthetic */ InterfaceC35477f0 createViewModelLazy(final Fragment fragment, InterfaceC35725d interfaceC35725d, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2) {
        return createViewModelLazy(fragment, interfaceC35725d, interfaceC39199a, new InterfaceC39199a<CreationExtras>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final CreationExtras invoke() {
                return fragment.getDefaultViewModelCreationExtras();
            }
        }, interfaceC39199a2);
    }

    public static /* synthetic */ InterfaceC35477f0 createViewModelLazy$default(Fragment fragment, InterfaceC35725d interfaceC35725d, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC39199a2 = null;
        }
        return createViewModelLazy(fragment, interfaceC35725d, interfaceC39199a, interfaceC39199a2);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Superseded by viewModels that takes a CreationExtras producer")
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> viewModels(Fragment fragment, InterfaceC39199a<? extends ViewModelStoreOwner> interfaceC39199a, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a2) {
        InterfaceC35477f0 interfaceC35477f0M143660b = C35485h0.m143660b(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$2(interfaceC39199a));
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16562 c16562 = new C16562(interfaceC35477f0M143660b);
        C16573 c16573 = new C16573(interfaceC35477f0M143660b);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C16584(fragment, interfaceC35477f0M143660b);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16562, c16573, interfaceC39199a2);
    }

    public static /* synthetic */ InterfaceC35477f0 viewModels$default(final Fragment fragment, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = new InterfaceC39199a<Fragment>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.viewModels.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final Fragment invoke() {
                    return fragment;
                }

                {
                    super(0);
                }
            };
        }
        if ((i11 & 2) != 0) {
            interfaceC39199a2 = null;
        }
        InterfaceC35477f0 interfaceC35477f0M143660b = C35485h0.m143660b(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$2(interfaceC39199a));
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16562 c16562 = new C16562(interfaceC35477f0M143660b);
        C16573 c16573 = new C16573(interfaceC35477f0M143660b);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C16584(fragment, interfaceC35477f0M143660b);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16562, c16573, interfaceC39199a2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> activityViewModels(Fragment fragment, InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a2) {
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16504 c16504 = new C16504(fragment);
        C16515 c16515 = new C16515(interfaceC39199a, fragment);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C16526(fragment);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16504, c16515, interfaceC39199a2);
    }

    public static /* synthetic */ InterfaceC35477f0 activityViewModels$default(Fragment fragment, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = null;
        }
        if ((i11 & 2) != 0) {
            interfaceC39199a2 = null;
        }
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16504 c16504 = new C16504(fragment);
        C16515 c16515 = new C16515(interfaceC39199a, fragment);
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new C16526(fragment);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16504, c16515, interfaceC39199a2);
    }

    @MainThread
    @NotNull
    public static final <VM extends ViewModel> InterfaceC35477f0<VM> createViewModelLazy(@NotNull final Fragment fragment, @NotNull InterfaceC35725d<VM> interfaceC35725d, @NotNull InterfaceC39199a<? extends ViewModelStore> interfaceC39199a, @NotNull InterfaceC39199a<? extends CreationExtras> interfaceC39199a2, @Nullable InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a3) {
        if (interfaceC39199a3 == null) {
            interfaceC39199a3 = new InterfaceC39199a<ViewModelProvider.Factory>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final ViewModelProvider.Factory invoke() {
                    return fragment.getDefaultViewModelProviderFactory();
                }
            };
        }
        return new ViewModelLazy(interfaceC35725d, interfaceC39199a, interfaceC39199a3, interfaceC39199a2);
    }

    public static /* synthetic */ InterfaceC35477f0 createViewModelLazy$default(final Fragment fragment, InterfaceC35725d interfaceC35725d, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, InterfaceC39199a interfaceC39199a3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC39199a2 = new InterfaceC39199a<CreationExtras>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final CreationExtras invoke() {
                    return fragment.getDefaultViewModelCreationExtras();
                }

                {
                    super(0);
                }
            };
        }
        if ((i11 & 8) != 0) {
            interfaceC39199a3 = null;
        }
        return createViewModelLazy(fragment, interfaceC35725d, interfaceC39199a, interfaceC39199a2, interfaceC39199a3);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> viewModels(Fragment fragment, InterfaceC39199a<? extends ViewModelStoreOwner> interfaceC39199a, InterfaceC39199a<? extends CreationExtras> interfaceC39199a2, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a3) {
        InterfaceC35477f0 interfaceC35477f0M143660b = C35485h0.m143660b(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$4(interfaceC39199a));
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16606 c16606 = new C16606(interfaceC35477f0M143660b);
        C16617 c16617 = new C16617(interfaceC39199a2, interfaceC35477f0M143660b);
        if (interfaceC39199a3 == null) {
            interfaceC39199a3 = new C16628(fragment, interfaceC35477f0M143660b);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16606, c16617, interfaceC39199a3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: viewModels$lambda-0, reason: not valid java name */
    public static final ViewModelStoreOwner m170238viewModels$lambda0(InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: viewModels$lambda-1, reason: not valid java name */
    public static final ViewModelStoreOwner m170239viewModels$lambda1(InterfaceC35477f0<? extends ViewModelStoreOwner> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }

    public static /* synthetic */ InterfaceC35477f0 viewModels$default(final Fragment fragment, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, InterfaceC39199a interfaceC39199a3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = new InterfaceC39199a<Fragment>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.viewModels.5
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final Fragment invoke() {
                    return fragment;
                }

                {
                    super(0);
                }
            };
        }
        if ((i11 & 2) != 0) {
            interfaceC39199a2 = null;
        }
        if ((i11 & 4) != 0) {
            interfaceC39199a3 = null;
        }
        InterfaceC35477f0 interfaceC35477f0M143660b = C35485h0.m143660b(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$4(interfaceC39199a));
        C35645f0.m144285y(4, "VM");
        InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(ViewModel.class);
        C16606 c16606 = new C16606(interfaceC35477f0M143660b);
        C16617 c16617 = new C16617(interfaceC39199a2, interfaceC35477f0M143660b);
        if (interfaceC39199a3 == null) {
            interfaceC39199a3 = new C16628(fragment, interfaceC35477f0M143660b);
        }
        return createViewModelLazy(fragment, interfaceC35725dM144339d, c16606, c16617, interfaceC39199a3);
    }
}
