package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C30847q;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30851u {

    /* renamed from: a */
    private static final String f118670a = "fs_lc_tl_uapp";

    /* renamed from: f */
    private static final String f118671f = "-1";

    /* renamed from: g */
    private static Context f118672g;

    /* renamed from: b */
    private final int f118673b;

    /* renamed from: c */
    private final int f118674c;

    /* renamed from: d */
    private final int f118675d;

    /* renamed from: e */
    private final int f118676e;

    /* renamed from: h */
    private JSONObject f118677h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.u$a */
    public static class a {

        /* renamed from: a */
        private static final C30851u f118678a = new C30851u();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30851u m125786a(Context context) {
        if (f118672g == null && context != null) {
            f118672g = context.getApplicationContext();
        }
        return a.f118678a;
    }

    /* renamed from: b */
    private void m125792b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f118670a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f118677h = new JSONObject(string);
            }
            m125788a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    private void m125795c(Context context) {
        try {
            if (this.f118677h != null) {
                PreferenceWrapper.getDefault(f118672g).edit().putString(f118670a, this.f118677h.toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    private C30851u() {
        this.f118673b = 128;
        this.f118674c = 256;
        this.f118675d = 1024;
        this.f118676e = 10;
        this.f118677h = null;
        try {
            m125792b(f118672g);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m125796c(String str) {
        if (str == null) {
            return true;
        }
        try {
            return str.trim().getBytes().length <= 1024;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m125797a(String str, String str2, long j11, int i11, String str3) {
        String strM125097a;
        try {
            if (m125791a(str) && m125793b(str2)) {
                if (Arrays.asList(C30836f.f118347aM).contains(str)) {
                    MLog.m126142e("key is " + str + ", please check key, illegal");
                    UMLog.m125946aq(C30842l.f118551m, 0, "\\|");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", jCurrentTimeMillis);
                if (j11 > 0) {
                    jSONObject.put(C30836f.f118351ac, j11);
                }
                jSONObject.put("__t", C30841k.f118475a);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
                if (UMUtils.isMainProgress(f118672g)) {
                    strM125097a = C30731aa.m125089a().m125104d(UMGlobalContext.getAppContext(f118672g));
                } else {
                    strM125097a = C30731aa.m125089a().m125097a(UMGlobalContext.getAppContext(f118672g), jCurrentTimeMillis);
                }
                if (TextUtils.isEmpty(strM125097a)) {
                    strM125097a = "-1";
                }
                jSONObject.put("__i", strM125097a);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C30836f.f118335aA, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f118672g).getProcessName(f118672g));
                m125788a();
                JSONObject jSONObject3 = this.f118677h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f118677h.get(str)).booleanValue()) {
                    jSONObject.put(C30836f.f118353ae, 1);
                    this.f118677h.put(str, true);
                    m125795c(f118672g);
                }
                Context context = f118672g;
                UMWorkDispatch.sendEvent(context, 4097, CoreProtocol.getInstance(context), jSONObject);
                return;
            }
            UMLog.m125946aq(C30842l.f118550l, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    private boolean m125793b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.m126142e("value is " + str + ", please check value, illegal");
        return false;
    }

    /* renamed from: b */
    private boolean m125794b(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m125791a(entry.getKey())) {
                            UMLog.m125946aq(C30842l.f118546h, 0, "\\|");
                            return false;
                        }
                        if (entry.getValue() == null) {
                            UMLog.m125946aq(C30842l.f118547i, 0, "\\|");
                            return false;
                        }
                        if (entry.getValue() instanceof String) {
                            if (C30836f.f118345aK.equals(entry.getKey())) {
                                if (!m125796c(entry.getValue().toString())) {
                                    UMLog.m125946aq(C30842l.f118510P, 0, "\\|");
                                    return false;
                                }
                            } else if ("_$!url".equals(entry.getKey())) {
                                if (!m125796c(entry.getValue().toString())) {
                                    UMLog.m125946aq("url参数长度超过限制。|参数url长度不能超过1024字符。", 0, "\\|");
                                    return false;
                                }
                            } else if (!m125793b(entry.getValue().toString())) {
                                UMLog.m125946aq(C30842l.f118548j, 0, "\\|");
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
                return true;
            }
        }
        UMLog.m125946aq(C30842l.f118545g, 0, "\\|");
        return false;
    }

    /* renamed from: a */
    public void m125798a(String str, Map<String, Object> map, long j11, String str2, boolean z11) {
        String strM125097a;
        try {
            if (!m125791a(str)) {
                UMLog.m125946aq(C30842l.f118544f, 0, "\\|");
                return;
            }
            if (m125794b(map)) {
                if (map.size() > 100) {
                    MLog.m126142e("map size is " + map.size() + ", please check");
                    return;
                }
                if (Arrays.asList(C30836f.f118347aM).contains(str)) {
                    MLog.m126142e("key is " + str + ", please check key, illegal");
                    UMLog.m125946aq(C30842l.f118540b, 0, "\\|");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                if (j11 > 0) {
                    jSONObject.put(C30836f.f118351ac, j11);
                }
                jSONObject.put("__t", C30841k.f118475a);
                ULog.m126178i("befort ekv map, event is " + jSONObject.toString());
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!Arrays.asList(C30836f.f118347aM).contains(entry.getKey())) {
                        Object value = entry.getValue();
                        if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof Float) && !(value instanceof Double)) {
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    if (iArr.length > 10) {
                                        MLog.m126142e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray = new JSONArray();
                                    for (int i11 : iArr) {
                                        jSONArray.put(i11);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray);
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    if (dArr.length > 10) {
                                        MLog.m126142e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray2 = new JSONArray();
                                    for (double d11 : dArr) {
                                        jSONArray2.put(d11);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray2);
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    if (jArr.length > 10) {
                                        MLog.m126142e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray3 = new JSONArray();
                                    for (long j12 : jArr) {
                                        jSONArray3.put(j12);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray3);
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    if (fArr.length > 10) {
                                        MLog.m126142e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray4 = new JSONArray();
                                    for (float f11 : fArr) {
                                        jSONArray4.put(f11);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray4);
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    if (sArr.length > 10) {
                                        MLog.m126142e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray5 = new JSONArray();
                                    for (short s11 : sArr) {
                                        jSONArray5.put((int) s11);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray5);
                                } else if (value instanceof String[]) {
                                    String[] strArr = (String[]) value;
                                    if (strArr.length > 10) {
                                        MLog.m126142e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray6 = new JSONArray();
                                    for (int i12 = 0; i12 < strArr.length; i12++) {
                                        String str3 = strArr[i12];
                                        if (str3 == null) {
                                            MLog.m126142e("please check array, null item!");
                                            return;
                                        } else {
                                            if (!m125793b(str3)) {
                                                return;
                                            }
                                            jSONArray6.put(strArr[i12]);
                                        }
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray6);
                                } else {
                                    MLog.m126142e("please check key or value, illegal type!");
                                    return;
                                }
                            } else {
                                MLog.m126142e("please check key or value, illegal type!");
                                return;
                            }
                        } else {
                            jSONObject.put(entry.getKey(), value);
                        }
                    } else {
                        UMLog.m125946aq(C30842l.f118543e, 0, "\\|");
                        return;
                    }
                }
                if (!UMUtils.isMainProgress(f118672g)) {
                    strM125097a = C30731aa.m125089a().m125097a(UMGlobalContext.getAppContext(f118672g), jSONObject.getLong("ts"));
                } else {
                    strM125097a = C30731aa.m125089a().m125104d(UMGlobalContext.getAppContext(f118672g));
                }
                if (TextUtils.isEmpty(strM125097a)) {
                    strM125097a = "-1";
                }
                jSONObject.put("__i", strM125097a);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C30836f.f118335aA, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f118672g).getProcessName(f118672g));
                m125788a();
                JSONObject jSONObject3 = this.f118677h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f118677h.get(str)).booleanValue()) {
                    jSONObject.put(C30836f.f118353ae, 1);
                    this.f118677h.put(str, true);
                    m125795c(f118672g);
                }
                ULog.m126178i("----->>>>>ekv event json is " + jSONObject.toString());
                if (!z11) {
                    Context context = f118672g;
                    UMWorkDispatch.sendEvent(context, 4097, CoreProtocol.getInstance(context), jSONObject);
                } else {
                    Context context2 = f118672g;
                    UMWorkDispatch.sendEvent(context2, C30847q.a.f118638n, CoreProtocol.getInstance(context2), jSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m125799a(String str, Map<String, Object> map, String str2) {
        try {
            if (m125791a(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(C30836f.f118351ac, 0);
                jSONObject.put("__t", C30841k.f118476b);
                ULog.m126178i("befort gkv map, event is " + jSONObject.toString());
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                for (int i11 = 0; i11 < 10 && it.hasNext(); i11++) {
                    Map.Entry<String, Object> next = it.next();
                    if (!C30836f.f118353ae.equals(next.getKey()) && !C30836f.f118351ac.equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                        Object value = next.getValue();
                        if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                            jSONObject.put(next.getKey(), value);
                        }
                    }
                }
                String strM125104d = C30731aa.m125089a().m125104d(UMGlobalContext.getAppContext(f118672g));
                if (TextUtils.isEmpty(strM125104d)) {
                    strM125104d = "-1";
                }
                jSONObject.put("__i", strM125104d);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C30836f.f118335aA, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f118672g).getProcessName(f118672g));
                ULog.m126178i("----->>>>>gkv event json is " + jSONObject.toString());
                Context context = f118672g;
                UMWorkDispatch.sendEvent(context, 4098, CoreProtocol.getInstance(context), jSONObject);
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    private void m125788a() {
        try {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f118672g, "track_list", "");
            if (TextUtils.isEmpty(strImprintProperty)) {
                return;
            }
            String[] strArrSplit = strImprintProperty.split("!");
            JSONObject jSONObject = new JSONObject();
            int i11 = 0;
            if (this.f118677h != null) {
                for (String str : strArrSplit) {
                    String strSubStr = HelperUtils.subStr(str, 128);
                    if (this.f118677h.has(strSubStr)) {
                        jSONObject.put(strSubStr, this.f118677h.get(strSubStr));
                    }
                }
            }
            this.f118677h = new JSONObject();
            if (strArrSplit.length >= 10) {
                while (i11 < 10) {
                    m125789a(strArrSplit[i11], jSONObject);
                    i11++;
                }
            } else {
                while (i11 < strArrSplit.length) {
                    m125789a(strArrSplit[i11], jSONObject);
                    i11++;
                }
            }
            m125795c(f118672g);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m125789a(String str, JSONObject jSONObject) throws JSONException {
        String strSubStr = HelperUtils.subStr(str, 128);
        if (jSONObject.has(strSubStr)) {
            m125790a(strSubStr, ((Boolean) jSONObject.get(strSubStr)).booleanValue());
        } else {
            m125790a(strSubStr, false);
        }
    }

    /* renamed from: a */
    private void m125790a(String str, boolean z11) {
        try {
            if (C30836f.f118353ae.equals(str) || C30836f.f118351ac.equals(str) || "id".equals(str) || "ts".equals(str) || this.f118677h.has(str)) {
                return;
            }
            this.f118677h.put(str, z11);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m125800a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    m125788a();
                    JSONObject jSONObject = this.f118677h;
                    if (jSONObject == null) {
                        this.f118677h = new JSONObject();
                        int size = list.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            JSONObject jSONObject2 = this.f118677h;
                            if (jSONObject2 == null) {
                                this.f118677h = new JSONObject();
                            } else if (jSONObject2.length() >= 5) {
                                break;
                            }
                            String str = list.get(i11);
                            if (!TextUtils.isEmpty(str)) {
                                m125790a(HelperUtils.subStr(str, 128), false);
                            }
                        }
                        m125795c(f118672g);
                        return;
                    }
                    if (jSONObject.length() >= 5) {
                        MLog.m126136d("already setFistLaunchEvent, igone.");
                        return;
                    }
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (this.f118677h.length() >= 5) {
                            MLog.m126136d(" add setFistLaunchEvent over.");
                            return;
                        }
                        m125790a(HelperUtils.subStr(list.get(i12), 128), false);
                    }
                    m125795c(f118672g);
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.m125946aq(C30842l.f118532ak, 0, "\\|");
    }

    /* renamed from: a */
    private JSONObject m125787a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (key != null) {
                        String strSubStr = HelperUtils.subStr(key, 128);
                        Object value = entry.getValue();
                        if (value != null) {
                            int i11 = 0;
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    JSONArray jSONArray = new JSONArray();
                                    while (i11 < iArr.length) {
                                        jSONArray.put(iArr[i11]);
                                        i11++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray);
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    JSONArray jSONArray2 = new JSONArray();
                                    while (i11 < dArr.length) {
                                        jSONArray2.put(dArr[i11]);
                                        i11++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray2);
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    JSONArray jSONArray3 = new JSONArray();
                                    while (i11 < jArr.length) {
                                        jSONArray3.put(jArr[i11]);
                                        i11++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray3);
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    JSONArray jSONArray4 = new JSONArray();
                                    while (i11 < fArr.length) {
                                        jSONArray4.put(fArr[i11]);
                                        i11++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray4);
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    JSONArray jSONArray5 = new JSONArray();
                                    while (i11 < sArr.length) {
                                        jSONArray5.put((int) sArr[i11]);
                                        i11++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray5);
                                }
                            } else if (value instanceof List) {
                                List list = (List) value;
                                JSONArray jSONArray6 = new JSONArray();
                                while (i11 < list.size()) {
                                    Object obj = list.get(i11);
                                    if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                                        jSONArray6.put(list.get(i11));
                                    }
                                    i11++;
                                }
                                if (jSONArray6.length() > 0) {
                                    jSONObject.put(strSubStr, jSONArray6);
                                }
                            } else if (value instanceof String) {
                                jSONObject.put(strSubStr, HelperUtils.subStr(value.toString(), 256));
                            } else if (!(value instanceof Long) && !(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Short)) {
                                MLog.m126142e("The param has not support type. please check !");
                            } else {
                                jSONObject.put(strSubStr, value);
                            }
                        }
                    }
                } catch (Exception e11) {
                    MLog.m126146e(e11);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private boolean m125791a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.m126142e("key is " + str + ", please check key, illegal");
        return false;
    }
}
