package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MapStatus implements Parcelable {
    public static final Parcelable.Creator<MapStatus> CREATOR = new C4854a();

    /* renamed from: a */
    private double f12765a;

    /* renamed from: b */
    private double f12766b;
    public final LatLngBounds bound;

    /* renamed from: c */
    C5002s f12767c;
    public final float overlook;
    public final float rotate;
    public final LatLng target;
    public final Point targetScreen;
    public WinRound winRound;
    public final float zoom;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        /* renamed from: a */
        private float f12768a;

        /* renamed from: b */
        private LatLng f12769b;

        /* renamed from: c */
        private float f12770c;

        /* renamed from: d */
        private float f12771d;

        /* renamed from: e */
        private Point f12772e;

        /* renamed from: f */
        private LatLngBounds f12773f;

        /* renamed from: g */
        private double f12774g;

        /* renamed from: h */
        private double f12775h;

        /* renamed from: i */
        private final float f12776i;

        public Builder() {
            this.f12768a = -2.1474836E9f;
            this.f12769b = null;
            this.f12770c = -2.1474836E9f;
            this.f12771d = -2.1474836E9f;
            this.f12772e = null;
            this.f12773f = null;
            this.f12774g = 0.0d;
            this.f12775h = 0.0d;
            this.f12776i = 15.0f;
        }

        /* renamed from: a */
        private float m14406a(float f11) {
            if (15.0f == f11) {
                return 15.5f;
            }
            return f11;
        }

        public MapStatus build() {
            return new MapStatus(this.f12768a, this.f12769b, this.f12770c, this.f12771d, this.f12772e, this.f12773f);
        }

        public Builder overlook(float f11) {
            this.f12770c = f11;
            return this;
        }

        public Builder rotate(float f11) {
            this.f12768a = f11;
            return this;
        }

        public Builder target(LatLng latLng) {
            this.f12769b = latLng;
            return this;
        }

        public Builder targetScreen(Point point) {
            this.f12772e = point;
            return this;
        }

        public Builder zoom(float f11) {
            this.f12771d = m14406a(f11);
            return this;
        }

        public Builder(MapStatus mapStatus) {
            this.f12768a = -2.1474836E9f;
            this.f12769b = null;
            this.f12770c = -2.1474836E9f;
            this.f12771d = -2.1474836E9f;
            this.f12772e = null;
            this.f12773f = null;
            this.f12774g = 0.0d;
            this.f12775h = 0.0d;
            this.f12776i = 15.0f;
            this.f12768a = mapStatus.rotate;
            this.f12769b = mapStatus.target;
            this.f12770c = mapStatus.overlook;
            this.f12771d = mapStatus.zoom;
            this.f12772e = mapStatus.targetScreen;
            this.f12774g = mapStatus.m14403b();
            this.f12775h = mapStatus.m14405c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.MapStatus$a */
    public static class C4854a implements Parcelable.Creator<MapStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MapStatus createFromParcel(Parcel parcel) {
            return new MapStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MapStatus[] newArray(int i11) {
            return new MapStatus[i11];
        }
    }

    public MapStatus(float f11, LatLng latLng, float f12, float f13, Point point, LatLngBounds latLngBounds) {
        this.rotate = f11;
        this.target = latLng;
        this.overlook = f12;
        this.zoom = f13;
        this.targetScreen = point;
        if (latLng != null) {
            this.f12765a = CoordUtil.ll2mc(latLng).getLongitudeE6();
            this.f12766b = CoordUtil.ll2mc(latLng).getLatitudeE6();
        }
        this.bound = latLngBounds;
    }

    /* renamed from: a */
    public static MapStatus m14401a(C5002s c5002s) {
        if (c5002s == null) {
            return null;
        }
        float f11 = c5002s.f14117b;
        double d11 = c5002s.f14120e;
        double d12 = c5002s.f14119d;
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(d11, d12));
        float f12 = c5002s.f14118c;
        float f13 = c5002s.f14116a;
        Point point = new Point(c5002s.f14121f, c5002s.f14122g);
        LatLng latLngMc2ll2 = CoordUtil.mc2ll(new GeoPoint(c5002s.f14126k.f14139e.getDoubleY(), c5002s.f14126k.f14139e.getDoubleX()));
        LatLng latLngMc2ll3 = CoordUtil.mc2ll(new GeoPoint(c5002s.f14126k.f14140f.getDoubleY(), c5002s.f14126k.f14140f.getDoubleX()));
        LatLng latLngMc2ll4 = CoordUtil.mc2ll(new GeoPoint(c5002s.f14126k.f14142h.getDoubleY(), c5002s.f14126k.f14142h.getDoubleX()));
        LatLng latLngMc2ll5 = CoordUtil.mc2ll(new GeoPoint(c5002s.f14126k.f14141g.getDoubleY(), c5002s.f14126k.f14141g.getDoubleX()));
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLngMc2ll2);
        builder.include(latLngMc2ll3);
        builder.include(latLngMc2ll4);
        builder.include(latLngMc2ll5);
        WinRound winRound = c5002s.f14125j;
        LatLngBounds latLngBoundsBuild = builder.build();
        latLngBoundsBuild.setCenter(CoordUtil.mc2ll(new GeoPoint(((c5002s.f14126k.f14141g.getDoubleY() - c5002s.f14126k.f14139e.getDoubleY()) / 2.0d) + c5002s.f14126k.f14139e.getDoubleY(), ((c5002s.f14126k.f14141g.getDoubleX() - c5002s.f14126k.f14139e.getDoubleX()) / 2.0d) + c5002s.f14126k.f14139e.getDoubleX())));
        return new MapStatus(f11, latLngMc2ll, f12, f13, point, c5002s, d12, d11, latLngBoundsBuild, winRound);
    }

    /* renamed from: b */
    public double m14403b() {
        return this.f12765a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: b */
    public C5002s m14404b(C5002s c5002s) {
        if (c5002s == null) {
            return null;
        }
        float f11 = this.rotate;
        if (f11 != -2.1474836E9f) {
            c5002s.f14117b = (int) f11;
        }
        float f12 = this.zoom;
        if (f12 != -2.1474836E9f) {
            c5002s.f14116a = f12;
        }
        float f13 = this.overlook;
        if (f13 != -2.1474836E9f) {
            c5002s.f14118c = (int) f13;
        }
        if (this.target != null) {
            c5002s.f14119d = this.f12765a;
            c5002s.f14120e = this.f12766b;
        }
        Point point = this.targetScreen;
        if (point != null) {
            c5002s.f14121f = point.x;
            c5002s.f14122g = point.y;
        }
        return c5002s;
    }

    /* renamed from: c */
    public double m14405c() {
        return this.f12766b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.target != null) {
            sb2.append("target lat: " + this.target.latitude + "\n");
            sb2.append("target lng: " + this.target.longitude + "\n");
        }
        if (this.targetScreen != null) {
            sb2.append("target screen x: " + this.targetScreen.x + "\n");
            sb2.append("target screen y: " + this.targetScreen.y + "\n");
        }
        sb2.append("zoom: " + this.zoom + "\n");
        sb2.append("rotate: " + this.rotate + "\n");
        sb2.append("overlook: " + this.overlook + "\n");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.rotate);
        parcel.writeParcelable(this.target, i11);
        parcel.writeFloat(this.overlook);
        parcel.writeFloat(this.zoom);
        parcel.writeParcelable(this.targetScreen, i11);
        parcel.writeParcelable(this.bound, i11);
        parcel.writeDouble(this.f12765a);
        parcel.writeDouble(this.f12766b);
    }

    public MapStatus(float f11, LatLng latLng, float f12, float f13, Point point, double d11, double d12, LatLngBounds latLngBounds) {
        this.rotate = f11;
        this.target = latLng;
        this.overlook = f12;
        this.zoom = f13;
        this.targetScreen = point;
        this.f12765a = d11;
        this.f12766b = d12;
        this.bound = latLngBounds;
    }

    public MapStatus(float f11, LatLng latLng, float f12, float f13, Point point, C5002s c5002s, double d11, double d12, LatLngBounds latLngBounds, WinRound winRound) {
        this.rotate = f11;
        this.target = latLng;
        this.overlook = f12;
        this.zoom = f13;
        this.targetScreen = point;
        this.f12767c = c5002s;
        this.f12765a = d11;
        this.f12766b = d12;
        this.bound = latLngBounds;
        this.winRound = winRound;
    }

    public MapStatus(Parcel parcel) {
        this.rotate = parcel.readFloat();
        this.target = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.overlook = parcel.readFloat();
        this.zoom = parcel.readFloat();
        this.targetScreen = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.bound = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
        this.f12765a = parcel.readDouble();
        this.f12766b = parcel.readDouble();
    }

    /* renamed from: a */
    public C5002s m14402a() {
        return m14404b(new C5002s());
    }
}
