package com.baidu.platform.core.district;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5270a extends AbstractC5139c {
    /* renamed from: a */
    private void m16638a(DistrictSearchOption districtSearchOption) {
        if (districtSearchOption == null) {
            return;
        }
        this.f14584c.m16776a("qt", "con");
        this.f14584c.m16776a("rp_format", "json");
        this.f14584c.m16776a("rp_filter", "mobile");
        this.f14584c.m16776a("area_res", C40111a.f146200j);
        this.f14584c.m16776a("addr_identify", "1");
        this.f14584c.m16776a("ie", "utf-8");
        this.f14584c.m16776a("pn", "0");
        this.f14584c.m16776a("rn", "10");
        this.f14584c.m16776a("c", districtSearchOption.mCityName);
        String str = districtSearchOption.mDistrictName;
        if (str == null || str.equals("")) {
            this.f14584c.m16776a(ActVideoSetting.WIFI_DISPLAY, districtSearchOption.mCityName);
        } else {
            this.f14584c.m16776a(ActVideoSetting.WIFI_DISPLAY, districtSearchOption.mDistrictName);
        }
    }

    public C5270a(DistrictSearchOption districtSearchOption) {
        m16638a(districtSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16761j();
    }
}
