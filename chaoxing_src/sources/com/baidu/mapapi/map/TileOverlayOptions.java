package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TileOverlayOptions {

    /* renamed from: a */
    private static Bundle f13200a = null;

    /* renamed from: b */
    private static final String f13201b = "TileOverlayOptions";

    /* renamed from: d */
    private TileProvider f13203d;
    public int datasource;
    public String urlString;

    /* renamed from: c */
    private int f13202c = 209715200;

    /* renamed from: e */
    private int f13204e = 20;

    /* renamed from: f */
    private int f13205f = 3;

    /* renamed from: g */
    private int f13206g = 15786414;

    /* renamed from: h */
    private int f13207h = -20037726;

    /* renamed from: i */
    private int f13208i = -15786414;

    /* renamed from: j */
    private int f13209j = 20037726;

    /* renamed from: a */
    private TileOverlayOptions m14520a(int i11, int i12) {
        this.f13204e = i11;
        this.f13205f = i12;
        return this;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        if (tileProvider == null) {
            return null;
        }
        if (tileProvider instanceof UrlTileProvider) {
            this.datasource = 1;
            String tileUrl = ((UrlTileProvider) tileProvider).getTileUrl();
            if (tileUrl == null || "".equals(tileUrl) || !tileUrl.contains("{x}") || !tileUrl.contains("{y}") || !tileUrl.contains("{z}")) {
                Log.e(f13201b, "tile url template is illegal, must contains {x}、{y}、{z}");
                return null;
            }
            this.urlString = tileUrl;
        } else {
            if (!(tileProvider instanceof FileTileProvider)) {
                Log.e(f13201b, "tileProvider must be UrlTileProvider or FileTileProvider");
                return null;
            }
            this.datasource = 0;
        }
        this.f13203d = tileProvider;
        int maxDisLevel = tileProvider.getMaxDisLevel();
        int minDisLevel = tileProvider.getMinDisLevel();
        if (maxDisLevel > 21 || minDisLevel < 3) {
            Log.e(f13201b, "display level is illegal");
            return this;
        }
        m14520a(maxDisLevel, minDisLevel);
        return this;
    }

    public TileOverlayOptions setMaxTileTmp(int i11) {
        this.f13202c = i11;
        return this;
    }

    public TileOverlayOptions setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bound can not be null");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.southwest);
        double latitudeE6 = geoPointLl2mc.getLatitudeE6();
        double longitudeE6 = geoPointLl2mc2.getLongitudeE6();
        double latitudeE62 = geoPointLl2mc2.getLatitudeE6();
        double longitudeE62 = geoPointLl2mc.getLongitudeE6();
        if (latitudeE6 <= latitudeE62 || longitudeE62 <= longitudeE6) {
            Log.e(f13201b, "BDMapSDKException: bounds is illegal, use default bounds");
            return this;
        }
        f13200a.putInt("rectr", (int) longitudeE62);
        f13200a.putInt("rectb", (int) latitudeE62);
        f13200a.putInt("rectl", (int) longitudeE6);
        f13200a.putInt("rectt", (int) latitudeE6);
        return this;
    }

    public TileOverlayOptions() {
        Bundle bundle = new Bundle();
        f13200a = bundle;
        bundle.putInt("rectr", this.f13206g);
        f13200a.putInt("rectb", this.f13207h);
        f13200a.putInt("rectl", this.f13208i);
        f13200a.putInt("rectt", this.f13209j);
    }

    /* renamed from: a */
    public TileOverlay m14522a(BaiduMap baiduMap) {
        return new TileOverlay(baiduMap, this.f13203d);
    }

    /* renamed from: a */
    public Bundle m14521a() {
        f13200a.putString("url", this.urlString);
        f13200a.putInt("datasource", this.datasource);
        f13200a.putInt("maxDisplay", this.f13204e);
        f13200a.putInt("minDisplay", this.f13205f);
        f13200a.putInt("sdktiletmpmax", this.f13202c);
        return f13200a;
    }
}
