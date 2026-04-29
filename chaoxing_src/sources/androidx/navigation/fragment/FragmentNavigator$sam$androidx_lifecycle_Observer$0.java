package androidx.navigation.fragment;

import androidx.lifecycle.Observer;
import kotlin.InterfaceC36764z;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35635a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FragmentNavigator$sam$androidx_lifecycle_Observer$0 implements Observer, InterfaceC35635a0 {
    private final /* synthetic */ InterfaceC39210l function;

    public FragmentNavigator$sam$androidx_lifecycle_Observer$0(InterfaceC39210l function) {
        C35645f0.m144276p(function, "function");
        this.function = function;
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof Observer) && (obj instanceof InterfaceC35635a0)) {
            return C35645f0.m144267g(getFunctionDelegate(), ((InterfaceC35635a0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC35635a0
    @NotNull
    public final InterfaceC36764z<?> getFunctionDelegate() {
        return this.function;
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
