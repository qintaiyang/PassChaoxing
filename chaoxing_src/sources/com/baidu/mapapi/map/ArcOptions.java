package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class ArcOptions extends OverlayOptions {

    /* renamed from: d */
    private LatLng f12381d;

    /* renamed from: e */
    private LatLng f12382e;

    /* renamed from: f */
    private LatLng f12383f;

    /* renamed from: g */
    int f12384g;

    /* renamed from: i */
    Bundle f12386i;

    /* renamed from: a */
    private int f12378a = -16777216;

    /* renamed from: b */
    private int f12379b = 5;

    /* renamed from: c */
    private boolean f12380c = false;

    /* renamed from: h */
    boolean f12385h = true;

    public ArcOptions color(int i11) {
        this.f12378a = i11;
        return this;
    }

    public ArcOptions extraInfo(Bundle bundle) {
        this.f12386i = bundle;
        return this;
    }

    public int getColor() {
        return this.f12378a;
    }

    public LatLng getEndPoint() {
        return this.f12383f;
    }

    public Bundle getExtraInfo() {
        return this.f12386i;
    }

    public LatLng getMiddlePoint() {
        return this.f12382e;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Arc arc = new Arc();
        arc.f12969d = this.f12385h;
        arc.f12968c = this.f12384g;
        arc.f12970e = this.f12386i;
        arc.f12364g = this.f12378a;
        arc.f12365h = this.f12379b;
        arc.f12366i = this.f12381d;
        arc.f12367j = this.f12382e;
        arc.f12368k = this.f12383f;
        arc.f12369l = this.f12380c;
        return arc;
    }

    public LatLng getStartPoint() {
        return this.f12381d;
    }

    public int getWidth() {
        return this.f12379b;
    }

    public int getZIndex() {
        return this.f12384g;
    }

    public boolean isVisible() {
        return this.f12385h;
    }

    public ArcOptions points(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        if (latLng == null || latLng2 == null || latLng3 == null) {
            throw new IllegalArgumentException("BDMapSDKException: start and middle and end points can not be null");
        }
        if (latLng == latLng2 || latLng == latLng3 || latLng2 == latLng3) {
            throw new IllegalArgumentException("BDMapSDKException: start and middle and end points can not be same");
        }
        this.f12381d = latLng;
        this.f12382e = latLng2;
        this.f12383f = latLng3;
        return this;
    }

    public ArcOptions setClickable(boolean z11) {
        this.f12380c = z11;
        return this;
    }

    public ArcOptions visible(boolean z11) {
        this.f12385h = z11;
        return this;
    }

    public ArcOptions width(int i11) {
        if (i11 > 0) {
            this.f12379b = i11;
        }
        return this;
    }

    public ArcOptions zIndex(int i11) {
        this.f12384g = i11;
        return this;
    }
}
