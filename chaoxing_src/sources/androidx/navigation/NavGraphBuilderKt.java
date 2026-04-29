package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavGraphBuilderKt {
    @InterfaceC35700o(message = "Use routes to build your NavGraph instead", replaceWith = @InterfaceC36765z0(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    @NotNull
    public static final NavGraph navigation(@NotNull NavigatorProvider navigatorProvider, @IdRes int i11, @IdRes int i12, @NotNull InterfaceC39210l<? super NavGraphBuilder, C35487h2> builder) {
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i11, i12);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph navigation$default(NavigatorProvider navigatorProvider, int i11, int i12, InterfaceC39210l builder, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i11, i12);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    @NotNull
    public static final NavGraph navigation(@NotNull NavigatorProvider navigatorProvider, @NotNull String startDestination, @Nullable String str, @NotNull InterfaceC39210l<? super NavGraphBuilder, C35487h2> builder) {
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(startDestination, "startDestination");
        C35645f0.m144276p(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, startDestination, str);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph navigation$default(NavigatorProvider navigatorProvider, String startDestination, String str, InterfaceC39210l builder, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        C35645f0.m144276p(navigatorProvider, "<this>");
        C35645f0.m144276p(startDestination, "startDestination");
        C35645f0.m144276p(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, startDestination, str);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    @InterfaceC35700o(message = "Use routes to build your nested NavGraph instead", replaceWith = @InterfaceC36765z0(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void navigation(@NotNull NavGraphBuilder navGraphBuilder, @IdRes int i11, @IdRes int i12, @NotNull InterfaceC39210l<? super NavGraphBuilder, C35487h2> builder) {
        C35645f0.m144276p(navGraphBuilder, "<this>");
        C35645f0.m144276p(builder, "builder");
        NavGraphBuilder navGraphBuilder2 = new NavGraphBuilder(navGraphBuilder.getProvider(), i11, i12);
        builder.invoke(navGraphBuilder2);
        navGraphBuilder.destination(navGraphBuilder2);
    }

    public static final void navigation(@NotNull NavGraphBuilder navGraphBuilder, @NotNull String startDestination, @NotNull String route, @NotNull InterfaceC39210l<? super NavGraphBuilder, C35487h2> builder) {
        C35645f0.m144276p(navGraphBuilder, "<this>");
        C35645f0.m144276p(startDestination, "startDestination");
        C35645f0.m144276p(route, "route");
        C35645f0.m144276p(builder, "builder");
        NavGraphBuilder navGraphBuilder2 = new NavGraphBuilder(navGraphBuilder.getProvider(), startDestination, route);
        builder.invoke(navGraphBuilder2);
        navGraphBuilder.destination(navGraphBuilder2);
    }
}
