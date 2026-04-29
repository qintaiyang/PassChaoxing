package p669j0;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35006i extends C35007j<PointF> {

    /* renamed from: d */
    public final PointF f132460d;

    public C35006i() {
        this.f132460d = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public PointF m139014e(C34999b<PointF> c34999b) {
        T t11 = this.f132463c;
        if (t11 != 0) {
            return (PointF) t11;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // p669j0.C35007j
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final PointF mo47a(C34999b<PointF> c34999b) {
        this.f132460d.set(C33738i.m136665k(c34999b.m139004g().x, c34999b.m138999b().x, c34999b.m139000c()), C33738i.m136665k(c34999b.m139004g().y, c34999b.m138999b().y, c34999b.m139000c()));
        PointF pointFM139014e = m139014e(c34999b);
        this.f132460d.offset(pointFM139014e.x, pointFM139014e.y);
        return this.f132460d;
    }

    public C35006i(@NonNull PointF pointF) {
        super(pointF);
        this.f132460d = new PointF();
    }
}
