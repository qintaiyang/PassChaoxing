package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteEditText extends AppCompatEditText {

    /* renamed from: a */
    public Paint f89165a;

    /* renamed from: b */
    public boolean f89166b;

    public NoteEditText(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f89166b = true;
        m96490c();
    }

    /* renamed from: c */
    private void m96490c() {
        Paint paint = new Paint();
        this.f89165a = paint;
        paint.setColor(-16777216);
        this.f89165a.setStrokeWidth(1.0f);
    }

    public void setHasLine(boolean hasLine) {
        this.f89166b = hasLine;
        invalidate();
    }

    public void setLineColor(int color) {
        this.f89165a.setColor(color);
        invalidate();
    }

    /* renamed from: b */
    public void m96491b(Canvas canvas) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int scrollX = getScrollX() + getWidth();
        int height = (getHeight() + scrollY) - paddingBottom;
        int lineHeight = getLineHeight();
        for (int i11 = scrollY + (lineHeight - ((scrollY - paddingTop) % lineHeight)); i11 < height; i11 += lineHeight) {
            float f11 = i11;
            canvas.drawLine(0.0f, f11, scrollX, f11, this.f89165a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f89166b) {
            m96491b(canvas);
        }
    }

    public NoteEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f89166b = true;
        m96490c();
    }

    public NoteEditText(Context context) {
        super(context);
        this.f89166b = true;
        m96490c();
    }
}
