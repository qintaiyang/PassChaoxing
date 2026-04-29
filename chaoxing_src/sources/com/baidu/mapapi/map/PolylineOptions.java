package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class PolylineOptions extends OverlayOptions {

    /* renamed from: b */
    private List<LatLng> f13041b;

    /* renamed from: c */
    private List<Integer> f13042c;

    /* renamed from: d */
    private List<Integer> f13043d;

    /* renamed from: f */
    private BitmapDescriptor f13045f;

    /* renamed from: g */
    private List<BitmapDescriptor> f13046g;

    /* renamed from: j */
    int f13049j;

    /* renamed from: n */
    Bundle f13053n;

    /* renamed from: y */
    private int f13064y;

    /* renamed from: z */
    private int f13065z;

    /* renamed from: a */
    private int f13040a = -16777216;

    /* renamed from: e */
    private int f13044e = 5;

    /* renamed from: h */
    private boolean f13047h = true;

    /* renamed from: i */
    private boolean f13048i = false;

    /* renamed from: k */
    boolean f13050k = true;

    /* renamed from: l */
    private boolean f13051l = false;

    /* renamed from: m */
    private boolean f13052m = true;

    /* renamed from: o */
    private int f13054o = 0;

    /* renamed from: p */
    private LineJoinType f13055p = LineJoinType.LineJoinRound;

    /* renamed from: q */
    private LineCapType f13056q = LineCapType.LineCapButt;

    /* renamed from: r */
    private boolean f13057r = true;

    /* renamed from: s */
    private boolean f13058s = false;

    /* renamed from: t */
    private boolean f13059t = false;

    /* renamed from: u */
    private LineDirectionCross180 f13060u = LineDirectionCross180.NONE;

    /* renamed from: v */
    private LineBloomType f13061v = LineBloomType.NONE;

    /* renamed from: w */
    private float f13062w = 5.0f;

    /* renamed from: x */
    private int f13063x = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineBloomType {
        NONE,
        GradientA,
        BLUR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineCapType {
        LineCapButt,
        LineCapRound
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineJoinType {
        LineJoinBevel,
        LineJoinMiter,
        LineJoinRound,
        LineJoinBerzier
    }

    public PolylineOptions setBloomBlurTimes(int i11) {
        if (i11 < 1) {
            i11 = 1;
        }
        if (i11 > 10) {
            i11 = 10;
        }
        this.f13063x = i11;
        return this;
    }

    /* renamed from: a */
    private Polyline m14476a(Polyline polyline) {
        polyline.f12969d = this.f13050k;
        polyline.f13015F = this.f13060u;
        polyline.f13018h = this.f13041b;
        polyline.f13022l = this.f13044e;
        polyline.f13032v = this.f13059t;
        List<Integer> list = this.f13043d;
        if (list == null || list.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: colors array can not be null");
        }
        List<LatLng> list2 = this.f13041b;
        if (list2 == null || list2.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: mPoints array can not be null");
        }
        int[] iArr = new int[this.f13043d.size()];
        Iterator<Integer> it = this.f13043d.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        polyline.f13020j = iArr;
        return polyline;
    }

    public PolylineOptions bloomAlpha(int i11) {
        if (i11 > 255 || i11 < 0) {
            i11 = 255;
        }
        this.f13065z = i11;
        return this;
    }

    public PolylineOptions bloomType(LineBloomType lineBloomType) {
        this.f13061v = lineBloomType;
        return this;
    }

    public PolylineOptions bloomWidth(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f13064y = i11;
        return this;
    }

    public PolylineOptions clickable(boolean z11) {
        this.f13052m = z11;
        return this;
    }

    public PolylineOptions color(int i11) {
        this.f13040a = i11;
        return this;
    }

    public PolylineOptions colorsValues(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not contains null");
        }
        this.f13043d = list;
        return this;
    }

    public PolylineOptions customTexture(BitmapDescriptor bitmapDescriptor) {
        this.f13045f = bitmapDescriptor;
        return this;
    }

    public PolylineOptions customTextureList(List<BitmapDescriptor> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: customTexture list can not be null");
        }
        if (list.size() == 0) {
            Log.e("baidumapsdk", "custom texture list is empty,the texture will not work");
        }
        Iterator<BitmapDescriptor> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                Log.e("baidumapsdk", "the custom texture item is null,it will be discard");
            }
        }
        this.f13046g = list;
        return this;
    }

    public PolylineOptions dottedLine(boolean z11) {
        this.f13051l = z11;
        return this;
    }

    public PolylineOptions extraInfo(Bundle bundle) {
        this.f13053n = bundle;
        return this;
    }

    public PolylineOptions focus(boolean z11) {
        this.f13047h = z11;
        return this;
    }

    public int getColor() {
        return this.f13040a;
    }

    public BitmapDescriptor getCustomTexture() {
        return this.f13045f;
    }

    public List<BitmapDescriptor> getCustomTextureList() {
        return this.f13046g;
    }

    public Bundle getExtraInfo() {
        return this.f13053n;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Polyline polyline = new Polyline();
        List<LatLng> list = this.f13041b;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add polyline, you must at least supply 2 points");
        }
        polyline.f13016G = this.f13061v;
        polyline.f13033w = this.f13064y;
        polyline.f13034x = this.f13065z;
        polyline.f13035y = this.f13062w;
        polyline.f13036z = this.f13063x;
        boolean z11 = this.f13059t;
        if (z11) {
            polyline.type = EnumC4987d.gradientLine;
            return m14476a(polyline);
        }
        polyline.f12969d = this.f13050k;
        polyline.f13023m = this.f13051l;
        polyline.f12968c = this.f13049j;
        polyline.f12970e = this.f13053n;
        polyline.f13018h = this.f13041b;
        polyline.f13017g = this.f13040a;
        polyline.f13022l = this.f13044e;
        polyline.f13027q = this.f13045f;
        polyline.f13028r = this.f13046g;
        polyline.f13024n = this.f13047h;
        polyline.f13025o = this.f13048i;
        polyline.f13026p = this.f13052m;
        polyline.f13030t = this.f13057r;
        polyline.f13031u = this.f13058s;
        polyline.f13032v = z11;
        polyline.f13029s = this.f13054o;
        polyline.f13014E = this.f13055p;
        polyline.f13013D = this.f13056q;
        polyline.f13015F = this.f13060u;
        List<Integer> list2 = this.f13042c;
        if (list2 != null && list2.size() < this.f13041b.size() - 1) {
            ArrayList arrayList = new ArrayList((this.f13041b.size() - 1) - this.f13042c.size());
            List<Integer> list3 = this.f13042c;
            list3.addAll(list3.size(), arrayList);
        }
        List<Integer> list4 = this.f13042c;
        int i11 = 0;
        if (list4 != null && list4.size() > 0) {
            int[] iArr = new int[this.f13042c.size()];
            Iterator<Integer> it = this.f13042c.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                iArr[i12] = it.next().intValue();
                i12++;
            }
            polyline.f13019i = iArr;
        }
        List<Integer> list5 = this.f13043d;
        if (list5 != null && list5.size() < this.f13041b.size() - 1) {
            ArrayList arrayList2 = new ArrayList((this.f13041b.size() - 1) - this.f13043d.size());
            List<Integer> list6 = this.f13043d;
            list6.addAll(list6.size(), arrayList2);
        }
        List<Integer> list7 = this.f13043d;
        if (list7 != null && list7.size() > 0) {
            int[] iArr2 = new int[this.f13043d.size()];
            Iterator<Integer> it2 = this.f13043d.iterator();
            while (it2.hasNext()) {
                iArr2[i11] = it2.next().intValue();
                i11++;
            }
            polyline.f13020j = iArr2;
        }
        return polyline;
    }

    public List<LatLng> getPoints() {
        return this.f13041b;
    }

    public List<Integer> getTextureIndexs() {
        return this.f13042c;
    }

    public int getWidth() {
        return this.f13044e;
    }

    public int getZIndex() {
        return this.f13049j;
    }

    public boolean isDottedLine() {
        return this.f13051l;
    }

    public boolean isFocus() {
        return this.f13047h;
    }

    public PolylineOptions isGeodesic(boolean z11) {
        this.f13058s = z11;
        return this;
    }

    public PolylineOptions isGradient(boolean z11) {
        this.f13059t = z11;
        return this;
    }

    public PolylineOptions isThined(boolean z11) {
        this.f13057r = z11;
        return this;
    }

    public boolean isVisible() {
        return this.f13050k;
    }

    public PolylineOptions keepScale(boolean z11) {
        this.f13048i = z11;
        return this;
    }

    public PolylineOptions lineCapType(LineCapType lineCapType) {
        this.f13056q = lineCapType;
        return this;
    }

    public PolylineOptions lineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f13060u = lineDirectionCross180;
        return this;
    }

    public PolylineOptions lineJoinType(LineJoinType lineJoinType) {
        this.f13055p = lineJoinType;
        return this;
    }

    public PolylineOptions points(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f13041b = list;
        return this;
    }

    public PolylineOptions setBloomGradientASpeed(float f11) {
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        if (f11 > 10.0f) {
            f11 = 10.0f;
        }
        this.f13062w = f11;
        return this;
    }

    public PolylineOptions textureIndex(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: index list can not contains null");
        }
        this.f13042c = list;
        return this;
    }

    public PolylineOptions visible(boolean z11) {
        this.f13050k = z11;
        return this;
    }

    public PolylineOptions width(int i11) {
        if (i11 > 0) {
            this.f13044e = i11;
        }
        return this;
    }

    public PolylineOptions zIndex(int i11) {
        this.f13049j = i11;
        return this;
    }

    public PolylineOptions dottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.f13054o = polylineDottedLineType.ordinal();
        return this;
    }
}
