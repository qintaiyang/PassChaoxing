package androidx.navigation;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavigatorProviderKt {
    @NotNull
    public static final <T extends Navigator<? extends NavDestination>> T get(@NotNull NavigatorProvider navigatorProvider, @NotNull String name) {
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(name, "name");
        return (T) navigatorProvider.getNavigator(name);
    }

    @NotNull
    public static final <T extends Navigator<? extends NavDestination>> T get(@NotNull NavigatorProvider navigatorProvider, @NotNull InterfaceC35725d<T> clazz) {
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(clazz, "clazz");
        return (T) navigatorProvider.getNavigator(C38917b.m158879e(clazz));
    }

    public static final void plusAssign(@NotNull NavigatorProvider navigatorProvider, @NotNull Navigator<? extends NavDestination> navigator) {
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(navigator, "navigator");
        navigatorProvider.addNavigator(navigator);
    }

    @Nullable
    public static final Navigator<? extends NavDestination> set(@NotNull NavigatorProvider navigatorProvider, @NotNull String name, @NotNull Navigator<? extends NavDestination> navigator) {
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(navigator, "navigator");
        return navigatorProvider.addNavigator(name, navigator);
    }
}
