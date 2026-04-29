package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4374l {

    /* renamed from: a */
    private final int f9300a;

    /* renamed from: a */
    private final String f9301a;

    /* renamed from: a */
    private final String[] f9302a;

    /* renamed from: b */
    private final String f9303b;

    /* renamed from: b */
    private final String[] f9304b;

    /* renamed from: c */
    private final String f9305c;

    /* renamed from: a */
    public int m11621a() {
        return this.f9300a;
    }

    /* renamed from: b */
    public String m11624b() {
        return this.f9305c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4374l c4374l = (C4374l) obj;
            if (this.f9300a == c4374l.f9300a && this.f9301a.equals(c4374l.f9301a) && Arrays.equals(this.f9302a, c4374l.f9302a) && Arrays.equals(this.f9304b, c4374l.f9304b) && CommonUtil.equals(this.f9303b, c4374l.f9303b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C4374l m11619a(String str, int i11) {
        return new C4374l(str, null, null, i11, null, null);
    }

    /* renamed from: b */
    public String[] m11625b() {
        return this.f9304b;
    }

    public int hashCode() {
        return (((Arrays.hashCode(new Object[]{this.f9301a, Integer.valueOf(this.f9300a), this.f9303b}) * 31) + Arrays.hashCode(this.f9302a)) * 31) + Arrays.hashCode(this.f9304b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("host: " + this.f9301a + " ip cnt: " + this.f9302a.length + " ttl: " + this.f9300a);
        for (String str : this.f9302a) {
            sb2.append("\n ip: ");
            sb2.append(str);
        }
        sb2.append("\n ipv6 cnt: ");
        sb2.append(this.f9304b.length);
        for (String str2 : this.f9304b) {
            sb2.append("\n ipv6: ");
            sb2.append(str2);
        }
        sb2.append("\n extra: ");
        sb2.append(this.f9303b);
        return sb2.toString();
    }

    public C4374l(String str, String[] strArr, String[] strArr2, int i11, String str2, String str3) {
        this.f9301a = str;
        if (strArr != null) {
            this.f9302a = strArr;
        } else {
            this.f9302a = new String[0];
        }
        if (strArr2 != null) {
            this.f9304b = strArr2;
        } else {
            this.f9304b = new String[0];
        }
        if (i11 > 0) {
            this.f9300a = i11;
        } else {
            this.f9300a = 60;
        }
        this.f9303b = str2;
        this.f9305c = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4374l m11620a(String str, String str2) throws JSONException {
        String[] strArr;
        String[] strArr2;
        JSONObject jSONObject = new JSONObject(str2);
        String string = jSONObject.getString("host");
        String string2 = null;
        try {
            if (jSONObject.has("ips")) {
                JSONArray jSONArray = jSONObject.getJSONArray("ips");
                int length = jSONArray.length();
                strArr2 = new String[length];
                for (int i11 = 0; i11 < length; i11++) {
                    try {
                        strArr2[i11] = jSONArray.getString(i11);
                    } catch (Exception e11) {
                        e = e11;
                        strArr = null;
                        e.printStackTrace();
                        return new C4374l(string, strArr2, strArr, jSONObject.getInt(RemoteMessageConst.TTL), string2, str);
                    }
                }
            } else {
                strArr2 = null;
            }
            if (jSONObject.has("ipsv6")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("ipsv6");
                if (jSONArray2.length() != 0) {
                    strArr = new String[jSONArray2.length()];
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        try {
                            strArr[i12] = jSONArray2.getString(i12);
                        } catch (Exception e12) {
                            e = e12;
                            e.printStackTrace();
                            return new C4374l(string, strArr2, strArr, jSONObject.getInt(RemoteMessageConst.TTL), string2, str);
                        }
                    }
                } else {
                    strArr = null;
                }
                if (jSONObject.has(PushConstants.EXTRA)) {
                    string2 = jSONObject.getString(PushConstants.EXTRA);
                }
            }
        } catch (Exception e13) {
            e = e13;
            strArr = null;
            strArr2 = null;
        }
        return new C4374l(string, strArr2, strArr, jSONObject.getInt(RemoteMessageConst.TTL), string2, str);
    }

    /* renamed from: a */
    public String m11622a() {
        return this.f9303b;
    }

    /* renamed from: a */
    public String[] m11623a() {
        return this.f9302a;
    }
}
