package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.map.GradientLineOptions;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GradientLine extends Overlay {

    /* renamed from: g */
    List<LatLng> f12619g;

    /* renamed from: h */
    int[] f12620h;

    /* renamed from: i */
    int[] f12621i;

    /* renamed from: j */
    int f12622j = 5;

    /* renamed from: k */
    GradientLineOptions.LineDirectionCross180 f12623k = GradientLineOptions.LineDirectionCross180.NONE;

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        List<LatLng> list = this.f12619g;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12619g.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("width", this.f12622j);
        int[] iArr = this.f12620h;
        if (iArr == null) {
            throw new IllegalStateException("BDMapSDKException: Indexs array can not be null");
        }
        if (iArr.length == 0) {
            throw new IllegalStateException("BDMapSDKException: Indexs array size can not be Equal to zero");
        }
        m14354a(this.f12619g, this.f12623k, bundle);
        m14355a(this.f12620h, bundle);
        int[] iArr2 = this.f12621i;
        if (iArr2 == null) {
            throw new IllegalStateException("BDMapSDKException: colors array can not be null");
        }
        if (iArr2.length == 0) {
            throw new IllegalStateException("BDMapSDKException: colors array size can not be Equal to zero");
        }
        m14356b(iArr2, bundle);
        return bundle;
    }

    /* renamed from: b */
    private static void m14356b(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
    }

    public int[] getColors() {
        return this.f12621i;
    }

    public int[] getIndexs() {
        return this.f12620h;
    }

    public GradientLineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.f12623k;
    }

    public List<LatLng> getPoints() {
        return this.f12619g;
    }

    public float getWidth() {
        return this.f12622j;
    }

    public void lineDirectionCross180(GradientLineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.f12623k = lineDirectionCross180;
    }

    public void setColorIndex(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: indexList can not empty");
        }
        this.f12620h = iArr;
        this.listener.mo14302c(this);
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: colorList can not empty");
        }
        this.f12621i = iArr;
        this.listener.mo14302c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f12619g = list;
        this.listener.mo14302c(this);
    }

    public void setWidth(int i11) {
        if (i11 > 0) {
            this.f12622j = i11;
            this.listener.mo14302c(this);
        }
    }

    public GradientLine() {
        this.type = EnumC4987d.gradientLine;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m14354a(List<LatLng> list, GradientLineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        LatLng latLng;
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i11 = 0; i11 < size; i11++) {
            LatLng latLng2 = list.get(i11);
            GradientLineOptions.LineDirectionCross180 lineDirectionCross1802 = GradientLineOptions.LineDirectionCross180.FROM_EAST_TO_WEST;
            if (lineDirectionCross180 == lineDirectionCross1802) {
                double d11 = latLng2.longitude;
                if (d11 < 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d11 + 360.0d);
                    bundle.putInt("lineDirectionCross180", lineDirectionCross1802.ordinal());
                } else {
                    GradientLineOptions.LineDirectionCross180 lineDirectionCross1803 = GradientLineOptions.LineDirectionCross180.FROM_WEST_TO_EAST;
                    if (lineDirectionCross180 == lineDirectionCross1803) {
                        double d12 = latLng2.longitude;
                        if (d12 > 0.0d) {
                            latLng = new LatLng(latLng2.latitude, d12 - 360.0d);
                            bundle.putInt("lineDirectionCross180", lineDirectionCross1803.ordinal());
                        }
                    }
                    bundle.putInt("lineDirectionCross180", GradientLineOptions.LineDirectionCross180.NONE.ordinal());
                }
                latLng2 = latLng;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng2);
            dArr[i11] = geoPointLl2mc.getLongitudeE6();
            dArr2[i11] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    /* renamed from: a */
    private static void m14355a(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_indexs", iArr);
    }
}
