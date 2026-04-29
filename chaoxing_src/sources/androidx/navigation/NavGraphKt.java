package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavGraphKt {
    public static final boolean contains(@NotNull NavGraph navGraph, @IdRes int i11) {
        C35645f0.m144276p(navGraph, "<this>");
        return navGraph.findNode(i11) != null;
    }

    @NotNull
    public static final NavDestination get(@NotNull NavGraph navGraph, @IdRes int i11) {
        C35645f0.m144276p(navGraph, "<this>");
        NavDestination navDestinationFindNode = navGraph.findNode(i11);
        if (navDestinationFindNode != null) {
            return navDestinationFindNode;
        }
        throw new IllegalArgumentException("No destination for " + i11 + " was found in " + navGraph);
    }

    public static final void plusAssign(@NotNull NavGraph navGraph, @NotNull NavDestination node) {
        C35645f0.m144276p(navGraph, "<this>");
        C35645f0.m144276p(node, "node");
        navGraph.addDestination(node);
    }

    public static final boolean contains(@NotNull NavGraph navGraph, @NotNull String route) {
        C35645f0.m144276p(navGraph, "<this>");
        C35645f0.m144276p(route, "route");
        return navGraph.findNode(route) != null;
    }

    @NotNull
    public static final NavDestination get(@NotNull NavGraph navGraph, @NotNull String route) {
        C35645f0.m144276p(navGraph, "<this>");
        C35645f0.m144276p(route, "route");
        NavDestination navDestinationFindNode = navGraph.findNode(route);
        if (navDestinationFindNode != null) {
            return navDestinationFindNode;
        }
        throw new IllegalArgumentException("No destination for " + route + " was found in " + navGraph);
    }

    public static final void minusAssign(@NotNull NavGraph navGraph, @NotNull NavDestination node) {
        C35645f0.m144276p(navGraph, "<this>");
        C35645f0.m144276p(node, "node");
        navGraph.remove(node);
    }

    public static final void plusAssign(@NotNull NavGraph navGraph, @NotNull NavGraph other) {
        C35645f0.m144276p(navGraph, "<this>");
        C35645f0.m144276p(other, "other");
        navGraph.addAll(other);
    }
}
