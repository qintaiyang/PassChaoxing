package p749lp;

import android.app.Activity;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.net.SocketException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C37529g0.f138458k)
/* renamed from: lp.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37529g0 extends AbstractC22898a {

    /* renamed from: k */
    public static final String f138458k = "WIFI_LINK_INFO";

    /* renamed from: G */
    public static /* synthetic */ void m154337G(C37529g0 c37529g0) throws JSONException, SocketException {
        if (!NetworkUtils.isNetworkAvailable(c37529g0.f84530a)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("msg", "未连接网络");
            c37529g0.m91917r(c37529g0.f84532c, jSONObject.toString());
            C6335d.m22919d().m23008u().mo22905d(f138458k, "未连接网络");
            return;
        }
        if (!C20077a2.m79221I(c37529g0.f84530a)) {
            if (C20077a2.m79217E(c37529g0.f84530a)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put("msg", "未连接WiFi");
                c37529g0.m91917r(c37529g0.f84532c, jSONObject2.toString());
                C6335d.m22919d().m23008u().mo22905d(f138458k, "链接了移动网络");
                return;
            }
            return;
        }
        WiFiBean wiFiBeanM79244q = C20077a2.m79244q(c37529g0.f84530a.getApplicationContext());
        String strM79246s = C20077a2.m79246s(wiFiBeanM79244q);
        String wifiMacAddress = wiFiBeanM79244q.getWifiMacAddress();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("wifiName", strM79246s);
        jSONObject3.put("wifiMac", wifiMacAddress);
        String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("result", jSONObject3.toString());
        jSONObject4.put("time", strM79496m);
        jSONObject4.put("enc", C20077a2.m79234g(jSONObject3, strM79496m));
        jSONObject4.put("success", true);
        c37529g0.m91917r(c37529g0.f84532c, jSONObject4.toString());
        C6335d.m22919d().m23008u().mo22905d(f138458k, "链接了wifi网络" + strM79246s + "mac=" + wifiMacAddress);
    }

    /* renamed from: H */
    public final void m154338H() {
        C33968n.m137221b(new InterfaceC33958d() { // from class: lp.f0
            @Override // ie.InterfaceC33958d
            public final void run() throws JSONException, SocketException {
                C37529g0.m154337G(this.f138456a);
            }
        });
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing() || C26117w.m106865q(value)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f138458k, "execute value=" + value);
        m154338H();
    }

    public C37529g0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }
}
