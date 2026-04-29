package com.chaoxing.reader.epub.widget;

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
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.util.FontUtil;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TextZoomLevelView extends View {

    /* renamed from: m */
    public static final int f88311m = 24;

    /* renamed from: n */
    public static final int f88312n = 6;

    /* renamed from: a */
    public float f88313a;

    /* renamed from: b */
    public float f88314b;

    /* renamed from: c */
    public float f88315c;

    /* renamed from: d */
    public float f88316d;

    /* renamed from: e */
    public float f88317e;

    /* renamed from: f */
    public float f88318f;

    /* renamed from: g */
    public Bitmap f88319g;

    /* renamed from: h */
    public float f88320h;

    /* renamed from: i */
    public float f88321i;

    /* renamed from: j */
    public int f88322j;

    /* renamed from: k */
    public int f88323k;

    /* renamed from: l */
    public InterfaceC23702a f88324l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.TextZoomLevelView$a */
    public interface InterfaceC23702a {
        /* renamed from: a */
        void mo94943a(int level);
    }

    public TextZoomLevelView(Context context) {
        this(context, null);
    }

    private void setAccuracyThumbPosition(int level) {
        int i11 = 0;
        while (true) {
            int[] iArr = FontUtil.f89524b;
            if (i11 >= iArr.length) {
                invalidate();
                return;
            } else {
                if (level == iArr[i11]) {
                    this.f88321i = i11 * this.f88313a;
                }
                i11++;
            }
        }
    }

    public TextZoomLevelView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final float m95753a(float X) {
        if ((X >= 0.0f && X <= this.f88313a / 2.0f) || X < 0.0f) {
            return 0.0f;
        }
        float f11 = this.f88313a;
        if ((X > f11 / 2.0f && X <= f11) || (X > f11 && X <= f11 * 1.5d)) {
            return f11;
        }
        double d11 = X;
        return (d11 <= ((double) f11) * 1.5d || X > f11 * 2.0f) ? (X <= f11 * 2.0f || d11 > ((double) f11) * 2.5d) ? (d11 <= ((double) f11) * 2.5d || X > f11 * 3.0f) ? (X <= f11 * 3.0f || d11 > ((double) f11) * 3.5d) ? (d11 <= ((double) f11) * 3.5d || X > f11 * 4.0f) ? (X <= f11 * 4.0f || d11 > ((double) f11) * 4.5d) ? (d11 <= ((double) f11) * 4.5d || X > f11 * 5.0f) ? (X <= f11 * 5.0f || d11 > ((double) f11) * 5.5d) ? (d11 <= ((double) f11) * 5.5d || X > f11 * 6.0f) ? (X > f11 * 6.0f || X >= this.f88316d) ? f11 * 6.0f : X : f11 * 6.0f : f11 * 5.0f : f11 * 5.0f : f11 * 4.0f : f11 * 4.0f : f11 * 3.0f : f11 * 3.0f : f11 * 2.0f : f11 * 2.0f;
    }

    /* renamed from: b */
    public final void m95754b(float X) {
        if (X <= this.f88320h) {
            this.f88321i = 0.0f;
            return;
        }
        float f11 = this.f88316d;
        if (X >= f11) {
            this.f88321i = f11;
        } else {
            this.f88321i = X;
        }
    }

    /* renamed from: c */
    public final Paint m95755c() {
        Paint paint = new Paint(1);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(getResources().getColor(C23502R.color.lib_reader_thumb_white_color));
        paint.setDither(true);
        return paint;
    }

    public int getTextZoomLevel() {
        int i11 = FontUtil.f89524b[2];
        int i12 = 0;
        while (true) {
            int[] iArr = FontUtil.f89524b;
            if (i12 >= iArr.length) {
                return i11;
            }
            if (this.f88321i == i12 * this.f88313a) {
                return iArr[i12];
            }
            i12++;
        }
    }

    public void setOnTextZoomLevelChangeListener(InterfaceC23702a textZoomLevelChangeListener) {
        this.f88324l = textZoomLevelChangeListener;
    }

    public void setTextZoomLevel(int level) {
        this.f88323k = level;
        setAccuracyThumbPosition(level);
    }

    public void setThumbBgColor(int color) {
        this.f88322j = color;
        invalidate();
    }

    public void setThumbBitmap(Bitmap bitmap) {
        this.f88319g = bitmap;
    }

    public TextZoomLevelView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f88323k = -4;
        m95760h();
    }

    /* renamed from: d */
    public final void m95756d(Canvas canvas) {
        Paint paintM95755c = m95755c();
        paintM95755c.setColor(this.f88322j);
        float f11 = this.f88317e;
        float f12 = this.f88315c;
        canvas.drawRect(new RectF(f11 / 2.0f, f12 - 1.0f, this.f88316d + (f11 / 2.0f), f12 + 1.0f), paintM95755c);
    }

    /* renamed from: e */
    public final void m95757e(Canvas canvas) {
        Paint paintM95755c = m95755c();
        paintM95755c.setColor(this.f88322j);
        paintM95755c.setStrokeWidth(3.0f);
        float f11 = this.f88315c;
        float f12 = f11 - 4.0f;
        float f13 = f11 + 4.0f;
        for (int i11 = 0; i11 <= 6; i11++) {
            float f14 = this.f88320h;
            float f15 = i11;
            float f16 = this.f88313a;
            canvas.drawLine((f15 * f16) + f14, f12, f14 + (f15 * f16), f13, paintM95755c);
        }
    }

    /* renamed from: f */
    public final void m95758f(Canvas canvas) {
        Paint paintM95755c = m95755c();
        canvas.drawBitmap(this.f88319g, this.f88321i, (this.f88314b - this.f88318f) / 2.0f, paintM95755c);
    }

    /* renamed from: g */
    public final void m95759g(float X) {
        this.f88321i = m95753a(X);
        InterfaceC23702a interfaceC23702a = this.f88324l;
        if (interfaceC23702a != null) {
            interfaceC23702a.mo94943a(getTextZoomLevel());
        }
    }

    /* renamed from: h */
    public final void m95760h() {
        this.f88319g = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C23502R.mipmap.lib_reader_white_thumb);
        this.f88317e = r0.getWidth();
        this.f88318f = this.f88319g.getHeight();
        this.f88321i = 0.0f;
        this.f88320h = this.f88317e / 2.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m95756d(canvas);
        m95757e(canvas);
        m95758f(canvas);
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
        this.f88314b = h11;
        float width = w11 - this.f88319g.getWidth();
        this.f88316d = width;
        this.f88313a = width / 6.0f;
        this.f88315c = this.f88314b / 2.0f;
        int i11 = this.f88323k;
        if (i11 != -4) {
            setAccuracyThumbPosition(i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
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
                }
            } else {
                m95754b(event.getX());
                m95759g(event.getX());
                invalidate();
            }
        } else {
            m95754b(event.getX());
            invalidate();
        }
        return true;
    }
}
