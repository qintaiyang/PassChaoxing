package com.chaoxing.imageeditlibrary.watermark.p214ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CircleView extends View {

    /* renamed from: a */
    public Paint f24504a;

    /* renamed from: b */
    public Paint f24505b;

    /* renamed from: c */
    public String f24506c;

    public CircleView(Context context) {
        this(context, null);
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m28575a() {
        Paint paint = new Paint();
        this.f24504a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f24504a.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f24505b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f24505b.setColor(Color.parseColor("#999999"));
        this.f24505b.setStrokeWidth(1.0f);
        this.f24505b.setAntiAlias(true);
    }

    /* renamed from: b */
    public final boolean m28576b(String str) {
        return "#FFFFFF".equalsIgnoreCase(str) || "#FFFFFFFF".equalsIgnoreCase(str);
    }

    public void setColor(String str) {
        this.f24506c = str;
        this.f24504a.setColor(Color.parseColor(str));
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m28575a();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isSelected() || m28576b(this.f24506c)) {
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - 1.0f, this.f24505b);
        }
        if (isSelected()) {
            if (m28576b(this.f24506c)) {
                canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 4.0f, this.f24505b);
                return;
            } else {
                canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 4.0f, this.f24504a);
                return;
            }
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - 1.0f, this.f24504a);
    }
}
