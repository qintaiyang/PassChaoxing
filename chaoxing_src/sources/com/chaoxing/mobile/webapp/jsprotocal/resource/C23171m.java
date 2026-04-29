package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_RECENT_USE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23171m extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85561k;

    /* renamed from: G */
    public final void m92955G(int showCommonUse) {
        RecentRecordActivity.m90747G5(this.f85561k, showCommonUse);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            m92955G(new JSONObject(value).optInt("showCommonUsed"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23171m(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85561k = activity;
    }
}
