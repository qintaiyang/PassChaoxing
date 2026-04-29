package com.baidu.platform.core.geocode;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.geocode.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4750c extends AbstractC4613c {
    /* renamed from: a */
    private void m13365a(GeoCodeOption geoCodeOption) {
        this.f12857c.m13495a("city", geoCodeOption.mCity);
        this.f12857c.m13495a("address", geoCodeOption.mAddress);
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a("ret_coordtype", "bd09ll");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
    }

    public C4750c(GeoCodeOption geoCodeOption) {
        m13365a(geoCodeOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13483m();
    }
}
