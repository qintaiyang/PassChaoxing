package com.huawei.hms.framework.network.grs.p311g.p312i;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27389d;
import com.huawei.hms.framework.network.grs.p314h.C27392c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27385a {

    /* renamed from: a */
    private static final String f103147a = "a";

    /* renamed from: b */
    private static C27389d f103148b;

    /* renamed from: c */
    private static final Object f103149c = new Object();

    /* renamed from: a */
    public static synchronized C27389d m110045a(Context context) {
        synchronized (f103149c) {
            C27389d c27389d = f103148b;
            if (c27389d != null) {
                return c27389d;
            }
            String strM110069a = C27392c.m110069a(GrsApp.getInstance().getBrand("/") + "grs_sdk_server_config.json", context);
            ArrayList arrayList = null;
            if (TextUtils.isEmpty(strM110069a)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(strM110069a).getJSONObject("grs_server");
                JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
                if (jSONArray != null && jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        arrayList.add(jSONArray.get(i11).toString());
                    }
                }
                C27389d c27389d2 = new C27389d();
                f103148b = c27389d2;
                c27389d2.m110058a(arrayList);
                f103148b.m110057a(jSONObject.getString("grs_query_endpoint_2.0"));
                f103148b.m110056a(jSONObject.getInt("grs_query_timeout"));
            } catch (JSONException e11) {
                Logger.m109884w(f103147a, "getGrsServerBean catch JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            }
            return f103148b;
        }
    }
}
