package com.baidu.geofence.p100a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.geofence.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4106b extends AbstractC4278g implements LBSAuthManagerListener {

    /* renamed from: b */
    private String f8528b;

    /* renamed from: c */
    private String f8529c;

    /* renamed from: e */
    private GeoFenceListener f8531e;

    /* renamed from: f */
    private a f8532f;

    /* renamed from: a */
    private final String f8527a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/";

    /* renamed from: d */
    private boolean f8530d = false;

    /* renamed from: com.baidu.geofence.a.b$a */
    public interface a {
        /* renamed from: a */
        void mo9361a(int i9);
    }

    /* renamed from: a */
    public void m9369a() {
        if (this.f8530d) {
            return;
        }
        this.f8530d = true;
        ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
        if (executorServiceM9890c != null) {
            m10577a(executorServiceM9890c);
        } else {
            m10581c(false);
        }
    }

    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: b */
    public void mo9373b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        try {
            stringBuffer.append("address=");
            stringBuffer.append(URLEncoder.encode(this.f8529c, "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f8528b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("address", this.f8529c);
        map.put("token", this.f8528b);
        map.put("output", "json");
        String strM9365a = C4105a.m9365a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strM9365a);
        this.f10038dN = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/?" + stringBuffer.toString();
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i9, String str) {
        GeoFenceListener geoFenceListener;
        if (i9 != 0 && (geoFenceListener = this.f8531e) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, null);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f8528b = jSONObject.optString("token");
                    if (C4280i.m10604b() || TextUtils.isEmpty(this.f8528b)) {
                        return;
                    }
                    m9369a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public C4106b(String str, Context context) {
        this.f8529c = str;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    /* renamed from: a */
    public void m9370a(GeoFenceListener geoFenceListener) {
        this.f8531e = geoFenceListener;
    }

    /* renamed from: a */
    public void m9371a(a aVar) {
        this.f8532f = aVar;
    }

    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: a */
    public void mo9372a(boolean z9) {
        if (z9 && TextUtils.isEmpty(this.f10040dP)) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4106b.this.f8531e != null) {
                        C4106b.this.f8531e.onGeoFenceCreateFinished(null, 10, null);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        if (!z9) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4106b.this.f8531e != null) {
                        C4106b.this.f8531e.onGeoFenceCreateFinished(null, 9, null);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        if (z9 && this.f10040dP != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.f10040dP);
                if (jSONObject.has("status")) {
                    final int iOptInt = jSONObject.optInt("status");
                    GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (C4106b.this.f8532f != null) {
                                C4106b.this.f8532f.mo9361a(iOptInt);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            } catch (JSONException unused) {
                GeoFenceListener geoFenceListener = this.f8531e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished(null, 10, null);
                }
            }
        }
        this.f8530d = false;
    }
}
