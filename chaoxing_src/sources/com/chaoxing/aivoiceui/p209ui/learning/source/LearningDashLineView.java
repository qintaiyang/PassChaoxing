package com.chaoxing.aivoiceui.p209ui.learning.source;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningDashLineView extends View {

    /* renamed from: a */
    public float f18627a;

    /* renamed from: b */
    public float f18628b;

    /* renamed from: c */
    public float f18629c;

    /* renamed from: d */
    @ColorInt
    public int f18630d;

    /* renamed from: e */
    public int f18631e;

    /* renamed from: f */
    public boolean f18632f;

    /* renamed from: g */
    public Paint f18633g;

    public LearningDashLineView(Context context) {
        this(context, null);
    }

    public void setDashGap(int i11) {
        this.f18627a = i11;
    }

    public void setDashLength(int i11) {
        this.f18628b = i11;
    }

    public void setDashThickness(int i11) {
        this.f18629c = i11;
    }

    public LearningDashLineView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.f18631e == 0) {
            float height = getHeight() * 0.5f;
            canvas.drawLine(0.0f, height, getWidth(), height, this.f18633g);
        } else {
            float width = getWidth() * 0.5f;
            canvas.drawLine(width, 0.0f, width, this.f18632f ? getHeight() / 2.0f : getHeight(), this.f18633g);
        }
    }

    public void setDashColor(int i11) {
        this.f18630d = i11;
    }

    public void setHalf(boolean z11) {
        this.f18632f = z11;
    }

    public void setOrientation(int i11) {
        this.f18631e = i11;
    }

    public void setPaint(Paint paint) {
        this.f18633g = paint;
    }

    public LearningDashLineView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21794a();
    }

    /* renamed from: a */
    public final void m21794a() {
        this.f18627a = C5659d.m18810a(getContext(), 3.0f);
        this.f18628b = C5659d.m18810a(getContext(), 3.0f);
        this.f18629c = 1.0f;
        this.f18630d = -6710887;
        Paint paint = new Paint();
        this.f18633g = paint;
        paint.setAntiAlias(true);
        this.f18633g.setColor(this.f18630d);
        this.f18633g.setStyle(Paint.Style.STROKE);
        this.f18633g.setStrokeWidth(this.f18629c);
        this.f18633g.setPathEffect(new DashPathEffect(new float[]{this.f18627a, this.f18628b}, 0.0f));
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 == i13 && i12 == i14) {
            return;
        }
        invalidate();
    }
}
