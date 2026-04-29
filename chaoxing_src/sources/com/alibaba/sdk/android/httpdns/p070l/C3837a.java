package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p180d2.C5694c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3837a {

    /* renamed from: a */
    private String f7527a;

    /* renamed from: a */
    private final ArrayList<a> f7528a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.a$a */
    public static class a {

        /* renamed from: a */
        private final int f7529a;

        /* renamed from: a */
        private final RequestIpType f7530a;

        /* renamed from: a */
        private final String f7531a;

        /* renamed from: a */
        private final String[] f7532a;

        /* renamed from: a */
        public int m8293a() {
            return this.f7529a;
        }

        /* renamed from: a */
        public RequestIpType m8294a() {
            return this.f7530a;
        }

        public a(String str, RequestIpType requestIpType, String[] strArr, int i9) {
            this.f7531a = str;
            this.f7530a = requestIpType;
            this.f7532a = strArr;
            if (i9 <= 0) {
                this.f7529a = 60;
            } else {
                this.f7529a = i9;
            }
        }

        /* renamed from: a */
        public String m8295a() {
            return this.f7531a;
        }

        /* renamed from: a */
        public String[] m8296a() {
            return this.f7532a;
        }
    }

    /* renamed from: a */
    public static C3837a m8289a(String str, String str2) throws JSONException {
        String[] strArr;
        JSONObject jSONObject = new JSONObject(str2);
        if (!jSONObject.has("dns")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("dns");
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
            String string = jSONObject2.getString(C5694c.f17705f);
            int i10 = jSONObject2.getInt("type");
            int i11 = jSONObject2.getInt("ttl");
            if (jSONObject2.has("ips")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("ips");
                int length = jSONArray2.length();
                strArr = new String[length];
                for (int i12 = 0; i12 < length; i12++) {
                    strArr[i12] = jSONArray2.getString(i12);
                }
            } else {
                strArr = null;
            }
            a aVar = i10 == 1 ? new a(string, RequestIpType.v4, strArr, i11) : i10 == 28 ? new a(string, RequestIpType.v6, strArr, i11) : null;
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return new C3837a(arrayList, str);
    }

    /* renamed from: a */
    public static C3837a m8290a(List<String> list, RequestIpType requestIpType, int i9) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            RequestIpType requestIpType2 = RequestIpType.v4;
            if (requestIpType == requestIpType2 || requestIpType == RequestIpType.both) {
                arrayList.add(new a(str, requestIpType2, null, i9));
            }
            RequestIpType requestIpType3 = RequestIpType.v6;
            if (requestIpType == requestIpType3 || requestIpType == RequestIpType.both) {
                arrayList.add(new a(str, requestIpType3, null, i9));
            }
        }
        return new C3837a(arrayList, "");
    }

    public C3837a(ArrayList<a> arrayList, String str) {
        this.f7528a = arrayList;
        this.f7527a = str;
    }

    /* renamed from: a */
    public String m8291a() {
        return this.f7527a;
    }

    /* renamed from: a */
    public List<a> m8292a() {
        return this.f7528a;
    }
}
