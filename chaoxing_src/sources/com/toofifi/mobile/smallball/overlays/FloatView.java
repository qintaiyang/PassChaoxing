package com.toofifi.mobile.smallball.overlays;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FloatView extends LinearLayout {

    /* renamed from: a */
    public GradientDrawable f116870a;

    public FloatView(Context context) {
        super(context);
        m124201a();
    }

    public FloatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m124201a();
    }

    @Override // android.view.View
    public GradientDrawable getBackground() {
        return this.f116870a;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        Exception exc;
        StringBuilder sb2;
        String str;
        try {
            super.onLayout(z11, i11, i12, i13, i14);
        } catch (IndexOutOfBoundsException e11) {
            exc = e11;
            sb2 = new StringBuilder();
            str = "IndexOutOfBoundsException when FloatView onLayout:";
            sb2.append(str);
            sb2.append(exc.toString());
            Log.e("FloatView", sb2.toString());
            exc.printStackTrace();
        } catch (Exception e12) {
            exc = e12;
            sb2 = new StringBuilder();
            str = "Exception when FloatView onLayout:";
            sb2.append(str);
            sb2.append(exc.toString());
            Log.e("FloatView", sb2.toString());
            exc.printStackTrace();
        }
    }

    public FloatView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m124201a();
    }

    /* renamed from: a */
    public final void m124201a() {
        GradientDrawable gradientDrawable = (GradientDrawable) getResources().getDrawable(C30454R.drawable.floatview_bg).mutate();
        this.f116870a = gradientDrawable;
        setBackgroundCompat(gradientDrawable);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @SuppressLint({"NewApi"})
    public void setBackgroundCompat(Drawable drawable) {
        setBackground(drawable);
    }
}
