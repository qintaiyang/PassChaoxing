package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetBlackBoardTextView extends AppCompatTextView {

    /* renamed from: a */
    public TextPaint f38707a;

    /* renamed from: b */
    public float f38708b;

    /* renamed from: c */
    public Bitmap f38709c;

    /* renamed from: d */
    public int f38710d;

    public MeetBlackBoardTextView(Context context) {
        super(context);
        this.f38708b = 1.0f;
        this.f38710d = -654311425;
        m43735i();
    }

    /* renamed from: e */
    public Bitmap m43731e() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f38709c.getWidth(), this.f38709c.getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(this.f38709c, 0.0f, 0.0f, new Paint(1));
        return bitmapCreateBitmap;
    }

    public int getStrokeColor() {
        return this.f38710d;
    }

    public float getStrokeWidth() {
        return this.f38708b;
    }

    /* renamed from: h */
    public Bitmap m43734h(Layout layout) {
        TextPaint paint = getPaint();
        String string = getText().toString();
        getBaseline();
        getPaddingLeft();
        int lineCount = layout.getLineCount();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float desiredWidth = Layout.getDesiredWidth(C35212b.f133044f, paint);
        int maxLines = getMaxLines();
        for (int i11 = 0; i11 < lineCount; i11++) {
            String strSubstring = string.substring(layout.getLineStart(i11), layout.getLineEnd(i11));
            if (strSubstring != null && strSubstring.length() != 0) {
                float lineLeft = layout.getLineLeft(i11);
                float lineBaseline = layout.getLineBaseline(i11);
                int i12 = maxLines - 1;
                if (i11 > i12) {
                    break;
                }
                if (i11 == i12) {
                    float desiredWidth2 = Layout.getDesiredWidth(strSubstring, paint);
                    if (desiredWidth2 <= getWidth()) {
                        canvas.drawText(strSubstring, lineLeft, lineBaseline, paint);
                    } else {
                        while (desiredWidth2 + desiredWidth > getWidth() && strSubstring != null && strSubstring.length() != 0) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                            desiredWidth2 = Layout.getDesiredWidth(strSubstring, paint);
                        }
                        canvas.drawText(strSubstring + C35212b.f133044f, lineLeft, lineBaseline, paint);
                    }
                } else {
                    canvas.drawText(strSubstring, lineLeft, lineBaseline, paint);
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public void setStrokeColor(int strokeColor) {
        this.f38710d = strokeColor;
    }

    public void setStrokeWidth(float strokeWidth) {
        this.f38708b = strokeWidth;
    }

    /* renamed from: f */
    public Bitmap m43732f(Layout layout) {
        String string = getText().toString();
        this.f38707a.getTextSize();
        getPaddingLeft();
        int lineCount = layout.getLineCount();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float desiredWidth = Layout.getDesiredWidth(C35212b.f133044f, this.f38707a);
        int maxLines = getMaxLines();
        for (int i11 = 0; i11 < lineCount; i11++) {
            String strSubstring = string.substring(layout.getLineStart(i11), layout.getLineEnd(i11));
            if (strSubstring != null && strSubstring.length() != 0) {
                float lineLeft = layout.getLineLeft(i11);
                float lineBaseline = layout.getLineBaseline(i11);
                int i12 = maxLines - 1;
                if (i11 > i12) {
                    break;
                }
                if (i11 == i12) {
                    float desiredWidth2 = Layout.getDesiredWidth(strSubstring, this.f38707a);
                    if (desiredWidth2 <= getWidth()) {
                        canvas.drawText(strSubstring, lineLeft, lineBaseline, this.f38707a);
                    } else {
                        while (desiredWidth2 + desiredWidth > getWidth() && strSubstring != null && strSubstring.length() != 0) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                            desiredWidth2 = Layout.getDesiredWidth(strSubstring, this.f38707a);
                        }
                        canvas.drawText(strSubstring + C35212b.f133044f, lineLeft, lineBaseline, this.f38707a);
                    }
                } else {
                    canvas.drawText(strSubstring, lineLeft, lineBaseline, this.f38707a);
                }
            }
        }
        return bitmapCreateBitmap;
    }

    /* renamed from: g */
    public void m43733g(Canvas canvas) {
        Layout layout = getLayout();
        if (layout != null) {
            TextPaint paint = getPaint();
            paint.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "font/FZYanSJW_Zhong.TTF"));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
            if (this.f38707a == null) {
                this.f38707a = new TextPaint();
            }
            this.f38707a.setTextSize(paint.getTextSize());
            this.f38707a.setTypeface(paint.getTypeface());
            this.f38707a.setFlags(paint.getFlags());
            this.f38707a.setAlpha(paint.getAlpha());
            this.f38707a.setStyle(Paint.Style.STROKE);
            this.f38707a.setColor(getStrokeColor());
            this.f38707a.setStrokeWidth(getStrokeWidth());
            Bitmap bitmapM43734h = m43734h(layout);
            Bitmap bitmapM43731e = m43731e();
            Bitmap bitmapM43732f = m43732f(layout);
            Paint paint2 = new Paint();
            paint2.setDither(true);
            paint2.setFilterBitmap(true);
            Paint paint3 = new Paint();
            paint3.setDither(true);
            paint3.setFilterBitmap(true);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmapM43734h, 0.0f, 0.0f, paint2);
            canvas.drawBitmap(bitmapM43731e, 0.0f, 0.0f, paint3);
            canvas.drawBitmap(bitmapM43732f, 0.0f, 0.0f, paint2);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    /* renamed from: i */
    public void m43735i() {
        this.f38709c = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.icon_lesson_online_black_board_title_bg);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (TextUtils.isEmpty(getText().toString())) {
            super.onDraw(canvas);
            return;
        }
        if (getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            if (getLayout() != null) {
                m43733g(canvas);
                return;
            } else {
                onPreDraw();
                m43733g(canvas);
                return;
            }
        }
        super.onDraw(canvas);
    }

    public MeetBlackBoardTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38708b = 1.0f;
        this.f38710d = -654311425;
        m43735i();
    }

    public MeetBlackBoardTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38708b = 1.0f;
        this.f38710d = -654311425;
        m43735i();
    }
}
