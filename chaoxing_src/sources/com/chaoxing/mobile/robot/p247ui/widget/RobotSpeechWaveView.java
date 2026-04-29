package com.chaoxing.mobile.robot.p247ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotSpeechWaveView extends View {

    /* renamed from: k */
    public static final int f80447k = 4;

    /* renamed from: l */
    public static final int f80448l = 10;

    /* renamed from: m */
    public static final int f80449m = 16;

    /* renamed from: a */
    public int f80450a;

    /* renamed from: b */
    public int f80451b;

    /* renamed from: c */
    public int f80452c;

    /* renamed from: d */
    public int f80453d;

    /* renamed from: e */
    public Paint f80454e;

    /* renamed from: f */
    public int f80455f;

    /* renamed from: g */
    public int f80456g;

    /* renamed from: h */
    public int[] f80457h;

    /* renamed from: i */
    public int f80458i;

    /* renamed from: j */
    public int f80459j;

    public RobotSpeechWaveView(Context context) {
        this(context, null);
    }

    public RobotSpeechWaveView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setValueInternal(int value) {
        int length = this.f80457h.length - 1;
        while (length > 0) {
            int[] iArr = this.f80457h;
            iArr[length] = iArr[length - 1];
            length--;
        }
        if (length == 0) {
            this.f80457h[length] = value;
        }
    }

    /* renamed from: b */
    public final int m86288b(int voice, int paddingVertical) {
        if (voice <= this.f80458i) {
            return this.f80452c;
        }
        if (voice >= this.f80459j) {
            return getHeight() - paddingVertical;
        }
        return this.f80452c + ((int) (((getHeight() - paddingVertical) - this.f80452c) * ((voice - r0) / (r1 - r0))));
    }

    /* renamed from: c */
    public void m86289c(int minValue, int maxValue) {
        if (minValue < 0 || maxValue < 0) {
            throw new IllegalArgumentException("minValue and maxValue must be >= 0");
        }
        if (minValue >= maxValue) {
            throw new IllegalArgumentException("minValue must be less than maxValue");
        }
        this.f80458i = minValue;
        this.f80459j = maxValue;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight() + paddingLeft;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (this.f80457h == null) {
            this.f80457h = new int[(getWidth() - paddingRight) / (this.f80451b + this.f80450a)];
        }
        if (this.f80452c >= getHeight() - paddingBottom) {
            this.f80452c = (getHeight() - paddingBottom) / 7;
        }
        if (this.f80453d != 0) {
            for (int length = this.f80457h.length - 1; length >= 0; length--) {
                int iM86288b = m86288b(this.f80457h[length], paddingBottom);
                int[] iArr = this.f80457h;
                int length2 = ((iArr.length - length) * this.f80451b) + paddingLeft;
                int length3 = (iArr.length - length) - 1;
                int i11 = this.f80450a;
                int i12 = length2 + (length3 * i11) + (i11 / 2);
                float f11 = i12;
                canvas.drawLine(f11, (((getHeight() - paddingBottom) - iM86288b) / 2) + paddingTop, f11, iM86288b + r6, this.f80454e);
            }
            return;
        }
        int i13 = 0;
        while (true) {
            int[] iArr2 = this.f80457h;
            if (i13 >= iArr2.length) {
                return;
            }
            int iM86288b2 = m86288b(iArr2[i13], paddingBottom);
            int i14 = i13 + 1;
            int i15 = (this.f80451b * i14) + paddingLeft;
            int i16 = this.f80450a;
            int i17 = i15 + (i13 * i16) + (i16 / 2);
            float f12 = i17;
            canvas.drawLine(f12, (((getHeight() - paddingBottom) - iM86288b2) / 2) + paddingTop, f12, iM86288b2 + r3, this.f80454e);
            i13 = i14;
        }
    }

    public void setValue(int value) {
        if (this.f80457h == null) {
            return;
        }
        int i11 = this.f80458i;
        if (value < i11) {
            value = i11;
        }
        int i12 = this.f80459j;
        if (value > i12) {
            value = i12;
        }
        setValueInternal(value);
        postInvalidate();
    }

    public RobotSpeechWaveView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f80458i = 0;
        this.f80459j = 30;
        m86287a(attrs);
    }

    /* renamed from: a */
    public final void m86287a(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C8207R.styleable.RobotSpeechWaveView);
        int color = typedArrayObtainStyledAttributes.getColor(C8207R.styleable.RobotSpeechWaveView_lineColor, Color.parseColor("#4b4f57"));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotSpeechWaveView_lineWidth, 4);
        this.f80450a = dimensionPixelSize;
        if (dimensionPixelSize <= 0) {
            this.f80450a = 4;
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotSpeechWaveView_lineSpace, 10);
        this.f80451b = dimensionPixelSize2;
        if (dimensionPixelSize2 <= 0) {
            this.f80451b = 10;
        }
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotSpeechWaveView_lineMinHeight, 16);
        this.f80452c = dimensionPixelSize3;
        if (dimensionPixelSize3 <= 0) {
            this.f80452c = 16;
        }
        this.f80453d = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RobotSpeechWaveView_waveOrientation, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f80454e = paint;
        paint.setAntiAlias(true);
        this.f80454e.setStrokeWidth(this.f80450a);
        this.f80454e.setColor(color);
        this.f80455f = (int) C6514d.m23592a(getContext(), 128.0f);
        this.f80456g = (int) C6514d.m23592a(getContext(), 28.0f);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(this.f80455f, this.f80456g);
            return;
        }
        if (mode == Integer.MIN_VALUE) {
            setMeasuredDimension(this.f80455f, size2);
        } else if (mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(size, this.f80456g);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}
