package com.baidu.mapapi.map;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MultiPointOption extends OverlayOptions {

    /* renamed from: a */
    private List<MultiPointItem> f12936a;

    /* renamed from: b */
    private BitmapDescriptor f12937b;

    /* renamed from: c */
    private int f12938c;

    /* renamed from: d */
    private int f12939d;

    /* renamed from: e */
    private float f12940e = 0.5f;

    /* renamed from: f */
    private float f12941f = 0.5f;

    /* renamed from: g */
    private boolean f12942g = true;

    /* renamed from: h */
    private boolean f12943h = true;

    public MultiPointOption setAnchor(float f11, float f12) {
        if (f11 >= 0.0f && f11 <= 1.0f && f12 >= 0.0f && f12 <= 1.0f) {
            this.f12940e = f11;
            this.f12941f = f12;
        }
        return this;
    }

    public float getAnchorX() {
        return this.f12940e;
    }

    public float getAnchorY() {
        return this.f12941f;
    }

    public BitmapDescriptor getIcon() {
        return this.f12937b;
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f12936a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        MultiPoint multiPoint = new MultiPoint();
        multiPoint.f12927h = this.f12937b;
        List<MultiPointItem> list = this.f12936a;
        if (list == null) {
            throw new IllegalStateException("BDMapSDKException: when you add mMultiPointItems, you must set the mMultiPointItems");
        }
        multiPoint.f12926g = list;
        multiPoint.f12929j = this.f12939d;
        multiPoint.f12928i = this.f12938c;
        multiPoint.f12930k = this.f12940e;
        multiPoint.f12931l = this.f12941f;
        multiPoint.f12969d = this.f12942g;
        multiPoint.f12932m = this.f12943h;
        return multiPoint;
    }

    public int getPointSizeHeight() {
        return this.f12939d;
    }

    public int getPointSizeWidth() {
        return this.f12938c;
    }

    public boolean isVisible() {
        return this.f12942g;
    }

    public MultiPointOption setClickable(boolean z11) {
        this.f12943h = z11;
        return this;
    }

    public MultiPointOption setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint icon can not be null");
        }
        if (this.f12938c == 0) {
            this.f12938c = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.f12939d == 0) {
            this.f12939d = bitmapDescriptor.getBitmap().getHeight();
        }
        this.f12937b = bitmapDescriptor;
        return this;
    }

    public MultiPointOption setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not contains null");
        }
        this.f12936a = list;
        return this;
    }

    public MultiPointOption setPointSize(int i11, int i12) {
        if (this.f12938c <= 0 || this.f12939d <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
        }
        this.f12938c = i11;
        this.f12939d = i12;
        return this;
    }

    public MultiPointOption visible(boolean z11) {
        this.f12942g = z11;
        return this;
    }
}
