package com.chaoxing.reader.epub.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.reader.epub.util.ColorHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubColorSelectorView extends View {

    /* renamed from: o */
    public static final int f88226o = 150;

    /* renamed from: p */
    public static final int f88227p = 40;

    /* renamed from: q */
    public static final int f88228q = 4;

    /* renamed from: r */
    public static final int f88229r = 4;

    /* renamed from: s */
    public static final int f88230s = 7;

    /* renamed from: t */
    public static final int f88231t = 20;

    /* renamed from: u */
    public static final int f88232u = 10;

    /* renamed from: a */
    public int f88233a;

    /* renamed from: b */
    public int f88234b;

    /* renamed from: c */
    public int f88235c;

    /* renamed from: d */
    public int f88236d;

    /* renamed from: e */
    public int f88237e;

    /* renamed from: f */
    public int f88238f;

    /* renamed from: g */
    public int f88239g;

    /* renamed from: h */
    public int f88240h;

    /* renamed from: i */
    public RectF f88241i;

    /* renamed from: j */
    public RectF f88242j;

    /* renamed from: k */
    public RectF f88243k;

    /* renamed from: l */
    public RectF f88244l;

    /* renamed from: m */
    public InterfaceC23698a f88245m;

    /* renamed from: n */
    public int f88246n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.EpubColorSelectorView$a */
    public interface InterfaceC23698a {
        /* renamed from: a */
        void mo95702a(int index);
    }

    public EpubColorSelectorView(Context context) {
        this(context, null);
    }

    public void setSelectColor(int colorIndex) {
        this.f88240h = -1;
        if (colorIndex == ColorHelper.COLOR.TWO.ordinal()) {
            this.f88240h = 2;
        } else if (colorIndex == ColorHelper.COLOR.ZERO.ordinal()) {
            this.f88240h = 0;
        } else if (colorIndex == ColorHelper.COLOR.THREE.ordinal()) {
            this.f88240h = 3;
        } else if (colorIndex == ColorHelper.COLOR.ONE.ordinal()) {
            this.f88240h = 1;
        }
        invalidate();
    }

    public EpubColorSelectorView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final Paint m95698a() {
        Paint paint = new Paint(1);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(2.0f);
        paint.setColor(this.f88236d);
        return paint;
    }

    /* renamed from: b */
    public final void m95699b(Canvas canvas, int selectPosition) {
        float f11 = this.f88234b + 10;
        float f12 = 2.0f;
        float f13 = this.f88233a / 2.0f;
        Paint paintM95698a = m95698a();
        paintM95698a.setStyle(Paint.Style.FILL_AND_STROKE);
        int i11 = 2;
        int i12 = this.f88234b * 2;
        int i13 = 0;
        while (i13 < 4) {
            if (i13 != 0) {
                if (i13 == 1) {
                    float f14 = this.f88235c + i12 + f11;
                    int i14 = this.f88246n;
                    float f15 = i12;
                    this.f88242j = new RectF(f14 - i14, f13 - i14, f14 + f15 + i14, f15 + f13 + i14);
                    if (i13 == selectPosition) {
                        paintM95698a.setColor(this.f88238f);
                        paintM95698a.setStrokeWidth(4.0f);
                        canvas.drawCircle(f14, f13, this.f88234b + 7, paintM95698a);
                        paintM95698a.setStrokeWidth(2.0f);
                        paintM95698a.setColor(-16777216);
                        canvas.drawCircle(f14, f13, this.f88234b + 4, paintM95698a);
                    } else {
                        paintM95698a.setColor(-1);
                        canvas.drawCircle(f14, f13, this.f88234b + 4, paintM95698a);
                    }
                    paintM95698a.setColor(this.f88237e);
                    canvas.drawCircle(f14, f13, this.f88234b, paintM95698a);
                    f11 = f14;
                } else if (i13 == i11) {
                    float f16 = this.f88235c + i12 + f11;
                    int i15 = this.f88246n;
                    float f17 = i12;
                    this.f88243k = new RectF(f16 - i15, f13 - i15, f16 + f17 + i15, f17 + f13 + i15);
                    if (i13 == selectPosition) {
                        paintM95698a.setColor(this.f88238f);
                        paintM95698a.setStrokeWidth(4.0f);
                        canvas.drawCircle(f16, f13, this.f88234b + 7, paintM95698a);
                        paintM95698a.setStrokeWidth(2.0f);
                        paintM95698a.setColor(-16777216);
                        canvas.drawCircle(f16, f13, this.f88234b + 4, paintM95698a);
                    } else {
                        paintM95698a.setColor(-1);
                        canvas.drawCircle(f16, f13, this.f88234b + 4, paintM95698a);
                    }
                    paintM95698a.setColor(this.f88238f);
                    canvas.drawCircle(f16, f13, this.f88234b, paintM95698a);
                    f11 = f16;
                } else if (i13 == 3) {
                    float f18 = this.f88235c + i12 + f11;
                    int i16 = this.f88246n;
                    float f19 = i12;
                    this.f88244l = new RectF(f18 - i16, f13 - i16, f18 + f19 + i16, f19 + f13 + i16);
                    if (i13 == selectPosition) {
                        paintM95698a.setColor(this.f88238f);
                        paintM95698a.setStrokeWidth(4.0f);
                        canvas.drawCircle(f18, f13, this.f88234b + 7, paintM95698a);
                        paintM95698a.setStrokeWidth(f12);
                        paintM95698a.setColor(-16777216);
                        canvas.drawCircle(f18, f13, this.f88234b + 4, paintM95698a);
                    } else {
                        paintM95698a.setColor(-1);
                        canvas.drawCircle(f18, f13, this.f88234b + 4, paintM95698a);
                    }
                    paintM95698a.setColor(this.f88239g);
                    canvas.drawCircle(f18, f13, this.f88234b, paintM95698a);
                    f11 = f18;
                }
                f12 = 2.0f;
            } else {
                if (i13 == selectPosition) {
                    paintM95698a.setColor(this.f88238f);
                    paintM95698a.setStrokeWidth(4.0f);
                    canvas.drawCircle(f11, f13, this.f88234b + 7, paintM95698a);
                    f12 = 2.0f;
                    paintM95698a.setStrokeWidth(2.0f);
                    paintM95698a.setColor(-16777216);
                    canvas.drawCircle(f11, f13, this.f88234b + 4, paintM95698a);
                } else {
                    f12 = 2.0f;
                    paintM95698a.setColor(-1);
                    canvas.drawCircle(f11, f13, this.f88234b + 4, paintM95698a);
                }
                paintM95698a.setColor(this.f88236d);
                int i17 = this.f88246n;
                float f21 = i12;
                this.f88241i = new RectF(f11 - i17, f13 - i17, f11 + f21 + i17, f21 + f13 + i17);
                canvas.drawCircle(f11, f13, this.f88234b, paintM95698a);
            }
            i13++;
            i11 = 2;
        }
    }

    /* renamed from: d */
    public void m95701d(float x11, float y11) {
        int i11;
        if (this.f88241i.contains(x11, y11)) {
            this.f88240h = 0;
            invalidate();
        } else if (this.f88242j.contains(x11, y11)) {
            this.f88240h = 1;
            invalidate();
        } else if (this.f88243k.contains(x11, y11)) {
            this.f88240h = 2;
            invalidate();
        } else if (this.f88244l.contains(x11, y11)) {
            this.f88240h = 3;
            invalidate();
        }
        InterfaceC23698a interfaceC23698a = this.f88245m;
        if (interfaceC23698a == null || (i11 = this.f88240h) == -1) {
            return;
        }
        interfaceC23698a.mo95702a(i11);
    }

    public void setOnColorSelectChangeListener(InterfaceC23698a onColorSelectChangeListener) {
        this.f88245m = onColorSelectChangeListener;
    }

    public EpubColorSelectorView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f88240h = -1;
        m95700c();
    }

    /* renamed from: c */
    public final void m95700c() {
        float f11 = getContext().getResources().getDisplayMetrics().density;
        this.f88235c = (int) (20.0f * f11);
        this.f88234b = (int) (f11 * 10.0f);
        this.f88241i = new RectF();
        this.f88242j = new RectF();
        this.f88243k = new RectF();
        this.f88244l = new RectF();
        this.f88246n = this.f88235c / 2;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m95699b(canvas, this.f88240h);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(widthMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) TypedValue.applyDimension(1, 40.0f, getContext().getResources().getDisplayMetrics()), 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            widthMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) TypedValue.applyDimension(1, 150.0f, getContext().getResources().getDisplayMetrics()), 1073741824);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f88233a = h11;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 1) {
            m95701d(event.getX(), event.getY());
        }
        return true;
    }

    public void setThemeColor(int style) {
        this.f88238f = getContext().getResources().getColor(ColorHelper.m95627a(style, ColorHelper.COLOR.TWO.ordinal()));
        this.f88239g = getContext().getResources().getColor(ColorHelper.m95627a(style, ColorHelper.COLOR.THREE.ordinal()));
        this.f88236d = getContext().getResources().getColor(ColorHelper.m95627a(style, ColorHelper.COLOR.ZERO.ordinal()));
        this.f88237e = getContext().getResources().getColor(ColorHelper.m95627a(style, ColorHelper.COLOR.ONE.ordinal()));
    }
}
