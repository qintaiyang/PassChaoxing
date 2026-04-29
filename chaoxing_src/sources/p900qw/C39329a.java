package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39141b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39329a extends AbstractC39146g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.a$a */
    public class a extends C39141b {
        @Override // pw.C39141b, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            Float fValueOf = Float.valueOf(0.0f);
            float[] fArr = {0.0f, 0.5f, 1.0f};
            return new C38025d(this).m156631m(fArr, fValueOf, Float.valueOf(1.0f), fValueOf).m156621c(C23470c.f86893b).m156622d(fArr).m156620b();
        }

        public a() {
            m159372D(0.0f);
        }
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f
    /* renamed from: s */
    public ValueAnimator mo159363s() {
        return new C38025d(this).m156628j(new float[]{0.0f, 1.0f}, 0, 360).m156621c(C23470c.f86893b).m156626h(new LinearInterpolator()).m156620b();
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        return new AbstractC39145f[]{new a(), new a()};
    }

    @Override // pw.AbstractC39146g
    /* renamed from: O */
    public void mo159426O(AbstractC39145f... sprites) {
        super.mo159426O(sprites);
        if (Build.VERSION.SDK_INT >= 24) {
            sprites[1].m159396u(1000);
        } else {
            sprites[1].m159396u(-1000);
        }
    }

    @Override // pw.AbstractC39146g, pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        Rect rectM159379a = m159379a(bounds);
        int iWidth = (int) (rectM159379a.width() * 0.6f);
        AbstractC39145f abstractC39145fM159423L = m159423L(0);
        int i11 = rectM159379a.right;
        int i12 = rectM159379a.top;
        abstractC39145fM159423L.m159397w(i11 - iWidth, i12, i11, i12 + iWidth);
        AbstractC39145f abstractC39145fM159423L2 = m159423L(1);
        int i13 = rectM159379a.right;
        int i14 = rectM159379a.bottom;
        abstractC39145fM159423L2.m159397w(i13 - iWidth, i14 - iWidth, i13, i14);
    }
}
