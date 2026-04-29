package androidx.navigation.p002ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MenuItemKt {
    public static final boolean onNavDestinationSelected(@NotNull MenuItem menuItem, @NotNull NavController navController) {
        f0.p(menuItem, "<this>");
        f0.p(navController, "navController");
        return NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
