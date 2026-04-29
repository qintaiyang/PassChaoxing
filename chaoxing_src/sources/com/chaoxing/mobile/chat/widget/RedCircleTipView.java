package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RedCircleTipView extends TextView {

    /* renamed from: a */
    public Paint f34250a;

    public RedCircleTipView(Context context) {
        super(context);
        m38837a();
    }

    /* renamed from: a */
    public final void m38837a() {
        Paint paint = new Paint();
        this.f34250a = paint;
        paint.setColor(SupportMenu.CATEGORY_MASK);
        this.f34250a.setAntiAlias(true);
        this.f34250a.setStyle(Paint.Style.FILL);
    }

    public RedCircleTipView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38837a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (int) C6514d.m23592a(getContext(), 9.0f), this.f34250a);
        super.onDraw(canvas);
    }
}
