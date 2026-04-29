package p749lp;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.office.AutoPunchSettingActivity;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;
import pk.C39006b2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "FAST_PUNCH_PAGE")
/* renamed from: lp.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37547y extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing() || C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("fid");
            WfwUnitConfig wfwUnitConfig = new WfwUnitConfig();
            wfwUnitConfig.setWfwfid(strOptString);
            C39006b2.m159040a().m159043d(wfwUnitConfig);
            int iOptInt = jSONObject.optInt("hasGroup");
            boolean z11 = true;
            if (iOptInt != 1) {
                z11 = false;
            }
            Intent intent = new Intent(this.f84530a, (Class<?>) AutoPunchSettingActivity.class);
            intent.putExtra("attendanceRules", z11);
            this.f84530a.startActivity(intent);
        } catch (Exception unused) {
            m91917r(this.f84532c, "跳转极速打卡配置界面异常");
        }
    }

    public C37547y(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C39006b2.m159040a().m159042c();
    }
}
