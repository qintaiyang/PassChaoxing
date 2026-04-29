package androidx.camera.core;

import android.graphics.PointF;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraInfoInternal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DisplayOrientedMeteringPointFactory extends MeteringPointFactory {

    @NonNull
    private final CameraInfo mCameraInfo;

    @NonNull
    private final Display mDisplay;
    private final float mHeight;
    private final float mWidth;

    @Nullable
    private Integer getLensFacing() {
        CameraInfo cameraInfo = this.mCameraInfo;
        if (cameraInfo instanceof CameraInfoInternal) {
            return ((CameraInfoInternal) cameraInfo).getLensFacing();
        }
        return null;
    }

    private int getRelativeCameraOrientation(boolean z11) {
        try {
            int sensorRotationDegrees = this.mCameraInfo.getSensorRotationDegrees(this.mDisplay.getRotation());
            return z11 ? (360 - sensorRotationDegrees) % 360 : sensorRotationDegrees;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // androidx.camera.core.MeteringPointFactory
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PointF convertPoint(float f11, float f12) {
        float f13 = this.mWidth;
        float f14 = this.mHeight;
        Integer lensFacing = getLensFacing();
        boolean z11 = lensFacing != null && lensFacing.intValue() == 0;
        int relativeCameraOrientation = getRelativeCameraOrientation(z11);
        if (relativeCameraOrientation != 90 && relativeCameraOrientation != 270) {
            f12 = f11;
            f11 = f12;
            f14 = f13;
            f13 = f14;
        }
        if (relativeCameraOrientation == 90) {
            f11 = f13 - f11;
        } else if (relativeCameraOrientation == 180) {
            f12 = f14 - f12;
            f11 = f13 - f11;
        } else if (relativeCameraOrientation == 270) {
            f12 = f14 - f12;
        }
        if (z11) {
            f12 = f14 - f12;
        }
        return new PointF(f12 / f14, f11 / f13);
    }

    public DisplayOrientedMeteringPointFactory(@NonNull Display display, @NonNull CameraInfo cameraInfo, float f11, float f12) {
        this.mWidth = f11;
        this.mHeight = f12;
        this.mDisplay = display;
        this.mCameraInfo = cameraInfo;
    }
}
