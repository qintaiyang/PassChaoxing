package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.GroupCate;
import com.chaoxing.mobile.group.GroupInSupermaketActivity;
import com.chaoxing.mobile.group.branch.GroupListActivity;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.group.p230ui.GroupCategoryFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_GROUPLIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23063o extends AbstractC22898a {
    /* renamed from: G */
    private void m92544G() {
        GroupCate groupCate = new GroupCate();
        groupCate.setCateName("小组");
        groupCate.setIspublic(0);
        Intent intent = new Intent(m91909j(), (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", GroupCategoryFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTopBar", true);
        bundle.putSerializable("cate", groupCate);
        intent.putExtra("data", bundle);
        this.f84530a.startActivity(intent);
    }

    /* renamed from: H */
    public final void m92545H(WebViewerParams params) {
        Intent intent = new Intent(m91909j(), (Class<?>) GroupInSupermaketActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", params);
        intent.putExtras(bundle);
        m91909j().startActivity(intent);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("listType", 0);
            int iOptInt2 = jSONObject.optInt("showGroupPlaza", 0);
            if (iOptInt == 1) {
                m92544G();
                return;
            }
            if (iOptInt != 2) {
                Intent intent = new Intent(this.f84530a, (Class<?>) GroupListActivity.class);
                intent.putExtra("showGroupPlaza", iOptInt2);
                this.f84530a.startActivity(intent);
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setLoadType(1);
            webViewerParams.setTitle("小组");
            webViewerParams.setUrl(C2986a.f3179e + "app/circle/market");
            webViewerParams.setToolbarType(2);
            m92545H(webViewerParams);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23063o(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
