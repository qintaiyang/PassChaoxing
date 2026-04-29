package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.mobile.fanya.view.WheelView;
import junit.framework.C35212b;
import p688jk.C35155a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeListItemView extends AppCompatTextView {

    /* renamed from: a */
    public int f72192a;

    public NoticeListItemView(Context context) {
        super(context);
        this.f72192a = 0;
    }

    /* renamed from: e */
    public void m77540e(Canvas canvas, float cx2, float cy2, float radius, int num, Paint circlePaint, TextPaint textPaint) {
        String str;
        if (num > 99) {
            str = "99+";
        } else {
            str = num + "";
        }
        canvas.drawCircle(cx2, cy2, radius, circlePaint);
        float desiredWidth = Layout.getDesiredWidth(str, textPaint);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, cx2 - (desiredWidth / 2.0f), (((-(fontMetrics.bottom + fontMetrics.top)) / 2.0f) + cy2) - (C35155a.m139510a(getContext(), 8.0f) / 16), textPaint);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        String strSubstring;
        if (this.f72192a <= 1) {
            super.onDraw(canvas);
            return;
        }
        String string = getText().toString();
        TextPaint paint = getPaint();
        float textSize = paint.getTextSize();
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        if (this.f72192a > 99) {
            textPaint.setTextSize(C35155a.m139510a(getContext(), 8.0f));
        } else {
            textPaint.setTextSize(C35155a.m139510a(getContext(), 10.0f));
        }
        Layout layout = getLayout();
        if (layout == null) {
            onPreDraw();
        }
        int lineCount = layout.getLineCount();
        float paddingLeft = getPaddingLeft();
        float desiredWidth = Layout.getDesiredWidth(C35212b.f133044f, getPaint());
        int i11 = lineCount > 1 ? 1 : 0;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor(WheelView.f45512z));
        paint2.setAntiAlias(true);
        float fM139510a = C35155a.m139510a(getContext(), 8.0f);
        float lineRight = layout.getLineRight(i11);
        if (lineCount == 1) {
            float width = getWidth() - layout.getLineWidth(i11);
            canvas.drawText(string, paddingLeft, textSize, paint);
            if (width < (fM139510a * 2.0f) + C35155a.m139510a(getContext(), 2.0f)) {
                m77540e(canvas, fM139510a, layout.getHeight() + (textSize / 2.0f), fM139510a, this.f72192a, paint2, textPaint);
                return;
            } else {
                m77540e(canvas, lineRight + C35155a.m139510a(getContext(), 2.0f) + fM139510a, (textSize / 2.0f) + (fM139510a / 4.0f), fM139510a, this.f72192a, paint2, textPaint);
                return;
            }
        }
        canvas.drawText(string.substring(layout.getLineStart(0), layout.getLineEnd(0)), paddingLeft, textSize, paint);
        float width2 = getWidth() - layout.getLineRight(i11);
        String strSubstring2 = string.substring(layout.getLineStart(i11), layout.getLineEnd(i11));
        float lineLeft = layout.getLineLeft(i11);
        if (lineCount == 2 && width2 > (fM139510a * 2.0f) + C35155a.m139510a(getContext(), 2.0f)) {
            canvas.drawText(strSubstring2, lineLeft, layout.getLineTop(i11) + textSize, paint);
            m77540e(canvas, lineRight + C35155a.m139510a(getContext(), 2.0f) + fM139510a, (textSize / 2.0f) + layout.getLineTop(i11) + (fM139510a / 4.0f), fM139510a, this.f72192a, paint2, textPaint);
            return;
        }
        float f11 = fM139510a * 2.0f;
        if (((getWidth() - f11) - C35155a.m139510a(getContext(), 2.0f)) - desiredWidth < lineRight) {
            strSubstring = strSubstring2;
            while ((getWidth() - f11) - desiredWidth < lineRight) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                lineRight = Layout.getDesiredWidth(strSubstring, getPaint());
            }
        } else {
            strSubstring = strSubstring2;
        }
        canvas.drawText(strSubstring + C35212b.f133044f, lineLeft, textSize + layout.getLineTop(i11), paint);
        m77540e(canvas, lineRight + fM139510a + desiredWidth, (textSize / 2.0f) + layout.getLineTop(i11) + (fM139510a / 4.0f), fM139510a, this.f72192a, paint2, textPaint);
    }

    public void setNum(int num) {
        this.f72192a = num;
    }

    public NoticeListItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72192a = 0;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getText() != null && this.f72192a > 1) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float desiredWidth = Layout.getDesiredWidth(getText(), getPaint());
            float f11 = measuredWidth;
            if (f11 > desiredWidth && f11 - desiredWidth < (C35155a.m139510a(getContext(), 8.0f) * 2) + C35155a.m139510a(getContext(), 2.0f)) {
                setMeasuredDimension(measuredWidth, measuredHeight * 2);
            }
        }
    }
}
