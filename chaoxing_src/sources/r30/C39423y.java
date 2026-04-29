package r30;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import r30.C39399a0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 31)
/* renamed from: r30.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39423y implements InterfaceC39400b {

    /* renamed from: e */
    public final BlurView f143165e;

    /* renamed from: f */
    public final BlurTarget f143166f;

    /* renamed from: h */
    public final float f143168h;

    /* renamed from: i */
    public final boolean f143169i;

    /* renamed from: j */
    public Drawable f143170j;

    /* renamed from: k */
    public int f143171k;

    /* renamed from: p */
    @Nullable
    public Bitmap f143176p;

    /* renamed from: q */
    @Nullable
    public C39424z f143177q;

    /* renamed from: c */
    public final int[] f143163c = new int[2];

    /* renamed from: d */
    public final int[] f143164d = new int[2];

    /* renamed from: g */
    public final RenderNode f143167g = C39405g.m160198a("BlurView node");

    /* renamed from: l */
    public float f143172l = 1.0f;

    /* renamed from: m */
    public boolean f143173m = true;

    /* renamed from: n */
    public float f143174n = 0.0f;

    /* renamed from: o */
    public float f143175o = 0.0f;

    @Override // r30.InterfaceC39407i
    /* renamed from: a */
    public InterfaceC39407i mo160199a(boolean z11) {
        this.f143173m = z11;
        this.f143165e.invalidate();
        return this;
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: c */
    public InterfaceC39407i mo160200c(float f11) {
        this.f143172l = f11;
        m160223g();
        return this;
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: d */
    public InterfaceC39407i mo160201d(int i11) {
        if (this.f143171k != i11) {
            this.f143171k = i11;
            this.f143165e.invalidate();
        }
        return this;
    }

    @Override // r30.InterfaceC39400b
    public void destroy() {
        this.f143167g.discardDisplayList();
        C39424z c39424z = this.f143177q;
        if (c39424z != null) {
            c39424z.destroy();
            this.f143177q = null;
        }
    }

    @Override // r30.InterfaceC39400b
    public boolean draw(Canvas canvas) {
        if (!this.f143173m) {
            return true;
        }
        this.f143166f.getLocationOnScreen(this.f143163c);
        this.f143165e.getLocationOnScreen(this.f143164d);
        if (canvas.isHardwareAccelerated()) {
            m160227k(canvas);
        } else {
            m160229m(canvas);
        }
        return true;
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: f */
    public InterfaceC39407i mo160203f(@Nullable Drawable drawable) {
        this.f143170j = drawable;
        return this;
    }

    /* renamed from: g */
    public final void m160223g() {
        float f11 = this.f143172l * this.f143168h;
        this.f143167g.setRenderEffect(RenderEffect.createBlurEffect(f11, f11, Shader.TileMode.CLAMP));
    }

    /* renamed from: h */
    public final void m160224h() {
        RecordingCanvas recordingCanvasBeginRecording = this.f143167g.beginRecording();
        Drawable drawable = this.f143170j;
        if (drawable != null) {
            drawable.draw(recordingCanvasBeginRecording);
        }
        recordingCanvasBeginRecording.drawRenderNode(this.f143166f.f126490a);
        m160223g();
        this.f143167g.endRecording();
    }

    /* renamed from: i */
    public final int m160225i() {
        return this.f143164d[0] - this.f143163c[0];
    }

    /* renamed from: j */
    public final int m160226j() {
        return this.f143164d[1] - this.f143163c[1];
    }

    /* renamed from: l */
    public final void m160228l(Canvas canvas, C39399a0.a aVar, C39399a0.a aVar2) {
        float f11 = aVar.f143142b / aVar2.f143142b;
        float f12 = aVar.f143141a / aVar2.f143141a;
        canvas.translate((-m160225i()) / f12, (-m160226j()) / f11);
        canvas.scale(1.0f / f12, 1.0f / f11);
    }

    /* renamed from: m */
    public final void m160229m(Canvas canvas) {
        C39399a0 c39399a0 = new C39399a0(this.f143168h);
        C39399a0.a aVar = new C39399a0.a(this.f143165e.getWidth(), this.f143165e.getHeight());
        C39399a0.a aVarM160192e = c39399a0.m160192e(aVar);
        Bitmap bitmap = this.f143176p;
        if (bitmap == null || bitmap.getWidth() != aVarM160192e.f143141a || this.f143176p.getHeight() != aVarM160192e.f143142b) {
            this.f143176p = Bitmap.createBitmap(aVarM160192e.f143141a, aVarM160192e.f143142b, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas2 = new Canvas(this.f143176p);
        canvas2.save();
        m160228l(canvas2, aVar, aVarM160192e);
        Drawable drawable = this.f143170j;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        this.f143166f.draw(canvas2);
        canvas2.restore();
        if (this.f143177q == null) {
            this.f143177q = new C39424z(this.f143165e.getContext());
        }
        this.f143177q.mo160187d(this.f143176p, this.f143172l);
        canvas.save();
        canvas.scale(aVar.f143141a / aVarM160192e.f143141a, aVar.f143142b / aVarM160192e.f143142b);
        this.f143177q.mo160186c(canvas, this.f143176p);
        canvas.restore();
        if (this.f143169i) {
            C39409k.m160204a(canvas, this.f143165e.getContext(), this.f143165e.getWidth(), this.f143165e.getHeight());
        }
        int i11 = this.f143171k;
        if (i11 != 0) {
            canvas.drawColor(i11);
        }
    }

    /* renamed from: n */
    public void m160230n(float f11) {
        this.f143167g.setRotationZ(-f11);
    }

    /* renamed from: o */
    public void m160231o(float f11) {
        this.f143167g.setScaleX(1.0f / f11);
    }

    /* renamed from: p */
    public void m160232p(float f11) {
        this.f143167g.setScaleY(1.0f / f11);
    }

    /* renamed from: q */
    public void m160233q(float f11) {
        this.f143167g.setTranslationX(this.f143174n - f11);
    }

    /* renamed from: r */
    public void m160234r(float f11) {
        this.f143167g.setTranslationY(this.f143175o - f11);
    }

    /* renamed from: s */
    public void m160235s(float f11) {
        this.f143167g.setTranslationZ(-f11);
    }

    public C39423y(@NonNull BlurView blurView, @NonNull BlurTarget blurTarget, int i11, float f11, boolean z11) {
        this.f143165e = blurView;
        this.f143171k = i11;
        this.f143166f = blurTarget;
        this.f143168h = f11;
        this.f143169i = z11;
        blurView.setWillNotDraw(false);
    }

    /* renamed from: k */
    public final void m160227k(Canvas canvas) {
        this.f143174n = -m160225i();
        this.f143175o = -m160226j();
        this.f143167g.setPosition(0, 0, this.f143166f.getWidth(), this.f143166f.getHeight());
        this.f143167g.setPivotX((this.f143165e.getWidth() / 2.0f) - this.f143174n);
        this.f143167g.setPivotY((this.f143165e.getHeight() / 2.0f) - this.f143175o);
        this.f143167g.setTranslationX(this.f143174n);
        this.f143167g.setTranslationY(this.f143175o);
        m160224h();
        canvas.drawRenderNode(this.f143167g);
        if (this.f143169i) {
            C39409k.m160204a(canvas, this.f143165e.getContext(), this.f143165e.getWidth(), this.f143165e.getHeight());
        }
        int i11 = this.f143171k;
        if (i11 != 0) {
            canvas.drawColor(i11);
        }
    }

    @Override // r30.InterfaceC39400b
    /* renamed from: b */
    public void mo160193b() {
    }

    @Override // r30.InterfaceC39407i
    /* renamed from: e */
    public InterfaceC39407i mo160202e(boolean z11) {
        return this;
    }
}
