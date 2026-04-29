package com.baidu.location.indoor;

import android.location.Location;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.baidu.location.indoor.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4815i {

    /* renamed from: a */
    private List<Location> f12197a;

    /* renamed from: b */
    private String f12198b;

    /* renamed from: c */
    private Location f12199c = null;

    /* renamed from: a */
    public String m14117a() {
        return this.f12198b;
    }

    /* renamed from: a */
    private void m14116a(Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        if (this.f12197a == null) {
            this.f12197a = new ArrayList();
        }
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i11 = 0; i11 < locationArr.length; i11++) {
            latitude += locationArr[i11].getLatitude();
            longitude += locationArr[i11].getLongitude();
            this.f12197a.add(locationArr[i11]);
        }
        if (this.f12199c == null) {
            Location location = new Location("gps");
            this.f12199c = location;
            location.setLatitude(latitude / locationArr.length);
            this.f12199c.setLongitude(longitude / locationArr.length);
        }
    }

    public C4815i(String str, Location[] locationArr) {
        if (locationArr != null && locationArr.length > 0) {
            m14116a(locationArr);
            this.f12198b = str;
        }
    }
}
