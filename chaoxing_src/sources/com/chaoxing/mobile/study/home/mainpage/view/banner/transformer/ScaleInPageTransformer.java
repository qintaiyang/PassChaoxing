package com.chaoxing.mobile.study.home.mainpage.view.banner.transformer;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScaleInPageTransformer implements ViewPager2.PageTransformer {

    /* renamed from: a */
    public final float f82330a;

    /* renamed from: b */
    public final float f82331b;

    /* renamed from: b */
    public final void m88939b(View view, float radius) {
        if (view instanceof ShapeableImageView) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) view;
            shapeableImageView.setShapeAppearanceModel(shapeableImageView.getShapeAppearanceModel().toBuilder().setAllCornerSizes(radius).build());
        }
    }

    public ScaleInPageTransformer(float minScale, float cornerRadius) {
        this.f82330a = minScale;
        this.f82331b = cornerRadius;
    }

    /* renamed from: a */
    public final ViewPager2 m88938a(@NonNull View page) {
        ViewParent parent = page.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        return null;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(@NonNull View view, float position) {
        ViewPager2 viewPager2M88938a = m88938a(view);
        if (viewPager2M88938a == null) {
            return;
        }
        float paddingLeft = viewPager2M88938a.getPaddingLeft();
        float measuredWidth = position - (paddingLeft / ((viewPager2M88938a.getMeasuredWidth() - paddingLeft) - viewPager2M88938a.getPaddingRight()));
        float width = view.getWidth();
        float f11 = this.f82330a;
        float f12 = ((1.0f - f11) * width) / 2.0f;
        if (measuredWidth <= -1.0f) {
            view.setTranslationX(f12);
            view.setScaleX(this.f82330a);
            view.setScaleY(this.f82330a);
            m88939b(view, 0.0f);
            return;
        }
        double d11 = measuredWidth;
        if (d11 <= 1.0d) {
            float fAbs = (1.0f - f11) * Math.abs(1.0f - Math.abs(measuredWidth));
            float f13 = (-f12) * measuredWidth;
            if (d11 <= -0.5d) {
                view.setTranslationX(f13 + (Math.abs(Math.abs(measuredWidth) - 0.5f) / 0.5f));
                m88939b(view, 0.0f);
            } else if (measuredWidth > 0.0f && d11 >= 0.5d) {
                view.setTranslationX(f13 - (Math.abs(Math.abs(measuredWidth) - 0.5f) / 0.5f));
                m88939b(view, 0.0f);
            } else {
                view.setTranslationX(f13);
                m88939b(view, this.f82331b);
            }
            view.setScaleX(this.f82330a + fAbs);
            view.setScaleY(fAbs + this.f82330a);
            return;
        }
        view.setScaleX(f11);
        view.setScaleY(this.f82330a);
        view.setTranslationX(-f12);
        m88939b(view, 0.0f);
    }
}
