package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.utl.BaseMonitor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4363a {

    /* renamed from: a */
    private String f9254a;

    /* renamed from: a */
    private final ArrayList<a> f9255a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.a$a */
    public static class a {

        /* renamed from: a */
        private final int f9256a;

        /* renamed from: a */
        private final RequestIpType f9257a;

        /* renamed from: a */
        private final String f9258a;

        /* renamed from: a */
        private final String[] f9259a;

        /* renamed from: a */
        public int m11575a() {
            return this.f9256a;
        }

        /* renamed from: a */
        public RequestIpType m11576a() {
            return this.f9257a;
        }

        public a(String str, RequestIpType requestIpType, String[] strArr, int i11) {
            this.f9258a = str;
            this.f9257a = requestIpType;
            this.f9259a = strArr;
            if (i11 <= 0) {
                this.f9256a = 60;
            } else {
                this.f9256a = i11;
            }
        }

        /* renamed from: a */
        public String m11577a() {
            return this.f9258a;
        }

        /* renamed from: a */
        public String[] m11578a() {
            return this.f9259a;
        }
    }

    /* renamed from: a */
    public static C4363a m11571a(String str, String str2) throws JSONException {
        String[] strArr;
        JSONObject jSONObject = new JSONObject(str2);
        if (!jSONObject.has(BaseMonitor.COUNT_POINT_DNS)) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(BaseMonitor.COUNT_POINT_DNS);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
            String string = jSONObject2.getString("host");
            int i12 = jSONObject2.getInt("type");
            int i13 = jSONObject2.getInt(RemoteMessageConst.TTL);
            if (jSONObject2.has("ips")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("ips");
                int length = jSONArray2.length();
                strArr = new String[length];
                for (int i14 = 0; i14 < length; i14++) {
                    strArr[i14] = jSONArray2.getString(i14);
                }
            } else {
                strArr = null;
            }
            a aVar = i12 == 1 ? new a(string, RequestIpType.v4, strArr, i13) : i12 == 28 ? new a(string, RequestIpType.v6, strArr, i13) : null;
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return new C4363a(arrayList, str);
    }

    /* renamed from: a */
    public static C4363a m11572a(List<String> list, RequestIpType requestIpType, int i11) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            RequestIpType requestIpType2 = RequestIpType.v4;
            if (requestIpType == requestIpType2 || requestIpType == RequestIpType.both) {
                arrayList.add(new a(str, requestIpType2, null, i11));
            }
            RequestIpType requestIpType3 = RequestIpType.v6;
            if (requestIpType == requestIpType3 || requestIpType == RequestIpType.both) {
                arrayList.add(new a(str, requestIpType3, null, i11));
            }
        }
        return new C4363a(arrayList, "");
    }

    public C4363a(ArrayList<a> arrayList, String str) {
        this.f9255a = arrayList;
        this.f9254a = str;
    }

    /* renamed from: a */
    public String m11573a() {
        return this.f9254a;
    }

    /* renamed from: a */
    public List<a> m11574a() {
        return this.f9255a;
    }
}
