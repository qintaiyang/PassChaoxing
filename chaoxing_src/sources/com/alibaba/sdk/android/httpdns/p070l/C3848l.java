package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p180d2.C5694c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3848l {

    /* renamed from: a */
    private final int f7573a;

    /* renamed from: a */
    private final String f7574a;

    /* renamed from: a */
    private final String[] f7575a;

    /* renamed from: b */
    private final String f7576b;

    /* renamed from: b */
    private final String[] f7577b;

    /* renamed from: c */
    private final String f7578c;

    /* renamed from: a */
    public int m8339a() {
        return this.f7573a;
    }

    /* renamed from: b */
    public String m8342b() {
        return this.f7578c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3848l c3848l = (C3848l) obj;
            if (this.f7573a == c3848l.f7573a && this.f7574a.equals(c3848l.f7574a) && Arrays.equals(this.f7575a, c3848l.f7575a) && Arrays.equals(this.f7577b, c3848l.f7577b) && CommonUtil.equals(this.f7576b, c3848l.f7576b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C3848l m8337a(String str, int i9) {
        return new C3848l(str, null, null, i9, null, null);
    }

    /* renamed from: b */
    public String[] m8343b() {
        return this.f7577b;
    }

    public int hashCode() {
        return (((Arrays.hashCode(new Object[]{this.f7574a, Integer.valueOf(this.f7573a), this.f7576b}) * 31) + Arrays.hashCode(this.f7575a)) * 31) + Arrays.hashCode(this.f7577b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("host: " + this.f7574a + " ip cnt: " + this.f7575a.length + " ttl: " + this.f7573a);
        for (String str : this.f7575a) {
            sb.append("\n ip: ");
            sb.append(str);
        }
        sb.append("\n ipv6 cnt: ");
        sb.append(this.f7577b.length);
        for (String str2 : this.f7577b) {
            sb.append("\n ipv6: ");
            sb.append(str2);
        }
        sb.append("\n extra: ");
        sb.append(this.f7576b);
        return sb.toString();
    }

    public C3848l(String str, String[] strArr, String[] strArr2, int i9, String str2, String str3) {
        this.f7574a = str;
        if (strArr != null) {
            this.f7575a = strArr;
        } else {
            this.f7575a = new String[0];
        }
        if (strArr2 != null) {
            this.f7577b = strArr2;
        } else {
            this.f7577b = new String[0];
        }
        if (i9 > 0) {
            this.f7573a = i9;
        } else {
            this.f7573a = 60;
        }
        this.f7576b = str2;
        this.f7578c = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3848l m8338a(String str, String str2) throws JSONException {
        String[] strArr;
        String[] strArr2;
        JSONObject jSONObject = new JSONObject(str2);
        String string = jSONObject.getString(C5694c.f17705f);
        String string2 = null;
        try {
            if (jSONObject.has("ips")) {
                JSONArray jSONArray = jSONObject.getJSONArray("ips");
                int length = jSONArray.length();
                strArr2 = new String[length];
                for (int i9 = 0; i9 < length; i9++) {
                    try {
                        strArr2[i9] = jSONArray.getString(i9);
                    } catch (Exception e10) {
                        e = e10;
                        strArr = null;
                        e.printStackTrace();
                        return new C3848l(string, strArr2, strArr, jSONObject.getInt("ttl"), string2, str);
                    }
                }
            } else {
                strArr2 = null;
            }
            if (jSONObject.has("ipsv6")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("ipsv6");
                if (jSONArray2.length() != 0) {
                    strArr = new String[jSONArray2.length()];
                    for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                        try {
                            strArr[i10] = jSONArray2.getString(i10);
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            return new C3848l(string, strArr2, strArr, jSONObject.getInt("ttl"), string2, str);
                        }
                    }
                } else {
                    strArr = null;
                }
                if (jSONObject.has("extra")) {
                    string2 = jSONObject.getString("extra");
                }
            }
        } catch (Exception e12) {
            e = e12;
            strArr = null;
            strArr2 = null;
        }
        return new C3848l(string, strArr2, strArr, jSONObject.getInt("ttl"), string2, str);
    }

    /* renamed from: a */
    public String m8340a() {
        return this.f7576b;
    }

    /* renamed from: a */
    public String[] m8341a() {
        return this.f7575a;
    }
}
