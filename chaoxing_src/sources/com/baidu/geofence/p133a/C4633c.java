package com.baidu.geofence.p133a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.geofence.PoiItem;
import com.baidu.geofence.model.DPoint;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4806i;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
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
public class C4633c extends AbstractC4804g implements LBSAuthManagerListener {

    /* renamed from: b */
    private String f10265b;

    /* renamed from: c */
    private String f10266c;

    /* renamed from: d */
    private String f10267d;

    /* renamed from: e */
    private boolean f10268e;

    /* renamed from: f */
    private DPoint f10269f;

    /* renamed from: g */
    private float f10270g;

    /* renamed from: h */
    private int f10271h;

    /* renamed from: i */
    private String f10272i;

    /* renamed from: k */
    private GeoFenceListener f10274k;

    /* renamed from: l */
    private String f10275l;

    /* renamed from: m */
    private ArrayList<GeoFence> f10276m;

    /* renamed from: n */
    private Context f10277n;

    /* renamed from: o */
    private a f10278o;

    /* renamed from: a */
    private final String f10264a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search";

    /* renamed from: j */
    private boolean f10273j = false;

    /* renamed from: com.baidu.geofence.a.c$a */
    public interface a {
        /* renamed from: a */
        void mo12641a(int i11, ArrayList<PoiItem> arrayList);
    }

    /* renamed from: a */
    private void m12656a() {
        if (this.f10273j) {
            return;
        }
        this.f10273j = true;
        ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
        if (executorServiceM13171c != null) {
            m13858a(executorServiceM13171c);
        } else {
            m13862c(true);
        }
    }

    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: b */
    public void mo12654b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        HashMap map = new HashMap();
        map.put(SearchIntents.EXTRA_QUERY, this.f10265b);
        map.put("token", this.f10266c);
        map.put("tag", this.f10267d);
        map.put("output", "json");
        map.put("page_size", "20");
        map.put("ret_coordtype", "gcj02ll");
        try {
            stringBuffer.append("query=");
            stringBuffer.append(URLEncoder.encode(this.f10265b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", "UTF-8"));
            stringBuffer.append("&ret_coordtype=");
            stringBuffer.append(URLEncoder.encode("gcj02ll", "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f10266c, "UTF-8"));
            stringBuffer.append("&tag=");
            stringBuffer.append(URLEncoder.encode(this.f10267d, "UTF-8"));
            stringBuffer.append("&page_size=");
            stringBuffer.append(URLEncoder.encode("20", "UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        if (this.f10268e) {
            try {
                stringBuffer.append("&location=");
                stringBuffer.append(URLEncoder.encode(this.f10269f.getLatitude() + "," + this.f10269f.getLongitude(), "UTF-8"));
                stringBuffer.append("&coord_type=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(2), "UTF-8"));
                stringBuffer.append("&radius=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(this.f10270g), "UTF-8"));
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
            map.put("location", this.f10269f.getLatitude() + "," + this.f10269f.getLongitude());
            map.put("coord_type", String.valueOf(2));
            map.put("radius", String.valueOf(this.f10270g));
        } else {
            stringBuffer.append("&region=");
            try {
                stringBuffer.append(URLEncoder.encode(this.f10272i, "UTF-8"));
            } catch (UnsupportedEncodingException e13) {
                e13.printStackTrace();
            }
            map.put(AgConnectInfo.AgConnectKey.REGION, this.f10272i);
        }
        String strM12646a = C4631a.m12646a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strM12646a);
        this.f11765dN = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search?" + stringBuffer.toString();
    }

    /* renamed from: c */
    public void m12665c(String str) {
        this.f10267d = str;
    }

    /* renamed from: d */
    public void m12666d(String str) {
        this.f10272i = str;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i11, String str) {
        GeoFenceListener geoFenceListener;
        if (i11 != 0 && (geoFenceListener = this.f10274k) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, this.f10275l);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f10266c = jSONObject.optString("token");
                    if (C4806i.m13885b() || TextUtils.isEmpty(this.f10266c)) {
                        return;
                    }
                    m12656a();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public C4633c(Context context, boolean z11, GeoFenceListener geoFenceListener, ArrayList<GeoFence> arrayList) {
        this.f11769dR = new HashMap();
        this.f10268e = z11;
        this.f10276m = arrayList;
        this.f10274k = geoFenceListener;
        this.f10277n = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    /* renamed from: a */
    public void m12659a(float f11) {
        this.f10270g = f11;
    }

    /* renamed from: b */
    public void m12664b(String str) {
        this.f10265b = str;
    }

    /* renamed from: a */
    public void m12660a(int i11) {
        this.f10271h = i11;
    }

    /* renamed from: a */
    public void m12661a(a aVar) {
        this.f10278o = aVar;
    }

    /* renamed from: a */
    public void m12662a(DPoint dPoint) {
        this.f10269f = dPoint;
    }

    /* renamed from: a */
    public void m12663a(String str) {
        this.f10275l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x019c A[Catch: JSONException -> 0x00ee, LOOP:0: B:24:0x0070->B:54:0x019c, LOOP_END, TryCatch #0 {JSONException -> 0x00ee, blocks: (B:15:0x0048, B:17:0x0053, B:19:0x005d, B:21:0x0068, B:24:0x0070, B:26:0x0076, B:28:0x0083, B:31:0x00b0, B:33:0x00b6, B:34:0x00bc, B:36:0x00c2, B:38:0x00d4, B:40:0x00e0, B:51:0x0197, B:56:0x01a6, B:54:0x019c, B:46:0x00f6, B:47:0x013f, B:48:0x0145, B:57:0x01b5, B:59:0x01b9), top: B:68:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019b A[SYNTHETIC] */
    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo12653a(boolean z11) {
        String strDecodeAESMessage;
        int i11;
        JSONArray jSONArray;
        int i12;
        int i13;
        PoiItem poiItem;
        if (z11 && TextUtils.isEmpty(this.f11767dP)) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4633c.this.f10274k != null) {
                        C4633c.this.f10274k.onGeoFenceCreateFinished(null, 10, C4633c.this.f10275l);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        if (!z11) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C4633c.this.f10274k != null) {
                        C4633c.this.f10274k.onGeoFenceCreateFinished(null, 9, C4633c.this.f10275l);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        if (z11 && (strDecodeAESMessage = this.f11767dP) != null) {
            if (this.f11774dW) {
                strDecodeAESMessage = LBSAuthManager.getInstance(this.f10277n).decodeAESMessage(this.f11767dP);
            }
            try {
                JSONObject jSONObject = new JSONObject(strDecodeAESMessage);
                if (jSONObject.has("status")) {
                    int iOptInt = jSONObject.optInt("status");
                    if (jSONObject.has("results")) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
                        final ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                            GeoFenceListener geoFenceListener = this.f10274k;
                            if (geoFenceListener != null) {
                                geoFenceListener.onGeoFenceCreateFinished(null, 10, this.f10275l);
                                return;
                            }
                            return;
                        }
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            if (i14 >= jSONArrayOptJSONArray.length()) {
                                i11 = iOptInt;
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("location");
                            if (jSONObjectOptJSONObject2 != null) {
                                double dOptDouble = jSONObjectOptJSONObject2.optDouble("lat");
                                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("lng");
                                ArrayList<GeoFence> arrayList2 = this.f10276m;
                                jSONArray = jSONArrayOptJSONArray;
                                i12 = i14;
                                i13 = i15;
                                i11 = iOptInt;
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
                                    poiItem.setPoiType(this.f10267d);
                                    poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                } else {
                                    Iterator<GeoFence> it = this.f10276m.iterator();
                                    while (it.hasNext()) {
                                        GeoFence next = it.next();
                                        Iterator<GeoFence> it2 = it;
                                        double d11 = dOptDouble;
                                        if (next.getType() != 22 || next.getPoiItem().getLatitude() != d11 || next.getPoiItem().getLongitude() != dOptDouble2) {
                                            it = it2;
                                            dOptDouble = d11;
                                        }
                                    }
                                    poiItem = new PoiItem();
                                    poiItem.setLatitude(jSONObjectOptJSONObject2.optDouble("lat"));
                                    poiItem.setLongitude(jSONObjectOptJSONObject2.optDouble("lng"));
                                    poiItem.setCity(jSONObjectOptJSONObject.optString("city"));
                                    poiItem.setProvince(jSONObjectOptJSONObject.optString("province"));
                                    poiItem.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                    poiItem.setAdName(jSONObjectOptJSONObject.optString("area"));
                                    poiItem.setAddress(jSONObjectOptJSONObject.optString("address"));
                                    poiItem.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                    poiItem.setPoiType(this.f10267d);
                                    poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                }
                                arrayList.add(poiItem);
                                i15 = i13 + 1;
                                if (i15 != this.f10271h) {
                                    break;
                                }
                                i14 = i12 + 1;
                                jSONArrayOptJSONArray = jSONArray;
                                iOptInt = i11;
                            } else {
                                jSONArray = jSONArrayOptJSONArray;
                                i11 = iOptInt;
                                i12 = i14;
                                i13 = i15;
                            }
                            i15 = i13;
                            if (i15 != this.f10271h) {
                            }
                        }
                        final int i16 = i11;
                        GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.3
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                if (C4633c.this.f10278o != null) {
                                    C4633c.this.f10278o.mo12641a(i16, arrayList);
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                }
            } catch (JSONException e11) {
                GeoFenceListener geoFenceListener2 = this.f10274k;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 10, this.f10275l);
                }
                e11.printStackTrace();
            }
        }
        this.f10273j = false;
    }
}
