package com.huawei.hms.framework.network.grs.p311g.p313j;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p310f.C27373b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.j.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27388c {

    /* renamed from: a */
    private final GrsBaseInfo f103152a;

    /* renamed from: b */
    private final Context f103153b;

    /* renamed from: c */
    private final Set<String> f103154c = new HashSet();

    /* renamed from: a */
    public Context m110050a() {
        return this.f103153b;
    }

    /* renamed from: e */
    private String m110048e() {
        Set<String> setM109975b = C27373b.m109970a(this.f103153b.getPackageName()).m109975b();
        if (setM109975b.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = setM109975b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.m109874d("GrsRequestInfo", "post service list is:%s", jSONObject.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: f */
    private String m110049f() {
        Logger.m109880v("GrsRequestInfo", "getGeoipService enter");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f103154c.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.m109881v("GrsRequestInfo", "post query service list is:%s", jSONObject.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public void m110051a(String str) {
        this.f103154c.add(str);
    }

    /* renamed from: b */
    public GrsBaseInfo m110052b() {
        return this.f103152a;
    }

    /* renamed from: c */
    public String m110053c() {
        return this.f103154c.size() == 0 ? m110048e() : m110049f();
    }

    /* renamed from: d */
    public Set<String> m110054d() {
        return this.f103154c;
    }

    public C27388c(GrsBaseInfo grsBaseInfo, Context context) {
        this.f103152a = grsBaseInfo;
        this.f103153b = context;
    }
}
