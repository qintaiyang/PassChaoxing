package p001a0;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;
import p641i0.C33739j;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0008i extends C34998a<PointF> {

    /* renamed from: s */
    @Nullable
    public Path f46s;

    /* renamed from: t */
    public final C34998a<PointF> f47t;

    public C0008i(C3677k c3677k, C34998a<PointF> c34998a) {
        super(c3677k, c34998a.f132434b, c34998a.f132435c, c34998a.f132436d, c34998a.f132437e, c34998a.f132438f, c34998a.f132439g, c34998a.f132440h);
        this.f47t = c34998a;
        m59i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public void m59i() {
        T t11;
        T t12;
        T t13 = this.f132435c;
        boolean z11 = (t13 == 0 || (t12 = this.f132434b) == 0 || !((PointF) t12).equals(((PointF) t13).x, ((PointF) t13).y)) ? false : true;
        T t14 = this.f132434b;
        if (t14 == 0 || (t11 = this.f132435c) == 0 || z11) {
            return;
        }
        C34998a<PointF> c34998a = this.f47t;
        this.f46s = C33739j.m136671d((PointF) t14, (PointF) t11, c34998a.f132447o, c34998a.f132448p);
    }

    @Nullable
    /* renamed from: j */
    public Path m60j() {
        return this.f46s;
    }
}
