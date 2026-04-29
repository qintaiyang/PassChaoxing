package com.baidu.platform.core.poi;

import android.util.Log;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.tencent.connect.common.Constants;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5282d extends AbstractC5139c {
    /* renamed from: a */
    private void m16664a(PoiDetailSearchOption poiDetailSearchOption) {
        if (poiDetailSearchOption == null) {
            Log.e(C5282d.class.getSimpleName(), "Option is null");
            return;
        }
        if (!poiDetailSearchOption.isSearchByUids()) {
            poiDetailSearchOption.poiUids(poiDetailSearchOption.getUid());
        }
        this.f14584c.m16776a("uids", poiDetailSearchOption.getUids());
        this.f14584c.m16776a("extensions_adcode", poiDetailSearchOption.isExtendAdcode() ? C40111a.f146200j : "false");
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a(Constants.PARAM_SCOPE, "2");
    }

    public C5282d(PoiDetailSearchOption poiDetailSearchOption) {
        m16664a(poiDetailSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16773v();
    }
}
