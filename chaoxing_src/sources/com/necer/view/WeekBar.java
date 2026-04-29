package com.necer.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.necer.C29087R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WeekBar extends AppCompatTextView {

    /* renamed from: a */
    public String[] f109738a;

    /* renamed from: b */
    public int f109739b;

    /* renamed from: c */
    public TextPaint f109740c;

    public WeekBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f109738a = new String[]{"日", "一", "二", "三", "四", "五", "六"};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C29087R.styleable.NCalendar);
        this.f109739b = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_firstDayOfWeek, 300);
        typedArrayObtainStyledAttributes.recycle();
        TextPaint paint = getPaint();
        this.f109740c = paint;
        paint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        int i11;
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int measuredWidth = (getMeasuredWidth() - paddingRight) - paddingLeft;
        int measuredHeight = (getMeasuredHeight() - paddingTop) - paddingBottom;
        int i12 = 0;
        while (i12 < this.f109738a.length) {
            String[] strArr = this.f109738a;
            int i13 = i12 + 1;
            Rect rect = new Rect(((i12 * measuredWidth) / strArr.length) + paddingLeft, paddingTop, ((i13 * measuredWidth) / strArr.length) + paddingLeft, paddingTop + measuredHeight);
            Paint.FontMetrics fontMetrics = this.f109740c.getFontMetrics();
            int iCenterY = (int) ((rect.centerY() - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f));
            if (this.f109739b == 301) {
                String[] strArr2 = this.f109738a;
                if (i13 > strArr2.length - 1) {
                    i11 = 0;
                } else {
                    i11 = i13;
                }
                str = strArr2[i11];
            } else {
                str = this.f109738a[i12];
            }
            canvas.drawText(str, rect.centerX(), iCenterY, this.f109740c);
            i12 = i13;
        }
    }
}
