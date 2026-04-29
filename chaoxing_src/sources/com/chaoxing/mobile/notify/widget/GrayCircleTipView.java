package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GrayCircleTipView extends AppCompatTextView {

    /* renamed from: a */
    public Paint f72120a;

    public GrayCircleTipView(Context context) {
        super(context);
        m77508e();
    }

    /* renamed from: e */
    private void m77508e() {
        Paint paint = new Paint();
        this.f72120a = paint;
        paint.setColor(-4144960);
        this.f72120a.setAntiAlias(true);
        this.f72120a.setStyle(Paint.Style.FILL);
    }

    public GrayCircleTipView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m77508e();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (int) C6514d.m23592a(getContext(), 8.0f), this.f72120a);
        super.onDraw(canvas);
    }
}
