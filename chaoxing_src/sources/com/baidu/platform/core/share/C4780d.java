package com.baidu.platform.core.share;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.utils.C3209b;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.domain.InterfaceC4791c;
import com.baidu.platform.util.C4793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4780d extends AbstractC4613c {
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01f1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13451a(RouteShareURLOption routeShareURLOption) {
        String str;
        String str2;
        String str3;
        String str4;
        C4793a c4793a = new C4793a();
        Point pointLl2point = CoordUtil.ll2point(routeShareURLOption.mFrom.getLocation());
        Point pointLl2point2 = CoordUtil.ll2point(routeShareURLOption.mTo.getLocation());
        String str5 = "2$$$$$$";
        if (pointLl2point != null) {
            str = "1$$$$" + pointLl2point.f12877x + "," + pointLl2point.f12878y + C3209b.f5668c;
        } else {
            str = "2$$$$$$";
        }
        String name = routeShareURLOption.mFrom.getName();
        String str6 = "";
        if (name == null || name.equals("")) {
            name = "起点";
        }
        String str7 = str + name + "$$0$$$$";
        if (pointLl2point2 != null) {
            str5 = "1$$$$" + pointLl2point2.f12877x + "," + pointLl2point2.f12878y + C3209b.f5668c;
        }
        String name2 = routeShareURLOption.mTo.getName();
        if (name2 == null || name2.equals("")) {
            name2 = "终点";
        }
        String str8 = str5 + name2 + "$$0$$$$";
        int iOrdinal = routeShareURLOption.mMode.ordinal();
        if (iOrdinal == 0) {
            c4793a.m13495a("sc", m13452b(routeShareURLOption.mFrom.getCity()) + "");
            c4793a.m13495a("ec", m13452b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=carRoute";
            str3 = "nav";
        } else if (iOrdinal == 1) {
            c4793a.m13495a("sc", m13452b(routeShareURLOption.mFrom.getCity()) + "");
            c4793a.m13495a("ec", m13452b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=footRoute";
            str3 = "walk";
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    str4 = "";
                } else {
                    str4 = "&i=" + routeShareURLOption.mPn + ",1,1&sharecallbackflag=busRoute";
                    c4793a.m13495a("c", routeShareURLOption.mCityCode + "");
                    str6 = "bt";
                }
                c4793a.m13495a("sn", str7);
                c4793a.m13495a("en", str8);
                if (!TextUtils.isEmpty(routeShareURLOption.mFrom.getPoiId())) {
                    c4793a.m13495a("origin_uid", routeShareURLOption.mFrom.getPoiId());
                }
                if (!TextUtils.isEmpty(routeShareURLOption.mTo.getPoiId())) {
                    c4793a.m13495a("destination_uid", routeShareURLOption.mTo.getPoiId());
                }
                this.f12857c.m13495a("url", "https://map.baidu.com/?newmap=1&s=" + str6 + (AppMD5.encodeUrlParamsValue("&" + c4793a.m13496a() + ("&start=" + name + "&end=" + name2)) + str4));
                this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
            }
            c4793a.m13495a("sc", m13452b(routeShareURLOption.mFrom.getCity()) + "");
            c4793a.m13495a("ec", m13452b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=cycleRoute";
            str3 = "cycle";
        }
        String str9 = str2;
        str6 = str3;
        str4 = str9;
        c4793a.m13495a("sn", str7);
        c4793a.m13495a("en", str8);
        if (!TextUtils.isEmpty(routeShareURLOption.mFrom.getPoiId())) {
        }
        if (!TextUtils.isEmpty(routeShareURLOption.mTo.getPoiId())) {
        }
        this.f12857c.m13495a("url", "https://map.baidu.com/?newmap=1&s=" + str6 + (AppMD5.encodeUrlParamsValue("&" + c4793a.m13496a() + ("&start=" + name + "&end=" + name2)) + str4));
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
    }

    public C4780d(RouteShareURLOption routeShareURLOption) {
        m13451a(routeShareURLOption);
    }

    /* renamed from: b */
    private int m13452b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13485o();
    }
}
