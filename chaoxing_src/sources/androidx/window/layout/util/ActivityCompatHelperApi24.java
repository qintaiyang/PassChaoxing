package androidx.window.layout.util;

import android.app.Activity;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(24)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityCompatHelperApi24 {

    @NotNull
    public static final ActivityCompatHelperApi24 INSTANCE = new ActivityCompatHelperApi24();

    public final boolean isInMultiWindowMode(@NotNull Activity activity) {
        C35645f0.m144276p(activity, "activity");
        return activity.isInMultiWindowMode();
    }

    private ActivityCompatHelperApi24() {
    }
}
