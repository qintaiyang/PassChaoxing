package p900qw;

import android.animation.ValueAnimator;
import android.os.Build;
import p793nw.C38025d;
import pw.AbstractC39140a;
import pw.AbstractC39145f;
import pw.C39141b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39333e extends AbstractC39140a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qw.e$a */
    public class a extends C39141b {
        @Override // pw.C39141b, pw.AbstractC39145f
        /* renamed from: s */
        public ValueAnimator mo159363s() {
            float[] fArr = {0.0f, 0.39f, 0.4f, 1.0f};
            return new C38025d(this).m156619a(fArr, 0, 0, 255, 0).m156621c(1200L).m156622d(fArr).m156620b();
        }

        public a() {
            setAlpha(0);
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        a[] aVarArr = new a[12];
        for (int i11 = 0; i11 < 12; i11++) {
            a aVar = new a();
            aVarArr[i11] = aVar;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar.m159396u(i11 * 100);
            } else {
                aVar.m159396u((i11 * 100) - 1200);
            }
        }
        return aVarArr;
    }
}
