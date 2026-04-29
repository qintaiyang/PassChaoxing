package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class MotionPaths implements Comparable<MotionPaths> {
    static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    static final int PERPENDICULAR = 1;
    static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] names = {"position", "x", "y", "width", "height", "pathRotate"};
    LinkedHashMap<String, ConstraintAttribute> attributes;
    float height;
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mRelativeAngle;
    MotionController mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;

    /* renamed from: x */
    float f1500x;

    /* renamed from: y */
    float f1501y;
    int mDrawPath = 0;
    float mPathRotate = Float.NaN;
    float mProgress = Float.NaN;

    public MotionPaths() {
        int i11 = Key.UNSET;
        this.mPathMotionArc = i11;
        this.mAnimateRelativeTo = i11;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.attributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private static final float xRotate(float sin, float cos, float cx2, float cy2, float x11, float y11) {
        return (((x11 - cx2) * cos) - ((y11 - cy2) * sin)) + cx2;
    }

    private static final float yRotate(float sin, float cos, float cx2, float cy2, float x11, float y11) {
        return ((x11 - cx2) * sin) + ((y11 - cy2) * cos) + cy2;
    }

    public void getCenter(double p11, int[] toUse, double[] data, float[] point, int offset) {
        float fSin = this.f1500x;
        float fCos = this.f1501y;
        float f11 = this.width;
        float f12 = this.height;
        for (int i11 = 0; i11 < toUse.length; i11++) {
            float f13 = (float) data[i11];
            int i12 = toUse[i11];
            if (i12 == 1) {
                fSin = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr = new float[2];
            motionController.getCenter(p11, fArr, new float[2]);
            float f14 = fArr[0];
            float f15 = fArr[1];
            double d11 = f14;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - (f11 / 2.0f));
            fCos = (float) ((f15 - (d12 * Math.cos(d13))) - (f12 / 2.0f));
        }
        point[offset] = fSin + (f11 / 2.0f) + 0.0f;
        point[offset + 1] = fCos + (f12 / 2.0f) + 0.0f;
    }

    public void applyParameters(ConstraintSet.Constraint c11) {
        this.mKeyFrameEasing = Easing.getInterpolator(c11.motion.mTransitionEasing);
        ConstraintSet.Motion motion = c11.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mAnimateCircleAngleTo = motion.mAnimateCircleAngleTo;
        this.mProgress = c11.propertySet.mProgress;
        this.mRelativeAngle = c11.layout.circleAngle;
        for (String str : c11.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = c11.mCustomConstraints.get(str);
            if (constraintAttribute != null && constraintAttribute.isContinuous()) {
                this.attributes.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MotionPaths o11) {
        return Float.compare(this.position, o11.position);
    }

    public void configureRelativeTo(MotionController toOrbit) {
        toOrbit.getPos(this.mProgress);
    }

    public void different(MotionPaths points, boolean[] mask, String[] custom, boolean arcMode) {
        boolean zDiff = diff(this.f1500x, points.f1500x);
        boolean zDiff2 = diff(this.f1501y, points.f1501y);
        mask[0] = mask[0] | diff(this.position, points.position);
        boolean z11 = zDiff | zDiff2 | arcMode;
        mask[1] = mask[1] | z11;
        mask[2] = z11 | mask[2];
        mask[3] = mask[3] | diff(this.width, points.width);
        mask[4] = diff(this.height, points.height) | mask[4];
    }

    public void fillStandard(double[] data, int[] toUse) {
        float[] fArr = {this.position, this.f1500x, this.f1501y, this.width, this.height, this.mPathRotate};
        int i11 = 0;
        for (int i12 : toUse) {
            if (i12 < 6) {
                data[i11] = fArr[r1];
                i11++;
            }
        }
    }

    public void getBounds(int[] toUse, double[] data, float[] point, int offset) {
        float f11 = this.width;
        float f12 = this.height;
        for (int i11 = 0; i11 < toUse.length; i11++) {
            float f13 = (float) data[i11];
            int i12 = toUse[i11];
            if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        point[offset] = f11;
        point[offset + 1] = f12;
    }

    public void getCenterVelocity(double p11, int[] toUse, double[] data, float[] point, int offset) {
        float fSin = this.f1500x;
        float fCos = this.f1501y;
        float f11 = this.width;
        float f12 = this.height;
        for (int i11 = 0; i11 < toUse.length; i11++) {
            float f13 = (float) data[i11];
            int i12 = toUse[i11];
            if (i12 == 1) {
                fSin = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr = new float[2];
            motionController.getCenter(p11, fArr, new float[2]);
            float f14 = fArr[0];
            float f15 = fArr[1];
            double d11 = f14;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - (f11 / 2.0f));
            fCos = (float) ((f15 - (d12 * Math.cos(d13))) - (f12 / 2.0f));
        }
        point[offset] = fSin + (f11 / 2.0f) + 0.0f;
        point[offset + 1] = fCos + (f12 / 2.0f) + 0.0f;
    }

    public int getCustomData(String name, double[] value, int offset) {
        ConstraintAttribute constraintAttribute = this.attributes.get(name);
        int i11 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.numberOfInterpolatedValues() == 1) {
            value[offset] = constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = constraintAttribute.numberOfInterpolatedValues();
        constraintAttribute.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        while (i11 < iNumberOfInterpolatedValues) {
            value[offset] = r2[i11];
            i11++;
            offset++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int getCustomDataCount(String name) {
        ConstraintAttribute constraintAttribute = this.attributes.get(name);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.numberOfInterpolatedValues();
    }

    public void getRect(int[] toUse, double[] data, float[] path, int offset) {
        float f11 = this.f1500x;
        float fCos = this.f1501y;
        float f12 = this.width;
        float f13 = this.height;
        for (int i11 = 0; i11 < toUse.length; i11++) {
            float f14 = (float) data[i11];
            int i12 = toUse[i11];
            if (i12 == 1) {
                f11 = f14;
            } else if (i12 == 2) {
                fCos = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float centerX = motionController.getCenterX();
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
        path[offset] = f11 + 0.0f;
        path[offset + 1] = fCos + 0.0f;
        path[offset + 2] = f15 + 0.0f;
        path[offset + 3] = fCos + 0.0f;
        path[offset + 4] = f15 + 0.0f;
        path[offset + 5] = f16 + 0.0f;
        path[offset + 6] = f11 + 0.0f;
        path[offset + 7] = f16 + 0.0f;
    }

    public boolean hasCustomData(String name) {
        return this.attributes.containsKey(name);
    }

    public void initCartesian(KeyPosition c11, MotionPaths startTimePoint, MotionPaths endTimePoint) {
        float f11 = c11.mFramePosition / 100.0f;
        this.time = f11;
        this.mDrawPath = c11.mDrawPath;
        float f12 = Float.isNaN(c11.mPercentWidth) ? f11 : c11.mPercentWidth;
        float f13 = Float.isNaN(c11.mPercentHeight) ? f11 : c11.mPercentHeight;
        float f14 = endTimePoint.width;
        float f15 = startTimePoint.width;
        float f16 = endTimePoint.height;
        float f17 = startTimePoint.height;
        this.position = this.time;
        float f18 = startTimePoint.f1500x;
        float f19 = startTimePoint.f1501y;
        float f21 = f11;
        float f22 = (endTimePoint.f1500x + (f14 / 2.0f)) - ((f15 / 2.0f) + f18);
        float f23 = (endTimePoint.f1501y + (f16 / 2.0f)) - (f19 + (f17 / 2.0f));
        float f24 = ((f14 - f15) * f12) / 2.0f;
        this.f1500x = (int) ((f18 + (f22 * f21)) - f24);
        float f25 = ((f16 - f17) * f13) / 2.0f;
        this.f1501y = (int) ((f19 + (f23 * f21)) - f25);
        this.width = (int) (f15 + r9);
        this.height = (int) (f17 + r12);
        float f26 = Float.isNaN(c11.mPercentX) ? f21 : c11.mPercentX;
        float f27 = Float.isNaN(c11.mAltPercentY) ? 0.0f : c11.mAltPercentY;
        if (!Float.isNaN(c11.mPercentY)) {
            f21 = c11.mPercentY;
        }
        float f28 = Float.isNaN(c11.mAltPercentX) ? 0.0f : c11.mAltPercentX;
        this.mMode = 0;
        this.f1500x = (int) (((startTimePoint.f1500x + (f26 * f22)) + (f28 * f23)) - f24);
        this.f1501y = (int) (((startTimePoint.f1501y + (f22 * f27)) + (f23 * f21)) - f25);
        this.mKeyFrameEasing = Easing.getInterpolator(c11.mTransitionEasing);
        this.mPathMotionArc = c11.mPathMotionArc;
    }

    public void initPath(KeyPosition c11, MotionPaths startTimePoint, MotionPaths endTimePoint) {
        float f11 = c11.mFramePosition / 100.0f;
        this.time = f11;
        this.mDrawPath = c11.mDrawPath;
        float f12 = Float.isNaN(c11.mPercentWidth) ? f11 : c11.mPercentWidth;
        float f13 = Float.isNaN(c11.mPercentHeight) ? f11 : c11.mPercentHeight;
        float f14 = endTimePoint.width - startTimePoint.width;
        float f15 = endTimePoint.height - startTimePoint.height;
        this.position = this.time;
        if (!Float.isNaN(c11.mPercentX)) {
            f11 = c11.mPercentX;
        }
        float f16 = startTimePoint.f1500x;
        float f17 = startTimePoint.width;
        float f18 = startTimePoint.f1501y;
        float f19 = startTimePoint.height;
        float f21 = f11;
        float f22 = (endTimePoint.f1500x + (endTimePoint.width / 2.0f)) - ((f17 / 2.0f) + f16);
        float f23 = (endTimePoint.f1501y + (endTimePoint.height / 2.0f)) - ((f19 / 2.0f) + f18);
        float f24 = f22 * f21;
        float f25 = (f14 * f12) / 2.0f;
        this.f1500x = (int) ((f16 + f24) - f25);
        float f26 = f23 * f21;
        float f27 = (f15 * f13) / 2.0f;
        this.f1501y = (int) ((f18 + f26) - f27);
        this.width = (int) (f17 + r7);
        this.height = (int) (f19 + r8);
        float f28 = Float.isNaN(c11.mPercentY) ? 0.0f : c11.mPercentY;
        this.mMode = 1;
        float f29 = (int) ((startTimePoint.f1500x + f24) - f25);
        float f31 = (int) ((startTimePoint.f1501y + f26) - f27);
        this.f1500x = f29 + ((-f23) * f28);
        this.f1501y = f31 + (f22 * f28);
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(c11.mTransitionEasing);
        this.mPathMotionArc = c11.mPathMotionArc;
    }

    public void initPolar(int parentWidth, int parentHeight, KeyPosition c11, MotionPaths s11, MotionPaths e11) {
        float fMin;
        float f11;
        float f12 = c11.mFramePosition / 100.0f;
        this.time = f12;
        this.mDrawPath = c11.mDrawPath;
        this.mMode = c11.mPositionType;
        float f13 = Float.isNaN(c11.mPercentWidth) ? f12 : c11.mPercentWidth;
        float f14 = Float.isNaN(c11.mPercentHeight) ? f12 : c11.mPercentHeight;
        float f15 = e11.width;
        float f16 = s11.width;
        float f17 = e11.height;
        float f18 = s11.height;
        this.position = this.time;
        this.width = (int) (f16 + ((f15 - f16) * f13));
        this.height = (int) (f18 + ((f17 - f18) * f14));
        int i11 = c11.mPositionType;
        if (i11 == 1) {
            float f19 = Float.isNaN(c11.mPercentX) ? f12 : c11.mPercentX;
            float f21 = e11.f1500x;
            float f22 = s11.f1500x;
            this.f1500x = (f19 * (f21 - f22)) + f22;
            if (!Float.isNaN(c11.mPercentY)) {
                f12 = c11.mPercentY;
            }
            float f23 = e11.f1501y;
            float f24 = s11.f1501y;
            this.f1501y = (f12 * (f23 - f24)) + f24;
        } else if (i11 != 2) {
            float f25 = Float.isNaN(c11.mPercentX) ? f12 : c11.mPercentX;
            float f26 = e11.f1500x;
            float f27 = s11.f1500x;
            this.f1500x = (f25 * (f26 - f27)) + f27;
            if (!Float.isNaN(c11.mPercentY)) {
                f12 = c11.mPercentY;
            }
            float f28 = e11.f1501y;
            float f29 = s11.f1501y;
            this.f1501y = (f12 * (f28 - f29)) + f29;
        } else {
            if (Float.isNaN(c11.mPercentX)) {
                float f31 = e11.f1500x;
                float f32 = s11.f1500x;
                fMin = ((f31 - f32) * f12) + f32;
            } else {
                fMin = Math.min(f14, f13) * c11.mPercentX;
            }
            this.f1500x = fMin;
            if (Float.isNaN(c11.mPercentY)) {
                float f33 = e11.f1501y;
                float f34 = s11.f1501y;
                f11 = (f12 * (f33 - f34)) + f34;
            } else {
                f11 = c11.mPercentY;
            }
            this.f1501y = f11;
        }
        this.mAnimateRelativeTo = s11.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(c11.mTransitionEasing);
        this.mPathMotionArc = c11.mPathMotionArc;
    }

    public void initScreen(int parentWidth, int parentHeight, KeyPosition c11, MotionPaths startTimePoint, MotionPaths endTimePoint) {
        float f11 = c11.mFramePosition / 100.0f;
        this.time = f11;
        this.mDrawPath = c11.mDrawPath;
        float f12 = Float.isNaN(c11.mPercentWidth) ? f11 : c11.mPercentWidth;
        float f13 = Float.isNaN(c11.mPercentHeight) ? f11 : c11.mPercentHeight;
        float f14 = endTimePoint.width;
        float f15 = startTimePoint.width;
        float f16 = endTimePoint.height;
        float f17 = startTimePoint.height;
        this.position = this.time;
        float f18 = startTimePoint.f1500x;
        float f19 = startTimePoint.f1501y;
        float f21 = endTimePoint.f1500x + (f14 / 2.0f);
        float f22 = endTimePoint.f1501y + (f16 / 2.0f);
        float f23 = (f14 - f15) * f12;
        this.f1500x = (int) ((f18 + ((f21 - ((f15 / 2.0f) + f18)) * f11)) - (f23 / 2.0f));
        float f24 = (f16 - f17) * f13;
        this.f1501y = (int) ((f19 + ((f22 - (f19 + (f17 / 2.0f))) * f11)) - (f24 / 2.0f));
        this.width = (int) (f15 + f23);
        this.height = (int) (f17 + f24);
        this.mMode = 2;
        if (!Float.isNaN(c11.mPercentX)) {
            this.f1500x = (int) (c11.mPercentX * ((int) (parentWidth - this.width)));
        }
        if (!Float.isNaN(c11.mPercentY)) {
            this.f1501y = (int) (c11.mPercentY * ((int) (parentHeight - this.height)));
        }
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(c11.mTransitionEasing);
        this.mPathMotionArc = c11.mPathMotionArc;
    }

    public void setBounds(float x11, float y11, float w11, float h11) {
        this.f1500x = x11;
        this.f1501y = y11;
        this.width = w11;
        this.height = h11;
    }

    public void setDpDt(float locationX, float locationY, float[] mAnchorDpDt, int[] toUse, double[] deltaData, double[] data) {
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i11 = 0; i11 < toUse.length; i11++) {
            float f15 = (float) deltaData[i11];
            double d11 = data[i11];
            int i12 = toUse[i11];
            if (i12 == 1) {
                f11 = f15;
            } else if (i12 == 2) {
                f13 = f15;
            } else if (i12 == 3) {
                f12 = f15;
            } else if (i12 == 4) {
                f14 = f15;
            }
        }
        float f16 = f11 - ((0.0f * f12) / 2.0f);
        float f17 = f13 - ((0.0f * f14) / 2.0f);
        mAnchorDpDt[0] = (f16 * (1.0f - locationX)) + (((f12 * 1.0f) + f16) * locationX) + 0.0f;
        mAnchorDpDt[1] = (f17 * (1.0f - locationY)) + (((f14 * 1.0f) + f17) * locationY) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setView(float position, View view, int[] toUse, double[] data, double[] slope, double[] cycle, boolean mForceMeasure) {
        float f11;
        float fSin = this.f1500x;
        float fCos = this.f1501y;
        float f12 = this.width;
        float f13 = this.height;
        if (toUse.length != 0 && this.mTempValue.length <= toUse[toUse.length - 1]) {
            int i11 = toUse[toUse.length - 1] + 1;
            this.mTempValue = new double[i11];
            this.mTempDelta = new double[i11];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        for (int i12 = 0; i12 < toUse.length; i12++) {
            double[] dArr = this.mTempValue;
            int i13 = toUse[i12];
            dArr[i13] = data[i12];
            this.mTempDelta[i13] = slope[i12];
        }
        float f14 = Float.NaN;
        int i14 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr2 = this.mTempValue;
            if (i14 >= dArr2.length) {
                break;
            }
            if (Double.isNaN(dArr2[i14]) && (cycle == null || cycle[i14] == 0.0d)) {
                f11 = f14;
            } else {
                double d11 = cycle != null ? cycle[i14] : 0.0d;
                if (!Double.isNaN(this.mTempValue[i14])) {
                    d11 = this.mTempValue[i14] + d11;
                }
                f11 = f14;
                float f19 = (float) d11;
                float f21 = (float) this.mTempDelta[i14];
                if (i14 == 1) {
                    f14 = f11;
                    f15 = f21;
                    fSin = f19;
                } else if (i14 == 2) {
                    f14 = f11;
                    f16 = f21;
                    fCos = f19;
                } else if (i14 == 3) {
                    f14 = f11;
                    f17 = f21;
                    f12 = f19;
                } else if (i14 == 4) {
                    f14 = f11;
                    f18 = f21;
                    f13 = f19;
                } else if (i14 == 5) {
                    f14 = f19;
                }
                i14++;
            }
            f14 = f11;
            i14++;
        }
        float f22 = f14;
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motionController.getCenter(position, fArr, fArr2);
            float f23 = fArr[0];
            float f24 = fArr[1];
            float f25 = fArr2[0];
            float f26 = fArr2[1];
            double d12 = f23;
            double d13 = fSin;
            double d14 = fCos;
            fSin = (float) ((d12 + (Math.sin(d14) * d13)) - (f12 / 2.0f));
            fCos = (float) ((f24 - (Math.cos(d14) * d13)) - (f13 / 2.0f));
            double d15 = f25;
            double d16 = f15;
            double dSin = d15 + (Math.sin(d14) * d16);
            double dCos = Math.cos(d14) * d13;
            double d17 = f16;
            float f27 = (float) (dSin + (dCos * d17));
            float fCos2 = (float) ((f26 - (d16 * Math.cos(d14))) + (Math.sin(d14) * d13 * d17));
            if (slope.length >= 2) {
                slope[0] = f27;
                slope[1] = fCos2;
            }
            if (!Float.isNaN(f22)) {
                view.setRotation((float) (f22 + Math.toDegrees(Math.atan2(fCos2, f27))));
            }
        } else if (!Float.isNaN(f22)) {
            view.setRotation((float) (0.0f + f22 + Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))));
        }
        if (view instanceof FloatLayout) {
            ((FloatLayout) view).layout(fSin, fCos, f12 + fSin, f13 + fCos);
            return;
        }
        float f28 = fSin + 0.5f;
        int i15 = (int) f28;
        float f29 = fCos + 0.5f;
        int i16 = (int) f29;
        int i17 = (int) (f28 + f12);
        int i18 = (int) (f29 + f13);
        int i19 = i17 - i15;
        int i21 = i18 - i16;
        if (i19 != view.getMeasuredWidth() || i21 != view.getMeasuredHeight() || mForceMeasure) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i19, 1073741824), View.MeasureSpec.makeMeasureSpec(i21, 1073741824));
        }
        view.layout(i15, i16, i17, i18);
    }

    public void setupRelative(MotionController mc2, MotionPaths relative) {
        double d11 = ((this.f1500x + (this.width / 2.0f)) - relative.f1500x) - (relative.width / 2.0f);
        double d12 = ((this.f1501y + (this.height / 2.0f)) - relative.f1501y) - (relative.height / 2.0f);
        this.mRelativeToController = mc2;
        this.f1500x = (float) Math.hypot(d12, d11);
        if (Float.isNaN(this.mRelativeAngle)) {
            this.f1501y = (float) (Math.atan2(d12, d11) + 1.5707963267948966d);
        } else {
            this.f1501y = (float) Math.toRadians(this.mRelativeAngle);
        }
    }

    private boolean diff(float a11, float b11) {
        if (!Float.isNaN(a11) && !Float.isNaN(b11)) {
            if (Math.abs(a11 - b11) <= 1.0E-6f) {
                return false;
            }
            return true;
        }
        if (Float.isNaN(a11) == Float.isNaN(b11)) {
            return false;
        }
        return true;
    }

    public MotionPaths(int parentWidth, int parentHeight, KeyPosition c11, MotionPaths startTimePoint, MotionPaths endTimePoint) {
        int i11 = Key.UNSET;
        this.mPathMotionArc = i11;
        this.mAnimateRelativeTo = i11;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.attributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        if (startTimePoint.mAnimateRelativeTo != Key.UNSET) {
            initPolar(parentWidth, parentHeight, c11, startTimePoint, endTimePoint);
            return;
        }
        int i12 = c11.mPositionType;
        if (i12 == 1) {
            initPath(c11, startTimePoint, endTimePoint);
        } else if (i12 != 2) {
            initCartesian(c11, startTimePoint, endTimePoint);
        } else {
            initScreen(parentWidth, parentHeight, c11, startTimePoint, endTimePoint);
        }
    }

    public void getCenter(double p11, int[] toUse, double[] data, float[] point, double[] vdata, float[] velocity) {
        float f11;
        float fSin = this.f1500x;
        float fCos = this.f1501y;
        float f12 = this.width;
        float f13 = this.height;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        for (int i11 = 0; i11 < toUse.length; i11++) {
            float f18 = (float) data[i11];
            float f19 = (float) vdata[i11];
            int i12 = toUse[i11];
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
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motionController.getCenter(p11, fArr, fArr2);
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr2[0];
            float f25 = fArr2[1];
            f11 = 2.0f;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((f22 + (Math.sin(d12) * d11)) - (f12 / 2.0f));
            fCos = (float) ((f23 - (Math.cos(d12) * d11)) - (f13 / 2.0f));
            double d13 = f14;
            double dSin = f24 + (Math.sin(d12) * d13);
            double d14 = f16;
            float fCos3 = (float) (dSin + (Math.cos(d12) * d14));
            fCos2 = (float) ((f25 - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f21 = fCos3;
        } else {
            f11 = 2.0f;
        }
        point[0] = fSin + (f12 / f11) + 0.0f;
        point[1] = fCos + (f13 / f11) + 0.0f;
        velocity[0] = f21;
        velocity[1] = fCos2;
    }
}
