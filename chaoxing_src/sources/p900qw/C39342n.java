package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39142c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39342n extends AbstractC39146g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.n$a */
    public class a extends C39142c {

        /* renamed from: H */
        public int f143059H;

        @Override // pw.C39142c, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            C38025d c38025dM156628j = new C38025d(this).m156628j(fArr, 0, -90, -179, -180, -270, -360);
            Float fValueOf = Float.valueOf(0.0f);
            Float fValueOf2 = Float.valueOf(0.75f);
            C38025d c38025dM156638t = c38025dM156628j.m156636r(fArr, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf, fValueOf).m156638t(fArr, fValueOf, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf);
            Float fValueOf3 = Float.valueOf(1.0f);
            Float fValueOf4 = Float.valueOf(0.5f);
            C38025d c38025dM156622d = c38025dM156638t.m156631m(fArr, fValueOf3, fValueOf4, fValueOf3, fValueOf3, fValueOf4, fValueOf3).m156621c(1800L).m156622d(fArr);
            if (Build.VERSION.SDK_INT >= 24) {
                c38025dM156622d.m156634p(this.f143059H);
            }
            return c38025dM156622d.m156620b();
        }

        public a(int startFrame) {
            this.f143059H = startFrame;
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        return new AbstractC39145f[]{new a(0), new a(3)};
    }

    @Override // pw.AbstractC39146g
    /* renamed from: O */
    public void mo159426O(AbstractC39145f... sprites) {
        super.mo159426O(sprites);
        if (Build.VERSION.SDK_INT < 25) {
            sprites[1].m159396u(-900);
        }
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Rect rectM159379a = m159379a(bounds);
        super.onBoundsChange(rectM159379a);
        for (int i11 = 0; i11 < m159424M(); i11++) {
            AbstractC39145f abstractC39145fM159423L = m159423L(i11);
            int i12 = rectM159379a.left;
            abstractC39145fM159423L.m159397w(i12, rectM159379a.top, (rectM159379a.width() / 4) + i12, rectM159379a.top + (rectM159379a.height() / 4));
        }
    }
}
