package com.baidu.geofence.p133a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4806i;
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
public class C4632b extends AbstractC4804g implements LBSAuthManagerListener {

    /* renamed from: b */
    private String f10255b;

    /* renamed from: c */
    private String f10256c;

    /* renamed from: e */
    private GeoFenceListener f10258e;

    /* renamed from: f */
    private a f10259f;

    /* renamed from: a */
    private final String f10254a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/";

    /* renamed from: d */
    private boolean f10257d = false;

    /* renamed from: com.baidu.geofence.a.b$a */
    public interface a {
        /* renamed from: a */
        void mo12642a(int i11);
    }

    /* renamed from: a */
    public void m12650a() {
        if (this.f10257d) {
            return;
        }
        this.f10257d = true;
        ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
        if (executorServiceM13171c != null) {
            m13858a(executorServiceM13171c);
        } else {
            m13862c(false);
        }
    }

    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: b */
    public void mo12654b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        try {
            stringBuffer.append("address=");
            stringBuffer.append(URLEncoder.encode(this.f10256c, "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f10255b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", "UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("address", this.f10256c);
        map.put("token", this.f10255b);
        map.put("output", "json");
        String strM12646a = C4631a.m12646a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strM12646a);
        this.f11765dN = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/?" + stringBuffer.toString();
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i11, String str) {
        GeoFenceListener geoFenceListener;
        if (i11 != 0 && (geoFenceListener = this.f10258e) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, null);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f10255b = jSONObject.optString("token");
                    if (C4806i.m13885b() || TextUtils.isEmpty(this.f10255b)) {
                        return;
                    }
                    m12650a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public C4632b(String str, Context context) {
        this.f10256c = str;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    /* renamed from: a */
    public void m12651a(GeoFenceListener geoFenceListener) {
        this.f10258e = geoFenceListener;
    }

    /* renamed from: a */
    public void m12652a(a aVar) {
        this.f10259f = aVar;
    }

    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: a */
    public void mo12653a(boolean z11) {
        if (z11 && TextUtils.isEmpty(this.f11767dP)) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4632b.this.f10258e != null) {
                        C4632b.this.f10258e.onGeoFenceCreateFinished(null, 10, null);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        if (!z11) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4632b.this.f10258e != null) {
                        C4632b.this.f10258e.onGeoFenceCreateFinished(null, 9, null);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        if (z11 && this.f11767dP != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.f11767dP);
                if (jSONObject.has("status")) {
                    final int iOptInt = jSONObject.optInt("status");
                    GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (C4632b.this.f10259f != null) {
                                C4632b.this.f10259f.mo12642a(iOptInt);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            } catch (JSONException unused) {
                GeoFenceListener geoFenceListener = this.f10258e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished(null, 10, null);
                }
            }
        }
        this.f10257d = false;
    }
}
