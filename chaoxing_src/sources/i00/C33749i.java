package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import c00.InterfaceC3049b;
import com.p434rd.draw.data.Orientation;
import d00.C32349f;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33749i extends C33741a {
    /* renamed from: a */
    public void m136694a(@NonNull Canvas canvas, @NonNull InterfaceC3049b interfaceC3049b, int i11, int i12, int i13) {
        if (interfaceC3049b instanceof C32349f) {
            C32349f c32349f = (C32349f) interfaceC3049b;
            int iM134886p = this.f129100b.m134886p();
            int iM134890t = this.f129100b.m134890t();
            int iM134883m = this.f129100b.m134883m();
            int iM134887q = this.f129100b.m134887q();
            int iM134888r = this.f129100b.m134888r();
            int iM134876f = this.f129100b.m134876f();
            int iM131823a = c32349f.m131823a();
            if (this.f129100b.m134843A()) {
                if (i11 == iM134888r) {
                    iM131823a = c32349f.m131823a();
                } else {
                    if (i11 == iM134887q) {
                        iM131823a = c32349f.m131824b();
                    }
                    iM134886p = iM134890t;
                }
            } else if (i11 == iM134876f) {
                iM131823a = c32349f.m131823a();
            } else {
                if (i11 == iM134887q) {
                    iM131823a = c32349f.m131824b();
                }
                iM134886p = iM134890t;
            }
            this.f129099a.setColor(iM134886p);
            if (this.f129100b.m134877g() == Orientation.HORIZONTAL) {
                canvas.drawCircle(iM131823a, i13, iM134883m, this.f129099a);
            } else {
                canvas.drawCircle(i12, iM131823a, iM134883m, this.f129099a);
            }
        }
    }

    public C33749i(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
    }
}
