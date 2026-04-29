package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.ReadSubjectController;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_GET_FLOATSTATE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23214e extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            boolean zM91828k = ReadSubjectController.m91828k(this.f84530a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("floatState", zM91828k);
            String strM91827j = ReadSubjectController.m91827j(m91910k().getContext());
            if (C33960f.m137137m(strM91827j)) {
                jSONObject.put("specialUrl", strM91827j);
            }
            String strM91826i = ReadSubjectController.m91826i(m91910k().getContext());
            if (C33960f.m137137m(strM91826i)) {
                jSONObject.put("specialImageUrl", strM91826i);
            }
            m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23214e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
