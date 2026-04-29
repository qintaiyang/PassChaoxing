package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.LinearLayout;
import androidx.annotation.GravityInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0269R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    private static final int INDEX_BOTTOM = 2;
    private static final int INDEX_CENTER_VERTICAL = 0;
    private static final int INDEX_FILL = 3;
    private static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_GRAVITY_COUNT = 4;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface DividerMode {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(29)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<LinearLayoutCompat> {
        private int mBaselineAlignedChildIndexId;
        private int mBaselineAlignedId;
        private int mDividerId;
        private int mDividerPaddingId;
        private int mGravityId;
        private int mMeasureWithLargestChildId;
        private int mOrientationId;
        private boolean mPropertiesMapped = false;
        private int mShowDividersId;
        private int mWeightSumId;

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(@NonNull PropertyMapper propertyMapper) {
            this.mBaselineAlignedId = propertyMapper.mapBoolean("baselineAligned", R.attr.baselineAligned);
            this.mBaselineAlignedChildIndexId = propertyMapper.mapInt("baselineAlignedChildIndex", R.attr.baselineAlignedChildIndex);
            this.mGravityId = propertyMapper.mapGravity("gravity", R.attr.gravity);
            this.mOrientationId = propertyMapper.mapIntEnum("orientation", R.attr.orientation, new IntFunction<String>() { // from class: androidx.appcompat.widget.LinearLayoutCompat.InspectionCompanion.1
                @Override // java.util.function.IntFunction
                public String apply(int i11) {
                    return i11 != 0 ? i11 != 1 ? String.valueOf(i11) : "vertical" : "horizontal";
                }
            });
            this.mWeightSumId = propertyMapper.mapFloat("weightSum", R.attr.weightSum);
            this.mDividerId = propertyMapper.mapObject("divider", C0269R.attr.divider);
            this.mDividerPaddingId = propertyMapper.mapInt("dividerPadding", C0269R.attr.dividerPadding);
            this.mMeasureWithLargestChildId = propertyMapper.mapBoolean("measureWithLargestChild", C0269R.attr.measureWithLargestChild);
            this.mShowDividersId = propertyMapper.mapIntFlag("showDividers", C0269R.attr.showDividers, new IntFunction<Set<String>>() { // from class: androidx.appcompat.widget.LinearLayoutCompat.InspectionCompanion.2
                @Override // java.util.function.IntFunction
                public Set<String> apply(int i11) {
                    HashSet hashSet = new HashSet();
                    if (i11 == 0) {
                        hashSet.add("none");
                    }
                    if (i11 == 1) {
                        hashSet.add("beginning");
                    }
                    if (i11 == 2) {
                        hashSet.add("middle");
                    }
                    if (i11 == 4) {
                        hashSet.add("end");
                    }
                    return hashSet;
                }
            });
            this.mPropertiesMapped = true;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void readProperties(@NonNull LinearLayoutCompat linearLayoutCompat, @NonNull PropertyReader propertyReader) {
            if (!this.mPropertiesMapped) {
                throw C0387e.m997a();
            }
            propertyReader.readBoolean(this.mBaselineAlignedId, linearLayoutCompat.isBaselineAligned());
            propertyReader.readInt(this.mBaselineAlignedChildIndexId, linearLayoutCompat.getBaselineAlignedChildIndex());
            propertyReader.readGravity(this.mGravityId, linearLayoutCompat.getGravity());
            propertyReader.readIntEnum(this.mOrientationId, linearLayoutCompat.getOrientation());
            propertyReader.readFloat(this.mWeightSumId, linearLayoutCompat.getWeightSum());
            propertyReader.readObject(this.mDividerId, linearLayoutCompat.getDividerDrawable());
            propertyReader.readInt(this.mDividerPaddingId, linearLayoutCompat.getDividerPadding());
            propertyReader.readBoolean(this.mMeasureWithLargestChildId, linearLayoutCompat.isMeasureWithLargestChildEnabled());
            propertyReader.readIntFlag(this.mShowDividersId, linearLayoutCompat.getShowDividers());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i11, int i12) {
            super(i11, i12);
        }

        public LayoutParams(int i11, int i12, float f11) {
            super(i11, i12, f11);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface OrientationMode {
    }

    public LinearLayoutCompat(@NonNull Context context) {
        this(context, null);
    }

    private void setChildFrame(View view, int i11, int i12, int i13, int i14) {
        view.layout(i11, i12, i13 + i11, i14 + i12);
    }

    public int getChildrenSkipCount(View view, int i11) {
        return 0;
    }

    public int getLocationOffset(View view) {
        return 0;
    }

    public int getNextLocationOffset(View view) {
        return 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean hasDividerBeforeChildAt(int i11) {
        if (i11 == 0) {
            return (this.mShowDividers & 1) != 0;
        }
        if (i11 == getChildCount()) {
            return (this.mShowDividers & 4) != 0;
        }
        if ((this.mShowDividers & 2) != 0) {
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                if (getChildAt(i12).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    public void measureChildBeforeLayout(View view, int i11, int i12, int i13, int i14, int i15) {
        measureChildWithMargins(view, i12, i13, i14, i15);
    }

    public int measureNullChild(int i11) {
        return 0;
    }

    public void setWeightSum(float f11) {
        this.mWeightSum = Math.max(0.0f, f11);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void drawHorizontalDivider(Canvas canvas, int i11) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i11, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + i11);
        this.mDivider.draw(canvas);
    }

    public void drawVerticalDivider(Canvas canvas, int i11) {
        this.mDivider.setBounds(i11, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i11, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        int i11 = this.mOrientation;
        if (i11 == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i11 == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i11;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i12 = this.mBaselineAlignedChildIndex;
        if (childCount <= i12) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i12);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.mBaselineAlignedChildIndex == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.mBaselineChildTop;
        if (this.mOrientation == 1 && (i11 = this.mGravity & 112) != 48) {
            if (i11 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
            } else if (i11 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    @GravityInt
    public int getGravity() {
        return this.mGravity;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutHorizontal(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int childrenSkipCount;
        int i18;
        int i19;
        int i21;
        int i22;
        int measuredHeight;
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        int paddingTop = getPaddingTop();
        int i23 = i14 - i12;
        int paddingBottom = i23 - getPaddingBottom();
        int paddingBottom2 = (i23 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i24 = this.mGravity;
        int i25 = i24 & 112;
        boolean z11 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        int absoluteGravity = GravityCompat.getAbsoluteGravity(8388615 & i24, getLayoutDirection());
        int paddingLeft = absoluteGravity != 1 ? absoluteGravity != 5 ? getPaddingLeft() : ((getPaddingLeft() + i13) - i11) - this.mTotalLength : getPaddingLeft() + (((i13 - i11) - this.mTotalLength) / 2);
        if (zIsLayoutRtl) {
            i15 = virtualChildCount - 1;
            i16 = -1;
        } else {
            i15 = 0;
            i16 = 1;
        }
        int i26 = 0;
        while (i26 < virtualChildCount) {
            int i27 = i15 + (i16 * i26);
            int i28 = i26;
            View virtualChildAt = getVirtualChildAt(i27);
            if (virtualChildAt == null) {
                paddingLeft += measureNullChild(i27);
                childrenSkipCount = i28;
                i17 = paddingTop;
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight2 = virtualChildAt.getMeasuredHeight();
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                int i29 = paddingLeft;
                if (z11) {
                    i18 = measuredHeight2;
                    int baseline = ((LinearLayout.LayoutParams) layoutParams).height != -1 ? virtualChildAt.getBaseline() : -1;
                    i19 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i19 < 0) {
                        i19 = i25;
                    }
                    i21 = i19 & 112;
                    i17 = paddingTop;
                    if (i21 == 16) {
                        if (i21 == 48) {
                            i22 = i17 + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                            if (baseline != -1) {
                                i22 += iArr[1] - baseline;
                            }
                        } else if (i21 != 80) {
                            i22 = i17;
                        } else {
                            i22 = (paddingBottom - i18) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[2] - (virtualChildAt.getMeasuredHeight() - baseline);
                            }
                        }
                        int i31 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (hasDividerBeforeChildAt(i27) ? i29 + this.mDividerWidth : i29);
                        setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i31, i22, measuredWidth, i18);
                        int nextLocationOffset = i31 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                        childrenSkipCount = getChildrenSkipCount(virtualChildAt, i27) + i28;
                        paddingLeft = nextLocationOffset;
                    } else {
                        i22 = i17 + ((paddingBottom2 - i18) / 2) + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    i22 -= measuredHeight;
                    int i312 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (hasDividerBeforeChildAt(i27) ? i29 + this.mDividerWidth : i29);
                    setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i312, i22, measuredWidth, i18);
                    int nextLocationOffset2 = i312 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                    childrenSkipCount = getChildrenSkipCount(virtualChildAt, i27) + i28;
                    paddingLeft = nextLocationOffset2;
                } else {
                    i18 = measuredHeight2;
                }
                i19 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                if (i19 < 0) {
                }
                i21 = i19 & 112;
                i17 = paddingTop;
                if (i21 == 16) {
                }
                i22 -= measuredHeight;
                int i3122 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (hasDividerBeforeChildAt(i27) ? i29 + this.mDividerWidth : i29);
                setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i3122, i22, measuredWidth, i18);
                int nextLocationOffset22 = i3122 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                childrenSkipCount = getChildrenSkipCount(virtualChildAt, i27) + i28;
                paddingLeft = nextLocationOffset22;
            } else {
                i17 = paddingTop;
                childrenSkipCount = i28;
            }
            i26 = childrenSkipCount + 1;
            paddingTop = i17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0460  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureHorizontal(int i11, int i12) {
        int i13;
        int i14;
        float f11;
        int i15;
        int i16;
        int i17;
        int i18;
        int iMax;
        int i19;
        int i21;
        int baseline;
        int i22;
        int i23;
        float f12;
        int i24;
        int i25;
        boolean z11;
        int i26;
        int i27;
        int i28;
        int[] iArr;
        int[] iArr2;
        int i29;
        int i31;
        boolean z12;
        View view;
        boolean z13;
        boolean z14;
        int baseline2;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        if (this.mMaxAscent == null || this.mMaxDescent == null) {
            this.mMaxAscent = new int[4];
            this.mMaxDescent = new int[4];
        }
        int[] iArr3 = this.mMaxAscent;
        int[] iArr4 = this.mMaxDescent;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z15 = this.mBaselineAligned;
        boolean z16 = this.mUseLargestChild;
        int i32 = 1073741824;
        boolean z17 = mode == 1073741824;
        boolean z18 = z16;
        int childrenSkipCount = 0;
        float f13 = 0.0f;
        int i33 = 0;
        int iMax2 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        boolean z19 = false;
        int iCombineMeasuredStates = 0;
        boolean z21 = true;
        boolean z22 = false;
        while (true) {
            i13 = i33;
            if (childrenSkipCount >= virtualChildCount) {
                break;
            }
            boolean z23 = z15;
            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount);
            } else if (virtualChildAt.getVisibility() == 8) {
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
            } else {
                if (hasDividerBeforeChildAt(childrenSkipCount)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                float f14 = ((LinearLayout.LayoutParams) layoutParams).weight;
                float f15 = f13 + f14;
                if (mode == i32 && ((LinearLayout.LayoutParams) layoutParams).width == 0 && f14 > 0.0f) {
                    if (z17) {
                        this.mTotalLength += ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    } else {
                        int i34 = this.mTotalLength;
                        this.mTotalLength = Math.max(i34, ((LinearLayout.LayoutParams) layoutParams).leftMargin + i34 + ((LinearLayout.LayoutParams) layoutParams).rightMargin);
                    }
                    if (z23) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        virtualChildAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        i27 = virtualChildCount;
                        i28 = mode;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        i29 = i13;
                        i31 = 1073741824;
                    } else {
                        i27 = virtualChildCount;
                        i28 = mode;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        i29 = i13;
                        i31 = 1073741824;
                        z19 = true;
                    }
                    z12 = z18;
                    view = virtualChildAt;
                } else {
                    if (((LinearLayout.LayoutParams) layoutParams).width != 0 || f14 <= 0.0f) {
                        i25 = Integer.MIN_VALUE;
                    } else {
                        ((LinearLayout.LayoutParams) layoutParams).width = -2;
                        i25 = 0;
                    }
                    if (f15 == 0.0f) {
                        z11 = z18;
                        i26 = this.mTotalLength;
                    } else {
                        z11 = z18;
                        i26 = 0;
                    }
                    i27 = virtualChildCount;
                    i28 = mode;
                    iArr = iArr3;
                    iArr2 = iArr4;
                    i29 = i13;
                    i31 = 1073741824;
                    int i35 = i25;
                    z12 = z11;
                    measureChildBeforeLayout(virtualChildAt, childrenSkipCount, i11, i26, i12, 0);
                    view = virtualChildAt;
                    if (i35 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) layoutParams).width = i35;
                    }
                    int measuredWidth = view.getMeasuredWidth();
                    if (z17) {
                        this.mTotalLength += ((LinearLayout.LayoutParams) layoutParams).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).rightMargin + getNextLocationOffset(view);
                    } else {
                        int i36 = this.mTotalLength;
                        this.mTotalLength = Math.max(i36, i36 + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin + getNextLocationOffset(view));
                    }
                    if (z12) {
                        iMax4 = Math.max(measuredWidth, iMax4);
                    }
                }
                if (mode2 == i31 || ((LinearLayout.LayoutParams) layoutParams).height != -1) {
                    z13 = false;
                } else {
                    z13 = true;
                    z22 = true;
                }
                int i37 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int measuredHeight = view.getMeasuredHeight() + i37;
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                if (!z23 || (baseline2 = view.getBaseline()) == -1) {
                    z14 = z13;
                } else {
                    int i38 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i38 < 0) {
                        i38 = this.mGravity;
                    }
                    int i39 = (((i38 & 112) >> 4) & (-2)) >> 1;
                    z14 = z13;
                    iArr[i39] = Math.max(iArr[i39], baseline2);
                    iArr2[i39] = Math.max(iArr2[i39], measuredHeight - baseline2);
                }
                int iMax5 = Math.max(i29, measuredHeight);
                z21 = z21 && ((LinearLayout.LayoutParams) layoutParams).height == -1;
                if (((LinearLayout.LayoutParams) layoutParams).weight > 0.0f) {
                    if (!z14) {
                        i37 = measuredHeight;
                    }
                    iMax3 = Math.max(iMax3, i37);
                } else {
                    if (!z14) {
                        i37 = measuredHeight;
                    }
                    iMax2 = Math.max(iMax2, i37);
                }
                childrenSkipCount += getChildrenSkipCount(view, childrenSkipCount);
                i33 = iMax5;
                f13 = f15;
                childrenSkipCount++;
                z18 = z12;
                iArr4 = iArr2;
                z15 = z23;
                mode = i28;
                iArr3 = iArr;
                virtualChildCount = i27;
                i32 = 1073741824;
            }
            i27 = virtualChildCount;
            i28 = mode;
            iArr = iArr3;
            iArr2 = iArr4;
            i33 = i13;
            z12 = z18;
            childrenSkipCount++;
            z18 = z12;
            iArr4 = iArr2;
            z15 = z23;
            mode = i28;
            iArr3 = iArr;
            virtualChildCount = i27;
            i32 = 1073741824;
        }
        boolean z24 = z15;
        int i41 = virtualChildCount;
        int i42 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int i43 = iCombineMeasuredStates;
        boolean z25 = z18;
        if (this.mTotalLength > 0) {
            i14 = i41;
            if (hasDividerBeforeChildAt(i14)) {
                this.mTotalLength += this.mDividerWidth;
            }
        } else {
            i14 = i41;
        }
        int i44 = iArr5[1];
        int iMax6 = (i44 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i13 : Math.max(i13, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i44, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        if (z25) {
            i15 = i42;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                this.mTotalLength = 0;
                int childrenSkipCount2 = 0;
                while (childrenSkipCount2 < i14) {
                    View virtualChildAt2 = getVirtualChildAt(childrenSkipCount2);
                    if (virtualChildAt2 == null) {
                        this.mTotalLength += measureNullChild(childrenSkipCount2);
                    } else if (virtualChildAt2.getVisibility() == 8) {
                        childrenSkipCount2 += getChildrenSkipCount(virtualChildAt2, childrenSkipCount2);
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                        if (z17) {
                            f12 = f13;
                            this.mTotalLength += ((LinearLayout.LayoutParams) layoutParams2).leftMargin + iMax4 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + getNextLocationOffset(virtualChildAt2);
                            i24 = iMax6;
                            childrenSkipCount2++;
                            f13 = f12;
                            iMax6 = i24;
                        } else {
                            f12 = f13;
                            int i45 = this.mTotalLength;
                            i24 = iMax6;
                            this.mTotalLength = Math.max(i45, i45 + iMax4 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + getNextLocationOffset(virtualChildAt2));
                            childrenSkipCount2++;
                            f13 = f12;
                            iMax6 = i24;
                        }
                    }
                    f12 = f13;
                    i24 = iMax6;
                    childrenSkipCount2++;
                    f13 = f12;
                    iMax6 = i24;
                }
            }
            f11 = f13;
        } else {
            f11 = f13;
            i15 = i42;
        }
        int iMax7 = iMax6;
        int paddingLeft = this.mTotalLength + getPaddingLeft() + getPaddingRight();
        this.mTotalLength = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i11, 0);
        int i46 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
        if (z19 || (i46 != 0 && f11 > 0.0f)) {
            float f16 = this.mWeightSum;
            if (f16 > 0.0f) {
                f11 = f16;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.mTotalLength = 0;
            int iCombineMeasuredStates2 = i43;
            int iMax8 = -1;
            int i47 = 0;
            while (i47 < i14) {
                View virtualChildAt3 = getVirtualChildAt(i47);
                if (virtualChildAt3 == null || virtualChildAt3.getVisibility() == 8) {
                    i19 = iResolveSizeAndState;
                } else {
                    LayoutParams layoutParams3 = (LayoutParams) virtualChildAt3.getLayoutParams();
                    float f17 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    if (f17 > 0.0f) {
                        int i48 = (int) ((i46 * f17) / f11);
                        f11 -= f17;
                        i46 -= i48;
                        i19 = iResolveSizeAndState;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin, ((LinearLayout.LayoutParams) layoutParams3).height);
                        if (((LinearLayout.LayoutParams) layoutParams3).width == 0) {
                            i23 = 1073741824;
                            if (i15 == 1073741824) {
                                if (i48 <= 0) {
                                    i48 = 0;
                                }
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i48, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & (-16777216));
                        } else {
                            i23 = 1073741824;
                        }
                        int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i48;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i23), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & (-16777216));
                    } else {
                        i19 = iResolveSizeAndState;
                    }
                    if (z17) {
                        this.mTotalLength += virtualChildAt3.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + getNextLocationOffset(virtualChildAt3);
                    } else {
                        int i49 = this.mTotalLength;
                        this.mTotalLength = Math.max(i49, virtualChildAt3.getMeasuredWidth() + i49 + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + getNextLocationOffset(virtualChildAt3));
                    }
                    boolean z26 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                    int i51 = ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin;
                    int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i51;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z26) {
                        i51 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax2, i51);
                    if (z21) {
                        i21 = -1;
                        boolean z27 = ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                        if (z24 && (baseline = virtualChildAt3.getBaseline()) != i21) {
                            i22 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                            if (i22 < 0) {
                                i22 = this.mGravity;
                            }
                            int i52 = (((i22 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i52] = Math.max(iArr5[i52], baseline);
                            iArr6[i52] = Math.max(iArr6[i52], measuredHeight2 - baseline);
                        }
                        iMax2 = iMax9;
                        z21 = z27;
                    } else {
                        i21 = -1;
                    }
                    if (z24) {
                        i22 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                        if (i22 < 0) {
                        }
                        int i522 = (((i22 & 112) >> 4) & (-2)) >> 1;
                        iArr5[i522] = Math.max(iArr5[i522], baseline);
                        iArr6[i522] = Math.max(iArr6[i522], measuredHeight2 - baseline);
                    }
                    iMax2 = iMax9;
                    z21 = z27;
                }
                i47++;
                iResolveSizeAndState = i19;
            }
            i16 = iResolveSizeAndState;
            i17 = -16777216;
            this.mTotalLength += getPaddingLeft() + getPaddingRight();
            int i53 = iArr5[1];
            iMax7 = (i53 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i53, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
            i18 = iCombineMeasuredStates2;
            iMax = iMax2;
        } else {
            iMax = Math.max(iMax2, iMax3);
            if (z25 && i15 != 1073741824) {
                for (int i54 = 0; i54 < i14; i54++) {
                    View virtualChildAt4 = getVirtualChildAt(i54);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt4.getLayoutParams())).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i16 = iResolveSizeAndState;
            i18 = i43;
            i17 = -16777216;
        }
        if (z21 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(i16 | (i18 & i17), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i12, i18 << 16));
        if (z22) {
            forceUniformHeight(i14, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureVertical(int i11, int i12) {
        int i13;
        int iMax;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        View view;
        boolean z11;
        int iMax2;
        boolean z12;
        int iMax3;
        int i26;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int i27 = this.mBaselineAlignedChildIndex;
        boolean z13 = this.mUseLargestChild;
        float f11 = 0.0f;
        int childrenSkipCount = 0;
        int i28 = 0;
        int iMax4 = 0;
        int i29 = 0;
        int i31 = 0;
        int iMax5 = 0;
        boolean z14 = false;
        boolean z15 = true;
        boolean z16 = false;
        while (true) {
            int i32 = 8;
            if (childrenSkipCount >= virtualChildCount) {
                float f12 = f11;
                int i33 = i28;
                int i34 = virtualChildCount;
                int i35 = mode2;
                boolean z17 = z13;
                int i36 = iMax4;
                int iMax6 = i29;
                int iCombineMeasuredStates = i31;
                if (this.mTotalLength > 0) {
                    i13 = i34;
                    if (hasDividerBeforeChildAt(i13)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                } else {
                    i13 = i34;
                }
                int i37 = i35;
                if (z17 && (i37 == Integer.MIN_VALUE || i37 == 0)) {
                    this.mTotalLength = 0;
                    int childrenSkipCount2 = 0;
                    while (childrenSkipCount2 < i13) {
                        View virtualChildAt = getVirtualChildAt(childrenSkipCount2);
                        if (virtualChildAt == null) {
                            this.mTotalLength += measureNullChild(childrenSkipCount2);
                        } else if (virtualChildAt.getVisibility() == i32) {
                            childrenSkipCount2 += getChildrenSkipCount(virtualChildAt, childrenSkipCount2);
                        } else {
                            LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                            int i38 = this.mTotalLength;
                            this.mTotalLength = Math.max(i38, i38 + i36 + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + getNextLocationOffset(virtualChildAt));
                        }
                        childrenSkipCount2++;
                        i32 = 8;
                    }
                }
                int paddingTop = this.mTotalLength + getPaddingTop() + getPaddingBottom();
                this.mTotalLength = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i12, 0);
                int i39 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
                if (z14 || (i39 != 0 && f12 > 0.0f)) {
                    float f13 = this.mWeightSum;
                    if (f13 <= 0.0f) {
                        f13 = f12;
                    }
                    this.mTotalLength = 0;
                    float f14 = f13;
                    int i41 = i39;
                    int i42 = 0;
                    while (i42 < i13) {
                        View virtualChildAt2 = getVirtualChildAt(i42);
                        if (virtualChildAt2.getVisibility() == 8) {
                            i14 = i37;
                            i15 = i42;
                        } else {
                            LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                            float f15 = ((LinearLayout.LayoutParams) layoutParams2).weight;
                            if (f15 > 0.0f) {
                                i15 = i42;
                                int i43 = (int) ((i41 * f15) / f14);
                                f14 -= f15;
                                i41 -= i43;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin, ((LinearLayout.LayoutParams) layoutParams2).width);
                                if (((LinearLayout.LayoutParams) layoutParams2).height == 0) {
                                    i17 = 1073741824;
                                    if (i37 == 1073741824) {
                                        i14 = i37;
                                        virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i43 > 0 ? i43 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                                } else {
                                    i17 = 1073741824;
                                }
                                i14 = i37;
                                int measuredHeight = virtualChildAt2.getMeasuredHeight() + i43;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i17));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                            } else {
                                i14 = i37;
                                i15 = i42;
                            }
                            int i44 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                            int measuredWidth = virtualChildAt2.getMeasuredWidth() + i44;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i16 = -1;
                                if (((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                                    measuredWidth = i44;
                                }
                            } else {
                                i16 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z18 = z15 && ((LinearLayout.LayoutParams) layoutParams2).width == i16;
                            int i45 = this.mTotalLength;
                            this.mTotalLength = Math.max(i45, i45 + virtualChildAt2.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams2).topMargin + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin + getNextLocationOffset(virtualChildAt2));
                            iMax5 = iMax7;
                            z15 = z18;
                        }
                        i42 = i15 + 1;
                        i37 = i14;
                    }
                    this.mTotalLength += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i33);
                    if (z17 && i37 != 1073741824) {
                        for (int i46 = 0; i46 < i13; i46++) {
                            View virtualChildAt3 = getVirtualChildAt(i46);
                            if (virtualChildAt3 != null && virtualChildAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt3.getLayoutParams())).weight > 0.0f) {
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i36, 1073741824));
                            }
                        }
                    }
                }
                if (!z15 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i11, iCombineMeasuredStates), iResolveSizeAndState);
                if (z16) {
                    forceUniformWidth(i13, i12);
                    return;
                }
                return;
            }
            float f16 = f11;
            View virtualChildAt4 = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt4 == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount);
            } else if (virtualChildAt4.getVisibility() == 8) {
                childrenSkipCount += getChildrenSkipCount(virtualChildAt4, childrenSkipCount);
            } else {
                if (hasDividerBeforeChildAt(childrenSkipCount)) {
                    this.mTotalLength += this.mDividerHeight;
                }
                LayoutParams layoutParams3 = (LayoutParams) virtualChildAt4.getLayoutParams();
                float f17 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                float f18 = f16 + f17;
                if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == 0 && f17 > 0.0f) {
                    int i47 = this.mTotalLength;
                    this.mTotalLength = Math.max(i47, ((LinearLayout.LayoutParams) layoutParams3).topMargin + i47 + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                    iMax2 = i28;
                    i22 = virtualChildCount;
                    i23 = mode2;
                    view = virtualChildAt4;
                    z14 = true;
                    i25 = i29;
                    i24 = i31;
                    z11 = z13;
                } else {
                    if (((LinearLayout.LayoutParams) layoutParams3).height != 0 || f17 <= 0.0f) {
                        i18 = Integer.MIN_VALUE;
                    } else {
                        ((LinearLayout.LayoutParams) layoutParams3).height = -2;
                        i18 = 0;
                    }
                    if (f18 == 0.0f) {
                        int i48 = i31;
                        i21 = this.mTotalLength;
                        i19 = i48;
                    } else {
                        i19 = i31;
                        i21 = 0;
                    }
                    int i49 = iMax4;
                    i22 = virtualChildCount;
                    i23 = mode2;
                    i24 = i19;
                    i25 = i29;
                    view = virtualChildAt4;
                    z11 = z13;
                    iMax2 = i28;
                    measureChildBeforeLayout(view, childrenSkipCount, i11, 0, i12, i21);
                    if (i18 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) layoutParams3).height = i18;
                    }
                    int measuredHeight2 = view.getMeasuredHeight();
                    int i51 = this.mTotalLength;
                    this.mTotalLength = Math.max(i51, i51 + measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin + getNextLocationOffset(view));
                    iMax4 = z11 ? Math.max(measuredHeight2, i49) : i49;
                }
                if (i27 >= 0 && i27 == childrenSkipCount + 1) {
                    this.mBaselineChildTop = this.mTotalLength;
                }
                if (childrenSkipCount < i27 && ((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                    throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                }
                if (mode == 1073741824 || ((LinearLayout.LayoutParams) layoutParams3).width != -1) {
                    z12 = false;
                } else {
                    z12 = true;
                    z16 = true;
                }
                int i52 = ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin;
                int measuredWidth2 = view.getMeasuredWidth() + i52;
                iMax3 = Math.max(i25, measuredWidth2);
                int i53 = iMax4;
                int iCombineMeasuredStates2 = View.combineMeasuredStates(i24, view.getMeasuredState());
                if (z15) {
                    i26 = iCombineMeasuredStates2;
                    z15 = ((LinearLayout.LayoutParams) layoutParams3).width == -1;
                    if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                        if (!z12) {
                            i52 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i52);
                    } else {
                        if (!z12) {
                            i52 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i52);
                    }
                    childrenSkipCount += getChildrenSkipCount(view, childrenSkipCount);
                    f11 = f18;
                    iMax4 = i53;
                    i31 = i26;
                    childrenSkipCount++;
                    i29 = iMax3;
                    i28 = iMax2;
                    z13 = z11;
                    mode2 = i23;
                    virtualChildCount = i22;
                } else {
                    i26 = iCombineMeasuredStates2;
                }
                if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                }
                childrenSkipCount += getChildrenSkipCount(view, childrenSkipCount);
                f11 = f18;
                iMax4 = i53;
                i31 = i26;
                childrenSkipCount++;
                i29 = iMax3;
                i28 = iMax2;
                z13 = z11;
                mode2 = i23;
                virtualChildCount = i22;
            }
            iMax2 = i28;
            i22 = virtualChildCount;
            i23 = mode2;
            z11 = z13;
            f11 = f16;
            iMax3 = i29;
            childrenSkipCount++;
            i29 = iMax3;
            i28 = iMax2;
            z13 = z11;
            mode2 = i23;
            virtualChildCount = i22;
        }
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.mDivider == null) {
            return;
        }
        if (this.mOrientation == 1) {
            drawDividersVertical(canvas);
        } else {
            drawDividersHorizontal(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        if (this.mOrientation == 1) {
            layoutVertical(i11, i12, i13, i14);
        } else {
            layoutHorizontal(i11, i12, i13, i14);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.mOrientation == 1) {
            measureVertical(i11, i12);
        } else {
            measureHorizontal(i11, i12);
        }
    }

    public void setBaselineAligned(boolean z11) {
        this.mBaselineAligned = z11;
    }

    public void setBaselineAlignedChildIndex(int i11) {
        if (i11 >= 0 && i11 < getChildCount()) {
            this.mBaselineAlignedChildIndex = i11;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.mDivider) {
            return;
        }
        this.mDivider = drawable;
        if (drawable != null) {
            this.mDividerWidth = drawable.getIntrinsicWidth();
            this.mDividerHeight = drawable.getIntrinsicHeight();
        } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i11) {
        this.mDividerPadding = i11;
    }

    public void setGravity(@GravityInt int i11) {
        if (this.mGravity != i11) {
            if ((8388615 & i11) == 0) {
                i11 |= GravityCompat.START;
            }
            if ((i11 & 112) == 0) {
                i11 |= 48;
            }
            this.mGravity = i11;
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z11) {
        this.mUseLargestChild = z11;
    }

    public void setOrientation(int i11) {
        if (this.mOrientation != i11) {
            this.mOrientation = i11;
            requestLayout();
        }
    }

    public void setShowDividers(int i11) {
        if (i11 != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i11;
    }

    public void setVerticalGravity(int i11) {
        int i12 = i11 & 112;
        int i13 = this.mGravity;
        if ((i13 & 112) != i12) {
            this.mGravity = i12 | (i13 & (-113));
            requestLayout();
        }
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0269R.styleable.LinearLayoutCompat, i11, 0);
        ViewCompat.saveAttributeDataForStyleable(this, context, C0269R.styleable.LinearLayoutCompat, attributeSet, tintTypedArrayObtainStyledAttributes.getWrappedTypeArray(), i11, 0);
        int i12 = tintTypedArrayObtainStyledAttributes.getInt(C0269R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (i12 >= 0) {
            setOrientation(i12);
        }
        int i13 = tintTypedArrayObtainStyledAttributes.getInt(C0269R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (i13 >= 0) {
            setGravity(i13);
        }
        boolean z11 = tintTypedArrayObtainStyledAttributes.getBoolean(C0269R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!z11) {
            setBaselineAligned(z11);
        }
        this.mWeightSum = tintTypedArrayObtainStyledAttributes.getFloat(C0269R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.mBaselineAlignedChildIndex = tintTypedArrayObtainStyledAttributes.getInt(C0269R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.mUseLargestChild = tintTypedArrayObtainStyledAttributes.getBoolean(C0269R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(C0269R.styleable.LinearLayoutCompat_divider));
        this.mShowDividers = tintTypedArrayObtainStyledAttributes.getInt(C0269R.styleable.LinearLayoutCompat_showDividers, 0);
        this.mDividerPadding = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.LinearLayoutCompat_dividerPadding, 0);
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void forceUniformHeight(int i11, int i12) {
        int i13;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i14 = 0;
        while (i14 < i11) {
            View virtualChildAt = getVirtualChildAt(i14);
            if (virtualChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i15 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = virtualChildAt.getMeasuredWidth();
                    i13 = i12;
                    measureChildWithMargins(virtualChildAt, i13, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i15;
                } else {
                    i13 = i12;
                }
            }
            i14++;
            i12 = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void forceUniformWidth(int i11, int i12) {
        int i13;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i14 = 0;
        while (i14 < i11) {
            View virtualChildAt = getVirtualChildAt(i14);
            if (virtualChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i15 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = virtualChildAt.getMeasuredHeight();
                    i13 = i12;
                    measureChildWithMargins(virtualChildAt, iMakeMeasureSpec, 0, i13, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i15;
                } else {
                    i13 = i12;
                }
            }
            i14++;
            i12 = i13;
        }
    }

    public void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int i11;
        int left2;
        int virtualChildCount = getVirtualChildCount();
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        for (int i12 = 0; i12 < virtualChildCount; i12++) {
            View virtualChildAt = getVirtualChildAt(i12);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i12)) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (zIsLayoutRtl) {
                    left2 = virtualChildAt.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                } else {
                    left2 = (virtualChildAt.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.mDividerWidth;
                }
                drawVerticalDivider(canvas, left2);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 == null) {
                if (zIsLayoutRtl) {
                    right = getPaddingLeft();
                } else {
                    left = getWidth() - getPaddingRight();
                    i11 = this.mDividerWidth;
                    right = left - i11;
                }
            } else {
                LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                if (zIsLayoutRtl) {
                    left = virtualChildAt2.getLeft() - ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    i11 = this.mDividerWidth;
                    right = left - i11;
                } else {
                    right = virtualChildAt2.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                }
            }
            drawVerticalDivider(canvas, right);
        }
    }

    public void drawDividersVertical(Canvas canvas) {
        int bottom;
        int virtualChildCount = getVirtualChildCount();
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View virtualChildAt = getVirtualChildAt(i11);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i11)) {
                drawHorizontalDivider(canvas, (virtualChildAt.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt.getLayoutParams())).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 == null) {
                bottom = (getHeight() - getPaddingBottom()) - this.mDividerHeight;
            } else {
                bottom = virtualChildAt2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) virtualChildAt2.getLayoutParams())).bottomMargin;
            }
            drawHorizontalDivider(canvas, bottom);
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public View getVirtualChildAt(int i11) {
        return getChildAt(i11);
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutVertical(int i11, int i12, int i13, int i14) {
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int paddingLeft = getPaddingLeft();
        int i18 = i13 - i11;
        int paddingRight = i18 - getPaddingRight();
        int paddingRight2 = (i18 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i19 = this.mGravity;
        int i21 = i19 & 112;
        int i22 = i19 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i21 != 16) {
            if (i21 != 80) {
                paddingTop = getPaddingTop();
            } else {
                paddingTop = ((getPaddingTop() + i14) - i12) - this.mTotalLength;
            }
        } else {
            paddingTop = getPaddingTop() + (((i14 - i12) - this.mTotalLength) / 2);
        }
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                paddingTop += measureNullChild(childrenSkipCount);
            } else {
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight = virtualChildAt.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                    int i23 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i23 < 0) {
                        i23 = i22;
                    }
                    int absoluteGravity = GravityCompat.getAbsoluteGravity(i23, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i17 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft;
                            int i24 = i17;
                            if (hasDividerBeforeChildAt(childrenSkipCount)) {
                                paddingTop += this.mDividerHeight;
                            }
                            int i25 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                            setChildFrame(virtualChildAt, i24, i25 + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                            paddingTop = i25 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + getNextLocationOffset(virtualChildAt);
                            childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                        } else {
                            i15 = paddingRight - measuredWidth;
                            i16 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        }
                    } else {
                        i15 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        i16 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    }
                    i17 = i15 - i16;
                    int i242 = i17;
                    if (hasDividerBeforeChildAt(childrenSkipCount)) {
                    }
                    int i252 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    setChildFrame(virtualChildAt, i242, i252 + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                    paddingTop = i252 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + getNextLocationOffset(virtualChildAt);
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                }
                childrenSkipCount++;
            }
            childrenSkipCount++;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    public void setHorizontalGravity(int i11) {
        int i12 = i11 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        int i13 = this.mGravity;
        if ((8388615 & i13) != i12) {
            this.mGravity = i12 | ((-8388616) & i13);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }
}
