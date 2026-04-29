package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmCircle;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Circle extends Overlay {

    /* renamed from: g */
    LatLng f12562g;

    /* renamed from: h */
    int f12563h;

    /* renamed from: i */
    int f12564i;

    /* renamed from: j */
    Stroke f12565j;

    /* renamed from: k */
    boolean f12566k;

    /* renamed from: l */
    List<HoleOptions> f12567l;

    /* renamed from: m */
    HoleOptions f12568m;

    /* renamed from: n */
    boolean f12569n;

    /* renamed from: u */
    int f12576u;

    /* renamed from: v */
    int f12577v;

    /* renamed from: y */
    private BmCircle f12580y;

    /* renamed from: o */
    boolean f12570o = false;

    /* renamed from: p */
    boolean f12571p = false;

    /* renamed from: q */
    int f12572q = -1;

    /* renamed from: r */
    int f12573r = 1;

    /* renamed from: s */
    int f12574s = PolylineDottedLineType.DOTTED_LINE_SQUARE.ordinal();

    /* renamed from: t */
    BmSurfaceStyle f12575t = new BmSurfaceStyle();

    /* renamed from: w */
    float f12578w = 0.5f;

    /* renamed from: x */
    float f12579x = 0.2f;

    /* renamed from: e */
    private void m14345e() {
        if (this.f12565j != null) {
            BmLineStyle bmLineStyle = new BmLineStyle();
            bmLineStyle.m16201d(this.f12565j.strokeWidth);
            bmLineStyle.m16197a(this.f12565j.color);
            if (this.f12566k) {
                setDottedBitmapResource(bmLineStyle, this.f12574s);
                bmLineStyle.m16200c(5);
            } else {
                bmLineStyle.m16199b(0);
            }
            this.f12580y.m16095a(bmLineStyle);
        }
    }

    public void setColorWeight(float f11) {
        if (f11 <= 0.0f || f11 >= 1.0f) {
            return;
        }
        this.f12579x = f11;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14343c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setRadiusWeight(float f11) {
        if (f11 <= 0.0f || f11 >= 1.0f) {
            return;
        }
        this.f12578w = f11;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14343c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    /* renamed from: b */
    private void m14342b(Bundle bundle) {
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(this.f12574s == 1 ? "CircleDashTexture.png" : "lineDashTexture.png");
        if (bitmapDescriptorFromAsset != null) {
            bundle.putBundle("image_info", bitmapDescriptorFromAsset.m14340a());
        }
    }

    /* renamed from: c */
    private void m14343c() {
        BmCircle bmCircle = this.f12580y;
        if (bmCircle == null || this.f12971f == null) {
            return;
        }
        bmCircle.m16104c(this.f12569n);
        if (this.f12569n) {
            this.f12580y.m16105d();
            ArrayList arrayList = new ArrayList();
            this.f12580y.m16101b(this.f12579x);
            this.f12580y.m16103c(this.f12578w);
            arrayList.add(Integer.valueOf(this.f12576u));
            arrayList.add(Integer.valueOf(this.f12577v));
            this.f12580y.m16098a(this.f12573r, arrayList);
        }
        this.f12971f.m16146b();
    }

    /* renamed from: d */
    private void m14344d() {
        if (this.f12580y == null || this.f12971f == null) {
            return;
        }
        List<HoleOptions> list = this.f12567l;
        if (list != null && list.size() != 0) {
            this.f12580y.m16102c();
            List<List<C5147b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f12567l);
            for (int i11 = 0; i11 < listHoleInfo2BmGeo.size(); i11++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m16124a(listHoleInfo2BmGeo.get(i11));
                this.f12580y.m16099a(bmGeoElement);
            }
        } else if (this.f12568m != null) {
            this.f12580y.m16102c();
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f12568m);
            bmGeoElement2.m16124a(Overlay.holeInfo2BmGeo(arrayList).get(0));
            this.f12580y.m16099a(bmGeoElement2);
        }
        this.f12971f.m16146b();
    }

    public LatLng getCenter() {
        return this.f12562g;
    }

    public int getCenterColor() {
        return this.f12576u;
    }

    public float getColorWeight() {
        return this.f12579x;
    }

    public int getDottedStrokeType() {
        return this.f12574s;
    }

    public int getFillColor() {
        return this.f12563h;
    }

    public int getHoleClickedIndex() {
        return this.f12572q;
    }

    public HoleOptions getHoleOption() {
        return this.f12568m;
    }

    public List<HoleOptions> getHoleOptions() {
        return this.f12567l;
    }

    public int getRadius() {
        return this.f12564i;
    }

    public float getRadiusWeight() {
        return this.f12578w;
    }

    public int getSideColor() {
        return this.f12577v;
    }

    public Stroke getStroke() {
        return this.f12565j;
    }

    public boolean isClickable() {
        return this.f12570o;
    }

    public boolean isDottedStroke() {
        return this.f12566k;
    }

    public boolean isIsGradientCircle() {
        return this.f12569n;
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: circle center can not be null");
        }
        this.f12562g = latLng;
        Overlay.mcLocation = CoordUtil.ll2mc(latLng);
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmCircle bmCircle = this.f12580y;
        if (bmCircle == null || this.f12971f == null) {
            return;
        }
        bmCircle.m16100a(new C5147b(Overlay.mcLocation.getLongitudeE6(), Overlay.mcLocation.getLatitudeE6()));
        this.f12971f.m16146b();
    }

    public void setCenterColor(int i11) {
        this.f12576u = i11;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14343c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setClickable(boolean z11) {
        this.f12570o = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmCircle bmCircle = this.f12580y;
        if (bmCircle == null || this.f12971f == null) {
            return;
        }
        bmCircle.m16114a(z11);
        this.f12971f.m16146b();
    }

    public void setDottedStroke(boolean z11) {
        this.f12566k = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12580y == null || this.f12971f == null || this.f12575t == null) {
                return;
            }
            m14345e();
            this.f12971f.m16146b();
        }
    }

    public void setFillColor(int i11) {
        BmSurfaceStyle bmSurfaceStyle;
        this.f12563h = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12580y == null || this.f12971f == null || (bmSurfaceStyle = this.f12575t) == null) {
            return;
        }
        bmSurfaceStyle.m16202a(this.f12563h);
        this.f12580y.m16096a(this.f12575t);
        this.f12971f.m16146b();
    }

    public void setHoleClickable(boolean z11) {
        this.f12571p = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmCircle bmCircle = this.f12580y;
        if (bmCircle == null || this.f12971f == null) {
            return;
        }
        bmCircle.m16117b(z11);
        this.f12971f.m16146b();
    }

    public void setHoleOption(HoleOptions holeOptions) {
        if (holeOptions == null) {
            return;
        }
        this.f12568m = holeOptions;
        this.f12567l = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14344d();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setHoleOptions(List<HoleOptions> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.f12567l = list;
        this.f12568m = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14344d();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setIsGradientCircle(boolean z11) {
        this.f12569n = z11;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14343c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setRadius(int i11) {
        this.f12564i = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12580y == null || this.f12971f == null || this.f12575t == null) {
            return;
        }
        this.f12580y.m16097a(CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f12562g, this.f12564i));
        this.f12971f.m16146b();
    }

    public void setSideColor(int i11) {
        this.f12577v = i11;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14343c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setStroke(Stroke stroke) {
        this.f12565j = stroke;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12580y == null || this.f12971f == null || this.f12575t == null) {
                return;
            }
            m14345e();
            this.f12971f.m16146b();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmCircle bmCircle = new BmCircle();
        this.f12580y = bmCircle;
        bmCircle.m16094a(this);
        setDrawItem(this.f12580y);
        super.toDrawItem();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12562g);
        Overlay.mcLocation = geoPointLl2mc;
        this.f12580y.m16100a(new C5147b(geoPointLl2mc.getLongitudeE6(), Overlay.mcLocation.getLatitudeE6()));
        this.f12580y.m16097a(CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f12562g, this.f12564i));
        if (this.f12565j != null) {
            BmLineStyle bmLineStyle = new BmLineStyle();
            bmLineStyle.m16201d(this.f12565j.strokeWidth);
            bmLineStyle.m16197a(this.f12565j.color);
            if (this.f12566k) {
                setDottedBitmapResource(bmLineStyle, this.f12574s);
                bmLineStyle.m16200c(5);
            } else {
                bmLineStyle.m16199b(0);
            }
            this.f12580y.m16095a(bmLineStyle);
        }
        this.f12575t.m16202a(this.f12563h);
        this.f12580y.m16096a(this.f12575t);
        List<HoleOptions> list = this.f12567l;
        if (list != null && list.size() != 0) {
            List<List<C5147b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f12567l);
            for (int i11 = 0; i11 < listHoleInfo2BmGeo.size(); i11++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m16124a(listHoleInfo2BmGeo.get(i11));
                this.f12580y.m16099a(bmGeoElement);
            }
        } else if (this.f12568m != null) {
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f12568m);
            bmGeoElement2.m16124a(Overlay.holeInfo2BmGeo(arrayList).get(0));
            this.f12580y.m16099a(bmGeoElement2);
        }
        this.f12580y.m16117b(this.f12571p);
        this.f12580y.m16114a(this.f12570o);
        this.f12580y.m16104c(this.f12569n);
        if (this.f12569n) {
            ArrayList arrayList2 = new ArrayList();
            this.f12580y.m16101b(this.f12579x);
            this.f12580y.m16103c(this.f12578w);
            arrayList2.add(Integer.valueOf(this.f12576u));
            arrayList2.add(Integer.valueOf(this.f12577v));
            this.f12580y.m16098a(this.f12573r, arrayList2);
        }
        return this.f12580y;
    }

    public Circle() {
        this.type = EnumC4987d.circle;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12562g);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        if (this.f12569n) {
            bundle.putInt("m_isGradientCircle", 1);
            Overlay.m14454b(this.f12576u, bundle);
            Overlay.m14456c(this.f12577v, bundle);
            bundle.putFloat("m_color_weight", this.f12579x);
            bundle.putFloat("m_radius_weight", this.f12578w);
        } else {
            bundle.putInt("m_isGradientCircle", 0);
        }
        if (this.f12566k) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt("has_dotted_stroke", 1);
            m14342b(bundle);
        } else {
            bundle.putInt("has_dotted_stroke", 0);
        }
        bundle.putInt("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f12562g, this.f12564i));
        Overlay.m14458d(this.f12563h, bundle);
        if (this.f12565j == null) {
            bundle.putInt("has_stroke", 0);
        } else {
            bundle.putInt("has_stroke", 1);
            bundle.putBundle("stroke", this.f12565j.m14477a(new Bundle()));
        }
        List<HoleOptions> list = this.f12567l;
        if (list != null && list.size() != 0) {
            m14346e(this.f12567l, bundle);
            bundle.putInt("holes_count", this.f12567l.size());
        } else if (this.f12568m != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f12568m);
            m14346e(arrayList, bundle);
            bundle.putInt("holes_count", 1);
        } else {
            bundle.putInt("has_holes", 0);
        }
        bundle.putInt("isClickable", this.f12570o ? 1 : 0);
        bundle.putInt("isHoleClickable", this.f12571p ? 1 : 0);
        return bundle;
    }

    public void setDottedStrokeType(CircleDottedStrokeType circleDottedStrokeType) {
        this.f12574s = circleDottedStrokeType.ordinal();
        if (OverlayUtil.isOverlayUpgrade()) {
            if (this.f12580y != null && this.f12971f != null && this.f12575t != null) {
                m14345e();
                this.f12971f.m16146b();
                return;
            }
            return;
        }
        this.listener.mo14302c(this);
    }

    /* renamed from: e */
    private void m14346e(List<HoleOptions> list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        boolean zM14455b = Overlay.m14455b(list, bundle2);
        bundle.putInt("has_holes", zM14455b ? 1 : 0);
        if (zM14455b) {
            bundle.putBundle("holes", bundle2);
        }
    }
}
