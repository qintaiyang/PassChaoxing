package com.baidu.location.indoor;

import org.json.JSONObject;

/* renamed from: com.baidu.location.indoor.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4818l {

    /* renamed from: a */
    private String f12218a;

    /* renamed from: b */
    private int f12219b;

    /* renamed from: c */
    private int f12220c;

    /* renamed from: com.baidu.location.indoor.l$a */
    public enum a {
        UNKNOWN(0),
        NORMAL(1);


        /* renamed from: c */
        private int f12224c;

        /* renamed from: a */
        public int m14136a() {
            return this.f12224c;
        }

        a(int i11) {
            this.f12224c = i11;
        }
    }

    public C4818l(JSONObject jSONObject) {
        this.f12218a = "";
        this.f12219b = 0;
        this.f12220c = 0;
        try {
            if (jSONObject.has("rect_type")) {
                int iOptInt = jSONObject.optInt("rect_type");
                a aVar = a.NORMAL;
                if ((iOptInt & aVar.m14136a()) == aVar.m14136a()) {
                    this.f12220c = 1;
                } else {
                    this.f12220c = 0;
                }
            }
            if (jSONObject.has("is_support_poi_data")) {
                this.f12219b = jSONObject.optInt("is_support_poi_data");
            }
            if (jSONObject.has("city_code")) {
                this.f12218a = jSONObject.optString("city_code");
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "OutdoorParkingArea{cityCode='" + this.f12218a + "', isSupportPoiData=" + this.f12219b + ", isOutdoorParkingRect=" + this.f12220c + '}';
    }
}
