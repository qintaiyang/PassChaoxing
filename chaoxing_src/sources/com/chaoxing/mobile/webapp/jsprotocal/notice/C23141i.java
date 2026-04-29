package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_NOTICE_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23141i extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85367k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("notice_type");
            int iOptInt2 = jSONObject.optInt("noticelist_type");
            String strOptString = jSONObject.optString("couseId");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString("courseId");
            }
            int iOptInt3 = jSONObject.optInt("receiver_type");
            Bundle bundle = new Bundle();
            bundle.putInt("notice_type", iOptInt);
            bundle.putInt("noticelist_type", iOptInt2);
            bundle.putString("courseId", strOptString);
            bundle.putInt("receiver_type", iOptInt3);
            Intent intent = new Intent(this.f85367k, (Class<?>) NoticeListActivity.class);
            intent.putExtras(bundle);
            intent.putExtra(C10883e.f36843a, C10883e.f36826J);
            this.f85367k.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23141i(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85367k = activity;
    }
}
