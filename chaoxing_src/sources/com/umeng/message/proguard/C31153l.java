package com.umeng.message.proguard;

import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31153l {

    /* renamed from: a */
    public long f120041a;

    /* renamed from: b */
    public int f120042b;

    /* renamed from: c */
    public long f120043c;

    /* renamed from: d */
    public long f120044d;

    /* renamed from: e */
    public long f120045e;

    /* renamed from: f */
    public boolean f120046f;

    /* renamed from: g */
    public boolean f120047g;

    /* renamed from: h */
    public String[] f120048h;

    /* renamed from: i */
    public volatile boolean f120049i;

    /* renamed from: a */
    public final synchronized void m126767a(JSONObject jSONObject) {
        try {
            this.f120041a = jSONObject.optLong("duration") * 1000;
            this.f120042b = jSONObject.optInt("count");
            this.f120043c = jSONObject.optLong("delay") * 1000;
            this.f120044d = jSONObject.optLong(RemoteMessageConst.TTL) * 60000;
            this.f120045e = jSONObject.optLong("valid") * 60000;
            this.f120046f = jSONObject.optInt("close", 0) == 1;
            this.f120047g = jSONObject.optInt("swipe", 1) == 1;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("activity");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.f120048h = new String[jSONArrayOptJSONArray.length()];
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    this.f120048h[i11] = jSONArrayOptJSONArray.optString(i11);
                }
            }
            this.f120049i = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
