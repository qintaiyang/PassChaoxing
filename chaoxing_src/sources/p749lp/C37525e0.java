package p749lp;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.C19829a0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "FAST_PUNCH_STATUS")
/* renamed from: lp.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37525e0 extends AbstractC22898a {
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAutoPunchingHandle(C19829a0 autoPunchingEvent) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", autoPunchingEvent.m78415a());
            jSONObject.put("status", 0);
            if (autoPunchingEvent.m78416b()) {
                jSONObject.put("status", 1);
            } else if (autoPunchingEvent.m78417c()) {
                jSONObject.put("status", 2);
            }
            m91917r(this.f84532c, jSONObject.toString());
            C6335d.m22919d().m23008u().mo22952m("FAST_PUNCH_STATUS " + jSONObject.toString());
        } catch (Exception unused) {
            m91917r(this.f84532c, "获取极速打卡状态异常");
        }
    }

    public C37525e0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
    }
}
