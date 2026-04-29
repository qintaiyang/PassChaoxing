package p242j0;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6048i extends j<PointF> {

    /* renamed from: d */
    public final PointF f18779d;

    public C6048i() {
        this.f18779d = new PointF();
    }

    /* renamed from: e */
    public PointF m20366e(C6041b<PointF> c6041b) {
        Object obj = ((j) this).c;
        if (obj != null) {
            return (PointF) obj;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final PointF m20365a(C6041b<PointF> c6041b) {
        this.f18779d.set(C6005i.m20236k(c6041b.m20352g().x, c6041b.m20347b().x, c6041b.m20348c()), C6005i.m20236k(c6041b.m20352g().y, c6041b.m20347b().y, c6041b.m20348c()));
        PointF pointFM20366e = m20366e(c6041b);
        this.f18779d.offset(pointFM20366e.x, pointFM20366e.y);
        return this.f18779d;
    }

    public C6048i(@NonNull PointF pointF) {
        super(pointF);
        this.f18779d = new PointF();
    }
}
