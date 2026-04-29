package com.chaoxing.reader.note;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.EditText;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteEditText extends EditText {

    /* renamed from: a */
    public Paint f88510a;

    /* renamed from: b */
    public boolean f88511b;

    public NoteEditText(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f88511b = true;
        m95902b();
    }

    /* renamed from: b */
    public final void m95902b() {
        Paint paint = new Paint();
        this.f88510a = paint;
        paint.setColor(-16777216);
        this.f88510a.setStrokeWidth(1.0f);
    }

    public void setHasLine(boolean hasLine) {
        this.f88511b = hasLine;
        invalidate();
    }

    public void setLineColor(int color) {
        this.f88510a.setColor(color);
        invalidate();
    }

    /* renamed from: a */
    public void m95901a(Canvas canvas) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int scrollX = getScrollX() + getWidth();
        int height = (getHeight() + scrollY) - paddingBottom;
        int lineHeight = getLineHeight();
        for (int i11 = scrollY + (lineHeight - ((scrollY - paddingTop) % lineHeight)); i11 < height; i11 += lineHeight) {
            float f11 = i11;
            canvas.drawLine(0.0f, f11, scrollX, f11, this.f88510a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f88511b) {
            m95901a(canvas);
        }
    }

    public NoteEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f88511b = true;
        m95902b();
    }

    public NoteEditText(Context context) {
        super(context);
        this.f88511b = true;
        m95902b();
    }
}
