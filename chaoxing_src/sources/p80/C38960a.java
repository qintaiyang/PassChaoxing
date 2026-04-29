package p80;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C38960a implements InterfaceC38961b {

    /* renamed from: a */
    public float f141932a;

    /* renamed from: b */
    public Shader f141933b;

    /* renamed from: c */
    public final RectF f141934c = new RectF();

    /* renamed from: f */
    public final void m158924f(@FloatRange(from = 0.0d) float f11) {
        float fMax = Math.max(0.0f, f11);
        if (fMax != this.f141932a) {
            this.f141932a = fMax;
            this.f141933b = null;
        }
    }

    @Override // p80.InterfaceC38961b
    /* renamed from: a */
    public void mo158919a(Canvas canvas, Paint paint, Bitmap bitmap) {
        if (this.f141932a == 0.0f) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f141934c, paint);
            return;
        }
        if (this.f141933b == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f141933b = new BitmapShader(bitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            RectF rectF = this.f141934c;
            matrix.setTranslate(rectF.left, rectF.top);
            matrix.preScale(this.f141934c.width() / bitmap.getWidth(), this.f141934c.height() / bitmap.getHeight());
            this.f141933b.setLocalMatrix(matrix);
        }
        paint.setShader(this.f141933b);
        RectF rectF2 = this.f141934c;
        float f11 = this.f141932a;
        canvas.drawRoundRect(rectF2, f11, f11, paint);
    }

    @Override // p80.InterfaceC38961b
    /* renamed from: b */
    public void mo158920b(Rect rect) {
        this.f141934c.set(rect);
        this.f141933b = null;
    }

    @NonNull
    /* renamed from: c */
    public RectF m158921c() {
        return this.f141934c;
    }

    @FloatRange(from = 0.0d)
    /* renamed from: d */
    public float m158922d() {
        return this.f141932a;
    }

    public C38960a(@FloatRange(from = 0.0d) float f11) {
        m158924f(f11);
    }

    /* renamed from: e */
    public void m158923e(@FloatRange(from = 0.0d) float f11) {
        m158924f(f11);
    }
}
