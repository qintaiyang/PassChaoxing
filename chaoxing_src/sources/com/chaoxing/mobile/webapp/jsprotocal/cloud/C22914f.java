package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import android.app.Activity;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_RES")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22914f extends AbstractC22898a {

    /* renamed from: k */
    public C21234p f84603k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (CommonUtils.isFastClick(this.f84532c)) {
            return;
        }
        try {
            Resource resourceM83997d = C21267t.m83997d(new JSONObject(value));
            resourceM83997d.setReferer(this.f84533d.m106541k().getUrl());
            this.f84603k.m83857i(m91910k().getContext(), m91910k(), resourceM83997d);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22914f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84603k = new C21234p();
    }
}
