package p749lp;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.office.attendance.statistics.AttendanceStatisticsActivity;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;
import pk.C39006b2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "PUNCH_STCS_ENC")
/* renamed from: lp.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37523d0 extends AbstractC22898a {
    /* renamed from: G */
    public final void m154336G() {
        this.f84530a.startActivity(new Intent(this.f84530a, (Class<?>) AttendanceStatisticsActivity.class));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing() || C26117w.m106865q(value)) {
            return;
        }
        try {
            String strOptString = new JSONObject(value).optString("fid");
            WfwUnitConfig wfwUnitConfig = new WfwUnitConfig();
            wfwUnitConfig.setWfwfid(strOptString);
            C39006b2.m159040a().m159043d(wfwUnitConfig);
            m154336G();
        } catch (Exception unused) {
            m91917r(this.f84532c, "跳转统计界面异常");
        }
    }

    public C37523d0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C39006b2.m159040a().m159042c();
    }
}
