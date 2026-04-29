package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ChainRun extends WidgetRun {
    private int chainStyle;
    ArrayList<WidgetRun> widgets;

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i11 = 0; i11 < this.widgets.size(); i11++) {
            WidgetRun widgetRun = this.widgets.get(i11);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        for (int i11 = 0; i11 < this.widgets.size(); i11++) {
            this.widgets.get(i11).applyToWidget();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void clear() {
        this.runGroup = null;
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
    }

    private void build() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.widget;
        ConstraintWidget previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
        while (true) {
            ConstraintWidget constraintWidget3 = previousChainMember;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
            }
        }
        this.widget = constraintWidget;
        this.widgets.add(constraintWidget.getRun(this.orientation));
        ConstraintWidget nextChainMember = constraintWidget.getNextChainMember(this.orientation);
        while (nextChainMember != null) {
            this.widgets.add(nextChainMember.getRun(this.orientation));
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            int i11 = this.orientation;
            if (i11 == 0) {
                next.widget.horizontalChainRun = this;
            } else if (i11 == 1) {
                next.widget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.getParent()).isRtl() && this.widgets.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.widgets;
            this.widget = arrayList.get(arrayList.size() - 1).widget;
        }
        this.chainStyle = this.orientation == 0 ? this.widget.getHorizontalChainStyle() : this.widget.getVerticalChainStyle();
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.widgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.widgets.get(size);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void apply() {
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().apply();
        }
        int size = this.widgets.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = this.widgets.get(0).widget;
        ConstraintWidget constraintWidget2 = this.widgets.get(size - 1).widget;
        if (this.orientation == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                addTarget(this.start, target, margin);
            }
            DependencyNode target2 = getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                addTarget(this.end, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                addTarget(this.start, target3, margin3);
            }
            DependencyNode target4 = getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                addTarget(this.end, target4, -margin4);
            }
        }
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long getWrapDimension() {
        int size = this.widgets.size();
        long wrapDimension = 0;
        for (int i11 = 0; i11 < size; i11++) {
            wrapDimension = wrapDimension + r4.start.margin + this.widgets.get(i11).getWrapDimension() + r4.end.margin;
        }
        return wrapDimension;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void reset() {
        this.start.resolved = false;
        this.end.resolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean supportsWrapComputation() {
        int size = this.widgets.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.widgets.get(i11).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            sb2.append("<");
            sb2.append(next);
            sb2.append("> ");
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void update(Dependency dependency) {
        int i11;
        int i12;
        boolean z11;
        float f11;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        float f13;
        float f14;
        int i19;
        int i21;
        int i22;
        int i23;
        boolean z12;
        if (this.start.resolved && this.end.resolved) {
            ConstraintWidget parent = this.widget.getParent();
            boolean zIsRtl = parent instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) parent).isRtl() : false;
            int i24 = this.end.value - this.start.value;
            int size = this.widgets.size();
            int i25 = 0;
            while (true) {
                i11 = -1;
                i12 = 8;
                if (i25 >= size) {
                    i25 = -1;
                    break;
                } else if (this.widgets.get(i25).widget.getVisibility() != 8) {
                    break;
                } else {
                    i25++;
                }
            }
            int i26 = size - 1;
            int i27 = i26;
            while (true) {
                if (i27 < 0) {
                    break;
                }
                if (this.widgets.get(i27).widget.getVisibility() != 8) {
                    i11 = i27;
                    break;
                }
                i27--;
            }
            int i28 = 0;
            while (i28 < 2) {
                int i29 = 0;
                i14 = 0;
                i15 = 0;
                int i31 = 0;
                f12 = 0.0f;
                while (i29 < size) {
                    WidgetRun widgetRun = this.widgets.get(i29);
                    if (widgetRun.widget.getVisibility() == i12) {
                        z12 = zIsRtl;
                    } else {
                        i31++;
                        if (i29 > 0 && i29 >= i25) {
                            i14 += widgetRun.start.margin;
                        }
                        DimensionDependency dimensionDependency = widgetRun.dimension;
                        int i32 = dimensionDependency.value;
                        boolean z13 = widgetRun.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z13) {
                            int i33 = this.orientation;
                            if (i33 == 0 && !widgetRun.widget.horizontalRun.dimension.resolved) {
                                return;
                            }
                            if (i33 == 1 && !widgetRun.widget.verticalRun.dimension.resolved) {
                                return;
                            } else {
                                z12 = zIsRtl;
                            }
                        } else {
                            z12 = zIsRtl;
                            if (widgetRun.matchConstraintsType == 1 && i28 == 0) {
                                i32 = dimensionDependency.wrapValue;
                                i15++;
                            } else if (dimensionDependency.resolved) {
                            }
                            z13 = true;
                        }
                        if (z13) {
                            i14 += i32;
                        } else {
                            i15++;
                            float f15 = widgetRun.widget.mWeight[this.orientation];
                            if (f15 >= 0.0f) {
                                f12 += f15;
                            }
                        }
                        if (i29 < i26 && i29 < i11) {
                            i14 += -widgetRun.end.margin;
                        }
                    }
                    i29++;
                    zIsRtl = z12;
                    i12 = 8;
                }
                z11 = zIsRtl;
                f11 = 0.0f;
                if (i14 < i24 || i15 == 0) {
                    i13 = i31;
                    break;
                } else {
                    i28++;
                    zIsRtl = z11;
                    i12 = 8;
                }
            }
            z11 = zIsRtl;
            f11 = 0.0f;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            f12 = 0.0f;
            int i34 = this.start.value;
            if (z11) {
                i34 = this.end.value;
            }
            if (i14 > i24) {
                i34 = z11 ? i34 + ((int) (((i14 - i24) / 2.0f) + 0.5f)) : i34 - ((int) (((i14 - i24) / 2.0f) + 0.5f));
            }
            if (i15 > 0) {
                float f16 = i24 - i14;
                int i35 = (int) ((f16 / i15) + 0.5f);
                int i36 = 0;
                int i37 = 0;
                while (i36 < size) {
                    WidgetRun widgetRun2 = this.widgets.get(i36);
                    int i38 = i34;
                    if (widgetRun2.widget.getVisibility() != 8 && widgetRun2.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        DimensionDependency dimensionDependency2 = widgetRun2.dimension;
                        if (dimensionDependency2.resolved) {
                            f14 = f16;
                            i19 = i35;
                            i23 = i36;
                            i37 = i37;
                        } else {
                            int i39 = f12 > f11 ? (int) (((widgetRun2.widget.mWeight[this.orientation] * f16) / f12) + 0.5f) : i35;
                            f14 = f16;
                            if (this.orientation == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.widget;
                                i19 = i35;
                                i21 = constraintWidget.mMatchConstraintMaxWidth;
                                i22 = constraintWidget.mMatchConstraintMinWidth;
                            } else {
                                i19 = i35;
                                ConstraintWidget constraintWidget2 = widgetRun2.widget;
                                i21 = constraintWidget2.mMatchConstraintMaxHeight;
                                i22 = constraintWidget2.mMatchConstraintMinHeight;
                            }
                            i23 = i36;
                            int i41 = i37;
                            int iMax = Math.max(i22, widgetRun2.matchConstraintsType == 1 ? Math.min(i39, dimensionDependency2.wrapValue) : i39);
                            if (i21 > 0) {
                                iMax = Math.min(i21, iMax);
                            }
                            if (iMax != i39) {
                                i37 = i41 + 1;
                                i39 = iMax;
                            } else {
                                i37 = i41;
                            }
                            widgetRun2.dimension.resolve(i39);
                        }
                    }
                    i36 = i23 + 1;
                    i34 = i38;
                    f16 = f14;
                    i35 = i19;
                }
                i16 = i34;
                int i42 = i37;
                f13 = 0.5f;
                if (i42 > 0) {
                    i15 -= i42;
                    i14 = 0;
                    for (int i43 = 0; i43 < size; i43++) {
                        WidgetRun widgetRun3 = this.widgets.get(i43);
                        if (widgetRun3.widget.getVisibility() != 8) {
                            if (i43 > 0 && i43 >= i25) {
                                i14 += widgetRun3.start.margin;
                            }
                            i14 += widgetRun3.dimension.value;
                            if (i43 < i26 && i43 < i11) {
                                i14 += -widgetRun3.end.margin;
                            }
                        }
                    }
                }
                i18 = 2;
                if (this.chainStyle == 2 && i42 == 0) {
                    i17 = 0;
                    this.chainStyle = 0;
                } else {
                    i17 = 0;
                }
            } else {
                i16 = i34;
                i17 = 0;
                i18 = 2;
                f13 = 0.5f;
            }
            if (i14 > i24) {
                this.chainStyle = i18;
            }
            if (i13 > 0 && i15 == 0 && i25 == i11) {
                this.chainStyle = i18;
            }
            int i44 = this.chainStyle;
            if (i44 == 1) {
                int i45 = i13 > 1 ? (i24 - i14) / (i13 - 1) : i13 == 1 ? (i24 - i14) / 2 : 0;
                if (i15 > 0) {
                    i45 = 0;
                }
                int i46 = i16;
                while (i17 < size) {
                    WidgetRun widgetRun4 = this.widgets.get(z11 ? size - (i17 + 1) : i17);
                    if (widgetRun4.widget.getVisibility() == 8) {
                        widgetRun4.start.resolve(i46);
                        widgetRun4.end.resolve(i46);
                    } else {
                        if (i17 > 0) {
                            i46 = z11 ? i46 - i45 : i46 + i45;
                        }
                        if (i17 > 0 && i17 >= i25) {
                            i46 = z11 ? i46 - widgetRun4.start.margin : i46 + widgetRun4.start.margin;
                        }
                        if (z11) {
                            widgetRun4.end.resolve(i46);
                        } else {
                            widgetRun4.start.resolve(i46);
                        }
                        DimensionDependency dimensionDependency3 = widgetRun4.dimension;
                        int i47 = dimensionDependency3.value;
                        if (widgetRun4.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.matchConstraintsType == 1) {
                            i47 = dimensionDependency3.wrapValue;
                        }
                        i46 = z11 ? i46 - i47 : i46 + i47;
                        if (z11) {
                            widgetRun4.start.resolve(i46);
                        } else {
                            widgetRun4.end.resolve(i46);
                        }
                        widgetRun4.resolved = true;
                        if (i17 < i26 && i17 < i11) {
                            i46 = z11 ? i46 - (-widgetRun4.end.margin) : i46 + (-widgetRun4.end.margin);
                        }
                    }
                    i17++;
                }
                return;
            }
            if (i44 == 0) {
                int i48 = (i24 - i14) / (i13 + 1);
                if (i15 > 0) {
                    i48 = 0;
                }
                int i49 = i16;
                while (i17 < size) {
                    WidgetRun widgetRun5 = this.widgets.get(z11 ? size - (i17 + 1) : i17);
                    if (widgetRun5.widget.getVisibility() == 8) {
                        widgetRun5.start.resolve(i49);
                        widgetRun5.end.resolve(i49);
                    } else {
                        int i51 = z11 ? i49 - i48 : i49 + i48;
                        if (i17 > 0 && i17 >= i25) {
                            i51 = z11 ? i51 - widgetRun5.start.margin : i51 + widgetRun5.start.margin;
                        }
                        if (z11) {
                            widgetRun5.end.resolve(i51);
                        } else {
                            widgetRun5.start.resolve(i51);
                        }
                        DimensionDependency dimensionDependency4 = widgetRun5.dimension;
                        int iMin = dimensionDependency4.value;
                        if (widgetRun5.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.matchConstraintsType == 1) {
                            iMin = Math.min(iMin, dimensionDependency4.wrapValue);
                        }
                        i49 = z11 ? i51 - iMin : i51 + iMin;
                        if (z11) {
                            widgetRun5.start.resolve(i49);
                        } else {
                            widgetRun5.end.resolve(i49);
                        }
                        if (i17 < i26 && i17 < i11) {
                            i49 = z11 ? i49 - (-widgetRun5.end.margin) : i49 + (-widgetRun5.end.margin);
                        }
                    }
                    i17++;
                }
                return;
            }
            if (i44 == 2) {
                float horizontalBiasPercent = this.orientation == 0 ? this.widget.getHorizontalBiasPercent() : this.widget.getVerticalBiasPercent();
                if (z11) {
                    horizontalBiasPercent = 1.0f - horizontalBiasPercent;
                }
                int i52 = (int) (((i24 - i14) * horizontalBiasPercent) + f13);
                if (i52 < 0 || i15 > 0) {
                    i52 = 0;
                }
                int i53 = z11 ? i16 - i52 : i16 + i52;
                while (i17 < size) {
                    WidgetRun widgetRun6 = this.widgets.get(z11 ? size - (i17 + 1) : i17);
                    if (widgetRun6.widget.getVisibility() == 8) {
                        widgetRun6.start.resolve(i53);
                        widgetRun6.end.resolve(i53);
                    } else {
                        if (i17 > 0 && i17 >= i25) {
                            i53 = z11 ? i53 - widgetRun6.start.margin : i53 + widgetRun6.start.margin;
                        }
                        if (z11) {
                            widgetRun6.end.resolve(i53);
                        } else {
                            widgetRun6.start.resolve(i53);
                        }
                        DimensionDependency dimensionDependency5 = widgetRun6.dimension;
                        int i54 = dimensionDependency5.value;
                        if (widgetRun6.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.matchConstraintsType == 1) {
                            i54 = dimensionDependency5.wrapValue;
                        }
                        i53 = z11 ? i53 - i54 : i53 + i54;
                        if (z11) {
                            widgetRun6.start.resolve(i53);
                        } else {
                            widgetRun6.end.resolve(i53);
                        }
                        if (i17 < i26 && i17 < i11) {
                            i53 = z11 ? i53 - (-widgetRun6.end.margin) : i53 + (-widgetRun6.end.margin);
                        }
                    }
                    i17++;
                }
            }
        }
    }

    public ChainRun(ConstraintWidget constraintWidget, int i11) {
        super(constraintWidget);
        this.widgets = new ArrayList<>();
        this.orientation = i11;
        build();
    }
}
