package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import c00.InterfaceC3049b;
import com.p434rd.draw.data.Orientation;
import d00.C32345b;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33744d extends C33741a {
    /* renamed from: a */
    public void m136689a(@NonNull Canvas canvas, @NonNull InterfaceC3049b interfaceC3049b, int i11, int i12) {
        if (interfaceC3049b instanceof C32345b) {
            C32345b c32345b = (C32345b) interfaceC3049b;
            int iM134890t = this.f129100b.m134890t();
            int iM134886p = this.f129100b.m134886p();
            float fM134883m = this.f129100b.m134883m();
            this.f129099a.setColor(iM134890t);
            canvas.drawCircle(i11, i12, fM134883m, this.f129099a);
            this.f129099a.setColor(iM134886p);
            if (this.f129100b.m134877g() == Orientation.HORIZONTAL) {
                canvas.drawCircle(c32345b.m131805c(), c32345b.m131803a(), c32345b.m131804b(), this.f129099a);
            } else {
                canvas.drawCircle(c32345b.m131803a(), c32345b.m131805c(), c32345b.m131804b(), this.f129099a);
            }
        }
    }

    public C33744d(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
    }
}
