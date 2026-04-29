package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.model.layer.C3686b;
import com.alibaba.android.arouter.utils.C3734b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p036b0.C2831a;
import p036b0.C2832b;
import p054c0.C3043d;
import p054c0.C3046g;
import p1105y.C41500a;
import p610h0.C33496v;
import p641i0.C33735f;
import p641i0.C33738i;
import p641i0.ChoreographerFrameCallbackC33736g;
import p669j0.C34999b;
import p669j0.C35007j;
import p669j0.InterfaceC35009l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: L */
    public static final int f6923L = 1;

    /* renamed from: M */
    public static final int f6924M = 2;

    /* renamed from: N */
    public static final int f6925N = -1;

    /* renamed from: A */
    public Canvas f6926A;

    /* renamed from: B */
    public Rect f6927B;

    /* renamed from: C */
    public RectF f6928C;

    /* renamed from: D */
    public Paint f6929D;

    /* renamed from: E */
    public Rect f6930E;

    /* renamed from: F */
    public Rect f6931F;

    /* renamed from: G */
    public RectF f6932G;

    /* renamed from: H */
    public RectF f6933H;

    /* renamed from: I */
    public Matrix f6934I;

    /* renamed from: J */
    public Matrix f6935J;

    /* renamed from: K */
    public boolean f6936K;

    /* renamed from: a */
    public C3677k f6937a;

    /* renamed from: b */
    public final ChoreographerFrameCallbackC33736g f6938b;

    /* renamed from: c */
    public boolean f6939c;

    /* renamed from: d */
    public boolean f6940d;

    /* renamed from: e */
    public boolean f6941e;

    /* renamed from: f */
    public OnVisibleAction f6942f;

    /* renamed from: g */
    public final ArrayList<InterfaceC3653c> f6943g;

    /* renamed from: h */
    public final ValueAnimator.AnimatorUpdateListener f6944h;

    /* renamed from: i */
    @Nullable
    public C2832b f6945i;

    /* renamed from: j */
    @Nullable
    public String f6946j;

    /* renamed from: k */
    @Nullable
    public InterfaceC3663d f6947k;

    /* renamed from: l */
    @Nullable
    public C2831a f6948l;

    /* renamed from: m */
    @Nullable
    public C3661c f6949m;

    /* renamed from: n */
    @Nullable
    public C3722z0 f6950n;

    /* renamed from: o */
    public boolean f6951o;

    /* renamed from: p */
    public boolean f6952p;

    /* renamed from: q */
    public boolean f6953q;

    /* renamed from: r */
    @Nullable
    public C3686b f6954r;

    /* renamed from: s */
    public int f6955s;

    /* renamed from: t */
    public boolean f6956t;

    /* renamed from: u */
    public boolean f6957u;

    /* renamed from: v */
    public boolean f6958v;

    /* renamed from: w */
    public RenderMode f6959w;

    /* renamed from: x */
    public boolean f6960x;

    /* renamed from: y */
    public final Matrix f6961y;

    /* renamed from: z */
    public Bitmap f6962z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OnVisibleAction {
        NONE,
        PLAY,
        RESUME
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.LottieDrawable$a */
    public class C3651a implements ValueAnimator.AnimatorUpdateListener {
        public C3651a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.f6954r != null) {
                LottieDrawable.this.f6954r.mo9492K(LottieDrawable.this.f6938b.m136636j());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.LottieDrawable$b */
    public class C3652b<T> extends C35007j<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35009l f6964d;

        public C3652b(InterfaceC35009l interfaceC35009l) {
            this.f6964d = interfaceC35009l;
        }

        @Override // p669j0.C35007j
        /* renamed from: a */
        public T mo47a(C34999b<T> c34999b) {
            return (T) this.f6964d.m139023a(c34999b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.LottieDrawable$c */
    public interface InterfaceC3653c {
        /* renamed from: a */
        void mo9356a(C3677k c3677k);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.airbnb.lottie.LottieDrawable$d */
    public @interface InterfaceC3654d {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: A */
    public final void m9263A() {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            return;
        }
        this.f6960x = this.f6959w.useSoftwareRendering(Build.VERSION.SDK_INT, c3677k.m9387t(), c3677k.m9381n());
    }

    /* renamed from: A0 */
    public final void m9264A0(RectF rectF, float f11, float f12) {
        rectF.set(rectF.left * f11, rectF.top * f12, rectF.right * f11, rectF.bottom * f12);
    }

    /* renamed from: B */
    public final void m9265B(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: B0 */
    public void m9266B0(boolean z11) {
        this.f6958v = z11;
    }

    /* renamed from: C */
    public final void m9267C(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: C0 */
    public void m9268C0(boolean z11) {
        if (z11 != this.f6953q) {
            this.f6953q = z11;
            C3686b c3686b = this.f6954r;
            if (c3686b != null) {
                c3686b.m9517P(z11);
            }
            invalidateSelf();
        }
    }

    /* renamed from: D0 */
    public boolean m9270D0(C3677k c3677k) {
        if (this.f6937a == c3677k) {
            return false;
        }
        this.f6936K = true;
        m9354z();
        this.f6937a = c3677k;
        m9350x();
        this.f6938b.m136650x(c3677k);
        m9308W0(this.f6938b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f6943g).iterator();
        while (it.hasNext()) {
            InterfaceC3653c interfaceC3653c = (InterfaceC3653c) it.next();
            if (interfaceC3653c != null) {
                interfaceC3653c.mo9356a(c3677k);
            }
            it.remove();
        }
        this.f6943g.clear();
        c3677k.m9393z(this.f6956t);
        m9263A();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: E */
    public void m9271E(Canvas canvas, Matrix matrix) {
        C3686b c3686b = this.f6954r;
        C3677k c3677k = this.f6937a;
        if (c3686b == null || c3677k == null) {
            return;
        }
        if (this.f6960x) {
            canvas.save();
            canvas.concat(matrix);
            m9349w0(canvas, c3686b);
            canvas.restore();
        } else {
            c3686b.mo9496c(canvas, matrix, this.f6955s);
        }
        this.f6936K = false;
    }

    /* renamed from: E0 */
    public void m9272E0(C3661c c3661c) {
        this.f6949m = c3661c;
        C2831a c2831a = this.f6948l;
        if (c2831a != null) {
            c2831a.m3054d(c3661c);
        }
    }

    /* renamed from: F */
    public final void m9273F(Canvas canvas) {
        C3686b c3686b = this.f6954r;
        C3677k c3677k = this.f6937a;
        if (c3686b == null || c3677k == null) {
            return;
        }
        this.f6961y.reset();
        if (!getBounds().isEmpty()) {
            this.f6961y.preScale(r2.width() / c3677k.m9369b().width(), r2.height() / c3677k.m9369b().height());
        }
        c3686b.mo9496c(canvas, this.f6961y, this.f6955s);
    }

    /* renamed from: F0 */
    public void m9274F0(final int i11) {
        if (this.f6937a == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.m0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f7041a.m9274F0(i11);
                }
            });
        } else {
            this.f6938b.m136651y(i11);
        }
    }

    /* renamed from: G */
    public void m9275G(boolean z11) {
        if (this.f6951o == z11) {
            return;
        }
        this.f6951o = z11;
        if (this.f6937a != null) {
            m9350x();
        }
    }

    /* renamed from: G0 */
    public void m9276G0(boolean z11) {
        this.f6940d = z11;
    }

    /* renamed from: H */
    public boolean m9277H() {
        return this.f6951o;
    }

    /* renamed from: H0 */
    public void m9278H0(InterfaceC3663d interfaceC3663d) {
        this.f6947k = interfaceC3663d;
        C2832b c2832b = this.f6945i;
        if (c2832b != null) {
            c2832b.m3060e(interfaceC3663d);
        }
    }

    @MainThread
    /* renamed from: I */
    public void m9279I() {
        this.f6943g.clear();
        this.f6938b.m136635g();
        if (isVisible()) {
            return;
        }
        this.f6942f = OnVisibleAction.NONE;
    }

    /* renamed from: I0 */
    public void m9280I0(@Nullable String str) {
        this.f6946j = str;
    }

    /* renamed from: J */
    public final void m9281J(int i11, int i12) {
        Bitmap bitmap = this.f6962z;
        if (bitmap == null || bitmap.getWidth() < i11 || this.f6962z.getHeight() < i12) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
            this.f6962z = bitmapCreateBitmap;
            this.f6926A.setBitmap(bitmapCreateBitmap);
            this.f6936K = true;
            return;
        }
        if (this.f6962z.getWidth() > i11 || this.f6962z.getHeight() > i12) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f6962z, 0, 0, i11, i12);
            this.f6962z = bitmapCreateBitmap2;
            this.f6926A.setBitmap(bitmapCreateBitmap2);
            this.f6936K = true;
        }
    }

    /* renamed from: J0 */
    public void m9282J0(boolean z11) {
        this.f6952p = z11;
    }

    /* renamed from: K */
    public final void m9283K() {
        if (this.f6926A != null) {
            return;
        }
        this.f6926A = new Canvas();
        this.f6933H = new RectF();
        this.f6934I = new Matrix();
        this.f6935J = new Matrix();
        this.f6927B = new Rect();
        this.f6928C = new RectF();
        this.f6929D = new C41500a();
        this.f6930E = new Rect();
        this.f6931F = new Rect();
        this.f6932G = new RectF();
    }

    /* renamed from: K0 */
    public void m9284K0(final int i11) {
        if (this.f6937a == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.b0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f6975a.m9284K0(i11);
                }
            });
        } else {
            this.f6938b.m136652z(i11 + 0.99f);
        }
    }

    /* renamed from: L0 */
    public void m9286L0(final String str) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.h0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f7006a.m9286L0(str);
                }
            });
            return;
        }
        C3046g c3046gM9379l = c3677k.m9379l(str);
        if (c3046gM9379l != null) {
            m9284K0((int) (c3046gM9379l.f3416b + c3046gM9379l.f3417c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + C3734b.f7400h);
    }

    /* renamed from: M */
    public boolean m9287M() {
        return this.f6953q;
    }

    /* renamed from: M0 */
    public void m9288M0(@FloatRange(from = 0.0d, m969to = 1.0d) final float f11) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.e0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f6996a.m9288M0(f11);
                }
            });
        } else {
            this.f6938b.m136652z(C33738i.m136665k(c3677k.m9385r(), this.f6937a.m9373f(), f11));
        }
    }

    /* renamed from: N */
    public C3677k m9289N() {
        return this.f6937a;
    }

    /* renamed from: N0 */
    public void m9290N0(final int i11, final int i12) {
        if (this.f6937a == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.a0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f6972a.m9290N0(i11, i12);
                }
            });
        } else {
            this.f6938b.m136630A(i11, i12 + 0.99f);
        }
    }

    /* renamed from: O0 */
    public void m9292O0(final String str) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f7342a.m9292O0(str);
                }
            });
            return;
        }
        C3046g c3046gM9379l = c3677k.m9379l(str);
        if (c3046gM9379l != null) {
            int i11 = (int) c3046gM9379l.f3416b;
            m9290N0(i11, ((int) c3046gM9379l.f3417c) + i11);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + C3734b.f7400h);
        }
    }

    /* renamed from: P0 */
    public void m9294P0(final String str, final String str2, final boolean z11) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.g0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f7000a.m9294P0(str, str2, z11);
                }
            });
            return;
        }
        C3046g c3046gM9379l = c3677k.m9379l(str);
        if (c3046gM9379l == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + C3734b.f7400h);
        }
        int i11 = (int) c3046gM9379l.f3416b;
        C3046g c3046gM9379l2 = this.f6937a.m9379l(str2);
        if (c3046gM9379l2 != null) {
            m9290N0(i11, (int) (c3046gM9379l2.f3416b + (z11 ? 1.0f : 0.0f)));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str2 + C3734b.f7400h);
    }

    /* renamed from: Q */
    public int m9295Q() {
        return (int) this.f6938b.m136637k();
    }

    /* renamed from: Q0 */
    public void m9296Q0(@FloatRange(from = 0.0d, m969to = 1.0d) final float f11, @FloatRange(from = 0.0d, m969to = 1.0d) final float f12) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.n0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f7173a.m9296Q0(f11, f12);
                }
            });
        } else {
            m9290N0((int) C33738i.m136665k(c3677k.m9385r(), this.f6937a.m9373f(), f11), (int) C33738i.m136665k(this.f6937a.m9385r(), this.f6937a.m9373f(), f12));
        }
    }

    /* renamed from: R0 */
    public void m9298R0(final int i11) {
        if (this.f6937a == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.c0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f6977a.m9298R0(i11);
                }
            });
        } else {
            this.f6938b.m136631B(i11);
        }
    }

    /* renamed from: S0 */
    public void m9300S0(final String str) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.i0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f7008a.m9300S0(str);
                }
            });
            return;
        }
        C3046g c3046gM9379l = c3677k.m9379l(str);
        if (c3046gM9379l != null) {
            m9298R0((int) c3046gM9379l.f3416b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + C3734b.f7400h);
    }

    @Nullable
    /* renamed from: T */
    public String m9301T() {
        return this.f6946j;
    }

    /* renamed from: T0 */
    public void m9302T0(final float f11) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.k0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k2) {
                    this.f7030a.m9302T0(f11);
                }
            });
        } else {
            m9298R0((int) C33738i.m136665k(c3677k.m9385r(), this.f6937a.m9373f(), f11));
        }
    }

    @Nullable
    /* renamed from: U */
    public C3690o0 m9303U(String str) {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            return null;
        }
        return c3677k.m9377j().get(str);
    }

    /* renamed from: U0 */
    public void m9304U0(boolean z11) {
        if (this.f6957u == z11) {
            return;
        }
        this.f6957u = z11;
        C3686b c3686b = this.f6954r;
        if (c3686b != null) {
            c3686b.mo9490I(z11);
        }
    }

    /* renamed from: V */
    public boolean m9305V() {
        return this.f6952p;
    }

    /* renamed from: V0 */
    public void m9306V0(boolean z11) {
        this.f6956t = z11;
        C3677k c3677k = this.f6937a;
        if (c3677k != null) {
            c3677k.m9393z(z11);
        }
    }

    /* renamed from: W */
    public float m9307W() {
        return this.f6938b.m136639m();
    }

    /* renamed from: W0 */
    public void m9308W0(@FloatRange(from = 0.0d, m969to = 1.0d) final float f11) {
        if (this.f6937a == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.l0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f7035a.m9308W0(f11);
                }
            });
            return;
        }
        C3665e.m9360a("Drawable#setProgress");
        this.f6938b.m136651y(this.f6937a.m9375h(f11));
        C3665e.m9361b("Drawable#setProgress");
    }

    /* renamed from: X */
    public float m9309X() {
        return this.f6938b.m136640n();
    }

    /* renamed from: X0 */
    public void m9310X0(RenderMode renderMode) {
        this.f6959w = renderMode;
        m9263A();
    }

    @Nullable
    /* renamed from: Y */
    public C3718x0 m9311Y() {
        C3677k c3677k = this.f6937a;
        if (c3677k != null) {
            return c3677k.m9382o();
        }
        return null;
    }

    /* renamed from: Y0 */
    public void m9312Y0(int i11) {
        this.f6938b.setRepeatCount(i11);
    }

    @FloatRange(from = 0.0d, m969to = 1.0d)
    /* renamed from: Z */
    public float m9313Z() {
        return this.f6938b.m136636j();
    }

    /* renamed from: Z0 */
    public void m9314Z0(int i11) {
        this.f6938b.setRepeatMode(i11);
    }

    /* renamed from: a0 */
    public RenderMode m9315a0() {
        return this.f6960x ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    /* renamed from: a1 */
    public void m9316a1(boolean z11) {
        this.f6941e = z11;
    }

    /* renamed from: b0 */
    public int m9317b0() {
        return this.f6938b.getRepeatCount();
    }

    /* renamed from: b1 */
    public void m9318b1(float f11) {
        this.f6938b.m136632C(f11);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: c0 */
    public int m9319c0() {
        return this.f6938b.getRepeatMode();
    }

    /* renamed from: d0 */
    public float m9321d0() {
        return this.f6938b.m136641o();
    }

    /* renamed from: d1 */
    public void m9322d1(C3722z0 c3722z0) {
        this.f6950n = c3722z0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        C3665e.m9360a("Drawable#draw");
        if (this.f6941e) {
            try {
                if (this.f6960x) {
                    m9349w0(canvas, this.f6954r);
                } else {
                    m9273F(canvas);
                }
            } catch (Throwable th2) {
                C33735f.m136626c("Lottie crashed in draw!", th2);
            }
        } else if (this.f6960x) {
            m9349w0(canvas, this.f6954r);
        } else {
            m9273F(canvas);
        }
        this.f6936K = false;
        C3665e.m9361b("Drawable#draw");
    }

    @Nullable
    /* renamed from: e0 */
    public C3722z0 m9323e0() {
        return this.f6950n;
    }

    /* renamed from: f1 */
    public boolean m9326f1() {
        return this.f6950n == null && this.f6937a.m9370c().size() > 0;
    }

    /* renamed from: g0 */
    public boolean m9327g0() {
        C3686b c3686b = this.f6954r;
        return c3686b != null && c3686b.m9515N();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6955s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            return -1;
        }
        return c3677k.m9369b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            return -1;
        }
        return c3677k.m9369b().width();
    }

    /* renamed from: h0 */
    public boolean m9328h0() {
        C3686b c3686b = this.f6954r;
        return c3686b != null && c3686b.m9516O();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f6936K) {
            return;
        }
        this.f6936K = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    /* renamed from: j0 */
    public boolean m9330j0() {
        ChoreographerFrameCallbackC33736g choreographerFrameCallbackC33736g = this.f6938b;
        if (choreographerFrameCallbackC33736g == null) {
            return false;
        }
        return choreographerFrameCallbackC33736g.isRunning();
    }

    /* renamed from: l0 */
    public boolean m9332l0() {
        return this.f6958v;
    }

    /* renamed from: m0 */
    public boolean m9333m0() {
        return this.f6938b.getRepeatCount() == -1;
    }

    /* renamed from: n0 */
    public boolean m9334n0() {
        return this.f6951o;
    }

    @Deprecated
    /* renamed from: o0 */
    public void m9335o0(boolean z11) {
        this.f6938b.setRepeatCount(z11 ? -1 : 0);
    }

    /* renamed from: p0 */
    public void m9336p0() {
        this.f6943g.clear();
        this.f6938b.m136643q();
        if (isVisible()) {
            return;
        }
        this.f6942f = OnVisibleAction.NONE;
    }

    @MainThread
    /* renamed from: q0 */
    public void m9337q0() {
        if (this.f6954r == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.j0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f7012a.m9337q0();
                }
            });
            return;
        }
        m9263A();
        if (m9348w() || m9317b0() == 0) {
            if (isVisible()) {
                this.f6938b.m136644r();
                this.f6942f = OnVisibleAction.NONE;
            } else {
                this.f6942f = OnVisibleAction.PLAY;
            }
        }
        if (m9348w()) {
            return;
        }
        m9274F0((int) (m9321d0() < 0.0f ? m9309X() : m9307W()));
        this.f6938b.m136635g();
        if (isVisible()) {
            return;
        }
        this.f6942f = OnVisibleAction.NONE;
    }

    /* renamed from: r */
    public void m9338r(Animator.AnimatorListener animatorListener) {
        this.f6938b.addListener(animatorListener);
    }

    /* renamed from: r0 */
    public void m9339r0() {
        this.f6938b.removeAllListeners();
    }

    @RequiresApi(api = 19)
    /* renamed from: s */
    public void m9340s(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f6938b.addPauseListener(animatorPauseListener);
    }

    /* renamed from: s0 */
    public void m9341s0() {
        this.f6938b.removeAllUpdateListeners();
        this.f6938b.addUpdateListener(this.f6944h);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m970to = 255) int i11) {
        this.f6955s = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        C33735f.m136628e("Use addColorFilter instead.");
    }

    /* renamed from: t */
    public void m9342t(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f6938b.addUpdateListener(animatorUpdateListener);
    }

    /* renamed from: t0 */
    public void m9343t0(Animator.AnimatorListener animatorListener) {
        this.f6938b.removeListener(animatorListener);
    }

    /* renamed from: u */
    public <T> void m9344u(final C3043d c3043d, final T t11, @Nullable final C35007j<T> c35007j) {
        C3686b c3686b = this.f6954r;
        if (c3686b == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.d0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f6979a.m9344u(c3043d, t11, c35007j);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c3043d == C3043d.f3409c) {
            c3686b.mo4852d(t11, c35007j);
        } else if (c3043d.m4845d() != null) {
            c3043d.m4845d().mo4852d(t11, c35007j);
        } else {
            List<C3043d> listM9351x0 = m9351x0(c3043d);
            for (int i11 = 0; i11 < listM9351x0.size(); i11++) {
                listM9351x0.get(i11).m4845d().mo4852d(t11, c35007j);
            }
            zIsEmpty = true ^ listM9351x0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t11 == InterfaceC3708s0.f7272E) {
                m9308W0(m9313Z());
            }
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: u0 */
    public void m9345u0(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f6938b.removePauseListener(animatorPauseListener);
    }

    /* renamed from: v */
    public <T> void m9346v(C3043d c3043d, T t11, InterfaceC35009l<T> interfaceC35009l) {
        m9344u(c3043d, t11, new C3652b(interfaceC35009l));
    }

    /* renamed from: v0 */
    public void m9347v0(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f6938b.removeUpdateListener(animatorUpdateListener);
    }

    /* renamed from: w */
    public final boolean m9348w() {
        return this.f6939c || this.f6940d;
    }

    /* renamed from: w0 */
    public final void m9349w0(Canvas canvas, C3686b c3686b) {
        if (this.f6937a == null || c3686b == null) {
            return;
        }
        m9283K();
        canvas.getMatrix(this.f6934I);
        canvas.getClipBounds(this.f6927B);
        m9265B(this.f6927B, this.f6928C);
        this.f6934I.mapRect(this.f6928C);
        m9267C(this.f6928C, this.f6927B);
        if (this.f6953q) {
            this.f6933H.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c3686b.mo9495a(this.f6933H, null, false);
        }
        this.f6934I.mapRect(this.f6933H);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m9264A0(this.f6933H, fWidth, fHeight);
        if (!m9329i0()) {
            RectF rectF = this.f6933H;
            Rect rect = this.f6927B;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f6933H.width());
        int iCeil2 = (int) Math.ceil(this.f6933H.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m9281J(iCeil, iCeil2);
        if (this.f6936K) {
            this.f6961y.set(this.f6934I);
            this.f6961y.preScale(fWidth, fHeight);
            Matrix matrix = this.f6961y;
            RectF rectF2 = this.f6933H;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f6962z.eraseColor(0);
            c3686b.mo9496c(this.f6926A, this.f6961y, this.f6955s);
            this.f6934I.invert(this.f6935J);
            this.f6935J.mapRect(this.f6932G, this.f6933H);
            m9267C(this.f6932G, this.f6931F);
        }
        this.f6930E.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f6962z, this.f6930E, this.f6931F, this.f6929D);
    }

    /* renamed from: x */
    public final void m9350x() {
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            return;
        }
        C3686b c3686b = new C3686b(this, C33496v.m135642a(c3677k), c3677k.m9378k(), c3677k);
        this.f6954r = c3686b;
        if (this.f6957u) {
            c3686b.mo9490I(true);
        }
        this.f6954r.m9517P(this.f6953q);
    }

    /* renamed from: x0 */
    public List<C3043d> m9351x0(C3043d c3043d) {
        if (this.f6954r == null) {
            C33735f.m136628e("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f6954r.mo4853g(c3043d, 0, arrayList, new C3043d(new String[0]));
        return arrayList;
    }

    /* renamed from: y */
    public void m9352y() {
        this.f6943g.clear();
        this.f6938b.cancel();
        if (isVisible()) {
            return;
        }
        this.f6942f = OnVisibleAction.NONE;
    }

    @MainThread
    /* renamed from: y0 */
    public void m9353y0() {
        if (this.f6954r == null) {
            this.f6943g.add(new InterfaceC3653c() { // from class: com.airbnb.lottie.f0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC3653c
                /* renamed from: a */
                public final void mo9356a(C3677k c3677k) {
                    this.f6998a.m9353y0();
                }
            });
            return;
        }
        m9263A();
        if (m9348w() || m9317b0() == 0) {
            if (isVisible()) {
                this.f6938b.m136648v();
                this.f6942f = OnVisibleAction.NONE;
            } else {
                this.f6942f = OnVisibleAction.RESUME;
            }
        }
        if (m9348w()) {
            return;
        }
        m9274F0((int) (m9321d0() < 0.0f ? m9309X() : m9307W()));
        this.f6938b.m136635g();
        if (isVisible()) {
            return;
        }
        this.f6942f = OnVisibleAction.NONE;
    }

    /* renamed from: z */
    public void m9354z() {
        if (this.f6938b.isRunning()) {
            this.f6938b.cancel();
            if (!isVisible()) {
                this.f6942f = OnVisibleAction.NONE;
            }
        }
        this.f6937a = null;
        this.f6954r = null;
        this.f6945i = null;
        this.f6938b.m136634f();
        invalidateSelf();
    }

    /* renamed from: z0 */
    public void m9355z0() {
        this.f6938b.m136649w();
    }

    public LottieDrawable() {
        ChoreographerFrameCallbackC33736g choreographerFrameCallbackC33736g = new ChoreographerFrameCallbackC33736g();
        this.f6938b = choreographerFrameCallbackC33736g;
        this.f6939c = true;
        this.f6940d = false;
        this.f6941e = false;
        this.f6942f = OnVisibleAction.NONE;
        this.f6943g = new ArrayList<>();
        C3651a c3651a = new C3651a();
        this.f6944h = c3651a;
        this.f6952p = false;
        this.f6953q = true;
        this.f6955s = 255;
        this.f6959w = RenderMode.AUTOMATIC;
        this.f6960x = false;
        this.f6961y = new Matrix();
        this.f6936K = false;
        choreographerFrameCallbackC33736g.addUpdateListener(c3651a);
    }

    @Nullable
    /* renamed from: L */
    public Bitmap m9285L(String str) {
        C2832b c2832bM9299S = m9299S();
        if (c2832bM9299S != null) {
            return c2832bM9299S.m3056a(str);
        }
        return null;
    }

    @Nullable
    /* renamed from: O */
    public final Context m9291O() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    /* renamed from: P */
    public final C2831a m9293P() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f6948l == null) {
            this.f6948l = new C2831a(getCallback(), this.f6949m);
        }
        return this.f6948l;
    }

    @Nullable
    @Deprecated
    /* renamed from: R */
    public Bitmap m9297R(String str) {
        C3690o0 c3690o0;
        C2832b c2832bM9299S = m9299S();
        if (c2832bM9299S != null) {
            return c2832bM9299S.m3056a(str);
        }
        C3677k c3677k = this.f6937a;
        if (c3677k == null) {
            c3690o0 = null;
        } else {
            c3690o0 = c3677k.m9377j().get(str);
        }
        if (c3690o0 == null) {
            return null;
        }
        return c3690o0.m9518a();
    }

    /* renamed from: S */
    public final C2832b m9299S() {
        if (getCallback() == null) {
            return null;
        }
        C2832b c2832b = this.f6945i;
        if (c2832b != null && !c2832b.m3058c(m9291O())) {
            this.f6945i = null;
        }
        if (this.f6945i == null) {
            this.f6945i = new C2832b(getCallback(), this.f6946j, this.f6947k, this.f6937a.m9377j());
        }
        return this.f6945i;
    }

    /* renamed from: c1 */
    public void m9320c1(Boolean bool) {
        this.f6939c = bool.booleanValue();
    }

    @Nullable
    /* renamed from: e1 */
    public Bitmap m9324e1(String str, @Nullable Bitmap bitmap) {
        C2832b c2832bM9299S = m9299S();
        if (c2832bM9299S == null) {
            C33735f.m136628e("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapM3061f = c2832bM9299S.m3061f(str, bitmap);
        invalidateSelf();
        return bitmapM3061f;
    }

    @Nullable
    /* renamed from: f0 */
    public Typeface m9325f0(String str, String str2) {
        C2831a c2831aM9293P = m9293P();
        if (c2831aM9293P != null) {
            return c2831aM9293P.m3052b(str, str2);
        }
        return null;
    }

    /* renamed from: i0 */
    public final boolean m9329i0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (!(((View) callback).getParent() instanceof ViewGroup)) {
            return false;
        }
        return !((ViewGroup) r0).getClipChildren();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m9330j0();
    }

    /* renamed from: k0 */
    public boolean m9331k0() {
        if (isVisible()) {
            return this.f6938b.isRunning();
        }
        OnVisibleAction onVisibleAction = this.f6942f;
        if (onVisibleAction != OnVisibleAction.PLAY && onVisibleAction != OnVisibleAction.RESUME) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z11, z12);
        if (z11) {
            OnVisibleAction onVisibleAction = this.f6942f;
            if (onVisibleAction == OnVisibleAction.PLAY) {
                m9337q0();
                return visible;
            }
            if (onVisibleAction == OnVisibleAction.RESUME) {
                m9353y0();
                return visible;
            }
        } else {
            if (this.f6938b.isRunning()) {
                m9336p0();
                this.f6942f = OnVisibleAction.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f6942f = OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m9337q0();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        m9279I();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    @Deprecated
    /* renamed from: D */
    public void m9269D() {
    }
}
