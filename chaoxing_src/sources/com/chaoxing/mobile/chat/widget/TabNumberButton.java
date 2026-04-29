package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.widget.TabButton;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TabNumberButton extends TabButton {

    /* renamed from: c */
    public Paint f34277c;

    /* renamed from: d */
    public Paint f34278d;

    /* renamed from: e */
    public String f34279e;

    /* renamed from: f */
    public float f34280f;

    public TabNumberButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38849a();
    }

    /* renamed from: a */
    public final void m38849a() {
        Paint paint = new Paint();
        this.f34277c = paint;
        paint.setColor(SupportMenu.CATEGORY_MASK);
        this.f34277c.setAntiAlias(true);
        this.f34277c.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint paint2 = new Paint();
        this.f34278d = paint2;
        paint2.setColor(-1);
        this.f34278d.setAntiAlias(true);
        this.f34278d.setTextSize(C6514d.m23595d(getContext(), 10.0f));
        this.f34278d.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = this.f34278d.getFontMetrics();
        float f11 = fontMetrics.bottom;
        float f12 = fontMetrics.top;
        this.f34280f = ((f11 - f12) / 2.0f) + f12;
    }

    public void setNumText(String numText) {
        this.f34279e = numText;
        postInvalidate();
    }

    public TabNumberButton(Context context) {
        super(context);
        m38849a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!TextUtils.isEmpty(this.f34279e) && !"0".equals(this.f34279e)) {
            int width = getWidth();
            int iM23592a = (int) C6514d.m23592a(getContext(), 9.0f);
            int iMeasureText = (int) (((int) this.f34278d.measureText(this.f34279e)) + C6514d.m23592a(getContext(), 2.0f));
            int iM23592a2 = (int) ((width / 2) + C6514d.m23592a(getContext(), 7.0f));
            int iM23592a3 = (int) C6514d.m23592a(getContext(), 18.0f);
            if (iMeasureText <= iM23592a3) {
                iMeasureText = iM23592a3;
            }
            float f11 = iM23592a;
            canvas.drawRoundRect(new RectF(iM23592a2, 3.0f, iM23592a2 + iMeasureText, (iM23592a * 2) + 3), f11, f11, this.f34277c);
            canvas.drawText(this.f34279e, iM23592a2 + (iMeasureText / 2), (iM23592a + 2) - this.f34280f, this.f34278d);
        }
    }
}
