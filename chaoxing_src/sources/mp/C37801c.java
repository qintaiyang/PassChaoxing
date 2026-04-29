package mp;

import android.app.Activity;
import com.chaoxing.mobile.live.voicelive.C16725h;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VOICE_LIVE_STATUS")
/* renamed from: mp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37801c extends AbstractC22898a {
    /* renamed from: G */
    private String m155463G() {
        String strM64895j = C16729l.m64894i(this.f84530a).m64895j();
        String strM64875d = C16725h.m64874e().m64875d();
        JSONObject jSONObject = new JSONObject();
        try {
            if (C26117w.m106867s(strM64895j) && C26117w.m106867s(strM64875d)) {
                jSONObject.put("status", 0);
            } else if (!C26117w.m106867s(strM64895j)) {
                jSONObject.put("liveId", strM64895j);
                jSONObject.put("status", 1);
            } else if (C26117w.m106867s(strM64875d)) {
                jSONObject.put("liveId", strM64875d);
                jSONObject.put("status", 2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing()) {
            return;
        }
        m91916q(m155463G());
    }

    public C37801c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
