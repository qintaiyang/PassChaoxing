package com.chaoxing.mobile.util;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BounceInterpolator;
import android.widget.RelativeLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DraggableFlagView extends View {

    /* renamed from: H */
    public static int f84075H = 0;

    /* renamed from: I */
    public static int f84076I = 0;

    /* renamed from: J */
    public static final String f84077J = "DraggableFlagView";

    /* renamed from: A */
    public int f84078A;

    /* renamed from: B */
    public RelativeLayout.LayoutParams f84079B;

    /* renamed from: C */
    public RelativeLayout.LayoutParams f84080C;

    /* renamed from: D */
    public boolean f84081D;

    /* renamed from: E */
    public Path f84082E;

    /* renamed from: F */
    public float f84083F;

    /* renamed from: G */
    public float f84084G;

    /* renamed from: a */
    public Context f84085a;

    /* renamed from: b */
    public int f84086b;

    /* renamed from: c */
    public int f84087c;

    /* renamed from: d */
    public int f84088d;

    /* renamed from: e */
    public int f84089e;

    /* renamed from: f */
    public boolean f84090f;

    /* renamed from: g */
    public int f84091g;

    /* renamed from: h */
    public Point f84092h;

    /* renamed from: i */
    public Point f84093i;

    /* renamed from: j */
    public Paint f84094j;

    /* renamed from: k */
    public TextPaint f84095k;

    /* renamed from: l */
    public Paint.FontMetrics f84096l;

    /* renamed from: m */
    public int[] f84097m;

    /* renamed from: n */
    public boolean f84098n;

    /* renamed from: o */
    public C22755d f84099o;

    /* renamed from: p */
    public String f84100p;

    /* renamed from: q */
    public int f84101q;

    /* renamed from: r */
    public int f84102r;

    /* renamed from: s */
    public boolean f84103s;

    /* renamed from: t */
    public int f84104t;

    /* renamed from: u */
    public int f84105u;

    /* renamed from: v */
    public int f84106v;

    /* renamed from: w */
    public int f84107w;

    /* renamed from: x */
    public int f84108x;

    /* renamed from: y */
    public int f84109y;

    /* renamed from: z */
    public InterfaceC22754c f84110z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.DraggableFlagView$a */
    public class C22752a implements ValueAnimator.AnimatorUpdateListener {
        public C22752a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            DraggableFlagView.this.f84091g = (int) ((Float) animation.getAnimatedValue()).floatValue();
            DraggableFlagView.this.postInvalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.DraggableFlagView$b */
    public class C22753b extends AnimatorListenerAdapter {
        public C22753b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            DraggableFlagView.this.clearAnimation();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.DraggableFlagView$c */
    public interface InterfaceC22754c {
        /* renamed from: M3 */
        void mo66063M3(DraggableFlagView view);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.DraggableFlagView$d */
    public class C22755d {

        /* renamed from: a */
        public double f84113a;

        /* renamed from: b */
        public double f84114b;

        /* renamed from: c */
        public double f84115c;

        public C22755d() {
        }

        public String toString() {
            return "Triangle{deltaX=" + this.f84113a + ", deltaY=" + this.f84114b + ", hypotenuse=" + this.f84115c + '}';
        }
    }

    public DraggableFlagView(Context context) {
        super(context);
        this.f84090f = false;
        this.f84092h = new Point();
        this.f84093i = new Point();
        this.f84099o = new C22755d();
        this.f84100p = "";
        this.f84101q = 0;
        this.f84102r = 0;
        this.f84103s = false;
        this.f84109y = 0;
        this.f84078A = getResources().getColor(C8207R.color.color_ff7e00);
        this.f84081D = true;
        this.f84082E = new Path();
        this.f84083F = Float.MAX_VALUE;
        this.f84084G = Float.MAX_VALUE;
        m91275i(context, this.f84104t, this.f84105u, this.f84107w, this.f84108x, this.f84109y);
    }

    /* renamed from: c */
    public static void m91267c(View view, int width, int height, int tabheight, int allnums, int n11, int statusHeight) {
        int i11 = width / allnums;
        int i12 = i11 / 2;
        f84075H = i12;
        int i13 = (height - tabheight) - statusHeight;
        f84076I = i13;
        if (n11 == 1) {
            f84075H = i12 + 5;
        } else {
            f84075H = i12 + 5 + (i11 * (n11 - 1));
        }
        f84076I = i13 + 20;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(view.getLayoutParams());
        int i14 = f84075H;
        int i15 = f84076I;
        marginLayoutParams.setMargins(i14, i15, marginLayoutParams.width + i14, marginLayoutParams.height + i15);
        view.setLayoutParams(new RelativeLayout.LayoutParams(marginLayoutParams));
    }

    /* renamed from: e */
    public static int m91268e(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    /* renamed from: f */
    public static int m91269f(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    /* renamed from: g */
    public int m91273g(int width, int allnums, int n11, int statusHeight) {
        int i11 = width / allnums;
        int i12 = i11 / 2;
        int iM23592a = (int) C6514d.m23592a(this.f84085a, 10.0f);
        return n11 == 1 ? i12 + iM23592a : i12 + iM23592a + (i11 * (n11 - 1));
    }

    /* renamed from: h */
    public int m91274h(int height, int tabheight, int statusHeight) {
        int iM23592a = (int) (((height - tabheight) - statusHeight) + C6514d.m23592a(this.f84085a, 10.0f));
        f84076I = iM23592a;
        return iM23592a;
    }

    /* renamed from: m */
    public final void m91279m() {
        int[] iArr = new int[2];
        this.f84097m = iArr;
        getLocationInWindow(iArr);
        try {
            int[] iArr2 = this.f84097m;
            iArr2[1] = iArr2[1] - m91272d((Activity) this.f84085a);
        } catch (Exception unused) {
        }
        this.f84092h.set(this.f84097m[0] + getMeasuredWidth(), this.f84097m[1]);
    }

    /* renamed from: o */
    public static void m91270o(View view, int x11, int y11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(view.getLayoutParams());
        marginLayoutParams.setMargins(x11, y11, marginLayoutParams.width + x11, marginLayoutParams.height + y11);
        view.setLayoutParams(new RelativeLayout.LayoutParams(marginLayoutParams));
    }

    public String getText() {
        return this.f84100p;
    }

    /* renamed from: i */
    public void m91275i(Context context, int x11, int y11, int i11, int height, int onetabwidth) {
        this.f84085a = context;
        this.f84104t = x11;
        this.f84109y = onetabwidth;
        this.f84105u = y11;
        this.f84106v = onetabwidth / 2;
        this.f84107w = i11;
        this.f84108x = height;
        setBackgroundColor(0);
        Paint paint = new Paint();
        this.f84094j = paint;
        paint.setColor(this.f84078A);
        this.f84094j.setAntiAlias(true);
        TextPaint textPaint = new TextPaint();
        this.f84095k = textPaint;
        textPaint.setAntiAlias(true);
        this.f84095k.setColor(-1);
        this.f84095k.setTextSize(C6514d.m23595d(context, 12.0f));
        this.f84095k.setTextAlign(Paint.Align.CENTER);
        this.f84096l = this.f84095k.getFontMetrics();
        this.f84101q = x11;
        this.f84102r = y11 + 8;
    }

    /* renamed from: j */
    public final void m91276j(int distance) {
        if (distance <= this.f84089e) {
            this.f84103s = false;
            this.f84090f = false;
        } else {
            this.f84090f = true;
            this.f84103s = true;
            this.f84091g = 0;
        }
    }

    /* renamed from: k */
    public final void m91277k(int distance) {
        if (distance > this.f84089e) {
            this.f84090f = true;
        } else {
            if (this.f84090f) {
                return;
            }
            this.f84090f = false;
            this.f84091g = (int) Math.max((float) (((1.0f - ((distance * 1.0f) / r0)) + 0.1d) * this.f84086b), C6514d.m23592a(this.f84085a, 2.0f));
        }
    }

    /* renamed from: l */
    public final void m91278l(int distance) {
        if (distance > this.f84089e) {
            this.f84090f = true;
        } else {
            this.f84090f = false;
        }
    }

    /* renamed from: n */
    public final void m91280n() {
        setVisibility(8);
        this.f84100p = "";
        this.f84090f = false;
        this.f84091g = this.f84086b;
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f84098n || this.f84103s) {
            int i11 = this.f84091g;
            if (i11 > 0) {
                canvas.drawCircle(this.f84101q, this.f84102r, i11, this.f84094j);
                if (this.f84091g == this.f84086b) {
                    Paint.FontMetrics fontMetrics = this.f84096l;
                    canvas.drawText(this.f84100p, this.f84101q, this.f84102r + (((-fontMetrics.ascent) - fontMetrics.descent) / 2.0f), this.f84095k);
                    return;
                }
                return;
            }
            return;
        }
        Point point = this.f84093i;
        int i12 = point.x;
        int i13 = point.y;
        if (this.f84090f) {
            canvas.drawCircle(i12, i13, this.f84086b, this.f84094j);
            return;
        }
        canvas.drawCircle(this.f84101q, this.f84102r, this.f84091g, this.f84094j);
        canvas.drawCircle(i12, i13, this.f84086b, this.f84094j);
        this.f84082E.reset();
        C22755d c22755d = this.f84099o;
        double d11 = c22755d.f84114b;
        double d12 = c22755d.f84115c;
        double d13 = d11 / d12;
        double d14 = c22755d.f84113a / d12;
        Path path = this.f84082E;
        double d15 = this.f84101q;
        int i14 = this.f84091g;
        path.moveTo((float) (d15 - (i14 * d13)), (float) (this.f84102r - (i14 * d14)));
        Path path2 = this.f84082E;
        double d16 = this.f84101q;
        int i15 = this.f84091g;
        path2.lineTo((float) (d16 + (i15 * d13)), (float) (this.f84102r + (i15 * d14)));
        Path path3 = this.f84082E;
        float f11 = (this.f84101q + i12) / 2;
        float f12 = (this.f84102r + i13) / 2;
        double d17 = i12;
        int i16 = this.f84086b;
        float f13 = (float) ((i16 * d13) + d17);
        double d18 = i13;
        path3.quadTo(f11, f12, f13, (float) (d18 + (i16 * d14)));
        Path path4 = this.f84082E;
        int i17 = this.f84086b;
        path4.lineTo((float) (d17 - (i17 * d13)), (float) (d18 - (i17 * d14)));
        Path path5 = this.f84082E;
        int i18 = this.f84101q;
        int i19 = this.f84102r;
        double d19 = i18;
        int i21 = this.f84091g;
        path5.quadTo((i12 + i18) / 2, (i13 + i19) / 2, (float) (d19 - (i21 * d13)), (float) (i19 - (i21 * d14)));
        canvas.drawPath(this.f84082E, this.f84094j);
    }

    @TargetApi(11)
    /* renamed from: p */
    public final void m91281p(long duration) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f84091g, this.f84086b);
        valueAnimatorOfFloat.addUpdateListener(new C22752a());
        valueAnimatorOfFloat.setInterpolator(new BounceInterpolator());
        valueAnimatorOfFloat.addListener(new C22753b());
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.start();
    }

    public void setOnDraggableFlagViewListener(InterfaceC22754c onDraggableFlagViewListener) {
        this.f84110z = onDraggableFlagViewListener;
    }

    public void setText(String text) {
        this.f84100p = text;
        setVisibility(0);
        postInvalidate();
    }

    /* renamed from: b */
    public final void m91271b(View view, int width, int height) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = this.f84079B;
        }
        layoutParams.width = width;
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: d */
    public int m91272d(Activity activity) {
        return activity.getWindow().findViewById(R.id.content).getTop();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        if (this.f84081D && w11 > 0 && h11 > 0) {
            this.f84081D = false;
            this.f84087c = w11;
            this.f84088d = h11;
            int iM23592a = (int) C6514d.m23592a(this.f84085a, 6.0f);
            this.f84086b = iM23592a;
            this.f84091g = iM23592a;
            this.f84089e = (int) C6514d.m23592a(this.f84085a, 55.0f);
            m91279m();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (RelativeLayout.LayoutParams.class.isAssignableFrom(layoutParams.getClass())) {
                this.f84079B = (RelativeLayout.LayoutParams) layoutParams;
            }
            this.f84080C = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        super.onTouchEvent(event);
        int x11 = (int) event.getX();
        int y11 = (int) event.getY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && !this.f84103s) {
                    this.f84099o.f84113a = event.getX() - this.f84083F;
                    this.f84099o.f84114b = (event.getY() - this.f84084G) * (-1.0f);
                    C22755d c22755d = this.f84099o;
                    double d11 = c22755d.f84113a;
                    double d12 = c22755d.f84114b;
                    double dSqrt = Math.sqrt((d11 * d11) + (d12 * d12));
                    this.f84099o.f84115c = dSqrt;
                    m91277k((int) dSqrt);
                    postInvalidate();
                    this.f84093i.x = (int) event.getX();
                    this.f84093i.y = (int) event.getY();
                }
            } else if (!this.f84103s) {
                this.f84098n = false;
                setLayoutParams(this.f84079B);
                this.f84099o.f84113a = event.getX() - this.f84101q;
                this.f84099o.f84114b = event.getY() - this.f84102r;
                C22755d c22755d2 = this.f84099o;
                double d13 = c22755d2.f84113a;
                double d14 = c22755d2.f84114b;
                double dSqrt2 = Math.sqrt((d13 * d13) + (d14 * d14));
                this.f84099o.f84115c = dSqrt2;
                m91278l((int) dSqrt2);
                if (this.f84090f) {
                    m91271b(this, this.f84087c, this.f84088d);
                    postInvalidate();
                    InterfaceC22754c interfaceC22754c = this.f84110z;
                    if (interfaceC22754c != null) {
                        interfaceC22754c.mo66063M3(this);
                    }
                    C6335d.m22919d().mo22905d(f84077J, "触发事件...");
                    m91280n();
                } else {
                    m91271b(this, this.f84087c, this.f84088d);
                    m91281p(500L);
                }
                this.f84083F = Float.MAX_VALUE;
                this.f84084G = Float.MAX_VALUE;
            }
        } else {
            if ((this.f84109y * 3) + 5 >= x11 || x11 >= (r2 * 4) - 5 || this.f84102r >= y11 || y11 >= this.f84108x) {
                return false;
            }
            this.f84098n = true;
            setLayoutParams(this.f84080C);
            this.f84093i.x = (int) event.getX();
            this.f84093i.y = (int) event.getY();
            m91271b(this, -1, -1);
            int i11 = this.f84101q;
            int[] iArr = this.f84097m;
            this.f84083F = i11 + iArr[0];
            this.f84084G = this.f84102r + iArr[1];
            this.f84099o.f84113a = event.getX() - this.f84083F;
            this.f84099o.f84114b = event.getY() - this.f84084G;
            C22755d c22755d3 = this.f84099o;
            double d15 = c22755d3.f84113a;
            double d16 = c22755d3.f84114b;
            double dSqrt3 = Math.sqrt((d15 * d15) + (d16 * d16));
            this.f84099o.f84115c = dSqrt3;
            m91276j((int) dSqrt3);
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        super.setLayoutParams(params);
        m91279m();
    }

    public DraggableFlagView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f84090f = false;
        this.f84092h = new Point();
        this.f84093i = new Point();
        this.f84099o = new C22755d();
        this.f84100p = "";
        this.f84101q = 0;
        this.f84102r = 0;
        this.f84103s = false;
        this.f84109y = 0;
        this.f84078A = getResources().getColor(C8207R.color.color_ff7e00);
        this.f84081D = true;
        this.f84082E = new Path();
        this.f84083F = Float.MAX_VALUE;
        this.f84084G = Float.MAX_VALUE;
        m91275i(context, this.f84104t, this.f84105u, this.f84107w, this.f84108x, this.f84109y);
    }

    public DraggableFlagView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f84090f = false;
        this.f84092h = new Point();
        this.f84093i = new Point();
        this.f84099o = new C22755d();
        this.f84100p = "";
        this.f84101q = 0;
        this.f84102r = 0;
        this.f84103s = false;
        this.f84109y = 0;
        this.f84078A = getResources().getColor(C8207R.color.color_ff7e00);
        this.f84081D = true;
        this.f84082E = new Path();
        this.f84083F = Float.MAX_VALUE;
        this.f84084G = Float.MAX_VALUE;
        m91275i(context, this.f84104t, this.f84105u, this.f84107w, this.f84108x, this.f84109y);
    }
}
