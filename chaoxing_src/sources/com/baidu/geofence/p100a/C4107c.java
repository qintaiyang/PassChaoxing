package com.baidu.geofence.p100a;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.geofence.GeoFence;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.geofence.PoiItem;
import com.baidu.geofence.model.DPoint;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapController;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.geofence.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4107c extends AbstractC4278g implements LBSAuthManagerListener {

    /* renamed from: b */
    private String f8538b;

    /* renamed from: c */
    private String f8539c;

    /* renamed from: d */
    private String f8540d;

    /* renamed from: e */
    private boolean f8541e;

    /* renamed from: f */
    private DPoint f8542f;

    /* renamed from: g */
    private float f8543g;

    /* renamed from: h */
    private int f8544h;

    /* renamed from: i */
    private String f8545i;

    /* renamed from: k */
    private GeoFenceListener f8547k;

    /* renamed from: l */
    private String f8548l;

    /* renamed from: m */
    private ArrayList<GeoFence> f8549m;

    /* renamed from: n */
    private Context f8550n;

    /* renamed from: o */
    private a f8551o;

    /* renamed from: a */
    private final String f8537a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search";

    /* renamed from: j */
    private boolean f8546j = false;

    /* renamed from: com.baidu.geofence.a.c$a */
    public interface a {
        /* renamed from: a */
        void mo9360a(int i9, ArrayList<PoiItem> arrayList);
    }

    /* renamed from: a */
    private void m9375a() {
        if (this.f8546j) {
            return;
        }
        this.f8546j = true;
        ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
        if (executorServiceM9890c != null) {
            m10577a(executorServiceM9890c);
        } else {
            m10581c(true);
        }
    }

    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: b */
    public void mo9373b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        HashMap map = new HashMap();
        map.put("query", this.f8538b);
        map.put("token", this.f8539c);
        map.put("tag", this.f8540d);
        map.put("output", "json");
        map.put("page_size", "20");
        map.put("ret_coordtype", "gcj02ll");
        try {
            stringBuffer.append("query=");
            stringBuffer.append(URLEncoder.encode(this.f8538b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", "UTF-8"));
            stringBuffer.append("&ret_coordtype=");
            stringBuffer.append(URLEncoder.encode("gcj02ll", "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f8539c, "UTF-8"));
            stringBuffer.append("&tag=");
            stringBuffer.append(URLEncoder.encode(this.f8540d, "UTF-8"));
            stringBuffer.append("&page_size=");
            stringBuffer.append(URLEncoder.encode("20", "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        if (this.f8541e) {
            try {
                stringBuffer.append("&location=");
                stringBuffer.append(URLEncoder.encode(this.f8542f.getLatitude() + "," + this.f8542f.getLongitude(), "UTF-8"));
                stringBuffer.append("&coord_type=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(2), "UTF-8"));
                stringBuffer.append("&radius=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(this.f8543g), "UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            map.put(MapController.LOCATION_LAYER_TAG, this.f8542f.getLatitude() + "," + this.f8542f.getLongitude());
            map.put("coord_type", String.valueOf(2));
            map.put("radius", String.valueOf(this.f8543g));
        } else {
            stringBuffer.append("&region=");
            try {
                stringBuffer.append(URLEncoder.encode(this.f8545i, "UTF-8"));
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
            map.put("region", this.f8545i);
        }
        String strM9365a = C4105a.m9365a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strM9365a);
        this.f10038dN = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search?" + stringBuffer.toString();
    }

    /* renamed from: c */
    public void m9384c(String str) {
        this.f8540d = str;
    }

    /* renamed from: d */
    public void m9385d(String str) {
        this.f8545i = str;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i9, String str) {
        GeoFenceListener geoFenceListener;
        if (i9 != 0 && (geoFenceListener = this.f8547k) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, this.f8548l);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f8539c = jSONObject.optString("token");
                    if (C4280i.m10604b() || TextUtils.isEmpty(this.f8539c)) {
                        return;
                    }
                    m9375a();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public C4107c(Context context, boolean z9, GeoFenceListener geoFenceListener, ArrayList<GeoFence> arrayList) {
        this.f10042dR = new HashMap();
        this.f8541e = z9;
        this.f8549m = arrayList;
        this.f8547k = geoFenceListener;
        this.f8550n = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    /* renamed from: a */
    public void m9378a(float f10) {
        this.f8543g = f10;
    }

    /* renamed from: b */
    public void m9383b(String str) {
        this.f8538b = str;
    }

    /* renamed from: a */
    public void m9379a(int i9) {
        this.f8544h = i9;
    }

    /* renamed from: a */
    public void m9380a(a aVar) {
        this.f8551o = aVar;
    }

    /* renamed from: a */
    public void m9381a(DPoint dPoint) {
        this.f8542f = dPoint;
    }

    /* renamed from: a */
    public void m9382a(String str) {
        this.f8548l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x019c A[Catch: JSONException -> 0x00ee, LOOP:0: B:24:0x0070->B:54:0x019c, LOOP_END, TryCatch #0 {JSONException -> 0x00ee, blocks: (B:15:0x0048, B:17:0x0053, B:19:0x005d, B:21:0x0068, B:24:0x0070, B:26:0x0076, B:28:0x0083, B:31:0x00b0, B:33:0x00b6, B:34:0x00bc, B:36:0x00c2, B:38:0x00d4, B:40:0x00e0, B:51:0x0197, B:56:0x01a6, B:54:0x019c, B:46:0x00f6, B:47:0x013f, B:48:0x0145, B:57:0x01b5, B:59:0x01b9), top: B:68:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019b A[SYNTHETIC] */
    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9372a(boolean z9) {
        String strDecodeAESMessage;
        int i9;
        JSONArray jSONArray;
        int i10;
        int i11;
        PoiItem poiItem;
        if (z9 && TextUtils.isEmpty(this.f10040dP)) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4107c.this.f8547k != null) {
                        C4107c.this.f8547k.onGeoFenceCreateFinished(null, 10, C4107c.this.f8548l);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        if (!z9) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4107c.this.f8547k != null) {
                        C4107c.this.f8547k.onGeoFenceCreateFinished(null, 9, C4107c.this.f8548l);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        if (z9 && (strDecodeAESMessage = this.f10040dP) != null) {
            if (this.f10047dW) {
                strDecodeAESMessage = LBSAuthManager.getInstance(this.f8550n).decodeAESMessage(this.f10040dP);
            }
            try {
                JSONObject jSONObject = new JSONObject(strDecodeAESMessage);
                if (jSONObject.has("status")) {
                    int iOptInt = jSONObject.optInt("status");
                    if (jSONObject.has("results")) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
                        final ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                            GeoFenceListener geoFenceListener = this.f8547k;
                            if (geoFenceListener != null) {
                                geoFenceListener.onGeoFenceCreateFinished(null, 10, this.f8548l);
                                return;
                            }
                            return;
                        }
                        int i12 = 0;
                        int i13 = 0;
                        while (true) {
                            if (i12 >= jSONArrayOptJSONArray.length()) {
                                i9 = iOptInt;
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MapController.LOCATION_LAYER_TAG);
                            if (jSONObjectOptJSONObject2 != null) {
                                double dOptDouble = jSONObjectOptJSONObject2.optDouble(DispatchConstants.LATITUDE);
                                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble(DispatchConstants.LONGTITUDE);
                                ArrayList<GeoFence> arrayList2 = this.f8549m;
                                jSONArray = jSONArrayOptJSONArray;
                                i10 = i12;
                                i11 = i13;
                                i9 = iOptInt;
                                if (arrayList2 == null || arrayList2.isEmpty()) {
                                    poiItem = new PoiItem();
                                    poiItem.setLatitude(dOptDouble);
                                    poiItem.setLongitude(dOptDouble2);
                                    poiItem.setCity(jSONObjectOptJSONObject.optString("city"));
                                    poiItem.setProvince(jSONObjectOptJSONObject.optString("province"));
                                    poiItem.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                    poiItem.setAdName(jSONObjectOptJSONObject.optString("area"));
                                    poiItem.setAddress(jSONObjectOptJSONObject.optString("address"));
                                    poiItem.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                    poiItem.setPoiType(this.f8540d);
                                    poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                } else {
                                    Iterator<GeoFence> it = this.f8549m.iterator();
                                    while (it.hasNext()) {
                                        GeoFence next = it.next();
                                        Iterator<GeoFence> it2 = it;
                                        double d10 = dOptDouble;
                                        if (next.getType() != 22 || next.getPoiItem().getLatitude() != d10 || next.getPoiItem().getLongitude() != dOptDouble2) {
                                            it = it2;
                                            dOptDouble = d10;
                                        }
                                    }
                                    poiItem = new PoiItem();
                                    poiItem.setLatitude(jSONObjectOptJSONObject2.optDouble(DispatchConstants.LATITUDE));
                                    poiItem.setLongitude(jSONObjectOptJSONObject2.optDouble(DispatchConstants.LONGTITUDE));
                                    poiItem.setCity(jSONObjectOptJSONObject.optString("city"));
                                    poiItem.setProvince(jSONObjectOptJSONObject.optString("province"));
                                    poiItem.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                    poiItem.setAdName(jSONObjectOptJSONObject.optString("area"));
                                    poiItem.setAddress(jSONObjectOptJSONObject.optString("address"));
                                    poiItem.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                    poiItem.setPoiType(this.f8540d);
                                    poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                }
                                arrayList.add(poiItem);
                                i13 = i11 + 1;
                                if (i13 != this.f8544h) {
                                    break;
                                }
                                i12 = i10 + 1;
                                jSONArrayOptJSONArray = jSONArray;
                                iOptInt = i9;
                            } else {
                                jSONArray = jSONArrayOptJSONArray;
                                i9 = iOptInt;
                                i10 = i12;
                                i11 = i13;
                            }
                            i13 = i11;
                            if (i13 != this.f8544h) {
                            }
                        }
                        final int i14 = i9;
                        GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.3
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                if (C4107c.this.f8551o != null) {
                                    C4107c.this.f8551o.mo9360a(i14, arrayList);
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                }
            } catch (JSONException e10) {
                GeoFenceListener geoFenceListener2 = this.f8547k;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 10, this.f8548l);
                }
                e10.printStackTrace();
            }
        }
        this.f8546j = false;
    }
}
