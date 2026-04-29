package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import android.app.Activity;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CLOUD_DISK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22915g extends AbstractC22898a {
    /* renamed from: G */
    public final void m91990G(int type, String fid, String title) {
        if (type == 0) {
            CloudParams cloudParams = new CloudParams();
            cloudParams.setFolderEnable(1);
            cloudParams.setTitleClickAble(0);
            cloudParams.setCloudType(1);
            cloudParams.setFid(fid);
            cloudParams.setTitle(title);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(this.f84530a, cloudParams);
        }
    }

    public C22915g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: H */
    private void m91989H(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            m91990G(jSONObject.optInt("cloudType", 0), jSONObject.optString("fid"), jSONObject.optString("title"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91989H(value);
    }
}
