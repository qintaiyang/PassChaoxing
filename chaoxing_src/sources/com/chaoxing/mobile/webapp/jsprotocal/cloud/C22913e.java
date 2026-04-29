package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import ae.C0133a;
import android.app.Activity;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CLOUD_OTHERS_FOLDER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22913e extends AbstractC22898a {
    /* renamed from: G */
    public final void m91988G(CloudDiskFile1 folder) {
        CloudParams cloudParams = new CloudParams();
        cloudParams.setFolderEnable(0);
        cloudParams.setTitleClickAble(0);
        cloudParams.setCloudType(CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
        cloudParams.setCloudDiskFile(folder);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39760c(this.f84530a, cloudParams);
    }

    public C22913e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: H */
    private void m91987H(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            new JSONObject(value);
            m91988G((CloudDiskFile1) C0133a.m637b(value, CloudDiskFile1.class));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91987H(value);
    }
}
