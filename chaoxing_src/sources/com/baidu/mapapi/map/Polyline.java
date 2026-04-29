package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4989f;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmGradientLine;
import com.baidu.platform.comapi.bmsdk.BmPolyline;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import java.util.ArrayList;
import java.util.List;
import me.C37737b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Polyline extends Overlay {

    /* renamed from: A */
    private BmBaseLine f13010A;

    /* renamed from: B */
    private BmLineStyle f13011B;

    /* renamed from: C */
    private BmGeoElement f13012C;

    /* renamed from: g */
    int f13017g;

    /* renamed from: h */
    List<LatLng> f13018h;

    /* renamed from: i */
    int[] f13019i;

    /* renamed from: j */
    int[] f13020j;

    /* renamed from: k */
    List<Integer> f13021k;

    /* renamed from: q */
    BitmapDescriptor f13027q;

    /* renamed from: r */
    List<BitmapDescriptor> f13028r;

    /* renamed from: w */
    int f13033w;

    /* renamed from: x */
    int f13034x;

    /* renamed from: l */
    int f13022l = 5;

    /* renamed from: m */
    boolean f13023m = false;

    /* renamed from: n */
    boolean f13024n = false;

    /* renamed from: o */
    boolean f13025o = true;

    /* renamed from: p */
    boolean f13026p = true;

    /* renamed from: s */
    int f13029s = 0;

    /* renamed from: t */
    boolean f13030t = true;

    /* renamed from: u */
    boolean f13031u = false;

    /* renamed from: v */
    boolean f13032v = false;

    /* renamed from: y */
    float f13035y = 5.0f;

    /* renamed from: z */
    int f13036z = 1;

    /* renamed from: D */
    PolylineOptions.LineCapType f13013D = PolylineOptions.LineCapType.LineCapButt;

    /* renamed from: E */
    PolylineOptions.LineJoinType f13014E = PolylineOptions.LineJoinType.LineJoinRound;

    /* renamed from: F */
    PolylineOptions.LineDirectionCross180 f13015F = PolylineOptions.LineDirectionCross180.NONE;

    /* renamed from: G */
    PolylineOptions.LineBloomType f13016G = PolylineOptions.LineBloomType.NONE;

    /* renamed from: a */
    private static void m14470a(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
        bundle.putInt("total", 1);
    }

    /* renamed from: b */
    private Bundle m14472b(boolean z11, String str) {
        if (z11) {
            Bundle bundle = new Bundle();
            bundle.putInt("total", 1);
            String str2 = this.f13029s == 1 ? "CircleDashTexture.png" : "lineDashTexture.png";
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (bitmapDescriptorFromAsset != null) {
                bundle.putBundle("texture_0", bitmapDescriptorFromAsset.m14340a());
            }
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        int i11 = 0;
        for (int i12 = 0; i12 < this.f13028r.size(); i12++) {
            if (this.f13028r.get(i12) != null) {
                bundle2.putBundle("texture_" + String.valueOf(i11), this.f13028r.get(i12).m14340a());
                i11++;
            }
        }
        bundle2.putInt("total", i11);
        return bundle2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.Polyline$a */
    public static /* synthetic */ class C4863a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13037a;

        /* renamed from: b */
        static final /* synthetic */ int[] f13038b;

        static {
            int[] iArr = new int[PolylineOptions.LineCapType.values().length];
            f13038b = iArr;
            try {
                iArr[PolylineOptions.LineCapType.LineCapButt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13038b[PolylineOptions.LineCapType.LineCapRound.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PolylineOptions.LineJoinType.values().length];
            f13037a = iArr2;
            try {
                iArr2[PolylineOptions.LineJoinType.LineJoinBevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13037a[PolylineOptions.LineJoinType.LineJoinMiter.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13037a[PolylineOptions.LineJoinType.LineJoinRound.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: c */
    private static void m14474c(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_indexs", iArr);
    }

    /* renamed from: d */
    private static void m14475d(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("traffic_array", iArr);
    }

    public int getBloomAlpha() {
        return this.f13034x;
    }

    public int getBloomBlurTimes() {
        return this.f13036z;
    }

    public float getBloomGradientASpeed() {
        return this.f13035y;
    }

    public int getBloomWidth() {
        int i11 = this.f13033w;
        return i11 == 0 ? this.f13022l * 2 : i11;
    }

    public int getColor() {
        return this.f13017g;
    }

    public int[] getColorList() {
        return this.f13020j;
    }

    public int getDottedLineType() {
        return this.f13029s;
    }

    public PolylineOptions.LineBloomType getLineBloomType() {
        return this.f13016G;
    }

    public PolylineOptions.LineCapType getLineCapType() {
        return this.f13013D;
    }

    public PolylineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.f13015F;
    }

    public PolylineOptions.LineJoinType getLineJoinType() {
        return this.f13014E;
    }

    public List<LatLng> getPoints() {
        return this.f13018h;
    }

    public BitmapDescriptor getTexture() {
        return this.f13027q;
    }

    public int getWidth() {
        return this.f13022l;
    }

    public boolean isClickable() {
        return this.f13026p;
    }

    public boolean isDottedLine() {
        return this.f13023m;
    }

    public boolean isFocus() {
        return this.f13024n;
    }

    public boolean isGeodesic() {
        return this.f13031u;
    }

    public boolean isGradient() {
        return this.f13032v;
    }

    public boolean isIsKeepScale() {
        return this.f13025o;
    }

    public boolean isThined() {
        return this.f13030t;
    }

    public void setBloomAlpha(int i11) {
        if (i11 > 255 || i11 < 0) {
            i11 = 255;
        }
        this.f13034x = i11;
        this.listener.mo14302c(this);
    }

    public void setBloomBlurTimes(int i11) {
        if (i11 > 10) {
            i11 = 10;
        }
        if (i11 < 1) {
            i11 = 1;
        }
        this.f13036z = i11;
        this.listener.mo14302c(this);
    }

    public void setBloomGradientASpeed(float f11) {
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        if (f11 > 10.0f) {
            f11 = 10.0f;
        }
        this.f13035y = f11;
        this.listener.mo14302c(this);
    }

    public void setBloomWidth(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f13033w = i11;
        this.listener.mo14302c(this);
    }

    public void setClickable(boolean z11) {
        this.f13026p = z11;
        this.listener.mo14302c(this);
    }

    public void setColor(int i11) {
        this.f13017g = i11;
        this.listener.mo14302c(this);
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: colorList can not empty");
        }
        this.f13020j = iArr;
    }

    public void setDottedLine(boolean z11) {
        this.f13023m = z11;
        this.listener.mo14302c(this);
    }

    public void setFocus(boolean z11) {
        this.f13024n = z11;
        this.listener.mo14302c(this);
    }

    public void setGeodesic(boolean z11) {
        this.f13031u = z11;
        this.listener.mo14302c(this);
    }

    public void setGradient(boolean z11) {
        this.f13032v = z11;
        this.listener.mo14302c(this);
    }

    public void setIndexs(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: indexList can not empty");
        }
        this.f13019i = iArr;
    }

    public void setIsKeepScale(boolean z11) {
        this.f13025o = z11;
    }

    public void setLineBloomType(PolylineOptions.LineBloomType lineBloomType) {
        this.f13016G = lineBloomType;
        this.listener.mo14302c(this);
    }

    public void setLineCapType(PolylineOptions.LineCapType lineCapType) {
        this.f13013D = lineCapType;
        this.listener.mo14302c(this);
    }

    public void setLineDirectionCross180(PolylineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.f13015F = lineDirectionCross180;
    }

    public void setLineJoinType(PolylineOptions.LineJoinType lineJoinType) {
        this.f13014E = lineJoinType;
        this.listener.mo14302c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2 or more than 10000");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f13018h = list;
        this.listener.mo14302c(this);
    }

    public void setTexture(BitmapDescriptor bitmapDescriptor) {
        this.f13027q = bitmapDescriptor;
        this.listener.mo14302c(this);
    }

    public void setTextureList(List<BitmapDescriptor> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: textureList can not empty");
        }
        this.f13028r = list;
    }

    public void setThined(boolean z11) {
        this.f13030t = z11;
        this.listener.mo14302c(this);
    }

    public void setWidth(int i11) {
        if (i11 > 0) {
            this.f13022l = i11;
            this.listener.mo14302c(this);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        int[] iArr;
        if (this.f13032v) {
            this.f13010A = new BmGradientLine();
        } else {
            this.f13010A = new BmPolyline();
        }
        this.f13010A.m16058a(this);
        setDrawItem(this.f13010A);
        super.toDrawItem();
        List<LatLng> list = this.f13018h;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 1;
        List<LatLng> listM15074b = (this.f13031u && this.f13018h.size() == 2) ? C4989f.m15074b(this.f13018h.get(0), this.f13018h.get(1)) : this.f13018h;
        Bundle bundle = new Bundle();
        m14469a(listM15074b, this.f13015F, bundle);
        if (bundle.containsKey("x_array") && bundle.containsKey("y_array")) {
            double[] doubleArray = bundle.getDoubleArray("x_array");
            double[] doubleArray2 = bundle.getDoubleArray("y_array");
            for (int i13 = 0; i13 < doubleArray.length; i13++) {
                arrayList.add(new C5147b(doubleArray[i13], doubleArray2[i13]));
            }
        }
        BmGeoElement bmGeoElement = new BmGeoElement(0);
        this.f13012C = bmGeoElement;
        bmGeoElement.m16124a(arrayList);
        BmLineStyle bmLineStyle = new BmLineStyle();
        this.f13011B = bmLineStyle;
        bmLineStyle.m16201d(this.f13022l);
        this.f13010A.m16067f(m14467a(this.f13014E));
        this.f13010A.m16071j(m14466a(this.f13013D));
        this.f13010A.m16066e(m14466a(this.f13013D));
        this.f13010A.m16068g(this.f13016G.ordinal());
        this.f13010A.m16063d(this.f13033w / 2);
        this.f13010A.m16060b(this.f13034x);
        this.f13010A.m16064d(this.f13036z);
        this.f13010A.m16062c(this.f13035y);
        this.f13010A.m16069h(this.f13015F.ordinal());
        this.f13010A.m16114a(this.f13026p);
        this.f13021k = new ArrayList();
        if (this.f13032v && (iArr = this.f13020j) != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.f13020j;
                if (i11 >= iArr2.length) {
                    break;
                }
                this.f13021k.add(Integer.valueOf(iArr2[i11]));
                i11++;
            }
            for (int size = this.f13021k.size(); size < this.f13018h.size(); size++) {
                List<Integer> list2 = this.f13021k;
                list2.add(list2.get(list2.size() - 1));
            }
            this.f13012C.m16121a(1, this.f13021k);
            this.f13012C.m16122a(this.f13011B);
            this.f13010A.m16059a(this.f13012C);
            return this.f13010A;
        }
        if (this.f13031u) {
            this.f13030t = false;
            this.f13032v = false;
        }
        if (this.f13030t) {
            this.f13010A.m16072k(2);
            this.f13010A.m16065e(4.0f);
            this.f13010A.m16070i(32);
            this.f13010A.m16070i(16);
        }
        if (this.f13023m) {
            setDottedBitmapResource(this.f13011B, this.f13029s);
            this.f13011B.m16200c(5);
        } else {
            this.f13011B.m16199b(0);
        }
        List<BitmapDescriptor> list3 = this.f13028r;
        if (list3 != null && list3.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            while (i12 < this.f13018h.size()) {
                ArrayList arrayList4 = new ArrayList();
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13018h.get(i12 - 1));
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f13018h.get(i12));
                C5147b c5147b = new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6());
                C5147b c5147b2 = new C5147b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6());
                arrayList4.add(c5147b);
                arrayList4.add(c5147b2);
                arrayList2.add(arrayList4);
                i12++;
            }
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                BmGeoElement bmGeoElement2 = new BmGeoElement();
                BmLineStyle bmLineStyle2 = new BmLineStyle();
                bmLineStyle2.m16201d(this.f13022l);
                int[] iArr3 = this.f13019i;
                bmLineStyle2.m16198a(new BmBitmapResource(((iArr3 == null || i14 >= iArr3.length) ? this.f13028r.get(0) : this.f13028r.get(iArr3[i14])).getBitmap()));
                bmGeoElement2.m16122a(bmLineStyle2);
                bmGeoElement2.m16124a((List<C5147b>) arrayList2.get(i14));
                arrayList3.add(bmGeoElement2);
                this.f13010A.m16059a(bmGeoElement2);
                i14++;
            }
        } else if (this.f13020j != null) {
            int i15 = 0;
            while (true) {
                int[] iArr4 = this.f13020j;
                if (i15 >= iArr4.length) {
                    break;
                }
                this.f13021k.add(Integer.valueOf(iArr4[i15]));
                i15++;
            }
            for (int size2 = this.f13021k.size(); size2 < this.f13018h.size(); size2++) {
                List<Integer> list4 = this.f13021k;
                list4.add(list4.get(list4.size() - 1));
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            while (i12 < this.f13018h.size()) {
                ArrayList arrayList7 = new ArrayList();
                GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.f13018h.get(i12 - 1));
                GeoPoint geoPointLl2mc4 = CoordUtil.ll2mc(this.f13018h.get(i12));
                C5147b c5147b3 = new C5147b(geoPointLl2mc3.getLongitudeE6(), geoPointLl2mc3.getLatitudeE6());
                C5147b c5147b4 = new C5147b(geoPointLl2mc4.getLongitudeE6(), geoPointLl2mc4.getLatitudeE6());
                arrayList7.add(c5147b3);
                arrayList7.add(c5147b4);
                arrayList5.add(arrayList7);
                i12++;
            }
            while (i11 < arrayList5.size()) {
                BmGeoElement bmGeoElement3 = new BmGeoElement();
                BmLineStyle bmLineStyle3 = new BmLineStyle();
                bmLineStyle3.m16201d(this.f13022l);
                if (this.f13023m) {
                    setDottedBitmapResource(bmLineStyle3, this.f13029s);
                    bmLineStyle3.m16200c(5);
                }
                bmLineStyle3.m16197a(this.f13021k.get(i11).intValue());
                bmGeoElement3.m16122a(bmLineStyle3);
                bmGeoElement3.m16124a((List<C5147b>) arrayList5.get(i11));
                arrayList6.add(bmGeoElement3);
                this.f13010A.m16059a(bmGeoElement3);
                i11++;
            }
        } else {
            BitmapDescriptor bitmapDescriptor = this.f13027q;
            if (bitmapDescriptor != null) {
                this.f13011B.m16198a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
            } else {
                this.f13011B.m16201d(this.f13022l);
                this.f13011B.m16197a(this.f13017g);
            }
            this.f13012C.m16122a(this.f13011B);
            this.f13010A.m16059a(this.f13012C);
        }
        return this.f13010A;
    }

    public Polyline() {
        this.type = EnumC4987d.polyline;
    }

    public void setDottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.f13029s = polylineDottedLineType.ordinal();
        this.listener.mo14302c(this);
    }

    /* renamed from: a */
    private static int m14467a(PolylineOptions.LineJoinType lineJoinType) {
        int i11 = C4863a.f13037a[lineJoinType.ordinal()];
        if (i11 == 1) {
            return 2048;
        }
        if (i11 != 2) {
            return i11 != 3 ? 2048 : 4096;
        }
        return 8192;
    }

    /* renamed from: a */
    private static int m14466a(PolylineOptions.LineCapType lineCapType) {
        int i11 = C4863a.f13038b[lineCapType.ordinal()];
        return (i11 == 1 || i11 != 2) ? 2 : 4;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        List<LatLng> list = this.f13018h;
        if (list != null && list.size() >= 2) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13018h.get(0));
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt("width", this.f13022l);
            bundle.putInt("isClickable", this.f13026p ? 1 : 0);
            bundle.putInt("lineBloomType", this.f13016G.ordinal());
            bundle.putInt("lineBloomWidth", this.f13033w);
            bundle.putInt("lineBloomAlpha", this.f13034x);
            bundle.putFloat("lineBloomGradientASPeed", this.f13035y);
            bundle.putInt("lineBloomBlurTimes", this.f13036z);
            if (this.f13032v) {
                return m14471b(bundle);
            }
            if (this.f13031u && this.f13018h.size() == 2) {
                this.f13018h = C4989f.m15074b(this.f13018h.get(0), this.f13018h.get(1));
            }
            m14469a(this.f13018h, this.f13015F, bundle);
            Overlay.m14458d(this.f13017g, bundle);
            m14475d(this.f13019i, bundle);
            m14470a(this.f13020j, bundle);
            int[] iArr = this.f13019i;
            if (iArr != null && iArr.length > 0 && iArr.length > this.f13018h.size() - 1) {
                Log.e("baidumapsdk", "the size of textureIndexs is larger than the size of points");
            }
            bundle.putInt("dotline", this.f13023m ? 1 : 0);
            bundle.putInt(C37737b.f139182p, this.f13024n ? 1 : 0);
            if (this.f13031u) {
                this.f13030t = false;
                this.f13032v = false;
            }
            bundle.putInt("isThined", this.f13030t ? 1 : 0);
            bundle.putInt("isGradient", this.f13032v ? 1 : 0);
            bundle.putInt("lineJoinType", this.f13014E.ordinal());
            bundle.putInt("lineCapType", this.f13013D.ordinal());
            bundle.putInt("lineDirectionCross180", this.f13015F.ordinal());
            try {
                String str = "line_texture.png";
                if (this.f13027q != null) {
                    bundle.putInt("custom", 1);
                    bundle.putBundle("image_info", m14468a(false, (String) null));
                } else {
                    if (this.f13023m) {
                        bundle.putBundle("image_info", m14468a(true, (String) null));
                        bundle.putInt("dotted_line_type", this.f13029s);
                    } else {
                        bundle.putBundle("image_info", m14468a(true, "line_texture.png"));
                    }
                    bundle.putInt("custom", 0);
                }
                if (this.f13028r != null) {
                    bundle.putInt("customlist", 1);
                    bundle.putBundle("image_info_list", m14472b(false, (String) null));
                } else {
                    if (this.f13023m) {
                        str = null;
                    }
                    int[] iArr2 = this.f13020j;
                    if (iArr2 != null && iArr2.length > 0) {
                        bundle.putBundle("image_info_list", m14472b(true, str));
                    } else {
                        BitmapDescriptor bitmapDescriptor = this.f13027q;
                        if (bitmapDescriptor != null) {
                            bundle.putBundle("image_info", bitmapDescriptor.m14340a());
                            bundle.putInt("dotline", 0);
                        } else {
                            bundle.putBundle("image_info", m14468a(true, str));
                        }
                    }
                    bundle.putInt("customlist", 0);
                }
                bundle.putInt("keep", this.f13025o ? 1 : 0);
                return bundle;
            } catch (Exception unused) {
                Log.e("baidumapsdk", "load texture resource failed!");
                bundle.putInt("dotline", 0);
                return bundle;
            }
        }
        throw new IllegalStateException("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
    }

    /* renamed from: b */
    private Bundle m14471b(Bundle bundle) {
        int[] iArr = this.f13020j;
        if (iArr != null) {
            if (iArr.length != 0) {
                m14473b(iArr, bundle);
                m14469a(this.f13018h, this.f13015F, bundle);
                int length = this.f13020j.length;
                int[] iArr2 = new int[length];
                for (int i11 = 0; i11 < length; i11++) {
                    iArr2[i11] = i11;
                }
                if (this.f13018h.size() == this.f13020j.length) {
                    iArr2[r2.length - 1] = r2.length - 2;
                }
                m14474c(iArr2, bundle);
                return bundle;
            }
            throw new IllegalStateException("BDMapSDKException: colors array size can not be Equal to zero");
        }
        throw new IllegalStateException("BDMapSDKException: colors array can not be null");
    }

    /* renamed from: b */
    private static void m14473b(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
    }

    /* renamed from: a */
    private Bundle m14468a(boolean z11, String str) {
        if (z11) {
            String str2 = this.f13029s == 1 ? "CircleDashTexture.png" : "lineDashTexture.png";
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (bitmapDescriptorFromAsset != null) {
                return bitmapDescriptorFromAsset.m14340a();
            }
        }
        return this.f13027q.m14340a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m14469a(List<LatLng> list, PolylineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        LatLng latLng;
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i11 = 0; i11 < size; i11++) {
            LatLng latLng2 = list.get(i11);
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_EAST_TO_WEST) {
                double d11 = latLng2.longitude;
                if (d11 < 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d11 + 360.0d);
                } else if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_WEST_TO_EAST) {
                    double d12 = latLng2.longitude;
                    if (d12 > 0.0d) {
                        latLng = new LatLng(latLng2.latitude, d12 - 360.0d);
                    }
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
}
