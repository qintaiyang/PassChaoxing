package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.ScrollWebView;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.p295ui.webapp.ActionMenu;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ADD_ACTION_MODE_MENU")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23246c extends AbstractC22898a {
    public C23246c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!TextUtils.isEmpty(value)) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(value).optJSONArray("menuList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 5) {
                    C6518a.m23606k(this.f84530a, "最多只能添加5个菜单").m23623s();
                    return;
                }
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        arrayList.add((ActionMenu) C40262a.m163448a(jSONArrayOptJSONArray.optJSONObject(i11).toString(), ActionMenu.class));
                    }
                }
                if (!arrayList.isEmpty()) {
                    ((ScrollWebView) this.f84533d.m106541k()).setMenuList(arrayList);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
