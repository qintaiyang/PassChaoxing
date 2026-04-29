package com.baidu.platform.base;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.domain.C5318d;
import com.baidu.platform.domain.InterfaceC5317c;
import com.baidu.platform.util.C5319a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.base.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5139c {

    /* renamed from: a */
    private boolean f14582a = true;

    /* renamed from: b */
    private boolean f14583b = true;

    /* renamed from: c */
    protected C5319a f14584c = new C5319a();

    /* renamed from: a */
    public abstract String mo16027a(InterfaceC5317c interfaceC5317c);

    /* renamed from: a */
    public void m16028a(boolean z11) {
        this.f14583b = z11;
    }

    /* renamed from: b */
    public void m16030b(boolean z11) {
        this.f14582a = z11;
    }

    /* renamed from: a */
    private String m16023a(SearchType searchType, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return SearchType.REVERSE_GEO_CODER == searchType ? m16024a(str) : str;
    }

    /* renamed from: b */
    public String m16029b(SearchType searchType) {
        String strMo16027a = mo16027a(C5318d.m16775a());
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            Log.e("SearchRequest", "toUrlString get authtoken failed");
            int iPermissionCheck = PermissionCheck.permissionCheck();
            if (iPermissionCheck != 0) {
                Log.e("SearchRequest", "try permissionCheck result is: " + iPermissionCheck);
                return null;
            }
            authToken = HttpClient.getAuthToken();
        }
        if (this.f14582a) {
            this.f14584c.m16776a("token", authToken);
        }
        String strM16777a = this.f14584c.m16777a();
        if (m16025a(searchType)) {
            strM16777a = m16023a(searchType, strM16777a);
        }
        String str = strM16777a + HttpClient.getPhoneInfo();
        if (this.f14583b) {
            str = str + "&sign=" + AppMD5.getSignMD5String(str);
        }
        return strMo16027a + "?" + str;
    }

    /* renamed from: a */
    private String m16024a(String str) {
        String strSubstring = str.substring(str.indexOf("location=") + 9, str.indexOf("&", str.indexOf("location=")));
        if (TextUtils.isEmpty(strSubstring)) {
            return str;
        }
        byte[] urlNeedInfo = {0};
        try {
            urlNeedInfo = AlgorithmUtil.setUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), strSubstring.getBytes());
        } catch (Exception e11) {
            Log.e("BaseSearch", "get location failed", e11);
        }
        return str.replace(strSubstring, Base64.encodeToString(urlNeedInfo, 0).trim());
    }

    /* renamed from: a */
    public final String m16026a(PlanNode planNode) {
        if (planNode == null) {
            return null;
        }
        String str = new String("{");
        LatLng location = planNode.getLocation();
        if (location != null) {
            String str2 = str + "\"type\":1,";
            Point pointLl2point = CoordUtil.ll2point(location);
            if (!TextUtils.isEmpty(planNode.getPoiId())) {
                str2 = str2 + "\"uid\":\"" + planNode.getPoiId() + "\",";
            }
            return str2 + "\"xy\":\"" + pointLl2point.f14604x + "," + pointLl2point.f14605y + "\"}";
        }
        if (planNode.getName() == null) {
            return str;
        }
        String str3 = str + "\"type\":2,";
        if (!TextUtils.isEmpty(planNode.getPoiId())) {
            str3 = str3 + "\"uid\":\"" + planNode.getPoiId() + "\",";
        }
        return str3 + "\"keyword\":\"" + planNode.getName() + "\"}";
    }

    /* renamed from: a */
    private boolean m16025a(SearchType searchType) {
        return SearchType.REVERSE_GEO_CODER == searchType;
    }
}
