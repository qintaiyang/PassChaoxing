package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.gif.C5545a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p058c4.C3114l;
import p732l3.InterfaceC37310a;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GifDrawable extends Drawable implements C5545a.b, Animatable, Animatable2Compat {

    /* renamed from: l */
    public static final int f16316l = -1;

    /* renamed from: m */
    public static final int f16317m = 0;

    /* renamed from: n */
    public static final int f16318n = 119;

    /* renamed from: a */
    public final C5544a f16319a;

    /* renamed from: b */
    public boolean f16320b;

    /* renamed from: c */
    public boolean f16321c;

    /* renamed from: d */
    public boolean f16322d;

    /* renamed from: e */
    public boolean f16323e;

    /* renamed from: f */
    public int f16324f;

    /* renamed from: g */
    public int f16325g;

    /* renamed from: h */
    public boolean f16326h;

    /* renamed from: i */
    public Paint f16327i;

    /* renamed from: j */
    public Rect f16328j;

    /* renamed from: k */
    public List<Animatable2Compat.AnimationCallback> f16329k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.gif.GifDrawable$a */
    public static final class C5544a extends Drawable.ConstantState {

        /* renamed from: a */
        @VisibleForTesting
        public final C5545a f16330a;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }

        public C5544a(C5545a c5545a) {
            this.f16330a = c5545a;
        }
    }

    @Deprecated
    public GifDrawable(Context context, InterfaceC37310a interfaceC37310a, InterfaceC5447e interfaceC5447e, InterfaceC37618h<Bitmap> interfaceC37618h, int i11, int i12, Bitmap bitmap) {
        this(context, interfaceC37310a, interfaceC37618h, i11, i12, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: m */
    public void m18102m() {
        this.f16322d = true;
        this.f16319a.f16330a.m18112a();
    }

    /* renamed from: n */
    public final void m18103n() {
        this.f16324f = 0;
    }

    /* renamed from: q */
    public void m18106q(int i11) {
        if (i11 <= 0 && i11 != -1 && i11 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i11 != 0) {
            this.f16325g = i11;
        } else {
            int iM18120j = this.f16319a.f16330a.m18120j();
            this.f16325g = iM18120j != 0 ? iM18120j : -1;
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f16321c = true;
        m18103n();
        if (this.f16323e) {
            m18108s();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f16321c = false;
        m18109t();
    }

    /* renamed from: t */
    public final void m18109t() {
        this.f16320b = false;
        this.f16319a.f16330a.m18132w(this);
    }

    public GifDrawable(Context context, InterfaceC37310a interfaceC37310a, InterfaceC37618h<Bitmap> interfaceC37618h, int i11, int i12, Bitmap bitmap) {
        this(new C5544a(new C5545a(ComponentCallbacks2C5403c.m17360e(context), interfaceC37310a, i11, i12, interfaceC37618h, bitmap)));
    }

    /* renamed from: c */
    public ByteBuffer m18092c() {
        return this.f16319a.f16330a.m18113b();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
        List<Animatable2Compat.AnimationCallback> list = this.f16329k;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: d */
    public final Rect m18093d() {
        if (this.f16328j == null) {
            this.f16328j = new Rect();
        }
        return this.f16328j;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f16322d) {
            return;
        }
        if (this.f16326h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m18093d());
            this.f16326h = false;
        }
        canvas.drawBitmap(this.f16319a.f16330a.m18114c(), (Rect) null, m18093d(), m18098i());
    }

    /* renamed from: e */
    public Bitmap m18094e() {
        return this.f16319a.f16330a.m18116e();
    }

    /* renamed from: f */
    public int m18095f() {
        return this.f16319a.f16330a.m18117f();
    }

    /* renamed from: g */
    public int m18096g() {
        return this.f16319a.f16330a.m18115d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f16319a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f16319a.f16330a.m18119i();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f16319a.f16330a.m18122m();
    }

    /* renamed from: h */
    public InterfaceC37618h<Bitmap> m18097h() {
        return this.f16319a.f16330a.m18118h();
    }

    /* renamed from: i */
    public final Paint m18098i() {
        if (this.f16327i == null) {
            this.f16327i = new Paint(2);
        }
        return this.f16327i;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f16320b;
    }

    /* renamed from: j */
    public int m18099j() {
        return this.f16319a.f16330a.m18121l();
    }

    /* renamed from: k */
    public boolean m18100k() {
        return this.f16322d;
    }

    /* renamed from: l */
    public final void m18101l() {
        List<Animatable2Compat.AnimationCallback> list = this.f16329k;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f16329k.get(i11).onAnimationEnd(this);
            }
        }
    }

    /* renamed from: o */
    public void m18104o(InterfaceC37618h<Bitmap> interfaceC37618h, Bitmap bitmap) {
        this.f16319a.f16330a.m18126q(interfaceC37618h, bitmap);
    }

    /* renamed from: p */
    public void m18105p(boolean z11) {
        this.f16320b = z11;
    }

    /* renamed from: r */
    public void m18107r() {
        C3114l.m5079a(!this.f16320b, "You cannot restart a currently running animation.");
        this.f16319a.f16330a.m18127r();
        start();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void registerAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f16329k == null) {
            this.f16329k = new ArrayList();
        }
        this.f16329k.add(animationCallback);
    }

    /* renamed from: s */
    public final void m18108s() {
        C3114l.m5079a(!this.f16322d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f16319a.f16330a.m18117f() == 1) {
            invalidateSelf();
        } else {
            if (this.f16320b) {
                return;
            }
            this.f16320b = true;
            this.f16319a.f16330a.m18131v(this);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        C3114l.m5079a(!this.f16322d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f16323e = z11;
        if (!z11) {
            m18109t();
        } else if (this.f16321c) {
            m18108s();
        }
        return super.setVisible(z11, z12);
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean unregisterAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        List<Animatable2Compat.AnimationCallback> list = this.f16329k;
        if (list == null || animationCallback == null) {
            return false;
        }
        return list.remove(animationCallback);
    }

    @Override // com.bumptech.glide.load.resource.gif.C5545a.b
    /* renamed from: a */
    public void mo18090a() {
        if (m18091b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m18096g() == m18095f() - 1) {
            this.f16324f++;
        }
        int i11 = this.f16325g;
        if (i11 != -1 && this.f16324f >= i11) {
            m18101l();
            stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final Drawable.Callback m18091b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f16326h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        m18098i().setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m18098i().setColorFilter(colorFilter);
    }

    public GifDrawable(C5544a c5544a) {
        this.f16323e = true;
        this.f16325g = -1;
        this.f16319a = (C5544a) C3114l.m5082d(c5544a);
    }

    @VisibleForTesting
    public GifDrawable(C5545a c5545a, Paint paint) {
        this(new C5544a(c5545a));
        this.f16327i = paint;
    }
}
