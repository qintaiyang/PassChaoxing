package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.DialogFragment;
import androidx.navigation.NavDestinationBuilder;
import androidx.navigation.NavDestinationDsl;
import androidx.navigation.fragment.DialogFragmentNavigator;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NavDestinationDsl
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DialogFragmentNavigatorDestinationBuilder extends NavDestinationBuilder<DialogFragmentNavigator.Destination> {

    @NotNull
    private InterfaceC35725d<? extends DialogFragment> fragmentClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "Use routes to build your DialogFragmentNavigatorDestination instead", replaceWith = @InterfaceC36765z0(expression = "DialogFragmentNavigatorDestinationBuilder(navigator, route = id.toString(), fragmentClass) ", imports = {}))
    public DialogFragmentNavigatorDestinationBuilder(@NotNull DialogFragmentNavigator navigator, @IdRes int i11, @NotNull InterfaceC35725d<? extends DialogFragment> fragmentClass) {
        super(navigator, i11);
        C35645f0.m144276p(navigator, "navigator");
        C35645f0.m144276p(fragmentClass, "fragmentClass");
        this.fragmentClass = fragmentClass;
    }

    @Override // androidx.navigation.NavDestinationBuilder
    @NotNull
    public DialogFragmentNavigator.Destination build() {
        DialogFragmentNavigator.Destination destination = (DialogFragmentNavigator.Destination) super.build();
        String name = C38917b.m158879e(this.fragmentClass).getName();
        C35645f0.m144275o(name, "fragmentClass.java.name");
        destination.setClassName(name);
        return destination;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogFragmentNavigatorDestinationBuilder(@NotNull DialogFragmentNavigator navigator, @NotNull String route, @NotNull InterfaceC35725d<? extends DialogFragment> fragmentClass) {
        super(navigator, route);
        C35645f0.m144276p(navigator, "navigator");
        C35645f0.m144276p(route, "route");
        C35645f0.m144276p(fragmentClass, "fragmentClass");
        this.fragmentClass = fragmentClass;
    }
}
