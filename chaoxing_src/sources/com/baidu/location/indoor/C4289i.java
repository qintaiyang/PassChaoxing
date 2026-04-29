package com.baidu.location.indoor;

import android.location.Location;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.baidu.location.indoor.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4289i {

    /* renamed from: a */
    private List<Location> f10470a;

    /* renamed from: b */
    private String f10471b;

    /* renamed from: c */
    private Location f10472c = null;

    /* renamed from: a */
    public String m10836a() {
        return this.f10471b;
    }

    /* renamed from: a */
    private void m10835a(Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        if (this.f10470a == null) {
            this.f10470a = new ArrayList();
        }
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i9 = 0; i9 < locationArr.length; i9++) {
            latitude += locationArr[i9].getLatitude();
            longitude += locationArr[i9].getLongitude();
            this.f10470a.add(locationArr[i9]);
        }
        if (this.f10472c == null) {
            Location location = new Location("gps");
            this.f10472c = location;
            location.setLatitude(latitude / locationArr.length);
            this.f10472c.setLongitude(longitude / locationArr.length);
        }
    }

    public C4289i(String str, Location[] locationArr) {
        if (locationArr != null && locationArr.length > 0) {
            m10835a(locationArr);
            this.f10471b = str;
        }
    }
}
