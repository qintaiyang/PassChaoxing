package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class MotionPaths implements Comparable<MotionPaths> {
    public static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    public static final int PERPENDICULAR = 1;
    public static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] names = {"position", "x", "y", "width", "height", "pathRotate"};
    HashMap<String, CustomVariable> customAttributes;
    float height;
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    int mDrawPath;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mPathRotate;
    float mProgress;
    float mRelativeAngle;
    Motion mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;

    /* renamed from: x */
    float f1462x;

    /* renamed from: y */
    float f1463y;

    public MotionPaths() {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = -1;
        this.mAnimateRelativeTo = -1;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.customAttributes = new HashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private static final float xRotate(float f11, float f12, float f13, float f14, float f15, float f16) {
        return (((f15 - f13) * f12) - ((f16 - f14) * f11)) + f13;
    }

    private static final float yRotate(float f11, float f12, float f13, float f14, float f15, float f16) {
        return ((f15 - f13) * f11) + ((f16 - f14) * f12) + f14;
    }

    public void getCenter(double d11, int[] iArr, double[] dArr, float[] fArr, int i11) {
        float fSin = this.f1462x;
        float fCos = this.f1463y;
        float f11 = this.width;
        float f12 = this.height;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f13 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                fSin = f13;
            } else if (i13 == 2) {
                fCos = f13;
            } else if (i13 == 3) {
                f11 = f13;
            } else if (i13 == 4) {
                f12 = f13;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.getCenter(d11, fArr2, new float[2]);
            float f14 = fArr2[0];
            float f15 = fArr2[1];
            double d12 = f14;
            double d13 = fSin;
            double d14 = fCos;
            fSin = (float) ((d12 + (Math.sin(d14) * d13)) - (f11 / 2.0f));
            fCos = (float) ((f15 - (d13 * Math.cos(d14))) - (f12 / 2.0f));
        }
        fArr[i11] = fSin + (f11 / 2.0f) + 0.0f;
        fArr[i11 + 1] = fCos + (f12 / 2.0f) + 0.0f;
    }

    public void applyParameters(MotionWidget motionWidget) {
        this.mKeyFrameEasing = Easing.getInterpolator(motionWidget.motion.mTransitionEasing);
        MotionWidget.Motion motion = motionWidget.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mAnimateCircleAngleTo = motion.mAnimateCircleAngleTo;
        this.mProgress = motionWidget.propertySet.mProgress;
        this.mRelativeAngle = 0.0f;
        for (String str : motionWidget.getCustomAttributeNames()) {
            CustomVariable customAttribute = motionWidget.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.customAttributes.put(str, customAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.position, motionPaths.position);
    }

    public void configureRelativeTo(Motion motion) {
        motion.getPos(this.mProgress);
    }

    public void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z11) {
        boolean zDiff = diff(this.f1462x, motionPaths.f1462x);
        boolean zDiff2 = diff(this.f1463y, motionPaths.f1463y);
        zArr[0] = zArr[0] | diff(this.position, motionPaths.position);
        boolean z12 = zDiff | zDiff2 | z11;
        zArr[1] = zArr[1] | z12;
        zArr[2] = z12 | zArr[2];
        zArr[3] = zArr[3] | diff(this.width, motionPaths.width);
        zArr[4] = diff(this.height, motionPaths.height) | zArr[4];
    }

    public void fillStandard(double[] dArr, int[] iArr) {
        float[] fArr = {this.position, this.f1462x, this.f1463y, this.width, this.height, this.mPathRotate};
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 < 6) {
                dArr[i11] = fArr[r1];
                i11++;
            }
        }
    }

    public void getBounds(int[] iArr, double[] dArr, float[] fArr, int i11) {
        float f11 = this.width;
        float f12 = this.height;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f13 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 3) {
                f11 = f13;
            } else if (i13 == 4) {
                f12 = f13;
            }
        }
        fArr[i11] = f11;
        fArr[i11 + 1] = f12;
    }

    public void getCenterVelocity(double d11, int[] iArr, double[] dArr, float[] fArr, int i11) {
        float fSin = this.f1462x;
        float fCos = this.f1463y;
        float f11 = this.width;
        float f12 = this.height;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f13 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                fSin = f13;
            } else if (i13 == 2) {
                fCos = f13;
            } else if (i13 == 3) {
                f11 = f13;
            } else if (i13 == 4) {
                f12 = f13;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.getCenter(d11, fArr2, new float[2]);
            float f14 = fArr2[0];
            float f15 = fArr2[1];
            double d12 = f14;
            double d13 = fSin;
            double d14 = fCos;
            fSin = (float) ((d12 + (Math.sin(d14) * d13)) - (f11 / 2.0f));
            fCos = (float) ((f15 - (d13 * Math.cos(d14))) - (f12 / 2.0f));
        }
        fArr[i11] = fSin + (f11 / 2.0f) + 0.0f;
        fArr[i11 + 1] = fCos + (f12 / 2.0f) + 0.0f;
    }

    public int getCustomData(String str, double[] dArr, int i11) {
        CustomVariable customVariable = this.customAttributes.get(str);
        int i12 = 0;
        if (customVariable == null) {
            return 0;
        }
        if (customVariable.numberOfInterpolatedValues() == 1) {
            dArr[i11] = customVariable.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = customVariable.numberOfInterpolatedValues();
        customVariable.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        while (i12 < iNumberOfInterpolatedValues) {
            dArr[i11] = r2[i12];
            i12++;
            i11++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int getCustomDataCount(String str) {
        CustomVariable customVariable = this.customAttributes.get(str);
        if (customVariable == null) {
            return 0;
        }
        return customVariable.numberOfInterpolatedValues();
    }

    public void getRect(int[] iArr, double[] dArr, float[] fArr, int i11) {
        float f11 = this.f1462x;
        float fCos = this.f1463y;
        float f12 = this.width;
        float f13 = this.height;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f14 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                f11 = f14;
            } else if (i13 == 2) {
                fCos = f14;
            } else if (i13 == 3) {
                f12 = f14;
            } else if (i13 == 4) {
                f13 = f14;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float centerX = motion.getCenterX();
            float centerY = this.mRelativeToController.getCenterY();
            double d11 = f11;
            double d12 = fCos;
            float fSin = (float) ((centerX + (Math.sin(d12) * d11)) - (f12 / 2.0f));
            fCos = (float) ((centerY - (d11 * Math.cos(d12))) - (f13 / 2.0f));
            f11 = fSin;
        }
        float f15 = f12 + f11;
        float f16 = f13 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i11] = f11 + 0.0f;
        fArr[i11 + 1] = fCos + 0.0f;
        fArr[i11 + 2] = f15 + 0.0f;
        fArr[i11 + 3] = fCos + 0.0f;
        fArr[i11 + 4] = f15 + 0.0f;
        fArr[i11 + 5] = f16 + 0.0f;
        fArr[i11 + 6] = f11 + 0.0f;
        fArr[i11 + 7] = f16 + 0.0f;
    }

    public boolean hasCustomData(String str) {
        return this.customAttributes.containsKey(str);
    }

    public void initCartesian(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f11 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f11;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        float f12 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f11 : motionKeyPosition.mPercentWidth;
        float f13 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f11 : motionKeyPosition.mPercentHeight;
        float f14 = motionPaths2.width;
        float f15 = motionPaths.width;
        float f16 = motionPaths2.height;
        float f17 = motionPaths.height;
        this.position = this.time;
        float f18 = motionPaths.f1462x;
        float f19 = motionPaths.f1463y;
        float f21 = f11;
        float f22 = (motionPaths2.f1462x + (f14 / 2.0f)) - ((f15 / 2.0f) + f18);
        float f23 = (motionPaths2.f1463y + (f16 / 2.0f)) - (f19 + (f17 / 2.0f));
        float f24 = ((f14 - f15) * f12) / 2.0f;
        this.f1462x = (int) ((f18 + (f22 * f21)) - f24);
        float f25 = ((f16 - f17) * f13) / 2.0f;
        this.f1463y = (int) ((f19 + (f23 * f21)) - f25);
        this.width = (int) (f15 + r9);
        this.height = (int) (f17 + r12);
        float f26 = Float.isNaN(motionKeyPosition.mPercentX) ? f21 : motionKeyPosition.mPercentX;
        float f27 = Float.isNaN(motionKeyPosition.mAltPercentY) ? 0.0f : motionKeyPosition.mAltPercentY;
        if (!Float.isNaN(motionKeyPosition.mPercentY)) {
            f21 = motionKeyPosition.mPercentY;
        }
        float f28 = Float.isNaN(motionKeyPosition.mAltPercentX) ? 0.0f : motionKeyPosition.mAltPercentX;
        this.mMode = 0;
        this.f1462x = (int) (((motionPaths.f1462x + (f26 * f22)) + (f28 * f23)) - f24);
        this.f1463y = (int) (((motionPaths.f1463y + (f22 * f27)) + (f23 * f21)) - f25);
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void initPath(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f11 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f11;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        float f12 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f11 : motionKeyPosition.mPercentWidth;
        float f13 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f11 : motionKeyPosition.mPercentHeight;
        float f14 = motionPaths2.width - motionPaths.width;
        float f15 = motionPaths2.height - motionPaths.height;
        this.position = this.time;
        if (!Float.isNaN(motionKeyPosition.mPercentX)) {
            f11 = motionKeyPosition.mPercentX;
        }
        float f16 = motionPaths.f1462x;
        float f17 = motionPaths.width;
        float f18 = motionPaths.f1463y;
        float f19 = motionPaths.height;
        float f21 = f11;
        float f22 = (motionPaths2.f1462x + (motionPaths2.width / 2.0f)) - ((f17 / 2.0f) + f16);
        float f23 = (motionPaths2.f1463y + (motionPaths2.height / 2.0f)) - ((f19 / 2.0f) + f18);
        float f24 = f22 * f21;
        float f25 = (f14 * f12) / 2.0f;
        this.f1462x = (int) ((f16 + f24) - f25);
        float f26 = f23 * f21;
        float f27 = (f15 * f13) / 2.0f;
        this.f1463y = (int) ((f18 + f26) - f27);
        this.width = (int) (f17 + r7);
        this.height = (int) (f19 + r8);
        float f28 = Float.isNaN(motionKeyPosition.mPercentY) ? 0.0f : motionKeyPosition.mPercentY;
        this.mMode = 1;
        float f29 = (int) ((motionPaths.f1462x + f24) - f25);
        float f31 = (int) ((motionPaths.f1463y + f26) - f27);
        this.f1462x = f29 + ((-f23) * f28);
        this.f1463y = f31 + (f22 * f28);
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void initPolar(int i11, int i12, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float f11;
        float f12 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f12;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        this.mMode = motionKeyPosition.mPositionType;
        float f13 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f12 : motionKeyPosition.mPercentWidth;
        float f14 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f12 : motionKeyPosition.mPercentHeight;
        float f15 = motionPaths2.width;
        float f16 = motionPaths.width;
        float f17 = motionPaths2.height;
        float f18 = motionPaths.height;
        this.position = this.time;
        this.width = (int) (f16 + ((f15 - f16) * f13));
        this.height = (int) (f18 + ((f17 - f18) * f14));
        int i13 = motionKeyPosition.mPositionType;
        if (i13 == 1) {
            float f19 = Float.isNaN(motionKeyPosition.mPercentX) ? f12 : motionKeyPosition.mPercentX;
            float f21 = motionPaths2.f1462x;
            float f22 = motionPaths.f1462x;
            this.f1462x = (f19 * (f21 - f22)) + f22;
            if (!Float.isNaN(motionKeyPosition.mPercentY)) {
                f12 = motionKeyPosition.mPercentY;
            }
            float f23 = motionPaths2.f1463y;
            float f24 = motionPaths.f1463y;
            this.f1463y = (f12 * (f23 - f24)) + f24;
        } else if (i13 != 2) {
            float f25 = Float.isNaN(motionKeyPosition.mPercentX) ? f12 : motionKeyPosition.mPercentX;
            float f26 = motionPaths2.f1462x;
            float f27 = motionPaths.f1462x;
            this.f1462x = (f25 * (f26 - f27)) + f27;
            if (!Float.isNaN(motionKeyPosition.mPercentY)) {
                f12 = motionKeyPosition.mPercentY;
            }
            float f28 = motionPaths2.f1463y;
            float f29 = motionPaths.f1463y;
            this.f1463y = (f12 * (f28 - f29)) + f29;
        } else {
            if (Float.isNaN(motionKeyPosition.mPercentX)) {
                float f31 = motionPaths2.f1462x;
                float f32 = motionPaths.f1462x;
                fMin = ((f31 - f32) * f12) + f32;
            } else {
                fMin = Math.min(f14, f13) * motionKeyPosition.mPercentX;
            }
            this.f1462x = fMin;
            if (Float.isNaN(motionKeyPosition.mPercentY)) {
                float f33 = motionPaths2.f1463y;
                float f34 = motionPaths.f1463y;
                f11 = (f12 * (f33 - f34)) + f34;
            } else {
                f11 = motionKeyPosition.mPercentY;
            }
            this.f1463y = f11;
        }
        this.mAnimateRelativeTo = motionPaths.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void initScreen(int i11, int i12, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f11 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f11;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        float f12 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f11 : motionKeyPosition.mPercentWidth;
        float f13 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f11 : motionKeyPosition.mPercentHeight;
        float f14 = motionPaths2.width;
        float f15 = motionPaths.width;
        float f16 = motionPaths2.height;
        float f17 = motionPaths.height;
        this.position = this.time;
        float f18 = motionPaths.f1462x;
        float f19 = motionPaths.f1463y;
        float f21 = motionPaths2.f1462x + (f14 / 2.0f);
        float f22 = motionPaths2.f1463y + (f16 / 2.0f);
        float f23 = (f14 - f15) * f12;
        this.f1462x = (int) ((f18 + ((f21 - ((f15 / 2.0f) + f18)) * f11)) - (f23 / 2.0f));
        float f24 = (f16 - f17) * f13;
        this.f1463y = (int) ((f19 + ((f22 - (f19 + (f17 / 2.0f))) * f11)) - (f24 / 2.0f));
        this.width = (int) (f15 + f23);
        this.height = (int) (f17 + f24);
        this.mMode = 2;
        if (!Float.isNaN(motionKeyPosition.mPercentX)) {
            this.f1462x = (int) (motionKeyPosition.mPercentX * ((int) (i11 - this.width)));
        }
        if (!Float.isNaN(motionKeyPosition.mPercentY)) {
            this.f1463y = (int) (motionKeyPosition.mPercentY * ((int) (i12 - this.height)));
        }
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void setBounds(float f11, float f12, float f13, float f14) {
        this.f1462x = f11;
        this.f1463y = f12;
        this.width = f13;
        this.height = f14;
    }

    public void setDpDt(float f11, float f12, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f17 = (float) dArr[i11];
            double d11 = dArr2[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f13 = f17;
            } else if (i12 == 2) {
                f15 = f17;
            } else if (i12 == 3) {
                f14 = f17;
            } else if (i12 == 4) {
                f16 = f17;
            }
        }
        float f18 = f13 - ((0.0f * f14) / 2.0f);
        float f19 = f15 - ((0.0f * f16) / 2.0f);
        fArr[0] = (f18 * (1.0f - f11)) + (((f14 * 1.0f) + f18) * f11) + 0.0f;
        fArr[1] = (f19 * (1.0f - f12)) + (((f16 * 1.0f) + f19) * f12) + 0.0f;
    }

    public void setView(float f11, MotionWidget motionWidget, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f12;
        float fSin = this.f1462x;
        float fCos = this.f1463y;
        float f13 = this.width;
        float f14 = this.height;
        if (iArr.length != 0 && this.mTempValue.length <= iArr[iArr.length - 1]) {
            int i11 = iArr[iArr.length - 1] + 1;
            this.mTempValue = new double[i11];
            this.mTempDelta = new double[i11];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        for (int i12 = 0; i12 < iArr.length; i12++) {
            double[] dArr4 = this.mTempValue;
            int i13 = iArr[i12];
            dArr4[i13] = dArr[i12];
            this.mTempDelta[i13] = dArr2[i12];
        }
        float f15 = Float.NaN;
        int i14 = 0;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        while (true) {
            double[] dArr5 = this.mTempValue;
            if (i14 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i14]) && (dArr3 == null || dArr3[i14] == 0.0d)) {
                f12 = f15;
            } else {
                double d11 = dArr3 != null ? dArr3[i14] : 0.0d;
                if (!Double.isNaN(this.mTempValue[i14])) {
                    d11 = this.mTempValue[i14] + d11;
                }
                f12 = f15;
                float f21 = (float) d11;
                float f22 = (float) this.mTempDelta[i14];
                if (i14 == 1) {
                    f15 = f12;
                    f16 = f22;
                    fSin = f21;
                } else if (i14 == 2) {
                    f15 = f12;
                    f17 = f22;
                    fCos = f21;
                } else if (i14 == 3) {
                    f15 = f12;
                    f18 = f22;
                    f13 = f21;
                } else if (i14 == 4) {
                    f15 = f12;
                    f19 = f22;
                    f14 = f21;
                } else if (i14 == 5) {
                    f15 = f21;
                }
                i14++;
            }
            f15 = f12;
            i14++;
        }
        float f23 = f15;
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motion.getCenter(f11, fArr, fArr2);
            float f24 = fArr[0];
            float f25 = fArr[1];
            float f26 = fArr2[0];
            float f27 = fArr2[1];
            double d12 = f24;
            double d13 = fSin;
            double d14 = fCos;
            fSin = (float) ((d12 + (Math.sin(d14) * d13)) - (f13 / 2.0f));
            fCos = (float) ((f25 - (Math.cos(d14) * d13)) - (f14 / 2.0f));
            double d15 = f26;
            double d16 = f16;
            double dSin = d15 + (Math.sin(d14) * d16);
            double dCos = Math.cos(d14) * d13;
            double d17 = f17;
            float f28 = (float) (dSin + (dCos * d17));
            float fCos2 = (float) ((f27 - (d16 * Math.cos(d14))) + (Math.sin(d14) * d13 * d17));
            if (dArr2.length >= 2) {
                dArr2[0] = f28;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f23)) {
                motionWidget.setRotationZ((float) (f23 + Math.toDegrees(Math.atan2(fCos2, f28))));
            }
        } else if (!Float.isNaN(f23)) {
            motionWidget.setRotationZ((float) (0.0f + f23 + Math.toDegrees(Math.atan2(f17 + (f19 / 2.0f), f16 + (f18 / 2.0f)))));
        }
        float f29 = fSin + 0.5f;
        float f31 = fCos + 0.5f;
        motionWidget.layout((int) f29, (int) f31, (int) (f29 + f13), (int) (f31 + f14));
    }

    public void setupRelative(Motion motion, MotionPaths motionPaths) {
        double d11 = ((this.f1462x + (this.width / 2.0f)) - motionPaths.f1462x) - (motionPaths.width / 2.0f);
        double d12 = ((this.f1463y + (this.height / 2.0f)) - motionPaths.f1463y) - (motionPaths.height / 2.0f);
        this.mRelativeToController = motion;
        this.f1462x = (float) Math.hypot(d12, d11);
        if (Float.isNaN(this.mRelativeAngle)) {
            this.f1463y = (float) (Math.atan2(d12, d11) + 1.5707963267948966d);
        } else {
            this.f1463y = (float) Math.toRadians(this.mRelativeAngle);
        }
    }

    private boolean diff(float f11, float f12) {
        if (!Float.isNaN(f11) && !Float.isNaN(f12)) {
            if (Math.abs(f11 - f12) <= 1.0E-6f) {
                return false;
            }
            return true;
        }
        if (Float.isNaN(f11) == Float.isNaN(f12)) {
            return false;
        }
        return true;
    }

    public MotionPaths(int i11, int i12, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = -1;
        this.mAnimateRelativeTo = -1;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.customAttributes = new HashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        if (motionPaths.mAnimateRelativeTo != -1) {
            initPolar(i11, i12, motionKeyPosition, motionPaths, motionPaths2);
            return;
        }
        int i13 = motionKeyPosition.mPositionType;
        if (i13 == 1) {
            initPath(motionKeyPosition, motionPaths, motionPaths2);
        } else if (i13 != 2) {
            initCartesian(motionKeyPosition, motionPaths, motionPaths2);
        } else {
            initScreen(i11, i12, motionKeyPosition, motionPaths, motionPaths2);
        }
    }

    public void getCenter(double d11, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f11;
        float fSin = this.f1462x;
        float fCos = this.f1463y;
        float f12 = this.width;
        float f13 = this.height;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f18 = (float) dArr[i11];
            float f19 = (float) dArr2[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f18;
                f14 = f19;
            } else if (i12 == 2) {
                fCos = f18;
                f16 = f19;
            } else if (i12 == 3) {
                f12 = f18;
                f15 = f19;
            } else if (i12 == 4) {
                f13 = f18;
                f17 = f19;
            }
        }
        float f21 = (f15 / 2.0f) + f14;
        float fCos2 = (f17 / 2.0f) + f16;
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motion.getCenter(d11, fArr3, fArr4);
            float f22 = fArr3[0];
            float f23 = fArr3[1];
            float f24 = fArr4[0];
            float f25 = fArr4[1];
            f11 = 2.0f;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((f22 + (Math.sin(d13) * d12)) - (f12 / 2.0f));
            fCos = (float) ((f23 - (Math.cos(d13) * d12)) - (f13 / 2.0f));
            double d14 = f14;
            double dSin = f24 + (Math.sin(d13) * d14);
            double d15 = f16;
            float fCos3 = (float) (dSin + (Math.cos(d13) * d15));
            fCos2 = (float) ((f25 - (d14 * Math.cos(d13))) + (Math.sin(d13) * d15));
            f21 = fCos3;
        } else {
            f11 = 2.0f;
        }
        fArr[0] = fSin + (f12 / f11) + 0.0f;
        fArr[1] = fCos + (f13 / f11) + 0.0f;
        fArr2[0] = f21;
        fArr2[1] = fCos2;
    }
}
