package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.mshield.p122b.p128f.C4520c;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.xclient.gdid.C4848d;
import com.baidu.xclient.gdid.C4851e;
import com.baidu.xclient.gdid.p173j.C4860d;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.jni.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4864b {

    /* renamed from: a */
    public static volatile C4864b f13782a;

    /* renamed from: b */
    public C4865c f13783b;

    /* renamed from: c */
    public Context f13784c;

    /* renamed from: a */
    public static C4864b m13870a(Context context) {
        if (f13782a == null) {
            synchronized (C4864b.class) {
                try {
                    if (f13782a == null) {
                        f13782a = new C4864b(context);
                    }
                } finally {
                }
            }
        }
        return f13782a;
    }

    /* renamed from: a */
    public String m13871a() {
        try {
            JSONObject jSONObject = new JSONObject(C4851e.m13737e().m13791k());
            JSONObject jSONObject2 = new JSONObject();
            m13876a(jSONObject2);
            m13878a(jSONObject2, jSONObject);
            m13880b(jSONObject2, jSONObject);
            m13874a(this.f13784c, jSONObject2, jSONObject);
            m13881c(jSONObject2, jSONObject);
            m13875a(this.f13784c, jSONObject2, true);
            m13875a(this.f13784c, jSONObject2, false);
            m13879a(jSONObject2, true);
            m13879a(jSONObject2, false);
            byte[] bArrM13886a = this.f13783b.m13886a(jSONObject2.toString().getBytes());
            return bArrM13886a == null ? "" : Base64.encodeToString(bArrM13886a, 10);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }

    /* renamed from: b */
    public final void m13880b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C4863a.m13868a(this.f13784c, jSONObject2, "2", 0, 1, jSONObject2.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0))) {
                String[] strArrSplit = this.f13783b.m13894e(Environment.getDataDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(12), 0);
                } else {
                    jSONObject.put(String.valueOf(12), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(13), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(12), 0);
            }
            jSONObject.put(String.valueOf(13), 0);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: c */
    public final void m13881c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C4863a.m13868a(this.f13784c, jSONObject2, "s", 1, 1, jSONObject2.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0))) {
                String strM13725c = C4848d.m13707a().m13725c("sl");
                if (TextUtils.isEmpty(strM13725c)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else if (TextUtils.isEmpty(strM13725c)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else {
                    jSONObject.put(String.valueOf(57), C4520c.m12052a(strM13725c));
                }
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    public C4864b(Context context) {
        this.f13784c = context;
        this.f13783b = C4865c.m13882a(context);
    }

    /* renamed from: a */
    public final JSONObject m13872a(Context context, JSONObject jSONObject, int i9, int i10) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            int i11 = 1;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (i11 < i9) {
                    i11++;
                } else {
                    if (i11 >= i9 + i10) {
                        break;
                    }
                    i11++;
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString)) {
                        PackageInfo packageInfoM12042a = C4517c.m12042a(context, strOptString, 0);
                        JSONObject jSONObject3 = new JSONObject();
                        if (packageInfoM12042a == null) {
                            jSONObject3.put("0", -1);
                            jSONObject3.put("1", "");
                            jSONObject3.put("2", 0);
                            jSONObject3.put("3", 0);
                        } else {
                            jSONObject3.put("0", 0);
                            jSONObject3.put("1", packageInfoM12042a.versionName);
                            jSONObject3.put("2", packageInfoM12042a.firstInstallTime);
                            jSONObject3.put("3", packageInfoM12042a.lastUpdateTime);
                        }
                        jSONObject2.put(next, jSONObject3);
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public final JSONObject m13873a(JSONObject jSONObject, int i9, int i10) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            int i11 = 1;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (i11 < i9) {
                    i11++;
                } else {
                    if (i11 >= i9 + i10) {
                        break;
                    }
                    i11++;
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject2.put(next, new JSONObject(this.f13783b.m13885a(strOptString)));
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public final void m13874a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        PackageInfo packageInfoM12042a;
        try {
            if (!C4863a.m13868a(this.f13784c, jSONObject2, "1", 0, 1, jSONObject2.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0)) || (packageInfoM12042a = C4517c.m12042a(context, C4848d.m13707a().m13710a(context), 0)) == null) {
                jSONObject.put(String.valueOf(20), 0);
            } else {
                jSONObject.put(String.valueOf(20), packageInfoM12042a.firstInstallTime);
            }
            m13877a(jSONObject, 52, this.f13783b.m13891d());
            jSONObject.put(String.valueOf(54), this.f13783b.m13889c());
            m13877a(jSONObject, 58, this.f13783b.m13887b());
            String[] strArrM13869a = C4863a.m13869a(this.f13783b.m13888b("/proc/cpuinfo"));
            m13877a(jSONObject, 60, strArrM13869a[0]);
            m13877a(jSONObject, 61, strArrM13869a[1]);
            jSONObject.put(String.valueOf(62), C4860d.m13854c());
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13875a(Context context, JSONObject jSONObject, boolean z9) {
        String strM13800r;
        int iOptInt;
        int iM13808z;
        int i9;
        try {
            JSONObject jSONObject2 = new JSONObject(C4851e.m13737e().m13791k());
            int i10 = 20;
            if (z9) {
                strM13800r = jSONObject2.optString(AiChannelData.channel_translation);
                iOptInt = jSONObject2.optInt("x", 20);
                iM13808z = C4851e.m13737e().m13738A();
                i9 = 22;
            } else {
                strM13800r = C4851e.m13737e().m13800r();
                iOptInt = jSONObject2.optInt("y", 20);
                iM13808z = C4851e.m13737e().m13808z();
                i9 = 21;
            }
            String strM13892d = strM13800r;
            int i11 = iM13808z;
            if (iOptInt <= 20 && iOptInt != 0) {
                i10 = iOptInt;
            }
            if (C4863a.m13868a(this.f13784c, jSONObject2, "", 0, 1, jSONObject2.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0))) {
                if (!TextUtils.isEmpty(strM13892d)) {
                    strM13892d = this.f13783b.m13892d(strM13892d);
                }
                if (TextUtils.isEmpty(strM13892d)) {
                    jSONObject.put(String.valueOf(i9), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM13892d);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairM13866a = C4863a.m13866a(i11, length, i10);
                int iIntValue = ((Integer) pairM13866a.first).intValue();
                int iIntValue2 = ((Integer) pairM13866a.second).intValue();
                jSONObject.put(String.valueOf(i9), m13872a(context, jSONObject3, iIntValue, iIntValue2));
                int i12 = iIntValue + iIntValue2;
                if (i12 <= length) {
                    length = i12;
                }
                if (z9) {
                    C4851e.m13737e().m13782h(length);
                } else {
                    C4851e.m13737e().m13777g(length);
                }
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13876a(JSONObject jSONObject) {
        try {
            m13877a(jSONObject, 3, this.f13783b.m13895f());
            m13877a(jSONObject, 4, C4848d.m13707a().m13725c("mod"));
            m13877a(jSONObject, 5, this.f13783b.m13900k());
            m13877a(jSONObject, 6, this.f13783b.m13899j());
            m13877a(jSONObject, 7, this.f13783b.m13898i());
            m13877a(jSONObject, 8, this.f13783b.m13897h());
            m13877a(jSONObject, 9, this.f13783b.m13896g());
            m13877a(jSONObject, 50, this.f13783b.m13890c("ro.build.fingerprint"));
            m13877a(jSONObject, 53, C4848d.m13707a().m13725c("arv"));
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13877a(JSONObject jSONObject, int i9, String str) {
        try {
            String strValueOf = String.valueOf(i9);
            if (str == null) {
                str = "";
            }
            jSONObject.put(strValueOf, str);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13878a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C4863a.m13868a(this.f13784c, jSONObject2, "2", 0, 1, jSONObject2.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0))) {
                String[] strArrSplit = this.f13783b.m13894e(Environment.getExternalStorageDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(10), 0);
                } else {
                    jSONObject.put(String.valueOf(10), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(11), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(10), 0);
            }
            jSONObject.put(String.valueOf(11), 0);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13879a(JSONObject jSONObject, boolean z9) {
        boolean zM13868a;
        String strM13801s;
        int iOptInt;
        int iM13739a;
        int i9;
        try {
            JSONObject jSONObject2 = new JSONObject(C4851e.m13737e().m13791k());
            int iOptInt2 = jSONObject2.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0);
            int i10 = 20;
            if (z9) {
                zM13868a = C4863a.m13868a(this.f13784c, jSONObject2, "", 0, 1, iOptInt2);
                strM13801s = jSONObject2.optString("10");
                iOptInt = jSONObject2.optInt("u", 20);
                iM13739a = C4851e.m13737e().m13748b();
                i9 = 59;
            } else {
                zM13868a = C4863a.m13868a(this.f13784c, jSONObject2, "", 0, 1, iOptInt2);
                strM13801s = C4851e.m13737e().m13801s();
                iOptInt = jSONObject2.optInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, 20);
                iM13739a = C4851e.m13737e().m13739a();
                i9 = 56;
            }
            if (iOptInt <= 20 && iOptInt != 0) {
                i10 = iOptInt;
            }
            if (zM13868a) {
                if (!TextUtils.isEmpty(strM13801s)) {
                    strM13801s = this.f13783b.m13892d(strM13801s);
                }
                if (TextUtils.isEmpty(strM13801s)) {
                    jSONObject.put(String.valueOf(i9), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM13801s);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairM13866a = C4863a.m13866a(iM13739a, length, i10);
                int iIntValue = ((Integer) pairM13866a.first).intValue();
                int iIntValue2 = ((Integer) pairM13866a.second).intValue();
                jSONObject.put(String.valueOf(i9), m13873a(jSONObject3, iIntValue, iIntValue2));
                int i11 = iIntValue + iIntValue2;
                if (i11 <= length) {
                    length = i11;
                }
                if (z9) {
                    C4851e.m13737e().m13789j(length);
                } else {
                    C4851e.m13737e().m13786i(length);
                }
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }
}
