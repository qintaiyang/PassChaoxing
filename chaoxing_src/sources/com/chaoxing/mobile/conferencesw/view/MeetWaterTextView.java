package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetWaterTextView extends AppCompatTextView {

    /* renamed from: a */
    public TextPaint f38775a;

    /* renamed from: b */
    public int f38776b;

    /* renamed from: c */
    public int f38777c;

    public MeetWaterTextView(Context context) {
        super(context);
        this.f38776b = 2;
        this.f38777c = 335544320;
    }

    public int getStrokeColor() {
        return this.f38777c;
    }

    public int getStrokeWidth() {
        return this.f38776b;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f38775a == null) {
            this.f38775a = new TextPaint();
        }
        TextPaint paint = getPaint();
        this.f38775a.setTextSize(paint.getTextSize());
        this.f38775a.setTypeface(paint.getTypeface());
        this.f38775a.setFlags(paint.getFlags());
        this.f38775a.setAlpha(paint.getAlpha());
        this.f38775a.setStyle(Paint.Style.STROKE);
        this.f38775a.setColor(getStrokeColor());
        this.f38775a.setStrokeWidth(getStrokeWidth());
        String string = getText().toString();
        canvas.drawText(string, (getWidth() - this.f38775a.measureText(string)) / 2.0f, getBaseline(), this.f38775a);
        super.onDraw(canvas);
    }

    public void setStrokeColor(int strokeColor) {
        this.f38777c = strokeColor;
    }

    public void setStrokeWidth(int strokeWidth) {
        this.f38776b = strokeWidth;
    }

    /* renamed from: e */
    public float m43770e(String text) {
        return Layout.getDesiredWidth(text, getPaint());
    }

    public MeetWaterTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38776b = 2;
        this.f38777c = 335544320;
    }

    public MeetWaterTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38776b = 2;
        this.f38777c = 335544320;
    }
}
