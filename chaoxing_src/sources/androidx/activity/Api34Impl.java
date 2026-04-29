package androidx.activity;

import android.window.BackEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(34)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Api34Impl {

    @NotNull
    public static final Api34Impl INSTANCE = new Api34Impl();

    @DoNotInline
    @NotNull
    public final BackEvent createOnBackEvent(float f11, float f12, float f13, int i11) {
        return new BackEvent(f11, f12, f13, i11);
    }

    @DoNotInline
    public final float progress(@NotNull BackEvent backEvent) {
        C35645f0.m144276p(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    @DoNotInline
    public final int swipeEdge(@NotNull BackEvent backEvent) {
        C35645f0.m144276p(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    @DoNotInline
    public final float touchX(@NotNull BackEvent backEvent) {
        C35645f0.m144276p(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    @DoNotInline
    public final float touchY(@NotNull BackEvent backEvent) {
        C35645f0.m144276p(backEvent, "backEvent");
        return backEvent.getTouchY();
    }

    private Api34Impl() {
    }
}
