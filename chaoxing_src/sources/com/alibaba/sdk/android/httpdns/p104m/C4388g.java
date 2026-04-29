package com.alibaba.sdk.android.httpdns.p104m;

import com.alibaba.sdk.android.httpdns.p099h.C4334a;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4388g {

    /* renamed from: a */
    private C4334a f9393a;

    /* renamed from: a */
    private final boolean f9394a;

    /* renamed from: a */
    private int[] f9395a;

    /* renamed from: a */
    private String[] f9396a;

    /* renamed from: b */
    private int[] f9397b;

    /* renamed from: b */
    private String[] f9398b;

    /* renamed from: a */
    public C4334a m11693a() {
        return this.f9393a;
    }

    /* renamed from: b */
    public int[] m11697b() {
        return this.f9395a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4388g c4388g = (C4388g) obj;
            if (this.f9394a == c4388g.f9394a && Arrays.equals(this.f9396a, c4388g.f9396a) && Arrays.equals(this.f9398b, c4388g.f9398b) && Arrays.equals(this.f9395a, c4388g.f9395a) && Arrays.equals(this.f9397b, c4388g.f9397b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C4388g m11692a(String str) throws JSONException {
        String[] strArr;
        String[] strArr2;
        int[] iArr;
        int[] iArr2;
        JSONObject jSONObject = new JSONObject(str);
        boolean zEquals = jSONObject.has("service_status") ? true ^ jSONObject.optString("service_status").equals("disable") : true;
        if (jSONObject.has("service_ip")) {
            JSONArray jSONArray = jSONObject.getJSONArray("service_ip");
            int length = jSONArray.length();
            strArr = new String[length];
            for (int i11 = 0; i11 < length; i11++) {
                strArr[i11] = jSONArray.getString(i11);
            }
        } else {
            strArr = null;
        }
        if (jSONObject.has("service_ipv6")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("service_ipv6");
            int length2 = jSONArray2.length();
            strArr2 = new String[length2];
            for (int i12 = 0; i12 < length2; i12++) {
                strArr2[i12] = jSONArray2.getString(i12);
            }
        } else {
            strArr2 = null;
        }
        if (jSONObject.has("service_ip_port")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("service_ip_port");
            int length3 = jSONArray3.length();
            iArr = new int[length3];
            for (int i13 = 0; i13 < length3; i13++) {
                iArr[i13] = jSONArray3.optInt(i13);
            }
        } else {
            iArr = null;
        }
        if (jSONObject.has("service_ipv6_port")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("service_ipv6_port");
            int length4 = jSONArray4.length();
            iArr2 = new int[length4];
            for (int i14 = 0; i14 < length4; i14++) {
                iArr2[i14] = jSONArray4.optInt(i14);
            }
        } else {
            iArr2 = null;
        }
        return new C4388g(zEquals, strArr, strArr2, iArr, iArr2, jSONObject.has("statistics") ? C4334a.m11473a(jSONObject.optJSONObject("statistics")) : null);
    }

    /* renamed from: b */
    public String[] m11698b() {
        return this.f9398b;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(new Object[]{Boolean.valueOf(this.f9394a)}) * 31) + Arrays.hashCode(this.f9396a)) * 31) + Arrays.hashCode(this.f9398b)) * 31) + Arrays.hashCode(this.f9395a)) * 31) + Arrays.hashCode(this.f9397b);
    }

    public String toString() {
        return "UpdateServerResponse{enable=" + this.f9394a + ", serverIps=" + Arrays.toString(this.f9396a) + ", serverIpv6s=" + Arrays.toString(this.f9398b) + ", serverPorts=" + Arrays.toString(this.f9395a) + ", serverIpv6Ports=" + Arrays.toString(this.f9397b) + '}';
    }

    public C4388g(boolean z11, String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, C4334a c4334a) {
        this.f9394a = z11;
        this.f9396a = strArr;
        this.f9398b = strArr2;
        this.f9395a = iArr;
        this.f9397b = iArr2;
        this.f9393a = c4334a;
    }

    /* renamed from: a */
    public boolean m11694a() {
        return this.f9394a;
    }

    /* renamed from: a */
    public int[] m11695a() {
        return this.f9397b;
    }

    /* renamed from: a */
    public String[] m11696a() {
        return this.f9396a;
    }
}
