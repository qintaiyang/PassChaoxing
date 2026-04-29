package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GradientLineOptions extends OverlayOptions {

    /* renamed from: a */
    private List<LatLng> f12624a;

    /* renamed from: b */
    private List<Integer> f12625b;

    /* renamed from: c */
    private List<Integer> f12626c;

    /* renamed from: d */
    private int f12627d = 5;

    /* renamed from: e */
    private boolean f12628e = true;

    /* renamed from: f */
    private LineDirectionCross180 f12629f = LineDirectionCross180.NONE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    public List<Integer> getColors() {
        return this.f12626c;
    }

    public List<Integer> getIndexs() {
        return this.f12625b;
    }

    public LineDirectionCross180 getLineDirectionCross180() {
        return this.f12629f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        GradientLine gradientLine = new GradientLine();
        gradientLine.f12622j = this.f12627d;
        gradientLine.f12969d = this.f12628e;
        gradientLine.f12623k = this.f12629f;
        List<LatLng> list = this.f12624a;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
        }
        gradientLine.f12619g = this.f12624a;
        List<Integer> list2 = this.f12626c;
        if (list2 == null) {
            throw new IllegalStateException("BDMapSDKException: colors list can not be null");
        }
        if (list2.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: colors list size can not be Equal to zero");
        }
        int[] iArr = new int[this.f12626c.size()];
        Iterator<Integer> it = this.f12626c.iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            iArr[i12] = it.next().intValue();
            i12++;
        }
        gradientLine.f12621i = iArr;
        List<Integer> list3 = this.f12625b;
        if (list3 == null) {
            throw new IllegalStateException("BDMapSDKException: Indexs list can not be null");
        }
        if (list3.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: Indexs list size can not be Equal to zero");
        }
        int[] iArr2 = new int[this.f12625b.size()];
        Iterator<Integer> it2 = this.f12625b.iterator();
        while (it2.hasNext()) {
            iArr2[i11] = it2.next().intValue();
            i11++;
        }
        gradientLine.f12620h = iArr2;
        return gradientLine;
    }

    public List<LatLng> getPoints() {
        return this.f12624a;
    }

    public int getWidth() {
        return this.f12627d;
    }

    public boolean isVisible() {
        return this.f12628e;
    }

    public GradientLineOptions setColorIndex(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not contains null");
        }
        if (list.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: indexs list size can not be Equal to zero");
        }
        this.f12625b = list;
        return this;
    }

    public GradientLineOptions setColorsValues(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not contains null");
        }
        if (list.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: colors list list size can not be Equal to zero");
        }
        this.f12626c = list;
        return this;
    }

    public GradientLineOptions setLineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f12629f = lineDirectionCross180;
        return this;
    }

    public GradientLineOptions setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f12624a = list;
        return this;
    }

    public GradientLineOptions setWidth(int i11) {
        if (i11 > 0) {
            this.f12627d = i11;
        }
        return this;
    }

    public GradientLineOptions visible(boolean z11) {
        this.f12628e = z11;
        return this;
    }
}
