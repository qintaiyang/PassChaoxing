package com.chaoxing.aivoiceui.p176ui.learning.source;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5133d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningDashLineView extends View {

    /* renamed from: a */
    public float f16900a;

    /* renamed from: b */
    public float f16901b;

    /* renamed from: c */
    public float f16902c;

    /* renamed from: d */
    @ColorInt
    public int f16903d;

    /* renamed from: e */
    public int f16904e;

    /* renamed from: f */
    public boolean f16905f;

    /* renamed from: g */
    public Paint f16906g;

    public LearningDashLineView(Context context) {
        this(context, null);
    }

    public void setDashGap(int i9) {
        this.f16900a = i9;
    }

    public void setDashLength(int i9) {
        this.f16901b = i9;
    }

    public void setDashThickness(int i9) {
        this.f16902c = i9;
    }

    public LearningDashLineView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.f16904e == 0) {
            float height = getHeight() * 0.5f;
            canvas.drawLine(0.0f, height, getWidth(), height, this.f16906g);
        } else {
            float width = getWidth() * 0.5f;
            canvas.drawLine(width, 0.0f, width, this.f16905f ? getHeight() / 2.0f : getHeight(), this.f16906g);
        }
    }

    public void setDashColor(int i9) {
        this.f16903d = i9;
    }

    public void setHalf(boolean z9) {
        this.f16905f = z9;
    }

    public void setOrientation(int i9) {
        this.f16904e = i9;
    }

    public void setPaint(Paint paint) {
        this.f16906g = paint;
    }

    public LearningDashLineView(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18548a();
    }

    /* renamed from: a */
    public final void m18548a() {
        this.f16900a = C5133d.m15540a(getContext(), 3.0f);
        this.f16901b = C5133d.m15540a(getContext(), 3.0f);
        this.f16902c = 1.0f;
        this.f16903d = -6710887;
        Paint paint = new Paint();
        this.f16906g = paint;
        paint.setAntiAlias(true);
        this.f16906g.setColor(this.f16903d);
        this.f16906g.setStyle(Paint.Style.STROKE);
        this.f16906g.setStrokeWidth(this.f16902c);
        this.f16906g.setPathEffect(new DashPathEffect(new float[]{this.f16900a, this.f16901b}, 0.0f));
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 == i11 && i10 == i12) {
            return;
        }
        invalidate();
    }
}
