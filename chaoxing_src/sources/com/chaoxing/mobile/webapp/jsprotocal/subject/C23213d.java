package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import android.content.Intent;
import ch.C3192b;
import com.chaoxing.mobile.resource.SubjectActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SPECIAL_EDIT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23213d extends AbstractC22898a {
    public C23213d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("specialTitle");
            String strOptString2 = jSONObject.optString(C3192b.f3927f);
            Intent intent = new Intent(this.f84530a, (Class<?>) SubjectActivity.class);
            intent.putExtra("title", strOptString);
            intent.putExtra("id", strOptString2);
            this.f84530a.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
