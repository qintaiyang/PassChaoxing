package i00;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import c00.InterfaceC3049b;
import d00.C32347d;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i00.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33747g extends C33741a {
    /* renamed from: a */
    public void m136692a(@NonNull Canvas canvas, @NonNull InterfaceC3049b interfaceC3049b, int i11, int i12, int i13) {
        if (interfaceC3049b instanceof C32347d) {
            C32347d c32347d = (C32347d) interfaceC3049b;
            float fM134883m = this.f129100b.m134883m();
            int iM134886p = this.f129100b.m134886p();
            int iM134887q = this.f129100b.m134887q();
            int iM134888r = this.f129100b.m134888r();
            int iM134876f = this.f129100b.m134876f();
            if (this.f129100b.m134843A()) {
                if (i11 == iM134888r) {
                    fM134883m = c32347d.m131817e();
                    iM134886p = c32347d.m131799a();
                } else if (i11 == iM134887q) {
                    fM134883m = c32347d.m131818f();
                    iM134886p = c32347d.m131800b();
                }
            } else if (i11 == iM134887q) {
                fM134883m = c32347d.m131817e();
                iM134886p = c32347d.m131799a();
            } else if (i11 == iM134876f) {
                fM134883m = c32347d.m131818f();
                iM134886p = c32347d.m131800b();
            }
            this.f129099a.setColor(iM134886p);
            canvas.drawCircle(i12, i13, fM134883m, this.f129099a);
        }
    }

    public C33747g(@NonNull Paint paint, @NonNull C33204a c33204a) {
        super(paint, c33204a);
    }
}
