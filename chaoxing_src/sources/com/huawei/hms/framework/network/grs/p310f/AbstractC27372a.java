package com.huawei.hms.framework.network.grs.p310f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C27397a;
import com.huawei.hms.framework.network.grs.local.model.C27398b;
import com.huawei.hms.framework.network.grs.local.model.C27399c;
import com.huawei.hms.framework.network.grs.local.model.C27400d;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p314h.C27392c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27372a {

    /* renamed from: a */
    protected C27397a f103081a;

    /* renamed from: b */
    protected List<C27398b> f103082b;

    /* renamed from: c */
    protected boolean f103083c = false;

    /* renamed from: d */
    protected boolean f103084d = false;

    /* renamed from: e */
    protected Set<String> f103085e = new HashSet(16);

    /* renamed from: b */
    private int m109952b(String str, Context context) {
        if (m109953g(C27392c.m110069a(str, context)) != 0) {
            return -1;
        }
        Logger.m109879i("AbstractLocalManager", "load APP_CONFIG_FILE success{%s}.", str);
        return 0;
    }

    /* renamed from: a */
    public int m109955a(String str, Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(GrsApp.getInstance().getBrand("/"));
        sb2.append(str);
        return m109952b(sb2.toString(), context) != 0 ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo109962b(String str);

    /* renamed from: c */
    public abstract int mo109965c(String str);

    /* renamed from: c */
    public boolean m109966c() {
        return this.f103083c;
    }

    /* renamed from: e */
    public int m109968e(String str) {
        try {
            m109964b(new JSONObject(str).getJSONArray("services"));
            return 0;
        } catch (JSONException e11) {
            Logger.m109884w("AbstractLocalManager", "parse 2.0 services failed maybe because of json style.please check! %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return -1;
        }
    }

    /* renamed from: f */
    public abstract int mo109969f(String str);

    /* renamed from: a */
    public C27397a m109956a() {
        return this.f103081a;
    }

    /* renamed from: b */
    public Set<String> m109963b() {
        return this.f103085e;
    }

    /* renamed from: d */
    public int m109967d(String str) {
        JSONArray jSONArray;
        this.f103082b = new ArrayList(16);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("countryOrAreaGroups")) {
                jSONArray = jSONObject.getJSONArray("countryOrAreaGroups");
            } else if (jSONObject.has("countryGroups")) {
                jSONArray = jSONObject.getJSONArray("countryGroups");
            } else {
                Logger.m109875e("AbstractLocalManager", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                jSONArray = null;
            }
            if (jSONArray == null) {
                return -1;
            }
            this.f103082b.addAll(m109959a(jSONArray));
            return 0;
        } catch (JSONException e11) {
            Logger.m109884w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return -1;
        }
    }

    /* renamed from: g */
    private int m109953g(String str) {
        int iMo109965c;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (this.f103084d && (iMo109965c = mo109965c(str)) != 0) {
            return iMo109965c;
        }
        int iMo109962b = mo109962b(str);
        if (iMo109962b != 0) {
            return iMo109962b;
        }
        return mo109969f(str);
    }

    /* renamed from: h */
    private int m109954h(String str) {
        List<C27398b> list;
        int iM109967d;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (this.f103084d && (((list = this.f103082b) == null || list.isEmpty()) && (iM109967d = m109967d(str)) != 0)) {
            return iM109967d;
        }
        return m109968e(str);
    }

    /* renamed from: a */
    public String m109957a(Context context, C27369a c27369a, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z11) {
        Map<String, String> mapM109960a = m109960a(context, c27369a, grsBaseInfo, str, z11);
        if (mapM109960a != null) {
            return mapM109960a.get(str2);
        }
        Logger.m109884w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", str);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065 A[PHI: r10
  0x0065: PHI (r10v6 java.lang.String) = (r10v0 java.lang.String), (r10v1 java.lang.String) binds: [B:17:0x0063, B:20:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1 A[PHI: r5
  0x00d1: PHI (r5v10 java.lang.String) = (r5v8 java.lang.String), (r5v9 java.lang.String) binds: [B:33:0x00cf, B:36:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f2  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m109964b(JSONArray jSONArray) throws JSONException {
        List<C27398b> listM109959a;
        String string;
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            C27399c c27399c = new C27399c();
            String string2 = jSONObject.getString("name");
            c27399c.m110095b(string2);
            if (!this.f103085e.contains(string2)) {
                this.f103085e.add(string2);
                if (this.f103084d) {
                    c27399c.m110096c(jSONObject.getString("routeBy"));
                    JSONArray jSONArray2 = jSONObject.getJSONArray("servings");
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray2.get(i12);
                        C27400d c27400d = new C27400d();
                        String str = "countryOrAreaGroup";
                        if (jSONObject2.has("countryOrAreaGroup")) {
                            string = jSONObject2.getString(str);
                        } else {
                            str = "countryGroup";
                            if (!jSONObject2.has("countryGroup")) {
                                Logger.m109881v("AbstractLocalManager", "maybe this service{%s} routeBy is unconditional.", string2);
                                string = "no-country";
                            }
                        }
                        c27400d.m110098a(string);
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("addresses");
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
                        Iterator itKeys = jSONObject3.keys();
                        while (itKeys.hasNext()) {
                            String str2 = (String) itKeys.next();
                            String string3 = jSONObject3.getString(str2);
                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(string3)) {
                                concurrentHashMap.put(str2, jSONObject3.getString(str2));
                            }
                        }
                        c27400d.m110099a(concurrentHashMap);
                        c27399c.m110092a(c27400d.m110100b(), c27400d);
                    }
                    String str3 = "countryOrAreaGroups";
                    if (jSONObject.has("countryOrAreaGroups")) {
                        listM109959a = m109959a(jSONObject.getJSONArray(str3));
                        c27399c.m110093a(listM109959a);
                        if (this.f103081a == null) {
                            this.f103081a = new C27397a();
                        }
                        this.f103081a.m110082a(string2, c27399c);
                    } else {
                        str3 = "countryGroups";
                        if (!jSONObject.has("countryGroups")) {
                            Logger.m109878i("AbstractLocalManager", "service use default countryOrAreaGroup");
                            listM109959a = null;
                        }
                        c27399c.m110093a(listM109959a);
                        if (this.f103081a == null) {
                        }
                        this.f103081a.m110082a(string2, c27399c);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public String m109958a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if ("no_route_country".equals(str)) {
            return "no-country";
        }
        List<C27398b> list = this.f103082b;
        if (list != null && !list.isEmpty()) {
            for (C27398b c27398b : this.f103082b) {
                if (c27398b.m110084a().contains(str)) {
                    return c27398b.m110087b();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<C27398b> m109959a(JSONArray jSONArray) {
        JSONArray jSONArray2;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList(16);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                C27398b c27398b = new C27398b();
                c27398b.m110088b(jSONObject.getString("id"));
                c27398b.m110089c(jSONObject.getString("name"));
                c27398b.m110085a(jSONObject.getString("description"));
                if (jSONObject.has("countriesOrAreas")) {
                    jSONArray2 = jSONObject.getJSONArray("countriesOrAreas");
                } else if (jSONObject.has("countries")) {
                    jSONArray2 = jSONObject.getJSONArray("countries");
                } else {
                    Logger.m109882w("AbstractLocalManager", "current country or area group has not config countries or areas.");
                    jSONArray2 = null;
                }
                HashSet hashSet = new HashSet(16);
                if (jSONArray2 != null && jSONArray2.length() != 0) {
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        hashSet.add((String) jSONArray2.get(i12));
                    }
                    c27398b.m110086a(hashSet);
                    arrayList.add(c27398b);
                }
                return new ArrayList();
            }
            return arrayList;
        } catch (JSONException e11) {
            Logger.m109884w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return new ArrayList();
        }
    }

    /* renamed from: a */
    public Map<String, String> m109960a(Context context, C27369a c27369a, GrsBaseInfo grsBaseInfo, String str, boolean z11) {
        C27397a c27397a = this.f103081a;
        if (c27397a == null) {
            Logger.m109882w("AbstractLocalManager", "application data is null.");
            return null;
        }
        C27399c c27399cM110079a = c27397a.m110079a(str);
        if (c27399cM110079a == null) {
            Logger.m109884w("AbstractLocalManager", "service not found in local config{%s}", str);
            return null;
        }
        String strM109979b = C27376e.m109979b(context, c27369a, c27399cM110079a.m110094b(), grsBaseInfo, z11);
        if (strM109979b == null) {
            Logger.m109884w("AbstractLocalManager", "country not found by routeby in local config{%s}", c27399cM110079a.m110094b());
            return null;
        }
        List<C27398b> listM110091a = c27399cM110079a.m110091a();
        C27400d c27400dM110090a = c27399cM110079a.m110090a((listM110091a == null || listM110091a.size() == 0) ? m109958a(strM109979b) : m109951a(listM110091a, grsBaseInfo, strM109979b).get(strM109979b));
        if (c27400dM110090a == null) {
            return null;
        }
        return c27400dM110090a.m110097a();
    }

    /* renamed from: a */
    private Map<String, String> m109951a(List<C27398b> list, GrsBaseInfo grsBaseInfo, String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        concurrentHashMap.put("no_route_country", "no-country");
        for (C27398b c27398b : list) {
            if (c27398b.m110084a().contains(grsBaseInfo.getIssueCountry())) {
                concurrentHashMap.put(grsBaseInfo.getIssueCountry(), c27398b.m110087b());
            }
            if (c27398b.m110084a().contains(grsBaseInfo.getRegCountry())) {
                concurrentHashMap.put(grsBaseInfo.getRegCountry(), c27398b.m110087b());
            }
            if (c27398b.m110084a().contains(grsBaseInfo.getSerCountry())) {
                concurrentHashMap.put(grsBaseInfo.getSerCountry(), c27398b.m110087b());
            }
            if (c27398b.m110084a().contains(str)) {
                Logger.m109880v("AbstractLocalManager", "get countryGroupID from geoIp");
                concurrentHashMap.put(str, c27398b.m110087b());
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: a */
    public void m109961a(Context context, List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str : list) {
            Logger.m109873d("AbstractLocalManager", "getBatchLoadSdkSuccessFlag file:" + str);
            if (TextUtils.isEmpty(str) || !Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", str)) {
                Logger.m109874d("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, skipped.", str);
            } else {
                if (m109954h(C27392c.m110069a(GrsApp.getInstance().getBrand("/") + str, context)) == 0) {
                    Logger.m109874d("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, sucess.", str);
                } else {
                    Logger.m109884w("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, failure.", str);
                }
            }
        }
    }
}
