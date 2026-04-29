package com.chaoxing.mobile.downloadspecial;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChapterDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: e */
    public static final int f41531e = 0;

    /* renamed from: f */
    public static final int f41532f = 1;

    /* renamed from: a */
    public Paint f41533a;

    /* renamed from: b */
    public int f41534b;

    /* renamed from: c */
    public int f41535c;

    /* renamed from: d */
    public int f41536d;

    public ChapterDecoration() {
        this(1);
    }

    public ChapterDecoration(int orientation) {
        this.f41534b = orientation;
        this.f41533a = new Paint();
    }

    /* renamed from: a */
    public void m46537a(int color) {
        this.f41535c = color;
        this.f41533a.setColor(color);
    }

    /* renamed from: b */
    public void m46538b(int size) {
        this.f41536d = size;
    }

    private void drawHorizontal(Canvas c11, RecyclerView parent) {
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            c11.drawRect(paddingLeft, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin, width, this.f41536d + r4, this.f41533a);
        }
    }

    private void drawVertical(Canvas c11, RecyclerView parent) {
        int paddingTop = parent.getPaddingTop();
        int height = parent.getHeight() - parent.getPaddingBottom();
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            c11.drawRect(childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin, paddingTop, this.f41536d + r4, height, this.f41533a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        super.onDrawOver(c11, parent, state);
        if (this.f41534b == 1) {
            drawHorizontal(c11, parent);
        } else {
            drawVertical(c11, parent);
        }
    }
}
