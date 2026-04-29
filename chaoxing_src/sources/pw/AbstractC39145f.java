package pw;

import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import p793nw.AbstractC38023b;
import p793nw.AbstractC38024c;
import p793nw.C38022a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pw.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC39145f extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {

    /* renamed from: d */
    public float f142323d;

    /* renamed from: e */
    public float f142324e;

    /* renamed from: f */
    public int f142325f;

    /* renamed from: g */
    public int f142326g;

    /* renamed from: h */
    public int f142327h;

    /* renamed from: i */
    public int f142328i;

    /* renamed from: j */
    public int f142329j;

    /* renamed from: k */
    public int f142330k;

    /* renamed from: l */
    public float f142331l;

    /* renamed from: m */
    public float f142332m;

    /* renamed from: n */
    public ValueAnimator f142333n;

    /* renamed from: s */
    public static final Rect f142312s = new Rect();

    /* renamed from: t */
    public static final Property<AbstractC39145f, Integer> f142313t = new c("rotateX");

    /* renamed from: u */
    public static final Property<AbstractC39145f, Integer> f142314u = new d("rotate");

    /* renamed from: v */
    public static final Property<AbstractC39145f, Integer> f142315v = new e("rotateY");

    /* renamed from: w */
    public static final Property<AbstractC39145f, Integer> f142316w = new f("translateX");

    /* renamed from: x */
    public static final Property<AbstractC39145f, Integer> f142317x = new g("translateY");

    /* renamed from: y */
    public static final Property<AbstractC39145f, Float> f142318y = new h("translateXPercentage");

    /* renamed from: z */
    public static final Property<AbstractC39145f, Float> f142319z = new i("translateYPercentage");

    /* renamed from: A */
    public static final Property<AbstractC39145f, Float> f142308A = new j("scaleX");

    /* renamed from: B */
    public static final Property<AbstractC39145f, Float> f142309B = new k("scaleY");

    /* renamed from: C */
    public static final Property<AbstractC39145f, Float> f142310C = new a("scale");

    /* renamed from: D */
    public static final Property<AbstractC39145f, Integer> f142311D = new b("alpha");

    /* renamed from: a */
    public float f142320a = 1.0f;

    /* renamed from: b */
    public float f142321b = 1.0f;

    /* renamed from: c */
    public float f142322c = 1.0f;

    /* renamed from: o */
    public int f142334o = 255;

    /* renamed from: p */
    public Rect f142335p = f142312s;

    /* renamed from: q */
    public Camera f142336q = new Camera();

    /* renamed from: r */
    public Matrix f142337r = new Matrix();

    /* renamed from: b */
    public abstract void mo159366b(Canvas canvas);

    /* renamed from: d */
    public abstract int mo159367d();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 1;
    }

    /* renamed from: s */
    public abstract ValueAnimator mo159363s();

    /* renamed from: v */
    public abstract void mo159368v(int color);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$a */
    public class a extends AbstractC38023b<AbstractC39145f> {
        public a(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC39145f object) {
            return Float.valueOf(object.m159387k());
        }

        @Override // p793nw.AbstractC38023b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156616b(AbstractC39145f object, float value) {
            object.m159372D(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$b */
    public class b extends AbstractC38024c<AbstractC39145f> {
        public b(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC39145f object) {
            return Integer.valueOf(object.getAlpha());
        }

        @Override // p793nw.AbstractC38024c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156618b(AbstractC39145f object, int value) {
            object.setAlpha(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$c */
    public class c extends AbstractC38024c<AbstractC39145f> {
        public c(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC39145f object) {
            return Integer.valueOf(object.m159385i());
        }

        @Override // p793nw.AbstractC38024c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156618b(AbstractC39145f object, int value) {
            object.m159370B(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$d */
    public class d extends AbstractC38024c<AbstractC39145f> {
        public d(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC39145f object) {
            return Integer.valueOf(object.m159384h());
        }

        @Override // p793nw.AbstractC38024c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156618b(AbstractC39145f object, int value) {
            object.m159369A(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$e */
    public class e extends AbstractC38024c<AbstractC39145f> {
        public e(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC39145f object) {
            return Integer.valueOf(object.m159386j());
        }

        @Override // p793nw.AbstractC38024c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156618b(AbstractC39145f object, int value) {
            object.m159371C(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$f */
    public class f extends AbstractC38024c<AbstractC39145f> {
        public f(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC39145f object) {
            return Integer.valueOf(object.m159390n());
        }

        @Override // p793nw.AbstractC38024c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156618b(AbstractC39145f object, int value) {
            object.m159375G(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$g */
    public class g extends AbstractC38024c<AbstractC39145f> {
        public g(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC39145f object) {
            return Integer.valueOf(object.m159392p());
        }

        @Override // p793nw.AbstractC38024c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156618b(AbstractC39145f object, int value) {
            object.m159377I(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$h */
    public class h extends AbstractC38023b<AbstractC39145f> {
        public h(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC39145f object) {
            return Float.valueOf(object.m159391o());
        }

        @Override // p793nw.AbstractC38023b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156616b(AbstractC39145f object, float value) {
            object.m159376H(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$i */
    public class i extends AbstractC38023b<AbstractC39145f> {
        public i(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC39145f object) {
            return Float.valueOf(object.m159393q());
        }

        @Override // p793nw.AbstractC38023b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156616b(AbstractC39145f object, float value) {
            object.m159378J(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$j */
    public class j extends AbstractC38023b<AbstractC39145f> {
        public j(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC39145f object) {
            return Float.valueOf(object.m159388l());
        }

        @Override // p793nw.AbstractC38023b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156616b(AbstractC39145f object, float value) {
            object.m159373E(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pw.f$k */
    public class k extends AbstractC38023b<AbstractC39145f> {
        public k(String name) {
            super(name);
        }

        @Override // android.util.Property
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC39145f object) {
            return Float.valueOf(object.m159389m());
        }

        @Override // p793nw.AbstractC38023b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo156616b(AbstractC39145f object, float value) {
            object.m159374F(value);
        }
    }

    /* renamed from: A */
    public void m159369A(int rotate) {
        this.f142330k = rotate;
    }

    /* renamed from: B */
    public void m159370B(int rotateX) {
        this.f142326g = rotateX;
    }

    /* renamed from: C */
    public void m159371C(int rotateY) {
        this.f142327h = rotateY;
    }

    /* renamed from: D */
    public void m159372D(float scale) {
        this.f142320a = scale;
        m159373E(scale);
        m159374F(scale);
    }

    /* renamed from: E */
    public void m159373E(float scaleX) {
        this.f142321b = scaleX;
    }

    /* renamed from: F */
    public void m159374F(float scaleY) {
        this.f142322c = scaleY;
    }

    /* renamed from: G */
    public void m159375G(int translateX) {
        this.f142328i = translateX;
    }

    /* renamed from: H */
    public void m159376H(float translateXPercentage) {
        this.f142331l = translateXPercentage;
    }

    /* renamed from: I */
    public void m159377I(int translateY) {
        this.f142329j = translateY;
    }

    /* renamed from: J */
    public void m159378J(float translateYPercentage) {
        this.f142332m = translateYPercentage;
    }

    /* renamed from: c */
    public int m159380c() {
        return this.f142325f;
    }

    /* renamed from: e */
    public Rect m159381e() {
        return this.f142335p;
    }

    /* renamed from: f */
    public float m159382f() {
        return this.f142323d;
    }

    /* renamed from: g */
    public float m159383g() {
        return this.f142324e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f142334o;
    }

    /* renamed from: h */
    public int m159384h() {
        return this.f142330k;
    }

    /* renamed from: i */
    public int m159385i() {
        return this.f142326g;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return C38022a.m156608a(this.f142333n);
    }

    /* renamed from: j */
    public int m159386j() {
        return this.f142327h;
    }

    /* renamed from: k */
    public float m159387k() {
        return this.f142320a;
    }

    /* renamed from: l */
    public float m159388l() {
        return this.f142321b;
    }

    /* renamed from: m */
    public float m159389m() {
        return this.f142322c;
    }

    /* renamed from: n */
    public int m159390n() {
        return this.f142328i;
    }

    /* renamed from: o */
    public float m159391o() {
        return this.f142331l;
    }

    /* renamed from: p */
    public int m159392p() {
        return this.f142329j;
    }

    /* renamed from: q */
    public float m159393q() {
        return this.f142332m;
    }

    /* renamed from: r */
    public ValueAnimator m159394r() {
        if (this.f142333n == null) {
            this.f142333n = mo159363s();
        }
        ValueAnimator valueAnimator = this.f142333n;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(this);
            this.f142333n.setStartDelay(this.f142325f);
        }
        return this.f142333n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.f142334o = alpha;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (C38022a.m156610c(this.f142333n)) {
            return;
        }
        ValueAnimator valueAnimatorM159394r = m159394r();
        this.f142333n = valueAnimatorM159394r;
        if (valueAnimatorM159394r == null) {
            return;
        }
        C38022a.m156611d(valueAnimatorM159394r);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (C38022a.m156610c(this.f142333n)) {
            this.f142333n.removeAllUpdateListeners();
            this.f142333n.end();
            m159395t();
        }
    }

    /* renamed from: t */
    public void m159395t() {
        this.f142320a = 1.0f;
        this.f142326g = 0;
        this.f142327h = 0;
        this.f142328i = 0;
        this.f142329j = 0;
        this.f142330k = 0;
        this.f142331l = 0.0f;
        this.f142332m = 0.0f;
    }

    /* renamed from: u */
    public AbstractC39145f m159396u(int animationDelay) {
        this.f142325f = animationDelay;
        return this;
    }

    /* renamed from: w */
    public void m159397w(int left, int top2, int right, int bottom) {
        this.f142335p = new Rect(left, top2, right, bottom);
        m159399y(m159381e().centerX());
        m159400z(m159381e().centerY());
    }

    /* renamed from: x */
    public void m159398x(Rect drawBounds) {
        m159397w(drawBounds.left, drawBounds.top, drawBounds.right, drawBounds.bottom);
    }

    /* renamed from: y */
    public void m159399y(float pivotX) {
        this.f142323d = pivotX;
    }

    /* renamed from: z */
    public void m159400z(float pivotY) {
        this.f142324e = pivotY;
    }

    /* renamed from: a */
    public Rect m159379a(Rect rect) {
        int iMin = Math.min(rect.width(), rect.height());
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int i11 = iMin / 2;
        return new Rect(iCenterX - i11, iCenterY - i11, iCenterX + i11, iCenterY + i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iM159390n = m159390n();
        if (iM159390n == 0) {
            iM159390n = (int) (getBounds().width() * m159391o());
        }
        int iM159392p = m159392p();
        if (iM159392p == 0) {
            iM159392p = (int) (getBounds().height() * m159393q());
        }
        canvas.translate(iM159390n, iM159392p);
        canvas.scale(m159388l(), m159389m(), m159382f(), m159383g());
        canvas.rotate(m159384h(), m159382f(), m159383g());
        if (m159385i() != 0 || m159386j() != 0) {
            this.f142336q.save();
            this.f142336q.rotateX(m159385i());
            this.f142336q.rotateY(m159386j());
            this.f142336q.getMatrix(this.f142337r);
            this.f142337r.preTranslate(-m159382f(), -m159383g());
            this.f142337r.postTranslate(m159382f(), m159383g());
            this.f142336q.restore();
            canvas.concat(this.f142337r);
        }
        mo159366b(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable who) {
        invalidateSelf();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        m159398x(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable who, Runnable what) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable who, Runnable what, long when) {
    }
}
