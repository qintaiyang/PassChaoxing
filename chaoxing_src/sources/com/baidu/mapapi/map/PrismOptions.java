package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PrismOptions extends OverlayOptions {

    /* renamed from: a */
    private float f13080a;

    /* renamed from: b */
    private List<LatLng> f13081b;

    /* renamed from: e */
    private BitmapDescriptor f13084e;

    /* renamed from: g */
    int f13086g;

    /* renamed from: c */
    private int f13082c = -16777216;

    /* renamed from: d */
    private int f13083d = -16777216;

    /* renamed from: f */
    boolean f13085f = true;

    public PrismOptions customSideImage(BitmapDescriptor bitmapDescriptor) {
        this.f13084e = bitmapDescriptor;
        return this;
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.f13084e;
    }

    public float getHeight() {
        return this.f13080a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Prism prism = new Prism();
        prism.f12969d = this.f13085f;
        prism.f13077n = this.f13084e;
        prism.f13070g = this.f13080a;
        List<LatLng> list = this.f13081b;
        if (list == null || list.size() <= 3) {
            throw new IllegalStateException("BDMapSDKException: when you add prism, you must at least supply 4 points");
        }
        prism.f13073j = this.f13081b;
        prism.f13076m = this.f13083d;
        prism.f13075l = this.f13082c;
        return prism;
    }

    public List<LatLng> getPoints() {
        return this.f13081b;
    }

    public int getShowLevel() {
        return this.f13086g;
    }

    public int getSideFaceColor() {
        return this.f13083d;
    }

    public int getTopFaceColor() {
        return this.f13082c;
    }

    public boolean isVisible() {
        return this.f13085f;
    }

    public PrismOptions setHeight(float f11) {
        this.f13080a = f11;
        return this;
    }

    public PrismOptions setPoints(List<LatLng> list) {
        this.f13081b = list;
        return this;
    }

    public PrismOptions setShowLevel(int i11) {
        this.f13086g = i11;
        return this;
    }

    public PrismOptions setSideFaceColor(int i11) {
        this.f13083d = i11;
        return this;
    }

    public PrismOptions setTopFaceColor(int i11) {
        this.f13082c = i11;
        return this;
    }

    public PrismOptions visible(boolean z11) {
        this.f13085f = z11;
        return this;
    }
}
