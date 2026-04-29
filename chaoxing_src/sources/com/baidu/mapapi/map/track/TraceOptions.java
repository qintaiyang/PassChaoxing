package com.baidu.mapapi.map.track;

import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TraceOptions {

    /* renamed from: c */
    private List<LatLng> f13327c;

    /* renamed from: d */
    private int[] f13328d;

    /* renamed from: g */
    private boolean f13331g;

    /* renamed from: h */
    private int f13332h;

    /* renamed from: m */
    private BitmapDescriptor f13337m;

    /* renamed from: p */
    private BM3DModelOptions f13340p;

    /* renamed from: a */
    private int f13325a = -15794282;

    /* renamed from: b */
    private int f13326b = 14;

    /* renamed from: e */
    private int f13329e = 300;

    /* renamed from: f */
    private boolean f13330f = false;

    /* renamed from: i */
    private int f13333i = TraceAnimateType.TraceOverlayAnimationEasingCurveLinear.ordinal();

    /* renamed from: j */
    private boolean f13334j = false;

    /* renamed from: k */
    private boolean f13335k = true;

    /* renamed from: l */
    private boolean f13336l = false;

    /* renamed from: n */
    private boolean f13338n = true;

    /* renamed from: o */
    private boolean f13339o = true;

    /* renamed from: q */
    private boolean f13341q = false;

    /* renamed from: r */
    private float f13342r = 5.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TraceAnimateType {
        TraceOverlayAnimationEasingCurveLinear,
        TraceOverlayAnimationEasingCurveEaseIn,
        TraceOverlayAnimationEasingCurveEaseOut,
        TraceOverlayAnimationEasingCurveEaseInOut
    }

    public TraceOptions animate(boolean z11) {
        this.f13330f = z11;
        return this;
    }

    public TraceOptions animationDuration(int i11) {
        this.f13332h = i11;
        return this;
    }

    public TraceOptions animationTime(int i11) {
        if (i11 < 300) {
            throw new IllegalArgumentException("BDMapSDKException: Not less than 300 milliseconds");
        }
        this.f13329e = i11;
        return this;
    }

    public TraceOptions animationType(TraceAnimateType traceAnimateType) {
        if (traceAnimateType == null) {
            traceAnimateType = TraceAnimateType.TraceOverlayAnimationEasingCurveLinear;
        }
        this.f13333i = traceAnimateType.ordinal();
        return this;
    }

    public TraceOptions color(int i11) {
        this.f13325a = i11;
        return this;
    }

    public TraceOptions colors(int[] iArr) {
        this.f13328d = iArr;
        return this;
    }

    public TraceAnimateType getAnimateType() {
        int i11 = this.f13333i;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? TraceAnimateType.TraceOverlayAnimationEasingCurveLinear : TraceAnimateType.TraceOverlayAnimationEasingCurveEaseInOut : TraceAnimateType.TraceOverlayAnimationEasingCurveEaseOut : TraceAnimateType.TraceOverlayAnimationEasingCurveEaseIn;
    }

    public int getAnimationDuration() {
        return this.f13332h;
    }

    public int getAnimationTime() {
        return this.f13329e;
    }

    public float getBloomSpeed() {
        return this.f13342r;
    }

    public int getColor() {
        return this.f13325a;
    }

    public int[] getColors() {
        return this.f13328d;
    }

    public BitmapDescriptor getIcon() {
        return this.f13337m;
    }

    public TraceOverlay getOverlay() {
        TraceOverlay traceOverlay = new TraceOverlay();
        traceOverlay.f13344a = this.f13325a;
        traceOverlay.f13345b = this.f13326b;
        traceOverlay.f13346c = this.f13327c;
        traceOverlay.f13348e = this.f13329e;
        traceOverlay.f13351h = this.f13330f;
        boolean z11 = this.f13331g;
        traceOverlay.f13350g = z11;
        if (z11) {
            traceOverlay.f13347d = this.f13328d;
        }
        traceOverlay.f13349f = this.f13332h;
        traceOverlay.f13352i = this.f13333i;
        traceOverlay.f13353j = this.f13334j;
        traceOverlay.f13354k = this.f13335k;
        traceOverlay.f13355l = this.f13336l;
        traceOverlay.f13358o = this.f13337m;
        traceOverlay.f13356m = this.f13338n;
        traceOverlay.f13357n = this.f13339o;
        traceOverlay.f13359p = this.f13340p;
        boolean z12 = this.f13341q;
        traceOverlay.f13360q = z12;
        if (z12) {
            traceOverlay.f13361r = this.f13342r;
        }
        return traceOverlay;
    }

    public List<LatLng> getPoints() {
        return this.f13327c;
    }

    public int getWidth() {
        return this.f13326b;
    }

    public TraceOptions icon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: trace's icon can not be null");
        }
        this.f13337m = bitmapDescriptor;
        return this;
    }

    public TraceOptions icon3D(BM3DModelOptions bM3DModelOptions) {
        this.f13340p = bM3DModelOptions;
        return this;
    }

    public boolean isAnimation() {
        return this.f13330f;
    }

    public boolean isPointMove() {
        return this.f13336l;
    }

    public boolean isRotateWhenTrack() {
        return this.f13335k;
    }

    public boolean isTrackMove() {
        return this.f13334j;
    }

    public boolean isUseColorarray() {
        return this.f13331g;
    }

    public TraceOptions points(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f13327c = list;
        return this;
    }

    public TraceOptions setBloomSpeed(float f11) {
        this.f13342r = f11;
        return this;
    }

    public TraceOptions setDataReduction(boolean z11) {
        this.f13338n = z11;
        return this;
    }

    public TraceOptions setDataSmooth(boolean z11) {
        this.f13339o = z11;
        return this;
    }

    public TraceOptions setPointMove(boolean z11) {
        this.f13336l = z11;
        return this;
    }

    public TraceOptions setRotateWhenTrack(boolean z11) {
        this.f13335k = z11;
        return this;
    }

    public TraceOptions setTrackBloom(boolean z11) {
        this.f13341q = z11;
        return this;
    }

    public TraceOptions setTrackMove(boolean z11) {
        this.f13334j = z11;
        return this;
    }

    public TraceOptions useColorArray(boolean z11) {
        this.f13331g = z11;
        return this;
    }

    public TraceOptions width(int i11) {
        this.f13326b = i11;
        return this;
    }
}
