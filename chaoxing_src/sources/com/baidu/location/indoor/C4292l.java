package com.baidu.location.indoor;

import org.json.JSONObject;

/* renamed from: com.baidu.location.indoor.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4292l {

    /* renamed from: a */
    private String f10491a;

    /* renamed from: b */
    private int f10492b;

    /* renamed from: c */
    private int f10493c;

    /* renamed from: com.baidu.location.indoor.l$a */
    public enum a {
        UNKNOWN(0),
        NORMAL(1);


        /* renamed from: c */
        private int f10497c;

        /* renamed from: a */
        public int m10855a() {
            return this.f10497c;
        }

        a(int i9) {
            this.f10497c = i9;
        }
    }

    public C4292l(JSONObject jSONObject) {
        this.f10491a = "";
        this.f10492b = 0;
        this.f10493c = 0;
        try {
            if (jSONObject.has("rect_type")) {
                int iOptInt = jSONObject.optInt("rect_type");
                a aVar = a.NORMAL;
                if ((iOptInt & aVar.m10855a()) == aVar.m10855a()) {
                    this.f10493c = 1;
                } else {
                    this.f10493c = 0;
                }
            }
            if (jSONObject.has("is_support_poi_data")) {
                this.f10492b = jSONObject.optInt("is_support_poi_data");
            }
            if (jSONObject.has("city_code")) {
                this.f10491a = jSONObject.optString("city_code");
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "OutdoorParkingArea{cityCode='" + this.f10491a + "', isSupportPoiData=" + this.f10492b + ", isOutdoorParkingRect=" + this.f10493c + '}';
    }
}
