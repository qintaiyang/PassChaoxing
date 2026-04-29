package androidx.navigation.p019ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MenuItemKt {
    public static final boolean onNavDestinationSelected(@NotNull MenuItem menuItem, @NotNull NavController navController) {
        C35645f0.m144276p(menuItem, "<this>");
        C35645f0.m144276p(navController, "navController");
        return NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
