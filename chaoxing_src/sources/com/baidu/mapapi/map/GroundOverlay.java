package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGround;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class GroundOverlay extends Overlay {

    /* renamed from: g */
    int f12631g;

    /* renamed from: h */
    BitmapDescriptor f12632h;

    /* renamed from: i */
    LatLng f12633i;

    /* renamed from: j */
    double f12634j;

    /* renamed from: k */
    double f12635k;

    /* renamed from: l */
    float f12636l;

    /* renamed from: m */
    float f12637m;

    /* renamed from: n */
    LatLngBounds f12638n;

    /* renamed from: o */
    float f12639o;

    /* renamed from: p */
    private BmGround f12640p;

    /* renamed from: q */
    boolean f12641q = false;

    public void setAnchor(float f11, float f12) {
        if (f11 < 0.0f || f11 > 1.0f || f12 < 0.0f || f12 > 1.0f) {
            return;
        }
        this.f12636l = f11;
        this.f12637m = f12;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmGround bmGround = this.f12640p;
        if (bmGround == null || this.f12971f == null) {
            return;
        }
        bmGround.m16131b(this.f12636l);
        this.f12640p.m16133c(this.f12637m);
        this.f12971f.m16146b();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDimensions(int i11) {
        Bitmap bitmap;
        int height;
        if (i11 > 0) {
            double d11 = i11;
            this.f12634j = d11;
            this.f12635k = 2.147483647E9d;
            BitmapDescriptor bitmapDescriptor = this.f12632h;
            if (bitmapDescriptor != null && (bitmap = bitmapDescriptor.f12540a) != null) {
                height = (int) ((d11 * bitmap.getHeight()) / this.f12632h.f12540a.getWidth());
            }
            if (OverlayUtil.isOverlayUpgrade()) {
                this.listener.mo14302c(this);
                return;
            }
            BmGround bmGround = this.f12640p;
            if (bmGround == null || this.f12971f == null) {
                return;
            }
            bmGround.m16127a(height);
            this.f12640p.m16130b(this.f12634j);
            this.f12971f.m16146b();
            return;
        }
        this.f12634j = 0.0d;
        this.f12635k = 0.0d;
        height = 0;
        if (OverlayUtil.isOverlayUpgrade()) {
        }
    }

    public float getAnchorX() {
        return this.f12636l;
    }

    public float getAnchorY() {
        return this.f12637m;
    }

    public LatLngBounds getBounds() {
        return this.f12638n;
    }

    public double getHeight() {
        return this.f12635k;
    }

    public BitmapDescriptor getImage() {
        return this.f12632h;
    }

    public LatLng getPosition() {
        return this.f12633i;
    }

    public float getTransparency() {
        return this.f12639o;
    }

    public double getWidth() {
        return this.f12634j;
    }

    public boolean isClickable() {
        return this.f12641q;
    }

    public void setClickable(boolean z11) {
        this.f12641q = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmGround bmGround = this.f12640p;
        if (bmGround == null || this.f12971f == null) {
            return;
        }
        bmGround.m16114a(this.f12641q);
        this.f12971f.m16146b();
    }

    public void setImage(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: image can not be null");
        }
        this.f12632h = bitmapDescriptor;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12640p == null || this.f12971f == null) {
            return;
        }
        this.f12640p.m16127a(this.f12632h.f12540a != null ? (int) ((this.f12634j * r5.getHeight()) / this.f12632h.f12540a.getWidth()) : 0);
        this.f12640p.m16129a(new BmBitmapResource(this.f12632h.getBitmap()));
        this.f12971f.m16146b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f12631g = 2;
        this.f12633i = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12640p == null || this.f12971f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12633i);
            this.f12640p.m16128a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f12971f.m16146b();
        }
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bounds can not be null");
        }
        this.f12631g = 1;
        this.f12638n = latLngBounds;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12640p == null || this.f12971f == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12638n.southwest);
        double longitudeE6 = geoPointLl2mc.getLongitudeE6();
        double latitudeE6 = geoPointLl2mc.getLatitudeE6();
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f12638n.northeast);
        double longitudeE62 = geoPointLl2mc2.getLongitudeE6();
        double latitudeE62 = geoPointLl2mc2.getLatitudeE6();
        double d11 = longitudeE62 - longitudeE6;
        this.f12634j = d11;
        double d12 = latitudeE62 - latitudeE6;
        this.f12635k = d12;
        GeoPoint geoPoint = new GeoPoint(latitudeE6 + (d12 / 2.0d), longitudeE6 + (d11 / 2.0d));
        this.f12633i = CoordUtil.mc2ll(geoPoint);
        this.f12636l = 0.5f;
        this.f12637m = 0.5f;
        this.f12640p.m16128a(new C5147b(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6()));
        this.f12640p.m16130b(this.f12634j);
        this.f12640p.m16127a(this.f12635k);
        this.f12640p.m16131b(this.f12636l);
        this.f12640p.m16133c(this.f12637m);
    }

    public void setTransparency(float f11) {
        if (f11 > 1.0f || f11 < 0.0f) {
            return;
        }
        this.f12639o = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmGround bmGround = this.f12640p;
        if (bmGround == null || this.f12971f == null) {
            return;
        }
        bmGround.m16110a(this.f12639o);
        this.f12971f.m16146b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        Bitmap bitmap;
        BmGround bmGround = new BmGround();
        this.f12640p = bmGround;
        bmGround.m16126a(this);
        setDrawItem(this.f12640p);
        super.toDrawItem();
        if (this.f12632h == null) {
            return this.f12640p;
        }
        if (this.f12631g == 1) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12638n.southwest);
            double longitudeE6 = geoPointLl2mc.getLongitudeE6();
            double latitudeE6 = geoPointLl2mc.getLatitudeE6();
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f12638n.northeast);
            double longitudeE62 = geoPointLl2mc2.getLongitudeE6();
            double latitudeE62 = geoPointLl2mc2.getLatitudeE6();
            double d11 = longitudeE62 - longitudeE6;
            this.f12634j = d11;
            double d12 = latitudeE62 - latitudeE6;
            this.f12635k = d12;
            this.f12633i = CoordUtil.mc2ll(new GeoPoint(latitudeE6 + (d12 / 2.0d), longitudeE6 + (d11 / 2.0d)));
            this.f12636l = 0.5f;
            this.f12637m = 0.5f;
        }
        if (this.f12635k == 2.147483647E9d && (bitmap = this.f12632h.f12540a) != null) {
            this.f12635k = (int) ((this.f12634j * bitmap.getHeight()) / this.f12632h.f12540a.getWidth());
        }
        LatLng latLng = this.f12633i;
        if (latLng != null) {
            GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLng);
            this.f12640p.m16128a(new C5147b(geoPointLl2mc3.getLongitudeE6(), geoPointLl2mc3.getLatitudeE6()));
        }
        this.f12640p.m16130b(this.f12634j);
        this.f12640p.m16127a(this.f12635k);
        this.f12640p.m16131b(this.f12636l);
        this.f12640p.m16133c(this.f12637m);
        this.f12640p.m16114a(this.f12641q);
        this.f12640p.m16110a(this.f12639o);
        this.f12640p.m16129a(new BmBitmapResource(this.f12632h.getBitmap()));
        return this.f12640p;
    }

    public GroundOverlay() {
        this.type = EnumC4987d.ground;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        bundle.putBundle("image_info", this.f12632h.m14340a());
        if (this.f12631g == 1) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12638n.southwest);
            double longitudeE6 = geoPointLl2mc.getLongitudeE6();
            double latitudeE6 = geoPointLl2mc.getLatitudeE6();
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f12638n.northeast);
            double longitudeE62 = geoPointLl2mc2.getLongitudeE6();
            double latitudeE62 = geoPointLl2mc2.getLatitudeE6();
            double d11 = longitudeE62 - longitudeE6;
            this.f12634j = d11;
            double d12 = latitudeE62 - latitudeE6;
            this.f12635k = d12;
            this.f12633i = CoordUtil.mc2ll(new GeoPoint(latitudeE6 + (d12 / 2.0d), longitudeE6 + (d11 / 2.0d)));
            this.f12636l = 0.5f;
            this.f12637m = 0.5f;
        }
        double d13 = this.f12634j;
        if (d13 > 0.0d && this.f12635k > 0.0d) {
            bundle.putDouble("x_distance", d13);
            if (this.f12635k == 2.147483647E9d) {
                this.f12635k = (int) ((this.f12634j * this.f12632h.f12540a.getHeight()) / this.f12632h.f12540a.getWidth());
            }
            bundle.putDouble("y_distance", this.f12635k);
            GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.f12633i);
            bundle.putDouble("location_x", geoPointLl2mc3.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc3.getLatitudeE6());
            bundle.putFloat("anchor_x", this.f12636l);
            bundle.putFloat("anchor_y", this.f12637m);
            bundle.putFloat("transparency", this.f12639o);
            bundle.putInt("isClickable", this.f12641q ? 1 : 0);
            return bundle;
        }
        throw new IllegalStateException("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
    }

    public void setDimensions(int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            this.f12634j = i11;
            this.f12635k = i12;
        } else {
            this.f12634j = 0.0d;
            this.f12635k = 0.0d;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            BmGround bmGround = this.f12640p;
            if (bmGround == null || this.f12971f == null) {
                return;
            }
            bmGround.m16127a(this.f12635k);
            this.f12640p.m16130b(this.f12634j);
            this.f12971f.m16146b();
            return;
        }
        this.listener.mo14302c(this);
    }
}
