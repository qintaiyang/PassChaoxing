package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudTextView extends TextView {

    /* renamed from: a */
    public int f34913a;

    /* renamed from: b */
    public int f34914b;

    /* renamed from: c */
    public final boolean m39261c(String line) {
        return (line == null || line.length() == 0 || line.charAt(line.length() - 1) == '\n') ? false : true;
    }

    public CloudTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public final void m39259a(Canvas Canvas, int lineStart, String line, float lineWidth) {
        float desiredWidth = 0.0f;
        if (m39260b(lineStart, line)) {
            Canvas.drawText("  ", 0.0f, this.f34913a, getPaint());
            desiredWidth = 0.0f + Layout.getDesiredWidth("  ", getPaint());
            line = line.substring(3);
        }
        int length = line.length() - 1;
        int i11 = 2;
        if (line.length() > 2 && line.charAt(0) == 12288 && line.charAt(1) == 12288) {
            String strSubstring = line.substring(0, 2);
            float desiredWidth2 = Layout.getDesiredWidth(strSubstring, getPaint());
            Canvas.drawText(strSubstring, desiredWidth, this.f34913a, getPaint());
            desiredWidth += desiredWidth2;
        } else {
            i11 = 0;
        }
        float f11 = (this.f34914b - lineWidth) / length;
        while (i11 < line.length()) {
            String strValueOf = String.valueOf(line.charAt(i11));
            float desiredWidth3 = Layout.getDesiredWidth(strValueOf, getPaint());
            Canvas.drawText(strValueOf, desiredWidth, this.f34913a, getPaint());
            desiredWidth += desiredWidth3 + f11;
            i11++;
        }
    }

    /* renamed from: b */
    public final boolean m39260b(int lineStart, String line) {
        if (line.length() <= 3 || line.charAt(0) != ' ' || line.charAt(1) != ' ') {
            return false;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas Canvas) {
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.drawableState = getDrawableState();
        this.f34914b = getMeasuredWidth();
        String string = getText().toString();
        this.f34913a = 0;
        this.f34913a = (int) (0 + getTextSize());
        Layout layout = getLayout();
        if (layout != null) {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            int iCeil = (int) ((((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent)) * layout.getSpacingMultiplier()) + layout.getSpacingAdd());
            for (int i11 = 0; i11 < layout.getLineCount(); i11++) {
                int lineStart = layout.getLineStart(i11);
                int lineEnd = layout.getLineEnd(i11);
                float desiredWidth = Layout.getDesiredWidth(string, lineStart, lineEnd, getPaint());
                String strSubstring = string.substring(lineStart, lineEnd);
                if (i11 < layout.getLineCount() - 1) {
                    if (m39261c(strSubstring)) {
                        m39259a(Canvas, lineStart, strSubstring, desiredWidth);
                    } else {
                        Canvas.drawText(strSubstring, 0.0f, this.f34913a, paint);
                    }
                } else {
                    Canvas.drawText(strSubstring, 0.0f, this.f34913a, paint);
                }
                this.f34913a += iCeil;
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
    }
}
