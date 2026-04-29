package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.C1057R;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class KeyPosition extends KeyPositionBase {
    public static final String DRAWPATH = "drawPath";
    static final int KEY_TYPE = 2;
    static final String NAME = "KeyPosition";
    public static final String PERCENT_HEIGHT = "percentHeight";
    public static final String PERCENT_WIDTH = "percentWidth";
    public static final String PERCENT_X = "percentX";
    public static final String PERCENT_Y = "percentY";
    public static final String SIZE_PERCENT = "sizePercent";
    private static final String TAG = "KeyPosition";
    public static final String TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    String mTransitionEasing = null;
    int mPathMotionArc = Key.UNSET;
    int mDrawPath = 0;
    float mPercentWidth = Float.NaN;
    float mPercentHeight = Float.NaN;
    float mPercentX = Float.NaN;
    float mPercentY = Float.NaN;
    float mAltPercentX = Float.NaN;
    float mAltPercentY = Float.NaN;
    int mPositionType = 0;
    private float mCalculatedPositionX = Float.NaN;
    private float mCalculatedPositionY = Float.NaN;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Loader {
        private static final int CURVE_FIT = 4;
        private static final int DRAW_PATH = 5;
        private static final int FRAME_POSITION = 2;
        private static final int PATH_MOTION_ARC = 10;
        private static final int PERCENT_HEIGHT = 12;
        private static final int PERCENT_WIDTH = 11;
        private static final int PERCENT_X = 6;
        private static final int PERCENT_Y = 7;
        private static final int SIZE_PERCENT = 8;
        private static final int TARGET_ID = 1;
        private static final int TRANSITION_EASING = 3;
        private static final int TYPE = 9;
        private static SparseIntArray mAttrMap;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            mAttrMap = sparseIntArray;
            sparseIntArray.append(C1057R.styleable.KeyPosition_motionTarget, 1);
            mAttrMap.append(C1057R.styleable.KeyPosition_framePosition, 2);
            mAttrMap.append(C1057R.styleable.KeyPosition_transitionEasing, 3);
            mAttrMap.append(C1057R.styleable.KeyPosition_curveFit, 4);
            mAttrMap.append(C1057R.styleable.KeyPosition_drawPath, 5);
            mAttrMap.append(C1057R.styleable.KeyPosition_percentX, 6);
            mAttrMap.append(C1057R.styleable.KeyPosition_percentY, 7);
            mAttrMap.append(C1057R.styleable.KeyPosition_keyPositionType, 9);
            mAttrMap.append(C1057R.styleable.KeyPosition_sizePercent, 8);
            mAttrMap.append(C1057R.styleable.KeyPosition_percentWidth, 11);
            mAttrMap.append(C1057R.styleable.KeyPosition_percentHeight, 12);
            mAttrMap.append(C1057R.styleable.KeyPosition_pathMotionArc, 10);
        }

        private Loader() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void read(KeyPosition c11, TypedArray a11) {
            int indexCount = a11.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = a11.getIndex(i11);
                switch (mAttrMap.get(index)) {
                    case 1:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = a11.getResourceId(index, c11.mTargetId);
                            c11.mTargetId = resourceId;
                            if (resourceId == -1) {
                                c11.mTargetString = a11.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (a11.peekValue(index).type == 3) {
                            c11.mTargetString = a11.getString(index);
                            break;
                        } else {
                            c11.mTargetId = a11.getResourceId(index, c11.mTargetId);
                            break;
                        }
                    case 2:
                        c11.mFramePosition = a11.getInt(index, c11.mFramePosition);
                        break;
                    case 3:
                        if (a11.peekValue(index).type == 3) {
                            c11.mTransitionEasing = a11.getString(index);
                            break;
                        } else {
                            c11.mTransitionEasing = Easing.NAMED_EASING[a11.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        c11.mCurveFit = a11.getInteger(index, c11.mCurveFit);
                        break;
                    case 5:
                        c11.mDrawPath = a11.getInt(index, c11.mDrawPath);
                        break;
                    case 6:
                        c11.mPercentX = a11.getFloat(index, c11.mPercentX);
                        break;
                    case 7:
                        c11.mPercentY = a11.getFloat(index, c11.mPercentY);
                        break;
                    case 8:
                        float f11 = a11.getFloat(index, c11.mPercentHeight);
                        c11.mPercentWidth = f11;
                        c11.mPercentHeight = f11;
                        break;
                    case 9:
                        c11.mPositionType = a11.getInt(index, c11.mPositionType);
                        break;
                    case 10:
                        c11.mPathMotionArc = a11.getInt(index, c11.mPathMotionArc);
                        break;
                    case 11:
                        c11.mPercentWidth = a11.getFloat(index, c11.mPercentWidth);
                        break;
                    case 12:
                        c11.mPercentHeight = a11.getFloat(index, c11.mPercentHeight);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + mAttrMap.get(index));
                        break;
                }
            }
            if (c11.mFramePosition == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    private void calcCartesianPosition(float start_x, float start_y, float end_x, float end_y) {
        float f11 = end_x - start_x;
        float f12 = end_y - start_y;
        float f13 = Float.isNaN(this.mPercentX) ? 0.0f : this.mPercentX;
        float f14 = Float.isNaN(this.mAltPercentY) ? 0.0f : this.mAltPercentY;
        float f15 = Float.isNaN(this.mPercentY) ? 0.0f : this.mPercentY;
        this.mCalculatedPositionX = (int) (start_x + (f13 * f11) + ((Float.isNaN(this.mAltPercentX) ? 0.0f : this.mAltPercentX) * f12));
        this.mCalculatedPositionY = (int) (start_y + (f11 * f14) + (f12 * f15));
    }

    private void calcPathPosition(float start_x, float start_y, float end_x, float end_y) {
        float f11 = end_x - start_x;
        float f12 = end_y - start_y;
        float f13 = this.mPercentX;
        float f14 = this.mPercentY;
        this.mCalculatedPositionX = start_x + (f11 * f13) + ((-f12) * f14);
        this.mCalculatedPositionY = start_y + (f12 * f13) + (f11 * f14);
    }

    private void calcScreenPosition(int layoutWidth, int layoutHeight) {
        float f11 = this.mPercentX;
        float f12 = 0;
        this.mCalculatedPositionX = (layoutWidth * f11) + f12;
        this.mCalculatedPositionY = (layoutHeight * f11) + f12;
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public void calcPosition(int layoutWidth, int layoutHeight, float start_x, float start_y, float end_x, float end_y) {
        int i11 = this.mPositionType;
        if (i11 == 1) {
            calcPathPosition(start_x, start_y, end_x, end_y);
        } else if (i11 != 2) {
            calcCartesianPosition(start_x, start_y, end_x, end_y);
        } else {
            calcScreenPosition(layoutWidth, layoutHeight);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: clone */
    public Key mo170232clone() {
        return new KeyPosition().copy(this);
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public float getPositionX() {
        return this.mCalculatedPositionX;
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public float getPositionY() {
        return this.mCalculatedPositionY;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void load(Context context, AttributeSet attrs) {
        Loader.read(this, context.obtainStyledAttributes(attrs, C1057R.styleable.KeyPosition));
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public void positionAttributes(View view, RectF start, RectF end, float x11, float y11, String[] attribute, float[] value) {
        int i11 = this.mPositionType;
        if (i11 == 1) {
            positionPathAttributes(start, end, x11, y11, attribute, value);
        } else if (i11 != 2) {
            positionCartAttributes(start, end, x11, y11, attribute, value);
        } else {
            positionScreenAttributes(view, start, end, x11, y11, attribute, value);
        }
    }

    public void setType(int type) {
        this.mPositionType = type;
    }

    public KeyPosition() {
        this.mType = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public Key copy(Key src) {
        super.copy(src);
        KeyPosition keyPosition = (KeyPosition) src;
        this.mTransitionEasing = keyPosition.mTransitionEasing;
        this.mPathMotionArc = keyPosition.mPathMotionArc;
        this.mDrawPath = keyPosition.mDrawPath;
        this.mPercentWidth = keyPosition.mPercentWidth;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = keyPosition.mPercentX;
        this.mPercentY = keyPosition.mPercentY;
        this.mAltPercentX = keyPosition.mAltPercentX;
        this.mAltPercentY = keyPosition.mAltPercentY;
        this.mCalculatedPositionX = keyPosition.mCalculatedPositionX;
        this.mCalculatedPositionY = keyPosition.mCalculatedPositionY;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public boolean intersects(int layoutWidth, int layoutHeight, RectF start, RectF end, float x11, float y11) {
        calcPosition(layoutWidth, layoutHeight, start.centerX(), start.centerY(), end.centerX(), end.centerY());
        if (Math.abs(x11 - this.mCalculatedPositionX) < 20.0f && Math.abs(y11 - this.mCalculatedPositionY) < 20.0f) {
            return true;
        }
        return false;
    }

    public void positionCartAttributes(RectF start, RectF end, float x11, float y11, String[] attribute, float[] value) {
        float fCenterX = start.centerX();
        float fCenterY = start.centerY();
        float fCenterX2 = end.centerX() - fCenterX;
        float fCenterY2 = end.centerY() - fCenterY;
        String str = attribute[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                value[0] = (x11 - fCenterX) / fCenterX2;
                value[1] = (y11 - fCenterY) / fCenterY2;
                return;
            } else {
                value[1] = (x11 - fCenterX) / fCenterX2;
                value[0] = (y11 - fCenterY) / fCenterY2;
                return;
            }
        }
        attribute[0] = "percentX";
        value[0] = (x11 - fCenterX) / fCenterX2;
        attribute[1] = "percentY";
        value[1] = (y11 - fCenterY) / fCenterY2;
    }

    public void positionPathAttributes(RectF start, RectF end, float x11, float y11, String[] attribute, float[] value) {
        float fCenterX = start.centerX();
        float fCenterY = start.centerY();
        float fCenterX2 = end.centerX() - fCenterX;
        float fCenterY2 = end.centerY() - fCenterY;
        float fHypot = (float) Math.hypot(fCenterX2, fCenterY2);
        if (fHypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            value[0] = 0.0f;
            value[1] = 0.0f;
            return;
        }
        float f11 = fCenterX2 / fHypot;
        float f12 = fCenterY2 / fHypot;
        float f13 = y11 - fCenterY;
        float f14 = x11 - fCenterX;
        float f15 = ((f11 * f13) - (f14 * f12)) / fHypot;
        float f16 = ((f11 * f14) + (f12 * f13)) / fHypot;
        String str = attribute[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                value[0] = f16;
                value[1] = f15;
                return;
            }
            return;
        }
        attribute[0] = "percentX";
        attribute[1] = "percentY";
        value[0] = f16;
        value[1] = f15;
    }

    public void positionScreenAttributes(View view, RectF start, RectF end, float x11, float y11, String[] attribute, float[] value) {
        start.centerX();
        start.centerY();
        end.centerX();
        end.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        String str = attribute[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                value[0] = x11 / width;
                value[1] = y11 / height;
                return;
            } else {
                value[1] = x11 / width;
                value[0] = y11 / height;
                return;
            }
        }
        attribute[0] = "percentX";
        value[0] = x11 / width;
        attribute[1] = "percentY";
        value[1] = y11 / height;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void setValue(String tag, Object value) {
        tag.getClass();
        switch (tag) {
            case "transitionEasing":
                this.mTransitionEasing = value.toString();
                break;
            case "percentWidth":
                this.mPercentWidth = toFloat(value);
                break;
            case "percentHeight":
                this.mPercentHeight = toFloat(value);
                break;
            case "drawPath":
                this.mDrawPath = toInt(value);
                break;
            case "sizePercent":
                float f11 = toFloat(value);
                this.mPercentWidth = f11;
                this.mPercentHeight = f11;
                break;
            case "percentX":
                this.mPercentX = toFloat(value);
                break;
            case "percentY":
                this.mPercentY = toFloat(value);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void addValues(HashMap<String, ViewSpline> splines) {
    }
}
