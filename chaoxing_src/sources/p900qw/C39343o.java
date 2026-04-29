package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39142c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39343o extends AbstractC39146g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.o$a */
    public class a extends C39142c {
        public a() {
            m159374F(0.4f);
        }

        @Override // pw.C39142c, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            Float fValueOf = Float.valueOf(0.4f);
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            return new C38025d(this).m156633o(fArr, fValueOf, Float.valueOf(1.0f), fValueOf, fValueOf).m156621c(1200L).m156622d(fArr).m156620b();
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        a[] aVarArr = new a[5];
        for (int i11 = 0; i11 < 5; i11++) {
            a aVar = new a();
            aVarArr[i11] = aVar;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar.m159396u((i11 * 100) + 600);
            } else {
                aVar.m159396u((i11 * 100) - 1200);
            }
        }
        return aVarArr;
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        Rect rectM159379a = m159379a(bounds);
        int iWidth = rectM159379a.width() / m159424M();
        int iWidth2 = ((rectM159379a.width() / 5) * 3) / 5;
        for (int i11 = 0; i11 < m159424M(); i11++) {
            AbstractC39145f abstractC39145fM159423L = m159423L(i11);
            int i12 = rectM159379a.left + (i11 * iWidth) + (iWidth / 5);
            abstractC39145fM159423L.m159397w(i12, rectM159379a.top, i12 + iWidth2, rectM159379a.bottom);
        }
    }
}
