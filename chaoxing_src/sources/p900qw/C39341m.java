package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39141b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39341m extends AbstractC39146g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.m$a */
    public class a extends C39141b {
        @Override // pw.C39141b, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            Float fValueOf = Float.valueOf(0.0f);
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            return new C38025d(this).m156631m(fArr, fValueOf, Float.valueOf(1.0f), fValueOf, fValueOf).m156621c(1400L).m156622d(fArr).m156620b();
        }

        public a() {
            m159372D(0.0f);
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        return new AbstractC39145f[]{new a(), new a(), new a()};
    }

    @Override // pw.AbstractC39146g
    /* renamed from: O */
    public void mo159426O(AbstractC39145f... sprites) {
        super.mo159426O(sprites);
        sprites[1].m159396u(160);
        sprites[2].m159396u(320);
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        Rect rectM159379a = m159379a(bounds);
        int iWidth = rectM159379a.width() / 8;
        int iCenterY = rectM159379a.centerY() - iWidth;
        int iCenterY2 = rectM159379a.centerY() + iWidth;
        for (int i11 = 0; i11 < m159424M(); i11++) {
            int iWidth2 = ((rectM159379a.width() * i11) / 3) + rectM159379a.left;
            m159423L(i11).m159397w(iWidth2, iCenterY, (iWidth * 2) + iWidth2, iCenterY2);
        }
    }
}
