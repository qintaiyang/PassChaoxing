package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import c00.InterfaceC3049b;
import com.p434rd.draw.data.Orientation;
import d00.C32350g;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33750j extends C33751k {
    @Override // i00.C33751k
    /* renamed from: a */
    public void mo136695a(@NonNull Canvas canvas, @NonNull InterfaceC3049b interfaceC3049b, int i11, int i12) {
        if (interfaceC3049b instanceof C32350g) {
            C32350g c32350g = (C32350g) interfaceC3049b;
            int iM131830b = c32350g.m131830b();
            int iM131829a = c32350g.m131829a();
            int iM131827e = c32350g.m131827e() / 2;
            int iM134883m = this.f129100b.m134883m();
            int iM134890t = this.f129100b.m134890t();
            int iM134886p = this.f129100b.m134886p();
            if (this.f129100b.m134877g() == Orientation.HORIZONTAL) {
                RectF rectF = this.f129103c;
                rectF.left = iM131830b;
                rectF.right = iM131829a;
                rectF.top = i12 - iM131827e;
                rectF.bottom = iM131827e + i12;
            } else {
                RectF rectF2 = this.f129103c;
                rectF2.left = i11 - iM131827e;
                rectF2.right = iM131827e + i11;
                rectF2.top = iM131830b;
                rectF2.bottom = iM131829a;
            }
            this.f129099a.setColor(iM134890t);
            float f11 = i11;
            float f12 = i12;
            float f13 = iM134883m;
            canvas.drawCircle(f11, f12, f13, this.f129099a);
            this.f129099a.setColor(iM134886p);
            canvas.drawRoundRect(this.f129103c, f13, f13, this.f129099a);
        }
    }

    public C33750j(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
    }
}
