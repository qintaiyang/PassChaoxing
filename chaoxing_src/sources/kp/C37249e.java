package kp;

import android.app.Activity;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OCR_REC")
/* renamed from: kp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37249e extends AbstractC22898a {

    /* renamed from: k */
    public static final int f137578k = 62241;

    public C37249e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m153201G() {
        C8162a.m31301a(m91909j().getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        c13697b.m52642q(true);
        c13697b.m52641p(257);
        c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal());
        C40307a.m163709c().mo63233t(this.f84530a, null, c13697b.m52626a(), 62241);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m153201G();
    }
}
