package com.baidu.platform.comapi.util;

import android.text.TextUtils;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C5003t;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5239g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.util.g$a */
    public static class a {

        /* renamed from: a */
        private static C5239g f15260a = new C5239g();
    }

    /* renamed from: a */
    public static C5239g m16567a() {
        return a.f15260a;
    }

    /* renamed from: c */
    private ArrayList<LatLng> m16569c(String str) {
        return new C5003t().m15119e(str);
    }

    /* renamed from: a */
    public ArrayList<LatLng> m16570a(String str, int i11) {
        if (!TextUtils.isEmpty(str) && i11 != EncodePointType.NONE.ordinal()) {
            if (i11 == EncodePointType.BUILDINGINFO.ordinal()) {
                return m16571b(str);
            }
            if (i11 == EncodePointType.AOI.ordinal()) {
                return m16568a(str);
            }
            if (i11 == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                return m16569c(str);
            }
        }
        return null;
    }

    /* renamed from: b */
    public ArrayList<LatLng> m16571b(String str) {
        return new C5003t().m15118d(str);
    }

    /* renamed from: a */
    private ArrayList<LatLng> m16568a(String str) {
        return new C5003t().m15117b(str);
    }
}
