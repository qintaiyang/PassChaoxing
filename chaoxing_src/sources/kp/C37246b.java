package kp;

import android.app.Activity;
import com.chaoxing.mobile.ocrnew.C19761d;
import com.chaoxing.mobile.ocrnew.p240ui.TransferAndGoneActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OCR_ERASURE")
/* renamed from: kp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37246b extends AbstractC22898a {

    /* renamed from: k */
    public int f137577k;

    public C37246b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C19761d.m77809y(m91909j()).m77829T(this.f84533d);
        try {
            if (!C26117w.m106865q(value)) {
                this.f137577k = new JSONObject(value).optInt("fromType");
                C19761d.m77809y(this.f84530a).m77826Q(this.f137577k);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        TransferAndGoneActivity.m77883U4(this.f84530a, this.f137577k, "erasure");
    }
}
