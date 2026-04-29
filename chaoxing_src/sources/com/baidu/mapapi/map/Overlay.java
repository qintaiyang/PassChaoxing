package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class Overlay {
    protected static GeoPoint mcLocation;

    /* renamed from: a */
    String f12966a = System.currentTimeMillis() + "_" + hashCode();

    /* renamed from: b */
    EncodePointType f12967b;

    /* renamed from: c */
    int f12968c;

    /* renamed from: d */
    boolean f12969d;

    /* renamed from: e */
    Bundle f12970e;

    /* renamed from: f */
    BmLayer f12971f;
    protected InterfaceC4862a listener;
    protected BmDrawItem mDrawItem;
    public EnumC4987d type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.Overlay$a */
    public interface InterfaceC4862a {
        /* renamed from: a */
        void mo14300a(Overlay overlay);

        /* renamed from: b */
        boolean mo14301b(Overlay overlay);

        /* renamed from: c */
        void mo14302c(Overlay overlay);

        /* renamed from: d */
        LatLngBounds mo14303d(Overlay overlay);
    }

    /* renamed from: c */
    public static void m14457c(List<LatLng> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i11 = 0; i11 < size; i11++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(i11));
            dArr[i11] = geoPointLl2mc.getLongitudeE6();
            dArr2[i11] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    /* renamed from: d */
    public static void m14458d(int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i11 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i11 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i11 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i11 >>> 24) / 255.0f);
        bundle.putBundle("color", bundle2);
    }

    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        bundle.putString("id", this.f12966a);
        bundle.putInt("type", this.type.ordinal());
        bundle.putInt("visibility", this.f12969d ? 1 : 0);
        bundle.putInt("z_index", this.f12968c);
        return bundle;
    }

    /* renamed from: b */
    public BmDrawItem mo14463b() {
        BmDrawItem bmDrawItem = this.mDrawItem;
        if (bmDrawItem != null) {
            bmDrawItem.m16118c(this.f12969d ? 1 : 0);
            this.mDrawItem.m16109a((short) this.f12968c);
        }
        return this.mDrawItem;
    }

    public static List<List<C5147b>> circleHoleInfo2BmGeo(List<CircleHoleOptions> list) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            LatLng holeCenter = list.get(i11).getHoleCenter();
            int holeRadius = list.get(i11).getHoleRadius();
            if (holeCenter == null || holeRadius <= 0) {
                return null;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(holeCenter);
            dArr[i11] = geoPointLl2mc.getLongitudeE6();
            dArr2[i11] = geoPointLl2mc.getLatitudeE6();
            iArr[i11] = holeRadius;
            iArr2[i11] = i11;
        }
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < size) {
            double d11 = dArr[i12];
            double d12 = dArr2[i12];
            ArrayList arrayList2 = new ArrayList();
            int i13 = 0;
            while (i13 < 360) {
                double d13 = ((i13 * 3.141592653589793d) * 2.0d) / 360;
                arrayList2.add(new C5147b((iArr[r21] * Math.cos(d13)) + (d11 - mcLocation.getLongitudeE6()) + mcLocation.getLongitudeE6(), (Math.sin(d13) * iArr[r21]) + (d12 - mcLocation.getLatitudeE6()) + mcLocation.getLatitudeE6()));
                i13++;
                i12 = i12;
                dArr2 = dArr2;
                size = size;
                dArr = dArr;
            }
            int i14 = size;
            int i15 = i12;
            int i16 = iArr2[i15];
            arrayList.add(arrayList2);
            i12 = i15 + 1;
            size = i14;
        }
        return arrayList;
    }

    /* renamed from: e */
    public static void m14460e(int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i11 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i11 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i11 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i11 >>> 24) / 255.0f);
        bundle.putBundle("m_sideFaceColor", bundle2);
    }

    /* renamed from: f */
    public static void m14461f(int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i11 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i11 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i11 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i11 >>> 24) / 255.0f);
        bundle.putBundle("m_topFaceColor", bundle2);
    }

    public static List<List<C5147b>> holeInfo2BmGeo(List<HoleOptions> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (HoleOptions holeOptions : list) {
            if (holeOptions instanceof CircleHoleOptions) {
                arrayList2.add((CircleHoleOptions) holeOptions);
            } else if (holeOptions instanceof PolygonHoleOptions) {
                arrayList3.add((PolygonHoleOptions) holeOptions);
            }
        }
        if (arrayList2.size() != 0) {
            arrayList.addAll(circleHoleInfo2BmGeo(arrayList2));
        }
        if (arrayList3.size() != 0) {
            arrayList.addAll(polygonHoleInfo2BmGeo(arrayList3));
        }
        return arrayList;
    }

    public BmLayer getBmLayer() {
        return this.f12971f;
    }

    public BmDrawItem getDrawItem() {
        return this.mDrawItem;
    }

    public Bundle getExtraInfo() {
        return this.f12970e;
    }

    public String getName() {
        return this.f12966a;
    }

    public LatLngBounds getOverlayLatLngBounds() {
        return this.listener.mo14303d(this);
    }

    public int getZIndex() {
        return this.f12968c;
    }

    public boolean isVisible() {
        return this.f12969d;
    }

    public void setBmLayer(BmLayer bmLayer) {
        this.f12971f = bmLayer;
    }

    public void setDottedBitmapResource(BmLineStyle bmLineStyle, int i11) {
        String str;
        if (bmLineStyle == null) {
            return;
        }
        int i12 = 1;
        if (i11 == 1) {
            str = "CircleDashTexture.png";
            i12 = 2;
        } else {
            str = "lineDashTexture.png";
        }
        bmLineStyle.m16199b(i12);
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
        if (bitmapDescriptorFromAsset != null) {
            bmLineStyle.m16198a(new BmBitmapResource(bitmapDescriptorFromAsset.getBitmap()));
        }
    }

    public void setDrawItem(BmDrawItem bmDrawItem) {
        this.mDrawItem = bmDrawItem;
    }

    public void setExtraInfo(Bundle bundle) {
        this.f12970e = bundle;
    }

    public void setVisible(boolean z11) {
        BmDrawItem bmDrawItem;
        this.f12969d = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12971f == null || (bmDrawItem = this.mDrawItem) == null) {
                return;
            }
            bmDrawItem.m16118c(z11 ? 1 : 0);
            this.f12971f.m16146b();
        }
    }

    public void setZIndex(int i11) {
        this.f12968c = i11;
        this.listener.mo14302c(this);
    }

    public BmDrawItem toDrawItem() {
        BmDrawItem bmDrawItem = this.mDrawItem;
        if (bmDrawItem == null) {
            return null;
        }
        bmDrawItem.setName(getName());
        this.mDrawItem.m16118c(this.f12969d ? 1 : 0);
        this.mDrawItem.m16109a((short) this.f12968c);
        return this.mDrawItem;
    }

    public static List<List<C5147b>> polygonHoleInfo2BmGeo(List<PolygonHoleOptions> list) {
        int size = list.size();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            List<LatLng> holePoints = list.get(i11).getHolePoints();
            if (holePoints == null) {
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator<LatLng> it = holePoints.iterator();
            while (it.hasNext()) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                arrayList3.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            }
            arrayList.addAll(holePoints);
            iArr[i11] = holePoints.size();
            iArr2[i11] = i11;
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    public boolean isRemoved() {
        if (OverlayUtil.isOverlayUpgrade()) {
            BmLayer bmLayer = this.f12971f;
            if (bmLayer == null || bmLayer.m16139a(getName()) == null) {
                return true;
            }
            return false;
        }
        return this.listener.mo14301b(this);
    }

    public void remove() {
        BmDrawItem bmDrawItem;
        if (OverlayUtil.isOverlayUpgrade()) {
            BmLayer bmLayer = this.f12971f;
            if (bmLayer != null && (bmDrawItem = this.mDrawItem) != null) {
                bmLayer.m16143a(bmDrawItem);
                this.mDrawItem = null;
                this.f12971f.m16146b();
                return;
            }
            return;
        }
        this.listener.mo14300a(this);
    }

    /* renamed from: b */
    public static boolean m14455b(List<HoleOptions> list, Bundle bundle) {
        boolean zM14453a;
        boolean zM14459d;
        if (list == null || list.size() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (HoleOptions holeOptions : list) {
            if (holeOptions instanceof CircleHoleOptions) {
                arrayList.add((CircleHoleOptions) holeOptions);
            } else if (holeOptions instanceof PolygonHoleOptions) {
                arrayList2.add((PolygonHoleOptions) holeOptions);
            }
        }
        if (arrayList.size() != 0) {
            zM14453a = m14453a(arrayList, bundle);
            bundle.putInt("has_circle_hole", zM14453a ? 1 : 0);
        } else {
            bundle.putInt("has_circle_hole", 0);
            zM14453a = false;
        }
        if (arrayList2.size() != 0) {
            zM14459d = m14459d(arrayList2, bundle);
            bundle.putInt("has_polygon_hole", zM14459d ? 1 : 0);
        } else {
            bundle.putInt("has_polygon_hole", 0);
            zM14459d = false;
        }
        return zM14453a || zM14459d;
    }

    /* renamed from: a */
    public Bundle mo14462a() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.f12966a);
        bundle.putInt("type", this.type.ordinal());
        return bundle;
    }

    /* renamed from: d */
    private static boolean m14459d(List<PolygonHoleOptions> list, Bundle bundle) {
        int size = list.size();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            List<LatLng> holePoints = list.get(i11).getHolePoints();
            if (holePoints == null) {
                return false;
            }
            arrayList.addAll(holePoints);
            iArr[i11] = holePoints.size();
            iArr2[i11] = i11;
        }
        int size2 = arrayList.size();
        if (size2 == 0) {
            return false;
        }
        bundle.putIntArray("polygon_hole_count_array", iArr);
        bundle.putIntArray("polygon_hole_index_array", iArr2);
        double[] dArr = new double[size2];
        double[] dArr2 = new double[size2];
        for (int i12 = 0; i12 < size2; i12++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc((LatLng) arrayList.get(i12));
            dArr[i12] = geoPointLl2mc.getLongitudeE6();
            dArr2[i12] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("polygon_hole_x_array", dArr);
        bundle.putDoubleArray("polygon_hole_y_array", dArr2);
        return true;
    }

    /* renamed from: a */
    private static boolean m14453a(List<CircleHoleOptions> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            LatLng holeCenter = list.get(i11).getHoleCenter();
            int holeRadius = list.get(i11).getHoleRadius();
            if (holeCenter == null || holeRadius <= 0) {
                return false;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(holeCenter);
            dArr[i11] = geoPointLl2mc.getLongitudeE6();
            dArr2[i11] = geoPointLl2mc.getLatitudeE6();
            iArr[i11] = holeRadius;
            iArr2[i11] = i11;
        }
        bundle.putDoubleArray("circle_hole_x_array", dArr);
        bundle.putDoubleArray("circle_hole_y_array", dArr2);
        bundle.putIntArray("circle_hole_radius_array", iArr);
        bundle.putIntArray("circle_hole_index_array", iArr2);
        return true;
    }

    /* renamed from: c */
    public static void m14456c(int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i11 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i11 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i11 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i11 >>> 24) / 255.0f);
        bundle.putBundle("m_side_color", bundle2);
    }

    /* renamed from: b */
    public static void m14454b(int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i11 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i11 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i11 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i11 >>> 24) / 255.0f);
        bundle.putBundle("m_center_color", bundle2);
    }

    /* renamed from: a */
    public static void m14452a(int i11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i11 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i11 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i11 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i11 >>> 24) / 255.0f);
        bundle.putBundle("m_floorColor", bundle2);
    }
}
