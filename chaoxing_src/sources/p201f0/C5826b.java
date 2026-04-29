package p201f0;

import a0.a;
import a0.q;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3165o0;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import com.airbnb.lottie.model.layer.Layer;
import j0.j;
import p232i0.C6006j;
import p397y.C7793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5826b extends AbstractC3160a {

    /* renamed from: H */
    public final Paint f18282H;

    /* renamed from: I */
    public final Rect f18283I;

    /* renamed from: J */
    public final Rect f18284J;

    /* renamed from: K */
    @Nullable
    public final C3165o0 f18285K;

    /* renamed from: L */
    @Nullable
    public a<ColorFilter, ColorFilter> f18286L;

    /* renamed from: M */
    @Nullable
    public a<Bitmap, Bitmap> f18287M;

    @Nullable
    /* renamed from: N */
    public final Bitmap m19646N() {
        Bitmap bitmap;
        a<Bitmap, Bitmap> aVar = this.f18287M;
        if (aVar != null && (bitmap = (Bitmap) aVar.h()) != null) {
            return bitmap;
        }
        Bitmap bitmapM5995L = this.f5422p.m5995L(this.f5423q.m6178m());
        if (bitmapM5995L != null) {
            return bitmapM5995L;
        }
        C3165o0 c3165o0 = this.f18285K;
        if (c3165o0 != null) {
            return c3165o0.m6230a();
        }
        return null;
    }

    public C5826b(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.f18282H = new C7793a(3);
        this.f18283I = new Rect();
        this.f18284J = new Rect();
        this.f18285K = lottieDrawable.m6013U(layer.m6178m());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        super.mo6206a(rectF, matrix, z9);
        if (this.f18285K != null) {
            float fM20243e = C6006j.m20243e();
            rectF.set(0.0f, 0.0f, this.f18285K.m6235f() * fM20243e, this.f18285K.m6233d() * fM20243e);
            this.f5421o.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        super.mo2048d(t9, jVar);
        if (t9 == InterfaceC3183s0.f5551K) {
            if (jVar == null) {
                this.f18286L = null;
                return;
            } else {
                this.f18286L = new q(jVar);
                return;
            }
        }
        if (t9 == InterfaceC3183s0.f5554N) {
            if (jVar == null) {
                this.f18287M = null;
            } else {
                this.f18287M = new q(jVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: t */
    public void mo6221t(@NonNull Canvas canvas, Matrix matrix, int i9) {
        Bitmap bitmapM19646N = m19646N();
        if (bitmapM19646N != null && !bitmapM19646N.isRecycled() && this.f18285K != null) {
            float fM20243e = C6006j.m20243e();
            this.f18282H.setAlpha(i9);
            a<ColorFilter, ColorFilter> aVar = this.f18286L;
            if (aVar != null) {
                this.f18282H.setColorFilter((ColorFilter) aVar.h());
            }
            canvas.save();
            canvas.concat(matrix);
            this.f18283I.set(0, 0, bitmapM19646N.getWidth(), bitmapM19646N.getHeight());
            if (this.f5422p.m6015V()) {
                this.f18284J.set(0, 0, (int) (this.f18285K.m6235f() * fM20243e), (int) (this.f18285K.m6233d() * fM20243e));
            } else {
                this.f18284J.set(0, 0, (int) (bitmapM19646N.getWidth() * fM20243e), (int) (bitmapM19646N.getHeight() * fM20243e));
            }
            canvas.drawBitmap(bitmapM19646N, this.f18283I, this.f18284J, this.f18282H);
            canvas.restore();
        }
    }
}
