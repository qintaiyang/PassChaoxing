package com.baidu.platform.comapi.basestruct;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GeoPoint {

    /* renamed from: a */
    private double f14602a;

    /* renamed from: b */
    private double f14603b;

    public GeoPoint(int i11, int i12) {
        this.f14602a = i11;
        this.f14603b = i12;
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            GeoPoint geoPoint = (GeoPoint) obj;
            if (Math.abs(this.f14602a - geoPoint.f14602a) <= 1.0E-6d && Math.abs(this.f14603b - geoPoint.f14603b) <= 1.0E-6d) {
                return true;
            }
        }
        return false;
    }

    public void setLatitude(double d11) {
        this.f14602a = d11;
    }

    public void setLongitude(double d11) {
        this.f14603b = d11;
    }

    public double getLatitude() {
        return this.f14602a;
    }

    public double getLatitudeE6() {
        return this.f14602a;
    }

    public double getLongitude() {
        return this.f14603b;
    }

    public double getLongitudeE6() {
        return this.f14603b;
    }

    public void setLatitude(int i11) {
        this.f14602a = i11;
    }

    public void setLatitudeE6(double d11) {
        this.f14602a = d11;
    }

    public void setLongitude(int i11) {
        this.f14603b = i11;
    }

    public void setLongitudeE6(double d11) {
        this.f14603b = d11;
    }

    public String toString() {
        return "GeoPoint: Latitude: " + this.f14602a + ", Longitude: " + this.f14603b;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public GeoPoint(double d11, double d12) {
        this.f14602a = d11;
        this.f14603b = d12;
    }
}
