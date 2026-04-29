package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.fanya.common.model.StudyStatistics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    private static final boolean AUTOTAG_CENTER = false;
    public static final int BOTH = 2;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS = 0.5f;
    static final int DIMENSION_HORIZONTAL = 0;
    static final int DIMENSION_VERTICAL = 1;
    protected static final int DIRECT = 2;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    protected static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    private static final int WRAP = -2;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    private boolean OPTIMIZE_WRAP;
    private boolean OPTIMIZE_WRAP_ON_RESOLVED;
    public WidgetFrame frame;
    private boolean hasBaseline;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public HorizontalWidgetRun horizontalRun;
    private boolean horizontalSolvingPass;
    private boolean inPlaceholder;
    public boolean[] isTerminalWidget;
    protected ArrayList<ConstraintAnchor> mAnchors;
    private boolean mAnimated;
    public ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    public ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    private float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    int mHeight;
    private int mHeightOverride;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    boolean mHorizontalWrapVisited;
    private boolean mInVirtualLayout;
    public boolean mIsHeightWrapContent;
    private boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    private int mLastHorizontalMeasureSpec;
    private int mLastVerticalMeasureSpec;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    private boolean mMeasureRequested;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    public int[] mResolvedMatchConstraintDefault;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    private int mWidthOverride;
    private int mWrapBehaviorInParent;

    /* renamed from: mX */
    protected int f1483mX;

    /* renamed from: mY */
    protected int f1484mY;
    public boolean measured;
    private boolean resolvedHorizontal;
    private boolean resolvedVertical;
    public WidgetRun[] run;
    public String stringId;
    public ChainRun verticalChainRun;
    public int verticalGroup;
    public VerticalWidgetRun verticalRun;
    private boolean verticalSolvingPass;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.f1483mX = 0;
        this.f1484mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f11 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f11;
        this.mVerticalBiasPercent = f11;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0492 A[PHI: r7
  0x0492: PHI (r7v13 int) = (r7v12 int), (r7v17 int), (r7v17 int), (r7v17 int) binds: [B:301:0x0482, B:303:0x0488, B:304:0x048a, B:306:0x048e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0509 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:382:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void applyConstraints(LinearSystem linearSystem, boolean z11, boolean z12, boolean z13, boolean z14, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z15, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i11, int i12, int i13, int i14, float f11, boolean z16, boolean z17, boolean z18, boolean z19, boolean z21, int i15, int i16, int i17, int i18, float f12, boolean z22) {
        int i19;
        boolean z23;
        int i21;
        int iMin;
        int i22;
        SolverVariable solverVariable3;
        int i23;
        SolverVariable solverVariable4;
        int i24;
        boolean z24;
        boolean z25;
        int i25;
        SolverVariable solverVariableCreateObjectVariable;
        SolverVariable solverVariableCreateObjectVariable2;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        int i26;
        int i27;
        boolean z26;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        SolverVariable solverVariable10;
        int i28;
        int i29;
        int i31;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z31;
        SolverVariable solverVariable11;
        SolverVariable solverVariable12;
        SolverVariable solverVariable13;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        int i32;
        boolean z32;
        int iMin2;
        int i33;
        boolean z33;
        ConstraintWidget constraintWidget4;
        int i34;
        boolean z34;
        int i35;
        int i36;
        int i37;
        boolean z35;
        boolean z36;
        ConstraintWidget constraintWidget5;
        int i38;
        ConstraintWidget constraintWidget6;
        LinearSystem linearSystem2 = linearSystem;
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem2.createObjectVariable(constraintAnchor);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem2.createObjectVariable(constraintAnchor2);
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem2.createObjectVariable(constraintAnchor.getTarget());
        SolverVariable solverVariableCreateObjectVariable6 = linearSystem2.createObjectVariable(constraintAnchor2.getTarget());
        if (LinearSystem.getMetrics() != null) {
            LinearSystem.getMetrics().nonresolvedWidgets++;
        }
        boolean zIsConnected = constraintAnchor.isConnected();
        boolean zIsConnected2 = constraintAnchor2.isConnected();
        boolean zIsConnected3 = this.mCenter.isConnected();
        int i39 = zIsConnected2 ? (zIsConnected ? 1 : 0) + 1 : zIsConnected ? 1 : 0;
        if (zIsConnected3) {
            i39++;
        }
        int i41 = z16 ? 3 : i15;
        int i42 = C10271.f1486x6d00e4a2[dimensionBehaviour.ordinal()];
        if (i42 != 1 && i42 != 2 && i42 != 3 && i42 == 4) {
            i19 = i41;
            z23 = i19 != 4;
            i21 = this.mWidthOverride;
            if (i21 == -1 && z11) {
                this.mWidthOverride = -1;
                z23 = false;
            } else {
                i21 = i12;
            }
            iMin = this.mHeightOverride;
            if (iMin != -1 || z11) {
                iMin = i21;
            } else {
                this.mHeightOverride = -1;
                z23 = false;
            }
            if (this.mVisibility == 8) {
                iMin = 0;
                z23 = false;
            }
            if (z22) {
                if (!zIsConnected && !zIsConnected2 && !zIsConnected3) {
                    linearSystem2.addEquality(solverVariableCreateObjectVariable3, i11);
                } else if (zIsConnected && !zIsConnected2) {
                    linearSystem2.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                }
            }
            if (z23) {
                if (z15) {
                    linearSystem2.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
                    if (i13 > 0) {
                        linearSystem2.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i13, 8);
                    }
                    if (i14 < Integer.MAX_VALUE) {
                        linearSystem2.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i14, 8);
                    }
                } else {
                    linearSystem2.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i25 = i18;
                solverVariable3 = solverVariableCreateObjectVariable4;
                i23 = i39;
                z24 = z23;
                solverVariable4 = solverVariableCreateObjectVariable6;
                z25 = z14;
            } else {
                if (i39 == 2 || z16 || !(i19 == 1 || i19 == 0)) {
                    int i43 = i17 == -2 ? iMin : i17;
                    int i44 = i18 == -2 ? iMin : i18;
                    if (iMin > 0 && i19 != 1) {
                        iMin = 0;
                    }
                    if (i43 > 0) {
                        linearSystem2.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i43, 8);
                        iMin = Math.max(iMin, i43);
                    }
                    if (i44 > 0) {
                        if (!z12 || i19 != 1) {
                            linearSystem2.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i44, 8);
                        }
                        iMin = Math.min(iMin, i44);
                    }
                    if (i19 == 1) {
                        if (z12) {
                            linearSystem2.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                        } else if (z18) {
                            linearSystem2.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                            linearSystem2.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                        } else {
                            linearSystem2.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                            linearSystem2.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                        }
                        solverVariable3 = solverVariableCreateObjectVariable4;
                        z24 = z23;
                        solverVariable4 = solverVariableCreateObjectVariable6;
                        z25 = z14;
                        i24 = i43;
                        i25 = i44;
                        i23 = i39;
                    } else {
                        if (i19 == 2) {
                            ConstraintAnchor.Type type = constraintAnchor.getType();
                            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
                            if (type == type2 || constraintAnchor.getType() == ConstraintAnchor.Type.BOTTOM) {
                                solverVariableCreateObjectVariable = linearSystem2.createObjectVariable(this.mParent.getAnchor(type2));
                                solverVariableCreateObjectVariable2 = linearSystem2.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                            } else {
                                solverVariableCreateObjectVariable = linearSystem2.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                                solverVariableCreateObjectVariable2 = linearSystem2.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                            }
                            SolverVariable solverVariable14 = solverVariableCreateObjectVariable2;
                            solverVariable3 = solverVariableCreateObjectVariable4;
                            i22 = i44;
                            i23 = i39;
                            solverVariable4 = solverVariableCreateObjectVariable6;
                            linearSystem2.addConstraint(linearSystem2.createRow().createRowDimensionRatio(solverVariable3, solverVariableCreateObjectVariable3, solverVariable14, solverVariableCreateObjectVariable, f12));
                            if (z12) {
                                z23 = false;
                            }
                            i24 = i43;
                            z24 = z23;
                            z25 = z14;
                        } else {
                            i22 = i44;
                            solverVariable3 = solverVariableCreateObjectVariable4;
                            i23 = i39;
                            solverVariable4 = solverVariableCreateObjectVariable6;
                            i24 = i43;
                            z24 = z23;
                            z25 = true;
                        }
                        i25 = i22;
                    }
                    if (!z22) {
                        solverVariable5 = solverVariable;
                        solverVariable6 = solverVariable2;
                        i26 = 8;
                        i27 = 2;
                    } else {
                        if (!z18) {
                            if (!zIsConnected && !zIsConnected2 && !zIsConnected3) {
                                solverVariable12 = solverVariable4;
                                z32 = z12;
                                i38 = 5;
                            } else if (!zIsConnected || zIsConnected2) {
                                if (zIsConnected || !zIsConnected2) {
                                    if (zIsConnected && zIsConnected2) {
                                        ConstraintWidget constraintWidget7 = constraintAnchor.mTarget.mOwner;
                                        ConstraintWidget constraintWidget8 = constraintAnchor2.mTarget.mOwner;
                                        ConstraintWidget parent = getParent();
                                        int i45 = 6;
                                        if (z24) {
                                            if (i19 == 0) {
                                                if (i25 != 0 || i24 != 0) {
                                                    i37 = 5;
                                                    i29 = 5;
                                                    z35 = true;
                                                    z36 = false;
                                                    z28 = true;
                                                } else if (solverVariableCreateObjectVariable5.isFinalValue && solverVariable4.isFinalValue) {
                                                    linearSystem2.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                                                    linearSystem2.addEquality(solverVariable3, solverVariable4, -constraintAnchor2.getMargin(), 8);
                                                    return;
                                                } else {
                                                    i37 = 8;
                                                    i29 = 8;
                                                    z35 = false;
                                                    z36 = true;
                                                    z28 = false;
                                                }
                                                if ((constraintWidget7 instanceof Barrier) || (constraintWidget8 instanceof Barrier)) {
                                                    solverVariable7 = solverVariableCreateObjectVariable3;
                                                    solverVariable8 = solverVariable4;
                                                    solverVariable9 = solverVariableCreateObjectVariable5;
                                                    z29 = z36;
                                                    i28 = 6;
                                                    i29 = 4;
                                                } else {
                                                    solverVariable7 = solverVariableCreateObjectVariable3;
                                                    solverVariable8 = solverVariable4;
                                                    solverVariable9 = solverVariableCreateObjectVariable5;
                                                    z29 = z36;
                                                    i28 = 6;
                                                }
                                                solverVariable10 = solverVariable2;
                                                z27 = z35;
                                                i31 = i37;
                                            } else {
                                                if (i19 == 2) {
                                                    if ((constraintWidget7 instanceof Barrier) || (constraintWidget8 instanceof Barrier)) {
                                                        solverVariable7 = solverVariableCreateObjectVariable3;
                                                        solverVariable8 = solverVariable4;
                                                        solverVariable9 = solverVariableCreateObjectVariable5;
                                                        i28 = 6;
                                                        i29 = 4;
                                                    } else {
                                                        solverVariable7 = solverVariableCreateObjectVariable3;
                                                        solverVariable8 = solverVariable4;
                                                        solverVariable9 = solverVariableCreateObjectVariable5;
                                                        i28 = 6;
                                                        i29 = 5;
                                                    }
                                                    i31 = 5;
                                                } else if (i19 == 1) {
                                                    solverVariable7 = solverVariableCreateObjectVariable3;
                                                    solverVariable8 = solverVariable4;
                                                    solverVariable9 = solverVariableCreateObjectVariable5;
                                                    i28 = 6;
                                                    i29 = 4;
                                                    i31 = 8;
                                                } else if (i19 == 3) {
                                                    if (this.mResolvedDimensionRatioSide == -1) {
                                                        if (z19) {
                                                            linearSystem2 = linearSystem;
                                                            solverVariable7 = solverVariableCreateObjectVariable3;
                                                            solverVariable8 = solverVariable4;
                                                            solverVariable9 = solverVariableCreateObjectVariable5;
                                                            i28 = z12 ? 5 : 4;
                                                        } else {
                                                            linearSystem2 = linearSystem;
                                                            solverVariable7 = solverVariableCreateObjectVariable3;
                                                            solverVariable8 = solverVariable4;
                                                            solverVariable9 = solverVariableCreateObjectVariable5;
                                                            i28 = 8;
                                                        }
                                                        i29 = 5;
                                                        i31 = 8;
                                                    } else {
                                                        if (z16) {
                                                            if (i16 == 2 || i16 == 1) {
                                                                i35 = 5;
                                                                i36 = 4;
                                                            } else {
                                                                i35 = 8;
                                                                i36 = 5;
                                                            }
                                                            i31 = i35;
                                                            i29 = i36;
                                                            solverVariable7 = solverVariableCreateObjectVariable3;
                                                            solverVariable8 = solverVariable4;
                                                            solverVariable9 = solverVariableCreateObjectVariable5;
                                                            i28 = 6;
                                                        } else {
                                                            if (i25 > 0) {
                                                                linearSystem2 = linearSystem;
                                                                solverVariable7 = solverVariableCreateObjectVariable3;
                                                                solverVariable8 = solverVariable4;
                                                                solverVariable9 = solverVariableCreateObjectVariable5;
                                                                i28 = 6;
                                                                i29 = 5;
                                                            } else if (i25 != 0 || i24 != 0) {
                                                                linearSystem2 = linearSystem;
                                                                solverVariable7 = solverVariableCreateObjectVariable3;
                                                                solverVariable8 = solverVariable4;
                                                                solverVariable9 = solverVariableCreateObjectVariable5;
                                                                i28 = 6;
                                                                i29 = 4;
                                                            } else if (z19) {
                                                                i31 = (constraintWidget7 == parent || constraintWidget8 == parent) ? 5 : 4;
                                                                solverVariable7 = solverVariableCreateObjectVariable3;
                                                                solverVariable8 = solverVariable4;
                                                                solverVariable9 = solverVariableCreateObjectVariable5;
                                                                i28 = 6;
                                                                i29 = 4;
                                                            } else {
                                                                linearSystem2 = linearSystem;
                                                                solverVariable7 = solverVariableCreateObjectVariable3;
                                                                solverVariable8 = solverVariable4;
                                                                solverVariable9 = solverVariableCreateObjectVariable5;
                                                                i28 = 6;
                                                                i29 = 8;
                                                            }
                                                            i31 = 5;
                                                        }
                                                        z27 = true;
                                                        z28 = true;
                                                        z29 = true;
                                                        linearSystem2 = linearSystem;
                                                        solverVariable10 = solverVariable2;
                                                    }
                                                    z27 = true;
                                                    z28 = true;
                                                    z29 = true;
                                                    solverVariable10 = solverVariable2;
                                                } else {
                                                    linearSystem2 = linearSystem;
                                                    solverVariable7 = solverVariableCreateObjectVariable3;
                                                    solverVariable8 = solverVariable4;
                                                    solverVariable9 = solverVariableCreateObjectVariable5;
                                                    i28 = 6;
                                                    i29 = 4;
                                                    i31 = 5;
                                                    z27 = false;
                                                    z28 = false;
                                                    z29 = false;
                                                    solverVariable10 = solverVariable2;
                                                }
                                                z27 = true;
                                                z28 = true;
                                                z29 = false;
                                                solverVariable10 = solverVariable2;
                                            }
                                        } else {
                                            if (solverVariableCreateObjectVariable5.isFinalValue && solverVariable4.isFinalValue) {
                                                SolverVariable solverVariable15 = solverVariable4;
                                                linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f11, solverVariable15, solverVariable3, constraintAnchor2.getMargin(), 8);
                                                if (z12 && z25) {
                                                    int margin = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                                    if (solverVariable15 != solverVariable2) {
                                                        linearSystem.addGreaterThan(solverVariable2, solverVariable3, margin, 5);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            linearSystem2 = linearSystem;
                                            solverVariable7 = solverVariableCreateObjectVariable3;
                                            solverVariable8 = solverVariable4;
                                            solverVariable9 = solverVariableCreateObjectVariable5;
                                            solverVariable10 = solverVariable2;
                                            i28 = 6;
                                            i29 = 4;
                                            i31 = 5;
                                            z27 = true;
                                            z28 = true;
                                            z29 = false;
                                        }
                                        if (z28 && solverVariable9 == solverVariable8 && constraintWidget7 != parent) {
                                            z28 = false;
                                            z31 = false;
                                        } else {
                                            z31 = true;
                                        }
                                        if (z27) {
                                            if (z24 || z17 || z19 || solverVariable9 != solverVariable || solverVariable8 != solverVariable10) {
                                                constraintWidget4 = parent;
                                                i34 = i28;
                                                z34 = z12;
                                            } else {
                                                constraintWidget4 = parent;
                                                i34 = 8;
                                                z34 = false;
                                                i31 = 8;
                                                z31 = false;
                                            }
                                            solverVariable13 = solverVariable;
                                            constraintWidget = constraintWidget7;
                                            z12 = z34;
                                            constraintWidget3 = constraintWidget4;
                                            constraintWidget2 = constraintWidget8;
                                            i32 = 8;
                                            SolverVariable solverVariable16 = solverVariable3;
                                            linearSystem2.addCentering(solverVariable7, solverVariable9, constraintAnchor.getMargin(), f11, solverVariable8, solverVariable16, constraintAnchor2.getMargin(), i34);
                                            SolverVariable solverVariable17 = solverVariable8;
                                            solverVariable11 = solverVariable7;
                                            solverVariable12 = solverVariable17;
                                            solverVariable3 = solverVariable16;
                                        } else {
                                            SolverVariable solverVariable18 = solverVariable8;
                                            solverVariable11 = solverVariable7;
                                            solverVariable12 = solverVariable18;
                                            solverVariable13 = solverVariable;
                                            constraintWidget = constraintWidget7;
                                            constraintWidget2 = constraintWidget8;
                                            constraintWidget3 = parent;
                                            i32 = 8;
                                        }
                                        z32 = z12;
                                        if (this.mVisibility == i32 && !constraintAnchor2.hasDependents()) {
                                            return;
                                        }
                                        if (z28) {
                                            int i46 = (!z32 || solverVariable9 == solverVariable12 || z24 || !((constraintWidget instanceof Barrier) || (constraintWidget2 instanceof Barrier))) ? i31 : 6;
                                            linearSystem2.addGreaterThan(solverVariable11, solverVariable9, constraintAnchor.getMargin(), i46);
                                            linearSystem2.addLowerThan(solverVariable3, solverVariable12, -constraintAnchor2.getMargin(), i46);
                                            i31 = i46;
                                        }
                                        if (!z32 || !z21 || (constraintWidget instanceof Barrier) || (constraintWidget2 instanceof Barrier) || constraintWidget2 == constraintWidget3) {
                                            iMin2 = i29;
                                            i33 = i31;
                                            z33 = z31;
                                        } else {
                                            iMin2 = 6;
                                            i33 = 6;
                                            z33 = true;
                                        }
                                        if (z33) {
                                            if (z29 && (!z19 || z13)) {
                                                if (constraintWidget != constraintWidget3 && constraintWidget2 != constraintWidget3) {
                                                    i45 = iMin2;
                                                }
                                                if ((constraintWidget instanceof Guideline) || (constraintWidget2 instanceof Guideline)) {
                                                    i45 = 5;
                                                }
                                                if ((constraintWidget instanceof Barrier) || (constraintWidget2 instanceof Barrier)) {
                                                    i45 = 5;
                                                }
                                                iMin2 = Math.max(z19 ? 5 : i45, iMin2);
                                            }
                                            if (z32) {
                                                iMin2 = Math.min(i33, iMin2);
                                                int i47 = (z16 && !z19 && (constraintWidget == constraintWidget3 || constraintWidget2 == constraintWidget3)) ? 4 : iMin2;
                                                linearSystem2.addEquality(solverVariable11, solverVariable9, constraintAnchor.getMargin(), i47);
                                                linearSystem2.addEquality(solverVariable3, solverVariable12, -constraintAnchor2.getMargin(), i47);
                                            }
                                        }
                                        if (z32) {
                                            int margin2 = solverVariable13 == solverVariable9 ? constraintAnchor.getMargin() : 0;
                                            if (solverVariable9 != solverVariable13) {
                                                linearSystem2.addGreaterThan(solverVariable11, solverVariable13, margin2, 5);
                                            }
                                        }
                                        if (z32 && z24 && i13 == 0 && i24 == 0) {
                                            if (z24 && i19 == 3) {
                                                linearSystem2.addGreaterThan(solverVariable3, solverVariable11, 0, i32);
                                            } else {
                                                linearSystem2.addGreaterThan(solverVariable3, solverVariable11, 0, 5);
                                            }
                                        }
                                    }
                                    i38 = 5;
                                } else {
                                    linearSystem2.addEquality(solverVariable3, solverVariable4, -constraintAnchor2.getMargin(), 8);
                                    if (z12) {
                                        if (this.OPTIMIZE_WRAP && solverVariableCreateObjectVariable3.isFinalValue && (constraintWidget5 = this.mParent) != null) {
                                            ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget5;
                                            if (z11) {
                                                constraintWidgetContainer.addHorizontalWrapMinVariable(constraintAnchor);
                                            } else {
                                                constraintWidgetContainer.addVerticalWrapMinVariable(constraintAnchor);
                                            }
                                        } else {
                                            linearSystem2.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, 0, 5);
                                        }
                                    }
                                }
                                solverVariable12 = solverVariable4;
                                z32 = z12;
                                i38 = 5;
                            } else {
                                z32 = z12;
                                solverVariable12 = solverVariable4;
                                i38 = (z12 && (constraintAnchor.mTarget.mOwner instanceof Barrier)) ? 8 : 5;
                            }
                            if (z32 && z25) {
                                int margin3 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                if (solverVariable12 != solverVariable2) {
                                    if (!this.OPTIMIZE_WRAP || !solverVariable3.isFinalValue || (constraintWidget6 = this.mParent) == null) {
                                        linearSystem2.addGreaterThan(solverVariable2, solverVariable3, margin3, i38);
                                        return;
                                    }
                                    ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget6;
                                    if (z11) {
                                        constraintWidgetContainer2.addHorizontalWrapMaxVariable(constraintAnchor2);
                                        return;
                                    } else {
                                        constraintWidgetContainer2.addVerticalWrapMaxVariable(constraintAnchor2);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        solverVariable5 = solverVariable;
                        solverVariable6 = solverVariable2;
                        i27 = 2;
                        i26 = 8;
                    }
                    if (i23 < i27 && z12 && z25) {
                        linearSystem2.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable5, 0, i26);
                        boolean z37 = z11 || this.mBaseline.mTarget == null;
                        if (z11 || (constraintAnchor3 = this.mBaseline.mTarget) == null) {
                            z26 = z37;
                        } else {
                            ConstraintWidget constraintWidget9 = constraintAnchor3.mOwner;
                            if (constraintWidget9.mDimensionRatio != 0.0f) {
                                DimensionBehaviour[] dimensionBehaviourArr = constraintWidget9.mListDimensionBehaviors;
                                DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                                DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                                z26 = dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[1] == dimensionBehaviour3;
                            }
                        }
                        if (z26) {
                            linearSystem2.addGreaterThan(solverVariable6, solverVariable3, 0, i26);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iMax = Math.max(i17, iMin);
                if (i18 > 0) {
                    iMax = Math.min(i18, iMax);
                }
                linearSystem2.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMax, 8);
                z25 = z14;
                i25 = i18;
                solverVariable3 = solverVariableCreateObjectVariable4;
                i23 = i39;
                solverVariable4 = solverVariableCreateObjectVariable6;
                z24 = false;
            }
            i24 = i17;
            if (!z22) {
            }
            if (i23 < i27) {
                return;
            } else {
                return;
            }
        }
        i19 = i41;
        i21 = this.mWidthOverride;
        if (i21 == -1) {
            i21 = i12;
        }
        iMin = this.mHeightOverride;
        if (iMin != -1) {
            iMin = i21;
        }
        if (this.mVisibility == 8) {
        }
        if (z22) {
        }
        if (z23) {
        }
        i24 = i17;
        if (!z22) {
        }
        if (i23 < i27) {
        }
    }

    private void serializeAttribute(StringBuilder sb2, String str, float f11, float f12) {
        if (f11 == f12) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f11);
        sb2.append(",\n");
    }

    private void serializeDimensionRatio(StringBuilder sb2, String str, float f11, int i11) {
        if (f11 == 0.0f) {
            return;
        }
        sb2.append(str);
        sb2.append(" :  [");
        sb2.append(f11);
        sb2.append(",");
        sb2.append(i11);
        sb2.append("");
        sb2.append("],\n");
    }

    public void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i11) {
        if (constraintAnchor.getOwner() == this) {
            connect(constraintAnchor.getType(), constraintAnchor2.getOwner(), constraintAnchor2.getType(), i11);
        }
    }

    public void ensureMeasureRequested() {
        this.mMeasureRequested = true;
    }

    public void getSceneString(StringBuilder sb2) {
        sb2.append("  " + this.stringId + ":{\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("    actualWidth:");
        sb3.append(this.mWidth);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.mHeight);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f1483mX);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f1484mY);
        sb2.append("\n");
        getSceneString(sb2, StudyStatistics.LEFT, this.mLeft);
        getSceneString(sb2, "top", this.mTop);
        getSceneString(sb2, StudyStatistics.RIGHT, this.mRight);
        getSceneString(sb2, "bottom", this.mBottom);
        getSceneString(sb2, "baseline", this.mBaseline);
        getSceneString(sb2, "centerX", this.mCenterX);
        getSceneString(sb2, "centerY", this.mCenterY);
        getSceneString(sb2, "    width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        getSceneString(sb2, "    height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(sb2, "    dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb2, "    horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb2, "    verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb2, "    horizontalChainStyle", this.mHorizontalChainStyle, 0);
        serializeAttribute(sb2, "    verticalChainStyle", this.mVerticalChainStyle, 0);
        sb2.append("  }");
    }

    public boolean hasDanglingDimension(int i11) {
        if (i11 == 0) {
            return (this.mLeft.mTarget != null ? 1 : 0) + (this.mRight.mTarget != null ? 1 : 0) < 2;
        }
        return ((this.mTop.mTarget != null ? 1 : 0) + (this.mBottom.mTarget != null ? 1 : 0)) + (this.mBaseline.mTarget != null ? 1 : 0) < 2;
    }

    public boolean hasResolvedTargets(int i11, int i12) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i11 == 0) {
            ConstraintAnchor constraintAnchor3 = this.mLeft.mTarget;
            return constraintAnchor3 != null && constraintAnchor3.hasFinalValue() && (constraintAnchor2 = this.mRight.mTarget) != null && constraintAnchor2.hasFinalValue() && (this.mRight.mTarget.getFinalValue() - this.mRight.getMargin()) - (this.mLeft.mTarget.getFinalValue() + this.mLeft.getMargin()) >= i12;
        }
        ConstraintAnchor constraintAnchor4 = this.mTop.mTarget;
        if (constraintAnchor4 != null && constraintAnchor4.hasFinalValue() && (constraintAnchor = this.mBottom.mTarget) != null && constraintAnchor.hasFinalValue() && (this.mBottom.mTarget.getFinalValue() - this.mBottom.getMargin()) - (this.mTop.mTarget.getFinalValue() + this.mTop.getMargin()) >= i12) {
            return true;
        }
        return false;
    }

    public void markHorizontalSolvingPassDone() {
        this.horizontalSolvingPass = true;
    }

    public void markVerticalSolvingPassDone() {
        this.verticalSolvingPass = true;
    }

    public boolean oppositeDimensionDependsOn(int i11) {
        char c11 = i11 == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i11];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c11];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public void resetFinalResolution() {
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        int size = this.mAnchors.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.mAnchors.get(i11).resetFinalResolution();
        }
    }

    public void resetSolvingPassFlag() {
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089 A[PHI: r0
  0x0089: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:39:0x0088, B:36:0x0081, B:24:0x0053, B:26:0x0059, B:28:0x0065, B:30:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0089 -> B:41:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDimensionRatio(String str) throws NumberFormatException {
        float fAbs;
        int i11 = 0;
        if (str == null || str.length() == 0) {
            this.mDimensionRatio = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i12 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            i12 = strSubstring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST) ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            i = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
            String strSubstring2 = str.substring(i);
            fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : 0.0f;
        } else {
            String strSubstring3 = str.substring(i, iIndexOf2);
            String strSubstring4 = str.substring(iIndexOf2 + 1);
            if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                float f11 = Float.parseFloat(strSubstring3);
                float f12 = Float.parseFloat(strSubstring4);
                if (f11 > 0.0f && f12 > 0.0f) {
                    fAbs = i12 == 1 ? Math.abs(f12 / f11) : Math.abs(f11 / f12);
                }
            }
        }
        i11 = (fAbs > i11 ? 1 : (fAbs == i11 ? 0 : -1));
        if (i11 > 0) {
            this.mDimensionRatio = fAbs;
            this.mDimensionRatioSide = i12;
        }
    }

    public void setFrame(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17 = i13 - i11;
        int i18 = i14 - i12;
        this.f1483mX = i11;
        this.f1484mY = i12;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i17 < (i16 = this.mWidth)) {
            i17 = i16;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i18 < (i15 = this.mHeight)) {
            i18 = i15;
        }
        this.mWidth = i17;
        this.mHeight = i18;
        int i19 = this.mMinHeight;
        if (i18 < i19) {
            this.mHeight = i19;
        }
        int i21 = this.mMinWidth;
        if (i17 < i21) {
            this.mWidth = i21;
        }
        int i22 = this.mMatchConstraintMaxWidth;
        if (i22 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mWidth = Math.min(this.mWidth, i22);
        }
        int i23 = this.mMatchConstraintMaxHeight;
        if (i23 > 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mHeight = Math.min(this.mHeight, i23);
        }
        int i24 = this.mWidth;
        if (i17 != i24) {
            this.mWidthOverride = i24;
        }
        int i25 = this.mHeight;
        if (i18 != i25) {
            this.mHeightOverride = i25;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1 */
    public static /* synthetic */ class C10271 {

        /* renamed from: $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type */
        static final /* synthetic */ int[] f1485x6930e354;

        /* renamed from: $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour */
        static final /* synthetic */ int[] f1486x6d00e4a2;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f1486x6d00e4a2 = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1486x6d00e4a2[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1486x6d00e4a2[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1486x6d00e4a2[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f1485x6930e354 = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1485x6930e354[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    private boolean isChainHead(int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i12 = i11 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i12];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return (constraintAnchor4 == null || constraintAnchor4.mTarget == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i12 + 1]).mTarget) == null || constraintAnchor2.mTarget != constraintAnchor) ? false : true;
    }

    private void serializeAnchor(StringBuilder sb2, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb2.append(str);
        sb2.append(" : [ '");
        sb2.append(constraintAnchor.mTarget);
        sb2.append("',");
        sb2.append(constraintAnchor.mMargin);
        sb2.append(",");
        sb2.append(constraintAnchor.mGoneMargin);
        sb2.append(",");
        sb2.append(" ] ,\n");
    }

    private void serializeCircle(StringBuilder sb2, ConstraintAnchor constraintAnchor, float f11) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb2.append("circle : [ '");
        sb2.append(constraintAnchor.mTarget);
        sb2.append("',");
        sb2.append(constraintAnchor.mMargin);
        sb2.append(",");
        sb2.append(f11);
        sb2.append(",");
        sb2.append(" ] ,\n");
    }

    public void addChildrenToSolverByDependency(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet<ConstraintWidget> hashSet, int i11, boolean z11) {
        if (z11) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.checkMatchParent(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            addToSolver(linearSystem, constraintWidgetContainer.optimizeFor(64));
        }
        if (i11 == 0) {
            HashSet<ConstraintAnchor> dependents = this.mLeft.getDependents();
            if (dependents != null) {
                Iterator<ConstraintAnchor> it = dependents.iterator();
                while (it.hasNext()) {
                    it.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i11, true);
                }
            }
            HashSet<ConstraintAnchor> dependents2 = this.mRight.getDependents();
            if (dependents2 != null) {
                Iterator<ConstraintAnchor> it2 = dependents2.iterator();
                while (it2.hasNext()) {
                    it2.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i11, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> dependents3 = this.mTop.getDependents();
        if (dependents3 != null) {
            Iterator<ConstraintAnchor> it3 = dependents3.iterator();
            while (it3.hasNext()) {
                it3.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i11, true);
            }
        }
        HashSet<ConstraintAnchor> dependents4 = this.mBottom.getDependents();
        if (dependents4 != null) {
            Iterator<ConstraintAnchor> it4 = dependents4.iterator();
            while (it4.hasNext()) {
                it4.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i11, true);
            }
        }
        HashSet<ConstraintAnchor> dependents5 = this.mBaseline.getDependents();
        if (dependents5 != null) {
            Iterator<ConstraintAnchor> it5 = dependents5.iterator();
            while (it5.hasNext()) {
                it5.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i11, true);
            }
        }
    }

    public boolean addFirst() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r13 != 3) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x05a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addToSolver(LinearSystem linearSystem, boolean z11) {
        boolean z12;
        boolean z13;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean zIsInHorizontalChain;
        boolean zIsInVerticalChain;
        int i11;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z14;
        int i16;
        boolean z15;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z16;
        boolean z17;
        SolverVariable solverVariable3;
        boolean z18;
        SolverVariable solverVariable4;
        DimensionBehaviour dimensionBehaviour3;
        boolean z19;
        DimensionBehaviour dimensionBehaviour4;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        int i17;
        boolean z21;
        boolean z22;
        boolean z23;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        int i18;
        char c11;
        int i19;
        boolean z24;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariable10;
        SolverVariable solverVariable11;
        LinearSystem linearSystem2;
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int i21;
        int i22;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        LinearSystem linearSystem3 = linearSystem;
        SolverVariable solverVariableCreateObjectVariable = linearSystem3.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable2 = linearSystem3.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem3.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem3.createObjectVariable(this.mBottom);
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem3.createObjectVariable(this.mBaseline);
        ConstraintWidget constraintWidget4 = this.mParent;
        if (constraintWidget4 == null) {
            z12 = false;
            z13 = false;
        } else {
            z13 = constraintWidget4 != null && constraintWidget4.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT;
            z12 = constraintWidget4 != null && constraintWidget4.mListDimensionBehaviors[1] == DimensionBehaviour.WRAP_CONTENT;
            int i23 = this.mWrapBehaviorInParent;
            if (i23 == 1) {
                z12 = false;
            } else if (i23 == 2) {
                z13 = false;
            }
        }
        if (this.mVisibility == 8 && !this.mAnimated && !hasDependencies()) {
            boolean[] zArr = this.mIsInBarrier;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z25 = this.resolvedHorizontal;
        if (z25 || this.resolvedVertical) {
            if (z25) {
                linearSystem3.addEquality(solverVariableCreateObjectVariable, this.f1483mX);
                linearSystem3.addEquality(solverVariableCreateObjectVariable2, this.f1483mX + this.mWidth);
                if (z13 && (constraintWidget2 = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        constraintWidgetContainer.addHorizontalWrapMinVariable(this.mLeft);
                        constraintWidgetContainer.addHorizontalWrapMaxVariable(this.mRight);
                    } else {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget2.mRight), solverVariableCreateObjectVariable2, 0, 5);
                    }
                }
            }
            if (this.resolvedVertical) {
                linearSystem3.addEquality(solverVariableCreateObjectVariable3, this.f1484mY);
                linearSystem3.addEquality(solverVariableCreateObjectVariable4, this.f1484mY + this.mHeight);
                if (this.mBaseline.hasDependents()) {
                    linearSystem3.addEquality(solverVariableCreateObjectVariable5, this.f1484mY + this.mBaselineDistance);
                }
                if (z12 && (constraintWidget = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        constraintWidgetContainer2.addVerticalWrapMinVariable(this.mTop);
                        constraintWidgetContainer2.addVerticalWrapMaxVariable(this.mBottom);
                    } else {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget.mBottom), solverVariableCreateObjectVariable4, 0, 5);
                    }
                }
            }
            if (this.resolvedHorizontal && this.resolvedVertical) {
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        Metrics metrics = LinearSystem.sMetrics;
        if (metrics != null) {
            metrics.widgets++;
        }
        if (z11 && (horizontalWidgetRun2 = this.horizontalRun) != null && (verticalWidgetRun2 = this.verticalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun2.start;
            if (dependencyNode.resolved && horizontalWidgetRun2.end.resolved && verticalWidgetRun2.start.resolved && verticalWidgetRun2.end.resolved) {
                if (metrics != null) {
                    metrics.graphSolved++;
                }
                linearSystem3.addEquality(solverVariableCreateObjectVariable, dependencyNode.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable2, this.horizontalRun.end.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable3, this.verticalRun.start.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable4, this.verticalRun.end.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable5, this.verticalRun.baseline.value);
                if (this.mParent != null) {
                    if (z13 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable2, 0, 8);
                    }
                    if (z12 && this.isTerminalWidget[1] && !isInVerticalChain()) {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable4, 0, 8);
                    }
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        if (metrics != null) {
            metrics.linearSolved++;
        }
        if (this.mParent != null) {
            if (isChainHead(0)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
                zIsInHorizontalChain = true;
            } else {
                zIsInHorizontalChain = isInHorizontalChain();
            }
            if (isChainHead(1)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 1);
                zIsInVerticalChain = true;
            } else {
                zIsInVerticalChain = isInVerticalChain();
            }
            if (!zIsInHorizontalChain && z13 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
                linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable2, 0, 1);
            }
            if (!zIsInVerticalChain && z12 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
                linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable4, 0, 1);
            }
        } else {
            zIsInHorizontalChain = false;
            zIsInVerticalChain = false;
        }
        int i24 = this.mWidth;
        int i25 = this.mMinWidth;
        if (i24 >= i25) {
            i25 = i24;
        }
        int i26 = this.mHeight;
        int i27 = this.mMinHeight;
        if (i26 >= i27) {
            i27 = i26;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour6 = DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z26 = dimensionBehaviour5 != dimensionBehaviour6;
        DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[1];
        boolean z27 = zIsInHorizontalChain;
        boolean z28 = dimensionBehaviour7 != dimensionBehaviour6;
        boolean z29 = zIsInVerticalChain;
        int i28 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = i28;
        int i29 = i27;
        float f11 = this.mDimensionRatio;
        this.mResolvedDimensionRatio = f11;
        int i31 = this.mMatchConstraintDefaultWidth;
        int i32 = this.mMatchConstraintDefaultHeight;
        if (f11 > 0.0f) {
            i11 = i25;
            if (this.mVisibility != 8) {
                i13 = (dimensionBehaviour5 == dimensionBehaviour6 && i31 == 0) ? 3 : i31;
                int i33 = (dimensionBehaviour7 == dimensionBehaviour6 && i32 == 0) ? 3 : i32;
                if (dimensionBehaviour5 == dimensionBehaviour6 && dimensionBehaviour7 == dimensionBehaviour6) {
                    solverVariable = solverVariableCreateObjectVariable2;
                    i22 = 3;
                    if (i13 == 3 && i33 == 3) {
                        setupDimensionRatio(z13, z12, z26, z28);
                    }
                    solverVariable2 = solverVariableCreateObjectVariable4;
                    i12 = i29;
                    z14 = true;
                    i14 = i33;
                    i15 = i11;
                    int[] iArr = this.mResolvedMatchConstraintDefault;
                    iArr[0] = i13;
                    iArr[1] = i14;
                    this.mResolvedHasRatio = z14;
                    if (!z14) {
                        int i34 = this.mResolvedDimensionRatioSide;
                        i16 = -1;
                        z15 = i34 == 0 || i34 == -1;
                        boolean z31 = z14 && ((i21 = this.mResolvedDimensionRatioSide) == 1 || i21 == i16);
                        dimensionBehaviour = this.mListDimensionBehaviors[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2 && (this instanceof ConstraintWidgetContainer)) {
                            z16 = z15;
                            z17 = true;
                        } else {
                            z16 = z15;
                            z17 = false;
                        }
                        if (z17) {
                            i15 = 0;
                        }
                        boolean z32 = !this.mCenter.isConnected();
                        boolean[] zArr2 = this.mIsInBarrier;
                        boolean z33 = zArr2[0];
                        boolean z34 = zArr2[1];
                        if (this.mHorizontalResolution == 2 || this.resolvedHorizontal) {
                            solverVariable3 = solverVariableCreateObjectVariable;
                            z18 = z14;
                            solverVariable4 = solverVariable2;
                            dimensionBehaviour3 = dimensionBehaviour6;
                            z19 = z12;
                            dimensionBehaviour4 = dimensionBehaviour2;
                            z23 = z13;
                            solverVariable6 = solverVariableCreateObjectVariable3;
                            solverVariable5 = solverVariableCreateObjectVariable5;
                            z22 = z27;
                            z21 = z29;
                            i17 = i13;
                        } else {
                            if (z11 && (horizontalWidgetRun = this.horizontalRun) != null) {
                                DependencyNode dependencyNode2 = horizontalWidgetRun.start;
                                if (dependencyNode2.resolved && horizontalWidgetRun.end.resolved) {
                                    if (z11) {
                                        linearSystem3.addEquality(solverVariableCreateObjectVariable, dependencyNode2.value);
                                        SolverVariable solverVariable12 = solverVariable;
                                        linearSystem3.addEquality(solverVariable12, this.horizontalRun.end.value);
                                        if (this.mParent != null && z13 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                                            linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariable12, 0, 8);
                                        }
                                        solverVariable3 = solverVariableCreateObjectVariable;
                                        z18 = z14;
                                        solverVariable4 = solverVariable2;
                                        dimensionBehaviour3 = dimensionBehaviour6;
                                        z19 = z12;
                                        dimensionBehaviour4 = dimensionBehaviour2;
                                        solverVariable = solverVariable12;
                                    }
                                    z23 = z13;
                                    solverVariable6 = solverVariableCreateObjectVariable3;
                                    solverVariable5 = solverVariableCreateObjectVariable5;
                                    z22 = z27;
                                    z21 = z29;
                                    i17 = i13;
                                }
                            }
                            SolverVariable solverVariable13 = solverVariable;
                            ConstraintWidget constraintWidget5 = this.mParent;
                            SolverVariable solverVariableCreateObjectVariable6 = constraintWidget5 != null ? linearSystem3.createObjectVariable(constraintWidget5.mRight) : null;
                            ConstraintWidget constraintWidget6 = this.mParent;
                            SolverVariable solverVariableCreateObjectVariable7 = constraintWidget6 != null ? linearSystem3.createObjectVariable(constraintWidget6.mLeft) : null;
                            boolean z35 = this.isTerminalWidget[0];
                            DimensionBehaviour[] dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                            DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr2[0];
                            ConstraintAnchor constraintAnchor = this.mLeft;
                            i17 = i13;
                            ConstraintAnchor constraintAnchor2 = this.mRight;
                            z18 = z14;
                            z23 = z13;
                            int i35 = this.f1483mX;
                            boolean z36 = z16;
                            SolverVariable solverVariable14 = solverVariableCreateObjectVariable7;
                            int i36 = this.mMinWidth;
                            int i37 = this.mMaxDimension[0];
                            float f12 = this.mHorizontalBiasPercent;
                            boolean z37 = dimensionBehaviourArr2[1] == dimensionBehaviour6;
                            solverVariable3 = solverVariableCreateObjectVariable;
                            solverVariable4 = solverVariable2;
                            dimensionBehaviour3 = dimensionBehaviour6;
                            z19 = z12;
                            solverVariable5 = solverVariableCreateObjectVariable5;
                            z22 = z27;
                            z21 = z29;
                            dimensionBehaviour4 = dimensionBehaviour2;
                            solverVariable = solverVariable13;
                            solverVariable6 = solverVariableCreateObjectVariable3;
                            linearSystem3 = linearSystem;
                            applyConstraints(linearSystem3, true, z23, z19, z35, solverVariable14, solverVariableCreateObjectVariable6, dimensionBehaviour8, z17, constraintAnchor, constraintAnchor2, i35, i15, i36, i37, f12, z36, z37, z22, z21, z33, i17, i14, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z32);
                        }
                        if (!z11 || (verticalWidgetRun = this.verticalRun) == null) {
                            solverVariable7 = solverVariable6;
                            solverVariable8 = solverVariable4;
                            solverVariable9 = solverVariable5;
                            i18 = 0;
                            c11 = 1;
                            i19 = 8;
                            z24 = true;
                        } else {
                            DependencyNode dependencyNode3 = verticalWidgetRun.start;
                            if (dependencyNode3.resolved && verticalWidgetRun.end.resolved) {
                                int i38 = dependencyNode3.value;
                                solverVariable7 = solverVariable6;
                                linearSystem3.addEquality(solverVariable7, i38);
                                solverVariable8 = solverVariable4;
                                linearSystem3.addEquality(solverVariable8, this.verticalRun.end.value);
                                solverVariable9 = solverVariable5;
                                linearSystem3.addEquality(solverVariable9, this.verticalRun.baseline.value);
                                ConstraintWidget constraintWidget7 = this.mParent;
                                if (constraintWidget7 == null || z21 || !z19) {
                                    i18 = 0;
                                    c11 = 1;
                                } else {
                                    c11 = 1;
                                    if (this.isTerminalWidget[1]) {
                                        i18 = 0;
                                        i19 = 8;
                                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget7.mBottom), solverVariable8, 0, 8);
                                        z24 = false;
                                    } else {
                                        i18 = 0;
                                    }
                                }
                                i19 = 8;
                                z24 = false;
                            }
                        }
                        if (!(this.mVerticalResolution == 2 ? false : z24) || this.resolvedVertical) {
                            constraintWidget3 = this;
                            solverVariable10 = solverVariable7;
                            solverVariable11 = solverVariable8;
                        } else {
                            boolean z38 = this.mListDimensionBehaviors[c11] == dimensionBehaviour4 && (this instanceof ConstraintWidgetContainer);
                            int i39 = z38 ? 0 : i12;
                            ConstraintWidget constraintWidget8 = this.mParent;
                            SolverVariable solverVariableCreateObjectVariable8 = constraintWidget8 != null ? linearSystem3.createObjectVariable(constraintWidget8.mBottom) : null;
                            ConstraintWidget constraintWidget9 = this.mParent;
                            SolverVariable solverVariableCreateObjectVariable9 = constraintWidget9 != null ? linearSystem3.createObjectVariable(constraintWidget9.mTop) : null;
                            if (this.mBaselineDistance > 0 || this.mVisibility == i19) {
                                ConstraintAnchor constraintAnchor3 = this.mBaseline;
                                if (constraintAnchor3.mTarget != null) {
                                    linearSystem3.addEquality(solverVariable9, solverVariable7, getBaselineDistance(), i19);
                                    linearSystem3.addEquality(solverVariable9, linearSystem3.createObjectVariable(this.mBaseline.mTarget), this.mBaseline.getMargin(), i19);
                                    if (z19) {
                                        linearSystem3.addGreaterThan(solverVariableCreateObjectVariable8, linearSystem3.createObjectVariable(this.mBottom), i18, 5);
                                    }
                                    z32 = false;
                                } else if (this.mVisibility == i19) {
                                    linearSystem3.addEquality(solverVariable9, solverVariable7, constraintAnchor3.getMargin(), i19);
                                } else {
                                    linearSystem3.addEquality(solverVariable9, solverVariable7, getBaselineDistance(), i19);
                                }
                            }
                            boolean z39 = this.isTerminalWidget[c11];
                            DimensionBehaviour[] dimensionBehaviourArr3 = this.mListDimensionBehaviors;
                            solverVariable10 = solverVariable7;
                            solverVariable11 = solverVariable8;
                            applyConstraints(linearSystem, false, z19, z23, z39, solverVariableCreateObjectVariable9, solverVariableCreateObjectVariable8, dimensionBehaviourArr3[c11], z38, this.mTop, this.mBottom, this.f1484mY, i39, this.mMinHeight, this.mMaxDimension[1], this.mVerticalBiasPercent, z31, dimensionBehaviourArr3[0] == dimensionBehaviour3, z21, z22, z34, i14, i17, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, z32);
                            constraintWidget3 = this;
                        }
                        if (!z18) {
                            linearSystem2 = linearSystem;
                        } else if (constraintWidget3.mResolvedDimensionRatioSide == 1) {
                            linearSystem.addRatio(solverVariable11, solverVariable10, solverVariable, solverVariable3, constraintWidget3.mResolvedDimensionRatio, 8);
                            linearSystem2 = linearSystem;
                        } else {
                            linearSystem.addRatio(solverVariable, solverVariable3, solverVariable11, solverVariable10, constraintWidget3.mResolvedDimensionRatio, 8);
                            linearSystem2 = linearSystem;
                        }
                        if (constraintWidget3.mCenter.isConnected()) {
                            linearSystem2.addCenterPoint(constraintWidget3, constraintWidget3.mCenter.getTarget().getOwner(), (float) Math.toRadians(constraintWidget3.mCircleConstraintAngle + 90.0f), constraintWidget3.mCenter.getMargin());
                        }
                        constraintWidget3.resolvedHorizontal = false;
                        constraintWidget3.resolvedVertical = false;
                    }
                    i16 = -1;
                    if (z14) {
                    }
                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z16 = z15;
                        z17 = false;
                    }
                    if (z17) {
                    }
                    boolean z322 = !this.mCenter.isConnected();
                    boolean[] zArr22 = this.mIsInBarrier;
                    boolean z332 = zArr22[0];
                    boolean z342 = zArr22[1];
                    if (this.mHorizontalResolution == 2) {
                        solverVariable3 = solverVariableCreateObjectVariable;
                        z18 = z14;
                        solverVariable4 = solverVariable2;
                        dimensionBehaviour3 = dimensionBehaviour6;
                        z19 = z12;
                        dimensionBehaviour4 = dimensionBehaviour2;
                        z23 = z13;
                        solverVariable6 = solverVariableCreateObjectVariable3;
                        solverVariable5 = solverVariableCreateObjectVariable5;
                        z22 = z27;
                        z21 = z29;
                        i17 = i13;
                    }
                    if (z11) {
                        solverVariable7 = solverVariable6;
                        solverVariable8 = solverVariable4;
                        solverVariable9 = solverVariable5;
                        i18 = 0;
                        c11 = 1;
                        i19 = 8;
                        z24 = true;
                    }
                    if (this.mVerticalResolution == 2 ? false : z24) {
                        constraintWidget3 = this;
                        solverVariable10 = solverVariable7;
                        solverVariable11 = solverVariable8;
                    }
                    if (!z18) {
                    }
                    if (constraintWidget3.mCenter.isConnected()) {
                    }
                    constraintWidget3.resolvedHorizontal = false;
                    constraintWidget3.resolvedVertical = false;
                }
                solverVariable = solverVariableCreateObjectVariable2;
                i22 = 3;
                if (dimensionBehaviour5 == dimensionBehaviour6 && i13 == i22) {
                    this.mResolvedDimensionRatioSide = 0;
                    int i41 = (int) (i26 * f11);
                    solverVariable2 = solverVariableCreateObjectVariable4;
                    i12 = i29;
                    if (dimensionBehaviour7 != dimensionBehaviour6) {
                        i13 = 4;
                        i14 = i33;
                        i15 = i41;
                    } else {
                        i14 = i33;
                        i15 = i41;
                        z14 = true;
                    }
                } else {
                    if (dimensionBehaviour7 == dimensionBehaviour6 && i33 == i22) {
                        this.mResolvedDimensionRatioSide = 1;
                        if (i28 == -1) {
                            this.mResolvedDimensionRatio = 1.0f / f11;
                        }
                        i12 = (int) (this.mResolvedDimensionRatio * i24);
                        if (dimensionBehaviour5 != dimensionBehaviour6) {
                            solverVariable2 = solverVariableCreateObjectVariable4;
                            i15 = i11;
                            z14 = false;
                            i14 = 4;
                        } else {
                            solverVariable2 = solverVariableCreateObjectVariable4;
                        }
                    } else {
                        solverVariable2 = solverVariableCreateObjectVariable4;
                        i12 = i29;
                    }
                    z14 = true;
                    i14 = i33;
                    i15 = i11;
                }
                int[] iArr2 = this.mResolvedMatchConstraintDefault;
                iArr2[0] = i13;
                iArr2[1] = i14;
                this.mResolvedHasRatio = z14;
                if (!z14) {
                }
                if (z14) {
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                }
                if (z17) {
                }
                boolean z3222 = !this.mCenter.isConnected();
                boolean[] zArr222 = this.mIsInBarrier;
                boolean z3322 = zArr222[0];
                boolean z3422 = zArr222[1];
                if (this.mHorizontalResolution == 2) {
                }
                if (z11) {
                }
                if (this.mVerticalResolution == 2 ? false : z24) {
                }
                if (!z18) {
                }
                if (constraintWidget3.mCenter.isConnected()) {
                }
                constraintWidget3.resolvedHorizontal = false;
                constraintWidget3.resolvedVertical = false;
            }
            z14 = false;
            int[] iArr22 = this.mResolvedMatchConstraintDefault;
            iArr22[0] = i13;
            iArr22[1] = i14;
            this.mResolvedHasRatio = z14;
            if (!z14) {
            }
            if (z14) {
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
            }
            if (z17) {
            }
            boolean z32222 = !this.mCenter.isConnected();
            boolean[] zArr2222 = this.mIsInBarrier;
            boolean z33222 = zArr2222[0];
            boolean z34222 = zArr2222[1];
            if (this.mHorizontalResolution == 2) {
            }
            if (z11) {
            }
            if (this.mVerticalResolution == 2 ? false : z24) {
            }
            if (!z18) {
            }
            if (constraintWidget3.mCenter.isConnected()) {
            }
            constraintWidget3.resolvedHorizontal = false;
            constraintWidget3.resolvedVertical = false;
        }
        i11 = i25;
        solverVariable = solverVariableCreateObjectVariable2;
        solverVariable2 = solverVariableCreateObjectVariable4;
        i12 = i29;
        i13 = i31;
        i14 = i32;
        i15 = i11;
        z14 = false;
        int[] iArr222 = this.mResolvedMatchConstraintDefault;
        iArr222[0] = i13;
        iArr222[1] = i14;
        this.mResolvedHasRatio = z14;
        if (!z14) {
        }
        if (z14) {
        }
        dimensionBehaviour = this.mListDimensionBehaviors[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
        }
        if (z17) {
        }
        boolean z322222 = !this.mCenter.isConnected();
        boolean[] zArr22222 = this.mIsInBarrier;
        boolean z332222 = zArr22222[0];
        boolean z342222 = zArr22222[1];
        if (this.mHorizontalResolution == 2) {
        }
        if (z11) {
        }
        if (this.mVerticalResolution == 2 ? false : z24) {
        }
        if (!z18) {
        }
        if (constraintWidget3.mCenter.isConnected()) {
        }
        constraintWidget3.resolvedHorizontal = false;
        constraintWidget3.resolvedVertical = false;
    }

    public boolean allowedInBarrier() {
        return this.mVisibility != 8;
    }

    public void connectCircularConstraint(ConstraintWidget constraintWidget, float f11, int i11) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        immediateConnect(type, constraintWidget, type, i11, 0);
        this.mCircleConstraintAngle = f11;
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        this.mHorizontalResolution = constraintWidget.mHorizontalResolution;
        this.mVerticalResolution = constraintWidget.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = constraintWidget.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = constraintWidget.mMatchConstraintDefaultHeight;
        int[] iArr = this.mResolvedMatchConstraintDefault;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.mMatchConstraintMinWidth = constraintWidget.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = constraintWidget.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = constraintWidget.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = constraintWidget.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = constraintWidget.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = constraintWidget.mIsWidthWrapContent;
        this.mIsHeightWrapContent = constraintWidget.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = constraintWidget.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = constraintWidget.mResolvedDimensionRatio;
        int[] iArr3 = constraintWidget.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(iArr3, iArr3.length);
        this.mCircleConstraintAngle = constraintWidget.mCircleConstraintAngle;
        this.hasBaseline = constraintWidget.hasBaseline;
        this.inPlaceholder = constraintWidget.inPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        this.mParent = this.mParent == null ? null : map.get(constraintWidget.mParent);
        this.mWidth = constraintWidget.mWidth;
        this.mHeight = constraintWidget.mHeight;
        this.mDimensionRatio = constraintWidget.mDimensionRatio;
        this.mDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        this.f1483mX = constraintWidget.f1483mX;
        this.f1484mY = constraintWidget.f1484mY;
        this.mRelX = constraintWidget.mRelX;
        this.mRelY = constraintWidget.mRelY;
        this.mOffsetX = constraintWidget.mOffsetX;
        this.mOffsetY = constraintWidget.mOffsetY;
        this.mBaselineDistance = constraintWidget.mBaselineDistance;
        this.mMinWidth = constraintWidget.mMinWidth;
        this.mMinHeight = constraintWidget.mMinHeight;
        this.mHorizontalBiasPercent = constraintWidget.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = constraintWidget.mVerticalBiasPercent;
        this.mCompanionWidget = constraintWidget.mCompanionWidget;
        this.mContainerItemSkip = constraintWidget.mContainerItemSkip;
        this.mVisibility = constraintWidget.mVisibility;
        this.mAnimated = constraintWidget.mAnimated;
        this.mDebugName = constraintWidget.mDebugName;
        this.mType = constraintWidget.mType;
        this.mDistToTop = constraintWidget.mDistToTop;
        this.mDistToLeft = constraintWidget.mDistToLeft;
        this.mDistToRight = constraintWidget.mDistToRight;
        this.mDistToBottom = constraintWidget.mDistToBottom;
        this.mLeftHasCentered = constraintWidget.mLeftHasCentered;
        this.mRightHasCentered = constraintWidget.mRightHasCentered;
        this.mTopHasCentered = constraintWidget.mTopHasCentered;
        this.mBottomHasCentered = constraintWidget.mBottomHasCentered;
        this.mHorizontalWrapVisited = constraintWidget.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = constraintWidget.mVerticalWrapVisited;
        this.mHorizontalChainStyle = constraintWidget.mHorizontalChainStyle;
        this.mVerticalChainStyle = constraintWidget.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = constraintWidget.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = constraintWidget.mVerticalChainFixedPosition;
        float[] fArr = this.mWeight;
        float[] fArr2 = constraintWidget.mWeight;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.mListNextMatchConstraintsWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.mNextChainWidget;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.mNextChainWidget;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.mHorizontalNextWidget;
        this.mHorizontalNextWidget = constraintWidget2 == null ? null : map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.mVerticalNextWidget;
        this.mVerticalNextWidget = constraintWidget3 != null ? map.get(constraintWidget3) : null;
    }

    public void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    public void ensureWidgetRuns() {
        if (this.horizontalRun == null) {
            this.horizontalRun = new HorizontalWidgetRun(this);
        }
        if (this.verticalRun == null) {
            this.verticalRun = new VerticalWidgetRun(this);
        }
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor.Type type) {
        switch (C10271.f1485x6930e354[type.ordinal()]) {
            case 1:
                return this.mLeft;
            case 2:
                return this.mTop;
            case 3:
                return this.mRight;
            case 4:
                return this.mBottom;
            case 5:
                return this.mBaseline;
            case 6:
                return this.mCenter;
            case 7:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public float getBiasPercent(int i11) {
        if (i11 == 0) {
            return this.mHorizontalBiasPercent;
        }
        if (i11 == 1) {
            return this.mVerticalBiasPercent;
        }
        return -1.0f;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public DimensionBehaviour getDimensionBehaviour(int i11) {
        if (i11 == 0) {
            return getHorizontalDimensionBehaviour();
        }
        if (i11 == 1) {
            return getVerticalDimensionBehaviour();
        }
        return null;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public boolean getHasBaseline() {
        return this.hasBaseline;
    }

    public int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public int getHorizontalMargin() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        int i11 = constraintAnchor != null ? constraintAnchor.mMargin : 0;
        ConstraintAnchor constraintAnchor2 = this.mRight;
        return constraintAnchor2 != null ? i11 + constraintAnchor2.mMargin : i11;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.mLastHorizontalMeasureSpec;
    }

    public int getLastVerticalMeasureSpec() {
        return this.mLastVerticalMeasureSpec;
    }

    public int getLength(int i11) {
        if (i11 == 0) {
            return getWidth();
        }
        if (i11 == 1) {
            return getHeight();
        }
        return 0;
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public ConstraintWidget getNextChainMember(int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i11 != 0) {
            if (i11 == 1 && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getOptimizerWrapHeight() {
        int iMax = this.mHeight;
        if (this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            if (this.mMatchConstraintDefaultHeight == 1) {
                iMax = Math.max(this.mMatchConstraintMinHeight, iMax);
            } else {
                iMax = this.mMatchConstraintMinHeight;
                if (iMax > 0) {
                    this.mHeight = iMax;
                } else {
                    iMax = 0;
                }
            }
            int i11 = this.mMatchConstraintMaxHeight;
            if (i11 > 0 && i11 < iMax) {
                return i11;
            }
        }
        return iMax;
    }

    public int getOptimizerWrapWidth() {
        int i11 = this.mWidth;
        int iMax = 0;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i11;
        }
        if (this.mMatchConstraintDefaultWidth == 1) {
            iMax = Math.max(this.mMatchConstraintMinWidth, i11);
        } else {
            int i12 = this.mMatchConstraintMinWidth;
            if (i12 > 0) {
                this.mWidth = i12;
                iMax = i12;
            }
        }
        int i13 = this.mMatchConstraintMaxWidth;
        return (i13 <= 0 || i13 >= iMax) ? iMax : i13;
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public ConstraintWidget getPreviousChainMember(int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i11 != 0) {
            if (i11 == 1 && (constraintAnchor2 = (constraintAnchor = this.mTop).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mLeft;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getRelativePositioning(int i11) {
        if (i11 == 0) {
            return this.mRelX;
        }
        if (i11 == 1) {
            return this.mRelY;
        }
        return 0;
    }

    public int getRootX() {
        return this.f1483mX + this.mOffsetX;
    }

    public int getRootY() {
        return this.f1484mY + this.mOffsetY;
    }

    public WidgetRun getRun(int i11) {
        if (i11 == 0) {
            return this.horizontalRun;
        }
        if (i11 == 1) {
            return this.verticalRun;
        }
        return null;
    }

    public String getType() {
        return this.mType;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public int getVerticalMargin() {
        int i11 = this.mLeft != null ? this.mTop.mMargin : 0;
        return this.mRight != null ? i11 + this.mBottom.mMargin : i11;
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int getWrapBehaviorInParent() {
        return this.mWrapBehaviorInParent;
    }

    public int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f1483mX : ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.f1483mX;
    }

    public int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f1484mY : ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.f1484mY;
    }

    public boolean hasBaseline() {
        return this.hasBaseline;
    }

    public boolean hasDependencies() {
        int size = this.mAnchors.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.mAnchors.get(i11).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDimensionOverride() {
        return (this.mWidthOverride == -1 && this.mHeightOverride == -1) ? false : true;
    }

    public boolean isAnimated() {
        return this.mAnimated;
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.horizontalSolvingPass;
    }

    public boolean isInBarrier(int i11) {
        return this.mIsInBarrier[i11];
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInPlaceholder() {
        return this.inPlaceholder;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mBottom;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtualLayout;
    }

    public boolean isMeasureRequested() {
        return this.mMeasureRequested && this.mVisibility != 8;
    }

    public boolean isResolvedHorizontally() {
        if (this.resolvedHorizontal) {
            return true;
        }
        return this.mLeft.hasFinalValue() && this.mRight.hasFinalValue();
    }

    public boolean isResolvedVertically() {
        if (this.resolvedVertical) {
            return true;
        }
        return this.mTop.hasFinalValue() && this.mBottom.hasFinalValue();
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.verticalSolvingPass;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public boolean oppositeDimensionsTied() {
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.f1483mX = 0;
        this.f1484mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float f11 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f11;
        this.mVerticalBiasPercent = f11;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr = this.mMaxDimension;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mGroupsToSolver = false;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtualLayout = false;
        boolean[] zArr2 = this.mIsInBarrier;
        zArr2[0] = false;
        zArr2[1] = false;
        this.mMeasureRequested = true;
        int[] iArr2 = this.mResolvedMatchConstraintDefault;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
    }

    public void resetSolverVariables(Cache cache) {
        this.mLeft.resetSolverVariable(cache);
        this.mTop.resetSolverVariable(cache);
        this.mRight.resetSolverVariable(cache);
        this.mBottom.resetSolverVariable(cache);
        this.mBaseline.resetSolverVariable(cache);
        this.mCenter.resetSolverVariable(cache);
        this.mCenterX.resetSolverVariable(cache);
        this.mCenterY.resetSolverVariable(cache);
    }

    public StringBuilder serialize(StringBuilder sb2) {
        sb2.append("{\n");
        serializeAnchor(sb2, StudyStatistics.LEFT, this.mLeft);
        serializeAnchor(sb2, "top", this.mTop);
        serializeAnchor(sb2, StudyStatistics.RIGHT, this.mRight);
        serializeAnchor(sb2, "bottom", this.mBottom);
        serializeAnchor(sb2, "baseline", this.mBaseline);
        serializeAnchor(sb2, "centerX", this.mCenterX);
        serializeAnchor(sb2, "centerY", this.mCenterY);
        serializeCircle(sb2, this.mCenter, this.mCircleConstraintAngle);
        serializeSize(sb2, "width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        serializeSize(sb2, "height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(sb2, "dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb2, "horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb2, "verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        sb2.append("}\n");
        return sb2;
    }

    public void setAnimated(boolean z11) {
        this.mAnimated = z11;
    }

    public void setBaselineDistance(int i11) {
        this.mBaselineDistance = i11;
        this.hasBaseline = i11 > 0;
    }

    public void setCompanionWidget(Object obj) {
        this.mCompanionWidget = obj;
    }

    public void setContainerItemSkip(int i11) {
        if (i11 >= 0) {
            this.mContainerItemSkip = i11;
        } else {
            this.mContainerItemSkip = 0;
        }
    }

    public void setDebugName(String str) {
        this.mDebugName = str;
    }

    public void setDebugSolverName(LinearSystem linearSystem, String str) {
        this.mDebugName = str;
        SolverVariable solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(this.mBottom);
        solverVariableCreateObjectVariable.setName(str + ".left");
        solverVariableCreateObjectVariable2.setName(str + ".top");
        solverVariableCreateObjectVariable3.setName(str + ".right");
        solverVariableCreateObjectVariable4.setName(str + ".bottom");
        linearSystem.createObjectVariable(this.mBaseline).setName(str + ".baseline");
    }

    public void setDimension(int i11, int i12) {
        this.mWidth = i11;
        int i13 = this.mMinWidth;
        if (i11 < i13) {
            this.mWidth = i13;
        }
        this.mHeight = i12;
        int i14 = this.mMinHeight;
        if (i12 < i14) {
            this.mHeight = i14;
        }
    }

    public void setFinalBaseline(int i11) {
        if (this.hasBaseline) {
            int i12 = i11 - this.mBaselineDistance;
            int i13 = this.mHeight + i12;
            this.f1484mY = i12;
            this.mTop.setFinalValue(i12);
            this.mBottom.setFinalValue(i13);
            this.mBaseline.setFinalValue(i11);
            this.resolvedVertical = true;
        }
    }

    public void setFinalHorizontal(int i11, int i12) {
        if (this.resolvedHorizontal) {
            return;
        }
        this.mLeft.setFinalValue(i11);
        this.mRight.setFinalValue(i12);
        this.f1483mX = i11;
        this.mWidth = i12 - i11;
        this.resolvedHorizontal = true;
    }

    public void setFinalLeft(int i11) {
        this.mLeft.setFinalValue(i11);
        this.f1483mX = i11;
    }

    public void setFinalTop(int i11) {
        this.mTop.setFinalValue(i11);
        this.f1484mY = i11;
    }

    public void setFinalVertical(int i11, int i12) {
        if (this.resolvedVertical) {
            return;
        }
        this.mTop.setFinalValue(i11);
        this.mBottom.setFinalValue(i12);
        this.f1484mY = i11;
        this.mHeight = i12 - i11;
        if (this.hasBaseline) {
            this.mBaseline.setFinalValue(i11 + this.mBaselineDistance);
        }
        this.resolvedVertical = true;
    }

    public void setGoneMargin(ConstraintAnchor.Type type, int i11) {
        int i12 = C10271.f1485x6930e354[type.ordinal()];
        if (i12 == 1) {
            this.mLeft.mGoneMargin = i11;
            return;
        }
        if (i12 == 2) {
            this.mTop.mGoneMargin = i11;
            return;
        }
        if (i12 == 3) {
            this.mRight.mGoneMargin = i11;
        } else if (i12 == 4) {
            this.mBottom.mGoneMargin = i11;
        } else {
            if (i12 != 5) {
                return;
            }
            this.mBaseline.mGoneMargin = i11;
        }
    }

    public void setHasBaseline(boolean z11) {
        this.hasBaseline = z11;
    }

    public void setHeight(int i11) {
        this.mHeight = i11;
        int i12 = this.mMinHeight;
        if (i11 < i12) {
            this.mHeight = i12;
        }
    }

    public void setHeightWrapContent(boolean z11) {
        this.mIsHeightWrapContent = z11;
    }

    public void setHorizontalBiasPercent(float f11) {
        this.mHorizontalBiasPercent = f11;
    }

    public void setHorizontalChainStyle(int i11) {
        this.mHorizontalChainStyle = i11;
    }

    public void setHorizontalDimension(int i11, int i12) {
        this.f1483mX = i11;
        int i13 = i12 - i11;
        this.mWidth = i13;
        int i14 = this.mMinWidth;
        if (i13 < i14) {
            this.mWidth = i14;
        }
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[0] = dimensionBehaviour;
    }

    public void setHorizontalMatchStyle(int i11, int i12, int i13, float f11) {
        this.mMatchConstraintDefaultWidth = i11;
        this.mMatchConstraintMinWidth = i12;
        if (i13 == Integer.MAX_VALUE) {
            i13 = 0;
        }
        this.mMatchConstraintMaxWidth = i13;
        this.mMatchConstraintPercentWidth = f11;
        if (f11 <= 0.0f || f11 >= 1.0f || i11 != 0) {
            return;
        }
        this.mMatchConstraintDefaultWidth = 2;
    }

    public void setHorizontalWeight(float f11) {
        this.mWeight[0] = f11;
    }

    public void setInBarrier(int i11, boolean z11) {
        this.mIsInBarrier[i11] = z11;
    }

    public void setInPlaceholder(boolean z11) {
        this.inPlaceholder = z11;
    }

    public void setInVirtualLayout(boolean z11) {
        this.mInVirtualLayout = z11;
    }

    public void setLastMeasureSpec(int i11, int i12) {
        this.mLastHorizontalMeasureSpec = i11;
        this.mLastVerticalMeasureSpec = i12;
        setMeasureRequested(false);
    }

    public void setLength(int i11, int i12) {
        if (i12 == 0) {
            setWidth(i11);
        } else if (i12 == 1) {
            setHeight(i11);
        }
    }

    public void setMaxHeight(int i11) {
        this.mMaxDimension[1] = i11;
    }

    public void setMaxWidth(int i11) {
        this.mMaxDimension[0] = i11;
    }

    public void setMeasureRequested(boolean z11) {
        this.mMeasureRequested = z11;
    }

    public void setMinHeight(int i11) {
        if (i11 < 0) {
            this.mMinHeight = 0;
        } else {
            this.mMinHeight = i11;
        }
    }

    public void setMinWidth(int i11) {
        if (i11 < 0) {
            this.mMinWidth = 0;
        } else {
            this.mMinWidth = i11;
        }
    }

    public void setOffset(int i11, int i12) {
        this.mOffsetX = i11;
        this.mOffsetY = i12;
    }

    public void setOrigin(int i11, int i12) {
        this.f1483mX = i11;
        this.f1484mY = i12;
    }

    public void setParent(ConstraintWidget constraintWidget) {
        this.mParent = constraintWidget;
    }

    public void setRelativePositioning(int i11, int i12) {
        if (i12 == 0) {
            this.mRelX = i11;
        } else if (i12 == 1) {
            this.mRelY = i11;
        }
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setVerticalBiasPercent(float f11) {
        this.mVerticalBiasPercent = f11;
    }

    public void setVerticalChainStyle(int i11) {
        this.mVerticalChainStyle = i11;
    }

    public void setVerticalDimension(int i11, int i12) {
        this.f1484mY = i11;
        int i13 = i12 - i11;
        this.mHeight = i13;
        int i14 = this.mMinHeight;
        if (i13 < i14) {
            this.mHeight = i14;
        }
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[1] = dimensionBehaviour;
    }

    public void setVerticalMatchStyle(int i11, int i12, int i13, float f11) {
        this.mMatchConstraintDefaultHeight = i11;
        this.mMatchConstraintMinHeight = i12;
        if (i13 == Integer.MAX_VALUE) {
            i13 = 0;
        }
        this.mMatchConstraintMaxHeight = i13;
        this.mMatchConstraintPercentHeight = f11;
        if (f11 <= 0.0f || f11 >= 1.0f || i11 != 0) {
            return;
        }
        this.mMatchConstraintDefaultHeight = 2;
    }

    public void setVerticalWeight(float f11) {
        this.mWeight[1] = f11;
    }

    public void setVisibility(int i11) {
        this.mVisibility = i11;
    }

    public void setWidth(int i11) {
        this.mWidth = i11;
        int i12 = this.mMinWidth;
        if (i11 < i12) {
            this.mWidth = i12;
        }
    }

    public void setWidthWrapContent(boolean z11) {
        this.mIsWidthWrapContent = z11;
    }

    public void setWrapBehaviorInParent(int i11) {
        if (i11 < 0 || i11 > 3) {
            return;
        }
        this.mWrapBehaviorInParent = i11;
    }

    public void setX(int i11) {
        this.f1483mX = i11;
    }

    public void setY(int i11) {
        this.f1484mY = i11;
    }

    public void setupDimensionRatio(boolean z11, boolean z12, boolean z13, boolean z14) {
        if (this.mResolvedDimensionRatioSide == -1) {
            if (z13 && !z14) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (!z13 && z14) {
                this.mResolvedDimensionRatioSide = 1;
                if (this.mDimensionRatioSide == -1) {
                    this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                }
            }
        }
        if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.mResolvedDimensionRatioSide = 1;
        } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
        }
        if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
            if (this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
        if (this.mResolvedDimensionRatioSide == -1) {
            int i11 = this.mMatchConstraintMinWidth;
            if (i11 > 0 && this.mMatchConstraintMinHeight == 0) {
                this.mResolvedDimensionRatioSide = 0;
            } else {
                if (i11 != 0 || this.mMatchConstraintMinHeight <= 0) {
                    return;
                }
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.mType != null) {
            str = "type: " + this.mType + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.mDebugName != null) {
            str2 = "id: " + this.mDebugName + " ";
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f1483mX);
        sb2.append(", ");
        sb2.append(this.f1484mY);
        sb2.append(") - (");
        sb2.append(this.mWidth);
        sb2.append(" x ");
        sb2.append(this.mHeight);
        sb2.append(")");
        return sb2.toString();
    }

    public void updateFromRuns(boolean z11, boolean z12) {
        int i11;
        int i12;
        boolean zIsResolved = z11 & this.horizontalRun.isResolved();
        boolean zIsResolved2 = z12 & this.verticalRun.isResolved();
        HorizontalWidgetRun horizontalWidgetRun = this.horizontalRun;
        int i13 = horizontalWidgetRun.start.value;
        VerticalWidgetRun verticalWidgetRun = this.verticalRun;
        int i14 = verticalWidgetRun.start.value;
        int i15 = horizontalWidgetRun.end.value;
        int i16 = verticalWidgetRun.end.value;
        int i17 = i16 - i14;
        if (i15 - i13 < 0 || i17 < 0 || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE || i16 == Integer.MIN_VALUE || i16 == Integer.MAX_VALUE) {
            i15 = 0;
            i13 = 0;
            i16 = 0;
            i14 = 0;
        }
        int i18 = i15 - i13;
        int i19 = i16 - i14;
        if (zIsResolved) {
            this.f1483mX = i13;
        }
        if (zIsResolved2) {
            this.f1484mY = i14;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (zIsResolved) {
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED && i18 < (i12 = this.mWidth)) {
                i18 = i12;
            }
            this.mWidth = i18;
            int i21 = this.mMinWidth;
            if (i18 < i21) {
                this.mWidth = i21;
            }
        }
        if (zIsResolved2) {
            if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED && i19 < (i11 = this.mHeight)) {
                i19 = i11;
            }
            this.mHeight = i19;
            int i22 = this.mMinHeight;
            if (i19 < i22) {
                this.mHeight = i22;
            }
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean z11) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int objectVariableValue = linearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = linearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = linearSystem.getObjectVariableValue(this.mRight);
        int objectVariableValue4 = linearSystem.getObjectVariableValue(this.mBottom);
        if (z11 && (horizontalWidgetRun = this.horizontalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.start;
            if (dependencyNode.resolved) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.end;
                if (dependencyNode2.resolved) {
                    objectVariableValue = dependencyNode.value;
                    objectVariableValue3 = dependencyNode2.value;
                }
            }
        }
        if (z11 && (verticalWidgetRun = this.verticalRun) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.start;
            if (dependencyNode3.resolved) {
                DependencyNode dependencyNode4 = verticalWidgetRun.end;
                if (dependencyNode4.resolved) {
                    objectVariableValue2 = dependencyNode3.value;
                    objectVariableValue4 = dependencyNode4.value;
                }
            }
        }
        int i11 = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i11 < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue4 = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, objectVariableValue4);
    }

    private void serializeSize(StringBuilder sb2, String str, int i11, int i12, int i13, int i14, int i15, int i16, float f11, float f12) {
        sb2.append(str);
        sb2.append(" :  {\n");
        serializeAttribute(sb2, "size", i11, Integer.MIN_VALUE);
        serializeAttribute(sb2, "min", i12, 0);
        serializeAttribute(sb2, "max", i13, Integer.MAX_VALUE);
        serializeAttribute(sb2, "matchMin", i15, 0);
        serializeAttribute(sb2, "matchDef", i16, 0);
        serializeAttribute(sb2, "matchPercent", i16, 1);
        sb2.append("},\n");
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        connect(type, constraintWidget, type2, 0);
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        ConstraintAnchor target;
        ConstraintWidget owner;
        ConstraintAnchor target2;
        if (!isInHorizontalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT);
            if (anchor == null) {
                target = null;
            } else {
                target = anchor.getTarget();
            }
            if (target == null) {
                owner = null;
            } else {
                owner = target.getOwner();
            }
            if (owner == getParent()) {
                return constraintWidget;
            }
            if (owner == null) {
                target2 = null;
            } else {
                target2 = owner.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            }
            if (target2 != null && target2.getOwner() != constraintWidget) {
                constraintWidget2 = constraintWidget;
            } else {
                constraintWidget = owner;
            }
        }
        return constraintWidget2;
    }

    public int getLeft() {
        return getX();
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    public int getTop() {
        return getY();
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        ConstraintAnchor target;
        ConstraintWidget owner;
        ConstraintAnchor target2;
        if (!isInVerticalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.TOP);
            if (anchor == null) {
                target = null;
            } else {
                target = anchor.getTarget();
            }
            if (target == null) {
                owner = null;
            } else {
                owner = target.getOwner();
            }
            if (owner == getParent()) {
                return constraintWidget;
            }
            if (owner == null) {
                target2 = null;
            } else {
                target2 = owner.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            }
            if (target2 != null && target2.getOwner() != constraintWidget) {
                constraintWidget2 = constraintWidget;
            } else {
                constraintWidget = owner;
            }
        }
        return constraintWidget2;
    }

    public void immediateConnect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i11, int i12) {
        getAnchor(type).connect(constraintWidget.getAnchor(type2), i11, i12, true);
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor constraintAnchor) {
        if (getParent() != null && (getParent() instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        ConstraintAnchor anchor = getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor anchor2 = getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintAnchor anchor3 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor anchor4 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        ConstraintAnchor anchor5 = getAnchor(ConstraintAnchor.Type.CENTER);
        ConstraintAnchor anchor6 = getAnchor(ConstraintAnchor.Type.CENTER_X);
        ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if (constraintAnchor == anchor5) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor.reset();
                anchor2.reset();
            }
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor6) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                anchor.reset();
                anchor2.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor7) {
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor != anchor && constraintAnchor != anchor2) {
            if ((constraintAnchor == anchor3 || constraintAnchor == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor5.reset();
            }
        } else if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
            anchor5.reset();
        }
        constraintAnchor.reset();
    }

    public void resetAnchors() {
        ConstraintWidget parent = getParent();
        if (parent == null || !(parent instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            int size = this.mAnchors.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.mAnchors.get(i11).reset();
            }
        }
    }

    public void setFinalFrame(int i11, int i12, int i13, int i14, int i15, int i16) {
        setFrame(i11, i12, i13, i14);
        setBaselineDistance(i15);
        if (i16 == 0) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = false;
        } else if (i16 == 1) {
            this.resolvedHorizontal = false;
            this.resolvedVertical = true;
        } else if (i16 == 2) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = true;
        } else {
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i11) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z11;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 == type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor anchor = getAnchor(type6);
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                ConstraintAnchor anchor2 = getAnchor(type7);
                ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                ConstraintAnchor anchor3 = getAnchor(type8);
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                ConstraintAnchor anchor4 = getAnchor(type9);
                boolean z12 = true;
                if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                    connect(type6, constraintWidget, type6, 0);
                    connect(type7, constraintWidget, type7, 0);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                    connect(type8, constraintWidget, type8, 0);
                    connect(type9, constraintWidget, type9, 0);
                } else {
                    z12 = false;
                }
                if (z11 && z12) {
                    getAnchor(type5).connect(constraintWidget.getAnchor(type5), 0);
                    return;
                }
                if (z11) {
                    ConstraintAnchor.Type type10 = ConstraintAnchor.Type.CENTER_X;
                    getAnchor(type10).connect(constraintWidget.getAnchor(type10), 0);
                    return;
                } else {
                    if (z12) {
                        ConstraintAnchor.Type type11 = ConstraintAnchor.Type.CENTER_Y;
                        getAnchor(type11).connect(constraintWidget.getAnchor(type11), 0);
                        return;
                    }
                    return;
                }
            }
            ConstraintAnchor.Type type12 = ConstraintAnchor.Type.LEFT;
            if (type2 != type12 && type2 != ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
                if (type2 == type13 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    connect(type13, constraintWidget, type2, 0);
                    connect(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                    return;
                }
                return;
            }
            connect(type12, constraintWidget, type2, 0);
            connect(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
            getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor anchor5 = getAnchor(type4);
            ConstraintAnchor anchor6 = constraintWidget.getAnchor(type2);
            ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.RIGHT);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(type14).connect(anchor6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor anchor8 = constraintWidget.getAnchor(type2);
            getAnchor(type3).connect(anchor8, 0);
            getAnchor(ConstraintAnchor.Type.BOTTOM).connect(anchor8, 0);
            getAnchor(type15).connect(anchor8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            getAnchor(type16).connect(constraintWidget.getAnchor(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            getAnchor(type17).connect(constraintWidget.getAnchor(type17), 0);
            getAnchor(type14).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            getAnchor(type18).connect(constraintWidget.getAnchor(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            getAnchor(type19).connect(constraintWidget.getAnchor(type19), 0);
            getAnchor(type15).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor anchor9 = getAnchor(type);
        ConstraintAnchor anchor10 = constraintWidget.getAnchor(type2);
        if (anchor9.isValidConnection(anchor10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor anchor11 = getAnchor(ConstraintAnchor.Type.TOP);
                ConstraintAnchor anchor12 = getAnchor(ConstraintAnchor.Type.BOTTOM);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
            } else if (type != ConstraintAnchor.Type.TOP && type != ConstraintAnchor.Type.BOTTOM) {
                if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                    ConstraintAnchor anchor13 = getAnchor(type5);
                    if (anchor13.getTarget() != anchor10) {
                        anchor13.reset();
                    }
                    ConstraintAnchor opposite = getAnchor(type).getOpposite();
                    ConstraintAnchor anchor14 = getAnchor(type14);
                    if (anchor14.isConnected()) {
                        opposite.reset();
                        anchor14.reset();
                    }
                }
            } else {
                ConstraintAnchor anchor15 = getAnchor(type20);
                if (anchor15 != null) {
                    anchor15.reset();
                }
                ConstraintAnchor anchor16 = getAnchor(type5);
                if (anchor16.getTarget() != anchor10) {
                    anchor16.reset();
                }
                ConstraintAnchor opposite2 = getAnchor(type).getOpposite();
                ConstraintAnchor anchor17 = getAnchor(type15);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i11);
        }
    }

    private void serializeAttribute(StringBuilder sb2, String str, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i11);
        sb2.append(",\n");
    }

    public void setDimensionRatio(float f11, int i11) {
        this.mDimensionRatio = f11;
        this.mDimensionRatioSide = i11;
    }

    public void setFrame(int i11, int i12, int i13) {
        if (i13 == 0) {
            setHorizontalDimension(i11, i12);
        } else if (i13 == 1) {
            setVerticalDimension(i11, i12);
        }
    }

    private void getSceneString(StringBuilder sb2, String str, int i11, int i12, int i13, int i14, int i15, int i16, float f11, float f12) {
        sb2.append(str);
        sb2.append(" :  {\n");
        serializeAttribute(sb2, "      size", i11, 0);
        serializeAttribute(sb2, "      min", i12, 0);
        serializeAttribute(sb2, "      max", i13, Integer.MAX_VALUE);
        serializeAttribute(sb2, "      matchMin", i15, 0);
        serializeAttribute(sb2, "      matchDef", i16, 0);
        serializeAttribute(sb2, "      matchPercent", f11, 1.0f);
        sb2.append("    },\n");
    }

    private void getSceneString(StringBuilder sb2, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb2.append("    ");
        sb2.append(str);
        sb2.append(" : [ '");
        sb2.append(constraintAnchor.mTarget);
        sb2.append("'");
        if (constraintAnchor.mGoneMargin != Integer.MIN_VALUE || constraintAnchor.mMargin != 0) {
            sb2.append(",");
            sb2.append(constraintAnchor.mMargin);
            if (constraintAnchor.mGoneMargin != Integer.MIN_VALUE) {
                sb2.append(",");
                sb2.append(constraintAnchor.mGoneMargin);
                sb2.append(",");
            }
        }
        sb2.append(" ] ,\n");
    }

    public ConstraintWidget(String str) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.f1483mX = 0;
        this.f1484mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f11 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f11;
        this.mVerticalBiasPercent = f11;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
        setDebugName(str);
    }

    public ConstraintWidget(int i11, int i12, int i13, int i14) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f11 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f11;
        this.mVerticalBiasPercent = f11;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.f1483mX = i11;
        this.f1484mY = i12;
        this.mWidth = i13;
        this.mHeight = i14;
        addAnchors();
    }

    public ConstraintWidget(String str, int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14);
        setDebugName(str);
    }

    public ConstraintWidget(int i11, int i12) {
        this(0, 0, i11, i12);
    }

    public ConstraintWidget(String str, int i11, int i12) {
        this(i11, i12);
        setDebugName(str);
    }
}
