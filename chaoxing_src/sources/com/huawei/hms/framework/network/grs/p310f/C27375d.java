package com.huawei.hms.framework.network.grs.p310f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.local.model.C27397a;
import com.huawei.hms.framework.network.grs.local.model.C27398b;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27375d extends AbstractC27372a {
    public C27375d(Context context, String str, boolean z11) {
        this.f103084d = z11;
        if (m109955a(TextUtils.isEmpty(str) ? "grs_app_global_route_config.json" : str, context) == 0) {
            this.f103083c = true;
        }
    }

    public C27375d(boolean z11, boolean z12) {
        this.f103084d = z12;
        this.f103083c = z11;
    }

    @Override // com.huawei.hms.framework.network.grs.p310f.AbstractC27372a
    /* renamed from: b */
    public int mo109962b(String str) {
        this.f103081a = new C27397a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONArray("applications").getJSONObject(0);
            this.f103081a.m110083b(jSONObject.getString("name"));
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            if (jSONArray != null && jSONArray.length() != 0) {
                if (jSONObject.has("customservices")) {
                    m109964b(jSONObject.getJSONArray("customservices"));
                }
                return 0;
            }
            return -1;
        } catch (JSONException e11) {
            Logger.m109884w("LocalManagerV2", "parse appbean failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return -1;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p310f.AbstractC27372a
    /* renamed from: c */
    public int mo109965c(String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        this.f103082b = new ArrayList(16);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("countryOrAreaGroups")) {
                jSONArray = jSONObject.getJSONArray("countryOrAreaGroups");
            } else if (jSONObject.has("countryGroups")) {
                jSONArray = jSONObject.getJSONArray("countryGroups");
            } else {
                Logger.m109875e("LocalManagerV2", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                jSONArray = null;
            }
            if (jSONArray == null) {
                return -1;
            }
            if (jSONArray.length() != 0) {
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    C27398b c27398b = new C27398b();
                    c27398b.m110088b(jSONObject2.getString("id"));
                    c27398b.m110089c(jSONObject2.getString("name"));
                    c27398b.m110085a(jSONObject2.getString("description"));
                    if (jSONObject2.has("countriesOrAreas")) {
                        jSONArray2 = jSONObject2.getJSONArray("countriesOrAreas");
                    } else if (jSONObject2.has("countries")) {
                        jSONArray2 = jSONObject2.getJSONArray("countries");
                    } else {
                        Logger.m109882w("LocalManagerV2", "current country or area group has not config countries or areas.");
                        jSONArray2 = null;
                    }
                    HashSet hashSet = new HashSet(16);
                    if (jSONArray2 != null && jSONArray2.length() != 0) {
                        for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                            hashSet.add((String) jSONArray2.get(i12));
                        }
                        c27398b.m110086a(hashSet);
                        this.f103082b.add(c27398b);
                    }
                    return -1;
                }
            }
            return 0;
        } catch (JSONException e11) {
            Logger.m109884w("LocalManagerV2", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e11.getMessage()));
            return -1;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p310f.AbstractC27372a
    /* renamed from: f */
    public int mo109969f(String str) {
        return m109968e(str);
    }
}
