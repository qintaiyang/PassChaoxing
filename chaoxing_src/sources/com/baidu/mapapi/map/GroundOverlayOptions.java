package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class GroundOverlayOptions extends OverlayOptions {

    /* renamed from: a */
    private BitmapDescriptor f12642a;

    /* renamed from: b */
    private LatLng f12643b;

    /* renamed from: c */
    private int f12644c;

    /* renamed from: d */
    private int f12645d;

    /* renamed from: g */
    private LatLngBounds f12648g;

    /* renamed from: j */
    int f12651j;

    /* renamed from: l */
    Bundle f12653l;

    /* renamed from: e */
    private float f12646e = 0.5f;

    /* renamed from: f */
    private float f12647f = 0.5f;

    /* renamed from: h */
    private float f12649h = 1.0f;

    /* renamed from: i */
    private boolean f12650i = false;

    /* renamed from: k */
    boolean f12652k = true;

    public GroundOverlayOptions anchor(float f11, float f12) {
        if (f11 >= 0.0f && f11 <= 1.0f && f12 >= 0.0f && f12 <= 1.0f) {
            this.f12646e = f11;
            this.f12647f = f12;
        }
        return this;
    }

    public GroundOverlayOptions dimensions(int i11) {
        if (i11 <= 0) {
            this.f12644c = 0;
            this.f12645d = 0;
            return this;
        }
        this.f12644c = i11;
        this.f12645d = Integer.MAX_VALUE;
        return this;
    }

    public GroundOverlayOptions extraInfo(Bundle bundle) {
        this.f12653l = bundle;
        return this;
    }

    public float getAnchorX() {
        return this.f12646e;
    }

    public float getAnchorY() {
        return this.f12647f;
    }

    public LatLngBounds getBounds() {
        return this.f12648g;
    }

    public Bundle getExtraInfo() {
        return this.f12653l;
    }

    public int getHeight() {
        int i11 = this.f12645d;
        return i11 == Integer.MAX_VALUE ? (int) ((this.f12644c * this.f12642a.f12540a.getHeight()) / this.f12642a.f12540a.getWidth()) : i11;
    }

    public BitmapDescriptor getImage() {
        return this.f12642a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        LatLng latLng;
        int i11;
        GroundOverlay groundOverlay = new GroundOverlay();
        groundOverlay.f12969d = this.f12652k;
        groundOverlay.f12968c = this.f12651j;
        groundOverlay.f12970e = this.f12653l;
        BitmapDescriptor bitmapDescriptor = this.f12642a;
        if (bitmapDescriptor == null) {
            throw new IllegalStateException("BDMapSDKException: when you add ground overlay, you must set the image");
        }
        groundOverlay.f12632h = bitmapDescriptor;
        LatLngBounds latLngBounds = this.f12648g;
        if (latLngBounds == null && (latLng = this.f12643b) != null) {
            int i12 = this.f12644c;
            if (i12 <= 0 || (i11 = this.f12645d) <= 0) {
                throw new IllegalArgumentException("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
            }
            groundOverlay.f12633i = latLng;
            groundOverlay.f12636l = this.f12646e;
            groundOverlay.f12637m = this.f12647f;
            groundOverlay.f12634j = i12;
            groundOverlay.f12635k = i11;
            groundOverlay.f12631g = 2;
        } else {
            if (this.f12643b != null || latLngBounds == null) {
                throw new IllegalStateException("BDMapSDKException: when you add ground overlay, you must set one of position or bounds");
            }
            groundOverlay.f12638n = latLngBounds;
            groundOverlay.f12631g = 1;
        }
        groundOverlay.f12639o = this.f12649h;
        groundOverlay.f12641q = this.f12650i;
        return groundOverlay;
    }

    public LatLng getPosition() {
        return this.f12643b;
    }

    public float getTransparency() {
        return this.f12649h;
    }

    public int getWidth() {
        return this.f12644c;
    }

    public int getZIndex() {
        return this.f12651j;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: image can not be null");
        }
        this.f12642a = bitmapDescriptor;
        return this;
    }

    public boolean isVisible() {
        return this.f12652k;
    }

    public GroundOverlayOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f12643b = latLng;
        return this;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bounds can not be null");
        }
        this.f12648g = latLngBounds;
        return this;
    }

    public GroundOverlayOptions setClickable(boolean z11) {
        this.f12650i = z11;
        return this;
    }

    public GroundOverlayOptions transparency(float f11) {
        if (f11 <= 1.0f && f11 >= 0.0f) {
            this.f12649h = f11;
        }
        return this;
    }

    public GroundOverlayOptions visible(boolean z11) {
        this.f12652k = z11;
        return this;
    }

    public GroundOverlayOptions zIndex(int i11) {
        this.f12651j = i11;
        return this;
    }

    public GroundOverlayOptions dimensions(int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            this.f12644c = i11;
            this.f12645d = i12;
            return this;
        }
        this.f12644c = 0;
        this.f12645d = 0;
        return this;
    }
}
