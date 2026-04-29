package androidx.navigation.p002ui;

import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationBarView;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BottomNavigationViewKt {
    public static final void setupWithNavController(@NotNull NavigationBarView navigationBarView, @NotNull NavController navController) {
        f0.p(navigationBarView, "<this>");
        f0.p(navController, "navController");
        NavigationUI.setupWithNavController(navigationBarView, navController);
    }
}
