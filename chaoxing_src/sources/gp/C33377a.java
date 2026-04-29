package gp;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_APP_REVIEW")
/* renamed from: gp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33377a extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C18585c c18585c = new C18585c(m91909j(), 10);
        try {
            JSONObject jSONObject = new JSONObject(value);
            boolean zOptBoolean = jSONObject.optBoolean("noAlert", false);
            String strOptString = jSONObject.optString("type", "");
            if (zOptBoolean) {
                c18585c.m73056e();
            } else {
                c18585c.m73061j(System.currentTimeMillis(), strOptString);
            }
        } catch (Exception e11) {
            c18585c.m73060i(System.currentTimeMillis());
            C6335d.m22919d().m23008u().mo22908e("CLIENT_APP_REVIEW", "error", e11);
        }
    }

    public C33377a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
