package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmArc;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Arc extends Overlay {

    /* renamed from: g */
    int f12364g;

    /* renamed from: h */
    int f12365h;

    /* renamed from: i */
    LatLng f12366i;

    /* renamed from: j */
    LatLng f12367j;

    /* renamed from: k */
    LatLng f12368k;

    /* renamed from: l */
    boolean f12369l = true;

    /* renamed from: m */
    double f12370m;

    /* renamed from: n */
    double f12371n;

    /* renamed from: o */
    double f12372o;

    /* renamed from: p */
    boolean f12373p;

    /* renamed from: q */
    C5147b f12374q;

    /* renamed from: r */
    LatLng f12375r;

    /* renamed from: s */
    private BmArc f12376s;

    /* renamed from: t */
    BmLineStyle f12377t;

    /* renamed from: a */
    private void m14226a(double d11, double d12, double d13) {
        if (d11 < d12) {
            if (d11 >= d13) {
                if (d11 <= d13 || d12 < d13 || d12 <= d13) {
                    return;
                }
                this.f12371n = d11;
                this.f12372o = d13 + 6.283185307179586d;
                this.f12373p = false;
                return;
            }
            if (d12 < d13) {
                this.f12371n = d11;
                this.f12372o = d13;
                this.f12373p = false;
                return;
            } else {
                if (d12 > d13) {
                    this.f12371n = d13;
                    this.f12372o = d11 + 6.283185307179586d;
                    this.f12373p = false;
                    return;
                }
                return;
            }
        }
        if (d11 > d12) {
            if (d11 < d13) {
                if (d12 < d13) {
                    this.f12371n = d13;
                    this.f12372o = d11 + 6.283185307179586d;
                    this.f12373p = false;
                    return;
                }
                return;
            }
            if (d11 > d13) {
                if (d12 < d13) {
                    this.f12371n = d11;
                    this.f12372o = d13 + 6.283185307179586d;
                    this.f12373p = false;
                } else if (d12 > d13) {
                    this.f12371n = d13;
                    this.f12372o = d11;
                    this.f12373p = false;
                }
            }
        }
    }

    /* renamed from: c */
    private void m14228c() {
        LatLng latLng = this.f12366i;
        if (latLng == null && this.f12367j == null && this.f12368k == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f12367j);
        GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.f12368k);
        GeoPoint geoPointM14225a = m14225a(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6(), geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6(), geoPointLl2mc3.getLongitudeE6(), geoPointLl2mc3.getLatitudeE6());
        this.f12374q = new C5147b(geoPointM14225a.getLongitudeE6(), geoPointM14225a.getLatitudeE6());
        this.f12370m = m14227b(geoPointLl2mc, geoPointM14225a);
        m14226a(m14224a(geoPointLl2mc, geoPointM14225a), m14224a(geoPointLl2mc2, geoPointM14225a), m14224a(geoPointLl2mc3, geoPointM14225a));
    }

    public BmArc getBmArc() {
        return this.f12376s;
    }

    public int getColor() {
        return this.f12364g;
    }

    public LatLng getEndPoint() {
        return this.f12368k;
    }

    public LatLng getMiddlePoint() {
        return this.f12367j;
    }

    public LatLng getStartPoint() {
        return this.f12366i;
    }

    public int getWidth() {
        return this.f12365h;
    }

    public boolean isClickable() {
        return this.f12369l;
    }

    public void setClickable(boolean z11) {
        this.f12369l = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmArc bmArc = this.f12376s;
        if (bmArc == null || this.f12971f == null || this.f12377t == null) {
            return;
        }
        bmArc.m16114a(z11);
        this.f12971f.m16146b();
    }

    public void setColor(int i11) {
        BmLineStyle bmLineStyle;
        this.f12364g = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12376s == null || this.f12971f == null || (bmLineStyle = this.f12377t) == null) {
            return;
        }
        bmLineStyle.m16197a(this.f12364g);
        this.f12376s.m16051a(this.f12377t);
        this.f12971f.m16146b();
    }

    public void setPoints(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        BmLineStyle bmLineStyle;
        if (latLng == null || latLng2 == null || latLng3 == null) {
            throw new IllegalArgumentException("BDMapSDKException:start and middle and end points can not be null");
        }
        if (latLng == latLng2 || latLng == latLng3 || latLng2 == latLng3) {
            throw new IllegalArgumentException("BDMapSDKException: start and middle and end points can not be same");
        }
        this.f12366i = latLng;
        this.f12367j = latLng2;
        this.f12368k = latLng3;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12376s == null || this.f12971f == null || (bmLineStyle = this.f12377t) == null) {
            return;
        }
        bmLineStyle.m16197a(this.f12364g);
        m14228c();
        this.f12376s.m16053a(this.f12374q);
        this.f12376s.m16057c(this.f12373p);
        this.f12376s.m16052a(this.f12372o);
        this.f12376s.m16056c(this.f12371n);
        this.f12376s.m16054b(this.f12370m);
        this.f12971f.m16146b();
    }

    public void setWidth(int i11) {
        BmLineStyle bmLineStyle;
        if (i11 > 0) {
            this.f12365h = i11;
            if (!OverlayUtil.isOverlayUpgrade()) {
                this.listener.mo14302c(this);
                return;
            }
            if (this.f12376s == null || this.f12971f == null || (bmLineStyle = this.f12377t) == null) {
                return;
            }
            bmLineStyle.m16201d(i11);
            this.f12376s.m16051a(this.f12377t);
            this.f12971f.m16146b();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmArc bmArc = new BmArc();
        this.f12376s = bmArc;
        bmArc.m16050a(this);
        setDrawItem(this.f12376s);
        super.toDrawItem();
        BmLineStyle bmLineStyle = new BmLineStyle();
        this.f12377t = bmLineStyle;
        bmLineStyle.m16201d(this.f12365h);
        this.f12377t.m16197a(this.f12364g);
        this.f12376s.m16051a(this.f12377t);
        if (this.f12366i == null || this.f12367j == null || this.f12368k == null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12375r);
            if (geoPointLl2mc != null) {
                this.f12374q = new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6());
            }
        } else {
            m14228c();
        }
        this.f12376s.m16053a(this.f12374q);
        this.f12376s.m16057c(this.f12373p);
        this.f12376s.m16052a(this.f12372o);
        this.f12376s.m16056c(this.f12371n);
        this.f12376s.m16054b(this.f12370m);
        this.f12376s.m16114a(this.f12369l);
        return this.f12376s;
    }

    public Arc() {
        this.type = EnumC4987d.arc;
    }

    /* renamed from: b */
    private double m14227b(GeoPoint geoPoint, GeoPoint geoPoint2) {
        double longitudeE6 = geoPoint.getLongitudeE6();
        double latitudeE6 = geoPoint.getLatitudeE6();
        double longitudeE62 = longitudeE6 - geoPoint2.getLongitudeE6();
        double latitudeE62 = latitudeE6 - geoPoint2.getLatitudeE6();
        return Math.sqrt((longitudeE62 * longitudeE62) + (latitudeE62 * latitudeE62));
    }

    /* renamed from: a */
    private double m14224a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        double latitudeE6 = geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6();
        double longitudeE6 = geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6();
        if (longitudeE6 == 0.0d) {
            longitudeE6 = 1.0E-5d;
        }
        if (latitudeE6 == 0.0d) {
            latitudeE6 = 1.0E-5d;
        }
        double dAtan = Math.atan(latitudeE6 / longitudeE6);
        return (longitudeE6 <= 0.0d || latitudeE6 <= 0.0d) ? ((longitudeE6 >= 0.0d || latitudeE6 <= 0.0d) && (longitudeE6 >= 0.0d || latitudeE6 >= 0.0d)) ? dAtan + 6.283185307179586d : dAtan + 3.141592653589793d : dAtan * 1.0d;
    }

    /* renamed from: a */
    private GeoPoint m14225a(double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17;
        double d18 = (d11 + d13) / 2.0d;
        double d19 = (d12 + d14) / 2.0d;
        double d21 = (d13 + d15) / 2.0d;
        double d22 = (d14 + d16) / 2.0d;
        double d23 = d14 - d12;
        if (d23 == 0.0d) {
            double d24 = d16 - d14;
            if (d24 == 0.0d) {
                return null;
            }
            d17 = ((((d15 - d13) * (-1.0d)) / d24) * (d18 - d21)) + d22;
        } else {
            double d25 = ((d13 - d11) * (-1.0d)) / d23;
            double d26 = d16 - d14;
            if (d26 == 0.0d) {
                d17 = d19 + (d25 * (d21 - d18));
                d18 = d21;
            } else {
                double d27 = ((d15 - d13) * (-1.0d)) / d26;
                if (d25 == d27) {
                    return null;
                }
                double d28 = (((d22 - d19) + (d25 * d18)) - (d21 * d27)) / (d25 - d27);
                d17 = d19 + (d25 * (d28 - d18));
                d18 = d28;
            }
        }
        return new GeoPoint(d17, d18);
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(this.f12366i);
        arrayList.add(this.f12367j);
        arrayList.add(this.f12368k);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc((LatLng) arrayList.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("width", this.f12365h);
        Overlay.m14457c(arrayList, bundle);
        Overlay.m14458d(this.f12364g, bundle);
        bundle.putInt("isClickable", this.f12369l ? 1 : 0);
        return bundle;
    }
}
