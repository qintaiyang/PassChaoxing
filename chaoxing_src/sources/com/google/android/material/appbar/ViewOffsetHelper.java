package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class ViewOffsetHelper {
    private int layoutLeft;
    private int layoutTop;
    private int offsetLeft;
    private int offsetTop;
    private final View view;
    private boolean verticalOffsetEnabled = true;
    private boolean horizontalOffsetEnabled = true;

    public void applyOffsets() {
        View view = this.view;
        ViewCompat.offsetTopAndBottom(view, this.offsetTop - (view.getTop() - this.layoutTop));
        View view2 = this.view;
        ViewCompat.offsetLeftAndRight(view2, this.offsetLeft - (view2.getLeft() - this.layoutLeft));
    }

    public int getLayoutLeft() {
        return this.layoutLeft;
    }

    public int getLayoutTop() {
        return this.layoutTop;
    }

    public int getLeftAndRightOffset() {
        return this.offsetLeft;
    }

    public int getTopAndBottomOffset() {
        return this.offsetTop;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.horizontalOffsetEnabled;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.verticalOffsetEnabled;
    }

    public void onViewLayout() {
        this.layoutTop = this.view.getTop();
        this.layoutLeft = this.view.getLeft();
    }

    public void setHorizontalOffsetEnabled(boolean z11) {
        this.horizontalOffsetEnabled = z11;
    }

    public boolean setLeftAndRightOffset(int i11) {
        if (!this.horizontalOffsetEnabled || this.offsetLeft == i11) {
            return false;
        }
        this.offsetLeft = i11;
        applyOffsets();
        return true;
    }

    public boolean setTopAndBottomOffset(int i11) {
        if (!this.verticalOffsetEnabled || this.offsetTop == i11) {
            return false;
        }
        this.offsetTop = i11;
        applyOffsets();
        return true;
    }

    public void setVerticalOffsetEnabled(boolean z11) {
        this.verticalOffsetEnabled = z11;
    }

    public ViewOffsetHelper(View view) {
        this.view = view;
    }
}
