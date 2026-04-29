package com.baidu.platform.core.aoi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.umeng.analytics.pro.C30836f;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.aoi.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5263c extends AbstractC5139c {
    /* renamed from: a */
    private void m16630a(AoiSearchOption aoiSearchOption) {
        if (aoiSearchOption == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList<LatLng> latLngList = aoiSearchOption.getLatLngList();
        if (latLngList != null && latLngList.size() > 0) {
            for (int i11 = 0; i11 < latLngList.size(); i11++) {
                LatLng latLngGcjToBaidu = latLngList.get(i11);
                if (latLngGcjToBaidu != null) {
                    if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                        latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
                    }
                    sb2.append(latLngGcjToBaidu.longitude);
                    sb2.append(",");
                    sb2.append(latLngGcjToBaidu.latitude);
                    if (latLngList.size() - 1 == i11) {
                        break;
                    } else {
                        sb2.append(";");
                    }
                }
            }
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f14584c.m16776a(C30836f.f118309B, string);
        this.f14584c.m16776a("coordtype", "bd09ll");
        this.f14584c.m16776a("from", "android_map_sdk");
        this.f14584c.m16776a("output", "json");
    }

    public C5263c(AoiSearchOption aoiSearchOption) {
        m16630a(aoiSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16771t();
    }
}
