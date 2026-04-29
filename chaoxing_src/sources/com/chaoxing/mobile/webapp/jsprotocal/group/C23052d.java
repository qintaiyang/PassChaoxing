package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.editor.EditorForGroupTaskFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CLASS_GROUP_TASK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23052d extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("key");
            int iOptInt = jSONObject.optInt("needLoad");
            Intent intent = new Intent(m91909j(), (Class<?>) EditorForGroupTaskFragment.class);
            Bundle bundle = new Bundle();
            bundle.putString("key", strOptString);
            bundle.putInt("needLoad", iOptInt);
            intent.putExtras(bundle);
            C37442g.m153809g(m91909j(), intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23052d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
