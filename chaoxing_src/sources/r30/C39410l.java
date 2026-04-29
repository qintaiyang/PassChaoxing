package r30;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import r30.C39399a0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r30.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C39410l implements InterfaceC39400b {

    /* renamed from: r */
    @ColorInt
    public static final int f143146r = 0;

    /* renamed from: d */
    public final InterfaceC39398a f143148d;

    /* renamed from: e */
    public final float f143149e;

    /* renamed from: f */
    public final boolean f143150f;

    /* renamed from: g */
    public C39406h f143151g;

    /* renamed from: h */
    public Bitmap f143152h;

    /* renamed from: i */
    public final View f143153i;

    /* renamed from: j */
    public int f143154j;

    /* renamed from: k */
    public final ViewGroup f143155k;

    /* renamed from: p */
    public boolean f143160p;

    /* renamed from: q */
    @Nullable
    public Drawable f143161q;

    /* renamed from: c */
    public float f143147c = 16.0f;

    /* renamed from: l */
    public final int[] f143156l = new int[2];

    /* renamed from: m */
    public final int[] f143157m = new int[2];

    /* renamed from: n */
    public final ViewTreeObserver.OnPreDrawListener f143158n = new a();

    /* renamed from: o */
    public boolean f143159o = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r30.l$a */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C39410l.this.m160210j();
            return true;
        }
    }

    @Override // r30.InterfaceC39400b
    public void destroy() {
        mo160202e(false);
        this.f143148d.destroy();
        this.f143160p = false;
    }

    /* renamed from: h */
    public void m160208h(int i11, int i12) {
        mo160202e(true);
        C39399a0 c39399a0 = new C39399a0(this.f143149e);
        if (c39399a0.m160189b(i11, i12)) {
            this.f143153i.setWillNotDraw(true);
            return;
        }
        this.f143153i.setWillNotDraw(false);
        C39399a0.a aVarM160191d = c39399a0.m160191d(i11, i12);
        this.f143152h = Bitmap.createBitmap(aVarM160191d.f143141a, aVarM160191d.f143142b, this.f143148d.mo160184a());
        this.f143151g = new C39406h(this.f143152h);
        this.f143160p = true;
        m160210j();
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: a */
    public InterfaceC39407i mo160199a(boolean z11) {
        this.f143159o = z11;
        mo160202e(z11);
        this.f143153i.invalidate();
        return this;
    }

    @Override // r30.InterfaceC39400b
    /* renamed from: b */
    public void mo160193b() {
        m160208h(this.f143153i.getMeasuredWidth(), this.f143153i.getMeasuredHeight());
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: c */
    public InterfaceC39407i mo160200c(float f11) {
        this.f143147c = f11;
        return this;
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: d */
    public InterfaceC39407i mo160201d(int i11) {
        if (this.f143154j != i11) {
            this.f143154j = i11;
            this.f143153i.invalidate();
        }
        return this;
    }

    @Override // r30.InterfaceC39400b
    public boolean draw(Canvas canvas) {
        if (this.f143159o && this.f143160p) {
            if (canvas instanceof C39406h) {
                return false;
            }
            float width = this.f143153i.getWidth() / this.f143152h.getWidth();
            canvas.save();
            canvas.scale(width, this.f143153i.getHeight() / this.f143152h.getHeight());
            this.f143148d.mo160186c(canvas, this.f143152h);
            canvas.restore();
            if (this.f143150f) {
                C39409k.m160204a(canvas, this.f143153i.getContext(), this.f143153i.getWidth(), this.f143153i.getHeight());
            }
            int i11 = this.f143154j;
            if (i11 != 0) {
                canvas.drawColor(i11);
            }
        }
        return true;
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: e */
    public InterfaceC39407i mo160202e(boolean z11) {
        this.f143155k.getViewTreeObserver().removeOnPreDrawListener(this.f143158n);
        this.f143153i.getViewTreeObserver().removeOnPreDrawListener(this.f143158n);
        if (z11) {
            this.f143155k.getViewTreeObserver().addOnPreDrawListener(this.f143158n);
            if (this.f143155k.getWindowId() != this.f143153i.getWindowId()) {
                this.f143153i.getViewTreeObserver().addOnPreDrawListener(this.f143158n);
            }
        }
        return this;
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: f */
    public InterfaceC39407i mo160203f(@Nullable Drawable drawable) {
        this.f143161q = drawable;
        return this;
    }

    /* renamed from: g */
    public final void m160207g() {
        this.f143152h = this.f143148d.mo160187d(this.f143152h, this.f143147c);
        if (this.f143148d.mo160185b()) {
            return;
        }
        this.f143151g.setBitmap(this.f143152h);
    }

    /* renamed from: i */
    public final void m160209i() {
        this.f143155k.getLocationOnScreen(this.f143156l);
        this.f143153i.getLocationOnScreen(this.f143157m);
        int[] iArr = this.f143157m;
        int i11 = iArr[0];
        int[] iArr2 = this.f143156l;
        int i12 = i11 - iArr2[0];
        int i13 = iArr[1] - iArr2[1];
        float height = this.f143153i.getHeight() / this.f143152h.getHeight();
        float width = this.f143153i.getWidth() / this.f143152h.getWidth();
        this.f143151g.translate((-i12) / width, (-i13) / height);
        this.f143151g.scale(1.0f / width, 1.0f / height);
    }

    /* renamed from: j */
    public void m160210j() {
        if (this.f143159o && this.f143160p) {
            Drawable drawable = this.f143161q;
            if (drawable == null) {
                this.f143152h.eraseColor(0);
            } else {
                drawable.draw(this.f143151g);
            }
            this.f143151g.save();
            m160209i();
            this.f143155k.draw(this.f143151g);
            this.f143151g.restore();
            m160207g();
        }
    }

    public C39410l(@NonNull View view, @NonNull ViewGroup viewGroup, @ColorInt int i11, InterfaceC39398a interfaceC39398a, float f11, boolean z11) {
        this.f143155k = viewGroup;
        this.f143153i = view;
        this.f143154j = i11;
        this.f143148d = interfaceC39398a;
        this.f143149e = f11;
        this.f143150f = z11;
        m160208h(view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
