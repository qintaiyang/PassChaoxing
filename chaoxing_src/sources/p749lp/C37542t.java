package p749lp;

import android.app.Activity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "DEVICE_ONLY_ID_ENC")
/* renamed from: lp.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37542t extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
            String[] strArrM79233f = C20077a2.m79233f();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("msign", strArrM79233f[0]);
            jSONObject2.put("device", strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
            jSONObject.put("result", jSONObject2.toString());
            jSONObject.put("time", strM79496m);
            jSONObject.put("enc", C20077a2.m79234g(jSONObject2, strM79496m));
            jSONObject.put("success", true);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception unused) {
            m91917r(this.f84532c, "获取设备唯一ID异常");
        }
    }

    public C37542t(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }
}
