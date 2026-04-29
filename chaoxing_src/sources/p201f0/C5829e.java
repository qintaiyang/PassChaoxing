package p201f0;

import a0.a;
import a0.q;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import com.airbnb.lottie.model.layer.Layer;
import j0.j;
import p397y.C7793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5829e extends AbstractC3160a {

    /* renamed from: H */
    public final RectF f18290H;

    /* renamed from: I */
    public final Paint f18291I;

    /* renamed from: J */
    public final float[] f18292J;

    /* renamed from: K */
    public final Path f18293K;

    /* renamed from: L */
    public final Layer f18294L;

    /* renamed from: M */
    @Nullable
    public a<ColorFilter, ColorFilter> f18295M;

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: t */
    public void mo6221t(Canvas canvas, Matrix matrix, int i9) {
        int iAlpha = Color.alpha(this.f18294L.m6180o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i9 / 255.0f) * (((iAlpha / 255.0f) * (this.f5430x.h() == null ? 100 : ((Integer) this.f5430x.h().h()).intValue())) / 100.0f) * 255.0f);
        this.f18291I.setAlpha(iIntValue);
        a<ColorFilter, ColorFilter> aVar = this.f18295M;
        if (aVar != null) {
            this.f18291I.setColorFilter((ColorFilter) aVar.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f18292J;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f18294L.m6182q();
            float[] fArr2 = this.f18292J;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f18294L.m6182q();
            this.f18292J[5] = this.f18294L.m6181p();
            float[] fArr3 = this.f18292J;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f18294L.m6181p();
            matrix.mapPoints(this.f18292J);
            this.f18293K.reset();
            Path path = this.f18293K;
            float[] fArr4 = this.f18292J;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f18293K;
            float[] fArr5 = this.f18292J;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f18293K;
            float[] fArr6 = this.f18292J;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f18293K;
            float[] fArr7 = this.f18292J;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f18293K;
            float[] fArr8 = this.f18292J;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f18293K.close();
            canvas.drawPath(this.f18293K, this.f18291I);
        }
    }

    public C5829e(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.f18290H = new RectF();
        C7793a c7793a = new C7793a();
        this.f18291I = c7793a;
        this.f18292J = new float[8];
        this.f18293K = new Path();
        this.f18294L = layer;
        c7793a.setAlpha(0);
        c7793a.setStyle(Paint.Style.FILL);
        c7793a.setColor(layer.m6180o());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        super.mo6206a(rectF, matrix, z9);
        this.f18290H.set(0.0f, 0.0f, this.f18294L.m6182q(), this.f18294L.m6181p());
        this.f5421o.mapRect(this.f18290H);
        rectF.set(this.f18290H);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        super.mo2048d(t9, jVar);
        if (t9 == InterfaceC3183s0.f5551K) {
            if (jVar == null) {
                this.f18295M = null;
            } else {
                this.f18295M = new q(jVar);
            }
        }
    }
}
