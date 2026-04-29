package com.chaoxing.mobile.webapp.jsprotocal.work;

import android.R;
import android.app.Activity;
import android.content.Intent;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.market.ResourceMarketActivity;
import com.chaoxing.mobile.resource.market.ResourceMarketFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SUBSCRIPTION_MARKET")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.work.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23275d extends AbstractC22898a {
    public C23275d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            this.f84530a.startActivity(new Intent(this.f84530a, (Class<?>) ResourceMarketActivity.class));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (jSONObject.optInt("hasSubItem") == 1) {
                String strOptString = jSONObject.optString("folderName");
                int iOptInt = jSONObject.optInt("folderId");
                if (iOptInt > 0) {
                    Intent intent = new Intent(this.f84530a, (Class<?>) FragmentContainerActivity.class);
                    intent.putExtra("url", C21883s.m87129k8(this.f84530a, iOptInt));
                    intent.putExtra("title", strOptString);
                    intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, ResourceMarketFragment.class.getName());
                    this.f84530a.startActivity(intent);
                    m91909j().overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
