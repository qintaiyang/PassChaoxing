package androidx.camera.core;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface CameraControl {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OperationCanceledException extends Exception {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OperationCanceledException(@NonNull String str) {
            super(str);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OperationCanceledException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    @NonNull
    InterfaceFutureC40583a<Void> cancelFocusAndMetering();

    @NonNull
    InterfaceFutureC40583a<Void> enableTorch(boolean z11);

    @NonNull
    InterfaceFutureC40583a<Integer> setExposureCompensationIndex(int i11);

    @NonNull
    InterfaceFutureC40583a<Void> setLinearZoom(@FloatRange(from = 0.0d, m969to = 1.0d) float f11);

    @NonNull
    InterfaceFutureC40583a<Void> setZoomRatio(float f11);

    @NonNull
    InterfaceFutureC40583a<FocusMeteringResult> startFocusAndMetering(@NonNull FocusMeteringAction focusMeteringAction);
}
