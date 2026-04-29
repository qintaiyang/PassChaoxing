package com.chaoxing.mobile.voice.jsprotocal;

import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.jsprotocal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22824d extends AbstractC22821a {

    /* renamed from: g */
    public Fragment f84310g;

    /* renamed from: h */
    public C21234p f84311h;

    @Override // com.chaoxing.mobile.voice.jsprotocal.AbstractC22821a, p1012v8.InterfaceC40697b
    public void execute(String value) {
        if (CommonUtils.isFastClick(this.f84296b)) {
            return;
        }
        try {
            Resource resourceM83997d = C21267t.m83997d(new JSONObject(value));
            resourceM83997d.setReferer(this.f84299e.getUrl());
            this.f84311h.m83857i(this.f84295a, this.f84310g, resourceM83997d);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22824d(Fragment fragment, WebView vWeb) {
        super(fragment.getActivity(), vWeb);
        this.f84311h = new C21234p();
        this.f84310g = fragment;
        this.f84296b = "CLIENT_OPEN_RES";
    }
}
