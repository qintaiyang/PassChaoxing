package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C5003t;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Polygon extends Overlay {

    /* renamed from: g */
    Stroke f12978g;

    /* renamed from: i */
    BmGeoElement f12980i;

    /* renamed from: j */
    String f12981j;

    /* renamed from: k */
    BmSurfaceStyle f12982k;

    /* renamed from: l */
    BmLineStyle f12983l;

    /* renamed from: n */
    BmGeoElement f12985n;

    /* renamed from: p */
    int f12987p;

    /* renamed from: q */
    List<LatLng> f12988q;

    /* renamed from: r */
    List<HoleOptions> f12989r;

    /* renamed from: s */
    HoleOptions f12990s;

    /* renamed from: t */
    boolean f12991t;

    /* renamed from: x */
    BmPolygon f12995x;

    /* renamed from: h */
    boolean f12979h = false;

    /* renamed from: m */
    int f12984m = PolylineDottedLineType.DOTTED_LINE_SQUARE.ordinal();

    /* renamed from: o */
    List<BmGeoElement> f12986o = new ArrayList();

    /* renamed from: u */
    boolean f12992u = false;

    /* renamed from: v */
    boolean f12993v = false;

    /* renamed from: w */
    int f12994w = -1;

    /* renamed from: b */
    private void m14464b(Bundle bundle) {
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(this.f12984m == 1 ? "CircleDashTexture.png" : "lineDashTexture.png");
        if (bitmapDescriptorFromAsset != null) {
            bundle.putBundle("image_info", bitmapDescriptorFromAsset.m14340a());
        }
    }

    /* renamed from: e */
    private void m14465e(List<HoleOptions> list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        boolean zM14455b = Overlay.m14455b(list, bundle2);
        bundle.putInt("has_holes", zM14455b ? 1 : 0);
        if (zM14455b) {
            bundle.putBundle("holes", bundle2);
        }
    }

    public String getEncodedPoint() {
        return this.f12981j;
    }

    public int getFillColor() {
        return this.f12987p;
    }

    public int getHoleClickedIndex() {
        return this.f12994w;
    }

    public HoleOptions getHoleOption() {
        return this.f12990s;
    }

    public List<HoleOptions> getHoleOptions() {
        return this.f12989r;
    }

    public EncodePointType getPointType() {
        return this.f12967b;
    }

    public List<LatLng> getPoints() {
        return this.f12988q;
    }

    public Stroke getStroke() {
        return this.f12978g;
    }

    public boolean isClickable() {
        return this.f12992u;
    }

    public void setClickable(boolean z11) {
        this.f12992u = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPolygon bmPolygon = this.f12995x;
        if (bmPolygon == null || this.f12971f == null) {
            return;
        }
        bmPolygon.m16114a(z11);
        this.f12971f.m16146b();
    }

    public void setEncodeInfo(String str, EncodePointType encodePointType) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f12981j = str;
        this.f12967b = encodePointType;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo14463b();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setFillColor(int i11) {
        this.f12987p = i11;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo14463b();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setHoleClickable(boolean z11) {
        this.f12993v = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPolygon bmPolygon = this.f12995x;
        if (bmPolygon == null || this.f12971f == null) {
            return;
        }
        bmPolygon.m16117b(z11);
        this.f12971f.m16146b();
    }

    public void setHoleOption(HoleOptions holeOptions) {
        if (holeOptions == null) {
            return;
        }
        this.f12990s = holeOptions;
        this.f12989r = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo14463b();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setHoleOptions(List<HoleOptions> list) {
        this.f12989r = list;
        this.f12990s = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo14463b();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() <= 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than three");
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
        this.f12988q = list;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo14463b();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setStroke(Stroke stroke) {
        this.f12978g = stroke;
        this.f12979h = true;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo14463b();
        } else {
            this.listener.mo14302c(this);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmPolygon bmPolygon = new BmPolygon();
        this.f12995x = bmPolygon;
        bmPolygon.m16160a(this);
        setDrawItem(this.f12995x);
        super.toDrawItem();
        this.f12980i = new BmGeoElement();
        BmLineStyle bmLineStyle = new BmLineStyle();
        this.f12983l = bmLineStyle;
        Stroke stroke = this.f12978g;
        if (stroke != null) {
            bmLineStyle.m16201d(stroke.strokeWidth);
            this.f12983l.m16197a(this.f12978g.color);
            if (this.f12991t) {
                setDottedBitmapResource(this.f12983l, this.f12984m);
                this.f12983l.m16200c(5);
            } else {
                this.f12983l.m16199b(0);
            }
        }
        this.f12980i.m16122a(this.f12983l);
        ArrayList arrayList = new ArrayList();
        String str = this.f12981j;
        if (str == null || str.length() <= 0 || this.f12967b == null) {
            List<LatLng> list = this.f12988q;
            if (list != null) {
                Overlay.mcLocation = CoordUtil.ll2mc(list.get(0));
                Iterator<LatLng> it = this.f12988q.iterator();
                while (it.hasNext()) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                    arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
                }
                this.f12980i.m16124a(arrayList);
            }
        } else {
            Iterator<LatLng> it2 = new C5003t().m15118d(this.f12981j).iterator();
            while (it2.hasNext()) {
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(it2.next());
                arrayList.add(new C5147b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            }
            this.f12980i.m16124a(arrayList);
        }
        this.f12995x.m16162a(this.f12980i);
        List<HoleOptions> list2 = this.f12989r;
        if (list2 != null && list2.size() != 0) {
            List<List<C5147b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f12989r);
            for (int i11 = 0; i11 < listHoleInfo2BmGeo.size(); i11++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m16124a(listHoleInfo2BmGeo.get(i11));
                this.f12986o.add(bmGeoElement);
                this.f12995x.m16163b(bmGeoElement);
            }
        } else if (this.f12990s != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.f12990s);
            List<C5147b> list3 = Overlay.holeInfo2BmGeo(arrayList2).get(0);
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            this.f12985n = bmGeoElement2;
            bmGeoElement2.m16124a(list3);
            this.f12995x.m16163b(this.f12985n);
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        this.f12982k = bmSurfaceStyle;
        bmSurfaceStyle.m16202a(this.f12987p);
        this.f12995x.m16161a(this.f12982k);
        this.f12995x.m16166d(4096);
        this.f12995x.m16114a(this.f12992u);
        this.f12995x.m16117b(this.f12993v);
        return this.f12995x;
    }

    public Polygon() {
        this.type = EnumC4987d.polygon;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        if (this.f12991t) {
            bundle.putInt("has_dotted_stroke", 1);
            m14464b(bundle);
        } else {
            bundle.putInt("has_dotted_stroke", 0);
        }
        String str = this.f12981j;
        if (str != null && str.length() > 0 && this.f12967b != null) {
            bundle.putString("encodedPoints", this.f12981j);
            bundle.putInt("encodePointType", this.f12967b.ordinal());
        } else {
            List<LatLng> list = this.f12988q;
            if (list != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(0));
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
                Overlay.m14457c(this.f12988q, bundle);
                if (this.f12991t) {
                    bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc.getLongitudeE6());
                    bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc.getLatitudeE6());
                }
            }
        }
        Overlay.m14458d(this.f12987p, bundle);
        if (this.f12978g == null) {
            bundle.putInt("has_stroke", 0);
        } else {
            bundle.putInt("has_stroke", 1);
            bundle.putBundle("stroke", this.f12978g.m14477a(new Bundle()));
        }
        List<HoleOptions> list2 = this.f12989r;
        if (list2 != null && list2.size() != 0) {
            m14465e(this.f12989r, bundle);
            bundle.putInt("holes_count", this.f12989r.size());
        } else if (this.f12990s != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f12990s);
            m14465e(arrayList, bundle);
            bundle.putInt("holes_count", 1);
        } else {
            bundle.putInt("has_holes", 0);
        }
        bundle.putInt("isClickable", this.f12992u ? 1 : 0);
        bundle.putInt("isHoleClickable", this.f12993v ? 1 : 0);
        return bundle;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: b */
    public BmDrawItem mo14463b() {
        BmLineStyle bmLineStyle;
        if (this.f12980i != null && this.f12995x != null) {
            super.mo14463b();
            this.f12995x.m16164c();
            Stroke stroke = this.f12978g;
            if (stroke != null && (bmLineStyle = this.f12983l) != null) {
                bmLineStyle.m16201d(stroke.strokeWidth);
                this.f12983l.m16197a(this.f12978g.color);
                if (this.f12991t) {
                    setDottedBitmapResource(this.f12983l, this.f12984m);
                    this.f12983l.m16200c(5);
                } else {
                    this.f12983l.m16199b(0);
                }
                this.f12980i.m16122a(this.f12983l);
            }
            ArrayList arrayList = new ArrayList();
            String str = this.f12981j;
            if (str != null && str.length() > 0 && this.f12967b != null) {
                Iterator<LatLng> it = new C5003t().m15118d(this.f12981j).iterator();
                while (it.hasNext()) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                    arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
                }
                this.f12980i.m16124a(arrayList);
            } else {
                List<LatLng> list = this.f12988q;
                if (list != null) {
                    Overlay.mcLocation = CoordUtil.ll2mc(list.get(0));
                    Iterator<LatLng> it2 = this.f12988q.iterator();
                    while (it2.hasNext()) {
                        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(it2.next());
                        arrayList.add(new C5147b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
                    }
                    this.f12980i.m16124a(arrayList);
                }
            }
            this.f12995x.m16162a(this.f12980i);
            List<HoleOptions> list2 = this.f12989r;
            if (list2 != null && list2.size() != 0) {
                List<List<C5147b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f12989r);
                for (int i11 = 0; i11 < listHoleInfo2BmGeo.size(); i11++) {
                    BmGeoElement bmGeoElement = new BmGeoElement();
                    bmGeoElement.m16124a(listHoleInfo2BmGeo.get(i11));
                    this.f12986o.add(bmGeoElement);
                    this.f12995x.m16163b(bmGeoElement);
                }
            } else if (this.f12990s != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.f12990s);
                List<C5147b> list3 = Overlay.holeInfo2BmGeo(arrayList2).get(0);
                BmGeoElement bmGeoElement2 = new BmGeoElement();
                this.f12985n = bmGeoElement2;
                bmGeoElement2.m16124a(list3);
                this.f12995x.m16163b(this.f12985n);
            }
            BmSurfaceStyle bmSurfaceStyle = this.f12982k;
            if (bmSurfaceStyle != null) {
                bmSurfaceStyle.m16202a(this.f12987p);
                this.f12995x.m16161a(this.f12982k);
            }
            this.f12995x.m16166d(4096);
            this.f12995x.m16114a(this.f12992u);
            this.f12995x.m16117b(this.f12993v);
            this.f12971f.m16146b();
            return this.f12995x;
        }
        return this.f12995x;
    }
}
