package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FontSizeSelectView extends View {
    private static final int DEFAULT_HEIGHT = 24;
    private static final int DIVIDER_LINE_COUNT = 6;
    private int bgColor;
    private float centerY;
    private float mDividerLineLeft;
    private int mFontLevel;
    private float mHeight;
    private float mLeft;
    private float mLineWidth;
    private FontSizeChangeListener mOnFontSizeChangeListener;
    private float margin;
    private Bitmap thumbBitmap;
    private float thumbHeight;
    private float thumbWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface FontSizeChangeListener {
        void onFontSizeChange(int level);
    }

    public FontSizeSelectView(Context context) {
        this(context, null);
    }

    public void setAccuracyThumbPosition(int level) {
        if (level == -1) {
            this.mLeft = 0.0f;
        } else if (level == 0) {
            this.mLeft = this.margin;
        } else if (level == 1) {
            this.mLeft = this.margin * 2.0f;
        } else if (level == 2) {
            this.mLeft = this.margin * 3.0f;
        } else if (level == 4) {
            this.mLeft = this.margin * 4.0f;
        } else if (level == 7) {
            this.mLeft = this.margin * 5.0f;
        } else if (level == 10) {
            this.mLeft = this.margin * 6.0f;
        }
        invalidate();
    }

    public FontSizeSelectView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private float accuracyThumbPosition(float X) {
        if ((X >= 0.0f && X <= this.margin / 2.0f) || X < 0.0f) {
            return 0.0f;
        }
        float f11 = this.margin;
        if ((X > f11 / 2.0f && X <= f11) || (X > f11 && X <= f11 * 1.5d)) {
            return f11;
        }
        double d11 = X;
        return (d11 <= ((double) f11) * 1.5d || X > f11 * 2.0f) ? (X <= f11 * 2.0f || d11 > ((double) f11) * 2.5d) ? (d11 <= ((double) f11) * 2.5d || X > f11 * 3.0f) ? (X <= f11 * 3.0f || d11 > ((double) f11) * 3.5d) ? (d11 <= ((double) f11) * 3.5d || X > f11 * 4.0f) ? (X <= f11 * 4.0f || d11 > ((double) f11) * 4.5d) ? (d11 <= ((double) f11) * 4.5d || X > f11 * 5.0f) ? (X <= f11 * 5.0f || d11 > ((double) f11) * 5.5d) ? (d11 <= ((double) f11) * 5.5d || X > f11 * 6.0f) ? (X > f11 * 6.0f || X >= this.mLineWidth) ? f11 * 6.0f : X : f11 * 6.0f : f11 * 5.0f : f11 * 5.0f : f11 * 4.0f : f11 * 4.0f : f11 * 3.0f : f11 * 3.0f : f11 * 2.0f : f11 * 2.0f;
    }

    private void calculationThumbLeftRange(float X) {
        if (X <= this.mDividerLineLeft) {
            this.mLeft = 0.0f;
            return;
        }
        float f11 = this.mLineWidth;
        if (X >= f11) {
            this.mLeft = f11;
        } else {
            this.mLeft = X;
        }
    }

    private Paint createPaint() {
        Paint paint = new Paint(1);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(getResources().getColor(C25727R.color.thumb_white_color));
        paint.setDither(true);
        return paint;
    }

    public int getFontLevel() {
        float f11 = this.mLeft;
        if (f11 == 0.0f) {
            return -1;
        }
        float f12 = this.margin;
        if (f11 == f12) {
            return 0;
        }
        if (f11 == 2.0f * f12) {
            return 1;
        }
        if (f11 == 3.0f * f12) {
            return 2;
        }
        if (f11 == 4.0f * f12) {
            return 4;
        }
        if (f11 == 5.0f * f12) {
            return 7;
        }
        return f11 == f12 * 6.0f ? 10 : 1;
    }

    public void setFontLevel(int level) {
        this.mFontLevel = level;
    }

    public void setOnFontSizeChangeListener(FontSizeChangeListener fontSizeChangeListener) {
        this.mOnFontSizeChangeListener = fontSizeChangeListener;
    }

    public void setThumbBgColor(int color) {
        this.bgColor = color;
        invalidate();
    }

    public void setThumbBitmap(Bitmap bitmap) {
        this.thumbBitmap = bitmap;
    }

    public FontSizeSelectView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mFontLevel = -4;
        init();
    }

    private void drawBg(Canvas canvas) {
        Paint paintCreatePaint = createPaint();
        paintCreatePaint.setColor(this.bgColor);
        float f11 = this.thumbWidth;
        float f12 = this.centerY;
        canvas.drawRect(new RectF(f11 / 2.0f, f12 - 1.0f, this.mLineWidth + (f11 / 2.0f), f12 + 1.0f), paintCreatePaint);
    }

    private void drawDividerLine(Canvas canvas) {
        Paint paintCreatePaint = createPaint();
        paintCreatePaint.setColor(this.bgColor);
        paintCreatePaint.setStrokeWidth(3.0f);
        float f11 = this.centerY;
        float f12 = f11 - 4.0f;
        float f13 = f11 + 4.0f;
        for (int i11 = 0; i11 <= 6; i11++) {
            float f14 = this.mDividerLineLeft;
            float f15 = i11;
            float f16 = this.margin;
            canvas.drawLine((f15 * f16) + f14, f12, f14 + (f15 * f16), f13, paintCreatePaint);
        }
    }

    private void drawThumb(Canvas canvas) {
        Paint paintCreatePaint = createPaint();
        canvas.drawBitmap(this.thumbBitmap, this.mLeft, (this.mHeight - this.thumbHeight) / 2.0f, paintCreatePaint);
    }

    private void fingerUpAccuracyThumbPosition(float X) {
        this.mLeft = accuracyThumbPosition(X);
        FontSizeChangeListener fontSizeChangeListener = this.mOnFontSizeChangeListener;
        if (fontSizeChangeListener != null) {
            fontSizeChangeListener.onFontSizeChange(getFontLevel());
        }
    }

    private void init() {
        this.thumbBitmap = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.epub_white_thumb);
        this.thumbWidth = r0.getWidth();
        this.thumbHeight = this.thumbBitmap.getHeight();
        this.mLeft = 0.0f;
        this.mDividerLineLeft = this.thumbWidth / 2.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawBg(canvas);
        drawDividerLine(canvas);
        drawThumb(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) TypedValue.applyDimension(1, 24.0f, getContext().getResources().getDisplayMetrics()), 1073741824);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.mHeight = h11;
        float width = w11 - this.thumbBitmap.getWidth();
        this.mLineWidth = width;
        this.margin = width / 6.0f;
        this.centerY = this.mHeight / 2.0f;
        int i11 = this.mFontLevel;
        if (i11 != -4) {
            setAccuracyThumbPosition(i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction() & event.getActionMasked();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    calculationThumbLeftRange(event.getX());
                    invalidate();
                }
            } else {
                calculationThumbLeftRange(event.getX());
                fingerUpAccuracyThumbPosition(event.getX());
                invalidate();
            }
        } else {
            calculationThumbLeftRange(event.getX());
            invalidate();
        }
        return true;
    }
}
