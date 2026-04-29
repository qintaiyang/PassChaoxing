package com.toofifi.mobile.component.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CircleProgressView extends View {

    /* renamed from: a */
    public int f116651a;

    /* renamed from: b */
    public int f116652b;

    /* renamed from: c */
    public final RectF f116653c;

    /* renamed from: d */
    public final Paint f116654d;

    /* renamed from: e */
    public String f116655e;

    /* renamed from: f */
    public String f116656f;

    /* renamed from: g */
    public String f116657g;

    /* renamed from: h */
    public int f116658h;

    /* renamed from: i */
    public int f116659i;

    /* renamed from: j */
    public int f116660j;

    /* renamed from: k */
    public int f116661k;

    /* renamed from: l */
    public int f116662l;

    public int getMaxProgress() {
        return this.f116651a;
    }

    public String getmTxtHint1() {
        return this.f116655e;
    }

    public String getmTxtHint2() {
        return this.f116656f;
    }

    public void setMaxProgress(int i11) {
        this.f116651a = i11;
    }

    public void setProgress(int i11) {
        this.f116652b = i11;
        invalidate();
    }

    public void setProgressNotInUiThread(int i11) {
        this.f116652b = i11;
        postInvalidate();
    }

    public void setmTxtHint1(String str) {
        this.f116655e = str;
    }

    public void setmTxtHint2(String str) {
        this.f116656f = str;
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116651a = 100;
        this.f116652b = 0;
        this.f116657g = "秒";
        this.f116658h = -1;
        this.f116659i = Color.rgb(153, 153, 153);
        this.f116660j = Color.rgb(153, 153, 153);
        this.f116661k = Color.rgb(233, 233, 233);
        this.f116662l = -16711936;
        this.f116653c = new RectF();
        this.f116654d = new Paint();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iMin;
        int i11;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width != height) {
            iMin = Math.min(width, height);
            i11 = iMin;
        } else {
            iMin = width;
            i11 = height;
        }
        this.f116654d.setAntiAlias(true);
        this.f116654d.setColor(this.f116661k);
        canvas.drawColor(0);
        this.f116654d.setStrokeWidth(8.0f);
        this.f116654d.setStyle(Paint.Style.STROKE);
        RectF rectF = this.f116653c;
        rectF.left = 4.0f;
        rectF.top = 4.0f;
        rectF.right = iMin - 4;
        rectF.bottom = i11 - 4;
        canvas.drawArc(rectF, -90.0f, 360.0f, false, this.f116654d);
        this.f116654d.setColor(this.f116662l);
        canvas.drawArc(this.f116653c, -90.0f, (this.f116652b / this.f116651a) * 360.0f, false, this.f116654d);
        this.f116654d.setStrokeWidth(2.0f);
        String str = this.f116652b + this.f116657g;
        this.f116654d.setTextSize(i11 / 4);
        this.f116654d.setColor(this.f116658h);
        int iMeasureText = (int) this.f116654d.measureText(str, 0, str.length());
        Paint paint = this.f116654d;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        int i12 = iMin / 2;
        canvas.drawText(str, i12 - (iMeasureText / 2), (i11 / 2) + (r3 / 2), this.f116654d);
        if (!TextUtils.isEmpty(this.f116655e)) {
            this.f116654d.setStrokeWidth(2.0f);
            String str2 = this.f116655e;
            this.f116654d.setTextSize(i11 / 8);
            this.f116654d.setColor(this.f116659i);
            int iMeasureText2 = (int) this.f116654d.measureText(str2, 0, str2.length());
            this.f116654d.setStyle(style);
            canvas.drawText(str2, i12 - (iMeasureText2 / 2), r3 + (r4 / 2), this.f116654d);
        }
        if (!TextUtils.isEmpty(this.f116656f)) {
            this.f116654d.setStrokeWidth(2.0f);
            String str3 = this.f116656f;
            this.f116654d.setTextSize(i11 / 8);
            this.f116654d.setColor(this.f116660j);
            int iMeasureText3 = (int) this.f116654d.measureText(str3, 0, str3.length());
            this.f116654d.setStyle(style);
            canvas.drawText(str3, i12 - (iMeasureText3 / 2), ((i11 * 3) / 4) + (r2 / 2), this.f116654d);
        }
    }
}
