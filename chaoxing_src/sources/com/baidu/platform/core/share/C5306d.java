package com.baidu.platform.core.share;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.domain.InterfaceC5317c;
import com.baidu.platform.util.C5319a;
import com.fanzhou.document.SpeechInfo;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5306d extends AbstractC5139c {
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01f1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m16732a(RouteShareURLOption routeShareURLOption) {
        String str;
        String str2;
        String str3;
        String str4;
        C5319a c5319a = new C5319a();
        Point pointLl2point = CoordUtil.ll2point(routeShareURLOption.mFrom.getLocation());
        Point pointLl2point2 = CoordUtil.ll2point(routeShareURLOption.mTo.getLocation());
        String str5 = "2$$$$$$";
        if (pointLl2point != null) {
            str = "1$$$$" + pointLl2point.f14604x + "," + pointLl2point.f14605y + C3734b.f7395c;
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
            str5 = "1$$$$" + pointLl2point2.f14604x + "," + pointLl2point2.f14605y + C3734b.f7395c;
        }
        String name2 = routeShareURLOption.mTo.getName();
        if (name2 == null || name2.equals("")) {
            name2 = "终点";
        }
        String str8 = str5 + name2 + "$$0$$$$";
        int iOrdinal = routeShareURLOption.mMode.ordinal();
        if (iOrdinal == 0) {
            c5319a.m16776a(SpeechInfo.SCORE, m16733b(routeShareURLOption.mFrom.getCity()) + "");
            c5319a.m16776a("ec", m16733b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=carRoute";
            str3 = "nav";
        } else if (iOrdinal == 1) {
            c5319a.m16776a(SpeechInfo.SCORE, m16733b(routeShareURLOption.mFrom.getCity()) + "");
            c5319a.m16776a("ec", m16733b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=footRoute";
            str3 = "walk";
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    str4 = "";
                } else {
                    str4 = "&i=" + routeShareURLOption.mPn + ",1,1&sharecallbackflag=busRoute";
                    c5319a.m16776a("c", routeShareURLOption.mCityCode + "");
                    str6 = "bt";
                }
                c5319a.m16776a("sn", str7);
                c5319a.m16776a(SocializeProtocolConstants.PROTOCOL_KEY_EN, str8);
                if (!TextUtils.isEmpty(routeShareURLOption.mFrom.getPoiId())) {
                    c5319a.m16776a("origin_uid", routeShareURLOption.mFrom.getPoiId());
                }
                if (!TextUtils.isEmpty(routeShareURLOption.mTo.getPoiId())) {
                    c5319a.m16776a("destination_uid", routeShareURLOption.mTo.getPoiId());
                }
                this.f14584c.m16776a("url", "https://map.baidu.com/?newmap=1&s=" + str6 + (AppMD5.encodeUrlParamsValue("&" + c5319a.m16777a() + ("&start=" + name + "&end=" + name2)) + str4));
                this.f14584c.m16776a("from", "android_map_sdk");
            }
            c5319a.m16776a(SpeechInfo.SCORE, m16733b(routeShareURLOption.mFrom.getCity()) + "");
            c5319a.m16776a("ec", m16733b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=cycleRoute";
            str3 = "cycle";
        }
        String str9 = str2;
        str6 = str3;
        str4 = str9;
        c5319a.m16776a("sn", str7);
        c5319a.m16776a(SocializeProtocolConstants.PROTOCOL_KEY_EN, str8);
        if (!TextUtils.isEmpty(routeShareURLOption.mFrom.getPoiId())) {
        }
        if (!TextUtils.isEmpty(routeShareURLOption.mTo.getPoiId())) {
        }
        this.f14584c.m16776a("url", "https://map.baidu.com/?newmap=1&s=" + str6 + (AppMD5.encodeUrlParamsValue("&" + c5319a.m16777a() + ("&start=" + name + "&end=" + name2)) + str4));
        this.f14584c.m16776a("from", "android_map_sdk");
    }

    public C5306d(RouteShareURLOption routeShareURLOption) {
        m16732a(routeShareURLOption);
    }

    /* renamed from: b */
    private int m16733b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16766o();
    }
}
