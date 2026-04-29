package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.os.Bundle;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.topic.UsersTopicTabActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_MY_TOPIC_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23066r extends AbstractC22898a {
    public C23066r(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            if (C26117w.m106867s(value)) {
                return;
            }
            String strOptString = new JSONObject(value).optString("bbsid", "");
            Group group = new Group();
            group.setBbsid(strOptString);
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", group);
            bundle.putBoolean("choiceModel", false);
            bundle.putInt("client_open_my_topic_list", 1);
            UsersTopicTabActivity.m55948h5(this.f84530a, bundle);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
