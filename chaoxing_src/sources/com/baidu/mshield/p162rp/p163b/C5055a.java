package com.baidu.mshield.p162rp.p163b;

import com.baidu.mshield.utility.C5064a;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.rp.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5055a {

    /* renamed from: a */
    public String f14300a;

    /* renamed from: b */
    public String f14301b;

    /* renamed from: c */
    public String f14302c;

    /* renamed from: d */
    public String f14303d;

    /* renamed from: e */
    public String f14304e;

    /* renamed from: a */
    public static String m15373a(C5055a c5055a) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", c5055a.f14300a);
            jSONObject.put("1", c5055a.f14302c);
            jSONObject.put("2", c5055a.f14303d);
            jSONObject.put("3", c5055a.f14304e);
            jSONObject.put("4", c5055a.f14301b);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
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
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        C5055a c5055a = (C5055a) obj;
        String str = this.f14303d;
        if (str == null) {
            if (c5055a.f14303d != null) {
                return false;
            }
        } else if (!str.equals(c5055a.f14303d)) {
            return false;
        }
        String str2 = this.f14304e;
        if (str2 == null) {
            if (c5055a.f14304e != null) {
                return false;
            }
        } else if (!str2.equals(c5055a.f14304e)) {
            return false;
        }
        String str3 = this.f14301b;
        if (str3 == null) {
            if (c5055a.f14301b != null) {
                return false;
            }
        } else if (!str3.equals(c5055a.f14301b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        try {
            String str = this.f14303d;
            int iHashCode2 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f14304e;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f14301b;
            if (str3 != null) {
                iHashCode = str3.hashCode();
            }
            return iHashCode3 + iHashCode;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return 0;
        }
    }

    /* renamed from: a */
    public static C5055a m15372a(String str) {
        C5055a c5055a = new C5055a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c5055a.f14300a = jSONObject.optString("0");
            c5055a.f14302c = jSONObject.optString("1");
            c5055a.f14303d = jSONObject.optString("2");
            c5055a.f14304e = jSONObject.optString("3");
            c5055a.f14301b = jSONObject.optString("4");
            return c5055a;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return null;
        }
    }
}
