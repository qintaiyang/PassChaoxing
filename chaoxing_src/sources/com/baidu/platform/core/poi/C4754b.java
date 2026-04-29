package com.baidu.platform.core.poi;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4754b extends AbstractC4613c {
    /* renamed from: a */
    private void m13377a(PoiIndoorOption poiIndoorOption) {
        this.f12857c.m13495a("qt", "indoor_s");
        this.f12857c.m13495a("x", "0");
        this.f12857c.m13495a("y", "0");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
        String str = poiIndoorOption.bid;
        if (str != null && !str.equals("")) {
            this.f12857c.m13495a(MapBundleKey.MapObjKey.OBJ_BID, str);
        }
        String str2 = poiIndoorOption.f11828wd;
        if (str2 != null && !str2.equals("")) {
            this.f12857c.m13495a("wd", str2);
        }
        String str3 = poiIndoorOption.floor;
        if (str3 != null && !str3.equals("")) {
            this.f12857c.m13495a("floor", str3);
        }
        this.f12857c.m13495a(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, poiIndoorOption.currentPage + "");
        this.f12857c.m13495a("pageSize", poiIndoorOption.pageSize + "");
    }

    public C4754b(PoiIndoorOption poiIndoorOption) {
        m13377a(poiIndoorOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13473c();
    }
}
