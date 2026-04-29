package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30759bb {

    /* renamed from: a */
    public static final String[] f117837a = {"um_plus_game_level", "um_plus_game_pay", "um_plus_game_buy", "um_plus_game_use", "um_plus_game_bonus"};

    /* renamed from: b */
    public static final String[] f117838b = {"id", "ts", C30836f.f118351ac, "__ct__", "pn", "ds"};

    /* renamed from: c */
    public static final String f117839c = "^(?!\\d)[a-zA-Z0-9_\\-\\+\\.]{1,}$";

    /* renamed from: d */
    public static final int f117840d = 128;

    /* renamed from: e */
    public static final int f117841e = 256;

    /* renamed from: f */
    public static final int f117842f = 100;

    /* renamed from: h */
    private a f117844h;

    /* renamed from: i */
    private String f117845i;

    /* renamed from: j */
    private String f117846j;

    /* renamed from: k */
    private boolean f117847k;

    /* renamed from: l */
    private Map<String, String> f117848l = null;

    /* renamed from: m */
    private Map<String, Object> f117849m = null;

    /* renamed from: g */
    JSONObject f117843g = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bb$a */
    public enum a {
        ID,
        LABEL,
        STRING_MAP,
        OBJECT_MAP
    }

    /* renamed from: a */
    public a m125229a() {
        return this.f117844h;
    }

    /* renamed from: b */
    public String m125236b() {
        return this.f117845i;
    }

    /* renamed from: c */
    public String m125237c() {
        return this.f117846j;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bb$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f117850a;

        static {
            int[] iArr = new int[a.values().length];
            f117850a = iArr;
            try {
                iArr[a.ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f117850a[a.LABEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f117850a[a.STRING_MAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f117850a[a.OBJECT_MAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: c */
    private JSONObject m125224c(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        if (obj instanceof String) {
            return m125219a(str, (String) obj, false);
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Float) || (obj instanceof Double)) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(C30755ay.f117825q);
        jSONObject.put("code", jSONArray);
        jSONObject.put("pid", obj.getClass().getName());
        jSONObject.put("msg", str);
        return jSONObject;
    }

    /* renamed from: h */
    private void m125225h() {
        String str;
        try {
            JSONArray jSONArray = new JSONArray();
            String str2 = this.f117845i;
            String strSubstring = "";
            if (str2 == null) {
                jSONArray.put("100001");
            } else if (TextUtils.isEmpty(str2.trim())) {
                jSONArray.put("100002");
            } else {
                boolean z11 = this.f117845i.trim().getBytes().length > 128;
                if (Arrays.asList(f117837a).contains(this.f117845i)) {
                    jSONArray.put("100003");
                    str = this.f117845i;
                } else {
                    str = null;
                }
                if (!Pattern.matches(f117839c, this.f117845i)) {
                    jSONArray.put("100005");
                    str = this.f117845i;
                }
                if (z11) {
                    jSONArray.put("100004");
                    strSubstring = this.f117845i.length() > 128 ? this.f117845i.substring(0, 128) : this.f117845i;
                } else {
                    strSubstring = str;
                }
            }
            if (strSubstring != null) {
                this.f117843g.put("eID", strSubstring);
                if (jSONArray.length() > 0) {
                    this.f117843g.put("code", jSONArray);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    private void m125226i() {
        try {
            m125225h();
            JSONObject jSONObjectM125219a = m125219a(this.f117845i, this.f117846j, true);
            if (jSONObjectM125219a.length() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObjectM125219a);
                if (this.f117843g == null) {
                    this.f117843g = new JSONObject();
                }
                if (!this.f117843g.has("eID")) {
                    this.f117843g.put("eID", this.f117845i);
                }
                this.f117843g.put("epps", jSONArray);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    private void m125227j() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            m125225h();
            if (this.f117848l == null) {
                this.f117849m = null;
            } else {
                this.f117849m = new HashMap(this.f117848l);
            }
            m125220a(this.f117849m, jSONObject, jSONArray);
            m125221a(jSONObject, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    private void m125228k() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            m125225h();
            m125220a(this.f117849m, jSONObject, jSONArray);
            m125221a(jSONObject, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public C30759bb m125230a(a aVar) {
        this.f117844h = aVar;
        return this;
    }

    /* renamed from: b */
    public C30759bb m125234b(String str) {
        this.f117846j = str;
        return this;
    }

    /* renamed from: d */
    public boolean m125238d() {
        return this.f117847k;
    }

    /* renamed from: e */
    public Map<String, String> m125239e() {
        return this.f117848l;
    }

    /* renamed from: f */
    public Map<String, Object> m125240f() {
        return this.f117849m;
    }

    /* renamed from: g */
    public JSONObject m125241g() {
        this.f117843g = new JSONObject();
        int i11 = AnonymousClass1.f117850a[this.f117844h.ordinal()];
        if (i11 == 1) {
            m125225h();
            JSONObject jSONObject = this.f117843g;
            if (jSONObject == null || jSONObject.length() <= 0) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "result: " + this.f117843g);
            }
        } else if (i11 == 2) {
            m125226i();
            JSONObject jSONObject2 = this.f117843g;
            if (jSONObject2 == null || jSONObject2.length() <= 0) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "result: " + this.f117843g);
            }
        } else if (i11 == 3) {
            m125227j();
            JSONObject jSONObject3 = this.f117843g;
            if (jSONObject3 == null || jSONObject3.length() <= 0) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "result: " + this.f117843g);
            }
        } else if (i11 != 4) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "unknown CkItem type!");
        } else {
            m125228k();
            JSONObject jSONObject4 = this.f117843g;
            if (jSONObject4 == null || jSONObject4.length() <= 0) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "result: " + this.f117843g);
            }
        }
        return this.f117843g;
    }

    /* renamed from: a */
    public C30759bb m125231a(String str) {
        this.f117845i = str;
        return this;
    }

    /* renamed from: b */
    public C30759bb m125235b(Map<String, Object> map) {
        this.f117849m = map;
        return this;
    }

    /* renamed from: b */
    private void m125223b(Map<String, Object> map, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                JSONArray jSONArrayM125218a = m125218a(str, obj);
                if (jSONArrayM125218a != null && jSONArrayM125218a.length() > 0) {
                    for (int i11 = 0; i11 < jSONArrayM125218a.length(); i11++) {
                        jSONArray.put(jSONArrayM125218a.get(i11));
                    }
                } else {
                    jSONObject.put(str, obj);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public C30759bb m125233a(boolean z11) {
        this.f117847k = z11;
        return this;
    }

    /* renamed from: a */
    public C30759bb m125232a(Map<String, String> map) {
        this.f117848l = map;
        return this;
    }

    /* renamed from: a */
    private void m125221a(JSONObject jSONObject, JSONArray jSONArray) throws JSONException {
        if (this.f117843g == null) {
            this.f117843g = new JSONObject();
        }
        if (jSONArray.length() > 0) {
            this.f117843g.put("epps", jSONArray);
            if (jSONObject.length() > 0) {
                this.f117843g.put("pps", jSONObject);
            }
        }
        if (!this.f117843g.has("epps") || this.f117843g.has("code")) {
            return;
        }
        this.f117843g.put("eID", this.f117845i);
    }

    /* renamed from: b */
    private JSONObject m125222b(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (str == null) {
                jSONArray.put(C30755ay.f117823o);
                jSONObject.put("pid", "");
            } else if (TextUtils.isEmpty(str.trim())) {
                jSONArray.put(C30755ay.f117820l);
                jSONObject.put("pid", "");
            } else {
                boolean z11 = str.trim().getBytes().length > 128;
                if (Arrays.asList(f117838b).contains(str)) {
                    jSONArray.put("100007");
                    jSONObject.put("pid", str);
                }
                if (!Pattern.matches(f117839c, str)) {
                    jSONArray.put(C30755ay.f117824p);
                    jSONObject.put("pid", str);
                }
                if (z11) {
                    jSONArray.put(C30755ay.f117816h);
                    if (str.length() > 128) {
                        str = str.substring(0, 128);
                    }
                    jSONObject.put("pid", str);
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("code", jSONArray);
                jSONObject.put("msg", obj);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m125220a(Map<String, Object> map, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            if (map == null) {
                jSONArray2.put(C30755ay.f117822n);
            } else if (map.isEmpty()) {
                jSONArray2.put(C30755ay.f117819k);
            } else if (map.size() > 100) {
                jSONArray2.put("100006");
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put("code", jSONArray2);
                jSONArray.put(jSONObject2);
            } else {
                m125223b(map, jSONObject, jSONArray);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private JSONArray m125218a(String str, Object obj) {
        JSONArray jSONArray = null;
        try {
            JSONObject jSONObjectM125222b = m125222b(str, obj);
            if (jSONObjectM125222b.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                try {
                    jSONArray2.put(jSONObjectM125222b);
                    jSONArray = jSONArray2;
                } catch (Throwable unused) {
                    return jSONArray2;
                }
            }
            JSONObject jSONObjectM125224c = m125224c(str, obj);
            if (jSONObjectM125224c.length() <= 0) {
                return jSONArray;
            }
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectM125224c);
            return jSONArray;
        } catch (Throwable unused2) {
            return jSONArray;
        }
    }

    /* renamed from: a */
    private JSONObject m125219a(String str, String str2, boolean z11) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONArray = new JSONArray();
        } catch (Throwable unused) {
        }
        if (str2 == null) {
            jSONArray.put(C30755ay.f117817i);
            jSONObject.put("code", jSONArray);
            jSONObject.put("pid", "");
            jSONObject.put("msg", str);
            return jSONObject;
        }
        if (str2.getBytes().length > 256) {
            if (z11) {
                jSONArray.put(C30755ay.f117821m);
            } else {
                jSONArray.put(C30755ay.f117818j);
            }
            jSONObject.put("code", jSONArray);
            if (str2.length() > 256) {
                str2 = str2.substring(0, 256);
            }
            jSONObject.put("pid", str2);
            jSONObject.put("msg", str);
        }
        return jSONObject;
    }
}
