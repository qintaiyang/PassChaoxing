package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39142c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39331c extends AbstractC39146g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.c$b */
    public class b extends C39142c {
        public b() {
        }

        @Override // pw.C39142c, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            Float fValueOf = Float.valueOf(1.0f);
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            return new C38025d(this).m156631m(fArr, fValueOf, Float.valueOf(0.0f), fValueOf, fValueOf).m156621c(1300L).m156622d(fArr).m156620b();
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        int[] iArr = {200, 300, 400, 100, 200, 300, 0, 100, 200};
        b[] bVarArr = new b[9];
        for (int i11 = 0; i11 < 9; i11++) {
            b bVar = new b();
            bVarArr[i11] = bVar;
            bVar.m159396u(iArr[i11]);
        }
        return bVarArr;
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        Rect rectM159379a = m159379a(bounds);
        int iWidth = (int) (rectM159379a.width() * 0.33f);
        int iHeight = (int) (rectM159379a.height() * 0.33f);
        for (int i11 = 0; i11 < m159424M(); i11++) {
            int i12 = rectM159379a.left + ((i11 % 3) * iWidth);
            int i13 = rectM159379a.top + ((i11 / 3) * iHeight);
            m159423L(i11).m159397w(i12, i13, i12 + iWidth, i13 + iHeight);
        }
    }
}
