package com.baidu.platform.core.district;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4744a extends AbstractC4613c {
    /* renamed from: a */
    private void m13357a(DistrictSearchOption districtSearchOption) {
        if (districtSearchOption == null) {
            return;
        }
        this.f12857c.m13495a("qt", "con");
        this.f12857c.m13495a("rp_format", "json");
        this.f12857c.m13495a("rp_filter", "mobile");
        this.f12857c.m13495a("area_res", C7227a.f22670j);
        this.f12857c.m13495a("addr_identify", "1");
        this.f12857c.m13495a("ie", "utf-8");
        this.f12857c.m13495a("pn", "0");
        this.f12857c.m13495a("rn", "10");
        this.f12857c.m13495a("c", districtSearchOption.mCityName);
        String str = districtSearchOption.mDistrictName;
        if (str == null || str.equals("")) {
            this.f12857c.m13495a("wd", districtSearchOption.mCityName);
        } else {
            this.f12857c.m13495a("wd", districtSearchOption.mDistrictName);
        }
    }

    public C4744a(DistrictSearchOption districtSearchOption) {
        m13357a(districtSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13480j();
    }
}
