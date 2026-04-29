package com.chaoxing.android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupImageView extends MaterialCardView {

    /* renamed from: a */
    public int f20040a;

    /* renamed from: b */
    public InterfaceC6516a f20041b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.widget.GroupImageView$a */
    public interface InterfaceC6516a {
        /* renamed from: a */
        void m23603a(@NonNull GroupImageView groupImageView, int i11);
    }

    public GroupImageView(Context context) {
        this(context, null);
    }

    public GroupImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        int childCount = getChildCount();
        if (childCount == 1) {
            View childAt = getChildAt(0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int i15 = marginLayoutParams.leftMargin + i11;
            int i16 = i12 + marginLayoutParams.topMargin;
            childAt.layout(i15, i16, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + i16);
            return;
        }
        if (childCount == 2) {
            View childAt2 = getChildAt(0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
            int i17 = marginLayoutParams2.leftMargin + i11;
            int i18 = i12 + marginLayoutParams2.topMargin;
            childAt2.layout(i17, i18, childAt2.getMeasuredWidth() + i17, childAt2.getMeasuredHeight() + i18);
            View childAt3 = getChildAt(1);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) childAt3.getLayoutParams();
            int right = childAt2.getRight() + marginLayoutParams2.rightMargin + marginLayoutParams3.leftMargin;
            int bottom = childAt2.getBottom() + marginLayoutParams2.bottomMargin + marginLayoutParams3.topMargin;
            childAt3.layout(right, bottom, childAt3.getMeasuredWidth() + right, childAt3.getMeasuredHeight() + bottom);
            return;
        }
        if (childCount == 3) {
            View childAt4 = getChildAt(0);
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) childAt4.getLayoutParams();
            int measuredWidth = (childAt4.getMeasuredWidth() / 2) + i11 + marginLayoutParams4.leftMargin;
            int i19 = i12 + marginLayoutParams4.topMargin;
            childAt4.layout(measuredWidth, i19, childAt4.getMeasuredWidth() + measuredWidth, childAt4.getMeasuredHeight() + i19);
            View childAt5 = getChildAt(1);
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) childAt5.getLayoutParams();
            int i21 = marginLayoutParams5.leftMargin + i11;
            int bottom2 = childAt4.getBottom() + marginLayoutParams4.bottomMargin + marginLayoutParams5.topMargin;
            childAt5.layout(i21, bottom2, childAt5.getMeasuredWidth() + i21, childAt5.getMeasuredHeight() + bottom2);
            View childAt6 = getChildAt(2);
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) childAt6.getLayoutParams();
            int right2 = childAt5.getRight() + marginLayoutParams5.rightMargin + marginLayoutParams6.leftMargin;
            int bottom3 = childAt4.getBottom() + marginLayoutParams4.bottomMargin + marginLayoutParams6.topMargin;
            childAt6.layout(right2, bottom3, childAt6.getMeasuredWidth() + right2, childAt6.getMeasuredHeight() + bottom3);
            return;
        }
        if (childCount >= 4) {
            View childAt7 = getChildAt(0);
            ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) childAt7.getLayoutParams();
            int i22 = marginLayoutParams7.leftMargin + i11;
            int i23 = i12 + marginLayoutParams7.topMargin;
            childAt7.layout(i22, i23, childAt7.getMeasuredWidth() + i22, childAt7.getMeasuredHeight() + i23);
            View childAt8 = getChildAt(1);
            ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) childAt8.getLayoutParams();
            int right3 = childAt7.getRight() + marginLayoutParams7.rightMargin + marginLayoutParams8.leftMargin;
            int i24 = i12 + marginLayoutParams8.topMargin;
            childAt8.layout(right3, i24, childAt8.getMeasuredWidth() + right3, childAt8.getMeasuredHeight() + i24);
            View childAt9 = getChildAt(2);
            ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) childAt9.getLayoutParams();
            int i25 = marginLayoutParams9.leftMargin + i11;
            int bottom4 = childAt7.getBottom() + marginLayoutParams7.bottomMargin + marginLayoutParams9.topMargin;
            childAt9.layout(i25, bottom4, childAt9.getMeasuredWidth() + i25, childAt9.getMeasuredHeight() + bottom4);
            View childAt10 = getChildAt(3);
            ViewGroup.MarginLayoutParams marginLayoutParams10 = (ViewGroup.MarginLayoutParams) childAt10.getLayoutParams();
            int right4 = childAt9.getRight() + marginLayoutParams9.rightMargin + marginLayoutParams10.leftMargin;
            int bottom5 = childAt8.getBottom() + marginLayoutParams8.bottomMargin + marginLayoutParams10.topMargin;
            childAt10.layout(right4, bottom5, childAt10.getMeasuredWidth() + right4, childAt10.getMeasuredHeight() + bottom5);
            for (int i26 = 4; i26 < childCount; i26++) {
                View childAt11 = getChildAt(i26);
                childAt11.layout(i13, i14, childAt11.getMeasuredWidth() + i13, childAt11.getMeasuredHeight() + i14);
            }
        }
    }

    public void setGroupResources(@Nullable InterfaceC6516a interfaceC6516a) {
        this.f20041b = interfaceC6516a;
        if (interfaceC6516a != null) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                interfaceC6516a.m23603a(this, i11);
            }
        }
    }

    public void setGroupSize(int i11) {
        this.f20040a = i11;
        if (i11 > 4) {
            i11 = 4;
        }
        removeAllViews();
        if (i11 == 1) {
            ShapeableImageView shapeableImageView = new ShapeableImageView(getContext());
            shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            shapeableImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            addView(shapeableImageView);
            return;
        }
        if (i11 == 2) {
            ShapeableImageView shapeableImageView2 = new ShapeableImageView(getContext());
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            shapeableImageView2.setScaleType(scaleType);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 1;
            shapeableImageView2.setLayoutParams(layoutParams);
            addView(shapeableImageView2);
            ShapeableImageView shapeableImageView3 = new ShapeableImageView(getContext());
            shapeableImageView3.setScaleType(scaleType);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 1;
            shapeableImageView3.setLayoutParams(layoutParams2);
            addView(shapeableImageView3);
            return;
        }
        if (i11 == 3) {
            ShapeableImageView shapeableImageView4 = new ShapeableImageView(getContext());
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
            shapeableImageView4.setScaleType(scaleType2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = 1;
            shapeableImageView4.setLayoutParams(layoutParams3);
            addView(shapeableImageView4);
            ShapeableImageView shapeableImageView5 = new ShapeableImageView(getContext());
            shapeableImageView5.setScaleType(scaleType2);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = 1;
            shapeableImageView5.setLayoutParams(layoutParams4);
            addView(shapeableImageView5);
            ShapeableImageView shapeableImageView6 = new ShapeableImageView(getContext());
            shapeableImageView6.setScaleType(scaleType2);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = 1;
            shapeableImageView6.setLayoutParams(layoutParams5);
            addView(shapeableImageView6);
            return;
        }
        if (i11 >= 4) {
            ShapeableImageView shapeableImageView7 = new ShapeableImageView(getContext());
            ImageView.ScaleType scaleType3 = ImageView.ScaleType.CENTER_CROP;
            shapeableImageView7.setScaleType(scaleType3);
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 1;
            shapeableImageView7.setLayoutParams(layoutParams6);
            addView(shapeableImageView7);
            ShapeableImageView shapeableImageView8 = new ShapeableImageView(getContext());
            shapeableImageView8.setScaleType(scaleType3);
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin = 1;
            shapeableImageView8.setLayoutParams(layoutParams7);
            addView(shapeableImageView8);
            ShapeableImageView shapeableImageView9 = new ShapeableImageView(getContext());
            shapeableImageView9.setScaleType(scaleType3);
            FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = 1;
            shapeableImageView9.setLayoutParams(layoutParams8);
            addView(shapeableImageView9);
            ShapeableImageView shapeableImageView10 = new ShapeableImageView(getContext());
            shapeableImageView10.setScaleType(scaleType3);
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = 1;
            shapeableImageView10.setLayoutParams(layoutParams9);
            addView(shapeableImageView10);
        }
    }

    public GroupImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @NonNull
    /* renamed from: a */
    public ImageView m23602a(int i11) {
        int childCount = getChildCount();
        if (i11 >= 0 && i11 < childCount) {
            return (ImageView) getChildAt(i11);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.material.card.MaterialCardView, androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int iMax = Math.max(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        int childCount = getChildCount();
        if (childCount == 1) {
            View childAt = getChildAt(0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (iMax - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, (iMax - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824));
        } else {
            int i13 = iMax / 2;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt2 = getChildAt(i14);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (i13 - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, (i13 - marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin), 1073741824));
            }
        }
        setMeasuredDimension(iMax, iMax);
    }
}
