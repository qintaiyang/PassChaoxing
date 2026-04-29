package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39142c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39334f extends AbstractC39146g {

    /* renamed from: G */
    public boolean f143056G = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.f$a */
    public class a extends C39142c {
        @Override // pw.C39142c, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            float[] fArr = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            return new C38025d(this).m156619a(fArr, 0, 0, 255, 255, 0, 0).m156629k(fArr, -180, -180, 0, 0, 0, 0).m156630l(fArr, 0, 0, 0, 0, 180, 180).m156621c(2400L).m156626h(new LinearInterpolator()).m156620b();
        }

        public a() {
            setAlpha(0);
            m159370B(-180);
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        a[] aVarArr = new a[4];
        for (int i11 = 0; i11 < 4; i11++) {
            a aVar = new a();
            aVarArr[i11] = aVar;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar.m159396u(i11 * 300);
            } else {
                aVar.m159396u((i11 * 300) - 1200);
            }
        }
        return aVarArr;
    }

    @Override // pw.AbstractC39146g
    /* renamed from: K */
    public void mo93695K(Canvas canvas) {
        Rect rectM159379a = m159379a(getBounds());
        for (int i11 = 0; i11 < m159424M(); i11++) {
            int iSave = canvas.save();
            canvas.rotate((i11 * 90) + 45, rectM159379a.centerX(), rectM159379a.centerY());
            m159423L(i11).draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        Rect rectM159379a = m159379a(bounds);
        int iMin = Math.min(rectM159379a.width(), rectM159379a.height());
        if (this.f143056G) {
            iMin = (int) Math.sqrt((iMin * iMin) / 2);
            int iWidth = (rectM159379a.width() - iMin) / 2;
            int iHeight = (rectM159379a.height() - iMin) / 2;
            rectM159379a = new Rect(rectM159379a.left + iWidth, rectM159379a.top + iHeight, rectM159379a.right - iWidth, rectM159379a.bottom - iHeight);
        }
        int i11 = iMin / 2;
        int i12 = rectM159379a.left + i11 + 1;
        int i13 = rectM159379a.top + i11 + 1;
        for (int i14 = 0; i14 < m159424M(); i14++) {
            AbstractC39145f abstractC39145fM159423L = m159423L(i14);
            abstractC39145fM159423L.m159397w(rectM159379a.left, rectM159379a.top, i12, i13);
            abstractC39145fM159423L.m159399y(abstractC39145fM159423L.m159381e().right);
            abstractC39145fM159423L.m159400z(abstractC39145fM159423L.m159381e().bottom);
        }
    }
}
