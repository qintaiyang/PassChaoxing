package com.baidu.mshield.p129rp.p130b;

import com.baidu.geofence.GeoFence;
import com.baidu.mshield.utility.C4538a;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.rp.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4529a {

    /* renamed from: a */
    public String f12573a;

    /* renamed from: b */
    public String f12574b;

    /* renamed from: c */
    public String f12575c;

    /* renamed from: d */
    public String f12576d;

    /* renamed from: e */
    public String f12577e;

    /* renamed from: a */
    public static String m12092a(C4529a c4529a) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", c4529a.f12573a);
            jSONObject.put("1", c4529a.f12575c);
            jSONObject.put("2", c4529a.f12576d);
            jSONObject.put("3", c4529a.f12577e);
            jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, c4529a.f12574b);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
        return jSONObject.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        C4529a c4529a = (C4529a) obj;
        String str = this.f12576d;
        if (str == null) {
            if (c4529a.f12576d != null) {
                return false;
            }
        } else if (!str.equals(c4529a.f12576d)) {
            return false;
        }
        String str2 = this.f12577e;
        if (str2 == null) {
            if (c4529a.f12577e != null) {
                return false;
            }
        } else if (!str2.equals(c4529a.f12577e)) {
            return false;
        }
        String str3 = this.f12574b;
        if (str3 == null) {
            if (c4529a.f12574b != null) {
                return false;
            }
        } else if (!str3.equals(c4529a.f12574b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        try {
            String str = this.f12576d;
            int iHashCode2 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f12577e;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f12574b;
            if (str3 != null) {
                iHashCode = str3.hashCode();
            }
            return iHashCode3 + iHashCode;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return 0;
        }
    }

    /* renamed from: a */
    public static C4529a m12091a(String str) {
        C4529a c4529a = new C4529a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4529a.f12573a = jSONObject.optString("0");
            c4529a.f12575c = jSONObject.optString("1");
            c4529a.f12576d = jSONObject.optString("2");
            c4529a.f12577e = jSONObject.optString("3");
            c4529a.f12574b = jSONObject.optString(GeoFence.BUNDLE_KEY_LOCERRORCODE);
            return c4529a;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return null;
        }
    }
}
