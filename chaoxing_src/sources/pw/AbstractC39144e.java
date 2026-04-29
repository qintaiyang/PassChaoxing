package pw;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pw.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC39144e extends AbstractC39145f {

    /* renamed from: E */
    public Paint f142305E;

    /* renamed from: F */
    public int f142306F;

    /* renamed from: G */
    public int f142307G;

    /* renamed from: K */
    public abstract void mo159362K(Canvas canvas, Paint paint);

    /* renamed from: L */
    public int m159364L() {
        return this.f142306F;
    }

    @Override // pw.AbstractC39145f
    /* renamed from: b */
    public final void mo159366b(Canvas canvas) {
        this.f142305E.setColor(this.f142306F);
        mo159362K(canvas, this.f142305E);
    }

    @Override // pw.AbstractC39145f
    /* renamed from: d */
    public int mo159367d() {
        return this.f142307G;
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f142305E.setColorFilter(colorFilter);
    }

    @Override // pw.AbstractC39145f
    /* renamed from: v */
    public void mo159368v(int color) {
        this.f142307G = color;
        m159365M();
    }

    public AbstractC39144e() {
        mo159368v(-1);
        Paint paint = new Paint();
        this.f142305E = paint;
        paint.setAntiAlias(true);
        this.f142305E.setColor(this.f142306F);
    }

    /* renamed from: M */
    public final void m159365M() {
        int alpha = getAlpha();
        int i11 = this.f142307G;
        this.f142306F = ((((i11 >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24) | ((i11 << 8) >>> 8);
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        super.setAlpha(alpha);
        m159365M();
    }
}
