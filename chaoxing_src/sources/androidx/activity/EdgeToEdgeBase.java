package androidx.activity;

import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class EdgeToEdgeBase implements EdgeToEdgeImpl {
    @Override // androidx.activity.EdgeToEdgeImpl
    public void adjustLayoutInDisplayCutoutMode(@NotNull Window window) {
        C35645f0.m144276p(window, "window");
    }

    @Override // androidx.activity.EdgeToEdgeImpl
    public void setUp(@NotNull SystemBarStyle statusBarStyle, @NotNull SystemBarStyle navigationBarStyle, @NotNull Window window, @NotNull View view, boolean z11, boolean z12) {
        C35645f0.m144276p(statusBarStyle, "statusBarStyle");
        C35645f0.m144276p(navigationBarStyle, "navigationBarStyle");
        C35645f0.m144276p(window, "window");
        C35645f0.m144276p(view, "view");
    }
}
