package com.baidu.platform.core.aoi;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;
import java.util.ArrayList;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.aoi.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4737c extends AbstractC4613c {
    /* renamed from: a */
    private void m13349a(AoiSearchOption aoiSearchOption) {
        if (aoiSearchOption == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<LatLng> latLngList = aoiSearchOption.getLatLngList();
        if (latLngList != null && latLngList.size() > 0) {
            for (int i9 = 0; i9 < latLngList.size(); i9++) {
                LatLng latLngGcjToBaidu = latLngList.get(i9);
                if (latLngGcjToBaidu != null) {
                    if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                        latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
                    }
                    sb.append(latLngGcjToBaidu.longitude);
                    sb.append(",");
                    sb.append(latLngGcjToBaidu.latitude);
                    if (latLngList.size() - 1 == i9) {
                        break;
                    } else {
                        sb.append(C6273f.f19308b);
                    }
                }
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f12857c.m13495a("locations", string);
        this.f12857c.m13495a("coordtype", "bd09ll");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
        this.f12857c.m13495a("output", "json");
    }

    public C4737c(AoiSearchOption aoiSearchOption) {
        m13349a(aoiSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13490t();
    }
}
