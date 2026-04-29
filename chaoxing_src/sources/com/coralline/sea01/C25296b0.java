package com.coralline.sea01;

import com.bangcle.everisk.core.OfflineCallBack;
import com.bangcle.everisk.core.OfflineType;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25296b0 {

    /* renamed from: e */
    public static C25296b0 f96308e = new C25296b0();

    /* renamed from: a */
    public JSONObject f96309a;

    /* renamed from: b */
    public double f96310b;

    /* renamed from: c */
    public ArrayList f96311c = new ArrayList();

    /* renamed from: d */
    public OfflineCallBack f96312d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.b0$a */
    public class a implements OfflineCallBack {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
        @Override // com.bangcle.everisk.core.OfflineCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onResult(OfflineType offlineType, Object obj) throws InterruptedException {
            int i11;
            JSONObject jSONObject = (JSONObject) obj;
            Objects.toString(offlineType);
            jSONObject.toString();
            switch (offlineType) {
                case RUN:
                    try {
                        if (C25296b0.this.f96311c.contains(OfflineType.ROOT) && C25296b0.this.m103479a().optInt("is_root", 0) == 0) {
                            C25296b0.this.m103480a("is_root", (Object) 0, 1.0d);
                        }
                        if (C25296b0.this.f96311c.contains(OfflineType.EMULATOR) && C25296b0.this.m103479a().optInt("is_emulator", 0) == 0) {
                            C25296b0.this.m103480a("is_emulator", (Object) 0, 1.0d);
                        }
                        if (C25296b0.this.f96311c.contains(OfflineType.MULTI_OPEN) && C25296b0.this.m103479a().optInt("is_multi_open", 0) == 0) {
                            C25296b0.this.m103480a("is_multi_open", (Object) 0, 1.0d);
                        }
                        Thread.sleep(10000L);
                        if (C25296b0.this.f96311c.contains(OfflineType.INJECT) && C25296b0.this.m103479a().optInt("is_inject", 0) == 0) {
                            C25296b0.this.m103480a("is_inject", (Object) 0, 1.0d);
                        }
                        if (C25296b0.this.f96311c.contains(OfflineType.DEBUG) && C25296b0.this.m103479a().optInt("is_debug", 0) == 0) {
                            C25296b0.this.m103480a("is_debug", (Object) 0, 1.0d);
                        }
                        if (C25296b0.this.f96311c.contains(OfflineType.HTTP_PROXY) && C25296b0.this.m103479a().optInt("is_http_proxy", 0) == 0) {
                            C25296b0.this.m103480a("is_http_proxy", (Object) 0, 1.0d);
                        }
                        if (C25296b0.this.f96311c.contains(OfflineType.RISK_FRAME) && C25296b0.this.m103479a().optInt("is_risk_frame", 0) == 0) {
                            C25296b0.this.m103480a("is_risk_frame", (Object) 0, 1.0d);
                        }
                        if (C25296b0.this.f96311c.contains(OfflineType.RISK_ENV) && C25296b0.this.m103479a().optInt("is_risk_env", 0) == 0) {
                            C25296b0.this.m103480a("is_risk_env", (Object) 0, 1.0d);
                        }
                        offlineType.toString();
                        jSONObject.toString();
                        break;
                    } catch (InterruptedException unused) {
                        return;
                    }
                    break;
                case UDID:
                    C25296b0.this.m103480a("udid", jSONObject.optString("UDID", ""), 1.0d);
                    break;
                case EMULATOR:
                    C25296b0.this.m103480a("is_emulator", (Object) 1, jSONObject.optDouble("credibility", 1.0d));
                    break;
                case MULTI_OPEN:
                    C25296b0.this.m103480a("is_multi_open", (Object) 1, jSONObject.optDouble("credibility", 1.0d));
                    break;
                case INJECT:
                    C25296b0.this.m103480a("is_inject", (Object) 1, Math.max(Math.max(C25296b0.this.m103478a(jSONObject, "hook"), C25296b0.this.m103478a(jSONObject, "binder")), C25296b0.this.m103478a(jSONObject, "dlopen")));
                    break;
                case DEBUG:
                    C25296b0.this.m103480a("is_debug", (Object) 1, jSONObject.optDouble("credibility", 1.0d));
                    break;
                case HTTP_PROXY:
                    C25296b0.this.m103480a("is_http_proxy", (Object) 1, jSONObject.optDouble("credibility", 1.0d));
                    break;
                case ROOT:
                    C25296b0.this.m103480a("is_root", (Object) 1, jSONObject.optDouble("credibility", 1.0d));
                    break;
                case RISK_FRAME:
                    C25296b0.this.m103480a("is_risk_frame", (Object) 1, C25296b0.this.m103478a(jSONObject, "risk_frame"));
                    break;
                case RISK_ENV:
                    double dM103478a = C25296b0.this.m103478a(jSONObject, "sys_conf");
                    if (dM103478a > 0.0d) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONArray("sys_conf").optJSONObject(0);
                        i11 = (jSONObjectOptJSONObject.optBoolean("mock_location", false) || jSONObjectOptJSONObject.optBoolean("usb_debug", false) || jSONObjectOptJSONObject.optBoolean("tcp_adb", false)) ? 1 : 0;
                    }
                    C25296b0.this.m103480a("is_risk_env", Integer.valueOf(i11), dM103478a);
                    break;
            }
        }
    }

    /* renamed from: a */
    public final double m103478a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        double dOptDouble = 0.0d;
        if (jSONArrayOptJSONArray == null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optDouble("credibility", 1.0d);
            }
            return 0.0d;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optDouble("credibility", 1.0d) > dOptDouble) {
                dOptDouble = jSONObjectOptJSONObject2.optDouble("credibility", 1.0d);
            }
        }
        return dOptDouble;
    }

    public C25296b0() {
        try {
            this.f96309a = new JSONObject("{\"udid\":\"0\",\"is_root\":0,\"is_emulator\":0,\"is_multi_open\":0,\"is_inject\":0,\"is_debug\":0,\"is_http_proxy\":0,\"is_risk_frame\":0,\"is_risk_env\":0}");
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    public JSONObject m103479a() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f96309a;
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m103480a(String str, Object obj, double d11) {
        synchronized (this) {
            try {
                try {
                    if (d11 < this.f96310b) {
                        obj = 0;
                    }
                    this.f96309a.put(str, obj);
                    Objects.toString(obj);
                } catch (JSONException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public boolean m103481a(double d11, OfflineType... offlineTypeArr) {
        if (d11 < 0.0d || d11 > 1.0d) {
            return false;
        }
        this.f96310b = d11;
        C25372z.m103707b(this.f96312d, OfflineType.RUN, d11);
        for (OfflineType offlineType : offlineTypeArr) {
            this.f96311c.add(offlineType);
            C25372z.m103707b(this.f96312d, offlineType, d11);
        }
        return true;
    }
}
