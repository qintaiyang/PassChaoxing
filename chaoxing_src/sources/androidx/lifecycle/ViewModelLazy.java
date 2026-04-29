package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import p50.InterfaceC38926k;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewModelLazy<VM extends ViewModel> implements InterfaceC35477f0<VM> {

    @Nullable
    private VM cached;

    @NotNull
    private final InterfaceC39199a<CreationExtras> extrasProducer;

    @NotNull
    private final InterfaceC39199a<ViewModelProvider.Factory> factoryProducer;

    @NotNull
    private final InterfaceC39199a<ViewModelStore> storeProducer;

    @NotNull
    private final InterfaceC35725d<VM> viewModelClass;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC38926k
    public ViewModelLazy(@NotNull InterfaceC35725d<VM> viewModelClass, @NotNull InterfaceC39199a<? extends ViewModelStore> storeProducer, @NotNull InterfaceC39199a<? extends ViewModelProvider.Factory> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        C35645f0.m144276p(viewModelClass, "viewModelClass");
        C35645f0.m144276p(storeProducer, "storeProducer");
        C35645f0.m144276p(factoryProducer, "factoryProducer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38926k
    public ViewModelLazy(@NotNull InterfaceC35725d<VM> viewModelClass, @NotNull InterfaceC39199a<? extends ViewModelStore> storeProducer, @NotNull InterfaceC39199a<? extends ViewModelProvider.Factory> factoryProducer, @NotNull InterfaceC39199a<? extends CreationExtras> extrasProducer) {
        C35645f0.m144276p(viewModelClass, "viewModelClass");
        C35645f0.m144276p(storeProducer, "storeProducer");
        C35645f0.m144276p(factoryProducer, "factoryProducer");
        C35645f0.m144276p(extrasProducer, "extrasProducer");
        this.viewModelClass = viewModelClass;
        this.storeProducer = storeProducer;
        this.factoryProducer = factoryProducer;
        this.extrasProducer = extrasProducer;
    }

    @Override // kotlin.InterfaceC35477f0
    @NotNull
    public VM getValue() {
        VM vm2 = this.cached;
        if (vm2 != null) {
            return vm2;
        }
        VM vm3 = (VM) new ViewModelProvider(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke()).get(C38917b.m158879e(this.viewModelClass));
        this.cached = vm3;
        return vm3;
    }

    @Override // kotlin.InterfaceC35477f0
    public boolean isInitialized() {
        return this.cached != null;
    }

    public /* synthetic */ ViewModelLazy(InterfaceC35725d interfaceC35725d, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, InterfaceC39199a interfaceC39199a3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35725d, interfaceC39199a, interfaceC39199a2, (i11 & 8) != 0 ? new InterfaceC39199a<CreationExtras.Empty>() { // from class: androidx.lifecycle.ViewModelLazy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final CreationExtras.Empty invoke() {
                return CreationExtras.Empty.INSTANCE;
            }
        } : interfaceC39199a3);
    }
}
