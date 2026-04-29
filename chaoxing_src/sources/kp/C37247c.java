package kp;

import android.app.Activity;
import android.net.Uri;
import com.chaoxing.mobile.ocrnew.C19761d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OCR_ERASURE_RESULT")
/* renamed from: kp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37247c extends AbstractC22898a {
    public C37247c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C19761d.m77809y(m91909j()).m77829T(this.f84533d);
        List<Uri> listM77812C = C19761d.m77809y(this.f84530a).m77812C();
        if (listM77812C != null && !listM77812C.isEmpty()) {
            C19761d.m77809y(m91909j()).m77833X(listM77812C);
        }
    }
}
