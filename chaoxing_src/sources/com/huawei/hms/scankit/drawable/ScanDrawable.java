package com.huawei.hms.scankit.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.huawei.hms.scankit.C27555R;
import com.huawei.hms.scankit.p319p.C27590b6;
import com.huawei.hms.scankit.p319p.C27710n6;
import com.huawei.hms.scankit.p319p.C27811y5;
import com.huawei.hms.scankit.p319p.InterpolatorC27585b1;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScanDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    private final ValueAnimator f103756a;

    /* renamed from: b */
    private final ValueAnimator f103757b;

    /* renamed from: c */
    private final Matrix f103758c;

    /* renamed from: d */
    private final Paint f103759d;

    /* renamed from: e */
    private final Paint f103760e;

    /* renamed from: f */
    private final ColorMatrix f103761f;

    /* renamed from: g */
    private final Matrix f103762g;

    /* renamed from: h */
    private final Rect f103763h;

    /* renamed from: i */
    private final Rect f103764i;

    /* renamed from: j */
    private final Rect f103765j;

    /* renamed from: k */
    private final Rect f103766k;

    /* renamed from: l */
    private int f103767l;

    /* renamed from: m */
    private int f103768m;

    /* renamed from: n */
    private float f103769n;

    /* renamed from: o */
    private boolean f103770o;

    /* renamed from: p */
    private float f103771p;

    /* renamed from: q */
    private int f103772q;

    /* renamed from: r */
    private C27811y5 f103773r;

    /* renamed from: s */
    private float f103774s;

    /* renamed from: t */
    private boolean f103775t;

    /* renamed from: u */
    private Bitmap f103776u;

    /* renamed from: v */
    private Bitmap f103777v;

    /* renamed from: w */
    private AnimatorSet f103778w;

    /* renamed from: x */
    private static final int[] f103753x = {13625597, 357325};

    /* renamed from: y */
    private static final Interpolator f103754y = new InterpolatorC27585b1(0.4f, 0.0f, 0.4f, 1.0f);

    /* renamed from: z */
    private static final Interpolator f103755z = new InterpolatorC27585b1(0.4f, 0.0f, 0.7f, 1.0f);

    /* renamed from: A */
    private static final Interpolator f103752A = new InterpolatorC27585b1(0.25f, 0.0f, 0.4f, 1.0f);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.drawable.ScanDrawable$a */
    public class C27564a implements ValueAnimator.AnimatorUpdateListener {
        public C27564a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) ScanDrawable.this.f103757b.getAnimatedValue()).floatValue();
            ScanDrawable scanDrawable = ScanDrawable.this;
            scanDrawable.f103772q = scanDrawable.f103766k.top + ((int) (ScanDrawable.this.f103766k.height() * ScanDrawable.f103754y.getInterpolation(fFloatValue)));
            if (fFloatValue < 0.389f) {
                ScanDrawable.this.f103771p = ScanDrawable.f103755z.getInterpolation(fFloatValue / 0.389f);
            } else {
                ScanDrawable.this.f103771p = 1.0f - ScanDrawable.f103752A.getInterpolation((fFloatValue - 0.389f) / 0.611f);
            }
            ScanDrawable.this.invalidateSelf();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.drawable.ScanDrawable$b */
    public class C27565b extends AnimatorListenerAdapter {
        public C27565b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            ScanDrawable.this.f103770o = !r2.f103770o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.drawable.ScanDrawable$c */
    public class C27566c extends AnimatorListenerAdapter {
        public C27566c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            float fAbs = Math.abs(((Float) ScanDrawable.this.f103757b.getAnimatedValue()).floatValue() - 0.5f);
            ScanDrawable.this.f103775t = !r1.f103775t;
            if (ScanDrawable.this.f103775t) {
                if (fAbs > 0.35f) {
                    ScanDrawable.this.f103769n = 0.0f;
                } else {
                    ScanDrawable.this.f103769n = C27710n6.m111751a(0.5f);
                }
            }
        }
    }

    public ScanDrawable() {
        this.f103756a = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f103757b = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f103758c = new Matrix();
        this.f103759d = new Paint();
        this.f103760e = new Paint();
        this.f103761f = new ColorMatrix();
        this.f103762g = new Matrix();
        this.f103763h = new Rect();
        this.f103764i = new Rect();
        this.f103765j = new Rect();
        this.f103766k = new Rect();
        this.f103769n = 0.5f;
        this.f103770o = false;
        this.f103771p = 0.0f;
        this.f103775t = true;
        this.f103778w = new AnimatorSet();
        m110941d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: d */
    private void m110941d() {
        m110944f();
        m110943e();
        AnimatorSet animatorSet = new AnimatorSet();
        this.f103778w = animatorSet;
        animatorSet.playTogether(this.f103757b, this.f103756a);
    }

    /* renamed from: e */
    private void m110943e() {
        this.f103756a.setInterpolator(new LinearInterpolator());
        this.f103756a.setRepeatMode(2);
        this.f103756a.setRepeatCount(-1);
        this.f103756a.setDuration(500L);
        this.f103756a.setStartDelay(200L);
        this.f103756a.addListener(new C27566c());
    }

    /* renamed from: f */
    private void m110944f() {
        this.f103757b.setDuration(C23470c.f86893b);
        this.f103757b.setInterpolator(new LinearInterpolator());
        this.f103757b.setRepeatCount(-1);
        this.f103757b.setRepeatMode(2);
        this.f103757b.addUpdateListener(new C27564a());
        this.f103757b.addListener(new C27565b());
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (resources == null || xmlPullParser == null || attributeSet == null) {
            Log.e("ScanDrawable", "resources, xmlPullParser or attributeSet is null when inflating drawable");
        } else {
            m110929a(resources);
            super.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f103778w.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        if (rect == null) {
            Log.e("ScanDrawable", "on bounds change: bounds is null!");
        } else {
            super.onBoundsChange(rect);
            m110932a(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isRunning() && canvas != null) {
            if (!this.f103770o) {
                int i11 = this.f103772q;
                this.f103764i.set(0, i11, getBounds().right, i11 - ((int) ((this.f103768m * this.f103771p) * 0.5f)));
                int i12 = this.f103772q;
                this.f103765j.set(0, i12, getBounds().right, i12 - ((int) (this.f103768m * this.f103771p)));
            } else {
                int i13 = this.f103772q;
                this.f103764i.set(0, i13, getBounds().right, ((int) (this.f103768m * this.f103771p * 0.5f)) + i13);
                int i14 = this.f103772q;
                this.f103765j.set(0, i14, getBounds().right, ((int) (this.f103768m * this.f103771p)) + i14);
            }
            m110931a(canvas, this.f103765j);
            m110937b(canvas);
            m110930a(canvas);
            return;
        }
        Log.w("ScanDrawable", "animator is not running or canvas is null.");
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            Log.i("ScanDrawable", "start failed, animator is running");
            return;
        }
        this.f103770o = false;
        this.f103775t = true;
        m110932a(getBounds());
        this.f103778w.start();
        Log.i("ScanDrawable", "start scan animator success");
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            this.f103778w.end();
            this.f103773r = null;
            Log.i("ScanDrawable", "stop scan animator success");
            return;
        }
        Log.i("ScanDrawable", "stop failed, animator is not running");
    }

    /* renamed from: b */
    private void m110937b(Canvas canvas) {
        C27811y5 c27811y5 = this.f103773r;
        if (c27811y5 == null) {
            Log.e("ScanDrawable", "drawParticle failed, mParticle is null");
        } else {
            c27811y5.m112430a(canvas, this.f103764i);
        }
    }

    /* renamed from: a */
    private void m110929a(Resources resources) {
        if (resources == null) {
            Log.e("ScanDrawable", "resources is null when init drawable");
            return;
        }
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(resources, C27555R.drawable.scankit_scan_light);
        this.f103777v = Bitmap.createBitmap(bitmapDecodeResource.getWidth() * 2, bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(this.f103777v);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.MIRROR;
        paint.setShader(new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        canvas.drawRect(0.0f, 0.0f, bitmapDecodeResource.getWidth() * 2, bitmapDecodeResource.getHeight() * 2, paint);
        this.f103776u = NBSBitmapFactoryInstrumentation.decodeResource(resources, C27555R.drawable.scankit_scan_tail);
        this.f103774s = resources.getDisplayMetrics().density;
    }

    /* renamed from: a */
    private void m110932a(Rect rect) {
        if (rect.height() == 0) {
            Log.d("ScanDrawable", "initBounds bounds is null");
            return;
        }
        this.f103766k.set(rect);
        this.f103766k.inset(0, (int) (rect.height() * 0.1f));
        this.f103767l = (int) (rect.height() * 0.18f);
        this.f103768m = (int) (rect.height() * 0.36f);
        Rect rect2 = new Rect(rect);
        rect2.inset((int) (rect.width() * 0.2f), 0);
        float f11 = this.f103774s;
        int iWidth = (int) ((f11 != 0.0f ? 0.001f / (f11 * f11) : 0.001f) * rect2.width() * rect2.height());
        this.f103773r = new C27811y5(new C27590b6(iWidth, 500L).m111105b(0.33f, 1.0f).m111102a(0, -1, 0L, 100L, new LinearInterpolator()).m111102a(-1, 0, 400L, 500L, new LinearInterpolator()), rect2, iWidth, this.f103774s * 2.0f, f103753x);
    }

    public ScanDrawable(Resources resources) {
        this();
        m110929a(resources);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: a */
    private void m110931a(Canvas canvas, Rect rect) {
        Bitmap bitmap = this.f103776u;
        if (bitmap != null && bitmap.getWidth() != 0 && this.f103776u.getHeight() != 0) {
            this.f103758c.setScale(rect.width() / this.f103776u.getWidth(), rect.height() / this.f103776u.getHeight());
            this.f103758c.postTranslate(rect.left, rect.top);
            canvas.drawBitmap(this.f103776u, this.f103758c, this.f103759d);
            this.f103758c.reset();
            return;
        }
        Log.e("ScanDrawable", "dawTail failed, input bitmap is null");
    }

    /* renamed from: a */
    private void m110930a(Canvas canvas) {
        Bitmap bitmap = this.f103777v;
        if (bitmap != null && bitmap.getWidth() != 0 && this.f103777v.getHeight() != 0) {
            float fFloatValue = (this.f103771p * 0.5f) + (((Float) this.f103756a.getAnimatedValue()).floatValue() * this.f103769n);
            float f11 = (1.5f - fFloatValue) * 0.05f;
            float f12 = f11 + 1.0f;
            this.f103761f.set(new float[]{1.0f, f11, f11, f11, 0.0f, f11, f12, f11, f11, 0.0f, f11, f11, f12, f11, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
            this.f103760e.setColorFilter(new ColorMatrixColorFilter(this.f103761f));
            int i11 = (int) (this.f103767l * ((fFloatValue * 0.2f) + 0.4f));
            if (this.f103770o) {
                int i12 = this.f103772q;
                this.f103763h.set(0, i12 + i11, getBounds().right, i12 - i11);
            } else {
                int i13 = this.f103772q;
                this.f103763h.set(0, i13 - i11, getBounds().right, i13 + i11);
            }
            this.f103762g.setScale(this.f103763h.width() / this.f103777v.getWidth(), this.f103763h.height() / this.f103777v.getHeight());
            Matrix matrix = this.f103762g;
            Rect rect = this.f103763h;
            matrix.postTranslate(rect.left, rect.top);
            canvas.drawBitmap(this.f103777v, this.f103762g, this.f103760e);
            this.f103762g.reset();
            return;
        }
        Log.e("ScanDrawable", "drawLight failed, light bitmap is null");
    }
}
