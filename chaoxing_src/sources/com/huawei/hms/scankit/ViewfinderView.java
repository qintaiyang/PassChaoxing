package com.huawei.hms.scankit;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.scankit.p319p.C27776u6;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ViewfinderView extends View {

    /* renamed from: A */
    private int[] f103609A;

    /* renamed from: B */
    private float[] f103610B;

    /* renamed from: C */
    private Rect f103611C;

    /* renamed from: D */
    private boolean f103612D;

    /* renamed from: E */
    Point f103613E;

    /* renamed from: F */
    private boolean f103614F;

    /* renamed from: a */
    private Paint f103615a;

    /* renamed from: b */
    private TextPaint f103616b;

    /* renamed from: c */
    private int f103617c;

    /* renamed from: d */
    private int f103618d;

    /* renamed from: e */
    private int f103619e;

    /* renamed from: f */
    private int f103620f;

    /* renamed from: g */
    private int f103621g;

    /* renamed from: h */
    private float f103622h;

    /* renamed from: i */
    private EnumC27558c f103623i;

    /* renamed from: j */
    private String f103624j;

    /* renamed from: k */
    private int f103625k;

    /* renamed from: l */
    private float f103626l;

    /* renamed from: m */
    public int f103627m;

    /* renamed from: n */
    public int f103628n;

    /* renamed from: o */
    private boolean f103629o;

    /* renamed from: p */
    private int f103630p;

    /* renamed from: q */
    private int f103631q;

    /* renamed from: r */
    private int f103632r;

    /* renamed from: s */
    private int f103633s;

    /* renamed from: t */
    private EnumC27557b f103634t;

    /* renamed from: u */
    private int f103635u;

    /* renamed from: v */
    private int f103636v;

    /* renamed from: w */
    private Rect f103637w;

    /* renamed from: x */
    private int f103638x;

    /* renamed from: y */
    private ValueAnimator f103639y;

    /* renamed from: z */
    Paint f103640z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.ViewfinderView$a */
    public class C27556a implements ValueAnimator.AnimatorUpdateListener {
        public C27556a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewfinderView.this.f103627m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewfinderView.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.ViewfinderView$b */
    public enum EnumC27557b {
        NONE(0),
        LINE(1),
        GRID(2);


        /* renamed from: a */
        private int f103646a;

        EnumC27557b(int i11) {
            this.f103646a = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static EnumC27557b m110851b(int i11) {
            for (EnumC27557b enumC27557b : values()) {
                if (enumC27557b.f103646a == i11) {
                    return enumC27557b;
                }
            }
            return LINE;
        }
    }

    public ViewfinderView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m110848a(C27776u6 c27776u6) {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.ViewfinderView$c */
    public enum EnumC27558c {
        TOP(0),
        BOTTOM(1);


        /* renamed from: a */
        private int f103650a;

        EnumC27558c(int i11) {
            this.f103650a = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static EnumC27558c m110853b(int i11) {
            for (EnumC27558c enumC27558c : values()) {
                if (enumC27558c.f103650a == i11) {
                    return enumC27558c;
                }
            }
            return TOP;
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    private void m110842a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C27555R.styleable.ViewfinderView);
        this.f103617c = typedArrayObtainStyledAttributes.getColor(C27555R.styleable.ViewfinderView_scankit_maskColor, m110845b(context, C27555R.color.scankit_viewfinder_mask));
        this.f103618d = typedArrayObtainStyledAttributes.getColor(C27555R.styleable.ViewfinderView_scankit_frameColor, m110845b(context, C27555R.color.scankit_viewfinder_frame));
        this.f103620f = typedArrayObtainStyledAttributes.getColor(C27555R.styleable.ViewfinderView_scankit_cornerColor, m110845b(context, C27555R.color.scankit_viewfinder_corner));
        this.f103619e = typedArrayObtainStyledAttributes.getColor(C27555R.styleable.ViewfinderView_scankit_laserColor, m110845b(context, C27555R.color.scankit_viewfinder_lasers));
        this.f103621g = typedArrayObtainStyledAttributes.getColor(C27555R.styleable.ViewfinderView_scankit_resultPointColor, m110845b(context, C27555R.color.scankit_viewfinder_result_point_color));
        this.f103624j = typedArrayObtainStyledAttributes.getString(C27555R.styleable.ViewfinderView_scankit_labelText);
        this.f103625k = typedArrayObtainStyledAttributes.getColor(C27555R.styleable.ViewfinderView_scankit_labelTextColor, m110845b(context, C27555R.color.scankit_viewfinder_text_color));
        this.f103626l = typedArrayObtainStyledAttributes.getDimension(C27555R.styleable.ViewfinderView_scankit_labelTextSize, TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
        this.f103622h = typedArrayObtainStyledAttributes.getDimension(C27555R.styleable.ViewfinderView_scankit_labelTextPadding, TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics()));
        this.f103623i = EnumC27558c.m110853b(typedArrayObtainStyledAttributes.getInt(C27555R.styleable.ViewfinderView_scankit_labelTextLocation, 0));
        this.f103629o = typedArrayObtainStyledAttributes.getBoolean(C27555R.styleable.ViewfinderView_scankit_showResultPoint, false);
        this.f103632r = typedArrayObtainStyledAttributes.getDimensionPixelSize(C27555R.styleable.ViewfinderView_scankit_frameWidth, 0);
        this.f103633s = typedArrayObtainStyledAttributes.getDimensionPixelSize(C27555R.styleable.ViewfinderView_scankit_frameHeight, 0);
        this.f103634t = EnumC27557b.m110851b(typedArrayObtainStyledAttributes.getInt(C27555R.styleable.ViewfinderView_scankit_laserStyle, EnumC27557b.LINE.f103646a));
        this.f103635u = typedArrayObtainStyledAttributes.getInt(C27555R.styleable.ViewfinderView_scankit_gridColumn, 20);
        this.f103636v = (int) typedArrayObtainStyledAttributes.getDimension(C27555R.styleable.ViewfinderView_scankit_gridHeight, TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics()));
        this.f103614F = typedArrayObtainStyledAttributes.getBoolean(C27555R.styleable.ViewfinderView_scankit_line_anim, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f103615a = new Paint(1);
        this.f103616b = new TextPaint(1);
        this.f103638x = m110841a(context, InterfaceC32369r.f125245u0);
        this.f103631q = getDisplayMetrics().heightPixels;
        this.f103630p = getDisplayMetrics().widthPixels;
    }

    /* renamed from: b */
    public static int m110845b(Context context, int i11) {
        try {
            return Build.VERSION.SDK_INT >= 23 ? context.getColor(i11) : context.getResources().getColor(i11);
        } catch (Resources.NotFoundException unused) {
            Log.e("ViewfinderView", "getColor: Resources.NotFoundException");
            return 16777215;
        } catch (Exception unused2) {
            Log.e("ViewfinderView", "getColor: Exception");
            return 16777215;
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        if (this.f103614F) {
            canvas.save();
            String str = Build.DEVICE;
            m110844a(canvas, "HWTAH".equals(str) || str.equals("HWTAH-C"));
            canvas.restore();
        }
        m110843a(canvas);
    }

    public ViewfinderView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f103627m = 0;
        this.f103628n = 0;
        this.f103637w = new Rect();
        this.f103640z = new Paint();
        this.f103609A = new int[]{Color.parseColor("#FFFFFFFF"), Color.parseColor("#72FFFFFF"), Color.parseColor("#58FFFFFF"), Color.parseColor("#40FFFFFF"), Color.parseColor("#28FFFFFF"), Color.parseColor("#13FFFFFF"), Color.parseColor("#00FFFFFF")};
        this.f103610B = new float[]{0.0f, 0.5f, 0.6f, 0.7f, 0.8f, 0.9f, 1.0f};
        this.f103612D = true;
        this.f103614F = true;
        m110842a(context, attributeSet);
    }

    private DisplayMetrics getDisplayMetrics() {
        return getResources().getDisplayMetrics();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f103639y;
        if (valueAnimator != null) {
            valueAnimator.pause();
            this.f103639y.removeAllListeners();
            this.f103639y.cancel();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f103630p = i11;
        this.f103631q = i12;
        m110846a();
    }

    /* renamed from: a */
    private void m110844a(Canvas canvas, boolean z11) {
        this.f103615a.setStyle(Paint.Style.FILL);
        this.f103615a.setColor(this.f103619e);
        if (!BinderC27567e.f103783z && !z11) {
            Rect rect = this.f103637w;
            rect.left = 0;
            int i11 = this.f103627m;
            rect.top = i11;
            rect.bottom = i11 + this.f103638x;
            rect.right = this.f103630p;
        } else {
            Rect rect2 = this.f103637w;
            int i12 = this.f103630p / 2;
            rect2.left = i12 - 540;
            int i13 = this.f103627m;
            rect2.top = i13;
            rect2.bottom = i13 + this.f103638x;
            rect2.right = i12 + 540;
        }
        float f11 = this.f103630p / 2;
        float f12 = this.f103637w.bottom + 500;
        this.f103615a.setShader(new RadialGradient(f11, f12, 690, this.f103609A, this.f103610B, Shader.TileMode.CLAMP));
        this.f103615a.setStrokeWidth(10.0f);
        Rect rect3 = this.f103637w;
        float f13 = rect3.left;
        float f14 = rect3.bottom;
        canvas.drawLine(f13, f14, rect3.right, f14, this.f103615a);
        canvas.clipRect(this.f103637w);
        canvas.drawCircle(f11, f12, r12 + 200, this.f103615a);
    }

    /* renamed from: a */
    public void m110846a() {
        if (BinderC27567e.f103783z) {
            this.f103628n = this.f103631q;
        } else {
            this.f103628n = this.f103631q - m110841a(getContext(), InterfaceC32369r.f125248v0);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.f103628n - this.f103638x);
        this.f103639y = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(3000L);
        this.f103639y.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f103639y.setRepeatMode(1);
        this.f103639y.setRepeatCount(-1);
        this.f103639y.addUpdateListener(new C27556a());
        this.f103639y.start();
    }

    /* renamed from: a */
    public void m110847a(Rect rect, boolean z11, Point point) {
        this.f103612D = z11;
        this.f103613E = point;
        if (this.f103611C == null) {
            this.f103611C = rect;
            invalidate();
        }
    }

    /* renamed from: a */
    public static int m110841a(Context context, int i11) {
        return (int) ((i11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m110843a(Canvas canvas) {
        Point point;
        int i11;
        int i12;
        int i13;
        if (this.f103611C == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.f103612D) {
            Point point2 = this.f103613E;
            point = new Point(point2.y, point2.x);
        } else {
            Point point3 = this.f103613E;
            point = new Point(point3.x, point3.y);
        }
        int i14 = point.x;
        float f11 = width / i14;
        int i15 = point.y;
        float f12 = height / i15;
        int i16 = (int) (i15 * 0.1d);
        int i17 = (int) ((i14 * 0.15d) / 2.0d);
        RectF rectF = new RectF();
        if (this.f103612D) {
            if (f11 > f12) {
                i12 = (int) (point.y * f11);
                canvas.translate(0.0f, (height / 2) - (i12 / 2));
                i13 = width;
            } else {
                i11 = (int) (point.x * f12);
                canvas.translate((width / 2) - (i11 / 2), 0.0f);
                i13 = i11;
                i12 = height;
            }
        } else if (f11 > f12) {
            i12 = (int) (point.y * f11);
            canvas.translate(0.0f, (height / 2) - (i12 / 2));
            i13 = width;
        } else {
            i11 = (int) (point.x * f12);
            canvas.translate((width / 2) - (i11 / 2), 0.0f);
            i13 = i11;
            i12 = height;
        }
        Rect rect = this.f103611C;
        float f13 = rect.left + i17;
        float f14 = point.x;
        float f15 = rect.top + i16;
        float f16 = point.y;
        float f17 = f15 / f16;
        float f18 = (rect.bottom + i16) / f16;
        float f19 = i13;
        float f21 = (f13 / f14) * f19;
        rectF.left = f21;
        float f22 = ((rect.right + i17) / f14) * f19;
        rectF.right = f22;
        float f23 = i12;
        float f24 = f17 * f23;
        rectF.top = f24;
        float f25 = f18 * f23;
        rectF.bottom = f25;
        float f26 = (f21 + f22) / 2.0f;
        float f27 = (f24 + f25) / 2.0f;
        this.f103640z.setStyle(Paint.Style.FILL);
        this.f103640z.setColor(-1);
        canvas.drawCircle(f26, f27, ((int) ((getDisplayMetrics().density * 24.0f) + 0.5d)) / 2, this.f103640z);
        this.f103640z.setColor(Color.parseColor("#007DFF"));
        canvas.drawCircle(f26, f27, ((int) ((getDisplayMetrics().density * 22.0f) + 0.5d)) / 2, this.f103640z);
        if (this.f103612D) {
            if (f11 > f12) {
                canvas.translate(0.0f, (i12 / 2) - (height / 2));
                return;
            } else {
                canvas.translate((i13 / 2) - (width / 2), 0.0f);
                return;
            }
        }
        if (f11 > f12) {
            canvas.translate(0.0f, (i12 / 2) - (height / 2));
        } else {
            canvas.translate((i13 / 2) - (width / 2), 0.0f);
        }
    }
}
