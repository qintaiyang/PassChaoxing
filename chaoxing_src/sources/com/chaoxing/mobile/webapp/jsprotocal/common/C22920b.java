package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ANDROID_INPUT_MODE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22920b extends AbstractC22898a {

    /* renamed from: k */
    public static final String f84628k = "adjustResize";

    /* renamed from: l */
    public static final String f84629l = "adjustPan";

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            String strOptString = new JSONObject(value).optString("inputMode", null);
            if (strOptString != null) {
                if (strOptString.trim().equalsIgnoreCase(f84628k)) {
                    m91909j().getWindow().setSoftInputMode(16);
                } else if (strOptString.trim().equalsIgnoreCase(f84629l)) {
                    m91909j().getWindow().setSoftInputMode(32);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22920b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
