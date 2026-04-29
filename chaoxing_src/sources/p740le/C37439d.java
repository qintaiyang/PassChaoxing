package p740le;

import ae.C0133a;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import me.C37737b;
import ml.C37777n;
import ml.C37778o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: le.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37439d {
    /* renamed from: a */
    public static List<AppInfo> m153780a(String jsonStr) {
        AppInfo appInfoM153781b;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(jsonStr);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null && (appInfoM153781b = m153781b(jSONObjectOptJSONObject)) != null) {
                    arrayList.add(appInfoM153781b);
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: b */
    public static AppInfo m153781b(JSONObject jsonApp) {
        AppInfo appInfo = new AppInfo();
        m153782c(jsonApp, appInfo);
        return appInfo;
    }

    /* renamed from: c */
    public static AppInfo m153782c(JSONObject jsonApp, AppInfo appInfo) {
        appInfo.setCataId(jsonApp.optInt("cataid", -1) + "");
        appInfo.setAid(jsonApp.optString("aid"));
        appInfo.setAppId(jsonApp.optString("appid"));
        appInfo.setName(jsonApp.optString("appname"));
        appInfo.setUrl(jsonApp.optString("appurl"));
        appInfo.setAvailable(jsonApp.optInt("available"));
        appInfo.setLogoUrl(jsonApp.optString("logopath"));
        appInfo.setNeedLogin(jsonApp.optInt("needLogin"));
        appInfo.setLoginId(jsonApp.optInt("loginId"));
        appInfo.setAccountKey(jsonApp.optString(C37778o.f139430l));
        appInfo.setUsable(jsonApp.optString("usable"));
        appInfo.setFocus(jsonApp.optInt(C37737b.f139182p));
        appInfo.setResourceType(jsonApp.optInt("isWebapp") == 0 ? 0 : 10);
        appInfo.setUseClientTool(jsonApp.optInt("useClientTool"));
        appInfo.setDescription(jsonApp.optString("description"));
        appInfo.setOtherConfig(jsonApp.optString("otherConfig"));
        if (C33960f.m137137m(jsonApp.optString("wfwUnitConfig"))) {
            appInfo.setWfwUnitConfig((WfwUnitConfig) C0133a.m637b(jsonApp.optString("wfwUnitConfig"), WfwUnitConfig.class));
        }
        String strOptString = jsonApp.optString("otherConfig");
        if (!C26117w.m106867s(strOptString)) {
            try {
                JSONObject jSONObject = new JSONObject(strOptString);
                appInfo.setMsg(jSONObject.optString("appmsg"));
                appInfo.setAuthor(jSONObject.optString("author"));
                appInfo.setUnit(jSONObject.optString("unit"));
                if (C26117w.m106852d(appInfo.getCataId(), "100000001")) {
                    appInfo.setLevel(Integer.parseInt(String.valueOf(jSONObject.opt("level"))));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        appInfo.setUsable(jsonApp.optString("usable"));
        appInfo.setOrder(jsonApp.optInt(C21091c.f77346c));
        appInfo.setSubCount(jsonApp.optLong(C37777n.f139415n));
        appInfo.setJsonStr(jsonApp.toString());
        return appInfo;
    }
}
