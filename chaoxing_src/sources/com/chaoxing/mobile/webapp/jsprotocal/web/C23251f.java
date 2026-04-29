package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHANGE_STATUS_BAR_COLOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23251f extends AbstractC22898a {
    public C23251f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C33960f.m137127c(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("alpha");
                int iOptInt2 = jSONObject.optInt("red");
                int iOptInt3 = jSONObject.optInt("green");
                int iOptInt4 = jSONObject.optInt("blue");
                WebAppViewerFragment webAppViewerFragmentM91910k = m91910k();
                webAppViewerFragmentM91910k.m93526Ra(Color.argb(iOptInt, iOptInt2, iOptInt3, iOptInt4));
                webAppViewerFragmentM91910k.m93546bb();
                View viewM93528T9 = webAppViewerFragmentM91910k.m93528T9();
                if (viewM93528T9 != null) {
                    viewM93528T9.setBackgroundColor(Color.argb(iOptInt, iOptInt2, iOptInt3, iOptInt4));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
