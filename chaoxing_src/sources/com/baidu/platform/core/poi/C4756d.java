package com.baidu.platform.core.poi;

import android.util.Log;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4756d extends AbstractC4613c {
    /* renamed from: a */
    private void m13383a(PoiDetailSearchOption poiDetailSearchOption) {
        if (poiDetailSearchOption == null) {
            Log.e(C4756d.class.getSimpleName(), "Option is null");
            return;
        }
        if (!poiDetailSearchOption.isSearchByUids()) {
            poiDetailSearchOption.poiUids(poiDetailSearchOption.getUid());
        }
        this.f12857c.m13495a("uids", poiDetailSearchOption.getUids());
        this.f12857c.m13495a("extensions_adcode", poiDetailSearchOption.isExtendAdcode() ? C7227a.f22670j : C7227a.f22671k);
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a("scope", "2");
    }

    public C4756d(PoiDetailSearchOption poiDetailSearchOption) {
        m13383a(poiDetailSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13492v();
    }
}
