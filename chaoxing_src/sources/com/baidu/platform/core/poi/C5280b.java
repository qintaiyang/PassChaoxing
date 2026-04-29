package com.baidu.platform.core.poi;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.domain.InterfaceC5317c;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5280b extends AbstractC5139c {
    /* renamed from: a */
    private void m16658a(PoiIndoorOption poiIndoorOption) {
        this.f14584c.m16776a("qt", "indoor_s");
        this.f14584c.m16776a("x", "0");
        this.f14584c.m16776a("y", "0");
        this.f14584c.m16776a("from", "android_map_sdk");
        String str = poiIndoorOption.bid;
        if (str != null && !str.equals("")) {
            this.f14584c.m16776a(MapBundleKey.MapObjKey.OBJ_BID, str);
        }
        String str2 = poiIndoorOption.f13555wd;
        if (str2 != null && !str2.equals("")) {
            this.f14584c.m16776a(ActVideoSetting.WIFI_DISPLAY, str2);
        }
        String str3 = poiIndoorOption.floor;
        if (str3 != null && !str3.equals("")) {
            this.f14584c.m16776a("floor", str3);
        }
        this.f14584c.m16776a(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, poiIndoorOption.currentPage + "");
        this.f14584c.m16776a("pageSize", poiIndoorOption.pageSize + "");
    }

    public C5280b(PoiIndoorOption poiIndoorOption) {
        m16658a(poiIndoorOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16754c();
    }
}
