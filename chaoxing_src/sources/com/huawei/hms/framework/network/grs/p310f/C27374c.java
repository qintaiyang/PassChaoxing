package com.huawei.hms.framework.network.grs.p310f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.local.model.C27397a;
import com.huawei.hms.framework.network.grs.local.model.C27398b;
import com.huawei.hms.framework.network.grs.local.model.C27399c;
import com.huawei.hms.framework.network.grs.local.model.C27400d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27374c extends AbstractC27372a {
    /* renamed from: a */
    public List<C27398b> m109977a(JSONArray jSONArray, JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? new ArrayList() : m109976a(jSONObject);
    }

    /* renamed from: a */
    private List<C27398b> m109976a(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            ArrayList arrayList = new ArrayList(16);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                C27398b c27398b = new C27398b();
                c27398b.m110088b(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                c27398b.m110089c(jSONObject2.getString("name"));
                c27398b.m110085a(jSONObject2.getString("description"));
                if (jSONObject2.has("countriesOrAreas")) {
                    jSONArray = jSONObject2.getJSONArray("countriesOrAreas");
                } else if (jSONObject2.has("countries")) {
                    jSONArray = jSONObject2.getJSONArray("countries");
                } else {
                    Logger.m109882w("LocalManagerV1", "current country or area group has not config countries or areas.");
                    jSONArray = null;
                }
                HashSet hashSet = new HashSet(16);
                if (jSONArray != null && jSONArray.length() != 0) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        hashSet.add((String) jSONArray.get(i11));
                    }
                    c27398b.m110086a(hashSet);
                    arrayList.add(c27398b);
                }
                return new ArrayList();
            }
            return arrayList;
        } catch (JSONException e11) {
            Logger.m109884w("LocalManagerV1", "parse countryGroups failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return new ArrayList();
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p310f.AbstractC27372a
    /* renamed from: b */
    public int mo109962b(String str) {
        this.f103081a = new C27397a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("application");
            String string = jSONObject.getString("name");
            long j11 = jSONObject.getLong("cacheControl");
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            this.f103081a.m110083b(string);
            this.f103081a.m110081a(j11);
            if (jSONArray != null) {
                if (jSONArray.length() != 0) {
                    return 0;
                }
            }
            return -1;
        } catch (JSONException e11) {
            Logger.m109884w("LocalManagerV1", "parse appbean failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return -1;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p310f.AbstractC27372a
    /* renamed from: c */
    public int mo109965c(String str) {
        JSONObject jSONObject;
        this.f103082b = new ArrayList(16);
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("countryOrAreaGroups")) {
                jSONObject = jSONObject2.getJSONObject("countryOrAreaGroups");
            } else if (jSONObject2.has("countryGroups")) {
                jSONObject = jSONObject2.getJSONObject("countryGroups");
            } else {
                Logger.m109875e("LocalManagerV1", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                jSONObject = null;
            }
            if (jSONObject == null) {
                return -1;
            }
            if (jSONObject.length() != 0) {
                this.f103082b.addAll(m109976a(jSONObject));
            }
            return 0;
        } catch (JSONException e11) {
            Logger.m109884w("LocalManagerV1", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6 A[Catch: JSONException -> 0x00de, TryCatch #1 {JSONException -> 0x00de, blocks: (B:25:0x0099, B:26:0x00b0, B:28:0x00b6, B:30:0x00ca, B:32:0x00d0, B:36:0x00e3, B:23:0x0090, B:37:0x00f7, B:39:0x0104, B:43:0x0113, B:45:0x011e, B:47:0x0125, B:48:0x012c, B:40:0x0109, B:42:0x010f, B:44:0x0118), top: B:56:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125 A[Catch: JSONException -> 0x00de, TryCatch #1 {JSONException -> 0x00de, blocks: (B:25:0x0099, B:26:0x00b0, B:28:0x00b6, B:30:0x00ca, B:32:0x00d0, B:36:0x00e3, B:23:0x0090, B:37:0x00f7, B:39:0x0104, B:43:0x0113, B:45:0x011e, B:47:0x0125, B:48:0x012c, B:40:0x0109, B:42:0x010f, B:44:0x0118), top: B:56:0x0099 }] */
    @Override // com.huawei.hms.framework.network.grs.p310f.AbstractC27372a
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo109969f(String str) {
        char c11;
        JSONObject jSONObject;
        String str2;
        String string;
        Iterator itKeys;
        String str3 = "countryGroup";
        String str4 = "countryOrAreaGroup";
        try {
            JSONObject jSONObject2 = new JSONObject(str).getJSONObject("services");
            Iterator itKeys2 = jSONObject2.keys();
            while (itKeys2.hasNext()) {
                String str5 = (String) itKeys2.next();
                C27399c c27399c = new C27399c();
                c27399c.m110095b(str5);
                if (!this.f103085e.contains(str5)) {
                    this.f103085e.add(str5);
                    if (this.f103084d) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(str5);
                        c27399c.m110096c(jSONObject3.getString("routeBy"));
                        JSONArray jSONArray = jSONObject3.getJSONArray("servings");
                        int i11 = 0;
                        while (i11 < jSONArray.length()) {
                            JSONObject jSONObject4 = (JSONObject) jSONArray.get(i11);
                            C27400d c27400d = new C27400d();
                            try {
                                if (jSONObject4.has(str4)) {
                                    string = jSONObject4.getString(str4);
                                } else if (jSONObject4.has(str3)) {
                                    string = jSONObject4.getString(str3);
                                } else {
                                    c11 = 0;
                                    Logger.m109880v("LocalManagerV1", "maybe this service routeBy is unconditional.");
                                    str2 = "no-country";
                                    c27400d.m110098a(str2);
                                    JSONObject jSONObject5 = jSONObject4.getJSONObject("addresses");
                                    String str6 = str3;
                                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
                                    itKeys = jSONObject5.keys();
                                    while (itKeys.hasNext()) {
                                        Iterator it = itKeys;
                                        String str7 = (String) itKeys.next();
                                        String string2 = jSONObject5.getString(str7);
                                        if (TextUtils.isEmpty(str7) || TextUtils.isEmpty(string2)) {
                                            itKeys = it;
                                        } else {
                                            concurrentHashMap.put(str7, jSONObject5.getString(str7));
                                            itKeys = it;
                                            str4 = str4;
                                        }
                                    }
                                    c27400d.m110099a(concurrentHashMap);
                                    c27399c.m110092a(c27400d.m110100b(), c27400d);
                                    i11++;
                                    str3 = str6;
                                    str4 = str4;
                                }
                                c27400d.m110098a(str2);
                                JSONObject jSONObject52 = jSONObject4.getJSONObject("addresses");
                                String str62 = str3;
                                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(16);
                                itKeys = jSONObject52.keys();
                                while (itKeys.hasNext()) {
                                }
                                c27400d.m110099a(concurrentHashMap2);
                                c27399c.m110092a(c27400d.m110100b(), c27400d);
                                i11++;
                                str3 = str62;
                                str4 = str4;
                            } catch (JSONException e11) {
                                e = e11;
                                Object[] objArr = new Object[1];
                                objArr[c11] = StringUtils.anonymizeMessage(e.getMessage());
                                Logger.m109884w("LocalManagerV1", "parse 1.0 services failed maybe because of json style.please check! %s", objArr);
                                return -1;
                            }
                            str2 = string;
                            c11 = 0;
                        }
                        String str8 = str3;
                        String str9 = str4;
                        List<C27398b> listM109977a = null;
                        if (jSONObject3.has("countryOrAreaGroups")) {
                            jSONObject = jSONObject3.getJSONObject("countryOrAreaGroups");
                        } else if (jSONObject3.has("countryGroups")) {
                            jSONObject = jSONObject3.getJSONObject("countryGroups");
                        } else {
                            Logger.m109880v("LocalManagerV1", "service use default countryOrAreaGroup");
                            c27399c.m110093a(listM109977a);
                            if (this.f103081a == null) {
                                this.f103081a = new C27397a();
                            }
                            this.f103081a.m110082a(str5, c27399c);
                            str3 = str8;
                            str4 = str9;
                        }
                        listM109977a = m109977a((JSONArray) null, jSONObject);
                        c27399c.m110093a(listM109977a);
                        if (this.f103081a == null) {
                        }
                        this.f103081a.m110082a(str5, c27399c);
                        str3 = str8;
                        str4 = str9;
                    } else {
                        continue;
                    }
                }
            }
            return 0;
        } catch (JSONException e12) {
            e = e12;
            c11 = 0;
        }
    }

    public C27374c(Context context, boolean z11) {
        this.f103084d = z11;
        if (m109955a("grs_sdk_global_route_config.json", context) == 0) {
            this.f103083c = true;
        }
    }
}
