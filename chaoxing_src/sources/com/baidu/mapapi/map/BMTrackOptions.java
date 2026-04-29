package com.baidu.mapapi.map;

import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BMTrackOptions extends OverlayOptions {

    /* renamed from: a */
    private List<LatLng> f12426a;

    /* renamed from: b */
    private int[] f12427b;

    /* renamed from: c */
    private int[] f12428c;

    /* renamed from: d */
    private BMTrackType f12429d = BMTrackType.Surface;

    /* renamed from: e */
    private int f12430e = 3000;

    /* renamed from: f */
    private boolean f12431f = true;

    /* renamed from: g */
    private BMTrackAnimateType f12432g = BMTrackAnimateType.TraceOverlayAnimationEasingCurveLinear;

    /* renamed from: h */
    private BitmapDescriptor f12433h = BitmapDescriptorFactory.fromAsset("track_palette.png");

    /* renamed from: i */
    private BitmapDescriptor f12434i = BitmapDescriptorFactory.fromAsset("track_projection_palette.png");

    /* renamed from: j */
    private int f12435j = 5;

    /* renamed from: k */
    float f12436k = 1.0f;

    /* renamed from: l */
    float f12437l = 0.3f;

    /* renamed from: m */
    private TraceAnimationListener f12438m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BMTrackAnimateType {
        TraceOverlayAnimationEasingCurveLinear,
        TraceOverlayAnimationEasingCurveEaseIn,
        TraceOverlayAnimationEasingCurveEaseOut,
        TraceOverlayAnimationEasingCurveEaseInOut
    }

    public BMTrackAnimateType getAnimateType() {
        return this.f12432g;
    }

    public int getAnimationTime() {
        return this.f12430e;
    }

    public int[] getColors() {
        return this.f12427b;
    }

    public int[] getHeights() {
        return this.f12428c;
    }

    public float getOpacity() {
        return this.f12436k;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        BMTrackType bMTrackType;
        int[] iArr;
        List<LatLng> list = this.f12426a;
        if (list == null || list.size() <= 1 || (((bMTrackType = this.f12429d) == BMTrackType.Default3D || bMTrackType == BMTrackType.Surface) && ((iArr = this.f12428c) == null || iArr.length != this.f12426a.size()))) {
            return null;
        }
        Track track = new Track();
        track.f13236n = this.f12428c;
        track.f13237o = this.f12427b;
        track.f13243u = this.f12436k;
        track.f13244v = this.f12437l;
        track.f13235m = this.f12426a;
        track.f13242t = this.f12435j;
        track.f13246x = this.f12433h;
        track.f13247y = this.f12434i;
        track.f13239q = this.f12430e;
        track.f13240r = this.f12432g.ordinal();
        track.f13238p = this.f12429d.getType();
        track.f12969d = this.f12431f;
        track.f13243u = this.f12436k;
        track.f13244v = this.f12437l;
        track.f13248z = this.f12438m;
        return track;
    }

    public BitmapDescriptor getPalette() {
        return this.f12433h;
    }

    public float getPaletteOpacity() {
        return this.f12437l;
    }

    public List<LatLng> getPoints() {
        return this.f12426a;
    }

    public BitmapDescriptor getProjectionPaletteDescriptor() {
        return this.f12434i;
    }

    public BMTrackType getTrackType() {
        return this.f12429d;
    }

    public int getWidth() {
        return this.f12435j;
    }

    public boolean isVisible() {
        return this.f12431f;
    }

    public OverlayOptions setAnimateType(BMTrackAnimateType bMTrackAnimateType) {
        this.f12432g = bMTrackAnimateType;
        return this;
    }

    public OverlayOptions setAnimationTime(int i11) {
        this.f12430e = i11;
        return this;
    }

    public OverlayOptions setColors(int[] iArr) {
        this.f12427b = iArr;
        return this;
    }

    public OverlayOptions setHeights(int[] iArr) {
        this.f12428c = iArr;
        return this;
    }

    public void setOpacity(float f11) {
        this.f12436k = f11;
    }

    public OverlayOptions setPalette(BitmapDescriptor bitmapDescriptor) {
        this.f12433h = bitmapDescriptor;
        return this;
    }

    public void setPaletteOpacity(float f11) {
        this.f12437l = f11;
    }

    public OverlayOptions setPoints(List<LatLng> list) {
        this.f12426a = list;
        return this;
    }

    public OverlayOptions setProjectionPalette(BitmapDescriptor bitmapDescriptor) {
        this.f12434i = bitmapDescriptor;
        return this;
    }

    public OverlayOptions setTraceAnimationListener(TraceAnimationListener traceAnimationListener) {
        this.f12438m = traceAnimationListener;
        return this;
    }

    public OverlayOptions setTrackType(BMTrackType bMTrackType) {
        this.f12429d = bMTrackType;
        return this;
    }

    public OverlayOptions setVisible(boolean z11) {
        this.f12431f = z11;
        return this;
    }

    public OverlayOptions setWidth(int i11) {
        this.f12435j = i11;
        return this;
    }
}
