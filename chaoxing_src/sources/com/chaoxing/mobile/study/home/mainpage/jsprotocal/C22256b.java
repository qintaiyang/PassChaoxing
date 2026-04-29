package com.chaoxing.mobile.study.home.mainpage.jsprotocal;

import android.app.Activity;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22256b extends AbstractC22255a {

    /* renamed from: g */
    public LifecycleOwner f82009g;

    /* renamed from: h */
    public C21234p f82010h;

    @Override // com.chaoxing.mobile.study.home.mainpage.jsprotocal.AbstractC22255a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (CommonUtils.isFastClick(this.f82005b)) {
            return;
        }
        try {
            Resource resourceM83997d = C21267t.m83997d(new JSONObject(value));
            resourceM83997d.setReferer(this.f82008e.getUrl());
            this.f82010h.m83857i(this.f82004a, this.f82009g, resourceM83997d);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22256b(Activity context, LifecycleOwner owner, WebView vWeb) {
        super(context, vWeb);
        this.f82010h = new C21234p();
        this.f82009g = owner;
        this.f82005b = "CLIENT_OPEN_RES";
    }
}
