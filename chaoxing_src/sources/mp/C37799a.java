package mp;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SPEED_LESSON_AUDIO_STATUS")
/* renamed from: mp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37799a extends AbstractC22898a {
    /* renamed from: G */
    public final String m155450G() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", 0);
            if (C23913a.m97492h0().m97569u0()) {
                jSONObject.put("status", 1);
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
        m91916q(m155450G());
    }

    public C37799a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
