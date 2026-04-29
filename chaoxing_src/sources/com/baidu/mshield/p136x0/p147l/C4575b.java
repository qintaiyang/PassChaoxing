package com.baidu.mshield.p136x0.p147l;

import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p136x0.p138d.C4555d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.l.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4575b {

    /* renamed from: a */
    public String f12721a;

    /* renamed from: b */
    public String f12722b;

    /* renamed from: c */
    public String f12723c;

    /* renamed from: d */
    public String f12724d;

    /* renamed from: e */
    public String f12725e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        C4575b c4575b = (C4575b) obj;
        String str = this.f12724d;
        if (str == null) {
            if (c4575b.f12724d != null) {
                return false;
            }
        } else if (!str.equals(c4575b.f12724d)) {
            return false;
        }
        String str2 = this.f12725e;
        if (str2 == null) {
            if (c4575b.f12725e != null) {
                return false;
            }
        } else if (!str2.equals(c4575b.f12725e)) {
            return false;
        }
        String str3 = this.f12722b;
        if (str3 == null) {
            if (c4575b.f12722b != null) {
                return false;
            }
        } else if (!str3.equals(c4575b.f12722b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        try {
            String str = this.f12724d;
            int iHashCode2 = 0;
            int iHashCode3 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f12725e;
            iHashCode = (str2 == null ? 0 : str2.hashCode()) + iHashCode3;
            int i9 = iHashCode * 31;
            String str3 = this.f12722b;
            if (str3 != null) {
                iHashCode2 = str3.hashCode();
            }
            return i9 + iHashCode2;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return iHashCode;
        }
    }

    /* renamed from: a */
    public static C4575b m12462a(String str) {
        C4575b c4575b = new C4575b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4575b.f12721a = jSONObject.optString("0");
            c4575b.f12723c = jSONObject.optString("1");
            c4575b.f12724d = jSONObject.optString("2");
            c4575b.f12725e = jSONObject.optString("3");
            c4575b.f12722b = jSONObject.optString(GeoFence.BUNDLE_KEY_LOCERRORCODE);
            return c4575b;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return null;
        }
    }
}
