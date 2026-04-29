package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EXIT_LEVEL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23255j extends AbstractC22898a {
    /* renamed from: G */
    public void m93154G(String value) {
        if (C26119y.m106919e0(this.f84530a)) {
            return;
        }
        try {
            try {
                int iOptInt = C26117w.m106865q(value) ? 0 : new JSONObject(value).optInt("level", 0);
                if (m91910k().getParentFragment() instanceof HubFragment) {
                    ((HubFragment) m91910k().getParentFragment()).onBackPressed();
                    return;
                }
                if (iOptInt > 1) {
                    Intent intent = new Intent();
                    intent.putExtra("level", iOptInt - 1);
                    this.f84530a.setResult(-1, intent);
                } else {
                    this.f84530a.setResult(-1);
                }
                this.f84530a.finish();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (m91910k().getParentFragment() instanceof HubFragment) {
                    ((HubFragment) m91910k().getParentFragment()).onBackPressed();
                } else {
                    this.f84530a.setResult(-1);
                    this.f84530a.finish();
                }
            }
        } catch (Throwable th2) {
            if (m91910k().getParentFragment() instanceof HubFragment) {
                ((HubFragment) m91910k().getParentFragment()).onBackPressed();
            } else {
                this.f84530a.setResult(-1);
                this.f84530a.finish();
            }
            throw th2;
        }
    }

    public C23255j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93154G(value);
    }
}
