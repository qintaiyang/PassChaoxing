package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Chain {
    private static final boolean DEBUG = false;
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i11) {
        int i12;
        ChainHead[] chainHeadArr;
        int i13;
        if (i11 == 0) {
            i12 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i13 = 0;
        } else {
            i12 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i13 = 2;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            ChainHead chainHead = chainHeadArr[i14];
            chainHead.define();
            if (arrayList == null || arrayList.contains(chainHead.mFirst)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i11, i13, chainHead);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0494 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016a  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r4v44, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i11, int i12, ChainHead chainHead) {
        boolean z11;
        boolean z12;
        boolean z13;
        float f11;
        LinearSystem linearSystem2;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        ConstraintWidget constraintWidget2;
        int i13;
        SolverVariable solverVariable4;
        float f12;
        int size;
        float f13;
        float f14;
        ArrayList<ConstraintWidget> arrayList;
        boolean z14;
        boolean z15;
        int i14;
        int i15 = i11;
        ConstraintWidget constraintWidget3 = chainHead.mFirst;
        ConstraintWidget constraintWidget4 = chainHead.mLast;
        ConstraintWidget constraintWidget5 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget6 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget7 = chainHead.mHead;
        float f15 = chainHead.mTotalWeight;
        boolean z16 = constraintWidgetContainer.mListDimensionBehaviors[i15] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i15 == 0) {
            int i16 = constraintWidget7.mHorizontalChainStyle;
            z11 = i16 == 0;
            z12 = i16 == 1;
            z13 = i16 == 2;
        } else {
            int i17 = constraintWidget7.mVerticalChainStyle;
            z11 = i17 == 0;
            z12 = i17 == 1;
            if (i17 == 2) {
            }
        }
        ?? r14 = constraintWidget3;
        boolean z17 = false;
        while (true) {
            f11 = f15;
            if (z17) {
                break;
            }
            ConstraintAnchor constraintAnchor3 = r14.mListAnchors[i12];
            int i18 = z13 ? 1 : 4;
            int margin = constraintAnchor3.getMargin();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r14.mListDimensionBehaviors[i15];
            boolean z18 = z16;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z19 = dimensionBehaviour == dimensionBehaviour2 && r14.mResolvedMatchConstraintDefault[i15] == 0;
            boolean z21 = z13;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && r14 != constraintWidget3) {
                margin += constraintAnchor4.getMargin();
            }
            int i19 = margin;
            if (z21 && r14 != constraintWidget3 && r14 != constraintWidget5) {
                i18 = 8;
            }
            boolean z22 = z19;
            ConstraintAnchor constraintAnchor5 = constraintAnchor3.mTarget;
            if (constraintAnchor5 != null) {
                if (r14 == constraintWidget5) {
                    z14 = z17;
                    z15 = z11;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor5.mSolverVariable, i19, 6);
                } else {
                    z14 = z17;
                    z15 = z11;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor5.mSolverVariable, i19, 8);
                }
                if (z22 && !z21) {
                    i18 = 5;
                }
                linearSystem.addEquality(constraintAnchor3.mSolverVariable, constraintAnchor3.mTarget.mSolverVariable, i19, (r14 == constraintWidget5 && z21 && r14.isInBarrier(i15)) ? 5 : i18);
            } else {
                z14 = z17;
                z15 = z11;
            }
            if (z18) {
                if (r14.getVisibility() == 8 || r14.mListDimensionBehaviors[i15] != dimensionBehaviour2) {
                    i14 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r14.mListAnchors;
                    i14 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i12 + 1].mSolverVariable, constraintAnchorArr[i12].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r14.mListAnchors[i12].mSolverVariable, constraintWidgetContainer.mListAnchors[i12].mSolverVariable, i14, 8);
            }
            ConstraintAnchor constraintAnchor6 = r14.mListAnchors[i12 + 1].mTarget;
            if (constraintAnchor6 != null) {
                ?? r42 = constraintAnchor6.mOwner;
                ConstraintAnchor constraintAnchor7 = r42.mListAnchors[i12].mTarget;
                if (constraintAnchor7 != null && constraintAnchor7.mOwner == r14) {
                    solverVariable = r42;
                }
            }
            if (solverVariable != null) {
                r14 = solverVariable;
                z17 = z14;
            } else {
                z17 = true;
            }
            f15 = f11;
            z16 = z18;
            z13 = z21;
            z11 = z15;
            r14 = r14;
        }
        boolean z23 = z16;
        boolean z24 = z13;
        boolean z25 = z11;
        if (constraintWidget6 != null) {
            int i21 = i12 + 1;
            if (constraintWidget4.mListAnchors[i21].mTarget != null) {
                ConstraintAnchor constraintAnchor8 = constraintWidget6.mListAnchors[i21];
                if (constraintWidget6.mListDimensionBehaviors[i15] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget6.mResolvedMatchConstraintDefault[i15] == 0 && !z24) {
                    ConstraintAnchor constraintAnchor9 = constraintAnchor8.mTarget;
                    if (constraintAnchor9.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor8.mSolverVariable, constraintAnchor9.mSolverVariable, -constraintAnchor8.getMargin(), 5);
                    }
                    linearSystem.addLowerThan(constraintAnchor8.mSolverVariable, constraintWidget4.mListAnchors[i21].mTarget.mSolverVariable, -constraintAnchor8.getMargin(), 6);
                } else {
                    if (z24) {
                        ConstraintAnchor constraintAnchor10 = constraintAnchor8.mTarget;
                        if (constraintAnchor10.mOwner == constraintWidgetContainer) {
                            linearSystem.addEquality(constraintAnchor8.mSolverVariable, constraintAnchor10.mSolverVariable, -constraintAnchor8.getMargin(), 4);
                        }
                    }
                    linearSystem.addLowerThan(constraintAnchor8.mSolverVariable, constraintWidget4.mListAnchors[i21].mTarget.mSolverVariable, -constraintAnchor8.getMargin(), 6);
                }
            }
        }
        if (z23) {
            int i22 = i12 + 1;
            SolverVariable solverVariable5 = constraintWidgetContainer.mListAnchors[i22].mSolverVariable;
            ConstraintAnchor constraintAnchor11 = constraintWidget4.mListAnchors[i22];
            linearSystem.addGreaterThan(solverVariable5, constraintAnchor11.mSolverVariable, constraintAnchor11.getMargin(), 8);
        }
        ArrayList<ConstraintWidget> arrayList2 = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
            float f16 = (!chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f11 : chainHead.mWidgetsMatchCount;
            float f17 = 0.0f;
            ConstraintWidget constraintWidget8 = null;
            int i23 = 0;
            float f18 = 0.0f;
            while (i23 < size) {
                ConstraintWidget constraintWidget9 = arrayList2.get(i23);
                float f19 = constraintWidget9.mWeight[i15];
                if (f19 >= f17) {
                    f13 = 0.0f;
                    f14 = f19;
                } else if (chainHead.mHasComplexMatchWeights) {
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget9.mListAnchors;
                    linearSystem.addEquality(constraintAnchorArr2[i12 + 1].mSolverVariable, constraintAnchorArr2[i12].mSolverVariable, 0, 4);
                    arrayList = arrayList2;
                    i23++;
                    arrayList2 = arrayList;
                    f17 = 0.0f;
                } else {
                    f13 = 0.0f;
                    f14 = 1.0f;
                }
                if (f14 == f13) {
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget9.mListAnchors;
                    linearSystem.addEquality(constraintAnchorArr3[i12 + 1].mSolverVariable, constraintAnchorArr3[i12].mSolverVariable, 0, 8);
                    arrayList = arrayList2;
                    i23++;
                    arrayList2 = arrayList;
                    f17 = 0.0f;
                } else {
                    if (constraintWidget8 != null) {
                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget8.mListAnchors;
                        SolverVariable solverVariable6 = constraintAnchorArr4[i12].mSolverVariable;
                        int i24 = i12 + 1;
                        SolverVariable solverVariable7 = constraintAnchorArr4[i24].mSolverVariable;
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget9.mListAnchors;
                        arrayList = arrayList2;
                        SolverVariable solverVariable8 = constraintAnchorArr5[i12].mSolverVariable;
                        SolverVariable solverVariable9 = constraintAnchorArr5[i24].mSolverVariable;
                        ArrayRow arrayRowCreateRow = linearSystem.createRow();
                        arrayRowCreateRow.createRowEqualMatchDimensions(f18, f16, f14, solverVariable6, solverVariable7, solverVariable8, solverVariable9);
                        linearSystem.addConstraint(arrayRowCreateRow);
                    } else {
                        arrayList = arrayList2;
                    }
                    constraintWidget8 = constraintWidget9;
                    f18 = f14;
                    i23++;
                    arrayList2 = arrayList;
                    f17 = 0.0f;
                }
            }
        }
        if (constraintWidget5 != null && (constraintWidget5 == constraintWidget6 || z24)) {
            ConstraintAnchor constraintAnchor12 = constraintWidget3.mListAnchors[i12];
            int i25 = i12 + 1;
            ConstraintAnchor constraintAnchor13 = constraintWidget4.mListAnchors[i25];
            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
            SolverVariable solverVariable10 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
            SolverVariable solverVariable11 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
            ConstraintAnchor constraintAnchor16 = constraintWidget5.mListAnchors[i12];
            if (constraintWidget6 != null) {
                constraintAnchor13 = constraintWidget6.mListAnchors[i25];
            }
            if (solverVariable10 != null && solverVariable11 != null) {
                if (i15 == 0) {
                    f12 = constraintWidget7.mHorizontalBiasPercent;
                } else {
                    f12 = constraintWidget7.mVerticalBiasPercent;
                }
                linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable10, constraintAnchor16.getMargin(), f12, solverVariable11, constraintAnchor13.mSolverVariable, constraintAnchor13.getMargin(), 7);
            }
        } else {
            if (!z25 || constraintWidget5 == null) {
                if (z12 && constraintWidget5 != null) {
                    int i26 = chainHead.mWidgetsMatchCount;
                    boolean z26 = i26 > 0 && chainHead.mWidgetsCount == i26;
                    ConstraintWidget constraintWidget10 = constraintWidget5;
                    ConstraintWidget constraintWidget11 = constraintWidget10;
                    while (constraintWidget10 != null) {
                        ConstraintWidget constraintWidget12 = constraintWidget10.mNextChainWidget[i11];
                        while (constraintWidget12 != null && constraintWidget12.getVisibility() == 8) {
                            constraintWidget12 = constraintWidget12.mNextChainWidget[i11];
                        }
                        if (constraintWidget10 != constraintWidget5 && constraintWidget10 != constraintWidget6 && constraintWidget12 != null) {
                            if (constraintWidget12 == constraintWidget6) {
                                constraintWidget12 = null;
                            }
                            ConstraintAnchor constraintAnchor17 = constraintWidget10.mListAnchors[i12];
                            SolverVariable solverVariable12 = constraintAnchor17.mSolverVariable;
                            ConstraintAnchor constraintAnchor18 = constraintAnchor17.mTarget;
                            if (constraintAnchor18 != null) {
                                SolverVariable solverVariable13 = constraintAnchor18.mSolverVariable;
                            }
                            int i27 = i12 + 1;
                            SolverVariable solverVariable14 = constraintWidget11.mListAnchors[i27].mSolverVariable;
                            int margin2 = constraintAnchor17.getMargin();
                            int margin3 = constraintWidget10.mListAnchors[i27].getMargin();
                            if (constraintWidget12 != null) {
                                constraintAnchor = constraintWidget12.mListAnchors[i12];
                                solverVariable = constraintAnchor.mSolverVariable;
                                ConstraintAnchor constraintAnchor19 = constraintAnchor.mTarget;
                                solverVariable2 = constraintAnchor19 != null ? constraintAnchor19.mSolverVariable : null;
                            } else {
                                constraintAnchor = constraintWidget6.mListAnchors[i12];
                                solverVariable = constraintAnchor != null ? constraintAnchor.mSolverVariable : null;
                                solverVariable2 = constraintWidget10.mListAnchors[i27].mSolverVariable;
                            }
                            if (constraintAnchor != null) {
                                margin3 += constraintAnchor.getMargin();
                            }
                            int margin4 = margin2 + constraintWidget11.mListAnchors[i27].getMargin();
                            int i28 = z26 ? 8 : 4;
                            if (solverVariable12 == null || solverVariable14 == null || solverVariable == null || solverVariable2 == null) {
                                constraintWidget = constraintWidget12;
                            } else {
                                constraintWidget = constraintWidget12;
                                linearSystem.addCentering(solverVariable12, solverVariable14, margin4, 0.5f, solverVariable, solverVariable2, margin3, i28);
                            }
                            constraintWidget12 = constraintWidget;
                        }
                        if (constraintWidget10.getVisibility() != 8) {
                            constraintWidget11 = constraintWidget10;
                        }
                        constraintWidget10 = constraintWidget12;
                    }
                    ConstraintAnchor constraintAnchor20 = constraintWidget5.mListAnchors[i12];
                    ConstraintAnchor constraintAnchor21 = constraintWidget3.mListAnchors[i12].mTarget;
                    int i29 = i12 + 1;
                    ConstraintAnchor constraintAnchor22 = constraintWidget6.mListAnchors[i29];
                    ConstraintAnchor constraintAnchor23 = constraintWidget4.mListAnchors[i29].mTarget;
                    if (constraintAnchor21 == null) {
                        linearSystem2 = linearSystem;
                        if (constraintAnchor23 != null && constraintWidget5 != constraintWidget6) {
                            linearSystem2.addEquality(constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, -constraintAnchor22.getMargin(), 5);
                        }
                    } else {
                        if (constraintWidget5 != constraintWidget6) {
                            linearSystem.addEquality(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 5);
                        } else {
                            if (constraintAnchor23 != null) {
                                linearSystem2 = linearSystem;
                                linearSystem2.addCentering(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 0.5f, constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, constraintAnchor22.getMargin(), 5);
                            }
                            if (constraintAnchor23 != null) {
                                linearSystem2.addEquality(constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, -constraintAnchor22.getMargin(), 5);
                            }
                        }
                        linearSystem2 = linearSystem;
                        if (constraintAnchor23 != null) {
                        }
                    }
                }
                if ((z25 && !z12) || constraintWidget5 == null || constraintWidget5 == constraintWidget6) {
                    return;
                }
                ConstraintAnchor[] constraintAnchorArr6 = constraintWidget5.mListAnchors;
                ConstraintAnchor constraintAnchor24 = constraintAnchorArr6[i12];
                if (constraintWidget6 == null) {
                    constraintWidget6 = constraintWidget5;
                }
                int i31 = i12 + 1;
                ConstraintAnchor constraintAnchor25 = constraintWidget6.mListAnchors[i31];
                ConstraintAnchor constraintAnchor26 = constraintAnchor24.mTarget;
                solverVariable4 = constraintAnchor26 == null ? constraintAnchor26.mSolverVariable : null;
                ConstraintAnchor constraintAnchor27 = constraintAnchor25.mTarget;
                SolverVariable solverVariable15 = constraintAnchor27 == null ? constraintAnchor27.mSolverVariable : null;
                if (constraintWidget4 != constraintWidget6) {
                    ConstraintAnchor constraintAnchor28 = constraintWidget4.mListAnchors[i31].mTarget;
                    solverVariable15 = constraintAnchor28 != null ? constraintAnchor28.mSolverVariable : null;
                }
                if (constraintWidget5 == constraintWidget6) {
                    constraintAnchor25 = constraintAnchorArr6[i31];
                }
                if (solverVariable4 != null || solverVariable15 == null) {
                }
                linearSystem2.addCentering(constraintAnchor24.mSolverVariable, solverVariable4, constraintAnchor24.getMargin(), 0.5f, solverVariable15, constraintAnchor25.mSolverVariable, constraintWidget6.mListAnchors[i31].getMargin(), 5);
                return;
            }
            int i32 = chainHead.mWidgetsMatchCount;
            boolean z27 = i32 > 0 && chainHead.mWidgetsCount == i32;
            ConstraintWidget constraintWidget13 = constraintWidget5;
            ConstraintWidget constraintWidget14 = constraintWidget13;
            while (constraintWidget13 != null) {
                ConstraintWidget constraintWidget15 = constraintWidget13.mNextChainWidget[i15];
                while (constraintWidget15 != null && constraintWidget15.getVisibility() == 8) {
                    constraintWidget15 = constraintWidget15.mNextChainWidget[i15];
                }
                if (constraintWidget15 != null || constraintWidget13 == constraintWidget6) {
                    ConstraintAnchor constraintAnchor29 = constraintWidget13.mListAnchors[i12];
                    SolverVariable solverVariable16 = constraintAnchor29.mSolverVariable;
                    ConstraintAnchor constraintAnchor30 = constraintAnchor29.mTarget;
                    SolverVariable solverVariable17 = constraintAnchor30 != null ? constraintAnchor30.mSolverVariable : null;
                    if (constraintWidget14 != constraintWidget13) {
                        solverVariable17 = constraintWidget14.mListAnchors[i12 + 1].mSolverVariable;
                    } else if (constraintWidget13 == constraintWidget5) {
                        ConstraintAnchor constraintAnchor31 = constraintWidget3.mListAnchors[i12].mTarget;
                        solverVariable17 = constraintAnchor31 != null ? constraintAnchor31.mSolverVariable : null;
                    }
                    int margin5 = constraintAnchor29.getMargin();
                    int i33 = i12 + 1;
                    int margin6 = constraintWidget13.mListAnchors[i33].getMargin();
                    if (constraintWidget15 != null) {
                        constraintAnchor2 = constraintWidget15.mListAnchors[i12];
                        solverVariable3 = constraintAnchor2.mSolverVariable;
                    } else {
                        constraintAnchor2 = constraintWidget4.mListAnchors[i33].mTarget;
                        solverVariable3 = constraintAnchor2 != null ? constraintAnchor2.mSolverVariable : null;
                    }
                    SolverVariable solverVariable18 = constraintWidget13.mListAnchors[i33].mSolverVariable;
                    if (constraintAnchor2 != null) {
                        margin6 += constraintAnchor2.getMargin();
                    }
                    int margin7 = margin5 + constraintWidget14.mListAnchors[i33].getMargin();
                    if (solverVariable16 == null || solverVariable17 == null || solverVariable3 == null || solverVariable18 == null) {
                        constraintWidget2 = constraintWidget15;
                        i13 = 8;
                    } else {
                        if (constraintWidget13 == constraintWidget5) {
                            margin7 = constraintWidget5.mListAnchors[i12].getMargin();
                        }
                        if (constraintWidget13 == constraintWidget6) {
                            margin6 = constraintWidget6.mListAnchors[i33].getMargin();
                        }
                        constraintWidget2 = constraintWidget15;
                        i13 = 8;
                        linearSystem.addCentering(solverVariable16, solverVariable17, margin7, 0.5f, solverVariable3, solverVariable18, margin6, z27 ? 8 : 5);
                    }
                }
                if (constraintWidget13.getVisibility() != i13) {
                    constraintWidget14 = constraintWidget13;
                }
                i15 = i11;
                constraintWidget13 = constraintWidget2;
            }
        }
        linearSystem2 = linearSystem;
        if (z25) {
        }
        ConstraintAnchor[] constraintAnchorArr62 = constraintWidget5.mListAnchors;
        ConstraintAnchor constraintAnchor242 = constraintAnchorArr62[i12];
        if (constraintWidget6 == null) {
        }
        int i312 = i12 + 1;
        ConstraintAnchor constraintAnchor252 = constraintWidget6.mListAnchors[i312];
        ConstraintAnchor constraintAnchor262 = constraintAnchor242.mTarget;
        if (constraintAnchor262 == null) {
        }
        ConstraintAnchor constraintAnchor272 = constraintAnchor252.mTarget;
        if (constraintAnchor272 == null) {
        }
        if (constraintWidget4 != constraintWidget6) {
        }
        if (constraintWidget5 == constraintWidget6) {
        }
        if (solverVariable4 != null) {
        }
    }
}
