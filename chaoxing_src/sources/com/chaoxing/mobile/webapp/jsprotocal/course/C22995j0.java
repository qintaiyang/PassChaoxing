package com.chaoxing.mobile.webapp.jsprotocal.course;

import ae.C0133a;
import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import ie.C33967m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SETTING_CONFIG")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22995j0 extends AbstractC22898a {

    /* renamed from: k */
    public static final String f84866k = "setting_";

    /* renamed from: l */
    public static final String f84867l = "sp_client_setting_";

    /* renamed from: m */
    public static final String f84868m = "config";

    /* renamed from: G */
    public final void m92266G(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("optionTag", -1);
            String strOptString = jSONObject.optString("settingKey");
            if (iOptInt == 1) {
                String strM137208o = C33967m.m137208o(this.f84530a, "sp_client_setting_", m92267H("config"), "");
                Map map = new HashMap();
                if (!C33960f.m137127c(strM137208o)) {
                    map = (Map) C0133a.m637b(strM137208o, Map.class);
                }
                if (C33960f.m137137m(strOptString) && strOptString.startsWith(f84866k)) {
                    if (map.containsKey(strOptString)) {
                        map.remove(strOptString);
                    }
                    map.put(strOptString, jSONObject.optString("data"));
                }
                C33967m.m137187A(this.f84530a, "sp_client_setting_", m92267H("config"), C0133a.m642g(map));
                return;
            }
            if (iOptInt == 0) {
                String strM137208o2 = C33967m.m137208o(this.f84530a, "sp_client_setting_", m92267H("config"), "");
                Map map2 = new HashMap();
                if (!C33960f.m137127c(strM137208o2)) {
                    map2 = (Map) C0133a.m637b(strM137208o2, Map.class);
                }
                String strOptString2 = jSONObject.optString("settingKey");
                if (C33960f.m137137m(strOptString) && strOptString.startsWith(f84866k)) {
                    String str = (String) map2.get(strOptString2);
                    m91916q((C33960f.m137137m(str) ? new JSONObject(str) : new JSONObject()).toString());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public String m92267H(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    public C22995j0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        m92266G(value);
    }
}
