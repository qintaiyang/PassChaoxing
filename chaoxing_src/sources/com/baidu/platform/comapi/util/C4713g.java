package com.baidu.platform.comapi.util;

import android.text.TextUtils;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4477t;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4713g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.util.g$a */
    public static class a {

        /* renamed from: a */
        private static C4713g f13533a = new C4713g();
    }

    /* renamed from: a */
    public static C4713g m13286a() {
        return a.f13533a;
    }

    /* renamed from: c */
    private ArrayList<LatLng> m13288c(String str) {
        return new C4477t().m11838e(str);
    }

    /* renamed from: a */
    public ArrayList<LatLng> m13289a(String str, int i9) {
        if (!TextUtils.isEmpty(str) && i9 != EncodePointType.NONE.ordinal()) {
            if (i9 == EncodePointType.BUILDINGINFO.ordinal()) {
                return m13290b(str);
            }
            if (i9 == EncodePointType.AOI.ordinal()) {
                return m13287a(str);
            }
            if (i9 == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                return m13288c(str);
            }
        }
        return null;
    }

    /* renamed from: b */
    public ArrayList<LatLng> m13290b(String str) {
        return new C4477t().m11837d(str);
    }

    /* renamed from: a */
    private ArrayList<LatLng> m13287a(String str) {
        return new C4477t().m11836b(str);
    }
}
