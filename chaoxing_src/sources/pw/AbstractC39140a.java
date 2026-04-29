package pw;

import android.graphics.Canvas;
import android.graphics.Rect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC39140a extends AbstractC39146g {
    @Override // pw.AbstractC39146g
    /* renamed from: K */
    public void mo93695K(Canvas canvas) {
        for (int i11 = 0; i11 < m159424M(); i11++) {
            AbstractC39145f abstractC39145fM159423L = m159423L(i11);
            int iSave = canvas.save();
            canvas.rotate((i11 * 360) / m159424M(), getBounds().centerX(), getBounds().centerY());
            abstractC39145fM159423L.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        Rect rectM159379a = m159379a(bounds);
        int iWidth = (int) (((rectM159379a.width() * 3.141592653589793d) / 3.5999999046325684d) / m159424M());
        int iCenterX = rectM159379a.centerX() - iWidth;
        int iCenterX2 = rectM159379a.centerX() + iWidth;
        for (int i11 = 0; i11 < m159424M(); i11++) {
            AbstractC39145f abstractC39145fM159423L = m159423L(i11);
            int i12 = rectM159379a.top;
            abstractC39145fM159423L.m159397w(iCenterX, i12, iCenterX2, (iWidth * 2) + i12);
        }
    }
}
