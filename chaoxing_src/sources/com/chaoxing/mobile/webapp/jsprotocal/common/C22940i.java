package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_COMMON_ATTACHMENT_TRANSFER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22940i extends AbstractC22898a {
    public C22940i(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    private void m92149G(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONArray jSONArray = new JSONObject(value).getJSONArray("attachment");
                if (jSONArray != null && jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        Attachment attachmentM156010b = C37914j.m156010b(jSONArray.getJSONObject(i11));
                        if (attachmentM156010b != null) {
                            arrayList.add(attachmentM156010b);
                        }
                    }
                    SourceData sourceData = new SourceData();
                    sourceData.setSourceType(9);
                    C13449m.m51820J(this.f84530a, 1, sourceData, arrayList);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92149G(value);
    }
}
