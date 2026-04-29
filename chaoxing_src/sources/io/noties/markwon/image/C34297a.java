package io.noties.markwon.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.image.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34297a extends Drawable {

    /* renamed from: a */
    public final String f129779a;

    /* renamed from: b */
    public final AbstractC34298b f129780b;

    /* renamed from: c */
    public final C34304h f129781c;

    /* renamed from: d */
    public final AbstractC34305i f129782d;

    /* renamed from: e */
    public final Drawable f129783e;

    /* renamed from: f */
    public Drawable f129784f;

    /* renamed from: g */
    public Drawable.Callback f129785g;

    /* renamed from: h */
    public int f129786h;

    /* renamed from: i */
    public float f129787i;

    /* renamed from: j */
    public boolean f129788j;

    /* renamed from: k */
    public boolean f129789k = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.image.a$a */
    public class a implements Drawable.Callback {

        /* renamed from: a */
        public final Drawable.Callback f129790a;

        public a(@NonNull Drawable.Callback callback) {
            this.f129790a = callback;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            this.f129790a.invalidateDrawable(C34297a.this);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
            this.f129790a.scheduleDrawable(C34297a.this, runnable, j11);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            this.f129790a.unscheduleDrawable(C34297a.this, runnable);
        }
    }

    /* renamed from: o */
    public void m137732o(@Nullable Drawable.Callback callback) {
        this.f129785g = callback == null ? null : new a(callback);
        super.setCallback(callback);
        if (this.f129785g == null) {
            Drawable drawable = this.f129784f;
            if (drawable != null) {
                drawable.setCallback(null);
                Object obj = this.f129784f;
                if (obj instanceof Animatable) {
                    Animatable animatable = (Animatable) obj;
                    boolean zIsRunning = animatable.isRunning();
                    this.f129789k = zIsRunning;
                    if (zIsRunning) {
                        animatable.stop();
                    }
                }
            }
            this.f129780b.mo137550a(this);
            return;
        }
        Drawable drawable2 = this.f129784f;
        if (drawable2 != null && drawable2.getCallback() == null) {
            this.f129784f.setCallback(this.f129785g);
        }
        Drawable drawable3 = this.f129784f;
        boolean z11 = drawable3 == null || drawable3 == this.f129783e;
        if (drawable3 != null) {
            drawable3.setCallback(this.f129785g);
            Object obj2 = this.f129784f;
            if ((obj2 instanceof Animatable) && this.f129789k) {
                ((Animatable) obj2).start();
            }
        }
        if (z11) {
            this.f129780b.mo137551b(this);
        }
    }

    /* renamed from: q */
    public void m137734q(@NonNull Drawable drawable) {
        this.f129789k = false;
        Drawable drawable2 = this.f129784f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f129784f = drawable;
        m137728j();
    }

    @NonNull
    /* renamed from: m */
    public static Rect m137718m(@Nullable Drawable drawable) {
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            if (!bounds.isEmpty()) {
                return bounds;
            }
            Rect rectM137743c = AbstractC34302f.m137743c(drawable);
            if (!rectM137743c.isEmpty()) {
                return rectM137743c;
            }
        }
        return new Rect(0, 0, 1, 1);
    }

    /* renamed from: a */
    public void m137719a() {
        Bitmap bitmap;
        Drawable drawable = this.f129784f;
        if (drawable != null) {
            drawable.setCallback(null);
            Drawable drawable2 = this.f129784f;
            if ((drawable2 instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable2).getBitmap()) != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            this.f129784f = null;
            setBounds(0, 0, 0, 0);
        }
    }

    @NonNull
    /* renamed from: b */
    public String m137720b() {
        return this.f129779a;
    }

    @Nullable
    /* renamed from: c */
    public C34304h m137721c() {
        return this.f129781c;
    }

    @NonNull
    /* renamed from: d */
    public AbstractC34305i m137722d() {
        return this.f129782d;
    }

    /* renamed from: e */
    public float m137723e() {
        return this.f129787i;
    }

    /* renamed from: f */
    public int m137724f() {
        return this.f129786h;
    }

    /* renamed from: g */
    public Drawable m137725g() {
        return this.f129784f;
    }

    /* renamed from: h */
    public boolean m137726h() {
        return this.f129786h > 0;
    }

    /* renamed from: i */
    public boolean m137727i() {
        return this.f129784f != null;
    }

    /* renamed from: j */
    public final void m137728j() {
        if (this.f129786h == 0) {
            this.f129788j = true;
            setBounds(m137718m(this.f129784f));
            return;
        }
        this.f129788j = false;
        Rect rectM137731n = m137731n();
        this.f129784f.setBounds(rectM137731n);
        this.f129784f.setCallback(this.f129785g);
        setBounds(rectM137731n);
        invalidateSelf();
    }

    /* renamed from: k */
    public void m137729k(int i11, float f11) {
        this.f129786h = i11;
        this.f129787i = f11;
        if (this.f129788j) {
            m137728j();
        }
    }

    @NonNull
    /* renamed from: n */
    public final Rect m137731n() {
        return this.f129782d.mo137507a(this);
    }

    /* renamed from: p */
    public void m137733p(@NonNull Drawable drawable) {
        Drawable drawable2 = this.f129784f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        Rect bounds = drawable.getBounds();
        if (!bounds.isEmpty()) {
            this.f129784f = drawable;
            drawable.setCallback(this.f129785g);
            setBounds(bounds);
            this.f129788j = false;
            return;
        }
        Rect rectM137743c = AbstractC34302f.m137743c(drawable);
        if (rectM137743c.isEmpty()) {
            drawable.setBounds(0, 0, 1, 1);
        } else {
            drawable.setBounds(rectM137743c);
        }
        setBounds(drawable.getBounds());
        m137734q(drawable);
    }

    @NonNull
    public String toString() {
        return "AsyncDrawable{destination='" + this.f129779a + "', imageSize=" + this.f129781c + ", result=" + this.f129784f + ", canvasWidth=" + this.f129786h + ", textSize=" + this.f129787i + ", waitingForDimensions=" + this.f129788j + '}';
    }

    public C34297a(@NonNull String str, @NonNull AbstractC34298b abstractC34298b, @NonNull AbstractC34305i abstractC34305i, @Nullable C34304h c34304h) {
        this.f129779a = str;
        this.f129780b = abstractC34298b;
        this.f129782d = abstractC34305i;
        this.f129781c = c34304h;
        Drawable drawableMo137552d = abstractC34298b.mo137552d(this);
        this.f129783e = drawableMo137552d;
        if (drawableMo137552d != null) {
            m137733p(drawableMo137552d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (m137727i()) {
            this.f129784f.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (m137727i()) {
            return this.f129784f.getIntrinsicHeight();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (m137727i()) {
            return this.f129784f.getIntrinsicWidth();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (m137727i()) {
            return this.f129784f.getOpacity();
        }
        return -2;
    }

    /* renamed from: l */
    public boolean m137730l() {
        if (getCallback() != null) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m970to = 255) int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
