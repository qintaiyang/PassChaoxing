package a20;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0057a extends Drawable implements Animatable {

    /* renamed from: A */
    public static final byte f136A = 5;

    /* renamed from: B */
    public static final byte f137B = 10;

    /* renamed from: C */
    public static final byte f138C = 5;

    /* renamed from: D */
    public static final float f139D = 5.0f;

    /* renamed from: E */
    public static final byte f140E = 12;

    /* renamed from: F */
    public static final byte f141F = 6;

    /* renamed from: G */
    public static final float f142G = 0.8f;

    /* renamed from: m */
    public static final float f145m = 1080.0f;

    /* renamed from: n */
    public static final byte f146n = 0;

    /* renamed from: o */
    public static final byte f147o = 1;

    /* renamed from: p */
    public static final byte f148p = 40;

    /* renamed from: q */
    public static final float f149q = 8.75f;

    /* renamed from: r */
    public static final float f150r = 2.5f;

    /* renamed from: s */
    public static final byte f151s = 56;

    /* renamed from: t */
    public static final float f152t = 12.5f;

    /* renamed from: u */
    public static final float f153u = 3.0f;

    /* renamed from: w */
    public static final float f155w = 0.75f;

    /* renamed from: x */
    public static final float f156x = 0.5f;

    /* renamed from: y */
    public static final float f157y = 0.5f;

    /* renamed from: z */
    public static final int f158z = 1332;

    /* renamed from: a */
    public final List<Animation> f159a = new ArrayList();

    /* renamed from: b */
    public final d f160b = new d();

    /* renamed from: c */
    public float f161c;

    /* renamed from: d */
    public View f162d;

    /* renamed from: e */
    public Animation f163e;

    /* renamed from: f */
    public float f164f;

    /* renamed from: g */
    public float f165g;

    /* renamed from: h */
    public float f166h;

    /* renamed from: i */
    public boolean f167i;

    /* renamed from: j */
    public boolean f168j;

    /* renamed from: k */
    public static final Interpolator f143k = new LinearInterpolator();

    /* renamed from: l */
    public static final Interpolator f144l = new FastOutSlowInInterpolator();

    /* renamed from: v */
    public static final int[] f154v = {-16777216};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a20.a$a */
    public class a extends Animation {

        /* renamed from: a */
        public final /* synthetic */ d f169a;

        public a(d dVar) {
            this.f169a = dVar;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            C0057a c0057a = C0057a.this;
            if (c0057a.f167i) {
                c0057a.m157a(f11, this.f169a);
                return;
            }
            float fM159c = c0057a.m159c(this.f169a);
            d dVar = this.f169a;
            float f12 = dVar.f184l;
            float f13 = dVar.f183k;
            float f14 = dVar.f185m;
            C0057a.this.m168l(f11, dVar);
            if (f11 <= 0.5f) {
                this.f169a.f176d = f13 + ((0.8f - fM159c) * C0057a.f144l.getInterpolation(f11 / 0.5f));
            }
            if (f11 > 0.5f) {
                this.f169a.f177e = f12 + ((0.8f - fM159c) * C0057a.f144l.getInterpolation((f11 - 0.5f) / 0.5f));
            }
            C0057a.this.m162f(f14 + (0.25f * f11));
            C0057a c0057a2 = C0057a.this;
            c0057a2.m163g((f11 * 216.0f) + ((c0057a2.f164f / 5.0f) * 1080.0f));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a20.a$b */
    public class b implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ d f171a;

        public b(d dVar) {
            this.f171a = dVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            this.f171a.m179j();
            this.f171a.m175f();
            d dVar = this.f171a;
            dVar.f176d = dVar.f177e;
            C0057a c0057a = C0057a.this;
            if (!c0057a.f167i) {
                c0057a.f164f = (c0057a.f164f + 1.0f) % 5.0f;
                return;
            }
            c0057a.f167i = false;
            animation.setDuration(1332L);
            C0057a.this.m167k(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            C0057a.this.f164f = 0.0f;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: a20.a$c */
    public @interface c {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a20.a$d */
    public class d {

        /* renamed from: a */
        public final RectF f173a = new RectF();

        /* renamed from: b */
        public final Paint f174b;

        /* renamed from: c */
        public final Paint f175c;

        /* renamed from: d */
        public float f176d;

        /* renamed from: e */
        public float f177e;

        /* renamed from: f */
        public float f178f;

        /* renamed from: g */
        public float f179g;

        /* renamed from: h */
        public float f180h;

        /* renamed from: i */
        public int[] f181i;

        /* renamed from: j */
        public int f182j;

        /* renamed from: k */
        public float f183k;

        /* renamed from: l */
        public float f184l;

        /* renamed from: m */
        public float f185m;

        /* renamed from: n */
        public boolean f186n;

        /* renamed from: o */
        public Path f187o;

        /* renamed from: p */
        public float f188p;

        /* renamed from: q */
        public double f189q;

        /* renamed from: r */
        public int f190r;

        /* renamed from: s */
        public int f191s;

        /* renamed from: t */
        public int f192t;

        /* renamed from: g */
        public void m176g() {
            this.f183k = 0.0f;
            this.f184l = 0.0f;
            this.f185m = 0.0f;
            this.f176d = 0.0f;
            this.f177e = 0.0f;
            this.f178f = 0.0f;
        }

        public d() {
            Paint paint = new Paint();
            this.f174b = paint;
            Paint paint2 = new Paint();
            this.f175c = paint2;
            this.f176d = 0.0f;
            this.f177e = 0.0f;
            this.f178f = 0.0f;
            this.f179g = 5.0f;
            this.f180h = 2.5f;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        /* renamed from: a */
        public void m170a(Canvas canvas, Rect rect) {
            float f11;
            Canvas canvas2;
            RectF rectF = this.f173a;
            rectF.set(rect);
            float f12 = this.f180h;
            rectF.inset(f12, f12);
            float f13 = this.f176d;
            float f14 = this.f178f;
            float f15 = (f13 + f14) * 360.0f;
            float f16 = ((this.f177e + f14) * 360.0f) - f15;
            if (f16 != 0.0f) {
                this.f174b.setColor(this.f192t);
                f11 = f15;
                canvas2 = canvas;
                canvas2.drawArc(rectF, f11, f16, false, this.f174b);
            } else {
                f11 = f15;
                canvas2 = canvas;
            }
            m171b(canvas2, f11, f16, rect);
        }

        /* renamed from: b */
        public final void m171b(Canvas canvas, float f11, float f12, Rect rect) {
            if (this.f186n) {
                Path path = this.f187o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f187o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f13 = (((int) this.f180h) / 2) * this.f188p;
                float fCos = (float) ((this.f189q * Math.cos(0.0d)) + rect.exactCenterX());
                float fSin = (float) ((this.f189q * Math.sin(0.0d)) + rect.exactCenterY());
                this.f187o.moveTo(0.0f, 0.0f);
                this.f187o.lineTo(this.f190r * this.f188p, 0.0f);
                Path path3 = this.f187o;
                float f14 = this.f190r;
                float f15 = this.f188p;
                path3.lineTo((f14 * f15) / 2.0f, this.f191s * f15);
                this.f187o.offset(fCos - f13, fSin);
                this.f187o.close();
                this.f175c.setColor(this.f192t);
                canvas.rotate((f11 + f12) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f187o, this.f175c);
            }
        }

        /* renamed from: c */
        public int m172c() {
            return this.f181i[m173d()];
        }

        /* renamed from: d */
        public final int m173d() {
            return (this.f182j + 1) % this.f181i.length;
        }

        /* renamed from: e */
        public int m174e() {
            return this.f181i[this.f182j];
        }

        /* renamed from: h */
        public void m177h(int i11) {
            this.f182j = i11;
            this.f192t = this.f181i[i11];
        }

        /* renamed from: j */
        public void m179j() {
            this.f183k = this.f176d;
            this.f184l = this.f177e;
            this.f185m = this.f178f;
        }

        /* renamed from: f */
        public void m175f() {
            m177h(m173d());
        }

        /* renamed from: i */
        public void m178i(int i11, int i12) {
            double dCeil;
            float fMin = Math.min(i11, i12);
            double d11 = this.f189q;
            if (d11 > 0.0d && fMin >= 0.0f) {
                dCeil = (fMin / 2.0f) - d11;
            } else {
                dCeil = Math.ceil(this.f179g / 2.0f);
            }
            this.f180h = (float) dCeil;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: b */
    public final int m158b(float f11, int i11, int i12) {
        return ((((i11 >> 24) & 255) + ((int) ((((i12 >> 24) & 255) - r0) * f11))) << 24) | ((((i11 >> 16) & 255) + ((int) ((((i12 >> 16) & 255) - r1) * f11))) << 16) | ((((i11 >> 8) & 255) + ((int) ((((i12 >> 8) & 255) - r2) * f11))) << 8) | ((i11 & 255) + ((int) (f11 * ((i12 & 255) - r8))));
    }

    /* renamed from: c */
    public float m159c(d dVar) {
        return (float) Math.toRadians(dVar.f179g / (dVar.f189q * 6.283185307179586d));
    }

    /* renamed from: d */
    public void m160d(float f11) {
        d dVar = this.f160b;
        if (dVar.f188p != f11) {
            dVar.f188p = f11;
            invalidateSelf();
        }
    }

    /* renamed from: e */
    public void m161e(@ColorInt int... iArr) {
        d dVar = this.f160b;
        dVar.f181i = iArr;
        dVar.m177h(0);
    }

    /* renamed from: f */
    public void m162f(float f11) {
        this.f160b.f178f = f11;
        invalidateSelf();
    }

    /* renamed from: g */
    public void m163g(float f11) {
        this.f161c = f11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f166h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f165g;
    }

    /* renamed from: i */
    public void m165i(float f11, float f12) {
        d dVar = this.f160b;
        dVar.f176d = f11;
        dVar.f177e = f12;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f168j;
    }

    /* renamed from: j */
    public final void m166j() {
        d dVar = this.f160b;
        a aVar = new a(dVar);
        aVar.setRepeatCount(-1);
        aVar.setRepeatMode(1);
        aVar.setInterpolator(f143k);
        aVar.setAnimationListener(new b(dVar));
        this.f163e = aVar;
    }

    /* renamed from: k */
    public void m167k(boolean z11) {
        d dVar = this.f160b;
        if (dVar.f186n != z11) {
            dVar.f186n = z11;
            invalidateSelf();
        }
    }

    /* renamed from: l */
    public void m168l(float f11, d dVar) {
        if (f11 > 0.75f) {
            dVar.f192t = m158b((f11 - 0.75f) / 0.25f, dVar.m174e(), dVar.m172c());
        }
    }

    /* renamed from: m */
    public void m169m(int i11) {
        if (i11 == 0) {
            m164h(56, 56, 12.5f, 3.0f, 12.0f, 6.0f);
        } else {
            m164h(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f160b.f174b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f168j) {
            return;
        }
        this.f163e.reset();
        this.f160b.m179j();
        d dVar = this.f160b;
        if (dVar.f177e != dVar.f176d) {
            this.f167i = true;
            this.f163e.setDuration(666L);
            this.f162d.startAnimation(this.f163e);
        } else {
            dVar.m177h(0);
            this.f160b.m176g();
            this.f163e.setDuration(1332L);
            this.f162d.startAnimation(this.f163e);
        }
        this.f168j = true;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f168j) {
            this.f162d.clearAnimation();
            this.f160b.m177h(0);
            this.f160b.m176g();
            m167k(false);
            m163g(0.0f);
            this.f168j = false;
        }
    }

    public C0057a(View view) {
        this.f162d = view;
        m161e(f154v);
        m169m(1);
        m166j();
    }

    /* renamed from: a */
    public void m157a(float f11, d dVar) {
        m168l(f11, dVar);
        float fFloor = (float) (Math.floor(dVar.f185m / 0.8f) + 1.0d);
        float fM159c = m159c(dVar);
        float f12 = dVar.f183k;
        float f13 = dVar.f184l;
        m165i(f12 + (((f13 - fM159c) - f12) * f11), f13);
        float f14 = dVar.f185m;
        m162f(f14 + ((fFloor - f14) * f11));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.f161c, bounds.exactCenterX(), bounds.exactCenterY());
        this.f160b.m170a(canvas, bounds);
        canvas.restoreToCount(iSave);
    }

    /* renamed from: h */
    public final void m164h(int i11, int i12, float f11, float f12, float f13, float f14) {
        float f15 = Resources.getSystem().getDisplayMetrics().density;
        this.f165g = i11 * f15;
        this.f166h = i12 * f15;
        this.f160b.m177h(0);
        float f16 = f12 * f15;
        this.f160b.f174b.setStrokeWidth(f16);
        d dVar = this.f160b;
        dVar.f179g = f16;
        dVar.f189q = f11 * f15;
        dVar.f190r = (int) (f13 * f15);
        dVar.f191s = (int) (f14 * f15);
        dVar.m178i((int) this.f165g, (int) this.f166h);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }
}
