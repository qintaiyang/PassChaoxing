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
import com.baidu.platform.domain.C4792d;
import com.baidu.platform.domain.InterfaceC4791c;
import com.baidu.platform.util.C4793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.base.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4613c {

    /* renamed from: a */
    private boolean f12855a = true;

    /* renamed from: b */
    private boolean f12856b = true;

    /* renamed from: c */
    protected C4793a f12857c = new C4793a();

    /* renamed from: a */
    public abstract String mo12746a(InterfaceC4791c interfaceC4791c);

    /* renamed from: a */
    public void m12747a(boolean z9) {
        this.f12856b = z9;
    }

    /* renamed from: b */
    public void m12749b(boolean z9) {
        this.f12855a = z9;
    }

    /* renamed from: a */
    private String m12742a(SearchType searchType, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return SearchType.REVERSE_GEO_CODER == searchType ? m12743a(str) : str;
    }

    /* renamed from: b */
    public String m12748b(SearchType searchType) {
        String strMo12746a = mo12746a(C4792d.m13494a());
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
        if (this.f12855a) {
            this.f12857c.m13495a("token", authToken);
        }
        String strM13496a = this.f12857c.m13496a();
        if (m12744a(searchType)) {
            strM13496a = m12742a(searchType, strM13496a);
        }
        String str = strM13496a + HttpClient.getPhoneInfo();
        if (this.f12856b) {
            str = str + "&sign=" + AppMD5.getSignMD5String(str);
        }
        return strMo12746a + "?" + str;
    }

    /* renamed from: a */
    private String m12743a(String str) {
        String strSubstring = str.substring(str.indexOf("location=") + 9, str.indexOf("&", str.indexOf("location=")));
        if (TextUtils.isEmpty(strSubstring)) {
            return str;
        }
        byte[] urlNeedInfo = {0};
        try {
            urlNeedInfo = AlgorithmUtil.setUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), strSubstring.getBytes());
        } catch (Exception e10) {
            Log.e("BaseSearch", "get location failed", e10);
        }
        return str.replace(strSubstring, Base64.encodeToString(urlNeedInfo, 0).trim());
    }

    /* renamed from: a */
    public final String m12745a(PlanNode planNode) {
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
            return str2 + "\"xy\":\"" + pointLl2point.f12877x + "," + pointLl2point.f12878y + "\"}";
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
    private boolean m12744a(SearchType searchType) {
        return SearchType.REVERSE_GEO_CODER == searchType;
    }
}
