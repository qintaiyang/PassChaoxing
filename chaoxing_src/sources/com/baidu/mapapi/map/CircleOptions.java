package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CircleOptions extends OverlayOptions {

    /* renamed from: a */
    private LatLng f12584a;

    /* renamed from: c */
    private int f12586c;

    /* renamed from: d */
    private Stroke f12587d;

    /* renamed from: g */
    private List<HoleOptions> f12590g;

    /* renamed from: h */
    private HoleOptions f12591h;

    /* renamed from: k */
    private int f12594k;

    /* renamed from: l */
    private int f12595l;

    /* renamed from: o */
    int f12598o;

    /* renamed from: q */
    Bundle f12600q;

    /* renamed from: b */
    private int f12585b = -16777216;

    /* renamed from: e */
    private boolean f12588e = false;

    /* renamed from: f */
    private int f12589f = 0;

    /* renamed from: i */
    private boolean f12592i = false;

    /* renamed from: j */
    private boolean f12593j = false;

    /* renamed from: m */
    private float f12596m = 0.5f;

    /* renamed from: n */
    private float f12597n = 0.2f;

    /* renamed from: p */
    boolean f12599p = true;

    public CircleOptions setColorWeight(float f11) {
        if (f11 > 0.0f && f11 < 1.0f) {
            this.f12597n = f11;
        }
        return this;
    }

    public CircleOptions setRadiusWeight(float f11) {
        if (f11 > 0.0f && f11 < 1.0f) {
            this.f12596m = f11;
        }
        return this;
    }

    public CircleOptions addHoleOption(HoleOptions holeOptions) {
        this.f12591h = holeOptions;
        return this;
    }

    public CircleOptions addHoleOptions(List<HoleOptions> list) {
        this.f12590g = list;
        return this;
    }

    public CircleOptions center(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: circle center can not be null");
        }
        this.f12584a = latLng;
        return this;
    }

    public CircleOptions dottedStroke(boolean z11) {
        this.f12588e = z11;
        return this;
    }

    public CircleOptions extraInfo(Bundle bundle) {
        this.f12600q = bundle;
        return this;
    }

    public CircleOptions fillColor(int i11) {
        this.f12585b = i11;
        return this;
    }

    public LatLng getCenter() {
        return this.f12584a;
    }

    public int getCenterColor() {
        return this.f12594k;
    }

    public float getColorWeight() {
        return this.f12597n;
    }

    public Bundle getExtraInfo() {
        return this.f12600q;
    }

    public int getFillColor() {
        return this.f12585b;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Circle circle = new Circle();
        circle.f12969d = this.f12599p;
        circle.f12968c = this.f12598o;
        circle.f12970e = this.f12600q;
        circle.f12563h = this.f12585b;
        circle.f12562g = this.f12584a;
        circle.f12564i = this.f12586c;
        circle.f12565j = this.f12587d;
        circle.f12566k = this.f12588e;
        circle.f12574s = this.f12589f;
        circle.f12567l = this.f12590g;
        circle.f12568m = this.f12591h;
        circle.f12569n = this.f12592i;
        circle.f12576u = this.f12594k;
        circle.f12577v = this.f12595l;
        circle.f12578w = this.f12596m;
        circle.f12579x = this.f12597n;
        circle.f12570o = this.f12593j;
        return circle;
    }

    public int getRadius() {
        return this.f12586c;
    }

    public float getRadiusWeight() {
        return this.f12596m;
    }

    public int getSideColor() {
        return this.f12595l;
    }

    public Stroke getStroke() {
        return this.f12587d;
    }

    public int getZIndex() {
        return this.f12598o;
    }

    public boolean isIsGradientCircle() {
        return this.f12592i;
    }

    public boolean isVisible() {
        return this.f12599p;
    }

    public CircleOptions radius(int i11) {
        this.f12586c = i11;
        return this;
    }

    public CircleOptions setCenterColor(int i11) {
        this.f12594k = i11;
        return this;
    }

    public CircleOptions setClickable(boolean z11) {
        this.f12593j = z11;
        return this;
    }

    public CircleOptions setIsGradientCircle(boolean z11) {
        this.f12592i = z11;
        return this;
    }

    public CircleOptions setSideColor(int i11) {
        this.f12595l = i11;
        return this;
    }

    public CircleOptions stroke(Stroke stroke) {
        this.f12587d = stroke;
        return this;
    }

    public CircleOptions visible(boolean z11) {
        this.f12599p = z11;
        return this;
    }

    public CircleOptions zIndex(int i11) {
        this.f12598o = i11;
        return this;
    }

    public CircleOptions dottedStrokeType(CircleDottedStrokeType circleDottedStrokeType) {
        this.f12589f = circleDottedStrokeType.ordinal();
        return this;
    }
}
