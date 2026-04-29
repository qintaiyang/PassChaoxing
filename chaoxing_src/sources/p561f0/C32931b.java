package p561f0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3690o0;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import com.airbnb.lottie.model.layer.Layer;
import p001a0.AbstractC0000a;
import p001a0.C0016q;
import p1105y.C41500a;
import p641i0.C33739j;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32931b extends AbstractC3685a {

    /* renamed from: H */
    public final Paint f126888H;

    /* renamed from: I */
    public final Rect f126889I;

    /* renamed from: J */
    public final Rect f126890J;

    /* renamed from: K */
    @Nullable
    public final C3690o0 f126891K;

    /* renamed from: L */
    @Nullable
    public AbstractC0000a<ColorFilter, ColorFilter> f126892L;

    /* renamed from: M */
    @Nullable
    public AbstractC0000a<Bitmap, Bitmap> f126893M;

    @Nullable
    /* renamed from: N */
    public final Bitmap m133941N() {
        Bitmap bitmapMo24h;
        AbstractC0000a<Bitmap, Bitmap> abstractC0000a = this.f126893M;
        if (abstractC0000a != null && (bitmapMo24h = abstractC0000a.mo24h()) != null) {
            return bitmapMo24h;
        }
        Bitmap bitmapM9285L = this.f7149p.m9285L(this.f7150q.m9467m());
        if (bitmapM9285L != null) {
            return bitmapM9285L;
        }
        C3690o0 c3690o0 = this.f126891K;
        if (c3690o0 != null) {
            return c3690o0.m9518a();
        }
        return null;
    }

    public C32931b(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.f126888H = new C41500a(3);
        this.f126889I = new Rect();
        this.f126890J = new Rect();
        this.f126891K = lottieDrawable.m9303U(layer.m9467m());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        super.mo9495a(rectF, matrix, z11);
        if (this.f126891K != null) {
            float fM136672e = C33739j.m136672e();
            rectF.set(0.0f, 0.0f, this.f126891K.m9523f() * fM136672e, this.f126891K.m9521d() * fM136672e);
            this.f7148o.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        super.mo4852d(t11, c35007j);
        if (t11 == InterfaceC3708s0.f7278K) {
            if (c35007j == null) {
                this.f126892L = null;
                return;
            } else {
                this.f126892L = new C0016q(c35007j);
                return;
            }
        }
        if (t11 == InterfaceC3708s0.f7281N) {
            if (c35007j == null) {
                this.f126893M = null;
            } else {
                this.f126893M = new C0016q(c35007j);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: t */
    public void mo9509t(@NonNull Canvas canvas, Matrix matrix, int i11) {
        Bitmap bitmapM133941N = m133941N();
        if (bitmapM133941N != null && !bitmapM133941N.isRecycled() && this.f126891K != null) {
            float fM136672e = C33739j.m136672e();
            this.f126888H.setAlpha(i11);
            AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f126892L;
            if (abstractC0000a != null) {
                this.f126888H.setColorFilter(abstractC0000a.mo24h());
            }
            canvas.save();
            canvas.concat(matrix);
            this.f126889I.set(0, 0, bitmapM133941N.getWidth(), bitmapM133941N.getHeight());
            if (this.f7149p.m9305V()) {
                this.f126890J.set(0, 0, (int) (this.f126891K.m9523f() * fM136672e), (int) (this.f126891K.m9521d() * fM136672e));
            } else {
                this.f126890J.set(0, 0, (int) (bitmapM133941N.getWidth() * fM136672e), (int) (bitmapM133941N.getHeight() * fM136672e));
            }
            canvas.drawBitmap(bitmapM133941N, this.f126889I, this.f126890J, this.f126888H);
            canvas.restore();
        }
    }
}
