package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class PolygonOptions extends OverlayOptions {

    /* renamed from: a */
    private Stroke f12997a;

    /* renamed from: c */
    private List<LatLng> f12999c;

    /* renamed from: d */
    private List<HoleOptions> f13000d;

    /* renamed from: e */
    private HoleOptions f13001e;

    /* renamed from: g */
    private String f13003g;

    /* renamed from: h */
    private EncodePointType f13004h;

    /* renamed from: k */
    int f13007k;

    /* renamed from: m */
    Bundle f13009m;

    /* renamed from: b */
    private int f12998b = -16777216;

    /* renamed from: f */
    private boolean f13002f = false;

    /* renamed from: i */
    private int f13005i = 0;

    /* renamed from: j */
    private boolean f13006j = false;

    /* renamed from: l */
    boolean f13008l = true;

    public PolygonOptions points(String str, EncodePointType encodePointType) {
        this.f13003g = str;
        this.f13004h = encodePointType;
        return this;
    }

    public PolygonOptions addHoleOption(HoleOptions holeOptions) {
        this.f13001e = holeOptions;
        return this;
    }

    public PolygonOptions addHoleOptions(List<HoleOptions> list) {
        this.f13000d = list;
        return this;
    }

    public PolygonOptions dottedStroke(boolean z11) {
        this.f13002f = z11;
        return this;
    }

    public PolygonOptions extraInfo(Bundle bundle) {
        this.f13009m = bundle;
        return this;
    }

    public PolygonOptions fillColor(int i11) {
        this.f12998b = i11;
        return this;
    }

    public Bundle getExtraInfo() {
        return this.f13009m;
    }

    public int getFillColor() {
        return this.f12998b;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Polygon polygon = new Polygon();
        polygon.f12969d = this.f13008l;
        polygon.f12968c = this.f13007k;
        polygon.f12970e = this.f13009m;
        List<LatLng> list = this.f12999c;
        if (list == null || list.size() < 2) {
            String str = this.f13003g;
            if (str == null || str.length() <= 0) {
                throw new IllegalStateException("BDMapSDKException: when you add polyline, you must at least supply 2 points");
            }
            polygon.f12981j = this.f13003g;
            polygon.f12967b = this.f13004h;
        }
        polygon.f12988q = this.f12999c;
        polygon.f12987p = this.f12998b;
        polygon.f12978g = this.f12997a;
        polygon.f12989r = this.f13000d;
        polygon.f12990s = this.f13001e;
        polygon.f12991t = this.f13002f;
        polygon.f12984m = this.f13005i;
        polygon.f12992u = this.f13006j;
        return polygon;
    }

    public List<LatLng> getPoints() {
        return this.f12999c;
    }

    public Stroke getStroke() {
        return this.f12997a;
    }

    public int getZIndex() {
        return this.f13007k;
    }

    public boolean isVisible() {
        return this.f13008l;
    }

    public PolygonOptions setClickable(boolean z11) {
        this.f13006j = z11;
        return this;
    }

    public PolygonOptions stroke(Stroke stroke) {
        this.f12997a = stroke;
        return this;
    }

    public PolygonOptions visible(boolean z11) {
        this.f13008l = z11;
        return this;
    }

    public PolygonOptions zIndex(int i11) {
        this.f13007k = i11;
        return this;
    }

    public PolygonOptions dottedStrokeType(PolylineDottedLineType polylineDottedLineType) {
        this.f13005i = polylineDottedLineType.ordinal();
        return this;
    }

    public PolygonOptions points(List<LatLng> list) {
        if (list != null) {
            if (list.size() > 2) {
                if (!list.contains(null)) {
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
                    this.f12999c = list;
                    return this;
                }
                throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
            }
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than three");
        }
        throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
    }
}
