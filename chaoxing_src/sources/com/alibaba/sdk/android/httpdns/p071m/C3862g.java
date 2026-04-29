package com.alibaba.sdk.android.httpdns.p071m;

import com.alibaba.sdk.android.httpdns.p066h.C3808a;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3862g {

    /* renamed from: a */
    private C3808a f7666a;

    /* renamed from: a */
    private final boolean f7667a;

    /* renamed from: a */
    private int[] f7668a;

    /* renamed from: a */
    private String[] f7669a;

    /* renamed from: b */
    private int[] f7670b;

    /* renamed from: b */
    private String[] f7671b;

    /* renamed from: a */
    public C3808a m8411a() {
        return this.f7666a;
    }

    /* renamed from: b */
    public int[] m8415b() {
        return this.f7668a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3862g c3862g = (C3862g) obj;
            if (this.f7667a == c3862g.f7667a && Arrays.equals(this.f7669a, c3862g.f7669a) && Arrays.equals(this.f7671b, c3862g.f7671b) && Arrays.equals(this.f7668a, c3862g.f7668a) && Arrays.equals(this.f7670b, c3862g.f7670b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C3862g m8410a(String str) throws JSONException {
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
            for (int i9 = 0; i9 < length; i9++) {
                strArr[i9] = jSONArray.getString(i9);
            }
        } else {
            strArr = null;
        }
        if (jSONObject.has("service_ipv6")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("service_ipv6");
            int length2 = jSONArray2.length();
            strArr2 = new String[length2];
            for (int i10 = 0; i10 < length2; i10++) {
                strArr2[i10] = jSONArray2.getString(i10);
            }
        } else {
            strArr2 = null;
        }
        if (jSONObject.has("service_ip_port")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("service_ip_port");
            int length3 = jSONArray3.length();
            iArr = new int[length3];
            for (int i11 = 0; i11 < length3; i11++) {
                iArr[i11] = jSONArray3.optInt(i11);
            }
        } else {
            iArr = null;
        }
        if (jSONObject.has("service_ipv6_port")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("service_ipv6_port");
            int length4 = jSONArray4.length();
            iArr2 = new int[length4];
            for (int i12 = 0; i12 < length4; i12++) {
                iArr2[i12] = jSONArray4.optInt(i12);
            }
        } else {
            iArr2 = null;
        }
        return new C3862g(zEquals, strArr, strArr2, iArr, iArr2, jSONObject.has("statistics") ? C3808a.m8191a(jSONObject.optJSONObject("statistics")) : null);
    }

    /* renamed from: b */
    public String[] m8416b() {
        return this.f7671b;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(new Object[]{Boolean.valueOf(this.f7667a)}) * 31) + Arrays.hashCode(this.f7669a)) * 31) + Arrays.hashCode(this.f7671b)) * 31) + Arrays.hashCode(this.f7668a)) * 31) + Arrays.hashCode(this.f7670b);
    }

    public String toString() {
        return "UpdateServerResponse{enable=" + this.f7667a + ", serverIps=" + Arrays.toString(this.f7669a) + ", serverIpv6s=" + Arrays.toString(this.f7671b) + ", serverPorts=" + Arrays.toString(this.f7668a) + ", serverIpv6Ports=" + Arrays.toString(this.f7670b) + '}';
    }

    public C3862g(boolean z9, String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, C3808a c3808a) {
        this.f7667a = z9;
        this.f7669a = strArr;
        this.f7671b = strArr2;
        this.f7668a = iArr;
        this.f7670b = iArr2;
        this.f7666a = c3808a;
    }

    /* renamed from: a */
    public boolean m8412a() {
        return this.f7667a;
    }

    /* renamed from: a */
    public int[] m8413a() {
        return this.f7670b;
    }

    /* renamed from: a */
    public String[] m8414a() {
        return this.f7669a;
    }
}
