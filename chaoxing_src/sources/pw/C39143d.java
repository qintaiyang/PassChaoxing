package pw;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pw.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39143d extends AbstractC39144e {
    @Override // pw.AbstractC39145f
    /* renamed from: s */
    public ValueAnimator mo159363s() {
        return null;
    }

    @Override // pw.AbstractC39144e
    /* renamed from: K */
    public void mo159362K(Canvas canvas, Paint paint) {
        if (m159381e() != null) {
            paint.setStyle(Paint.Style.STROKE);
            int iMin = Math.min(m159381e().width(), m159381e().height()) / 2;
            paint.setStrokeWidth(iMin / 12);
            canvas.drawCircle(m159381e().centerX(), m159381e().centerY(), iMin, paint);
        }
    }
}
