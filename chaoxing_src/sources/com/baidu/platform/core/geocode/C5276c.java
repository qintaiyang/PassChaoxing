package com.baidu.platform.core.geocode;

import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.geocode.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5276c extends AbstractC5139c {
    /* renamed from: a */
    private void m16646a(GeoCodeOption geoCodeOption) {
        this.f14584c.m16776a("city", geoCodeOption.mCity);
        this.f14584c.m16776a("address", geoCodeOption.mAddress);
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("ret_coordtype", "bd09ll");
        this.f14584c.m16776a("from", "android_map_sdk");
    }

    public C5276c(GeoCodeOption geoCodeOption) {
        m16646a(geoCodeOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16764m();
    }
}
