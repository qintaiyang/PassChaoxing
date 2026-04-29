package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class DotOptions extends OverlayOptions {

    /* renamed from: a */
    private LatLng f12604a;

    /* renamed from: d */
    int f12607d;

    /* renamed from: f */
    Bundle f12609f;

    /* renamed from: b */
    private int f12605b = -16777216;

    /* renamed from: c */
    private int f12606c = 5;

    /* renamed from: e */
    boolean f12608e = true;

    public DotOptions center(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: dot center can not be null");
        }
        this.f12604a = latLng;
        return this;
    }

    public DotOptions color(int i11) {
        this.f12605b = i11;
        return this;
    }

    public DotOptions extraInfo(Bundle bundle) {
        this.f12609f = bundle;
        return this;
    }

    public LatLng getCenter() {
        return this.f12604a;
    }

    public int getColor() {
        return this.f12605b;
    }

    public Bundle getExtraInfo() {
        return this.f12609f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Dot dot = new Dot();
        dot.f12969d = this.f12608e;
        dot.f12968c = this.f12607d;
        dot.f12970e = this.f12609f;
        dot.f12602h = this.f12605b;
        dot.f12601g = this.f12604a;
        dot.f12603i = this.f12606c;
        return dot;
    }

    public int getRadius() {
        return this.f12606c;
    }

    public int getZIndex() {
        return this.f12607d;
    }

    public boolean isVisible() {
        return this.f12608e;
    }

    public DotOptions radius(int i11) {
        if (i11 > 0) {
            this.f12606c = i11;
        }
        return this;
    }

    public DotOptions visible(boolean z11) {
        this.f12608e = z11;
        return this;
    }

    public DotOptions zIndex(int i11) {
        this.f12607d = i11;
        return this;
    }
}
