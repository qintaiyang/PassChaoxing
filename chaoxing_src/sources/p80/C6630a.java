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
public class C6630a implements InterfaceC6631b {

    /* renamed from: a */
    public float f20014a;

    /* renamed from: b */
    public Shader f20015b;

    /* renamed from: c */
    public final RectF f20016c = new RectF();

    /* renamed from: f */
    public final void m21775f(@FloatRange(from = 0.0d) float f10) {
        float fMax = Math.max(0.0f, f10);
        if (fMax != this.f20014a) {
            this.f20014a = fMax;
            this.f20015b = null;
        }
    }

    @Override // p80.InterfaceC6631b
    /* renamed from: a */
    public void mo21770a(Canvas canvas, Paint paint, Bitmap bitmap) {
        if (this.f20014a == 0.0f) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f20016c, paint);
            return;
        }
        if (this.f20015b == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f20015b = new BitmapShader(bitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            RectF rectF = this.f20016c;
            matrix.setTranslate(rectF.left, rectF.top);
            matrix.preScale(this.f20016c.width() / bitmap.getWidth(), this.f20016c.height() / bitmap.getHeight());
            this.f20015b.setLocalMatrix(matrix);
        }
        paint.setShader(this.f20015b);
        RectF rectF2 = this.f20016c;
        float f10 = this.f20014a;
        canvas.drawRoundRect(rectF2, f10, f10, paint);
    }

    @Override // p80.InterfaceC6631b
    /* renamed from: b */
    public void mo21771b(Rect rect) {
        this.f20016c.set(rect);
        this.f20015b = null;
    }

    @NonNull
    /* renamed from: c */
    public RectF m21772c() {
        return this.f20016c;
    }

    @FloatRange(from = 0.0d)
    /* renamed from: d */
    public float m21773d() {
        return this.f20014a;
    }

    public C6630a(@FloatRange(from = 0.0d) float f10) {
        m21775f(f10);
    }

    /* renamed from: e */
    public void m21774e(@FloatRange(from = 0.0d) float f10) {
        m21775f(f10);
    }
}
