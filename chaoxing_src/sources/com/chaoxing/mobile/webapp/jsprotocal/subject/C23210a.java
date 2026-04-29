package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.ReadSubjectController;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CONTROL_FLOATSHOW")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23210a extends AbstractC22898a {
    public C23210a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        try {
            if (new JSONObject(value).optInt("showFloat") == 1) {
                ReadSubjectController.m91825h().m91833o(m91909j());
            } else {
                ReadSubjectController.m91825h().m91832m();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
