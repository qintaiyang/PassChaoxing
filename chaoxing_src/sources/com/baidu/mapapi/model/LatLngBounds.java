package com.baidu.mapapi.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LatLngBounds implements Parcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new C4889a();

    /* renamed from: a */
    private LatLng f13365a;
    public final LatLng northeast;
    public final LatLng southwest;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        /* renamed from: a */
        private double f13366a;

        /* renamed from: b */
        private double f13367b;

        /* renamed from: c */
        private double f13368c;

        /* renamed from: d */
        private double f13369d;

        /* renamed from: e */
        private double f13370e;

        /* renamed from: f */
        private double f13371f;

        /* renamed from: g */
        private boolean f13372g = true;

        public Builder include(LatLng latLng) {
            if (latLng == null) {
                return this;
            }
            if (this.f13372g) {
                this.f13372g = false;
                double d11 = latLng.longitude;
                if (d11 >= 0.0d) {
                    this.f13368c = d11;
                    this.f13369d = d11;
                } else {
                    this.f13371f = d11;
                    this.f13370e = d11;
                }
                double d12 = latLng.latitude;
                this.f13366a = d12;
                this.f13367b = d12;
            }
            m14568a(latLng);
            return this;
        }

        /* renamed from: a */
        private void m14568a(LatLng latLng) {
            if (latLng == null) {
                return;
            }
            double d11 = latLng.latitude;
            double d12 = latLng.longitude;
            if (d11 < this.f13366a) {
                this.f13366a = d11;
            }
            if (d11 > this.f13367b) {
                this.f13367b = d11;
            }
            if (d12 < 0.0d) {
                if (d12 < this.f13371f) {
                    this.f13371f = d12;
                }
                if (d12 > this.f13370e) {
                    this.f13370e = d12;
                    return;
                }
                return;
            }
            if (d12 < this.f13368c) {
                this.f13368c = d12;
            }
            if (d12 > this.f13369d) {
                this.f13369d = d12;
                if (this.f13368c == 0.0d) {
                    this.f13368c = d12;
                }
            }
            if (d12 == 0.0d) {
                this.f13370e = d12;
            }
        }

        public LatLngBounds build() {
            double d11 = this.f13370e;
            if (d11 != 0.0d || this.f13371f != 0.0d) {
                double d12 = this.f13369d;
                if (d12 == 0.0d && this.f13368c == 0.0d) {
                    this.f13369d = d11;
                    this.f13368c = this.f13371f;
                } else {
                    double d13 = this.f13371f + 360.0d;
                    this.f13368c = d13;
                    if (d13 > d12) {
                        this.f13369d = d13;
                        this.f13368c = d12;
                    }
                }
            }
            double d14 = this.f13369d;
            if (d14 > 180.0d) {
                double d15 = d14 - 360.0d;
                this.f13369d = d15;
                double d16 = this.f13368c;
                if (d15 < d16) {
                    this.f13369d = d16;
                    this.f13368c = d15;
                }
            }
            return new LatLngBounds(new LatLng(this.f13367b, this.f13369d), new LatLng(this.f13366a, this.f13368c));
        }

        public Builder include(List<LatLng> list) {
            if (list != null && list.size() != 0) {
                if (list.get(0) != null && this.f13372g) {
                    this.f13372g = false;
                    if (list.get(0).longitude >= 0.0d) {
                        double d11 = list.get(0).longitude;
                        this.f13368c = d11;
                        this.f13369d = d11;
                    } else {
                        double d12 = list.get(0).longitude;
                        this.f13371f = d12;
                        this.f13370e = d12;
                    }
                    double d13 = list.get(0).latitude;
                    this.f13366a = d13;
                    this.f13367b = d13;
                }
                Iterator<LatLng> it = list.iterator();
                while (it.hasNext()) {
                    m14568a(it.next());
                }
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.model.LatLngBounds$a */
    public static class C4889a implements Parcelable.Creator<LatLngBounds> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LatLngBounds createFromParcel(Parcel parcel) {
            return new LatLngBounds(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LatLngBounds[] newArray(int i11) {
            return new LatLngBounds[i11];
        }
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        this.northeast = latLng;
        this.southwest = latLng2;
    }

    public boolean contains(LatLng latLng) {
        if (latLng == null) {
            return false;
        }
        LatLng latLng2 = this.southwest;
        double d11 = latLng2.latitude;
        LatLng latLng3 = this.northeast;
        double d12 = latLng3.latitude;
        double d13 = latLng2.longitude;
        double d14 = latLng3.longitude;
        double d15 = latLng.latitude;
        double d16 = latLng.longitude;
        return d15 >= d11 && d15 <= d12 && d16 >= d13 && d16 <= d14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLng getCenter() {
        LatLng latLng = this.f13365a;
        if (latLng != null) {
            return latLng;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.southwest);
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(((geoPointLl2mc.getLatitudeE6() - geoPointLl2mc2.getLatitudeE6()) / 2.0d) + geoPointLl2mc2.getLatitudeE6(), ((geoPointLl2mc.getLongitudeE6() - geoPointLl2mc2.getLongitudeE6()) / 2.0d) + geoPointLl2mc2.getLongitudeE6()));
        this.f13365a = latLngMc2ll;
        return latLngMc2ll;
    }

    public void setCenter(LatLng latLng) {
        this.f13365a = latLng;
    }

    public String toString() {
        return "southwest: " + this.southwest.latitude + ", " + this.southwest.longitude + "\nnortheast: " + this.northeast.latitude + ", " + this.northeast.longitude;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.northeast, i11);
        parcel.writeParcelable(this.southwest, i11);
    }

    public LatLngBounds(Parcel parcel) {
        this.northeast = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.southwest = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
    }
}
