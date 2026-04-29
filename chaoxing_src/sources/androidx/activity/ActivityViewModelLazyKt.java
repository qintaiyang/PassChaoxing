package androidx.activity;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35477f0;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityViewModelLazyKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$1\n*L\n1#1,90:1\n*E\n"})
    /* renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$1 */
    public static final class C02171 extends Lambda implements InterfaceC39199a<ViewModelStore> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02171(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$2\n*L\n1#1,90:1\n*E\n"})
    /* renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$2 */
    public static final class C02182 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            return this.$this_viewModels.getDefaultViewModelCreationExtras();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02182(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$3\n*L\n1#1,90:1\n*E\n"})
    /* renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$3 */
    public static final class C02193 extends Lambda implements InterfaceC39199a<ViewModelStore> {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02193(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$4\n*L\n1#1,90:1\n*E\n"})
    /* renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$4 */
    public static final class C02204 extends Lambda implements InterfaceC39199a<CreationExtras> {
        final /* synthetic */ InterfaceC39199a<CreationExtras> $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            InterfaceC39199a<CreationExtras> interfaceC39199a = this.$extrasProducer;
            return (interfaceC39199a == null || (creationExtrasInvoke = interfaceC39199a.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : creationExtrasInvoke;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02204(InterfaceC39199a<? extends CreationExtras> interfaceC39199a, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = interfaceC39199a;
            this.$this_viewModels = componentActivity;
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Superseded by viewModels that takes a CreationExtras")
    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> viewModels(ComponentActivity componentActivity, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a) {
        C35645f0.m144276p(componentActivity, "<this>");
        if (interfaceC39199a == null) {
            interfaceC39199a = new ActivityViewModelLazyKt$viewModels$factoryPromise$1(componentActivity);
        }
        C35645f0.m144285y(4, "VM");
        return new ViewModelLazy(C35661n0.m144339d(ViewModel.class), new C02171(componentActivity), interfaceC39199a, new C02182(componentActivity));
    }

    public static /* synthetic */ InterfaceC35477f0 viewModels$default(ComponentActivity componentActivity, InterfaceC39199a interfaceC39199a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = null;
        }
        C35645f0.m144276p(componentActivity, "<this>");
        if (interfaceC39199a == null) {
            interfaceC39199a = new ActivityViewModelLazyKt$viewModels$factoryPromise$1(componentActivity);
        }
        C35645f0.m144285y(4, "VM");
        return new ViewModelLazy(C35661n0.m144339d(ViewModel.class), new C02171(componentActivity), interfaceC39199a, new C02182(componentActivity));
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> InterfaceC35477f0<VM> viewModels(ComponentActivity componentActivity, InterfaceC39199a<? extends CreationExtras> interfaceC39199a, InterfaceC39199a<? extends ViewModelProvider.Factory> interfaceC39199a2) {
        C35645f0.m144276p(componentActivity, "<this>");
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new ActivityViewModelLazyKt$viewModels$factoryPromise$2(componentActivity);
        }
        C35645f0.m144285y(4, "VM");
        return new ViewModelLazy(C35661n0.m144339d(ViewModel.class), new C02193(componentActivity), interfaceC39199a2, new C02204(interfaceC39199a, componentActivity));
    }

    public static /* synthetic */ InterfaceC35477f0 viewModels$default(ComponentActivity componentActivity, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = null;
        }
        if ((i11 & 2) != 0) {
            interfaceC39199a2 = null;
        }
        C35645f0.m144276p(componentActivity, "<this>");
        if (interfaceC39199a2 == null) {
            interfaceC39199a2 = new ActivityViewModelLazyKt$viewModels$factoryPromise$2(componentActivity);
        }
        C35645f0.m144285y(4, "VM");
        return new ViewModelLazy(C35661n0.m144339d(ViewModel.class), new C02193(componentActivity), interfaceC39199a2, new C02204(interfaceC39199a, componentActivity));
    }
}
