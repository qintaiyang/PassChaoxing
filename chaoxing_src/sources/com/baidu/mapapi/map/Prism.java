package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Prism extends Overlay {

    /* renamed from: g */
    float f13070g;

    /* renamed from: h */
    String f13071h;

    /* renamed from: i */
    int f13072i;

    /* renamed from: j */
    List<LatLng> f13073j;

    /* renamed from: k */
    BmGeoElement f13074k;

    /* renamed from: l */
    int f13075l = -16777216;

    /* renamed from: m */
    int f13076m = -16711936;

    /* renamed from: n */
    BitmapDescriptor f13077n;

    /* renamed from: o */
    BmPrism f13078o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimateType {
        AnimateSlow,
        AnimateNormal,
        AnimateFast
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.f13077n;
    }

    public float getHeight() {
        return this.f13070g;
    }

    public List<LatLng> getPoints() {
        return this.f13073j;
    }

    public int getSideFaceColor() {
        return this.f13076m;
    }

    public int getTopFaceColor() {
        return this.f13075l;
    }

    public void setCustomSideImage(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f13077n = bitmapDescriptor;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f13078o == null || this.f12971f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m16202a(this.f13076m);
        bmSurfaceStyle.m16203a(new BmBitmapResource(this.f13077n.getBitmap()));
        this.f13078o.m16173c(bmSurfaceStyle);
        this.f12971f.m16146b();
    }

    public void setHeight(float f11) {
        this.f13070g = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPrism bmPrism = this.f13078o;
        if (bmPrism == null || this.f12971f == null) {
            return;
        }
        bmPrism.m16175c(this.f13070g);
        this.f12971f.m16146b();
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() <= 3) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than four");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        int i11 = 0;
        while (i11 < list.size()) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < list.size(); i13++) {
                if (list.get(i11) == list.get(i13)) {
                    throw new IllegalArgumentException("BDMapSDKException: points list can not has same points");
                }
            }
            i11 = i12;
        }
        this.f13073j = list;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPrism bmPrism = this.f13078o;
        if (bmPrism == null || this.f12971f == null) {
            return;
        }
        bmPrism.m16174c();
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < this.f13073j.size(); i14++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13073j.get(i14));
            arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f13074k.m16124a(arrayList);
        this.f13078o.m16169a(this.f13074k);
        this.f12971f.m16146b();
    }

    public void setSideFaceColor(int i11) {
        this.f13076m = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f13078o == null || this.f12971f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m16202a(this.f13076m);
        this.f13078o.m16173c(bmSurfaceStyle);
        this.f12971f.m16146b();
    }

    public void setTopFaceColor(int i11) {
        this.f13075l = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f13078o == null || this.f12971f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m16202a(this.f13075l);
        this.f13078o.m16177d(bmSurfaceStyle);
        this.f12971f.m16146b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        if (this.f13078o == null) {
            BmPrism bmPrism = new BmPrism();
            this.f13078o = bmPrism;
            bmPrism.m16167a(this);
            setDrawItem(this.f13078o);
        }
        super.toDrawItem();
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        BmSurfaceStyle bmSurfaceStyle2 = new BmSurfaceStyle();
        bmSurfaceStyle.m16202a(this.f13075l);
        bmSurfaceStyle2.m16202a(this.f13076m);
        if (this.f13077n != null) {
            bmSurfaceStyle2.m16203a(new BmBitmapResource(this.f13077n.getBitmap()));
        }
        this.f13074k = new BmGeoElement();
        String str = this.f13071h;
        if (str != null && str.length() > 0) {
            this.f13074k.m16120a(this.f13071h);
            this.f13074k.m16119a(this.f13072i);
        } else if (this.f13073j != null) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f13073j.size(); i11++) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13073j.get(i11));
                arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            }
            this.f13074k.m16124a(arrayList);
            this.f13078o.m16169a(this.f13074k);
        }
        float f11 = this.f13070g;
        if (f11 > 0.0f) {
            this.f13078o.m16175c(f11);
        }
        this.f13078o.m16177d(bmSurfaceStyle);
        this.f13078o.m16173c(bmSurfaceStyle2);
        return this.f13078o;
    }

    public Prism() {
        this.type = EnumC4987d.prism;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        Overlay.m14461f(this.f13075l, bundle);
        Overlay.m14460e(this.f13076m, bundle);
        BitmapDescriptor bitmapDescriptor = this.f13077n;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.m14340a());
        }
        List<LatLng> list = this.f13073j;
        if (list != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(0));
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            Overlay.m14457c(this.f13073j, bundle);
            bundle.putDouble("m_height", this.f13070g);
        }
        return bundle;
    }
}
