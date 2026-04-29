package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.C1003a;
import androidx.constraintlayout.core.motion.utils.C1007e;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class MotionWidget implements TypedValues {
    public static final int FILL_PARENT = -1;
    public static final int GONE_UNSET = Integer.MIN_VALUE;
    private static final int INTERNAL_MATCH_CONSTRAINT = -3;
    private static final int INTERNAL_MATCH_PARENT = -1;
    private static final int INTERNAL_WRAP_CONTENT = -2;
    private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
    public static final int INVISIBLE = 0;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int MATCH_PARENT = -1;
    public static final int PARENT_ID = 0;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int UNSET = -1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 4;
    public static final int WRAP_CONTENT = -2;
    private float mProgress;
    float mTransitionPathRotate;
    Motion motion;
    PropertySet propertySet;
    WidgetFrame widgetFrame;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Motion {
        private static final int INTERPOLATOR_REFERENCE_ID = -2;
        private static final int INTERPOLATOR_UNDEFINED = -3;
        private static final int SPLINE_STRING = -1;
        public int mAnimateRelativeTo = -1;
        public int mAnimateCircleAngleTo = 0;
        public String mTransitionEasing = null;
        public int mPathMotionArc = -1;
        public int mDrawPath = 0;
        public float mMotionStagger = Float.NaN;
        public int mPolarRelativeTo = -1;
        public float mPathRotate = Float.NaN;
        public float mQuantizeMotionPhase = Float.NaN;
        public int mQuantizeMotionSteps = -1;
        public String mQuantizeInterpolatorString = null;
        public int mQuantizeInterpolatorType = -3;
        public int mQuantizeInterpolatorID = -1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PropertySet {
        public int visibility = 4;
        public int mVisibilityMode = 0;
        public float alpha = 1.0f;
        public float mProgress = Float.NaN;
    }

    public MotionWidget() {
        this.widgetFrame = new WidgetFrame();
        this.motion = new Motion();
        this.propertySet = new PropertySet();
    }

    public MotionWidget findViewById(int i11) {
        return null;
    }

    public MotionWidget getParent() {
        return null;
    }

    public void setCustomAttribute(String str, int i11, float f11) {
        this.widgetFrame.setCustomAttribute(str, i11, f11);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i11, boolean z11) {
        return false;
    }

    public boolean setValueMotion(int i11, int i12) {
        switch (i11) {
            case 605:
                this.motion.mAnimateRelativeTo = i12;
                return true;
            case 606:
                this.motion.mAnimateCircleAngleTo = i12;
                return true;
            case 607:
                this.motion.mPathMotionArc = i12;
                return true;
            case 608:
                this.motion.mDrawPath = i12;
                return true;
            case 609:
                this.motion.mPolarRelativeTo = i12;
                return true;
            case 610:
                this.motion.mQuantizeMotionSteps = i12;
                return true;
            case 611:
                this.motion.mQuantizeInterpolatorType = i12;
                return true;
            case 612:
                this.motion.mQuantizeInterpolatorID = i12;
                return true;
            default:
                return false;
        }
    }

    public float getAlpha() {
        return this.propertySet.alpha;
    }

    public int getBottom() {
        return this.widgetFrame.bottom;
    }

    public CustomVariable getCustomAttribute(String str) {
        return this.widgetFrame.getCustomAttribute(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.widgetFrame.getCustomAttributeNames();
    }

    public int getHeight() {
        WidgetFrame widgetFrame = this.widgetFrame;
        return widgetFrame.bottom - widgetFrame.f152644top;
    }

    public int getLeft() {
        return this.widgetFrame.left;
    }

    public String getName() {
        return this.widgetFrame.getId();
    }

    public float getPivotX() {
        return this.widgetFrame.pivotX;
    }

    public float getPivotY() {
        return this.widgetFrame.pivotY;
    }

    public int getRight() {
        return this.widgetFrame.right;
    }

    public float getRotationX() {
        return this.widgetFrame.rotationX;
    }

    public float getRotationY() {
        return this.widgetFrame.rotationY;
    }

    public float getRotationZ() {
        return this.widgetFrame.rotationZ;
    }

    public float getScaleX() {
        return this.widgetFrame.scaleX;
    }

    public float getScaleY() {
        return this.widgetFrame.scaleY;
    }

    public int getTop() {
        return this.widgetFrame.f152644top;
    }

    public float getTranslationX() {
        return this.widgetFrame.translationX;
    }

    public float getTranslationY() {
        return this.widgetFrame.translationY;
    }

    public float getTranslationZ() {
        return this.widgetFrame.translationZ;
    }

    public int getVisibility() {
        return this.propertySet.visibility;
    }

    public WidgetFrame getWidgetFrame() {
        return this.widgetFrame;
    }

    public int getWidth() {
        WidgetFrame widgetFrame = this.widgetFrame;
        return widgetFrame.right - widgetFrame.left;
    }

    public int getX() {
        return this.widgetFrame.left;
    }

    public int getY() {
        return this.widgetFrame.f152644top;
    }

    public void setBounds(int i11, int i12, int i13, int i14) {
        if (this.widgetFrame == null) {
            this.widgetFrame = new WidgetFrame((ConstraintWidget) null);
        }
        WidgetFrame widgetFrame = this.widgetFrame;
        widgetFrame.f152644top = i12;
        widgetFrame.left = i11;
        widgetFrame.right = i13;
        widgetFrame.bottom = i14;
    }

    public void setCustomAttribute(String str, int i11, int i12) {
        this.widgetFrame.setCustomAttribute(str, i11, i12);
    }

    public void setInterpolatedValue(CustomAttribute customAttribute, float[] fArr) {
        this.widgetFrame.setCustomAttribute(customAttribute.mName, 901, fArr[0]);
    }

    public void setPivotX(float f11) {
        this.widgetFrame.pivotX = f11;
    }

    public void setPivotY(float f11) {
        this.widgetFrame.pivotY = f11;
    }

    public void setRotationX(float f11) {
        this.widgetFrame.rotationX = f11;
    }

    public void setRotationY(float f11) {
        this.widgetFrame.rotationY = f11;
    }

    public void setRotationZ(float f11) {
        this.widgetFrame.rotationZ = f11;
    }

    public void setScaleX(float f11) {
        this.widgetFrame.scaleX = f11;
    }

    public void setScaleY(float f11) {
        this.widgetFrame.scaleY = f11;
    }

    public void setTranslationX(float f11) {
        this.widgetFrame.translationX = f11;
    }

    public void setTranslationY(float f11) {
        this.widgetFrame.translationY = f11;
    }

    public void setTranslationZ(float f11) {
        this.widgetFrame.translationZ = f11;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i11, int i12) {
        return setValueAttributes(i11, i12);
    }

    public void setVisibility(int i11) {
        this.propertySet.visibility = i11;
    }

    public String toString() {
        return this.widgetFrame.left + ", " + this.widgetFrame.f152644top + ", " + this.widgetFrame.right + ", " + this.widgetFrame.bottom;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String str) {
        int iM1538a = C1003a.m1538a(str);
        if (iM1538a != -1) {
            return iM1538a;
        }
        return C1007e.m1545a(str);
    }

    public float getValueAttributes(int i11) {
        switch (i11) {
            case 303:
                return this.widgetFrame.alpha;
            case 304:
                return this.widgetFrame.translationX;
            case 305:
                return this.widgetFrame.translationY;
            case 306:
                return this.widgetFrame.translationZ;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.widgetFrame.rotationX;
            case 309:
                return this.widgetFrame.rotationY;
            case 310:
                return this.widgetFrame.rotationZ;
            case 311:
                return this.widgetFrame.scaleX;
            case 312:
                return this.widgetFrame.scaleY;
            case 313:
                return this.widgetFrame.pivotX;
            case 314:
                return this.widgetFrame.pivotY;
            case 315:
                return this.mProgress;
            case TypedValues.AttributesType.TYPE_PATH_ROTATE /* 316 */:
                return this.mTransitionPathRotate;
        }
    }

    public void layout(int i11, int i12, int i13, int i14) {
        setBounds(i11, i12, i13, i14);
    }

    public void setCustomAttribute(String str, int i11, boolean z11) {
        this.widgetFrame.setCustomAttribute(str, i11, z11);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i11, float f11) {
        if (setValueAttributes(i11, f11)) {
            return true;
        }
        return setValueMotion(i11, f11);
    }

    public boolean setValueAttributes(int i11, float f11) {
        switch (i11) {
            case 303:
                this.widgetFrame.alpha = f11;
                return true;
            case 304:
                this.widgetFrame.translationX = f11;
                return true;
            case 305:
                this.widgetFrame.translationY = f11;
                return true;
            case 306:
                this.widgetFrame.translationZ = f11;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.widgetFrame.rotationX = f11;
                return true;
            case 309:
                this.widgetFrame.rotationY = f11;
                return true;
            case 310:
                this.widgetFrame.rotationZ = f11;
                return true;
            case 311:
                this.widgetFrame.scaleX = f11;
                return true;
            case 312:
                this.widgetFrame.scaleY = f11;
                return true;
            case 313:
                this.widgetFrame.pivotX = f11;
                return true;
            case 314:
                this.widgetFrame.pivotY = f11;
                return true;
            case 315:
                this.mProgress = f11;
                return true;
            case TypedValues.AttributesType.TYPE_PATH_ROTATE /* 316 */:
                this.mTransitionPathRotate = f11;
                return true;
        }
    }

    public void setCustomAttribute(String str, int i11, String str2) {
        this.widgetFrame.setCustomAttribute(str, i11, str2);
    }

    public MotionWidget(WidgetFrame widgetFrame) {
        this.widgetFrame = new WidgetFrame();
        this.motion = new Motion();
        this.propertySet = new PropertySet();
        this.widgetFrame = widgetFrame;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i11, String str) {
        return setValueMotion(i11, str);
    }

    public boolean setValueMotion(int i11, String str) {
        if (i11 == 603) {
            this.motion.mTransitionEasing = str;
            return true;
        }
        if (i11 != 604) {
            return false;
        }
        this.motion.mQuantizeInterpolatorString = str;
        return true;
    }

    public boolean setValueMotion(int i11, float f11) {
        switch (i11) {
            case 600:
                this.motion.mMotionStagger = f11;
                return true;
            case 601:
                this.motion.mPathRotate = f11;
                return true;
            case 602:
                this.motion.mQuantizeMotionPhase = f11;
                return true;
            default:
                return false;
        }
    }
}
