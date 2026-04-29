package com.coralline.sea01;

import android.text.TextUtils;
import com.bangcle.everisk.core.OfflineType;
import com.bangcle.everisk.core.Type;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.rkcloud.msclient.BuildConfig;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25372z {

    /* renamed from: g */
    public static C25372z f96562g;

    /* renamed from: a */
    public final ExecutorService f96563a = Executors.newCachedThreadPool();

    /* renamed from: c */
    public final Map<Object, List<Object>> f96565c = new HashMap();

    /* renamed from: e */
    public final HashMap<OfflineType, String> f96567e = new a(this);

    /* renamed from: f */
    public final HashMap<String, Double> f96568f = new b(this);

    /* renamed from: d */
    public final Map<Object, HashMap<Object, Double>> f96566d = new HashMap();

    /* renamed from: b */
    public final Map<String, List<Object>> f96564b = new c(this);

    /* renamed from: b */
    public static synchronized void m103706b(JSONObject jSONObject) {
        C25372z c25372z = f96562g;
        if (c25372z == null) {
            return;
        }
        c25372z.m103709a(jSONObject);
    }

    /* renamed from: a */
    public final Boolean m103708a(Object obj, Object obj2, JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        boolean z11 = true;
        if (jSONObjectOptJSONObject == null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null) {
                JSONArray jSONArray = new JSONArray();
                boolean z12 = false;
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    if (m103711a(obj, obj2, jSONArrayOptJSONArray.optJSONObject(i11))) {
                        jSONArray.put(jSONArrayOptJSONArray.optJSONObject(i11));
                        z12 = true;
                    }
                }
                if (z12) {
                    jSONObject.put(str, jSONArray);
                    z11 = z12;
                } else {
                    z11 = z12;
                    jSONObject.remove(str);
                }
            } else {
                z11 = false;
            }
        } else if (!m103711a(obj, obj2, jSONObjectOptJSONObject)) {
            z11 = false;
            jSONObject.remove(str);
        }
        return Boolean.valueOf(z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.z$a */
    public class a extends HashMap<OfflineType, String> {
        public a(C25372z c25372z) {
            put(OfflineType.ROOT, "new_root");
            put(OfflineType.EMULATOR, "emulator");
            put(OfflineType.MULTI_OPEN, "multi_open");
            put(OfflineType.RISK_ENV, "sys_conf");
            put(OfflineType.RISK_FRAME, "risk_frame");
            put(OfflineType.INJECT, "inject");
            put(OfflineType.HTTP_PROXY, "httpproxy");
            put(OfflineType.DEBUG, BuildConfig.BUILD_TYPE);
            put(OfflineType.RUN, "start");
            put(OfflineType.VPNPROXY, "vpnproxy");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.z$b */
    public class b extends HashMap<String, Double> {
        public b(C25372z c25372z) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.z$c */
    public class c extends HashMap<String, List<Object>> {
        public c(C25372z c25372z) {
            put("devinfo", Collections.singletonList(Type.DEVINFO));
            put("apkinfo", Collections.singletonList(Type.APKINFO));
            put("start", Arrays.asList(Type.START, OfflineType.RUN));
            put(CrashHianalyticsData.EVENT_ID_CRASH, Collections.singletonList(Type.CRASH));
            put("emulator", Arrays.asList(Type.EMULATOR, OfflineType.EMULATOR));
            put("location", Collections.singletonList(Type.LOCATION));
            put("env_check", Collections.singletonList(Type.ENV_CHECK));
            put("host_fraud", Collections.singletonList(Type.HOST_FRAUD));
            put("moc_dev", Arrays.asList(Type.DEVICES_REUSE, Type.MOC_DEV));
            put("inject", Arrays.asList(Type.INJECT, OfflineType.INJECT));
            put(BuildConfig.BUILD_TYPE, Arrays.asList(Type.DEBUG, OfflineType.DEBUG));
            put("game_plugin", Collections.singletonList(Type.GAME_PLUGIN));
            put("multi_open", Arrays.asList(Type.MULTI_OPEN, OfflineType.MULTI_OPEN));
            put("modify", Collections.singletonList(Type.MODIFY));
            put("udid", Arrays.asList(Type.UDID, OfflineType.UDID));
            put("new_root", Arrays.asList(Type.ROOT, OfflineType.ROOT));
            put("https", Collections.singletonList(Type.HTTPS));
            put("httpproxy", Arrays.asList(Type.HTTPPROXY, OfflineType.HTTP_PROXY));
            put("vpnproxy", Arrays.asList(Type.VPNPROXY, OfflineType.VPNPROXY));
            put("screen_sharing", Collections.singletonList(Type.SCREEN_SHARING));
            put("on_the_phone", Collections.singletonList(Type.CALL_STATUS));
            put("auto_click", Collections.singletonList(Type.AUTO_CLICK));
            put("board_phone", Collections.singletonList(Type.BOARD_PHONE));
            put("black_app", Collections.singletonList(Type.BLACK_APP));
            put("risk_frame", Collections.singletonList(OfflineType.RISK_FRAME));
            put("sys_conf", Collections.singletonList(OfflineType.RISK_ENV));
            put(Constants.KEY_STRATEGY, Arrays.asList(Type.STRATEGY, OfflineType.STRATEGY));
            put("sim_switching", Arrays.asList(Type.SIM_SWITCH));
            put("accessibility_service_enabled", Arrays.asList(Type.ACCESSIBILITY));
            put("accessibility_apps", Arrays.asList(Type.ACCESSIBILITY_APPS));
            put("microphone_usage", Arrays.asList(Type.MICROPHONE));
        }
    }

    /* renamed from: a */
    public static HashMap m103705a() {
        C25372z c25372z = f96562g;
        if (c25372z == null) {
            return null;
        }
        return c25372z.f96568f;
    }

    /* renamed from: b */
    public static synchronized boolean m103707b(Object obj, Object obj2, double d11) {
        try {
            if (f96562g == null) {
                f96562g = new C25372z();
            }
            if (C25348r.f96470g != null && !f96562g.m103712a(obj.getClass().getName())) {
                return false;
            }
            if (OfflineType.RUN.equals(obj2) && !f96562g.m103712a(obj.getClass().getName())) {
                return false;
            }
            return f96562g.m103710a(obj, obj2, d11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public final boolean m103710a(Object obj, Object obj2, double d11) {
        Objects.toString(obj2);
        if (d11 <= 0.0d || d11 >= 1.0d) {
            return false;
        }
        List<Object> arrayList = this.f96565c.containsKey(obj2) ? this.f96565c.get(obj2) : new ArrayList<>();
        arrayList.add(obj);
        this.f96565c.put(obj2, arrayList);
        HashMap<Object, Double> map = this.f96566d.containsKey(obj) ? this.f96566d.get(obj) : new HashMap<>();
        map.put(obj2, Double.valueOf(d11));
        this.f96566d.put(obj, map);
        if ((obj2 instanceof OfflineType) && this.f96567e.containsKey(obj2)) {
            String str = this.f96567e.get(obj2);
            if (m103712a(obj.getClass().getName())) {
                C25291a.m103473a("self :").append(obj.getClass().getName());
                d11 = 0.0d;
            } else if (this.f96568f.containsKey(str) && d11 > this.f96568f.get(str).doubleValue()) {
                this.f96568f.put(str, Double.valueOf(d11));
            }
            if (!this.f96568f.containsKey(str)) {
                this.f96568f.put(str, Double.valueOf(d11));
            }
        }
        C25291a.m103473a("reg success: ").append(obj.getClass().getName());
        return true;
    }

    /* renamed from: a */
    public final boolean m103711a(Object obj, Object obj2, JSONObject jSONObject) {
        double dDoubleValue = this.f96566d.containsKey(obj) ? this.f96566d.get(obj).get(obj2).doubleValue() : 0.0d;
        Objects.toString(obj2);
        double dOptDouble = jSONObject != null ? jSONObject.optDouble("credibility", 1.0d) : 0.0d;
        Objects.toString(obj2);
        return dDoubleValue != 0.0d && dOptDouble >= dDoubleValue;
    }

    /* renamed from: a */
    public final boolean m103712a(String str) {
        return str.startsWith(C25296b0.class.getName()) || str.startsWith(C25300c0.class.getName());
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011c A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m103709a(JSONObject jSONObject) {
        boolean zM103711a;
        Boolean boolM103708a;
        String strOptString = jSONObject.optString("protol_type");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (strOptString.equals("start_info")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            jSONObject.remove("data");
            jSONObject.remove("protol_type");
            JSONObject jSONObject2 = null;
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObjectM103635a = C25354t.m103635a(jSONArrayOptJSONArray.optJSONObject(i11) == null ? new JSONObject() : jSONArrayOptJSONArray.optJSONObject(i11), jSONObject);
                Objects.toString(jSONObjectM103635a);
                if (jSONObjectM103635a.optString("protol_type", "").equals("start")) {
                    jSONObject2 = jSONObjectM103635a;
                } else {
                    m103709a(jSONObjectM103635a);
                }
            }
            if (jSONObject2 != null) {
                m103709a(jSONObject2);
                return;
            }
            return;
        }
        List<Object> list = this.f96564b.get(strOptString);
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            if (this.f96565c.containsKey(obj)) {
                for (Object obj2 : this.f96565c.get(obj)) {
                    if ("credential".equals(strOptString)) {
                        boolM103708a = m103708a(obj2, obj, jSONObject, "data");
                    } else {
                        if ("inject".equals(strOptString)) {
                            zM103711a = m103708a(obj2, obj, jSONObject, "binder").booleanValue() || m103708a(obj2, obj, jSONObject, "dlopen").booleanValue() || m103708a(obj2, obj, jSONObject, "hook").booleanValue();
                        } else {
                            if (!"sys_conf".equals(strOptString) && !"risk_frame".equals(strOptString)) {
                                zM103711a = m103711a(obj2, obj, jSONObject);
                            }
                            boolM103708a = m103708a(obj2, obj, jSONObject, strOptString);
                        }
                        if (!zM103711a) {
                            try {
                                Objects.toString(obj);
                                obj2.toString();
                                jSONObject.toString();
                                this.f96563a.execute(new RunnableC25292a0(this, obj2, obj, jSONObject));
                            } catch (Throwable unused) {
                            }
                        } else {
                            jSONObject.toString();
                        }
                    }
                    zM103711a = boolM103708a.booleanValue();
                    if (!zM103711a) {
                    }
                }
            }
        }
    }
}
