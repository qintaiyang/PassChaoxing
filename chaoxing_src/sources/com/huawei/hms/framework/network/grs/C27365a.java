package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p309e.C27370b;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import com.huawei.hms.framework.network.grs.p310f.C27373b;
import com.huawei.hms.framework.network.grs.p311g.C27380d;
import com.huawei.hms.framework.network.grs.p311g.C27383g;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27388c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27365a {

    /* renamed from: e */
    private static final String f103037e = "a";

    /* renamed from: a */
    private final GrsBaseInfo f103038a;

    /* renamed from: b */
    private C27369a f103039b;

    /* renamed from: c */
    private C27383g f103040c;

    /* renamed from: d */
    private C27371c f103041d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.framework.network.grs.a$a */
    public static class a implements InterfaceC27366b {

        /* renamed from: a */
        String f103042a;

        /* renamed from: b */
        Map<String, String> f103043b;

        /* renamed from: c */
        IQueryUrlsCallBack f103044c;

        /* renamed from: d */
        Context f103045d;

        /* renamed from: e */
        GrsBaseInfo f103046e;

        /* renamed from: f */
        C27369a f103047f;

        @Override // com.huawei.hms.framework.network.grs.InterfaceC27366b
        /* renamed from: a */
        public void mo109906a() {
            Map<String, String> map = this.f103043b;
            if (map != null && !map.isEmpty()) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.f103042a, StringUtils.anonymizeMessage(new JSONObject((Map) this.f103043b).toString()));
                this.f103044c.onCallBackSuccess(this.f103043b);
                return;
            }
            if (this.f103043b != null) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", this.f103042a);
                this.f103044c.onCallBackFail(-3);
                return;
            }
            Logger.m109878i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
            Map<String, String> mapM109974a = C27373b.m109970a(this.f103045d.getPackageName()).m109974a(this.f103045d, this.f103047f, this.f103046e, this.f103042a, true);
            if (mapM109974a == null || mapM109974a.isEmpty()) {
                Logger.m109877e(C27365a.f103037e, "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", this.f103042a);
            }
            if (mapM109974a == null) {
                mapM109974a = new ConcurrentHashMap<>();
            }
            Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.f103042a, StringUtils.anonymizeMessage(new JSONObject((Map) mapM109974a).toString()));
            this.f103044c.onCallBackSuccess(mapM109974a);
        }

        @Override // com.huawei.hms.framework.network.grs.InterfaceC27366b
        /* renamed from: a */
        public void mo109907a(C27380d c27380d) {
            String strM110026j = c27380d.m110026j();
            Map<String, String> mapM109899a = C27365a.m109899a(strM110026j, this.f103042a);
            if (!mapM109899a.isEmpty()) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", this.f103042a, StringUtils.anonymizeMessage(new JSONObject((Map) mapM109899a).toString()));
                this.f103044c.onCallBackSuccess(mapM109899a);
                return;
            }
            Map<String, String> map = this.f103043b;
            if (map != null && !map.isEmpty()) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Return [%s][%s] Url: %s", this.f103042a, StringUtils.anonymizeMessage(new JSONObject((Map) this.f103043b).toString()));
                this.f103044c.onCallBackSuccess(this.f103043b);
                return;
            }
            if (this.f103043b != null) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", this.f103042a);
                this.f103044c.onCallBackFail(-5);
                return;
            }
            if (!TextUtils.isEmpty(strM110026j)) {
                Logger.m109877e(C27365a.f103037e, "The serviceName[%s] is not configured on the GRS server.", this.f103042a);
            }
            Logger.m109878i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
            Map<String, String> mapM109974a = C27373b.m109970a(this.f103045d.getPackageName()).m109974a(this.f103045d, this.f103047f, this.f103046e, this.f103042a, true);
            if (mapM109974a == null || mapM109974a.isEmpty()) {
                Logger.m109877e(C27365a.f103037e, "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", this.f103042a);
            }
            if (mapM109974a == null) {
                mapM109974a = new ConcurrentHashMap<>();
            }
            Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.f103042a, StringUtils.anonymizeMessage(new JSONObject((Map) mapM109974a).toString()));
            this.f103044c.onCallBackSuccess(mapM109974a);
        }

        public a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, C27369a c27369a) {
            this.f103042a = str;
            this.f103043b = map;
            this.f103044c = iQueryUrlsCallBack;
            this.f103045d = context;
            this.f103046e = grsBaseInfo;
            this.f103047f = c27369a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.framework.network.grs.a$b */
    public static class b implements InterfaceC27366b {

        /* renamed from: a */
        String f103048a;

        /* renamed from: b */
        String f103049b;

        /* renamed from: c */
        IQueryUrlCallBack f103050c;

        /* renamed from: d */
        String f103051d;

        /* renamed from: e */
        Context f103052e;

        /* renamed from: f */
        GrsBaseInfo f103053f;

        /* renamed from: g */
        C27369a f103054g;

        @Override // com.huawei.hms.framework.network.grs.InterfaceC27366b
        /* renamed from: a */
        public void mo109906a() {
            if (!TextUtils.isEmpty(this.f103051d)) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.f103048a, this.f103049b, StringUtils.anonymizeMessage(this.f103051d));
                this.f103050c.onCallBackSuccess(this.f103051d);
                return;
            }
            if (!TextUtils.isEmpty(this.f103051d)) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", this.f103048a, this.f103049b);
                this.f103050c.onCallBackFail(-3);
                return;
            }
            Logger.m109878i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
            String strM109973a = C27373b.m109970a(this.f103052e.getPackageName()).m109973a(this.f103052e, this.f103054g, this.f103053f, this.f103048a, this.f103049b, true);
            if (strM109973a == null || strM109973a.isEmpty()) {
                Logger.m109877e(C27365a.f103037e, "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", this.f103048a, this.f103049b);
            }
            Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.f103048a, this.f103049b, StringUtils.anonymizeMessage(strM109973a));
            this.f103050c.onCallBackSuccess(strM109973a);
        }

        @Override // com.huawei.hms.framework.network.grs.InterfaceC27366b
        /* renamed from: a */
        public void mo109907a(C27380d c27380d) {
            String strM110026j = c27380d.m110026j();
            Map<String, String> mapM109899a = C27365a.m109899a(strM110026j, this.f103048a);
            if (mapM109899a.containsKey(this.f103049b)) {
                String str = C27365a.f103037e;
                String str2 = this.f103048a;
                String str3 = this.f103049b;
                Logger.m109879i(str, "GrsClientManager.ayncGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str2, str3, StringUtils.anonymizeMessage(mapM109899a.get(str3)));
                this.f103050c.onCallBackSuccess(mapM109899a.get(this.f103049b));
                return;
            }
            if (!TextUtils.isEmpty(this.f103051d)) {
                String str4 = C27365a.f103037e;
                String str5 = this.f103048a;
                String str6 = this.f103049b;
                Logger.m109879i(str4, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str5, str6, StringUtils.anonymizeMessage(mapM109899a.get(str6)));
                this.f103050c.onCallBackSuccess(this.f103051d);
                return;
            }
            if (!TextUtils.isEmpty(this.f103051d)) {
                Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", this.f103048a, this.f103049b);
                this.f103050c.onCallBackFail(-5);
                return;
            }
            if (!TextUtils.isEmpty(strM110026j)) {
                Logger.m109877e(C27365a.f103037e, "The serviceName[%s][%s] is not configured on the GRS server.", this.f103048a, this.f103049b);
            }
            Logger.m109878i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
            String strM109973a = C27373b.m109970a(this.f103052e.getPackageName()).m109973a(this.f103052e, this.f103054g, this.f103053f, this.f103048a, this.f103049b, true);
            if (strM109973a == null || strM109973a.isEmpty()) {
                Logger.m109877e(C27365a.f103037e, "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", this.f103048a, this.f103049b);
            }
            Logger.m109879i(C27365a.f103037e, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.f103048a, this.f103049b, StringUtils.anonymizeMessage(strM109973a));
            this.f103050c.onCallBackSuccess(strM109973a);
        }

        public b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, C27369a c27369a) {
            this.f103048a = str;
            this.f103049b = str2;
            this.f103050c = iQueryUrlCallBack;
            this.f103051d = str3;
            this.f103052e = context;
            this.f103053f = grsBaseInfo;
            this.f103054g = c27369a;
        }
    }

    /* renamed from: a */
    public static CountryCodeBean m109895a(Context context, boolean z11) {
        return new CountryCodeBean(context, z11);
    }

    public C27365a(GrsBaseInfo grsBaseInfo, C27369a c27369a, C27383g c27383g, C27371c c27371c) {
        this.f103038a = grsBaseInfo;
        this.f103039b = c27369a;
        this.f103040c = c27383g;
        this.f103041d = c27371c;
    }

    /* renamed from: a */
    public String m109901a(Context context, String str, int i11) {
        C27380d c27380dM110039a = this.f103040c.m110039a(new C27388c(this.f103038a, context), str, this.f103041d, i11);
        return c27380dM110039a == null ? "" : c27380dM110039a.m110029m() ? this.f103039b.m109936a().m109946a(this.f103038a.getGrsParasKey(true, true, context), "") : c27380dM110039a.m110026j();
    }

    /* renamed from: a */
    public String m109902a(String str, String str2, Context context, int i11) {
        C27370b c27370b = new C27370b();
        String strM109973a = m109898a(str, c27370b, context).get(str2);
        if (c27370b.m109944a() && !TextUtils.isEmpty(strM109973a)) {
            Logger.m109879i(f103037e, "GrsClientManager.synGetGrsUrl: Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(strM109973a));
            return strM109973a;
        }
        String strM109901a = m109901a(context, str, i11);
        String str3 = m109899a(strM109901a, str).get(str2);
        if (!TextUtils.isEmpty(str3)) {
            Logger.m109879i(f103037e, "GrsClientManager.synGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str3));
            return str3;
        }
        if (TextUtils.isEmpty(strM109973a)) {
            if (!TextUtils.isEmpty(strM109901a)) {
                Logger.m109877e(f103037e, "The serviceName[%s][%s] is not configured on the GRS server.", str, str2);
            }
            String str4 = f103037e;
            Logger.m109878i(str4, "GrsClientManager.synGetGrsUrl: Get URL from Local JSON File.");
            strM109973a = C27373b.m109970a(context.getPackageName()).m109973a(context, this.f103039b, this.f103038a, str, str2, true);
            if (strM109973a == null || strM109973a.isEmpty()) {
                Logger.m109877e(str4, "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", str, str2);
            }
        }
        Logger.m109879i(f103037e, "GrsClientManager.synGetGrsUrl: Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(strM109973a));
        return strM109973a;
    }

    /* renamed from: a */
    public static Map<String, Map<String, String>> m109897a(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.m109880v(f103037e, "isSpExpire jsonValue is null.");
            return concurrentHashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
                if (!TextUtils.isEmpty(str2)) {
                    concurrentHashMap.put(str2, m109900a(jSONObject2));
                }
            }
            return concurrentHashMap;
        } catch (JSONException e11) {
            Logger.m109884w(f103037e, "getServicesUrlsMap occur a JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return concurrentHashMap;
        }
    }

    /* renamed from: a */
    public Map<String, String> m109903a(String str, Context context, int i11) {
        String str2;
        C27370b c27370b = new C27370b();
        Map<String, String> mapM109898a = m109898a(str, c27370b, context);
        if (c27370b.m109944a() && !mapM109898a.isEmpty()) {
            Logger.m109879i(f103037e, "Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject((Map) mapM109898a).toString()));
            return mapM109898a;
        }
        String strM109901a = m109901a(context, str, i11);
        Map<String, String> mapM109899a = m109899a(strM109901a, str);
        if (!mapM109899a.isEmpty()) {
            Logger.m109879i(f103037e, "GrsClientManager.synGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject((Map) mapM109899a).toString()));
            return mapM109899a;
        }
        if (mapM109898a.isEmpty()) {
            if (!TextUtils.isEmpty(strM109901a)) {
                Logger.m109877e(f103037e, "The serviceName[%s] is not configured on the GRS server.", str);
            }
            String str3 = f103037e;
            Logger.m109878i(str3, "GrsClientManager.synGetGrsUrls: Get URL from Local JSON File.");
            str2 = str;
            mapM109898a = C27373b.m109970a(context.getPackageName()).m109974a(context, this.f103039b, this.f103038a, str2, true);
            if (mapM109898a == null || mapM109898a.isEmpty()) {
                Logger.m109877e(str3, "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", str2);
            }
        } else {
            str2 = str;
        }
        Logger.m109879i(f103037e, "GrsClientManager.synGetGrsUrls: Return [%s] Urls: %s", str2, StringUtils.anonymizeMessage(mapM109898a != null ? new JSONObject((Map) mapM109898a).toString() : ""));
        return mapM109898a;
    }

    /* renamed from: a */
    private Map<String, String> m109898a(String str, C27370b c27370b, Context context) {
        Map<String, String> mapM109937a = this.f103039b.m109937a(this.f103038a, str, c27370b, context);
        if (mapM109937a != null && !mapM109937a.isEmpty()) {
            Logger.m109878i(f103037e, "GrsClientManager.getUrlsLocal: Get URL from GRS Server Cache");
            return mapM109937a;
        }
        Map<String, String> mapM109974a = C27373b.m109970a(context.getPackageName()).m109974a(context, this.f103039b, this.f103038a, str, false);
        Logger.m109878i(f103037e, "GrsClientManager.getUrlsLocal: Get URL from Local JSON File");
        return mapM109974a != null ? mapM109974a : new HashMap();
    }

    /* renamed from: a */
    public static Map<String, String> m109899a(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.m109882w(f103037e, "isSpExpire jsonValue from server is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has(str2) ? jSONObject.getJSONObject(str2) : null;
            if (jSONObject2 == null) {
                Logger.m109884w(f103037e, "getServiceNameUrls: paser null from server json data by {%s}.", str2);
                return map;
            }
            Iterator itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String str3 = (String) itKeys.next();
                map.put(str3, jSONObject2.get(str3).toString());
            }
            return map;
        } catch (JSONException e11) {
            Logger.m109884w(f103037e, "Method{getServiceNameUrls} query url from SP occur an JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return map;
        }
    }

    /* renamed from: a */
    public static Map<String, String> m109900a(JSONObject jSONObject) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        try {
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                String string = jSONObject.get(str).toString();
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(string)) {
                    concurrentHashMap.put(str, string);
                }
            }
            return concurrentHashMap;
        } catch (JSONException e11) {
            Logger.m109884w(f103037e, "getServiceUrls occur a JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return concurrentHashMap;
        }
    }

    /* renamed from: a */
    public void m109904a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, int i11) {
        C27370b c27370b = new C27370b();
        Map<String, String> mapM109898a = m109898a(str, c27370b, context);
        if (!c27370b.m109944a()) {
            this.f103040c.m110041a(new C27388c(this.f103038a, context), new a(str, mapM109898a, iQueryUrlsCallBack, context, this.f103038a, this.f103039b), str, this.f103041d, i11);
            return;
        }
        if (mapM109898a.isEmpty()) {
            Logger.m109879i(f103037e, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", str);
            iQueryUrlsCallBack.onCallBackFail(-5);
        } else {
            String str2 = f103037e;
            Logger.m109879i(str2, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject((Map) mapM109898a).toString()));
            Logger.m109879i(str2, "ayncGetGrsUrls: %s", StringUtils.anonymizeMessage(new JSONObject((Map) mapM109898a).toString()));
            iQueryUrlsCallBack.onCallBackSuccess(mapM109898a);
        }
    }

    /* renamed from: a */
    public void m109905a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, Context context, int i11) {
        C27370b c27370b = new C27370b();
        String str3 = m109898a(str, c27370b, context).get(str2);
        if (!c27370b.m109944a()) {
            this.f103040c.m110041a(new C27388c(this.f103038a, context), new b(str, str2, iQueryUrlCallBack, str3, context, this.f103038a, this.f103039b), str, this.f103041d, i11);
        } else if (TextUtils.isEmpty(str3)) {
            Logger.m109879i(f103037e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", str, str2);
            iQueryUrlCallBack.onCallBackFail(-5);
        } else {
            Logger.m109879i(f103037e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str3));
            iQueryUrlCallBack.onCallBackSuccess(str3);
        }
    }
}
