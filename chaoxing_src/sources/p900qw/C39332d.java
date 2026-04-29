package p900qw;

import android.animation.ValueAnimator;
import android.os.Build;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import p793nw.C38025d;
import pw.AbstractC39145f;
import pw.AbstractC39146g;
import pw.C39141b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39332d extends AbstractC39146g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.d$a */
    public class a extends C39141b {
        @Override // pw.C39141b, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            Float fValueOf = Float.valueOf(0.0f);
            float[] fArr = {0.0f, 0.5f, 1.0f};
            return new C38025d(this).m156631m(fArr, fValueOf, Float.valueOf(1.0f), fValueOf).m156621c(C23470c.f86893b).m156622d(fArr).m156620b();
        }

        public a() {
            setAlpha(153);
            m159372D(0.0f);
        }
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
}
