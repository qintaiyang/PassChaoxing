package io.agora.base.internal.video;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.View;
import io.agora.base.VideoFrame;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RendererCommon {
    private static float BALANCED_VISIBLE_FRACTION = 0.5625f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GlDrawer {
        void drawAlpha(int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17);

        void drawOes(int i11, int i12, float[] fArr, int i13, int i14, int i15, int i16, int i17, int i18);

        void drawRgb(int i11, int i12, float[] fArr, int i13, int i14, int i15, int i16, int i17, int i18);

        void drawYuv(int[] iArr, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17);

        void drawYuv(int[] iArr, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17, VideoFrame.ColorSpace colorSpace);

        void release();

        void setTextureCropCoord(FloatBuffer floatBuffer);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface RendererEvents {
        void onFirstFrameRendered(int i11, int i12, int i13);

        void onFrameDrawn(long j11);

        void onFrameDropped();

        void onFrameResolutionChanged(int i11, int i12, int i13);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScalingType {
        SCALE_ASPECT_FIT,
        SCALE_ASPECT_FILL,
        SCALE_ASPECT_BALANCED
    }

    public static Matrix convertMatrixToAndroidGraphicsMatrix(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        Matrix matrix = new Matrix();
        matrix.setValues(fArr2);
        return matrix;
    }

    public static Point getDisplaySize(ScalingType scalingType, float f11, int i11, int i12) {
        return getDisplaySize(convertScalingTypeToVisibleFraction(scalingType), f11, i11, i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.agora.base.internal.video.RendererCommon$1 */
    public static /* synthetic */ class C340471 {

        /* renamed from: $SwitchMap$io$agora$base$internal$video$RendererCommon$ScalingType */
        static final /* synthetic */ int[] f129523x15215812;

        static {
            int[] iArr = new int[ScalingType.values().length];
            f129523x15215812 = iArr;
            try {
                iArr[ScalingType.SCALE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f129523x15215812[ScalingType.SCALE_ASPECT_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f129523x15215812[ScalingType.SCALE_ASPECT_BALANCED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class VideoLayoutMeasure {
        private ScalingType scalingTypeMatchOrientation;
        private ScalingType scalingTypeMismatchOrientation;

        public void setScalingType(ScalingType scalingType) {
            this.scalingTypeMatchOrientation = scalingType;
            this.scalingTypeMismatchOrientation = scalingType;
        }

        public VideoLayoutMeasure() {
            ScalingType scalingType = ScalingType.SCALE_ASPECT_BALANCED;
            this.scalingTypeMatchOrientation = scalingType;
            this.scalingTypeMismatchOrientation = scalingType;
        }

        public Point measure(int i11, int i12, int i13, int i14) {
            boolean z11;
            ScalingType scalingType;
            int defaultSize = View.getDefaultSize(Integer.MAX_VALUE, i11);
            int defaultSize2 = View.getDefaultSize(Integer.MAX_VALUE, i12);
            if (i13 != 0 && i14 != 0 && defaultSize != 0 && defaultSize2 != 0) {
                float f11 = i13 / i14;
                float f12 = defaultSize / defaultSize2;
                boolean z12 = false;
                if (f11 > 1.0f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (f12 > 1.0f) {
                    z12 = true;
                }
                if (z11 == z12) {
                    scalingType = this.scalingTypeMatchOrientation;
                } else {
                    scalingType = this.scalingTypeMismatchOrientation;
                }
                Point displaySize = RendererCommon.getDisplaySize(scalingType, f11, defaultSize, defaultSize2);
                if (View.MeasureSpec.getMode(i11) == 1073741824) {
                    displaySize.x = defaultSize;
                }
                if (View.MeasureSpec.getMode(i12) == 1073741824) {
                    displaySize.y = defaultSize2;
                }
                return displaySize;
            }
            return new Point(defaultSize, defaultSize2);
        }

        public void setScalingType(ScalingType scalingType, ScalingType scalingType2) {
            this.scalingTypeMatchOrientation = scalingType;
            this.scalingTypeMismatchOrientation = scalingType2;
        }
    }

    private static void adjustOrigin(float[] fArr) {
        float f11 = fArr[12] - ((fArr[0] + fArr[4]) * 0.5f);
        fArr[12] = f11;
        float f12 = fArr[13] - ((fArr[1] + fArr[5]) * 0.5f);
        fArr[13] = f12;
        fArr[12] = f11 + 0.5f;
        fArr[13] = f12 + 0.5f;
    }

    public static float[] convertMatrixFromAndroidGraphicsMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return new float[]{fArr[0], fArr[3], 0.0f, fArr[6], fArr[1], fArr[4], 0.0f, fArr[7], 0.0f, 0.0f, 1.0f, 0.0f, fArr[2], fArr[5], 0.0f, fArr[8]};
    }

    private static float convertScalingTypeToVisibleFraction(ScalingType scalingType) {
        int i11 = C340471.f129523x15215812[scalingType.ordinal()];
        if (i11 == 1) {
            return 1.0f;
        }
        if (i11 == 2) {
            return 0.0f;
        }
        if (i11 == 3) {
            return BALANCED_VISIBLE_FRACTION;
        }
        throw new IllegalArgumentException();
    }

    private static Point getDisplaySize(float f11, float f12, int i11, int i12) {
        return (f11 == 0.0f || f12 == 0.0f) ? new Point(i11, i12) : new Point(Math.min(i11, Math.round((i12 / f11) * f12)), Math.min(i12, Math.round((i11 / f11) / f12)));
    }

    public static float[] getLayoutMatrix(boolean z11, float f11, float f12) {
        float f13;
        float f14;
        if (f12 > f11) {
            f14 = f11 / f12;
            f13 = 1.0f;
        } else {
            f13 = f12 / f11;
            f14 = 1.0f;
        }
        if (z11) {
            f13 *= -1.0f;
        }
        float[] fArr = new float[16];
        android.opengl.Matrix.setIdentityM(fArr, 0);
        android.opengl.Matrix.scaleM(fArr, 0, f13, f14, 1.0f);
        adjustOrigin(fArr);
        return fArr;
    }
}
