package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmMultiPoint;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MultiPoint extends Overlay {

    /* renamed from: g */
    List<MultiPointItem> f12926g;

    /* renamed from: h */
    BitmapDescriptor f12927h;

    /* renamed from: i */
    int f12928i;

    /* renamed from: j */
    int f12929j;

    /* renamed from: k */
    float f12930k;

    /* renamed from: l */
    float f12931l;

    /* renamed from: m */
    boolean f12932m = true;

    /* renamed from: n */
    private BmMultiPoint f12933n;

    public void anchor(float f11, float f12) {
        if (f11 < 0.0f || f11 > 1.0f || f12 < 0.0f || f12 > 1.0f) {
            return;
        }
        this.f12930k = f11;
        this.f12931l = f12;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f12933n;
        if (bmMultiPoint == null || this.f12971f == null) {
            return;
        }
        bmMultiPoint.m16154b(this.f12930k);
        this.f12933n.m16156c(this.f12931l);
        this.f12971f.m16146b();
    }

    public float getAnchorX() {
        return this.f12930k;
    }

    public float getAnchorY() {
        return this.f12931l;
    }

    public BitmapDescriptor getIcon() {
        return this.f12927h;
    }

    public MultiPointItem getMultiPointItem(int i11) {
        List<MultiPointItem> list = this.f12926g;
        if (list == null || i11 >= list.size()) {
            return null;
        }
        return this.f12926g.get(i11);
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f12926g;
    }

    public int getPointSizeHeight() {
        return this.f12929j;
    }

    public int getPointSizeWidth() {
        return this.f12928i;
    }

    public boolean isClickable() {
        return this.f12932m;
    }

    public void setClickable(boolean z11) {
        this.f12932m = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f12933n;
        if (bmMultiPoint == null || this.f12971f == null) {
            return;
        }
        bmMultiPoint.m16114a(z11);
        this.f12971f.m16146b();
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.f12927h = bitmapDescriptor;
        if (this.f12928i == 0) {
            this.f12928i = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.f12929j == 0) {
            this.f12929j = bitmapDescriptor.getBitmap().getHeight();
        }
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12933n == null || this.f12971f == null) {
                return;
            }
            this.f12933n.m16152a(new BmBitmapResource(this.f12927h.getBitmap()));
            this.f12971f.m16146b();
        }
    }

    public void setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not contains null");
        }
        this.f12926g = list;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f12933n;
        if (bmMultiPoint == null || this.f12971f == null) {
            return;
        }
        bmMultiPoint.m16155c();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12926g.get(0).getPoint());
        this.f12933n.m16151a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        BmGeoElement bmGeoElement = new BmGeoElement();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f12926g.size(); i11++) {
            MultiPointItem multiPointItem = this.f12926g.get(i11);
            if (multiPointItem != null) {
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(multiPointItem.getPoint());
                arrayList.add(new C5147b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            }
        }
        bmGeoElement.m16124a(arrayList);
        this.f12933n.m16150a(bmGeoElement);
        this.f12971f.m16146b();
    }

    public void setPointSize(int i11, int i12) {
        if (this.f12928i <= 0 || this.f12929j <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
        }
        this.f12928i = i11;
        this.f12929j = i12;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f12933n;
        if (bmMultiPoint == null || this.f12971f == null) {
            return;
        }
        bmMultiPoint.m16153b(this.f12928i);
        this.f12933n.m16149a(this.f12929j);
        this.f12971f.m16146b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmMultiPoint bmMultiPoint = new BmMultiPoint();
        this.f12933n = bmMultiPoint;
        bmMultiPoint.m16148a(this);
        setDrawItem(this.f12933n);
        super.getDrawItem();
        this.f12933n.m16154b(this.f12930k);
        this.f12933n.m16156c(this.f12931l);
        this.f12933n.m16153b(this.f12928i);
        this.f12933n.m16149a(this.f12929j);
        this.f12933n.m16114a(this.f12932m);
        List<MultiPointItem> list = this.f12926g;
        if (list != null && list.size() > 0) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12926g.get(0).getPoint());
            this.f12933n.m16151a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            BmGeoElement bmGeoElement = new BmGeoElement();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f12926g.size(); i11++) {
                MultiPointItem multiPointItem = this.f12926g.get(i11);
                if (multiPointItem != null) {
                    GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(multiPointItem.getPoint());
                    arrayList.add(new C5147b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
                }
            }
            bmGeoElement.m16124a(arrayList);
            this.f12933n.m16150a(bmGeoElement);
        }
        if (this.f12927h != null) {
            this.f12933n.m16152a(new BmBitmapResource(this.f12927h.getBitmap()));
        }
        return this.f12933n;
    }

    public MultiPoint() {
        this.type = EnumC4987d.multiPoint;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        List<MultiPointItem> list = this.f12926g;
        if (list != null && list.size() > 0) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12926g.get(0).getPoint());
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f12926g.size(); i11++) {
                MultiPointItem multiPointItem = this.f12926g.get(i11);
                if (multiPointItem != null) {
                    arrayList.add(multiPointItem.getPoint());
                }
            }
            Overlay.m14457c(arrayList, bundle);
        }
        BitmapDescriptor bitmapDescriptor = this.f12927h;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.m14340a());
        }
        bundle.putInt("isClickable", this.f12932m ? 1 : 0);
        bundle.putFloat("anchor_x", this.f12930k);
        bundle.putFloat("anchor_y", this.f12931l);
        bundle.putFloat("pointsize_x", this.f12928i);
        bundle.putFloat("pointsize_y", this.f12929j);
        return bundle;
    }
}
