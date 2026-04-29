package p561f0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import com.airbnb.lottie.model.layer.Layer;
import p001a0.AbstractC0000a;
import p001a0.C0016q;
import p1105y.C41500a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32934e extends AbstractC3685a {

    /* renamed from: H */
    public final RectF f126896H;

    /* renamed from: I */
    public final Paint f126897I;

    /* renamed from: J */
    public final float[] f126898J;

    /* renamed from: K */
    public final Path f126899K;

    /* renamed from: L */
    public final Layer f126900L;

    /* renamed from: M */
    @Nullable
    public AbstractC0000a<ColorFilter, ColorFilter> f126901M;

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: t */
    public void mo9509t(Canvas canvas, Matrix matrix, int i11) {
        int iAlpha = Color.alpha(this.f126900L.m9469o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i11 / 255.0f) * (((iAlpha / 255.0f) * (this.f7157x.m81h() == null ? 100 : this.f7157x.m81h().mo24h().intValue())) / 100.0f) * 255.0f);
        this.f126897I.setAlpha(iIntValue);
        AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f126901M;
        if (abstractC0000a != null) {
            this.f126897I.setColorFilter(abstractC0000a.mo24h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f126898J;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f126900L.m9471q();
            float[] fArr2 = this.f126898J;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f126900L.m9471q();
            this.f126898J[5] = this.f126900L.m9470p();
            float[] fArr3 = this.f126898J;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f126900L.m9470p();
            matrix.mapPoints(this.f126898J);
            this.f126899K.reset();
            Path path = this.f126899K;
            float[] fArr4 = this.f126898J;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f126899K;
            float[] fArr5 = this.f126898J;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f126899K;
            float[] fArr6 = this.f126898J;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f126899K;
            float[] fArr7 = this.f126898J;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f126899K;
            float[] fArr8 = this.f126898J;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f126899K.close();
            canvas.drawPath(this.f126899K, this.f126897I);
        }
    }

    public C32934e(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.f126896H = new RectF();
        C41500a c41500a = new C41500a();
        this.f126897I = c41500a;
        this.f126898J = new float[8];
        this.f126899K = new Path();
        this.f126900L = layer;
        c41500a.setAlpha(0);
        c41500a.setStyle(Paint.Style.FILL);
        c41500a.setColor(layer.m9469o());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        super.mo9495a(rectF, matrix, z11);
        this.f126896H.set(0.0f, 0.0f, this.f126900L.m9471q(), this.f126900L.m9470p());
        this.f7148o.mapRect(this.f126896H);
        rectF.set(this.f126896H);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        super.mo4852d(t11, c35007j);
        if (t11 == InterfaceC3708s0.f7278K) {
            if (c35007j == null) {
                this.f126901M = null;
            } else {
                this.f126901M = new C0016q(c35007j);
            }
        }
    }
}
