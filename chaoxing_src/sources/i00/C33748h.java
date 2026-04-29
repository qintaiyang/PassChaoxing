package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import c00.InterfaceC3049b;
import com.p434rd.draw.data.Orientation;
import d00.C32348e;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33748h extends C33741a {
    /* renamed from: a */
    public void m136693a(@NonNull Canvas canvas, @NonNull InterfaceC3049b interfaceC3049b, int i11, int i12) {
        if (interfaceC3049b instanceof C32348e) {
            int iM131821a = ((C32348e) interfaceC3049b).m131821a();
            int iM134890t = this.f129100b.m134890t();
            int iM134886p = this.f129100b.m134886p();
            int iM134883m = this.f129100b.m134883m();
            this.f129099a.setColor(iM134890t);
            float f11 = i11;
            float f12 = i12;
            float f13 = iM134883m;
            canvas.drawCircle(f11, f12, f13, this.f129099a);
            this.f129099a.setColor(iM134886p);
            if (this.f129100b.m134877g() == Orientation.HORIZONTAL) {
                canvas.drawCircle(iM131821a, f12, f13, this.f129099a);
            } else {
                canvas.drawCircle(f11, iM131821a, f13, this.f129099a);
            }
        }
    }

    public C33748h(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
    }
}
