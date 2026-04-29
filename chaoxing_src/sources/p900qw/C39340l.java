package p900qw;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import p793nw.C38025d;
import pw.C39142c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39340l extends C39142c {
    @Override // pw.C39142c, pw.AbstractC39145f
    /* renamed from: s */
    public ValueAnimator mo159363s() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        return new C38025d(this).m156629k(fArr, 0, -180, -180).m156630l(fArr, 0, 0, -180).m156621c(1200L).m156622d(fArr).m156620b();
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        m159398x(m159379a(bounds));
    }
}
